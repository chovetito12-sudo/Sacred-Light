package com.example.data.offline

enum class CatechismPillar(
    val shortLabelEn: String,
    val shortLabelEs: String,
    val fullTitleEn: String,
    val fullTitleEs: String,
    val cccSpan: String
) {
    PART_1_CREED(
        shortLabelEn = "Part I: Creed",
        shortLabelEs = "Parte I: Credo",
        fullTitleEn = "Part One: The Profession of Faith (The Creed)",
        fullTitleEs = "Primera Parte: La Profesión de la Fe (El Credo)",
        cccSpan = "CCC §§ 1–1065"
    ),
    PART_2_SACRAMENTS(
        shortLabelEn = "Part II: Sacraments",
        shortLabelEs = "Parte II: Sacramentos",
        fullTitleEn = "Part Two: The Celebration of the Christian Mystery (Liturgy & 7 Sacraments)",
        fullTitleEs = "Segunda Parte: La Celebración del Misterio Cristiano (Liturgia y 7 Sacramentos)",
        cccSpan = "CCC §§ 1066–1690"
    ),
    PART_3_LIFE_IN_CHRIST(
        shortLabelEn = "Part III: Life in Christ",
        shortLabelEs = "Parte III: Vida en Cristo",
        fullTitleEn = "Part Three: Life in Christ (Beatitudes, Virtues & 10 Commandments)",
        fullTitleEs = "Tercera Parte: La Vida en Cristo (Bienaventuranzas, Virtudes y 10 Mandamientos)",
        cccSpan = "CCC §§ 1691–2557"
    ),
    PART_4_PRAYER(
        shortLabelEn = "Part IV: Prayer",
        shortLabelEs = "Parte IV: Oración",
        fullTitleEn = "Part Four: Christian Prayer (Tradition & The Our Father)",
        fullTitleEs = "Cuarta Parte: La Oración Cristiana (Tradición y El Padre Nuestro)",
        cccSpan = "CCC §§ 2558–2865"
    )
}

data class FullCatechismSection(
    val id: String,
    val pillar: CatechismPillar,
    val divisionLabelEn: String,
    val divisionLabelEs: String,
    val cccRange: String,
    val titleEn: String,
    val titleEs: String,
    val scriptureAnchors: String,
    val fullTeachingEn: String,
    val fullTeachingEs: String,
    val keyArticlesEn: List<String>,
    val keyArticlesEs: List<String>,
    val livingPracticeEn: String,
    val livingPracticeEs: String
)

/**
 * Complete 4-Part Catechism of the Catholic Church (CCC §§ 1–2865) organized faithfully
 * by every Part, Section, Chapter, Creed Article (1–12), Sacrament (1–7),
 * Commandment (1–10), and Our Father Petition (1–7) — 100% offline and bilingual (EN & ES).
 */
object OfflineFullCatechismData {

