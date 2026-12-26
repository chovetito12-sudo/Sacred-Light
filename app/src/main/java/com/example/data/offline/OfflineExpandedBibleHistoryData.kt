package com.example.data.offline

data class JehovahsWitnessPerspectiveTopic(
    val id: String,
    val badge: String,
    val titleEn: String,
    val titleEs: String,
    val scriptureRef: String,
    val summaryEn: String,
    val summaryEs: String,
    val keyPointsEn: String,
    val keyPointsEs: String,
    val ecumenicalBridgeEn: String,
    val ecumenicalBridgeEs: String
)

/**
 * Expanded 14-Chapter Detailed History of the Bible (with full stories, key figures, and Scripture/
 * historical references) + Dedicated Offline Jehovah's Witnesses Faith & Perspectives Study Library.
 */
object OfflineExpandedBibleHistoryData {

    val chapters: List<BibleHistoryChapter> = listOf(
        BibleHistoryChapter(
            id = "hist_01_creation_patriarchs",
            eraBadge = "c. 2000 – 1500 BC",
            titleEn = "1. Creation, Flood & The Patriarchs (Abraham, Isaac, Jacob & Joseph)",
            titleEs = "1. Creación, Diluvio y los Patriarcas (Abraham, Isaac, Jacob y José)",
            narrativeEn = "Genesis opens with Elohim speaking light, life, and human dignity into being, followed by God's covenant promises to Noah and Abraham—blessing all families of the earth through faith.",
            narrativeEs = "Génesis comienza con Elohim creando la luz, la vida y la dignidad humana, seguido por las alianzas de Dios con Noé y Abraham para bendecir a todas las familias de la tierra.",
            fullStoryEn = "Before a single biblical scroll existed, sacred memory traveled around desert campfires in Mesopotamia, Canaan, and Egypt. Abraham answered God's call to leave Ur of the Chaldeans trusting an unseen promise. In Genesis 14, Melchizedek—king and priest of Salem—met Abraham with bread and wine and blessed him in the name of El Elyon ('God Most High'). Across four generations—Abraham and Sarah, Isaac and Rebekah, Jacob (renamed Israel after wrestling with God at Peniel), and Joseph sold into Egypt yet raised to save nations from famine—God proved that human brokenness never cancels His faithful covenant.",
            fullStoryEs = "Antes de escribirse un solo rollo, la memoria sagrada se transmitió alrededor de fogatas en Mesopotamia, Canaán y Egipto. Abraham confió en Dios dejando Ur de los Caldeos. En Génesis 14, Melquisedec, rey y sacerdote de Salem, lo bendijo con pan y vino en el nombre de El Elyon («Dios Altísimo»). A través de Abraham y Sara, Isaac y Rebeca, Jacob (Israel) y José —vendido en Egipto pero elevado para salvar a pueblos del hambre— Dios mostró que Su alianza fiel supera toda adversidad.",
            keyFiguresEn = "Adam & Eve, Noah, Abraham & Sarah, Melchizedek, Hagar, Isaac & Rebekah, Jacob (Israel), Joseph",
            keyFiguresEs = "Adán y Eva, Noé, Abraham y Sara, Melquisedec, Agar, Isaac y Rebeca, Jacob (Israel), José",
            scriptureAndHistoricalRefs = "Genesis 1–50; Hebrews 11:1–22; Nuzi & Mari Tablets (c. 1800–1500 BC) illustrating ancient Near Eastern covenant customs",
            whyDifferencesMatterEn = "Early Hebrew oral tradition used rhythmic parallelism and vivid wordplay (like Adam / adamah 'earth'). Translators balance literal Hebrew roots with clear storytelling so families grasp both poetry and history.",
            whyDifferencesMatterEs = "La tradición oral hebrea usaba ritmos y juegos de palabras profundos (como Adam / adamá 'tierra'). Los traductores equilibran la raíz literal y la claridad narrativa."
        ),
        BibleHistoryChapter(
            id = "hist_02_moses_exodus_sinai",
            eraBadge = "c. 1450 – 1250 BC",
            titleEn = "2. Moses, The Burning Bush, Exodus & The Sinai Covenant",
            titleEs = "2. Moisés, la Zarza Ardiente, el Éxodo y la Alianza del Sinaí",
            narrativeEn = "At the Burning Bush God revealed His personal Name YHWH ('I AM WHO I AM'), delivered Israel from slavery through the Passover and Red Sea, and gave the Ten Commandments on stone tablets at Mount Sinai.",
            narrativeEs = "En la zarza ardiente Dios reveló Su nombre YHWH («Yo Soy el que Soy»), liberó a Israel de la esclavitud en la Pascua y el Mar Rojo, y entregó los Diez Mandamientos en el Sinaí.",
            fullStoryEn = "Rescued from the Nile as a baby in a woven basket, Moses grew into the humble shepherd whom God called to confront Pharaoh with a simple plea: 'Let My people go.' On Passover night, families gathered around the lamb and unleavened bread while the angel passed over their homes—the sacred pattern that later framed Jesus' Last Supper. After crossing the sea on dry ground, Israel camped beneath thunder and cloud at Mount Sinai, where Moses received the Torah (Genesis through Deuteronomy), the Ten Commandments, and the blueprint for the portable Tabernacle and Ark of the Covenant.",
            fullStoryEs = "Rescatado del Nilo en una cesta, Moisés creció hasta convertirse en el pastor humilde llamado por Dios para liberar a Su pueblo. En la noche de Pascua, las familias celebraron la liberación que siglos después enmarcaría la Última Cena de Jesús. Tras cruzar el mar en seco, Israel acampó ante el Monte Sinaí, donde Moisés recibió la Torá, los Diez Mandamientos y el diseño del Tabernáculo y el Arca de la Alianza.",
            keyFiguresEn = "Moses, Miriam, Aaron, Joshua, Caleb, Jethro",
            keyFiguresEs = "Moisés, Miriam, Aarón, Josué, Caleb, Jetró",
            scriptureAndHistoricalRefs = "Exodus 1–40; Leviticus; Numbers; Deuteronomy 6:4–9; Merneptah Stele (c. 1208 BC, earliest non-biblical mention of 'Israel')",
            whyDifferencesMatterEn = "The Divine Name YHWH (Exodus 3:14–15) is rendered differently across Bibles: 'the LORD' (KJV/ESV/NABRE/NIV), 'Yahweh' (Jerusalem Bible), or 'Jehovah' (ASV/NWT/RVR)—all honoring the same eternal God of Sinai.",
            whyDifferencesMatterEs = "El Nombre Divino YHWH (Éxodo 3:14–15) se traduce como «el Señor» (BJ/NVI/LBLA), «Yahveh» (Biblia de Jerusalén) o «Jehová» (RVR/TNM), honrando siempre al mismo Dios eterno."
        ),
        BibleHistoryChapter(
            id = "hist_03_judges_ruth_kingdom",
            eraBadge = "c. 1200 – 930 BC",
            titleEn = "3. Judges, Faithful Ruth, King David & Solomon's Temple",
            titleEs = "3. Los Jueces, Rut la Fiel, el Rey David y el Templo de Salomón",
            narrativeEn = "Through courageous judges like Deborah and Gideon, the loyal devotion of Ruth, the shepherd-poet King David, and Solomon's golden Temple, Israel's Psalms and Wisdom literature blossomed.",
            narrativeEs = "Con jueces valientes como Débora y Gedeón, la lealtad de Rut, el rey pastor y poeta David, y el Templo de Salomón, florecieron los Salmos y la literatura sapiencial.",
            fullStoryEn = "After Joshua led Israel into the Promised Land, generations cycled between forgetting God and crying out for rescue—answered by leaders like Deborah, Gideon (who built the altar 'Yahweh Shalom'), and Samuel. Amid those turbulent days shines the tender story of Ruth, a Moabite widow whose faithfulness ('Where you go, I will go') made her great-grandmother of King David and ancestor of Jesus! Anointed as a young shepherd, David defeated Goliath, united Israel in Jerusalem, and composed timeless Psalms of joy and repentance. His son Solomon built the First Temple on Mount Moriah and gathered Proverbs of wisdom.",
            fullStoryEs = "Tras entrar en la Tierra Prometida con Josué, Israel fue guiado por jueces como Débora, Gedeón (quien erigió el altar «Yahveh Shalom») y el profeta Samuel. En medio de esa época brilla la historia de Rut, viuda moabita cuya fidelidad la convirtió en bisabuela del rey David y antepasada de Jesús. Ungido siendo joven pastor, David venció a Goliat, unió a Israel en Jerusalén y compuso Salmos eternos. Su hijo Salomón edificó el Primer Templo y reunió los Proverbios.",
            keyFiguresEn = "Joshua, Deborah, Gideon, Ruth & Naomi, Samuel, King David, King Solomon",
            keyFiguresEs = "Josué, Débora, Gedeón, Rut y Noemí, Samuel, Rey David, Rey Salomón",
            scriptureAndHistoricalRefs = "Joshua; Judges; Ruth; 1–2 Samuel; 1 Kings 1–11; Psalms; Proverbs; Tel Dan Stele (9th c. BC confirming 'House of David')",
            whyDifferencesMatterEn = "Psalm numbering differs by one across much of the Psalter because Catholic/Orthodox Bibles follow the Greek Septuagint/Vulgate numbering (joining Psalms 9 & 10), while Hebrew/Protestant Bibles separate them.",
            whyDifferencesMatterEs = "La numeración de los Salmos varía en un número en gran parte del Salterio porque la tradición católica/ortodoxa siguió la Septuaginta/Vulgata (uniendo los Salmos 9 y 10), mientras la hebrea los separa."
        ),
        BibleHistoryChapter(
            id = "hist_04_prophets_exile",
            eraBadge = "c. 930 – 516 BC",
            titleEn = "4. The Prophets, Babylonian Exile & Return to Jerusalem",
            titleEs = "4. Los Profetas, el Exilio en Babilonia y el Regreso a Jerusalén",
            narrativeEn = "When the kingdom divided and Jerusalem fell to Babylon (586 BC), prophets like Elijah, Isaiah, Jeremiah, Ezekiel, and Daniel kept hope alive—foretelling a Suffering Servant and a New Covenant written on human hearts.",
            narrativeEs = "Cuando el reino se dividió y Jerusalén cayó ante Babilonia (586 a. C.), profetas como Elías, Isaías, Jeremías, Ezequiel y Daniel mantuvieron viva la esperanza de la Nueva Alianza.",
            fullStoryEn = "After Solomon, the kingdom split into Israel (north) and Judah (south). Bold prophets spoke truth to kings and defended widows and the poor: Elijah heard God's gentle whisper on Mount Horeb; Isaiah beheld angels singing 'Holy, Holy, Holy' and prophesied Immanuel and the Suffering Servant (Isaiah 53); Jeremiah wept over Jerusalem yet promised a New Covenant written in hearts. In 586 BC Nebuchadnezzar destroyed the Temple and carried Judah into Babylon, where Daniel prayed faithfully in the lions' den and Esther saved her people in Persia. In 538 BC King Cyrus decreed Israel's return, and Ezra and Nehemiah rebuilt the Temple, walls, and public reading of Scripture.",
            fullStoryEs = "Tras Salomón, el reino se dividió en Israel y Judá. Profetas valientes defendieron a los pobres y anunciaron justicia: Elías escuchó la brisa suave de Dios en el Horeb; Isaías profetizó a Emmanuel y al Siervo Sufriente (Isaías 53); Jeremías anunció la Nueva Alianza escrita en el corazón. En 586 a. C., Nabucodonosor destruyó el Templo y llevó al pueblo a Babilonia, donde Daniel permaneció fiel en el foso de los leones y Ester salvó a su pueblo. En 538 a. C., Ciro permitió el regreso y Esdras y Nehemías reconstruyeron Jerusalén.",
            keyFiguresEn = "Elijah, Elisha, Isaiah, Jeremiah, Ezekiel, Daniel, Queen Esther, Ezra, Nehemiah",
            keyFiguresEs = "Elías, Eliseo, Isaías, Jeremías, Ezequiel, Daniel, Reina Ester, Esdras, Nehemías",
            scriptureAndHistoricalRefs = "1–2 Kings; Isaiah 53; Jeremiah 31:31–34; Daniel 1–6; Esther; Ezra–Nehemiah; Cyrus Cylinder (539 BC, British Museum) & Ketef Hinnom Silver Amulets (c. 600 BC)",
            whyDifferencesMatterEn = "Parts of Daniel (2:4–7:28) and Ezra (4:8–6:18) were written in Imperial Aramaic rather than Hebrew, reflecting the bilingual life of the Babylonian and Persian periods.",
            whyDifferencesMatterEs = "Partes de Daniel y Esdras se escribieron en arameo imperial en lugar de hebreo, reflejando la vida bilingüe del exilio en Babilonia y Persia."
        ),
        BibleHistoryChapter(
            id = "hist_05_septuagint_dss",
            eraBadge = "c. 250 BC – 70 AD",
            titleEn = "5. The Greek Septuagint (LXX), Maccabees & Dead Sea Scrolls",
            titleEs = "5. La Septuaginta Griega (LXX), los Macabeos y los Rollos del Mar Muerto",
            narrativeEn = "In Alexandria, Jewish scholars translated the Hebrew Bible into Greek (the Septuagint), while scribes at Qumran hid hundreds of ancient scrolls in desert caves—confirming astonishing biblical accuracy across 2,000 years.",
            narrativeEs = "En Alejandría se tradujo el Antiguo Testamento al griego (Septuaginta), mientras en Qumrán se ocultaron cientos de rollos que confirmaron su asombrosa fidelidad bimilenaria.",
            fullStoryEn = "As Greek became the international language of the Mediterranean after Alexander the Great, Jewish communities in Alexandria translated the Scriptures into Greek—known as the Septuagint (LXX, 'Seventy'). It preserved seven treasured books alongside the Hebrew Scriptures: Tobit, Judith, Wisdom, Sirach, Baruch, and 1–2 Maccabees (which tells the story of the Temple rededication celebrated at Hanukkah!). In 1947 a young Bedouin shepherd tossed a stone into a cave near Qumran and heard pottery shatter—discovering the Dead Sea Scrolls, including the Great Isaiah Scroll (c. 125 BC), matching our modern Bible word-for-word with remarkable fidelity.",
            fullStoryEs = "Cuando el griego se volvió lengua universal del Mediterráneo, eruditos judíos de Alejandría tradujeron la Escritura al griego (la Septuaginta o LXX), preservando también Tobías, Judit, Sabiduría, Eclesiástico, Baruc y 1–2 Macabeos (origen de Jánuca). En 1947 un joven pastor descubrió en las cuevas de Qumrán los Rollos del Mar Muerto —incluido el Gran Rollo de Isaías (c. 125 a. C.)—, confirmando la fidelidad extraordinaria del texto bíblico.",
            keyFiguresEn = "Alexandrian Translators, Judas Maccabeus, Ben Sira (Sirach), Qumran Scribes",
            keyFiguresEs = "Traductores de Alejandría, Judas Macabeo, Ben Sirá, Escribas de Qumrán",
            scriptureAndHistoricalRefs = "Tobit; Wisdom 2–3; 1–2 Maccabees; John 10:22 (Feast of Dedication / Hanukkah); Great Isaiah Scroll (1QIsaᵃ, Israel Museum)",
            whyDifferencesMatterEn = "This historic era explains Christian Old Testament book counts: Catholic Bibles keep 73 books (Septuagint heritage), Orthodox 76–79, Ethiopian Tewahedo 81 (including 1 Enoch & Jubilees), and Protestant/JW Bibles 66 (later Hebrew Masoretic canon).",
            whyDifferencesMatterEs = "Esta época explica los distintos cánones: Biblias católicas (73 libros, tradición Septuaginta), ortodoxas (76–79), etíope (81 con 1 Enoc y Jubileos) y protestantes/TNM (66 libros, canon hebreo masorético)."
        ),
        BibleHistoryChapter(
            id = "hist_06_jesus_four_gospels",
            eraBadge = "c. 4 BC – 95 AD",
            titleEn = "6. Jesus of Nazareth & The Four Gospels (Matthew, Mark, Luke, John)",
            titleEs = "6. Jesús de Nazaret y los Cuatro Evangelios (Mateo, Marcos, Lucas, Juan)",
            narrativeEn = "Jesus preached the Kingdom of God in Galilean Aramaic, healed the brokenhearted, gave His life on the Cross, and rose on Easter morning. Eyewitness apostles and companions wrote four complementary portraits in Koine Greek.",
            narrativeEs = "Jesús predicó el Reino de Dios en arameo galileo, sanó a los enfermos, entregó Su vida en la Cruz y resucitó en Pascua. Los apóstoles y testigos escribieron cuatro Evangelios complementarios en griego koiné.",
            fullStoryEn = "In Bethlehem under Roman rule, Mary gave birth to Jesus, fulfilling centuries of prophetic hope. For three years Jesus walked Galilee and Judea teaching the Beatitudes, telling unforgettable parables (the Good Samaritan, the Prodigal Son), welcoming children and outcasts, and revealing God as loving 'Abba.' After His Last Supper, Crucifixion, and Resurrection, four inspired authors preserved His story from distinct eyewitness vantage points: Mark's vivid, urgent account rooted in Peter's preaching; Matthew's portrait of Jesus as Israel's Messiah; Luke the physician's tender gospel of mercy for all nations; and John's deep meditation on Jesus as the eternal Word made flesh.",
            fullStoryEs = "En Belén nació Jesús de María, cumpliendo siglos de promesas. Durante tres años recorrió Galilea y Judea enseñando las Bienaventuranzas, narrando parábolas inolvidables (el Buen Samaritano, el Hijo Pródigo) y revelando a Dios como Padre tierno («Abba»). Tras Su Última Cena, Crucifixión y Resurrección, cuatro autores inspirados preservaron Su historia: Marcos (dinámico, ligado a Pedro), Mateo (el Mesías esperado), Lucas (médico de la misericordia universal) y Juan (el Verbo eterno hecho carne).",
            keyFiguresEn = "Jesus Christ, Holy Mother Mary, St. Joseph, St. Matthew, St. Mark, St. Luke, St. John, St. Mary Magdalene",
            keyFiguresEs = "Jesucristo, Santa Madre María, San José, San Mateo, San Marcos, San Lucas, San Juan, Santa María Magdalena",
            scriptureAndHistoricalRefs = "Matthew 1–28; Mark 1–16; Luke 1–24; John 1–21; Rylands Papyrus P52 (c. 125 AD, oldest surviving Gospel fragment — John 18:31–33)",
            whyDifferencesMatterEn = "Because Jesus spoke Aramaic while the Gospels were written in Koine Greek, treasured Aramaic phrases remain right inside the Greek text—like 'Abba', 'Talitha koum' ('Little girl, arise'), and 'Ephphatha' ('Be opened').",
            whyDifferencesMatterEs = "Como Jesús hablaba arameo y los Evangelios se escribieron en griego koiné, conservan frases arameas originales como «Abba», «Talita cum» y «Efetá»."
        ),
        BibleHistoryChapter(
            id = "hist_07_acts_paul_epistles",
            eraBadge = "c. 33 – 96 AD",
            titleEn = "7. Pentecost, Acts of the Apostles, Paul's Letters & Revelation",
            titleEs = "7. Pentecostés, Hechos de los Apóstoles, Cartas de Pablo y Apocalipsis",
            narrativeEn = "Empowered at Pentecost, Peter, Paul, James, John, and women co-workers like Phoebe and Priscilla carried the Gospel across the Roman Empire, writing pastoral letters that became the New Testament Epistles.",
            narrativeEs = "Impulsados por Pentecostés, Pedro, Pablo, Santiago, Juan y colaboradoras como Febe y Priscila llevaron el Evangelio por el Mediterráneo, escribiendo las cartas del Nuevo Testamento.",
            fullStoryEn = "Fifty days after Easter, the Holy Spirit descended on the disciples in Jerusalem, igniting a joyful movement across languages and nations. Saul of Tarsus encountered the risen Christ on the road to Damascus and became St. Paul—traveling thousands of miles by sea and road to plant communities in Corinth, Philippi, Ephesus, Thessalonica, and Rome. His letters—carried by faithful couriers like Phoebe (Romans 16:1)—answered real family, ethical, and spiritual questions and gave humanity the Hymn of Love (1 Corinthians 13). Finally, exiled on the island of Patmos, John recorded Revelation: a vision of God wiping away every tear forever.",
            fullStoryEs = "Cincuenta días después de Pascua, el Espíritu Santo descendió en Jerusalén impulsando la misión a todas las naciones. Saulo de Tarso encontró a Cristo resucitado camino a Damasco y se convirtió en San Pablo, recorriendo miles de kilómetros y escribiendo cartas pastorales —llevadas por mensajeras fieles como Febe (Romanos 16:1)— incluyendo el Himno al Amor (1 Corintios 13). Exiliado en Patmos, Juan escribió el Apocalipsis, promesa de que Dios enjugará toda lágrima.",
            keyFiguresEn = "St. Peter, St. Paul, St. Barnabas, St. Stephen, St. Phoebe, Priscilla & Aquila, St. Timothy, St. James, St. John",
            keyFiguresEs = "San Pedro, San Pablo, San Bernabé, San Esteban, Santa Febe, Priscila y Aquila, San Timoteo, Santiago, San Juan",
            scriptureAndHistoricalRefs = "Acts 1–28; Romans 8 & 16; 1 Corinthians 13; Revelation 21:1–5; Chester Beatty Papyri P45/P46 (c. 200 AD, earliest collected letters of Paul)",
            whyDifferencesMatterEn = "Paul's Greek letters were written to be read aloud to whole house-churches—so dynamic translations smooth long Greek sentences into warm spoken rhythms, while literal ones preserve every grammatical link.",
            whyDifferencesMatterEs = "Las cartas de Pablo se escribieron para leerse en voz alta en las comunidades; las traducciones dinámicas reflejan ese ritmo cercano y las literales conservan cada enlace gramatical."
        ),
        BibleHistoryChapter(
            id = "hist_08_early_canon_codices",
            eraBadge = "c. 100 – 400 AD",
            titleEn = "8. From Scrolls to Codices, Early Canon & Great Uncial Manuscripts",
            titleEs = "8. De Rollos a Códices, Formación del Canon y Grandes Manuscritos",
            narrativeEn = "Early Christians pioneered the bound book ('codex') so congregations could flip quickly between Old and New Testament passages, culminating in masterpieces like Codex Vaticanus, Codex Sinaiticus, and the Garima Gospels.",
            narrativeEs = "Los primeros cristianos popularizaron el libro encuadernado («códice») para consultar fácilmente toda la Escritura, creando tesoros como el Códice Vaticano, Sinaítico y los Evangelios de Garima.",
            fullStoryEn = "During centuries of Roman persecution, Christians risked their lives to copy and protect Scripture. Rather than bulky scrolls, they adopted the stitched 'codex'—the ancestor of every modern book! Bishops and councils across East and West discerned which writings truly came from the Apostles: St. Athanasius's 367 AD Easter Letter listed all 27 New Testament books for the first time, ratified by the Councils of Rome (382), Hippo (393), and Carthage (397). Around this same era, master scribes crafted the full-Bible Greek parchment codices Sinaiticus and Vaticanus, the Syriac Aramaic Peshitta, and Ethiopia's illuminated Garima Gospels.",
            fullStoryEs = "Durante siglos de persecución, los cristianos arriesgaron su vida para copiar la Escritura y adoptaron el códice encuadernado, antepasado del libro moderno. En su Carta Pascual del año 367, San Atanasio enumeró por primera vez los 27 libros exactos del Nuevo Testamento, confirmados en Roma (382), Hipona (393) y Cartago (397). En esta era nacieron el Códice Sinaítico, el Vaticano, la Peshitta aramea y los Evangelios de Garima en Etiopía.",
            keyFiguresEn = "St. Irenaeus, St. Athanasius of Alexandria, St. Ephrem the Syrian, Abba Garima, Eusebius of Caesarea",
            keyFiguresEs = "San Ireneo, San Atanasio de Alejandría, San Efrén el Sirio, Abba Garima, Eusebio de Cesarea",
            scriptureAndHistoricalRefs = "2 Peter 3:15–16; St. Athanasius Festal Letter 39 (367 AD); Codex Vaticanus (c. 325 AD); Codex Sinaiticus (c. 350 AD); Garima Gospels (c. 390–660 AD)",
            whyDifferencesMatterEn = "Modern critical editions compare over 5,800 Greek New Testament manuscripts plus 10,000+ Latin and Syriac copies—making the Bible by far the best-attested book of all antiquity.",
            whyDifferencesMatterEs = "Las ediciones críticas modernas comparan más de 5.800 manuscritos griegos y miles en latín, siríaco y copto, haciendo de la Biblia el texto mejor atestiguado de toda la antigüedad."
        ),
        BibleHistoryChapter(
            id = "hist_09_jerome_vulgate_scriptoria",
            eraBadge = "382 – 1380 AD",
            titleEn = "9. St. Jerome's Latin Vulgate & Illuminated Monastic Scriptoria",
            titleEs = "9. La Vulgata Latina de San Jerónimo y los Monasterios Copistas",
            narrativeEn = "Working in a quiet cave in Bethlehem, St. Jerome translated the entire Bible from Hebrew and Greek into everyday Latin—the Vulgate—copied for a thousand years with breathtaking artistry in monasteries worldwide.",
            narrativeEs = "Desde una cueva en Belén, San Jerónimo tradujo toda la Biblia del hebreo y griego al latín común —la Vulgata—, copiada con arte sublime durante mil años en monasterios.",
            fullStoryEn = "In 382 AD, Pope St. Damasus I commissioned St. Jerome—assisted by brilliant women scholars St. Paula and St. Eustochium—to produce a trustworthy Latin Bible directly from the original Hebrew and Greek. Jerome famously wrote, 'Ignorance of Scripture is ignorance of Christ.' For the next millennium, Benedictine, Irish, Byzantine, Ethiopian, and Syrian monks and nuns spent years copying a single Bible by candlelight on calfskin vellum, illuminating pages with lapis lazuli and gold leaf in masterpieces like the Book of Kells, Lindisfarne Gospels, and Codex Amiatinus.",
            fullStoryEs = "En el año 382, el Papa San Dámaso encargó a San Jerónimo —acompañado por las eruditas Santa Paula y Santa Eustoquio— traducir la Biblia al latín desde el hebreo y griego originales. Jerónimo afirmó: «Desconocer la Escritura es desconocer a Cristo». Durante mil años, monjes y monjas copiaron la Biblia a la luz de las velas creando obras inmortales como el Libro de Kells y los Evangelios de Lindisfarne.",
            keyFiguresEn = "St. Jerome, St. Paula & St. Eustochium, Pope St. Damasus I, St. Bede the Venerable, St. Cyril & St. Methodius",
            keyFiguresEs = "San Jerónimo, Santa Paula y Santa Eustoquio, Papa San Dámaso, San Beda el Venerable, San Cirilo y San Metodio",
            scriptureAndHistoricalRefs = "St. Jerome Prologue to Isaiah (c. 405 AD); Book of Kells (c. 800 AD, Trinity College Dublin); Lindisfarne Gospels (c. 715 AD)",
            whyDifferencesMatterEn = "Classic Catholic editions like Douay-Rheims and Félix Torres Amat lovingly echo the rhythmic phrasing of Jerome's Vulgate, while modern Catholic Bibles (NABRE, RSV-2CE, Biblia de Jerusalén) translate directly from Hebrew, Aramaic, and Greek.",
            whyDifferencesMatterEs = "Ediciones clásicas como Douay-Rheims y Torres Amat reflejan la cadencia de la Vulgata, mientras las Biblias católicas actuales traducen directamente del hebreo, arameo y griego."
        ),
        BibleHistoryChapter(
            id = "hist_10_wycliffe_gutenberg_tyndale",
            eraBadge = "1382 – 1569 AD",
            titleEn = "10. Wycliffe, Gutenberg's Press, Tyndale & Spanish Biblia del Oso",
            titleEs = "10. Wycliffe, la Imprenta de Gutenberg, Tyndale y la Biblia del Oso",
            narrativeEn = "Johannes Gutenberg's 1455 printing press transformed Scripture from a rare monastery treasure into a book every household could hold—sparking landmark vernacular translations in English, German, and Spanish.",
            narrativeEs = "La imprenta de Gutenberg (1455) llevó la Escritura a millones de hogares, impulsando traducciones históricas al inglés, alemán y español.",
            fullStoryEn = "In 1382 John Wycliffe's circle produced the first full hand-copied English Bible. Then in 1455, in Mainz, Germany, Johannes Gutenberg invented movable metal type—and the very first major printed book in Western history was the 42-line Latin Bible! Soon Erasmus published a printed Greek New Testament (1516); Martin Luther translated a vivid German Bible (1522–1534); William Tyndale gave English unforgettable phrases ('Let there be light', 'my brother's keeper') before his 1536 martyrdom praying 'Lord, open the King of England's eyes'; and in 1569 Casiodoro de Reina published the first complete Spanish Bible from the original languages—the famous Biblia del Oso ('Bear Bible'), later revised by Cipriano de Valera in 1602!",
            fullStoryEs = "En 1382 el círculo de John Wycliffe produjo la primera Biblia completa en inglés. En 1455, Johannes Gutenberg inventó la imprenta de tipos móviles y su primer gran libro fue la Biblia de 42 líneas. Pronto Erasmo publicó el Nuevo Testamento griego (1516), Lutero tradujo la Biblia al alemán, William Tyndale forjó la prosa bíblica inglesa (1526) y en 1569 Casiodoro de Reina publicó en Basilea la primera Biblia completa en español desde los idiomas originales: la célebre Biblia del Oso, revisada en 1602 por Cipriano de Valera.",
            keyFiguresEn = "John Wycliffe, Johannes Gutenberg, Desiderius Erasmus, Martin Luther, William Tyndale, Casiodoro de Reina, Cipriano de Valera",
            keyFiguresEs = "John Wycliffe, Johannes Gutenberg, Erasmo de Róterdam, Martín Lutero, William Tyndale, Casiodoro de Reina, Cipriano de Valera",
            scriptureAndHistoricalRefs = "Gutenberg 42-Line Bible (1455); Tyndale New Testament (1526); Biblia del Oso (Basel, 1569); Complutensian Polyglot Bible (Alcalá, Spain, 1514–1517)",
            whyDifferencesMatterEn = "Printing dramatically lowered costs and spread literacy worldwide, while encouraging scholars across traditions to compare Hebrew, Greek, Aramaic, and Latin manuscripts side by side.",
            whyDifferencesMatterEs = "La imprenta democratizó la lectura bíblica y motivó a eruditos de todas las tradiciones a comparar los textos hebreos, arameos, griegos y latinos."
        ),
        BibleHistoryChapter(
            id = "hist_11_douay_kjv_global",
            eraBadge = "1582 – 1900 AD",
            titleEn = "11. Douay-Rheims, King James (1611) & Global Vernacular Missions",
            titleEs = "11. Douay-Rheims, King James (1611) y Biblias para Todas las Lenguas",
            narrativeEn = "English Catholic scholars completed Douay-Rheims (1582–1610), Anglican and Puritan scholars crafted the poetic King James Version (1611), and missionaries translated Scripture into hundreds of world languages.",
            narrativeEs = "Eruditos católicos completaron la Biblia Douay-Rheims (1582–1610), la King James (1611) marcó el idioma inglés, y misioneros tradujeron la Biblia a cientos de lenguas del mundo.",
            fullStoryEn = "During the Elizabethan era, exiled Catholic scholars at Rheims and Douay produced the English Douay-Rheims Bible (1582–1610)—treasured for centuries and thoughtfully revised by Bishop Richard Challoner in 1750. Just one year later, 47 scholars commissioned by King James I published the 1611 King James Version (Authorized Version), drawing deeply on Tyndale and Douay-Rheims to shape English poetry, music, and law for four centuries. In the Spanish-speaking world, Scío de San Miguel (1793) and Torres Amat (1825) brought complete Catholic Bibles into homes, while the 1800s saw Scripture translated across Asia, Africa, the Pacific, and Indigenous languages of the Americas.",
            fullStoryEs = "Eruditos católicos en Reims y Douai publicaron la Biblia Douay-Rheims (1582–1610), revisada por el obispo Challoner en 1750. En 1611, 47 eruditos publicaron la King James Version, moldeando la literatura inglesa por cuatro siglos. En el mundo hispano, Scío de San Miguel (1793) y Torres Amat (1825) acercaron Biblias católicas completas a las familias, mientras en el siglo XIX la Escritura se tradujo a cientos de idiomas en América, África y Asia.",
            keyFiguresEn = "Gregory Martin, Bishop Richard Challoner, Lancelot Andrewes, Felipe Scío de San Miguel, Félix Torres Amat",
            keyFiguresEs = "Gregory Martin, Obispo Richard Challoner, Lancelot Andrewes, Felipe Scío de San Miguel, Félix Torres Amat",
            scriptureAndHistoricalRefs = "Douay-Rheims Bible (1582–1610); King James Version (1611); Biblia Scío (1793); American Standard Version (1901)",
            whyDifferencesMatterEn = "Early modern Bibles used majestic Elizabethan English ('thee/thou') and older Greek editions (Textus Receptus), which gives them timeless liturgical beauty alongside newer manuscript discoveries.",
            whyDifferencesMatterEs = "Las Biblias clásicas emplean un lenguaje solemne tradicional y ediciones griegas de su tiempo, aportando belleza litúrgica junto a las traducciones contemporáneas."
        ),
        BibleHistoryChapter(
            id = "hist_12_modern_archaeology_translations",
            eraBadge = "1901 – Present",
            titleEn = "12. Modern Manuscripts, Global Translations & Multi-Tradition Editions",
            titleEs = "12. Arqueología Moderna y Traducciones Contemporáneas Globales",
            narrativeEn = "With the Dead Sea Scrolls, Oxyrhynchus papyri, and international scholarship, the Bible is now translated into over 3,700 languages—encompassing Catholic, Orthodox, Protestant, LDS, and Jehovah's Witnesses editions.",
            narrativeEs = "Gracias a los Rollos del Mar Muerto y papiros antiguos, hoy la Biblia existe en más de 3.700 idiomas, incluyendo ediciones católicas, ortodoxas, protestantes, SUD y de los Testigos de Jehová.",
            fullStoryEn = "The 20th and 21st centuries witnessed a golden age of biblical discovery and collaboration. After the Dead Sea Scrolls (1947) and early papyrus codices emerged, Catholic, Orthodox, Protestant, and Jewish scholars worked together on landmark translations: Biblia de Jerusalén, NABRE, RSV/NRSV, NIV, ESV, NLT, Nueva Versión Internacional, and Dios Habla Hoy. Alongside these, The Church of Jesus Christ of Latter-day Saints published richly cross-referenced KJV/Reina-Valera study editions with the Book of Mormon, and Jehovah's Witnesses published the New World Translation in over 290 languages. Today, every person can read God's Word clearly in their own mother tongue!",
            fullStoryEs = "Los siglos XX y XXI trajeron una edad de oro en descubrimientos bíblicos y traducción: tras los Rollos del Mar Muerto surgieron la Biblia de Jerusalén, NABRE, RSV, NVI, ESV, NTV y Dios Habla Hoy. Asimismo, los Santos de los Últimos Días publicaron ediciones de estudio con el Libro de Mormón y los Testigos de Jehová tradujeron la Traducción del Nuevo Mundo a más de 290 idiomas. Hoy miles de millones leen la Palabra en su lengua materna.",
            keyFiguresEn = "École Biblique of Jerusalem, Modern Ecumenical Translators, Wycliffe & United Bible Societies, Global Faith Communities",
            keyFiguresEs = "Escuela Bíblica de Jerusalén, Traductores Ecuménicos Modernos, Sociedades Bíblicas y Comunidades de Fe Globales",
            scriptureAndHistoricalRefs = "Isaiah 40:8 ('The word of our God stands forever'); Dead Sea Scrolls Digital Archive; Over 3,700 Languages Translated Worldwide",
            whyDifferencesMatterEn = "Three Translation Styles Explain Most Differences:\n• Word-for-Word (Literal: KJV, ASV, ESV, NASB, LBLA, RSV-2CE) — closest to Hebrew/Greek structure.\n• Balanced / Thought-for-Thought (WEB, NABRE, NIV, NLT, NWT, NVI, BJ) — natural clarity in modern language.\n• Easy Family Reading (BBE, CEV, DHH, TLA, PDT) — warm everyday speech ideal for kids and families.",
            whyDifferencesMatterEs = "Tres Estilos Explican la Mayoría de Diferencias:\n• Literal Palabra por Palabra (RVR, LBLA, KJV, ESV, RSV-2CE) — fiel a la estructura original.\n• Equivalencia Dinámica (BJ, NVI, NTV, TNM, NABRE) — claridad natural en lenguaje actual.\n• Lectura Sencilla Familiar (DHH, TLA, PDT) — lenguaje cercano ideal para niños y familias."
        )
    )

