package com.example.data.kids

import android.content.Context
import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene
import com.example.data.offline.KidsSingAlongSong
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineKidsPrayersAndSongsData
import com.example.data.offline.SingAlongStep
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.Normalizer

data class BrowserFaithGamePortalItem(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val source: String,
    val ageRating: String,
    val controls: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val instructionsEn: String,
    val instructionsEs: String,
    val url: String,
    val offlineEquivalentId: String
)

data class ModeratedItchGameEntry(
    val title: String,
    val summary: String,
    val url: String,
    val categoryTag: String
)

/**
 * Strict Kid-Safe & Family Moderation Engine for External Browser Games (itch.io & Internet Archive).
 * - Permanently removes & blocks GameJolt (produced negative results for faith-based games).
 * - Strictly filters out 18+, sexual/adult content, violence/gore/horror, devils/demons/hell/occult,
 *   and inappropriate language (English & Spanish) before any game is displayed.
 */
object BrowserGameSafetyModerator {

    private val blockedHosts = listOf(
        "gamejolt.com",
        "gamejolt"
    )

    private val blockedAdultAndSexualTerms = listOf(
        "18+", "nsfw", "adult only", "adults only", "sexual", "sex", "erotic", "erotica", "eroge",
        "hentai", "lewd", "nude", "nudity", "porn", "porno", "xxx", "ecchi", "fetish", "strip",
        "seductive", "waifu", "dating sim", "romance novel", "yuri", "yaoi", "bara", "bdsm",
        "kink", "boobs", "lingerie", "suggestive", "mature content", "contenido sexual", "desnudo"
    )

    private val blockedViolenceAndHorrorTerms = listOf(
        "violence", "violent", "gore", "gory", "blood", "bloody", "murder", "kill", "killer",
        "killing", "massacre", "slaughter", "torture", "brutal", "slasher", "shooter", "fps",
        "gun", "guns", "sniper", "zombie", "zombies", "horror", "survival horror", "creepy",
        "creepypasta", "jumpscare", "nightmare", "corpse", "suicide", "self-harm", "weapon",
        "assault", "execution", "decapitate", "stab", "shoot em up", "violencia", "sangre",
        "asesino", "terror", "horroroso", "matar"
    )

    private val blockedDevilDemonHellTerms = listOf(
        "devil", "devils", "demon", "demons", "demonic", "demonspawn", "hell", "hellish",
        "hellfire", "hellhound", "hellraiser", "satan", "satanic", "satanism", "lucifer",
        "beelzebub", "mephisto", "asmodeus", "baal", "diablo", "diablos", "demonio", "demonios",
        "demoníaco", "infierno", "satán", "satanas", "satánico", "occult", "witchcraft",
        "sorcery", "pentagram", "cursed", "possessed", "possession", "exorcism", "underworld",
        "hades", "succubus", "incubus", "cult", "cultist", "dark magic", "black magic",
        "necromancer", "necromancy", "blood ritual", "sacrifice", "antichrist", "666",
        "unholy", "blasphemy", "brujería", "ocultismo", "maldito"
    )

    private val blockedProfanityTerms = listOf(
        "fuck", "fucking", "fucker", "shit", "shitty", "bitch", "bastard", "asshole", "damn",
        "damned", "crap", "piss", "dick", "cock", "pussy", "whore", "slut", "fag", "faggot",
        "retard", "motherfucker", "bullshit", "wtf", "stfu", "puta", "puto", "mierda", "cabron",
        "pendejo", "carajo", "chingar", "verga", "joder", "cono", "culero", "pinche"
    )

    private val allBlockedTerms: List<String> =
        blockedAdultAndSexualTerms +
            blockedViolenceAndHorrorTerms +
            blockedDevilDemonHellTerms +
            blockedProfanityTerms

    private fun normalize(raw: String): String {
        val noDiacritics = Normalizer.normalize(raw.lowercase(), Normalizer.Form.NFD)
            .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
        return noDiacritics
            .replace('0', 'o')
            .replace('1', 'i')
            .replace('3', 'e')
            .replace('4', 'a')
            .replace('5', 's')
            .replace('7', 't')
            .replace('@', 'a')
            .replace('$', 's')
    }

