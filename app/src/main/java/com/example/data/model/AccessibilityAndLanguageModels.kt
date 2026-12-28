package com.example.data.model

enum class AppLanguage(val code: String, val nativeLabel: String, val localeTag: String) {
    ENGLISH("en", "English", "en-US"),
    SPANISH("es", "Español", "es-MX");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

/**
 * Regional Spanish accent preferences: prioritizes warm Mexican Spanish (es-MX) and
 * American/US Spanish (es-US) across most voices while keeping select historic European
 * saints & presets in Castilian Spanish (es-ES).
 */
enum class SpanishAccentRegion(
    val labelEn: String,
    val labelEs: String,
    val countryOrder: List<String>,
    val fallbackLocaleTag: String
) {
    MEXICAN(
        labelEn = "Mexican Spanish (MX)",
        labelEs = "Español Mexicano (MX)",
        countryOrder = listOf("MX", "US", "CO", "AR", "ES"),
        fallbackLocaleTag = "es-MX"
    ),
    US_LATAM(
        labelEn = "American / US Spanish (US)",
        labelEs = "Español Americano (EE. UU.)",
        countryOrder = listOf("US", "MX", "CO", "ES"),
        fallbackLocaleTag = "es-US"
    ),
    SPAIN_CASTILIAN(
        labelEn = "Castilian Spanish (ES)",
        labelEs = "Español Castellano (ES)",
        countryOrder = listOf("ES", "MX", "US"),
        fallbackLocaleTag = "es-ES"
    )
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
    ),
    JEHOVAHS_WITNESS(
        "Jehovah's Witnesses & Kingdom Hope",
        "Testigos de Jehová y Esperanza del Reino",
        "Honors God's personal name Jehovah (YHWH), daily Bible study, Christ Jesus as reigning King of God's Kingdom, peaceful neutrality, and hope of a restored Paradise Earth",
        "Honra el nombre personal de Dios Jehová (YHWH), el estudio bíblico diario, a Cristo Jesús como Rey del Reino de Dios, la neutralidad pacífica y la esperanza de un Paraíso en la Tierra"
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
    val preferDeepVoice: Boolean,
    val spanishAccentRegion: SpanishAccentRegion = SpanishAccentRegion.MEXICAN
) {
    WARM_SHEPHERD("Warm Shepherd Baritone", "Pastor Cálido (Acento Mexicano)", 0.89f, 0.95f, true, SpanishAccentRegion.MEXICAN),
    GENTLE_TEACHER("Charismatic Galilean Teacher", "Maestro Carismático (Español Americano)", 0.94f, 0.98f, false, SpanishAccentRegion.US_LATAM),
    PEACEFUL_CONTEMPLATIVE("Deep Contemplative Baritone", "Barítono Sereno (Acento Castellano)", 0.84f, 0.91f, true, SpanishAccentRegion.SPAIN_CASTILIAN),
    JOYFUL_STORYTELLER("Warm Expressive Storyteller", "Narrador Masculino (Acento Mexicano)", 0.95f, 1.01f, false, SpanishAccentRegion.MEXICAN);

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
    val preferBrightVoice: Boolean,
    val spanishAccentRegion: SpanishAccentRegion = SpanishAccentRegion.MEXICAN
) {
    TENDER_MOTHER("Warm Tender Mother", "Madre Tierna (Acento Mexicano)", 1.03f, 0.96f, true, SpanishAccentRegion.MEXICAN),
    GUADALUPE_GRACE("Soothing Lady of Guadalupe", "Dulce Voz de Guadalupe (Mexicana)", 1.04f, 0.94f, true, SpanishAccentRegion.MEXICAN),
    CHARISMATIC_COMPANION("Warm Charismatic Friend", "Compañera Cálida (Español Americano)", 1.05f, 0.99f, true, SpanishAccentRegion.US_LATAM),
    NAZARETH_HEARTH("Velvet Soothing Mezzo", "Hogar de Nazaret (Acento Castellano)", 1.01f, 0.94f, false, SpanishAccentRegion.SPAIN_CASTILIAN),
    LUMINOUS_GRACE("Radiant Joyful Soprano", "Soprano Luminosa (Español Americano)", 1.07f, 1.00f, true, SpanishAccentRegion.US_LATAM),
    GENTLE_LULLABY("Soft Flowing Lullaby", "Arrullo Dulce (Acento Mexicano)", 1.02f, 0.92f, true, SpanishAccentRegion.MEXICAN),
    CONSOLING_HEART("Consoling Compassionate Heart", "Corazón Compasivo (Acento Mexicano)", 1.01f, 0.95f, false, SpanishAccentRegion.MEXICAN),
    STAR_OF_THE_SEA("Graceful Star of the Sea", "Estrella del Mar (Acento Castellano)", 1.06f, 0.97f, true, SpanishAccentRegion.SPAIN_CASTILIAN);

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
    val spanishAccentWarmth: Boolean = false,
    val frenchAccentWarmth: Boolean = false,
    val isChildVoice: Boolean = false,
    val isChildBoyVoice: Boolean = false,
    val spanishAccentRegion: SpanishAccentRegion = SpanishAccentRegion.MEXICAN
)

object SaintVoiceCatalog {
    val signatures: Map<String, SaintVoiceSignature> = mapOf(
        "saint_francis" to SaintVoiceSignature(
            "saint_francis", "Joyful Troubadour (Warm Male Baritone)", "Trovador Alegre (Barítono Mexicano)",
            0.91f, 0.97f, false, spanishAccentRegion = SpanishAccentRegion.MEXICAN
        ),
        "saint_therese" to SaintVoiceSignature(
            "saint_therese", "Little Flower (Warm Youthful Female)", "Florecita de Lisieux (Español Americano)",
            1.05f, 0.96f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "saint_hildegard" to SaintVoiceSignature(
            "saint_hildegard", "Mystic Abbess (Resonant Female Mezzo)", "Abadesa Mística (Acento Castellano)",
            0.99f, 0.95f, true, spanishAccentRegion = SpanishAccentRegion.SPAIN_CASTILIAN
        ),
        "saint_bakhita" to SaintVoiceSignature(
            "saint_bakhita", "Gentle Witness (Calm Warm Female)", "Testigo Serena (Español Americano)",
            1.01f, 0.95f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "saint_juan_diego" to SaintVoiceSignature(
            "saint_juan_diego", "Warm Tepeyac Messenger (Natural Male Tenor)", "Mensajero del Tepeyac (Acento Mexicano)",
            0.90f, 0.95f, false, spanishAccentWarmth = true, spanishAccentRegion = SpanishAccentRegion.MEXICAN
        ),
        "saint_martin_de_porres" to SaintVoiceSignature(
            "saint_martin_de_porres", "Kind Healer (Deep Reassuring Male)", "Sanador Bondadoso (Español Americano)",
            0.87f, 0.94f, false, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "saint_faustina" to SaintVoiceSignature(
            "saint_faustina", "Merciful Heart (Clear Gentle Female)", "Corazón Misericordioso (Español Americano)",
            1.03f, 0.96f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "saint_teresa_avila" to SaintVoiceSignature(
            "saint_teresa_avila", "Wise Companion (Lively Warm Female)", "Santa Teresa de Ávila (Acento Castellano)",
            1.01f, 0.98f, true, spanishAccentRegion = SpanishAccentRegion.SPAIN_CASTILIAN
        ),
        // ==================== V27/V28 SACRED SECTION LIAISONS ====================
        "liaison_guadalupe" to SaintVoiceSignature(
            "liaison_guadalupe", "Our Lady of Guadalupe (Warm Maternal Female)", "Virgen de Guadalupe (Acento Mexicano)",
            1.04f, 0.94f, true, spanishAccentWarmth = true, spanishAccentRegion = SpanishAccentRegion.MEXICAN
        ),
        "liaison_bridget_sweden" to SaintVoiceSignature(
            "liaison_bridget_sweden", "St. Bridget of Sweden (Warm Hearth Female)", "Santa Brígida de Suecia (Acento Castellano)",
            1.01f, 0.94f, true, spanishAccentRegion = SpanishAccentRegion.SPAIN_CASTILIAN
        ),
        "liaison_odilia" to SaintVoiceSignature(
            "liaison_odilia", "St. Odilia of Alsace (Luminous Library Female)", "Santa Odilia (Español Americano)",
            1.03f, 0.95f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "liaison_clare_assisi" to SaintVoiceSignature(
            "liaison_clare_assisi", "St. Clare of Assisi (Gentle Radiant Female)", "Santa Clara de Asís (Español Americano)",
            1.06f, 0.96f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        ),
        "liaison_benedict_labre" to SaintVoiceSignature(
            "liaison_benedict_labre", "St. Benedict Joseph Labre (French-Accented Male)", "San José Benito Labre (Masculina con Acento Francés)",
            0.89f, 0.91f, false, frenchAccentWarmth = true, spanishAccentRegion = SpanishAccentRegion.MEXICAN
        ),
        "liaison_mary_magdalene" to SaintVoiceSignature(
            "liaison_mary_magdalene", "St. Mary Magdalene (Expressive Museum Female)", "Santa María Magdalena (Acento Castellano)",
            1.02f, 0.95f, true, spanishAccentRegion = SpanishAccentRegion.SPAIN_CASTILIAN
        ),
        "liaison_infant_jesus" to SaintVoiceSignature(
            "liaison_infant_jesus", "Infant Jesus (Sweet Little Child Voice)", "Divino Niño Jesús (Voz Dulce de Niño Pequeño)",
            1.40f, 1.05f, isFemaleVoice = true, isChildVoice = true, isChildBoyVoice = true, spanishAccentRegion = SpanishAccentRegion.MEXICAN
        ),
        "liaison_angel_celestial" to SaintVoiceSignature(
            "liaison_angel_celestial", "Archangel Gabriel (Serene Luminous Angelic Voice)", "Arcángel Gabriel (Voz Celestial — Español Americano)",
            1.05f, 0.94f, true, spanishAccentRegion = SpanishAccentRegion.US_LATAM
        )
    )

    fun forSaint(saintId: String): SaintVoiceSignature =
        signatures[saintId] ?: SaintVoiceSignature(
            saintId, "Peaceful Narrator", "Narrador Sereno (Mexicano)", 0.95f, 0.95f, false,
            spanishAccentRegion = SpanishAccentRegion.MEXICAN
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
    LOVE("LOVE", "AMOR", "ASL I-Love-You / arms over heart", "Seña Te Amo / brazos sobre el corazón"),
    PRAY("PRAY", "ORAR", "Palms joined together in stillness", "Palmas unidas en oración serena"),
    FAMILY("FAMILY", "FAMILIA", "F-hands trace a warm circle together", "Manos en F trazan un círculo cálido"),
    EARTH("EARTH", "TIERRA", "Cradling the living globe gently", "Acunando la tierra viva con cuidado"),
    THANK_YOU("THANK YOU", "GRACIAS", "Hand touches chin & offers forward", "Mano desde la barbilla hacia adelante"),
    LIGHT("LIGHT / SUN", "LUZ / SOL", "Hands open upward like sunrise", "Manos se abren hacia lo alto como el alba"),
    JESUS("JESUS", "JESÚS", "Middle finger gently touches each palm", "Dedo medio toca suavemente cada palma"),
    MARY("MOTHER MARY", "MADRE MARÍA", "Graceful hand near brow & heart", "Mano tierna cerca de la frente y corazón"),
    KINDNESS("KINDNESS", "BONDAD", "Soft circular motion over chest", "Movimiento circular suave sobre el pecho"),
    LISTEN("LISTEN", "ESCUCHAR", "Hand cups gently near ear", "Mano ahuecada cerca del oído escuchando"),
    GOD("GOD / HEAVEN", "DIOS / CIELO", "Open hand rises upward toward heaven", "Mano abierta se eleva hacia el cielo"),
    FATHER("FATHER", "PADRE", "Open thumb taps forehead gently", "Pulgar abierto toca la frente con respeto"),
    CHILD("CHILD / KIDS", "NIÑO / HIJO", "Flat hand gently pats child-height air", "Mano plana desciende suavemente indicando niño"),
    FRIEND("FRIEND", "AMIGO", "Index fingers gently link together", "Dedos índices se enlazan en amistad"),
    HELP("HELP / SERVE", "AYUDAR / SERVIR", "Supportive palm lifts fist upward", "Palma de apoyo eleva la otra mano"),
    FORGIVE("FORGIVE / MERCY", "PERDONAR / MISERICORDIA", "Fingertips brush gently off open palm", "Dedos limpian suavemente la palma abierta"),
    JOY("JOY / HAPPY", "ALEGRÍA / FELIZ", "Open hands brush upward over chest", "Manos abiertas suben alegres por el pecho"),
    COMFORT("COMFORT / SAD", "CONSUELO / TRISTE", "Gentle hands stroke downward with empathy", "Manos suaves descienden con compasión"),
    BRAVE("BRAVE / STRONG", "VALIENTE / FUERTE", "Fists draw forward with steady strength", "Puños firmes muestran valor y fortaleza"),
    WATER("WATER / SEA", "AGUA / MAR", "W-fingers tap chin & flow like waves", "Mano ondula suavemente como agua viva"),
    BREAD("BREAD / FOOD", "PAN / COMIDA", "Cradled hand slices warm bread gently", "Mano comparte el pan suavemente"),
    BOOK("BIBLE / READ", "BIBLIA / LEER", "Palms open outward like a sacred book", "Palmas se abren como un libro sagrado"),
    SPEAK("SPEAK / SAY", "HABLAR / DECIR", "Index finger moves forward from lips", "Dedo índice sale suavemente de los labios"),
    WALK("WALK / GO", "CAMINAR / IR", "Flat palms step forward in rhythm", "Manos avanzan paso a paso con calma"),
    HOME("HOME / HOUSE", "HOGAR / CASA", "Fingertips meet overhead like a roof", "Puntas de dedos forman un techo protector"),
    ANIMAL("ANIMALS / BIRDS", "ANIMALES / AVES", "Hands flutter gently like bird wings", "Manos aletean suavemente como aves"),
    MUSIC("MUSIC / SING", "MÚSICA / CANTAR", "Hand conducts melody smoothly over arm", "Mano fluye marcando melodía y canto"),
    KING("KING / CROWN", "REY / CORONA", "Hands place a radiant crown above head", "Manos dibujan una corona luminosa"),
    ANGEL("ANGEL / SPIRIT", "ÁNGEL / ESPÍRITU", "Open hands spread like glowing wings", "Manos abiertas se extienden como alas"),
    CROSS("CROSS / SACRIFICE", "CRUZ / SACRIFICIO", "Fingers trace a reverent cross in front", "Mano traza una cruz reverente al frente"),
    HOPE("HOPE / TRUST", "ESPERANZA / FE", "Hand beckons gently from brow forward", "Manos invitan a confiar y esperar"),
    NIGHT("NIGHT / SLEEP", "NOCHE / DORMIR", "Hand arches softly like setting moon", "Mano desciende suave como la noche"),
    YES_AMEN("YES / AMEN", "SÍ / AMÉN", "Fist nods gently in faithful agreement", "Mano asiente suavemente en amén"),
    QUESTION("ASK / WHY", "PREGUNTAR / POR QUÉ", "Curved index finger arcs curiously", "Índice dibuja una pregunta abierta"),
    GIVE("GIVE / SHARE", "DAR / COMPARTIR", "Cupped hands offer a gift outward", "Manos abiertas ofrecen un don"),
    HEAL("HEAL / BLESS", "SANAR / BENDECIR", "Hands unfold from heart outward in blessing", "Manos se abren desde el corazón bendiciendo"),
    FINGERSPELL("FINGERSPELL", "DELETREO MANUAL", "Signing individual letters of the spoken word", "Deletreando letras de la palabra hablada");

    companion object {
        private val STOP_WORDS = setOf(
            "the", "a", "an", "and", "or", "but", "of", "to", "in", "on", "at", "by", "for", "with",
            "from", "as", "is", "are", "was", "were", "be", "been", "being", "that", "this", "these",
            "those", "it", "its", "he", "she", "they", "them", "their", "his", "her", "my", "your",
            "our", "we", "you", "i", "me", "him", "who", "which", "when", "where", "then", "than",
            "so", "if", "into", "out", "up", "down", "over", "under", "very", "just", "also", "not",
            "el", "la", "los", "las", "un", "una", "unos", "unas", "y", "o", "pero", "de", "del",
            "al", "a", "en", "con", "por", "para", "su", "sus", "mi", "tu", "se", "que", "es", "son",
            "fue", "era", "como", "muy", "más", "mas", "sin", "sobre", "entre", "hasta", "desde"
        )

        private fun matchSingleToken(raw: String): SignConcept? {
            val w = raw.lowercase().trim { !it.isLetter() }
            if (w.length < 2) return null
            return when {
                w == "jesus" || w == "jesús" || w.startsWith("christ") || w.startsWith("cristo") || w == "messiah" || w == "mesías" || w == "savior" || w == "salvador" -> JESUS
                w == "mary" || w == "maría" || w == "maria" || w.startsWith("mother") || w.startsWith("madre") || w == "guadalupe" || w == "virgin" || w == "virgen" || w == "mama" || w == "mamá" -> MARY
                w == "god" || w == "dios" || w == "lord" || w == "señor" || w == "senor" || w.startsWith("heaven") || w.startsWith("cielo") || w == "divine" || w == "holy" || w == "santo" || w == "santa" || w == "sacred" || w == "sagrado" -> GOD
                w.startsWith("father") || w.startsWith("padre") || w == "dad" || w == "papá" || w == "abba" -> FATHER
                w.startsWith("angel") || w.startsWith("ángel") || w.startsWith("spirit") || w.startsWith("espíritu") || w == "gabriel" || w == "michael" || w == "miguel" || w == "raphael" || w == "rafael" || w == "wing" || w == "alas" -> ANGEL
                w.startsWith("peace") || w == "paz" || w.startsWith("calm") || w.startsWith("quiet") || w.startsWith("still") || w.startsWith("seren") || w.startsWith("rest") || w.startsWith("descans") -> PEACE
                w.startsWith("love") || w.startsWith("amor") || w.startsWith("amar") || w.startsWith("heart") || w.startsWith("coraz") || w.startsWith("beloved") || w.startsWith("amad") -> LOVE
                w.startsWith("pray") || w.startsWith("orar") || w.startsWith("oraci") || w.startsWith("rosar") || w.startsWith("worship") || w.startsWith("ador") || w.startsWith("praise") || w.startsWith("alab") -> PRAY
                w.startsWith("amen") || w.startsWith("amén") || w == "yes" || w == "sí" || w == "true" || w == "verdad" || w == "indeed" -> YES_AMEN
                w.startsWith("famil") || w.startsWith("brother") || w.startsWith("sister") || w.startsWith("herman") || w.startsWith("parent") || w.startsWith("padres") -> FAMILY
                w.startsWith("child") || w.startsWith("kid") || w.startsWith("son") || w.startsWith("daughter") || w.startsWith("boy") || w.startsWith("girl") || w.startsWith("niñ") || w.startsWith("hij") || w.startsWith("baby") || w.startsWith("bebé") -> CHILD
                w.startsWith("friend") || w.startsWith("amig") || w.startsWith("neighbor") || w.startsWith("prójim") || w.startsWith("compan") || w.startsWith("disci") -> FRIEND
                w.startsWith("earth") || w.startsWith("tierra") || w.startsWith("world") || w.startsWith("mundo") || w.startsWith("tree") || w.startsWith("árbol") || w.startsWith("garden") || w.startsWith("jardín") || w.startsWith("flower") || w.startsWith("flor") || w.startsWith("rose") || w.startsWith("rosa") || w.startsWith("nature") || w.startsWith("naturalez") || w.startsWith("creat") || w.startsWith("plant") || w.startsWith("mountain") || w.startsWith("monte") -> EARTH
                w.startsWith("bird") || w.startsWith("ave") || w.startsWith("pájar") || w.startsWith("animal") || w.startsWith("sheep") || w.startsWith("ovej") || w.startsWith("lamb") || w.startsWith("corder") || w.startsWith("lion") || w.startsWith("león") || w.startsWith("dove") || w.startsWith("paloma") || w.startsWith("fish") || w.startsWith("pez") || w.startsWith("wolf") || w.startsWith("lobo") || w.startsWith("shepherd") || w.startsWith("pastor") -> ANIMAL
                w.startsWith("water") || w.startsWith("agua") || w.startsWith("sea") || w.startsWith("mar") || w.startsWith("river") || w.startsWith("río") || w.startsWith("rain") || w.startsWith("lluvia") || w.startsWith("storm") || w.startsWith("tormenta") || w.startsWith("wave") || w.startsWith("ola") || w.startsWith("flood") || w.startsWith("diluvio") || w.startsWith("bapti") || w.startsWith("bautis") -> WATER
                w.startsWith("bread") || w == "pan" || w.startsWith("food") || w.startsWith("comid") || w.startsWith("eat") || w.startsWith("comer") || w.startsWith("feast") || w.startsWith("banquet") || w.startsWith("hungry") || w.startsWith("hambre") || w.startsWith("wine") || w.startsWith("vino") || w.startsWith("manna") -> BREAD
                w.startsWith("bible") || w.startsWith("bibli") || w.startsWith("scriptur") || w.startsWith("escritur") || w.startsWith("book") || w.startsWith("libro") || w.startsWith("read") || w.startsWith("leer") || w.startsWith("story") || w.startsWith("histori") || w.startsWith("psalm") || w.startsWith("salmo") || w.startsWith("gospel") || w.startsWith("evangeli") || w.startsWith("scroll") || w.startsWith("teach") || w.startsWith("enseñ") || w.startsWith("wisdom") || w.startsWith("sabidur") -> BOOK
                w.startsWith("thank") || w.startsWith("gracia") || w.startsWith("gratit") -> THANK_YOU
                w.startsWith("light") || w == "luz" || w.startsWith("sun") || w == "sol" || w.startsWith("star") || w.startsWith("estrell") || w.startsWith("shine") || w.startsWith("brill") || w.startsWith("fire") || w.startsWith("fuego") || w.startsWith("flame") || w.startsWith("llama") || w.startsWith("glow") || w.startsWith("glory") || w.startsWith("gloria") || w.startsWith("morning") || w.startsWith("mañana") || w.startsWith("dawn") || w.startsWith("alba") -> LIGHT
                w.startsWith("help") || w.startsWith("ayud") || w.startsWith("serv") || w.startsWith("care") || w.startsWith("cuid") || w.startsWith("protect") || w.startsWith("proteg") || w.startsWith("save") || w.startsWith("salv") -> HELP
                w.startsWith("forgiv") || w.startsWith("perdón") || w.startsWith("perdon") || w.startsWith("merc") || w.startsWith("misericor") || w.startsWith("grace") || w.startsWith("cleans") -> FORGIVE
                w.startsWith("kind") || w.startsWith("bondad") || w.startsWith("gentle") || w.startsWith("tiern") || w.startsWith("compassion") || w.startsWith("compasi") || w.startsWith("humbl") || w.startsWith("humild") || w.startsWith("sweet") || w.startsWith("dulce") -> KINDNESS
                w.startsWith("joy") || w.startsWith("alegr") || w.startsWith("happ") || w.startsWith("feliz") || w.startsWith("smile") || w.startsWith("sonr") || w.startsWith("rejoic") || w.startsWith("gozo") || w.startsWith("celebrat") || w.startsWith("laugh") -> JOY
                w.startsWith("sad") || w.startsWith("trist") || w.startsWith("cry") || w.startsWith("llor") || w.startsWith("tear") || w.startsWith("lágrim") || w.startsWith("sorrow") || w.startsWith("dolor") || w.startsWith("grief") || w.startsWith("comfort") || w.startsWith("consuel") || w.startsWith("afraid") || w.startsWith("fear") || w.startsWith("miedo") || w.startsWith("temor") || w.startsWith("anxi") || w.startsWith("alone") || w.startsWith("solo") -> COMFORT
                w.startsWith("brave") || w.startsWith("valien") || w.startsWith("courag") || w.startsWith("valor") || w.startsWith("strong") || w.startsWith("fuert") || w.startsWith("strength") || w.startsWith("fortalez") || w.startsWith("power") || w.startsWith("poder") || w.startsWith("victory") || w.startsWith("victori") || w.startsWith("hero") || w.startsWith("giant") || w.startsWith("goliath") -> BRAVE
                w.startsWith("listen") || w.startsWith("hear") || w.startsWith("escuch") || w.startsWith("oír") || w.startsWith("oir") || w.startsWith("sound") || w.startsWith("voice") || w.startsWith("voz") -> LISTEN
                w.startsWith("speak") || w.startsWith("spoke") || w.startsWith("said") || w == "say" || w.startsWith("tell") || w.startsWith("told") || w.startsWith("word") || w.startsWith("habl") || w.startsWith("dijo") || w.startsWith("decir") || w.startsWith("palabr") || w.startsWith("whisper") || w.startsWith("susurr") || w.startsWith("call") || w.startsWith("llam") || w.startsWith("answer") || w.startsWith("respond") || w.startsWith("proclaim") -> SPEAK
                w.startsWith("walk") || w.startsWith("camin") || w.startsWith("journey") || w.startsWith("viaj") || w.startsWith("follow") || w.startsWith("segu") || w.startsWith("path") || w.startsWith("road") || w.startsWith("send") || w.startsWith("come") || w.startsWith("ven") || w == "go" || w.startsWith("went") || w.startsWith("run") || w.startsWith("corr") || w.startsWith("travel") -> WALK
                w.startsWith("home") || w.startsWith("hogar") || w.startsWith("house") || w.startsWith("casa") || w.startsWith("church") || w.startsWith("iglesi") || w.startsWith("temple") || w.startsWith("templo") || w.startsWith("chapel") || w.startsWith("capill") || w.startsWith("city") || w.startsWith("ciudad") || w.startsWith("village") || w.startsWith("pueblo") || w.startsWith("room") || w.startsWith("ark") || w.startsWith("arca") -> HOME
                w.startsWith("music") || w.startsWith("músic") || w.startsWith("sing") || w.startsWith("sang") || w.startsWith("song") || w.startsWith("cant") || w.startsWith("hymn") || w.startsWith("himno") || w.startsWith("harp") || w.startsWith("arpa") || w.startsWith("choir") || w.startsWith("coro") -> MUSIC
                w.startsWith("king") || w == "rey" || w.startsWith("queen") || w.startsWith("reina") || w.startsWith("crown") || w.startsWith("coron") || w.startsWith("throne") || w.startsWith("trono") || w.startsWith("kingdom") || w.startsWith("reino") || w.startsWith("royal") || w.startsWith("gold") || w.startsWith("oro") -> KING
                w.startsWith("cross") || w == "cruz" || w.startsWith("crucif") || w.startsWith("martyr") || w.startsWith("mártir") || w.startsWith("sacrif") || w.startsWith("suffer") || w.startsWith("sufr") || w.startsWith("blood") || w.startsWith("sangre") -> CROSS
                w.startsWith("hope") || w.startsWith("esperanz") || w.startsWith("faith") || w == "fe" || w.startsWith("trust") || w.startsWith("confi") || w.startsWith("believ") || w.startsWith("creer") || w.startsWith("promis") || w.startsWith("promes") -> HOPE
                w.startsWith("night") || w.startsWith("noch") || w.startsWith("sleep") || w.startsWith("dorm") || w.startsWith("dream") || w.startsWith("sueñ") || w.startsWith("dark") || w.startsWith("oscur") || w.startsWith("moon") || w.startsWith("luna") || w.startsWith("evening") -> NIGHT
                w.startsWith("ask") || w.startsWith("question") || w.startsWith("pregunt") || w == "why" || w == "what" || w == "how" || w.startsWith("wonder") || w.startsWith("por qué") -> QUESTION
                w.startsWith("give") || w.startsWith("gave") || w.startsWith("gift") || w.startsWith("share") || w.startsWith("dar") || w.startsWith("regal") || w.startsWith("compart") || w.startsWith("offer") || w.startsWith("ofrec") || w.startsWith("poor") || w.startsWith("pobre") -> GIVE
                w.startsWith("heal") || w.startsWith("sanar") || w.startsWith("sanó") || w.startsWith("curar") || w.startsWith("bless") || w.startsWith("bendec") || w.startsWith("bendit") || w.startsWith("miracl") || w.startsWith("milagr") || w.startsWith("sick") || w.startsWith("enferm") || w.startsWith("life") || w.startsWith("vida") || w.startsWith("risen") || w.startsWith("resurr") -> HEAL
                w.startsWith("welcom") || w.startsWith("bienven") || w.startsWith("hello") || w == "hola" || w.startsWith("greet") || w.startsWith("salud") || w.startsWith("open") || w.startsWith("abrir") -> WELCOME
                else -> null
            }
        }

        fun detectFromWordAndContext(spokenWord: String, contextPhrase: String): Pair<SignConcept, Char?> {
            val cleanedWord = spokenWord.trim { !it.isLetter() }
            // 1. Direct match on the exact word currently being spoken!
            matchSingleToken(cleanedWord)?.let { return it to null }

            // 2. If it's a capitalized name/place (proper noun) or rich non-stop content word not in our 38-sign set,
            //    actively fingerspell its initial letter so the avatar reacts to every name & unique word!
            val lowerWord = cleanedWord.lowercase()
            if (cleanedWord.length >= 3 && lowerWord !in STOP_WORDS) {
                val isProperNoun = cleanedWord.first().isUpperCase()
                if (isProperNoun) {
                    return FINGERSPELL to cleanedWord.first().uppercaseChar()
                }
            }

            // 3. Otherwise scan the nearest words in the immediate phrase (closest words first)
            val tokens = contextPhrase.split(Regex("[^\\p{L}]+")).filter { it.length >= 2 }
            for (token in tokens) {
                matchSingleToken(token)?.let { return it to null }
            }

            // 4. For any remaining meaningful content word, fingerspell its lead letter rather than freezing on WELCOME!
            if (cleanedWord.length >= 4 && lowerWord !in STOP_WORDS) {
                return FINGERSPELL to cleanedWord.first().uppercaseChar()
            }

            return WELCOME to null
        }

        fun detectFromText(text: String): SignConcept {
            val tokens = text.split(Regex("[^\\p{L}]+")).filter { it.length >= 2 }
            for (token in tokens) {
                matchSingleToken(token)?.let { return it }
            }
            return WELCOME
        }
    }
}

enum class AppThemeStyle(
    val labelEn: String,
    val labelEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val primaryPreviewHex: Long,
    val surfacePreviewHex: Long,
    val accentPreviewHex: Long
) {
    SANCTUARY_PARCHMENT(
        "Sanctuary Parchment",
        "Pergamino del Santuario",
        "Warm ivory manuscript & Marian indigo",
        "Marfil cálido de pergamino e índigo mariano",
        0xFF213C66, 0xFFFBF8F2, 0xFFB8862D
    ),
    CATHEDRAL_MIDNIGHT(
        "Cathedral Midnight",
        "Catedral de Medianoche",
        "Peaceful dark night reading with candle gold",
        "Modo oscuro sereno con luz dorada de vela",
        0xFF0E1A2E, 0xFF142138, 0xFFE8BC62
    ),
    ASSISI_MEADOW(
        "Assisi Olive Meadow",
        "Pradera de Asís",
        "Franciscan sage green, earth warmth & sunlit cream",
        "Verde oliva franciscano, tierra cálida y crema solar",
        0xFF2E5A44, 0xFFF6F8F2, 0xFFC59032
    ),
    GUADALUPE_ROSE(
        "Guadalupe Tilma Rose",
        "Rosa de Guadalupe",
        "Tepeyac deep rose, turquoise mantle & gold stars",
        "Rosa de Tepeyac, manto turquesa y estrellas doradas",
        0xFF7D2E46, 0xFFFDF6F6, 0xFF246A73
    ),
    VATICAN_ROYAL(
        "Vatican Royal Gold",
        "Oro Real Vaticano",
        "Illuminated royal gold, crimson velvet & alabaster",
        "Oro iluminado, terciopelo carmesí y alabastro",
        0xFF7A5311, 0xFFFCF9F0, 0xFF8C2733
    ),
    HIGH_CONTRAST_DAYLIGHT(
        "High-Contrast Clarity",
        "Alto Contraste Claro",
        "Ultra-crisp readability for low vision & bright sun",
        "Lectura ultra nítida para baja visión y sol brillante",
        0xFF0A1931, 0xFFFFFFFF, 0xFF8F5D00
    ),
    WEBAPP_HEAVENLY_GOLD(
        "Web App: Heavenly Gold",
        "App Web: Oro Celestial",
        "Optional Web App ivory & burnished cathedral gold palette",
        "Paleta opcional de la App Web en marfil y oro catedralicio",
        0xFFA67C2E, 0xFFFAF6EE, 0xFF1F3864
    ),
    WEBAPP_MARIAN_LAPIS(
        "Web App: Marian Lapis",
        "App Web: Lapislázuli Mariano",
        "Optional Web App lapis sapphire, alabaster & star gold",
        "Paleta opcional de la App Web en azul lapislázuli y oro",
        0xFF1A438A, 0xFFF4F7FC, 0xFFC59B43
    ),
    WEBAPP_MONASTIC_OAK(
        "Web App: Monastic Oak",
        "App Web: Roble Monástico",
        "Optional Web App warm scriptorium walnut & vellum cream",
        "Paleta opcional de la App Web en nogal monástico y pergamino",
        0xFF5D3F27, 0xFFF8F3EC, 0xFFC28B37
    ),
    WEBAPP_OLIVE_GARDEN(
        "Web App: Olive Garden",
        "App Web: Huerto de Olivos",
        "Optional Web App Gethsemane olive green & sunlit stone",
        "Paleta opcional de la App Web en verde olivo y piedra solar",
        0xFF3A5F43, 0xFFF4F7F2, 0xFFC49238
    ),
    WEBAPP_ROYAL_VESPERS(
        "Web App: Royal Vespers",
        "App Web: Vísperas Reales",
        "Optional Web App deep vespers navy & glowing gold (dark)",
        "Modo oscuro opcional de la App Web en azul vísperas y oro",
        0xFF13223F, 0xFF0F1B33, 0xFFE3B958
    );

    companion object {
        fun fromName(name: String?): AppThemeStyle =
            entries.firstOrNull { it.name == name } ?: SANCTUARY_PARCHMENT
    }
}

enum class AppGuiLayout(
    val labelEn: String,
    val labelEs: String,
    val descEn: String,
    val descEs: String
) {
    FULL_SANCTUARY(
        "Classic Sanctuary",
        "Santuario Clásico",
        "Balanced full experience with all tabs & rich cards",
        "Experiencia completa y equilibrada con pestañas y tarjetas"
    ),
    SIMPLE_CALM(
        "Simple & Easy Mode",
        "Modo Sencillo y Claro",
        "Larger text, bigger buttons & distraction-free daily essentials",
        "Texto más grande, botones amplios y lo esencial sin distracciones"
    ),
    VISUAL_TILE_HUB(
        "Visual Tile Dashboard",
        "Panel Visual de Tarjetas",
        "Iconic 2-column picture tile hub on Home for fast 1-tap access",
        "Cuadrícula visual de 2 columnas en Inicio para acceso en 1 toque"
    ),
    COMPACT_SCHOLAR(
        "Scholar Reading View",
        "Vista de Estudio Compacta",
        "Cleaner typography & denser reading layout for deep study",
        "Tipografía compacta ideal para estudio bíblico e histórico"
    );

    companion object {
        fun fromName(name: String?): AppGuiLayout =
            entries.firstOrNull { it.name == name } ?: FULL_SANCTUARY
    }
}

enum class AppFeatureModule(
    val id: String,
    val labelEn: String,
    val labelEs: String,
    val descEn: String,
    val descEs: String
) {
    CONVERSE_AI(
        "converse_ai",
        "AI Voice & Chat Companion",
        "Compañero de Voz y Chat IA",
        "Talk with Jesus, Mary & Saints about Scripture or life",
        "Conversa con Jesús, María y Santos sobre la Escritura"
    ),
    KIDS_GARDEN(
        "kids_garden",
        "Kids Garden & Stories",
        "Jardín Infantil e Historias",
        "Animated stories, angel friends & family garden tab",
        "Historias animadas, ángeles y pestaña del Jardín Infantil"
    ),
    HOMESCHOOL(
        "homeschool",
        "K–6 Faith Homeschool",
        "Escuela en Casa K–6",
        "Complete Kindergarten–6th grade Christian & Catholic curriculum",
        "Currículo completo K–6 con estética cristiana y católica"
    ),
    ARCADE_GAMES(
        "arcade_games",
        "Faith Arcade & Quizzes",
        "Juegos de Fe y Quizzes",
        "HD-2D quests, Bible trivia & virtue mini-games",
        "Juegos HD-2D, trivias bíblicas y mini-juegos de virtudes"
    ),
    ART_MUSEUM(
        "art_museum",
        "Grand Sacred Art Museum",
        "Gran Museo de Arte Sagrado",
        "Paintings, relics, statues & stained glass gallery",
        "Pinturas, reliquias, estatuas y vitrales sagrados"
    ),
    MANUSCRIPTS(
        "manuscripts",
        "Historical Manuscripts & Scrolls",
        "Manuscritos e Historias Antiguas",
        "Page-turning illuminated codices & ancient Bibles",
        "Códices iluminados y Biblias antiguas página por página"
    ),
    WORLD_BIBLES(
        "world_bibles",
        "100+ World Bibles & History",
        "100+ Biblias del Mundo e Historia",
        "English, Spanish, Greek, Aramaic, Latin, Ethiopian & LDS editions",
        "Ediciones en inglés, español, griego, arameo, latín, etíope y SUD"
    ),
    SAINTS_COMPENDIUM(
        "saints_compendium",
        "Saints & Martyrs Compendium",
        "Compendio de Santos y Mártires",
        "420+ canonized, beatified & martyr full biographies",
        "Más de 420 biografías completas de santos, beatos y mártires"
    ),
    SACRED_MUSIC(
        "sacred_music",
        "Sacred Music & Hymns Player",
        "Música Sagrada e Himnos",
        "24 offline instrumental tracks & 36+ hymns with lyrics",
        "24 pistas instrumentales y más de 36 himnos sin internet"
    ),
    JOURNAL(
        "journal",
        "Gratitude & Reflection Journal",
        "Diario de Gratitud y Reflexión",
        "Private personal prayer & blessing entries tab",
        "Pestaña personal de diario de oración y bendiciones"
    ),
    APPARITIONS(
        "apparitions",
        "Marian Apparitions & Miracles",
        "Apariciones Marianas y Milagros",
        "Guadalupe, Lourdes, Fátima & historic visions",
        "Guadalupe, Lourdes, Fátima y visiones históricas"
    ),
    PRAYERS_ROSARY(
        "prayers_rosary",
        "Rosary, Novenas & Prayers",
        "Rosario, Novenas y Oraciones",
        "Interactive Rosary beads, novenas & emotional psalms",
        "Rosario interactivo, novenas y salmos emocionales"
    ),
    OFFLINE_LIBRARY(
        "offline_library",
        "Classic Saints Literature Library",
        "Biblioteca de Literatura Clásica",
        "Offline writings of Augustine, Aquinas, Teresa & Francis",
        "Obras sin internet de Agustín, Tomás, Teresa y Francisco"
    ),
    SACRAMENTS_CHURCHES(
        "sacraments_churches",
        "Sacraments & Church Finder",
        "Sacramentos y Buscador de Iglesias",
        "Confession, First Communion prep & nearby churches",
        "Preparación sacramental y directorio de iglesias"
    );

    companion object {
        fun fromId(id: String): AppFeatureModule? = entries.firstOrNull { it.id == id }
    }
}

enum class FeatureCustomizationPreset(
    val labelEn: String,
    val labelEs: String,
    val descEn: String,
    val descEs: String,
    val recommendedLayout: AppGuiLayout,
    val disabledFeatureIds: Set<String>
) {
    FULL_FEATURED(
        "Full Sanctuary (All Features)",
        "Santuario Completo (Todo)",
        "Keep every museum, Bible, story, game, music & homeschool feature active",
        "Mantiene activos todos los museos, Biblias, historias, juegos y escuela",
        AppGuiLayout.FULL_SANCTUARY,
        emptySet()
    ),
    SIMPLE_PRAYER_BIBLE(
        "Simple Prayer & Bible",
        "Oración y Biblia Sencilla",
        "Clean & peaceful: Daily Readings, Prayers, Music & Journal only",
        "Limpio y sereno: Lecturas Diarias, Oraciones, Música y Diario",
        AppGuiLayout.SIMPLE_CALM,
        setOf(
            AppFeatureModule.KIDS_GARDEN.id,
            AppFeatureModule.HOMESCHOOL.id,
            AppFeatureModule.ARCADE_GAMES.id,
            AppFeatureModule.ART_MUSEUM.id,
            AppFeatureModule.MANUSCRIPTS.id,
            AppFeatureModule.APPARITIONS.id,
            AppFeatureModule.SACRAMENTS_CHURCHES.id
        )
    ),
    FAMILY_AND_KIDS(
        "Family, Kids & Homeschool",
        "Familia, Niños y Escuela",
        "Highlights Kids Stories, K–6 Homeschool, Games, Music & Daily Bible",
        "Destaca Historias Infantiles, Escuela K–6, Juegos, Música y Biblia",
        AppGuiLayout.VISUAL_TILE_HUB,
        setOf(
            AppFeatureModule.MANUSCRIPTS.id,
            AppFeatureModule.OFFLINE_LIBRARY.id,
            AppFeatureModule.SACRAMENTS_CHURCHES.id
        )
    ),
    SCHOLAR_AND_HISTORY(
        "Scholar, Bibles & Museum",
        "Estudio, Biblias y Museo",
        "Focused on 100+ Bibles, Manuscripts, Art Museum, Saints & Classic Literature",
        "Enfocado en 100+ Biblias, Manuscritos, Museo, Santos y Literatura",
        AppGuiLayout.COMPACT_SCHOLAR,
        setOf(
            AppFeatureModule.KIDS_GARDEN.id,
            AppFeatureModule.HOMESCHOOL.id,
            AppFeatureModule.ARCADE_GAMES.id
        )
    )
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
    val autoUpdateEnabled: Boolean = true,
    val lastSeenAppVersionCode: Int = 0,
    val dailyBibleDayIndex: Int = 0,
    val dailyBibleSegmentIndex: Int = 0,
    val dailyBibleReaderCharacter: String = "JESUS",
    val completedBibleDays: Set<Int> = emptySet(),
    val selectedWorldBibleId: String = "en_web",
    val selectedHomeschoolGrade: Int = 0,
    val completedHomeschoolLessons: Set<String> = emptySet(),
    val subtitlesEnabled: Boolean = true,
    val signLanguageEnabled: Boolean = false,
    val signLanguageAvatarId: String = "default_signer",
    val continuousListeningEnabled: Boolean = false,
    val dailyReminderEnabled: Boolean = false,
    val dailyReminderHour: Int = 8,
    val dailyReminderMinute: Int = 0,
    val themeStyle: AppThemeStyle = AppThemeStyle.SANCTUARY_PARCHMENT,
    val guiLayout: AppGuiLayout = AppGuiLayout.FULL_SANCTUARY,
    val disabledFeatures: Set<String> = emptySet(),
    val showSectionLiaisons: Boolean = true,
    val disabledLiaisons: Set<String> = emptySet()
) {
    val activeTranslation: BibleTranslation
        get() = if (language == AppLanguage.SPANISH) spanishTranslation else englishTranslation

    val shouldShowInitialTutorial: Boolean
        get() = !onboardingCompleted || tutorialVersionSeen < CURRENT_TUTORIAL_VERSION

    fun shouldShowWhatsNew(currentVersionCode: Int): Boolean =
        onboardingCompleted && !shouldShowInitialTutorial && lastSeenAppVersionCode < currentVersionCode

    fun isFeatureEnabled(module: AppFeatureModule): Boolean =
        module.id !in disabledFeatures

    fun isLiaisonEnabled(liaisonId: String): Boolean =
        showSectionLiaisons && liaisonId !in disabledLiaisons

    fun voiceOverrideFor(characterKey: String, lang: AppLanguage = language): String? =
        customVoiceOverrides["${characterKey}_${lang.code}"]?.takeIf { it.isNotBlank() }

    companion object {
        const val CURRENT_TUTORIAL_VERSION = 3
    }
}
