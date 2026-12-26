package com.example.data.ai

import com.example.data.model.AppLanguage
import com.example.data.model.BibleTranslation
import com.example.data.model.CompanionMode
import com.example.data.model.MessageSender

enum class PrayerCircumstance(
    val labelEn: String,
    val labelEs: String,
    val defaultVerseRef: String,
    val defaultVerseEn: String,
    val defaultVerseEs: String,
    val defaultSaintNameEn: String,
    val defaultSaintNameEs: String,
    val saintStorySnippetEn: String,
    val saintStorySnippetEs: String
) {
    HEALING_SICKNESS(
        labelEn = "Healing & Sickness",
        labelEs = "Sanación y Salud",
        defaultVerseRef = "Jeremiah 17:14; Psalm 103:2-3",
        defaultVerseEn = "Heal me, O Lord, and I shall be healed; save me, and I shall be saved.",
        defaultVerseEs = "Sáname, Señor, y quedaré sano; sálvame, y quedaré salvo.",
        defaultSaintNameEn = "St. Raphael the Archangel & St. Padre Pio",
        defaultSaintNameEs = "San Rafael Arcángel y San Padre Pío",
        saintStorySnippetEn = "St. Padre Pio spent decades praying beside the suffering and founded the Home for the Relief of Suffering, reminding every sick soul: 'Pray, hope, and don't worry.'",
        saintStorySnippetEs = "San Padre Pío dedicó décadas a orar junto a los enfermos y fundó la Casa Alivio del Sufrimiento, recordando a cada alma: 'Reza, espera y no te preocupes.'"
    ),
    PEACE_ANXIETY(
        labelEn = "Peace & Anxiety",
        labelEs = "Paz y Ansiedad",
        defaultVerseRef = "Philippians 4:6-7; John 14:27",
        defaultVerseEn = "Do not be anxious about anything, but in every situation, by prayer and petition, present your requests to God.",
        defaultVerseEs = "No se inquieten por nada; más bien, en toda ocasión, presenten sus peticiones a Dios en oración.",
        defaultSaintNameEn = "St. Teresa of Ávila & St. Dymphna",
        defaultSaintNameEs = "Santa Teresa de Ávila y Santa Dimpna",
        saintStorySnippetEn = "When storms of worry raged around her, St. Teresa of Ávila kept her famous bookmark close: 'Let nothing disturb you, let nothing frighten you; God alone suffices.'",
        saintStorySnippetEs = "Cuando arreciaban las tormentas de preocupación, Santa Teresa de Ávila guardaba su oración: 'Nada te turbe, nada te espante; solo Dios basta.'"
    ),
    FAMILY_MARRIAGE(
        labelEn = "Family & Marriage",
        labelEs = "Familia y Matrimonio",
        defaultVerseRef = "Colossians 3:14; Joshua 24:15",
        defaultVerseEn = "Above all these put on love, which binds everything together in perfect harmony.",
        defaultVerseEs = "Por encima de todo, vístanse de amor, que es el vínculo perfecto de unidad.",
        defaultSaintNameEn = "St. Joseph, Sts. Louis & Zélie Martin",
        defaultSaintNameEs = "San José y Santos Luis y Celia Martin",
        saintStorySnippetEn = "Sts. Louis and Zélie Martin raised their children through everyday work, shared table prayers, and tender patience—proving holiness blossoms right inside ordinary family life.",
        saintStorySnippetEs = "Los Santos Luis y Celia Martin criaron a su familia entre el trabajo diario, la oración en la mesa y la paciencia tierna, mostrando que la santidad florece en el hogar."
    ),
    WORK_PROVISION(
        labelEn = "Work & Provision",
        labelEs = "Trabajo y Sustento",
        defaultVerseRef = "Matthew 6:26-33; Psalm 90:17",
        defaultVerseEn = "Seek first the kingdom of God and His righteousness, and all these things will be added to you.",
        defaultVerseEs = "Busquen primero el reino de Dios y su justicia, y todo lo demás les será añadido.",
        defaultSaintNameEn = "St. Joseph the Worker & St. Cajetan",
        defaultSaintNameEs = "San José Obrero y San Cayetano",
        saintStorySnippetEn = "St. Joseph provided faithfully for Jesus and Mary through humble carpentry in Nazareth, sanctifying every honest day's labor with quiet trust in Providence.",
        saintStorySnippetEs = "San José sustentó fielmente a Jesús y a María con su humilde carpintería en Nazaret, santificando cada jornada honesta con serena confianza en la Providencia."
    ),
    GRIEF_LOSS(
        labelEn = "Grief & Loss",
        labelEs = "Duelo y Consuelo",
        defaultVerseRef = "Psalm 34:18; Revelation 21:4",
        defaultVerseEn = "The Lord is close to the brokenhearted and saves those who are crushed in spirit.",
        defaultVerseEs = "El Señor está cerca de los quebrantados de corazón y salva a los abatidos de espíritu.",
        defaultSaintNameEn = "Our Lady of Sorrows & St. Monica",
        defaultSaintNameEs = "Nuestra Señora de los Dolores y Santa Mónica",
        saintStorySnippetEn = "Standing faithfully beneath the Cross, Holy Mother Mary held grief and unshakeable hope together in her heart, promising no tear is ever wasted before God.",
        saintStorySnippetEs = "De pie fielmente junto a la Cruz, la Santísima Madre María abrazó el dolor y la esperanza invencible, asegurando que ninguna lágrima se pierde ante Dios."
    ),
    GRATITUDE_PRAISE(
        labelEn = "Gratitude & Praise",
        labelEs = "Gratitud y Alabanza",
        defaultVerseRef = "Psalm 100:4-5; 1 Thessalonians 5:16-18",
        defaultVerseEn = "Enter His gates with thanksgiving and His courts with praise; give thanks to Him and bless His name.",
        defaultVerseEs = "Entren por sus puertas con acción de gracias y por sus atrios con alabanza; denle gracias y bendigan su nombre.",
        defaultSaintNameEn = "St. Francis of Assisi & St. Hildegard",
        defaultSaintNameEs = "San Francisco de Asís y Santa Hildegarda",
        saintStorySnippetEn = "Even when nearly blind and ill, St. Francis of Assisi composed the Canticle of the Sun, praising Most High God for Brother Sun, Sister Moon, and every humble blessing.",
        saintStorySnippetEs = "Aun casi ciego y enfermo, San Francisco de Asís compuso el Cántico de las Criaturas, alabando al Altísimo por el Hermano Sol, la Hermana Luna y cada bendición."
    ),
    WISDOM_DECISIONS(
        labelEn = "Wisdom & Decisions",
        labelEs = "Sabiduría y Decisiones",
        defaultVerseRef = "James 1:5; Proverbs 3:5-6",
        defaultVerseEn = "If any of you lacks wisdom, let him ask God, who gives generously to all without reproach.",
        defaultVerseEs = "Si a alguno de ustedes le falta sabiduría, pídasela a Dios, quien da a todos generosamente.",
        defaultSaintNameEn = "St. Ignatius of Loyola & St. Thomas Aquinas",
        defaultSaintNameEs = "San Ignacio de Loyola y Santo Tomás de Aquino",
        saintStorySnippetEn = "During his recovery in Loyola, St. Ignatius noticed how godly desires leave lasting deep peace—teaching generations how to discern God's gentle voice at life's crossroads.",
        saintStorySnippetEs = "Durante su convalecencia en Loyola, San Ignacio descubrió que los deseos de Dios dejan una paz profunda y duradera, enseñando a discernir Su voz en cada encrucijada."
    ),
    PROTECTION_TRAVEL(
        labelEn = "Protection & Travel",
        labelEs = "Protección y Viajes",
        defaultVerseRef = "Psalm 91:1-11; Psalm 121:7-8",
        defaultVerseEn = "He who dwells in the shelter of the Most High (El Elyon) will abide in the shadow of the Almighty.",
        defaultVerseEs = "El que habita al abrigo del Altísimo (El Elyon) morará bajo la sombra del Omnipotente.",
        defaultSaintNameEn = "St. Michael the Archangel & St. Christopher",
        defaultSaintNameEs = "San Miguel Arcángel y San Cristóbal",
        saintStorySnippetEn = "Legend remembers St. Christopher carrying the hidden Christ Child safely across rushing waters—a living symbol that God carries us over every dark river.",
        saintStorySnippetEs = "La tradición recuerda a San Cristóbal cargando al Niño Jesús a través de aguas turbulentas, símbolo vivo de que Dios nos sostiene en cada camino."
    ),
    ADDICTION_RECOVERY(
        labelEn = "Strength & Recovery",
        labelEs = "Fortaleza y Sanación Interior",
        defaultVerseRef = "2 Corinthians 12:9; Isaiah 41:10",
        defaultVerseEn = "My grace is sufficient for you, for My power is made perfect in weakness.",
        defaultVerseEs = "Te basta mi gracia, pues mi poder se perfecciona en la debilidad.",
        defaultSaintNameEn = "St. Maximilian Kolbe & Ven. Matt Talbot",
        defaultSaintNameEs = "San Maximiliano Kolbe y Ven. Matt Talbot",
        saintStorySnippetEn = "Venerable Matt Talbot overcame sixteen years of severe alcoholism one day at a time through humble daily prayer, proving no chain is stronger than God's mercy.",
        saintStorySnippetEs = "El Venerable Matt Talbot venció dieciséis años de adicción día tras día mediante la oración humilde, demostrando que ninguna cadena es más fuerte que la misericordia de Dios."
    ),
    PARENTING_YOUTH(
        labelEn = "Children & Youth",
        labelEs = "Hijos y Juventud",
        defaultVerseRef = "Proverbs 22:6; Mark 10:14",
        defaultVerseEn = "Let the little children come to Me; do not hinder them, for to such belongs the kingdom of God.",
        defaultVerseEs = "Dejen que los niños vengan a mí y no se lo impidan, porque el reino de Dios es de quienes son como ellos.",
        defaultSaintNameEn = "St. John Bosco & Bl. Carlo Acutis",
        defaultSaintNameEs = "San Juan Bosco y Beato Carlo Acutis",
        saintStorySnippetEn = "St. John Bosco won young hearts with joy, music, and kindness rather than harshness, while Bl. Carlo Acutis used modern technology to point youth toward heaven.",
        saintStorySnippetEs = "San Juan Bosco conquistó los corazones jóvenes con alegría, música y bondad, y el Beato Carlo Acutis usó la tecnología moderna para acercar a la juventud a Dios."
    ),
    CARE_FOR_CREATION(
        labelEn = "Care for Creation",
        labelEs = "Cuidado de la Creación",
        defaultVerseRef = "Genesis 2:15; Psalm 24:1",
        defaultVerseEn = "The earth is the Lord's and the fullness thereof, the world and those who dwell therein.",
        defaultVerseEs = "Del Señor es la tierra y todo cuanto hay en ella, el mundo y cuantos lo habitan.",
        defaultSaintNameEn = "St. Francis of Assisi & St. Kateri Tekakwitha",
        defaultSaintNameEs = "San Francisco de Asís y Santa Kateri Tekakwitha",
        saintStorySnippetEn = "St. Kateri Tekakwitha prayed beneath forest pines and carved small wooden crosses along woodland paths, honoring the Creator in every leaf, stream, and creature.",
        saintStorySnippetEs = "Santa Kateri Tekakwitha oraba entre los bosques y honraba al Creador en cada árbol, arroyo y criatura viviente."
    ),
    FORGIVENESS_RECONCILIATION(
        labelEn = "Forgiveness & Mercy",
        labelEs = "Perdón y Reconciliación",
        defaultVerseRef = "Ephesians 4:32; Matthew 6:14-15",
        defaultVerseEn = "Be kind to one another, tenderhearted, forgiving one another, as God in Christ forgave you.",
        defaultVerseEs = "Sean bondadosos y compasivos unos con otros, perdonándose mutuamente como Dios los perdonó en Cristo.",
        defaultSaintNameEn = "St. Maria Goretti & St. Josephine Bakhita",
        defaultSaintNameEs = "Santa María Goretti y Santa Josefina Bakhita",
        saintStorySnippetEn = "After surviving brutal enslavement, St. Josephine Bakhita spoke words of astonishing grace—choosing forgiveness so hatred could never rule her free spirit.",
        saintStorySnippetEs = "Tras sobrevivir a la esclavitud, Santa Josefina Bakhita eligió el perdón radical para que el rencor jamás gobernara su espíritu libre."
    ),
    WORLD_PEACE_JUSTICE(
        labelEn = "World Peace & Unity",
        labelEs = "Paz Mundial y Unidad",
        defaultVerseRef = "Matthew 5:9; Micah 6:8",
        defaultVerseEn = "Blessed are the peacemakers, for they shall be called children of God.",
        defaultVerseEs = "Bienaventurados los que trabajan por la paz, porque serán llamados hijos de Dios.",
        defaultSaintNameEn = "St. Óscar Romero & St. Mother Teresa",
        defaultSaintNameEs = "San Óscar Romero y Santa Madre Teresa",
        saintStorySnippetEn = "St. Mother Teresa taught that world peace begins at home with a smile and serving the poorest neighbor as Christ Himself in distressing disguise.",
        saintStorySnippetEs = "Santa Madre Teresa enseñó que la paz del mundo comienza en el hogar con una sonrisa y sirviendo al más necesitado como a Cristo mismo."
    ),
    IMPOSSIBLE_CAUSES(
        labelEn = "Urgent / Impossible Need",
        labelEs = "Causa Urgente o Difícil",
        defaultVerseRef = "Luke 1:37; Mark 9:23",
        defaultVerseEn = "For nothing will be impossible with God.",
        defaultVerseEs = "Porque para Dios nada hay imposible.",
        defaultSaintNameEn = "St. Jude Thaddeus & St. Rita of Cascia",
        defaultSaintNameEs = "San Judas Tadeo y Santa Rita de Casia",
        saintStorySnippetEn = "St. Rita of Cascia endured heartbreak and impossible family feuds with steadfast prayer until peace prevailed—becoming the beloved intercessor for seemingly impossible cases.",
        saintStorySnippetEs = "Santa Rita de Casia afrontó pruebas y conflictos imposibles con oración perseverante hasta alcanzar la paz, convirtiéndose en abogada de causas difíciles."
    )
}

