package com.example.data.ai

import android.content.Context
import com.example.data.model.AppLanguage
import com.example.data.model.BibleTranslation
import com.example.data.model.CompanionMode
import com.example.data.model.CompendiumSaint
import com.example.data.model.MessageSender
import com.example.data.offline.LifeMomentFeeling
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineHomeschoolCurriculumData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium

/**
 * Instant, 100% on-device spiritual companion engine used when the device is offline
 * or when the user chooses Instant Offline Chat Mode in Converse.
 *
 * Powers offline Bible Quote & Verse Lookup across 12 Complete Offline Bibles (300,000+ verses),
 * 517 illustrated Saints + 4,000+ Chronological Saints/Martyrs/Blessed/Venerables, 40+ Apparitions,
 * Biblical Visions & Prophecies, Psalms for Emotions/Recovery, 65+ Prayers/Rosary, K–6 Homeschool,
 * and the complete App/Settings guide.
 */
object OfflineAiCompanionEngine {

    /**
     * Async entry point used by SacredLightViewModel so offline queries can search the full
     * bundled Complete Offline Bibles (assets/bibles/) and the 4,000+ Chronological Saints Index.
     */
    suspend fun generateReplyAsync(
        context: Context?,
        userMessage: String,
        mode: CompanionMode,
        kidsMode: Boolean,
        language: AppLanguage,
        translation: BibleTranslation
    ): List<GeneratedDialogueTurn> {
        val isEs = language == AppLanguage.SPANISH
        val q = userMessage.trim()
        val lower = q.lowercase()
        val offlineTag = if (isEs) "Sin internet • ${translation.shortCode}" else "Offline • ${translation.shortCode}"

        // 1. Bible Quote & Verse Finder ("Where in the Bible does it say X?")
        if (OfflineAiLookupHelpers.isBibleQuoteLookup(lower)) {
            val extracted = OfflineAiLookupHelpers.extractBibleQuoteQuery(q)
            val queryLower = extracted.lowercase().ifBlank { lower }

            // 1a. Check curated famous quotes & common misattributions first
            OfflineAiLookupHelpers.matchCuratedQuote(queryLower)?.let { curated ->
                val ref = if (isEs) curated.refEs else curated.refEn
                val body = if (isEs) {
                    "${curated.textEs} ${curated.contextEs} ¿Te gustaría buscar otro versículo o leer ese capítulo completo en Biblias del Mundo?"
                } else {
                    "${curated.textEn} ${curated.contextEn} Would you like to look up another verse or read that full chapter in World Bibles?"
                }
                val maryNote = if (isEs) {
                    "La Palabra de Dios es lámpara para nuestros pasos (Salmo 119:105). Guarda esta cita en tu corazón hoy."
                } else {
                    "God's Word is a lamp to our feet (Psalm 119:105). Hold this verse close in your heart today."
                }
                return formatTurns(mode, isEs, kidsMode, body, maryNote, "$ref • $offlineTag")
            }

            // 1b. Search across all 31,000+ verses in the bundled Complete Offline Bible
            if (context != null && extracted.length >= 3) {
                val (editionCode, hits) = OfflineAiLookupHelpers.searchCompleteOfflineBibles(
                    context = context,
                    phrase = extracted,
                    isEs = isEs,
                    translation = translation
                )
                if (hits.isNotEmpty()) {
                    val primary = hits.first()
                    val extras = hits.drop(1).joinToString("; ") { it.reference }
                    val core = if (isEs) {
                        buildString {
                            append("Encontré esa cita en ${primary.reference} ($editionCode): “${primary.verseText}”")
                            if (extras.isNotBlank()) append(" También aparece en: $extras.")
                            append(" Puedes abrir el capítulo completo sin internet en Tesoro → Biblias del Mundo. ¿Quieres explorar otro versículo?")
                        }
                    } else {
                        buildString {
                            append("I found that passage in ${primary.reference} ($editionCode): “${primary.verseText}”")
                            if (extras.isNotBlank()) append(" Related matches also appear in: $extras.")
                            append(" You can read the full chapter offline anytime in Treasury → World Bibles. Would you like to look up another verse?")
                        }
                    }
                    val maryNote = if (isEs) {
                        "Cada versículo de la Escritura nos acerca a Jesús. Pregúntame cualquier otra frase bíblica que desees encontrar."
                    } else {
                        "Every verse of Scripture draws us closer to Jesus. Ask me any other Bible phrase you want to locate!"
                    }
                    return formatTurns(mode, isEs, kidsMode, core, maryNote, "${primary.reference} ($editionCode) • $offlineTag")
                }
            }

            val fallbackBody = if (isEs) {
                "No encontré exactamente «$extracted» palabra por palabra en la búsqueda rápida sin internet (las traducciones cambian algunas palabras). Prueba con 2 a 4 palabras clave del versículo, usa el buscador en Tesoro → Biblias del Mundo, o conéctate a internet para una búsqueda semántica completa."
            } else {
                "I did not find the exact wording “$extracted” in the offline verse index (translations vary slightly in wording). Try asking with 2–4 distinctive words from the verse, search directly in Treasury → World Bibles, or go online for full phrase-and-paraphrase matching!"
            }
            val maryNote = if (isEs) {
                "Con gusto te ayudo a encontrar cualquier pasaje. ¿Recuerdas alguna otra palabra clave o quién lo dijo?"
            } else {
                "I would love to help track down that passage—do you remember another key word or who spoke it?"
            }
            return formatTurns(
                mode, isEs, kidsMode, fallbackBody, maryNote,
                (if (isEs) "Buscador Bíblico Offline" else "Offline Bible Verse Finder") + " • $offlineTag"
            )
        }

        // 2. Core Faith Primer: Adoration (Latria), Veneration (Dulia), Hyperdulia, meaning of "Catholic"
        if (listOf("dulia", "hyperdulia", "hiperdulía", "hiperdulia", "latria", "latría", "veneration", "veneración", "veneracion", "meaning of catholic", "what does catholic mean", "significa católico", "significa catolico", "worship mary", "adoran a maría").any { it in lower }) {
            val body = if (isEs) {
                "La Adoración (latría) pertenece EXCLUSIVAMENTE a Dios (Mateo 4:10). La Veneración (dulía) es el cariño y respeto hacia los santos y ángeles como hermanos mayores en la fe—nunca adoración divina. La Hiperdulía es la veneración especial a la Virgen María como Madre de Jesús, siempre infinitamente por debajo de la adoración a Dios. Y «Católico» (del griego katholikós) significa «universal»: una fe de amor y respeto abierta a toda la humanidad y a toda la creación. Puedes escuchar esta guía completa al inicio de la pantalla Hoy."
            } else {
                "Adoration (latria) belongs to God ALONE (Matthew 4:10). Veneration (dulia) is loving honor and gratitude for saints and angels—never divine worship. Hyperdulia is special honor for Holy Mother Mary as Jesus' mother, still infinitely below worshiping God. And “Catholic” (from Greek katholikos) simply means “universal”—welcoming every human family in Jesus' law of love and respect for everyone and all of God's creation! You can also explore this guide right on the front of the Today screen."
            }
            val maryNote = if (isEs) {
                "Como digo en el Evangelio: «Hagan lo que Él les diga» (Juan 2:5). Toda veneración verdadera siempre conduce a amar a Dios y al prójimo."
            } else {
                "As I said at Cana, “Do whatever He tells you” (John 2:5). Every true honor given to the saints points straight to God's love."
            }
            return formatTurns(mode, isEs, kidsMode, body, maryNote, "Matthew 4:10 • John 2:5 • Galatians 3:28 • $offlineTag")
        }

        // 2b. Stigmata quick offline handler
        if ("stigmata" in lower || "estigma" in lower) {
            val body = if (isEs) {
                "Los estigmas son signos visibles o invisibles que recuerdan las llagas de la Pasión de Cristo, vividos con humildad por santos canonizados como San Francisco de Asís, Santa Catalina de Siena, Santa Gema Galgani y San Padre Pío, así como casos históricos menos conocidos en discernimiento. La verdadera santidad siempre se mide por el amor y la misericordia. Abre Tesoro → Apariciones y Estigmas → Estigmas para explorar los 17 perfiles completos."
            } else {
                "Religious stigmata are visible or invisible marks recalling the wounds of Christ's Passion—borne with humility by canonized saints like St. Francis of Assisi, St. Catherine of Siena, St. Gemma Galgani, and St. Padre Pio, as well as lesser-known historical cases under discernment. True holiness is always measured by love and humility. Open Treasury → Apparitions & Stigmata → Stigmata to explore all 17 profiles offline!"
            }
            val maryNote = if (isEs) {
                "Las heridas de amor de Jesús nos recuerdan cuán profundamente somos amados y llamados a compadecernos de quienes sufren."
            } else {
                "Christ's wounds remind us how deeply we are loved and how tenderly we are called to care for those who suffer."
            }
            return formatTurns(mode, isEs, kidsMode, body, maryNote, "Galatians 6:17 • Treasury → Apparitions & Stigmata • $offlineTag")
        }

        // 2c. Specific Apparition, Biblical Vision, or Prophecy lookup
        matchApparitionVisionOrProphecyReply(lower, isEs, mode, kidsMode, offlineTag)?.let { return it }

        // 3. Specific Saint / Blessed / Martyr / Venerable lookup (517 rich + 4,000+ chronological index)
        val matchedSaint = findMatchingSaint(lower)
        if (matchedSaint != null) {
            return buildRichSaintReply(matchedSaint, isEs, mode, kidsMode, offlineTag)
        }

        if (context != null && (OfflineAiLookupHelpers.asksAboutSaintsHierarchyOrCategory(lower) ||
                "who was " in lower || "tell me about " in lower || "quién fue " in lower || "quien fue " in lower)
        ) {
            val chronoMatches = OfflineAiLookupHelpers.searchChronologicalSaintsOffline(context, lower)
            if (chronoMatches.isNotEmpty()) {
                val top = chronoMatches.first()
                // If linked to an in-app rich saint, use the rich biography!
                val linkedInApp = top.inAppSaintId?.let { id ->
                    OfflineSaintsCompendium.allSaints.firstOrNull { it.id == id }
                }
                if (linkedInApp != null) {
                    return buildRichSaintReply(linkedInApp, isEs, mode, kidsMode, offlineTag)
                }
                val others = chronoMatches.drop(1).joinToString(", ") { it.displayName(isEs) }
                val datesText = listOfNotNull(
                    top.birthDisplay.takeIf { it.isNotBlank() }?.let { if (isEs) "nac. $it" else "b. $it" },
                    top.deathDisplay.takeIf { it.isNotBlank() }?.let { if (isEs) "m. $it" else "d. $it" }
                ).joinToString(" – ")
                val core = if (isEs) {
                    buildString {
                        append("${top.displayName(true)} (${top.statusBadge(true)}, siglo ${top.century}")
                        if (datesText.isNotBlank()) append(", $datesText")
                        append(")")
                        if (top.feastDay.isNotBlank()) append(" se celebra el ${top.feastDay}.") else append(".")
                        if (top.patronageOrRole.isNotBlank()) append(" Patronazgo / vocación: ${top.patronageOrRole}.")
                        if (others.isNotBlank()) append(" Otros testigos relacionados: $others.")
                        append(" Puedes ver su ficha y enlace completo en Tesoro → Cronología Santos (4,000+). ¿Sobre qué otro santo, mártir o beato deseas saber?")
                    }
                } else {
                    buildString {
                        append("${top.displayName(false)} (${top.statusBadge(false)}, ${top.century}th century")
                        if (datesText.isNotBlank()) append(", $datesText")
                        append(")")
                        if (top.feastDay.isNotBlank()) append(" has a feast day on ${top.feastDay}.") else append(".")
                        if (top.patronageOrRole.isNotBlank()) append(" Patronage / role: ${top.patronageOrRole}.")
                        if (others.isNotBlank()) append(" Related witnesses in the timeline: $others.")
                        append(" Explore all 4,000+ entries in Treasury → Saints Timeline (4,000+). Which other saint, martyr, blessed, or venerable would you like to learn about?")
                    }
                }
                val maryNote = if (isEs) {
                    "Una gran nube de testigos nos rodea con amor (Hebreos 12:1). Cada santo y mártir refleja la luz de Cristo."
                } else {
                    "We are surrounded by such a great cloud of witnesses (Hebrews 12:1). Every saint, martyr, blessed, and venerable reflects Christ's light."
                }
                return formatTurns(
                    mode, isEs, kidsMode, core, maryNote,
                    "${top.displayName(isEs)} (${top.statusBadge(isEs)}) • $offlineTag"
                )
            }
        }

        // Delegate to synchronous engine for general Saint categories, App Help, Feelings, Prayers, Homeschool & General
        return generateReply(
            userMessage = userMessage,
            mode = mode,
            kidsMode = kidsMode,
            language = language,
            translation = translation
        )
    }