    // ==================== JEHOVAH'S WITNESSES FAITH & PERSPECTIVES ====================
    val jehovahsWitnessTopics: List<JehovahsWitnessPerspectiveTopic> = listOf(
        JehovahsWitnessPerspectiveTopic(
            id = "jw_1_name_jehovah",
            badge = "Divine Name • YHWH",
            titleEn = "1. Honoring God's Personal Name — Jehovah & El Elyon",
            titleEs = "1. Honrar el Nombre Personal de Dios — Jehová y El Elyon",
            scriptureRef = "Psalm 83:18; Exodus 3:14–15; Genesis 14:18; Isaiah 42:8",
            summaryEn = "Jehovah's Witnesses hold deep reverence for God's personal name revealed in the Hebrew Tetragrammaton YHWH—rendered in English and Spanish as 'Jehovah' / 'Jehová'—recognizing Him as El Elyon, the Most High Creator over all the earth.",
            summaryEs = "Los Testigos de Jehová guardan profunda reverencia por el nombre personal de Dios revelado en el Tetragrámaton hebreo YHWH —«Jehová»—, reconociéndolo como El Elyon, el Altísimo Creador sobre toda la tierra.",
            keyPointsEn = "• Believe in one Almighty Creator, Jehovah, who alone deserves exclusive worship (Deuteronomy 6:4; Psalm 83:18).\n• Understand 'Jehovah' to mean 'He Causes to Become'—expressing His limitless faithfulness to fulfill every promise.\n• Restore the divine name in their New World Translation across both Hebrew and Christian Greek Scriptures.",
            keyPointsEs = "• Creen en un único Creador Todopoderoso, Jehová, el único digno de adoración exclusiva (Deuteronomio 6:4; Salmo 83:18).\n• Entienden «Jehová» como «Él Hace que Llegue a Ser», expresando Su fidelidad sin límites.\n• Restauran el nombre divino en la Traducción del Nuevo Mundo a lo largo de toda la Biblia.",
            ecumenicalBridgeEn = "Shared Ground: Across Catholic, Orthodox, Protestant, Jewish, and JW communities, believers unite in praising El Elyon (God Most High) as our loving Creator and Father.",
            ecumenicalBridgeEs = "Puente en Común: Católicos, ortodoxos, protestantes, judíos y Testigos de Jehová coinciden en alabar a El Elyon (Dios Altísimo) como Creador amoroso."
        ),
        JehovahsWitnessPerspectiveTopic(
            id = "jw_2_jesus_ransom",
            badge = "Jesus Christ • Ransom",
            titleEn = "2. Jesus Christ as God's Son, King & Ransom Sacrifice",
            titleEs = "2. Jesucristo como Hijo de Dios, Rey y Sacrificio de Rescate",
            scriptureRef = "John 3:16; Matthew 20:28; 1 Timothy 2:5–6; Luke 22:19",
            summaryEn = "Jehovah's Witnesses follow Jesus Christ as their Leader, Model, and appointed King of God's Kingdom, honoring his perfect ransom sacrifice that opens the way to forgiveness and everlasting life.",
            summaryEs = "Los Testigos de Jehová siguen a Jesucristo como su Líder, Modelo y Rey designado del Reino de Dios, honrando su sacrificio de rescate perfecto que abre el camino al perdón y la vida eterna.",
            keyPointsEn = "• View Jesus as God's firstborn Son and sole Mediator between God and humanity (distinct from the Nicene Trinity doctrine; they view Jesus as subordinate to Jehovah the Father, quoting John 14:28).\n• Observe the Memorial of Christ's Death (Lord's Evening Meal) once each year after sundown on Nisan 14.\n• Strive to imitate Jesus' humility, forgiveness, peacemaking, and love for neighbors every day.",
            keyPointsEs = "• Reconocen a Jesús como el Hijo primogénito de Dios y único Mediador (desde una postura no trinitaria que distingue al Padre como mayor, citando Juan 14:28).\n• Celebran una vez al año la Conmemoración de la Muerte de Cristo el 14 de Nisán al caer el sol.\n• Buscan imitar cada día la humildad, el perdón y el amor al prójimo de Jesús.",
            ecumenicalBridgeEn = "Shared Ground: All Christians treasure Jesus' Sermon on the Mount, his self-giving sacrifice on our behalf, and his command to love God and neighbor.",
            ecumenicalBridgeEs = "Puente en Común: Todos los cristianos atesoran el Sermón de la Montaña, el sacrificio entregado de Jesús y Su mandamiento de amar a Dios y al prójimo."
        ),
        JehovahsWitnessPerspectiveTopic(
            id = "jw_3_kingdom_paradise",
            badge = "God's Kingdom • Hope",
            titleEn = "3. God's Heavenly Kingdom & Everlasting Earthly Paradise",
            titleEs = "3. El Reino Celestial de Dios y el Paraíso Terrenal Eterno",
            scriptureRef = "Matthew 6:9–10; Psalm 37:11, 29; Isaiah 65:21–25; Revelation 21:3–4",
            summaryEn = "Central to Jehovah's Witnesses' message is the Lord's Prayer petition 'Let Your Kingdom come; let Your will take place on earth'—hoping for a restored, peaceful planet free of war, sickness, sorrow, and death.",
            summaryEs = "El eje del mensaje de los Testigos de Jehová es la petición del Padre Nuestro «Venga Tu Reino; hágase Tu voluntad en la tierra», esperando un planeta restaurado libre de guerras, dolor y muerte.",
            keyPointsEn = "• Teach that God's Kingdom is a real heavenly government ruled by Christ and 144,000 co-rulers chosen from humankind.\n• Believe a 'Great Crowd' of faithful people and resurrected loved ones will live forever in joy on a healed paradise Earth (Psalm 37:29).\n• Encourage care for creation, peaceful conduct, and joyful hope even amid global hardship.",
            keyPointsEs = "• Enseñan que el Reino de Dios es un gobierno celestial real dirigido por Cristo junto a 144.000 coherederos.\n• Creen que una «Gran Muchedumbre» fiel y millones de resucitados vivirán para siempre en una tierra paradisíaca sana (Salmo 37:29).\n• Fomentan la esperanza serena, el cuidado de la creación y la paz.",
            ecumenicalBridgeEn = "Shared Ground: Every Christian prays 'Thy Kingdom come, Thy will be done on earth' and longs for the day God wipes away every tear (Revelation 21:4).",
            ecumenicalBridgeEs = "Puente en Común: Todo cristiano ora «Venga Tu Reino, hágase Tu voluntad en la tierra» y anhela el día en que Dios enjugue toda lágrima (Apocalipsis 21:4)."
        ),
        JehovahsWitnessPerspectiveTopic(
            id = "jw_4_scripture_ministry",
            badge = "Bible Study • Witnessing",
            titleEn = "4. Personal Bible Study, Kingdom Halls & Global Ministry",
            titleEs = "4. Estudio Bíblico Personal, Salones del Reino y Ministerio Global",
            scriptureRef = "2 Timothy 3:16–17; Matthew 28:19–20; Acts 20:20",
            summaryEn = "Jehovah's Witnesses treat the 66-book Bible as their sole rule of faith and practice, gathering twice weekly in welcoming Kingdom Halls and offering free personal Bible studies worldwide.",
            summaryEs = "Los Testigos de Jehová consideran la Biblia de 66 libros como su única norma de fe, reuniéndose dos veces por semana en los Salones del Reino y ofreciendo cursos bíblicos gratuitos en todo el mundo.",
            keyPointsEn = "• Publish Bible study materials, audio, and sign-language videos free of charge in over 1,000 languages at JW.org.\n• Maintain no paid clergy class and take no collection plates; congregations are served by unpaid volunteer elders and ministerial servants.\n• Engage warmly in door-to-door and public cart ministry to share Scripture's comfort with anyone interested.",
            keyPointsEs = "• Publican materiales bíblicos, audios y videos en lengua de señas gratuitos en más de 1.000 idiomas en JW.org.\n• No tienen clero remunerado ni pasan colectas; las congregaciones son servidas por ancianos y siervos voluntarios.\n• Comparten el consuelo bíblico de casa en casa y en espacios públicos con respeto.",
            ecumenicalBridgeEn = "Shared Ground: Deep love for reading the Bible together as a family and making Scripture accessible in every human language.",
            ecumenicalBridgeEs = "Puente en Común: El amor profundo por estudiar la Biblia en familia y llevar la Escritura a todos los idiomas del mundo."
        ),
        JehovahsWitnessPerspectiveTopic(
            id = "jw_5_peace_family",
            badge = "Peace • Family Ethics",
            titleEn = "5. Christian Neutrality, Peacemaking & Family Values",
            titleEs = "5. Neutralidad Cristiana, Paz y Valores Familiares",
            scriptureRef = "Isaiah 2:4; John 13:34–35; Ephesians 5:22–6:4; Romans 13:1",
            summaryEn = "Committed to beating 'swords into plowshares' (Isaiah 2:4), Jehovah's Witnesses practice political neutrality, refuse military combat, obey civil laws conscientiously, and emphasize warm, faithful family life.",
            summaryEs = "Comprometidos con convertir «espadas en rejas de arado» (Isaías 2:4), los Testigos de Jehová practican la neutralidad política, rechazan la guerra, respetan las leyes civiles y cultivan familias unidas.",
            keyPointsEn = "• Refuse participation in war or violent conflict across all nations, viewing fellow believers everywhere as one global brotherhood.\n• Emphasize honesty in work, marital fidelity, gentle parenting, sobriety, and disaster-relief solidarity.\n• Respect medical care deeply while abstaining from blood transfusions based on Acts 15:28–29 (supporting bloodless medical alternatives).",
            keyPointsEs = "• Rechazan participar en guerras o conflictos armados, viendo a la humanidad con vocación de paz fraternal.\n• Promueven la honradez laboral, la fidelidad matrimonial, la crianza afectuosa y la ayuda ante desastres.\n• Valoran la medicina moderna absteniéndose de transfusiones de sangre según Hechos 15:28–29 (impulsando medicina sin sangre).",
            ecumenicalBridgeEn = "Shared Ground: Honesty, faithfulness in marriage, protecting children, helping neighbors in disaster, and praying for a world without war.",
            ecumenicalBridgeEs = "Puente en Común: La honradez, la fidelidad familiar, la protección de los niños, la ayuda solidaria y el anhelo de un mundo sin guerras."
        )
    )
}