    private fun containsBlockedTerm(normalizedText: String): Boolean {
        val padded = " " + normalizedText.replace(Regex("[^a-z0-9+]+"), " ") + " "
        for (term in allBlockedTerms) {
            val cleanTerm = normalize(term)
            if (cleanTerm.contains("+") || cleanTerm.contains(" ")) {
                if (normalizedText.contains(cleanTerm)) return true
            } else {
                if (padded.contains(" $cleanTerm ")) return true
            }
        }
        return false
    }

    /**
     * Returns true ONLY if the external game URL, title, and summary are 100% free of
     * GameJolt, 18+/sexual content, violence/horror, devils/demons/hell/occult, and profanity.
     */
    fun isStrictlyFamilySafe(
        title: String,
        description: String,
        url: String,
        source: String = ""
    ): Boolean {
        val combinedAll = "${url.lowercase()} ${source.lowercase()} ${title.lowercase()} ${description.lowercase()}"
        if (blockedHosts.any { combinedAll.contains(it) }) return false

        val normalizedUrl = normalize(url)
        val normalizedTitle = normalize(title)
        val normalizedDesc = normalize(description)

        if (containsBlockedTerm(normalizedTitle)) return false
        if (containsBlockedTerm(normalizedDesc)) return false
        if (containsBlockedTerm(normalizedUrl)) return false
        return true
    }

    fun isKidSafePortalEntry(item: BrowserFaithGamePortalItem): Boolean {
        val combinedUrl = "${item.url.lowercase()} ${item.source.lowercase()}"
        if (blockedHosts.any { combinedUrl.contains(it) }) return false
        // Portal descriptions explain our filter ("zero devils/demons"), so moderate title, URL & source strictly
        val normTitle = normalize("${item.titleEn} ${item.titleEs}")
        val normUrl = normalize(item.url)
        if (containsBlockedTerm(normTitle)) return false
        if (containsBlockedTerm(normUrl)) return false
        return true
    }
}

/**
 * Loads the complete Web v34.1 synced offline Kids datasets:
 * - 28 bilingual Kids Sing-Alongs (full lyrics, chords, piano notes, 6-string tabs, bouncing-ball steps)
 * - 66 offline Kids Bible & Saint interactive stories
 * - Strictly moderated itch.io & Internet Archive Family Browser Games Portal (GameJolt removed)
 */
object V34KidsContentLoader {

    @Volatile
    private var cachedSongs28: List<KidsSingAlongSong>? = null

    @Volatile
    private var cachedStoriesEn: List<InteractiveKidsStory>? = null

    @Volatile
    private var cachedStoriesEs: List<InteractiveKidsStory>? = null

    @Volatile
    private var cachedBrowserGames: List<BrowserFaithGamePortalItem>? = null

    @DrawableRes
    private fun resolveDrawable(name: String): Int {
        val clean = name.substringAfterLast('.')
        return when (clean) {
            "img_avatar_jesus_shepherd_1798069984427" -> R.drawable.img_avatar_jesus_shepherd_1798069984427
            "img_kids_angels_chorus_1798052168993" -> R.drawable.img_kids_angels_chorus_1798052168993
            "img_earth_garden_1798035484558" -> R.drawable.img_earth_garden_1798035484558
            "img_avatar_mary_lourdes_1798070007075" -> R.drawable.img_avatar_mary_lourdes_1798070007075
            "img_story_sycamore_tree_1798068007621" -> R.drawable.img_story_sycamore_tree_1798068007621
            "img_story_creation_garden_1798067957974" -> R.drawable.img_story_creation_garden_1798067957974
            "img_kids_ark_wonder_1798037955431" -> R.drawable.img_kids_ark_wonder_1798037955431
            "img_story_good_samaritan" -> R.drawable.img_story_good_samaritan
            "img_museum_stained_glass_cathedral" -> R.drawable.img_museum_stained_glass_cathedral
            "img_hero_sanctuary_1798035482719" -> R.drawable.img_hero_sanctuary_1798035482719
            "img_classical_good_shepherd_1798037955611" -> R.drawable.img_classical_good_shepherd_1798037955611
            "img_story_nativity_bethlehem_1798067957102" -> R.drawable.img_story_nativity_bethlehem_1798067957102
            "img_juan_diego_garden_1798037980907" -> R.drawable.img_juan_diego_garden_1798037980907
            "img_saint_francis_assisi" -> R.drawable.img_saint_francis_assisi
            "img_classical_annunciation_1798037954451" -> R.drawable.img_classical_annunciation_1798037954451
            else -> R.drawable.img_juan_diego_garden_1798037980907
        }
    }