    fun generateReply(
        userMessage: String,
        mode: CompanionMode,
        kidsMode: Boolean,
        language: AppLanguage,
        translation: BibleTranslation
    ): List<GeneratedDialogueTurn> {
        val isEs = language == AppLanguage.SPANISH
        val q = userMessage.trim()
        val lower = q.lowercase()
        val offlineTag = if (isEs) "Sin internet • ${translation.shortCode}" else "Offline • ${translation.shortCode}"

        // 1. Bible Quote & Verse Finder (synchronous curated matches)
        if (OfflineAiLookupHelpers.isBibleQuoteLookup(lower)) {
            val extracted = OfflineAiLookupHelpers.extractBibleQuoteQuery(q)
            val queryLower = extracted.lowercase().ifBlank { lower }
            OfflineAiLookupHelpers.matchCuratedQuote(queryLower)?.let { curated ->
                val ref = if (isEs) curated.refEs else curated.refEn
                val body = if (isEs) {
                    "${curated.textEs} ${curated.contextEs} ¿Te gustaría buscar otro versículo bíblico?"
                } else {
                    "${curated.textEn} ${curated.contextEn} Would you like to look up another Bible verse?"
                }
                val maryNote = if (isEs) {
                    "La Palabra de Dios ilumina cada paso (Salmo 119:105). Guarda este pasaje en tu corazón."
                } else {
                    "God's Word lights every step (Psalm 119:105). Keep this verse close to your heart."
                }
                return formatTurns(mode, isEs, kidsMode, body, maryNote, "$ref • $offlineTag")
            }
        }

        // 2. Core Faith Primer: Adoration (Latria), Veneration (Dulia), Hyperdulia, meaning of "Catholic"
        if (listOf("dulia", "hyperdulia", "hiperdulía", "hiperdulia", "latria", "latría", "veneration", "veneración", "veneracion", "meaning of catholic", "what does catholic mean", "significa católico", "significa catolico", "worship mary", "adoran a maría").any { it in lower }) {
            val body = if (isEs) {
                "La Adoración (latría) pertenece EXCLUSIVAMENTE a Dios (Mateo 4:10). La Veneración (dulía) es el cariño y respeto hacia los santos y ángeles como hermanos mayores en la fe—nunca adoración divina. La Hiperdulía es la veneración especial a la Virgen María como Madre de Jesús, siempre infinitamente por debajo de la adoración a Dios. Y «Católico» (del griego katholikós) significa «universal»: una fe de amor y respeto abierta a toda la humanidad y a toda la creación. Puedes escuchar esta guía completa al inicio de la pantalla Hoy."
            } else {
                "Adoration (latria) belongs to God ALONE (Matthew 4:10). Veneration (dulia) is loving honor and gratitude for saints and angels—never divine worship. Hyperdulia is special honor for Holy Mother Mary as Jesus' mother, still infinitely below worshiping God. And “Catholic” (from Greek katholikos) simply means “universal”—welcoming every human family in Jesus' law of love and respect for everyone and all of God's creation! You can also explore this guide right on the front of the Today screen."
            }
            val maryNote = if (isEs) {
                "Como digo en el Evangelio: «Hagan lo que Él les diga» (Juan 2:5). Toda veneración verdadera siempre conduce a amar a Dios y al prójimo."
            } else {
                "As I said at Cana, “Do whatever He tells you” (John 2:5). Every true honor given to the saints points straight to God's love."
            }
            return formatTurns(mode, isEs, kidsMode, body, maryNote, "Matthew 4:10 • John 2:5 • Galatians 3:28 • $offlineTag")
        }

        // 2b. Stigmata quick offline handler
        if ("stigmata" in lower || "estigma" in lower) {
            val body = if (isEs) {
                "Los estigmas son signos visibles o invisibles que recuerdan las llagas de la Pasión de Cristo, vividos con humildad por santos canonizados como San Francisco de Asís, Santa Catalina de Siena, Santa Gema Galgani y San Padre Pío, así como casos históricos menos conocidos en discernimiento. La verdadera santidad siempre se mide por el amor y la misericordia. Abre Tesoro → Apariciones y Estigmas → Estigmas para explorar los 17 perfiles completos."
            } else {
                "Religious stigmata are visible or invisible marks recalling the wounds of Christ's Passion—borne with humility by canonized saints like St. Francis of Assisi, St. Catherine of Siena, St. Gemma Galgani, and St. Padre Pio, as well as lesser-known historical cases under discernment. True holiness is always measured by love and humility. Open Treasury → Apparitions & Stigmata → Stigmata to explore all 17 profiles offline!"
            }
            val maryNote = if (isEs) {
                "Las heridas de amor de Jesús nos recuerdan cuán profundamente somos amados y llamados a compadecernos de quienes sufren."
            } else {
                "Christ's wounds remind us how deeply we are loved and how tenderly we are called to care for those who suffer."
            }
            return formatTurns(mode, isEs, kidsMode, body, maryNote, "Galatians 6:17 • Treasury → Apparitions & Stigmata • $offlineTag")
        }

        // 2c. Apparitions, Visions & Prophecies
        matchApparitionVisionOrProphecyReply(lower, isEs, mode, kidsMode, offlineTag)?.let { return it }

        // 3. Specific Saint / Blessed / Martyr / Venerable lookup across all 517 bundled entries
        val matchedSaint = findMatchingSaint(lower)
        if (matchedSaint != null) {
            return buildRichSaintReply(matchedSaint, isEs, mode, kidsMode, offlineTag)
        }

        // 4. General Saints / Martyrs / Blessed / Venerables questions
        if (OfflineAiLookupHelpers.asksAboutSaintsHierarchyOrCategory(lower) && !("where" in lower && "tab" in lower)) {
            val body = if (isEs) {
                "En la tradición cristiana reconocemos a los testigos de la fe en varias etapas: un Siervo de Dios inicia su causa; un Venerable es reconocido por sus virtudes heroicas; un Beato (o Mártir) es celebrado por su santidad o entrega de la vida por Cristo; y un Santo canonizado es propuesto a toda la Iglesia universal. En Tesoro → Cronología Santos (4,000+) puedes recorrer 21 siglos de santos, mártires, beatos y venerables, además de 517 biografías ilustradas. ¿De qué santo o mártir te gustaría saber más?"
            } else {
                "In Christian tradition, holy witnesses are honored across stages: a Servant of God has an open cause; a Venerable is recognized for heroic virtue; a Blessed (Beatified) or Martyr is honored for holiness or giving their life for Christ; and a Canonized Saint is celebrated across the universal Church. Open Treasury → Saints Timeline (4,000+) to explore 21 centuries of saints, martyrs, blessed & venerables, plus 517 illustrated lives! Which saint, martyr, blessed, or venerable would you like to ask about?"
            }
            val maryNote = if (isEs) {
                "Todos estamos llamados a la santidad en los gestos pequeños de amor diario (Hebreos 12:1)."
            } else {
                "Each of us is called to everyday holiness through small acts of great love (Hebrews 12:1)."
            }
            return formatTurns(
                mode, isEs, kidsMode, body, maryNote,
                (if (isEs) "Hebreos 12:1 • Santos, Mártires, Beatos y Venerables" else "Hebrews 12:1 • Saints, Martyrs, Blessed & Venerables") + " • $offlineTag"
            )
        }

        // 5. App navigation & Settings helper
        val appGuide = matchAppOrSettingsHelp(lower, isEs)
        if (appGuide != null) {
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = appGuide.first,
                secondaryMaryBody = if (isEs) {
                    "Estoy aquí contigo para guiarte paso a paso. ¿Hay alguna otra función o ajuste que te gustaría explorar hoy?"
                } else {
                    "I am right beside you to guide every step. Is there another sanctuary or setting you would like to explore today?"
                },
                reference = "${appGuide.second} • $offlineTag"
            )
        }

