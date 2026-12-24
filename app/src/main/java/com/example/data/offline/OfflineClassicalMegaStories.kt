package com.example.data.offline

import com.example.R
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.PanDirection

data class PublicDomainArtEntry(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val artistAndYear: String,
    val museumEn: String,
    val museumEs: String,
    val storyNoteEn: String,
    val storyNoteEs: String,
    val previewArtRes: Int,
    val publicAccessUrl: String
)

/**
 * 6 additional richly detailed 5-scene Classical Animated Stories (bringing total to 20)
 * plus a curated Public Domain Sacred Art Museum Gallery linking to free open-access
 * masterworks (Met Open Access, National Gallery, Prado, Louvre, Vatican, Wikimedia Commons).
 */
object OfflineClassicalMegaStories {

    val megaClassicalStories: List<ClassicalAnimatedStory> = listOf(
        ClassicalAnimatedStory(
            id = "story_crossing_red_sea",
            titleEn = "The Parting of the Red Sea & Miriam's Song",
            titleEs = "El Paso del Mar Rojo y el Canto de Miriam",
            subtitleEn = "Courage at the water's edge and a dry path lit by heavenly fire",
            subtitleEs = "Valentía a la orilla del mar y un camino seco iluminado por el cielo",
            artworkRes = R.drawable.img_story_red_sea_parting_1798067980189,
            classicalReferenceEn = "Inspired by Nicolas Poussin's The Crossing of the Red Sea (1634, National Gallery of Victoria) & Gustave Doré's engravings",
            classicalReferenceEs = "Inspirada en El Paso del Mar Rojo de Nicolas Poussin (1634) y los grabados de Gustave Doré",
            museumUrl = "https://commons.wikimedia.org/wiki/Category:Crossing_of_the_Red_Sea_in_art",
            museumLabelEn = "Explore Red Sea Masterworks (Wikimedia Commons)",
            museumLabelEs = "Explorar Obras del Mar Rojo (Wikimedia Commons)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Pillar of Cloud by Day, Fire by Night",
                    headingEs = "Columna de Nube de Día, Fuego de Noche",
                    narrationEn = "As generations of families stepped out of bondage into the vast desert, God did not send them forward alone. A luminous cloud shaded them from scorching noon sun, and when dusk fell, a warm column of golden fire glowed ahead so every grandparent and child could see the path.",
                    narrationEs = "Al salir generaciones de familias hacia la libertad en el desierto, Dios no las dejó caminar solas. Una nube luminosa las cubría del calor de mediodía y al anochecer una columna de fuego dorado alumbraba cada paso.",
                    scriptureRef = "Exodus 13:21–22",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Hemmed In Between Sea and Fear",
                    headingEs = "Entre el Mar Inmenso y el Temor",
                    narrationEn = "Arriving at the dark shimmering shoreline with pursuing chariots behind them, panic swept through the camp. Yet Moses stood serene against the rising salt wind and spoke words remembered for millennia: 'Do not be afraid. Stand firm, and you will see the deliverance the Lord brings you today.'",
                    narrationEs = "Al llegar a la orilla del mar con peligro detrás, el miedo recorrió el campamento. Pero Moisés se mantuvo sereno frente al viento y dijo palabras eternas: 'No teman. Manténganse firmes y verán la salvación que hoy les da el Señor.'",
                    scriptureRef = "Exodus 14:13–14",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "The Staff Raised Over Emerald Waters",
                    headingEs = "La Vara Alzada Sobre Aguas Esmeralda",
                    narrationEn = "Moses lifted his weathered wooden staff and stretched his hand over the sea. All night a mighty east wind swept across the deep until shimmering walls of turquoise water rose like crystal ramparts on right and left, unveiling a broad, firm roadway across the seabed.",
                    narrationEs = "Moisés levantó su vara y extendió su mano sobre el mar. Toda la noche un viento poderoso abrió las aguas en dos muros brillantes de color esmeralda a derecha e izquierda, dejando ver un camino firme y seco en el fondo del mar.",
                    scriptureRef = "Exodus 14:21–22",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Every Family Crosses Safely Together",
                    headingEs = "Cada Familia Cruza Segura en Unidad",
                    narrationEn = "Beneath dawn-lit clouds, mothers carried infants, elders leaned on young shoulders, and flocks walked calmly between towering walls of sunlight-filled water. Liberation was never for a privileged few—every single voice crossed into freedom together.",
                    narrationEs = "Bajo nubes encendidas por el alba, madres cargaban a sus niños, los ancianos se apoyaban en los jóvenes y los rebaños caminaban serenos entre muros de agua iluminada. Nadie quedó atrás: todos cruzaron juntos hacia la libertad.",
                    scriptureRef = "Exodus 14:29–30",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "Miriam's Timbrel & Song of Liberation",
                    headingEs = "La Pandereta y el Canto de Miriam",
                    narrationEn = "Upon the golden eastern shore, the prophetess Miriam lifted her tambourine and led all the women in dance and chorus: 'Sing to the Lord, for He has triumphed gloriously!' Throughout Scripture, this crossing shines as proof that God opens paths where human eyes see only walls.",
                    narrationEs = "En la playa dorada, la profetisa Miriam levantó su pandereta y guió a todos en canto y danza: '¡Canten al Señor, porque ha triunfado con gloria!' En toda la Escritura este paso recuerda que Dios abre caminos donde solo vemos muros.",
                    scriptureRef = "Exodus 15:20–21",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_multiplication_loaves",
            titleEn = "The Multiplication of the Loaves & Fishes",
            titleEs = "La Multiplicación de los Panes y los Peces",
            subtitleEn = "Compassion by Lake Galilee where one child's lunch became a feast for thousands",
            subtitleEs = "Compasión junto al lago de Galilea donde el pan de un niño sació a miles",
            artworkRes = R.drawable.img_story_loaves_fishes_1798067979215,
            classicalReferenceEn = "Inspired by Bartolomé Esteban Murillo's Miracle of the Loaves and Fishes (1670) & Tintoretto's Scuola Grande di San Rocco",
            classicalReferenceEs = "Inspirada en El Milagro de los Panes y los Peces de Murillo (1670) y Tintoretto",
            museumUrl = "https://commons.wikimedia.org/wiki/Category:Feeding_the_multitude_in_art",
            museumLabelEn = "Explore Loaves & Fishes Art (Wikimedia Commons)",
            museumLabelEs = "Explorar Arte de Panes y Peces (Wikimedia Commons)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Gathering on Springtime Grass",
                    headingEs = "Multitud en la Hierba Primaveral",
                    narrationEn = "All day long Jesus had healed the weary and taught parables beside the sparkling blue waters of Galilee. As golden late-afternoon light slanted across the green hillside, five thousand men—plus countless women and laughing children—remained hungry and far from any town.",
                    narrationEs = "Durante todo el día Jesús había sanado a los cansados y enseñado parábolas junto a las aguas azules de Galilea. Al inclinarse la tarde dorada sobre la colina verde, miles de familias tenían hambre lejos de las aldeas.",
                    scriptureRef = "John 6:1–5",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "A Child's Humble Woven Basket",
                    headingEs = "La Humilde Canasta de un Niño",
                    narrationEn = "Andrew brought forward a bright-eyed boy carrying five simple barley loaves—the bread of humble farmers—and two small pickled lake fish. 'What are these among so many?' the disciples wondered aloud, measuring scarcity while Jesus saw boundless love.",
                    narrationEs = "Andrés presentó a un niño alegre que llevaba cinco panes sencillos de cebada y dos pequeños peces del lago. '¿Qué es esto para tanta gente?', preguntaron los discípulos mirando lo poco, mientras Jesús veía un amor inmenso.",
                    scriptureRef = "John 6:8–9",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Taking, Giving Thanks & Breaking Bread",
                    headingEs = "Tomar, Dar Gracias y Partir el Pan",
                    narrationEn = "Jesus invited the crowd to recline comfortably in neighborly circles on the soft wildflower meadow. Lifting the five loaves toward heaven, He offered Eucharist—deep thanksgiving to the Father—and broke the bread to share with every hand.",
                    narrationEs = "Jesús pidió a todos recostarse en círculos fraternos sobre la hierba con flores. Elevando los cinco panes al cielo, dio gracias al Padre y partió el pan para repartirlo a cada mano.",
                    scriptureRef = "John 6:10–11",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Abundance Shared From Hand to Hand",
                    headingEs = "Abundancia Compartida de Mano en Mano",
                    narrationEn = "Classic painters depict baskets overflowing as strangers turned into friends passing warm bread down the hillside. Everyone ate as much as they wanted—no one was turned away, overlooked, or left hungry.",
                    narrationEs = "Los pintores clásicos retratan canastas rebosantes mientras desconocidos se volvían hermanos pasándose el pan tibio por la ladera. Todos comieron hasta quedar saciados, sin que nadie quedara fuera.",
                    scriptureRef = "John 6:11",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "Twelve Baskets Gathered With Care",
                    headingEs = "Doce Canastas Recogidas con Cuidado",
                    narrationEn = "Jesus told His friends: 'Gather the leftover fragments so that nothing may be lost.' Twelve brimming baskets remained—teaching both God's limitless generosity and our sacred call to steward Creation without waste.",
                    narrationEs = "Jesús dijo a sus amigos: 'Recojan los pedazos sobrantes para que nada se desperdicie.' Llenaron doce canastas, enseñándonos tanto la generosidad infinita de Dios como el respeto por los frutos de la Tierra.",
                    scriptureRef = "John 6:12–13",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_transfiguration_tabor",
            titleEn = "The Transfiguration on Mount Tabor",
            titleEs = "La Transfiguración en el Monte Tabor",
            subtitleEn = "Heavenly radiance shining through sorrow to strengthen trembling hearts",
            subtitleEs = "Resplandor celestial para fortalecer los corazones antes de la prueba",
            artworkRes = R.drawable.img_story_pentecost_dove_1798068006120,
            classicalReferenceEn = "Inspired by Raphael's The Transfiguration (1520, Vatican Pinacoteca) & Giovanni Bellini's sunlit mountain",
            classicalReferenceEs = "Inspirada en La Transfiguración de Rafael (1520, Museos Vaticanos) y Giovanni Bellini",
            museumUrl = "https://www.museivaticani.va/content/museivaticani/en/collezioni/musei/la-pinacoteca/sala-viii---secolo-xvi/raffaello-sanzio--trasfigurazione.html",
            museumLabelEn = "View Raphael's Transfiguration (Vatican Museums)",
            museumLabelEs = "Ver La Transfiguración de Rafael (Museos Vaticanos)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Climbing the Quiet Mountain at Dusk",
                    headingEs = "Subiendo la Montaña Silenciosa al Caer la Tarde",
                    narrationEn = "Taking Peter, James, and John apart from the busy valley roads, Jesus climbed a high Galilean mountain to pray. Above the quiet olive groves, golden twilight gave way to deep stillness.",
                    narrationEs = "Llevando aparte a Pedro, Santiago y Juan lejos del bullicio del valle, Jesús subió a una montaña alta para orar. Sobre los olivares silenciosos, el atardecer cedió paso a una calma profunda.",
                    scriptureRef = "Matthew 17:1",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "A Face Shining Like the Sun",
                    headingEs = "Un Rostro Brillante Como el Sol",
                    narrationEn = "As Jesus prayed, His countenance became luminous as the noonday sun and His garments turned dazzling white as mountain snow. Beside Him stood Moses and Elijah—the Law and the Prophets—speaking warmly of His coming journey of self-giving love.",
                    narrationEs = "Mientras Jesús oraba, su rostro resplandeció como el sol y sus vestiduras se volvieron blancas como la luz. Junto a Él aparecieron Moisés y Elías—la Ley y los Profetas—conversando sobre su entrega amorosa.",
                    scriptureRef = "Matthew 17:2–3",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "'Lord, It Is Good That We Are Here!'",
                    headingEs = "'¡Señor, Qué Bueno Es Estar Aquí!'",
                    narrationEn = "Overwhelmed with wonder, Peter cried out wishing to build three shelters so the luminous peace would never fade. A bright cloud of divine presence enveloped the hilltop, and a gentle voice proclaimed: 'This is my beloved Son; listen to Him!'",
                    narrationEs = "Lleno de asombro, Pedro quiso levantar tres tiendas para quedarse siempre en aquella paz. Una nube luminosa cubrió la cumbre y una voz serena dijo: 'Este es mi Hijo amado; escúchenlo.'",
                    scriptureRef = "Matthew 17:4–5",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Jesus's Gentle Touch: 'Rise, Have No Fear'",
                    headingEs = "El Toque Tierno de Jesús: 'Levántense, No Teman'",
                    narrationEn = "When the disciples fell to the ground in awe, Jesus walked over, placed His warm hand upon their shoulders, and said softly: 'Rise, and do not be afraid.' Looking up, they saw only Jesus standing peacefully beside them.",
                    narrationEs = "Al caer los discípulos asombrados, Jesús se acercó, puso su mano cálida sobre sus hombros y dijo con dulzura: 'Levántense y no tengan miedo.' Al alzar la mirada, solo vieron a Jesús a su lado.",
                    scriptureRef = "Matthew 17:7–8",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Carrying Mountaintop Light Into the Valley",
                    headingEs = "Llevando la Luz de la Cumbre al Valle",
                    narrationEn = "Raphael painted the mountain glory directly above a suffering child waiting in the valley below—reminding us that moments of deep prayer fill us with light so we can walk back down to heal, comfort, and serve the world.",
                    narrationEs = "Rafael pintó la gloria de la cumbre justo sobre un niño necesitado en el valle, recordándonos que los momentos de luz en la oración nos fortalecen para bajar a consolar, sanar y servir a los demás.",
                    scriptureRef = "Matthew 17:9",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_walk_to_emmaus",
            titleEn = "The Walk to Emmaus & Breaking of Bread",
            titleEs = "El Camino a Emaús y la Fracción del Pan",
            subtitleEn = "Hearts burning with hope along a dusty twilight road",
            subtitleEs = "Corazones ardiendo de esperanza por un sendero al atardecer",
            artworkRes = R.drawable.img_sacred_hearth_1798035481162,
            classicalReferenceEn = "Inspired by Caravaggio's Supper at Emmaus (1601, National Gallery London) & Rembrandt's Pilgrims at Emmaus",
            classicalReferenceEs = "Inspirada en La Cena de Emaús de Caravaggio (1601, National Gallery) y Rembrandt",
            museumUrl = "https://www.nationalgallery.org.uk/paintings/michelangelo-merisi-da-caravaggio-the-supper-at-emmaus",
            museumLabelEn = "View Caravaggio's Supper at Emmaus (National Gallery)",
            museumLabelEs = "Ver La Cena de Emaús de Caravaggio (National Gallery)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Two Sad Friends Walking Away at Dusk",
                    headingEs = "Dos Amigos Tristes Caminando al Atardecer",
                    narrationEn = "On Easter afternoon, two discouraged disciples trudged seven dusty miles from Jerusalem toward the village of Emmaus, speaking softly of their heartbreak and shattered hopes. They felt certain the story had ended in sorrow.",
                    narrationEs = "En la tarde de Pascua, dos discípulos desanimados caminaban desde Jerusalén hacia la aldea de Emaús conversando sobre su tristeza, creyendo que toda esperanza se había apagado.",
                    scriptureRef = "Luke 24:13–17",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "A Gentle Stranger Walks Beside Them",
                    headingEs = "Un Forastero Amable Camina a Su Lado",
                    narrationEn = "Quietly the risen Jesus caught up and walked step for step beside them, though grief kept them from recognizing His face. Instead of scolding their doubt, He listened patiently while they poured out every hurt, then gently opened the Psalms and Prophets to show how love conquers even death.",
                    narrationEs = "En silencio Jesús resucitado se unió a su paso, aunque la tristeza les impedía reconocerlo. En vez de reprender sus dudas, los escuchó con paciencia y les explicó los Salmos y los Profetas mostrando cómo el amor vence a la muerte.",
                    scriptureRef = "Luke 24:25–27",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "'Stay With Us, for Evening Draws Near'",
                    headingEs = "'Quédate con Nosotros, Porque Cae la Tarde'",
                    narrationEn = "When amber lanterns began glowing in Emmaus, the two friends urged the stranger not to travel further into the dark night: 'Stay with us, for it is nearly evening and the day is almost over.' Hospitality opened the door to grace.",
                    narrationEs = "Al encenderse las lámparas en Emaús, los amigos insistieron al caminante: 'Quédate con nosotros, porque atardece y el día ya declina.' La hospitalidad abrió la puerta a la gracia.",
                    scriptureRef = "Luke 24:28–29",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Recognized in the Breaking of Bread",
                    headingEs = "Reconocido al Partir el Pan",
                    narrationEn = "Seated at the warm wooden table, Jesus took a loaf of bread, blessed it, broke it, and handed it to them. In that luminous instant—captured forever in Caravaggio's glowing chiaroscuro—their eyes opened wide in awe and joy!",
                    narrationEs = "Sentado a la mesa tibia, Jesús tomó el pan, lo bendijo, lo partió y se lo entregó. En ese instante luminoso—inmortalizado por Caravaggio—sus ojos se abrieron llenos de asombro y alegría.",
                    scriptureRef = "Luke 24:30–31",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "'Were Not Our Hearts Burning Within Us?'",
                    headingEs = "'¿No Ardía Nuestro Corazón Mientras Hablaba?'",
                    narrationEn = "Laughing through happy tears, they realized why warmth had filled their chests along the road! Forgetting how tired they were, they hurried straight back through the starlit evening to tell their friends that Hope walks beside us still.",
                    narrationEs = "Emocionados comprendieron por qué su corazón ardía por el camino. Olvidando el cansancio, regresaron enseguida bajo las estrellas para anunciar que la Esperanza camina siempre a nuestro lado.",
                    scriptureRef = "Luke 24:32–35",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_pentecost_upper_room",
            titleEn = "Pentecost: Tongues of Fire & Unity of Peoples",
            titleEs = "Pentecostés: Lenguas de Fuego y Unidad de los Pueblos",
            subtitleEn = "The Holy Spirit filling Mary and the disciples with courage for every language on Earth",
            subtitleEs = "El Espíritu Santo llenando a María y los discípulos de valor para todos los idiomas",
            artworkRes = R.drawable.img_story_pentecost_dove_1798068006120,
            classicalReferenceEn = "Inspired by El Greco's Pentecost (1600, Museo del Prado) & Titian's Descent of the Holy Spirit",
            classicalReferenceEs = "Inspirada en Pentecostés de El Greco (1600, Museo del Prado) y Tiziano",
            museumUrl = "https://www.museodelprado.es/en/the-collection/art-work/pentecost/a23b19c5-425f-4b02-a38d-15f17c17087e",
            museumLabelEn = "View El Greco's Pentecost (Museo del Prado)",
            museumLabelEs = "Ver Pentecostés de El Greco (Museo del Prado)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Gathered in Prayer With Holy Mother Mary",
                    headingEs = "Reunidos en Oración con Madre María",
                    narrationEn = "Fifty days after Easter, the apostles, women disciples, and Holy Mother Mary gathered together in one heart inside the Upper Room in Jerusalem. Waiting in quiet trust, they remembered Jesus's promise never to leave them orphans.",
                    narrationEs = "Cincuenta días después de la Pascua, los apóstoles, las discípulas y la Virgen María oraban unidos en el Cenáculo de Jerusalén, confiando en la promesa de Jesús de enviar al Consolador.",
                    scriptureRef = "Acts 1:14, 2:1",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "A Rushing Wind & Gentle Tongues of Flame",
                    headingEs = "Viento Impetuoso y Lenguas de Fuego Suave",
                    narrationEn = "Suddenly a sound like a mighty rushing wind filled the entire house, and luminous tongues as of warm golden fire rested gently above every single person—illuminating faces without burning, turning fear into fearless joy!",
                    narrationEs = "De pronto un sonido como de viento fuerte llenó toda la casa, y lenguas luminosas como de fuego dorado se posaron suavemente sobre cada persona, transformando el miedo en valentía y alegría.",
                    scriptureRef = "Acts 2:2–4",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Every Nation Hears Love in Its Own Tongue",
                    headingEs = "Cada Nación Escucha el Amor en Su Propio Idioma",
                    narrationEn = "Stepping onto the sunlit streets packed with pilgrims from Africa, Asia, Europe, and Arabia, the disciples spoke of God's wonders—and astoundingly, every visitor heard the good news in their own mother language!",
                    narrationEs = "Al salir a las calles llenas de peregrinos de África, Asia, Europa y Arabia, los discípulos anunciaron las maravillas de Dios, ¡y cada visitante los escuchó hablar en su propia lengua materna!",
                    scriptureRef = "Acts 2:5–11",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Courage to Welcome & Heal",
                    headingEs = "Valentía para Acoger y Sanar",
                    narrationEn = "Peter—who weeks earlier had been afraid in a courtyard—stood joyfully proclaiming hope, mercy, and fresh beginnings for every family and every future generation.",
                    narrationEs = "Pedro—quien semanas antes había sentido temor—se levantó proclamando esperanza, misericordia y vida nueva para todas las familias y generaciones futuras.",
                    scriptureRef = "Acts 2:14–39",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "Fruits of the Spirit Alive Today",
                    headingEs = "Los Frutos del Espíritu Vivos Hoy",
                    narrationEn = "The same Spirit of Pentecost still breathes love, joy, peace, patience, kindness, goodness, faithfulness, gentleness, and self-control into every heart that prays: 'Come, Holy Spirit, renew the face of the earth!'",
                    narrationEs = "El mismo Espíritu de Pentecostés sigue regalando amor, alegría, paz, paciencia, bondad, fidelidad y mansedumbre a cada corazón que ora: '¡Ven, Espíritu Santo, renueva la faz de la tierra!'",
                    scriptureRef = "Galatians 5:22–23",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_francis_canticle",
            titleEn = "Saint Francis & the Canticle of Brother Sun",
            titleEs = "San Francisco y el Cántico del Hermano Sol",
            subtitleEn = "Composing humanity's radiant love song to Sun, Moon, Water, Animals & Peace",
            subtitleEs = "El radiante canto de amor al Sol, la Luna, el Agua, los Animales y la Paz",
            artworkRes = R.drawable.img_story_creation_garden_1798067957974,
            classicalReferenceEn = "Inspired by Giotto di Bondone's Legend of Saint Francis Frescoes (1297, Basilica of Assisi)",
            classicalReferenceEs = "Inspirada en los Frescos de San Francisco por Giotto di Bondone (1297, Basílica de Asís)",
            museumUrl = "https://commons.wikimedia.org/wiki/Category:Frescoes_of_the_Legend_of_Saint_Francis_in_Assisi",
            museumLabelEn = "Explore Giotto's Assisi Frescoes (Wikimedia Commons)",
            museumLabelEs = "Explorar Frescos de Giotto en Asís (Wikimedia)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Sunlit Olive Garden in Umbria",
                    headingEs = "Un Jardín de Olivos Soleado en Umbría",
                    narrationEn = "In the green hills of Assisi, Francis stepped away from wealth and pride to walk barefoot among wild poppies, sparrows, and the forgotten poor. Everywhere he looked, Creation sang back to him like one beloved family.",
                    narrationEs = "En las colinas verdes de Asís, Francisco dejó la vanidad para caminar con sencillez entre flores silvestres, gorriones y los más pobres. Dondequiera que miraba, toda la Creación cantaba como una sola familia.",
                    scriptureRef = "Psalm 148:1–10",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Preaching Gently to the Birds",
                    headingEs = "Hablando con Ternura a los Pajaritos",
                    narrationEn = "Giotto painted hundreds of swallows, doves, and larks gathering peacefully on olive branches and around Francis's sandals as he greeted them: 'My little sister birds, thank your Creator who clothed you with bright feathers and gave you the wide sky to fly!'",
                    narrationEs = "Giotto pintó cientos de palomas y golondrinas posándose junto a Francisco mientras les decía: '¡Hermanitas aves, den gracias al Creador que las vistió de plumas hermosas y les dio el cielo libre para volar!'",
                    scriptureRef = "Matthew 6:26",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Praising Brother Sun & Sister Moon",
                    headingEs = "Alabando al Hermano Sol y la Hermana Luna",
                    narrationEn = "Even when Francis's eyes grew dim near the end of his life, he sat beside Saint Clare's blooming garden at San Damiano and sang the Canticle of the Creatures—praising God for Brother Sun, Sister Moon and Stars, Brother Wind, Sister Water, and Mother Earth!",
                    narrationEs = "Incluso cuando su vista se debilitó, Francisco se sentó en el jardín florido de San Damián y compuso el Cántico de las Criaturas, alabando a Dios por el Hermano Sol, la Hermana Luna, el Viento, el Agua y la Madre Tierra.",
                    scriptureRef = "Psalm 19:1–4",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Adding a Verse of Forgiveness to Heal a City",
                    headingEs = "Añadiendo una Estrofa de Perdón para Sanar una Ciudad",
                    narrationEn = "When the mayor and bishop of Assisi quarreled bitterly, Francis added a brand-new verse—'Praised be You, my Lord, through those who give pardon for Your love'—and sent brothers singing it in the town square until the two rivals wept and embraced in peace!",
                    narrationEs = "Cuando dos líderes de Asís peleaban con dureza, Francisco añadió una estrofa nueva—'Alabado seas, Señor, por quienes perdonan por tu amor'—y la cantaron en la plaza hasta que ambos se abrazaron en paz.",
                    scriptureRef = "Matthew 5:9",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "A Living Song for Every Generation",
                    headingEs = "Un Canto Vivo para Todas las Generaciones",
                    narrationEn = "Eight centuries later, Francis's sunlit hymn still calls families across every continent to protect rivers, forests, animals, and every human neighbor with humble joy and peace.",
                    narrationEs = "Ocho siglos después, el himno soleado de Francisco sigue llamando a familias de todos los continentes a cuidar los ríos, bosques, animales y a cada prójimo con alegría y paz.",
                    scriptureRef = "Psalm 104:24",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        )
    )

