package com.example.data.offline

/**
 * Full-length offline Scripture chapters available for standalone reading and
 * multi-character voice narration with zero internet connection required.
 */
data class OfflineFullBibleChapter(
    val id: String,
    val bookEn: String,
    val bookEs: String,
    val chapterRef: String,
    val traditionTagEn: String,
    val traditionTagEs: String,
    val titleEn: String,
    val titleEs: String,
    val textEn: String,
    val textEs: String,
    val reflectionEn: String,
    val reflectionEs: String
)

object OfflineBibleChaptersAndExpansionData {

    /**
     * 24 additional offline World Bible editions (bringing total World Bibles to 120 offline editions).
     */
    val extraWorldEditions: List<WorldBibleEdition> = listOf(
        // Additional English editions (+10 unique historic & scholarly translations -> 65 English total)
        WorldBibleEdition(
            id = "en_tyndale_1526", code = "TYN", name = "William Tyndale New Testament (1526)",
            year = "1526", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "First printed English New Testament translated directly from Greek, shaping phrases still treasured across English Bibles.",
            noteEs = "Primer Nuevo Testamento impreso en inglés traducido directamente del griego en 1526.",
            beatitudesSample = "Blessed are the pover in sprete: for theirs is the kyngdome off heven. Blessed are the peacemakers.",
            psalm23Sample = "The Lorde is my shepeherde, I shall not wante. He feedeth me in a grene pasture.",
            john1Sample = "In the beginnynge was the worde, and the worde was with God: and the worde was God.",
            lordsPrayerSample = "O oure father which arte in heven, halowed be thy name. Let thy kyngdome come."
        ),
        WorldBibleEdition(
            id = "en_matthew_1537", code = "MATT", name = "Matthew's Bible (John Rogers 1537)",
            year = "1537", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "First complete English Bible combining Tyndale's Hebrew/Greek translation with Coverdale's poetic Old Testament.",
            noteEs = "Primera Biblia inglesa completa que unió la traducción de Tyndale con el Antiguo Testamento de Coverdale.",
            beatitudesSample = "Blessed are the poore in sprete: for theirs is the kyngdome of heven. Blessed are the meke.",
            psalm23Sample = "The Lorde is my shepherde, I can wante nothinge. He fedeth me in a grene pasture.",
            john1Sample = "In the begynnynge was the worde, and the worde was with God, and God was the worde.",
            lordsPrayerSample = "O oure father which arte in heven, halowed be thy name. Thy kyngdome come."
        ),
        WorldBibleEdition(
            id = "en_great_bible_1539", code = "GRT", name = "The Great Bible (1539 Parish Pulpit Folio)",
            year = "1539", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "First authorized public English Bible placed in parish churches so everyday families could gather and hear Scripture read aloud.",
            noteEs = "Primera Biblia inglesa autorizada para lectura pública en parroquias (1539).",
            beatitudesSample = "Blessed are the poore in spirite: for theirs is the kyngdome of heven.",
            psalm23Sample = "The Lord is my shepherd: therefore can I lack nothing. He shall feed me in a green pasture.",
            john1Sample = "In the begynnyng was the worde, and the worde was with God, and God was the worde.",
            lordsPrayerSample = "Our Father which art in heaven, hallowed be thy name. Thy kingdom come."
        ),
        WorldBibleEdition(
            id = "en_challoner_1752", code = "DRC", name = "Challoner Revision of Douay-Rheims (1752 Catholic)",
            year = "1752", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Bishop Richard Challoner's beloved 18th-century Catholic revision cherished across generations of English-speaking parishes.",
            noteEs = "Querida revisión católica del obispo Richard Challoner (1752) muy amada durante siglos.",
            beatitudesSample = "Blessed are the poor in spirit: for theirs is the kingdom of heaven. Blessed are the meek.",
            psalm23Sample = "The Lord ruleth me: and I shall want nothing. He hath set me in a place of pasture.",
            john1Sample = "In the beginning was the Word, and the Word was with God, and the Word was God.",
            lordsPrayerSample = "Our Father who art in heaven, hallowed be thy name. Thy kingdom come."
        ),
        WorldBibleEdition(
            id = "en_wesley_1755", code = "WES", name = "John Wesley's Explanatory New Testament (1755)",
            year = "1755", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "Warm devotional 18th-century translation and study notes emphasizing joyful grace and practical compassion for the poor.",
            noteEs = "Traducción devocional de 1755 centrada en la gracia alegre y la compasión práctica hacia los pobres.",
            beatitudesSample = "Happy are the poor in spirit: for theirs is the kingdom of heaven. Happy are the peacemakers.",
            psalm23Sample = "The Lord is my shepherd; I shall not want. He leadeth me beside the still waters.",
            john1Sample = "In the beginning existed the Word, and the Word was with God, and the Word was God.",
            lordsPrayerSample = "Our Father, who art in heaven, hallowed be thy name; thy kingdom come."
        ),
        WorldBibleEdition(
            id = "en_brenton_lxx", code = "LXX-EN", name = "Brenton's English Septuagint (1844 Greek OT)",
            year = "1844", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.LITERAL,
            noteEn = "Classic public-domain English translation of the ancient Greek Septuagint Old Testament quoted by the Apostles.",
            noteEs = "Traducción clásica al inglés de la antigua Septuaginta griega citada por los Apóstoles.",
            beatitudesSample = "Psalm 1:1 (LXX) — Blessed is the man who has not walked in the counsel of the ungodly.",
            psalm23Sample = "The Lord tends me as a shepherd, and I shall want nothing. In a place of green grass, there He has made me dwell.",
            john1Sample = "Wisdom 7:26 — For she is the brightness of the everlasting light, the unspotted mirror of the power of God.",
            lordsPrayerSample = "Psalm 51:10 — Create in me a clean heart, O God, and renew a right spirit within me."
        ),
        WorldBibleEdition(
            id = "en_rotherham_1902", code = "EBR", name = "Rotherham's Emphasized Bible (1902)",
            year = "1902", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.LITERAL,
            noteEn = "Scholarly English translation highlighting original Hebrew and Greek rhythmic emphasis for expressive reading aloud.",
            noteEs = "Traducción erudita que resalta los énfasis rítmicos del hebreo y griego original para lectura en voz alta.",
            beatitudesSample = "Happy the destitute in spirit! because theirs is the kingdom of the heavens.",
            psalm23Sample = "The Lord is my shepherd, I shall not want: in pastures of tender grass He causeth me to lie down.",
            john1Sample = "In the beginning was the Word, and the Word was with God, and the Word was God.",
            lordsPrayerSample = "Our Father who art in the heavens, hallowed be thy name, come thy kingdom."
        ),
        WorldBibleEdition(
            id = "en_lamsa_1933", code = "LAMSA", name = "Lamsa English Translation from Aramaic Peshitta",
            year = "1933", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.BALANCED,
            noteEn = "Translated directly from ancient Syriac Aramaic by George Lamsa, illuminating Middle Eastern idioms spoken in Jesus's day.",
            noteEs = "Traducida directamente del arameo siríaco Peshitta, iluminando las expresiones orientales del tiempo de Jesús.",
            beatitudesSample = "Blessed are the poor in spirit, for theirs is the kingdom of heaven. Blessed are the peacemakers.",
            psalm23Sample = "The Lord is my shepherd; I shall not want. He makes me to lie down in green pastures.",
            john1Sample = "The Word was in the beginning, and that very Word was with God, and God was that Word.",
            lordsPrayerSample = "Our Father in heaven, hallowed be thy name. Thy kingdom come; thy will be done."
        ),
        WorldBibleEdition(
            id = "en_rnjb", code = "RNJB", name = "Revised New Jerusalem Bible",
            year = "2019", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Contemporary liturgical Catholic revision prioritizing rhythmic proclamation and clear, accurate notes.",
            noteEs = "Revisión litúrgica católica contemporánea diseñada para proclamación clara y fiel.",
            beatitudesSample = "Blessed are the poor in spirit: the kingdom of heaven is theirs. Blessed are the peacemakers.",
            psalm23Sample = "The Lord is my shepherd, I lack nothing. In lush green meadows he gives me rest.",
            john1Sample = "In the beginning was the Word: the Word was with God and the Word was God.",
            lordsPrayerSample = "Our Father in heaven, may your name be held holy, your kingdom come."
        ),
        WorldBibleEdition(
            id = "en_esv_ce", code = "ESV-CE", name = "English Standard Version — Catholic Edition (73 Books)",
            year = "2018", group = WorldBibleGroup.ENGLISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Complete 73-book Catholic edition pairing ESV's word-for-word clarity with the Deuterocanonical books.",
            noteEs = "Edición católica completa de 73 libros que une la precisión literal de la ESV con los libros deuterocanónicos.",
            beatitudesSample = "Blessed are the poor in spirit, for theirs is the kingdom of heaven. Blessed are the pure in heart.",
            psalm23Sample = "The Lord is my shepherd; I shall not want. He makes me lie down in green pastures.",
            john1Sample = "In the beginning was the Word, and the Word was with God, and the Word was God.",
            lordsPrayerSample = "Our Father in heaven, hallowed be your name. Your kingdom come, your will be done."
        ),

        // Additional Spanish editions (+6 unique -> 38 Spanish total)
        WorldBibleEdition(
            id = "es_cantera_iglesias", code = "CI", name = "Sagrada Biblia Cantera–Iglesias (Crítica Española)",
            year = "1975", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Renowned Spanish Catholic scholarly translation from Hebrew, Aramaic, and Greek with rich literary fidelity.",
            noteEs = "Reconocida traducción católica española directa del hebreo, arameo y griego con gran precisión filológica.",
            beatitudesSample = "Dichosos los pobres de espíritu, porque de ellos es el Reino de los cielos. Dichosos los misericordiosos.",
            psalm23Sample = "El Señor es mi pastor, nada me falta; en verdes praderas me hace recostar.",
            john1Sample = "En el principio existía el Verbo, y el Verbo estaba junto a Dios, y el Verbo era Dios.",
            lordsPrayerSample = "Padre nuestro que estás en los cielos, santificado sea tu nombre; venga tu Reino."
        ),
        WorldBibleEdition(
            id = "es_biblia_pueblo_dios", code = "LPD", name = "El Libro del Pueblo de Dios (Biblia de Argentina)",
            year = "1981", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Warm Latin American Catholic translation cherished across Argentina, Uruguay, and the Vatican website.",
            noteEs = "Cálida traducción católica latinoamericana utilizada en el sitio oficial del Vaticano y muy amada en Hispanoamérica.",
            beatitudesSample = "Felices los que tienen alma de pobres, porque a ellos les pertenece el Reino de los Cielos.",
            psalm23Sample = "El Señor es mi pastor, nada me puede faltar. Él me hace descansar en verdes praderas.",
            john1Sample = "Al principio existía la Palabra, y la Palabra estaba junto a Dios, y la Palabra era Dios.",
            lordsPrayerSample = "Padre nuestro que estás en el cielo, santificado sea tu Nombre, que venga tu Reino."
        ),
        WorldBibleEdition(
            id = "es_biblia_peregrino", code = "BP", name = "Biblia del Peregrino (Luis Alonso Schökel)",
            year = "1993", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.CATHOLIC,
            noteEn = "Poetic Spanish Catholic translation celebrated for capturing the rhythm and musicality of the Hebrew Psalms.",
            noteEs = "Traducción católica poética célebre por reflejar el ritmo y la musicalidad original de los Salmos y Profetas.",
            beatitudesSample = "Dichosos los pobres en el espíritu, porque de ellos es el reinado de Dios. Dichosos los que trabajan por la paz.",
            psalm23Sample = "El Señor es mi pastor, nada me falta: en verdes praderas me hace recostar, me conduce hacia fuentes tranquilas.",
            john1Sample = "Al principio existía la Palabra, y la Palabra estaba junto a Dios, y la Palabra era Dios.",
            lordsPrayerSample = "Padre nuestro del cielo, santificado sea tu nombre, venga tu reino."
        ),
        WorldBibleEdition(
            id = "es_casa_biblia", code = "BLP", name = "La Palabra / Biblia de La Casa de la Biblia",
            year = "1992–2010", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.BALANCED,
            noteEn = "Clear interconfessional Spanish Bible crafted for vibrant family reading, youth groups, and pastoral study.",
            noteEs = "Traducción española clara y actual preparada por La Casa de la Biblia para lectura familiar y pastoral.",
            beatitudesSample = "Felices los que eligen ser pobres, porque el reino de los cielos les pertenece. Felices los compasivos.",
            psalm23Sample = "El Señor es mi pastor, nada me falta. En prados de hierba fresca me hace descansar.",
            john1Sample = "En el principio existía la Palabra; la Palabra estaba junto a Dios, y la Palabra era Dios.",
            lordsPrayerSample = "Padre nuestro que estás en el cielo, santificado sea tu nombre; venga tu reino."
        ),
        WorldBibleEdition(
            id = "es_ferrara_1553", code = "FERR", name = "Biblia de Ferrara (1553 Ladino / Español Antiguo)",
            year = "1553", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "Historic 1553 Ladino-Spanish Old Testament translation bridging medieval Sephardic heritage and Golden Age Spanish.",
            noteEs = "Histórica traducción de 1553 al español antiguo sefardí, tesoro lingüístico del Siglo de Oro.",
            beatitudesSample = "Salmo 1:1 — Bienaventurado el varón que no anduvo en consejo de malos, sino que en la ley del Señor está su voluntad.",
            psalm23Sample = "El Señor es mi pastor, no menguaré; en prados de hierba me hará yacer, sobre aguas de holganzas me guiará.",
            john1Sample = "Génesis 1:1 — En principio crió Dios a los cielos y a la tierra, y dijo Dios: Sea luz, y fue luz.",
            lordsPrayerSample = "Salmo 121:1–2 — Alzaré mis ojos a los montes, de donde vendrá mi ayuda; mi ayuda es del Señor."
        ),
        WorldBibleEdition(
            id = "es_alfonsina_1280", code = "ALF", name = "Biblia Alfonsina (1280 — Primera Biblia en Castellano)",
            year = "1280", group = WorldBibleGroup.SPANISH, style = TranslationStyleKind.CLASSIC,
            noteEn = "The earliest translation of the Bible into Castilian Spanish, commissioned by King Alfonso X the Wise in Toledo.",
            noteEs = "La traducción más antigua de la Biblia al castellano, impulsada en Toledo por el rey Alfonso X el Sabio en 1280.",
            beatitudesSample = "Bienaventurados los pobres de espíritu, ca de ellos es el regno de los cielos.",
            psalm23Sample = "El Señor me gobierna e nada non me menguará; en lugar de verde pastura allí me puso.",
            john1Sample = "En el comienzo era la Palabra, e la Palabra era cerca de Dios, e Dios era la Palabra.",
            lordsPrayerSample = "Padre nuestro que eres en los cielos, santificado sea el tu nombre, venga el tu regno."
        ),

        // Additional Ancient Languages, Ethiopian & LDS (+8)
        WorldBibleEdition(
            id = "arc_galilean_targum", code = "TARGUM", name = "Galilean Aramaic & Targum Onkelos Heritage",
            year = "1st–3rd Century AD", group = WorldBibleGroup.ARAMAIC, style = TranslationStyleKind.ANCIENT,
            noteEn = "Preserves the everyday Aramaic idiom spoken in first-century Galilee by Jesus, Mary, Joseph, and the Apostles.",
            noteEs = "Conserva el arameo galileo cotidiano hablado en el siglo I por Jesús, María, José y los Apóstoles.",
            originalScriptLine = "אבא דבשמיא יתקדש שמך • שלמא עמכון",
            transliterationLine = "Abba di-vishmaya yitqaddash shemakh • Shlama amkhon (Father in heaven, hallowed be Your name • Peace be with you)",
            beatitudesSample = "Tuvayhon l-meskine b-rucha — Blessed and joyful are the humble in spirit, for theirs is the Kingdom of Heaven.",
            psalm23Sample = "Marya ra'ya dili w-medem la nehser li — The Lord is my shepherd and I shall lack nothing.",
            john1Sample = "B-reshit itawhi hwa Melta — In the beginning was the Living Word (Miltha/Memra), and the Word was with God.",
            lordsPrayerSample = "Abun d-vishmaya, netqaddash shmakh, tete malkutakh (Our Father in heaven, hallowed be Your name, Your kingdom come)."
        ),
        WorldBibleEdition(
            id = "arc_harklean_syriac", code = "SYR-H", name = "Syriac Harklean & Curetonian Gospels",
            year = "4th–7th Century AD", group = WorldBibleGroup.ARAMAIC, style = TranslationStyleKind.ANCIENT,
            noteEn = "Ancient Eastern Aramaic (Syriac) Gospel manuscripts copied in monastic scriptoria from Edessa to Mesopotamia.",
            noteEs = "Antiguos manuscritos siríacos de los Evangelios copiados en monasterios desde Edesa hasta Mesopotamia.",
            originalScriptLine = "ܛܘܒܝܗܘܢ ܠܥܒܕܝ ܫܠܡܐ",
            transliterationLine = "Tuvayhon l-avday shlama (Blessed are the peacemakers — Syriac)",
            beatitudesSample = "Blessed are the makers of peace (shlama), for they shall be called sons and daughters of God.",
            psalm23Sample = "The Lord shepherds me beside quiet waters and restores my soul in his mercy.",
            john1Sample = "The Light shines in the darkness, and the darkness has never overcome it.",
            lordsPrayerSample = "Give us this day the bread of our need, and forgive our debts as we forgive one another."
        ),
        WorldBibleEdition(
            id = "grk_sinaiticus_text", code = "SINAITICUS", name = "Codex Sinaiticus Koine Greek Edition (c. 350 AD)",
            year = "c. 350 AD", group = WorldBibleGroup.GREEK, style = TranslationStyleKind.ANCIENT,
            noteEn = "The oldest surviving complete Greek New Testament manuscript, preserved for 1,500 years at St. Catherine's Monastery on Mt. Sinai.",
            noteEs = "El manuscrito completo más antiguo del Nuevo Testamento en griego, conservado 1,500 años en el Monte Sinaí.",
            originalScriptLine = "ΕΓΩ ΕΙΜΙ ΤΟ ΦΩΣ ΤΟΥ ΚΟΣΜΟΥ",
            transliterationLine = "Ego eimi to phos tou kosmou (I am the light of the world — Uncial Greek)",
            beatitudesSample = "Μακάριοι οἱ ἐλεήμονες, ὅτι αὐτοὶ ἐλεηθήσονται — Blessed are the merciful, for they shall receive mercy.",
            psalm23Sample = "Κύριος ποιμαίνει με καὶ οὐδέν με ὑστερήσει — The Lord shepherds me and I shall lack nothing.",
            john1Sample = "Ἐν ἀρχῇ ἦν ὁ λόγος, καὶ ὁ λόγος ἦν πρὸς τὸν θεόν, καὶ θεὸς ἦν ὁ λόγος.",
            lordsPrayerSample = "Πάτερ ἡμῶν ὁ ἐν τοῖς οὐρανοῖς, ἁγιασθήτω τὸ ὄνομά σου."
        ),
        WorldBibleEdition(
            id = "grk_vaticanus_text", code = "VATICANUS", name = "Codex Vaticanus Greek Bible (4th Century AD)",
            year = "c. 325 AD", group = WorldBibleGroup.GREEK, style = TranslationStyleKind.ANCIENT,
            noteEn = "Treasured 4th-century vellum codex in the Vatican Library uniting the Greek Septuagint Old Testament and New Testament.",
            noteEs = "Preciado códice en pergamino del siglo IV en la Biblioteca Vaticana con la Septuaginta y el Nuevo Testamento.",
            originalScriptLine = "Ο ΘΕΟΣ ΑΓΑΠΗ ΕΣΤΙΝ",
            transliterationLine = "Ho Theos agape estin (God is love — 1 John 4:8, Koine Greek)",
            beatitudesSample = "Μακάριοι οἱ καθαροὶ τῇ καρδίᾳ — Blessed are the pure in heart, for they shall see God.",
            psalm23Sample = "Εἰς τόπον χλόης ἐκεῖ με κατεσκήνωσεν — In a green pasture there He has made me dwell.",
            john1Sample = "Καὶ ὁ λόγος σὰρξ ἐγένετο καὶ ἐσκήνωσεν ἐν ἡμῖν — And the Word became flesh and dwelt among us.",
            lordsPrayerSample = "Τὸν ἄρτον ἡμῶν τὸν ἐπιούσιον δὸς ἡμῖν σήμερον — Give us today our daily bread."
        ),
        WorldBibleEdition(
            id = "lat_vetus_latina", code = "VETUS", name = "Vetus Latina (Old Latin Pre-Vulgate Bible)",
            year = "2nd–4th Century AD", group = WorldBibleGroup.LATIN, style = TranslationStyleKind.ANCIENT,
            noteEn = "The earliest Latin Scriptures prayed by St. Augustine, St. Monica, St. Perpetua, and early North African Christians.",
            noteEs = "Las primeras Escrituras latinas rezadas por San Agustín, Santa Mónica y Santa Perpetua en el norte de África.",
            originalScriptLine = "Pax vobis; nolite timere, ego sum.",
            transliterationLine = "Peace be with you; do not be afraid, it is I (Old Latin Gospels).",
            beatitudesSample = "Beati pacifici, quoniam filii Dei vocabuntur — Blessed are the peacemakers, for they shall be called children of God.",
            psalm23Sample = "Dominus pascit me et nihil mihi deerit; in loco pascuae ibi me collocavit.",
            john1Sample = "In principio erat Verbum, et Verbum erat apud Deum, et Deus erat Verbum.",
            lordsPrayerSample = "Pater noster qui es in caelis, sanctificetur nomen tuum, adveniat regnum tuum."
        ),
        WorldBibleEdition(
            id = "eth_amharic_81", code = "AMH-81", name = "Ethiopian Amharic 81-Book Bible (Haile Selassie Heritage)",
            year = "1962 (Ge'ez & Amharic Canon)", group = WorldBibleGroup.ETHIOPIAN, style = TranslationStyleKind.ETHIOPIAN,
            noteEn = "Modern Amharic translation of Ethiopia's complete 81-book Tewahedo canon including 1 Enoch, Jubilees, and Meqabyan.",
            noteEs = "Traducción moderna en amárico del canon etíope completo de 81 libros incluyendo 1 Enoc, Jubileos y Meqabyan.",
            originalScriptLine = "እግዚአብሔር ፍቅር ነው ።",
            transliterationLine = "Egziabher fiqir new (God is love — Amharic, 1 John 4:8)",
            beatitudesSample = "በመንፈስ ድሆች የሆኑ ብፁዓን ናቸው — Blessed are the humble in spirit, for theirs is the Kingdom of Heaven.",
            psalm23Sample = "እግዚአብሔር እረኛዬ ነው፥ የሚያሳጣኝም የለም — The Lord is my shepherd; I shall not want.",
            john1Sample = "በመጀመሪያው ቃል ነበረ — In the beginning was the Word, and the Word was with God.",
            lordsPrayerSample = "በሰማያት የምትኖር አባታችን ሆይ ስምህ ይቀደስ — Our Father who art in heaven, hallowed be Your name."
        ),
        WorldBibleEdition(
            id = "eth_garima_gospels", code = "GARIMA", name = "Abba Garima Illustrated Ge'ez Gospels (c. 390–660 AD)",
            year = "c. 390–660 AD", group = WorldBibleGroup.ETHIOPIAN, style = TranslationStyleKind.ETHIOPIAN,
            noteEn = "World's oldest surviving illuminated Christian Gospel book, treasured in the mountains of Tigray, Ethiopia.",
            noteEs = "El manuscrito iluminado de los Evangelios más antiguo que existe en el mundo, conservado en Etiopía.",
            originalScriptLine = "ሰላም ለክሙ ።",
            transliterationLine = "Selam lekimu (Peace be unto you — Ancient Ge'ez Gospels)",
            beatitudesSample = "Blessed are the merciful, for mercy shall embrace them in heaven and on earth.",
            psalm23Sample = "The Good Shepherd knows every sheep by name and walks ahead of the flock in peace.",
            john1Sample = "In Him was life, and that life was the light of all humanity shining brightly.",
            lordsPrayerSample = "Lead us in peace and deliver us from every evil, for Yours is the glory forever."
        ),
        WorldBibleEdition(
            id = "lds_pearl_dc_companion", code = "LDS-STUDY", name = "Latter-day Saint Quad Companion (Bible + Book of Mormon Cross-Refs)",
            year = "1830–Present", group = WorldBibleGroup.BOOK_OF_MORMON, style = TranslationStyleKind.LDS,
            noteEn = "Cross-referenced study edition harmonizing Old & New Testament promises with The Book of Mormon's witness of Christ's charity.",
            noteEs = "Edición de estudio que armoniza el Antiguo y Nuevo Testamento con el testimonio de caridad de Cristo en el Libro de Mormón.",
            beatitudesSample = "Moroni 7:45–47 — 'Charity suffereth long, and is kind... charity is the pure love of Christ, and it endureth forever.'",
            psalm23Sample = "2 Nephi 2:25 — 'Adam fell that men might be; and men are, that they might have joy.'",
            john1Sample = "3 Nephi 11:14 — 'Arise and come forth unto me, that ye may know that I am the God of Israel and the God of the whole earth.'",
            lordsPrayerSample = "Alma 37:37 — 'Counsel with the Lord in all thy doings, and he will direct thee for good.'"
        )
    )

