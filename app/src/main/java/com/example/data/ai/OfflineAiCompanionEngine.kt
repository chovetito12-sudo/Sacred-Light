package com.example.data.ai

import com.example.data.model.AppLanguage
import com.example.data.model.BibleTranslation
import com.example.data.model.CompanionMode
import com.example.data.model.MessageSender
import com.example.data.offline.LifeMomentFeeling
import com.example.data.offline.OfflineHomeschoolCurriculumData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium

/**
 * Instant, 100% on-device spiritual companion engine used when the device is offline
 * or when the user chooses Instant Offline Chat Mode in Converse.
 *
 * Searches Sacred Light's bundled offline Saints Compendium (430+ canonized, beatified &
 * non-canonized witnesses), Psalms & Proverbs for Emotions/Recovery, 65+ Prayers/Rosary,
 * K–6 Homeschool Academy, and built-in App/Settings guide for immediate, heartfelt replies.
 */
object OfflineAiCompanionEngine {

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

        // 1. App navigation & Settings helper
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

        // 2. Specific Saint / Blessed / Venerable lookup across all 430+ bundled entries
        val matchedSaint = findMatchingSaint(lower)
        if (matchedSaint != null) {
            val feast = OfflineSaintsCompendium.formatFeastDate(matchedSaint.month, matchedSaint.day, isEs)
            val statusLabel = if (isEs) matchedSaint.canonizationStatus.badgeEs else matchedSaint.canonizationStatus.badgeEn
            val core = if (isEs) {
                "${matchedSaint.nameEs} ($statusLabel, fiesta el $feast) es un testimonio precioso: ${matchedSaint.bioEs} Recuerda sus palabras: “${matchedSaint.quoteEs}” ¿Qué virtud de su vida te inspira hoy?"
            } else {
                "${matchedSaint.nameEn} ($statusLabel, feast day $feast) shines with such love: ${matchedSaint.bioEn} Remember these words: “${matchedSaint.quoteEn}” Which part of their example speaks most to your heart today?"
            }
            val maryNote = if (isEs) {
                "Los santos y beatos caminan con nosotros como amigos cercanos. Puedes ver su historia y galería completa en Tesoro → Santoral."
            } else {
                "All the saints, blessed, and holy witnesses walk with us like close friends. You can read their full story anytime in Treasury → Santoral."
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

        // 3. Emotions, Addiction/Alcoholism Recovery, Depression, Anxiety, Grief & Life Decisions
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

        // 4. Prayer / Rosary / Novena request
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

        // 5. K-6 Homeschool / Kids learning / Earth & Animals / Nature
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

        // 6. General warm, Scripture-grounded offline conversation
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
                "La paz esté contigo. Gracias por abrirme tu corazón. Medita en $ref: “$verse” $insight ¿Sobre qué pasaje bíblico, santo o situación de tu día te gustaría conversar ahora?"
            }
        } else {
            if (kidsMode) {
                "I am so happy to talk with you today! Remember this bright Bible verse from $ref: “$verse” $insight What was the nicest part of your day, or what story would you love to hear?"
            } else {
                "Peace be with you, dear friend. Thank you for opening your heart. Reflect on $ref: “$verse” $insight What Bible passage, saint, or part of your day would you like to talk through together?"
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
            "where", "how do i", "how to", "setting", "settings", "voice", "voices", "avatar",
            "bible", "translation", "museum", "manuscript", "music", "game", "tutorial", "update",
            "offline", "sign language", "subtitle", "kids mode", "contact", "email", "find",
            "dónde", "donde", "cómo", "como", "ajuste", "configuración", "voz", "voces",
            "museo", "manuscrito", "música", "juego", "actualizar", "señas", "subtítulo"
        ).any { it in lower } && listOf(
            "app", "tab", "setting", "voice", "avatar", "museum", "manuscript", "bible",
            "music", "game", "tutorial", "sign", "subtitle", "update", "kids", "find", "where",
            "ajuste", "voz", "museo", "juego", "donde", "dónde", "señas", "subtítulo", "biblia"
        ).count { it in lower } >= 1

        if (!asksAboutApp) return null

        return when {
            listOf("voice", "voices", "voz", "voces", "gender", "pitch", "accent").any { it in lower } -> {
                if (isEs) {
                    "Para personalizar las voces de Jesús, Madre María, Santos o elegir una voz exacta de tu dispositivo, toca el ícono de Estudio (deslizadores arriba a la derecha) y abre 'Estudio de Voz'. Cada voz ahora respeta automáticamente el género desde el primer instante." to "Estudio → Estudio de Voz"
                } else {
                    "To customize Jesus, Holy Mother Mary, Saint voices, or pick a specific voice installed on your phone, tap the Studio Settings sliders icon in the top bar and open 'Voice Studio'. Every male and female character now matches gender from the very first word!" to "Studio Settings → Voice Studio"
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
                    "Toca el ícono de Estudio arriba para activar Subtítulos en Vivo (CC) y el Avatar de Lengua de Señas (LSM/ASL). Al tocar el avatar flotante puedes abrirlo en tamaño grande y activar el 'Zoom Manos' para ver cada gesto con claridad." to "Estudio → Accesibilidad y Señas"
                } else {
                    "Tap the top Studio Settings icon to toggle Live Subtitles (CC) and the Sign Language Avatar (ASL/LSM). Tap the floating avatar anytime to enlarge it and switch on 'Hands Close-Up' for super clear finger shapes!" to "Studio Settings → Accessibility"
                }
            }
            listOf("museum", "art", "relic", "statue", "manuscript", "museo", "reliquia", "manuscrito").any { it in lower } -> {
                if (isEs) {
                    "Abre la pestaña Tesoro abajo y desliza las pestañas superiores hacia 'Museo de Arte' (miles de pinturas, reliquias y estatuas con zoom) y 'Manuscritos' (18 códices históricos página por página)." to "Tesoro → Museo y Manuscritos"
                } else {
                    "Open the Treasury tab at the bottom and scroll the top tabs to 'Art Museum' (hundreds/thousands of sacred paintings, relics & statues with pinch-zoom) and 'Manuscripts' (18 ancient codices you can browse page by page)." to "Treasury → Museum & Manuscripts"
                }
            }
            listOf("bible", "translation", "mormon", "ethiopian", "aramaic", "greek", "latin", "biblia").any { it in lower } -> {
                if (isEs) {
                    "Ve a Tesoro → 'Biblias del Mundo' para explorar más de 96 Biblias offline (55 en inglés, 32 en español, arameo, griego, latín, Biblia Etíope de 81 libros y Libro de Mormón) además de la Historia de las Traducciones y el Plan Diario con Pausa y Continuar." to "Tesoro → Biblias del Mundo"
                } else {
                    "Visit Treasury → 'World Bibles' to explore 96+ offline Bibles (55 English, 32 Spanish, Aramaic, Greek, Latin, 81-Book Ethiopian Canon & Book of Mormon LDS), plus Bible Translation History and the Daily Bible Plan with Pause & Continue!" to "Treasury → World Bibles"
                }
            }
            listOf("game", "story", "stories", "juego", "cuento", "fullscreen").any { it in lower } -> {
                if (isEs) {
                    "Abre Jardín Infantil para 32+ cuentos animados, 4 juegos HD-2D de 5 niveles con puntos y rangos, y la Academia Homeschool K–6. ¡Tanto los cuentos como los juegos se abren automáticamente en pantalla completa con botón para salir!" to "Jardín Infantil → Cuentos y Juegos"
                } else {
                    "Open Kids Garden for 32+ animated stories, 4 multi-level HD-2D games with points & ranks, and the K–6 Faith Homeschool Academy. Both stories and games now open in Full Screen by default with an easy Exit button!" to "Kids Garden → Fullscreen Stories & Games"
                }
            }
            listOf("music", "song", "hymn", "música", "himno", "cant").any { it in lower } -> {
                if (isEs) {
                    "Ve a Tesoro → 'Música Sagrada' para escuchar 14 pistas instrumentales 100% offline más 24 himnos católicos y cristianos gratuitos." to "Tesoro → Música Sagrada"
                } else {
                    "Open Treasury → 'Sacred Music' for 14 built-in 100% offline soundtracks plus 24 free-access Catholic & Christian hymns and stations." to "Treasury → Sacred Music"
                }
            }
            listOf("update", "tutorial", "contact", "email", "actualizar", "contacto").any { it in lower } -> {
                if (isEs) {
                    "En Estudio (ícono superior) puedes repetir el Tutorial completo, activar avisos de actualización al conectarte en línea, o escribir directamente al creador en chovetito12@gmail.com." to "Estudio → Actualizaciones y Soporte"
                } else {
                    "Inside Studio Settings (top icon), you can replay the full Tutorial Guide, check for online Google Play updates, or email the creator directly at chovetito12@gmail.com." to "Studio Settings → Updates & Support"
                }
            }
            else -> {
                if (isEs) {
                    "Luz Sagrada tiene 5 áreas principales: Hoy (devocional y lectura diaria), Conversar (chat con voz, 32 avatares y modo sin internet), Jardín Infantil (cuentos, juegos HD-2D y Homeschool K–6), Tesoro (430+ santos, museo, manuscritos, 96+ Biblias, música y 30 libros offline) y Diario. Toca el ícono de Estudio arriba para todos los ajustes." to "Guía Rápida de Luz Sagrada"
                } else {
                    "Sacred Light has 5 main sanctuaries: Today (daily devotional & Bible plan), Converse (fast online & offline chat + 32 avatars), Kids Garden (fullscreen stories, HD-2D games & K–6 Homeschool), Treasury (430+ saints, museum, manuscripts, 96+ Bibles, music & 30 offline books), and Journal. Tap Studio Settings at the top for every preference." to "Sacred Light Quick Guide"
                }
            }
        }
    }

    private fun findMatchingSaint(lower: String): com.example.data.model.CompendiumSaint? {
        if (lower.length < 4) return null
        // Direct match against distinctive saint names
        return OfflineSaintsCompendium.allSaints.firstOrNull { saint ->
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
        }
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