enum class PrayerSourceBasis(
    val labelEn: String,
    val labelEs: String,
    val descriptionEn: String,
    val descriptionEs: String
) {
    ALL_SACRED_SOURCES(
        labelEn = "All Sacred Sources",
        labelEs = "Todas las Fuentes Sagradas",
        descriptionEn = "Weaves Scripture, Saints' stories, Psalms, Marian devotion & the Names of God",
        descriptionEs = "Une Escritura, historias de Santos, Salmos, devoción mariana y Nombres de Dios"
    ),
    DIRECTLY_SCRIPTURE(
        labelEn = "Directly Based on Scripture",
        labelEs = "Directamente de la Escritura",
        descriptionEn = "Built word-for-word & verse-by-verse directly from Holy Bible promises",
        descriptionEs = "Construida versículo por versículo directamente sobre las promesas bíblicas"
    ),
    SAINTS_STORIES_AND_LIVES(
        labelEn = "Saints' Stories & Intercession",
        labelEs = "Historias e Intercesión de Santos",
        descriptionEn = "Draws inspiration from real stories, virtues & prayers of the Saints & Martyrs",
        descriptionEs = "Se inspira en historias reales, virtudes y oraciones de los Santos y Mártires"
    ),
    NAMES_OF_GOD_EL_ELYON(
        labelEn = "Names of God (El Elyon)",
        labelEs = "Nombres de Dios (El Elyon)",
        descriptionEn = "Invokes El Elyon (God Most High), Yahweh Rapha, Yahweh Shalom & Abba",
        descriptionEs = "Invoca a El Elyon (Dios Altísimo), Yahvé Rafa, Yahvé Shalom y Abba"
    ),
    MARIAN_AND_LITURGICAL(
        labelEn = "Marian & Classic Liturgy",
        labelEs = "Mariana y Liturgia Clásica",
        descriptionEn = "Inspired by the Magnificat, Guadalupe, Rosary mysteries & timeless liturgy",
        descriptionEs = "Inspirada en el Magníficat, Guadalupe, el Rosario y la liturgia clásica"
    ),
    ECUMENICAL_UNIVERSAL(
        labelEn = "Universal / Ecumenical",
        labelEs = "Ecuménica y Universal",
        descriptionEn = "Warm, welcoming prayer uniting all Christians & people of goodwill in God's love",
        descriptionEs = "Oración cálida y universal que une a todos los creyentes en el amor de Dios"
    )
}

