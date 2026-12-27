package com.example.media

import com.example.data.model.AppLanguage

/**
 * Formats Scripture references and punctuation so Android Text-To-Speech never misreads
 * Bible citations (such as "John 3:16", "Psalm 23:1-6", "1 Cor 13:4; 13:7", or "Juan 3:16")
 * as clock times ("3:16" / "tres y dieciséis").
 *
 * Also splits long passages into natural, short sentence chunks so the live on-screen reader
 * stays strictly synchronized with the spoken voice and never races ahead.
 */
object BibleSpeechFormatter {

    // Matches verse ranges like "3:16-18", "3:16–18", "3;16-18" (excluding clock times like 8:00 AM / 7:30 p.m.)
    private val CHAPTER_VERSE_RANGE_REGEX = Regex(
        """(?<![:\d])(\d{1,3})\s*(?::|;(?!\s))\s*(\d{1,3})\s*[-–—]\s*(\d{1,3})(?!\s*(?:am|pm|a\.m\.|p\.m\.|hrs?\b|o'clock))""",
        RegexOption.IGNORE_CASE
    )

    // Matches dual verse lists like "32:21 & 28", "32:21 y 28", "13:4, 7"
    private val CHAPTER_VERSE_PAIR_REGEX = Regex(
        """(?<![:\d])(\d{1,3})\s*(?::|;(?!\s))\s*(\d{1,3})\s*(?:,|&|\band\b|\by\b)\s*(\d{1,3})\b(?!\s*[:\-–—]|\s*(?:am|pm|a\.m\.|p\.m\.))""",
        RegexOption.IGNORE_CASE
    )

    // Matches single chapter:verse like "3:16", "119:105", or "3;16" (excluding clock times like 8:00 AM / 7:30 PM)
    private val CHAPTER_VERSE_SINGLE_REGEX = Regex(
        """(?<![:\d])(\d{1,3})\s*(?::|;(?!\s))\s*(\d{1,3})\b(?!\s*(?:am|pm|a\.m\.|p\.m\.|hrs?\b|o'clock))""",
        RegexOption.IGNORE_CASE
    )

    // Semicolon separating consecutive Scripture references (e.g. "John 3:16; 4:24" or "John 3:16; Rom 8:28")
    private val REF_SEMICOLON_REGEX = Regex("""(\d)\s*;\s*(?=[A-Za-zÁÉÍÓÚÑáéíóúñ0-9])""")

    // Gentle pause when a book name immediately precedes "chapter" / "capítulo"
    private val BOOK_BEFORE_CHAPTER_EN = Regex("""([A-Za-z\.]+)\s+(chapter\s+\d)""")
    private val BOOK_BEFORE_CHAPTER_ES = Regex("""([A-Za-zÁÉÍÓÚÑáéíóúñ\.]+)\s+(capítulo\s+\d)""")

