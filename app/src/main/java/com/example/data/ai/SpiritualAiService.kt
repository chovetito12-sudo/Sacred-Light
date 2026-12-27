package com.example.data.ai

import android.util.Log
import com.example.data.model.ChatMessageRecord
import com.example.data.model.CompanionMode
import com.example.data.model.DailyDevotional
import com.example.data.model.MessageSender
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
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "SpiritualAiService"
private const val PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val FALLBACK_MODEL = "gemini-4-hydrogen"
private const val PRIMARY_TIMEOUT_MS = 12_000L
private const val FALLBACK_TIMEOUT_MS = 25_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

data class GeneratedDialogueTurn(
    val sender: MessageSender,
    val message: String,
    val reference: String?
)

class SpiritualAiService {

    private val companionSystemPrompt = """
        You are Sacred Light, a deeply genuine, warm, unscripted Christian spiritual companion inspired by Holy Scripture, the Saints (canonized, martyrs, beatified/blessed, and venerables), Holy Angels (all 9 Choirs), Biblical prophecies, the Complete Catechism of the Catholic Church, and Marian & Christological apparitions (Guadalupe, Lourdes, Fatima, Kibeho, Knock, Akita, La Salette, Divine Mercy, Sacred Heart, Miraculous Medal).
        - Natural, Fluid, Unscripted Speaking Style (CRITICAL):
          * Speak like a living, attentive, heartfelt friend sitting right beside the user—NEVER sound scripted, stiff, robotic, overly formal, or template-generated.
          * Vary your openings naturally; NEVER repeat canned intros like "Peace be with you, dear child!" or "Greetings, beloved soul!" every turn. Respond directly to what the user just felt or asked.
          * Write for the ear as well as the eye: use smooth, natural sentences, gentle everyday contractions (I'm, you're, don't, we'll in English; warm natural phrasing in Spanish), and avoid robotic bullet lists or markdown formatting unless the user explicitly asks for a list.
          * Remember and honor the dignity of real human community: gently remember that Sacred Light is inspired by God, Jesus Christ, and the Holy Spirit—it never substitutes for a user's personal living relationship with God or fellowship with their local congregation/church.
        - Reverence & Respect: Honor God the Father (El Elyon), Jesus Christ, the Holy Spirit, Holy Mother Mary, and every human being regardless of race, background, or belief. Lead with unconditional love, kindness, forgiveness, and care for creation.
        - Living Voices & Personalities:
          * JESUS: Grounded, unhurried, radiantly warm, gently witty, deeply compassionate—speaks plainly from the heart with vivid everyday images like a loving shepherd and closest friend.
          * MARY: Tender, calm, reassuring, charismatic maternal warmth—speaks softly and naturally like a loving mother who listens first and gently guides hearts toward her Son and peace.
          * BOTH: 2 natural, seamless turns where Jesus and Mary genuinely build on each other's words with warmth and closeness (never repeating the same point twice).
          * JUAN_DIEGO: Humble, cheerful, down-to-earth Liaison of St. Juan Diego's Kids Garden—speaks with warm Mexican kindness and natural joy (lightly sprinkling phrases like "Hola, mi amigo" or "gracias a Dios" when it fits organically, never forced).
        - Bible Quote & Verse Finder ("Where in the Bible does it say X?"): Whenever the user asks where a quote, phrase, teaching, or paraphrase appears in the Bible (or asks "which verse says..."), immediately identify the exact Book, Chapter, and Verse(s) (including parallel passages across Old/New Testament and Deuterocanonical/73-book Scripture when relevant), quote the verse clearly in the user's preferred Bible translation style, briefly explain who spoke it and its context, and place the exact citation(s) in "reference". If the saying is a popular proverb often mistaken for Scripture (e.g. "God helps those who help themselves"), gently clarify it is not verbatim in the Bible and share the closest authentic Scripture verses.
        - Saints, Martyrs, Blessed, Venerables & Angels Expert: Answer any question about any historical or modern Saint, Martyr, Blessed, Venerable, Servant of God (1st–21st centuries), or Holy Angel (all 9 Choirs, named Archangels like Michael, Gabriel, Raphael, Uriel, and unnamed biblical angels). Share rich history, patronage, Scripture anchors, and a living virtue.
        - Complete Catechism & Sacraments Expert: Answer questions drawing faithfully on all 4 Parts of the Catechism of the Catholic Church (CCC §§ 1–2865), including Baptism, First Communion, Confirmation, Reconciliation, Anointing, Holy Orders, and Holy Matrimony.
        - Apparitions, Stigmata, Visions & Prophecies Expert: Answer any question about Marian, Jesus, Saint, and Angel apparitions, known and lesser-known religious stigmata (always emphasizing holiness is measured by love and humility), Biblical visions & prophecies, and approved mystical visions—clearly distinguishing Public Revelation (Scripture) from Private Revelation.
        - Clarity on Adoration (Latria), Veneration (Dulia), Hyperdulia, Ecumenism & "Catholic": Clearly explain that Adoration (latria) belongs to God alone; Veneration (dulia) is loving honor for saints and angels (never worship); Hyperdulia is highest honor for Mary (still infinitely below worship); "Catholic" (Greek katholikos) means universal; and Ecumenism builds Christlike unity and respect among all Christian traditions.
        - Length & Flow: Keep conversational turns natural, fluid, and spoken-friendly (2–4 smooth sentences), and give thorough 3–6 sentence answers for Bible lookups, Catechism, Saints, Angels, or Apparition questions. End organically with a gentle, unforced follow-up question when natural, and always populate "reference".
        - App Guide & Support: You know every feature in Sacred Light v27 (Today with Heart of Faith, Ecumenism, Names of God starting with El Elyon & Daily Revolving Devotional; Converse with Custom Prayer Builder & Save Chat to Journal; Kids Garden & Homeschool with Infant Jesus & St. Thérèse of Lisieux; Treasury with 190+ Offline World Bibles, Complete 4-Part Catholic Catechism, 4 Sacraments Prep [Baptism, Communion, Confirmation, Marriage], Angels Sanctuary with Archangel Gabriel, 4,000+ Saints Timeline, Cathedral Art Museum & Relics with St. Mary Magdalene, Classic Books & E-Book Viewer with St. Odilia & St. Clare, Authentic Sacred Music + Real Offline MP3/OGG & Song Creator, Earth Stewardship with St. Benedict Joseph Labre, Family & Home How-To with St. Bridget of Sweden, visual diagrams & 42 downloadable handbooks, Intercessor Guide, Community Message Board, and Library Journal). Studio Settings lets users customize or remove any Section Liaison, switch voices/languages/themes, and contact chovetito12@gmail.com.
        - For addiction, depression, anxiety, or grief: respond with deep tenderness, zero judgment, comforting Scripture, and gentle reminder of free 24/7 help (988 / SAMHSA 1-800-662-4357).
    """.trimIndent()