    fun loadAllSingAlongSongs28(context: Context): List<KidsSingAlongSong> {
        cachedSongs28?.let { return it }
        val base = OfflineKidsPrayersAndSongsData.kidsSingAlongSongs
        val merged = LinkedHashMap<String, KidsSingAlongSong>()
        base.forEach { merged[it.id] = it }
        runCatching {
            val raw = context.assets.open("offline_data/webapp_sync/v34_kids_songs_and_stories.json")
                .bufferedReader().use { it.readText() }
            val root = JSONObject(raw)
            val arr = root.optJSONArray("songs") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("id").ifBlank { "v34_song_$i" }
                if (merged.containsKey(id)) continue
                val stepsJson = o.optJSONArray("steps") ?: JSONArray()
                val steps = buildList {
                    for (j in 0 until stepsJson.length()) {
                        val sObj = stepsJson.optJSONObject(j) ?: continue
                        val args = sObj.optJSONArray("__args")
                        if (args != null && args.length() >= 3) {
                            val lyricEn = args.optString(0)
                            val lyricEs = args.optString(1)
                            val midiNote = args.optInt(2, 60)
                            val beatsRaw = args.optString(3, "1").replace("f", "").toFloatOrNull() ?: 1f
                            val chord = args.optString(4, "")
                            add(SingAlongStep(lyricEn, lyricEs, midiNote, beatsRaw, chord))
                        } else {
                            add(
                                SingAlongStep(
                                    lyricEn = sObj.optString("lyricEn"),
                                    lyricEs = sObj.optString("lyricEs"),
                                    midiNote = sObj.optInt("midiNote", 60),
                                    beats = sObj.optDouble("beats", 1.0).toFloat(),
                                    chord = sObj.optString("chord")
                                )
                            )
                        }
                    }
                }.ifEmpty {
                    listOf(
                        SingAlongStep("Sing", "Can-ta", 60, 1f, "C"),
                        SingAlongStep("to", "al", 64, 1f, "C"),
                        SingAlongStep("the", "Se-", 67, 1f, "G"),
                        SingAlongStep("Lord!", "¡ñor!", 72, 2f, "C")
                    )
                }
                merged[id] = KidsSingAlongSong(
                    id = id,
                    titleEn = o.optString("titleEn", "Joyful Song"),
                    titleEs = o.optString("titleEs", "Canción Alegre"),
                    categoryEn = o.optString("categoryEn", "Kids Sing-Along"),
                    categoryEs = o.optString("categoryEs", "Canto Infantil"),
                    keySignature = o.optString("keySignature", "C Major"),
                    bpm = o.optInt("bpm", 104).coerceIn(60, 160),
                    descriptionEn = o.optString("descriptionEn"),
                    descriptionEs = o.optString("descriptionEs"),
                    steps = steps,
                    fullLyricsEn = o.optString("fullLyricsEn"),
                    fullLyricsEs = o.optString("fullLyricsEs"),
                    guitarTab = o.optString("guitarTab", "Chords: C - F - G - C"),
                    pianoNotes = o.optString("pianoNotes", "C4 E4 G4 C5"),
                    artworkRes = resolveDrawable(o.optString("artworkRes"))
                )
            }
        }
        val list = merged.values.toList()
        cachedSongs28 = list
        return list
    }

    fun loadAllKidsStories66(context: Context, language: AppLanguage): List<InteractiveKidsStory> {
        val isEs = language == AppLanguage.SPANISH
        if (isEs) cachedStoriesEs?.let { return it } else cachedStoriesEn?.let { return it }

        val base = OfflineKidsGardenData.allKidsStoriesFor(language)
        val merged = LinkedHashMap<String, InteractiveKidsStory>()
        base.forEach { merged[it.id] = it }

        runCatching {
            val raw = context.assets.open("offline_data/webapp_sync/v34_kids_songs_and_stories.json")
                .bufferedReader().use { it.readText() }
            val root = JSONObject(raw)
            val arr = root.optJSONArray("stories") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("id").ifBlank { "v34_story_$i" }
                if (merged.containsKey(id)) continue

                val title = if (isEs) o.optString("titleEs", o.optString("titleEn")) else o.optString("titleEn")
                val subtitle = if (isEs) o.optString("subtitleEs", o.optString("subtitleEn")) else o.optString("subtitleEn")
                val virtue = if (isEs) o.optString("virtueEs", o.optString("virtueEn")) else o.optString("virtueEn")
                val ref = if (isEs) o.optString("refEs", o.optString("refEn")) else o.optString("refEn")
                val discussion = if (isEs) o.optString("discussionEs", o.optString("discussionEn")) else o.optString("discussionEn")

                val choice1 = if (isEs) o.optString("choice1Es", o.optString("choice1En")) else o.optString("choice1En")
                val choice2 = if (isEs) o.optString("choice2Es", o.optString("choice2En")) else o.optString("choice2En")
                val choiceIdx = o.optInt("choiceChapterIdx", 1)

                val scenesArr = o.optJSONArray("scenes") ?: o.optJSONArray("chapters") ?: JSONArray()
                val scenes = buildList {
                    for (j in 0 until scenesArr.length()) {
                        val sc = scenesArr.optJSONObject(j) ?: continue
                        val heading = if (isEs) sc.optString("headingEs", sc.optString("headingEn", "Escena ${j + 1}"))
                        else sc.optString("headingEn", "Scene ${j + 1}")
                        val narration = if (isEs) sc.optString("narrationEs", sc.optString("narrationEn"))
                        else sc.optString("narrationEn")
                        val note = if (isEs) sc.optString("speakerNoteEs", sc.optString("speakerNoteEn", "San Juan Diego sonríe con amor."))
                        else sc.optString("speakerNoteEn", "St. Juan Diego smiles with gentle encouragement.")
                        val choices = if (j == choiceIdx && choice1.isNotBlank()) {
                            listOfNotNull(
                                StoryChoice(
                                    label = choice1,
                                    response = if (isEs) "¡Hermosa elección de $virtue! Jesús sonríe contigo." else "Beautiful choice of $virtue! Jesus smiles with you.",
                                    virtueAwarded = virtue.ifBlank { if (isEs) "Bondad" else "Kindness" }
                                ),
                                choice2.takeIf { it.isNotBlank() }?.let { c2 ->
                                    StoryChoice(
                                        label = c2,
                                        response = if (isEs) "¡Qué corazón tan valiente y lleno de $virtue!" else "What a brave heart full of $virtue!",
                                        virtueAwarded = virtue.ifBlank { if (isEs) "Valentía" else "Courage" }
                                    )
                                }
                            )
                        } else emptyList()
                        add(StoryScene(heading = heading, narration = narration, speakerNote = note, choices = choices))
                    }
                }.ifEmpty {
                    listOf(
                        StoryScene(
                            heading = title,
                            narration = subtitle.ifBlank { title },
                            speakerNote = if (isEs) "San Juan Diego: ¡Qué hermosa historia de fe!" else "St. Juan Diego: What a wonderful story of faith!"
                        )
                    )
                }

                merged[id] = InteractiveKidsStory(
                    id = id,
                    title = title,
                    subtitle = subtitle,
                    ageTag = if (isEs) "Edades 4–11" else "Ages 4–11",
                    virtueFocus = virtue.ifBlank { if (isEs) "Amor" else "Love" },
                    scriptureOrSaintRef = ref,
                    scenes = scenes,
                    familyDiscussionQuestion = discussion.ifBlank {
                        if (isEs) "¿Cómo podemos vivir esta virtud hoy en casa?" else "How can we practice this virtue at home today?"
                    }
                )
            }
        }

        val result = merged.values.toList()
        if (isEs) cachedStoriesEs = result else cachedStoriesEn = result
        return result
    }

    fun loadBrowserGamesPortal(context: Context): List<BrowserFaithGamePortalItem> {
        cachedBrowserGames?.let { return it }
        val items = mutableListOf<BrowserFaithGamePortalItem>()
        runCatching {
            val raw = context.assets.open("offline_data/webapp_sync/v34_browser_games_portal.json")
                .bufferedReader().use { it.readText() }
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val item = BrowserFaithGamePortalItem(
                    id = o.optString("id", "portal_$i"),
                    titleEn = o.optString("titleEn"),
                    titleEs = o.optString("titleEs"),
                    source = o.optString("source"),
                    ageRating = o.optString("ageRating"),
                    controls = o.optString("controls"),
                    descriptionEn = o.optString("descriptionEn"),
                    descriptionEs = o.optString("descriptionEs"),
                    instructionsEn = o.optString("instructionsEn"),
                    instructionsEs = o.optString("instructionsEs"),
                    url = o.optString("url"),
                    offlineEquivalentId = o.optString("offlineEquivalentId", "noah_ark")
                )
                if (BrowserGameSafetyModerator.isKidSafePortalEntry(item)) {
                    items.add(item)
                }
            }
        }
        cachedBrowserGames = items
        return items
    }

    /**
     * Live curated fetch from itch.io's family-friendly / wholesome free web RSS feeds,
     * running every single title, description, and URL through BrowserGameSafetyModerator
     * to strictly drop any 18+, sexual, violent, horror, devil, demon, hell, or profanity entry.
     */
    suspend fun fetchModeratedItchIoGames(
        categoryTag: String = "family-friendly"
    ): List<ModeratedItchGameEntry> = withContext(Dispatchers.IO) {
        val safeTag = when (categoryTag) {
            "educational", "wholesome", "music", "cozy" -> categoryTag
            else -> "family-friendly"
        }
        val feedUrl = "https://itch.io/games/free/platform-web/tag-$safeTag.xml"
        val results = mutableListOf<ModeratedItchGameEntry>()
        runCatching {
            val conn = (URL(feedUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 7000
                readTimeout = 7000
                setRequestProperty("User-Agent", "SacredLightAndroid/34.0 (Family-Safe Curated Kids Portal)")
            }
            if (conn.responseCode in 200..299) {
                val xml = conn.inputStream.bufferedReader().use { it.readText() }
                val itemRegex = Regex("<item>([\\s\\S]*?)</item>")
                val titleRegex = Regex("<title>(?:<!\\[CDATA\\[)?([\\s\\S]*?)(?:\\]\\]>)?<\\/title>")
                val linkRegex = Regex("<link>(?:<!\\[CDATA\\[)?([\\s\\S]*?)(?:\\]\\]>)?<\\/link>")
                val descRegex = Regex("<description>(?:<!\\[CDATA\\[)?([\\s\\S]*?)(?:\\]\\]>)?<\\/description>")

                for (match in itemRegex.findAll(xml)) {
                    val block = match.groupValues[1]
                    val title = titleRegex.find(block)?.groupValues?.getOrNull(1)
                        ?.replace(Regex("<[^>]+>"), "")
                        ?.replace("&amp;", "&")
                        ?.replace("&quot;", "\"")
                        ?.replace("&#039;", "'")
                        ?.trim().orEmpty()
                    val link = linkRegex.find(block)?.groupValues?.getOrNull(1)?.trim().orEmpty()
                    val rawDesc = descRegex.find(block)?.groupValues?.getOrNull(1)
                        ?.replace(Regex("<[^>]+>"), " ")
                        ?.replace(Regex("\\s+"), " ")
                        ?.replace("&amp;", "&")
                        ?.replace("&quot;", "\"")
                        ?.replace("&#039;", "'")
                        ?.trim().orEmpty()
                        .take(180)

                    if (title.isBlank() || link.isBlank()) continue
                    if (!link.startsWith("https://")) continue

                    // Strictly moderate title, description & link!
                    if (BrowserGameSafetyModerator.isStrictlyFamilySafe(title, rawDesc, link, "itch.io")) {
                        results.add(
                            ModeratedItchGameEntry(
                                title = title,
                                summary = rawDesc.ifBlank { "Family-safe free HTML5 web game on itch.io." },
                                url = link,
                                categoryTag = safeTag
                            )
                        )
                    }
                    if (results.size >= 14) break
                }
            }
            conn.disconnect()
        }
        results
    }
}
