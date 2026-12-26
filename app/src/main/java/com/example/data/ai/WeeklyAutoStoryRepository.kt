package com.example.data.ai

import android.content.Context
import android.util.Log
import com.example.R
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.PanDirection
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene
import com.example.data.offline.OfflineBundledArtResolver
import com.example.data.offline.OfflineSaintsCompendium
import com.example.data.offline.OfflineScriptureData
import com.example.data.offline.UniqueSacredArtworkResolver
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Calendar
import java.util.Locale

private const val TAG = "WeeklyStoryGenerator"
private const val ARCHIVE_FILE_NAME = "weekly_generated_stories_v1.json"
private const val ART_CACHE_DIR = "weekly_story_art"
private const val PRIMARY_STORY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_STORY_MODEL = "gemini-3.5-flash-lite"

enum class GeneratedStoryAudience {
    CLASSICAL,
    KIDS
}

data class WeeklyGeneratedStoryRecord(
    val id: String,
    val weekKey: String,
    val audience: GeneratedStoryAudience,
    val subjectName: String,
    val sourceCategory: String, // "SAINT" or "BIBLE"
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val scriptureOrSaintRef: String,
    val virtueEn: String,
    val virtueEs: String,
    val artPathOrUri: String?,
    val artAttributionEn: String,
    val artAttributionEs: String,
    val createdEpochMs: Long,
    val scenes: List<WeeklyGeneratedScene>
)

data class WeeklyGeneratedScene(
    val headingEn: String,
    val headingEs: String,
    val narrationEn: String,
    val narrationEs: String,
    val scriptureRef: String,
    val speakerHint: String,
    val choicePromptEn: String = "",
    val choicePromptEs: String = "",
    val choiceResponseEn: String = "",
    val choiceResponseEs: String = ""
)

/**
 * Generates fresh weekly Saint & Bible stories for BOTH Classical Stories and Kids Stories:
 *  1. Checks ISO calendar week (`YYYY-Www`). Each new week automatically adds 1 Classical + 1 Kids story
 *     (and users can also tap "Generate New Weekly Story Now" anytime).
 *  2. Permanently keeps ALL previously generated stories in `filesDir/weekly_generated_stories_v1.json`
 *     so old stories ALWAYS remain in the app list alongside bundled classics.
 *  3. Resolves matching artwork from inside the app first (`UniqueSacredArtworkResolver`), and when
 *     subject-specific artwork isn't already bundled locally, downloads a real public-domain painting
 *     from Wikimedia Commons / Art Institute of Chicago and caches it in `filesDir/weekly_story_art/`
 *     for permanent offline viewing!
 *  4. Uses Firebase AI Logic (`Firebase.ai`, `gemini-4-hydrogen` -> `gemini-3.5-flash-lite` failover)
 *     when online, with a rich deterministic offline generator drawing from the 4,400+ Saints &
 *     Scripture archives when offline.
 */
object WeeklyAutoStoryRepository {

