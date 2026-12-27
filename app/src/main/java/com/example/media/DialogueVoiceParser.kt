package com.example.media

import com.example.data.model.AppLanguage
import com.example.data.model.JesusVoicePreset
import com.example.data.model.MaryVoicePreset
import com.example.data.model.SaintVoiceCatalog

/**
 * A single continuous spoken turn assigned to a specific character's VoiceProfile.
 */
data class CastSpeechSegment(
    val text: String,
    val profile: VoiceProfile
)

/**
 * Automatically detects character dialogue inside Bible stories, Saints chronicles,
 * Scripture chapters, and Kids stories — switching to each speaker's matched gender,
 * vocal slot, pitch, and pace in real time whenever a different person speaks.
 *
 * Supports both:
 * 1. Explicit script-style speaker tags ("Jesus: ...", "Mary: ...", "Angel Gabriel: ...", "David: ...")
 * 2. Narrative quoted dialogue ("Jesus said, '...'", "'...', whispered Mary.", "El ángel dijo: «...»")
 */
object DialogueVoiceParser {

    private val QUOTE_REGEX = Regex("([\"“«])([^\"”»]{4,})([\"”»])")
    private val SCRIPT_LINE_REGEX = Regex(
        """^\s*([A-Za-zÁÉÍÓÚÑáéíóúñ.\- ]{2,34})\s*:\s+(.+)$"""
    )

    private val SPEECH_VERBS_PATTERN = listOf(
        "said", "spoke", "replied", "answered", "whispered", "cried", "called", "asked",
        "announced", "declared", "prayed", "sang", "exclaimed", "shouted", "promised",
        "commanded", "told", "proclaimed", "murmured", "laughed", "sighed", "pleaded",
        "encouraged", "blessed", "greeted", "reassured", "responded", "added", "continued",
        "dijo", "habló", "respondió", "contestó", "susurró", "exclamó", "clamó", "preguntó",
        "anunció", "declaró", "oró", "cantó", "gritó", "prometió", "mandó", "proclamó",
        "bendijo", "saludó", "consoló", "añadió", "continuó"
    ).joinToString("|")

    fun parse(
        rawText: String,
        defaultProfile: VoiceProfile,
        language: AppLanguage,
        jesusPreset: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD,
        maryPreset: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER
    ): List<CastSpeechSegment> {
        val trimmed = rawText.trim()
        if (trimmed.isEmpty()) return emptyList()

        val result = mutableListOf<CastSpeechSegment>()
        // Split by lines first so script-style "Character: line" dialogues are caught cleanly
        val lines = trimmed.split('\n').map { it.trim() }.filter { it.isNotEmpty() }

        for (line in lines) {
            val scriptMatch = SCRIPT_LINE_REGEX.matchEntire(line)
            if (scriptMatch != null) {
                val rawSpeaker = scriptMatch.groupValues[1].trim()
                val spokenLine = scriptMatch.groupValues[2].trim()
                    .trim('"', '“', '”', '«', '»')
                val resolved = resolveCharacterProfile(
                    cueText = rawSpeaker,
                    fallback = null,
                    language = language,
                    jesusPreset = jesusPreset,
                    maryPreset = maryPreset
                )
                if (resolved != null && spokenLine.isNotBlank()) {
                    appendMerged(result, CastSpeechSegment(spokenLine, resolved))
                    continue
                }
            }

            // Otherwise scan narrative text for quoted dialogue with speaker attribution before or after the quote
            val segments = parseNarrativeQuotes(
                paragraph = line,
                defaultProfile = defaultProfile,
                language = language,
                jesusPreset = jesusPreset,
                maryPreset = maryPreset
            )
            segments.forEach { appendMerged(result, it) }
        }

        return result.ifEmpty { listOf(CastSpeechSegment(trimmed, defaultProfile)) }
    }

