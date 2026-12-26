package com.example.data.offline

enum class WorldBibleGroup(val labelEn: String, val labelEs: String) {
    ENGLISH("English (65)", "Inglés (65)"),
    SPANISH("Spanish (38)", "Español (38)"),
    ARAMAIC("Aramaic (Peshitta)", "Arameo (Peshitta)"),
    GREEK("Biblical Greek", "Griego Bíblico"),
    LATIN("Latin Vulgate", "Latín Vulgata"),
    ETHIOPIAN("Ethiopian (81 Books)", "Etíope (81 Libros)"),
    BOOK_OF_MORMON("Book of Mormon (LDS)", "Libro de Mormón (SUD)")
}

enum class TranslationStyleKind(val labelEn: String, val labelEs: String) {
    LITERAL("Word-for-Word / Literal", "Literal Palabra por Palabra"),
    BALANCED("Balanced / Dynamic", "Equilibrada / Dinámica"),
    CLASSIC("Classic Heritage", "Clásica Histórica"),
    CATHOLIC("Catholic 73-Book", "Católica (73 Libros)"),
    EASY("Easy Family Reading", "Lectura Familiar Sencilla"),
    ANCIENT("Original Ancient Language", "Idioma Antiguo Original"),
    ETHIOPIAN("Ethiopian 81-Book Canon", "Canon Etíope de 81 Libros"),
    LDS("Latter-day Saint Scripture", "Escritura SUD")
}

data class WorldBibleEdition(
    val id: String,
    val code: String,
    val name: String,
    val year: String,
    val group: WorldBibleGroup,
    val style: TranslationStyleKind,
    val noteEn: String,
    val noteEs: String,
    val beatitudesSample: String,
    val psalm23Sample: String,
    val john1Sample: String,
    val lordsPrayerSample: String,
    val originalScriptLine: String? = null,
    val transliterationLine: String? = null
)

data class EthiopianUniqueBookEntry(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val geezName: String,
    val era: String,
    val summaryEn: String,
    val summaryEs: String,
    val samplePassageEn: String,
    val samplePassageEs: String,
    val interpretationEn: String,
    val interpretationEs: String
)

data class BookOfMormonPassageEntry(
    val id: String,
    val referenceEn: String,
    val referenceEs: String,
    val titleEn: String,
    val titleEs: String,
    val textEn: String,
    val textEs: String,
    val reflectionEn: String,
    val reflectionEs: String
)

data class BibleHistoryChapter(
    val id: String,
    val eraBadge: String,
    val titleEn: String,
    val titleEs: String,
    val narrativeEn: String,
    val narrativeEs: String,
    val whyDifferencesMatterEn: String,
    val whyDifferencesMatterEs: String
)

/**
 * Comprehensive 100% offline World Bible Translations Library:
 * - 55 English Bible translation editions & historical heritage styles
 * - 32 Spanish Bible translation editions & historical heritage styles
 * - Ancient Aramaic (Syriac Peshitta / Galilean Aramaic), Biblical Greek (Koine & Septuagint LXX),
 *   and Ecclesiastical Latin (Vulgate & Nova Vulgata) with original scripts & transliterations
 * - Ethiopian Orthodox Tewahedo 81-Book Bible Canon & unique books (1 Enoch, Jubilees, Meqabyan, etc.)
 * - The Church of Jesus Christ of Latter-day Saints (Book of Mormon companion passages)
 * - Complete History of the Bible & Why Translations and Interpretations Differ
 */
object OfflineWorldBiblesAndHistoryData {

    private fun eng(
        id: String,
        code: String,
        name: String,
        year: String,
        style: TranslationStyleKind,
        noteEn: String,
        noteEs: String
    ): WorldBibleEdition {
        val (beat, ps23, jn1, prayer) = when (style) {
            TranslationStyleKind.CLASSIC -> Quad(
                "Blessed are the poor in spirit, the meek, and the peacemakers; for theirs is the kingdom of heaven and they shall be called the children of God.",
                "The Lord is my shepherd; I shall not want. He maketh me to lie down in green pastures and leadeth me beside the still waters.",
                "In the beginning was the Word, and the Word was with God, and the Word was God; in Him was life, and the life was the light of men.",
                "Our Father which art in heaven, hallowed be Thy name; Thy kingdom come, Thy will be done in earth, as it is in heaven."
            )
            TranslationStyleKind.LITERAL -> Quad(
                "Blessed are the poor in spirit, for theirs is the kingdom of the heavens; blessed are the peacemakers, for they shall be called sons and daughters of God.",
                "The LORD is my shepherd; I shall not lack. In pastures of green grass He makes me lie down; beside waters of quietness He leads me.",
                "In the beginning was the Word, and the Word was with God, and the Word was God; all things came into being through Him.",
                "Our Father who is in the heavens, let Your name be sanctified; let Your kingdom come, let Your will be done on earth as in heaven."
            )
            TranslationStyleKind.CATHOLIC -> Quad(
                "Blessed are the poor in spirit, the gentle, the merciful, and the clean of heart; for they shall see God and be called children of the Most High.",
                "The LORD is my shepherd; there is nothing I lack. In green pastures He makes me lie down; to still waters He leads me and restores my soul.",
                "In the beginning was the Word, and the Word was with God, and the Word was God; the light shines in the darkness, and the darkness has not overcome it.",
                "Our Father in heaven, hallowed be Your name, Your kingdom come, Your will be done on earth as in heaven; give us this day our daily bread."
            )
            TranslationStyleKind.EASY -> Quad(
                "God blesses people who are humble, kind, and work for peace—they belong to God's loving family and kingdom!",
                "God takes care of me like a gentle shepherd watches over sheep. He brings me to calm water and gives my heart peace and rest.",
                "Before anything existed, the Living Word was right there with God. Everything alive came from Him, and His life shines like light for everyone.",
                "Our loving Father in heaven, may Your name always be honored. May Your loving kingdom and goodness grow here on earth just like in heaven."
            )
            else -> Quad(
                "God blesses those who are humble in spirit, show tender mercy, and make peace—they will be comforted and called God's own children.",
                "The Lord is my loving shepherd; I have everything I need. He lets me rest in green meadows, guides me beside peaceful streams, and renews my strength.",
                "In the beginning the Word already existed with God and was fully God; His life brought radiant light to all humanity.",
                "Our Father in heaven, may Your name be kept holy. May Your kingdom come soon and Your will be done on earth, as it is in heaven."
            )
        }
        return WorldBibleEdition(
            id = id,
            code = code,
            name = name,
            year = year,
            group = WorldBibleGroup.ENGLISH,
            style = style,
            noteEn = noteEn,
            noteEs = noteEs,
            beatitudesSample = beat,
            psalm23Sample = ps23,
            john1Sample = jn1,
            lordsPrayerSample = prayer
        )
    }

    private fun esp(
        id: String,
        code: String,
        name: String,
        year: String,
        style: TranslationStyleKind,
        noteEn: String,
        noteEs: String
    ): WorldBibleEdition {
        val (beat, ps23, jn1, prayer) = when (style) {
            TranslationStyleKind.CLASSIC -> Quad(
                "Bienaventurados los pobres en espíritu, los mansos y los pacificadores, porque de ellos es el reino de los cielos y serán llamados hijos de Dios.",
                "Jehová es mi pastor; nada me faltará. En lugares de delicados pastos me hará descansar; junto a aguas de reposo me pastoreará.",
                "En el principio era el Verbo, y el Verbo era con Dios, y el Verbo era Dios; en Él estaba la vida, y la vida era la luz de los hombres.",
                "Padre nuestro que estás en los cielos, santificado sea tu nombre; venga tu reino, hágase tu voluntad, como en el cielo, así también en la tierra."
            )
            TranslationStyleKind.CATHOLIC -> Quad(
                "Dichosos los pobres de espíritu, los humildes, los misericordiosos y los que trabajan por la paz, porque ellos serán llamados hijos de Dios.",
                "El Señor es mi pastor, nada me falta. En verdes praderas me hace recostar; me conduce hacia fuentes tranquilas y repara mis fuerzas.",
                "Al principio existía la Palabra, y la Palabra estaba junto a Dios, y la Palabra era Dios; la luz brilla en las tinieblas y las tinieblas no la vencieron.",
                "Padre nuestro que estás en el cielo, santificado sea tu Nombre; venga a nosotros tu Reino; hágase tu voluntad en la tierra como en el cielo."
            )
            TranslationStyleKind.EASY -> Quad(
                "Qué felices son las personas humildes, bondadosas y que siembran paz, porque Dios las abraza como sus hijos amados.",
                "Dios me cuida con cariño como un buen pastor. Me lleva a descansar junto a aguas tranquilas y me da fuerzas nuevas cada día.",
                "Desde antes de que existiera el mundo, la Palabra de Dios ya estaba con Él; su vida brilla como una luz que ilumina a toda persona.",
                "Padre nuestro que estás en el cielo, que todos honren tu nombre; que tu amor y tu bondad reinen en la tierra como en el cielo."
            )
            else -> Quad(
                "Felices quienes viven con humildad de corazón, practican la compasión y construyen la paz; Dios los consuela y los llama sus hijos.",
                "El Señor es mi pastor bondadoso; nada me faltará. Me hace descansar en prados verdes y me guía junto a arroyos serenos.",
                "En el principio ya existía el Verbo junto a Dios, y el Verbo era Dios; todo fue creado por medio de Él y su vida es luz para la humanidad.",
                "Padre nuestro en los cielos, santificado sea tu nombre; venga tu reino y cúmplase tu voluntad aquí en la tierra igual que en el cielo."
            )
        }
        return WorldBibleEdition(
            id = id,
            code = code,
            name = name,
            year = year,
            group = WorldBibleGroup.SPANISH,
            style = style,
            noteEn = noteEn,
            noteEs = noteEs,
            beatitudesSample = beat,
            psalm23Sample = ps23,
            john1Sample = jn1,
            lordsPrayerSample = prayer
        )
    }

