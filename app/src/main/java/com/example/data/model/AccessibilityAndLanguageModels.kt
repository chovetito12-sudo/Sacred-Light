package com.example.data.model

enum class AppLanguage(val code: String, val nativeLabel: String, val localeTag: String) {
    ENGLISH("en", "English", "en-US"),
    SPANISH("es", "Español", "es-ES");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class BibleTranslation(
    val language: AppLanguage,
    val shortCode: String,
    val displayName: String,
    val styleDescriptionEn: String,
    val styleDescriptionEs: String
) {
    // English Public-Domain & Traditional Translations
    KJV(
        AppLanguage.ENGLISH,
        "KJV",
        "King James Version (1611)",
        "Classic poetic cadence & timeless English heritage",
        "Estilo clásico poético tradicional en inglés"
    ),
    WEB(
        AppLanguage.ENGLISH,
        "WEB",
        "World English Bible",
        "Clear, warm modern English for daily reading",
        "Inglés moderno claro y cálido para lectura diaria"
    ),
    ASV(
        AppLanguage.ENGLISH,
        "ASV",
        "American Standard Version",
        "Faithful, literal wording for deep study",
        "Traducción literal fiel para estudio profundo"
    ),
    DRA(
        AppLanguage.ENGLISH,
        "DRA",
        "Douay-Rheims Catholic",
        "Historic Catholic translation rich in traditional grace",
        "Traducción católica histórica tradicional"
    ),
    BBE(
        AppLanguage.ENGLISH,
        "BBE",
        "Bible in Basic English",
        "Simple, gentle phrasing ideal for families & kids",
        "Lenguaje sencillo y suave ideal para familias y niños"
    ),
    YLT(
        AppLanguage.ENGLISH,
        "YLT",
        "Young's Literal Translation",
        "Close word-for-word rendering of Hebrew & Greek",
        "Traducción literal cercana al hebreo y griego"
    ),

    // Spanish Translations
    RVR1909(
        AppLanguage.SPANISH,
        "RVR",
        "Reina-Valera (1909)",
        "Beloved classic Spanish scripture heritage",
        "Clásica y amada traducción tradicional en español"
    ),
    VBL(
        AppLanguage.SPANISH,
        "VBL",
        "Versión Biblia Libre",
        "Clear, contemporary Spanish for everyday life",
        "Español contemporáneo claro para la vida diaria"
    ),
    TORRES_AMAT(
        AppLanguage.SPANISH,
        "TA",
        "Biblia Torres Amat (Católica)",
        "Historic Catholic Spanish translation with reverent warmth",
        "Traducción católica histórica con cálida reverencia"
    ),
    SE1569(
        AppLanguage.SPANISH,
        "SE",
        "Sagradas Escrituras (Biblia del Oso)",
        "Historic poetic Spanish literary translation",
        "Histórica traducción literaria poética en español"
    ),
    SENCILLA(
        AppLanguage.SPANISH,
        "BS",
        "Biblia Familiar Sencilla",
        "Gentle, easy-to-understand Spanish for kids & families",
        "Español muy sencillo y cercano para niños y familias"
    );

    companion object {
        fun forLanguage(language: AppLanguage): List<BibleTranslation> =
            entries.filter { it.language == language }

        fun defaultFor(language: AppLanguage): BibleTranslation =
            if (language == AppLanguage.SPANISH) RVR1909 else WEB

        fun fromName(name: String?, fallbackLanguage: AppLanguage): BibleTranslation =
            entries.firstOrNull { it.name == name } ?: defaultFor(fallbackLanguage)
    }
}

enum class InterpretationLens(
    val labelEn: String,
    val labelEs: String,
    val descriptionEn: String,
    val descriptionEs: String
) {
    ECUMENICAL(
        "Universal & Inclusive",
        "Universal e Inclusiva",
        "Honors love, dignity, and shared moral wisdom welcoming all backgrounds",
        "Honra el amor, la dignidad y la sabiduría compartida acogiendo a todos"
    ),
    CATHOLIC(
        "Catholic & Marian",
        "Católica y Mariana",
        "Rooted in Scripture, Holy Mother Mary, saints' visions, and tradition",
        "Arraigada en la Escritura, la Virgen María, santos y tradición"
    ),
    ORTHODOX(
        "Contemplative & Orthodox",
        "Contemplativa y Ortodoxa",
        "Emphasizes inner stillness, mystery, mercy, and sacred creation",
        "Destaca la quietud interior, la misericordia y la creación sagrada"
    ),
    PROTESTANT(
        "Gospel & Grace-Centered",
        "Centrada en el Evangelio",
        "Focuses directly on Scripture, grace, personal trust, and discipleship",
        "Enfocada en la Escritura, la gracia y el seguimiento personal de Jesús"
    ),
    HISTORICAL(
        "Historical & Cultural",
        "Histórica y Cultural",
        "Explores 1st-century Galilee, Hebrew & Greek roots, and context",
        "Explora la Galilea del siglo I y el contexto hebreo y griego"
    ),
    FAMILY_EARTH(
        "Family Virtues & Earth Care",
        "Familia y Cuidado de la Tierra",
        "Applies teachings to parenting, ethics, kindness, and ecology",
        "Aplica las enseñanzas a la familia, virtudes y cuidado del planeta"
    ),
    ETHIOPIAN_ORTHODOX(
        "Ethiopian Tewahedo (81 Books)",
        "Ortodoxa Etíope (81 Libros)",
        "Honors the ancient 81-book Ge'ez canon including 1 Enoch, Jubilees, and Ethiopian Christian heritage",
        "Honra el antiguo canon Ge'ez de 81 libros incluyendo 1 Enoc, Jubileos y la herencia cristiana etíope"
    ),
    LATTER_DAY_SAINT(
        "Church of Jesus Christ (LDS & Book of Mormon)",
        "Iglesia de Jesucristo (SUD y Libro de Mormón)",
        "Reads the Bible alongside The Book of Mormon as another testament of Jesus Christ, eternal families, and living faith",
        "Lee la Biblia junto al Libro de Mormón como otro testamento de Jesucristo, familias eternas y fe viva"
    );

    companion object {
        fun fromName(name: String?): InterpretationLens =
            entries.firstOrNull { it.name == name } ?: ECUMENICAL
    }
}

enum class JesusVoicePreset(
    val labelEn: String,
    val labelEs: String,
    val pitch: Float,
    val rate: Float,
    val preferDeepVoice: Boolean
) {
    WARM_SHEPHERD("Warm Deep Shepherd", "Pastor Cálido y Profundo", 0.88f, 0.93f, true),
    GENTLE_TEACHER("Bright Charismatic Teacher", "Maestro Carismático", 1.02f, 1.03f, false),
    PEACEFUL_CONTEMPLATIVE("Slow Contemplative Baritone", "Barítono Contemplativo Pausado", 0.78f, 0.82f, true),
    JOYFUL_STORYTELLER("Lively Joyful Storyteller", "Narrador Alegre y Vivo", 1.10f, 1.10f, false);

    companion object {
        fun fromName(name: String?): JesusVoicePreset =
            entries.firstOrNull { it.name == name } ?: WARM_SHEPHERD
    }
}

enum class MaryVoicePreset(
    val labelEn: String,
    val labelEs: String,
    val pitch: Float,
    val rate: Float,
    val preferBrightVoice: Boolean
) {
    TENDER_MOTHER("Warm Tender Mother", "Madre Tierna y Cálida", 1.02f, 0.95f, true),
    NAZARETH_HEARTH("Deep Soothing Alto", "Contralto Serena de Nazaret", 0.88f, 0.89f, false),
    LUMINOUS_GRACE("Bright Radiant Soprano", "Soprano Luminosa y Alegre", 1.16f, 1.05f, true),
    GENTLE_LULLABY("Slow Gentle Lullaby", "Arrullo Suave y Pausado", 0.95f, 0.80f, true);

    companion object {
        fun fromName(name: String?): MaryVoicePreset =
            entries.firstOrNull { it.name == name } ?: TENDER_MOTHER
    }
}

data class SaintVoiceSignature(
    val saintId: String,
    val voiceLabelEn: String,
    val voiceLabelEs: String,
    val pitch: Float,
    val rate: Float,
    val isFemaleVoice: Boolean,
    val spanishAccentWarmth: Boolean = false
)

object SaintVoiceCatalog {
    val signatures: Map<String, SaintVoiceSignature> = mapOf(
        "saint_francis" to SaintVoiceSignature(
            "saint_francis", "Joyful Troubadour (Warm Male Baritone)", "Trovador Alegre (Barítono Cálido)",
            0.95f, 0.98f, false
        ),
        "saint_therese" to SaintVoiceSignature(
            "saint_therese", "Little Flower (Warm Soft Female)", "Florecita (Voz Femenina Dulce)",
            1.05f, 0.96f, true
        ),
        "saint_hildegard" to SaintVoiceSignature(
            "saint_hildegard", "Mystic Abbess (Resonant Female Alto)", "Abadesa Mística (Contralto Serena)",
            0.97f, 0.93f, true
        ),
        "saint_bakhita" to SaintVoiceSignature(
            "saint_bakhita", "Gentle Witness (Calm Warm Female)", "Testigo Serena (Femenina Cálida)",
            1.00f, 0.93f, true
        ),
        "saint_juan_diego" to SaintVoiceSignature(
            "saint_juan_diego", "Warm Tepeyac Messenger (Gentle Male Tenor)", "Mensajero de Tepeyac (Tenor Masculino Cálido)",
            0.94f, 0.94f, false, spanishAccentWarmth = true
        ),
        "saint_martin_de_porres" to SaintVoiceSignature(
            "saint_martin_de_porres", "Kind Healer (Deep Reassuring Male)", "Sanador Bondadoso (Voz Masculina Grave)",
            0.89f, 0.93f, false
        ),
        "saint_faustina" to SaintVoiceSignature(
            "saint_faustina", "Merciful Heart (Clear Gentle Female)", "Corazón Misericordioso (Femenina Clara)",
            1.03f, 0.94f, true
        ),
        "saint_teresa_avila" to SaintVoiceSignature(
            "saint_teresa_avila", "Wise Companion (Lively Warm Female)", "Compañera Sabia (Femenina Viva y Cálida)",
            0.99f, 0.97f, true
        )
    )