        // 6. Emotions, Addiction/Alcoholism Recovery, Depression, Anxiety, Grief & Life Decisions
        val matchedFeeling = detectLifeFeeling(lower)
        if (matchedFeeling != null) {
            val candidates = OfflineLifeMomentsScriptureData.entries.filter { it.feeling == matchedFeeling }
            val picked = candidates.getOrNull(kotlin.math.abs(q.hashCode()) % candidates.size.coerceAtLeast(1))
            if (picked != null) {
                val extraSupport = if (matchedFeeling == LifeMomentFeeling.ADDICTION_RECOVERY || matchedFeeling == LifeMomentFeeling.DEPRESSION_DARKNESS) {
                    if (isEs) {
                        " No hay vergüenza en pedir ayuda: apóyate también en seres queridos, un consejero o apoyo gratuito 24/7 (988 o SAMHSA 1-800-662-4357)."
                    } else {
                        " There is zero shame in reaching out—please also lean on loved ones, a counselor, or free 24/7 confidential support (988 or SAMHSA 1-800-662-4357)."
                    }
                } else ""
                val verseText = picked.verse(isEs)
                val refText = picked.reference(isEs)
                val comfort = picked.commentary(isEs)
                val core = if (isEs) {
                    "Mi corazón está muy cerca de ti ahora mismo. Escucha esta promesa de $refText: “$verseText” $comfort$extraSupport ¿Quieres compartir un poco más sobre lo que llevas en el corazón hoy?"
                } else {
                    "My heart is so close to yours right now. Hear this promise from $refText: “$verseText” $comfort$extraSupport Would you like to share a little more about what is on your heart today?"
                }
                val maryNote = if (isEs) {
                    "Hijo querido, respira despacio y descansa bajo mi manto de paz. Dios te ama sin medida y nunca caminas solo."
                } else {
                    "Dear child, take a slow breath and rest beneath my mantle of peace. God loves you beyond measure, and you never walk alone."
                }
                return formatTurns(
                    mode = mode,
                    isEs = isEs,
                    kidsMode = kidsMode,
                    coreBody = core,
                    secondaryMaryBody = maryNote,
                    reference = "$refText • $offlineTag"
                )
            }
        }