    private fun parseNarrativeQuotes(
        paragraph: String,
        defaultProfile: VoiceProfile,
        language: AppLanguage,
        jesusPreset: JesusVoicePreset,
        maryPreset: MaryVoicePreset
    ): List<CastSpeechSegment> {
        val matches = QUOTE_REGEX.findAll(paragraph).toList()
        if (matches.isEmpty()) {
            return listOf(CastSpeechSegment(paragraph, defaultProfile))
        }

        val segments = mutableListOf<CastSpeechSegment>()
        var cursor = 0
        var lastDetectedSpeaker: VoiceProfile? = null

        for (match in matches) {
            val quoteStart = match.range.first
            val quoteEnd = match.range.last + 1
            val beforeText = paragraph.substring(cursor, quoteStart)
            val quotedContent = match.groupValues[2].trim()
            val afterLookahead = paragraph.substring(quoteEnd, (quoteEnd + 85).coerceAtMost(paragraph.length))

            val trimmedBefore = beforeText.trim()
            if (trimmedBefore.isNotEmpty()) {
                segments.add(CastSpeechSegment(trimmedBefore, defaultProfile))
            }

            // Inspect the immediate lead-in (~75 chars before quote) and trailing attribution (~65 chars after quote)
            val leadContext = paragraph.substring((quoteStart - 80).coerceAtLeast(0), quoteStart)
            val detectedSpeaker = detectSpeakerFromContext(
                beforeContext = leadContext,
                afterContext = afterLookahead,
                language = language,
                jesusPreset = jesusPreset,
                maryPreset = maryPreset
            ) ?: lastDetectedSpeaker

            val quoteProfile = detectedSpeaker ?: defaultProfile
            if (detectedSpeaker != null) {
                lastDetectedSpeaker = detectedSpeaker
            }

            if (quotedContent.isNotEmpty()) {
                segments.add(CastSpeechSegment(quotedContent, quoteProfile))
            }
            cursor = quoteEnd
        }

        if (cursor < paragraph.length) {
            val tail = paragraph.substring(cursor).trim()
            if (tail.isNotEmpty()) {
                segments.add(CastSpeechSegment(tail, defaultProfile))
            }
        }

        return segments
    }

    private fun detectSpeakerFromContext(
        beforeContext: String,
        afterContext: String,
        language: AppLanguage,
        jesusPreset: JesusVoicePreset,
        maryPreset: MaryVoicePreset
    ): VoiceProfile? {
        // Check closest attribution immediately preceding the quote (e.g., "Jesus smiled and said,")
        val beforeTail = beforeContext.takeLast(68)
        val hasBeforeVerb = Regex("\\b($SPEECH_VERBS_PATTERN)\\b", RegexOption.IGNORE_CASE).containsMatchIn(beforeTail) ||
            beforeTail.trimEnd().endsWith(":")
        if (hasBeforeVerb) {
            resolveCharacterProfile(beforeTail, null, language, jesusPreset, maryPreset)?.let { return it }
        }

        // Check immediate trailing attribution (e.g., ", replied Mother Mary.")
        val afterHead = afterContext.take(65)
        val hasAfterVerb = Regex("\\b($SPEECH_VERBS_PATTERN)\\b", RegexOption.IGNORE_CASE).containsMatchIn(afterHead)
        if (hasAfterVerb) {
            resolveCharacterProfile(afterHead, null, language, jesusPreset, maryPreset)?.let { return it }
        }

        // Fallback: if a named character appears very close right before the quote
        if (beforeTail.isNotBlank()) {
            resolveCharacterProfile(beforeTail.takeLast(45), null, language, jesusPreset, maryPreset)?.let { return it }
        }
        return null
    }

