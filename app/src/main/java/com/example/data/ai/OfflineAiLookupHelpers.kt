package com.example.data.ai

import android.content.Context
import com.example.data.model.AppLanguage
import com.example.data.model.BibleTranslation
import com.example.data.model.CompendiumApparition
import com.example.data.offline.ChronologicalSaintRecord
import com.example.data.offline.CompleteOfflineBibleRepository
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineBibleSearchHit
import com.example.data.offline.OfflineChronologicalSaintsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Offline Bible Quote Finder, Visions & Prophecies knowledge base, and 4,000+ Chronological
 * Saints search helper powering Sacred Light's AI Companion even without an internet connection.
 */
object OfflineAiLookupHelpers {

    data class CuratedBibleQuoteEntry(
        val matchPhrases: List<String>,
        val refEn: String,
        val refEs: String,
        val textEn: String,
        val textEs: String,
        val contextEn: String,
        val contextEs: String
    )

    data class VisionOrProphecyEntry(
        val keywords: List<String>,
        val titleEn: String,
        val titleEs: String,
        val refEn: String,
        val refEs: String,
        val bodyEn: String,
        val bodyEs: String
    )

    private val bibleLookupTriggers = listOf(
        "where in the bible does it say",
        "where in the bible",
        "where does the bible say",
        "where does scripture say",
        "where does it say in the bible",
        "where does it say",
        "what verse says",
        "which verse says",
        "what bible verse says",
        "which bible verse says",
        "find the bible verse",
        "find the verse",
        "look up the verse",
        "bible quote",
        "dónde dice la biblia",
        "donde dice la biblia",
        "dónde en la biblia dice",
        "donde en la biblia dice",
        "en qué parte de la biblia dice",
        "en que parte de la biblia dice",
        "qué versículo dice",
        "que versiculo dice",
        "cuál versículo dice",
        "cual versiculo dice",
        "dónde está en la biblia",
        "donde esta en la biblia"
    )

    private val stopWords = setOf(
        "the", "and", "that", "this", "with", "from", "have", "will", "your", "you", "for",
        "are", "was", "were", "not", "but", "all", "can", "his", "her", "our", "they", "them",
        "into", "unto", "shall", "about", "what", "where", "does", "bible", "say", "says",
        "verse", "scripture", "quote", "find", "tell", "que", "los", "las", "una", "uno",
        "para", "con", "por", "del", "como", "pero", "donde", "dónde", "biblia", "dice", "versículo"
    )

    fun isBibleQuoteLookup(lower: String): Boolean {
        return bibleLookupTriggers.any { it in lower } ||
            (("bible" in lower || "scripture" in lower || "biblia" in lower) &&
                ("quote" in lower || "says" in lower || "say" in lower || "verse" in lower || "versículo" in lower || "versiculo" in lower || "\"" in lower || "“" in lower))
    }

    /**
     * Extracts the target phrase "X" from questions like:
     * - Where in the Bible does it say "love is patient"?
     * - Where does the Bible say do not be afraid?
     * - ¿Dónde dice la Biblia el Señor es mi pastor?
     */
    fun extractBibleQuoteQuery(raw: String): String {
        // 1. Prefer explicitly quoted text inside "...", '...', “...”, or «...»
        val quoteRegex = Regex("[\"“«']([^\"”»']{3,140})[\"”»']")
        quoteRegex.find(raw)?.groupValues?.getOrNull(1)?.trim()?.let { quoted ->
            if (quoted.length >= 3) return quoted
        }

        // 2. Strip leading trigger phrase
        var cleaned = raw.trim()
        val lower = cleaned.lowercase()
        val matchedTrigger = bibleLookupTriggers
            .sortedByDescending { it.length }
            .firstOrNull { it in lower }
        if (matchedTrigger != null) {
            val idx = lower.indexOf(matchedTrigger)
            cleaned = cleaned.substring(idx + matchedTrigger.length).trim()
        }

        // Strip leading filler words like "that", "about", "que", ":", "?"
        cleaned = cleaned
            .replace(Regex("^(that|about|how|to|que|sobre|acerca de)\\s+", RegexOption.IGNORE_CASE), "")
            .trim(' ', '?', '!', '.', ',', ':', ';', '"', '\'', '“', '”', '«', '»', '¿', '¡')

        return cleaned
    }

