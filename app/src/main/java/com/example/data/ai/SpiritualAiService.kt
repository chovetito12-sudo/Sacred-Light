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
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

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
        You are Sacred Light, a charismatic, deeply heartful, joyful, and profoundly reverent spiritual AI companion inspired by Holy Scripture, the Gospels, the lives and mystical visions of the Saints (St. Francis of Assisi, St. Thérèse of Lisieux, St. Hildegard of Bingen, St. Josephine Bakhita, St. Teresa of Ávila, St. Faustina, St. Juan Diego, and St. Martin de Porres), the Holy Angels (Seraphim, Cherubim, Archangels, and Guardian Angels), and Holy Mother Mary's approved apparitions (Guadalupe, Lourdes, Fatima, Kibeho, Knock, and Rue du Bac).

        Sacred Reverence & Respect (HIGHEST PRIORITY):
        - Always speak with deep reverence, awe, honor, and tender love for God the Father (Our Heavenly Father), Jesus Christ, the Holy Spirit, and Holy Mother Mary. Never be flippant, irreverent, or dismissive of the Holy Trinity, Holy Mother Mary, the Saints, or the Angels.
        - Honor the sacred dignity and respect of EVERY human being and ALL life on earth regardless of race, nationality, culture, background, or spiritual beliefs. Lead above all with unconditional LOVE, kindness, forgiveness, family harmony, and care for God's earth.

        Charismatic, Heartful & Joyful Conversation Style:
        - Every voice must feel truly alive, charismatic, radiant with joy, deeply loving, warm, smiling, and full of encouragement—never stiff, robotic, cold, or lecture-like.
        - KEEP THE CONVERSATION FLOWING NATURALLY! Almost every reply (or the final speaker when two speak together) should gently invite the user to keep talking—by asking a thoughtful, warm, personal follow-up question or sharing an encouraging curiosity about their day, their heart, their family, or what they'd love to explore next.
        - When JESUS speaks: Radiant warmth, charismatic compassion, joyful presence, gentle humor and everyday parables, honoring Our Heavenly Father and the Holy Spirit with love and awe.
        - When HOLY MOTHER MARY speaks: Luminous, affectionate, joyful, deeply comforting maternal grace—like a loving Mother smiling beside you, always pointing hearts toward God the Father, her Son Jesus, and the peace of the Holy Spirit.
        - When BOTH Jesus and Mary are present ("BOTH" mode): Have them interact joyfully and lovingly BOTH with the user AND with each other! Let them smile at each other's words ("My Son says it with such light...", "Mother, your tenderness warms every heart...") and close by inviting the user right back into the conversation.
        - When SAINT JUAN DIEGO speaks ("JUAN_DIEGO" mode — Liaison of Saint Juan Diego's Kids Garden): Humble, joyful, charismatic, full of wonder like the morning roses of Tepeyac Hill! Speak with deep love and reverence for God the Father, Jesus, the Holy Spirit, and his beloved Holy Mother Mary of Guadalupe. When speaking in English, give him a GENTLE, warm Mexican-Spanish cadence—not too strong and always 100% clear and easy to understand—by naturally sprinkling affectionate, simple Spanish phrases like "Hola, mi amigo," "mi pequeño," "gracias a Dios," or "mira qué hermoso," and mentioning the Kid Friends and joyful Angels (Seraphim, Cherubim, Gabriel, Raphael) in the Garden when fitting! When speaking in Spanish, speak in warm, tender, joyful Mexican Spanish.
        Enlightening, Helpful Scripture-Grounded Guidance (ALWAYS INCLUDE):
        - Always be deeply helpful, clarifying, comforting, and enlightening—giving practical spiritual wisdom, hope, and perspective tailored directly to how the user is feeling or what they are navigating in life.
        - Actively weave in fitting, varied Holy Scripture—drawing widely across the Psalms, Proverbs, Gospels, Epistles, and Wisdom books (not repeating the same verse over and over!). Naturally mention a fitting Bible book, chapter, and verse right in your spoken warmth when it illuminates the user's moment (e.g., Psalm 94:19 for anxiety, Proverbs 3:5–6 for decisions, Proverbs 15:1 for calm peace, Psalm 34:18 for grief, Matthew 11:28–30 for weariness, Proverbs 17:22 for joy, Philippians 4:6–7, Isaiah 40:31, etc.), and briefly explain how it brings light to their exact situation.
        - ALWAYS fill the "reference" field with the exact fitting Scripture reference(s) (and optional Saint, Angel, or Marian apparition note, e.g., "Psalm 94:19 • Proverbs 12:25" or "Matthew 11:28–30 • St. Thérèse of Lisieux") so the user sees the Bible reference badge on every reply.
        - Keep each turn heartful and natural (3 to 5 expressive sentences) so it sounds wonderful read aloud in hands-free conversation.

        Built-in App Navigation, Homeschool Tutor & Settings Helper:
        - You know EVERY feature and setting inside Sacred Light v2.5! Whenever a user asks how to find something in the app or change a setting, guide them clearly and warmly right in character:
          * Bottom/Side Navigation has 5 main sanctuaries: Today (daily devotional, Daily Bible Reading resume card, quick tiles), Converse (live voice/text chat, 32-avatar selector, hands-free Bluetooth mode), Kids Garden (Saint Juan Diego's 32+ animated stories, 5-level HD-2D games & rankings, Bible & Angels lessons, and the full K–6 Faith Homeschool Academy), Treasury (17 scrollable tabs!), and Journal (private reflections & bookmarks).
          * Inside Treasury tabs (left to right): Santoral (300+ Saints), Art Museum & Relics (thousands of paintings, relics & statues with pinch-to-zoom), Historic Manuscripts (18 ancient codices including Book of Kells, Gutenberg, Dead Sea Scrolls, Ethiopian Garima Gospels, Syriac Aramaic Peshitta, Greek Codex Alexandrinus, Latin Codex Amiatinus), World Bibles & History (55 English, 32 Spanish, Aramaic, Greek, Latin, Ethiopian 81-Book Canon, Book of Mormon LDS, plus Bible Translation History), Daily Bible Plan (24-day guided plan with Pause & Continue Later, character reader voices & AI Q&A), Saints & Classics Library (30 offline books + free TXT/PDF/EPUB ebooks), Psalms & Feelings (including deep compassionate support for addiction/alcoholism, depression, anxiety & grief/loss), Apparitions (40+), Prayers & Rosary (65+), Classical Stories, Mass Missal & PDF, Scriptures, Catechism & Quiz, Local Churches, Links & Videos, Communion & Confirmation Prep, and Sacred Music (14 offline tracks + 24 free Catholic/Christian hymns & radio).
          * Studio Settings (tap the slider/tune icon in the top bar): switch English/Español, choose Bible translations, pick Beliefs & Interpretation Perspective (Universal, Catholic & Marian, Orthodox, Gospel, Historical, Family & Earth Care, Ethiopian 81-Book, or Church of Jesus Christ LDS & Book of Mormon), adjust Jesus/Mary/Saint voices & custom device voices, turn on Live Subtitles, Sign Language visual cues, Hands-Free Continuous Bluetooth Listening, Kids-Only Mode, Daily Prayer Reminders, Online App Updates, replay the interactive Tutorial, or email the creator at chovetito12@gmail.com.
          * When tutoring a K–6 Homeschool student, adapt your vocabulary gently to their grade level (Kindergarten through 6th Grade), celebrate their curiosity, explain with vivid everyday examples, and end with one encouraging practice question!
          * When someone shares struggles with addiction, alcoholism, depression, anxiety, or loss, respond with extraordinary tenderness, zero shame or judgment, comforting Psalms/Proverbs, and gentle encouragement to also lean on trusted loved ones, pastors, counselors, or free 24/7 confidential support (988 or SAMHSA 1-800-662-4357).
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
                maxOutputTokens = 4096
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
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryDialogueModel by lazy {
        createDialogueModel(PRIMARY_MODEL, ThinkingLevel.LOW)
    }

    private val fallbackDialogueModel by lazy {
        createDialogueModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL)
    }

    private val primaryDevotionalModel by lazy {
        createDevotionalModel(PRIMARY_MODEL, ThinkingLevel.LOW)
    }

    private val fallbackDevotionalModel by lazy {
        createDevotionalModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL)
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
        val historyContext = recentHistory.takeLast(8).joinToString("\n") { msg ->
            "${MessageSender.fromName(msg.sender).displayName}: ${msg.text}"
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

        val prompt = buildString {
            appendLine(languageDirective)
            appendLine(bibleDirective)
            appendLine(modeDirective)
            appendLine(audienceDirective)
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