    fun resolveCharacterProfile(
        cueText: String,
        fallback: VoiceProfile?,
        language: AppLanguage,
        jesusPreset: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD,
        maryPreset: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER
    ): VoiceProfile? {
        val lower = cueText.lowercase()
        val isEs = language == AppLanguage.SPANISH

        // Collect all character matches and pick the one closest to the END of the cue string
        // (because in "Peter turned to Jesus and said," or "Mary answered the angel:", the closest/active subject wins!)
        data class Candidate(val position: Int, val profile: VoiceProfile)
        val candidates = mutableListOf<Candidate>()

        fun check(keywords: List<String>, buildProfile: () -> VoiceProfile) {
            var bestIdx = -1
            for (kw in keywords) {
                val idx = lower.lastIndexOf(kw)
                if (idx >= 0) {
                    val leftOk = idx == 0 || !lower[idx - 1].isLetter()
                    val rightPos = idx + kw.length
                    val rightOk = rightPos >= lower.length || !lower[rightPos].isLetter()
                    if (leftOk && rightOk && idx > bestIdx) {
                        bestIdx = idx
                    }
                }
            }
            if (bestIdx >= 0) {
                candidates.add(Candidate(bestIdx, buildProfile()))
            }
        }

        // --- Core Sacred Personalities ---
        check(listOf("jesus", "jesús", "christ", "cristo", "good shepherd", "buen pastor", "savior", "salvador", "master", "maestro")) {
            VoiceProfile.Jesus(jesusPreset)
        }
        check(listOf("mother mary", "virgin mary", "madre maría", "virgen maría", "our lady", "nuestra señora", "guadalupe", "mary", "maría")) {
            VoiceProfile.Mary(maryPreset)
        }
        check(listOf("narrator", "narrador", "storyteller")) {
            VoiceProfile.Narrator
        }
        check(listOf("juan diego", "san juan diego")) {
            VoiceProfile.Saint(
                signature = SaintVoiceCatalog.forSaint("saint_juan_diego"),
                saintName = if (isEs) "San Juan Diego" else "Saint Juan Diego"
            )
        }

        // --- Voice of God / Heavenly Father ---
        check(listOf("voice from heaven", "voz del cielo", "god", "dios", "the lord", "el señor", "heavenly father", "padre celestial", "yahweh", "creator", "creador")) {
            VoiceProfile.Character(
                speakerLabelEn = "Voice of the Lord",
                speakerLabelEs = "Voz del Señor",
                voiceTagEn = "Deep Majestic Baritone",
                voiceTagEs = "Barítono Solemne",
                pitch = 0.78f,
                rate = 0.85f,
                preferFemale = false
            )
        }

        // --- Angels ---
        check(listOf("gabriel", "michael", "miguel", "raphael", "rafael", "archangel", "arcángel", "angel", "ángel", "seraph", "cherub")) {
            val angelName = when {
                lower.contains("gabriel") -> if (isEs) "Arcángel Gabriel" else "Archangel Gabriel"
                lower.contains("michael") || lower.contains("miguel") -> if (isEs) "Arcángel San Miguel" else "Archangel Michael"
                lower.contains("raphael") || lower.contains("rafael") -> if (isEs) "Arcángel San Rafael" else "Archangel Raphael"
                else -> if (isEs) "Ángel Mensajero" else "Heavenly Angel"
            }
            VoiceProfile.Character(
                speakerLabelEn = angelName,
                speakerLabelEs = angelName,
                voiceTagEn = "Radiant Celestial Voice",
                voiceTagEs = "Voz Celestial Luminosa",
                pitch = 1.12f,
                rate = 0.94f,
                preferFemale = true
            )
        }

        // --- Female Biblical Figures & Saints ---
        check(listOf("mary magdalene", "maría magdalena", "magdalene")) {
            VoiceProfile.Character("Mary Magdalene", "María Magdalena", "Devoted Warm Female", "Femenina Devota", 1.04f, 0.96f, true)
        }
        check(listOf("ruth", "rut")) {
            VoiceProfile.Character("Ruth", "Rut", "Loyal Gentle Female", "Femenina Fiel y Dulce", 1.07f, 0.95f, true)
        }
        check(listOf("naomi", "noemí", "noemi", "elizabeth", "isabel", "sarah", "sara", "hannah", "ana", "anna")) {
            val label = when {
                lower.contains("naomi") || lower.contains("noem") -> if (isEs) "Noemí" else "Naomi"
                lower.contains("elizabeth") || lower.contains("isabel") -> if (isEs) "Santa Isabel" else "Elizabeth"
                lower.contains("sarah") || lower.contains("sara") -> if (isEs) "Sara" else "Sarah"
                else -> if (isEs) "Ana" else "Hannah"
            }
            VoiceProfile.Character(label, label, "Wise Elder Woman", "Mujer Sabia y Serena", 0.95f, 0.91f, true)
        }
        check(listOf("esther", "ester", "queen", "reina", "deborah", "débora", "miriam", "martha", "marta", "rebecca", "rebeca", "eve", "eva")) {
            val label = when {
                lower.contains("esther") || lower.contains("ester") -> if (isEs) "Reina Ester" else "Queen Esther"
                lower.contains("deborah") || lower.contains("débora") -> if (isEs) "Débora" else "Deborah"
                lower.contains("miriam") -> "Miriam"
                lower.contains("martha") || lower.contains("marta") -> if (isEs) "Santa Marta" else "Martha"
                lower.contains("eve") || lower.contains("eva") -> if (isEs) "Eva" else "Eve"
                else -> if (isEs) "Mujer de Fe" else "Woman of Faith"
            }
            VoiceProfile.Character(label, label, "Courageous Clear Female", "Voz Femenina Clara y Valiente", 1.05f, 0.97f, true)
        }
        check(listOf("thérèse", "therese", "teresita", "little flower", "bernadette", "lucy", "lucía", "agnes", "inés", "clare", "clara", "kateri", "rose of lima", "rosa de lima", "cecilia")) {
            VoiceProfile.Saint(SaintVoiceCatalog.forSaint("saint_therese"), extractSaintDisplayName(lower, isEs, "St. Thérèse", "Santa Teresita"))
        }
        check(listOf("joan of arc", "juana de arco", "catherine", "catalina", "teresa of avila", "teresa de ávila", "hildegard", "hildegarda", "faustina", "bakhita", "monica", "mónica", "rita", "mother teresa", "madre teresa", "gemma", "edith stein", "bridget", "brigid")) {
            val sigId = when {
                lower.contains("hildegard") -> "saint_hildegard"
                lower.contains("bakhita") -> "saint_bakhita"
                lower.contains("faustina") -> "saint_faustina"
                else -> "saint_teresa_avila"
            }
            VoiceProfile.Saint(SaintVoiceCatalog.forSaint(sigId), extractSaintDisplayName(lower, isEs, "Holy Woman Saint", "Santa Testigo"))
        }

        // --- Male Saints & Biblical Prophets / Apostles ---
        check(listOf("francis", "francisco")) {
            VoiceProfile.Saint(SaintVoiceCatalog.forSaint("saint_francis"), if (isEs) "San Francisco de Asís" else "St. Francis of Assisi")
        }
        check(listOf("martin de porres", "martín de porres", "patrick", "patricio", "augustine", "agustín", "aquinas", "tomás", "maximilian", "kolbe", "padre pio", "anthony", "antonio", "nicholas", "nicolás", "ignatius", "ignacio", "benedict", "benito", "oscar romero", "romero", "junipero", "dominic", "domingo", "valentine", "valentín", "george", "jorge", "christopher", "cristóbal")) {
            VoiceProfile.Saint(SaintVoiceCatalog.forSaint("saint_martin_de_porres"), extractSaintDisplayName(lower, isEs, "Holy Saint", "Santo Testigo"))
        }
        check(listOf("moses", "moisés", "abraham", "noah", "noé", "elijah", "elías", "isaiah", "isaías", "jeremiah", "jeremías", "samuel", "bishop", "obispo", "zumárraga", "elder", "anciano", "father", "padre")) {
            val label = when {
                lower.contains("moses") || lower.contains("moisés") -> if (isEs) "Moisés" else "Moses"
                lower.contains("abraham") -> "Abraham"
                lower.contains("noah") || lower.contains("noé") -> if (isEs) "Noé" else "Noah"
                lower.contains("elijah") || lower.contains("elías") -> if (isEs) "Elías" else "Elijah"
                lower.contains("isaiah") || lower.contains("isaías") -> if (isEs) "Isaías" else "Isaiah"
                lower.contains("samuel") -> "Samuel"
                lower.contains("bishop") || lower.contains("obispo") || lower.contains("zumárraga") -> if (isEs) "Obispo Zumárraga" else "Bishop Zumárraga"
                else -> if (isEs) "Padre Sabio" else "Wise Patriarch"
            }
            VoiceProfile.Character(label, label, "Resonant Wise Elder", "Voz Masculina Sabia", 0.84f, 0.90f, false)
        }
        check(listOf("david", "joseph", "josé", "daniel", "jonah", "jonás", "solomon", "salomón", "isaac", "jacob", "peter", "pedro", "paul", "pablo", "john", "juan", "matthew", "san mateo", "luke", "lucas", "thomas", "tomás", "andrew", "andrés", "stephen", "esteban", "nephi", "nefi", "alma", "moroni", "shepherd", "pastor", "samaritan", "samaritano", "prodigal", "pródigo", "younger son", "hijo menor", "older brother", "hermano mayor")) {
            val label = when {
                lower.contains("david") -> "David"
                lower.contains("joseph") || lower.contains("josé") -> if (isEs) "José" else "Joseph"
                lower.contains("daniel") -> "Daniel"
                lower.contains("jonah") || lower.contains("jonás") -> if (isEs) "Jonás" else "Jonah"
                lower.contains("peter") || lower.contains("pedro") -> if (isEs) "San Pedro" else "Peter"
                lower.contains("paul") || lower.contains("pablo") -> if (isEs) "San Pablo" else "Paul"
                lower.contains("john") || lower.contains("juan") -> if (isEs) "Juan" else "John"
                lower.contains("nephi") || lower.contains("nefi") -> if (isEs) "Nefi" else "Nephi"
                lower.contains("moroni") -> "Moroni"
                lower.contains("samaritan") || lower.contains("samaritano") -> if (isEs) "Buen Samaritano" else "Good Samaritan"
                lower.contains("prodigal") || lower.contains("pródigo") || lower.contains("younger son") || lower.contains("hijo menor") -> if (isEs) "Hijo Pródigo" else "Prodigal Son"
                else -> if (isEs) "Discípulo" else "Disciple"
            }
            VoiceProfile.Character(label, label, "Warm Courageous Tenor", "Tenor Cálido y Valiente", 0.96f, 0.98f, false)
        }
        check(listOf("goliath", "goliat", "pharaoh", "faraón", "king", "rey", "herod", "herodes", "pilate", "pilato", "nebuchadnezzar", "guard", "guardia", "soldier", "soldado", "commander", "captain")) {
            val label = when {
                lower.contains("goliath") || lower.contains("goliat") -> if (isEs) "Goliat" else "Goliath"
                lower.contains("pharaoh") || lower.contains("faraón") -> if (isEs) "Faraón" else "Pharaoh"
                lower.contains("king") || lower.contains("rey") -> if (isEs) "Rey" else "King"
                else -> if (isEs) "Capitán" else "Commander"
            }
            VoiceProfile.Character(label, label, "Commanding Deep Bass", "Voz Grave Imponente", 0.74f, 0.88f, false)
        }

        // --- Infant Jesus / Divino Niño (explicitly overrides adult Jesus when Infant/Child/Divino Niño appears) ---
        if (listOf("infant jesus", "baby jesus", "child jesus", "divino niño", "niño jesús", "niño dios").any { lower.contains(it) }) {
            return VoiceProfile.Saint(
                signature = SaintVoiceCatalog.forSaint("liaison_infant_jesus"),
                saintName = if (isEs) "Divino Niño Jesús" else "Infant Jesus"
            )
        }

        // --- Children / Little Boys & Little Girls ---
        check(listOf("little girl", "girl", "niña", "daughter", "hija", "child", "niño", "little boy", "boy", "young boy", "lad", "kid", "children", "niños", "maya", "mateo", "amara", "jacinta", "lucía")) {
            val isGirl = lower.contains("girl") || lower.contains("niña") || lower.contains("daughter") ||
                lower.contains("hija") || lower.contains("maya") || lower.contains("amara") ||
                lower.contains("jacinta") || lower.contains("lucía")
            VoiceProfile.Character(
                speakerLabelEn = if (isGirl) "Little Girl" else "Little Boy",
                speakerLabelEs = if (isGirl) "Niña Pequeña" else "Niño Pequeño",
                voiceTagEn = if (isGirl) "Sweet Little Girl Voice" else "Cheerful Little Boy Voice",
                voiceTagEs = if (isGirl) "Voz Dulce de Niña" else "Voz Alegre de Niño",
                pitch = if (isGirl) 1.52f else 1.38f,
                rate = if (isGirl) 1.06f else 1.05f,
                preferFemale = true,
                isChildVoice = true,
                isChildBoyVoice = !isGirl,
                spanishAccentRegion = com.example.data.model.SpanishAccentRegion.MEXICAN
            )
        }

        return candidates.maxByOrNull { it.position }?.profile ?: fallback
    }