    private val coreSections: List<FullCatechismSection> = listOf(
        // =========================================================================
        // PART ONE: THE PROFESSION OF FAITH (CCC §§ 1–1065)
        // =========================================================================
        FullCatechismSection(
            id = "ccc_p1_prologue",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Prologue & Part I • Section 1 • Ch. 1",
            divisionLabelEs = "Prólogo y Parte I • Sección 1 • Cap. 1",
            cccRange = "CCC §§ 1–49",
            titleEn = "Prologue & Humanity's Capacity for God",
            titleEs = "Prólogo y la Capacidad del Hombre para Dios",
            scriptureAnchors = "Acts 17:27–28 • Romans 1:19–20",
            fullTeachingEn = "God, infinitely perfect and blessed in Himself, freely created humanity to share in His own blessed life. The desire for God is written in the human heart because we are created by God and for God. Through the beauty and order of creation and the voice of human conscience, reason can come to know that God exists as the origin and end of the universe.",
            fullTeachingEs = "Dios, infinitamente perfecto y bienaventurado en sí mismo, creó libremente al ser humano para hacerle partícipe de su vida dichosa. El deseo de Dios está inscrito en el corazón humano porque fuimos creados por Dios y para Dios. Por la belleza de la creación y la conciencia humana, la razón puede reconocer a Dios como origen y fin del universo.",
            keyArticlesEn = listOf(
                "Prologue (§§ 1–25): Catechesis hands on the living faith in four pillars—Creed, Sacraments, Life in Christ, and Prayer.",
                "Desire for God (§§ 27–30): Only in God do human hearts find the truth and happiness they never stop seeking.",
                "Ways of Coming to Know God (§§ 31–38): The physical world and the human person's openness to truth, beauty, and moral goodness point toward the Creator."
            ),
            keyArticlesEs = listOf(
                "Prólogo (§§ 1–25): La catequesis transmite la fe viva en cuatro pilares: Credo, Sacramentos, Vida en Cristo y Oración.",
                "El deseo de Dios (§§ 27–30): Solo en Dios halla el corazón humano la verdad y felicidad que busca sin cesar.",
                "Vías de acceso (§§ 31–38): El mundo creado y la apertura humana a la verdad, la belleza y el bien moral conducen al Creador."
            ),
            livingPracticeEn = "Pause today to notice one wonder of creation and thank God for planting the longing for love inside your heart.",
            livingPracticeEs = "Detente hoy a contemplar una maravilla de la creación y agradece a Dios por sembrar el anhelo de amor en tu corazón."
        ),
        FullCatechismSection(
            id = "ccc_p1_revelation",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 1 • Ch. 2",
            divisionLabelEs = "Parte I • Sección 1 • Cap. 2",
            cccRange = "CCC §§ 50–141",
            titleEn = "God Comes to Meet Humanity: Revelation, Scripture & Tradition",
            titleEs = "Dios al Encuentro del Hombre: Revelación, Escritura y Tradición",
            scriptureAnchors = "Hebrews 1:1–2 • 2 Timothy 3:16 • John 1:14",
            fullTeachingEn = "Out of love, God reveals Himself progressively—to our first parents, through Noah, Abraham, Moses, and the prophets, and fully and definitively in His Son Jesus Christ, the Eternal Word. This single Deposit of Faith is handed on through Sacred Tradition and Sacred Scripture (73 inspired books: 46 Old Testament and 27 New Testament), authentically interpreted by the living Magisterium serving the Word of God.",
            fullTeachingEs = "Por amor, Dios se revela progresivamente —a los primeros padres, a Noé, Abrahán, Moisés y los profetas— y en plenitud definitiva en su Hijo Jesucristo, Palabra eterna. Este único Depósito de la Fe se transmite mediante la Sagrada Tradición y la Sagrada Escritura (73 libros inspirados: 46 del Antiguo y 27 del Nuevo Testamento), interpretadas fielmente por el Magisterio al servicio de la Palabra.",
            keyArticlesEn = listOf(
                "Stages of Revelation (§§ 54–67): Covenant with Noah, call of Abraham, Sinai covenant, fulfilled completely in Christ.",
                "Transmission (§§ 74–100): Sacred Scripture and Sacred Tradition flow from the same divine wellspring and form one sacred deposit.",
                "Sacred Scripture (§§ 101–141): God is the author of Scripture; read both literal and spiritual senses (allegorical, moral, anagogical) in the unity of the whole Bible."
            ),
            keyArticlesEs = listOf(
                "Etapas de la Revelación (§§ 54–67): Alianza con Noé, llamada de Abrahán, Sinaí y plenitud definitiva en Cristo.",
                "Transmisión (§§ 74–100): Escritura y Tradición brotan de la misma fuente divina y forman un solo depósito sagrado.",
                "Sagrada Escritura (§§ 101–141): Dios es el autor de la Biblia; se lee en sentido literal y espiritual en la unidad de toda la Escritura."
            ),
            livingPracticeEn = "Read a short Gospel passage slowly each day (Lectio Divina) asking the Holy Spirit to illuminate your steps.",
            livingPracticeEs = "Lee cada día un breve pasaje del Evangelio (Lectio Divina) pidiendo al Espíritu Santo luz para tus pasos."
        ),
        FullCatechismSection(
            id = "ccc_p1_faith_response",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 1 • Ch. 3",
            divisionLabelEs = "Parte I • Sección 1 • Cap. 3",
            cccRange = "CCC §§ 142–184",
            titleEn = "Humanity's Response to God: 'I Believe' & 'We Believe'",
            titleEs = "La Respuesta del Hombre a Dios: «Creo» y «Creemos»",
            scriptureAnchors = "Luke 1:38 • Hebrews 11:1 • Romans 10:9",
            fullTeachingEn = "Faith is our free, personal adherence of mind and heart to God who reveals Himself—modeled by Abraham, our father in faith, and perfected in the Virgin Mary's 'Let it be done to me according to your word.' Faith is both a supernatural gift of grace and a truly human act harmonious with reason; nobody believes alone, for we receive and profess the faith within the communion of the Church.",
            fullTeachingEs = "La fe es nuestra adhesión libre y personal de mente y corazón al Dios que se revela —ejemplificada en Abrahán y consumada en el «hágase en mí según tu palabra» de la Virgen María—. Es don sobrenatural de la gracia y acto plenamente humano en armonía con la razón; nadie cree solo, pues recibimos y confesamos la fe en comunión con la Iglesia.",
            keyArticlesEn = listOf(
                "Obedience of Faith (§§ 144–149): Abraham's trust and Mary's Fiat stand as the purest models of faith.",
                "Faith and Science (§ 159): There can never be a true contradiction between authentic faith and sound reason because both come from the one God.",
                "Ecclesial Faith (§§ 166–175): 'We believe'—the Church is the mother who first teaches us the language of faith."
            ),
            keyArticlesEs = listOf(
                "Obediencia de la fe (§§ 144–149): La confianza de Abrahán y el Fiat de María son los modelos más puros.",
                "Fe y Ciencia (§ 159): Jamás puede haber contradicción real entre fe auténtica y ciencia verdadera porque ambas proceden del mismo Dios.",
                "Fe eclesial (§§ 166–175): «Creemos»: la Iglesia es la madre que nos enseña el lenguaje de la fe."
            ),
            livingPracticeEn = "Pray slowly: 'Lord, I believe; help my unbelief' (Mark 9:24) whenever questions or worries arise.",
            livingPracticeEs = "Reza con calma: «Señor, creo; ayuda mi poca fe» (Marcos 9, 24) cuando surjan dudas o inquietudes."
        ),
        FullCatechismSection(
            id = "ccc_p1_art1_father_creation",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 2 • Ch. 1 • Article 1",
            divisionLabelEs = "Parte I • Sección 2 • Cap. 1 • Artículo 1",
            cccRange = "CCC §§ 185–421",
            titleEn = "Article 1: I Believe in God the Father Almighty, Creator of Heaven and Earth",
            titleEs = "Artículo 1: Creo en Dios Padre Todopoderoso, Creador del Cielo y de la Tierra",
            scriptureAnchors = "Genesis 1:1–27 • Exodus 3:14 • 1 John 4:8",
            fullTeachingEn = "We confess one God in three Divine Persons—Father, Son, and Holy Spirit—equal in majesty and united in love (the Holy Trinity). God revealed His Name ('I AM WHO I AM') as Truth and Love. Out of pure goodness He created both the invisible spiritual world of Angels and the visible universe, crowning creation with man and woman made in His image and likeness. Though the Fall wounded humanity through original sin, God immediately promised a Redeemer (Protoevangelium, Genesis 3:15).",
            fullTeachingEs = "Confesamos un solo Dios en tres Personas divinas —Padre, Hijo y Espíritu Santo— iguales en majestad y unidas en amor (Santísima Trinidad). Dios reveló su Nombre («Yo Soy el que Soy») como Verdad y Amor. Por pura bondad creó el mundo espiritual de los Ángeles y el universo visible, coronándolo con el hombre y la mujer a su imagen. Aunque la Caída hirió a la humanidad con el pecado original, Dios prometió de inmediato un Redentor (Génesis 3, 15).",
            keyArticlesEn = listOf(
                "The Holy Trinity (§§ 232–267): The central mystery of Christian faith and life—one God in three distinct Persons.",
                "Angels & Creation (§§ 279–354): Angels are personal, spiritual, immortal creatures who glorify God and serve human salvation.",
                "Humanity & The Fall (§§ 355–421): Every human person possesses inviolable dignity as God's image; original sin is healed by Christ's abundant grace."
            ),
            keyArticlesEs = listOf(
                "La Santísima Trinidad (§§ 232–267): Misterio central de la fe cristiana: un solo Dios en tres Personas distintas.",
                "Ángeles y Creación (§§ 279–354): Los ángeles son criaturas espirituales e inmortales que glorifican a Dios y sirven a nuestra salvación.",
                "El ser humano y la Caída (§§ 355–421): Toda persona posee dignidad inviolable como imagen de Dios; el pecado original es sanado por la gracia de Cristo."
            ),
            livingPracticeEn = "Honor the Trinity each time you trace the Sign of the Cross with reverence and gratitude.",
            livingPracticeEs = "Honra a la Santísima Trinidad cada vez que hagas la Señal de la Cruz con reverencia y gratitud."
        ),
        FullCatechismSection(
            id = "ccc_p1_art2_3_jesus_incarnation",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 2 • Ch. 2 • Articles 2–3",
            divisionLabelEs = "Parte I • Sección 2 • Cap. 2 • Artículos 2–3",
            cccRange = "CCC §§ 422–570",
            titleEn = "Articles 2–3: Jesus Christ, Conceived by the Holy Spirit, Born of the Virgin Mary",
            titleEs = "Artículos 2–3: Jesucristo, Concebido por el Espíritu Santo, Nacido de Santa María Virgen",
            scriptureAnchors = "John 1:14 • Luke 1:26–38 • Philippians 2:6–11",
            fullTeachingEn = "Jesus ('God saves') is Christ ('Anointed One'), the Eternal Son of God and true Lord. In the Incarnation, the Son assumed a complete human nature—true God and true man without confusion or division—to reconcile us with God, model holiness, and let us share in the divine nature. Mary is truly Theotokos ('Mother of God'), preserved Immaculate from conception and ever-virgin, who cooperated freely in salvation. Every mystery of Christ's hidden and public life—Nativity, Epiphany, Baptism, Temptation, Kingdom parables, miracles, and Transfiguration—reveals the Father's mercy.",
            fullTeachingEs = "Jesús («Dios salva») es Cristo («Ungido»), Hijo eterno de Dios y Señor. En la Encarnación asumió plenamente nuestra naturaleza humana —verdadero Dios y verdadero hombre— para reconciliarnos con Dios y mostrarnos la santidad. María es verdaderamente Theotokos («Madre de Dios»), Inmaculada y siempre Virgen. Cada misterio de la vida de Jesús —Navidad, Epifanía, Bautismo, parábolas, milagros y Transfiguración— revela la misericordia del Padre.",
            keyArticlesEn = listOf(
                "Why the Word Became Flesh (§§ 456–460): To save us, let us know God's love, be our model of holiness, and make us partakers of the divine nature.",
                "Mary, Mother of God (§§ 484–511): Immaculate Conception, Virginal Conception, and her faithful 'Yes' at the Annunciation.",
                "Mysteries of Christ's Life (§§ 512–570): Everything Jesus did and taught in Nazareth and Galilee was lived for us so we can live it in Him."
            ),
            keyArticlesEs = listOf(
                "Por qué el Verbo se hizo carne (§§ 456–460): Para salvarnos, revelarnos el amor de Dios, ser modelo de santidad y hacernos partícipes de la vida divina.",
                "María, Madre de Dios (§§ 484–511): Inmaculada Concepción, concepción virginal y su «Sí» fiel en la Anunciación.",
                "Misterios de la vida de Cristo (§§ 512–570): Todo lo que Jesús vivió en Nazaret y Galilea lo vivió por nosotros."
            ),
            livingPracticeEn = "Meditate on one Joyful or Luminous Mystery of the Rosary to walk closely alongside Jesus and Mary.",
            livingPracticeEs = "Medita un Misterio Gozoso o Luminoso del Rosario para caminar de cerca junto a Jesús y María."
        ),
        FullCatechismSection(
            id = "ccc_p1_art4_7_paschal_mystery",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 2 • Ch. 2 • Articles 4–7",
            divisionLabelEs = "Parte I • Sección 2 • Cap. 2 • Artículos 4–7",
            cccRange = "CCC §§ 571–682",
            titleEn = "Articles 4–7: Passion, Cross, Descent, Resurrection, Ascension & Return in Glory",
            titleEs = "Artículos 4–7: Pasión, Cruz, Descenso, Resurrección, Ascensión y Regreso Glorioso",
            scriptureAnchors = "1 Corinthians 15:3–4 • John 19:30 • Acts 1:9–11 • Matthew 25:31–46",
            fullTeachingEn = "The Paschal Mystery is the heart of the Gospel. Jesus freely offered His life on the Cross out of boundless love for all humanity—a single redemptive sacrifice conquering sin and death. Descending to the realm of the dead, He proclaimed liberation to the righteous who awaited Him. On the third day He rose bodily from the tomb, authenticating everything He taught and opening eternal life. Ascending to the Father's right hand, He intercedes for us continually and will come again in glory to judge the living and the dead in mercy and truth.",
            fullTeachingEs = "El Misterio Pascual es el corazón del Evangelio. Jesús entregó libremente su vida en la Cruz por amor infinito a toda la humanidad, venciendo el pecado y la muerte. Descendiendo a los infiernos anunció la liberación a los justos que esperaban. Al tercer día resucitó corporalmente, confirmando toda su enseñanza y abriendo la vida eterna. Ascendió a la derecha del Padre, donde intercede sin cesar, y volverá en gloria para juzgar a vivos y muertos.",
            keyArticlesEn = listOf(
                "Article 4 (§§ 571–630): Christ's Passion and Death as the supreme act of loving obedience and universal redemption.",
                "Article 5 (§§ 631–658): Christ descended to the dead to open heaven's gates, and rose bodily on Easter morning as the Firstborn.",
                "Articles 6–7 (§§ 659–682): The Ascension enthrones our humanity in heaven, and Christ will return to renew all creation."
            ),
            keyArticlesEs = listOf(
                "Artículo 4 (§§ 571–630): La Pasión y Muerte de Cristo como acto supremo de amor obediente y redención universal.",
                "Artículo 5 (§§ 631–658): Descenso a la morada de los muertos y Resurrección corporal en la mañana de Pascua.",
                "Artículos 6–7 (§§ 659–682): La Ascensión entroniza nuestra humanidad en el cielo y Cristo volverá para renovar toda la creación."
            ),
            livingPracticeEn = "When facing any trial, look at the Cross and remember that Easter resurrection always has the final word.",
            livingPracticeEs = "Ante cualquier prueba, mira la Cruz y recuerda que la resurrección de Pascua siempre tiene la última palabra."
        ),
        FullCatechismSection(
            id = "ccc_p1_art8_holy_spirit",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 2 • Ch. 3 • Article 8",
            divisionLabelEs = "Parte I • Sección 2 • Cap. 3 • Artículo 8",
            cccRange = "CCC §§ 683–747",
            titleEn = "Article 8: I Believe in the Holy Spirit, the Lord, the Giver of Life",
            titleEs = "Artículo 8: Creo en el Espíritu Santo, Señor y Dador de Vida",
            scriptureAnchors = "John 14:16–26 • Acts 2:1–13 • Romans 8:14–16",
            fullTeachingEn = "No one can say 'Jesus is Lord' except by the Holy Spirit. The Third Person of the Holy Trinity—called Paraclete (Advocate/Comforter) and Spirit of Truth—is signified by water, anointing, fire, cloud and light, seal, hand, finger, and dove. Always working in inseparable joint mission with the Son, the Holy Spirit inspired the prophets, overshadowed Mary, anointed Jesus, and was poured out at Pentecost to build, animate, and sanctify the Church.",
            fullTeachingEs = "Nadie puede decir «Jesús es Señor» sino bajo la acción del Espíritu Santo. La Tercera Persona de la Trinidad —Paráclito (Consolador) y Espíritu de Verdad— es simbolizada por el agua, la unción, el fuego, la nube y luz, el sello, la mano, el dedo y la paloma. En misión inseparable con el Hijo, inspiró a los profetas, cubrió con su sombra a María, ungió a Jesús y descendió en Pentecostés para santificar la Iglesia.",
            keyArticlesEn = listOf(
                "Names & Symbols (§§ 691–701): Paraclete, Living Water, Sacred Anointing, Pentecost Fire, Seal of belonging, and Dove of peace.",
                "Spirit & Word in Salvation History (§§ 702–730): Active from Creation through Mary's Annunciation to Jesus's Resurrection.",
                "Spirit in the Church (§§ 731–741): Pours God's love into our hearts, distributes spiritual charisms, and makes us adopted children of the Father."
            ),
            keyArticlesEs = listOf(
                "Nombres y símbolos (§§ 691–701): Paráclito, Agua viva, Unción sagrada, Fuego de Pentecostés, Sello y Paloma de paz.",
                "Espíritu y Palabra (§§ 702–730): Presente desde la Creación y la Anunciación hasta la Resurrección de Jesús.",
                "El Espíritu en la Iglesia (§§ 731–741): Derrama el amor de Dios en nuestros corazones y nos hace hijos adoptivos del Padre."
            ),
            livingPracticeEn = "Begin decisions with a quiet three-word prayer: 'Come, Holy Spirit.'",
            livingPracticeEs = "Inicia tus decisiones con una breve oración de tres palabras: «Ven, Espíritu Santo»."
        ),
        FullCatechismSection(
            id = "ccc_p1_art9_12_church_saints_eternity",
            pillar = CatechismPillar.PART_1_CREED,
            divisionLabelEn = "Part I • Section 2 • Ch. 3 • Articles 9–12",
            divisionLabelEs = "Parte I • Sección 2 • Cap. 3 • Artículos 9–12",
            cccRange = "CCC §§ 748–1065",
            titleEn = "Articles 9–12: The Church, Communion of Saints, Forgiveness, Resurrection & Life Everlasting",
            titleEs = "Artículos 9–12: La Iglesia, Comunión de los Santos, Perdón, Resurrección y Vida Eterna",
            scriptureAnchors = "Matthew 16:18 • Ephesians 4:4–6 • Revelation 21:1–5",
            fullTeachingEn = "The Church—People of God, Body of Christ, Temple of the Holy Spirit—is marked by four notes: One, Holy, Catholic (Universal), and Apostolic. Within the Communion of Saints, the pilgrim Church on earth, the purified souls in Purgatory, and the blessed Saints in Heaven remain united in love and intercession, with Mary as Mother of the Church. Christ entrusted the ministry of forgiveness of sins to His Church. At the end of time, our bodies will rise transformed, and those who die in God's friendship enter the Beatific Vision of Heaven—eternal joy in God's presence.",
            fullTeachingEs = "La Iglesia —Pueblo de Dios, Cuerpo de Cristo y Templo del Espíritu— es Una, Santa, Católica (Universal) y Apostólica. En la Comunión de los Santos, la Iglesia peregrina en la tierra, las almas en purificación y los Santos del Cielo permanecen unidos en amor e intercesión, con María como Madre de la Iglesia. Cristo confió el perdón de los pecados a su Iglesia. Al fin de los tiempos resucitaremos gloriosamente para la Vida Eterna en el Cielo.",
            keyArticlesEn = listOf(
                "Article 9 (§§ 748–975): Four marks of the Church, vocations (laity, ordained, consecrated), Communion of Saints, and Mary as Mother of the Church.",
                "Article 10 (§§ 976–987): Forgiveness of sins through Baptism and the Sacrament of Reconciliation.",
                "Articles 11–12 (§§ 988–1065): Resurrection of the body, Particular & Last Judgment, Heaven, Purgatory, Hell, and the New Heaven and New Earth."
            ),
            keyArticlesEs = listOf(
                "Artículo 9 (§§ 748–975): Cuatro notas de la Iglesia, vocaciones, Comunión de los Santos y María Madre de la Iglesia.",
                "Artículo 10 (§§ 976–987): Perdón de los pecados por el Bautismo y la Reconciliación.",
                "Artículos 11–12 (§§ 988–1065): Resurrección de la carne, Juicio particular y final, Cielo, Purgatorio, Infierno y Nueva Creación."
            ),
            livingPracticeEn = "Pray for loved ones who have gone before us and ask a favorite Saint to intercede for your family today.",
            livingPracticeEs = "Ora hoy por tus seres queridos difuntos y pide a un Santo querido que interceda por tu familia."
        ),

        // =========================================================================
        // PART TWO: THE CELEBRATION OF THE CHRISTIAN MYSTERY (CCC §§ 1066–1690)
        // =========================================================================
        FullCatechismSection(
            id = "ccc_p2_liturgy",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 1 • Chapters 1–2",
            divisionLabelEs = "Parte II • Sección 1 • Capítulos 1–2",
            cccRange = "CCC §§ 1066–1209",
            titleEn = "The Sacramental Economy & Liturgical Celebration",
            titleEs = "La Economía Sacramental y la Celebración Litúrgica",
            scriptureAnchors = "Hebrews 8:2 • Revelation 4–5 • Luke 24:27–32",
            fullTeachingEn = "Liturgy is the 'work of the people' in which Christ our High Priest continues the work of our redemption in and through His Church. The Seven Sacraments are efficacious signs of grace instituted by Christ and entrusted to the Church, communicating divine life through tangible earthly elements—water, oil, bread, wine, words, and laying on of hands. The liturgical year (Advent, Christmas, Lent, Triduum, Easter, Ordinary Time) and Sunday—the Lord's Day—unfold the whole mystery of Christ across time.",
            fullTeachingEs = "La Liturgia es la obra en que Cristo, Sumo Sacerdote, continúa nuestra redención en y por su Iglesia. Los Siete Sacramentos son signos eficaces de la gracia instituidos por Cristo que comunican la vida divina mediante elementos visibles: agua, óleo, pan, vino, palabras e imposición de manos. El Año Litúrgico (Adviento, Navidad, Cuaresma, Triduo, Pascua, Tiempo Ordinario) y el Domingo despliegan todo el misterio de Cristo.",
            keyArticlesEn = listOf(
                "Source & Summit (§ 1074): The Liturgy is the summit toward which the Church's activity is directed and the font from which all her power flows.",
                "How Liturgy Celebrates (§§ 1145–1162): Signs, symbols, sacred words, liturgical music, and sacred icons lift body and soul to heaven.",
                "Liturgical Year & Churches (§§ 1163–1199): Sunday commemorates Easter every week; sacred church spaces house the altar, tabernacle, and baptistery."
            ),
            keyArticlesEs = listOf(
                "Fuente y cumbre (§ 1074): La Liturgia es la cumbre hacia la cual tiende la Iglesia y la fuente de donde mana toda su fuerza.",
                "Cómo celebra la Liturgia (§§ 1145–1162): Signos, símbolos, música sacra e íconos elevan cuerpo y alma al cielo.",
                "Año Litúrgico y Templos (§§ 1163–1199): Cada domingo celebra la Pascua semanal; el templo reúne el altar, el sagrario y la pila bautismal."
            ),
            livingPracticeEn = "Arrive five minutes early for Sunday Mass to quiet your heart before the tabernacle.",
            livingPracticeEs = "Llega cinco minutos antes a la Misa dominical para aquietar tu corazón ante el Sagrario."
        ),
        FullCatechismSection(
            id = "ccc_p2_baptism",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 1 • Article 1",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 1 • Artículo 1",
            cccRange = "CCC §§ 1213–1284",
            titleEn = "Sacrament 1: Holy Baptism — Gateway to Life in the Spirit",
            titleEs = "Sacramento 1: El Santo Bautismo — Puerta de la Vida en el Espíritu",
            scriptureAnchors = "Matthew 28:19 • John 3:5 • Romans 6:3–4",
            fullTeachingEn = "Holy Baptism is the basis of the whole Christian life, the gateway to life in the Spirit, and the door opening access to all other sacraments. Through water and the Trinitarian formula ('I baptize you in the name of the Father, and of the Son, and of the Holy Spirit'), Baptism forgives original sin and all personal sins, makes us new creatures adopted as children of God, incorporates us into the Church, and imprints an indelible spiritual seal ('character') that lasts forever.",
            fullTeachingEs = "El Santo Bautismo es el fundamento de toda la vida cristiana, el pórtico de la vida en el Espíritu y la puerta que abre acceso a los demás sacramentos. Mediante el agua y la fórmula trinitaria («Yo te bautizo en el nombre del Padre, y del Hijo, y del Espíritu Santo»), perdona el pecado original y todos los pecados personales, nos hace hijos adoptivos de Dios, nos incorpora a la Iglesia e imprime un sello espiritual indeleble para siempre.",
            keyArticlesEn = listOf(
                "Essential Rite (§§ 1239–1240): Immersion in or pouring of water three times while invoking the Father, Son, and Holy Spirit.",
                "Infant & Adult Baptism (§§ 1247–1255): Adults prepare via the catechumenate (OCIA); infants are welcomed by the faith of parents and godparents.",
                "Effects of Baptism (§§ 1262–1274): Forgiveness of all sins, rebirth as a child of God, membership in the Body of Christ, and an unerasable spiritual mark."
            ),
            keyArticlesEs = listOf(
                "Rito esencial (§§ 1239–1240): Inmersión o derramamiento triple de agua invocando al Padre, al Hijo y al Espíritu Santo.",
                "Bautismo de niños y adultos (§§ 1247–1255): Adultos se preparan en el catecumenado (RICA); los niños son acogidos en la fe de padres y padrinos.",
                "Efectos del Bautismo (§§ 1262–1274): Perdón total de pecados, nuevo nacimiento como hijo de Dios, pertenencia a la Iglesia y carácter indeleble."
            ),
            livingPracticeEn = "Find out the exact date of your Baptism and celebrate it every year as your spiritual birthday!",
            livingPracticeEs = "¡Averigua la fecha exacta de tu Bautismo y celébrala cada año como tu cumpleaños espiritual!"
        ),
        FullCatechismSection(
            id = "ccc_p2_confirmation",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 1 • Article 2",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 1 • Artículo 2",
            cccRange = "CCC §§ 1285–1321",
            titleEn = "Sacrament 2: Confirmation — Sealed with the Gift of the Holy Spirit",
            titleEs = "Sacramento 2: La Confirmación — Sellados con el Don del Espíritu Santo",
            scriptureAnchors = "Acts 2:1–4 • Acts 8:14–17 • Isaiah 11:2",
            fullTeachingEn = "Confirmation is necessary for the completion of baptismal grace. By the laying on of hands and anointing the forehead with Sacred Chrism ('Be sealed with the Gift of the Holy Spirit'), the baptized are more perfectly bound to the Church and enriched with a special strength of the Holy Spirit—awakening the Seven Gifts of the Spirit to spread and defend the faith in word and deed as courageous witnesses of Christ.",
            fullTeachingEs = "La Confirmación perfecciona la gracia bautismal. Mediante la imposición de manos y la unción con el Santo Crisma («Recibe por esta señal el Don del Espíritu Santo»), vincula más íntimamente con la Iglesia y enriquece con una fortaleza especial del Espíritu Santo y sus Siete Dones para dar testimonio valiente de Cristo con palabras y obras.",
            keyArticlesEn = listOf(
                "Essential Rite (§ 1300): Anointing with Sacred Chrism on the forehead together with the laying on of the Bishop's hand and the words of sealing.",
                "Five Great Effects (§ 1303): Roots us deeper as God's children, unites us more firmly to Christ, increases the Gifts of the Spirit, strengthens our bond with the Church, and gives courage to witness.",
                "Preparation & Sponsor (§§ 1309–1311): State of grace via Confession, fervent prayer, and choosing a confirmed Catholic sponsor and patron Saint."
            ),
            keyArticlesEs = listOf(
                "Rito esencial (§ 1300): Unción con Santo Crisma en la frente con imposición de manos y la fórmula sacramental.",
                "Cinco grandes efectos (§ 1303): Arraiga la filiación divina, une más a Cristo, acrecienta los Dones del Espíritu, fortalece el vínculo eclesial y da valentía misionera.",
                "Preparación y padrino (§§ 1309–1311): Confesión previa, oración ferviente y elección de padrino/madrina confirmado y Santo patrono."
            ),
            livingPracticeEn = "Invoke one of the Seven Gifts of the Holy Spirit each morning before school, work, or family tasks.",
            livingPracticeEs = "Invoca uno de los Siete Dones del Espíritu Santo cada mañana antes de estudiar, trabajar o servir a tu familia."
        ),
        FullCatechismSection(
            id = "ccc_p2_eucharist",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 1 • Article 3",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 1 • Artículo 3",
            cccRange = "CCC §§ 1322–1419",
            titleEn = "Sacrament 3: The Most Holy Eucharist — Source and Summit of Christian Life",
            titleEs = "Sacramento 3: La Santísima Eucaristía — Fuente y Cumbre de la Vida Cristiana",
            scriptureAnchors = "John 6:51–56 • Luke 22:19–20 • 1 Corinthians 11:23–26",
            fullTeachingEn = "The Eucharist is the source and summit of the Christian life because it contains the Church's entire spiritual treasure: Christ Himself, our Passover. Instituted at the Last Supper, every Mass re-presents Christ's one sacrifice on the Cross and feeds us with His true Body, Blood, Soul, and Divinity under the consecrated appearances of bread and wine (transubstantiation). Receiving Holy Communion in a state of grace deepens our union with Jesus, forgives venial sins, preserves us from grave sin, builds up the unity of the Church, and commits us to serve the poor.",
            fullTeachingEs = "La Eucaristía es fuente y cumbre de toda la vida cristiana porque contiene todo el bien espiritual de la Iglesia: Cristo mismo, nuestra Pascua. Instituida en la Última Cena, cada Misa hace presente el único sacrificio de la Cruz y nos alimenta con su Cuerpo, Sangre, Alma y Divinidad bajo las especies consagradas de pan y vino (transubstanciación). Comulgar en estado de gracia une íntimamente con Jesús, borra pecados veniales, fortalece la unidad de la Iglesia y nos impulsa a amar a los pobres.",
            keyArticlesEn = listOf(
                "Real Presence (§§ 1373–1381): By the consecration of bread and wine, Christ becomes truly, really, and substantially present.",
                "Preparing to Receive (§§ 1385–1389): Examine conscience, celebrate Confession if aware of grave sin, and keep the 1-hour Eucharistic fast (water and medicine permitted).",
                "Fruits of Communion (§§ 1391–1397): Intimate union with Christ, forgiveness of venial sin, unity of the Church, and love for the poor."
            ),
            keyArticlesEs = listOf(
                "Presencia Real (§§ 1373–1381): Por la consagración, Cristo se hace verdadera, real y sustancialmente presente.",
                "Preparación para comulgar (§§ 1385–1389): Examen de conciencia, Confesión ante pecado grave y ayuno eucarístico de 1 hora (agua y medicinas permitidas).",
                "Frutos de la Comunión (§§ 1391–1397): Unión íntima con Cristo, perdón de pecados veniales, unidad eclesial y caridad hacia los pobres."
            ),
            livingPracticeEn = "Spend a quiet minute of thanksgiving after Communion—or make a Spiritual Communion anytime during your week.",
            livingPracticeEs = "Dedica un minuto silencioso de gratitud tras comulgar o haz una Comunión Espiritual durante la semana."
        ),
        FullCatechismSection(
            id = "ccc_p2_reconciliation",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 2 • Article 4",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 2 • Artículo 4",
            cccRange = "CCC §§ 1422–1498",
            titleEn = "Sacrament 4: Penance and Reconciliation (Confession)",
            titleEs = "Sacramento 4: Penitencia y Reconciliación (Confesión)",
            scriptureAnchors = "John 20:21–23 • Luke 15:11–32 • 2 Corinthians 5:18–20",
            fullTeachingEn = "On Easter evening the risen Jesus breathed on the Apostles and gave them authority to forgive sins in His name. In the Sacrament of Reconciliation, penitents bring contrition of heart, honest confession of sins, and satisfaction (penance), and receive God's healing absolution through the priest. Every priest is bound by the absolute, unbreakable Seal of Confession. Confession restores peace of conscience, reconciles us with God and the Church, and gives spiritual strength for future struggles.",
            fullTeachingEs = "La tarde de Pascua, Jesús resucitado sopló sobre los Apóstoles otorgándoles poder para perdonar pecados en su nombre. En la Reconciliación el penitente aporta contrición sincera, confesión honesta y satisfacción (penitencia), recibiendo la absolución sanadora de Dios mediante el sacerdote, obligado al secreto absoluto e inviolable del sigilo sacramental. Devuelve la paz de conciencia y fortalece contra futuras caídas.",
            keyArticlesEn = listOf(
                "Acts of the Penitent (§§ 1450–1460): Contrition (sorrow and resolve to amend), Confession of sins, and Satisfaction/Penance.",
                "Seal of Confession (§ 1467): Absolute confidentiality—a priest may never reveal anything heard in Confession under any circumstance.",
                "Healing Effects (§ 1468): Reconciliation with God and the Church, peace and serenity of conscience, and renewed spiritual strength."
            ),
            keyArticlesEs = listOf(
                "Actos del penitente (§§ 1450–1460): Contrición sincera, confesión de pecados y satisfacción o penitencia.",
                "Sigilo sacramental (§ 1467): Confidencialidad absoluta: ningún sacerdote puede revelar jamás lo oído en confesión.",
                "Efectos sanadores (§ 1468): Reconciliación con Dios y la Iglesia, paz interior y fortaleza espiritual renovada."
            ),
            livingPracticeEn = "Make a brief, gentle examination of conscience before sleep each night and celebrate Confession regularly.",
            livingPracticeEs = "Haz un breve y sereno examen de conciencia antes de dormir y acércate regularmente a la Reconciliación."
        ),
        FullCatechismSection(
            id = "ccc_p2_anointing",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 2 • Article 5",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 2 • Artículo 5",
            cccRange = "CCC §§ 1499–1532",
            titleEn = "Sacrament 5: Anointing of the Sick",
            titleEs = "Sacramento 5: La Unción de los Enfermos",
            scriptureAnchors = "James 5:14–15 • Mark 6:13 • Matthew 11:28",
            fullTeachingEn = "Jesus showed boundless compassion for the sick and suffering. As James 5:14 instructs, anyone facing serious illness, major surgery, or frailty of old age can ask a priest for the Anointing of the Sick. Anointing the forehead and hands with blessed Oil of the Sick accompanied by prayer brings a special grace of strength, peace, courage, forgiveness of sins, union with Christ's healing love, and—if God wills—physical recovery, plus Viaticum (final Communion) for the journey home to Heaven.",
            fullTeachingEs = "Jesús mostró compasión infinita hacia los enfermos. Como enseña Santiago 5, 14, quien atraviesa enfermedad grave, cirugía importante o fragilidad de la edad avanzada puede pedir al sacerdote la Unción de los Enfermos. La unción en frente y manos con el Óleo bendito otorga fortaleza, paz, consuelo, perdón de pecados y, si conviene a su salvación, alivio físico, además del Viático para el encuentro final con el Padre.",
            keyArticlesEn = listOf(
                "Who May Receive (§§ 1514–1515): Not only at the moment of death—anyone seriously ill, facing surgery, or weakened by age may receive it repeatedly.",
                "Special Graces (§§ 1520–1523): Courage against anxiety, unity with Christ, forgiveness of sins, and peaceful readiness.",
                "Viaticum (§ 1524): Holy Communion given as 'food for the journey' into eternal life."
            ),
            keyArticlesEs = listOf(
                "Quién puede recibirla (§§ 1514–1515): No es solo para el último instante; puede recibirse ante enfermedad seria, operación o ancianidad.",
                "Gracias especiales (§§ 1520–1523): Fortaleza contra el temor, paz profunda, perdón de pecados y alivio.",
                "El Viático (§ 1524): La Comunión recibida como alimento para el paso a la vida eterna."
            ),
            livingPracticeEn = "Visit, call, or pray for someone who is sick or homebound today, letting them know they are never forgotten.",
            livingPracticeEs = "Visita, llama u ora hoy por una persona enferma o sola para recordarle que nunca está olvidada."
        ),
        FullCatechismSection(
            id = "ccc_p2_holy_orders",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 3 • Article 6",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 3 • Artículo 6",
            cccRange = "CCC §§ 1536–1600",
            titleEn = "Sacrament 6: Holy Orders — Bishops, Priests & Deacons Serving the Flock",
            titleEs = "Sacramento 6: El Orden Sagrado — Obispos, Presbíteros y Diáconos",
            scriptureAnchors = "2 Timothy 1:6 • Acts 6:6 • John 21:15–17",
            fullTeachingEn = "While all the baptized share in the common priesthood of the faithful, Christ established the ministerial priesthood through the Apostles to serve the entire People of God. Holy Orders is conferred in three degrees through the Bishop's laying on of hands and prayer of consecration: Episcopate (Bishops, successors of the Apostles), Presbyterate (Priests, co-workers preaching the Word and celebrating the Eucharist and Reconciliation), and Diaconate (Deacons, ordained for service of liturgy, Word, and charity).",
            fullTeachingEs = "Aunque todos los bautizados participan del sacerdocio común de los fieles, Cristo instituyó el sacerdocio ministerial para servir a todo el Pueblo de Dios. El Orden Sagrado se confiere en tres grados mediante imposición de manos y oración consecratoria del Obispo: Episcopado (Obispos), Presbiterado (Sacerdotes) y Diaconado (Diáconos al servicio de la Palabra, el altar y la caridad).",
            keyArticlesEn = listOf(
                "Three Degrees (§ 1554): Bishops (fullness of Orders), Priests (pastoral shepherds & Eucharist), and Deacons (service of charity & Word).",
                "Essential Rite (§ 1573): Laying on of hands by a Bishop and the solemn prayer of consecration.",
                "Service of Love (§ 1551): Ordained ministry exists wholly to serve Christ and the flock in humility."
            ),
            keyArticlesEs = listOf(
                "Tres grados (§ 1554): Obispos, Presbíteros (sacerdotes) y Diáconos.",
                "Rito esencial (§ 1573): Imposición de manos del Obispo y oración consecratoria.",
                "Servicio humilde (§ 1551): El ministerio ordenado existe enteramente para servir a Cristo y a la comunidad."
            ),
            livingPracticeEn = "Say a prayer of gratitude today for the priests, deacons, and pastors who serve your community.",
            livingPracticeEs = "Eleva hoy una oración de gratitud por los sacerdotes, diáconos y pastores que sirven a tu comunidad."
        ),
        FullCatechismSection(
            id = "ccc_p2_matrimony",
            pillar = CatechismPillar.PART_2_SACRAMENTS,
            divisionLabelEn = "Part II • Section 2 • Ch. 3 • Article 7",
            divisionLabelEs = "Parte II • Sección 2 • Cap. 3 • Artículo 7",
            cccRange = "CCC §§ 1601–1666",
            titleEn = "Sacrament 7: Holy Matrimony — Covenant of Faithful Love & Domestic Church",
            titleEs = "Sacramento 7: El Santo Matrimonio — Alianza de Amor Fiel e Iglesia Doméstica",
            scriptureAnchors = "Genesis 2:24 • Mark 10:6–9 • Ephesians 5:25–32 • John 2:1–11",
            fullTeachingEn = "The matrimonial covenant, by which a man and a woman establish between themselves a lifelong partnership of the whole of life, is ordered by its nature to the good of the spouses and the procreation and education of offspring. Christ raised marriage between the baptized to the dignity of a Sacrament mirroring His faithful love for the Church—blessing His first miracle at the Wedding of Cana. The spouses themselves confer the sacrament upon each other through their free, lifelong consent before the Church, and their Christian home becomes a 'domestic church' of prayer, forgiveness, and hospitality.",
            fullTeachingEs = "La alianza matrimonial, por la que el varón y la mujer constituyen entre sí un consorcio de toda la vida, está ordenada por su índole natural al bien de los cónyuges y a la generación y educación de los hijos. Cristo elevó el matrimonio entre bautizados a la dignidad de Sacramento que refleja su amor fiel por la Iglesia —bendiciéndolo con su primer milagro en Caná—. Los propios esposos son ministros del sacramento por su consentimiento libre ante la Iglesia, formando una «iglesia doméstica» de oración, perdón y hospitalidad.",
            keyArticlesEn = listOf(
                "Matrimonial Consent (§§ 1625–1632): Free, unforced exchange of vows ('I take you to be my wife/husband, in good times and in bad, in sickness and in health, all the days of my life').",
                "Essential Properties (§§ 1644–1654): Unity, indissolubility, fidelity, and generous openness to life and service.",
                "The Domestic Church (§§ 1655–1658): The Christian family is the first school of love, faith, mercy, and everyday holiness."
            ),
            keyArticlesEs = listOf(
                "Consentimiento matrimonial (§§ 1625–1632): Entrega libre y mutua de promesas en las alegrías y penas, en la salud y la enfermedad, todos los días de la vida.",
                "Propiedades esenciales (§§ 1644–1654): Unidad, indisolubilidad, fidelidad y apertura generosa a la vida.",
                "La Iglesia Doméstica (§§ 1655–1658): El hogar cristiano es la primera escuela de fe, ternura, perdón y santidad cotidiana."
            ),
            livingPracticeEn = "Bless your spouse, parents, or family members with words of gratitude and patience today.",
            livingPracticeEs = "Bendice hoy a tu cónyuge, padres o familia con palabras de gratitud, cariño y paciencia."
        ),

        // =========================================================================
        // PART THREE: LIFE IN CHRIST (CCC §§ 1691–2557)
        // =========================================================================
        FullCatechismSection(
            id = "ccc_p3_dignity_beatitudes_virtues",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 1 • Chapters 1–3",
            divisionLabelEs = "Parte III • Sección 1 • Capítulos 1–3",
            cccRange = "CCC §§ 1691–2051",
            titleEn = "Human Dignity, Beatitudes, Conscience, Virtues, Sin & Grace",
            titleEs = "Dignidad Humana, Bienaventuranzas, Conciencia, Virtudes, Pecado y Gracia",
            scriptureAnchors = "Matthew 5:3–12 • Galatians 5:22–23 • Ephesians 2:8–10",
            fullTeachingEn = "Christian morality begins not with rules, but with our dignity as God's beloved children called to eternal happiness (the Beatitudes). God endowed us with freedom and an interior sanctuary of moral conscience that we must form carefully in truth. We grow in goodness through the Four Cardinal Virtues (Prudence, Justice, Fortitude, Temperance), the Three Theological Virtues (Faith, Hope, Charity), and the Seven Gifts and Twelve Fruits of the Holy Spirit—always sustained by God's free gift of sanctifying grace and the social call to solidarity and the common good.",
            fullTeachingEs = "La moral cristiana comienza no por reglas frías, sino por nuestra dignidad de hijos amados llamados a la dicha eterna (Bienaventuranzas). Dios nos dio libertad y una conciencia moral que debemos formar en la verdad. Crecemos mediante las 4 Virtudes Cardinales (Prudencia, Justicia, Fortaleza, Templanza), las 3 Virtudes Teologales (Fe, Esperanza, Caridad) y los Dones y Frutos del Espíritu Santo, sostenidos por la gracia y el compromiso con el bien común.",
            keyArticlesEn = listOf(
                "The Beatitudes (§§ 1716–1729): Christ's portrait of true joy—poor in spirit, meek, merciful, pure of heart, and peacemakers.",
                "Moral Conscience & Virtues (§§ 1776–1845): Form conscience in Scripture and prayer; cultivate Cardinal & Theological virtues.",
                "Grace, Justification & Precepts (§§ 1987–2046): Salvation is pure grace; the 5 Precepts of the Church guide regular Mass, Confession, Easter Communion, fasting, and supporting the Church."
            ),
            keyArticlesEs = listOf(
                "Las Bienaventuranzas (§§ 1716–1729): Retrato de la verdadera dicha en Cristo: humildes, misericordiosos y constructores de paz.",
                "Conciencia y Virtudes (§§ 1776–1845): Formar la conciencia en la Escritura y cultivar las virtudes cardinales y teologales.",
                "Gracia y Preceptos (§§ 1987–2046): La salvación es pura gracia; los 5 Preceptos sostienen la Misa dominical, Confesión, Comunión pascual, ayuno y ayuda a la Iglesia."
            ),
            livingPracticeEn = "Choose one Cardinal Virtue (Prudence, Justice, Fortitude, or Temperance) to practice intentionally today.",
            livingPracticeEs = "Elige hoy una Virtud Cardinal (Prudencia, Justicia, Fortaleza o Templanza) para vivirla conscientemente."
        ),
        FullCatechismSection(
            id = "ccc_p3_cmd_1_3",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 2 • Ch. 1 • Commandments 1–3",
            divisionLabelEs = "Parte III • Sección 2 • Cap. 1 • Mandamientos 1–3",
            cccRange = "CCC §§ 2052–2195",
            titleEn = "Commandments 1–3: Loving God Above All Things",
            titleEs = "Mandamientos 1–3: Amar a Dios Sobre Todas las Cosas",
            scriptureAnchors = "Exodus 20:2–11 • Deuteronomy 6:4–5 • Mark 12:29–30",
            fullTeachingEn = "The first tablet of the Decalogue calls us to wholehearted love for God. (1) 'I am the Lord your God: you shall not have strange gods before Me'—calling us to adore God alone in faith, hope, and charity, avoiding idolatry or superstition while honoring sacred images as windows to Christ and the Saints. (2) 'You shall not take the Name of the Lord in vain'—calling us to bless, praise, and keep our sacred promises truthfully. (3) 'Remember to keep holy the Lord's Day'—resting on Sunday for worship, family joy, mercy, and renewal of body and spirit.",
            fullTeachingEs = "La primera tabla del Decálogo nos llama a amar a Dios con todo el corazón. (1) «Amarás a Dios sobre todas las cosas»: adorar solo a Dios con fe, esperanza y caridad, evitando supersticiones e idolatrías. (2) «No tomarás el Nombre de Dios en vano»: bendecir y hablar de Dios con reverencia y cumplir las promesas. (3) «Santificarás las fiestas»: dedicar el domingo a la Misa, la familia, la misericordia y el descanso renovador.",
            keyArticlesEn = listOf(
                "1st Commandment (§§ 2083–2141): Adoration, prayer, sacrifice, religious freedom, and veneration (not worship) of sacred art pointing to God.",
                "2nd Commandment (§§ 2142–2167): Respecting the holy Name of God, Jesus, Mary, and the Saints; truthfulness in oaths.",
                "3rd Commandment (§§ 2168–2195): Sunday is the weekly Easter—a day of Eucharist, family warmth, charity, and restful joy."
            ),
            keyArticlesEs = listOf(
                "1.er Mandamiento (§§ 2083–2141): Adoración, oración, libertad religiosa y veneración de imágenes sagradas orientadas a Dios.",
                "2.º Mandamiento (§§ 2142–2167): Respeto profundo al Nombre santo de Dios y fidelidad a la palabra dada.",
                "3.er Mandamiento (§§ 2168–2195): El domingo es la Pascua semanal: Eucaristía, encuentro familiar, caridad y descanso."
            ),
            livingPracticeEn = "Guard Sunday this week as a genuine oasis of worship, family meals, nature, and unhurried rest.",
            livingPracticeEs = "Cuida este domingo como un verdadero oasis de adoración, comida en familia, naturaleza y descanso."
        ),
        FullCatechismSection(
            id = "ccc_p3_cmd_4_5",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 2 • Ch. 2 • Commandments 4–5",
            divisionLabelEs = "Parte III • Sección 2 • Cap. 2 • Mandamientos 4–5",
            cccRange = "CCC §§ 2196–2330",
            titleEn = "Commandments 4–5: Honoring Family & Protecting Every Human Life",
            titleEs = "Mandamientos 4–5: Honrar a la Familia y Defender Toda Vida Humana",
            scriptureAnchors = "Exodus 20:12–13 • Matthew 5:21–24 • Colossians 3:20–21",
            fullTeachingEn = "(4) 'Honor your father and your mother'—inaugurating our love of neighbor inside the family: children owe parents gratitude, respect, and care in old age; parents owe children love, gentle education in faith and virtue, and respect for their vocation; citizens and leaders owe justice and care for the common good. (5) 'You shall not kill'—proclaiming every human life sacred from conception to natural death, calling us to protect physical and mental health, reject violence, hatred, and revenge, and build active peace.",
            fullTeachingEs = "(4) «Honrarás a tu padre y a tu madre»: funda el amor al prójimo en el hogar; hijos deben gratitud, respeto y cuidado a sus padres ancianos; padres deben ternura y formación; ciudadanos y gobernantes deben trabajar por el bien común. (5) «No matarás»: proclama sagrada toda vida humana desde la concepción hasta la muerte natural, llamándonos a cuidar la salud, rechazar la violencia y construir la paz.",
            keyArticlesEn = listOf(
                "4th Commandment (§§ 2197–2257): Duties of children, parents, elders, teachers, and civil society toward families.",
                "5th Commandment (§§ 2258–2330): Inviolable sanctity of human life, care for bodily health, rejecting anger/scandal, and safeguarding peace."
            ),
            keyArticlesEs = listOf(
                "4.º Mandamiento (§§ 2197–2257): Deberes de hijos, padres, mayores y sociedad civil hacia la familia.",
                "5.º Mandamiento (§§ 2258–2330): Santidad inviolable de la vida humana, cuidado de la salud y construcción activa de la paz."
            ),
            livingPracticeEn = "Send a thank-you note or warm phone call to a parent, grandparent, or elder who shaped your life.",
            livingPracticeEs = "Envía hoy un mensaje o llamada llena de cariño a tus padres, abuelos o a un mayor que marcó tu vida."
        ),
        FullCatechismSection(
            id = "ccc_p3_cmd_6_9",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 2 • Ch. 2 • Commandments 6 & 9",
            divisionLabelEs = "Parte III • Sección 2 • Cap. 2 • Mandamientos 6 y 9",
            cccRange = "CCC §§ 2331–2400 & 2514–2533",
            titleEn = "Commandments 6 & 9: Faithful Love, Chastity & Purity of Heart",
            titleEs = "Mandamientos 6 y 9: Amor Fiel, Castidad y Pureza de Corazón",
            scriptureAnchors = "Matthew 5:8 • 1 Corinthians 6:19–20 • Song of Songs 8:6–7",
            fullTeachingEn = "(6) 'You shall not commit adultery' and (9) 'You shall not covet your neighbor's wife' guard the sacred beauty of human love and marriage. Because God is Love, our bodies are temples of the Holy Spirit created for self-giving, faithful affection—never for using others as objects. Chastity integrates our desires with respect and self-mastery according to each vocation (married, single, or consecrated), while purity of heart trains our eyes, thoughts, and media habits to see every person's divine dignity.",
            fullTeachingEs = "(6) «No cometerás actos impuros» y (9) «No consentirás pensamientos ni deseos impuros» custodian la belleza sagrada del amor humano y del matrimonio. Nuestros cuerpos son templos del Espíritu Santo creados para el amor fiel y respetuoso, nunca para usar a nadie como objeto. La castidad y la pureza de corazón educan nuestra mirada y afectos para honrar la dignidad divina de cada persona.",
            keyArticlesEn = listOf(
                "6th Commandment (§§ 2331–2400): Vocation to chastity, fidelity and fruitfulness in marriage, and respect for every person's dignity.",
                "9th Commandment (§§ 2514–2533): Purification of heart, modesty of speech and gaze, and wholesome cultural environments."
            ),
            keyArticlesEs = listOf(
                "6.º Mandamiento (§§ 2331–2400): Vocación a la castidad, fidelidad matrimonial y respeto total a la dignidad humana.",
                "9.º Mandamiento (§§ 2514–2533): Pureza de corazón, modestia y cuidado de entornos sanos para las familias."
            ),
            livingPracticeEn = "Guard your heart and screen habits today so every thought honors the dignity of others.",
            livingPracticeEs = "Cuida hoy tus pensamientos y lo que consumes en pantallas para honrar la dignidad de cada persona."
        ),
        FullCatechismSection(
            id = "ccc_p3_cmd_7_10",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 2 • Ch. 2 • Commandments 7 & 10",
            divisionLabelEs = "Parte III • Sección 2 • Cap. 2 • Mandamientos 7 y 10",
            cccRange = "CCC §§ 2401–2463 & 2534–2557",
            titleEn = "Commandments 7 & 10: Justice, Care for Creation, Love of the Poor & Gratitude",
            titleEs = "Mandamientos 7 y 10: Justicia, Cuidado de la Creación, Amor a los Pobres y Gratitud",
            scriptureAnchors = "Micah 6:8 • Matthew 25:35–40 • Luke 12:15",
            fullTeachingEn = "(7) 'You shall not steal' and (10) 'You shall not covet your neighbor's goods' teach stewardship, fairness, and generosity. The goods of the earth are destined for the entire human family. We practice honesty in work and business, fair wages, kind care for animals and ecosystems (§§ 2415–2418), and preferential love for the poor through the Corporal and Spiritual Works of Mercy. The Tenth Commandment frees our hearts from envy and greed so we live in joyful gratitude.",
            fullTeachingEs = "(7) «No robarás» y (10) «No codiciarás los bienes ajenos» enseñan justicia, honradez y generosidad. Los bienes de la tierra están destinados a toda la familia humana. Practicamos honestidad laboral, salarios justos, respeto amoroso a los animales y ecosistemas (§§ 2415–2418) y amor preferencial por los pobres mediante las Obras de Misericordia. El décimo mandamiento libera el corazón de la envidia y nos llena de gratitud.",
            keyArticlesEn = listOf(
                "7th Commandment (§§ 2401–2463): Universal destination of goods, honest work, care for Earth and animals (§§ 2415–2418), and the Works of Mercy (§ 2447).",
                "10th Commandment (§§ 2534–2557): Overcoming envy and greed through poverty of heart and rejoicing in our neighbor's blessings."
            ),
            keyArticlesEs = listOf(
                "7.º Mandamiento (§§ 2401–2463): Destino universal de los bienes, trabajo honrado, respeto a la creación (§§ 2415–2418) y Obras de Misericordia (§ 2447).",
                "10.º Mandamiento (§§ 2534–2557): Superar envidia y codicia con desprendimiento y alegría por el bien ajeno."
            ),
            livingPracticeEn = "Practice one Corporal or Spiritual Work of Mercy this week—and rejoice sincerely in someone else's good news.",
            livingPracticeEs = "Practica esta semana una Obra de Misericordia y alégrate sinceramente por las bendiciones de los demás."
        ),
        FullCatechismSection(
            id = "ccc_p3_cmd_8",
            pillar = CatechismPillar.PART_3_LIFE_IN_CHRIST,
            divisionLabelEn = "Part III • Section 2 • Ch. 2 • Commandment 8",
            divisionLabelEs = "Parte III • Sección 2 • Cap. 2 • Mandamiento 8",
            cccRange = "CCC §§ 2464–2513",
            titleEn = "Commandment 8: Living in Truth, Honesty & Protecting Others' Good Name",
            titleEs = "Mandamiento 8: Vivir en la Verdad y Proteger el Buen Nombre del Prójimo",
            scriptureAnchors = "John 8:32 • Ephesians 4:25 • Proverbs 12:22",
            fullTeachingEn = "(8) 'You shall not bear false witness against your neighbor' calls us to live truthfully because God Himself is Truth. We honor our neighbor's reputation by refusing lies, gossip, detraction (revealing others' faults unnecessarily), calumny (false accusations), and rash judgment—while communicating with charity, discretion, and beauty in conversation and media.",
            fullTeachingEs = "(8) «No darás falso testimonio ni mentirás» nos llama a vivir en la verdad porque Dios es la Verdad. Honramos la reputación del prójimo rechazando mentiras, chismes, maledicencia, calumnias y juicios temerarios, comunicándonos siempre con caridad, prudencia y belleza.",
            keyArticlesEn = listOf(
                "Witness to Truth (§§ 2465–2474): Speaking honestly and bearing quiet, courageous witness to Christ.",
                "Respecting Reputation (§§ 2475–2487): Rejecting gossip, detraction, calumny, and rash judgment; repairing harm when mistakes happen.",
                "Truth, Beauty & Sacred Art (§§ 2500–2503): Genuine sacred art radiates truth and draws human hearts toward God."
            ),
            keyArticlesEs = listOf(
                "Testimonio de la verdad (§§ 2465–2474): Hablar con sinceridad y dar testimonio sereno de Cristo.",
                "Respeto a la buena fama (§§ 2475–2487): Evitar chismes, difamación, calumnia y juicios precipitados.",
                "Verdad, belleza y arte sagrado (§§ 2500–2503): El arte sagrado auténtico irradia la verdad y acerca el corazón a Dios."
            ),
            livingPracticeEn = "Speak only words today that are true, necessary, and kind—and refuse to pass along gossip.",
            livingPracticeEs = "Habla hoy solo palabras verdaderas, necesarias y bondadosas, evitando cualquier chisme."
        ),

        // =========================================================================
        // PART FOUR: CHRISTIAN PRAYER (CCC §§ 2558–2865)
        // =========================================================================
        FullCatechismSection(
            id = "ccc_p4_prayer_life",
            pillar = CatechismPillar.PART_4_PRAYER,
            divisionLabelEn = "Part IV • Section 1 • Chapters 1–3",
            divisionLabelEs = "Parte IV • Sección 1 • Capítulos 1–3",
            cccRange = "CCC §§ 2558–2758",
            titleEn = "Prayer in the Christian Life: Forms, Expressions & Perseverance",
            titleEs = "La Oración en la Vida Cristiana: Formas, Expresiones y Perseverancia",
            scriptureAnchors = "1 Thessalonians 5:17 • Luke 11:1–13 • Psalm 63:1",
            fullTeachingEn = "As Saint Thérèse of Lisieux beautifully wrote, 'Prayer is a surge of the heart; a simple look turned toward heaven; a cry of recognition and of love, embracing both trial and joy' (CCC § 2558). Prayer is our living relationship with the Trinity expressed in five timeless forms—Blessing & Adoration, Petition, Intercession, Thanksgiving, and Praise—and lived through three rich expressions: Vocal Prayer, Meditation, and Contemplative Prayer. Even during dryness or distractions, humble perseverance turns every moment of daily life into loving communion with God.",
            fullTeachingEs = "Como escribió Santa Teresita de Lisieux, «la oración es un impulso del corazón, una sencilla mirada lanzada hacia el cielo, un grito de reconocimiento y de amor tanto desde la prueba como desde la alegría» (CIC § 2558). Se expresa en cinco formas —Bendición/Adoración, Petición, Intercesión, Acción de Gracias y Alabanza— y tres caminos: Oración vocal, Meditación y Contemplación. Incluso ante distracciones o sequedad, la perseverancia humilde convierte cada día en encuentro vivo con Dios.",
            keyArticlesEn = listOf(
                "Five Forms of Prayer (§§ 2626–2643): Adoration, Petition, Intercession (praying for others like Abraham, Moses & Mary), Thanksgiving, and Praise.",
                "Three Expressions (§§ 2700–2724): Vocal prayer (praying with body and voice), Meditation (pondering Scripture), and Contemplation (resting silently in God's gaze).",
                "Battle of Prayer (§§ 2725–2758): Overcoming distraction and dryness with humble trust and rhythmic daily prayer."
            ),
            keyArticlesEs = listOf(
                "Cinco formas de oración (§§ 2626–2643): Adoración, Petición, Intercesión, Acción de Gracias y Alabanza.",
                "Tres expresiones (§§ 2700–2724): Oración vocal, Meditación bíblica y Contemplación silenciosa.",
                "Combate de la oración (§§ 2725–2758): Superar distracciones y aridez con confianza humilde y constancia diaria."
            ),
            livingPracticeEn = "Set aside five peaceful minutes today for silent contemplation—simply resting in God's loving gaze.",
            livingPracticeEs = "Dedica hoy cinco minutos tranquilos a la contemplación silenciosa, descansando en la mirada amorosa de Dios."
        ),
        FullCatechismSection(
            id = "ccc_p4_our_father",
            pillar = CatechismPillar.PART_4_PRAYER,
            divisionLabelEn = "Part IV • Section 2 • Articles 1–3 (All 7 Petitions)",
            divisionLabelEs = "Parte IV • Sección 2 • Artículos 1–3 (Las 7 Peticiones)",
            cccRange = "CCC §§ 2759–2865",
            titleEn = "The Lord's Prayer ('Our Father') — Summary of the Whole Gospel",
            titleEs = "La Oración del Señor («Padre Nuestro») — Síntesis de Todo el Evangelio",
            scriptureAnchors = "Matthew 6:9–13 • Luke 11:2–4",
            fullTeachingEn = "Tertullian called the Our Father 'truly the summary of the whole Gospel.' Jesus teaches us to dare call God 'Our Father'—uniting us as brothers and sisters across every nation. Its Seven Petitions lift our hearts first toward God's glory (1. Hallowed be Thy Name, 2. Thy Kingdom come, 3. Thy will be done on earth as it is in heaven) and then place every human need into His faithful hands (4. Give us this day our daily bread—earthly nourishment and the Eucharist, 5. Forgive us our trespasses as we forgive those who trespass against us, 6. Lead us not into temptation, 7. Deliver us from evil). We seal it with 'Amen!'—'So be it!'",
            fullTeachingEs = "Tertuliano llamó al Padre Nuestro «el compendio de todo el Evangelio». Jesús nos enseña a llamar a Dios «Padre nuestro», uniéndonos como hermanos en todo el mundo. Sus Siete Peticiones miran primero la gloria de Dios (1. Santificado sea tu Nombre, 2. Venga tu Reino, 3. Hágase tu voluntad en la tierra como en el cielo) y luego confían cada necesidad humana a sus manos (4. Danos hoy nuestro pan de cada día —alimento y Eucaristía—, 5. Perdona nuestras ofensas como nosotros perdonamos, 6. No nos dejes caer en la tentación, 7. Líbranos del mal), selladas con el «¡Amén!».",
            keyArticlesEn = listOf(
                "Petitions 1–3 (§§ 2807–2827): Hallowing God's Name through our lives, welcoming His Kingdom of justice and peace, and uniting our will with His loving plan.",
                "Petition 4 (§§ 2828–2837): Trusting God for daily earthly bread, sharing generously with the hungry, and hungering for the Word and Eucharist.",
                "Petitions 5–7 & Amen (§§ 2838–2865): Receiving mercy by forgiving from the heart, praying for discernment against temptation, and trusting Christ's victory over evil."
            ),
            keyArticlesEs = listOf(
                "Peticiones 1–3 (§§ 2807–2827): Santificar el Nombre de Dios con nuestra vida, acoger su Reino de paz y abrazar su voluntad amorosa.",
                "Petición 4 (§§ 2828–2837): Confiar en la Providencia, compartir el pan con el hambriento y nutrirnos de la Palabra y la Eucaristía.",
                "Peticiones 5–7 y Amén (§§ 2838–2865): Perdonar de corazón para acoger la misericordia, pedir vigilancia ante la tentación y confiar en la victoria de Cristo."
            ),
            livingPracticeEn = "Pray the Our Father very slowly tonight, pausing for three heartbeats after each of the seven petitions.",
            livingPracticeEs = "Reza esta noche el Padre Nuestro muy despacio, haciendo una pausa de tres segundos tras cada una de las siete peticiones."
        )
    )

    val allSections: List<FullCatechismSection> by lazy {
        (coreSections + WebAppExpandedFeaturesLoader.catechismSectionsDelta).distinctBy { it.id }
    }

    fun findById(sectionId: String?): FullCatechismSection? =
        if (sectionId.isNullOrBlank()) null else allSections.firstOrNull { it.id == sectionId }
}