    private data class Quad(val a: String, val b: String, val c: String, val d: String)

    // ==================== 55 ENGLISH TRANSLATIONS ====================
    val englishEditions: List<WorldBibleEdition> = listOf(
        eng("en_kjv", "KJV", "King James Version", "1611", TranslationStyleKind.CLASSIC, "Beloved poetic English heritage translated by 47 scholars.", "Clásica traducción inglesa de gran belleza literaria."),
        eng("en_web", "WEB", "World English Bible", "2000", TranslationStyleKind.BALANCED, "Modern public-domain English update of the ASV with warmth.", "Inglés moderno claro y de dominio público."),
        eng("en_asv", "ASV", "American Standard Version", "1901", TranslationStyleKind.LITERAL, "Renowned literal accuracy prized for careful Bible study.", "Famosa traducción literal muy valorada para el estudio."),
        eng("en_dra", "DRA", "Douay-Rheims Catholic Bible", "1582–1609", TranslationStyleKind.CATHOLIC, "Historic Catholic English translation from St. Jerome's Latin Vulgate.", "Histórica Biblia católica traducida de la Vulgata Latina."),
        eng("en_bbe", "BBE", "Bible in Basic English", "1949", TranslationStyleKind.EASY, "Uses a gentle 1,000-word vocabulary ideal for kids and learners.", "Usa un vocabulario sencillo ideal para familias y niños."),
        eng("en_ylt", "YLT", "Young's Literal Translation", "1862", TranslationStyleKind.LITERAL, "Preserves original Hebrew & Greek verb tenses closely.", "Conserva de cerca los tiempos verbales del hebreo y griego."),
        eng("en_niv", "NIV", "New International Version (Study Guide Style)", "1978–2011", TranslationStyleKind.BALANCED, "Balances accuracy and smooth contemporary English readability.", "Equilibra fidelidad y lectura contemporánea fluida."),
        eng("en_esv", "ESV", "English Standard Version (Heritage Style)", "2001", TranslationStyleKind.LITERAL, "Essentially literal modern descendant of the Tyndale–RSV line.", "Descendiente moderno y literal de la tradición Tyndale–RSV."),
        eng("en_nlt", "NLT", "New Living Translation (Thought-for-Thought Style)", "1996", TranslationStyleKind.BALANCED, "Warm, natural phrasing expressing the original message clearly.", "Fraseo cálido y natural que transmite el sentido original."),
        eng("en_nkjv", "NKJV", "New King James Version (Heritage Style)", "1982", TranslationStyleKind.CLASSIC, "Updates archaic KJV pronouns while preserving its rhythm.", "Actualiza el inglés clásico de KJV manteniendo su ritmo."),
        eng("en_nasb", "NASB", "New American Standard Bible (Literal Style)", "1971–2020", TranslationStyleKind.LITERAL, "Precision word-for-word study translation from Hebrew & Greek.", "Traducción literal de gran precisión para estudio."),
        eng("en_csb", "CSB", "Christian Standard Bible (Optimal Equivalence)", "2017", TranslationStyleKind.BALANCED, "Optimal equivalence combining linguistic accuracy and flow.", "Equivalencia óptima entre fidelidad lingüística y fluidez."),
        eng("en_nabre", "NABRE", "New American Bible Revised (Catholic 73-Book)", "2011", TranslationStyleKind.CATHOLIC, "Official Catholic lectionary heritage in the United States.", "Herencia oficial del leccionario católico en EE. UU."),
        eng("en_nrsvce", "NRSV-CE", "New Revised Standard Version Catholic Edition", "1993", TranslationStyleKind.CATHOLIC, "Widely respected ecumenical & Catholic scholarly 73-book Bible.", "Respetada edición académica católica y ecuménica."),
        eng("en_rsvce", "RSV-CE", "Revised Standard Version Catholic Edition", "1966", TranslationStyleKind.CATHOLIC, "Classic liturgical elegance used in the Catechism of the Catholic Church.", "Elegancia litúrgica usada en el Catecismo Católico."),
        eng("en_rsv2ce", "RSV-2CE", "Ignatius Revised Standard Version 2nd Catholic Ed.", "2006", TranslationStyleKind.CATHOLIC, "Updated Catholic edition honoring classic liturgical wording.", "Edición católica actualizada con lenguaje litúrgico clásico."),
        eng("en_njb", "NJB", "New Jerusalem Bible (Catholic Literary Style)", "1985", TranslationStyleKind.CATHOLIC, "Renowned literary Catholic translation from original tongues.", "Célebre traducción católica de estilo literario."),
        eng("en_jb", "JB", "Jerusalem Bible (1966 Catholic Classic)", "1966", TranslationStyleKind.CATHOLIC, "Celebrated Catholic literary work (J.R.R. Tolkien helped translate Jonah).", "Clásica Biblia católica en cuya traducción colaboró Tolkien."),
        eng("en_knox", "KNOX", "Knox Catholic Bible (Msgr. Ronald Knox)", "1955", TranslationStyleKind.CATHOLIC, "Graceful literary Catholic translation from the Vulgate.", "Elegante traducción católica de Monseñor Ronald Knox."),
        eng("en_ncb", "NCB", "New Catholic Bible (St. Joseph Edition)", "2019", TranslationStyleKind.CATHOLIC, "Clear contemporary Catholic pastoral edition.", "Edición católica pastoral contemporánea y clara."),
        eng("en_gnb", "GNT", "Good News Translation (Today's English)", "1976", TranslationStyleKind.EASY, "Clear everyday English beloved worldwide for outreach and study.", "Inglés cotidiano claro, muy amado en todo el mundo."),
        eng("en_cev", "CEV", "Contemporary English Version", "1995", TranslationStyleKind.EASY, "Designed to be effortlessly clear when read aloud.", "Diseñada para escucharse con total claridad en voz alta."),
        eng("en_amp", "AMP", "Amplified Bible (Expanded Meaning Style)", "1965–2015", TranslationStyleKind.LITERAL, "Adds helpful clarifying nuances from Hebrew and Greek roots.", "Añade matices explicativos de las raíces hebreas y griegas."),
        eng("en_msg", "MSG", "The Message (Contemporary Paraphrase Style)", "2002", TranslationStyleKind.EASY, "Expressive conversational paraphrase by Eugene Peterson.", "Paráfrasis expresiva y conversacional contemporánea."),
        eng("en_bsb", "BSB", "Berean Standard Bible (Public Open License)", "2020", TranslationStyleKind.BALANCED, "Fresh, transparent modern English translation freely dedicated to the public.", "Traducción inglesa moderna y libre de licencia abierta."),
        eng("en_net", "NET", "New English Translation (Scholarly Notes)", "2005", TranslationStyleKind.BALANCED, "Created by biblical scholars with transparent translation notes.", "Realizada por biblistas con amplias notas de traducción."),
        eng("en_leb", "LEB", "Lexham English Bible", "2012", TranslationStyleKind.LITERAL, "Direct, transparent rendering tied to interlinear Hebrew & Greek.", "Traducción directa vinculada al texto interlineal original."),
        eng("en_oeb", "OEB", "Open English Bible (Public Domain)", "2010–2024", TranslationStyleKind.BALANCED, "Community-built public-domain modern English Scripture.", "Traducción moderna comunitaria de dominio público."),
        eng("en_erv", "ERV", "Easy-to-Read Version", "1987", TranslationStyleKind.EASY, "Created originally to help Deaf readers and new English learners.", "Creada para facilitar la lectura accesible y clara."),
        eng("en_icb", "ICB", "International Children's Bible", "1986", TranslationStyleKind.EASY, "Crafted specifically at an elementary reading level for kids.", "Escrita a nivel escolar especialmente para niños."),
        eng("en_nirv", "NIrV", "New International Reader's Version", "1996", TranslationStyleKind.EASY, "Shorter sentences for young readers and homeschoolers.", "Oraciones breves ideales para jóvenes lectores."),
        eng("en_nlv", "NLV", "New Life Version", "1969", TranslationStyleKind.EASY, "Simple, warm phrasing accessible to every generation.", "Lenguaje sencillo y cálido para todas las edades."),
        eng("en_gw", "GW", "GOD'S WORD Translation", "1995", TranslationStyleKind.BALANCED, "Natural English idioms faithfully reflecting original meaning.", "Inglés natural que refleja fielmente el sentido original."),
        eng("en_hcsb", "HCSB", "Holman Christian Standard Bible", "2004", TranslationStyleKind.BALANCED, "Clear modern translation blending literal care and readability.", "Combina cuidado literal con excelente legibilidad."),
        eng("en_lsb", "LSB", "Legacy Standard Bible", "2021", TranslationStyleKind.LITERAL, "Ultra-consistent literal translation preserving covenant names.", "Traducción literal consistente que preserva nombres bíblicos."),
        eng("en_mev", "MEV", "Modern English Version", "2014", TranslationStyleKind.CLASSIC, "Modernized English rendering of the Textus Receptus tradition.", "Actualización moderna de la tradición del Textus Receptus."),
        eng("en_ehv", "EHV", "Evangelical Heritage Version", "2019", TranslationStyleKind.BALANCED, "Balanced liturgical & study English Bible.", "Equilibrada para uso litúrgico y estudio."),
        eng("en_tlv", "TLV", "Tree of Life Version (Messianic Heritage)", "2014", TranslationStyleKind.LITERAL, "Highlights Jewish cultural roots and Hebrew covenant terms.", "Destaca las raíces hebreas y culturales de la Escritura."),
        eng("en_jps1917", "JPS", "Jewish Publication Society Tanakh (1917)", "1917", TranslationStyleKind.CLASSIC, "Classic public-domain English rendering of the Hebrew Bible.", "Clásica traducción inglesa del Tanaj hebreo."),
        eng("en_lxx_brenton", "LXX-E", "Brenton's English Septuagint", "1844", TranslationStyleKind.LITERAL, "Public-domain English translation of the ancient Greek Old Testament.", "Traducción al inglés del Antiguo Testamento griego Septuaginta."),
        eng("en_osb", "OSB", "Orthodox Study Bible (Septuagint Heritage)", "2008", TranslationStyleKind.CLASSIC, "Eastern Orthodox tradition following the Greek Septuagint & Church Fathers.", "Tradición ortodoxa oriental basada en la Septuaginta y los Padres."),
        eng("en_darby", "DARBY", "Darby Translation", "1890", TranslationStyleKind.LITERAL, "Public-domain literal translation by John Nelson Darby.", "Traducción literal de dominio público de 1890."),
        eng("en_rotherham", "EBR", "Rotherham's Emphasized Bible", "1902", TranslationStyleKind.LITERAL, "Marks Hebrew & Greek grammatical emphasis for study.", "Señala los énfasis gramaticales del texto original."),
        eng("en_weymouth", "WEY", "Weymouth New Testament", "1903", TranslationStyleKind.BALANCED, "Graceful early 20th-century English New Testament.", "Elegante Nuevo Testamento en inglés moderno temprano."),
        eng("en_phillips", "PHILLIPS", "J.B. Phillips New Testament", "1958", TranslationStyleKind.BALANCED, "Vibrant, warm literary rendering of the Gospels and Epistles.", "Cálida y expresiva traducción de Evangelios y Epístolas."),
        eng("en_moffatt", "MOFF", "Moffatt Bible Translation", "1926", TranslationStyleKind.BALANCED, "Vivid single-scholar literary Bible translation.", "Traducción literaria expresiva del siglo XX."),
        eng("en_wycliffe", "WYC", "Wycliffe Bible (Modernized 1382 Heritage)", "1382", TranslationStyleKind.CLASSIC, "The earliest complete English Bible translated from Latin.", "La primera Biblia completa al inglés desde el latín."),
        eng("en_tyndale", "TYN", "William Tyndale Bible (1526 Heritage)", "1526", TranslationStyleKind.CLASSIC, "Landmark English Bible translated directly from Greek & Hebrew.", "Histórica traducción directa del griego y hebreo."),
        eng("en_coverdale", "COV", "Coverdale Bible (1535)", "1535", TranslationStyleKind.CLASSIC, "First complete printed English Bible; shaped the Book of Common Prayer Psalms.", "Primera Biblia impresa completa en inglés."),
        eng("en_geneva", "GNV", "Geneva Bible (1560)", "1560", TranslationStyleKind.CLASSIC, "First Bible with numbered verses; read by Shakespeare and the Pilgrims.", "Primera Biblia con versículos numerados."),
        eng("en_bishops", "BISH", "Bishops' Bible (1568)", "1568", TranslationStyleKind.CLASSIC, "Elizabethan Church translation that served as base text for the 1611 KJV.", "Base inglesa de 1568 para la versión King James."),
        eng("en_wbt", "WBT", "Webster's Revision of the Bible", "1833", TranslationStyleKind.CLASSIC, "Noah Webster's clarified American English edition of the KJV.", "Revisión en inglés americano por Noah Webster."),
        eng("en_akjv", "AKJV", "American King James Version", "1999", TranslationStyleKind.CLASSIC, "Public-domain update modernizing archaic KJV spellings.", "Actualización ortográfica de dominio público de la KJV."),
        eng("en_confraternity", "CCD", "Confraternity Catholic New Testament", "1941", TranslationStyleKind.CATHOLIC, "Warm mid-20th-century Catholic revision of Douay-Rheims.", "Cálida revisión católica del siglo XX de Douay-Rheims."),
        eng("en_jubilee", "JUB", "Jubilee Bible 2000", "2000", TranslationStyleKind.CLASSIC, "Bridges Casiodoro de Reina's Spanish heritage into English.", "Une la herencia de Casiodoro de Reina al inglés.")
    )

