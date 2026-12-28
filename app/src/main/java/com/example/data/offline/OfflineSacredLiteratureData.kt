package com.example.data.offline

enum class SacredLiteratureCategory(val labelEn: String, val labelEs: String) {
    ALL("All Writings (30)", "Todos (30)"),
    CHURCH_FATHERS("Church Fathers & Early", "Padres de la Iglesia"),
    SAINTS_MYSTICS("Saints & Mystics", "Santos y Místicos"),
    DEVOTIONAL_CLASSICS("Christian Classics", "Clásicos Cristianos"),
    MARIAN_GUADALUPE("Marian & Guadalupe", "Marianos y Guadalupe"),
    ANCIENT_TRADITIONS("Ethiopian & LDS Texts", "Etíope y SUD")
}

data class SacredClassicBook(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val authorEn: String,
    val authorEs: String,
    val year: String,
    val category: SacredLiteratureCategory,
    val summaryEn: String,
    val summaryEs: String,
    val offlineChaptersEn: List<String>,
    val offlineChaptersEs: List<String>,
    val freeEbookUrl: String,
    val freeFormatsLabel: String
)

/**
 * Extensive 100% offline-readable Sacred Literature & Saints Writings Library (30 timeless
 * public-domain Catholic & Christian classics, treatises, confessions, letters, and devotionals)
 * paired with verified free public-access TXT / PDF / EPUB / Ebook links (Project Gutenberg,
 * CCEL, Vatican Archive, Internet Archive, Sacred-Texts).
 */
object OfflineSacredLiteratureData {