    private fun extractSaintDisplayName(lower: String, isEs: Boolean, defaultEn: String, defaultEs: String): String {
        return when {
            lower.contains("joan") || lower.contains("juana") -> if (isEs) "Santa Juana de Arco" else "St. Joan of Arc"
            lower.contains("therese") || lower.contains("thérèse") || lower.contains("teresita") -> if (isEs) "Santa Teresita" else "St. Thérèse"
            lower.contains("teresa of avila") || lower.contains("teresa de ávila") -> if (isEs) "Santa Teresa de Ávila" else "St. Teresa of Ávila"
            lower.contains("mother teresa") || lower.contains("madre teresa") -> if (isEs) "Santa Madre Teresa" else "St. Mother Teresa"
            lower.contains("hildegard") -> if (isEs) "Santa Hildegarda" else "St. Hildegard"
            lower.contains("bakhita") -> if (isEs) "Santa Josefina Bakhita" else "St. Josephine Bakhita"
            lower.contains("faustina") -> if (isEs) "Santa Faustina" else "St. Faustina"
            lower.contains("clare") || lower.contains("clara") -> if (isEs) "Santa Clara de Asís" else "St. Clare of Assisi"
            lower.contains("kateri") -> if (isEs) "Santa Kateri" else "St. Kateri Tekakwitha"
            lower.contains("kolbe") || lower.contains("maximilian") -> if (isEs) "San Maximiliano Kolbe" else "St. Maximilian Kolbe"
            lower.contains("patrick") || lower.contains("patricio") -> if (isEs) "San Patricio" else "St. Patrick"
            lower.contains("augustine") || lower.contains("agustín") -> if (isEs) "San Agustín" else "St. Augustine"
            lower.contains("martin") || lower.contains("martín") -> if (isEs) "San Martín de Porres" else "St. Martin de Porres"
            lower.contains("padre pio") -> "St. Padre Pio"
            lower.contains("anthony") || lower.contains("antonio") -> if (isEs) "San Antonio" else "St. Anthony"
            lower.contains("romero") -> if (isEs) "San Óscar Romero" else "St. Óscar Romero"
            else -> if (isEs) defaultEs else defaultEn
        }
    }

    private fun appendMerged(list: MutableList<CastSpeechSegment>, next: CastSpeechSegment) {
        val last = list.lastOrNull()
        if (last != null &&
            last.profile.speakerLabelEn == next.profile.speakerLabelEn &&
            last.profile.preferFemale == next.profile.preferFemale
        ) {
            list[list.lastIndex] = last.copy(text = "${last.text} ${next.text}".trim())
        } else {
            list.add(next)
        }
    }
}