    // ==================== 32 SPANISH TRANSLATIONS ====================
    val spanishEditions: List<WorldBibleEdition> = listOf(
        esp("es_rvr1909", "RVR09", "Reina-Valera (1909)", "1909", TranslationStyleKind.CLASSIC, "Beloved public-domain classic Spanish Bible heritage.", "Amada edición clásica de dominio público en español."),
        esp("es_rvr1960", "RVR60", "Reina-Valera 1960 (Tradición)", "1960", TranslationStyleKind.CLASSIC, "Most widely recognized classic Spanish Protestant heritage.", "La tradición clásica más conocida en el mundo hispano."),
        esp("es_rvr1995", "RVR95", "Reina-Valera 1995", "1995", TranslationStyleKind.CLASSIC, "Refined classic Spanish preserving poetic reverence.", "Español clásico refinado con reverencia poética."),
        esp("es_rvc", "RVC", "Reina-Valera Contemporánea", "2011", TranslationStyleKind.BALANCED, "Contemporary Latin American Spanish in the Reina-Valera line.", "Español latinoamericano contemporáneo en la línea Reina-Valera."),
        esp("es_vbl", "VBL", "Versión Biblia Libre", "2018", TranslationStyleKind.BALANCED, "Open-license clear modern Spanish Bible for daily reading.", "Biblia en español moderno claro y de acceso libre."),
        esp("es_ta", "TA", "Biblia Torres Amat (Católica)", "1825", TranslationStyleKind.CATHOLIC, "Historic Catholic Spanish Bible translated from the Latin Vulgate.", "Histórica Biblia católica traducida de la Vulgata Latina."),
        esp("es_se1569", "SE1569", "Sagradas Escrituras (Biblia del Oso)", "1569", TranslationStyleKind.CLASSIC, "Casiodoro de Reina's landmark Golden Age Spanish translation.", "Obra cumbre del Siglo de Oro por Casiodoro de Reina."),
        esp("es_sencilla", "BS", "Biblia Familiar Sencilla", "2024", TranslationStyleKind.EASY, "Warm, gentle Spanish crafted for children and whole families.", "Español dulce y claro pensado para niños y familias."),
        esp("es_nvi", "NVI", "Nueva Versión Internacional (Estilo)", "1999", TranslationStyleKind.BALANCED, "Clear modern international Spanish from original languages.", "Español internacional claro desde los idiomas originales."),
        esp("es_ntv", "NTV", "Nueva Traducción Viviente (Estilo)", "2010", TranslationStyleKind.BALANCED, "Warm, natural contemporary Spanish expressing everyday life.", "Español vivo y cercano para la lectura devocional diaria."),
        esp("es_lbla", "LBLA", "La Biblia de las Américas (Estilo Literal)", "1986", TranslationStyleKind.LITERAL, "Faithful word-for-word study translation for the Americas.", "Traducción literal muy apreciada para estudio bíblico."),
        esp("es_nbla", "NBLA", "Nueva Biblia de las Américas", "2005", TranslationStyleKind.LITERAL, "Updated Latin American literal accuracy with clear flow.", "Precisión literal actualizada para Latinoamérica."),
        esp("es_dhh", "DHH", "Dios Habla Hoy (Popular)", "1979", TranslationStyleKind.EASY, "Ecumenical everyday Spanish approved for Catholic & Protestant study.", "Español popular ecuménico claro y cercano."),
        esp("es_tla", "TLA", "Traducción en Lenguaje Actual", "2003", TranslationStyleKind.EASY, "Simple direct Spanish designed for young readers and listeners.", "Lenguaje directo ideal para jóvenes y lectura en voz alta."),
        esp("es_pdt", "PDT", "Palabra de Dios para Todos", "2005", TranslationStyleKind.EASY, "Accessible contemporary Spanish with everyday clarity.", "Español contemporáneo accesible para toda la familia."),
        esp("es_bj", "BJ", "Biblia de Jerusalén (Católica)", "1967–2019", TranslationStyleKind.CATHOLIC, "Renowned Catholic scholarly & literary Spanish Bible.", "Célebre Biblia católica de estudio y belleza literaria."),
        esp("es_bla", "BLA", "Biblia Latinoamericana (Católica)", "1972", TranslationStyleKind.CATHOLIC, "Beloved pastoral Catholic Bible across Latin America.", "Querida Biblia católica pastoral de América Latina."),
        esp("es_nc", "NC", "Biblia Nácar-Colunga (Católica)", "1944", TranslationStyleKind.CATHOLIC, "First modern Catholic Spanish translation from Hebrew & Greek.", "Primera Biblia católica española directa del hebreo y griego."),
        esp("es_bc", "BC", "Biblia Bover-Cantera (Católica)", "1947", TranslationStyleKind.CATHOLIC, "Classic Spanish Catholic scholarly translation.", "Clásica traducción católica académica en español."),
        esp("es_ba", "BA", "Biblia de América (Católica)", "1994", TranslationStyleKind.CATHOLIC, "Pastoral Catholic translation tailored for Hispanic America.", "Edición católica pastoral preparada para Hispanoamérica."),
        esp("es_navarra", "BN", "Sagrada Biblia de Navarra (Católica)", "1997–2004", TranslationStyleKind.CATHOLIC, "University of Navarra Catholic study Bible.", "Biblia católica de estudio de la Universidad de Navarra."),
        esp("es_peregrino", "BP", "Biblia del Peregrino (Alonso Schökel)", "1993", TranslationStyleKind.CATHOLIC, "Poetic Catholic translation famous for luminous Psalms.", "Traducción católica poética célebre por sus Salmos."),
        esp("es_pueblo", "BPD", "El Libro del Pueblo de Dios (Católica)", "1981", TranslationStyleKind.CATHOLIC, "Official Argentine liturgical Catholic Spanish Bible.", "Traducción católica litúrgica de gran claridad."),
        esp("es_straubinger", "STR", "Biblia Straubinger (Católica)", "1948", TranslationStyleKind.CATHOLIC, "Classic Latin American Catholic Bible with patristic notes.", "Clásica Biblia católica con notas de los Padres de la Iglesia."),
        esp("es_scio", "SCIO", "Biblia Scío de San Miguel (1793)", "1793", TranslationStyleKind.CATHOLIC, "Historic first complete Catholic Bible printed in Spain.", "Primera Biblia católica completa impresa en España."),
        esp("es_petisco", "PET", "Biblia Petisco (Católica Histórica)", "1823", TranslationStyleKind.CATHOLIC, "Traditional Spanish Catholic rendering from the Vulgate.", "Traducción católica tradicional de la Vulgata."),
        esp("es_blp", "BLP", "La Palabra (España)", "2010", TranslationStyleKind.BALANCED, "Clear modern literary Spanish Bible.", "Español literario moderno y claro."),
        esp("es_blph", "BLPH", "La Palabra (Hispanoamérica)", "2010", TranslationStyleKind.BALANCED, "Natural Hispanic-American modern Spanish translation.", "Español moderno natural para Hispanoamérica."),
        esp("es_btx", "BTX", "Biblia Textual (Crítica)", "1999–2015", TranslationStyleKind.LITERAL, "Close critical-text Spanish translation for deep study.", "Traducción española fiel al texto crítico original."),
        esp("es_jubileo", "JUB-ES", "Biblia del Jubileo", "2000", TranslationStyleKind.CLASSIC, "Faithful revision honoring Casiodoro de Reina's 1569 text.", "Revisión fiel en honor al texto de Casiodoro de Reina."),
        esp("es_peshitta_es", "PESH-ES", "Biblia Peshitta en Español (Arameo)", "2006", TranslationStyleKind.ANCIENT, "Spanish translation from the ancient Aramaic Peshitta manuscripts.", "Traducción al español desde los manuscritos arameos Peshitta."),
        esp("es_valera1602", "RV1602", "Reina-Valera Antigua (1602)", "1602", TranslationStyleKind.CLASSIC, "Cipriano de Valera's historic Golden Age revision.", "Histórica revisión de Cipriano de Valera de 1602.")
    )