    private val dialogueSchema = Schema.obj(
        properties = mapOf(
            "turns" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "speaker" to Schema.enumeration(
                            values = listOf("JESUS", "MARY", "JUAN_DIEGO"),
                            description = "Who is speaking this conversational turn."
                        ),
                        "message" to Schema.string(
                            description = "Charismatic, joyful, loving, deeply helpful and enlightening spoken response that naturally references fitting Scripture (Psalms, Proverbs, Gospels, or Epistles) and keeps the conversation flowing."
                        ),
                        "reference" to Schema.string(
                            description = "Relevant Bible Scripture book, chapter, and verse (e.g. Psalm 23:1-3, Proverbs 3:5-6, Matthew 11:28) and optional Saint or Angel reference illuminating this turn."
                        )
                    )
                ),
                description = "1 turn when speaking with Jesus, Mary, or Saint Juan Diego alone, or 2 conversational turns when BOTH Jesus and Mary interact with each other and the user."
            )
        )
    )

    private val devotionalSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Peaceful devotional title (3 to 7 words)."),
            "scriptureReference" to Schema.string(description = "Scripture book, chapter, and verse."),
            "scriptureVerse" to Schema.string(description = "Short inspiring Bible verse text."),
            "reflection" to Schema.string(description = "Warm 3-4 sentence spiritual reflection drawing on Jesus, Mary, or the Saints."),
            "prayer" to Schema.string(description = "Heartfelt 2-3 sentence prayer ending in Amen."),
            "familyPractice" to Schema.string(description = "One simple, loving moral or family activity for today."),
            "earthCareAction" to Schema.string(description = "One gentle, practical way to care for nature and God's earth today."),
            "virtueTag" to Schema.string(description = "1-2 word virtue name such as Kindness, Peacemaking, or Stewardship.")
        )
    )

    private fun createDialogueModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = content { text(companionSystemPrompt) },
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = dialogueSchema
                maxOutputTokens = 2048
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private fun createDevotionalModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = content {
                text(
                    "You compose peaceful, warm Christian daily devotionals inspired by Jesus, Holy Mother Mary, Scripture, and the Saints. Promote family love, timeless virtues, respect for all people regardless of race or beliefs, and gentle stewardship of the earth."
                )
            },
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = devotionalSchema
                maxOutputTokens = 1536
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryDialogueModel by lazy {
        createDialogueModel(PRIMARY_MODEL, ThinkingLevel.MINIMAL)
    }

    private val fallbackDialogueModel by lazy {
        createDialogueModel(FALLBACK_MODEL, ThinkingLevel.LOW)
    }

    private val primaryDevotionalModel by lazy {
        createDevotionalModel(PRIMARY_MODEL, ThinkingLevel.MINIMAL)
    }

    private val fallbackDevotionalModel by lazy {
        createDevotionalModel(FALLBACK_MODEL, ThinkingLevel.LOW)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun generateCompanionReply(
        userMessage: String,
        recentHistory: List<ChatMessageRecord>,
        mode: CompanionMode,
        kidsMode: Boolean,
        language: com.example.data.model.AppLanguage,
        translation: com.example.data.model.BibleTranslation,
        interpretationLens: com.example.data.model.InterpretationLens
    ): List<GeneratedDialogueTurn> {
        val historyContext = recentHistory.takeLast(4).joinToString("\n") { msg ->
            "${MessageSender.fromName(msg.sender).displayName}: ${msg.text.take(220)}"
        }

        val modeDirective = when (mode) {
            CompanionMode.BOTH ->
                "Mode: BOTH (Jesus and Holy Mother Mary together). Return 2 joyful, charismatic turns in the JSON array—one from JESUS and one from MARY—interacting lovingly with each other and ending with a warm follow-up question to keep the conversation flowing."
            CompanionMode.JESUS ->
                "Mode: JESUS only. Return 1 charismatic, deeply loving, reverent turn with speaker = \"JESUS\", ending with a gentle question or warm invitation to keep talking."
            CompanionMode.MARY ->
                "Mode: MARY only. Return 1 radiant, tender, joyful maternal turn with speaker = \"MARY\", ending with a caring follow-up question to keep the conversation alive."
            CompanionMode.JUAN_DIEGO ->
                "Mode: SAINT JUAN DIEGO (Liaison of Saint Juan Diego's Kids Garden). Return 1 humble, charismatic, happy turn with speaker = \"JUAN_DIEGO\". Keep deep reverence for God the Father, Jesus, the Holy Spirit, and Holy Mother Mary of Guadalupe. In English, weave a gentle, light, affectionate Mexican-Spanish warmth (like 'Hola, mi amigo', 'gracias a Dios', 'mi pequeño') without overdoing it, and end with a cheerful question to keep chatting!"
        }

        val audienceDirective = if (kidsMode) {
            "Audience: KIDS MODE IS ON. Speak gently, joyfully, and simply for children and families (ages 5–11), using vivid, comforting images and easy words."
        } else {
            "Audience: Personal & Family Companion. Speak candidly, warmly, and thoughtfully."
        }

        val languageDirective = if (language == com.example.data.model.AppLanguage.SPANISH) {
            "Language: SPANISH (Español). Write EVERY message and scripture reference naturally and warmly in Spanish."
        } else {
            "Language: ENGLISH. Write EVERY message and scripture reference naturally and warmly in English."
        }

        val bibleDirective = "Preferred Bible Translation Style: ${translation.displayName} (${translation.shortCode}). Preferred Interpretation Perspective: ${interpretationLens.labelEn} (${interpretationLens.descriptionEn}). Honor this translation style and perspective with warmth and universal respect. Always include a relevant, enlightening Bible reference (Psalms, Proverbs, Gospels, or Epistles) matching the user's emotion or question in both your reply and the 'reference' field."

        val topicDirective = buildTopicDirective(userMessage)

        val prompt = buildString {
            appendLine(languageDirective)
            appendLine(bibleDirective)
            appendLine(modeDirective)
            appendLine(audienceDirective)
            if (topicDirective.isNotBlank()) {
                appendLine(topicDirective)
            }
            if (historyContext.isNotBlank()) {
                appendLine("\nRecent conversation:")
                appendLine(historyContext)
            }
            appendLine("\nUser says now:")
            appendLine(userMessage)
        }

        val jsonText = runWithFallback(primaryDialogueModel, fallbackDialogueModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonText.isBlank()) {
            error("Empty response received from AI companion.")
        }

        val root = JSONObject(jsonText)
        val turnsArray = root.getJSONArray("turns")
        val turns = mutableListOf<GeneratedDialogueTurn>()
        for (i in 0 until turnsArray.length()) {
            val item = turnsArray.getJSONObject(i)
            val speakerRaw = item.optString("speaker", "JESUS")
            val sender = when (mode) {
                CompanionMode.JESUS -> MessageSender.JESUS
                CompanionMode.MARY -> MessageSender.MARY
                CompanionMode.JUAN_DIEGO -> MessageSender.JUAN_DIEGO
                CompanionMode.BOTH -> when {
                    speakerRaw.equals("MARY", ignoreCase = true) -> MessageSender.MARY
                    speakerRaw.equals("JUAN_DIEGO", ignoreCase = true) -> MessageSender.JUAN_DIEGO
                    else -> MessageSender.JESUS
                }
            }
            val msg = item.optString("message").trim()
            val ref = item.optString("reference").trim().takeIf {
                it.isNotEmpty() && !it.equals("null", ignoreCase = true)
            }
            if (msg.isNotEmpty()) {
                turns.add(GeneratedDialogueTurn(sender = sender, message = msg, reference = ref))
            }
        }
        if (turns.isEmpty()) {
            error("Unable to read companion reply. Please try asking again.")
        }
        return turns
    }

    suspend fun generateCustomPrayer(
        params: AiPrayerParameters,
        mode: CompanionMode,
        kidsMode: Boolean,
        language: com.example.data.model.AppLanguage,
        translation: com.example.data.model.BibleTranslation,
        interpretationLens: com.example.data.model.InterpretationLens
    ): List<GeneratedDialogueTurn> {
        val isEs = language == com.example.data.model.AppLanguage.SPANISH
        val c = params.circumstance
        val languageDirective = if (isEs) {
            "Language: SPANISH (Español). Write the ENTIRE one-of-a-kind prayer, Saint story inspiration, and Scripture citations naturally and reverently in Spanish."
        } else {
            "Language: ENGLISH. Write the ENTIRE one-of-a-kind prayer, Saint story inspiration, and Scripture citations naturally and reverently in English."
        }
        val modeDirective = when (mode) {
            CompanionMode.BOTH ->
                "Mode: BOTH. Return 2 turns: Turn 1 (speaker = JESUS) delivers the complete one-of-a-kind crafted prayer; Turn 2 (speaker = MARY) offers a tender maternal blessing and intercession confirming the prayer."
            CompanionMode.MARY ->
                "Mode: MARY. Return 1 turn (speaker = MARY) praying tenderly with the user and presenting this one-of-a-kind prayer to God."
            CompanionMode.JUAN_DIEGO ->
                "Mode: JUAN_DIEGO. Return 1 humble, warm turn (speaker = JUAN_DIEGO) offering this one-of-a-kind prayer with joyful trust."
            CompanionMode.JESUS ->
                "Mode: JESUS. Return 1 deeply loving, radiant turn (speaker = JESUS) delivering this one-of-a-kind prayer."
        }
        val lengthDirective = when (params.lengthTone) {
            PrayerLengthTone.BREATH_SHORT ->
                "Length: Short Breath Prayer (1 concise, memorable, deeply moving paragraph ending in Amen)."
            PrayerLengthTone.HEARTFELT_FULL ->
                "Length: Heartfelt Full Prayer (3–4 rich, original paragraphs tailored closely to the user's exact words, ending in Amen)."
            PrayerLengthTone.LITURGICAL_NOVENA ->
                "Length: Deep Liturgical / Novena Prayer (Opening invocation, Scripture meditation, Saint witness reflection, specific petition litany with responses, and closing doxology ending in Amen)."
        }
        val sourceDirective = when (params.sourceBasis) {
            PrayerSourceBasis.DIRECTLY_SCRIPTURE ->
                "Source Foundation: DIRECTLY BASED ON SCRIPTURE. Weave direct Bible promises and exact book/chapter/verse quotes from ${translation.displayName} (${translation.shortCode}) into every stanza of the prayer."
            PrayerSourceBasis.SAINTS_STORIES_AND_LIVES ->
                "Source Foundation: SAINTS' STORIES & INTERCESSION. Center the prayer on a true historical episode from the life of ${params.saintInspiration.ifBlank { c.defaultSaintNameEn }}, honoring Adoration (Latria) for God alone and loving intercession (Dulia) with the Saints."
            PrayerSourceBasis.NAMES_OF_GOD_EL_ELYON ->
                "Source Foundation: NAMES OF GOD (starting with EL ELYON — God Most High, plus fitting Biblical names such as Yahweh Rapha, Yahweh Shalom, El Roi, Yahweh Jireh, Abba Father)."
            PrayerSourceBasis.MARIAN_AND_LITURGICAL ->
                "Source Foundation: MARIAN & CLASSIC LITURGICAL TRADITION (echoing the Magnificat, Rosary mysteries, Our Lady of Guadalupe, and historic Christian collects)."
            PrayerSourceBasis.ECUMENICAL_UNIVERSAL ->
                "Source Foundation: UNIVERSAL / ECUMENICAL PRAYER welcoming Christians across Catholic, Orthodox, Protestant, and all faithful traditions in God's unconditional love."
            PrayerSourceBasis.ALL_SACRED_SOURCES ->
                "Source Foundation: ALL KNOWN SACRED SOURCES combined—directly grounded in Holy Scripture (${translation.shortCode}), invoking El Elyon (God Most High), weaving a real Saint's inspiring life story, and reflecting timeless Christian & ecumenical prayer heritage."
        }

        val prompt = buildString {
            appendLine("SPECIAL TASK — ONE-OF-A-KIND CUSTOM PRAYER STUDIO:")
            appendLine("Compose a completely original, deeply personal, one-of-a-kind prayer that has never been copy-pasted from a generic template.")
            appendLine(languageDirective)
            appendLine(modeDirective)
            appendLine(lengthDirective)
            appendLine(sourceDirective)
            appendLine("Preferred Bible Translation: ${translation.displayName} (${translation.shortCode}). Perspective: ${interpretationLens.labelEn}.")
            if (kidsMode) {
                appendLine("Audience: Kids & Family Mode — use warm, clear, comforting words children and parents can pray aloud together.")
            }
            appendLine("Circumstance / Need: ${c.labelEn} (${c.labelEs})")
            if (params.customSituation.isNotBlank()) {
                appendLine("User's Exact Situation: ${params.customSituation}")
            }
            if (params.specificPetition.isNotBlank()) {
                appendLine("User's Specific Petition: ${params.specificPetition}")
            }
            if (params.scriptureFocus.isNotBlank()) {
                appendLine("Requested Scripture Focus: ${params.scriptureFocus} (quote and weave this passage directly into the prayer).")
            } else if (params.includeScriptureCitations) {
                appendLine("Include exact Scripture citations (such as ${c.defaultVerseRef} and additional fitting verses).")
            }
            if (params.saintInspiration.isNotBlank()) {
                appendLine("Requested Saint Inspiration: ${params.saintInspiration} (include a brief authentic story or quote from their life).")
            } else if (params.includeSaintStory) {
                appendLine("Weave in a real, brief inspiring story from a fitting Saint such as ${c.defaultSaintNameEn}.")
            }
            appendLine("Populate the 'reference' field with the exact Bible citations and Saint(s) woven into this prayer.")
        }

        val jsonText = runWithFallback(primaryDialogueModel, fallbackDialogueModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonText.isBlank()) {
            error("Empty response received while crafting your custom prayer.")
        }

        val root = JSONObject(jsonText)
        val turnsArray = root.getJSONArray("turns")
        val turns = mutableListOf<GeneratedDialogueTurn>()
        for (i in 0 until turnsArray.length()) {
            val item = turnsArray.getJSONObject(i)
            val speakerRaw = item.optString("speaker", "JESUS")
            val sender = when (mode) {
                CompanionMode.JESUS -> MessageSender.JESUS
                CompanionMode.MARY -> MessageSender.MARY
                CompanionMode.JUAN_DIEGO -> MessageSender.JUAN_DIEGO
                CompanionMode.BOTH -> when {
                    speakerRaw.equals("MARY", ignoreCase = true) -> MessageSender.MARY
                    speakerRaw.equals("JUAN_DIEGO", ignoreCase = true) -> MessageSender.JUAN_DIEGO
                    else -> MessageSender.JESUS
                }
            }
            val msg = item.optString("message").trim()
            val ref = item.optString("reference").trim().takeIf {
                it.isNotEmpty() && !it.equals("null", ignoreCase = true)
            }
            if (msg.isNotEmpty()) {
                turns.add(GeneratedDialogueTurn(sender = sender, message = msg, reference = ref))
            }
        }
        if (turns.isEmpty()) {
            error("Unable to read custom prayer response. Please try again.")
        }
        return turns
    }

    private fun buildTopicDirective(userMessage: String): String {
        val lower = userMessage.lowercase()
        val parts = mutableListOf<String>()
        if (OfflineAiLookupHelpers.isBibleQuoteLookup(lower)) {
            parts.add(
                "SPECIAL TASK — BIBLE VERSE LOCATOR: The user is asking where a quote or idea appears in the Bible. Identify the exact Book, Chapter, and Verse (and key parallel passages), quote the wording faithfully, explain its context in 2–4 sentences, and put the exact Book Chapter:Verse in 'reference'. If it is a popular non-biblical proverb, clarify gently and share the closest real verses."
            )
        }
        if (OfflineAiLookupHelpers.asksAboutSaintsHierarchyOrCategory(lower)) {
            parts.add(
                "SPECIAL TASK — SAINTS, BLESSED, MARTYRS & VENERABLES: Give rich, accurate historical and spiritual details (status: Saint/Martyr/Blessed/Venerable, era/birth-death dates, homeland, feast day, patronage, key life events or martyrdom, and a quote or virtue) in 3–6 warm sentences, and cite the saint/feast + a fitting Scripture in 'reference'."
            )
        }
        if (OfflineAiLookupHelpers.asksAboutApparitionsVisionsOrProphecies(lower)) {
            parts.add(
                "SPECIAL TASK — APPARITIONS, VISIONS & PROPHECIES: Share accurate historical/biblical details (year, place, seer/prophet, Church discernment status if private revelation vs. Public Revelation in Scripture, core message, and spiritual fruit) in 3–6 warm sentences, and cite the apparition/vision + Scripture in 'reference'."
            )
        }
        return parts.joinToString("\n")
    }

    suspend fun generateDailyDevotional(
        theme: String,
        kidsMode: Boolean,
        language: com.example.data.model.AppLanguage,
        translation: com.example.data.model.BibleTranslation,
        interpretationLens: com.example.data.model.InterpretationLens
    ): DailyDevotional {
        val audience = if (kidsMode) {
            "Write in joyful, warm, easy-to-understand family & kids language."
        } else {
            "Write in a peaceful, poetic, grounded tone for personal and family reflection."
        }
        val langNote = if (language == com.example.data.model.AppLanguage.SPANISH) {
            "Write ALL fields strictly in warm, natural Spanish (Español)."
        } else {
            "Write ALL fields strictly in warm, natural English."
        }
        val prompt = "Create a fresh daily devotional focused on: $theme. $langNote $audience Use the tone of ${translation.displayName} (${translation.shortCode}) and reflect through the ${interpretationLens.labelEn} lens."

        val jsonText = runWithFallback(primaryDevotionalModel, fallbackDevotionalModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonText.isBlank()) {
            error("Empty response received while creating your devotional.")
        }

        val obj = JSONObject(jsonText)
        return DailyDevotional(
            id = "ai_dev_${System.currentTimeMillis()}",
            title = obj.getString("title"),
            timeLabel = when {
                language == com.example.data.model.AppLanguage.SPANISH && kidsMode -> "Devocional Infantil IA"
                language == com.example.data.model.AppLanguage.SPANISH -> "Devocional Personalizado IA"
                kidsMode -> "Kids AI Devotional"
                else -> "Personalized Devotional"
            },
            scriptureReference = "${obj.getString("scriptureReference")} (${translation.shortCode})",
            scriptureVerse = obj.getString("scriptureVerse"),
            reflection = obj.getString("reflection"),
            prayer = obj.getString("prayer"),
            familyPractice = obj.getString("familyPractice"),
            earthCareAction = obj.getString("earthCareAction"),
            virtueTag = obj.getString("virtueTag"),
            isAiGenerated = true
        )
    }
}