    fun formatForSpeech(raw: String, language: AppLanguage): String {
        if (raw.isBlank()) return ""
        val isEs = language == AppLanguage.SPANISH

        var text = raw
            .replace("*", "")
            .replace("#", "")
            .replace("•", ", ")
            .replace("...", ", ")
            .replace("…", ", ")

        // 1. Replace semicolons between consecutive citations (e.g., "John 3:16; 4:24" -> "John 3:16, and 4:24")
        text = REF_SEMICOLON_REGEX.replace(text) { match ->
            val digit = match.groupValues[1]
            if (isEs) "$digit, y " else "$digit, and "
        }

        // 2. Replace chapter:verse-verse ranges (e.g. "Psalm 23:1-6" -> "Psalm, chapter 23, verses 1 to 6")
        text = CHAPTER_VERSE_RANGE_REGEX.replace(text) { match ->
            val chapter = match.groupValues[1]
            val vStart = match.groupValues[2]
            val vEnd = match.groupValues[3]
            if (isEs) {
                "capítulo $chapter, versículos $vStart al $vEnd"
            } else {
                "chapter $chapter, verses $vStart to $vEnd"
            }
        }

        // 3. Replace chapter:verse & verse pairs (e.g. "Alma 32:21 & 28")
        text = CHAPTER_VERSE_PAIR_REGEX.replace(text) { match ->
            val chapter = match.groupValues[1]
            val v1 = match.groupValues[2]
            val v2 = match.groupValues[3]
            if (isEs) {
                "capítulo $chapter, versículos $v1 y $v2"
            } else {
                "chapter $chapter, verses $v1 and $v2"
            }
        }

        // 4. Replace single chapter:verse (e.g. "John 3:16" -> "John, chapter 3, verse 16")
        text = CHAPTER_VERSE_SINGLE_REGEX.replace(text) { match ->
            val chapter = match.groupValues[1]
            val verse = match.groupValues[2]
            if (isEs) {
                "capítulo $chapter, versículo $verse"
            } else {
                "chapter $chapter, verse $verse"
            }
        }

        // 5. Add a brief natural comma pause after the book title before "chapter" / "capítulo"
        text = if (isEs) {
            BOOK_BEFORE_CHAPTER_ES.replace(text) { m ->
                val word = m.groupValues[1]
                if (word.equals("y", ignoreCase = true) || word.equals("en", ignoreCase = true) || word.equals("de", ignoreCase = true)) {
                    "${word} ${m.groupValues[2]}"
                } else {
                    "$word, ${m.groupValues[2]}"
                }
            }
        } else {
            BOOK_BEFORE_CHAPTER_EN.replace(text) { m ->
                val word = m.groupValues[1]
                if (word.equals("and", ignoreCase = true) || word.equals("in", ignoreCase = true) || word.equals("of", ignoreCase = true)) {
                    "${word} ${m.groupValues[2]}"
                } else {
                    "$word, ${m.groupValues[2]}"
                }
            }
        }

        // 6. Clean remaining punctuation & dashes so speech flows smoothly
        return text
            .replace("—", ", ")
            .replace("–", ", ")
            .replace(";", ", ")
            .replace(Regex(",\\s*,"), ",")
            .replace(Regex("\\s{2,}"), " ")
            .trim()
    }

    /**
     * Splits long passages into smooth, natural sentences (~max 210 chars each) so TTS flows
     * fluidly without choppy pauses while still firing exact onStart/onDone events at every
     * sentence boundary to keep the on-screen reader strictly synchronized with the voice.
     */
    fun splitIntoSyncedSentences(text: String, maxChunkChars: Int = 210): List<String> {
        val cleaned = text.trim()
        if (cleaned.isEmpty()) return emptyList()
        if (cleaned.length <= maxChunkChars) return listOf(cleaned)

        val result = mutableListOf<String>()
        // First split along sentence-ending punctuation (. ! ?) while keeping the punctuation attached
        val rawSentences = cleaned
            .split(Regex("(?<=[.!?])\\s+"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        for (sentence in rawSentences) {
            if (sentence.length <= maxChunkChars) {
                // Merge short adjacent sentences (< 65 chars) when combined still fits comfortably so speech feels smooth & connected
                if (result.isNotEmpty() && sentence.length < 65 && result.last().length + sentence.length + 1 <= maxChunkChars) {
                    result[result.lastIndex] = "${result.last()} $sentence"
                } else {
                    result.add(sentence)
                }
            } else {
                // Split extra-long sentences gently along commas or spaces
                var remaining = sentence
                while (remaining.length > maxChunkChars) {
                    val commaSplit = remaining.lastIndexOf(',', maxChunkChars)
                    val spaceSplit = remaining.lastIndexOf(' ', maxChunkChars)
                    val splitIdx = when {
                        commaSplit >= 45 -> commaSplit + 1
                        spaceSplit >= 45 -> spaceSplit
                        else -> maxChunkChars
                    }
                    val head = remaining.substring(0, splitIdx).trim()
                    if (head.isNotEmpty()) result.add(head)
                    remaining = remaining.substring(splitIdx).trim()
                }
                if (remaining.isNotEmpty()) {
                    result.add(remaining)
                }
            }
        }
        return result.ifEmpty { listOf(cleaned) }
    }
}
