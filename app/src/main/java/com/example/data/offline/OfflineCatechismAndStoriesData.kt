package com.example.data.offline

import com.example.R
import com.example.data.model.CatechismChapter
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.ExternalFaithResource
import com.example.data.model.ExternalResourceType
import com.example.data.model.PanDirection
import com.example.data.model.QuizQuestion

object OfflineCatechismAndStoriesData {

    private val coreClassicalStories: List<ClassicalAnimatedStory> = listOf(
        ClassicalAnimatedStory(
            id = "story_annunciation",
            titleEn = "The Annunciation at Nazareth",
            titleEs = "La Anunciación en Nazaret",
            subtitleEn = "Archangel Gabriel greets Mary with grace & peace",
            subtitleEs = "El Arcángel Gabriel saluda a María con gracia y paz",
            artworkRes = R.drawable.img_classical_annunciation_1798037954451,
            classicalReferenceEn = "Inspired by Fra Angelico's Annunciation (c. 1440, San Marco, Florence) & Sandro Botticelli's Cestello Annunciation (1489, Uffizi)",
            classicalReferenceEs = "Inspirada en La Anunciación de Fra Angélico (c. 1440, Florencia) y La Anunciación de Botticelli (1489, Uffizi)",
            museumUrl = "https://www.uffizi.it/en/artworks/annunciation-botticelli",
            museumLabelEn = "Explore Botticelli's Annunciation at Uffizi Gallery",
            museumLabelEs = "Explorar La Anunciación de Botticelli (Galería Uffizi)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Quiet Courtyard in Galilee",
                    headingEs = "Un Patio Silencioso en Galilea",
                    narrationEn = "In the humble hillside village of Nazareth, far from palaces and noise, a young woman named Mary prayed quietly beside sunlit olive trees. Great Renaissance masters painted this moment in golden light to show that heaven chooses humility over power.",
                    narrationEs = "En la humilde aldea de Nazaret, lejos de palacios y ruido, una joven llamada María oraba en paz junto a los olivos. Los grandes maestros del Renacimiento pintaron este instante en luz dorada para mostrar que el cielo elige la humildad.",
                    scriptureRef = "Luke 1:26–27",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "The Messenger of Peace",
                    headingEs = "El Mensajero de la Paz",
                    narrationEn = "Archangel Gabriel entered bearing a white lily—ancient emblem of pure love—and spoke gently: 'Rejoice, full of grace, the Lord is with you. Do not be afraid.' Mary pondered his greeting with thoughtful courage.",
                    narrationEs = "El Arcángel Gabriel entró con un lirio blanco—símbolo antiguo de amor puro—y le habló con dulzura: 'Alégrate, llena de gracia, el Señor está contigo. No temas.' María meditó sus palabras con serena valentía.",
                    scriptureRef = "Luke 1:28–33",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Mary's Humble 'Yes' (Fiat)",
                    headingEs = "El Humilde 'Sí' de María (Fiat)",
                    narrationEn = "With open hands and serene trust, Mary answered: 'Let it be done to me according to your word.' That single loving 'Yes' opened a path of mercy, dignity, and peace for every family across all generations.",
                    narrationEs = "Con manos abiertas y confianza serena, María respondió: 'Hágase en mí según tu palabra.' Ese único 'Sí' lleno de amor abrió un camino de misericordia y paz para todas las familias y generaciones.",
                    scriptureRef = "Luke 1:38",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_good_shepherd",
            titleEn = "The Good Shepherd of Galilee",
            titleEs = "El Buen Pastor de Galilea",
            subtitleEn = "Compassionate care for every wandering heart",
            subtitleEs = "Cuidado compasivo por cada corazón",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611,
            classicalReferenceEn = "Inspired by Bartolomé Esteban Murillo's The Good Shepherd (c. 1660, Prado Museum) & Rembrandt's luminous chiaroscuro gospel etchings",
            classicalReferenceEs = "Inspirada en El Buen Pastor de Bartolomé Esteban Murillo (c. 1660, Museo del Prado) y el claroscuro de Rembrandt",
            museumUrl = "https://www.museodelprado.es/en/the-collection/art-work/the-good-shepherd/c2898119-6833-4a69-a08c-b411188a59b0",
            museumLabelEn = "View Murillo's Good Shepherd at the Prado Museum",
            museumLabelEs = "Ver El Buen Pastor de Murillo en el Museo del Prado",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Knowing Each One by Name",
                    headingEs = "Conociendo a Cada Uno por Su Nombre",
                    narrationEn = "Along the golden hills of Galilee, shepherds walked ahead of their flocks, calling each lamb by a familiar, gentle voice. Jesus looked over the crowds—rich and poor, insider and outsider alike—and spoke of a love that never abandons a single soul.",
                    narrationEs = "Por las colinas doradas de Galilea, los pastores caminaban delante de su rebaño llamando a cada oveja con voz serena. Jesús miró a todos—sin distinción alguna—y habló de un amor que nunca abandona a nadie.",
                    scriptureRef = "John 10:11–14",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Leaving the Ninety-Nine for One",
                    headingEs = "Buscando a la Oveja Perdida",
                    narrationEn = "If even one little lamb wanders into rocky thorns, the shepherd climbs the hills until dusk, lifts the frightened creature onto his shoulders, and carries it home rejoicing. No one is ever too lost or forgotten to be cherished.",
                    narrationEs = "Si tan solo una pequeña oveja se extravía entre espinos, el pastor sube las colinas hasta hallarla, la levanta sobre sus hombros y vuelve a casa con alegría. Nadie está nunca demasiado perdido para ser amado.",
                    scriptureRef = "Luke 15:4–6",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "One Flock in Universal Love",
                    headingEs = "Un Solo Rebaño en Amor Universal",
                    narrationEn = "Jesus reminded His listeners that His care extends beyond every border and label: 'I have other sheep who do not belong to this fold.' Every neighbor on earth—of every race and spiritual path—is held in sacred dignity.",
                    narrationEs = "Jesús recordó que su cuidado supera toda frontera: 'Tengo otras ovejas que no son de este redil.' Cada prójimo en la tierra—de toda raza y creencia—posee una dignidad sagrada.",
                    scriptureRef = "John 10:16",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_calming_storm",
            titleEn = "Peace Upon the Stormy Sea",
            titleEs = "Paz Sobre el Mar Tormentoso",
            subtitleEn = "Finding stillness in life's sudden tempests",
            subtitleEs = "Hallar serenidad en medio de las tormentas",
            artworkRes = R.drawable.img_classical_calming_storm_1798037956329,
            classicalReferenceEn = "Inspired by Rembrandt van Rijn's The Storm on the Sea of Galilee (1633) & Ludolf Backhuysen's Dutch Golden Age seascapes",
            classicalReferenceEs = "Inspirada en La Tormenta en el Mar de Galilea de Rembrandt van Rijn (1633)",
            museumUrl = "https://www.gardnermuseum.org/experience/collection/10953",
            museumLabelEn = "Learn about Rembrandt's Storm on the Sea of Galilee",
            museumLabelEs = "Conocer La Tormenta en el Mar de Galilea de Rembrandt",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "When Sudden Winds Rise",
                    headingEs = "Cuando el Viento Se Levanta",
                    narrationEn = "Crossing the Sea of Galilee at twilight, fierce mountain gusts whipped dark waves over the disciples' wooden fishing boat. Rembrandt famously painted the sailors straining at the ropes—showing how human fear feels when life grows overwhelming.",
                    narrationEs = "Al cruzar el Mar de Galilea al atardecer, ráfagas repentinas alzaron olas sobre la barca de los discípulos. Rembrandt retrató a los marineros sujetando las cuerdas, mostrando cómo se siente el miedo humano ante las tormentas.",
                    scriptureRef = "Mark 4:35–38",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "'Peace, Be Still'",
                    headingEs = "'Paz, Cálmate'",
                    narrationEn = "Awakened by His frightened friends, Jesus stood calmly in the stern and spoke two quiet words to the wind and waves: 'Peace, be still.' Immediately the gale softened into a mirror of golden calm.",
                    narrationEs = "Despertado por sus amigos asustados, Jesús se puso en pie con calma y dijo dos breves palabras al viento y las olas: 'Paz, cálmate.' De inmediato el vendaval se volvió un mar tranquilo y luminoso.",
                    scriptureRef = "Mark 4:39–41",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Carrying Calm Into Our Homes",
                    headingEs = "Llevando Calma a Nuestro Hogar",
                    narrationEn = "Even when outer storms roar, inner peace is possible. Breathing slowly, trusting love over panic, and speaking gently to our family turns any troubled boat into a harbor of hope.",
                    narrationEs = "Incluso cuando rugen tormentas externas, la paz interior es posible. Respirar con calma, elegir la confianza sobre el pánico y hablar con ternura en familia transforma la inquietud en esperanza.",
                    scriptureRef = "John 14:27",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_canticle_creation",
            titleEn = "The Sacred Garden of Creation",
            titleEs = "El Jardín Sagrado de la Creación",
            subtitleEn = "Scripture & St. Francis celebrating our living Earth",
            subtitleEs = "La Escritura y San Francisco celebrando la Tierra viva",
            artworkRes = R.drawable.img_earth_garden_1798035484558,
            classicalReferenceEn = "Inspired by Giotto's St. Francis Preaching to the Birds (c. 1297, Assisi) & Giovanni Bellini's St. Francis in the Desert (Frick Collection)",
            classicalReferenceEs = "Inspirada en San Francisco Predicando a las Aves de Giotto (c. 1297, Asís) y Bellini",
            museumUrl = "https://collections.frick.org/objects/39/st-francis-in-the-desert",
            museumLabelEn = "Explore Bellini's St. Francis in the Desert (Frick Collection)",
            museumLabelEs = "Explorar San Francisco en el Desierto de Bellini",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Creation Declared 'Very Good'",
                    headingEs = "La Creación Llamada 'Muy Buena'",
                    narrationEn = "From the opening dawn of Genesis, sunlight, oceans, forests, whales, songbirds, and humanity are woven together in one chorus of blessing—entrusted to us not to exploit, but to till and gently keep.",
                    narrationEs = "Desde el primer amanecer del Génesis, la luz, los mares, bosques, aves y humanidad forman un solo coro de bendición, confiado a nuestras manos para cuidar y proteger con amor.",
                    scriptureRef = "Genesis 1:31 & 2:15",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Brother Sun & Sister Earth",
                    headingEs = "Hermano Sol y Madre Tierra",
                    narrationEn = "Centuries later in Assisi, Saint Francis listened to Jesus's words about the lilies and sparrows and sang gratitude for Brother Wind, Sister Water, and every woodland creature—welcoming all peoples as brothers and sisters.",
                    narrationEs = "Siglos después en Asís, San Francisco escuchó las palabras de Jesús sobre los lirios y las aves y cantó con gratitud al Hermano Viento, la Hermana Agua y cada criatura del bosque.",
                    scriptureRef = "Matthew 6:26–29",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_3nephi_children",
            titleEn = "Jesus Blesses the Little Children in Bountiful (3 Nephi 17)",
            titleEs = "Jesús Bendice a los Niños Pequeños en Abundancia (3 Nefi 17)",
            subtitleEn = "The Book of Mormon witness of Christ weeping with joy and angels encircling little children",
            subtitleEs = "Testimonio del Libro de Mormón sobre Cristo llorando de gozo y ángeles rodeando a los niños",
            artworkRes = R.drawable.img_kids_angels_chorus_1798052168993,
            classicalReferenceEn = "Inspired by Sacred Witness of Christ in the Americas (3 Nephi 17:11–24 & Mark 10:13–16)",
            classicalReferenceEs = "Inspirada en el Testimonio Sagrado de Cristo en las Américas (3 Nefi 17:11–24 y Marcos 10:13–16)",
            museumUrl = "https://www.churchofjesuschrist.org/study/scriptures/bofm/3-ne/17",
            museumLabelEn = "Read 3 Nephi 17 (Book of Mormon — Free Official Text)",
            museumLabelEs = "Leer 3 Nefi 17 (Libro de Mormón — Texto Oficial Gratuito)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Have Ye Any That Are Sick Among You?",
                    headingEs = "¿Tenéis Enfermos Entre Vosotros?",
                    narrationEn = "After His Resurrection, as recorded in 3 Nephi 17 of the Book of Mormon, the risen Savior felt deep compassion for the gathered families at the temple in Bountiful. He invited them to bring forth the lame, the blind, the sorrowful, and the afflicted—and He healed every one of them with tender love.",
                    narrationEs = "Después de Su Resurrección, según relata 3 Nefi 17 en el Libro de Mormón, el Salvador resucitado sintió profunda compasión por las familias reunidas en el templo de Abundancia. Invitó a traer a los enfermos, afligidos y tristes, y los sanó a todos con tierno amor.",
                    scriptureRef = "3 Nephi 17:7–10 • Mark 10:14",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "He Took Their Little Children One by One",
                    headingEs = "Tomó a Sus Niños Pequeños Uno por Uno",
                    narrationEn = "Jesus wept with joy, took their little children one by one, blessed each child, and prayed unto the Father for them. Then He said, 'Behold your little ones.' As the parents looked upward, they beheld the heavens open and radiant angels descending as if in the midst of fire, encircling the children and ministering to them.",
                    narrationEs = "Jesús lloró de gozo, tomó a los niños pequeños uno por uno, los bendijo y oró al Padre por ellos. Luego dijo: 'He aquí a vuestros pequeñitos'. Al mirar hacia el cielo, los padres vieron abrirse los cielos y descender ángeles luminosos que rodearon a los niños con paz y amor.",
                    scriptureRef = "3 Nephi 17:21–24",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_king_benjamin_service",
            titleEn = "King Benjamin's Sermon of Humble Service (Mosiah 2)",
            titleEs = "El Sermón de Servicio Humilde del Rey Benjamín (Mosíah 2)",
            subtitleEn = "When ye are in the service of your fellow beings, ye are only in the service of your God",
            subtitleEs = "Cuando os halláis al servicio de vuestros semejantes, solo estáis al servicio de vuestro Dios",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719,
            classicalReferenceEn = "Inspired by Mosiah 2:17 & Matthew 25:40 — Shared Christian & Latter-day Saint Ethic of Charity",
            classicalReferenceEs = "Inspirada en Mosíah 2:17 y Mateo 25:40 — Ética compartida de caridad cristiana y de los Santos de los Últimos Días",
            museumUrl = "https://www.churchofjesuschrist.org/study/scriptures/bofm/mosiah/2",
            museumLabelEn = "Read Mosiah 2 (Book of Mormon — Free Official Text)",
            museumLabelEs = "Leer Mosíah 2 (Libro de Mormón — Texto Oficial Gratuito)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Families Gather in Tents Facing the Temple",
                    headingEs = "Familias Reunidas en Tiendas Mirando al Templo",
                    narrationEn = "In the Book of Mormon, the aging, humble King Benjamin refused to live in luxury or burden his people with heavy taxes. Instead, he labored with his own hands and invited every family to pitch their tents with doors facing the temple to hear a final message of gratitude, repentance, and loving service.",
                    narrationEs = "En el Libro de Mormón, el humilde rey Benjamín rehusó vivir en lujos o cargar a su pueblo. Trabajó con sus propias manos e invitó a cada familia a colocar las puertas de sus tiendas mirando al templo para escuchar un mensaje de gratitud y servicio amoroso.",
                    scriptureRef = "Mosiah 2:5–14",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Serving Our Neighbor Serves God",
                    headingEs = "Servir al Prójimo Es Servir a Dios",
                    narrationEn = "From his wooden tower, King Benjamin taught a timeless truth cherished alongside Jesus's Gospel: 'When ye are in the service of your fellow beings ye are only in the service of your God.' He urged parents to teach their children to love and serve one another, and never to turn away anyone in need.",
                    narrationEs = "Desde su torre de madera, el rey Benjamín enseñó una verdad eterna en armonía con el Evangelio de Jesús: 'Cuando os halláis al servicio de vuestros semejantes, solo estáis al servicio de vuestro Dios'. Invitó a los padres a enseñar a sus hijos a amarse y servirse unos a otros.",
                    scriptureRef = "Mosiah 2:17 • Mosiah 4:14–16",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        )
    )

