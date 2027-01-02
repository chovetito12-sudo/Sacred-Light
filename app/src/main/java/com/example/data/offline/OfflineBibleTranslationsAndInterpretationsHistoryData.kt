package com.example.data.offline

import com.example.data.model.BibleTranslation
import com.example.data.model.InterpretationLens

data class BibleTranslationAuthorDossier(
    val id: String,
    val code: String,
    val nameEn: String,
    val nameEs: String,
    val yearAndOrigin: String,
    val authorsAndTranslatorsEn: String,
    val authorsAndTranslatorsEs: String,
    val sourceManuscriptsEn: String,
    val sourceManuscriptsEs: String,
    val philosophyEn: String,
    val philosophyEs: String,
    val historyAndLegacyEn: String,
    val historyAndLegacyEs: String,
    val canonScopeEn: String,
    val canonScopeEs: String,
    val translationEnumName: String? = null
)

data class BibleInterpretationAuthorDossier(
    val id: String,
    val lensEnumName: String?,
    val titleEn: String,
    val titleEs: String,
    val eraAndOrigin: String,
    val keyAuthorsAndFathersEn: String,
    val keyAuthorsAndFathersEs: String,
    val methodEn: String,
    val methodEs: String,
    val fullHistoryEn: String,
    val fullHistoryEs: String,
    val howToReadEn: String,
    val howToReadEs: String
)

/**
 * Complete 100% offline scholarly & devotional archive of:
 * 1. Full History, Authors/Translators, Source Manuscripts & Philosophy for EVERY
 *    [BibleTranslation] enum entry AND every major World Bible family (resolving all 229 editions).
 * 2. Full History, Key Authors/Church Fathers/Scholars & Reading Methods for EVERY
 *    [InterpretationLens] enum entry PLUS 5 classical hermeneutical schools (14 total).
 */
object OfflineBibleTranslationsAndInterpretationsHistoryData {