    private val coreBooks: List<SacredClassicBook> = listOf(
        SacredClassicBook(
            id = "lit_augustine_confessions",
            titleEn = "Confessions",
            titleEs = "Las Confesiones",
            authorEn = "St. Augustine of Hippo",
            authorEs = "San Agustín de Hipona",
            year = "c. 397–400 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "The beloved spiritual autobiography of conversion, prayer, motherly faithfulness (St. Monica), and resting in God's unconditional love.",
            summaryEs = "La célebre autobiografía espiritual sobre la conversión, la oración, la fe de Santa Mónica y el descanso del corazón en Dios.",
            offlineChaptersEn = listOf(
                "Book I, Chapter 1: 'You have made us for Yourself, O Lord, and our hearts are restless until they rest in You.' Every longing for beauty, peace, and belonging is a quiet compass pointing home to God.",
                "Book X, Chapter 27: 'Late have I loved You, Beauty so ancient and so new! You were within me, and I was outside... You called, You shouted, and You broke through my deafness; You flashed, You shone, and You dispelled my blindness.'"
            ),
            offlineChaptersEs = listOf(
                "Libro I, Cap. 1: 'Nos hiciste, Señor, para Ti, y nuestro corazón está inquieto hasta que descanse en Ti.' Cada anhelo de paz y belleza nos guía de regreso al hogar de Dios.",
                "Libro X, Cap. 27: '¡Tarde te amé, hermosura tan antigua y tan nueva! Tú estabas dentro de mí y yo afuera... Llamaste y rompiste mi sordera; brillaste y ahuyentaste mi ceguera.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/3296",
            freeFormatsLabel = "TXT • EPUB • HTML • Online PDF"
        ),
        SacredClassicBook(
            id = "lit_kempis_imitation",
            titleEn = "The Imitation of Christ",
            titleEs = "La Imitación de Cristo",
            authorEn = "Thomas à Kempis",
            authorEs = "Tomás de Kempis",
            year = "c. 1418–1427",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Next to the Bible, one of the most widely read Christian devotionals in history—filled with gentle counsel on humility, inner peace, and walking with Jesus.",
            summaryEs = "Después de la Biblia, uno de los devocionales cristianos más leídos de la historia, lleno de consejos sobre humildad, paz interior y amistad con Jesús.",
            offlineChaptersEn = listOf(
                "Book I, Ch. 1: 'He who follows Me walks not in darkness, says the Lord. Let our deepest study be to meditate on the life of Jesus Christ—not merely speaking lofty words about virtue, but living love humbly every day.'",
                "Book II, Ch. 3: 'First keep thyself in peace, and then shalt thou be able to bring peace to others. A peaceful heart does more good than a learned mind without gentleness.'"
            ),
            offlineChaptersEs = listOf(
                "Libro I, Cap. 1: 'Quien me sigue no camina en tinieblas, dice el Señor. Que nuestro mayor estudio sea meditar la vida de Jesucristo y practicar el amor humilde cada día.'",
                "Libro II, Cap. 3: 'Mantente primero en paz contigo mismo, y así podrás llevar paz a los demás. Un corazón sereno hace más bien que mucha ciencia sin ternura.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/1653",
            freeFormatsLabel = "TXT • EPUB • Kindle • HTML"
        ),
        SacredClassicBook(
            id = "lit_francis_canticle",
            titleEn = "Canticle of the Sun & Little Flowers of St. Francis",
            titleEs = "Cántico del Hermano Sol y Florecillas de San Francisco",
            authorEn = "St. Francis of Assisi",
            authorEs = "San Francisco de Asís",
            year = "1224–14th c.",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "Joyful songs celebrating Brother Sun, Sister Moon, Sister Water, Mother Earth, and tender stories of peace with animals and neighbors.",
            summaryEs = "Cantos alegres celebrando al Hermano Sol, la Hermana Luna, la Hermana Agua y la Madre Tierra, junto a tiernas historias de paz con los animales.",
            offlineChaptersEn = listOf(
                "Canticle of the Creatures: 'Be praised, my Lord, through all Your creatures, especially Sir Brother Sun, who brings the day and shines with radiant splendor. Be praised through Sister Moon and the stars, Brother Wind, Sister Water—humble, precious, and pure—and our Sister Mother Earth who sustains us with flowers and fruit.'",
                "Peace Blessing: 'Praised be You, my Lord, through those who give pardon for Your love, and bear weakness and trial in serene peace.'"
            ),
            offlineChaptersEs = listOf(
                "Cántico de las Criaturas: 'Alabado seas, mi Señor, con todas tus criaturas, especialmente el Hermano Sol, la Hermana Luna y las estrellas, el Hermano Viento, la Hermana Agua útil y humilde, y nuestra Hermana Madre Tierra que nos sustenta con frutos y flores.'",
                "Bendición de Paz: 'Alabado seas, mi Señor, por aquellos que perdonan por tu amor y caminan con paz serena.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/2720",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_therese_story_soul",
            titleEn = "Story of a Soul (The Little Way)",
            titleEs = "Historia de un Alma (El Caminito)",
            authorEn = "St. Thérèse of Lisieux",
            authorEs = "Santa Teresita del Niño Jesús",
            year = "1898",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "St. Thérèse's tender spirituality of the 'Little Way'—doing small, ordinary acts of family kindness with extraordinary love.",
            summaryEs = "La dulce espiritualidad del 'Caminito' de Santa Teresita: hacer las pequeñas tareas diarias con un amor inmenso.",
            offlineChaptersEn = listOf(
                "Manuscript A: 'Jesus does not demand great actions from us, but simply surrender and gratitude. In the garden of God, the rose and the lily do not steal the beauty of the tiny violet or simple daisy—every soul is treasured.'",
                "Manuscript B: 'In the heart of the Church, my Mother, I shall be Love! Every quiet smile, patient answer, and picked-up pin offered with love becomes a golden rose for heaven.'"
            ),
            offlineChaptersEs = listOf(
                "Manuscrito A: 'Jesús no nos pide hazañas enormes, sino confianza y gratitud. En el jardín de Dios, la rosa no quita la belleza a la pequeña margarita: cada alma es preciosa.'",
                "Manuscrito B: '¡En el corazón de la Iglesia, mi Madre, yo seré el Amor! Cada sonrisa amable y cada pequeño servicio hecho con cariño es un tesoro para el cielo.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/16772",
            freeFormatsLabel = "TXT • EPUB • PDF • HTML"
        ),
        SacredClassicBook(
            id = "lit_teresa_interior_castle",
            titleEn = "The Interior Castle",
            titleEs = "El Castillo Interior (Las Moradas)",
            authorEn = "St. Teresa of Ávila",
            authorEs = "Santa Teresa de Jesús",
            year = "1577",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "A luminous map of the human soul pictured as a crystal castle with seven mansions leading to deep union with God.",
            summaryEs = "Un luminoso mapa del alma humana descrita como un castillo de cristal con siete moradas hacia la amistad profunda con Dios.",
            offlineChaptersEn = listOf(
                "First Mansions: 'Consider our soul to be like a castle made entirely out of a diamond or very clear crystal, in which there are many rooms—just as in heaven there are many dwelling places. The door of entry into this castle is prayer and quiet reflection.'",
                "Teresa's Bookmark: 'Let nothing disturb you, let nothing frighten you; all things are passing away. God never changes. Patience obtains all things. Whoever has God lacks nothing; God alone suffices.'"
            ),
            offlineChaptersEs = listOf(
                "Primeras Moradas: 'Consideremos nuestra alma como un castillo todo de un diamante o muy claro cristal, adonde hay muchos aposentos; la puerta para entrar en este castillo es la oración y consideración.'",
                "Nada te turbe: 'Nada te turbe, nada te espante, todo se pasa, Dios no se muda; la paciencia todo lo alcanza; quien a Dios tiene nada le falta: solo Dios basta.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/25305",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_aquinas_summa",
            titleEn = "Summa Theologiae & Catena Aurea (Selections)",
            titleEs = "Suma Teológica y Catena Aurea (Selecciones)",
            authorEn = "St. Thomas Aquinas",
            authorEs = "Santo Tomás de Aquino",
            year = "1265–1274",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "Masterwork uniting faith, reason, virtue ethics, charity, and the Golden Chain of Church Fathers' commentaries on the four Gospels.",
            summaryEs = "Obra maestra que une fe, razón, virtudes, caridad y la Cadena de Oro de los Padres sobre los cuatro Evangelios.",
            offlineChaptersEn = listOf(
                "On Charity (II-II, Q. 23): 'Charity is friendship between humanity and God. To love is to will the good of another—grace does not destroy nature, but gently heals and perfects it.'",
                "On Sorrow & Comfort (I-II, Q. 38): St. Thomas wisely notes five gentle remedies for sorrow: enjoyment of what is good, shedding honest tears, the compassion of loving friends, contemplation of truth, and peaceful rest and a warm bath!"
            ),
            offlineChaptersEs = listOf(
                "Sobre la Caridad (II-II, q. 23): 'La caridad es amistad con Dios. Amar es querer el bien para el otro; la gracia no destruye la naturaleza, sino que la sana y perfecciona.'",
                "Remedios contra la tristeza (I-II, q. 38): Santo Tomás recomienda cinco consuelos humanos y espirituales: disfrutar lo bueno, llorar con libertad, la compañía de amigos compasivos, contemplar la verdad y descansar bien."
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/17611",
            freeFormatsLabel = "TXT • EPUB • PDF • CCEL"
        ),
        SacredClassicBook(
            id = "lit_francis_sales_devout",
            titleEn = "Introduction to the Devout Life",
            titleEs = "Introducción a la Vida Devota (Filotea)",
            authorEn = "St. Francis de Sales",
            authorEs = "San Francisco de Sales",
            year = "1609",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Warm, joyful guidance showing that holiness belongs to everyday parents, workers, artists, and students—not only monasteries!",
            summaryEs = "Guía alegre y práctica que muestra que la santidad es para familias, trabajadores, jóvenes y artistas en la vida cotidiana.",
            offlineChaptersEn = listOf(
                "Part I, Ch. 3: 'God commanded the plants to bring forth fruit each according to its kind; likewise He invites every person—whether parent, craftsperson, student, or elder—to bloom with gentle love right where they are planted.'",
                "Part III, Ch. 8: 'Have patience with all things, but first of all with yourself. Never lose courage when you stumble; begin again every morning with calm joy.'"
            ),
            offlineChaptersEs = listOf(
                "Parte I, Cap. 3: 'Dios invita a cada persona —padres, trabajadores, estudiantes o ancianos— a florecer con amor sencillo justo donde está plantada.'",
                "Parte III, Cap. 8: 'Ten paciencia con todas las cosas, pero sobre todo contigo mismo. Nunca te desanimes al tropezar; vuelve a empezar cada mañana con serena alegría.'"
            ),
            freeEbookUrl = "https://www.ccel.org/ccel/desales/devout_life",
            freeFormatsLabel = "TXT • PDF • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_brother_lawrence",
            titleEn = "The Practice of the Presence of God",
            titleEs = "La Práctica de la Presencia de Dios",
            authorEn = "Brother Lawrence of the Resurrection",
            authorEs = "Hermano Lorenzo de la Resurrección",
            year = "1692",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "A humble monastery kitchen cook shares how washing dishes and cooking meals became joyful, nonstop friendship with God.",
            summaryEs = "Un humilde cocinero comparte cómo lavar platos y cocinar se convirtieron en una conversación alegre y constante con Dios.",
            offlineChaptersEn = listOf(
                "Conversation 4: 'The time of business does not differ with me from the time of prayer; in the noise and clatter of my kitchen, while several people call for different things at once, I possess God in as great tranquility as if I were upon my knees.'",
                "Letter 2: 'We do not need great art or science to go to God—only a heart resolved to love Him simply in ordinary moments.'"
            ),
            offlineChaptersEs = listOf(
                "Conversación 4: 'El tiempo del trabajo no es distinto para mí del tiempo de oración; en medio del bullicio de mi cocina siento la misma paz con Dios que de rodillas en la capilla.'",
                "Carta 2: 'No hace falta gran ciencia para acercarse a Dios, solo un corazón sencillo que lo ama en lo cotidiano.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/5657",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_nican_mopohua",
            titleEn = "Nican Mopohua (1531 Guadalupe Narrative)",
            titleEs = "Nican Mopohua (Relato de Guadalupe, 1531)",
            authorEn = "Antonio Valeriano & St. Juan Diego Heritage",
            authorEs = "Antonio Valeriano • Herencia de San Juan Diego",
            year = "c. 1556 (Nahuatl Classic)",
            category = SacredLiteratureCategory.MARIAN_GUADALUPE,
            summaryEn = "The classic Nahuatl account of Holy Mother Mary's tender words to Saint Juan Diego on Tepeyac Hill amidst winter roses and birdsong.",
            summaryEs = "El relato clásico en náhuatl de las tiernas palabras de la Virgen de Guadalupe a San Juan Diego en el cerro del Tepeyac.",
            offlineChaptersEn = listOf(
                "Tepeyac Dawn: 'Before sunrise on a December morning, Juan Diego heard enchanting music atop Tepeyac Hill, like the sweetest song of rare birds answering one another, and a gentle voice calling: Juanito, Juan Dieguito...'",
                "Mother Mary's Consolation: 'Hear and let it penetrate your heart, my dear little son: let nothing discourage you, nothing depress you. Am I not here, who am your Mother? Are you not under my shadow and protection?'"
            ),
            offlineChaptersEs = listOf(
                "Alba del Tepeyac: 'Antes del amanecer de diciembre, Juan Diego escuchó cantos maravillosos de aves sobre el cerro del Tepeyac y una voz dulcísima que lo llamaba: Juanito, el más pequeño de mis hijos...'",
                "Consuelo de la Madre: 'Oye y ten entendido, hijo mío el más pequeño, que no se turbe tu corazón ni te inquiete cosa alguna. ¿No estoy yo aquí, que soy tu Madre? ¿No estás bajo mi sombra y resguardo?'"
            ),
            freeEbookUrl = "https://archive.org/search?query=Nican+Mopohua",
            freeFormatsLabel = "PDF • TXT • Archive Ebook"
        ),
        SacredClassicBook(
            id = "lit_john_cross_dark_night",
            titleEn = "Dark Night of the Soul & Spiritual Canticle",
            titleEs = "Noche Oscura del Alma y Cántico Espiritual",
            authorEn = "St. John of the Cross",
            authorEs = "San Juan de la Cruz",
            year = "c. 1578–1585",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "Poetic comfort for seasons when life feels dark or dry—teaching that God is lovingly healing the heart even when unseen.",
            summaryEs = "Consuelo poético para los momentos de oscuridad o prueba, enseñando que Dios sigue sanando el corazón con ternura.",
            offlineChaptersEn = listOf(
                "Spiritual Canticle: 'Where there is no love, put love—and you will draw out love.' Even in the darkest night, a secret flame of divine tenderness guides the pilgrim safely home.",
                "Maxims of Light: 'In the evening of life, we will be examined on love.'"
            ),
            offlineChaptersEs = listOf(
                "Carta Espiritual: 'Donde no hay amor, pon amor, y sacarás amor.' Aun en la noche más oscura, una llama secreta de ternura divina guía al peregrino a casa.",
                "Dichos de Luz: 'Al atardecer de la vida nos examinarán en el amor.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/35562",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_ignatius_exercises",
            titleEn = "The Spiritual Exercises (Daily Examen)",
            titleEs = "Ejercicios Espirituales (Examen Diario)",
            authorEn = "St. Ignatius of Loyola",
            authorEs = "San Ignacio de Loyola",
            year = "1548",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "Timeless practical guide for discerning peace, practicing the 5-step Daily Examen of gratitude, and finding God in all things.",
            summaryEs = "Guía práctica para discernir la paz, vivir el Examen Diario de gratitud y hallar a Dios en todas las cosas.",
            offlineChaptersEn = listOf(
                "The 5-Step Daily Examen: 1) Give thanks for today's gifts. 2) Ask for gentle light. 3) Replay the day—where did peace and love grow? 4) Bring any mistake or sorrow to God's mercy. 5) Look forward to tomorrow with hope.",
                "Prayer of Generosity: 'Teach us to give and not to count the cost, to labor and not to ask for any reward save that of knowing we walk in Your love.'"
            ),
            offlineChaptersEs = listOf(
                "Examen Diario en 5 pasos: 1) Agradece los regalos de hoy. 2) Pide luz serena. 3) Repasa tu día notando dónde creció el amor. 4) Entrega tus tropiezos a la misericordia. 5) Mira el mañana con esperanza.",
                "Oración de Generosidad: 'Enséñanos a dar sin calcular y a amar sirviendo con alegría.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/22752",
            freeFormatsLabel = "TXT • EPUB • PDF"
        ),
        SacredClassicBook(
            id = "lit_catherine_dialogue",
            titleEn = "The Dialogue of Divine Providence",
            titleEs = "El Diálogo de la Divina Providencia",
            authorEn = "St. Catherine of Siena",
            authorEs = "Santa Catalina de Siena",
            year = "1378",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "A heartfelt conversation between the soul and God the Father on mercy, courage, and becoming who God created you to be.",
            summaryEs = "Diálogo profundo entre el alma y Dios Padre sobre la misericordia, el valor y descubrir tu propósito.",
            offlineChaptersEn = listOf(
                "On God's Love: 'Be who God meant you to be, and you will set the world on fire!' Love of God and love of neighbor are never separate—serving our neighbor is the bridge of mercy.",
                "On Peace: 'All the way to heaven is heaven, because Jesus said: I am the Way.'"
            ),
            offlineChaptersEs = listOf(
                "Sobre la Vocación: '¡Sé quien Dios quiso que fueras y prenderás fuego de amor al mundo!' El amor a Dios y el amor al prójimo forman un solo puente de misericordia.",
                "Sobre la Paz: 'Todo el camino hacia el cielo ya es cielo, porque Jesús dijo: Yo soy el Camino.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/33540",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_julian_norwich",
            titleEn = "Revelations of Divine Love",
            titleEs = "Revelaciones del Amor Divino",
            authorEn = "Julian of Norwich",
            authorEs = "Juliana de Norwich",
            year = "1395",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "The earliest known book written in English by a woman—filled with radiant assurance that 'all shall be well.'",
            summaryEs = "Luminoso clásico medieval lleno de esperanza tierna: 'Todo saldrá bien y toda clase de cosas saldrán bien.'",
            offlineChaptersEn = listOf(
                "The Hazelnut Vision (Ch. 5): 'He showed me a little thing, the size of a hazelnut, lying in the palm of my hand... What is this? It is all that is made. It lasts and ever shall last, because God loves it.'",
                "Promise of Hope (Ch. 27): 'All shall be well, and all shall be well, and all manner of thing shall be well.'"
            ),
            offlineChaptersEs = listOf(
                "Visión de la Avellana (Cap. 5): 'Me mostró algo pequeño como una avellana en la palma de mi mano: es toda la creación, y permanece para siempre porque Dios la ama.'",
                "Promesa de Esperanza (Cap. 27): 'Todo saldrá bien, y toda clase de cosas saldrán bien.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/52958",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_hildegard_scivias",
            titleEn = "Scivias & Symphonia (Visions & Creation Wisdom)",
            titleEs = "Scivias y Sinfonía (Visiones y Sabiduría de la Creación)",
            authorEn = "St. Hildegard of Bingen",
            authorEs = "Santa Hildegarda de Bingen",
            year = "1151",
            category = SacredLiteratureCategory.SAINTS_MYSTICS,
            summaryEn = "Doctor of the Church, composer, and naturalist celebrating 'Viriditas'—the greening life-force of God in herbs, trees, music, and souls.",
            summaryEs = "Doctora de la Iglesia, compositora y naturalista que celebra la 'Viriditas': la fuerza verde y viva de Dios en la naturaleza y el alma.",
            offlineChaptersEn = listOf(
                "Viriditas (Living Greenness): 'Glance at the sun, see the moon and the stars, gaze at the beauty of earth's greenings—every creature is a glittering mirror of God's tender wisdom.'",
                "Feather on the Breath: 'Listen! There was once a king sitting on his throne... We are like a gentle feather lifted upon the breath of God.'"
            ),
            offlineChaptersEs = listOf(
                "Viriditas (Fuerza Verde): 'Mira el sol, la luna y el verdor de la tierra: cada planta y criatura es un reflejo luminoso de la sabiduría amorosa de Dios.'",
                "Pluma en el Aliento: 'Somos como una pluma suave elevada por el aliento creador de Dios.'"
            ),
            freeEbookUrl = "https://archive.org/search?query=Hildegard+of+Bingen+Scivias",
            freeFormatsLabel = "PDF • EPUB • Archive"
        ),
        SacredClassicBook(
            id = "lit_benedict_rule",
            titleEn = "The Rule of Saint Benedict",
            titleEs = "La Regla de San Benito",
            authorEn = "St. Benedict of Nursia",
            authorEs = "San Benito de Nursia",
            year = "c. 516 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Balanced wisdom of 'Ora et Labora' (Pray and Work), welcoming every guest as Christ, and living with gentle rhythm.",
            summaryEs = "Sabiduría equilibrada de 'Ora et Labora' (Ora y Trabaja), recibiendo a cada huésped como a Cristo mismo.",
            offlineChaptersEn = listOf(
                "Prologue: 'Listen carefully, my child, with the ear of your heart.'",
                "Chapter 53 (Hospitality): 'All guests who present themselves are to be welcomed as Christ—especially the poor and pilgrims, because in them Christ is received even more clearly.'"
            ),
            offlineChaptersEs = listOf(
                "Prólogo: 'Escucha, hijo mío, con el oído de tu corazón.'",
                "Cap. 53 (Hospitalidad): 'Todos los huéspedes que lleguen sean recibidos como Cristo mismo, con especial cariño hacia los pobres y peregrinos.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/50040",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_athanasius_incarnation",
            titleEn = "On the Incarnation",
            titleEs = "Sobre la Encarnación del Verbo",
            authorEn = "St. Athanasius of Alexandria",
            authorEs = "San Atanasio de Alejandría",
            year = "c. 318 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Classic early Christian masterpiece explaining why God came close in Jesus—like a loving artist restoring a faded portrait.",
            summaryEs = "Clásico temprano que explica por qué Dios se acercó en Jesús, como un artista amoroso que restaura un retrato dañado.",
            offlineChaptersEn = listOf(
                "Section 14: 'When a portrait painted on wood has been smudged by stains from outside, the original subject must come again so the portrait can be renewed. In the very same way, the loving Word of God came in person to restore God's image in us.'",
                "Section 54: 'He became what we are so that He might bring us into the joy and light of God.'"
            ),
            offlineChaptersEs = listOf(
                "Sección 14: 'Cuando un retrato pintado se ha borrado por el polvo, el modelo original vuelve para renovarlo. Así vino el Verbo de Dios para restaurar en nosotros la imagen divina.'",
                "Sección 54: 'Se hizo cercano a nosotros para llenarnos de la alegría y la luz de Dios.'"
            ),
            freeEbookUrl = "https://www.ccel.org/ccel/athanasius/incarnation",
            freeFormatsLabel = "TXT • PDF • EPUB"
        ),
        SacredClassicBook(
            id = "lit_chrysostom_homilies",
            titleEn = "Homilies on the Gospel of Matthew",
            titleEs = "Homilías sobre el Evangelio de San Mateo",
            authorEn = "St. John Chrysostom",
            authorEs = "San Juan Crisóstomo",
            year = "c. 390 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Warm, eloquent sermons from the 'Golden-Mouthed' Father on mercy to the poor, family prayer, and loving enemies.",
            summaryEs = "Elocuentes sermones del 'Boca de Oro' sobre la misericordia hacia los necesitados, la familia como iglesia doméstica y el perdón.",
            offlineChaptersEn = listOf(
                "Homily 20 (The Domestic Church): 'Make your home a little church! Where husband, wife, and children gather in kindness, Scripture, and prayer, Christ Himself dwells among them.'",
                "Homily 50: 'Do you wish to honor the Body of Christ? Do not ignore Him when He is hungry or cold in your neighbor.'"
            ),
            offlineChaptersEs = listOf(
                "Homilía 20 (Iglesia Doméstica): 'Haz de tu hogar una pequeña iglesia: donde padres e hijos se reúnen en bondad y oración, Cristo mismo habita entre ellos.'",
                "Homilía 50: '¿Deseas honrar a Cristo? No lo pases de largo cuando tiene hambre o frío en tu prójimo.'"
            ),
            freeEbookUrl = "https://www.ccel.org/ccel/schaff/npnf110",
            freeFormatsLabel = "TXT • PDF • EPUB"
        ),
        SacredClassicBook(
            id = "lit_patrick_confessio",
            titleEn = "Confessio & The Breastplate Prayer",
            titleEs = "Confesión y la Coraza de San Patricio",
            authorEn = "St. Patrick of Ireland",
            authorEs = "San Patricio de Irlanda",
            year = "c. 450 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Humble testimony of forgiving captors and praying with Christ before, behind, within, and beside every step.",
            summaryEs = "Humilde testimonio de perdón y la célebre oración pidiendo a Cristo delante, detrás, dentro y alrededor de cada paso.",
            offlineChaptersEn = listOf(
                "The Lorica (Breastplate): 'Christ with me, Christ before me, Christ behind me, Christ in me, Christ beneath me, Christ above me, Christ on my right, Christ on my left, Christ in the heart of every person who thinks of me.'",
                "Confessio: 'I am Patrick, a simple servant, yet God upheld me in lonely fields and turned my sorrow into love for the people of Ireland.'"
            ),
            offlineChaptersEs = listOf(
                "La Coraza: 'Cristo conmigo, Cristo delante de mí, Cristo detrás de mí, Cristo dentro de mí, Cristo a mi derecha y a mi izquierda, Cristo en el corazón de quien piensa en mí.'",
                "Confesión: 'Soy Patricio, un siervo sencillo, pero Dios me sostuvo en la soledad y transformó mi dolor en amor por los demás.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/18482",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_didache",
            titleEn = "The Didache (Teaching of the Twelve Apostles)",
            titleEs = "La Didajé (Enseñanza de los Doce Apóstoles)",
            authorEn = "Early Christian Community",
            authorEs = "Comunidad Cristiana Primitiva",
            year = "c. 70–100 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "The earliest Christian handbook outside the New Testament—teaching the Way of Life, gratitude, hospitality, and the Lord's Prayer.",
            summaryEs = "El manual cristiano más antiguo fuera del Nuevo Testamento: enseña el Camino de la Vida, la gratitud y la hospitalidad.",
            offlineChaptersEn = listOf(
                "Chapter 1 (The Way of Life): 'There are two ways, one of life and one of death. The Way of Life is this: First, love God who made you; second, love your neighbor as yourself; and whatever you would not wish done to you, do not do to another.'",
                "Chapter 9 (Eucharistic Gratitude): 'Just as this broken bread was scattered upon the hills and gathered to become one, so let Your people be gathered from the ends of the earth in peace.'"
            ),
            offlineChaptersEs = listOf(
                "Cap. 1 (El Camino de la Vida): 'Primero, ama a Dios que te creó; segundo, ama a tu prójimo como a ti mismo; y no hagas a nadie lo que no quieres que te hagan a ti.'",
                "Cap. 9 (Gratitud): 'Como el trigo disperso en las colinas se reunió en un solo pan, así reúne a tus hijos desde todos los confines de la tierra en paz.'"
            ),
            freeEbookUrl = "https://www.ccel.org/ccel/richardson/fathers.viii.i.iii.html",
            freeFormatsLabel = "TXT • PDF • HTML"
        ),
        SacredClassicBook(
            id = "lit_chesterton_orthodoxy",
            titleEn = "Orthodoxy & St. Francis of Assisi",
            titleEs = "Ortodoxia y San Francisco de Asís",
            authorEn = "G.K. Chesterton",
            authorEs = "G.K. Chesterton",
            year = "1908 / 1923",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Witty, joyful defense of wonder, gratitude, and childlike delight in creation—reminding us that 'angels can fly because they take themselves lightly.'",
            summaryEs = "Alegre y brillante celebración del asombro y la gratitud: 'Los ángeles vuelan porque se toman a sí mismos con ligereza.'",
            offlineChaptersEn = listOf(
                "The Ethics of Elfland: 'Because children have abounding vitality, they want things repeated and unchanged. They always say, Do it again! Perhaps God is strong enough to exult in monotony—saying to the sun every morning: Do it again!'",
                "On Joy: 'Joy is the gigantic secret of the Christian.'"
            ),
            offlineChaptersEs = listOf(
                "Ética del País de las Hadas: 'Los niños llenos de vida siempre dicen: ¡Hazlo otra vez! Tal vez Dios tiene tanta alegría que cada mañana le dice al sol: ¡Hazlo otra vez!'",
                "Sobre el Gozo: 'La alegría es el gigantesco secreto del cristiano.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/130",
            freeFormatsLabel = "TXT • EPUB • Kindle • HTML"
        ),
        SacredClassicBook(
            id = "lit_bunyan_pilgrim",
            titleEn = "The Pilgrim's Progress",
            titleEs = "El Progreso del Peregrino",
            authorEn = "John Bunyan",
            authorEs = "John Bunyan",
            year = "1678",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Classic allegory of a traveler named Christian finding freedom from heavy burdens, walking through valleys with Faithful and Hopeful toward the Celestial City.",
            summaryEs = "Célebre alegoría de un peregrino que halla alivio de sus pesadas cargas y camina con Esperanza hacia la Ciudad Celestial.",
            offlineChaptersEn = listOf(
                "At the Cross: 'Just as Christian came up with the Cross, his burden loosed from off his shoulders and fell from off his back... Then was Christian glad and lightsome, and gave three leaps for joy and went on singing!'",
                "Doubting Castle: Even when trapped in Giant Despair's dungeon, Christian remembered the Key called Promise right in his pocket, which opened every locked gate."
            ),
            offlineChaptersEs = listOf(
                "Ante la Cruz: 'Al acercarse a la Cruz, la pesada carga se soltó de los hombros de Cristiano y rodó lejos... ¡Entonces dio saltos de alegría y siguió su camino cantando!'",
                "El Castillo de la Duda: Aun en la tristeza, recordó la Llave llamada Promesa guardada en su pecho, capaz de abrir toda puerta cerrada."
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/131",
            freeFormatsLabel = "TXT • EPUB • PDF • HTML"
        ),
        SacredClassicBook(
            id = "lit_pascal_pensees",
            titleEn = "Pensées (Thoughts on Faith & the Heart)",
            titleEs = "Pensamientos (Fe y el Corazón)",
            authorEn = "Blaise Pascal",
            authorEs = "Blaise Pascal",
            year = "1670",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Mathematician and Christian thinker reflecting on humility, wonder at the starry skies, and the wisdom of the heart.",
            summaryEs = "Matemático y pensador cristiano reflexionando sobre la humildad, el asombro y las razones del corazón.",
            offlineChaptersEn = listOf(
                "Thought 277: 'The heart has its reasons which reason knows not... It is the heart which feels God, and not merely abstract logic.'",
                "The Memorial: 'Fire. God of Abraham, God of Isaac, God of Jacob—not merely of philosophers, but of living joy, peace, and certainty!'"
            ),
            offlineChaptersEs = listOf(
                "Pensamiento 277: 'El corazón tiene razones que la razón desconoce... Es el corazón el que siente a Dios.'",
                "El Memorial: '¡Fuego, alegría, paz y certeza en el Dios vivo de amor!'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/18269",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_liguori_uniformity",
            titleEn = "Uniformity with God's Will",
            titleEs = "Conformidad con la Voluntad de Dios",
            authorEn = "St. Alphonsus Liguori",
            authorEs = "San Alfonso María de Ligorio",
            year = "1755",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Gentle, practical peace for hard days—trusting that God's loving providence weaves good even out of unexpected trials.",
            summaryEs = "Paz práctica para días difíciles: confiar en que la providencia amorosa de Dios saca bien incluso de las pruebas.",
            offlineChaptersEn = listOf(
                "Section 1: 'All our peace consists in loving God's gentle will in small moments as well as great ones. When we entrust our worries to Our Heavenly Father, anxiety loses its grip.'",
                "Section 4: 'Say quietly in every turn of life: Father, I trust Your tender heart.'"
            ),
            offlineChaptersEs = listOf(
                "Sección 1: 'Toda nuestra paz nace de confiar en la voluntad amorosa de Dios tanto en los momentos sencillos como en las pruebas.'",
                "Sección 4: 'Di en calma ante cada giro de la vida: Padre, confío en tu corazón bondadoso.'"
            ),
            freeEbookUrl = "https://archive.org/search?query=Alphonsus+Liguori+Uniformity+with+Gods+Will",
            freeFormatsLabel = "PDF • TXT • EPUB"
        ),
        SacredClassicBook(
            id = "lit_montfort_mary",
            titleEn = "True Devotion to Mary & Secret of the Rosary",
            titleEs = "Tratado de la Verdadera Devoción y Secreto del Rosario",
            authorEn = "St. Louis de Montfort",
            authorEs = "San Luis María Grignion de Montfort",
            year = "c. 1712",
            category = SacredLiteratureCategory.MARIAN_GUADALUPE,
            summaryEn = "Beloved Marian classic explaining how Holy Mother Mary always leads souls gently and directly to her Son Jesus.",
            summaryEs = "Clásico mariano que muestra cómo la Virgen María siempre conduce los corazones con dulzura hacia su Hijo Jesús.",
            offlineChaptersEn = listOf(
                "To Jesus Through Mary: 'Mary is the gentle echo of God; whenever you say Mary, she lovingly points straight to Jesus.'",
                "Secret of the Rosary: 'Each Hail Mary prayed slowly from the heart is like a fragrant rose offered to Our Lord and His Mother.'"
            ),
            offlineChaptersEs = listOf(
                "A Jesús por María: 'María es el eco fiel de Dios; cada vez que acudes a ella, te conduce con ternura directamente a Jesús.'",
                "Secreto del Rosario: 'Cada Avemaría rezada con calma y amor es como una rosa ofrecida al Señor y a su Madre.'"
            ),
            freeEbookUrl = "https://www.ewtn.com/catholicism/library/treatise-on-true-devotion-to-the-blessed-virgin-6064",
            freeFormatsLabel = "Online Text • PDF • EPUB"
        ),
        SacredClassicBook(
            id = "lit_augustine_city",
            titleEn = "The City of God (Selections on Peace)",
            titleEs = "La Ciudad de Dios (Sobre la Paz)",
            authorEn = "St. Augustine of Hippo",
            authorEs = "San Agustín de Hipona",
            year = "426 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Monumental reflection on history, justice, forgiveness, and peace as 'the tranquility of order' built on love.",
            summaryEs = "Obra monumental sobre la historia, la justicia, el perdón y la paz como 'la tranquilidad del orden' nacida del amor.",
            offlineChaptersEn = listOf(
                "Book XIX, Ch. 13: 'The peace of the home is ordered harmony in loving and helping one another; the peace of the whole creation is the tranquility of loving order under God.'",
                "Book XIV: 'Two loves have built two cities: selfishness builds pride, while humble love builds the City of God.'"
            ),
            offlineChaptersEs = listOf(
                "Libro XIX, Cap. 13: 'La paz del hogar es la concordia amorosa de ayudarse mutuamente; la paz de toda la creación es la tranquilidad del orden guiado por el amor.'",
                "Libro XIV: 'El amor humilde construye la Ciudad de Dios, donde todos los pueblos se hermanan en paz.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/45304",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_ambrose_duties",
            titleEn = "On the Duties & Kindness Toward All",
            titleEs = "Sobre los Deberes y la Bondad Hacia Todos",
            authorEn = "St. Ambrose of Milan",
            authorEs = "San Ambrosio de Milán",
            year = "c. 388 AD",
            category = SacredLiteratureCategory.CHURCH_FATHERS,
            summaryEn = "Early Christian ethics on generosity, defending the vulnerable, and remembering that the earth's abundance was created for all.",
            summaryEs = "Ética cristiana primitiva sobre la generosidad, el cuidado de los vulnerables y el bien común de la tierra.",
            offlineChaptersEn = listOf(
                "Book I, Ch. 28: 'Nature has poured forth all things for the common use of all humanity. Let kindness, fairness, and hospitality shine in every community.'",
                "Book II: 'Mercy and gentle counsel heal wounds far faster than harsh judgment.'"
            ),
            offlineChaptersEs = listOf(
                "Libro I, Cap. 28: 'La naturaleza fue creada para el bien común de toda la humanidad; que la bondad y la hospitalidad brillen en cada comunidad.'",
                "Libro II: 'La misericordia y el consejo amable sanan las heridas mucho más rápido que el juicio severo.'"
            ),
            freeEbookUrl = "https://www.ccel.org/ccel/schaff/npnf210",
            freeFormatsLabel = "TXT • PDF • EPUB"
        ),
        SacredClassicBook(
            id = "lit_herbert_temple",
            titleEn = "The Temple (Love Bade Me Welcome)",
            titleEs = "El Templo (El Amor Me Dio la Bienvenida)",
            authorEn = "George Herbert",
            authorEs = "George Herbert",
            year = "1633",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Tender sacred poetry famous for 'Love (III)', picturing God's grace welcoming weary, doubting souls to the table of joy.",
            summaryEs = "Tierna poesía sagrada célebre por 'Amor (III)', que muestra a la gracia de Dios acogiendo con dulzura a cada alma cansada.",
            offlineChaptersEn = listOf(
                "Love (III): 'Love bade me welcome: yet my soul drew back, guilty of dust and sin. But quick-eyed Love, observing me grow slack, drew nearer to me, sweetly questioning if I lacked anything... You must sit down, says Love, and taste My meat: so I did sit and eat.'"
            ),
            offlineChaptersEs = listOf(
                "Amor (III): 'El Amor me dio la bienvenida, mas mi alma dudaba por sus faltas. Pero el Amor atento se acercó con dulzura preguntando si algo me faltaba y dijo: Siéntate a mi mesa y descansa. Y así me senté en paz.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/16779",
            freeFormatsLabel = "TXT • EPUB • HTML"
        ),
        SacredClassicBook(
            id = "lit_kierkegaard_love",
            titleEn = "Works of Love (Public-Domain Selections)",
            titleEs = "Las Obras del Amor (Selecciones)",
            authorEn = "Søren Kierkegaard",
            authorEs = "Søren Kierkegaard",
            year = "1847",
            category = SacredLiteratureCategory.DEVOTIONAL_CLASSICS,
            summaryEn = "Profound meditation on Jesus' commandment to love our neighbor—every single person we meet—with patience and hope.",
            summaryEs = "Profunda meditación sobre el mandamiento de Jesús de amar al prójimo —a cada persona que encontramos— con paciencia y esperanza.",
            offlineChaptersEn = listOf(
                "On Loving the Neighbor: 'Your neighbor is the first person you see when you step outside your door—worthy of respect, patience, and kindness simply because God loves them.'",
                "Love Builds Up: 'True love looks for the hidden good in another person and gently helps it grow.'"
            ),
            offlineChaptersEs = listOf(
                "Amar al Prójimo: 'Tu prójimo es la primera persona que ves al abrir tu puerta, digna de respeto y bondad porque Dios la ama.'",
                "El Amor Edifica: 'El amor verdadero busca el bien escondido en el otro y lo ayuda a florecer.'"
            ),
            freeEbookUrl = "https://archive.org/search?query=Kierkegaard+Works+of+Love",
            freeFormatsLabel = "PDF • Archive • Text"
        ),
        SacredClassicBook(
            id = "lit_enoch_charles",
            titleEn = "The Book of Enoch (Ethiopian Ge'ez Heritage)",
            titleEs = "El Libro de Enoc (Herencia Etíope Ge'ez)",
            authorEn = "R.H. Charles Public-Domain Edition",
            authorEs = "Edición Histórica de Dominio Público (R.H. Charles)",
            year = "1917 Translation (Ancient Ge'ez)",
            category = SacredLiteratureCategory.ANCIENT_TRADITIONS,
            summaryEn = "Complete English public-domain translation from the ancient Ethiopian Ge'ez manuscripts revered in the 81-book Ethiopian Orthodox Bible.",
            summaryEs = "Traducción de dominio público desde los antiguos manuscritos etíopes Ge'ez venerados en la Biblia Ortodoxa Etíope de 81 libros.",
            offlineChaptersEn = listOf(
                "Chapter 1 & 2: 'Contemplate all the works in heaven—how the sun, moon, and stars keep their joyful course without failing—and look at the green earth and trees obeying the Creator in every season.'",
                "Chapter 48 (The Son of Man): 'He shall be a staff to the righteous whereon to stay themselves and not fall; He shall be the light of the peoples and the hope of those who are troubled in heart.'"
            ),
            offlineChaptersEs = listOf(
                "Cap. 1 y 2: 'Contempla las obras del cielo y el verdor de los árboles en la tierra, cómo siguen con fidelidad la sabiduría del Creador en cada estación.'",
                "Cap. 48 (El Hijo del Hombre): 'Será apoyo de los justos, luz para todos los pueblos y esperanza para los corazones afligidos.'"
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/63280",
            freeFormatsLabel = "TXT • EPUB • PDF • HTML"
        ),
        SacredClassicBook(
            id = "lit_book_of_mormon_classic",
            titleEn = "The Book of Mormon (1830 Classic Public-Domain Selections)",
            titleEs = "El Libro de Mormón (Selecciones Clásicas)",
            authorEn = "The Church of Jesus Christ of Latter-day Saints Heritage",
            authorEs = "Herencia de La Iglesia de Jesucristo (SUD)",
            year = "1830 Public-Domain Edition",
            category = SacredLiteratureCategory.ANCIENT_TRADITIONS,
            summaryEn = "Classic companion Christian scripture testifying of Jesus Christ, charitable service, humble faith, and His tender blessing of little children.",
            summaryEs = "Escritura cristiana compañera que da testimonio de Jesucristo, el servicio caritativo, la fe humilde y su bendición a los niños.",
            offlineChaptersEn = listOf(
                "Moroni 7:45–47 (Charity): 'Charity suffereth long, and is kind, and is not puffed up, seeketh not her own, is not easily provoked... Charity is the pure love of Christ, and it endureth forever.'",
                "2 Nephi 2:25: 'Adam fell that men might be; and men are, that they might have joy.' Every life is meant for purposeful love, growth, and lasting joy in Christ."
            ),
            offlineChaptersEs = listOf(
                "Moroni 7:45–47 (La Caridad): 'La caridad es sufrida y es benigna, no busca lo suyo ni se irrita fácilmente... La caridad es el amor puro de Cristo, y permanece para siempre.'",
                "2 Nefi 2:25: 'Existen los hombres para que tengan gozo.' Cada vida está llamada al amor, el servicio y la alegría duradera en Cristo."
            ),
            freeEbookUrl = "https://www.gutenberg.org/ebooks/17",
            freeFormatsLabel = "TXT • EPUB • PDF • HTML"
        )
    )

    val books: List<SacredClassicBook> by lazy {
        (coreBooks + WebAppCatalogSyncLoader.booksDelta).distinctBy { it.id }
    }
}