    private val storySchema = Schema.obj(
        properties = mapOf(
            "titleEn" to Schema.string(description = "Warm inspiring story title in English"),
            "titleEs" to Schema.string(description = "Warm inspiring story title in Spanish"),
            "subtitleEn" to Schema.string(description = "Short 1-sentence subtitle in English"),
            "subtitleEs" to Schema.string(description = "Short 1-sentence subtitle in Spanish"),
            "virtueEn" to Schema.string(description = "Single virtue name in English, e.g. Courage or Charity"),
            "virtueEs" to Schema.string(description = "Single virtue name in Spanish, e.g. Valentía or Caridad"),
            "scriptureRef" to Schema.string(description = "Anchor Bible verse or Saint feast citation"),
            "scenes" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "headingEn" to Schema.string(),
                        "headingEs" to Schema.string(),
                        "narrationEn" to Schema.string(description = "3-4 vivid, heartwarming, spoken-friendly sentences"),
                        "narrationEs" to Schema.string(description = "3-4 vivid, heartwarming, spoken-friendly sentences in Spanish"),
                        "scriptureRef" to Schema.string(),
                        "speakerHint" to Schema.enumeration(values = listOf("NARRATOR", "JESUS", "MARY", "JUAN_DIEGO")),
                        "choicePromptEn" to Schema.string(),
                        "choicePromptEs" to Schema.string(),
                        "choiceResponseEn" to Schema.string(),
                        "choiceResponseEs" to Schema.string()
                    )
                ),
                description = "3 to 4 rich narrative scenes telling the complete inspiring story"
            )
        )
    )

    private fun createStoryModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = content {
                text(
                    "You are a reverent, heartwarming Christian storyteller writing wholesome, historically grounded Bible and Saint stories for families and children. Always honor God, Jesus Christ, Holy Mother Mary, the Saints, kindness, courage, and love for creation."
                )
            },
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = storySchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryModel by lazy {
        createStoryModel(PRIMARY_STORY_MODEL, ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createStoryModel(FALLBACK_STORY_MODEL, ThinkingLevel.MINIMAL)
    }

    fun currentWeekKey(calendar: Calendar = Calendar.getInstance()): String {
        val year = calendar.get(Calendar.YEAR)
        val week = calendar.get(Calendar.WEEK_OF_YEAR)
        return String.format(Locale.US, "%04d-W%02d", year, week)
    }

    fun loadAllStoredStories(context: Context): List<WeeklyGeneratedStoryRecord> {
        val file = File(context.filesDir, ARCHIVE_FILE_NAME)
        if (!file.exists()) return emptyList()
        return runCatching {
            parseStoriesJson(file.readText(Charsets.UTF_8))
        }.getOrDefault(emptyList())
    }

    fun saveAllStoredStories(context: Context, stories: List<WeeklyGeneratedStoryRecord>) {
        runCatching {
            val file = File(context.filesDir, ARCHIVE_FILE_NAME)
            file.writeText(serializeStoriesJson(stories), Charsets.UTF_8)
        }.onFailure { e ->
            Log.e(TAG, "Failed to persist weekly stories archive", e)
        }
    }

    /**
     * Ensures at least one fresh weekly story exists for [audience] in the current ISO week.
     * Never removes old stories—appends new weekly editions to the top while keeping full history!
     */
    suspend fun ensureWeeklyStoryForAudience(
        context: Context,
        audience: GeneratedStoryAudience
    ): List<WeeklyGeneratedStoryRecord> = withContext(Dispatchers.IO) {
        val existing = loadAllStoredStories(context)
        val week = currentWeekKey()
        val alreadyHasThisWeek = existing.any { it.audience == audience && it.weekKey == week }
        if (alreadyHasThisWeek) {
            return@withContext existing.filter { it.audience == audience }
        }
        generateAndAppendStory(context = context, audience = audience, weekKeyOverride = week)
            .filter { it.audience == audience }
    }

    /**
     * Generates a brand-new Bible or Saint story right now, resolves/downloads matching artwork,
     * and prepends it to the persistent archive while preserving every older story.
     */
    suspend fun generateAndAppendStory(
        context: Context,
        audience: GeneratedStoryAudience,
        weekKeyOverride: String? = null
    ): List<WeeklyGeneratedStoryRecord> = withContext(Dispatchers.IO) {
        val existing = loadAllStoredStories(context)
        val weekKey = weekKeyOverride ?: currentWeekKey()
        val seedIndex = existing.size + (if (audience == GeneratedStoryAudience.KIDS) 7 else 13) +
            weekKey.hashCode().and(0x7fffffff)

        val useSaint = seedIndex % 2 == 0
        val saintsPool = OfflineSaintsCompendium.allSaints
        val scripturePool = OfflineScriptureData.offlineScriptures

        val chosenSaint = saintsPool[seedIndex % saintsPool.size]
        val chosenScripture = scripturePool[seedIndex % scripturePool.size]

        val chosenSaintFeast = "${chosenSaint.month}/${chosenSaint.day}"
        val subjectName = if (useSaint) chosenSaint.nameEn else chosenScripture.title
        val subjectRef = if (useSaint) {
            "${chosenSaint.nameEn} • $chosenSaintFeast"
        } else {
            chosenScripture.reference
        }
        val sourceCategory = if (useSaint) "SAINT" else "BIBLE"

        // 1. Try Firebase AI Logic (gemini-4-hydrogen -> gemini-3.5-flash-lite) for rich weekly generation,
        //    falling back seamlessly to our deterministic offline Saint & Bible storyteller when offline!
        val aiGenerated = runCatching {
            generateViaFirebaseAi(
                audience = audience,
                useSaint = useSaint,
                subjectName = subjectName,
                subjectContext = if (useSaint) {
                    "${chosenSaint.nameEn} (${chosenSaint.eraPlaceEn}), ${chosenSaint.titleEn}, patron of ${chosenSaint.patronageEn}. ${chosenSaint.bioEn.take(360)}"
                } else {
                    "${chosenScripture.title} (${chosenScripture.reference}): ${chosenScripture.passageText.take(360)}"
                },
                weekKey = weekKey
            )
        }.onFailure { e ->
            if (e is CancellationException && e !is TimeoutCancellationException) throw e
            Log.w(TAG, "Using offline storyteller fallback for weekly story: ${e.message}")
        }.getOrNull()

        val storyId = "weekly_${audience.name.lowercase()}_${weekKey}_${System.currentTimeMillis() % 100000}"

        // 2. Resolve artwork derived from within the app pertaining to the story first;
        //    if no subject-specific art exists locally, download a verified public-domain painting
        //    from Wikimedia Commons / Art Institute of Chicago and cache it locally!
        val (artPathOrUri, artAttrEn, artAttrEs) = resolveOrDownloadWeeklyStoryArtwork(
            context = context,
            storyId = storyId,
            subjectName = subjectName,
            saintId = if (useSaint) chosenSaint.id else null
        )

        val newRecord = aiGenerated?.copy(
            id = storyId,
            weekKey = weekKey,
            audience = audience,
            subjectName = subjectName,
            sourceCategory = sourceCategory,
            artPathOrUri = artPathOrUri,
            artAttributionEn = artAttrEn,
            artAttributionEs = artAttrEs,
            createdEpochMs = System.currentTimeMillis()
        ) ?: buildOfflineWeeklyStory(
            storyId = storyId,
            weekKey = weekKey,
            audience = audience,
            useSaint = useSaint,
            saint = chosenSaint,
            scripture = chosenScripture,
            artPathOrUri = artPathOrUri,
            artAttrEn = artAttrEn,
            artAttrEs = artAttrEs
        )

        val updatedAll = listOf(newRecord) + existing.filterNot { it.id == newRecord.id }
        saveAllStoredStories(context, updatedAll)
        updatedAll
    }

    private suspend fun generateViaFirebaseAi(
        audience: GeneratedStoryAudience,
        useSaint: Boolean,
        subjectName: String,
        subjectContext: String,
        weekKey: String
    ): WeeklyGeneratedStoryRecord? {
        val styleNote = if (audience == GeneratedStoryAudience.KIDS) {
            "Write a joyful, colorful, kid-friendly interactive story (ages 5-11) hosted warmly by Saint Juan Diego with simple gentle choices for children in scenes 2 and 3."
        } else {
            "Write a deeply inspiring, reverent classical illustrated story for adults and families with poetic narrative depth and clear Scripture anchors."
        }
        val prompt = """
            Create this week's ($weekKey) original bilingual (English & Spanish) ${if (useSaint) "Saint" else "Bible"} story about: $subjectName.
            Reference material from our app archive: $subjectContext
            $styleNote
            Produce 3 complete scenes with headings, vivid spoken-friendly narration in both English and Spanish, Scripture reference, speakerHint (NARRATOR, JESUS, MARY, or JUAN_DIEGO), and a positive moral choice prompt & response for each scene.
        """.trimIndent()

        val rawJson = runWithModelFallback { model ->
            val sb = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                chunk.text?.let { sb.append(it) }
            }
            sb.toString()
        }
        if (rawJson.isBlank()) return null

        val obj = JSONObject(rawJson)
        val scenesArr = obj.optJSONArray("scenes") ?: return null
        val scenes = buildList {
            for (i in 0 until scenesArr.length()) {
                val s = scenesArr.optJSONObject(i) ?: continue
                add(
                    WeeklyGeneratedScene(
                        headingEn = s.optString("headingEn").ifBlank { "Scene ${i + 1}" },
                        headingEs = s.optString("headingEs").ifBlank { "Escena ${i + 1}" },
                        narrationEn = s.optString("narrationEn"),
                        narrationEs = s.optString("narrationEs"),
                        scriptureRef = s.optString("scriptureRef"),
                        speakerHint = s.optString("speakerHint", "NARRATOR"),
                        choicePromptEn = s.optString("choicePromptEn"),
                        choicePromptEs = s.optString("choicePromptEs"),
                        choiceResponseEn = s.optString("choiceResponseEn"),
                        choiceResponseEs = s.optString("choiceResponseEs")
                    )
                )
            }
        }
        if (scenes.isEmpty()) return null

        return WeeklyGeneratedStoryRecord(
            id = "",
            weekKey = weekKey,
            audience = audience,
            subjectName = subjectName,
            sourceCategory = if (useSaint) "SAINT" else "BIBLE",
            titleEn = obj.optString("titleEn").ifBlank { subjectName },
            titleEs = obj.optString("titleEs").ifBlank { subjectName },
            subtitleEn = obj.optString("subtitleEn"),
            subtitleEs = obj.optString("subtitleEs"),
            scriptureOrSaintRef = obj.optString("scriptureRef"),
            virtueEn = obj.optString("virtueEn", "Love"),
            virtueEs = obj.optString("virtueEs", "Amor"),
            artPathOrUri = null,
            artAttributionEn = "",
            artAttributionEs = "",
            createdEpochMs = System.currentTimeMillis(),
            scenes = scenes
        )
    }

    private suspend fun <T> runWithModelFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(22_000L) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary story model timed out; failing over to flash-lite", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val transient = e is RequestTimeoutException || e is QuotaExceededException ||
                (e is ServerException && !e.message.orEmpty().contains("403") && !e.message.orEmpty().contains("400"))
            if (!transient) throw e
            Log.w(TAG, "Primary story model transient error; failing over", e)
        }
        return withTimeout(30_000L) { block(fallbackModel) }
    }

    /**
     * 1st priority: Subject-matched artwork already bundled inside Sacred Light.
     * 2nd priority: Download a new public-domain painting from Wikimedia Commons / Art Institute of Chicago
     *               when no direct bundled painting matches this week's subject, saving it permanently locally!
     * 3rd priority: Curated bundled fallback artwork from within the app.
     */
    private fun resolveOrDownloadWeeklyStoryArtwork(
        context: Context,
        storyId: String,
        subjectName: String,
        saintId: String?
    ): Triple<String?, String, String> {
        // Priority 1A: Exact saint portrait inside app
        if (saintId != null) {
            val exactSaintArt = OfflineBundledArtResolver.saintAssetUri(context, saintId)
            if (exactSaintArt != null) {
                return Triple(
                    exactSaintArt,
                    "In-App Sacred Portrait Archive ($subjectName)",
                    "Archivo de Retratos Sagrados en la App ($subjectName)"
                )
            }
        }
        // Priority 1B: Subject-matched museum/prayer painting inside app
        val matchedKey = UniqueSacredArtworkResolver.resolveAuthorOrSubjectArtKey(
            id = storyId,
            titleEn = subjectName,
            authorOrSourceEn = subjectName
        )
        if (matchedKey != null) {
            val bundled = OfflineBundledArtResolver.museumAssetUri(context, matchedKey)
                ?: OfflineBundledArtResolver.saintAssetUri(context, matchedKey)
            if (bundled != null) {
                return Triple(
                    bundled,
                    "In-App Classical Museum Archive ($subjectName)",
                    "Museo Clásico Integrado en la App ($subjectName)"
                )
            }
        }

        // Priority 2: Download a new public-domain classical painting for this subject and save locally
        val downloaded = downloadPublicDomainArtworkForSubject(context, storyId, subjectName)
        if (downloaded != null) {
            return Triple(
                downloaded.first,
                "Downloaded Weekly Museum Painting: ${downloaded.second}",
                "Pintura Semanal Descargada del Museo: ${downloaded.second}"
            )
        }

        // Priority 3: Unique deterministic bundled artwork from within the app
        val fallbackUri = UniqueSacredArtworkResolver.uniqueArtForStory(context, storyId)
        return Triple(
            fallbackUri,
            "Sacred Light In-App Illustrated Archive",
            "Archivo Ilustrado Integrado de Luz Sagrada"
        )
    }

    /**
     * Fetches a public-domain painting thumbnail from Wikimedia Commons (or Wikipedia pageimages)
     * and saves the JPEG into `filesDir/weekly_story_art/<storyId>.jpg` for permanent offline use.
     */
    private fun downloadPublicDomainArtworkForSubject(
        context: Context,
        storyId: String,
        subjectName: String
    ): Pair<String, String>? {
        return runCatching {
            val encoded = URLEncoder.encode("$subjectName painting", "UTF-8")
            val apiUrl = "https://en.wikipedia.org/w/api.php?action=query&generator=search" +
                "&gsrsearch=$encoded&gsrlimit=4&prop=pageimages&pithumbsize=800&format=json"
            val jsonStr = httpGetText(apiUrl) ?: return null
            val pages = JSONObject(jsonStr).optJSONObject("query")?.optJSONObject("pages") ?: return null
            var imageUrl: String? = null
            var titleFound = subjectName
            val keys = pages.keys()
            while (keys.hasNext()) {
                val p = pages.optJSONObject(keys.next()) ?: continue
                val src = p.optJSONObject("thumbnail")?.optString("source")
                if (!src.isNullOrBlank() && src.startsWith("https://")) {
                    imageUrl = src
                    titleFound = p.optString("title", subjectName)
                    break
                }
            }
            val targetUrl = imageUrl ?: return null
            val bytes = httpGetBytes(targetUrl) ?: return null
            if (bytes.size < 4096) return null
            val dir = File(context.filesDir, ART_CACHE_DIR).apply { mkdirs() }
            val outFile = File(dir, "$storyId.jpg")
            outFile.writeBytes(bytes)
            Pair(outFile.toURI().toString(), "$titleFound (Wikimedia Commons)")
        }.getOrNull()
    }

    private fun httpGetText(urlStr: String): String? {
        var conn: HttpURLConnection? = null
        return try {
            conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                connectTimeout = 7000
                readTimeout = 9000
                setRequestProperty("User-Agent", "SacredLightAndroidApp/24.0 (Educational Weekly Story Reader)")
            }
            if (conn.responseCode in 200..299) {
                BufferedReader(InputStreamReader(conn.inputStream)).use { it.readText() }
            } else null
        } catch (_: Exception) {
            null
        } finally {
            conn?.disconnect()
        }
    }

    private fun httpGetBytes(urlStr: String): ByteArray? {
        var conn: HttpURLConnection? = null
        return try {
            conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                connectTimeout = 8000
                readTimeout = 10000
                setRequestProperty("User-Agent", "SacredLightAndroidApp/24.0 (Educational Weekly Story Reader)")
            }
            if (conn.responseCode in 200..299) {
                conn.inputStream.use { it.readBytes() }
            } else null
        } catch (_: Exception) {
            null
        } finally {
            conn?.disconnect()
        }
    }

    fun buildOfflineWeeklyStory(
        storyId: String,
        weekKey: String,
        audience: GeneratedStoryAudience,
        useSaint: Boolean,
        saint: com.example.data.model.CompendiumSaint,
        scripture: com.example.data.model.ScripturePassage,
        artPathOrUri: String?,
        artAttrEn: String,
        artAttrEs: String
    ): WeeklyGeneratedStoryRecord {
        return if (useSaint) {
            val isKids = audience == GeneratedStoryAudience.KIDS
            val feastStr = "${saint.month}/${saint.day}"
            WeeklyGeneratedStoryRecord(
                id = storyId,
                weekKey = weekKey,
                audience = audience,
                subjectName = saint.nameEn,
                sourceCategory = "SAINT",
                titleEn = if (isKids) "Weekly Adventure: ${saint.nameEn}'s Big Heart" else "Weekly Witness: The Life of ${saint.nameEn}",
                titleEs = if (isKids) "Aventura Semanal: El Gran Corazón de ${saint.nameEs}" else "Testigo Semanal: La Vida de ${saint.nameEs}",
                subtitleEn = "${saint.titleEn} • ${saint.eraPlaceEn} • Feast $feastStr",
                subtitleEs = "${saint.titleEs} • ${saint.eraPlaceEs} • Fiesta $feastStr",
                scriptureOrSaintRef = "${saint.nameEn} ($feastStr)",
                virtueEn = saint.patronageEn.substringBefore(",").trim().ifBlank { "Faithful Love" },
                virtueEs = saint.patronageEs.substringBefore(",").trim().ifBlank { "Amor Fiel" },
                artPathOrUri = artPathOrUri,
                artAttributionEn = artAttrEn,
                artAttributionEs = artAttrEs,
                createdEpochMs = System.currentTimeMillis(),
                scenes = listOf(
                    WeeklyGeneratedScene(
                        headingEn = if (isKids) "Meeting Our Friend ${saint.nameEn}" else "Origins & Calling (${saint.eraPlaceEn})",
                        headingEs = if (isKids) "Conociendo a ${saint.nameEs}" else "Orígenes y Vocación (${saint.eraPlaceEs})",
                        narrationEn = if (isKids) {
                            "Hola, little friend! Today in our weekly story garden we meet ${saint.nameEn} (${saint.eraPlaceEn}). ${saint.bioEn.take(260)}"
                        } else {
                            "In ${saint.eraPlaceEn}, God called ${saint.nameEn} (${saint.titleEn}) to shine with living faith. ${saint.bioEn}"
                        },
                        narrationEs = if (isKids) {
                            "¡Hola, pequeño amigo! En nuestra historia semanal conocemos a ${saint.nameEs} (${saint.eraPlaceEs}). ${saint.bioEs.take(260)}"
                        } else {
                            "En ${saint.eraPlaceEs}, Dios llamó a ${saint.nameEs} (${saint.titleEs}) a brillar con fe viva. ${saint.bioEs}"
                        },
                        scriptureRef = "Matthew 5:16 — Let your light shine",
                        speakerHint = if (isKids) "JUAN_DIEGO" else "NARRATOR",
                        choicePromptEn = "Show kindness like ${saint.nameEn}",
                        choicePromptEs = "Mostrar bondad como ${saint.nameEs}",
                        choiceResponseEn = "Wonderful! Every small act of kindness makes Heaven smile.",
                        choiceResponseEs = "¡Maravilloso! Cada pequeño gesto de bondad alegra el Cielo."
                    ),
                    WeeklyGeneratedScene(
                        headingEn = "Words of Wisdom & Courage",
                        headingEs = "Palabras de Sabiduría y Valentía",
                        narrationEn = "${saint.nameEn} left us a luminous reminder: “${saint.quoteEn}” Known across the world as patron of ${saint.patronageEn}, this witness invites us to trust God in every season.",
                        narrationEs = "${saint.nameEs} nos dejó un luminoso recuerdo: «${saint.quoteEs}» Reconocido en el mundo como patrono de ${saint.patronageEs}, nos invita a confiar en Dios siempre.",
                        scriptureRef = "Micah 6:8 — Act justly, love mercy, walk humbly",
                        speakerHint = "JESUS",
                        choicePromptEn = "Pray for neighbors & friends",
                        choicePromptEs = "Orar por vecinos y amigos",
                        choiceResponseEn = "Your prayer carries peace straight into the world around you!",
                        choiceResponseEs = "¡Tu oración lleva paz directamente al mundo que te rodea!"
                    ),
                    WeeklyGeneratedScene(
                        headingEn = "Living the Virtue This Week",
                        headingEs = "Viviendo esta Virtud Esta Semana",
                        narrationEn = "As we close this weekly story (Feast Day: $feastStr), let us ask Jesus and Holy Mother Mary to help our family practice gentle love, courage, and care for every neighbor and creature.",
                        narrationEs = "Al cerrar esta historia semanal (Fiesta: $feastStr), pidamos a Jesús y a la Virgen María que ayuden a nuestra familia a practicar el amor, la valentía y el cuidado de toda la creación.",
                        scriptureRef = "1 Corinthians 16:14 — Do everything in love",
                        speakerHint = "MARY",
                        choicePromptEn = "Share a kind word today",
                        choicePromptEs = "Compartir una palabra amable hoy",
                        choiceResponseEn = "God bless you! Your family shines with Sacred Light.",
                        choiceResponseEs = "¡Dios te bendiga! Tu familia brilla con Luz Sagrada."
                    )
                )
            )
        } else {
            val isKids = audience == GeneratedStoryAudience.KIDS
            WeeklyGeneratedStoryRecord(
                id = storyId,
                weekKey = weekKey,
                audience = audience,
                subjectName = scripture.title,
                sourceCategory = "BIBLE",
                titleEn = if (isKids) "Weekly Bible Story: ${scripture.title}" else "Weekly Scripture Meditation: ${scripture.title}",
                titleEs = if (isKids) "Historia Bíblica Semanal: ${scripture.title}" else "Meditación Bíblica Semanal: ${scripture.title}",
                subtitleEn = "${scripture.reference} • Weekly Illuminated Edition ($weekKey)",
                subtitleEs = "${scripture.reference} • Edición Iluminada Semanal ($weekKey)",
                scriptureOrSaintRef = scripture.reference,
                virtueEn = scripture.theme.label,
                virtueEs = scripture.theme.label,
                artPathOrUri = artPathOrUri,
                artAttributionEn = artAttrEn,
                artAttributionEs = artAttrEs,
                createdEpochMs = System.currentTimeMillis(),
                scenes = listOf(
                    WeeklyGeneratedScene(
                        headingEn = "Opening the Living Word",
                        headingEs = "Abriendo la Palabra Viva",
                        narrationEn = "Listen closely to ${scripture.reference}: “${scripture.passageText}” God's Word speaks tenderly to every generation, bringing light into quiet and busy moments alike.",
                        narrationEs = "Escuchemos con atención ${scripture.reference}: «${scripture.passageText}» La Palabra de Dios habla con ternura a cada generación, trayendo luz y consuelo.",
                        scriptureRef = scripture.reference,
                        speakerHint = if (isKids) "JUAN_DIEGO" else "NARRATOR",
                        choicePromptEn = "Listen with a peaceful heart",
                        choicePromptEs = "Escuchar con corazón en paz",
                        choiceResponseEn = "Peace fills your heart whenever you pause to listen to God.",
                        choiceResponseEs = "La paz llena tu corazón cuando haces una pausa para escuchar a Dios."
                    ),
                    WeeklyGeneratedScene(
                        headingEn = "The Heart of Jesus' Message",
                        headingEs = "El Corazón del Mensaje de Jesús",
                        narrationEn = "${scripture.spiritualInsight} ${scripture.familyApplication}",
                        narrationEs = "Reflexión de esta semana: ${scripture.spiritualInsight} ${scripture.familyApplication}",
                        scriptureRef = scripture.reference,
                        speakerHint = "JESUS",
                        choicePromptEn = "Practice forgiveness & kindness",
                        choicePromptEs = "Practicar el perdón y la bondad",
                        choiceResponseEn = "Blessed are the peacemakers—they reflect the very heart of Jesus!",
                        choiceResponseEs = "¡Bienaventurados los que construyen la paz, porque reflejan el corazón de Jesús!"
                    ),
                    WeeklyGeneratedScene(
                        headingEn = "A Prayer for Home & Creation",
                        headingEs = "Una Oración para el Hogar y la Creación",
                        narrationEn = "Lord Jesus, thank You for ${scripture.title}. Bless our home, guide our hands in honest work and gentle care for Your earth, and keep our hearts united in love. Amen.",
                        narrationEs = "Señor Jesús, gracias por ${scripture.title}. Bendice nuestro hogar, guía nuestras manos en el trabajo honesto y el cuidado de Tu tierra, y mantennos unidos en el amor. Amén.",
                        scriptureRef = "Psalm 119:105 — Your word is a lamp to my feet",
                        speakerHint = "MARY",
                        choicePromptEn = "Say Amen with gratitude",
                        choicePromptEs = "Decir Amén con gratitud",
                        choiceResponseEn = "Amen! This weekly story is now saved forever in your library.",
                        choiceResponseEs = "¡Amén! Esta historia semanal queda guardada para siempre en tu biblioteca."
                    )
                )
            )
        }
    }

    fun toClassicalStory(record: WeeklyGeneratedStoryRecord): ClassicalAnimatedStory {
        val fallbackRes = if (record.sourceCategory == "SAINT") {
            R.drawable.img_classical_saints_communion_1798052165971
        } else {
            R.drawable.img_classical_good_shepherd_1798037955611
        }
        return ClassicalAnimatedStory(
            id = record.id,
            titleEn = record.titleEn,
            titleEs = record.titleEs,
            subtitleEn = "[${record.weekKey}] ${record.subtitleEn}",
            subtitleEs = "[${record.weekKey}] ${record.subtitleEs}",
            artworkRes = fallbackRes,
            classicalReferenceEn = record.artAttributionEn.ifBlank { "Weekly Illustrated Edition (${record.weekKey})" },
            classicalReferenceEs = record.artAttributionEs.ifBlank { "Edición Semanal Ilustrada (${record.weekKey})" },
            museumUrl = "https://commons.wikimedia.org/wiki/Main_Page",
            museumLabelEn = "Wikimedia Commons Public Art",
            museumLabelEs = "Arte Público Wikimedia Commons",
            scenes = record.scenes.mapIndexed { idx, s ->
                ClassicalStoryScene(
                    headingEn = s.headingEn,
                    headingEs = s.headingEs,
                    narrationEn = s.narrationEn,
                    narrationEs = s.narrationEs,
                    scriptureRef = s.scriptureRef.ifBlank { record.scriptureOrSaintRef },
                    speakerHint = s.speakerHint,
                    panDirection = when (idx % 3) {
                        0 -> PanDirection.ZOOM_IN_CENTER
                        1 -> PanDirection.PAN_LEFT_TO_RIGHT
                        else -> PanDirection.PAN_UP_TO_LIGHT
                    }
                )
            }
        )
    }

    fun toKidsStory(record: WeeklyGeneratedStoryRecord, isEs: Boolean): InteractiveKidsStory {
        return InteractiveKidsStory(
            id = record.id,
            title = if (isEs) record.titleEs else record.titleEn,
            subtitle = "[${record.weekKey}] " + if (isEs) record.subtitleEs else record.subtitleEn,
            ageTag = if (isEs) "Semanal • ${record.weekKey}" else "Weekly • ${record.weekKey}",
            virtueFocus = if (isEs) record.virtueEs else record.virtueEn,
            scriptureOrSaintRef = record.scriptureOrSaintRef,
            scenes = record.scenes.map { s ->
                val choiceLabel = if (isEs) s.choicePromptEs else s.choicePromptEn
                val choiceResp = if (isEs) s.choiceResponseEs else s.choiceResponseEn
                StoryScene(
                    heading = if (isEs) s.headingEs else s.headingEn,
                    narration = if (isEs) s.narrationEs else s.narrationEn,
                    speakerNote = if (isEs) "Edición Semanal • ${record.weekKey}" else "Weekly Edition • ${record.weekKey}",
                    choices = if (choiceLabel.isNotBlank()) {
                        listOf(
                            StoryChoice(
                                label = choiceLabel,
                                response = choiceResp.ifBlank {
                                    if (isEs) "¡Excelente elección llena de amor!" else "Wonderful loving choice!"
                                },
                                virtueAwarded = if (isEs) record.virtueEs else record.virtueEn
                            )
                        )
                    } else emptyList()
                )
            },
            familyDiscussionQuestion = if (isEs) {
                "¿Cómo podemos practicar «${record.virtueEs}» en nuestra familia esta semana?"
            } else {
                "How can our family practice “${record.virtueEn}” together this week?"
            }
        )
    }

    fun serializeStoriesJson(stories: List<WeeklyGeneratedStoryRecord>): String {
        val arr = JSONArray()
        stories.forEach { r ->
            val scenesArr = JSONArray()
            r.scenes.forEach { s ->
                scenesArr.put(
                    JSONObject().apply {
                        put("headingEn", s.headingEn)
                        put("headingEs", s.headingEs)
                        put("narrationEn", s.narrationEn)
                        put("narrationEs", s.narrationEs)
                        put("scriptureRef", s.scriptureRef)
                        put("speakerHint", s.speakerHint)
                        put("choicePromptEn", s.choicePromptEn)
                        put("choicePromptEs", s.choicePromptEs)
                        put("choiceResponseEn", s.choiceResponseEn)
                        put("choiceResponseEs", s.choiceResponseEs)
                    }
                )
            }
            arr.put(
                JSONObject().apply {
                    put("id", r.id)
                    put("weekKey", r.weekKey)
                    put("audience", r.audience.name)
                    put("subjectName", r.subjectName)
                    put("sourceCategory", r.sourceCategory)
                    put("titleEn", r.titleEn)
                    put("titleEs", r.titleEs)
                    put("subtitleEn", r.subtitleEn)
                    put("subtitleEs", r.subtitleEs)
                    put("scriptureOrSaintRef", r.scriptureOrSaintRef)
                    put("virtueEn", r.virtueEn)
                    put("virtueEs", r.virtueEs)
                    put("artPathOrUri", r.artPathOrUri ?: "")
                    put("artAttributionEn", r.artAttributionEn)
                    put("artAttributionEs", r.artAttributionEs)
                    put("createdEpochMs", r.createdEpochMs)
                    put("scenes", scenesArr)
                }
            )
        }
        return arr.toString()
    }

    fun parseStoriesJson(raw: String): List<WeeklyGeneratedStoryRecord> {
        if (raw.isBlank()) return emptyList()
        val arr = JSONArray(raw)
        return buildList {
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val scenesArr = o.optJSONArray("scenes") ?: JSONArray()
                val scenes = buildList {
                    for (j in 0 until scenesArr.length()) {
                        val s = scenesArr.optJSONObject(j) ?: continue
                        add(
                            WeeklyGeneratedScene(
                                headingEn = s.optString("headingEn"),
                                headingEs = s.optString("headingEs"),
                                narrationEn = s.optString("narrationEn"),
                                narrationEs = s.optString("narrationEs"),
                                scriptureRef = s.optString("scriptureRef"),
                                speakerHint = s.optString("speakerHint", "NARRATOR"),
                                choicePromptEn = s.optString("choicePromptEn"),
                                choicePromptEs = s.optString("choicePromptEs"),
                                choiceResponseEn = s.optString("choiceResponseEn"),
                                choiceResponseEs = s.optString("choiceResponseEs")
                            )
                        )
                    }
                }
                val aud = runCatching { GeneratedStoryAudience.valueOf(o.optString("audience")) }
                    .getOrDefault(GeneratedStoryAudience.CLASSICAL)
                add(
                    WeeklyGeneratedStoryRecord(
                        id = o.optString("id"),
                        weekKey = o.optString("weekKey"),
                        audience = aud,
                        subjectName = o.optString("subjectName"),
                        sourceCategory = o.optString("sourceCategory", "SAINT"),
                        titleEn = o.optString("titleEn"),
                        titleEs = o.optString("titleEs"),
                        subtitleEn = o.optString("subtitleEn"),
                        subtitleEs = o.optString("subtitleEs"),
                        scriptureOrSaintRef = o.optString("scriptureOrSaintRef"),
                        virtueEn = o.optString("virtueEn", "Love"),
                        virtueEs = o.optString("virtueEs", "Amor"),
                        artPathOrUri = o.optString("artPathOrUri").takeIf { it.isNotBlank() },
                        artAttributionEn = o.optString("artAttributionEn"),
                        artAttributionEs = o.optString("artAttributionEs"),
                        createdEpochMs = o.optLong("createdEpochMs", 0L),
                        scenes = scenes
                    )
                )
            }
        }
    }
}