    val translationDossiers: List<BibleTranslationAuthorDossier> = listOf(
        // === ALL 11 QUICK-SWITCH BibleTranslation ENUM ENTRIES ===
        BibleTranslationAuthorDossier(
            id = "kjv",
            code = "KJV",
            nameEn = "King James Version (Authorized Version)",
            nameEs = "Versión King James (Biblia del Rey Jacobo)",
            yearAndOrigin = "1611 • London, Oxford & Cambridge, England",
            authorsAndTranslatorsEn = "47 Church of England scholars organized into 6 translation committees (including Lancelot Andrewes, Miles Smith, John Bois, and Richard Bancroft), building upon William Tyndale's 1526–1535 English groundwork.",
            authorsAndTranslatorsEs = "47 eruditos de la Iglesia de Inglaterra organizados en 6 comités (incluidos Lancelot Andrewes, Miles Smith, John Bois y Richard Bancroft), apoyados en la labor pionera de William Tyndale (1526–1535).",
            sourceManuscriptsEn = "Masoretic Hebrew Text (Bomberg 1524–25), Greek Textus Receptus (Beza & Stephanus editions), Septuagint & Latin Vulgate consulted.",
            sourceManuscriptsEs = "Texto Masorético hebreo (Bomberg 1524–25), Textus Receptus griego (Beza y Estéfano), con consulta de la Septuaginta y la Vulgata Latina.",
            philosophyEn = "Formal equivalence crafted for public liturgical cadence, rhythm, and memorable poetic majesty.",
            philosophyEs = "Equivalencia formal diseñada para lectura litúrgica en voz alta, ritmo solemne y belleza poética perdurable.",
            historyAndLegacyEn = "Commissioned by King James I at the 1604 Hampton Court Conference to unite divided English churches. Over four centuries, the KJV shaped the English language, literature, hymns, and Christian devotion worldwide.",
            historyAndLegacyEs = "Encargada por el rey Jacobo I en la Conferencia de Hampton Court (1604) para unir a las iglesias inglesas. Durante más de cuatro siglos moldeó el idioma inglés, los himnos y la devoción cristiana mundial.",
            canonScopeEn = "66 Books (originally printed in 1611 with the 14 Intertestamental / Deuterocanonical books).",
            canonScopeEs = "66 libros (impresa originalmente en 1611 con los 14 libros deuterocanónicos/intertestamentarios).",
            translationEnumName = BibleTranslation.KJV.name
        ),
        BibleTranslationAuthorDossier(
            id = "web",
            code = "WEB",
            nameEn = "World English Bible",
            nameEs = "Biblia Mundial en Inglés (WEB)",
            yearAndOrigin = "1997–2020 • Global Volunteer Scholars (Public Domain)",
            authorsAndTranslatorsEn = "Led by Michael Paul Johnson with an international team of biblical linguists and volunteer editors updating the 1901 ASV into contemporary English.",
            authorsAndTranslatorsEs = "Dirigida por Michael Paul Johnson junto a un equipo internacional de lingüistas y editores voluntarios que actualizaron la ASV de 1901 al inglés contemporáneo.",
            sourceManuscriptsEn = "Biblia Hebraica Masoretic Hebrew, Byzantine Majority Text Greek New Testament (checked against Nestle-Aland), and Septuagint for Deuterocanon.",
            sourceManuscriptsEs = "Texto Masorético (Biblia Hebraica), Texto Mayoritario griego del Nuevo Testamento (cotejado con Nestle-Aland) y Septuaginta para deuterocanónicos.",
            philosophyEn = "Modern, warm, accurate public-domain translation free of copyright barriers so anyone worldwide can read, print, and share Scripture freely.",
            philosophyEs = "Traducción moderna, cálida y fiel en dominio público, libre de barreras de derechos para que toda familia pueda leer y compartir la Escritura.",
            historyAndLegacyEn = "Created specifically so churches, offline apps, audio Bibles, and missionaries could share clear contemporary English Scripture forever without licensing fees.",
            historyAndLegacyEs = "Creada expresamente para que iglesias, aplicaciones sin conexión y misioneros compartan las Escrituras en inglés claro sin costos de licencia.",
            canonScopeEn = "66 Books + Full Catholic & Orthodox Deuterocanonical editions available.",
            canonScopeEs = "66 libros + ediciones completas con deuterocanónicos católicos y ortodoxos.",
            translationEnumName = BibleTranslation.WEB.name
        ),
        BibleTranslationAuthorDossier(
            id = "asv",
            code = "ASV",
            nameEn = "American Standard Version",
            nameEs = "Versión Estándar Americana (ASV)",
            yearAndOrigin = "1901 • New York & Princeton, USA",
            authorsAndTranslatorsEn = "American Revision Committee of 30+ scholars led by Philip Schaff, William Henry Green, and Theodore Dwight Woolsey.",
            authorsAndTranslatorsEs = "Comité Estadounidense de Revisión de más de 30 eruditos liderado por Philip Schaff, William Henry Green y Theodore Dwight Woolsey.",
            sourceManuscriptsEn = "Masoretic Hebrew Text and the 1881 Westcott-Hort critical Greek New Testament (Codex Vaticanus & Codex Sinaiticus).",
            sourceManuscriptsEs = "Texto Masorético hebreo y el texto crítico griego de Westcott-Hort de 1881 (Códices Vaticano y Sinaítico).",
            philosophyEn = "Ultra-faithful literal accuracy; famously rendered the divine Tetragrammaton YHWH consistently as 'Jehovah'.",
            philosophyEs = "Fidelidad literal rigurosa; famosa por verter de manera constante el Tetragrámaton hebreo YHWH como «Jehová».",
            historyAndLegacyEn = "Known as 'The Rock of Biblical Honesty', the ASV became the direct scholarly foundation for the RSV, NASB, Amplified Bible, and World English Bible.",
            historyAndLegacyEs = "Conocida como «la roca de la honestidad bíblica», la ASV sirvió de cimiento académico directo para la RSV, la NASB, la Biblia Amplificada y la WEB.",
            canonScopeEn = "66 Books (standard Protestant canon).",
            canonScopeEs = "66 libros (canon protestante estándar).",
            translationEnumName = BibleTranslation.ASV.name
        ),
        BibleTranslationAuthorDossier(
            id = "dra",
            code = "DRA",
            nameEn = "Douay-Rheims Catholic Bible (Challoner Revision)",
            nameEs = "Biblia Católica Douay-Rheims (Revisión Challoner)",
            yearAndOrigin = "1582 (NT Rheims) / 1609 (OT Douay) / 1749–1752 (Challoner)",
            authorsAndTranslatorsEn = "Gregory Martin (chief translator), Cardinal William Allen, Richard Bristow, and later Bishop Richard Challoner (1749–1752 revision).",
            authorsAndTranslatorsEs = "Gregory Martin (traductor principal), el cardenal William Allen, Richard Bristow y posteriormente el obispo Richard Challoner (revisión de 1749–1752).",
            sourceManuscriptsEn = "St. Jerome's Latin Vulgate (Clementine edition), diligently compared against the Hebrew and Greek originals.",
            sourceManuscriptsEs = "Vulgata Latina de San Jerónimo (edición Clementina), cuidadosamente cotejada con los originales hebreo y griego.",
            philosophyEn = "Reverent formal equivalence preserving Catholic liturgical phrasing, sacramental vocabulary, and Marian devotion.",
            philosophyEs = "Equivalencia formal reverente que conserva el vocabulario litúrgico, sacramental y mariano tradicional católico.",
            historyAndLegacyEn = "Translated by exiled English Catholic scholars at the English College in Rheims and Douay, France. Predates the KJV New Testament by 29 years and actually influenced several KJV readings!",
            historyAndLegacyEs = "Traducida por eruditos católicos ingleses en el exilio en Reims y Douai (Francia). Precedió en 29 años al Nuevo Testamento KJV e incluso influyó en muchas de sus frases.",
            canonScopeEn = "73 Books (complete Catholic canon including Tobit, Judith, Wisdom, Sirach, Baruch, 1–2 Maccabees).",
            canonScopeEs = "73 libros (canon católico completo con Tobías, Judit, Sabiduría, Eclesiástico, Baruc y 1–2 Macabeos).",
            translationEnumName = BibleTranslation.DRA.name
        ),
        BibleTranslationAuthorDossier(
            id = "bbe",
            code = "BBE",
            nameEn = "Bible in Basic English",
            nameEs = "Biblia en Inglés Básico (BBE)",
            yearAndOrigin = "1941 (NT) / 1949 (Full Bible) • Cambridge, England",
            authorsAndTranslatorsEn = "Professor Samuel Henry Hooke (University of London) in collaboration with C. K. Ogden and the Orthological Institute.",
            authorsAndTranslatorsEs = "Profesor Samuel Henry Hooke (Universidad de Londres) en colaboración con C. K. Ogden y el Instituto Ortológico.",
            sourceManuscriptsEn = "Translated directly from Hebrew and Greek texts using the 850-word Basic English core vocabulary + 150 biblical/poetic words (1,000 words total).",
            sourceManuscriptsEs = "Traducida directamente del hebreo y griego usando el vocabulario base de 850 palabras de Basic English más 150 términos bíblicos (1,000 palabras en total).",
            philosophyEn = "Radical clarity and gentle accessibility for children, families, and readers learning English around the world.",
            philosophyEs = "Claridad máxima y sencillez amable para niños, familias y lectores que aprenden inglés en todo el mundo.",
            historyAndLegacyEn = "Demonstrated that the deepest truths of the Gospels and Psalms can shine with luminous simplicity without archaic barriers.",
            historyAndLegacyEs = "Demostró que las verdades más profundas de los Evangelios y Salmos pueden brillar con sencillez luminosa sin barreras arcaicas.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros.",
            translationEnumName = BibleTranslation.BBE.name
        ),
        BibleTranslationAuthorDossier(
            id = "ylt",
            code = "YLT",
            nameEn = "Young's Literal Translation",
            nameEs = "Traducción Literal de Young (YLT)",
            yearAndOrigin = "1862 (Revised 1887, 1898) • Edinburgh, Scotland",
            authorsAndTranslatorsEn = "Dr. Robert Young (1822–1888), Scottish orientalist, publisher, and author of Young's Analytical Concordance to the Bible.",
            authorsAndTranslatorsEs = "Dr. Robert Young (1822–1888), orientalista escocés y autor de la célebre Concordancia Analítica de la Biblia.",
            sourceManuscriptsEn = "Masoretic Hebrew Text and the Greek Textus Receptus, strictly preserving Hebrew & Greek verb tenses.",
            sourceManuscriptsEs = "Texto Masorético hebreo y Textus Receptus griego, conservando con rigor los tiempos verbales originales.",
            philosophyEn = "Strict word-for-word literalism that even translates Hebrew imperfect/perfect tenses literally so students can see original grammar.",
            philosophyEs = "Literalismo estricto palabra por palabra que conserva incluso los tiempos verbales originales para el estudio profundo.",
            historyAndLegacyEn = "A cherished study companion for over 160 years, letting readers without Hebrew or Greek training glimpse the exact cadence of original Biblical syntax.",
            historyAndLegacyEs = "Apreciada compañera de estudio por más de 160 años que permite percibir la sintaxis hebrea y griega original.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros.",
            translationEnumName = BibleTranslation.YLT.name
        ),
        BibleTranslationAuthorDossier(
            id = "rvr1909",
            code = "RVR",
            nameEn = "Reina-Valera (1569 / 1602 / 1909)",
            nameEs = "Biblia Reina-Valera (1569 / 1602 / 1909)",
            yearAndOrigin = "1569 Basel • 1602 Amsterdam • 1909 Madrid/London",
            authorsAndTranslatorsEn = "Casiodoro de Reina (Jeronymite monk of Seville, 1569), revised by Cipriano de Valera (1602), and refined by the 1909 Spanish-Latin American Revision Committee.",
            authorsAndTranslatorsEs = "Casiodoro de Reina (monje jerónimo de Sevilla, 1569), revisada por Cipriano de Valera (1602) y pulida por el Comité de Revisión Hispanoamericano de 1909.",
            sourceManuscriptsEn = "Hebrew Masoretic Text, Greek Textus Receptus, Ferrara Ladino Old Testament (1553), and Latin Vulgate.",
            sourceManuscriptsEs = "Texto Masorético hebreo, Textus Receptus griego, Biblia de Ferrara (1553) y Vulgata Latina.",
            philosophyEn = "Golden-Age Castilian Spanish literary elegance married to faithful formal equivalence.",
            philosophyEs = "Elegancia literaria del Siglo de Oro español unida a una fiel equivalencia formal.",
            historyAndLegacyEn = "Often called the 'King James of the Spanish-speaking world', Reina-Valera became the most beloved Spanish Bible across Spain, Mexico, Central & South America.",
            historyAndLegacyEs = "Llamada con cariño la «King James del mundo hispano», la Reina-Valera es la Biblia más querida y memorizada en España y toda Hispanoamérica.",
            canonScopeEn = "66 Books (Reina's original 1569 Biblia del Oso included the Deuterocanonical books!).",
            canonScopeEs = "66 libros (la Biblia del Oso original de Reina de 1569 incluía también los libros deuterocanónicos).",
            translationEnumName = BibleTranslation.RVR1909.name
        ),
        BibleTranslationAuthorDossier(
            id = "vbl",
            code = "VBL",
            nameEn = "Versión Biblia Libre (Free Bible Version Spanish)",
            nameEs = "Versión Biblia Libre (VBL)",
            yearAndOrigin = "2018–2023 • International Spanish Scholars (CC-BY-SA)",
            authorsAndTranslatorsEn = "Dr. Jonathan Gallagher and bilingual Spanish translators & biblical editors working under Free Bible Ministry.",
            authorsAndTranslatorsEs = "Dr. Jonathan Gallagher junto a traductores y editores bíblicos hispanohablantes de Free Bible Ministry.",
            sourceManuscriptsEn = "Biblia Hebraica Stuttgartensia (Hebrew) and SBL / Nestle-Aland Critical Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica Stuttgartensia (hebreo) y Nuevo Testamento Griego Crítico SBL / Nestle-Aland.",
            philosophyEn = "Natural, clear contemporary Latin American & international Spanish with zero licensing barriers.",
            philosophyEs = "Español contemporáneo natural y transparente para toda Latinoamérica y España, libre para compartir.",
            historyAndLegacyEn = "Designed so families, youth, and offline digital ministries can read Scripture in warm everyday Spanish with faithful scholarly grounding.",
            historyAndLegacyEs = "Diseñada para que familias, jóvenes y ministerios digitales lean la Escritura en español actual con sólida base bíblica.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros.",
            translationEnumName = BibleTranslation.VBL.name
        ),
        BibleTranslationAuthorDossier(
            id = "torres_amat",
            code = "TA",
            nameEn = "Biblia Torres Amat (Historic Catholic Spanish)",
            nameEs = "Sagrada Biblia de Félix Torres Amat (Católica)",
            yearAndOrigin = "1823–1825 • Madrid & Astorga, Spain",
            authorsAndTranslatorsEn = "Bishop Félix Torres Amat (1772–1847), building heavily upon the earlier manuscript translation of Jesuit Father José Miguel Petisco.",
            authorsAndTranslatorsEs = "Obispo Félix Torres Amat (1772–1847), apoyado ampliamente en el manuscrito previo del padre jesuita José Miguel Petisco.",
            sourceManuscriptsEn = "St. Jerome's Latin Vulgate carefully compared with the original Hebrew and Greek manuscripts, with pastoral Catholic commentary notes.",
            sourceManuscriptsEs = "Vulgata Latina de San Jerónimo cuidadosamente cotejada con los originales hebreo y griego, acompañada de notas pastorales católicas.",
            philosophyEn = "Reverent, warm Catholic Spanish crafted for family devotion, parish reading, and liturgical harmony.",
            philosophyEs = "Español católico reverente y cálido creado para la devoción familiar, parroquial y la armonía litúrgica.",
            historyAndLegacyEn = "Approved by King Ferdinand VII and Spanish bishops, Torres Amat became the classic Catholic family Bible throughout Spain, Mexico, and Latin America for over 150 years.",
            historyAndLegacyEs = "Aprobada por el episcopado español, Torres Amat fue la Biblia familiar católica por excelencia en España, México y Latinoamérica durante más de 150 años.",
            canonScopeEn = "73 Books (complete Catholic Deuterocanon).",
            canonScopeEs = "73 libros (canon católico completo).",
            translationEnumName = BibleTranslation.TORRES_AMAT.name
        ),
        BibleTranslationAuthorDossier(
            id = "se1569",
            code = "SE",
            nameEn = "Sagradas Escrituras 1569 (Biblia del Oso)",
            nameEs = "Sagradas Escrituras 1569 (La Biblia del Oso)",
            yearAndOrigin = "1569 • Basel, Switzerland (Printed by Thomas Guarin)",
            authorsAndTranslatorsEn = "Casiodoro de Reina (c. 1520–1594), Spanish biblical scholar who worked 12 years across Geneva, London, Frankfurt, and Basel.",
            authorsAndTranslatorsEs = "Casiodoro de Reina (c. 1520–1594), erudito bíblico español que trabajó durante 12 años entre Ginebra, Londres, Fráncfort y Basilea.",
            sourceManuscriptsEn = "Masoretic Hebrew Text, Greek Textus Receptus, Septuagint, and Latin Vulgate (with the iconic frontispiece engraving of a bear reaching for honey!).",
            sourceManuscriptsEs = "Texto Masorético hebreo, Textus Receptus griego, Septuaginta y Vulgata Latina (célebre por su portada de un oso buscando miel en un árbol).",
            philosophyEn = "First complete Spanish Bible translated directly from Hebrew and Greek, brimming with Renaissance literary beauty.",
            philosophyEs = "Primera Biblia completa en español traducida directamente del hebreo y griego, llena de esplendor literario renacentista.",
            historyAndLegacyEn = "Nicknamed 'La Biblia del Oso' (The Bear Bible) because its cover illustrated a bear eating honey—symbolizing Psalm 19:10: God's Word is sweeter than honey.",
            historyAndLegacyEs = "Apodada «La Biblia del Oso» por el grabado de su portada: un oso alcanzando la miel, símbolo del Salmo 19:10 («más dulce que la miel»).",
            canonScopeEn = "73+ Books (1569 first edition included the Deuterocanonical books).",
            canonScopeEs = "73+ libros (la primera edición de 1569 incluyó los libros deuterocanónicos).",
            translationEnumName = BibleTranslation.SE1569.name
        ),
        BibleTranslationAuthorDossier(
            id = "sencilla",
            code = "BS",
            nameEn = "Biblia Familiar Sencilla (Gentle Family Spanish)",
            nameEs = "Biblia Familiar Sencilla (Lectura para Familias y Niños)",
            yearAndOrigin = "Contemporary • Bilingual Family & Catechetical Heritage",
            authorsAndTranslatorsEn = "Inspired by easy-reading Spanish Bible traditions (Dios Habla Hoy, Traducción en Lenguaje Actual, and pastoral family catechists).",
            authorsAndTranslatorsEs = "Inspirada en las grandes tradiciones de lectura sencilla en español (Dios Habla Hoy, Traducción en Lenguaje Actual y catequistas familiares).",
            sourceManuscriptsEn = "Harmonized from Hebrew Masoretic and Critical Greek New Testament passages using gentle, everyday vocabulary.",
            sourceManuscriptsEs = "Armonizada a partir de textos hebreos masoréticos y griegos críticos usando un vocabulario cercano y comprensible.",
            philosophyEn = "Meaning-based clarity crafted for children, grandparents, bedtime storytelling, and new Bible readers.",
            philosophyEs = "Claridad centrada en el significado, pensada para niños, abuelos, lecturas antes de dormir y nuevos lectores.",
            historyAndLegacyEn = "Carries forward the pastoral mission of placing the warmth of the Gospels directly into children's hearts in clear, joyful language.",
            historyAndLegacyEs = "Continúa la misión pastoral de llevar la ternura del Evangelio directamente al corazón de los niños en un lenguaje claro y alegre.",
            canonScopeEn = "66–73 Books (family pastoral selection).",
            canonScopeEs = "66–73 libros (selección pastoral familiar).",
            translationEnumName = BibleTranslation.SENCILLA.name
        ),

        // === MAJOR WORLD BIBLE FAMILIES (RESOLVING ALL 229 WORLD EDITIONS) ===
        BibleTranslationAuthorDossier(
            id = "niv",
            code = "NIV",
            nameEn = "New International Version (NIV)",
            nameEs = "Nueva Versión Internacional (NIV / NVI)",
            yearAndOrigin = "1978 (Rev. 1984, 2011) • International Committee on Bible Translation",
            authorsAndTranslatorsEn = "Over 100 evangelical scholars from 20+ denominations across the US, UK, Canada, Australia & New Zealand (chaired by Edwin Palmer, Kenneth Barker, Douglas Moo).",
            authorsAndTranslatorsEs = "Más de 100 eruditos de más de 20 denominaciones (presididos por Edwin Palmer, Kenneth Barker y Douglas Moo; versión NVI en español por Luciano Jaramillo y equipo latinoamericano).",
            sourceManuscriptsEn = "Biblia Hebraica Stuttgartensia, Dead Sea Scrolls, Septuagint, and UBS/Nestle-Aland Critical Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica Stuttgartensia, Rollos del Mar Muerto, Septuaginta y Nuevo Testamento Griego Crítico UBS/Nestle-Aland.",
            philosophyEn = "Balanced 'thought-for-thought' (mediating equivalence) combining scholarly precision with smooth readability.",
            philosophyEs = "Equivalencia equilibrada («pensamiento por pensamiento») que une rigor exegético con lectura fluida.",
            historyAndLegacyEn = "The most widely read modern English Bible (and NVI in Spanish), uniting clarity and literary grace across hundreds of millions of homes.",
            historyAndLegacyEs = "Una de las Biblias modernas más leídas en inglés (NIV) y español (NVI), uniendo claridad y elegancia en millones de hogares.",
            canonScopeEn = "66 Books." ,
            canonScopeEs = "66 libros."
        ),
        BibleTranslationAuthorDossier(
            id = "esv",
            code = "ESV",
            nameEn = "English Standard Version (ESV)",
            nameEs = "Versión Estándar en Inglés (ESV)",
            yearAndOrigin = "2001 (Rev. 2016) • Crossway, Wheaton, Illinois",
            authorsAndTranslatorsEn = "Over 100 scholars led by J. I. Packer (General Editor), Lane T. Dennis, Wayne Grudem, and R. Kent Hughes, adapting the 1971 RSV.",
            authorsAndTranslatorsEs = "Más de 100 eruditos encabezados por J. I. Packer, Lane T. Dennis, Wayne Grudem y R. Kent Hughes, sobre la base clásica de la RSV de 1971.",
            sourceManuscriptsEn = "Biblia Hebraica Stuttgartensia (with Dead Sea Scrolls) and Nestle-Aland 27th/28th Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica Stuttgartensia (con Rollos del Mar Muerto) y Nuevo Testamento Griego Nestle-Aland.",
            philosophyEn = "'Essentially literal' translation preserving KJV/RSV literary heritage while reflecting modern manuscript discoveries.",
            philosophyEs = "Traducción «esencialmente literal» que honra la herencia literaria de la KJV/RSV integrando hallazgos manuscritos modernos.",
            historyAndLegacyEn = "Widely embraced by pastors, seminaries, and Bible study groups—including an approved Catholic Edition (ESV-CE) with the full 73-book canon.",
            historyAndLegacyEs = "Muy valorada por pastores y seminarios; cuenta incluso con una Edición Católica aprobada (ESV-CE) de 73 libros.",
            canonScopeEn = "66 Books (ESV-CE Catholic Edition: 73 Books).",
            canonScopeEs = "66 libros (Edición Católica ESV-CE: 73 libros)."
        ),
        BibleTranslationAuthorDossier(
            id = "nasb",
            code = "NASB",
            nameEn = "New American Standard Bible (NASB / LBLA)",
            nameEs = "Nueva Biblia Estándar Americana (NASB / LBLA)",
            yearAndOrigin = "1971 (Rev. 1995, 2020) • Lockman Foundation, California",
            authorsAndTranslatorsEn = "58 Hebrew and Greek scholars from leading seminaries updating the 1901 ASV; Spanish counterpart La Biblia de las Américas (LBLA, 1986).",
            authorsAndTranslatorsEs = "58 eruditos en hebreo y griego actualizando la ASV de 1901; su hermana en español es La Biblia de las Américas (LBLA, 1986).",
            sourceManuscriptsEn = "Biblia Hebraica (Kittel/Stuttgartensia), Dead Sea Scrolls, and Nestle-Aland Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica, Rollos del Mar Muerto y Nuevo Testamento Griego Nestle-Aland.",
            philosophyEn = "Strict word-for-word formal equivalence prized for verse-by-verse exegesis and concordance study.",
            philosophyEs = "Equivalencia formal rigurosa palabra por palabra, muy apreciada para estudio versículo por versículo.",
            historyAndLegacyEn = "Long considered the gold standard of modern literal English (and Spanish LBLA) translations for deep Scripture study.",
            historyAndLegacyEs = "Considerada por décadas referente de literalidad moderna para el estudio bíblico profundo en inglés y español.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros."
        ),
        BibleTranslationAuthorDossier(
            id = "nabre",
            code = "NABRE",
            nameEn = "New American Bible Revised Edition (NABRE)",
            nameEs = "Nueva Biblia Americana Revisada (NABRE)",
            yearAndOrigin = "1970 (NT rev. 1986, OT rev. 2011) • USCCB, Washington, D.C.",
            authorsAndTranslatorsEn = "Catholic Biblical Association of America scholars (including Raymond E. Brown, Joseph Fitzmyer, Patrick Skehan, and Roland Murphy).",
            authorsAndTranslatorsEs = "Eruditos de la Asociación Bíblica Católica de América (incluidos Raymond E. Brown, Joseph Fitzmyer, Patrick Skehan y Roland Murphy).",
            sourceManuscriptsEn = "Directly from Hebrew, Aramaic, and Greek critical editions (first major US Catholic Bible translated directly from original languages rather than Vulgate).",
            sourceManuscriptsEs = "Traducida directamente del hebreo, arameo y griego críticos (primera gran Biblia católica de EE. UU. traducida desde los idiomas originales).",
            philosophyEn = "Clear modern Catholic scholarship with extensive historical-critical footnotes and liturgical clarity.",
            philosophyEs = "Erudición católica moderna clara con amplias notas histórico-críticas y uso litúrgico.",
            historyAndLegacyEn = "Forms the basis of the official English Roman Catholic Lectionary proclaimed at Mass across the United States and the Philippines.",
            historyAndLegacyEs = "Sirve de base para el Leccionario oficial de la Misa católica en inglés en Estados Unidos y Filipinas.",
            canonScopeEn = "73 Books (complete Catholic canon).",
            canonScopeEs = "73 libros (canon católico completo)."
        ),
        BibleTranslationAuthorDossier(
            id = "nrsv",
            code = "NRSV",
            nameEn = "New Revised Standard Version (NRSV / NRSVue)",
            nameEs = "Nueva Versión Estándar Revisada (NRSV / RSV)",
            yearAndOrigin = "1952 (RSV) / 1989 (NRSV) / 2021 (NRSVue) • National Council of Churches",
            authorsAndTranslatorsEn = "Ecumenical committee of Protestant, Catholic, Orthodox & Jewish scholars chaired by Bruce M. Metzger (NRSV) and Luther Weigle (RSV).",
            authorsAndTranslatorsEs = "Comité ecuménico de eruditos protestantes, católicos, ortodoxos y judíos presidido por Bruce M. Metzger (NRSV) y Luther Weigle (RSV).",
            sourceManuscriptsEn = "Biblia Hebraica Stuttgartensia, Dead Sea Scrolls, Septuagint, and UBS/Nestle-Aland Critical Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica Stuttgartensia, Rollos del Mar Muerto, Septuaginta y Nuevo Testamento Griego UBS/Nestle-Aland.",
            philosophyEn = "'As literal as possible, as free as necessary' — the premier ecumenical & university academic standard.",
            philosophyEs = "«Tan literal como sea posible, tan libre como sea necesario»: estándar académico y ecuménico mundial.",
            historyAndLegacyEn = "Endorsed across Protestant, Anglican, Catholic (NRSV-CE), and Eastern Orthodox (with full Apocrypha) churches worldwide.",
            historyAndLegacyEs = "Reconocida y utilizada en iglesias protestantes, anglicanas, católicas (NRSV-CE) y ortodoxas en todo el mundo.",
            canonScopeEn = "66, 73 (Catholic) & 79–81 Books (Ecumenical/Orthodox editions).",
            canonScopeEs = "Ediciones de 66, 73 (Católica) y 79–81 libros (Ecuménica/Ortodoxa)."
        ),
        BibleTranslationAuthorDossier(
            id = "jerusalem",
            code = "JB / BJ",
            nameEn = "Jerusalem Bible / Biblia de Jerusalén",
            nameEs = "Biblia de Jerusalén (École Biblique)",
            yearAndOrigin = "1956 (French) / 1966 (English) / 1967 (Spanish, rev. 1998, 2019)",
            authorsAndTranslatorsEn = "Dominican scholars of the École Biblique in Jerusalem (Roland de Vaux, Pierre Benoit), Alexander Jones (English, with J.R.R. Tolkien translating Jonah!), and José Ángel Ubieta (Spanish).",
            authorsAndTranslatorsEs = "Eruditos dominicos de la Escuela Bíblica de Jerusalén (Roland de Vaux, Pierre Benoit), equipo hispano dirigido por José Ángel Ubieta; en inglés colaboró incluso J. R. R. Tolkien (Libro de Jonás).",
            sourceManuscriptsEn = "Translated directly from Hebrew, Aramaic, and Greek manuscripts with celebrated archaeological and theological study notes.",
            sourceManuscriptsEs = "Traducida directamente del hebreo, arameo y griego con célebres notas arqueológicas y teológicas de estudio.",
            philosophyEn = "Rich literary fidelity paired with world-renowned Catholic biblical scholarship and footnotes.",
            philosophyEs = "Alta fidelidad literaria acompañada de la más célebre exégesis y notas de estudio católicas.",
            historyAndLegacyEn = "One of the most beloved study Bibles across Europe and Latin America; famously preserves the sacred Name 'Yahweh' in classic editions and honors historical poetry.",
            historyAndLegacyEs = "Una de las Biblias de estudio más queridas de Europa e Hispanoamérica por su belleza poética y profundidad teológica.",
            canonScopeEn = "73 Books (complete Catholic canon).",
            canonScopeEs = "73 libros (canon católico completo)."
        ),
        BibleTranslationAuthorDossier(
            id = "nlt",
            code = "NLT / NTV",
            nameEn = "New Living Translation / Nueva Traducción Viviente",
            nameEs = "Nueva Traducción Viviente (NLT / NTV)",
            yearAndOrigin = "1996 (Rev. 2004, 2015) / 2010 (Spanish NTV) • Tyndale House",
            authorsAndTranslatorsEn = "90 evangelical biblical scholars (including Grant Osborne, Tremper Longman III, John Oswalt) crafting a fresh translation from original texts inspired by Kenneth Taylor's readability.",
            authorsAndTranslatorsEs = "90 eruditos bíblicos (Grant Osborne, Tremper Longman III, John Oswalt) y equipo hispano de Tyndale House.",
            sourceManuscriptsEn = "Biblia Hebraica Stuttgartensia and UBS/Nestle-Aland Critical Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica Stuttgartensia y Nuevo Testamento Griego Crítico UBS/Nestle-Aland.",
            philosophyEn = "Warm dynamic equivalence that makes ancient idioms ring naturally in modern hearts and family devotions.",
            philosophyEs = "Equivalencia dinámica cálida que hace resonar las expresiones antiguas con naturalidad en la vida diaria.",
            historyAndLegacyEn = "Praised for making Paul's letters, the Psalms, and the Prophets vivid and effortless to read aloud together as a family.",
            historyAndLegacyEs = "Muy apreciada por hacer vívidos los Salmos, los Profetas y las Cartas de San Pablo en la lectura familiar.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros."
        ),
        BibleTranslationAuthorDossier(
            id = "vulgate",
            code = "VUL",
            nameEn = "Latin Vulgate & Nova Vulgata",
            nameEs = "Vulgata Latina de San Jerónimo y Neovulgata",
            yearAndOrigin = "382–405 AD • Rome & Bethlehem • Nova Vulgata 1979 (Vatican)",
            authorsAndTranslatorsEn = "St. Jerome (Eusebius Sophronius Hieronymus, Doctor of the Church), commissioned by Pope St. Damasus I; updated in 1979 by the Pontifical Commission under Popes Paul VI & St. John Paul II.",
            authorsAndTranslatorsEs = "San Jerónimo (Doctor de la Iglesia), por encargo del Papa San Dámaso I; actualizada en 1979 por la Comisión Pontificia bajo San Pablo VI y San Juan Pablo II.",
            sourceManuscriptsEn = "Translated directly from Hebrew ('Hebraica Veritas') in Bethlehem and ancient Greek Gospels/Epistles, refining Old Latin (Vetus Latina) versions.",
            sourceManuscriptsEs = "Traducida directamente del hebreo («Hebraica Veritas») en Belén y de los manuscritos griegos antiguos, revisando la Vetus Latina.",
            philosophyEn = "'Vulgata' means 'common/accessible language of the people'—Jerome translated Scripture into everyday 4th-century Latin so all could understand!",
            philosophyEs = "«Vulgata» significa «lengua común del pueblo»: San Jerónimo tradujo la Escritura al latín cotidiano del siglo IV para que todos la comprendieran.",
            historyAndLegacyEn = "Served as the cornerstone Bible of Western Christianity, Gregorian chant, medieval universities, and sacred art for over 1,500 years.",
            historyAndLegacyEs = "Fue la Biblia fundamental del cristianismo occidental, el canto gregoriano, las universidades y el arte sacro durante más de 1,500 años.",
            canonScopeEn = "73 Books (Council of Rome 382 / Trent 1546).",
            canonScopeEs = "73 libros (Concilio de Roma 382 / Trento 1546)."
        ),
        BibleTranslationAuthorDossier(
            id = "septuagint",
            code = "LXX / GNT",
            nameEn = "Septuagint (LXX) & Koine Greek New Testament",
            nameEs = "Septuaginta (LXX) y Nuevo Testamento en Griego Koiné",
            yearAndOrigin = "c. 280–130 BC (Alexandria, Egypt) & c. 50–100 AD (Mediterranean)",
            authorsAndTranslatorsEn = "Traditionally 72 Jewish elders in Alexandria under Ptolemy II (LXX); Apostles & Evangelists Matthew, Mark, Luke, John, Paul, Peter, James, and Jude (NT); critical editions by Erasmus (1516), Tischendorf, Westcott-Hort, and Nestle-Aland.",
            authorsAndTranslatorsEs = "Tradicionalmente 72 sabios judíos en Alejandría bajo Ptolomeo II (LXX); Apóstoles y Evangelistas Mateo, Marcos, Lucas, Juan, Pablo, Pedro, Santiago y Judas (NT); ediciones críticas de Erasmo (1516), Tischendorf y Nestle-Aland.",
            sourceManuscriptsEn = "Papyri P52, P46, P66, P75 (2nd–3rd c.), Codex Sinaiticus (c. 350 AD), Codex Vaticanus (c. 325 AD), and Codex Alexandrinus.",
            sourceManuscriptsEs = "Papiros P52, P46, P66, P75 (siglos II–III), Códice Sinaítico (c. 350), Códice Vaticano (c. 325) y Códice Alejandrino.",
            philosophyEn = "The original language of the New Testament and the primary Greek Old Testament quoted by Jesus and the Apostles.",
            philosophyEs = "Idioma original del Nuevo Testamento y principal Antiguo Testamento griego citado por Jesús y los Apóstoles.",
            historyAndLegacyEn = "Bridged Hebrew prophecy and the Greco-Roman world, carrying the Gospel across Europe, Africa, and Asia in the universal Koine ('common') Greek.",
            historyAndLegacyEs = "Unió la profecía hebrea con el mundo grecorromano, llevando el Evangelio a Europa, África y Asia en el griego koiné universal.",
            canonScopeEn = "79 Books (Eastern Orthodox LXX + Greek NT).",
            canonScopeEs = "79 libros (Septuaginta ortodoxa + Nuevo Testamento griego)."
        ),
        BibleTranslationAuthorDossier(
            id = "peshitta",
            code = "PES",
            nameEn = "Aramaic Syriac Peshitta",
            nameEs = "Peshitta en Arameo Siríaco",
            yearAndOrigin = "2nd–5th Century AD • Edessa, Nisibis & Antioch (Mesopotamia)",
            authorsAndTranslatorsEn = "Early Syriac-speaking Christian scholars of Edessa and Mesopotamia, championed by St. Ephrem the Syrian and Rabbula of Edessa.",
            authorsAndTranslatorsEs = "Primeros eruditos cristianos de habla siríaca de Edesa y Mesopotamia, impulsados por San Efrén de Siria y Rábula de Edesa.",
            sourceManuscriptsEn = "Old Testament translated directly from Hebrew; New Testament rooted in the ancient Syriac Gospels (Vetus Syra & Diatessaron heritage).",
            sourceManuscriptsEs = "Antiguo Testamento traducido directamente del hebreo; Nuevo Testamento arraigado en los antiguos evangelios siríacos.",
            philosophyEn = "'Peshitta' means 'simple, clear, straightforward'—preserving the Semitic sister dialect closest to the Galilean Aramaic spoken by Jesus Himself!",
            philosophyEs = "«Peshitta» significa «sencilla y directa»; conserva la lengua semítica hermana más cercana al arameo galileo que habló el propio Jesús.",
            historyAndLegacyEn = "Revered by Syriac Orthodox, Maronite, Chaldean, Assyrian, and St. Thomas Christians of India for over 1,600 years.",
            historyAndLegacyEs = "Venerada por iglesias siríaco-ortodoxas, maronitas, caldeas, asirias y los cristianos de Santo Tomás en la India por más de 1,600 años.",
            canonScopeEn = "66–73+ Books (Syriac tradition; classic Peshitta NT has 22 books, expanded later to 27).",
            canonScopeEs = "Tradición siríaca de 66–73+ libros."
        ),
        BibleTranslationAuthorDossier(
            id = "ethiopian_81",
            code = "ETH81",
            nameEn = "Ethiopian Orthodox Tewahedo Bible (81 Books)",
            nameEs = "Biblia Ortodoxa Etíope Tewahedo (81 Libros)",
            yearAndOrigin = "4th–6th Century AD (Ge'ez) • 1961 (Amharic Haile Selassie Edition) • Axum & Addis Ababa",
            authorsAndTranslatorsEn = "St. Frumentius (Abba Salama) and the Nine Saints of Ethiopia (5th–6th c.), later translated into modern Amharic by Ethiopian Tewahedo scholars.",
            authorsAndTranslatorsEs = "San Frumencio (Abba Salama) y los Nueve Santos de Etiopía (siglos V–VI), posteriormente traducida al amárico moderno por eruditos etíopes.",
            sourceManuscriptsEn = "Ancient Greek Septuagint, early Syriac/Aramaic witnesses, and ancient Ge'ez parchment codices (including the famous 4th–6th c. Garima Gospels!).",
            sourceManuscriptsEs = "Septuaginta griega antigua, testigos siríacos y antiguos códices en pergamino Ge'ez (incluidos los Evangelios de Garima, siglos IV–VI).",
            philosophyEn = "Preserves the broadest traditional Christian canon on earth, safeguarded unbroken across Ethiopian monasteries for 1,600+ years.",
            philosophyEs = "Conserva el canon cristiano tradicional más amplio del mundo, custodiado sin interrupción en monasterios etíopes por más de 1,600 años.",
            historyAndLegacyEn = "Uniquely preserved the complete ancient texts of 1 Enoch (quoted in Jude 1:14–15) and the Book of Jubilees long before the Dead Sea Scrolls confirmed their antiquity.",
            historyAndLegacyEs = "Preservó completos los textos antiguos de 1 Enoc (citado en Judas 1:14–15) y Jubileos siglos antes de que los Rollos del Mar Muerto confirmaran su antigüedad.",
            canonScopeEn = "81 Books (46 Old Testament + 35 New Testament).",
            canonScopeEs = "81 libros (46 del Antiguo Testamento + 35 del Nuevo Testamento)."
        ),
        BibleTranslationAuthorDossier(
            id = "book_of_mormon",
            code = "BoM",
            nameEn = "The Book of Mormon (LDS Companion Scripture)",
            nameEs = "El Libro de Mormón (Escritura Compañera SUD)",
            yearAndOrigin = "1830 • Palmyra, New York, USA",
            authorsAndTranslatorsEn = "Published by Joseph Smith Jr. (with scribes Oliver Cowdery, Emma Smith, and Martin Harris); internally attributed to ancient prophets Nephi, Alma, Mormon, and Moroni.",
            authorsAndTranslatorsEs = "Publicado por José Smith Jr. (con los escribas Oliver Cowdery, Emma Smith y Martin Harris); atribuido en su relato a los profetas Nefi, Alma, Mormón y Moroni.",
            sourceManuscriptsEn = "Translated per Latter-day Saint faith from ancient engraved plates; read alongside the King James Version (and Reina-Valera 2009 in Spanish).",
            sourceManuscriptsEs = "Traducido según la fe de los Santos de los Últimos Días a partir de planchas antiguas; leído junto a la Biblia King James y Reina-Valera.",
            philosophyEn = "Subtitled 'Another Testament of Jesus Christ', emphasizing Christ's ministry, mercy, charity, and eternal families.",
            philosophyEs = "Subtitulado «Otro Testamento de Jesucristo», destacando el ministerio de Cristo, la caridad y las familias eternas.",
            historyAndLegacyEn = "Translated into over 110 languages and treasured by millions of members of The Church of Jesus Christ of Latter-day Saints alongside the Holy Bible.",
            historyAndLegacyEs = "Traducido a más de 110 idiomas y atesorado por millones de miembros de La Iglesia de Jesucristo de los Santos de los Últimos Días junto a la Santa Biblia.",
            canonScopeEn = "15 Books read alongside the 66-Book Holy Bible.",
            canonScopeEs = "15 libros leídos junto a la Santa Biblia de 66 libros."
        ),
        BibleTranslationAuthorDossier(
            id = "nwt",
            code = "NWT",
            nameEn = "New World Translation of the Holy Scriptures",
            nameEs = "Traducción del Nuevo Mundo de las Santas Escrituras (TNM)",
            yearAndOrigin = "1950 (NT) / 1961 (Full) / 2013 (Revised) • Watch Tower Bible & Tract Society",
            authorsAndTranslatorsEn = "New World Bible Translation Committee (who requested anonymity so all glory goes to God; historically associated with Nathan Knorr, Frederick Franz, Albert Schroeder & George Gangas).",
            authorsAndTranslatorsEs = "Comité de Traducción de la Biblia del Nuevo Mundo (que pidió anonimato para dar toda la gloria a Dios).",
            sourceManuscriptsEn = "Biblia Hebraica (Kittel / Stuttgartensia / Quinta), Dead Sea Scrolls, and Westcott-Hort / Nestle-Aland Critical Greek New Testament.",
            sourceManuscriptsEs = "Biblia Hebraica (Kittel / Stuttgartensia), Rollos del Mar Muerto y Nuevo Testamento Griego Crítico.",
            philosophyEn = "Consistent rendering of original terms and prominent restoration of God's personal name 'Jehovah' (YHWH) over 7,000 times.",
            philosophyEs = "Consistencia terminológica y restauración destacada del nombre personal de Dios «Jehová» (YHWH) más de 7,000 veces.",
            historyAndLegacyEn = "Translated into 290+ languages and distributed freely worldwide by Jehovah's Witnesses to encourage daily family Bible reading.",
            historyAndLegacyEs = "Traducida a más de 290 idiomas y distribuida gratuitamente por los Testigos de Jehová para fomentar la lectura bíblica diaria.",
            canonScopeEn = "66 Books.",
            canonScopeEs = "66 libros."
        ),
        BibleTranslationAuthorDossier(
            id = "global_heritage",
            code = "WORLD",
            nameEn = "Global Heritage Bibles (Luther, Segond, Almeida, CEI, CUV, Synodal & 70+ Tongues)",
            nameEs = "Biblias Históricas del Mundo (Lutero, Segond, Almeida, CEI, CUV, Sinodal y 70+ Idiomas)",
            yearAndOrigin = "1534–2024 • Germany, France, Italy, Portugal, Russia, China, Korea, Africa & Asia",
            authorsAndTranslatorsEn = "Martin Luther (German 1534), Louis Segond (French 1880), João Ferreira de Almeida (Portuguese 1681), Italian Episcopal Conference (CEI), Metropolitan Philaret (Russian Synodal 1876), Union Committee (Chinese CUV 1919), and indigenous Bible Societies across 70+ languages.",
            authorsAndTranslatorsEs = "Martín Lutero (alemán 1534), Louis Segond (francés 1880), João Ferreira de Almeida (portugués 1681), Conferencia Episcopal Italiana (CEI), Metropolita Filaret (Sinodal rusa 1876), Unión China (CUV 1919) y sociedades bíblicas en más de 70 idiomas.",
            sourceManuscriptsEn = "Masoretic Hebrew, Septuagint, Latin Vulgate, and Critical/Byzantine Greek manuscripts translated directly into each people's mother tongue.",
            sourceManuscriptsEs = "Texto Masorético hebreo, Septuaginta, Vulgata Latina y manuscritos griegos traducidos a la lengua materna de cada pueblo.",
            philosophyEn = "Pentecostal vision (Acts 2): every nation hearing the wonderful works of God in its own heart language.",
            philosophyEs = "Visión de Pentecostés (Hechos 2): cada nación escuchando las maravillas de Dios en la lengua de su corazón.",
            historyAndLegacyEn = "Just as Luther's Bible standardized modern German and Almeida shaped Portuguese, global Bible translations preserved hundreds of languages, sparked literacy, and united believers on every continent.",
            historyAndLegacyEs = "Así como la Biblia de Lutero unificó el alemán moderno y Almeida el portugués, las traducciones mundiales preservaron cientos de lenguas y unieron a creyentes en todos los continentes.",
            canonScopeEn = "66, 73, 79 & 81 Book traditions across 70+ languages.",
            canonScopeEs = "Tradiciones de 66, 73, 79 y 81 libros en más de 70 idiomas."
        )
    )