    fun forSaint(saintId: String): SaintVoiceSignature =
        signatures[saintId] ?: SaintVoiceSignature(
            saintId, "Peaceful Narrator", "Narrador Sereno", 0.98f, 0.95f, false
        )
}

enum class SignConcept(
    val glossEn: String,
    val glossEs: String,
    val cueEn: String,
    val cueEs: String
) {
    WELCOME("WELCOME", "BIENVENIDO", "Open hand sweeps warmly inward", "Mano abierta acogiendo hacia el pecho"),
    PEACE("PEACE", "PAZ", "Palms gently press outward & down", "Manos descienden suavemente en calma"),
    LOVE("LOVE", "AMOR", "Arms crossed tenderly over heart", "Brazos cruzados suavemente sobre el corazón"),
    PRAY("PRAY", "ORAR", "Palms joined together in stillness", "Palmas unidas con serenidad"),
    FAMILY("FAMILY", "FAMILIA", "Hands trace a warm circle together", "Manos trazan un círculo cálido"),
    EARTH("EARTH", "TIERRA", "Cradling the living globe gently", "Acunando la tierra viva con cuidado"),
    THANK_YOU("THANK YOU", "GRACIAS", "Hand touches chin & offers forward", "Mano desde la barbilla hacia adelante"),
    LIGHT("LIGHT / HOPE", "LUZ / ESPERANZA", "Hands open upward like sunrise", "Manos se abren hacia lo alto como el alba"),
    JESUS("JESUS", "JESÚS", "Gentle palm-to-palm sign of Jesus", "Seña suave en las palmas por Jesús"),
    MARY("MOTHER MARY", "MADRE MARÍA", "Graceful hand near brow & heart", "Mano tierna cerca de la frente y corazón"),
    KINDNESS("KINDNESS", "BONDAD", "Soft circular motion over chest", "Movimiento circular suave sobre el pecho"),
    LISTEN("LISTEN", "ESCUCHAR", "Hand cups gently near ear", "Mano cerca del oído escuchando");

    companion object {
        fun detectFromText(text: String): SignConcept {
            val lower = text.lowercase()
            return when {
                lower.contains("peace") || lower.contains("paz") || lower.contains("calm") || lower.contains("calma") -> PEACE
                lower.contains("love") || lower.contains("amor") || lower.contains("heart") || lower.contains("corazón") || lower.contains("amar") -> LOVE
                lower.contains("pray") || lower.contains("orar") || lower.contains("oración") || lower.contains("amen") || lower.contains("amén") -> PRAY
                lower.contains("earth") || lower.contains("tierra") || lower.contains("bird") || lower.contains("tree") || lower.contains("nature") || lower.contains("creación") || lower.contains("naturaleza") -> EARTH
                lower.contains("family") || lower.contains("familia") || lower.contains("home") || lower.contains("hogar") || lower.contains("children") || lower.contains("niños") -> FAMILY
                lower.contains("thank") || lower.contains("gracia") || lower.contains("gratitud") -> THANK_YOU
                lower.contains("jesus") || lower.contains("jesús") || lower.contains("christ") || lower.contains("cristo") -> JESUS
                lower.contains("mary") || lower.contains("maría") || lower.contains("mother") || lower.contains("madre") || lower.contains("guadalupe") -> MARY
                lower.contains("kind") || lower.contains("mercy") || lower.contains("forgiv") || lower.contains("bondad") || lower.contains("misericordia") || lower.contains("perdón") -> KINDNESS
                lower.contains("light") || lower.contains("hope") || lower.contains("luz") || lower.contains("esperanza") || lower.contains("joy") || lower.contains("alegría") -> LIGHT
                lower.contains("listen") || lower.contains("hear") || lower.contains("escuch") -> LISTEN
                else -> WELCOME
            }
        }
    }
}

enum class UserAgeGroup(
    val labelEn: String,
    val labelEs: String,
    val descEn: String,
    val descEs: String,
    val defaultKidsOnly: Boolean
) {
    KIDS_UNDER_12(
        "Kids (Ages 4–12)",
        "Niños (4–12 años)",
        "Saint Juan Diego's Kids Garden, animated stories, games, angels & kids chat",
        "Jardín de San Juan Diego, historias animadas, juegos, ángeles y charla infantil",
        true
    ),
    TEEN_13_17(
        "Teens (Ages 13–17)",
        "Jóvenes (13–17 años)",
        "Full-featured with stories, quizzes, daily prayers, voice chat & music-like calm",
        "Versión completa con historias, quizzes, oraciones, charla por voz y paz",
        false
    ),
    ADULT(
        "Adult (18+)",
        "Adulto (18+)",
        "Full-featured with classical paintings, Rosary, novenas, catechism, churches & journal",
        "Versión completa con arte clásico, Rosario, novenas, catecismo, iglesias y diario",
        false
    ),
    FAMILY_ALL_AGES(
        "Whole Family",
        "Toda la Familia",
        "Full-featured for parents & children together with quick 1-tap Kids Garden switch",
        "Versión completa para padres e hijos juntos con acceso rápido al Jardín Infantil",
        false
    );

    companion object {
        fun fromName(name: String?): UserAgeGroup =
            entries.firstOrNull { it.name == name } ?: ADULT
    }
}

data class UserPreferencesState(
    val kidsMode: Boolean = false,
    val kidsOnlyMode: Boolean = false,
    val userAgeGroup: UserAgeGroup = UserAgeGroup.ADULT,
    val onboardingCompleted: Boolean = false,
    val tutorialVersionSeen: Int = 0,
    val autoSpeakReplies: Boolean = false,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val englishTranslation: BibleTranslation = BibleTranslation.WEB,
    val spanishTranslation: BibleTranslation = BibleTranslation.RVR1909,
    val interpretationLens: InterpretationLens = InterpretationLens.ECUMENICAL,
    val jesusVoice: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD,
    val maryVoice: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER,
    val customVoiceOverrides: Map<String, String> = emptyMap(),
    val selectedAvatars: Map<String, String> = emptyMap(),
    val arcadeTotalPoints: Int = 0,
    val arcadeBestScores: Map<String, Int> = emptyMap(),
    val arcadeHighestStages: Map<String, Int> = emptyMap(),
    val autoCheckUpdatesOnline: Boolean = true,
    val dailyBibleDayIndex: Int = 0,
    val dailyBibleSegmentIndex: Int = 0,
    val dailyBibleReaderCharacter: String = "JESUS",
    val completedBibleDays: Set<Int> = emptySet(),
    val selectedWorldBibleId: String = "en_web",
    val selectedHomeschoolGrade: Int = 0,
    val completedHomeschoolLessons: Set<String> = emptySet(),
    val subtitlesEnabled: Boolean = true,
    val signLanguageEnabled: Boolean = false,
    val continuousListeningEnabled: Boolean = false,
    val dailyReminderEnabled: Boolean = false,
    val dailyReminderHour: Int = 8,
    val dailyReminderMinute: Int = 0
) {
    val activeTranslation: BibleTranslation
        get() = if (language == AppLanguage.SPANISH) spanishTranslation else englishTranslation

    val shouldShowInitialTutorial: Boolean
        get() = !onboardingCompleted || tutorialVersionSeen < CURRENT_TUTORIAL_VERSION

    fun voiceOverrideFor(characterKey: String, lang: AppLanguage = language): String? =
        customVoiceOverrides["${characterKey}_${lang.code}"]?.takeIf { it.isNotBlank() }

    companion object {
        const val CURRENT_TUTORIAL_VERSION = 3
    }
}