enum class PrayerLengthTone(
    val labelEn: String,
    val labelEs: String
) {
    BREATH_SHORT("Short Breath Prayer", "Oración Breve"),
    HEARTFELT_FULL("Heartfelt Full Prayer", "Oración Completa"),
    LITURGICAL_NOVENA("Deep Liturgical / Novena", "Oración Profunda / Novena")
}

data class AiPrayerParameters(
    val circumstance: PrayerCircumstance = PrayerCircumstance.PEACE_ANXIETY,
    val customSituation: String = "",
    val specificPetition: String = "",
    val sourceBasis: PrayerSourceBasis = PrayerSourceBasis.ALL_SACRED_SOURCES,
    val scriptureFocus: String = "",
    val saintInspiration: String = "",
    val lengthTone: PrayerLengthTone = PrayerLengthTone.HEARTFELT_FULL,
    val includeSaintStory: Boolean = true,
    val includeScriptureCitations: Boolean = true
) {
    fun userRequestSummary(isEs: Boolean): String = buildString {
        if (isEs) {
            append("✨ Estudio de Oración Única • ")
            append(circumstance.labelEs)
            append(" (${sourceBasis.labelEs})")
            if (customSituation.isNotBlank()) append("\nSituación: ${customSituation.trim()}")
            if (specificPetition.isNotBlank()) append("\nPetición: ${specificPetition.trim()}")
            if (scriptureFocus.isNotBlank()) append("\nEscritura: ${scriptureFocus.trim()}")
            if (saintInspiration.isNotBlank()) append("\nSanto de inspiración: ${saintInspiration.trim()}")
        } else {
            append("✨ Custom Prayer Studio • ")
            append(circumstance.labelEn)
            append(" (${sourceBasis.labelEn})")
            if (customSituation.isNotBlank()) append("\nSituation: ${customSituation.trim()}")
            if (specificPetition.isNotBlank()) append("\nPetition: ${specificPetition.trim()}")
            if (scriptureFocus.isNotBlank()) append("\nScripture Focus: ${scriptureFocus.trim()}")
            if (saintInspiration.isNotBlank()) append("\nSaint Inspiration: ${saintInspiration.trim()}")
        }
    }
}