    val classicalAnimatedStories: List<ClassicalAnimatedStory> by lazy {
        (coreClassicalStories +
            OfflineDeepStoriesExpansion.expandedClassicalBibleStories +
            OfflineExtendedStoriesData.extraClassicalStories +
            OfflineClassicalMegaStories.megaClassicalStories +
            WebAppCatalogSyncLoader.classicalStoriesDelta).distinctBy { it.id }
    }

    val catechismChapters: List<CatechismChapter> = listOf(
        CatechismChapter(
            id = "cat_love_command",
            numberLabel = "01",
            titleEn = "The Heart of Faith: Unconditional Love",
            titleEs = "El Corazón de la Fe: Amor Incondicional",
            summaryEn = "Both Catholic Catechism and historic Christian teaching center everything on Jesus's Great Commandment: loving God wholeheartedly and loving every neighbor as ourselves.",
            summaryEs = "Tanto el Catecismo Católico como toda la tradición cristiana centran todo en el gran mandamiento de Jesús: amar a Dios y amar a cada prójimo como a nosotros mismos.",
            keyPointsEn = listOf(
                "Charity (Agape) is the highest theological virtue—patience, kindness, truth, and forgiving grace (1 Cor 13; CCC 1822).",
                "Faith without loving action toward the poor, lonely, or stranger is incomplete (James 2:14–17).",
                "True holiness is measured not by status or loud words, but by mercy and humility."
            ),
            keyPointsEs = listOf(
                "La caridad (Ágape) es la mayor virtud teologal: paciencia, bondad, verdad y perdón (1 Cor 13; CIC 1822).",
                "La fe se vive concretamente sirviendo con ternura al necesitado, al enfermo y al extranjero (Santiago 2:14–17).",
                "La verdadera santidad se mide por la misericordia y la humildad cotidiana."
            ),
            scriptureAnchor = "Matthew 22:37–40 • CCC 1822–1829",
            inclusiveBridgeEn = "Every major spiritual tradition shares the Golden Rule. Living love without prejudice honors God and welcomes every human being as family.",
            inclusiveBridgeEs = "Todas las grandes tradiciones espirituales comparten la Regla de Oro. Amar sin prejuicios honra a Dios y acoge a cada ser humano como hermano."
        ),
        CatechismChapter(
            id = "cat_mary_saints",
            numberLabel = "02",
            titleEn = "Holy Mother Mary & the Communion of Saints",
            titleEs = "La Santísima Madre María y los Santos",
            summaryEn = "In Catholic tradition, Mary is honored (venerated, never worshiped in place of God) as Mother of Jesus and our spiritual mother who always points us to her Son.",
            summaryEs = "En la tradición católica, María es venerada (nunca adorada en lugar de Dios) como Madre de Jesús y madre espiritual que siempre nos conduce a su Hijo.",
            keyPointsEn = listOf(
                "Adoration (latria) belongs to God alone; Mary and the saints receive loving honor (dulia) as faithful friends who pray with us (CCC 971).",
                "Mary's words at Cana—'Do whatever He tells you'—summarize her whole mission.",
                "Saints like St. Francis, St. Juan Diego, and St. Josephine Bakhita show how ordinary people from every continent live heroically in love."
            ),
            keyPointsEs = listOf(
                "La adoración pertenece solo a Dios; María y los santos reciben veneración cariñosa como amigos fieles que oran con nosotros (CIC 971).",
                "Las palabras de María en Caná—'Hagan lo que Él les diga'—resumen toda su misión.",
                "Santos como San Francisco, San Juan Diego y Santa Bakhita muestran cómo personas de todos los continentes viven en amor heroico."
            ),
            scriptureAnchor = "Luke 1:46–55 • John 2:5 • CCC 963–975",
            inclusiveBridgeEn = "Across Catholic, Orthodox, and Protestant homes, Mary's humility and the inspiring biographies of peacemaking saints unite hearts in gratitude.",
            inclusiveBridgeEs = "En hogares católicos, ortodoxos y cristianos diversos, la humildad de María y las vidas de los santos inspiran servicio y paz."
        ),
        CatechismChapter(
            id = "cat_sacraments_grace",
            numberLabel = "03",
            titleEn = "Grace, Prayer & the Seven Sacraments",
            titleEs = "Gracia, Oración y los Siete Sacramentos",
            summaryEn = "Sacraments are visible signs of invisible divine grace—marking life's sacred milestones from welcome and forgiveness to marriage, healing, and shared communion.",
            summaryEs = "Los sacramentos son signos visibles de gracia invisible que acompañan la vida: desde la acogida y el perdón hasta la familia, la sanación y la comunión.",
            keyPointsEn = listOf(
                "Baptism welcomes each person into God's family; Eucharist gathers the community around Christ's table of gratitude.",
                "Reconciliation celebrates mercy and fresh beginnings; Anointing brings comfort in illness.",
                "Prayer is simply lifting mind and heart to God—through quiet stillness, the Rosary, Scripture, or candid conversation."
            ),
            keyPointsEs = listOf(
                "El Bautismo acoge a cada persona en la familia de Dios; la Eucaristía reúne a la comunidad en gratitud.",
                "La Reconciliación celebra el perdón y los nuevos comienzos; la Unción trae consuelo en la enfermedad.",
                "Orar es elevar la mente y el corazón a Dios: en silencio, con el Rosario, la Biblia o una charla sincera."
            ),
            scriptureAnchor = "Matthew 26:26–28 • CCC 1131, 2559",
            inclusiveBridgeEn = "Even outside formal liturgy, every sincere meal blessing, forgiving embrace, and quiet prayer welcomes grace into everyday family life.",
            inclusiveBridgeEs = "Cada bendición en la mesa, abrazo de perdón y oración sincera abre las puertas a la gracia en el hogar."
        ),
        CatechismChapter(
            id = "cat_angels_choirs",
            numberLabel = "04",
            titleEn = "Angels: Seraphim, Cherubim & Guardians",
            titleEs = "Los Ángeles: Serafines, Querubines y Custodios",
            summaryEn = "Scripture and Catholic tradition celebrate angels as pure spiritual messengers of God's light, wisdom, healing, and care for every human life.",
            summaryEs = "La Escritura y la tradición católica celebran a los ángeles como mensajeros espirituales de la luz, sabiduría, sanación y cuidado de Dios.",
            keyPointsEn = listOf(
                "Seraphim ('burning ones' of love, Isaiah 6) praise God's holiness with six radiant wings.",
                "Cherubim symbolize heavenly wisdom and reverence guarding sacred harmony (Psalm 80, Ezekiel 10).",
                "Archangels Michael (courage), Gabriel (good news), and Raphael (healing) plus Guardian Angels accompany every person with peace (Matthew 18:10; CCC 336)."
            ),
            keyPointsEs = listOf(
                "Los Serafines ('ardientes de amor', Isaías 6) cantan la santidad de Dios con seis alas luminosas.",
                "Los Querubines representan la sabiduría celestial que custodia la armonía sagrada (Salmo 80).",
                "Los Arcángeles Miguel (valentía), Gabriel (buenas nuevas) y Rafael (sanación) junto al Ángel de la Guarda acompañan a cada persona (Mateo 18:10; CIC 336)."
            ),
            scriptureAnchor = "Isaiah 6:1–3 • Matthew 18:10 • CCC 328–336",
            inclusiveBridgeEn = "Angelic messengers of mercy, guidance, and peace appear across Christianity, Judaism, Islam, and global spiritual heritage.",
            inclusiveBridgeEs = "Los ángeles como mensajeros de paz, guía y misericordia son reconocidos con respeto en múltiples tradiciones espirituales."
        ),
        CatechismChapter(
            id = "cat_respect_earth",
            numberLabel = "05",
            titleEn = "Human Dignity, Interfaith Respect & Earth Care",
            titleEs = "Dignidad Humana, Respeto Interreligioso y Tierra",
            summaryEn = "Catholic Social Teaching (including Nostra Aetate and Laudato Si') teaches profound respect for people of all faiths and sacred stewardship of our planet.",
            summaryEs = "La Doctrina Social Católica (como Nostra Aetate y Laudato Si') enseña un profundo respeto hacia personas de toda fe y el cuidado sagrado de nuestro planeta.",
            keyPointsEn = listOf(
                "Every human being—regardless of race, nationality, or religion—bears the image of God and deserves dignity and friendship (CCC 842–843).",
                "Nostra Aetate affirms what is true, holy, and good in all world religions and rejects every form of discrimination.",
                "Care for Creation (Laudato Si') calls families to protect animals, rivers, forests, and future generations."
            ),
            keyPointsEs = listOf(
                "Cada ser humano—sin importar raza, nación o religión—lleva la imagen de Dios y merece dignidad y amistad (CIC 842–843).",
                "Nostra Aetate honra lo verdadero y noble en todas las religiones y rechaza toda discriminación.",
                "El cuidado de la creación (Laudato Si') llama a las familias a proteger animales, ríos, bosques y el futuro de la Tierra."
            ),
            scriptureAnchor = "Genesis 1:27 • Galatians 3:28 • CCC 2415",
            inclusiveBridgeEn = "Peace grows when we stand rooted in love while honoring our neighbors' conscience, heritage, and shared care for Earth.",
            inclusiveBridgeEs = "La paz florece cuando vivimos arraigados en el amor mientras respetamos la conciencia, cultura y hogar común de cada vecino."
        )
    )