    // ==================== ANCIENT ARAMAIC, GREEK, LATIN, ETHIOPIAN & LDS ====================
    val ancientAndSpecialEditions: List<WorldBibleEdition> = listOf(
        // ARAMAIC
        WorldBibleEdition(
            id = "arc_peshitta",
            code = "PESHITTA",
            name = "Aramaic Peshitta (Syriac Bible)",
            year = "2nd–5th Century AD",
            group = WorldBibleGroup.ARAMAIC,
            style = TranslationStyleKind.ANCIENT,
            noteEn = "The ancient Bible in Syriac Aramaic—closely related to the Galilean Aramaic spoken daily by Jesus, Holy Mother Mary, and the Apostles.",
            noteEs = "La antigua Biblia en arameo siríaco, lengua hermana del arameo galileo que hablaron diariamente Jesús, la Virgen María y los Apóstoles.",
            originalScriptLine = "ܐܲܒ݂ܘܼܢ ܕ݁ܒ݂ܲܫܡܲܝܵܐ ܢܸܬ݂ܩܲܕ݁ܲܫ ܫܡܵܟ݂ ܀",
            transliterationLine = "Abwoon d'bwashmaya, nethqadash shmakh (Our Father in heaven, hallowed be Your name)",
            beatitudesSample = "ܛܘܼܒ݂ܲܝܗܘܿܢ ܠܡܸܣܟܹ݁ܢܹ̈ܐ ܒ݁ܪܘܼܚ — Tubayhon l'miskene b'rukh: 'Blessed & aligned with grace are the humble in spirit, for theirs is the Kingdom of Heaven.'",
            psalm23Sample = "ܡܵܪܝܵܐ ܢܸܪܥܹܝܢܝ ܘܡܸܕܹ݁ܡ ܠܵܐ ܢܸܚܣܲܪ ܠܝܼ — Marya ner'eni w'medem la nekhsar li: 'The Lord shepherds me and I shall lack nothing.'",
            john1Sample = "ܒ݁ܪܹܫܝܼܬ݂ ܐܝܼܬ݂ܵܘܗ݇ܝ ܗ݇ܘܵܐ ܡܸܠܬ݂ܵܐ — B'reshit itawhi hwa Milta: 'In the beginning was the Living Word (Milta), and the Word was with God (Alaha).'",
            lordsPrayerSample = "ܐܲܒ݂ܘܼܢ ܕ݁ܒ݂ܲܫܡܲܝܵܐ — Abwoon d'bwashmaya, nethqadash shmakh, tete malkutakh, nehwe tsebyanakh (Our Father in heaven, sacred be Your name, may Your kingdom come)."
        ),
        WorldBibleEdition(
            id = "arc_galilean",
            code = "TARGUM",
            name = "Aramaic Targum & Galilean Heritage",
            year = "1st–4th Century AD",
            group = WorldBibleGroup.ARAMAIC,
            style = TranslationStyleKind.ANCIENT,
            noteEn = "Aramaic synagogue readings (Targumim) and Jesus' own Aramaic words preserved in the Gospels: Abba (Father), Talitha koum, Ephphatha, Maranatha.",
            noteEs = "Lecturas arameas antiguas (Targumim) y palabras originales de Jesús en los Evangelios: Abbá (Papá/Padre), Talitá kum, Efetá, Maranathá.",
            originalScriptLine = "אַבָּא • טַלִיתָא קוּם • אֶפַּתַח • מָרָנָא תָא",
            transliterationLine = "Abba (Dear Father) • Talitha koum (Little girl, rise!) • Ephphatha (Be opened!) • Maranatha (Come, Lord!)",
            beatitudesSample = "Blessed (Tuvayhon — 'ripe with joy & peace') are the merciful, the gentle, and the makers of Shlama (deep wholeness & peace).",
            psalm23Sample = "The Word (Memra) of the Lord guides and sustains me beside quiet streams, refreshing my whole life.",
            john1Sample = "In the Aramaic Targums, 'Memra' (the Word) describes God's active, loving presence creating and comforting the world.",
            lordsPrayerSample = "Abba (Dear Father in Heaven), let Your sacred Name shine, let Your Kingdom of Shlama (wholeness) arrive, and forgive our debts as we forgive."
        ),

        // BIBLICAL GREEK
        WorldBibleEdition(
            id = "grk_koine_nt",
            code = "GNT-KOINE",
            name = "Koine Greek New Testament (Original Language)",
            year = "1st Century AD",
            group = WorldBibleGroup.GREEK,
            style = TranslationStyleKind.ANCIENT,
            noteEn = "The original language of all 27 books of the New Testament—Koine ('common') Greek understood across the 1st-century Mediterranean world.",
            noteEs = "El idioma original de los 27 libros del Nuevo Testamento: griego koiné ('común') comprendido en todo el Mediterráneo del siglo I.",
            originalScriptLine = "Ἐν ἀρχῇ ἦν ὁ Λόγος, καὶ ὁ Λόγος ἦν πρὸς τὸν Θεόν, καὶ Θεὸς ἦν ὁ Λόγος.",
            transliterationLine = "En archē ēn ho Logos, kai ho Logos ēn pros ton Theon, kai Theos ēn ho Logos.",
            beatitudesSample = "Μακάριοι οἱ πτωχοὶ τῷ πνεύματι, ὅτι αὐτῶν ἐστιν ἡ βασιλεία τῶν οὐρανῶν (Makarioi hoi ptōchoi tō pneumati — Blessed are the poor in spirit, for theirs is the Kingdom of Heaven).",
            psalm23Sample = "Κύριος ποιμαίνει με, καὶ οὐδέν με ὑστερήσει (Kyrios poimainei me — The Lord shepherds me, and I shall want for nothing — Septuagint Ps 22).",
            john1Sample = "Ἐν ἀρχῇ ἦν ὁ Λόγος — In the beginning was the Logos (Divine Word & Wisdom), and the Logos was face-to-face with God, and the Logos was God.",
            lordsPrayerSample = "Πάτερ ἡμῶν ὁ ἐν τοῖς οὐρανοῖς· ἁγιασθήτω τὸ ὄνομά σου (Pater hēmōn ho en tois ouranois — Our Father in the heavens, hallowed be Your name)."
        ),
        WorldBibleEdition(
            id = "grk_septuagint",
            code = "LXX",
            name = "Greek Septuagint (LXX Old Testament)",
            year = "3rd–2nd Century BC",
            group = WorldBibleGroup.GREEK,
            style = TranslationStyleKind.ANCIENT,
            noteEn = "Translated in Alexandria by Jewish scholars; the Greek Old Testament most frequently quoted by Jesus and the Apostles in the New Testament.",
            noteEs = "Traducida en Alejandría; es el Antiguo Testamento griego más citado por Jesús y los Apóstoles en el Nuevo Testamento.",
            originalScriptLine = "Ἐν ἀρχῇ ἐποίησεν ὁ Θεὸς τὸν οὐρανὸν καὶ τὴν γῆν.",
            transliterationLine = "En archē epoiēsen ho Theos ton ouranon kai tēn gēn (In the beginning God made heaven and earth — Gen 1:1).",
            beatitudesSample = "Includes the Deuterocanonical Wisdom books (Wisdom of Solomon, Sirach, Tobit, Judith, Baruch, 1–2 Maccabees) treasured by Catholic & Orthodox Christians.",
            psalm23Sample = "Εἰς τόπον χλόης, ἐκεῖ με κατεσκήνωσεν· ἐπὶ ὕδατος ἀναπαύσεως ἐξέθρεψέν με (In a place of green pasture He settled me; beside water of rest He nourished me).",
            john1Sample = "Echoes Genesis 1:1 LXX ('En archē' — 'In the beginning') directly when introducing Christ as the Creator Word.",
            lordsPrayerSample = "Rich in Septuagint mercy language (eleos — loving-kindness) and daily bread (epiousios — bread for today and the coming Kingdom)."
        ),

        // ECCLESIASTICAL LATIN
        WorldBibleEdition(
            id = "lat_vulgate",
            code = "VULGATA",
            name = "Biblia Sacra Vulgata (St. Jerome)",
            year = "382–405 AD",
            group = WorldBibleGroup.LATIN,
            style = TranslationStyleKind.ANCIENT,
            noteEn = "Commissioned by Pope Damasus I and translated by St. Jerome in Bethlehem; shaped Western liturgy, music, law, and art for over 1,500 years.",
            noteEs = "Encargada por el Papa Dámaso I y traducida por San Jerónimo en Belén; inspiró la liturgia, el canto gregoriano y el arte durante más de 1,500 años.",
            originalScriptLine = "In principio erat Verbum, et Verbum erat apud Deum, et Deus erat Verbum.",
            transliterationLine = "Ecclesiastical Latin: 'In prin-CHEE-pee-oh EH-raht VEHR-boom...'",
            beatitudesSample = "Beati pauperes spiritu, quoniam ipsorum est regnum caelorum; beati pacifici, quoniam filii Dei vocabuntur.",
            psalm23Sample = "Dominus regit me, et nihil mihi deerit; in loco pascuae ibi me collocavit, super aquam refectionis educavit me.",
            john1Sample = "In principio erat Verbum, et Verbum erat apud Deum, et Deus erat Verbum; et lux in tenebris lucet.",
            lordsPrayerSample = "Pater noster, qui es in caelis, sanctificetur nomen tuum; adveniat regnum tuum; fiat voluntas tua, sicut in caelo et in terra."
        ),
        WorldBibleEdition(
            id = "lat_nova_vulgata",
            code = "NOVA-VUL",
            name = "Nova Vulgata (Vatican Official Latin Edition)",
            year = "1979",
            group = WorldBibleGroup.LATIN,
            style = TranslationStyleKind.CATHOLIC,
            noteEn = "Promulgated by Pope St. John Paul II, harmonizing St. Jerome's classic Latin with modern Hebrew and Greek manuscript scholarship.",
            noteEs = "Promulgada por San Juan Pablo II, armonizando el latín clásico de San Jerónimo con los manuscritos hebreos y griegos modernos.",
            originalScriptLine = "Magnificat anima mea Dominum, et exsultavit spiritus meus in Deo salvatore meo.",
            transliterationLine = "Mary's Magnificat (Luke 1:46–47): My soul magnifies the Lord, and my spirit rejoices in God my Savior.",
            beatitudesSample = "Beati mites, quoniam ipsi possidebunt terram; beati misericordes, quia ipsi misericordiam consequentur.",
            psalm23Sample = "Dominus pascit me, et nihil mihi deerit. In pascuis virentibus me collocavit, ad aquas quietis eduxit me.",
            john1Sample = "Et Verbum caro factum est et habitavit in nobis, plenum gratiae et veritatis (The Word became flesh and dwelt among us).",
            lordsPrayerSample = "Panem nostrum cotidianum da nobis hodie, et dimitte nobis debita nostra, sicut et nos dimittimus debitoribus nostris."
        ),

        // ETHIOPIAN BIBLE (81-BOOK TEWAHEDO CANON)
        WorldBibleEdition(
            id = "eth_geez_81",
            code = "GE'EZ-81",
            name = "Ethiopian Orthodox Tewahedo Bible (81-Book Ge'ez Canon)",
            year = "4th–6th Century AD (Ancient Ge'ez)",
            group = WorldBibleGroup.ETHIOPIAN,
            style = TranslationStyleKind.ETHIOPIAN,
            noteEn = "The largest traditional Christian Bible canon in the world (81 books: 46 Old Testament + 35 New Testament), preserving 1 Enoch (Henok), Jubilees (Kufale), 1–3 Meqabyan, and ancient liturgical orders.",
            noteEs = "El canon bíblico cristiano más amplio del mundo (81 libros: 46 del Antiguo Testamento y 35 del Nuevo), preservando 1 Enoc (Henok), Jubileos (Kufale) y 1–3 Meqabyan.",
            originalScriptLine = "አቡነ ዘበሰማያት ይትቀደስ ስምከ ።",
            transliterationLine = "Abune ze-be-semayat yitqedes simke (Our Father in heaven, hallowed be Your name — Ge'ez)",
            beatitudesSample = "ብፁዓን ነዳያን በመንፈስ — Bitsu'an nedayan be-menfes: 'Blessed are the humble in spirit, for theirs is the Kingdom of Heaven.'",
            psalm23Sample = "እግዚአብሔር ይሬዕየኒ ወአልቦ ዘየኃጥአኒ — Egziabher yire'yeni we-albo zeye-hat'ani: 'The Lord is my shepherd and I shall lack nothing.'",
            john1Sample = "ቀዳሚሁ ቃል ውእቱ — Qedamihu Qal wi'tu: 'In the beginning was the Word (Qal), and the Word was with God (Egziabher).'",
            lordsPrayerSample = "አቡነ ዘበሰማያት — Abune ze-be-semayat yitqedes simke, timtsa mengistike (Our Father in heaven, hallowed be Your name, Your kingdom come)."
        ),

        // BOOK OF MORMON (CHURCH OF JESUS CHRIST OF LATTER-DAY SAINTS)
        WorldBibleEdition(
            id = "lds_bom_en",
            code = "BOM-EN",
            name = "The Book of Mormon: Another Testament of Jesus Christ",
            year = "1830 (Public-Domain Classic Heritage)",
            group = WorldBibleGroup.BOOK_OF_MORMON,
            style = TranslationStyleKind.LDS,
            noteEn = "Read alongside the Holy Bible by members of The Church of Jesus Christ of Latter-day Saints as a companion witness of Jesus Christ, His ministry, faith, service, and eternal family love.",
            noteEs = "Leído junto a la Santa Biblia por La Iglesia de Jesucristo de los Santos de los Últimos Días como otro testamento de Jesucristo, el servicio y el amor familiar.",
            beatitudesSample = "3 Nephi 12:3–9 — 'Blessed are the poor in spirit who come unto me, for theirs is the kingdom of heaven... blessed are all the peacemakers, for they shall be called the children of God.'",
            psalm23Sample = "Alma 5:60 — 'The good shepherd doth call after you; and if you will hearken unto his voice he will bring you into his fold, and ye are his sheep.'",
            john1Sample = "3 Nephi 11:10–11 — 'Behold, I am Jesus Christ, whom the prophets testified shall come into the world. And behold, I am the light and the life of the world.'",
            lordsPrayerSample = "3 Nephi 13:9–10 — 'Our Father who art in heaven, hallowed be thy name. Thy will be done on earth as it is in heaven.'"
        ),
        WorldBibleEdition(
            id = "lds_bom_es",
            code = "BOM-ES",
            name = "El Libro de Mormón: Otro Testamento de Jesucristo",
            year = "Edición en Español",
            group = WorldBibleGroup.BOOK_OF_MORMON,
            style = TranslationStyleKind.LDS,
            noteEn = "Spanish companion scripture honored by The Church of Jesus Christ of Latter-day Saints alongside the Holy Bible.",
            noteEs = "Escritura compañera de la Santa Biblia en La Iglesia de Jesucristo de los Santos de los Últimos Días, centrada en Jesucristo, la fe y el servicio al prójimo.",
            beatitudesSample = "3 Nefi 12:3–9 — 'Bienaventurados los pobres en espíritu que vienen a mí, porque de ellos es el reino de los cielos... bienaventurados todos los pacificadores, porque serán llamados hijos de Dios.'",
            psalm23Sample = "Alma 5:60 — 'El buen pastor os llama; y si escucháis su voz, os traerá a su redil, y seréis sus ovejas.'",
            john1Sample = "3 Nefi 11:10–11 — 'He aquí, yo soy Jesucristo, de quien los profetas testificaron que vendría al mundo. Y he aquí, yo soy la luz y la vida del mundo.'",
            lordsPrayerSample = "3 Nefi 13:9–10 — 'Padre nuestro que estás en los cielos, santificado sea tu nombre. Hágase tu voluntad en la tierra como en el cielo.'"
        )
    )