        // 7. Prayer / Rosary / Novena request
        if (listOf("pray", "prayer", "rosary", "novena", "oración", "oracion", "rezar", "rosario", "ave maria", "our father", "padre nuestro").any { it in lower }) {
            val matchedPrayer = OfflinePrayersAndRosaryData.prayers.firstOrNull { p ->
                lower.contains(p.titleEn.lowercase().take(10)) || lower.contains(p.titleEs.lowercase().take(10))
            } ?: OfflinePrayersAndRosaryData.prayers[kotlin.math.abs(q.hashCode()) % OfflinePrayersAndRosaryData.prayers.size]
            val body = if (isEs) {
                "Oremos juntos con todo el corazón (${matchedPrayer.titleEs}): “${matchedPrayer.bodyEs.take(260)}” ¿Por quién o qué intención te gustaría que oremos ahora?"
            } else {
                "Let us pray together from the heart (${matchedPrayer.titleEn}): “${matchedPrayer.bodyEn.take(260)}” Who or what intention would you love to lift up in prayer right now?"
            }
            val maryNote = if (isEs) {
                "Cada oración sencilla sube al cielo como un perfume de amor. También tienes más de 65 oraciones, el Rosario y Novenas offline en Tesoro → Oraciones."
            } else {
                "Every simple prayer rises to heaven like sweet incense. You also have 65+ prayers, the Rosary, and Novenas ready offline in Treasury → Prayers."
            }
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = body,
                secondaryMaryBody = maryNote,
                reference = "${if (isEs) matchedPrayer.titleEs else matchedPrayer.titleEn} • $offlineTag"
            )
        }

        // 8. K-6 Homeschool / Kids learning / Earth & Animals / Nature
        if (listOf("homeschool", "math", "science", "grade", "school", "escuela", "matemáticas", "ciencia", "earth", "animal", "planet", "plant", "tierra", "naturaleza", "nature").any { it in lower }) {
            val lesson = OfflineHomeschoolCurriculumData.allLessons.firstOrNull { l ->
                lower.contains(l.subject.labelEn.lowercase().take(4)) ||
                    lower.contains(l.subject.labelEs.lowercase().take(4)) ||
                    lower.contains(l.grade.fullTitleEn.lowercase().take(5))
            } ?: OfflineHomeschoolCurriculumData.allLessons[kotlin.math.abs(q.hashCode()) % OfflineHomeschoolCurriculumData.allLessons.size]
            val core = if (isEs) {
                "¡Qué maravillosa curiosidad! En nuestra Academia de Educación en Casa (${lesson.grade.fullTitleEs} • ${lesson.subject.labelEs}): ${lesson.titleEs}. ${lesson.lessonTextEs.take(240)} Recuerda ${lesson.keyScriptureRef}. ¿Qué te gustaría aprender o practicar a continuación?"
            } else {
                "What wonderful curiosity! From our K–6 Faith Homeschool Academy (${lesson.grade.fullTitleEn} • ${lesson.subject.labelEn}): ${lesson.titleEn}. ${lesson.lessonTextEn.take(240)} Remember ${lesson.keyScriptureRef}. What would you love to explore or practice next?"
            }
            val maryNote = if (isEs) {
                "¡Aprender con amor y cuidar la creación de Dios alegra tanto al cielo! Puedes abrir todas las 49 lecciones offline en Jardín Infantil → Homeschool."
            } else {
                "Learning with wonder and caring for God's earth brings such joy to heaven! You can open all 49 offline lessons anytime in Kids Garden → Homeschool."
            }
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = core,
                secondaryMaryBody = maryNote,
                reference = "${lesson.keyScriptureRef} • $offlineTag"
            )
        }

        // 9. General warm, Scripture-grounded offline conversation
        val generalPassages = if (isEs) {
            listOf(
                Triple("Salmo 23:1–3", "El Señor es mi pastor, nada me falta; en verdes praderas me hace descansar y renueva mis fuerzas.", "Camina con calma hoy sabiendo que el Amor de Dios guía cada paso tuyo."),
                Triple("Proverbios 3:5–6", "Confía en el Señor de todo corazón y no te apoyes en tu propia prudencia; Él enderezará tus caminos.", "Cuando le entregas tus planes a Dios con humildad, la claridad llega en el momento justo."),
                Triple("Mateo 11:28–29", "Vengan a mí todos los que están cansados y agobiados, y yo les daré descanso.", "Nunca tienes que cargar el peso del día solo; aquí tienes un lugar de paz."),
                Triple("Filipenses 4:6–7", "No se inquieten por nada; presenten a Dios sus peticiones con gratitud, y su paz guardará sus corazones.", "La gratitud y la oración transforman cualquier preocupación en serenidad."),
                Triple("1 Corintios 13:4–7", "El amor es paciente, es servicial; todo lo espera, todo lo soporta.", "Cada pequeño gesto de bondad hoy refleja la luz de Cristo al mundo.")
            )
        } else {
            listOf(
                Triple("Psalm 23:1–3", "The Lord is my shepherd; I shall not want. He restores my soul and leads me beside still waters.", "Walk gently today knowing God's faithful love guides every step before you."),
                Triple("Proverbs 3:5–6", "Trust in the Lord with all your heart and lean not on your own understanding; He will make straight your paths.", "When you place your questions in God's hands, clarity arrives right on time."),
                Triple("Matthew 11:28–29", "Come to me, all who labor and are heavy laden, and I will give you rest.", "You never have to carry the weight of today alone; peace is always waiting right here."),
                Triple("Philippians 4:6–7", "Do not be anxious about anything, but in everything by prayer and thanksgiving let your requests be made known to God.", "Gratitude and honest prayer gently turn restless thoughts into steady peace."),
                Triple("1 Corinthians 13:4–7", "Love is patient and kind; it bears all things, hopes all things, endures all things.", "Every small act of kindness you share today radiates Christ's light into the world.")
            )
        }
        val (ref, verse, insight) = generalPassages[kotlin.math.abs(q.hashCode()) % generalPassages.size]
        val core = if (isEs) {
            if (kidsMode) {
                "¡Qué alegría hablar contigo hoy! Recuerda este hermoso versículo de $ref: “$verse” $insight ¿Qué es lo más bonito que te pasó hoy o qué historia te gustaría escuchar?"
            } else {
                "La paz esté contigo. Gracias por abrirme tu corazón. Medita en $ref: “$verse” $insight Puedes preguntarme «¿Dónde dice la Biblia...?», sobre cualquier santo, mártir o beato, o sobre apariciones y profecías."
            }
        } else {
            if (kidsMode) {
                "I am so happy to talk with you today! Remember this bright Bible verse from $ref: “$verse” $insight What was the nicest part of your day, or what story would you love to hear?"
            } else {
                "Peace be with you, dear friend. Thank you for opening your heart. Reflect on $ref: “$verse” $insight You can also ask me “Where in the Bible does it say...?”, ask about any saint, martyr, blessed, or venerable, or ask about apparitions, visions, and prophecies!"
            }
        }
        val maryNote = if (isEs) {
            "Qué hermoso acompañarte incluso sin conexión a internet. Guarda estas palabras en tu corazón y pregúntame lo que necesites."
        } else {
            "How sweet it is to walk with you even completely offline. Treasure these words in your heart, and ask anything you need anytime."
        }

        return formatTurns(
            mode = mode,
            isEs = isEs,
            kidsMode = kidsMode,
            coreBody = core,
            secondaryMaryBody = maryNote,
            reference = "$ref • $offlineTag"
        )
    }

    private fun buildRichSaintReply(
        matchedSaint: CompendiumSaint,
        isEs: Boolean,
        mode: CompanionMode,
        kidsMode: Boolean,
        offlineTag: String
    ): List<GeneratedDialogueTurn> {
        val feast = OfflineSaintsCompendium.formatFeastDate(matchedSaint.month, matchedSaint.day, isEs)
        val statusLabel = if (isEs) matchedSaint.canonizationStatus.badgeEs else matchedSaint.canonizationStatus.badgeEn
        val martyrNote = if (matchedSaint.isMartyr) (if (isEs) " • Mártir" else " • Martyr") else ""
        val patronage = if (isEs) matchedSaint.patronageEs else matchedSaint.patronageEn
        val core = if (isEs) {
            "${matchedSaint.nameEs} ($statusLabel$martyrNote, fiesta el $feast; patronazgo: $patronage) es un testimonio precioso: ${matchedSaint.bioEs} Recuerda sus palabras: “${matchedSaint.quoteEs}” ¿Qué virtud de su vida te inspira hoy?"
        } else {
            "${matchedSaint.nameEn} ($statusLabel$martyrNote, feast day $feast; patronage: $patronage) shines with such love: ${matchedSaint.bioEn} Remember these words: “${matchedSaint.quoteEn}” Which part of their example speaks most to your heart today?"
        }
        val maryNote = if (isEs) {
            "Los santos, mártires, beatos y venerables caminan con nosotros como amigos cercanos. Puedes leer su crónica completa en Tesoro → Santoral o Cronología Santos (4,000+)."
        } else {
            "All the saints, martyrs, blessed, and venerables walk with us like close friends. You can read their full story anytime in Treasury → Santoral or Saints Timeline (4,000+)."
        }
        return formatTurns(
            mode = mode,
            isEs = isEs,
            kidsMode = kidsMode,
            coreBody = core,
            secondaryMaryBody = maryNote,
            reference = "${matchedSaint.displayName(isEs)} ($feast) • $offlineTag"
        )
    }

    private fun matchApparitionVisionOrProphecyReply(
        lower: String,
        isEs: Boolean,
        mode: CompanionMode,
        kidsMode: Boolean,
        offlineTag: String
    ): List<GeneratedDialogueTurn>? {
        // 1. Specific Apparition from the 40+ offline Apparitions Compendium
        val matchedApp = OfflineAiLookupHelpers.findMatchingApparition(lower)
        if (matchedApp != null) {
            val statusLabel = if (isEs) matchedApp.status.labelEs else matchedApp.status.labelEn
            val quote = if (isEs) matchedApp.quoteEs else matchedApp.quoteEn
            val core = if (isEs) {
                "${matchedApp.displayTitle(true)} (${matchedApp.displayLocation(true)}, ${matchedApp.year} • $statusLabel; vidente: ${matchedApp.displayVisionary(true)}): ${matchedApp.displaySummary(true)} Mensaje central: ${matchedApp.displayMessage(true)} Recuerda: «$quote» ¿Te gustaría leer la crónica histórica completa en Tesoro → Apariciones?"
            } else {
                "${matchedApp.displayTitle(false)} (${matchedApp.displayLocation(false)}, ${matchedApp.year} • $statusLabel; seer: ${matchedApp.displayVisionary(false)}): ${matchedApp.displaySummary(false)} Core message: ${matchedApp.displayMessage(false)} Remember: “$quote” Would you like to explore the full historical chronicle in Treasury → Apparitions?"
            }
            val maryNote = if (isEs) {
                "Toda aparición auténtica siempre nos conduce con humildad hacia Jesús, la oración y la paz del Evangelio."
            } else {
                "Every true apparition gently leads our hearts back to Jesus, prayer, repentance, and Gospel peace."
            }
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = core,
                secondaryMaryBody = maryNote,
                reference = "${matchedApp.displayTitle(isEs)} (${matchedApp.year}) • $offlineTag"
            )
        }

        // 2. Specific Biblical Vision or Prophecy / Approved Mystical Vision
        val matchedVision = OfflineAiLookupHelpers.matchVisionOrProphecy(lower)
        if (matchedVision != null) {
            val core = if (isEs) {
                "${matchedVision.titleEs} (${matchedVision.refEs}): ${matchedVision.bodyEs} ¿Te gustaría profundizar en otra profecía bíblica o visión espiritual?"
            } else {
                "${matchedVision.titleEn} (${matchedVision.refEn}): ${matchedVision.bodyEn} Would you like to explore another Biblical prophecy, vision, or apparition?"
            }
            val maryNote = if (isEs) {
                "Las profecías y visiones de Dios nunca buscan infundir miedo, sino despertar la esperanza y el amor fiel."
            } else {
                "God's prophecies and visions are never given to spark fear, but to awaken hope, watchfulness, and faithful love."
            }
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = core,
                secondaryMaryBody = maryNote,
                reference = "${if (isEs) matchedVision.refEs else matchedVision.refEn} • $offlineTag"
            )
        }

        // 3. General question about Apparitions, Visions, or Prophecies
        if (OfflineAiLookupHelpers.asksAboutApparitionsVisionsOrProphecies(lower)) {
            val count = OfflineApparitionsCompendiumData.allApparitions.size
            val core = if (isEs) {
                "La fe distingue con sabiduría entre la Revelación Pública (la Sagrada Escritura —como las profecías de Isaías, Ezequiel, Daniel, Joel y el Apocalipsis—) y la Revelación Privada, como las apariciones aprobadas por la Iglesia (Guadalupe 1531, Lourdes 1858, Fátima 1917, Knock 1879, Kibeho 1981) y visiones místicas de santos (Divina Misericordia, Sagrado Corazón). En Tesoro → Apariciones puedes explorar $count apariciones en detalle offline. ¿Sobre cuál aparición, visión o profecía te gustaría preguntar?"
            } else {
                "Christian wisdom distinguishes between Public Revelation (Sacred Scripture—such as the prophecies of Isaiah, Ezekiel, Daniel, Joel, and St. John's Revelation) and Private Revelation, such as Church-approved Marian apparitions (Guadalupe 1531, Lourdes 1858, Fatima 1917, Knock 1879, Kibeho 1981) and saintly visions (Divine Mercy, Sacred Heart). You can browse $count detailed apparitions offline in Treasury → Apparitions! Which specific apparition, vision, or prophecy would you like to ask about?"
            }
            val maryNote = if (isEs) {
                "Todo mensaje verdadero del cielo llama a la oración, la misericordia y la confianza plena en Cristo."
            } else {
                "Every authentic message from heaven invites us to prayer, mercy, and serene trust in Christ."
            }
            return formatTurns(
                mode = mode,
                isEs = isEs,
                kidsMode = kidsMode,
                coreBody = core,
                secondaryMaryBody = maryNote,
                reference = (if (isEs) "Joel 2:28 • Apariciones, Visiones y Profecías" else "Joel 2:28 • Apparitions, Visions & Prophecies") + " • $offlineTag"
            )
        }

        return null
    }

    private fun formatTurns(
        mode: CompanionMode,
        isEs: Boolean,
        kidsMode: Boolean,
        coreBody: String,
        secondaryMaryBody: String,
        reference: String
    ): List<GeneratedDialogueTurn> {
        return when (mode) {
            CompanionMode.JESUS -> listOf(
                GeneratedDialogueTurn(
                    sender = MessageSender.JESUS,
                    message = coreBody,
                    reference = reference
                )
            )
            CompanionMode.MARY -> listOf(
                GeneratedDialogueTurn(
                    sender = MessageSender.MARY,
                    message = if (isEs) "Querido hijo, $coreBody" else "Dear child, $coreBody",
                    reference = reference
                )
            )
            CompanionMode.JUAN_DIEGO -> listOf(
                GeneratedDialogueTurn(
                    sender = MessageSender.JUAN_DIEGO,
                    message = if (isEs) {
                        "¡Hola, mi querido amigo del Jardín! Gracias a Dios que estás aquí. $coreBody"
                    } else {
                        "Hola, mi amigo! Gracias a Dios you are here in our Kids Garden! $coreBody"
                    },
                    reference = reference
                )
            )
            CompanionMode.BOTH -> listOf(
                GeneratedDialogueTurn(
                    sender = MessageSender.JESUS,
                    message = coreBody,
                    reference = reference
                ),
                GeneratedDialogueTurn(
                    sender = MessageSender.MARY,
                    message = if (kidsMode) {
                        if (isEs) "Mi Hijo habla con tanta luz, pequeño. $secondaryMaryBody"
                        else "My Son speaks with such bright love, little one. $secondaryMaryBody"
                    } else {
                        if (isEs) "Mi Hijo dice esto con tanto amor. $secondaryMaryBody"
                        else "My Son shares such light. $secondaryMaryBody"
                    },
                    reference = reference
                )
            )
        }
    }

    private fun matchAppOrSettingsHelp(lower: String, isEs: Boolean): Pair<String, String>? {
        val asksAboutApp = listOf(
            "how do i", "how to", "setting", "settings", "voice", "voices", "avatar",
            "translation", "museum", "manuscript", "music", "game", "tutorial", "update",
            "offline", "sign language", "subtitle", "kids mode", "contact", "email", "privacy",
            "glossary", "weights", "measures", "map", "maps", "timeline",
            "cómo", "como", "ajuste", "configuración", "voz", "voces", "privacidad",
            "museo", "manuscrito", "música", "juego", "actualizar", "señas", "subtítulo",
            "glosario", "medidas", "mapa", "mapas", "cronología", "cronologia"
        ).any { it in lower } && listOf(
            "app", "tab", "setting", "voice", "avatar", "museum", "manuscript", "bible",
            "music", "game", "tutorial", "sign", "subtitle", "update", "kids", "find", "where",
            "privacy", "glossary", "map", "timeline", "weight", "measure",
            "ajuste", "voz", "museo", "juego", "donde", "dónde", "señas", "subtítulo", "biblia",
            "privacidad", "glosario", "mapa", "cronología", "cronologia"
        ).count { it in lower } >= 1

        if (!asksAboutApp) return null

        return when {
            listOf("timeline", "chronological", "cronología", "cronologia").any { it in lower } -> {
                if (isEs) {
                    "Abre la pestaña Tesoro abajo y toca «Cronología Santos (4,000+)» justo junto al Santoral (o pulsa el botón «Cronología 4k+» dentro de Santoral) para recorrer 21 siglos de santos, mártires, beatos y venerables." to "Tesoro → Cronología Santos (4,000+)"
                } else {
                    "Open the Treasury tab at the bottom and tap 'Saints Timeline (4,000+)' right next to Santoral (or tap the 'Timeline 4k+' button inside Santoral) to explore 21 centuries of saints, martyrs, blessed & venerables." to "Treasury → Saints Timeline (4,000+)"
                }
            }
            listOf("glossary", "weight", "measure", "map", "maps", "glosario", "medida", "mapa", "mapas").any { it in lower } -> {
                if (isEs) {
                    "Ve a Tesoro → Glosario para explorar más de 100 términos religiosos A–Z, el convertidor de Pesos y Medidas Bíblicas, y 22 Mapas Históricos de Tierra Santa 100% offline." to "Tesoro → Glosario, Medidas y Mapas"
                } else {
                    "Visit Treasury → Glossary to explore 100+ A–Z religious terms, the interactive Biblical Weights & Measures converter, and 22 Original Historical Biblical Maps—all 100% offline!" to "Treasury → Glossary, Measures & Maps"
                }
            }
            listOf("privacy", "privacidad").any { it in lower } -> {
                if (isEs) {
                    "Puedes abrir o copiar la Política de Privacidad completa sin conexión desde Estudio (ícono superior) → «Ver Política de Privacidad», o al pie de la pantalla Hoy." to "Estudio → Política de Privacidad"
                } else {
                    "You can view or copy the complete offline Privacy Policy anytime from Studio Settings (top icon) → 'Open Privacy Policy', or from the footer card on the Today screen." to "Studio Settings → Privacy Policy"
                }
            }
            listOf("voice", "voices", "voz", "voces", "gender", "pitch", "accent").any { it in lower } -> {
                if (isEs) {
                    "Para personalizar las voces de Jesús, Madre María, Santos o elegir una voz exacta de tu dispositivo, toca el ícono de Estudio (deslizadores arriba a la derecha) y abre 'Estudio de Voz'." to "Estudio → Estudio de Voz"
                } else {
                    "To customize Jesus, Holy Mother Mary, Saint voices, or pick a specific voice installed on your phone, tap the Studio Settings sliders icon in the top bar and open 'Voice Studio'." to "Studio Settings → Voice Studio"
                }
            }
            listOf("avatar", "picture", "face", "portrait").any { it in lower } -> {
                if (isEs) {
                    "En la pestaña Conversar, toca el retrato de tu compañero o el botón 'Avatares' para abrir el selector en pantalla completa con 32 avatares para Jesús, María, San Juan Diego y Ángeles/Santos." to "Conversar → Avatares (32)"
                } else {
                    "Right here in Converse, tap the companion portrait or the 'Avatars' button to open the full-screen selector with 32 artworks across Jesus, Mary, St. Juan Diego, and Angels & Saints." to "Converse → 32 Avatars"
                }
            }
            listOf("sign", "subtitle", "señas", "subtítulo", "deaf", "caption").any { it in lower } -> {
                if (isEs) {
                    "Toca el ícono de Estudio arriba para activar Subtítulos en Vivo (CC) y el Avatar de Lengua de Señas (LSM/ASL). Al tocar el avatar flotante puedes abrirlo en tamaño grande y activar el 'Zoom Manos'." to "Estudio → Accesibilidad y Señas"
                } else {
                    "Tap the top Studio Settings icon to toggle Live Subtitles (CC) and the Sign Language Avatar (ASL/LSM). Tap the floating avatar anytime to enlarge it and switch on 'Hands Close-Up'!" to "Studio Settings → Accessibility"
                }
            }
            listOf("museum", "art", "relic", "statue", "manuscript", "museo", "reliquia", "manuscrito").any { it in lower } -> {
                if (isEs) {
                    "Abre Tesoro → 'Museo de Arte' (70+ pinturas, reliquias y estatuas reales offline con zoom) y 'Manuscritos' (18 códices históricos con folios reales digitalizados)." to "Tesoro → Museo y Manuscritos"
                } else {
                    "Open Treasury → 'Art Museum' (70+ real bundled museum paintings, relics & statues offline with pinch-zoom) and 'Manuscripts' (18 ancient codices with real digitized folio pages)." to "Treasury → Museum & Manuscripts"
                }
            }
            listOf("bible", "translation", "mormon", "ethiopian", "aramaic", "greek", "latin", "biblia").any { it in lower } -> {
                if (isEs) {
                    "Ve a Tesoro → 'Biblias del Mundo' para leer y buscar 12 Biblias Completas Offline (300,000+ versículos) y más de 120 ediciones (inglés, español, arameo, griego, latín, Biblia Etíope y Libro de Mormón), más el Plan Diario." to "Tesoro → Biblias del Mundo"
                } else {
                    "Visit Treasury → 'World Bibles' to read and search 12 Complete Offline Bibles (300,000+ verses) plus 120+ world editions (English, Spanish, Aramaic, Greek, Latin, Ethiopian Canon & Book of Mormon), plus the Daily Bible Plan!" to "Treasury → World Bibles"
                }
            }
            listOf("game", "story", "stories", "juego", "cuento", "fullscreen").any { it in lower } -> {
                if (isEs) {
                    "Abre Jardín Infantil para 50+ cuentos bíblicos largos en pantalla completa, 11 Libros Infantiles de Fe offline, 4 juegos HD-2D de 5 niveles con puntos y rangos, y la Academia Homeschool K–6." to "Jardín Infantil → Cuentos, Libros y Juegos"
                } else {
                    "Open Kids Garden for 50+ full-length kids Bible stories in fullscreen, 11 offline Children's Faith Books, 4 multi-level HD-2D games with ranks, and the K–6 Faith Homeschool Academy!" to "Kids Garden → Stories, Books & Games"
                }
            }
            listOf("music", "song", "hymn", "música", "himno", "cant").any { it in lower } -> {
                if (isEs) {
                    "Ve a Tesoro → 'Música Sagrada' para escuchar 24 pistas instrumentales 100% offline más 38 himnos católicos y cristianos con historia de sus creadores." to "Tesoro → Música Sagrada"
                } else {
                    "Open Treasury → 'Sacred Music' for 24 built-in 100% offline soundtracks plus 38 free-access Catholic & Christian hymns with composer creation stories." to "Treasury → Sacred Music"
                }
            }
            listOf("update", "tutorial", "contact", "email", "actualizar", "contacto").any { it in lower } -> {
                if (isEs) {
                    "En Estudio (ícono superior) puedes repetir el Tutorial completo, ver la Política de Privacidad, activar avisos de actualización en línea, o escribir al creador en chovetito12@gmail.com." to "Estudio → Actualizaciones y Soporte"
                } else {
                    "Inside Studio Settings (top icon), you can replay the full Tutorial Guide, open the Privacy Policy, check for Google Play updates, or email the creator directly at chovetito12@gmail.com." to "Studio Settings → Updates & Support"
                }
            }
            else -> {
                if (isEs) {
                    "Luz Sagrada tiene 5 áreas principales: Hoy, Conversar (chat IA con buscador bíblico, santos y apariciones + 32 avatares), Jardín Infantil (50+ cuentos, 11 libros de fe, juegos HD-2D y Homeschool K–6), Tesoro (Cronología de 4,000+ santos, 517 biografías, museo, 18 manuscritos, 12 Biblias completas, glosario/medidas/22 mapas y 24 pistas de música) y Diario." to "Guía Rápida de Luz Sagrada"
                } else {
                    "Sacred Light has 5 main sanctuaries: Today, Converse (AI chat with Bible verse finder, saints & apparitions + 32 avatars), Kids Garden (50+ stories, 11 faith books, HD-2D games & K–6 Homeschool), Treasury (4,000+ Saints Timeline, 517 illustrated lives, museum, 18 manuscripts, 12 complete Bibles, glossary/measures/22 maps & 24 music tracks), and Journal." to "Sacred Light Quick Guide"
                }
            }
        }
    }

    private fun findMatchingSaint(lower: String): CompendiumSaint? {
        if (lower.length < 4) return null
        // 1. Direct match against distinctive saint names
        OfflineSaintsCompendium.allSaints.firstOrNull { saint ->
            val enClean = saint.nameEn.lowercase()
                .removePrefix("st. ").removePrefix("saint ").removePrefix("blessed ")
                .removePrefix("venerable ").removePrefix("servant of god ")
                .substringBefore(" (").trim()
            val esClean = saint.nameEs.lowercase()
                .removePrefix("san ").removePrefix("santa ").removePrefix("beato ")
                .removePrefix("beata ").removePrefix("venerable ").removePrefix("siervo de dios ")
                .removePrefix("sierva de dios ").substringBefore(" (").trim()
            (enClean.length >= 5 && lower.contains(enClean)) ||
                (esClean.length >= 5 && lower.contains(esClean))
        }?.let { return it }

        // 2. Patronage match (e.g., "who is the patron saint of animals / musicians / lost things / travelers")
        if ("patron" in lower || "patrono" in lower || "patrona" in lower) {
            val patronTopic = lower
                .substringAfter("patron saint of ", "")
                .ifBlank { lower.substringAfter("patron of ", "") }
                .ifBlank { lower.substringAfter("patrono de ", "") }
                .ifBlank { lower.substringAfter("patrona de ", "") }
                .trim(' ', '?', '!', '.', ',', 'l', 'o', 's')
                .ifBlank {
                    lower.substringAfter("patron", "").trim(' ', '?', '!', '.')
                }
            val keyWord = patronTopic
                .replace(Regex("^(the|los|las|el|la|de|del)\\s+"), "")
                .split(Regex("\\s+"))
                .firstOrNull { it.length >= 4 }
            if (keyWord != null) {
                return OfflineSaintsCompendium.allSaints.firstOrNull { saint ->
                    saint.patronageEn.lowercase().contains(keyWord) ||
                        saint.patronageEs.lowercase().contains(keyWord)
                }
            }
        }
        return null
    }

    private fun detectLifeFeeling(lower: String): LifeMomentFeeling? {
        return when {
            listOf("addict", "alcohol", "sober", "sobriety", "drink", "drug", "relapse", "adicc", "alcoholis", "sobriedad", "vicio").any { it in lower } ->
                LifeMomentFeeling.ADDICTION_RECOVERY
            listOf("depress", "hopeless", "darkness", "empty", "worthless", "depresi", "vacío", "tristeza profunda", "oscuridad").any { it in lower } ->
                LifeMomentFeeling.DEPRESSION_DARKNESS
            listOf("anxious", "anxiety", "worry", "worried", "panic", "stress", "nervous", "ansied", "ansioso", "preocup", "estrés", "nervio").any { it in lower } ->
                LifeMomentFeeling.ANXIOUS_WORRIED
            listOf("overwhelm", "tired", "weary", "exhaust", "burnout", "cansad", "agobiad").any { it in lower } ->
                LifeMomentFeeling.OVERWHELMED_TIRED
            listOf("grief", "loss", "died", "passed away", "mourn", "sad", "heartbreak", "duelo", "pérdida", "fallec", "triste", "llor").any { it in lower } ->
                LifeMomentFeeling.SAD_GRIEVING
            listOf("lonely", "alone", "unseen", "solo", "soledad").any { it in lower } ->
                LifeMomentFeeling.LONELY_UNSEEN
            listOf("afraid", "fear", "scared", "courage", "brave", "miedo", "temor", "valentía").any { it in lower } ->
                LifeMomentFeeling.FEARFUL_COURAGE
            listOf("forgive", "mercy", "guilt", "perdón", "perdon", "culpa", "misericordia").any { it in lower } ->
                LifeMomentFeeling.NEEDING_FORGIVENESS
            listOf("angry", "anger", "frustrat", "resent", "enojo", "ira", "frustrad").any { it in lower } ->
                LifeMomentFeeling.ANGRY_PEACE
            listOf("decision", "confused", "wisdom", "choice", "lost", "decisión", "sabiduría", "confundid", "camino").any { it in lower } ->
                LifeMomentFeeling.SEEKING_WISDOM
            listOf("family", "marriage", "parent", "child", "friend", "familia", "espos", "hijos", "hogar").any { it in lower } ->
                LifeMomentFeeling.FAMILY_LOVE
            listOf("happy", "grateful", "thank", "joy", "blessed", "feliz", "agradecid", "gracias", "alegr").any { it in lower } ->
                LifeMomentFeeling.GRATEFUL_JOYFUL
            else -> null
        }
    }
}