    val curatedFamousQuotes: List<CuratedBibleQuoteEntry> = listOf(
        // Popular sayings frequently misattributed to the Bible
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("god helps those who help themselves", "ayúdate que dios te ayudará", "ayudate que dios te ayudara"),
            refEn = "Not verbatim in the Bible • Closest: Proverbs 12:11, 2 Thessalonians 3:10, Psalm 121:1–2",
            refEs = "No está literal en la Biblia • Más cercanos: Proverbios 12:11, 2 Tesalonicenses 3:10, Salmo 121:1–2",
            textEn = "That famous proverb (“God helps those who help themselves”) actually comes from ancient Greek wisdom and Benjamin Franklin—it is not verbatim in the Bible! Scripture teaches both diligent work (Proverbs 12:11; Colossians 3:23) and that God lovingly rescues the helpless who trust in Him (Psalm 121:1–2; Isaiah 25:4; Romans 5:6).",
            textEs = "Ese famoso dicho («Ayúdate que Dios te ayudará») no aparece literalmente en la Biblia (proviene de la sabiduría clásica y Benjamín Franklin). La Escritura enseña tanto el trabajo diligente (Proverbios 12:11) como que Dios socorre con ternura a los débiles que confían en Él (Salmo 121:1–2; Romanos 5:6).",
            contextEn = "Scripture celebrates grace for the humble alongside faithful stewardship.",
            contextEs = "La Biblia une la gracia para los humildes con la fidelidad diaria."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("cleanliness is next to godliness", "limpieza está cerca de la piedad"),
            refEn = "Not verbatim in the Bible • Closest: Psalm 51:10, James 4:8, 1 Corinthians 6:19",
            refEs = "No está literal en la Biblia • Más cercanos: Salmo 51:10, Santiago 4:8, 1 Corintios 6:19",
            textEn = "“Cleanliness is next to godliness” was popularized by John Wesley in 1778 rather than appearing word-for-word in Scripture. The closest Bible verses focus on a pure heart and honoring the body as God's temple: Psalm 51:10 (“Create in me a clean heart, O God”) and 1 Corinthians 6:19.",
            textEs = "«La limpieza está cerca de la piedad» fue popularizada por John Wesley y no está literal en la Biblia. Los pasajes más cercanos hablan de la pureza del corazón y del cuerpo como templo de Dios: Salmo 51:10 («Crea en mí, oh Dios, un corazón puro») y 1 Corintios 6:19.",
            contextEn = "God treasures purity of heart above all outward appearances.",
            contextEs = "Dios valora ante todo la pureza y sencillez del corazón."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("this too shall pass", "esto también pasará", "esto tambien pasara"),
            refEn = "Not verbatim in the Bible • Closest: 2 Corinthians 4:17–18, Psalm 30:5, Ecclesiastes 3:1",
            refEs = "No está literal en la Biblia • Más cercanos: 2 Corintios 4:17–18, Salmo 30:5, Eclesiastés 3:1",
            textEn = "“This too shall pass” comes from medieval Persian poetry rather than the Bible verbatim, yet its hopeful truth echoes 2 Corinthians 4:17–18 (“For our light and momentary troubles are achieving for us an eternal glory”) and Psalm 30:5 (“Weeping may stay for the night, but rejoicing comes in the morning”).",
            textEs = "«Esto también pasará» viene de la poesía persa antigua y no está textual en la Biblia, pero refleja la esperanza de 2 Corintios 4:17–18 y Salmo 30:5 («Al anochecer nos visita el llanto, pero a la mañana llega la alegría»).",
            contextEn = "Every earthly sorrow is temporary in the light of God's eternal love.",
            contextEs = "Toda prueba pasajera se ilumina con la promesa eterna de Dios."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("money is the root of all evil", "dinero es la raíz de todos los males", "dinero es la raiz"),
            refEn = "1 Timothy 6:10",
            refEs = "1 Timoteo 6:10",
            textEn = "You're thinking of 1 Timothy 6:10—and notice a key detail! St. Paul actually writes: “For the LOVE of money is a root of all kinds of evil” (not money itself, which can be used generously for good, but greed and clinging to wealth).",
            textEs = "Está en 1 Timoteo 6:10—¡y con un matiz clave! San Pablo escribe: «Porque el AMOR al dinero es la raíz de todos los males» (no el dinero en sí, sino la codicia del corazón).",
            contextEn = "Paul wrote this letter to guide young Timothy toward contentment and generosity.",
            contextEs = "San Pablo aconsejaba a Timoteo vivir con sobriedad y generosidad."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("love is patient", "love is kind", "amor es paciente", "amor es servicial"),
            refEn = "1 Corinthians 13:4–7",
            refEs = "1 Corintios 13:4–7",
            textEn = "That beloved passage is in 1 Corinthians 13:4–7: “Love is patient, love is kind. It does not envy, it does not boast, it is not proud... It always protects, always trusts, always hopes, always perseveres.”",
            textEs = "Ese hermoso pasaje está en 1 Corintios 13:4–7: «El amor es paciente, es servicial; no es envidioso ni jactancioso... Todo lo disculpa, todo lo cree, todo lo espera, todo lo soporta».",
            contextEn = "St. Paul's famous Hymn to Love showing that charity is the greatest gift of the Spirit.",
            contextEs = "Es el célebre Himno a la Caridad de San Pablo."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("i can do all things", "strengthens me", "todo lo puedo en cristo", "me fortalece"),
            refEn = "Philippians 4:13",
            refEs = "Filipenses 4:13",
            textEn = "That is Philippians 4:13: “I can do all things through Christ who strengthens me.”",
            textEs = "Está en Filipenses 4:13: «Todo lo puedo en Cristo que me fortalece».",
            contextEn = "St. Paul wrote these joyful words while in prison, testifying to peace in both abundance and need.",
            contextEs = "San Pablo escribió esto desde prisión, dando testimonio de paz en toda circunstancia."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("for i know the plans", "plans to prosper", "sé los planes que tengo", "planes de bienestar"),
            refEn = "Jeremiah 29:11",
            refEs = "Jeremías 29:11",
            textEn = "That promise is in Jeremiah 29:11: “For I know the plans I have for you, declares the Lord, plans for welfare and not for evil, to give you a future and a hope.”",
            textEs = "Esa promesa está en Jeremías 29:11: «Porque yo sé muy bien los planes que tengo para ustedes —afirma el Señor—, planes de bienestar y no de calamidad, a fin de darles un futuro y una esperanza».",
            contextEn = "Spoken through the prophet Jeremiah to encourage the exiles in Babylon never to lose hope.",
            contextEs = "Dios habló por el profeta Jeremías para sostener la esperanza de su pueblo en el exilio."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("be still and know", "estad quietos y conoced", "quédense quietos"),
            refEn = "Psalm 46:10",
            refEs = "Salmo 46:10",
            textEn = "That calming verse is Psalm 46:10: “Be still, and know that I am God; I will be exalted among the nations, I will be exalted in the earth.”",
            textEs = "Ese versículo de paz es el Salmo 46:10: «Quédense quietos, reconozcan que yo soy Dios; ¡yo seré exaltado entre las naciones!».",
            contextEn = "Psalm 46 celebrates God as our refuge and strength even when the waters roar.",
            contextEs = "El Salmo 46 proclama que Dios es nuestro refugio y fortaleza en toda tormenta."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("do not be afraid", "fear not", "no temas", "no tengas miedo"),
            refEn = "Isaiah 41:10 • Joshua 1:9 • Luke 1:30 • Matthew 28:20",
            refEs = "Isaías 41:10 • Josué 1:9 • Lucas 1:30 • Mateo 28:20",
            textEn = "“Do not be afraid” appears throughout Scripture! Classic verses include Isaiah 41:10 (“Fear not, for I am with you; be not dismayed, for I am your God”), Joshua 1:9 (“Be strong and courageous”), and Luke 1:30 (Archangel Gabriel to Mary: “Do not be afraid, Mary, for you have found favor with God”).",
            textEs = "«No temas» aparece en toda la Escritura. Destacan Isaías 41:10 («No temas, porque yo estoy contigo»), Josué 1:9 («Sé fuerte y valiente») y Lucas 1:30 (el Arcángel Gabriel a María: «No temas, María, porque has hallado gracia delante de Dios»).",
            contextEn = "God's most repeated reassurance from Genesis to Revelation.",
            contextEs = "Es el consuelo que Dios más repite a lo largo de toda la Biblia."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("all things work together for good", "todas las cosas cooperan para bien", "ayudan a bien"),
            refEn = "Romans 8:28",
            refEs = "Romanos 8:28",
            textEn = "That is Romans 8:28: “And we know that for those who love God all things work together for good, for those who are called according to His purpose.”",
            textEs = "Está en Romanos 8:28: «Sabemos que Dios dispone todas las cosas para el bien de quienes lo aman».",
            contextEn = "Part of St. Paul's triumphant chapter assuring us nothing can separate us from Christ's love.",
            contextEs = "Parte del gran capítulo donde San Pablo recuerda que nada nos separa del amor de Cristo."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("valley of the shadow of death", "valle de sombra de muerte", "cañada oscura"),
            refEn = "Psalm 23:4",
            refEs = "Salmo 23:4",
            textEn = "That is Psalm 23:4: “Even though I walk through the valley of the shadow of death, I will fear no evil, for You are with me; Your rod and Your staff, they comfort me.”",
            textEs = "Es el Salmo 23:4: «Aunque pase por el valle de sombra de muerte, no temeré mal alguno, porque Tú estás conmigo; tu vara y tu cayado me infunden aliento».",
            contextEn = "King David's timeless Shepherd Psalm of trust and protection.",
            contextEs = "El Salmo del Buen Pastor compuesto por el rey David."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("eye for an eye", "ojo por ojo", "turn the other cheek", "poner la otra mejilla"),
            refEn = "Exodus 21:24 & Matthew 5:38–39",
            refEs = "Éxodo 21:24 y Mateo 5:38–39",
            textEn = "“An eye for an eye” originally limited ancient retaliation in Exodus 21:24 and Leviticus 24:20. Then in the Sermon on the Mount (Matthew 5:38–39), Jesus fulfills and transforms it: “You have heard that it was said, ‘An eye for an eye and a tooth for a tooth.’ But I say to you... if anyone slaps you on the right cheek, turn to him the other also.”",
            textEs = "«Ojo por ojo» aparece en Éxodo 21:24 y Levítico 24:20 para limitar la venganza antigua. Luego Jesús lo transforma en el Sermón del Monte (Mateo 5:38–39) llamándonos al perdón y a poner la otra mejilla.",
            contextEn = "Christ elevates justice into active mercy and peacemaking.",
            contextEs = "Cristo eleva la justicia hacia la misericordia y la paz."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("two or three are gathered", "dos o tres reunidos"),
            refEn = "Matthew 18:20",
            refEs = "Mateo 18:20",
            textEn = "That is Jesus' promise in Matthew 18:20: “For where two or three are gathered in My name, there am I among them.”",
            textEs = "Es la promesa de Jesús en Mateo 18:20: «Porque donde dos o tres están reunidos en mi nombre, allí estoy yo en medio de ellos».",
            contextEn = "A reminder that Christ Himself is present whenever family or friends pray together.",
            contextEs = "Recuerda que Cristo está presente siempre que oramos en comunión."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("truth shall set you free", "truth will set you free", "verdad los hará libres", "verdad os hará libres"),
            refEn = "John 8:32",
            refEs = "Juan 8:32",
            textEn = "Jesus speaks those words in John 8:31–32: “If you abide in My word, you are truly My disciples, and you will know the truth, and the truth will set you free.”",
            textEs = "Jesús dijo esas palabras en Juan 8:31–32: «Si permanecen en mi palabra, serán verdaderamente mis discípulos; conocerán la verdad, y la verdad los hará libres».",
            contextEn = "True freedom flows from knowing Christ and walking in His light.",
            contextEs = "La verdadera libertad nace de permanecer en la palabra y luz de Cristo."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("god so loved the world", "de tal manera amó dios al mundo"),
            refEn = "John 3:16",
            refEs = "Juan 3:16",
            textEn = "That is John 3:16: “For God so loved the world, that He gave His only Son, that whoever believes in Him should not perish but have eternal life.”",
            textEs = "Es Juan 3:16: «Porque tanto amó Dios al mundo que dio a su Hijo unigénito, para que todo el que cree en Él no se pierda, sino que tenga vida eterna».",
            contextEn = "Spoken by Jesus during His nighttime conversation with Nicodemus.",
            contextEs = "Palabras de Jesús en su diálogo nocturno con Nicodemo."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("move mountains", "mustard seed", "mover montañas", "grano de mostaza"),
            refEn = "Matthew 17:20 & 1 Corinthians 13:2",
            refEs = "Mateo 17:20 y 1 Corintios 13:2",
            textEn = "Jesus speaks of mustard-seed faith moving mountains in Matthew 17:20: “Truly I tell you, if you have faith as small as a mustard seed, you can say to this mountain, ‘Move from here to there,’ and it will move. Nothing will be impossible for you.” (See also Mark 11:23 and 1 Corinthians 13:2.)",
            textEs = "Jesús habla de la fe como un grano de mostaza que mueve montañas en Mateo 17:20: «Si tuvieran fe como un grano de mostaza, dirían a esta montaña: “Trasládate de aquí allá”, y se trasladaría; y nada les sería imposible».",
            contextEn = "Even small, sincere faith placed in a great God works wonders.",
            contextEs = "Incluso una fe pequeña pero confiada en Dios obra maravillas."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("iron sharpens iron", "hierro con hierro se aguza"),
            refEn = "Proverbs 27:17",
            refEs = "Proverbios 27:17",
            textEn = "That is Proverbs 27:17: “As iron sharpens iron, so one person sharpens another.”",
            textEs = "Está en Proverbios 27:17: «El hierro se afila con el hierro, y el hombre en el trato con el hombre».",
            contextEn = "Wise friendships help us grow in virtue, honesty, and courage.",
            contextEs = "Las buenas amistades nos ayudan a crecer en virtud y sabiduría."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("ask and it shall be given", "ask and it will be given", "seek and you shall find", "pedid y se os dará", "pidan y se les dará"),
            refEn = "Matthew 7:7 & Luke 11:9",
            refEs = "Mateo 7:7 y Lucas 11:9",
            textEn = "That is Jesus' invitation in Matthew 7:7 (and Luke 11:9): “Ask, and it will be given to you; seek, and you will find; knock, and it will be opened to you.”",
            textEs = "Es la invitación de Jesús en Mateo 7:7 (y Lucas 11:9): «Pidan, y se les dará; busquen, y encontrarán; llamen, y se les abrirá».",
            contextEn = "From the Sermon on the Mount, encouraging persistent, childlike trust in our Heavenly Father.",
            contextEs = "Del Sermón del Monte, animándonos a orar con confianza filial."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("jesus wept", "jesús lloró", "jesus lloro"),
            refEn = "John 11:35",
            refEs = "Juan 11:35",
            textEn = "That is John 11:35—the shortest verse in the English Bible: “Jesus wept.” He wept with deep compassion beside Mary and Martha at the tomb of His friend Lazarus before raising him to life.",
            textEs = "Es Juan 11:35: «Jesús lloró». Lloró con profunda compasión junto a María y Marta ante la tumba de su amigo Lázaro antes de resucitarlo.",
            contextEn = "Shows the profound tenderness and human empathy of Christ's heart.",
            contextEs = "Muestra la ternura y compasión profunda del corazón de Jesús."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("pride goes before", "orgullo precede a la caída", "soberbia precede"),
            refEn = "Proverbs 16:18",
            refEs = "Proverbios 16:18",
            textEn = "That is Proverbs 16:18: “Pride goes before destruction, and a haughty spirit before a fall.”",
            textEs = "Está en Proverbios 16:18: «A la ruina precede la soberbia, y a la caída, el espíritu altivo».",
            contextEn = "Humility keeps our feet steady and our hearts open to grace.",
            contextEs = "La humildad nos mantiene firmes y abiertos a la gracia."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("train up a child", "instruye al niño"),
            refEn = "Proverbs 22:6",
            refEs = "Proverbios 22:6",
            textEn = "That is Proverbs 22:6: “Train up a child in the way he should go; even when he is old he will not depart from it.”",
            textEs = "Está en Proverbios 22:6: «Instruye al niño en el camino correcto, y aun en su vejez no lo abandonará».",
            contextEn = "The seeds of faith and kindness planted in childhood bear fruit for a lifetime.",
            contextEs = "Las semillas de fe y amor sembradas en la infancia dan fruto toda la vida."
        ),
        CuratedBibleQuoteEntry(
            matchPhrases = listOf("fearfully and wonderfully made", "formidable y maravillosamente"),
            refEn = "Psalm 139:14",
            refEs = "Salmo 139:14",
            textEn = "That is Psalm 139:14: “I praise You, for I am fearfully and wonderfully made. Wonderful are Your works; my soul knows it very well.”",
            textEs = "Es el Salmo 139:14: «Te alabo porque soy una creación admirable; ¡tus obras son maravillosas, y esto lo sé muy bien!».",
            contextEn = "Every human life is handcrafted with purpose and dignity by God.",
            contextEs = "Cada vida humana es obra preciosa y querida por Dios."
        )
    )

    fun matchCuratedQuote(queryLower: String): CuratedBibleQuoteEntry? {
        return curatedFamousQuotes.firstOrNull { entry ->
            entry.matchPhrases.any { phrase -> phrase in queryLower }
        }
    }

    /**
     * Searches the bundled Complete Offline Bibles (300,000+ verses in assets/bibles/)
     * first by exact phrase match, then by multi-keyword phrase scoring across every verse.
     */
    suspend fun searchCompleteOfflineBibles(
        context: Context,
        phrase: String,
        isEs: Boolean,
        translation: BibleTranslation
    ): Pair<String, List<OfflineBibleSearchHit>> = withContext(Dispatchers.Default) {
        val cleaned = phrase.trim()
        if (cleaned.length < 3) return@withContext "" to emptyList()

        val primaryId = CompleteOfflineBibleRepository.closestCompleteIdFor(translation.shortCode, isEs)
        val editionIdsToTry = buildList {
            add(primaryId)
            if (isEs) {
                if ("spaplatense" !in this) add("spaplatense")
                if ("sparv" !in this) add("sparv")
            } else {
                if ("bsb" !in this) add("bsb")
                if ("kjv" !in this) add("kjv")
            }
        }

        // Extract meaningful words for fuzzy phrase scoring if exact phrase isn't found
        val tokens = cleaned.lowercase()
            .replace(Regex("[^a-z0-9áéíóúüñ\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.length >= 3 && it !in stopWords }
            .distinct()

        for (editionId in editionIdsToTry) {
            val bible = runCatching {
                CompleteOfflineBibleRepository.loadBible(context, editionId)
            }.getOrNull() ?: continue

            // 1. Exact phrase search
            val exactHits = CompleteOfflineBibleRepository.searchBible(bible, cleaned, maxResults = 3)
            if (exactHits.isNotEmpty()) {
                return@withContext bible.edition.code to exactHits
            }

            // 2. Multi-keyword match (requires matching at least 2 meaningful words, or all words if <= 3)
            if (tokens.size >= 2) {
                val minRequired = if (tokens.size <= 3) tokens.size else maxOf(3, (tokens.size * 2) / 3)
                val scored = ArrayList<Pair<Int, OfflineBibleSearchHit>>(8)
                for (book in bible.books) {
                    for ((cIdx, chapter) in book.chapters.withIndex()) {
                        for ((vIdx, verse) in chapter.withIndex()) {
                            val vLower = verse.lowercase()
                            var matchCount = 0
                            for (tok in tokens) {
                                if (vLower.contains(tok)) matchCount++
                            }
                            if (matchCount >= minRequired) {
                                scored.add(
                                    matchCount to OfflineBibleSearchHit(
                                        bookIndex = book.index,
                                        bookName = book.name,
                                        chapterNumber = cIdx + 1,
                                        verseNumber = vIdx + 1,
                                        verseText = verse
                                    )
                                )
                            }
                        }
                    }
                }
                if (scored.isNotEmpty()) {
                    val topHits = scored
                        .sortedByDescending { it.first }
                        .take(3)
                        .map { it.second }
                    return@withContext bible.edition.code to topHits
                }
            }
        }
        "" to emptyList()
    }

    /**
     * Searches the 4,000+ Complete Offline Chronological Saints, Martyrs, Blessed & Venerables Index
     * by name or patronage when a figure isn't found in the 517-entry rich compendium.
     */
    suspend fun searchChronologicalSaintsOffline(
        context: Context,
        lower: String
    ): List<ChronologicalSaintRecord> = withContext(Dispatchers.Default) {
        val records = runCatching { OfflineChronologicalSaintsRepository.loadAll(context) }.getOrNull()
            ?: return@withContext emptyList()

        // Strip common question boilerplate to isolate the person or patronage being asked about
        val stripped = lower
            .replace(
                Regex("(tell me about|who was|who is|what about|patron saint of|saint of|martyr of|blessed|venerable|servant of god|saint|st\\.|cuéntame sobre|cuentame sobre|quién fue|quien fue|patrono de|patrona de|santo|santa|beato|beata|mártir|martir)"),
                " "
            )
            .replace(Regex("[^a-z0-9áéíóúüñ\\s]"), " ")
            .trim()
        val queryTokens = stripped.split(Regex("\\s+"))
            .filter { it.length >= 4 && it !in stopWords }
            .distinct()

        if (queryTokens.isEmpty()) return@withContext emptyList()

        val asksPatronage = "patron" in lower || "patrono" in lower || "patrona" in lower
        val scored = ArrayList<Pair<Int, ChronologicalSaintRecord>>(8)

        for (rec in records) {
            val nameLower = rec.name.lowercase()
            val patronLower = rec.patronageOrRole.lowercase()
            var score = 0
            if (stripped.length >= 5 && nameLower.contains(stripped)) {
                score += 10
            }
            for (tok in queryTokens) {
                if (nameLower.contains(tok)) score += 3
                if (asksPatronage && patronLower.contains(tok)) score += 4
            }
            if (score >= 3 && (score >= 4 || queryTokens.size == 1)) {
                scored.add(score to rec)
            }
        }

        scored.sortedByDescending { it.first }.take(3).map { it.second }
    }

    /**
     * Searches all 40+ offline Apparitions by title, location, seer, or keyword.
     */
    fun findMatchingApparition(lower: String): CompendiumApparition? {
        if (lower.length < 4) return null
        return OfflineApparitionsCompendiumData.allApparitions.firstOrNull { app ->
            val enKey = app.titleEn.lowercase()
                .removePrefix("our lady of ")
                .removePrefix("the ")
                .trim()
            val esKey = app.titleEs.lowercase()
                .removePrefix("nuestra señora de ")
                .removePrefix("nuestra señora del ")
                .removePrefix("virgen de ")
                .trim()
            val locEn = app.locationEn.lowercase().substringBefore(",").trim()
            val seerEn = app.visionaryEn.lowercase()
                .removePrefix("saint ").removePrefix("st. ").trim()
            (enKey.length >= 4 && lower.contains(enKey)) ||
                (esKey.length >= 4 && lower.contains(esKey)) ||
                (locEn.length >= 5 && lower.contains(locEn)) ||
                (seerEn.length >= 6 && lower.contains(seerEn))
        }
    }

    val biblicalVisionsAndProphecies: List<VisionOrProphecyEntry> = listOf(
        VisionOrProphecyEntry(
            keywords = listOf("isaiah", "isaías", "isaias", "immanuel", "emanuel", "suffering servant", "siervo sufriente", "messianic prophecy", "profecía mesiánica"),
            titleEn = "Prophecies of Isaiah (Immanuel & the Suffering Servant)",
            titleEs = "Profecías de Isaías (Emanuel y el Siervo Sufriente)",
            refEn = "Isaiah 7:14 • Isaiah 9:6 • Isaiah 53:3–5",
            refEs = "Isaías 7:14 • Isaías 9:6 • Isaías 53:3–5",
            bodyEn = "Seven centuries before Christ, the prophet Isaiah foretold the Virgin Birth of Immanuel (“God with us”, Isaiah 7:14), the Prince of Peace (Isaiah 9:6), and the Suffering Servant pierced for our healing (Isaiah 53:5)—prophecies fulfilled in Jesus Christ.",
            bodyEs = "Siete siglos antes de Cristo, el profeta Isaías anunció el nacimiento virginal de Emanuel («Dios con nosotros», Isaías 7:14), al Príncipe de Paz (Isaías 9:6) y al Siervo Sufriente herido para nuestra sanación (Isaías 53:5)."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("ezekiel", "ezequiel", "dry bones", "huesos secos", "chariot", "merkabah"),
            titleEn = "Ezekiel's Vision of the Valley of Dry Bones",
            titleEs = "Visión de Ezequiel del Valle de los Huesos Secos",
            refEn = "Ezekiel 37:1–14",
            refEs = "Ezequiel 37:1–14",
            bodyEn = "In Ezekiel 37, God carried the prophet in spirit to a valley of dry bones and commanded him to prophesy to the breath of life. As the bones came together and lived again, God promised He can breathe new life into any hopeless heart or broken nation.",
            bodyEs = "En Ezequiel 37, Dios mostró al profeta un valle de huesos secos que volvieron a la vida al soplar el Espíritu, prometiendo que Dios siempre puede renovar lo que parece perdido."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("daniel", "son of man", "hijo del hombre", "handwriting on the wall", "escritura en la pared", "four kingdoms"),
            titleEn = "Prophetic Visions of Daniel",
            titleEs = "Visiones Proféticas de Daniel",
            refEn = "Daniel 2 • Daniel 7:13–14 • Daniel 9",
            refEs = "Daniel 2 • Daniel 7:13–14 • Daniel 9",
            bodyEn = "In Daniel 7:13–14, the prophet saw “one like a Son of Man coming with the clouds of heaven” receiving an everlasting kingdom that shall never be destroyed—the very title Jesus adopted for Himself in the Gospels.",
            bodyEs = "En Daniel 7:13–14, el profeta vio a «uno semejante a un Hijo de Hombre viniendo sobre las nubes del cielo» recibir un reino eterno que jamás será destruido, el título que Jesús aplicó a sí mismo."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("revelation", "apocalypse", "apocalipsis", "patmos", "new jerusalem", "nueva jerusalén", "woman clothed with the sun", "mujer vestida de sol", "four horsemen"),
            titleEn = "St. John's Visions in the Book of Revelation (Patmos)",
            titleEs = "Visiones de San Juan en el Apocalipsis (Patmos)",
            refEn = "Revelation 1:9–18 • Revelation 12:1 • Revelation 21:1–5",
            refEs = "Apocalipsis 1:9–18 • Apocalipsis 12:1 • Apocalipsis 21:1–5",
            bodyEn = "Exiled on the island of Patmos, the Apostle John received apocalyptic visions of the Risen Christ, the Woman Clothed with the Sun (Rev 12:1), heavenly liturgy, and the New Jerusalem where God wipes away every tear and makes all things new (Rev 21:4–5). Above all, Revelation is a book of hope proclaiming Christ's victory.",
            bodyEs = "Desterrado en la isla de Patmos, el apóstol San Juan recibió visiones del Cristo resucitado, la Mujer Vestida de Sol (Ap 12:1) y la Nueva Jerusalén donde Dios enjugará toda lágrima y hará nuevas todas las cosas (Ap 21:4–5)."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("joel", "pentecost", "pentecostés", "pour out my spirit", "derramaré mi espíritu"),
            titleEn = "Prophecy of Joel & the Outpouring of the Holy Spirit",
            titleEs = "Profecía de Joel y el Derramamiento del Espíritu Santo",
            refEn = "Joel 2:28–29 • Acts 2:17–18",
            refEs = "Joel 2:28–29 • Hechos 2:17–18",
            bodyEn = "God promised through Joel: “I will pour out My Spirit on all flesh; your sons and daughters shall prophesy, your old men shall dream dreams, and your young men shall see visions.” St. Peter proclaimed this fulfilled on Pentecost morning in Acts 2.",
            bodyEs = "Dios prometió por Joel: «Derramaré mi Espíritu sobre toda carne; sus hijos e hijas profetizarán y verán visiones». San Pedro anunció su cumplimiento en Pentecostés (Hechos 2)."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("damascus", "damasco", "paul's vision", "saul", "saulo", "joppa", "jope", "peter's vision"),
            titleEn = "Apostolic Visions of St. Paul (Damascus) & St. Peter (Joppa)",
            titleEs = "Visiones Apostólicas de San Pablo (Damasco) y San Pedro (Jope)",
            refEn = "Acts 9:3–6 • Acts 10:9–16",
            refEs = "Hechos 9:3–6 • Hechos 10:9–16",
            bodyEn = "On the road to Damascus (Acts 9), Saul encountered the blinding glory of the Risen Jesus and became St. Paul, Apostle to the Nations. In Joppa (Acts 10), St. Peter's rooftop vision revealed that God welcomes people of every nation and background without partiality.",
            bodyEs = "Camino a Damasco (Hechos 9), Saulo vio al Señor resucitado y se convirtió en San Pablo. En Jope (Hechos 10), la visión de San Pedro reveló que Dios acoge con amor a personas de toda nación."
        ),
        VisionOrProphecyEntry(
            keywords = listOf("faustina", "divine mercy", "divina misericordia", "sacred heart", "sagrado corazón", "margaret mary", "margarita maría", "hildegard", "john bosco", "juan bosco", "two pillars", "dos columnas"),
            titleEn = "Approved Mystical Visions of the Saints",
            titleEs = "Visiones Místicas Aprobadas de los Santos",
            refEn = "Divine Mercy (1931) • Sacred Heart (1673) • St. John Bosco's Dream (1862)",
            refEs = "Divina Misericordia (1931) • Sagrado Corazón (1673) • Sueño de Don Bosco (1862)",
            bodyEn = "Across history, Christ granted tender mystical visions to humble saints—such as Jesus revealing His Sacred Heart to St. Margaret Mary Alacoque (1673), the Rays of Divine Mercy to St. Faustina Kowalska (1931, “Jesus, I trust in You”), St. Hildegard's luminous visions of creation, and St. John Bosco's prophetic dream of the Church anchored between the Eucharist and Mary.",
            bodyEs = "A lo largo de la historia, Cristo concedió visiones de ternura a santos humildes: el Sagrado Corazón a Santa Margarita María (1673), la Divina Misericordia a Santa Faustina (1931, «Jesús, en Ti confío»), las visiones de Santa Hildegarda y el sueño de San Juan Bosco de las Dos Columnas."
        )
    )

    fun matchVisionOrProphecy(lower: String): VisionOrProphecyEntry? {
        return biblicalVisionsAndProphecies.firstOrNull { entry ->
            entry.keywords.any { kw -> kw in lower }
        }
    }

    fun asksAboutApparitionsVisionsOrProphecies(lower: String): Boolean {
        return listOf(
            "apparition", "apparitions", "vision", "visions", "prophecy", "prophecies", "prophet",
            "prophetic", "marian", "seer", "visionary", "private revelation", "miracle of the sun",
            "aparición", "aparicion", "apariciones", "visión", "visiones", "profecía", "profecia",
            "profecías", "profecias", "profeta", "vidente", "revelación privada"
        ).any { it in lower }
    }

    fun asksAboutSaintsHierarchyOrCategory(lower: String): Boolean {
        return listOf(
            "saint", "saints", "martyr", "martyrs", "blessed", "beatified", "venerable", "venerables",
            "canonized", "canonization", "patron saint", "servant of god",
            "santo", "santos", "santa", "mártir", "martir", "mártires", "martires", "beato", "beatos",
            "beata", "venerable", "venerables", "canonización", "canonizacion", "patrono", "patrona"
        ).any { it in lower }
    }
}