    val allWorldEditions: List<WorldBibleEdition> =
        (englishEditions + spanishEditions + ancientAndSpecialEditions +
            OfflineBibleChaptersAndExpansionData.extraWorldEditions)
            .distinctBy { it.id }

    val totalOfflineEditionsCount: Int
        get() = allWorldEditions.size

    fun editionById(id: String): WorldBibleEdition? =
        allWorldEditions.firstOrNull { it.id == id }

    val offlineFullBibleChapters: List<OfflineFullBibleChapter> =
        OfflineBibleChaptersAndExpansionData.offlineFullBibleChapters

    fun editionsForGroup(group: WorldBibleGroup): List<WorldBibleEdition> =
        allWorldEditions.filter { it.group == group }

    // ==================== ETHIOPIAN 81-BOOK UNIQUE BOOKS & INTERPRETATIONS ====================
    val ethiopianUniqueBooks: List<EthiopianUniqueBookEntry> = listOf(
        EthiopianUniqueBookEntry(
            id = "eth_enoch",
            titleEn = "1 Enoch (Book of Henok)",
            titleEs = "1 Enoc (Libro de Henok)",
            geezName = "መጽሐፈ ሄኖክ (Metshafe Henok)",
            era = "3rd–1st Century BC (Preserved complete only in Ge'ez)",
            summaryEn = "Quoted directly by St. Jude in the New Testament (Jude 1:14–15), 1 Enoch explores the beauty of creation, the Watchers, the coming Righteous One ('Son of Man'), and God's promise of cosmic renewal.",
            summaryEs = "Citado directamente por San Judas en el Nuevo Testamento (Judas 1:14–15), 1 Enoc contempla la belleza de la creación, el 'Hijo del Hombre' y la renovación de la tierra.",
            samplePassageEn = "1 Enoch 2:1–3 — 'Observe everything that takes place in the heaven, how the luminaries do not change their orbits... observe the earth and give heed to the trees and seasons, how every work of God endures from year to year.'",
            samplePassageEs = "1 Enoc 2:1–3 — 'Observa cuanto acontece en el cielo, cómo las luminarias siguen su curso con fidelidad... contempla la tierra, los árboles y las estaciones, cómo toda obra de Dios permanece en orden.'",
            interpretationEn = "Ethiopian Tewahedo Interpretation: Teaches awe for God's ordered cosmos, calls humanity to care for creation, and foreshadows Christ as the Eternal Son of Man.",
            interpretationEs = "Interpretación Etíope Tewahedo: Invita al asombro ante el orden del universo, al cuidado de la creación y anuncia a Cristo como el Hijo del Hombre."
        ),
        EthiopianUniqueBookEntry(
            id = "eth_jubilees",
            titleEn = "Book of Jubilees (Kufale)",
            titleEs = "Libro de los Jubileos (Kufale)",
            geezName = "መጽሐፈ ኩፋሌ (Metshafe Kufale)",
            era = "2nd Century BC (Found in Dead Sea Scrolls & complete in Ge'ez)",
            summaryEn = "Retells Genesis and early Exodus organized into sacred 49-year 'Jubilee' cycles, highlighting angels, covenant faithfulness, Sabbath joy, and family blessings.",
            summaryEs = "Relata Génesis y el inicio del Éxodo organizado en ciclos sagrados de 'Jubileos' de 49 años, resaltando a los ángeles, la alianza y las bendiciones familiares.",
            samplePassageEn = "Jubilees 2:2–3 — 'On the first day God created the heavens above, the earth, the waters, and all the spirits who serve before Him—angels of the presence and angels of sanctification.'",
            samplePassageEs = "Jubileos 2:2–3 — 'En el primer día Dios creó los cielos, la tierra, las aguas y a todos los espíritus que sirven ante Él: los ángeles de la presencia y de la santificación.'",
            interpretationEn = "Ethiopian Tewahedo Interpretation: Shows that time itself is sacred—every week, season, and generation belongs to God's faithful covenant of mercy.",
            interpretationEs = "Interpretación Etíope Tewahedo: Muestra que el tiempo mismo es sagrado y que cada generación vive bajo la misericordia fiel de Dios."
        ),
        EthiopianUniqueBookEntry(
            id = "eth_meqabyan",
            titleEn = "1, 2 & 3 Meqabyan (Ethiopian Maccabees)",
            titleEs = "1, 2 y 3 Meqabyan (Macabeos Etíopes)",
            geezName = "መጽሐፈ መቃብያን (Metshafe Meqabyan)",
            era = "Ancient Ethiopian Canon Heritage",
            summaryEn = "Distinct from Greek 1–2 Maccabees, the Ethiopian Meqabyan books celebrate moral courage, steadfast faith under persecution, and hope in the resurrection of the righteous.",
            summaryEs = "Distintos a los Macabeos griegos, los libros etíopes de Meqabyan celebran la valentía moral, la fe firme y la esperanza en la resurrección.",
            samplePassageEn = "1 Meqabyan — 'Walk in truth, defend the helpless, and hold fast to the hope of life eternal, for the Lord remembers every faithful heart.'",
            samplePassageEs = "1 Meqabyan — 'Camina en la verdad, defiende al desvalido y mantén firme la esperanza de la vida eterna, porque el Señor recuerda a cada corazón fiel.'",
            interpretationEn = "Ethiopian Tewahedo Interpretation: Encourages believers to stay humble, courageous, and merciful even when standing alone for what is right.",
            interpretationEs = "Interpretación Etíope Tewahedo: Anima a los creyentes a mantenerse humildes, valientes y misericordiosos al defender el bien."
        ),
        EthiopianUniqueBookEntry(
            id = "eth_psalm151_baruch",
            titleEn = "Psalm 151 & 4 Baruch (Paralipomena of Jeremiah)",
            titleEs = "Salmo 151 y 4 Baruc (Restos de Jeremías)",
            geezName = "መዝሙር 151 • ተረፈ ኤርምያስ",
            era = "Ancient Septuagint & Ge'ez Heritage",
            summaryEn = "Psalm 151 is young David's humble song of gratitude after tending his father's sheep; 4 Baruch tells of God's tender faithfulness to Jerusalem during exile.",
            summaryEs = "El Salmo 151 es el canto humilde del joven David tras cuidar las ovejas de su padre; 4 Baruc narra la fidelidad tierna de Dios durante el exilio.",
            samplePassageEn = "Psalm 151:1–2 — 'I was small among my brothers and the youngest in my father's house; I tended my father's sheep, and my hands fashioned a harp to praise the Lord.'",
            samplePassageEs = "Salmo 151:1–2 — 'Yo era pequeño entre mis hermanos y el menor en la casa de mi padre; cuidaba sus ovejas y mis manos hicieron un arpa para alabar al Señor.'",
            interpretationEn = "Ethiopian & Eastern Christian Interpretation: Reminds every young person and humble soul that God delights in quiet faithfulness and joyful music.",
            interpretationEs = "Interpretación Etíope y Oriental: Recuerda a cada persona sencilla que Dios se alegra con la fidelidad humilde y el canto agradecido."
        )
    )