    val interpretationDossiers: List<BibleInterpretationAuthorDossier> = listOf(
        // === ALL 9 InterpretationLens ENUM ENTRIES ===
        BibleInterpretationAuthorDossier(
            id = "lens_ecumenical",
            lensEnumName = InterpretationLens.ECUMENICAL.name,
            titleEn = "Universal & Ecumenical Interpretation",
            titleEs = "Interpretación Universal y Ecuménica",
            eraAndOrigin = "1st Century – Modern Global Dialogue (Edinburgh 1910 / Vatican II 1964)",
            keyAuthorsAndFathersEn = "St. Vincent of Lérins ('quod ubique, quod semper'), Yves Congar, Henri de Lubac, C. S. Lewis ('Mere Christianity'), Dietrich Bonhoeffer, and the World Council of Churches & Pontifical Biblical Commission.",
            keyAuthorsAndFathersEs = "San Vicente de Lerins, Yves Congar, Henri de Lubac, C. S. Lewis («Mero Cristianismo»), Dietrich Bonhoeffer, el Consejo Mundial de Iglesias y la Pontificia Comisión Bíblica.",
            methodEn = "Reads Scripture around the core unifying Gospel of love, mercy, Jesus Christ, and human dignity shared across all Christian traditions.",
            methodEs = "Lee la Escritura desde el núcleo unificador del Evangelio: amor, misericordia, Jesucristo y dignidad humana compartidos por todas las tradiciones cristianas.",
            fullHistoryEn = "Rooted in Jesus' priestly prayer 'that they all may be one' (John 17:21). In the 20th century, Catholic, Orthodox, Anglican, and Protestant scholars collaborated on joint Bible translations (RSV/NRSV, DHH) and common lectionaries.",
            fullHistoryEs = "Arraigada en la oración de Jesús «que todos sean uno» (Juan 17:21). En el siglo XX, eruditos católicos, ortodoxos y protestantes colaboraron en traducciones y leccionarios comunes.",
            howToReadEn = "Ask: 'What unites all followers of Christ in this passage, and how does it call us to love our neighbor today?'",
            howToReadEs = "Pregúntate: «¿Qué nos une a todos los seguidores de Cristo en este pasaje y cómo nos llama a amar hoy al prójimo?»"
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_catholic",
            lensEnumName = InterpretationLens.CATHOLIC.name,
            titleEn = "Catholic, Patristic & Marian Interpretation (Dei Verbum)",
            titleEs = "Interpretación Católica, Patrística y Mariana (Dei Verbum)",
            eraAndOrigin = "1st–21st Century • Apostolic Tradition, Church Fathers & Magisterium",
            keyAuthorsAndFathersEn = "St. Irenaeus, St. Jerome, St. Augustine of Hippo, St. Thomas Aquinas (Summa & Catena Aurea), Pope Leo XIII (Providentissimus Deus 1893), Pope Pius XII (Divino Afflante Spiritu 1943), Vatican II (Dei Verbum 1965), Pope Benedict XVI (Verbum Domini 2010).",
            keyAuthorsAndFathersEs = "San Ireneo, San Jerónimo, San Agustín de Hipona, Santo Tomás de Aquino (Catena Aurea), León XIII, Pío XII, Concilio Vaticano II (Dei Verbum 1965) y Benedicto XVI (Verbum Domini 2010).",
            methodEn = "Reads Scripture in the living symphony of Sacred Tradition, the Liturgy, the Communion of Saints, Mary as Ark of the New Covenant, and the Four Senses (Literal, Allegorical, Moral, Anagogical).",
            methodEs = "Lee la Escritura en armonía viva con la Tradición Apostólica, la Liturgia, los Santos, María como Arca de la Nueva Alianza y los Cuatro Sentidos (Literal, Alegórico, Moral y Anagógico).",
            fullHistoryEn = "Catholic biblical interpretation unites careful historical-literary study of the inspired human authors with the living faith of the whole Church across 2,000 years.",
            fullHistoryEs = "La exégesis católica une el estudio histórico-literario cuidadoso de los autores inspirados con la fe viva de la Iglesia a lo largo de 2,000 años.",
            howToReadEn = "Trace how Old Testament symbols (Passover Lamb, Manna, Ark) find fulfillment in Jesus Christ, the Eucharist, and Our Lady.",
            howToReadEs = "Observa cómo los símbolos del Antiguo Testamento (Cordero Pascual, Maná, Arca) se cumplen en Jesucristo, la Eucaristía y la Virgen María."
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_orthodox",
            lensEnumName = InterpretationLens.ORTHODOX.name,
            titleEn = "Eastern Orthodox Contemplative & Liturgical Interpretation",
            titleEs = "Interpretación Ortodoxa Oriental Contemplativa y Litúrgica",
            eraAndOrigin = "2nd–21st Century • Antioch, Alexandria, Cappadocia & Mount Athos",
            keyAuthorsAndFathersEn = "St. John Chrysostom (Golden-Mouthed preacher), St. Basil the Great, St. Gregory of Nyssa, St. Athanasius, St. Ephrem the Syrian, St. Maximus the Confessor, St. Gregory Palamas, Fr. John Breck & Met. Kallistos Ware.",
            keyAuthorsAndFathersEs = "San Juan Crisóstomo, San Basilio el Grande, San Gregorio de Nisa, San Atanasio, San Efrén de Siria, San Máximo el Confesor, San Gregorio Palamás y el Metropolita Kallistos Ware.",
            methodEn = "Theoria (spiritual contemplation): reads Scripture inside Divine Liturgy, iconography, prayer of the heart, and theosis (becoming partakers of the divine nature, 2 Peter 1:4).",
            methodEs = "Theoria (contemplación espiritual): lee la Escritura en el corazón de la Divina Liturgia, la iconografía, la oración del corazón y la theosis (unión con Dios, 2 Pedro 1:4).",
            fullHistoryEn = "Combines the literal-moral clarity of the School of Antioch (Chrysostom) with the radiant spiritual typology of Alexandria and Cappadocia.",
            fullHistoryEs = "Combina la claridad literal-moral de la Escuela de Antioquía (Crisóstomo) con la luminosa tipología espiritual de Alejandría y Capadocia.",
            howToReadEn = "Read slowly with stillness and reverence, seeing every Gospel episode as an icon inviting you into Christ's transfiguring light.",
            howToReadEs = "Lee despacio y en quietud, contemplando cada pasaje del Evangelio como un ícono que te invita a la luz transfiguradora de Cristo."
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_protestant",
            lensEnumName = InterpretationLens.PROTESTANT.name,
            titleEn = "Protestant & Reformation Gospel-Centered Interpretation",
            titleEs = "Interpretación Protestante y de la Reforma (Centrada en el Evangelio)",
            eraAndOrigin = "16th–21st Century • Wittenberg, Geneva, Oxford & Global Churches",
            keyAuthorsAndFathersEn = "Martin Luther (1483–1546), John Calvin (1509–1564), William Tyndale, John Wesley (Wesleyan Quadrilateral), Matthew Henry, Charles Spurgeon, Karl Barth, John Stott & N. T. Wright.",
            keyAuthorsAndFathersEs = "Martín Lutero (1483–1546), Juan Calvino (1509–1564), William Tyndale, Juan Wesley, Matthew Henry, Charles Spurgeon, Karl Barth, John Stott y N. T. Wright.",
            methodEn = "Sola Scriptura & Scriptura sui ipsius interpres ('Scripture interprets Scripture'), emphasizing clear plain meaning, saving grace through faith in Christ, and personal discipleship.",
            methodEs = "Sola Scriptura y «la Escritura interpreta a la Escritura», destacando el sentido claro, la gracia salvadora por la fe en Cristo y el discipulado personal.",
            fullHistoryEn = "Sparked the global vernacular Bible translation movement so everyday farmers, families, and children could read God's promises directly in their own language.",
            fullHistoryEs = "Impulsó el movimiento mundial de traducción de la Biblia a las lenguas populares para que cada familia leyera las promesas de Dios directamente.",
            howToReadEn = "Compare cross-references across both Testaments and ask: 'How does this passage reveal God's grace in Jesus Christ?'",
            howToReadEs = "Compara pasajes paralelos en ambos Testamentos y pregúntate: «¿Cómo revela este texto la gracia de Dios en Jesucristo?»"
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_historical",
            lensEnumName = InterpretationLens.HISTORICAL.name,
            titleEn = "Historical-Grammatical & Cultural Context Interpretation",
            titleEs = "Interpretación Histórico-Gramatical y Cultural",
            eraAndOrigin = "3rd Century Antioch – Modern Archaeology & Biblical Linguistics",
            keyAuthorsAndFathersEn = "Theodore of Mopsuestia, St. Jerome, Desiderius Erasmus, Kenneth Bailey (Middle Eastern peasant studies), Bruce Metzger, Craig Keener, Amy-Jill Levine & Dead Sea Scrolls scholars.",
            keyAuthorsAndFathersEs = "Teodoro de Mopsuestia, San Jerónimo, Erasmo de Róterdam, Kenneth Bailey, Bruce Metzger, Craig Keener, Amy-Jill Levine y especialistas de los Rollos del Mar Muerto.",
            methodEn = "Examines original Hebrew/Aramaic/Greek words, 1st-century Galilean village customs, Second Temple Jewish life, literary genres (poetry, parable, epistle), and archaeology.",
            methodEs = "Examina las palabras originales en hebreo, arameo y griego, costumbres de Galilea del siglo I, judaísmo del Segundo Templo, géneros literarios y arqueología.",
            fullHistoryEn = "By recovering the real streets of Capernaum, the Dead Sea Scrolls of Qumran, and ancient Semitic parables, historical study illuminates what the original listeners heard first.",
            fullHistoryEs = "Al recuperar la vida cotidiana de Cafarnaúm, los Rollos de Qumrán y las parábolas semíticas, ilumina lo que escucharon los primeros oyentes.",
            howToReadEn = "Ask: 'What genre is this (psalm, proverb, parable, letter), and what did these words mean to the original audience?'",
            howToReadEs = "Pregúntate: «¿Qué género literario es (salmo, parábola, carta) y qué significaban estas palabras para sus primeros oyentes?»"
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_family_earth",
            lensEnumName = InterpretationLens.FAMILY_EARTH.name,
            titleEn = "Family Virtues, Practical Ethics & Creation Care (Laudato Si')",
            titleEs = "Virtudes Familiares, Ética Práctica y Cuidado de la Creación",
            eraAndOrigin = "13th Century Assisi – 21st Century Christian Ecology & Family Ministry",
            keyAuthorsAndFathersEn = "St. Francis of Assisi (Canticle of the Creatures, 1225), St. Hildegard of Bingen (Viriditas), St. John Bosco, Ecumenical Patriarch Bartholomew ('The Green Patriarch'), Pope Francis (Laudato Si' 2015), and Wendell Berry.",
            keyAuthorsAndFathersEs = "San Francisco de Asís (Cántico de las Criaturas, 1225), Santa Hildegarda de Bingen, San Juan Bosco, el Patriarca Ecuménico Bartolomé y el Papa Francisco (Laudato Si' 2015).",
            methodEn = "Applies Genesis 2:15 ('till and keep the garden'), the Beatitudes, and Proverbs directly to gentle parenting, kindness, peacemaking, and stewardship of God's earth.",
            methodEs = "Aplica Génesis 2:15 («labrar y cuidar el jardín»), las Bienaventuranzas y los Proverbios a la crianza amorosa, la bondad y el cuidado de la casa común.",
            fullHistoryEn = "Draws on the ancient Christian conviction that creation is God's 'first book' alongside Scripture—calling families to live with gratitude, generosity, and wonder.",
            fullHistoryEs = "Se apoya en la convicción cristiana de que la creación es el «primer libro» de Dios junto a la Escritura, llamando a las familias a la gratitud y el cuidado.",
            howToReadEn = "Ask as a family: 'What one act of kindness toward a person or God's creation can we practice today from this reading?'",
            howToReadEs = "Pregunten en familia: «¿Qué gesto concreto de bondad hacia una persona o hacia la creación podemos practicar hoy?»"
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_ethiopian",
            lensEnumName = InterpretationLens.ETHIOPIAN_ORTHODOX.name,
            titleEn = "Ethiopian Orthodox Tewahedo Andemta Tradition (81 Books)",
            titleEs = "Tradición Etíope Ortodoxa Tewahedo Andemta (81 Libros)",
            eraAndOrigin = "4th–21st Century • Axum, Lalibela & Gondar, Ethiopia",
            keyAuthorsAndFathersEn = "St. Frumentius (Abba Salama), St. Yared (6th c. sacred composer & exegete), Emperor Zara Yaqob (15th c.), and the generations of Gondar Andemta commentary masters (Liqawunt).",
            keyAuthorsAndFathersEs = "San Frumencio (Abba Salama), San Yared (siglo VI), el emperador Zara Yaqob (siglo XV) y generaciones de maestros del comentario Andemta de Gondar.",
            methodEn = "Andemta ('and another meaning is…'): weaves Ge'ez liturgical chant, 81-book canonical unity (including 1 Enoch & Jubilees), and layered spiritual-moral meanings.",
            methodEs = "Andemta («y otro significado es…»): entrelaza el canto litúrgico Ge'ez, la unidad canónica de 81 libros (con 1 Enoc y Jubileos) y múltiples capas espirituales.",
            fullHistoryEn = "One of the oldest continuous African Christian schools of biblical interpretation, linking the Queen of Sheba, the Ethiopian official in Acts 8, and vibrant living monasticism.",
            fullHistoryEs = "Una de las escuelas cristianas africanas de interpretación bíblica más antiguas del mundo, heredera del encuentro de Hechos 8 y de siglos de vida monástica.",
            howToReadEn = "Notice how angels, cosmic praise, covenant faithfulness, and joyful liturgical worship weave together across all 81 books.",
            howToReadEs = "Observa cómo los ángeles, la alabanza cósmica, la fidelidad de la alianza y la liturgia se entrelazan en los 81 libros."
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_lds",
            lensEnumName = InterpretationLens.LATTER_DAY_SAINT.name,
            titleEn = "Latter-day Saint Restoration & Standard Works Interpretation",
            titleEs = "Interpretación de la Restauración (SUD y Obras Canónicas)",
            eraAndOrigin = "1830–21st Century • Salt Lake City & Global LDS Congregations",
            keyAuthorsAndFathersEn = "Joseph Smith Jr., James E. Talmage (Jesus the Christ, 1915), B. H. Roberts, Neal A. Maxwell, Jeffrey R. Holland, and contemporary LDS biblical scholars.",
            keyAuthorsAndFathersEs = "José Smith Jr., James E. Talmage (Jesús el Cristo, 1915), B. H. Roberts, Neal A. Maxwell, Jeffrey R. Holland y eruditos bíblicos SUD contemporáneos.",
            methodEn = "Reads the Holy Bible harmoniously alongside The Book of Mormon, Doctrine & Covenants, and Pearl of Great Price, emphasizing Christ's Atonement, agency, and eternal families.",
            methodEs = "Lee la Santa Biblia en armonía con el Libro de Mormón, Doctrina y Convenios y la Perla de Gran Precio, destacando la Expiación de Cristo y las familias eternas.",
            fullHistoryEn = "Centers on 'likening all scriptures unto us' (1 Nephi 19:23), encouraging personal prayerful revelation, covenant service, and joyful Christ-centered home study ('Come, Follow Me').",
            fullHistoryEs = "Se centra en aplicar las Escrituras a la vida diaria (1 Nefi 19:23), promoviendo la oración personal, el servicio y el estudio familiar («Ven, sígueme»).",
            howToReadEn = "Read Bible passages side-by-side with parallel Book of Mormon testimonies of Jesus' love, forgiveness, and eternal hope.",
            howToReadEs = "Lee los pasajes bíblicos junto a testimonios paralelos del Libro de Mormón sobre el amor, el perdón y la esperanza eterna en Cristo."
        ),
        BibleInterpretationAuthorDossier(
            id = "lens_jw",
            lensEnumName = InterpretationLens.JEHOVAHS_WITNESS.name,
            titleEn = "Jehovah's Witnesses Kingdom-Centered Bible Study",
            titleEs = "Estudio Bíblico Centrado en el Reino (Testigos de Jehová)",
            eraAndOrigin = "Late 19th–21st Century • International Bible Students & Global Congregations",
            keyAuthorsAndFathersEn = "Early Bible Students movement (1870s–1910s), Watch Tower Bible research scholars (Insight on the Scriptures), and weekly congregation Bible study teachers worldwide.",
            keyAuthorsAndFathersEs = "Movimiento internacional de Estudiantes de la Biblia (desde 1870), investigadores de «Perspicacia para comprender las Escrituras» y maestros congregacionales en todo el mundo.",
            methodEn = "Lets the Bible interpret itself across all 66 books around one central theme: the sanctification of Jehovah's name (YHWH) and Christ Jesus' heavenly Kingdom restoring Paradise on earth.",
            methodEs = "Permite que la Biblia se interprete a sí misma en sus 66 libros en torno a un tema central: la santificación del nombre de Jehová y el Reino de Cristo restaurando el Paraíso en la tierra.",
            fullHistoryEn = "Emphasizes daily personal Bible reading, peaceful Christian neutrality, ethical family life, and joyful public sharing of Kingdom hope from Matthew 6:9–10 and Psalm 37:29.",
            fullHistoryEs = "Destaca la lectura bíblica diaria, la neutralidad pacífica, la ética familiar y compartir con alegría la esperanza del Reino (Mateo 6:9–10; Salmo 37:29).",
            howToReadEn = "Trace every passage's connection to God's Kingdom promise, Jehovah's loving qualities, and practical Christian love in action.",
            howToReadEs = "Relaciona cada pasaje con la promesa del Reino de Dios, las cualidades amorosas de Jehová y el amor cristiano práctico."
        ),

        // === 5 CLASSIC HERMENEUTICAL SCHOOLS ===
        BibleInterpretationAuthorDossier(
            id = "school_four_senses",
            lensEnumName = null,
            titleEn = "Classical Four Senses of Scripture (Quadriga)",
            titleEs = "Los Cuatro Sentidos Clásicos de la Escritura (Cuadriga)",
            eraAndOrigin = "4th–14th Century • John Cassian, St. Augustine & St. Thomas Aquinas",
            keyAuthorsAndFathersEn = "Origen of Alexandria, St. John Cassian (Conferences), St. Augustine of Hippo, St. Thomas Aquinas, and Nicholas of Lyra ('Littera gesta docet...').",
            keyAuthorsAndFathersEs = "Orígenes de Alejandría, San Juan Casiano, San Agustín de Hipona, Santo Tomás de Aquino y Nicolás de Lira.",
            methodEn = "1) Literal (what happened), 2) Allegorical/Christological (what to believe in Christ), 3) Moral/Tropological (how to live), 4) Anagogical (where we are headed in Heaven).",
            methodEs = "1) Literal (lo ocurrido), 2) Alegórico (qué creer en Cristo), 3) Moral (cómo vivir), 4) Anagógico (hacia la eternidad en el Cielo).",
            fullHistoryEn = "Classic example—Jerusalem: literally a historic city, allegorically the Church, morally the faithful soul, and anagogically the Heavenly City of God!",
            fullHistoryEs = "Ejemplo clásico — Jerusalén: literalmente la ciudad histórica, alegóricamente la Iglesia, moralmente el alma fiel y anagógicamente la Jerusalén Celestial.",
            howToReadEn = "Read any Bible story through all four windows to uncover both its historical roots and its eternal heavenly hope.",
            howToReadEs = "Lee cualquier relato bíblico a través de estas cuatro ventanas para descubrir sus raíces históricas y su esperanza eterna."
        ),
        BibleInterpretationAuthorDossier(
            id = "school_lectio_divina",
            lensEnumName = null,
            titleEn = "Lectio Divina (Sacred Monastic Reading)",
            titleEs = "Lectio Divina (Lectura Orante Monástica)",
            eraAndOrigin = "6th–12th Century • St. Benedict & Guigo II the Carthusian",
            keyAuthorsAndFathersEn = "St. Benedict of Nursia (Rule of St. Benedict, c. 530), St. Gregory the Great, and Guigo II the Carthusian ('The Ladder of Monks', c. 1150).",
            keyAuthorsAndFathersEs = "San Benito de Nursia (Regla, c. 530), San Gregorio Magno y Guigo II el Cartujo («La Escalera de los Monjes», c. 1150).",
            methodEn = "Four unhurried rungs: Lectio (Read), Meditatio (Ponder), Oratio (Pray in response), and Contemplatio (Rest silently in God's love).",
            methodEs = "Cuatro peldaños serenos: Lectio (Leer), Meditatio (Meditar), Oratio (Orar en respuesta) y Contemplatio (Descansar en silencio en el amor de Dios).",
            fullHistoryEn = "Practiced for 1,500 years in monasteries and today cherished by Catholics, Orthodox, Anglicans, and Protestants alike as a gentle heart-to-heart conversation with God.",
            fullHistoryEs = "Practicada durante 1,500 años en monasterios y hoy amada por católicos, ortodoxos y protestantes como diálogo de corazón a corazón con Dios.",
            howToReadEn = "Choose just 3–5 verses, read them slowly twice, notice one word that shimmers in your heart, and talk with God about it.",
            howToReadEs = "Elige solo 3 a 5 versículos, léelos despacio dos veces, nota una palabra que brille en tu corazón y conversa con Dios sobre ella."
        ),
        BibleInterpretationAuthorDossier(
            id = "school_jewish_pardes",
            lensEnumName = null,
            titleEn = "Jewish PaRDeS & Midrashic Heritage",
            titleEs = "Herencia Judía PaRDeS y Midrash",
            eraAndOrigin = "2nd Century BC – 13th Century AD • Jerusalem, Babylon, France & Spain",
            keyAuthorsAndFathersEn = "Hillel the Elder, Rabbi Akiva, Rashi (Rabbi Shlomo Yitzchaki, 1040–1105), Maimonides (Rambam), and Nachmanides (Ramban).",
            keyAuthorsAndFathersEs = "Hilel el Anciano, Rabí Akiva, Rashi (1040–1105), Maimónides (Rambam) y Najmánides (Ramban).",
            methodEn = "PaRDeS ('Orchard'): Peshat (plain text), Remez (hint/cross-connection), Derash (homiletic story/application), Sod (deep spiritual mystery).",
            methodEs = "PaRDeS («Jardín»): Peshat (sentido llano), Remez (alusión), Derash (enseñanza y relato) y Sod (misterio espiritual profundo).",
            fullHistoryEn = "Illuminates the very Jewish storytelling world in which Jesus taught His parables and quoted the Torah, Psalms, and Prophets!",
            fullHistoryEs = "Ilumina el mismo mundo narrativo judío en el que Jesús enseñó sus parábolas y citó la Torá, los Salmos y los Profetas.",
            howToReadEn = "Remember that 'Pardes' means orchard—Scripture has seventy shimmering faces of wisdom when read with humility and awe.",
            howToReadEs = "Recuerda que «Pardes» significa jardín: la Escritura tiene múltiples destellos de sabiduría al leerla con humildad y asombro."
        ),
        BibleInterpretationAuthorDossier(
            id = "school_kids_storybook",
            lensEnumName = null,
            titleEn = "Catechetical & Kids Storybook Wonder Method",
            titleEs = "Método Catequético e Infantil de Asombro",
            eraAndOrigin = "1st Century Galilee (Mark 10:14) – Modern Catechesis of the Good Shepherd",
            keyAuthorsAndFathersEn = "St. John Bosco, Maria Montessori & Sofia Cavalletti (Catechesis of the Good Shepherd), C. S. Lewis, and generations of parish & homeschool storytellers.",
            keyAuthorsAndFathersEs = "San Juan Bosco, María Montessori y Sofía Cavalletti (Catequesis del Buen Pastor), C. S. Lewis y generaciones de catequistas familiares.",
            methodEn = "Wonders aloud with children ('I wonder how the little boy felt sharing his five loaves?'), connecting Bible stories to everyday kindness, joy, and trust in God.",
            methodEs = "Se asombra junto a los niños («¿Cómo se sentiría el niño al compartir sus cinco panes?»), uniendo los relatos bíblicos a la bondad diaria y la confianza en Dios.",
            fullHistoryEn = "Follows Jesus' own teaching style of vivid stories—lost sheep, mustard seeds, birds of the air, and lilies of the field—accessible to the youngest hearts.",
            fullHistoryEs = "Sigue el propio estilo de Jesús con relatos vivos: ovejas perdidas, granos de mostaza, aves del cielo y lirios del campo al alcance de los más pequeños.",
            howToReadEn = "Read with expressive voices, ask open 'I wonder...' questions, and let children draw or act out the joyful scene!",
            howToReadEs = "Lee con voces expresivas, haz preguntas abiertas de asombro y deja que los niños dibujen o representen la escena."
        )
    )