    /**
     * 16 Full-Length Offline Scripture Chapters ready for standalone reading and
     * multi-character spoken narration without any internet connection.
     */
    val offlineFullBibleChapters: List<OfflineFullBibleChapter> = listOf(
        OfflineFullBibleChapter(
            id = "ch_genesis_1",
            bookEn = "Genesis", bookEs = "Génesis", chapterRef = "Genesis 1:1–31",
            traditionTagEn = "Old Testament • Creation", traditionTagEs = "Antiguo Testamento • Creación",
            titleEn = "The Song of Creation: Light, Oceans, Life & Human Dignity",
            titleEs = "El Canto de la Creación: Luz, Mares, Vida y Dignidad Humana",
            textEn = "In the beginning God created the heavens and the earth. The earth was formless and void, and darkness hovered over the deep while the Spirit of God moved gently over the waters. Then God said: \"Let there be light!\" And light broke across the cosmos, and God saw that the light was good.\n\nOn the second and third days God arched the bright sky above the seas, gathered the waters into shining oceans, and clothed the dry land with green meadows, olive groves, wildflowers, and fruit-bearing trees. On the fourth day God set the golden sun to warm the day, the silver moon to watch the night, and countless stars across the velvet sky.\n\nOn the fifth and sixth days God filled the oceans with whales and shimmering schools of fish, lifted songbirds and eagles across the clouds, and blessed the earth with every gentle creature of forest, savannah, and meadow. Finally God said: \"Let us make humanity in our own image and likeness, to care tenderly for the fish of the sea, the birds of the air, and every living creature upon the earth.\" God beheld everything that He had made—every child, every mountain, every leaf—and saw that it was very good. And on the seventh day God blessed the Sabbath with quiet rest and joy.",
            textEs = "En el principio creó Dios los cielos y la tierra. La tierra estaba sin forma y vacía, y el Espíritu de Dios se movía suavemente sobre las aguas. Entonces Dios dijo: «¡Haya luz!». Y la luz resplandeció, y vio Dios que la luz era buena.\n\nLuego extendió el firmamento celeste, reunió las aguas en mares luminosos y vistió la tierra seca de praderas verdes, flores y árboles frutales. Puso el sol dorado para iluminar el día, la luna plateada y un sinfín de estrellas en la noche.\n\nLlenó los océanos de ballenas y peces, los cielos de aves cantoras y los campos de animales de toda especie. Por último dijo Dios: «Hagamos al ser humano a nuestra imagen y semejanza, para cuidar con amor toda la creación». Vio Dios cuanto había hecho y comprobó que era muy bueno, y bendijo el séptimo día con descanso y alegría.",
            reflectionEn = "Every person on Earth bears God's sacred image, and caring gently for creation is our very first vocation.",
            reflectionEs = "Cada ser humano lleva la imagen sagrada de Dios, y cuidar con ternura la naturaleza es nuestra primera vocación."
        ),
        OfflineFullBibleChapter(
            id = "ch_exodus_14_15",
            bookEn = "Exodus", bookEs = "Éxodo", chapterRef = "Exodus 14:13–31 • 15:1–21",
            traditionTagEn = "Old Testament • Deliverance", traditionTagEs = "Antiguo Testamento • Liberación",
            titleEn = "Crossing the Red Sea & Miriam's Song of Freedom",
            titleEs = "El Paso del Mar Rojo y el Canto de Libertad de María",
            textEn = "Trapped between rushing chariots behind them and the dark waves of the Red Sea ahead, the weary families of Israel trembled in fear. Moses lifted his staff and called out calmly: \"Do not be afraid! Stand firm and watch the deliverance the Lord will accomplish for you today—the Lord will fight for you; you need only be still.\"\n\nAll night long a strong east wind swept across the water until the sea divided into two towering crystalline walls with a dry pathway running straight between them. Men, women, elders, and little children walked safely across the seabed while a glowing pillar of cloud and fire guarded them through the night.\n\nWhen dawn broke on the far shore, Moses and the people lifted a triumphant hymn: \"The Lord is my strength and my song, and He has become my salvation!\" Then the prophetess Miriam picked up her tambourine, and all the women danced with joy singing: \"Sing to the Lord, for He has triumphed gloriously and set the captives free!\"",
            textEs = "Atrapados entre los carros enemigos y las olas del Mar Rojo, las familias de Israel sintieron miedo. Moisés alzó su cayado y dijo con calma: «¡No teman! Permanezcan firmes y vean la salvación que el Señor obrará hoy; el Señor luchará por ustedes, solo guarden paz».\n\nToda la noche un fuerte viento abrió las aguas en dos murallas luminosas dejando un camino seco por donde familias y niños cruzaron a salvo. Al amanecer en la otra orilla, Moisés y la profetisa María con su pandero cantaron con júbilo: «¡El Señor es mi fuerza y mi canto, Él ha sido mi salvación!».",
            reflectionEn = "Even when every human path looks blocked, God knows how to open a dry road straight through impossible waters.",
            reflectionEs = "Incluso cuando todo camino parece cerrado, Dios sabe abrir paso seguro a través de las aguas más difíciles."
        ),
        OfflineFullBibleChapter(
            id = "ch_psalm_23",
            bookEn = "Psalms", bookEs = "Salmos", chapterRef = "Psalm 23:1–6",
            traditionTagEn = "Psalms • Comfort", traditionTagEs = "Salmos • Consuelo",
            titleEn = "The Lord Is My Shepherd (Complete Psalm)",
            titleEs = "El Señor Es Mi Pastor (Salmo Completo)",
            textEn = "The Lord is my shepherd; I shall not want. He makes me lie down in green pastures; He leads me beside still, refreshing waters. He restores my weary soul and guides me along right pathways for the sake of His loving name.\n\nEven though I walk through the darkest valley of shadow, I will fear no evil—for You are right beside me; Your rod and Your shepherd's staff comfort and protect me.\n\nYou prepare a warm welcome table before me even in the midst of hardship; You anoint my head with soothing oil, and my cup overflows with grace. Surely goodness and steadfast mercy shall follow me all the days of my life, and I shall dwell in the house of the Lord forever.",
            textEs = "El Señor es mi pastor, nada me falta. En verdes praderas me hace recostar; me conduce hacia fuentes tranquilas y repara mis fuerzas. Me guía por el sendero justo por el honor de su nombre.\n\nAunque camine por cañadas oscuras, nada temo, porque tú vas conmigo: tu vara y tu cayado me sosiegan.\n\nPreparas una mesa ante mí frente a toda dificultad; unges mi cabeza con perfume y mi copa rebosa. Tu bondad y tu misericordia me acompañan todos los días de mi vida, y habitaré en la casa del Señor por años sin término.",
            reflectionEn = "Notice how the Psalm shifts from talking about God ('He leads me') to talking directly to God ('You are with me') when the valley grows dark.",
            reflectionEs = "Observa cómo en el valle oscuro el salmista ya no habla de Dios en tercera persona, sino directamente a Él: 'Tú vas conmigo'."
        ),
        OfflineFullBibleChapter(
            id = "ch_psalm_91",
            bookEn = "Psalms", bookEs = "Salmos", chapterRef = "Psalm 91:1–16",
            traditionTagEn = "Psalms • Protection & Anxiety Relief", traditionTagEs = "Salmos • Protección y Calma",
            titleEn = "Shelter Under the Wings of the Most High",
            titleEs = "Refugio Bajo las Alas del Altísimo",
            textEn = "Whoever dwells in the shelter of the Most High rests peacefully in the shadow of the Almighty. I will say to the Lord: \"You are my refuge and my fortress, my God in whom I trust!\"\n\nHe will cover you tenderly with His feathers, and under His wings you will find safe refuge; His faithfulness is a shield and buckler. You need not fear the terrors of the night nor the arrows that fly by day.\n\nFor He will command His angels concerning you to guard you in all your ways; on their hands they will lift you up so you will not strike your foot against a stone. Because you hold fast to Me in love, says the Lord: \"I will deliver you, I will answer whenever you call, I will be with you in trouble, and I will satisfy you with peace.\"",
            textEs = "Tú que habitas al amparo del Altísimo y vives a la sombra del Omnipotente, di al Señor: «Refugio mío, alcázar mío, Dios mío, confío en ti».\n\nTe cubrirá con sus plumas, bajo sus alas te refugiarás; no temerás el espanto nocturno ni la flecha que vuela de día.\n\nPorque a sus ángeles ha dado órdenes para que te guarden en tus caminos; te llevarán en sus palmas para que tu pie no tropiece en la piedra. Dice el Señor: «Se puso junto a mí, lo libraré; cuando me invoque lo escucharé, con él estaré en la tribulación y lo llenaré de paz».",
            reflectionEn = "A cherished night prayer for calming anxiety, nightmares, and fear—reminding us we are guarded by angels.",
            reflectionEs = "Una oración nocturna muy querida para calmar la ansiedad y el miedo, recordándonos el cuidado de los ángeles."
        ),
        OfflineFullBibleChapter(
            id = "ch_psalm_139",
            bookEn = "Psalms", bookEs = "Salmos", chapterRef = "Psalm 139:1–18, 23–24",
            traditionTagEn = "Psalms • Self-Worth & Belonging", traditionTagEs = "Salmos • Dignidad Personal",
            titleEn = "Wonderfully Made & Never Alone",
            titleEs = "Creado Maravillosamente y Nunca Solo",
            textEn = "O Lord, You have searched me and known me completely! You know when I sit down and when I rise up; You understand my thoughts from afar and trace every step along my road.\n\nWhere could I ever go away from Your Spirit? If I ascend to the stars of heaven, You are there; if I make my bed in the deepest depths, You are there; if I fly on the wings of the morning to the farthest ocean shore, even there Your hand will guide me and Your right hand will hold me fast. Even darkness is not dark to You—the night shines as bright as the day!\n\nFor You knit me together tenderly in my mother's womb. I praise You, for I am fearfully and wonderfully made! How precious to me are Your thoughts, O God—they outnumber the grains of sand by the sea. Search me, O God, know my anxious thoughts, and lead me in the everlasting way of love.",
            textEs = "Señor, tú me sondeas y me conoces; me conoces cuando me siento o me levanto, de lejos penetras mis pensamientos.\n\n¿Adónde iré lejos de tu aliento? Si escalo el cielo, allí estás tú; si vuelo con las alas de la aurora hasta el confín del mar, también allí me alcanzará tu mano y me sostendrá tu derecha. Ni la tiniebla es oscura para ti, y la noche brilla como el día.\n\nTú me tejiste en el seno materno. Te doy gracias porque me has escogido portentosamente y tus obras son admirables. Examíname, oh Dios, calma mis inquietudes y guíame por el camino eterno.",
            reflectionEn = "When loneliness or self-doubt whispers that you don't matter, Psalm 139 affirms you are known, treasured, and wonderfully crafted.",
            reflectionEs = "Cuando la soledad o la duda hieren el corazón, el Salmo 139 reafirma que eres conocido, valioso y creado con amor."
        ),
        OfflineFullBibleChapter(
            id = "ch_proverbs_3",
            bookEn = "Proverbs", bookEs = "Proverbios", chapterRef = "Proverbs 3:1–18",
            traditionTagEn = "Wisdom • Guidance & Peace", traditionTagEs = "Sabiduría • Guía y Paz",
            titleEn = "Trust in the Lord With All Your Heart",
            titleEs = "Confía en el Señor de Todo Corazón",
            textEn = "My child, do not forget my teaching, but keep my commandments in your heart—for they will add length of days, years of life, and abundant peace to you. Let steadfast love and faithfulness never leave you; bind them gently around your neck and write them upon the tablet of your heart.\n\nTrust in the Lord with all your heart, and do not lean solely on your own anxious understanding. In all your ways acknowledge Him, and He will make your paths straight.\n\nBlessed is the one who finds wisdom and gains understanding! She is more precious than rubies, and nothing you could desire compares with her. Her ways are ways of pleasantness, and all her paths are peace. She is a tree of life to everyone who embraces her.",
            textEs = "Hijo mío, no olvides mis enseñanzas y guarda en tu corazón mis consejos, porque te darán largos días y abundante paz. Que la bondad y la fidelidad nunca te abandonen; escríbelas en la tabla de tu corazón.\n\nConfía en el Señor de todo corazón y no te apoyes solo en tu propia inquietud; reconócelo en todos tus caminos y Él allanará tus senderos.\n\nDichoso quien halla la sabiduría: vale más que las piedras preciosas; sus caminos son caminos amables y todas sus sendas son de paz; es árbol de vida para quien la abraza.",
            reflectionEn = "Wisdom is never cold or harsh—Scripture describes her pathways as kindness, straightness, and peace.",
            reflectionEs = "La sabiduría bíblica nunca es fría ni dura: sus caminos son siempre amabilidad, claridad y paz."
        ),
        OfflineFullBibleChapter(
            id = "ch_isaiah_40",
            bookEn = "Isaiah", bookEs = "Isaías", chapterRef = "Isaiah 40:1–11, 28–31",
            traditionTagEn = "Prophets • Renewal & Healing", traditionTagEs = "Profetas • Renovación y Consuelo",
            titleEn = "Comfort My People & Soaring on Eagles' Wings",
            titleEs = "Consuelen a Mi Pueblo y Alas como de Águilas",
            textEn = "\"Comfort, O comfort my people,\" says your God. \"Speak tenderly to Jerusalem, and cry to her that her hard season has ended!\" A voice rings out in the wilderness: \"Prepare the way of the Lord; every valley shall be lifted up, every rough hill made smooth, and all humanity together shall see the glory of God!\"\n\nLike a tender shepherd He feeds His flock; He gathers the little lambs in His arms, carries them close to His chest, and gently leads the mother sheep.\n\nHave you not known? Have you not heard? The everlasting God, Creator of the ends of the earth, never grows faint or weary! He gives strength to the exhausted and renews power for the powerless. Even youths may stumble and grow tired, yet those who hope in the Lord shall renew their strength—they shall mount up with wings like eagles, they shall run and not be weary, they shall walk and not faint!",
            textEs = "«Consuelen, consuelen a mi pueblo —dice su Dios—. Hablen al corazón de Jerusalén». Una voz grita en el desierto: «Preparen el camino del Señor; que todo valle se eleve y lo escabroso se vuelva llano».\n\nComo un pastor apacienta su rebaño, reúne con su brazo a los corderos, los lleva sobre su pecho y conduce suavemente a las madres.\n\n¿No lo sabes? El Señor es Dios eterno y nunca se cansa ni se fatiga. Él da fuerzas al cansado y renueva el vigor del débil. Quienes esperan en el Señor renuevan sus fuerzas, despliegan alas como de águilas, corren sin cansarse y caminan sin fatigarse.",
            reflectionEn = "God never demands superhuman strength from tired hearts—He promises to carry us and renew our wings step by step.",
            reflectionEs = "Dios nunca exige fuerzas sobrehumanas a corazones cansados: promete cargarnos con ternura y renovar nuestras alas."
        ),
        OfflineFullBibleChapter(
            id = "ch_isaiah_53",
            bookEn = "Isaiah", bookEs = "Isaías", chapterRef = "Isaiah 53:3–12",
            traditionTagEn = "Prophets • Healing Compassion", traditionTagEs = "Profetas • Compasión Sanadora",
            titleEn = "The Suffering Servant Who Carries Our Griefs",
            titleEs = "El Siervo Compasivo que Carga Nuestros Dolores",
            textEn = "He was deeply acquainted with sorrow and human grief, yet surely He has borne our infirmities and carried our deepest sorrows upon His own shoulders. He was pierced for our transgressions and crushed for our healing; the chastisement that brought us wholeness fell upon Him, and by His wounds we are healed.\n\nAll of us, like wandering sheep, had strayed along our own dusty paths—yet the Lord laid upon Him the burden of our restoration. Out of His anguish He shall see radiant light, justify many, and intercede lovingly for the brokenhearted.",
            textEs = "Conocedor del quebranto humano, soportó nuestros sufrimientos y cargó con nuestros dolores. Fue traspasado por nuestras faltas; el precio de nuestra paz cayó sobre Él, y sus heridas nos han sanado.\n\nTodos andábamos errantes como ovejas extraviadas, pero Él asumió con amor nuestra sanación. Después de la prueba verá la luz y llenará de esperanza a muchos.",
            reflectionEn = "God does not stand far above human pain—in Jesus, God enters right into our wounds to bring healing and peace.",
            reflectionEs = "Dios no mira el dolor humano desde lejos: en Jesús entra en nuestras heridas para traernos sanación y paz."
        ),
        OfflineFullBibleChapter(
            id = "ch_matthew_5",
            bookEn = "Matthew", bookEs = "Mateo", chapterRef = "Matthew 5:1–16, 43–48",
            traditionTagEn = "Gospels • Sermon on the Mount", traditionTagEs = "Evangelios • Sermón del Monte",
            titleEn = "The Beatitudes & Light of the World",
            titleEs = "Las Bienaventuranzas y la Luz del Mundo",
            textEn = "Seeing the crowds climbing the grassy hillside above Galilee, Jesus sat down and began to teach them: \"Blessed are the poor in spirit, for theirs is the kingdom of heaven. Blessed are those who mourn, for they shall be comforted. Blessed are the gentle and meek, for they shall inherit the earth. Blessed are those who hunger and thirst for justice, for they shall be satisfied. Blessed are the merciful, for they shall receive mercy. Blessed are the pure in heart, for they shall see God. Blessed are the peacemakers, for they shall be called children of God.\"\n\nThen Jesus smiled across the hillside and added: \"You are the salt of the earth and the light of the world! No one lights a lamp and hides it under a basket—they set it high on a lampstand so it gives warm light to everyone in the house. Let your light shine before others so they may see your good deeds and praise your Father in heaven. Love your enemies, pray for those who hurt you, and let your mercy mirror your Father who causes His sunrise to warm every soul on earth.\"",
            textEs = "Al ver a la multitud en la colina de Galilea, Jesús se sentó y comenzó a enseñarles: «Bienaventurados los pobres de espíritu, porque de ellos es el reino de los cielos. Bienaventurados los que lloran, porque serán consolados. Bienaventurados los mansos, porque heredarán la tierra. Bienaventurados los que tienen hambre y sed de justicia, porque serán saciados. Bienaventurados los misericordiosos, porque alcanzarán misericordia. Bienaventurados los limpios de corazón, porque verán a Dios. Bienaventurados los que trabajan por la paz, porque serán llamados hijos de Dios».\n\nLuego añadió Jesús: «Ustedes son la sal de la tierra y la luz del mundo. Que brille su luz ante todos para que vean sus buenas obras y glorifiquen a su Padre del cielo. Amen incluso a quienes les cuestan y oren por todos, reflejando el amor de su Padre».",
            reflectionEn = "The Beatitudes turn worldly pride upside down, honoring kindness, tears, honesty, mercy, and peacemaking.",
            reflectionEs = "Las Bienaventuranzas honran la bondad, el consuelo, la humildad, la misericordia y la construcción de la paz."
        ),
        OfflineFullBibleChapter(
            id = "ch_luke_15",
            bookEn = "Luke", bookEs = "Lucas", chapterRef = "Luke 15:1–32",
            traditionTagEn = "Gospels • Mercy Parables", traditionTagEs = "Evangelios • Parábolas de Misericordia",
            titleEn = "The Lost Sheep, Lost Coin & Running Father",
            titleEs = "La Oveja Perdida, la Moneda y el Padre Misericordioso",
            textEn = "When critics grumbled that Jesus welcomed struggling people to His table, Jesus told three joyful parables. \"Suppose one of you has a hundred sheep and loses just one,\" Jesus asked. \"Doesn't the shepherd leave the ninety-nine in the meadow, search until he finds the lost lamb, lift it onto his shoulders rejoicing, and call his neighbors to celebrate?\"\n\n\"Or suppose a woman has ten silver coins and loses one. Doesn't she light a lamp, sweep the whole house carefully, and rejoice with her friends when she finds it? Just so, there is joyful music among the angels of God over a single heart turning home!\"\n\nThen Jesus spoke of the younger son who wandered far away into famine and regret, rehearsing his apology on the road home. Yet while he was still a long way off, his father saw him, ran down the lane, embraced him, clothed him in the finest robe, and welcomed the older brother too saying: \"Son, everything I have is yours—come celebrate, for your brother was lost and is found!\"",
            textEs = "Cuando algunos criticaban a Jesús por compartir la mesa con todos, Jesús contó tres parábolas llenas de gozo: «¿Quién de ustedes, si tiene cien ovejas y pierde una, no busca a la perdida hasta hallarla, la carga alegre sobre sus hombros y celebra con sus amigos?».\n\n«¿O qué mujer que pierde una moneda no enciende la lámpara, barre la casa y celebra al encontrarla? ¡Así hay fiesta entre los ángeles de Dios por cada corazón que vuelve a casa!».\n\nLuego narró el regreso del hijo pródigo, cuyo padre corrió a abrazarlo mientras aún estaba lejos, lo vistió con el mejor manto y salió también a abrazar al hermano mayor diciendo: «Todo lo mío es tuyo; alegrémonos porque tu hermano estaba perdido y ha sido hallado».",
            reflectionEn = "Heaven throws a celebration whenever anyone takes even one small step back toward love and healing.",
            reflectionEs = "El cielo entero hace fiesta cada vez que alguien da siquiera un pequeño paso de regreso al amor y la sanación."
        ),
        OfflineFullBibleChapter(
            id = "ch_john_1",
            bookEn = "John", bookEs = "Juan", chapterRef = "John 1:1–18",
            traditionTagEn = "Gospels • Incarnation", traditionTagEs = "Evangelios • Encarnación",
            titleEn = "In the Beginning Was the Word (Prologue of John)",
            titleEs = "En el Principio Era el Verbo (Prólogo de Juan)",
            textEn = "In the beginning was the Word, and the Word was with God, and the Word was God. He was in the beginning with God; all things came into being through Him, and without Him not one thing came to be. In Him was life, and that life was the light of all humanity. The light shines brightly in the darkness, and the darkness has never overcome it!\n\nThe true light, which enlightens everyone coming into the world, was coming into our midst. And the Word became flesh and pitched His tent right among us, full of grace and truth; we have beheld His glory, and from His fullness we have all received grace upon grace.",
            textEs = "En el principio ya existía el Verbo, y el Verbo estaba junto a Dios, y el Verbo era Dios. Todo se hizo por medio de Él. En Él estaba la vida, y la vida era la luz de toda la humanidad. ¡La luz brilla en la tiniebla, y la tiniebla no la venció!\n\nY el Verbo se hizo carne y habitó entre nosotros, lleno de gracia y de verdad; y de su plenitud todos hemos recibido gracia tras gracia.",
            reflectionEn = "No darkness in history or personal life has ever been able to extinguish the quiet light of Christ.",
            reflectionEs = "Ninguna oscuridad de la historia ni de la vida personal podrá jamás apagar la luz serena de Cristo."
        ),
        OfflineFullBibleChapter(
            id = "ch_john_14",
            bookEn = "John", bookEs = "Juan", chapterRef = "John 14:1–27",
            traditionTagEn = "Gospels • Grief & Peace", traditionTagEs = "Evangelios • Duelo y Paz",
            titleEn = "Do Not Let Your Hearts Be Troubled",
            titleEs = "No Se Turbe Su Corazón",
            textEn = "At the Last Supper, seeing sorrow on His friends' faces, Jesus spoke softly: \"Do not let your hearts be troubled. Trust in God; trust also in Me. In My Father's house there are many dwelling places—if it were not so, would I have told you that I am going to prepare a place for you? I am the way, the truth, and the life.\"\n\n\"I will not leave you orphaned,\" Jesus promised. \"The Advocate, the Holy Spirit, whom the Father will send in My name, will teach you everything and remind you of all I have shared with you. Peace I leave with you; My own peace I give to you—not as the anxious world gives. Do not let your hearts be troubled, and do not be afraid.\"",
            textEs = "En la Última Cena, viendo la tristeza de sus amigos, Jesús habló con ternura: «No se turbe su corazón. Confíen en Dios y confíen también en mí. En la casa de mi Padre hay muchas moradas; voy a prepararles un lugar. Yo soy el camino, la verdad y la vida».\n\n«No los dejaré huérfanos —prometió Jesús—. El Espíritu Santo los consolará y acompañará siempre. La paz les dejo, mi paz les doy; no se las doy como la da el mundo. No se turbe su corazón ni tenga miedo».",
            reflectionEn = "Deeply consoling during bereavement, illness, or uncertainty: Jesus promises both a prepared home and living peace today.",
            reflectionEs = "Inmenso consuelo en el duelo, la enfermedad o la incertidumbre: Jesús promete un hogar eterno y su paz hoy."
        ),
        OfflineFullBibleChapter(
            id = "ch_acts_2",
            bookEn = "Acts of the Apostles", bookEs = "Hechos de los Apóstoles", chapterRef = "Acts 2:1–18, 42–47",
            traditionTagEn = "New Testament • Holy Spirit", traditionTagEs = "Nuevo Testamento • Espíritu Santo",
            titleEn = "Pentecost & the Joyful Early Community",
            titleEs = "Pentecostés y la Alegre Comunidad Primitiva",
            textEn = "When the day of Pentecost arrived, they were all gathered together in one place with Mary and the disciples. Suddenly a sound like a mighty rushing wind filled the entire house, and tongues as of fire rested gently on each one of them. All were filled with the Holy Spirit and began praising God in every language spoken across the nations!\n\nPeter rose and declared: \"God pours out His Spirit upon all flesh—your sons and daughters shall prophesy, your young ones shall see visions, and your elders shall dream dreams of hope!\"\n\nThose who welcomed the message devoted themselves to teaching, warm fellowship, the breaking of bread, and prayer. They shared what they had with glad and generous hearts, caring for everyone in need and praising God with joy.",
            textEs = "Al llegar el día de Pentecostés estaban todos reunidos en un mismo lugar con María y los discípulos. De repente un estruendo como de viento impetuoso llenó la casa y lenguas como de fuego se posaron sobre cada uno, llenándolos del Espíritu Santo para alabar a Dios en todos los idiomas.\n\nPedro proclamó: «¡Dios derrama su Espíritu sobre hijos e hijas, jóvenes y ancianos por igual!». Quienes acogieron la Palabra vivían unidos en oración, partían el pan con alegría y sencillez de corazón y compartían con generosidad para que a nadie le faltara nada.",
            reflectionEn = "The Holy Spirit never erases human diversity—He unites every language and culture in shared bread and love.",
            reflectionEs = "El Espíritu Santo nunca borra nuestra diversidad: une todos los idiomas y culturas en el pan compartido."
        ),
        OfflineFullBibleChapter(
            id = "ch_romans_8",
            bookEn = "Romans", bookEs = "Romanos", chapterRef = "Romans 8:26–39",
            traditionTagEn = "Epistles • Unbreakable Love", traditionTagEs = "Cartas • Amor Invencible",
            titleEn = "Nothing Can Ever Separate Us From God's Love",
            titleEs = "Nada Podrá Separarnos del Amor de Dios",
            textEn = "The Spirit helps us in our weakness; for when we do not even know how to put our tears into words, the Holy Spirit intercedes for us with sighs too deep for speech. And we know that in all things God works together for good with those who love Him.\n\nIf God is for us, who can stand against us? St. Paul proclaims with triumphant joy: \"I am convinced that neither death nor life, neither angels nor rulers, neither things present nor things to come, neither powers, nor height nor depth, nor anything else in all creation, will ever be able to separate us from the love of God in Christ Jesus our Lord!\"",
            textEs = "El Espíritu acude en ayuda de nuestra debilidad; cuando ni siquiera sabemos cómo orar, el Espíritu intercede por nosotros con gemidos inefables. Y sabemos que Dios dispone todas las cosas para bien de quienes lo aman.\n\nSan Pablo proclama con gozo: «Estoy seguro de que ni la muerte ni la vida, ni ángeles ni poderes, ni lo presente ni lo futuro, ni altura ni profundidad, ni criatura alguna podrá jamás separarnos del amor de Dios manifestado en Cristo Jesús, Señor nuestro».",
            reflectionEn = "Even wordless sighs count as prayer—and no struggle or fear can ever sever God's embrace.",
            reflectionEs = "Incluso los suspiros sin palabras son oración, y ninguna prueba puede separarnos del abrazo de Dios."
        ),
        OfflineFullBibleChapter(
            id = "ch_1cor_13",
            bookEn = "1 Corinthians", bookEs = "1 Corintios", chapterRef = "1 Corinthians 13:1–13",
            traditionTagEn = "Epistles • Hymn of Love", traditionTagEs = "Cartas • Himno al Amor",
            titleEn = "The Greatest of These Is Love",
            titleEs = "El Mayor de Todos Es el Amor",
            textEn = "If I speak in the tongues of humans and of angels, yet have not love, I am only a noisy gong or a clanging cymbal. If I have faith to move mountains, yet have not love, I gain nothing.\n\nLove is patient and kind; love is not envious or boastful or arrogant or rude. Love does not insist on its own way; it is not irritable or resentful; it does not rejoice in wrongdoing, but rejoices in the truth. Love bears all things, believes all things, hopes all things, endures all things.\n\nLove never ends! Now we see dimly as in a mirror, but then we shall see face to face. So faith, hope, and love abide—these three; and the greatest of these is love.",
            textEs = "Aunque hablara las lenguas de los hombres y de los ángeles, si no tengo amor soy como campana que resuena. Aunque tuviera fe capaz de mover montañas, si no tengo amor, nada soy.\n\nEl amor es paciente, es servicial; el amor no tiene envidia, no presume, no es orgulloso ni grosero; no busca su interés, no se irrita ni lleva cuentas del mal; se alegra con la verdad. Todo lo disculpa, todo lo cree, todo lo espera, todo lo soporta.\n\n¡El amor no pasa nunca! Ahora permanecen la fe, la esperanza y el amor, estas tres virtudes; pero la mayor de todas es el amor.",
            reflectionEn = "Read this chapter slowly substituting your own name where it says 'Love'—a gentle mirror for daily family kindness.",
            reflectionEs = "Lee despacio este himno preguntándote cómo vivir hoy una gota extra de paciencia, bondad y esperanza."
        ),
        OfflineFullBibleChapter(
            id = "ch_revelation_21",
            bookEn = "Revelation", bookEs = "Apocalipsis", chapterRef = "Revelation 21:1–7",
            traditionTagEn = "New Testament • Eternal Hope", traditionTagEs = "Nuevo Testamento • Esperanza Eterna",
            titleEn = "Behold, I Make All Things New",
            titleEs = "Mira, Yo Hago Nuevas Todas las Cosas",
            textEn = "Then I saw a new heaven and a new earth, and the Holy City descending in radiant beauty. And I heard a warm voice from the throne declaring: \"See, the home of God is now among humanity! He will dwell with them, and they shall be His people. He will wipe every single tear from their eyes! Death shall be no more; mourning and crying and pain shall be no more, for the former things have passed away.\"\n\nAnd the One seated upon the throne spoke: \"Behold, I am making all things new! I am the Alpha and the Omega, the beginning and the end. To the thirsty I will give freely from the spring of the water of life.\"",
            textEs = "Luego vi un cielo nuevo y una tierra nueva, y escuché una voz llena de ternura: «¡Esta es la morada de Dios con la humanidad! Él enjugará toda lágrima de sus ojos; ya no habrá muerte, ni duelo, ni llanto ni dolor, porque lo antiguo ha pasado».\n\nY el que estaba sentado en el trono dijo: «¡Mira, yo hago nuevas todas las cosas! Yo soy el Alfa y la Omega; al que tenga sed le daré gratuitamente de la fuente del agua de la vida».",
            reflectionEn = "Every tear shed in this life is remembered by God—and the final chapter of creation is joy, reunion, and renewal.",
            reflectionEs = "Dios guarda cada lágrima con ternura, y el capítulo final de la historia humana es reencuentro, luz y alegría."
        )
    )
}