    // ==================== BOOK OF MORMON COMPANION SCRIPTURE PASSAGES ====================
    val bookOfMormonPassages: List<BookOfMormonPassageEntry> = listOf(
        BookOfMormonPassageEntry(
            id = "bom_1nephi_3_7",
            referenceEn = "1 Nephi 3:7",
            referenceEs = "1 Nefi 3:7",
            titleEn = "Courage to Go and Do Good",
            titleEs = "Valentía Para Ir y Hacer el Bien",
            textEn = "I will go and do the things which the Lord hath commanded, for I know that the Lord giveth no commandments unto the children of men, save he shall prepare a way for them that they may accomplish the thing which he commandeth them.",
            textEs = "Iré y haré lo que el Señor ha mandado, porque sé que Él nunca da mandamientos a los hijos de los hombres sin prepararles la vía para que cumplan lo que les ha mandado.",
            reflectionEn = "When a right path feels uphill, trust that God never sends you forward alone—He prepares strength, friends, and light step by step.",
            reflectionEs = "Cuando un buen camino parece difícil, confía en que Dios nunca te envía solo: Él prepara fuerzas, ayuda y luz paso a paso."
        ),
        BookOfMormonPassageEntry(
            id = "bom_mosiah_2_17",
            referenceEn = "Mosiah 2:17",
            referenceEs = "Mosíah 2:17",
            titleEn = "Serving Others Is Serving God",
            titleEs = "Servir al Prójimo Es Servir a Dios",
            textEn = "When ye are in the service of your fellow beings ye are only in the service of your God.",
            textEs = "Cuando os halláis al servicio de vuestros semejantes, solo estáis al servicio de vuestro Dios.",
            reflectionEn = "King Benjamin's gentle sermon echoes Jesus' words in Matthew 25:40—every meal shared, tear comforted, and neighbor helped honors God directly.",
            reflectionEs = "El sermón del rey Benjamín hace eco de Mateo 25:40: cada comida compartida, cada consuelo y cada ayuda al prójimo honra directamente a Dios."
        ),
        BookOfMormonPassageEntry(
            id = "bom_alma_32_21",
            referenceEn = "Alma 32:21 & 28",
            referenceEs = "Alma 32:21 y 28",
            titleEn = "Faith Growing Like a Good Seed",
            titleEs = "La Fe Que Crece Como Una Buena Semilla",
            textEn = "Faith is not to have a perfect knowledge of things; therefore if ye have faith ye hope for things which are not seen, which are true... If ye nourish the word with patience, it will begin to swell within your breasts and enlighten your understanding.",
            textEs = "La fe no es tener un conocimiento perfecto de las cosas; si tenéis fe, tenéis esperanza en cosas que no se ven, y que son verdaderas... Si nutrís la palabra con paciencia, iluminará vuestro entendimiento.",
            reflectionEn = "Just like a tiny seed watered in sunshine, even a small honest desire to trust God grows into joy, peace, and wisdom.",
            reflectionEs = "Como una pequeña semilla regada bajo el sol, hasta un pequeño deseo sincero de confiar en Dios florece en paz y sabiduría."
        ),
        BookOfMormonPassageEntry(
            id = "bom_3nephi_17",
            referenceEn = "3 Nephi 17:21–24",
            referenceEs = "3 Nefi 17:21–24",
            titleEn = "Jesus Blesses the Little Children One by One",
            titleEs = "Jesús Bendice a los Niños Uno por Uno",
            textEn = "He took their little children, one by one, and blessed them, and prayed unto the Father for them. And when he had done this he wept again; and he spake unto the multitude, and said unto them: Behold your little ones. And angels descended out of heaven and encircled those little ones about.",
            textEs = "Tomó a sus niños pequeños, uno por uno, y los bendijo, y rogó al Padre por ellos. Y lloró de gozo y dijo a la multitud: Mirad a vuestros pequeñitos. Y descendieron ángeles del cielo y rodearon a aquellos pequeños.",
            reflectionEn = "One of the tenderest scenes in Christian literature—showing Christ's personal, unhurried love for every single child and family.",
            reflectionEs = "Una de las escenas más tiernas: muestra el amor personal, paciente y profundo de Cristo por cada niño y cada familia."
        ),
        BookOfMormonPassageEntry(
            id = "bom_ether_12_27",
            referenceEn = "Ether 12:27",
            referenceEs = "Éter 12:27",
            titleEn = "Grace Turns Weakness Into Strength",
            titleEs = "La Gracia Transforma la Debilidad en Fortaleza",
            textEn = "My grace is sufficient for all men that humble themselves before me; for if they humble themselves before me, and have faith in me, then will I make weak things become strong unto them.",
            textEs = "Basta mi gracia a todos los hombres que se humillan ante mí; porque si se humillan ante mí, y tienen fe en mí, entonces haré que las cosas débiles sean fuertes para ellos.",
            reflectionEn = "Deeply comforting for anyone battling discouragement, anxiety, or recovery: humility invites God's healing strength right into our weakest spots.",
            reflectionEs = "Profundamente consolador en momentos de debilidad o recuperación: la humildad abre la puerta para que la gracia de Dios nos fortalezca."
        ),
        BookOfMormonPassageEntry(
            id = "bom_moroni_10_4",
            referenceEn = "Moroni 10:4–5",
            referenceEs = "Moroni 10:4–5",
            titleEn = "Seeking Truth With a Sincere Heart",
            titleEs = "Buscar la Verdad con Corazón Sincero",
            textEn = "Ask God, the Eternal Father, in the name of Christ, with a sincere heart, with real intent, having faith in Christ, and he will manifest the truth of it unto you, by the power of the Holy Ghost.",
            textEs = "Preguntad a Dios el Eterno Padre, en el nombre de Cristo, con un corazón sincero, con verdadera intención, teniendo fe en Cristo, y Él os manifestará la verdad por el poder del Espíritu Santo.",
            reflectionEn = "Invites every seeker to pray honestly, listen peacefully, and let the Holy Spirit bring clarity and warmth to the heart.",
            reflectionEs = "Invita a todo buscador a orar con sinceridad, escuchar en paz y dejar que el Espíritu Santo ilumine el corazón."
        )
    )