    fun dossierForBibleTranslation(translation: BibleTranslation): BibleTranslationAuthorDossier =
        translationDossiers.first { it.translationEnumName == translation.name }

    fun dossierForInterpretationLens(lens: InterpretationLens): BibleInterpretationAuthorDossier =
        interpretationDossiers.first { it.lensEnumName == lens.name }

    /**
     * Resolves a detailed, historically accurate Authors & History dossier for ANY of the
     * 229 World Bible Editions in [OfflineWorldBiblesAndHistoryData].
     */
    fun resolveDossierForWorldEdition(edition: WorldBibleEdition): BibleTranslationAuthorDossier {
        val idLow = edition.id.lowercase()
        val codeLow = edition.code.lowercase()
        val nameLow = edition.name.lowercase()
        return when {
            codeLow == "kjv" || "king james" in nameLow || codeLow == "nkjv" || codeLow == "akjv" || codeLow == "kj21" ->
                translationDossiers.first { it.id == "kjv" }
            codeLow == "web" || "world english" in nameLow ->
                translationDossiers.first { it.id == "web" }
            codeLow == "asv" || "american standard" in nameLow && "new" !in nameLow ->
                translationDossiers.first { it.id == "asv" }
            codeLow == "dra" || codeLow == "drb" || "douay" in nameLow || "rheims" in nameLow ->
                translationDossiers.first { it.id == "dra" }
            codeLow == "bbe" || "basic english" in nameLow ->
                translationDossiers.first { it.id == "bbe" }
            codeLow == "ylt" || "young" in nameLow ->
                translationDossiers.first { it.id == "ylt" }
            "reina" in nameLow || "valera" in nameLow || codeLow.startsWith("rv") ->
                translationDossiers.first { it.id == "rvr1909" }
            codeLow == "vbl" || "biblia libre" in nameLow ->
                translationDossiers.first { it.id == "vbl" }
            "torres amat" in nameLow || codeLow == "ta" ->
                translationDossiers.first { it.id == "torres_amat" }
            "oso" in nameLow || "1569" in nameLow || codeLow == "se" ->
                translationDossiers.first { it.id == "se1569" }
            "sencilla" in nameLow || "dhh" in codeLow || "tla" in codeLow || "pdt" in codeLow ->
                translationDossiers.first { it.id == "sencilla" }
            "niv" in codeLow || "nvi" in codeLow || "international" in nameLow || "internacional" in nameLow ->
                translationDossiers.first { it.id == "niv" }
            "esv" in codeLow || "english standard" in nameLow ->
                translationDossiers.first { it.id == "esv" }
            "nasb" in codeLow || "lbla" in codeLow || "nbla" in codeLow || "américas" in nameLow ->
                translationDossiers.first { it.id == "nasb" }
            "nab" in codeLow || "new american" in nameLow ->
                translationDossiers.first { it.id == "nabre" }
            "rsv" in codeLow || "nrsv" in codeLow || "revised standard" in nameLow ->
                translationDossiers.first { it.id == "nrsv" }
            "jerusal" in nameLow || codeLow == "jb" || codeLow == "njb" || codeLow == "bj" ->
                translationDossiers.first { it.id == "jerusalem" }
            "nlt" in codeLow || "ntv" in codeLow || "living" in nameLow || "viviente" in nameLow ->
                translationDossiers.first { it.id == "nlt" }
            edition.group == WorldBibleGroup.LATIN || "vulgat" in nameLow ->
                translationDossiers.first { it.id == "vulgate" }
            edition.group == WorldBibleGroup.GREEK || "septuagint" in nameLow || "lxx" in codeLow ->
                translationDossiers.first { it.id == "septuagint" }
            edition.group == WorldBibleGroup.ARAMAIC || "peshitta" in nameLow ->
                translationDossiers.first { it.id == "peshitta" }
            edition.group == WorldBibleGroup.ETHIOPIAN || "ethiop" in nameLow || "ge'ez" in nameLow ->
                translationDossiers.first { it.id == "ethiopian_81" }
            edition.group == WorldBibleGroup.BOOK_OF_MORMON || "mormon" in nameLow || "nephi" in nameLow ->
                translationDossiers.first { it.id == "book_of_mormon" }
            "new world" in nameLow || "nuevo mundo" in nameLow || codeLow == "nwt" || codeLow == "tnm" ->
                translationDossiers.first { it.id == "nwt" }
            edition.group == WorldBibleGroup.GLOBAL_LANGUAGES ->
                translationDossiers.first { it.id == "global_heritage" }
            edition.style == TranslationStyleKind.CATHOLIC ->
                translationDossiers.first { it.id == "nabre" }
            edition.style == TranslationStyleKind.LITERAL ->
                translationDossiers.first { it.id == "nasb" }
            edition.style == TranslationStyleKind.CLASSIC ->
                if (edition.group == WorldBibleGroup.SPANISH) translationDossiers.first { it.id == "rvr1909" }
                else translationDossiers.first { it.id == "kjv" }
            edition.style == TranslationStyleKind.EASY ->
                if (edition.group == WorldBibleGroup.SPANISH) translationDossiers.first { it.id == "sencilla" }
                else translationDossiers.first { it.id == "nlt" }
            else ->
                if (edition.group == WorldBibleGroup.SPANISH || "es_" in idLow) translationDossiers.first { it.id == "vbl" }
                else translationDossiers.first { it.id == "web" }
        }
    }
}