    private val coreAdultQuizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "aq_1",
            promptEn = "In the Gospels, what did Jesus call the two greatest commandments upon which all wisdom hangs?",
            promptEs = "En los Evangelios, ¿cuáles dijo Jesús que son los dos mandamientos más grandes?",
            optionsEn = listOf(
                "Love God wholeheartedly and love your neighbor as yourself",
                "Build grand temples and memorize every law",
                "Travel across the sea and gather wealth",
                "Keep silent and stay apart from others"
            ),
            optionsEs = listOf(
                "Amar a Dios con todo el corazón y amar al prójimo como a ti mismo",
                "Construir grandes templos y memorizar normas",
                "Viajar por el mar y reunir riquezas",
                "Apartarse de los demás en silencio"
            ),
            correctIndex = 0,
            explanationEn = "In Matthew 22:37–40, Jesus sums up the entire Law and Prophets in wholehearted love of God and active love for every neighbor.",
            explanationEs = "En Mateo 22:37–40, Jesús resume toda la Ley y los Profetas en amar a Dios y amar activamente a cada prójimo.",
            speakerNoteEn = "Jesus taught that love is the truest mark of every disciple.",
            speakerNoteEs = "Jesús enseñó que el amor es la señal más verdadera de sus discípulos."
        ),
        QuizQuestion(
            id = "aq_2",
            promptEn = "Which set of Holy Rosary Mysteries includes the Annunciation, the Visitation, and the Nativity of Jesus?",
            promptEs = "¿Qué conjunto de Misterios del Santo Rosario incluye la Anunciación, la Visitación y el Nacimiento de Jesús?",
            optionsEn = listOf("Sorrowful Mysteries", "Joyful Mysteries", "Glorious Mysteries", "Luminous Mysteries"),
            optionsEs = listOf("Misterios Dolorosos", "Misterios Gozosos", "Misterios Gloriosos", "Misterios Luminosos"),
            correctIndex = 1,
            explanationEn = "The Joyful Mysteries (traditionally prayed Mondays and Saturdays) meditate on Mary's 'Yes', her service to Elizabeth, and Jesus's childhood.",
            explanationEs = "Los Misterios Gozosos (lunes y sábados) meditan el 'Sí' de María, su servicio a Isabel y la infancia de Jesús.",
            speakerNoteEn = "Mary's joy always flows into humble service.",
            speakerNoteEs = "La alegría de María siempre se transforma en servicio humilde."
        ),
        QuizQuestion(
            id = "aq_3",
            promptEn = "In Isaiah 6 and Christian tradition, which choir of angels is described as having six radiant wings and singing 'Holy, Holy, Holy'?",
            promptEs = "En Isaías 6 y la tradición cristiana, ¿qué coro de ángeles tiene seis alas luminosas y canta 'Santo, Santo, Santo'?",
            optionsEn = listOf("Guardian Angels", "Archangels", "Seraphim", "Principalities"),
            optionsEs = listOf("Ángeles Custodios", "Arcángeles", "Serafines", "Principados"),
            correctIndex = 2,
            explanationEn = "The Seraphim (meaning 'burning ones' of pure love) stand closest to God's radiant presence, celebrating holiness and universal glory.",
            explanationEs = "Los Serafines ('ardientes' de amor puro) alaban la santidad de Dios y llenan la tierra de su gloria.",
            speakerNoteEn = "Both Seraphim and Cherubim remind us of heavenly wonder and reverence.",
            speakerNoteEs = "Serafines y Querubines nos recuerdan el asombro y la reverencia celestial."
        ),
        QuizQuestion(
            id = "aq_4",
            promptEn = "According to the Catechism (CCC 971), how do Catholics distinguish their love for Holy Mother Mary from their worship of God?",
            promptEs = "Según el Catecismo (CIC 971), ¿cómo distingue la fe católica el cariño a la Virgen María de la adoración a Dios?",
            optionsEn = listOf(
                "Mary is honored with veneration, while adoration belongs to God alone",
                "Mary and God receive identical worship",
                "Mary is only remembered at Christmas",
                "Saints are never mentioned in prayer"
            ),
            optionsEs = listOf(
                "María recibe veneración cariñosa, mientras la adoración pertenece solo a Dios",
                "María y Dios reciben idéntica adoración",
                "María solo se recuerda en Navidad",
                "Nunca se recuerda a los santos en oración"
            ),
            correctIndex = 0,
            explanationEn = "Adoration (latria) is offered strictly to God alone. Mary and the saints are honored as faithful models and intercessors pointing toward Christ.",
            explanationEs = "La adoración (latría) se ofrece únicamente a Dios. María y los santos son honrados como modelos fieles que nos guían hacia Cristo.",
            speakerNoteEn = "Mary's song, the Magnificat, always magnifies the Lord.",
            speakerNoteEs = "El canto de María, el Magníficat, siempre engrandece al Señor."
        ),
        QuizQuestion(
            id = "aq_5",
            promptEn = "Which famous Renaissance artist painted the serene fresco of the Annunciation at the Convent of San Marco in Florence?",
            promptEs = "¿Qué célebre artista del Renacimiento pintó el sereno fresco de La Anunciación en el Convento de San Marcos en Florencia?",
            optionsEn = listOf("Fra Angelico", "Claude Monet", "Vincent van Gogh", "Salvador Dalí"),
            optionsEs = listOf("Fra Angélico", "Claude Monet", "Vincent van Gogh", "Salvador Dalí"),
            correctIndex = 0,
            explanationEn = "Blessed Fra Angelico—a Dominican friar and master painter—was known for praying before painting every luminous sacred fresco.",
            explanationEs = "El beato Fra Angélico—fraile dominico y gran maestro—oraba antes de pintar cada luminoso fresco sagrado.",
            speakerNoteEn = "Classical sacred art was created as a visual Bible for every generation.",
            speakerNoteEs = "El arte sagrado clásico fue creado como una Biblia visual para todas las generaciones."
        ),
        QuizQuestion(
            id = "aq_6",
            promptEn = "What does the Second Vatican Council document 'Nostra Aetate' teach about people of other world religions?",
            promptEs = "¿Qué enseña el documento del Concilio Vaticano II 'Nostra Aetate' sobre las personas de otras religiones?",
            optionsEn = listOf(
                "Respect all that is true and holy in other religions and reject every discrimination",
                "Avoid speaking with neighbors of different faiths",
                "Only pray for people from one's own country",
                "Ignore ecology and social peace"
            ),
            optionsEs = listOf(
                "Respetar cuanto hay de verdadero y santo en otras religiones y rechazar toda discriminación",
                "Evitar dialogar con vecinos de otras creencias",
                "Orar solo por personas del propio país",
                "Ignorar la ecología y la paz social"
            ),
            correctIndex = 0,
            explanationEn = "Nostra Aetate calls all people to dialogue, mutual respect, and united love, rejecting prejudice based on race, religion, or background.",
            explanationEs = "Nostra Aetate invita al diálogo, el respeto mutuo y el amor fraterno, rechazando todo prejuicio por raza o religión.",
            speakerNoteEn = "True Christian love embraces every neighbor with warmth and respect.",
            speakerNoteEs = "El verdadero amor cristiano abraza a cada prójimo con calidez y respeto."
        ),
        QuizQuestion(
            id = "aq_7",
            promptEn = "To whom did Our Lady of Guadalupe speak in Nahuatl on Tepeyac Hill in 1531, giving roses in winter as a sign of peace?",
            promptEs = "¿A quién habló Nuestra Señora de Guadalupe en náhuatl en el Tepeyac en 1531, regalando rosas en invierno?",
            optionsEn = listOf("St. Francis of Assisi", "Saint Juan Diego", "St. Patrick", "St. Thomas Aquinas"),
            optionsEs = listOf("San Francisco de Asís", "San Juan Diego", "San Patricio", "Santo Tomás de Aquino"),
            correctIndex = 1,
            explanationEn = "Saint Juan Diego Cuauhtlatoatzin carried Castilian roses in his tilma, becoming a beloved bridge of dignity and reconciliation.",
            explanationEs = "San Juan Diego Cuauhtlatoatzin llevó rosas de Castilla en su tilma, convirtiéndose en puente de dignidad y reconciliación.",
            speakerNoteEn = "Saint Juan Diego is also our joyful guide in the Kids Garden!",
            speakerNoteEs = "¡San Juan Diego es también nuestro alegre guía en el Jardín Infantil!"
        ),
        QuizQuestion(
            id = "aq_8",
            promptEn = "In Genesis 2:15 and Catholic ecological teaching (Laudato Si'), what is humanity's calling toward the Earth?",
            promptEs = "En Génesis 2:15 y la enseñanza ecológica (Laudato Si'), ¿cuál es nuestra vocación hacia la Tierra?",
            optionsEn = listOf(
                "To till, protect, and care for creation as faithful stewards",
                "To consume resources without concern for future children",
                "To treat animals and forests as unimportant",
                "To forget nature during prayer"
            ),
            optionsEs = listOf(
                "Cultivar, proteger y cuidar la creación como guardianes fieles",
                "Consumir recursos sin pensar en futuras generaciones",
                "Considerar sin importancia a los animales y bosques",
                "Olvidar la naturaleza al orar"
            ),
            correctIndex = 0,
            explanationEn = "The Hebrew verb 'shamar' means to guard and cherish. Caring for our planet and all creatures is a living act of love and gratitude.",
            explanationEs = "El verbo hebreo 'shamar' significa custodiar y proteger. Cuidar el planeta y toda vida es un acto vivo de amor y gratitud.",
            speakerNoteEn = "Thank you for growing in wisdom, kindness, and care for Earth!",
            speakerNoteEs = "¡Gracias por crecer en sabiduría, bondad y cuidado de la Tierra!"
        )
    )

    val adultQuizQuestions: List<QuizQuestion> by lazy {
        (coreAdultQuizQuestions + WebAppExpandedFeaturesLoader.catechismQuizDelta).distinctBy { it.id }
    }

    val externalResources: List<ExternalFaithResource> = listOf(
        // === GUTENBERG.ORG FREE PUBLIC-DOMAIN RELIGIOUS LIBRARIES ===
        ExternalFaithResource(
            id = "ext_gutenberg_home_religion",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — Christianity & World Religion Bookshelf",
            titleEs = "Gutenberg.org — Biblioteca Gratuita de Cristianismo y Religión",
            descriptionEn = "Thousands of completely free public-domain Bibles, saints' autobiographies, theology classics, and historical sermons in EPUB, Kindle, HTML, and TXT on gutenberg.org.",
            descriptionEs = "Miles de Biblias, vidas de santos, obras clásicas de teología y libros espirituales gratuitos de dominio público en EPUB, HTML y TXT en gutenberg.org.",
            url = "https://www.gutenberg.org/ebooks/bookshelf/20",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_sacred_library_banner
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_douay_rheims",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — Douay-Rheims Catholic Bible (73 Books)",
            titleEs = "Gutenberg.org — Biblia Católica Douay-Rheims (73 Libros)",
            descriptionEn = "Complete historic Catholic English translation of the Latin Vulgate with all 73 Old and New Testament books free to read or download on gutenberg.org.",
            descriptionEs = "Traducción católica clásica completa de la Vulgata Latina con los 73 libros disponible gratis para leer o descargar en gutenberg.org.",
            url = "https://www.gutenberg.org/ebooks/1581",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_ancient_bibles_codex
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_kjv_bible",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — King James Version (KJV) Complete Bible",
            titleEs = "Gutenberg.org — Biblia Completa King James (KJV)",
            descriptionEn = "Full historic 1611 literary text of the King James Bible free in plain text, HTML, and EPUB formats on gutenberg.org.",
            descriptionEs = "Texto completo histórico de la Biblia King James en formatos gratuitos EPUB, HTML y TXT en gutenberg.org.",
            url = "https://www.gutenberg.org/ebooks/10",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_ancient_bibles_codex
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_augustine_confessions",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — The Confessions of St. Augustine",
            titleEs = "Gutenberg.org — Las Confesiones de San Agustín",
            descriptionEn = "Saint Augustine's timeless 4th-century spiritual autobiography of mercy, conversion, and restless hearts finding rest in God.",
            descriptionEs = "La célebre autobiografía espiritual de San Agustín sobre la misericordia, la conversión y el descanso del corazón en Dios.",
            url = "https://www.gutenberg.org/ebooks/3296",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_saint_peter_paul
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_imitation_christ",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — The Imitation of Christ (Thomas à Kempis)",
            titleEs = "Gutenberg.org — La Imitación de Cristo (Tomás de Kempis)",
            descriptionEn = "One of the most beloved Christian devotional books in history, guiding readers in humility, inner peace, and walking closely with Jesus.",
            descriptionEs = "Uno de los libros devocionales más leídos de la historia sobre humildad, paz interior y seguimiento diario de Jesús.",
            url = "https://www.gutenberg.org/ebooks/1653",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_little_flowers",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — The Little Flowers of St. Francis of Assisi",
            titleEs = "Gutenberg.org — Las Florecillas de San Francisco de Asís",
            descriptionEn = "Joyful medieval stories of Brother Francis preaching to the birds, making peace with the Wolf of Gubbio, and loving all creation.",
            descriptionEs = "Relatos medievales llenos de ternura sobre San Francisco predicando a las aves, el lobo de Gubbio y el amor a la creación.",
            url = "https://www.gutenberg.org/ebooks/2720",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_saint_francis_assisi
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_summa_aquinas",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — Summa Theologica (St. Thomas Aquinas)",
            titleEs = "Gutenberg.org — Suma Teológica (Santo Tomás de Aquino)",
            descriptionEn = "The landmark medieval masterwork harmonizing faith, reason, virtue ethics, and Sacred Scripture free on gutenberg.org.",
            descriptionEs = "Obra cumbre de Santo Tomás de Aquino que armoniza fe, razón, virtudes y Sagrada Escritura gratis en gutenberg.org.",
            url = "https://www.gutenberg.org/ebooks/17611",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_sacred_library_banner
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_therese_soul",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — Story of a Soul (St. Thérèse of Lisieux)",
            titleEs = "Gutenberg.org — Historia de un Alma (Santa Teresita de Lisieux)",
            descriptionEn = "St. Thérèse's beloved autobiography sharing her 'Little Way' of trust, childlike confidence, and doing small daily acts with great love.",
            descriptionEs = "La entrañable autobiografía de Santa Teresita y su 'Caminito' de confianza sencilla y pequeños actos hechos con gran amor.",
            url = "https://www.gutenberg.org/ebooks/16772",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_saint_therese_roses
        ),
        ExternalFaithResource(
            id = "ext_gutenberg_pilgrim_progress",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Gutenberg.org — The Pilgrim's Progress & Foxe's Martyrs",
            titleEs = "Gutenberg.org — El Progreso del Peregrino (John Bunyan)",
            descriptionEn = "Classic Christian allegory of courage, hope, and faithful friendship on the journey toward the Celestial City, free on gutenberg.org.",
            descriptionEs = "Alegoría clásica cristiana sobre la valentía, la esperanza y la amistad fiel en el viaje hacia la Ciudad Celestial en gutenberg.org.",
            url = "https://www.gutenberg.org/ebooks/131",
            sourceName = "Gutenberg.org",
            thumbnailRes = R.drawable.img_kids_stories_banner_1798035484369
        ),
        // === ARCHIVE.ORG FREE PUBLIC-DOMAIN RELIGIOUS ARCHIVES ===
        ExternalFaithResource(
            id = "ext_archive_religion_hub",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — World Religion & Spirituality Digital Library",
            titleEs = "Archive.org — Biblioteca Digital de Religión y Espiritualidad",
            descriptionEn = "Explore millions of digitized sacred texts, historic Bibles, theological journals, sermons, and interfaith books completely free on archive.org.",
            descriptionEs = "Explora millones de textos sagrados digitalizados, Biblias históricas, libros teológicos y archivos interreligiosos gratis en archive.org.",
            url = "https://archive.org/details/religion",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_sacred_library_banner
        ),
        ExternalFaithResource(
            id = "ext_archive_catholic_encyclopedia",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — The Catholic Encyclopedia (Complete 15 Volumes)",
            titleEs = "Archive.org — La Enciclopedia Católica (15 Volúmenes Completos)",
            descriptionEn = "Full scanned public-domain 1913 reference encyclopedia covering Church history, saints, councils, liturgy, Scripture, and sacred art on archive.org.",
            descriptionEs = "Enciclopedia histórica completa en dominio público sobre historia de la Iglesia, santos, concilios, liturgia y arte sagrado en archive.org.",
            url = "https://archive.org/search?query=The+Catholic+Encyclopedia+1913",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_classical_holy_mass_1798052168275
        ),
        ExternalFaithResource(
            id = "ext_archive_church_fathers",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — Early Church Fathers (38-Volume Public Archive)",
            titleEs = "Archive.org — Padres de la Iglesia Primitiva (38 Volúmenes)",
            descriptionEn = "Ante-Nicene, Nicene, and Post-Nicene Fathers (Ignatius, Irenaeus, Athanasius, Chrysostom, Jerome, Augustine) downloadable as PDF/EPUB on archive.org.",
            descriptionEs = "Escritos completos de los Padres de la Iglesia (Ignacio, Ireneo, Atanasio, Crisóstomo, Jerónimo, Agustín) en PDF/EPUB en archive.org.",
            url = "https://archive.org/search?query=Ante-Nicene+Fathers+Philip+Schaff",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_ancient_bibles_codex
        ),
        ExternalFaithResource(
            id = "ext_archive_butler_saints",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — Butler's Lives of the Saints & Martyrs",
            titleEs = "Archive.org — Vidas de los Santos y Mártires (Alban Butler)",
            descriptionEn = "Classic 12-month biographical treasury of thousands of historical saints, martyrs, and confessors organized by feast day on archive.org.",
            descriptionEs = "Tesoro biográfico clásico de los 12 meses con miles de santos, mártires y confesores ordenados por fiesta en archive.org.",
            url = "https://archive.org/search?query=Butler+Lives+of+the+Saints",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_classical_saints_communion_1798052165971
        ),
        ExternalFaithResource(
            id = "ext_archive_gregorian_audio",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — Gregorian Chant & Sacred Hymns Audio Collection",
            titleEs = "Archive.org — Archivo de Audio: Canto Gregoriano e Himnos Sagrados",
            descriptionEn = "Stream or download public-domain monastery choirs, Bach sacred cantatas, Palestrina polyphony, and traditional hymns on archive.org.",
            descriptionEs = "Escucha o descarga coros monásticos en dominio público, cantatas sagradas de Bach, polifonía de Palestrina e himnos en archive.org.",
            url = "https://archive.org/search?query=Gregorian+Chant+sacred+hymns&and%5B%5D=mediatype%3A%22audio%22",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_museum_stained_glass_cathedral
        ),
        ExternalFaithResource(
            id = "ext_archive_illuminated_codices",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — Illuminated Biblical Manuscripts & Ancient Codices",
            titleEs = "Archive.org — Manuscritos Bíblicos Iluminados y Códices Antiguos",
            descriptionEn = "High-resolution digitized medieval Books of Hours, Psalters, Gutenberg folios, and ancient Hebrew/Greek/Latin manuscripts on archive.org.",
            descriptionEs = "Libros de Horas medievales, Salterios, folios de Gutenberg y manuscritos bíblicos antiguos en alta resolución en archive.org.",
            url = "https://archive.org/search?query=Illuminated+Biblical+Manuscripts+Codex",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_ancient_bibles_codex
        ),
        ExternalFaithResource(
            id = "ext_archive_kids_bible_books",
            type = ExternalResourceType.GUTENBERG_ARCHIVE,
            titleEn = "Archive.org — Classic Illustrated Children's Bible Storybooks",
            titleEs = "Archive.org — Libros Ilustrados Clásicos de Historias Bíblicas Infantiles",
            descriptionEn = "Wholesome public-domain children's illustrated Bible storybooks and classic family faith readers freely accessible on archive.org.",
            descriptionEs = "Libros infantiles clásicos de dominio público con historias bíblicas ilustradas y lecturas familiares en archive.org.",
            url = "https://archive.org/search?query=Children+Bible+Stories+illustrated",
            sourceName = "Archive.org",
            thumbnailRes = R.drawable.img_juan_diego_garden_1798037980907
        ),
        // === OFFICIAL STUDY, VIDEO, MUSEUMS & EARTH CARE ===
        ExternalFaithResource(
            id = "ext_vatican_ccc",
            type = ExternalResourceType.WEBPAGE,
            titleEn = "Catechism of the Catholic Church (Vatican.va)",
            titleEs = "Catecismo de la Iglesia Católica (Vatican.va)",
            descriptionEn = "Official online text of the full Catholic Catechism covering the Creed, Sacraments, Virtues, and Christian Prayer.",
            descriptionEs = "Texto oficial en línea del Catecismo completo sobre el Credo, Sacramentos, Virtudes y Oración.",
            url = "https://www.vatican.va/archive/ENG0015/_INDEX.HTM",
            sourceName = "Holy See • Vatican.va",
            thumbnailRes = R.drawable.img_classical_holy_mass_1798052168275
        ),
        ExternalFaithResource(
            id = "ext_usccb_readings",
            type = ExternalResourceType.WEBPAGE,
            titleEn = "USCCB Daily Scripture Readings & Bible",
            titleEs = "Lecturas Diarias de la Biblia (USCCB)",
            descriptionEn = "Daily lectionary readings, audio reflections, and study introductions in English and Spanish.",
            descriptionEs = "Lecturas diarias de la Escritura, reflexiones y guías de estudio en inglés y español.",
            url = "https://bible.usccb.org/",
            sourceName = "USCCB",
            thumbnailRes = R.drawable.img_hero_sanctuary_1798035482719
        ),
        ExternalFaithResource(
            id = "ext_bible_project",
            type = ExternalResourceType.VIDEO_FILM,
            titleEn = "BibleProject Animated Bible Videos",
            titleEs = "BibleProject — Videos Animados de la Biblia",
            descriptionEn = "Award-winning, free animated explainer videos walking through every book and theme of the Bible for families and adults.",
            descriptionEs = "Videos animados gratuitos que explican de manera visual y clara cada libro y tema de la Biblia.",
            url = "https://bibleproject.com/",
            sourceName = "BibleProject",
            thumbnailRes = R.drawable.img_story_creation_garden_1798067957974
        ),
        ExternalFaithResource(
            id = "ext_the_chosen",
            type = ExternalResourceType.VIDEO_FILM,
            titleEn = "The Chosen — Historical Drama on the Life of Jesus",
            titleEs = "The Chosen — Serie Histórica Sobre la Vida de Jesús",
            descriptionEn = "Widely acclaimed multi-season series portraying Jesus, Mary, and the disciples with warmth and human depth.",
            descriptionEs = "Reconocida serie que retrata a Jesús, María y los discípulos con cercanía y calidez humana.",
            url = "https://www.thechosen.tv/",
            sourceName = "The Chosen",
            thumbnailRes = R.drawable.img_classical_calming_storm_1798037956329
        ),
        ExternalFaithResource(
            id = "ext_vatican_museums",
            type = ExternalResourceType.ART_MUSEUM,
            titleEn = "Vatican Museums — Classical Sacred Masterpieces",
            titleEs = "Museos Vaticanos — Obras Maestras del Arte Sagrado",
            descriptionEn = "Explore works by Raphael, Fra Angelico, Caravaggio, Michelangelo, and Renaissance Biblical art online.",
            descriptionEs = "Explora en línea obras de Rafael, Fra Angélico, Caravaggio, Miguel Ángel y arte bíblico clásico.",
            url = "https://www.museivaticani.va/content/museivaticani/en/collezioni.html",
            sourceName = "Musei Vaticani",
            thumbnailRes = R.drawable.img_museum_marble_pieta_statue
        ),
        ExternalFaithResource(
            id = "ext_national_gallery",
            type = ExternalResourceType.ART_MUSEUM,
            titleEn = "National Gallery — Stories of the Bible in Paintings",
            titleEs = "National Gallery — Historias Bíblicas en Pinturas",
            descriptionEn = "Curated high-resolution museum paintings by Botticelli, Rembrandt, Leonardo, and Rubens illustrating Gospel stories.",
            descriptionEs = "Pinturas clásicas en alta resolución de Botticelli, Rembrandt, Leonardo y Rubens sobre el Evangelio.",
            url = "https://www.nationalgallery.org.uk/paintings/learn-about-art",
            sourceName = "The National Gallery",
            thumbnailRes = R.drawable.img_museum_golden_reliquary_chalice
        ),
        ExternalFaithResource(
            id = "ext_laudato_si",
            type = ExternalResourceType.INTERFAITH_EARTH,
            titleEn = "Laudato Si' — Care for Our Common Home",
            titleEs = "Laudato Si' — Cuidado de Nuestra Casa Común",
            descriptionEn = "Global Catholic & ecumenical movement inspired by St. Francis uniting faith communities to care for Earth and all life.",
            descriptionEs = "Movimiento mundial inspirado en San Francisco que une comunidades para cuidar la Tierra y toda vida.",
            url = "https://laudatosimovement.org/",
            sourceName = "Laudato Si' Movement",
            thumbnailRes = R.drawable.img_earth_garden_1798035484558
        ),
        ExternalFaithResource(
            id = "ext_nostra_aetate",
            type = ExternalResourceType.INTERFAITH_EARTH,
            titleEn = "Nostra Aetate — Respect & Friendship Among All Faiths",
            titleEs = "Nostra Aetate — Respeto y Amistad Entre Todas las Religiones",
            descriptionEn = "Historic Vatican II declaration affirming love, mutual respect, and dignity among people of all spiritual beliefs.",
            descriptionEs = "Histórica declaración del Concilio Vaticano II afirmando el respeto, el diálogo y el amor entre todas las creencias.",
            url = "https://www.vatican.va/archive/hist_councils/ii_vatican_council/documents/vat-ii_decl_19651028_nostra-aetate_en.html",
            sourceName = "Vatican.va",
            thumbnailRes = R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        ExternalFaithResource(
            id = "ext_book_of_mormon_lds",
            type = ExternalResourceType.WEBPAGE,
            titleEn = "The Book of Mormon — Another Testament of Jesus Christ",
            titleEs = "El Libro de Mormón — Otro Testamento de Jesucristo",
            descriptionEn = "Free official online text, audio recordings, and study guides from The Church of Jesus Christ of Latter-day Saints.",
            descriptionEs = "Texto oficial gratuito en línea, grabaciones de audio y guías de estudio de La Iglesia de Jesucristo de los Santos de los Últimos Días.",
            url = "https://www.churchofjesuschrist.org/study/scriptures/bofm",
            sourceName = "ChurchOfJesusChrist.org",
            thumbnailRes = R.drawable.img_sacred_hearth_1798035481162
        )
    )
}