    // ==================== HISTORY OF THE BIBLE & WHY TRANSLATIONS DIFFER ====================
    val bibleHistoryChapters: List<BibleHistoryChapter> = listOf(
        BibleHistoryChapter(
            id = "hist_1_scrolls",
            eraBadge = "c. 1400 – 400 BC",
            titleEn = "1. Oral Stories, Stone Tablets & Hebrew/Aramaic Scrolls",
            titleEs = "1. Relatos Orales y Pergaminos en Hebreo y Arameo",
            narrativeEn = "Before bound books existed, the Old Testament was lovingly preserved in ancient Hebrew (and chapters of Daniel & Ezra in Aramaic) on hand-copied leather and papyrus scrolls. Scribes counted every letter with reverence to keep the sacred words faithful across centuries.",
            narrativeEs = "Antes de que existieran los libros encuadernados, el Antiguo Testamento se preservó en hebreo antiguo (y partes de Daniel y Esdras en arameo) sobre rollos copiados a mano con sumo cuidado.",
            whyDifferencesMatterEn = "Ancient Hebrew wrote consonants without vowel marks and used rich poetic metaphors—so two faithful translators can highlight slightly different shades of the same beautiful word (like 'hesed': steadfast love, mercy, or loving-kindness).",
            whyDifferencesMatterEs = "El hebreo antiguo escribía solo consonantes y metáforas poéticas ricas; por eso dos traductores fieles pueden resaltar matices distintos de una misma palabra (como 'hesed': amor fiel, misericordia o bondad)."
        ),
        BibleHistoryChapter(
            id = "hist_2_septuagint_dss",
            eraBadge = "c. 250 BC – 70 AD",
            titleEn = "2. The Greek Septuagint (LXX) & Dead Sea Scrolls",
            titleEs = "2. La Septuaginta Griega (LXX) y los Rollos del Mar Muerto",
            narrativeEn = "In Alexandria, Egypt, Jewish scholars translated the Hebrew Scriptures into Greek—the Septuagint (LXX)—including additional Wisdom and history books (Tobit, Judith, Wisdom, Sirach, Baruch, 1–2 Maccabees). Meanwhile, the Dead Sea Scrolls at Qumran (discovered 1947) confirmed astonishing fidelity across 2,000 years!",
            narrativeEs = "En Alejandría, eruditos tradujeron el Antiguo Testamento al griego (la Septuaginta), incluyendo libros sapienciales como Sabiduría, Eclesiástico y Tobías. Los Rollos del Mar Muerto confirmaron su asombrosa fidelidad milenaria.",
            whyDifferencesMatterEn = "This explains why Christian Bibles have different Old Testament book counts: Catholic Bibles keep 73 books (using the Septuagint Old Testament), Orthodox Bibles 76–79, Ethiopian Tewahedo 81 (preserving 1 Enoch & Jubilees), and Protestant Bibles 66 (following the later Hebrew Masoretic canon).",
            whyDifferencesMatterEs = "Esto explica los distintos cánones: las Biblias católicas tienen 73 libros (tradición de la Septuaginta), las ortodoxas 76–79, la etíope 81 (con 1 Enoc y Jubileos) y las protestantes 66 (canon hebreo masorético)."
        ),
        BibleHistoryChapter(
            id = "hist_3_koine_aramaic",
            eraBadge = "1st – 5th Century AD",
            titleEn = "3. Koine Greek Gospels, Aramaic Peshitta & Ethiopian Garima Gospels",
            titleEs = "3. Evangelios en Griego Koiné, Peshitta Aramea y Evangelios Garima",
            narrativeEn = "Jesus taught primarily in Galilean Aramaic, and the Apostles wrote the New Testament in everyday Koine Greek so people from Jerusalem to Rome could read it. Soon Christians translated Scripture into Syriac Aramaic (the Peshitta), Ge'ez in Ethiopia (the Garima Gospels, c. 390–660 AD), Coptic in Egypt, and Latin across Europe.",
            narrativeEs = "Jesús enseñó en arameo galileo y los Apóstoles escribieron el Nuevo Testamento en griego koiné para llegar a todos los pueblos. Pronto surgieron la Peshitta aramea, los Evangelios Garima en Etiopía y traducciones latinas.",
            whyDifferencesMatterEn = "Translating between languages always blends precision and heart: ancient Greek has four different words for 'love' (agape, philia, storge, eros), while English and Spanish use one word 'love' / 'amor'.",
            whyDifferencesMatterEs = "Traducir une precisión y corazón: el griego tiene varias palabras para 'amor' (ágape, filía, storgé), mientras que el español e inglés usan una sola."
        ),
        BibleHistoryChapter(
            id = "hist_4_vulgate_monasteries",
            eraBadge = "382 – 1455 AD",
            titleEn = "4. St. Jerome's Latin Vulgate & Illuminated Monastic Codices",
            titleEs = "4. La Vulgata Latina de San Jerónimo y Códices Iluminados",
            narrativeEn = "In 382 AD, Pope Damasus asked St. Jerome to create a clear, unified Latin Bible—the Vulgate ('common tongue'). For a thousand years, dedicated monks and nuns hand-copied Bibles on parchment with gold leaf and Celtic, Byzantine, and Gothic illuminations like the Book of Kells.",
            narrativeEs = "En el año 382, San Jerónimo tradujo la Vulgata Latina. Durante mil años, monjes y monjas copiaron Biblias a mano con pan de oro y arte sublime como el Libro de Kells.",
            whyDifferencesMatterEn = "Because Latin was the common language of Western worship and scholarship for a millennium, classic Catholic Bibles (like Douay-Rheims and Torres Amat) lovingly echo Vulgate poetry alongside Hebrew and Greek.",
            whyDifferencesMatterEs = "Como el latín fue la lengua común de la liturgia occidental por mil años, Biblias católicas clásicas como Douay-Rheims y Torres Amat conservan ecos poéticos de la Vulgata."
        ),
        BibleHistoryChapter(
            id = "hist_5_printing_modern",
            eraBadge = "1455 – Present",
            titleEn = "5. Gutenberg, Biblia del Oso, King James & Why 80+ Modern Translations Exist",
            titleEs = "5. Gutenberg, Biblia del Oso, King James y las Traducciones Modernas",
            narrativeEn = "Johannes Gutenberg's 1455 printing press opened Scripture to ordinary families! Soon came William Tyndale (1526), Casiodoro de Reina's Spanish Biblia del Oso (1569), Douay-Rheims (1582), and the King James Version (1611). In the 1800s, Latter-day Saints also received The Book of Mormon as a companion testament of Christ. Today, scholars continue translating so every language, child, and generation can understand God's love clearly.",
            narrativeEs = "La imprenta de Gutenberg (1455) acercó la Biblia a todas las familias. Surgieron Tyndale (1526), la Biblia del Oso (1569), Douay-Rheims (1582) y King James (1611). Hoy existen decenas de traducciones para que cada generación comprenda la Palabra con claridad.",
            whyDifferencesMatterEn = "Three Translation Philosophies Explain Most Differences:\n• Word-for-Word (Literal: KJV, ASV, ESV, NASB, LBLA, YLT) — stays closest to Hebrew/Greek grammar for deep study.\n• Thought-for-Thought (Balanced: WEB, NIV, NLT, CSB, NVI, DHH, BJ) — captures natural meaning in modern speech.\n• Easy / Paraphrase (BBE, ICB, CEV, TLA, MSG) — warm, simple language ideal for kids and new readers.\nAll share the same core Gospel of Jesus' love, mercy, and hope!",
            whyDifferencesMatterEs = "Tres Filosofías Explican las Diferencias:\n• Literal Palabra por Palabra (RVR, LBLA, BTX, KJV, ASV) — cercana a la gramática hebrea y griega para estudio profundo.\n• Equivalencia Dinámica (VBL, NVI, NTV, BJ, BLA) — transmite el sentido natural en español actual.\n• Lectura Sencilla (DHH, TLA, PDT, BS) — lenguaje cercano ideal para niños y familias.\n¡Todas comparten el mismo corazón del Evangelio: el amor, la misericordia y la esperanza en Jesús!"
        )
    )
}
