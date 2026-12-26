package com.example.data.offline

/**
 * Multi-Faith, Ecumenical, World Perspectives, Names of God, and Intercession Glossary Expansion
 * (100% offline, bilingual EN/ES) covering Catholic, Orthodox, Ethiopian Tewahedo, Protestant/Anglican,
 * Latter-day Saint (LDS), Jehovah's Witnesses, Judaism, Islam, and World Interfaith terms.
 */
object OfflineMultiFaithGlossaryExpansionData {

    private fun t(
        id: String,
        en: String,
        es: String,
        cat: GlossaryCategory,
        ety: String,
        defEn: String,
        defEs: String,
        ref: String
    ) = ReligiousGlossaryTerm(id, en, es, cat, ety, defEn, defEs, ref)

    val multiFaithAndPerspectiveTerms: List<ReligiousGlossaryTerm> = listOf(
        // ==================== NAMES OF GOD & INTERCESSION ====================
        t(
            "gl_el_elyon",
            "El Elyon (God Most High)",
            "El Elyon (Dios Altísimo)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew אֵל עֶלְיוֹן: 'God Most High / Possessor of Heaven and Earth'",
            "The supreme sovereign Name of God revealed when Melchizedek, king and priest of Salem, blessed Abraham with bread and wine. It proclaims that no earthly power stands above the Creator of heaven and earth.",
            "El nombre supremo y soberano de Dios revelado cuando Melquisedec, rey y sacerdote de Salem, bendijo a Abraham con pan y vino. Proclama que ningún poder terreno supera al Creador del cielo y la tierra.",
            "Genesis 14:18–22; Psalm 91:1; Daniel 4:34; Luke 1:32"
        ),
        t(
            "gl_elohim",
            "Elohim (Creator God)",
            "Elohim (Dios Creador)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew אֱלֹהִים: 'Majestic Almighty Creator'",
            "The opening name of God in Genesis 1:1 ('In the beginning, Elohim created the heavens and the earth'). Its plural of majesty expresses infinite fullness, creative beauty, and absolute divine power.",
            "El primer nombre de Dios en Génesis 1:1 («En el principio creó Elohim los cielos y la tierra»). Su plural de majestad expresa plenitud infinita y poder creador absoluto.",
            "Genesis 1:1; Psalm 19:1; Isaiah 40:28"
        ),
        t(
            "gl_adonai",
            "Adonai (Sovereign Lord)",
            "Adonai (Señor Soberano)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew אֲדֹנָי: 'My Lord and Master'",
            "The reverent Hebrew title meaning 'Lord' or 'Master,' traditionally spoken aloud in Jewish and Christian worship wherever the sacred Tetragrammaton YHWH appears in Scripture.",
            "Título hebreo reverente que significa «Señor» o «Dueño», pronunciado tradicionalmente en la liturgia judía y cristiana donde aparece el Tetragrámaton YHWH.",
            "Psalm 8:1; Isaiah 6:1–8; Malachi 1:6"
        ),
        t(
            "gl_el_shaddai",
            "El Shaddai (God Almighty)",
            "El Shaddai (Dios Todopoderoso)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew אֵל שַׁדַּי: 'God Almighty / All-Sufficient Nourisher'",
            "Revealed to Abraham when God established His everlasting covenant. It unites unstoppable almighty power with the tender sufficiency of a parent who nourishes and protects His children.",
            "Revelado a Abraham al establecer Su alianza eterna. Une el poder todopoderoso con la ternura de quien nutre, sostiene y protege a Sus hijos.",
            "Genesis 17:1; Ruth 1:20; Psalm 91:1–2"
        ),
        t(
            "gl_el_roi",
            "El Roi (The God Who Sees Me)",
            "El Roi (El Dios que Me Ve)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew אֵל רֳאִי: 'The God Who Sees'",
            "Spoken by Hagar alone in the desert when God heard her tears and rescued her and her child. It assures every forgotten or lonely person that God sees them with compassionate love.",
            "Nombre pronunciado por Agar en el desierto cuando Dios escuchó su llanto y la socorrió. Asegura a toda persona sola o afligida que Dios la mira con amor compasivo.",
            "Genesis 16:13; Psalm 139:1–4"
        ),
        t(
            "gl_yahweh_jireh",
            "Yahweh Jireh (The LORD Will Provide)",
            "Yahveh Jireh (El Señor Proveerá)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew יְהוָה יִרְאֶה: 'The LORD Sees and Provides'",
            "Proclaimed by Abraham on Mount Moriah when God provided a ram in place of Isaac—foreshadowing God's faithful provision in every human need and in Christ the Lamb of God.",
            "Proclamado por Abraham en el monte Moriah cuando Dios proveyó un carnero en lugar de Isaac, anunciando la providencia fiel de Dios en cada necesidad.",
            "Genesis 22:14; Philippians 4:19"
        ),
        t(
            "gl_yahweh_rapha",
            "Yahweh Rapha (The LORD Who Heals)",
            "Yahveh Rafa (El Señor que Sana)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew יְהוָה רֹפְאֶךָ: 'The LORD Your Healer'",
            "Revealed at the bitter waters of Marah when God turned them sweet, declaring Himself the Healer of body, mind, and spirit—fulfilled in Jesus' healing ministry.",
            "Revelado en las aguas amargas de Mara al volverlas dulces, declarando que Dios es el Sanador del cuerpo, la mente y el alma.",
            "Exodus 15:26; Psalm 103:2–3; Matthew 4:23"
        ),
        t(
            "gl_yahweh_shalom",
            "Yahweh Shalom (The LORD Is Peace)",
            "Yahveh Shalom (El Señor es Paz)",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Hebrew יְהוָה שָׁלוֹם: 'The LORD Is Wholeness and Peace'",
            "The altar name built by Gideon when God calmed his fear with 'Peace be to you'—expressing God's gift of inner wholeness, reconciliation, and serenity.",
            "Nombre del altar edificado por Gedeón cuando Dios calmó su temor con «La paz sea contigo», expresando la plenitud y serenidad que solo Dios da.",
            "Judges 6:24; Isaiah 9:6; John 14:27"
        ),
        t(
            "gl_intercession",
            "Intercession / Intercessor",
            "Intercesión / Intercesor",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Latin intercedere: 'to step between / plead in love for another'",
            "Standing in love before God on behalf of another person, family, or the whole world. Christ is the one eternal Mediator, and believers on earth and saints in heaven unite their prayers with His.",
            "Ponerse en amor ante Dios en favor de otra persona, familia o del mundo entero. Cristo es el único Mediador eterno, y los fieles en la tierra y los santos en el cielo unen sus súplicas a las Suyas.",
            "1 Timothy 2:1–5; Romans 8:34; James 5:16; Revelation 5:8"
        ),
        t(
            "gl_patron_saint",
            "Patron Saint",
            "Santo Patrono / Santa Patrona",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Latin patronus: 'protector, advocate, caring elder sibling'",
            "A holy friend of God in heaven traditionally asked to pray for a specific person, vocation, nation, or life hardship because their own earthly life mirrored that very struggle or mission.",
            "Un amigo santo de Dios en el cielo a quien se pide oración por una persona, oficio, país o necesidad concreta porque su propia vida terrena reflejó esa misma lucha o misión.",
            "Hebrews 12:1; Revelation 8:3–4; CCC 2156"
        ),
        t(
            "gl_latria_dulia_hyperdulia",
            "Latria, Dulia & Hyperdulia",
            "Latría, Dulía e Hiperdulía",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Greek latreia (adoration), douleia (honor), hyper-douleia (highest honor)",
            "The classic Christian distinction safeguarding pure worship: Latria (adoration) belongs to God alone; Dulia is loving respect for the saints and angels; Hyperdulia is special filial honor for Mary, Mother of Jesus—never worship.",
            "Distinción cristiana clásica que protege la adoración pura: Latría (adoración) solo a Dios; Dulía es veneración afectuosa a los santos; Hiperdulía es honor filial especial a María, Madre de Jesús, nunca adoración.",
            "Exodus 20:3; Luke 1:48; CCC 971"
        ),
        t(
            "gl_ecumenism",
            "Ecumenism",
            "Ecumenismo",
            GlossaryCategory.NAMES_OF_GOD_INTERCESSION,
            "Greek oikoumenē: 'the whole inhabited world'",
            "The prayerful movement inspired by Jesus' prayer 'that they may all be one' (John 17:21), calling Catholics, Orthodox, Protestants, and all followers of Christ to dialogue in honesty, humility, and shared charity.",
            "Movimiento de oración inspirado en la súplica de Jesús «que todos sean uno» (Juan 17:21), invitando a católicos, ortodoxos, protestantes y todos los seguidores de Cristo al diálogo respetuoso y la caridad compartida.",
            "John 17:20–23; Ephesians 4:3–6"
        ),

        // ==================== JEHOVAH'S WITNESSES PERSPECTIVE ====================
        t(
            "gl_jehovah_name",
            "Jehovah (Divine Name)",
            "Jehová (Nombre Divino)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "English/Spanish vocalization of Hebrew YHWH (יְהוָה)",
            "The widely recognized English and Spanish rendering of God's personal name YHWH ('He Causes to Become'), honored centrally by Jehovah's Witnesses and found in classic Bibles like ASV 1901 and Reina-Valera.",
            "Forma tradicional en español e inglés del nombre personal de Dios YHWH («Él Hace que Llegue a Ser»), honrado de modo central por los Testigos de Jehová y presente en la Reina-Valera.",
            "Exodus 6:3; Psalm 83:18; Isaiah 42:8"
        ),
        t(
            "gl_kingdom_hall",
            "Kingdom Hall",
            "Salón del Reino",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Jehovah's Witnesses place of worship",
            "The clean, modest house of worship where congregations of Jehovah's Witnesses gather twice weekly for Bible study, singing Kingdom songs, public talks, and practical ministry training—free of collections or images.",
            "Lugar sencillo y acogedor donde se reúnen los Testigos de Jehová dos veces por semana para estudiar la Biblia, cantar cánticos del Reino y fortalecer la fe familiar, sin colectas ni imágenes.",
            "Matthew 6:9–10; Hebrews 10:24–25"
        ),
        t(
            "gl_new_world_translation",
            "New World Translation (NWT)",
            "Traducción del Nuevo Mundo (TNM)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Modern Bible translation published by Watch Tower (1961 / rev. 2013)",
            "The primary Bible translation used by Jehovah's Witnesses—translated into over 290 languages with clear everyday diction and restoring the divine name 'Jehovah' across both Old and New Testaments.",
            "Traducción bíblica principal usada por los Testigos de Jehová, disponible en más de 290 idiomas con lenguaje claro y restaurando el nombre divino «Jehová» en toda la Escritura.",
            "JW.org Bible Study Perspective"
        ),
        t(
            "gl_memorial_lords_evening_meal",
            "Memorial of Christ's Death (Lord's Evening Meal)",
            "Conmemoración de la Muerte de Cristo",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Annual Nisan 14 observance after sundown",
            "The most sacred annual observance for Jehovah's Witnesses, held once a year on the biblical date Nisan 14 after sunset to remember Jesus' ransom sacrifice with unleavened bread and red wine.",
            "La observancia anual más solemne para los Testigos de Jehová, celebrada el 14 de Nisán al ponerse el sol para recordar el sacrificio de rescate de Jesús con pan sin levadura y vino tinto.",
            "Luke 22:19–20; 1 Corinthians 11:23–26"
        ),
        t(
            "gl_ransom_sacrifice",
            "Ransom Sacrifice",
            "Sacrificio de Rescate",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Greek antilytron: 'corresponding price of release'",
            "Jesus Christ's voluntary offering of his perfect human life to buy humanity back from sin and death—the foundational teaching of hope emphasized across Jehovah's Witnesses and historic Christianity.",
            "Ofrenda voluntaria de la vida humana perfecta de Jesucristo para rescatar a la humanidad del pecado y la muerte, fundamento de esperanza eterna.",
            "Matthew 20:28; 1 Timothy 2:5–6"
        ),
        t(
            "gl_great_crowd_paradise",
            "Great Crowd & Earthly Paradise",
            "Gran Muchedumbre y Paraíso Terrenal",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Jehovah's Witnesses Kingdom eschatology",
            "In Jehovah's Witnesses belief, 144,000 anointed co-rulers reign with Christ in heaven, while an unnumbered 'Great Crowd' of faithful people inherit everlasting life in a restored, peaceful earthly paradise free from sickness and death.",
            "En la fe de los Testigos de Jehová, 144.000 ungidos reinan con Cristo en el cielo, mientras una «Gran Muchedumbre» fiel hereda vida eterna en un paraíso terrenal restaurado sin dolor ni muerte.",
            "Psalm 37:11, 29; Revelation 7:9; Revelation 21:3–4"
        ),
        t(
            "gl_active_force_holy_spirit",
            "Holy Spirit as God's Active Force",
            "Espíritu Santo como Fuerza Activa de Dios",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew ruach / Greek pneuma: 'breath, wind, dynamic power'",
            "Distinctive non-Trinitarian understanding taught by Jehovah's Witnesses: rather than a separate divine Person, the holy spirit is God's invisible, active energy accomplishing His will in creation, Scripture, and believers' lives.",
            "Comprensión no trinitaria propia de los Testigos de Jehová: el espíritu santo es la fuerza activa e invisible de Dios mediante la cual crea, inspira la Biblia y fortalece a los creyentes.",
            "Genesis 1:2; Luke 1:35; Acts 1:8"
        ),
        t(
            "gl_armageddon",
            "Armageddon (Har-Magedon)",
            "Armagedón (Har-Magedón)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew Har Megiddo: 'Mountain of Megiddo'",
            "Mentioned once in Revelation 16:16; interpreted across Christian traditions symbolically or literally, and understood by Jehovah's Witnesses as God's decisive righteous war ending all wickedness to usher in God's Kingdom.",
            "Mencionado en Apocalipsis 16:16; interpretado de diversas maneras en el cristianismo y entendido por los Testigos de Jehová como la intervención justa de Dios para eliminar la maldad y establecer Su Reino.",
            "Revelation 16:16; Daniel 2:44"
        ),

        // ==================== EASTERN ORTHODOX & ETHIOPIAN TEWAHEDO ====================
        t(
            "gl_theosis",
            "Theosis (Divinization)",
            "Teosis (Divinización)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Greek theōsis: 'becoming partakers of the divine nature'",
            "The centerpiece of Eastern Orthodox spirituality: by God's uncreated grace, believers grow in Christlike likeness and union with the Holy Trinity—summarized by St. Athanasius: 'God became man so that man might become like God.'",
            "Corazón de la espiritualidad ortodoxa oriental: por la gracia de Dios, el creyente crece en semejanza y comunión viva con la Santísima Trinidad.",
            "2 Peter 1:4; St. Athanasius, On the Incarnation"
        ),
        t(
            "gl_iconostasis",
            "Iconostasis",
            "Iconostasio",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Greek eikōn + stasis: 'icon stand / screen of heaven'",
            "The sacred wall of painted icons separating the nave from the sanctuary in Eastern Orthodox and Eastern Catholic churches—a visual window into the Kingdom of Heaven where Christ, Mary, and the saints pray with the congregation.",
            "Muro sagrado de iconos que separa la nave del santuario en las iglesias ortodoxas y orientales, sirviendo como ventana visible al Reino de los Cielos.",
            "Eastern Orthodox Liturgical Architecture"
        ),
        t(
            "gl_hesychasm",
            "Hesychasm & The Jesus Prayer",
            "Hesicasmo y la Oración de Jesús",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Greek hēsychia: 'inner stillness and watchful peace'",
            "Ancient Eastern monastic prayer of quiet stillness, centered on gently breathing the Jesus Prayer ('Lord Jesus Christ, Son of God, have mercy on me, a sinner') until the heart rests unceasingly in God's uncreated light.",
            "Antigua tradición monástica oriental de quietud interior centrada en repetir con paz la Oración de Jesús («Señor Jesucristo, Hijo de Dios, ten misericordia de mí»).",
            "1 Thessalonians 5:17; Luke 18:13; The Philokalia"
        ),
        t(
            "gl_tewahedo_tabot",
            "Tewahedo & Tabot (Ethiopian Orthodox)",
            "Tewahedo y Tabot (Iglesia Etíope)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Ge'ez täwaḥədo: 'being made one / unified'",
            "Tewahedo expresses the Ethiopian Orthodox faith in the unified divine-human nature of Christ. Every Ethiopian church houses a sacred Tabot—a wooden or stone replica of the Tablets of the Ark of the Covenant—honored in joyful processions like Timkat.",
            "Tewahedo expresa la fe ortodoxa etíope en la naturaleza divino-humana unificada de Cristo. Cada templo etíope resguarda un Tabot, réplica sagrada de las Tablas del Arca de la Alianza.",
            "Ethiopian Orthodox Tewahedo Tradition (81-Book Canon)"
        ),
        t(
            "gl_geez_canon",
            "Ge'ez & the 81-Book Bible Canon",
            "Ge'ez y el Canon Bíblico de 81 Libros",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Classical liturgical language of ancient Aksum (Ethiopia)",
            "The ancient Semitic liturgical language of Ethiopia in which the Garima Gospels (c. 390–660 AD) and the broadest Christian Bible canon (81 books, preserving 1 Enoch, Jubilees, and 1–3 Meqabyan) have been treasured for centuries.",
            "Antigua lengua litúrgica semítica de Etiopía en la que se conservan los Evangelios de Garima y el canon bíblico cristiano más amplio (81 libros, incluyendo 1 Enoc y Jubileos).",
            "Jude 1:14–15; Ethiopian Tewahedo Canon"
        ),

        // ==================== PROTESTANT, EVANGELICAL & ANGLICAN ====================
        t(
            "gl_five_solas",
            "The Five Solas (Reformation Principles)",
            "Las Cinco Solas (Principios de la Reforma)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latin sola: 'alone'",
            "Five foundational convictions of historic Protestant faith: Sola Scriptura (Scripture alone as supreme authority), Sola Fide (faith alone), Sola Gratia (grace alone), Solus Christus (Christ alone), and Soli Deo Gloria (glory to God alone).",
            "Cinco convicciones centrales de la fe protestante histórica: Sola Escritura, Sola Fe, Sola Gracia, Solo Cristo y Solo a Dios la Gloria.",
            "Ephesians 2:8–9; Romans 3:28; 2 Timothy 3:16"
        ),
        t(
            "gl_priesthood_believers",
            "Priesthood of All Believers",
            "Sacerdocio Universal de los Creyentes",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "1 Peter 2:9: 'a royal priesthood, a holy nation'",
            "The biblical conviction emphasized especially in Protestant traditions—and affirmed in Catholic Vatican II as the common priesthood—that every baptized Christian has direct access to God in prayer and is called to serve and bless others.",
            "Convicción bíblica destacada en el protestantismo —y afirmada también por el Concilio Vaticano II— de que todo bautizado tiene acceso directo a Dios en oración y vocación de servicio.",
            "1 Peter 2:5–9; Revelation 1:6"
        ),
        t(
            "gl_sanctification",
            "Justification & Sanctification",
            "Justificación y Santificación",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latin iustificare ('make righteous') & sanctificare ('make holy')",
            "Justification is God's gracious gift declaring and making a sinner right with Him through Christ; sanctification is the lifelong work of the Holy Spirit transforming our character into Christ's love, patience, and holiness.",
            "La justificación es el don gratuito de Dios que reconcilia al pecador por medio de Cristo; la santificación es la obra continua del Espíritu Santo moldeándonos en amor y santidad.",
            "Romans 5:1; 1 Thessalonians 4:3; Galatians 5:22–23"
        ),
        t(
            "gl_via_media_bcp",
            "Via Media & Book of Common Prayer (Anglican)",
            "Vía Media y Libro de Oración Común (Anglicanismo)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latin Via Media: 'the balanced middle way'",
            "Anglicanism's historic 'middle way' weaving together ancient Catholic liturgy and episcopal heritage with Reformation Scripture focus, united globally through Thomas Cranmer's poetic Book of Common Prayer (1549).",
            "El «camino medio» del anglicanismo que entrelaza liturgia histórica, sucesión episcopal y centralidad bíblica, unido por la belleza del Libro de Oración Común.",
            "Anglican Communion Heritage"
        ),

        // ==================== LATTER-DAY SAINTS (LDS) ====================
        t(
            "gl_book_of_mormon_term",
            "Book of Mormon (Another Testament of Jesus Christ)",
            "Libro de Mormón (Otro Testamento de Jesucristo)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latter-day Saint Restoration Scripture (1830)",
            "Sacred volume accepted by The Church of Jesus Christ of Latter-day Saints alongside the Bible as a companion ancient record of prophets in the Americas, culminating in the risen Jesus Christ visiting and blessing the people.",
            "Libro sagrado aceptado por La Iglesia de Jesucristo de los Santos de los Últimos Días junto a la Biblia como registro antiguo complementario centrado en el ministerio y el Evangelio de Jesucristo.",
            "3 Nephi 11; Moroni 10:4–5"
        ),
        t(
            "gl_lds_restoration",
            "Restoration & Modern Revelation (LDS)",
            "Restauración y Revelación Moderna (SUD)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latter-day Saint ecclesiology",
            "The Latter-day Saint belief that after an early apostasy, Jesus Christ restored His original Church, apostleship, and Aaronic & Melchizedek priesthood authority in modern times, continuing to guide believers through living prophets and personal revelation.",
            "Creencia de los Santos de los Últimos Días de que Jesucristo restauró Su Iglesia original, el apostolado y la autoridad del sacerdocio en tiempos modernos, guiando con revelación continua.",
            "Acts 3:21; James 1:5; Articles of Faith"
        ),
        t(
            "gl_lds_plan_of_salvation",
            "Plan of Salvation & Eternal Families (LDS)",
            "Plan de Salvación y Familias Eternas (SUD)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Latter-day Saint theology of grace and family",
            "The LDS teaching that all people are beloved spirit children of Heavenly Father who came to earth to learn, exercise moral agency, follow Christ's Atonement, and remain sealed together as eternal families through temple covenants.",
            "Enseñanza SUD de que todos somos hijos amados del Padre Celestial venidos a la tierra para crecer, seguir la Expiación de Cristo y permanecer unidos como familias eternas.",
            "1 Corinthians 15:40–42; Alma 42"
        ),
        t(
            "gl_word_of_wisdom",
            "Word of Wisdom (LDS)",
            "Palabra de Sabiduría (SUD)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Doctrine & Covenants Section 89",
            "A health and stewardship principle observed by Latter-day Saints encouraging wholesome grains, fruits, herbs, rest, and gratitude while abstaining from alcohol, tobacco, coffee, tea, and harmful substances.",
            "Principio de salud y cuidado del cuerpo observado por los Santos de los Últimos Días, promoviendo alimentación sana y abstinencia de alcohol, tabaco y sustancias nocivas.",
            "1 Corinthians 6:19; D&C 89"
        ),

        // ==================== JUDAISM (ABRAHAMIC ROOTS) ====================
        t(
            "gl_torah",
            "Torah (Teaching / Pentateuch)",
            "Torá (Enseñanza / Pentateuco)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew תּוֹרָה: 'instruction, guidance, loving teaching'",
            "The first five books of the Hebrew Bible (Genesis, Exodus, Leviticus, Numbers, Deuteronomy), handwritten on parchment scrolls and revered in synagogues as the living covenant instruction of God.",
            "Los cinco primeros libros de la Biblia hebrea (Génesis, Éxodo, Levítico, Números y Deuteronomio), escritos a mano en rollos de pergamino como enseñanza viva de la Alianza de Dios.",
            "Deuteronomy 31:9–13; Psalm 119"
        ),
        t(
            "gl_shema_yisrael",
            "Shema Yisrael (Hear, O Israel)",
            "Shemá Israel (Escucha, Israel)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew שְׁמַע יִשְׂרָאֵל: 'Hear, O Israel!'",
            "The central daily prayer of Judaism—and quoted by Jesus as the Greatest Commandment: 'Hear, O Israel: The LORD our God, the LORD is one. Love the LORD your God with all your heart, soul, and strength.'",
            "Oración diaria central del judaísmo —y citada por Jesús como el Mandamiento más grande—: «Escucha, Israel: el Señor nuestro Dios es uno. Amarás al Señor con todo tu corazón».",
            "Deuteronomy 6:4–5; Mark 12:29–30"
        ),
        t(
            "gl_shabbat",
            "Shabbat (Sabbath)",
            "Shabat (Día de Reposo)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew שַׁבָּת: 'to cease, rest, and delight'",
            "The sacred weekly day of rest from Friday sunset to Saturday nightfall celebrating God's creation and freedom from slavery—welcomed with candles, family blessing, challah bread, prayer, and joyful peace.",
            "Día semanal sagrado de descanso desde el viernes al atardecer hasta el sábado al anochecer, celebrando la creación y la libertad con velas, bendición familiar, oración y paz.",
            "Genesis 2:2–3; Exodus 20:8–11"
        ),
        t(
            "gl_talmud_midrash",
            "Talmud & Midrash",
            "Talmud y Midrash",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew talmud ('study/learning') & midrash ('seeking meaning')",
            "The vast treasury of rabbinic wisdom, legal discussions (Mishnah and Gemara), ethical parables, and scriptural commentary preserving centuries of Jewish dialogue on how to live God's commandments with compassion.",
            "Gran tesoro de sabiduría rabínica, diálogos éticos y comentarios bíblicos que preservan siglos de reflexión judía sobre cómo vivir la ley de Dios con compasión.",
            "Jewish Rabbinic Tradition"
        ),
        t(
            "gl_tikkun_olam_tzedakah",
            "Tikkun Olam & Tzedakah",
            "Tikún Olam y Tzedaká",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew: 'repairing the world' & 'righteousness/justice'",
            "Two luminous Jewish ethical pillars: Tzedakah teaches that caring for the poor is not mere optional charity but an act of sacred justice; Tikkun Olam calls every person to partner with God in healing a broken world.",
            "Dos pilares éticos luminosos del judaísmo: Tzedaká enseña que ayudar al necesitado es justicia sagrada; Tikún Olam llama a colaborar con Dios en sanar y reparar el mundo.",
            "Deuteronomy 16:20; Micah 6:8"
        ),
        t(
            "gl_yom_kippur_pesach",
            "Pesach (Passover) & Yom Kippur",
            "Pésaj (Pascua Judía) y Yom Kipur",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Hebrew: 'Passing Over' & 'Day of Atonement'",
            "Pesach joyfully remembers God liberating Israel from Egypt with the Seder meal (which framed Jesus' Last Supper). Yom Kippur is the solemn annual Day of Atonement devoted to fasting, repentance, forgiveness, and renewal.",
            "Pésaj celebra la liberación de Egipto con la cena del Séder (marco de la Última Cena de Jesús). Yom Kipur es el solemne Día del Perdón dedicado al ayuno, el arrepentimiento y la reconciliación.",
            "Exodus 12; Leviticus 16"
        ),

        // ==================== ISLAM (ABRAHAMIC INTERFAITH) ====================
        t(
            "gl_tawhid",
            "Tawhid (Oneness of God — Islam)",
            "Tawhid (Unicidad de Dios — Islam)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Arabic تَوْحِيد: 'making one / absolute monotheism'",
            "The foundational principle of Islam affirming the absolute oneness, mercy, and sovereignty of the One Creator (Allah, literally 'The God' in Arabic, also used by Arabic-speaking Christians).",
            "Principio fundamental del islam que afirma la unicidad absoluta, misericordia y soberanía del Único Creador (Alá, que significa «Dios» en árabe, palabra usada también por cristianos árabes).",
            "Quran 112 (Al-Ikhlas); Abrahamic Monotheism"
        ),
        t(
            "gl_five_pillars_islam",
            "Five Pillars of Islam (Shahada, Salah, Zakat, Sawm, Hajj)",
            "Cinco Pilares del Islam",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Arabic Arkan al-Islam: 'Foundations of Devotion'",
            "The five core practices of Muslim devotion: Shahada (profession of faith), Salah (five daily prayers), Zakat (obligatory almsgiving to the poor), Sawm (fasting during Ramadan), and Hajj (pilgrimage to Mecca if able).",
            "Las cinco prácticas esenciales de la devoción musulmana: Shahada (fe), Salah (oración diaria), Zakat (limosna), Sawm (ayuno en Ramadán) y Hayy (peregrinación a La Meca).",
            "Islamic Faith & Interfaith Understanding"
        ),
        t(
            "gl_quran_hadith",
            "Quran & Hadith",
            "Corán y Hadiz",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Arabic al-Qur'an: 'The Recitation'",
            "The Quran is revered by Muslims as God's final revelation recited to the Prophet Muhammad—honoring Abraham, Moses, Mary (Maryam, with an entire chapter named for her), and Jesus (Isa). Hadith records the Prophet's teachings and sayings.",
            "El Corán es venerado por los musulmanes como revelación divina —honrando a Abraham, Moisés, María (Maryam) y Jesús (Isa)—. El Hadiz reúne las enseñanzas y dichos del profeta Mahoma.",
            "Surah Maryam (19); Interfaith Bridge"
        ),
        t(
            "gl_salam_ummah",
            "As-Salamu Alaykum & Ummah",
            "As-Salamu Alaykum y Umma",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Arabic: 'Peace be upon you' (cognate with Hebrew Shalom)",
            "The warm greeting of peace shared across Muslim communities (echoing Jesus' 'Peace be with you'), alongside Ummah—the worldwide community of believers bound together in mutual care, hospitality, and charity.",
            "Saludo cálido de paz («La paz sea contigo», hermano del hebreo Shalom) compartido junto al concepto de Umma, comunidad solidaria unida en hospitalidad y misericordia.",
            "Interfaith Abrahamic Heritage"
        ),

        // ==================== WORLD WISDOM & INTERFAITH PERSPECTIVES ====================
        t(
            "gl_dharma",
            "Dharma (Righteous Duty & Cosmic Harmony)",
            "Dharma (Deber Recto y Armonía)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Sanskrit धर्म: 'that which upholds and sustains'",
            "A central concept in Hinduism, Buddhism, Jainism, and Sikhism referring to moral truth, righteous living, compassionate responsibility, and living in harmony with the deeper order of creation.",
            "Concepto central en el hinduismo, budismo, jainismo y sijismo que designa la verdad moral, la rectitud, la responsabilidad compasiva y la armonía con el orden profundo de la vida.",
            "World Religions Interfaith Glossary"
        ),
        t(
            "gl_ahimsa",
            "Ahimsa (Non-Violence & Reverence for Life)",
            "Ahimsa (No Violencia y Respeto por la Vida)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Sanskrit अहिंसा: 'non-harming in thought, word, and deed'",
            "The ancient ethical vow of non-violence cherished in Jainism, Hinduism, and Buddhism—and famously united with Christ's Sermon on the Mount by Mahatma Gandhi and Dr. Martin Luther King Jr. in peacemaking.",
            "Antiguo principio ético de no violencia en el jainismo, hinduismo y budismo, armonizado con el Sermón de la Montaña por Gandhi y Martin Luther King Jr. para construir la paz.",
            "Matthew 5:9; Interfaith Peacemaking"
        ),
        t(
            "gl_karuna_metta",
            "Karuna & Metta (Compassion & Loving-Kindness)",
            "Karuna y Metta (Compasión y Bondad Amorosa)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Sanskrit/Pali: 'active compassion' & 'unconditional goodwill'",
            "Core Buddhist virtues cultivating a tender heart that feels the suffering of every living creature (Karuna) and radiates selfless goodwill and peace toward all beings without exception (Metta).",
            "Virtudes budistas esenciales que cultivan un corazón compasivo ante el dolor ajeno (Karuna) e irradian bondad desinteresada y paz hacia todos los seres (Metta).",
            "World Interfaith Compassion Dialogue"
        ),
        t(
            "gl_seva_langar",
            "Seva, Ik Onkar & Langar (Sikhism)",
            "Seva, Ik Onkar y Langar (Sijismo)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Punjabi: 'selfless service', 'One Creator', 'free community kitchen'",
            "Luminous pillars of Sikh faith taught by Guru Nanak: Ik Onkar proclaims One loving Creator of all humanity; Seva is humble service without expecting reward; and Langar welcomes anyone of any faith to share a free meal side by side as equals.",
            "Pilares luminosos del sijismo: Ik Onkar proclama un Único Creador de toda la humanidad; Seva es el servicio humilde desinteresado; y Langar ofrece comida gratuita a toda persona en igualdad fraternal.",
            "Sikh Guru Granth Sahib Interfaith Heritage"
        ),
        t(
            "gl_golden_rule_interfaith",
            "The Golden Rule (Universal Bridge of Love)",
            "La Regla de Oro (Puente Universal del Amor)",
            GlossaryCategory.WORLD_FAITHS_PERSPECTIVES,
            "Shared ethical crown across world scriptures",
            "Spoken by Jesus ('Do to others whatever you would have them do to you,' Matthew 7:12) and echoed across Judaism, Islam, Hinduism, Buddhism, Sikhism, and Confucianism—calling all humanity to empathy, dignity, and peace.",
            "Proclamada por Jesús («Traten a los demás como quieren que los traten a ustedes», Mateo 7:12) y compartida por el judaísmo, islam, hinduismo, budismo y sijismo como puente de respeto y paz.",
            "Matthew 7:12; Luke 6:31; Global Ethic"
        )
    )
}