    /**
     * Curated Public-Domain Museum Sacred Artwork Gallery (100% free public access links
     * to Met Open Access, National Gallery, Prado, Louvre, Vatican, Wikimedia Commons, Internet Archive).
     */
    val publicDomainMasterworks: List<PublicDomainArtEntry> = listOf(
        PublicDomainArtEntry(
            id = "art_fra_angelico_annunciation",
            titleEn = "The Annunciation",
            titleEs = "La Anunciación",
            artistAndYear = "Fra Angelico (c. 1426)",
            museumEn = "Museo del Prado • Public Domain",
            museumEs = "Museo del Prado • Dominio Público",
            storyNoteEn = "Luminous gold-leaf and ultramarine fresco portraying Gabriel's gentle greeting to Mary.",
            storyNoteEs = "Luminoso fresco en pan de oro y azul lapislázuli con el saludo de Gabriel a María.",
            previewArtRes = R.drawable.img_classical_annunciation_1798037954451,
            publicAccessUrl = "https://www.museodelprado.es/en/the-collection/art-work/the-annunciation/f8e45a6f-7645-4e53-9fd6-cbdab108792c"
        ),
        PublicDomainArtEntry(
            id = "art_rembrandt_storm",
            titleEn = "Christ in the Storm on the Sea of Galilee",
            titleEs = "La Tormenta en el Mar de Galilea",
            artistAndYear = "Rembrandt van Rijn (1633)",
            museumEn = "Wikimedia Commons • Public Domain",
            museumEs = "Wikimedia Commons • Dominio Público",
            storyNoteEn = "Dramatic seascape where sunlit hope breaks through crashing waves around Jesus's calm presence.",
            storyNoteEs = "Dramática escena marina donde la luz atraviesa las olas junto a la presencia serena de Jesús.",
            previewArtRes = R.drawable.img_classical_calming_storm_1798037956329,
            publicAccessUrl = "https://commons.wikimedia.org/wiki/File:Rembrandt_Christ_in_the_Storm_on_the_Lake_of_Galilee.jpg"
        ),
        PublicDomainArtEntry(
            id = "art_botticelli_nativity",
            titleEn = "The Mystic Nativity",
            titleEs = "La Natividad Mística",
            artistAndYear = "Sandro Botticelli (1500)",
            museumEn = "National Gallery London • Public Domain",
            museumEs = "National Gallery Londres • Dominio Público",
            storyNoteEn = "Twelve golden angels dance in a luminous dome of heaven above Bethlehem's peaceful manger.",
            storyNoteEs = "Doce ángeles dorados danzan en una cúpula celestial sobre el humilde pesebre de Belén.",
            previewArtRes = R.drawable.img_story_nativity_bethlehem_1798067957102,
            publicAccessUrl = "https://www.nationalgallery.org.uk/paintings/sandro-botticelli-mystic-nativity"
        ),
        PublicDomainArtEntry(
            id = "art_raphael_transfiguration",
            titleEn = "The Transfiguration",
            titleEs = "La Transfiguración",
            artistAndYear = "Raphael (1516–1520)",
            museumEn = "Vatican Museums • Public Domain",
            museumEs = "Museos Vaticanos • Dominio Público",
            storyNoteEn = "Raphael's final masterpiece uniting Mount Tabor's golden radiance with compassionate healing below.",
            storyNoteEs = "Obra cumbre de Rafael que une el resplandor del Tabor con la compasión en el valle.",
            previewArtRes = R.drawable.img_story_pentecost_dove_1798068006120,
            publicAccessUrl = "https://www.museivaticani.va/content/museivaticani/en/collezioni/musei/la-pinacoteca/sala-viii---secolo-xvi/raffaello-sanzio--trasfigurazione.html"
        ),
        PublicDomainArtEntry(
            id = "art_caravaggio_emmaus",
            titleEn = "Supper at Emmaus",
            titleEs = "La Cena de Emaús",
            artistAndYear = "Caravaggio (1601)",
            museumEn = "National Gallery London • Public Domain",
            museumEs = "National Gallery Londres • Dominio Público",
            storyNoteEn = "Warm candlelight illuminates the astonished faces of two friends recognizing Jesus breaking bread.",
            storyNoteEs = "Luz cálida ilumina los rostros asombrados de los discípulos al reconocer a Jesús partiendo el pan.",
            previewArtRes = R.drawable.img_sacred_hearth_1798035481162,
            publicAccessUrl = "https://www.nationalgallery.org.uk/paintings/michelangelo-merisi-da-caravaggio-the-supper-at-emmaus"
        ),
        PublicDomainArtEntry(
            id = "art_giotto_birds",
            titleEn = "Saint Francis Preaching to the Birds",
            titleEs = "San Francisco Predicando a las Aves",
            artistAndYear = "Giotto di Bondone (c. 1297)",
            museumEn = "Basilica of Assisi / Wikimedia • Public Domain",
            museumEs = "Basílica de Asís / Wikimedia • Dominio Público",
            storyNoteEn = "Beloved early Renaissance fresco celebrating Francis's tender friendship with birds and Creation.",
            storyNoteEs = "Querido fresco del Renacimiento que celebra la amistad tierna de Francisco con las aves.",
            previewArtRes = R.drawable.img_story_creation_garden_1798067957974,
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Frescoes_of_the_Legend_of_Saint_Francis_in_Assisi"
        ),
        PublicDomainArtEntry(
            id = "art_met_open_access",
            titleEn = "Met Museum Sacred & Medieval Art Archive",
            titleEs = "Archivo de Arte Sacro del Museo Metropolitano",
            artistAndYear = "Open Access CC0 (400,000+ works)",
            museumEn = "Metropolitan Museum of Art • Free Download",
            museumEs = "Museo Metropolitano • Descarga Libre",
            storyNoteEn = "Browse thousands of free high-resolution illuminated manuscripts, stained glass, and icons.",
            storyNoteEs = "Explora miles de manuscritos iluminados, vitrales e íconos en alta resolución gratuitos.",
            previewArtRes = R.drawable.img_classical_saints_communion_1798052165971,
            publicAccessUrl = "https://www.metmuseum.org/art/collection/search?showOnly=openAccess&q=biblical+saints"
        ),
        PublicDomainArtEntry(
            id = "art_dore_bible_archive",
            titleEn = "Gustave Doré Illustrated Bible & Public Domain Gallery",
            titleEs = "Biblia Ilustrada de Gustave Doré (Dominio Público)",
            artistAndYear = "Gustave Doré (1866 • 241 Plates)",
            museumEn = "Internet Archive & Wikimedia • Free Ebook/Images",
            museumEs = "Internet Archive y Wikimedia • Imágenes Libres",
            storyNoteEn = "Explore over 240 classical dramatic Bible illustrations spanning Creation, Exodus, Psalms & Gospels.",
            storyNoteEs = "Explora más de 240 grabados bíblicos clásicos desde la Creación y Éxodo hasta los Evangelios.",
            previewArtRes = R.drawable.img_story_red_sea_parting_1798067980189,
            publicAccessUrl = "https://archive.org/details/dorebiblegallery00dore"
        )
    )
}