object OfflineAiPrayerComposer {

    fun composeOfflinePrayer(
        params: AiPrayerParameters,
        mode: CompanionMode,
        language: AppLanguage,
        translation: BibleTranslation
    ): List<GeneratedDialogueTurn> {
        val isEs = language == AppLanguage.SPANISH
        val c = params.circumstance
        val ref = params.scriptureFocus.ifBlank { c.defaultVerseRef }
        val saintName = params.saintInspiration.ifBlank {
            if (isEs) c.defaultSaintNameEs else c.defaultSaintNameEn
        }
        val situationClause = params.customSituation.trim()
        val petitionClause = params.specificPetition.trim()

        val opening = when (params.sourceBasis) {
            PrayerSourceBasis.NAMES_OF_GOD_EL_ELYON -> if (isEs) {
                "El Elyon — Dios Altísimo, Creador del cielo y de la tierra, Yahvé Shalom (nuestra Paz) y Yahvé Rafa (quien nos sana):"
            } else {
                "El Elyon — God Most High, Possessor of heaven and earth, Yahweh Shalom (our Peace) and Yahweh Rapha (our Healer):"
            }
            PrayerSourceBasis.DIRECTLY_SCRIPTURE -> if (isEs) {
                "Señor Dios de la Palabra Viva, hoy oramos directamente sobre Tu promesa en $ref (${translation.shortCode}): «${c.defaultVerseEs}»"
            } else {
                "Lord God of the Living Word, we pray directly upon Your promise in $ref (${translation.shortCode}): \"${c.defaultVerseEn}\""
            }
            PrayerSourceBasis.MARIAN_AND_LITURGICAL -> if (isEs) {
                "Oh Padre Celestial, unidos al corazón humilde de la Santísima Madre María que proclamó el Magníficat, venimos ante Ti con confianza filial:"
            } else {
                "Heavenly Father, united with the humble heart of Holy Mother Mary who sang the Magnificat, we come before You with childlike trust:"
            }
            PrayerSourceBasis.SAINTS_STORIES_AND_LIVES -> if (isEs) {
                "Dios de toda gracia, que coronaste de luz a tus santos fieles como $saintName, hoy elevamos nuestra voz en comunión con ellos:"
            } else {
                "God of all grace, who filled faithful witnesses like $saintName with courage and mercy, we lift our voices in communion with them:"
            }
            PrayerSourceBasis.ECUMENICAL_UNIVERSAL -> if (isEs) {
                "Amado Creador y Padre de toda la humanidad, Luz que une a todos los corazones en amor y misericordia:"
            } else {
                "Beloved Creator and Father of all humanity, Radiant Light who unites every seeking heart in love and mercy:"
            }
            PrayerSourceBasis.ALL_SACRED_SOURCES -> if (isEs) {
                "El Elyon, Dios Altísimo y Padre lleno de ternura, venimos a Ti en el nombre de Jesús y en la paz del Espíritu Santo:"
            } else {
                "El Elyon, God Most High and tender Heavenly Father, we come before You in the name of Jesus and the peace of the Holy Spirit:"
            }
        }

        val middleSituation = buildString {
            if (isEs) {
                append("Conoces profundamente este momento de ${c.labelEs.lowercase()}")
                if (situationClause.isNotBlank()) {
                    append(" — especialmente lo que estoy viviendo ahora: $situationClause")
                }
                append(". ")
                if (petitionClause.isNotBlank()) {
                    append("Te presentamos con fe nuestra petición concreta: $petitionClause. ")
                } else {
                    append("Derrama Tu luz, Tu consuelo y Tu providencia sobre cada detalle de esta necesidad. ")
                }
            } else {
                append("You know intimately this season of ${c.labelEn.lowercase()}")
                if (situationClause.isNotBlank()) {
                    append(" — especially what I am walking through right now: $situationClause")
                }
                append(". ")
                if (petitionClause.isNotBlank()) {
                    append("With humble faith we place this specific petition into Your hands: $petitionClause. ")
                } else {
                    append("Pour Your healing light, clarity, and gentle providence into every corner of this need. ")
                }
            }
        }

        val scripturePart = if (params.includeScriptureCitations && params.sourceBasis != PrayerSourceBasis.DIRECTLY_SCRIPTURE) {
            if (isEs) {
                "\n\n📖 Palabra de Dios ($ref): «${c.defaultVerseEs}» Que esta Escritura sea lámpara para nuestros pasos hoy."
            } else {
                "\n\n📖 Grounded in Scripture ($ref): \"${c.defaultVerseEn}\" Let Your Word be a steady lamp for our feet today."
            }
        } else ""

        val saintPart = if (params.includeSaintStory || params.sourceBasis == PrayerSourceBasis.SAINTS_STORIES_AND_LIVES) {
            if (isEs) {
                "\n\n🕊️ Testimonio de los Santos ($saintName): ${c.saintStorySnippetEs} Como ellos confiaron en Ti, enséñanos a caminar en esperanza."
            } else {
                "\n\n🕊️ Witness of the Saints ($saintName): ${c.saintStorySnippetEn} Just as they trusted You, strengthen our hearts to walk in peace."
            }
        } else ""

        val deepClosing = when (params.lengthTone) {
            PrayerLengthTone.BREATH_SHORT -> if (isEs) {
                "\n\nSeñor Jesús, en Ti confío. Amén."
            } else {
                "\n\nLord Jesus, I trust in You. Amen."
            }
            PrayerLengthTone.HEARTFELT_FULL -> if (isEs) {
                "\n\nSantísima Madre María y $saintName, acompáñennos con su intercesión mientras adoramos solo a Dios Padre, Hijo y Espíritu Santo. Que Tu paz reine en nuestro hogar hoy y siempre. Amén."
            } else {
                "\n\nHoly Mother Mary and $saintName, pray with us as we adore God alone—Father, Son, and Holy Spirit. May Your radiant peace guard our hearts and home today and forever. Amen."
            }
            PrayerLengthTone.LITURGICAL_NOVENA -> if (isEs) {
                "\n\nRespondemos con fe:\n• Oh El Elyon, Roca nuestra — escúchanos y fortalécenos.\n• Señor Jesús, Buen Pastor — camina a nuestro lado.\n• Espíritu Santo Consolador — renueva nuestra esperanza.\n• Santísima Madre María y $saintName — rueguen por nosotros.\n\nGloria al Padre, al Hijo y al Espíritu Santo, por los siglos de los siglos. Amén."
            } else {
                "\n\nLiturgical Response of Trust:\n• O El Elyon, our Rock and Refuge — hear us and uphold us.\n• Lord Jesus, Good Shepherd — walk beside us in every valley.\n• Holy Spirit, Comforter — renew our courage and clarity.\n• Holy Mother Mary and $saintName — pray with us before the throne of grace.\n\nGlory be to the Father, and to the Son, and to the Holy Spirit, now and forever. Amen."
            }
        }

        val fullPrayer = buildString {
            append(opening)
            append("\n\n")
            append(middleSituation)
            append(scripturePart)
            append(saintPart)
            append(deepClosing)
        }

        val primarySender = when (mode) {
            CompanionMode.MARY -> MessageSender.MARY
            CompanionMode.JUAN_DIEGO -> MessageSender.JUAN_DIEGO
            CompanionMode.JESUS, CompanionMode.BOTH -> MessageSender.JESUS
        }

        val citationSummary = "$ref • $saintName"
        val turns = mutableListOf(
            GeneratedDialogueTurn(
                sender = primarySender,
                message = fullPrayer,
                reference = citationSummary
            )
        )
        if (mode == CompanionMode.BOTH) {
            turns.add(
                GeneratedDialogueTurn(
                    sender = MessageSender.MARY,
                    message = if (isEs) {
                        "Mi querido hijo, guardo esta oración única contigo en mi corazón. Puedes tocar el botón de guardar en diario para conservarla siempre y volver a rezarla cada día."
                    } else {
                        "My dear child, I hold this one-of-a-kind prayer with you in my heart. Tap Save to Journal on this card anytime to keep it close and pray it again."
                    },
                    reference = "Luke 2:19 • Magnificat (Luke 1:46-55)"
                )
            )
        }
        return turns
    }
}
