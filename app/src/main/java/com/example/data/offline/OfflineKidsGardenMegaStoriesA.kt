package com.example.data.offline

import com.example.data.model.AppLanguage
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

/**
 * Mega Story Expansion Part A for Saint Juan Diego's Kids Garden:
 * 8 long, richly detailed 5-scene bilingual interactive stories (EN & ES),
 * each with two interactive virtue choices and animated character cues.
 */
object OfflineKidsGardenMegaStoriesA {

    private data class BiChoice(
        val labelEn: String, val labelEs: String,
        val responseEn: String, val responseEs: String,
        val virtueEn: String, val virtueEs: String
    )

    private data class BiScene(
        val headEn: String, val headEs: String,
        val narEn: String, val narEs: String,
        val noteEn: String, val noteEs: String,
        val choices: List<BiChoice> = emptyList()
    )

    private data class BiStory(
        val id: String,
        val titleEn: String, val titleEs: String,
        val subEn: String, val subEs: String,
        val ageEn: String, val ageEs: String,
        val virtueEn: String, val virtueEs: String,
        val refEn: String, val refEs: String,
        val scenes: List<BiScene>
    )

    private val stories: List<BiStory> = listOf(
        // 1. Creation
        BiStory(
            id = "kids_creation_garden",
            titleEn = "The Seven Days of Creation & Singing Stars",
            titleEs = "Los Siete Días de la Creación y las Estrellas",
            subEn = "Watch light, oceans, wildflowers, whales, and joyful animals come alive!",
            subEs = "¡Mira nacer la luz, los océanos, las flores, las ballenas y los animalitos!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Wonder & Earth Care", virtueEs = "Asombro y Cuidado de la Tierra",
            refEn = "Genesis 1–2", refEs = "Génesis 1–2",
            scenes = listOf(
                BiScene(
                    "Golden Light Awakes the Dark", "La Luz Dorada Despierta la Noche",
                    "Saint Juan Diego spreads his arms toward the morning sky: 'Close your eyes and imagine before there were any mountains, butterflies, or stars. Then God whispered with a warm, joyful voice: Let there be light! Instantly golden sunbeams danced across the sky like a giant warm hug!'",
                    "San Juan Diego abre los brazos hacia el cielo: 'Imagina antes de que existieran montañas, mariposas o estrellas. Entonces Dios dijo con voz cálida y alegre: ¡Hágase la luz! Al instante rayos dorados bailaron por el cielo como un gran abrazo luminoso.'",
                    "Aria the Seraph sings softly: 'Every sunrise is God still painting light just for you!'",
                    "Aria la Serafín canta suavemente: '¡Cada amanecer es Dios pintando luz para ti!'"
                ),
                BiScene(
                    "Oceans, Rainbows & Blooming Meadows", "Océanos, Arcoíris y Praderas en Flor",
                    "Next, sparkling turquoise seas gathered into dancing waves while soft green hills rose up to touch the clouds. Apple trees, tall sunflowers, sweet strawberries, and velvety red roses burst open across the valleys as gentle rain watered every seed.",
                    "Después, mares azul turquesa se reunieron en olas alegres mientras colinas verdes subían hacia las nubes. Manzanos, girasoles, fresas dulces y rosas rojas florecieron por los valles mientras la lluvia regaba cada semilla.",
                    "Maya twirls through the butterflies: 'Look! Every single flower has its own color and fragrance!'",
                    "Maya gira entre las mariposas: '¡Mira! ¡Cada flor tiene su propio color y aroma!'",
                    listOf(
                        BiChoice("Plant a new flower seed & water a thirsty tree", "Sembrar una semilla y regar un árbol sediento", "Mateo cheers as a bright marigold sprouts right before your eyes! Caring for plants honors the Creator.", "¡Mateo aplaude mientras brota una flor dorada! Cuidar las plantas honra al Creador.", "Earth Caretaker", "Guardián de la Tierra"),
                        BiChoice("Thank God aloud for sunshine and fresh rain", "Dar gracias a Dios por el sol y la lluvia", "A shimmering rainbow arches over the garden as the birds chime in!", "¡Un arcoíris brillante cruza el jardín mientras cantan los pájaros!", "Grateful Explorer", "Explorador Agradecido")
                    )
                ),
                BiScene(
                    "Twinkling Stars, Sun & Silver Moon", "Estrellas Brillantes, Sol y Luna Plateada",
                    "On the fourth day, God hung the warm golden sun to brighten daytime adventures and sprinkled billions of sparkling silver stars around the gentle moon so night would never feel scary. Even the farthest galaxies twinkled in harmony.",
                    "En el cuarto día, Dios colgó el cálido sol dorado para iluminar nuestras aventuras de día y sembró miles de millones de estrellas plateadas junto a la luna para que la noche nunca diera miedo.",
                    "Lumi the Cherub points upward: 'Psalm 147 says God calls every single star by its own special name!'",
                    "Lumi el Querubín señala el cielo: '¡El Salmo 147 dice que Dios llama a cada estrella por su nombre!'"
                ),
                BiScene(
                    "Leaping Whales, Songbirds & Gentle Lions", "Ballenas Saltarinas, Pajaritos y Leones Mansos",
                    "Splash! Giant blue whales leaped out of the sea with glittering spouts while hummingbirds, eagles, and white doves filled the breeze with music. Across the meadows bounded playful deer, woolly lambs, fuzzy squirrels, and a smiling golden lion resting peacefully in the grass.",
                    "¡Splash! Grandes ballenas azules saltaron del mar mientras colibríes, águilas y palomas blancas llenaban la brisa de música. Por las praderas corrían venaditos, corderos lanudos, ardillas y un león dorado muy manso.",
                    "Amara giggles: 'Every creature—big or tiny—has a special home in God's garden!'",
                    "Amara ríe feliz: '¡Cada criatura, grande o pequeña, tiene un hogar especial en el jardín de Dios!'",
                    listOf(
                        BiChoice("Share crumbs and fresh water with the songbirds", "Compartir agua fresca y semillitas con los pájaros", "Three colorful hummingbirds hover happily above your shoulder!", "¡Tres colibríes de colores revolotean felices junto a tu hombro!", "Friend of Animals", "Amigo de los Animales"),
                        BiChoice("Greet the gentle lamb with a kind whisper", "Saludar al corderito con una voz suave", "The fluffy lamb hops happily beside Saint Juan Diego!", "¡El corderito da saltitos alegres junto a San Juan Diego!", "Gentle Heart", "Corazón Tierno")
                    )
                ),
                BiScene(
                    "Human Family & the Peaceful Seventh Day", "La Familia Humana y el Séptimo Día de Paz",
                    "Finally, God made people—with hands to build, eyes to notice beauty, and hearts made to love every neighbor of every nation and language. Then God rested on the seventh day, smiling at the whole world and calling it very good.",
                    "Por último, Dios creó a las personas—con manos para ayudar, ojos para ver la belleza y corazones hechos para amar a cada vecino de toda nación. Luego Dios descansó el séptimo día mirando todo con alegría y diciendo que era muy bueno.",
                    "Saint Juan Diego smiles: 'You are God's masterpiece, little friend—and resting with family is a gift too!'",
                    "San Juan Diego sonríe: '¡Tú eres la obra maestra de Dios, pequeño amigo, y descansar en familia también es un regalo!'"
                )
            )
        ),

        // 2. Jonah & the Whale
        BiStory(
            id = "kids_jonah_whale",
            titleEn = "Jonah, the Singing Whale & Second Chances",
            titleEs = "Jonás, la Ballena Cantora y las Segundas Oportunidades",
            subEn = "A splashing ocean adventure about listening bravely and forgiving others!",
            subEs = "¡Una gran aventura en el mar sobre escuchar con valentía y perdonar!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Courage & Mercy", virtueEs = "Valentía y Misericordia",
            refEn = "Book of Jonah 1–4", refEs = "Libro de Jonás 1–4",
            scenes = listOf(
                BiScene(
                    "A Big Message for a Faraway City", "Un Gran Mensaje para una Ciudad Lejana",
                    "One sunny morning, God asked a prophet named Jonah to walk to the huge city of Nineveh and invite everyone there to stop fighting and live kindly. But Jonah felt nervous and stubborn—he thought the people of Nineveh would never listen—so he ran to the harbor and jumped onto a wooden ship sailing the opposite way!",
                    "Una mañana soleada, Dios pidió al profeta Jonás que viajara a la gran ciudad de Nínive para invitar a todos a vivir con bondad. Pero Jonás tuvo miedo y fue terco: pensó que no escucharían, ¡así que corrió al puerto y subió a un barco que iba en dirección contraria!",
                    "Mateo asks curiously: 'Have you ever wanted to hide when a job felt too big?'",
                    "Mateo pregunta curioso: '¿Alguna vez quisiste esconderte cuando una tarea parecía muy difícil?'"
                ),
                BiScene(
                    "Rolling Waves & a Roaring Wind", "Olas Gigantes y Viento Fuerte",
                    "Whoosh! Dark clouds rolled across the ocean and tall emerald waves tossed the wooden ship up and down! The sailors tried rowing with all their strength while Jonah realized he had been running away from God's loving mission. He told the sailors the truth so everyone on board would stay safe.",
                    "¡Fiuuu! Nubes oscuras cubrieron el mar y enormes olas verdes sacudieron el barco de madera. Los marineros remaron con todas sus fuerzas mientras Jonás comprendió que estaba huyendo de su misión y dijo la verdad para proteger a todos.",
                    "Guardian Angel Paz whispers: 'Telling the truth takes real courage, even when we made a mistake!'",
                    "Ángel de la Guarda Paz susurra: '¡Decir la verdad requiere mucha valentía, incluso cuando cometimos un error!'",
                    listOf(
                        BiChoice("Speak honestly and ask God for help in the storm", "Hablar con honestidad y pedir ayuda a Dios", "Immediately the howling wind softens and a bright beam of light breaks through the clouds!", "¡Al instante el viento se calma y un rayo dorado atraviesa las nubes!", "Honest Courage", "Valentía Honesta"),
                        BiChoice("Pray for the worried sailors on the ship", "Orar por los marineros asustados en el barco", "Peace fills the deck as everyone breathes deeply and trusts God's care.", "La paz llena el barco mientras todos confían en el cuidado de Dios.", "Caring Friend", "Amigo Solidario")
                    )
                ),
                BiScene(
                    "Rescued by a Giant Gentle Whale", "Rescatado por una Gran Ballena Mansa",
                    "Splash! Just as Jonah sank beneath the turquoise waves, God sent a magnificent giant blue whale to scoop him up safely like a cozy underwater submarine! Inside, Jonah wasn't hurt at all—he listened to the whale's deep humming song and prayed a heartfelt thank-you psalm from the bottom of the sea.",
                    "¡Splash! Cuando Jonás cayó a las olas turquesa, Dios envió una enorme y mansa ballena azul para rescatarlo como un submarino seguro. Adentro no sufrió ningún daño: escuchó el canto profundo del mar y rezó un salmo agradecido.",
                    "Maya marvels: 'Even at the bottom of the ocean, God hears every single whisper of prayer!'",
                    "Maya se asombra: '¡Incluso en el fondo del océano, Dios escucha cada oración!'"
                ),
                BiScene(
                    "Splash Onto the Golden Shore!", "¡Salto Hacia la Playa Dorada!",
                    "After three quiet days of thinking and praying, the giant whale swam toward the sunlit beach, gave a joyful leap with a sparkling water spout, and gently set Jonah right onto the warm sand! Now Jonah walked straight to Nineveh and shared God's message of peace and fresh starts.",
                    "Tras tres días de oración, la gran ballena nadó hacia la playa iluminada por el sol, dio un salto alegre con un chorro brillante y dejó a Jonás suavemente en la arena tibia. ¡Esta vez Jonás caminó directo a Nínive con el mensaje de paz!",
                    "Archangel Raphael smiles: 'God is the God of second chances—we can always turn around and try again!'",
                    "Arcángel Rafael sonríe: '¡Dios es el Dios de las segundas oportunidades: siempre podemos volver a intentarlo!'",
                    listOf(
                        BiChoice("Celebrate with the people of Nineveh when they choose kindness", "Celebrar con Nínive cuando eligen ser amables", "Even the king and all the children cheer as peace fills every street!", "¡Hasta el rey y los niños celebran cuando la paz llena cada calle!", "Merciful Heart", "Corazón Misericordioso"),
                        BiChoice("Forgive someone who was grumpy earlier", "Perdonar a alguien que estuvo gruñón hoy", "Saint Juan Diego hands you a bright golden rose of forgiveness!", "¡San Juan Diego te regala una rosa dorada de perdón!", "Peace Maker", "Constructor de Paz")
                    )
                ),
                BiScene(
                    "Mercy Bigger Than the Ocean", "Una Misericordia Más Grande Que el Mar",
                    "From the tiniest child to the gentle animals grazing in the fields, God loved every single person in Nineveh and rejoiced when they chose kindness. Jonah learned that God's mercy is wider than any sea—and there is always room in our hearts to cheer when others grow kinder.",
                    "Desde el niño más pequeño hasta los animalitos en el campo, Dios amaba a todos en Nínive y se alegró cuando eligieron el bien. Jonás aprendió que la misericordia de Dios es más ancha que cualquier océano.",
                    "Saint Juan Diego waves: 'Remember, little friend: no mistake is too big for God's loving second chance!'",
                    "San Juan Diego saluda: '¡Recuerda, pequeño amigo: ningún error es demasiado grande para el amor de Dios!'"
                )
            )
        ),

        // 3. Moses & Red Sea
        BiStory(
            id = "kids_moses_red_sea",
            titleEn = "Moses & the Shining Path Through the Red Sea",
            titleEs = "Moisés y el Camino Brillante en el Mar Rojo",
            subEn = "Watch towering turquoise waves part wide open as families walk safely to freedom!",
            subEs = "¡Mira abrirse las olas turquesa mientras las familias caminan seguras hacia la libertad!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Trust & Freedom", virtueEs = "Confianza y Libertad",
            refEn = "Exodus 14–15", refEs = "Éxodo 14–15",
            scenes = listOf(
                BiScene(
                    "Guided by a Glowing Cloud", "Guiados por una Nube Luminosa",
                    "Long ago, Moses led families, grandparents, little children, and their flocks out of hardship toward a land of freedom. By day a soft golden cloud shaded them from the desert heat, and by night a warm glowing pillar of light lit every step like a giant lantern.",
                    "Hace mucho tiempo, Moisés guió a familias, abuelitos, niños pequeños y sus rebaños hacia una tierra de libertad. De día una nube suave los cubría del sol, y de noche una columna luminosa iluminaba cada paso como una gran linterna.",
                    "Saint Juan Diego points ahead: 'Look how God walked right in front of the families so nobody got lost!'",
                    "San Juan Diego señala al frente: '¡Mira cómo Dios caminaba delante de las familias para que nadie se perdiera!'"
                ),
                BiScene(
                    "Standing Before the Wide Sea", "Frente al Gran Mar",
                    "At sunset the families reached the edge of the shimmering Red Sea—and there seemed to be no bridge and no boats! Some children felt butterflies in their tummies and wondered what would happen next. Moses stood tall, smiled warmly, and said: 'Do not be afraid! Stand still and watch how God makes a way!'",
                    "Al atardecer llegaron a la orilla del brillante Mar Rojo, ¡y no había puentes ni barcas! Algunos niños sintieron nervios, pero Moisés se puso firme, sonrió con calma y dijo: '¡No tengan miedo! Miren cómo Dios abre un camino.'",
                    "Guardian Angel Paz holds your hand: 'When a problem looks like an ocean, God still knows the path across!'",
                    "Ángel de la Guarda Paz te anima: '¡Cuando un problema parece un mar, Dios siempre conoce el camino!'",
                    listOf(
                        BiChoice("Take a deep breath and encourage a scared friend", "Respirar profundo y animar a un amigo asustado", "Your brave smile helps the younger kids hold hands and trust!", "¡Tu sonrisa valiente ayuda a los más pequeños a darse la mano!", "Brave Encourager", "Ánimo Valiente"),
                        BiChoice("Pray together with Moses and Miriam", "Orar junto a Moisés y María (Miriam)", "A warm breeze begins blowing across the glowing sea!", "¡Una brisa cálida comienza a soplar sobre el mar brillante!", "Trusting Heart", "Corazón Confiado")
                    )
                ),
                BiScene(
                    "Moses Lifts His Staff — The Sea Parts!", "¡Moisés Levanta su Vara y el Mar Se Abre!",
                    "Moses stretched his wooden staff over the water—and whoosh! A mighty warm wind swept across the sea until two towering, sparkling emerald walls of water rose straight up on the left and right! Colorful fish swam past like a living crystal aquarium while a wide, dry golden sandy road appeared right down the middle!",
                    "Moisés extendió su vara sobre el agua y ¡fiuuu! Un viento cálido apartó el mar hasta levantar dos muros brillantes de agua esmeralda a izquierda y derecha. Peces de colores pasaban como un acuario vivo mientras aparecía un camino seco y dorado en medio.",
                    "Mateo gasps in awe: 'Whoa! Imagine looking up at sparkling walls of water glowing in the sunrise!'",
                    "Mateo exclama asombrado: '¡Guau! ¡Imagina mirar arriba esos muros de agua brillando con el amanecer!'"
                ),
                BiScene(
                    "Walking Safely Together Hand in Hand", "Caminando Seguros de la Mano",
                    "Step by step, grandparents, parents, giggling kids, and woolly sheep walked safely across the dry sandy path. Nobody left anyone behind—strong arms carried tired little ones, and everyone cheered as they reached the sunny far shore!",
                    "Paso a paso, abuelitos, papás, niños alegres y ovejitas cruzaron seguros por la arena seca. Nadie dejó atrás a nadie: los más grandes cargaron a los pequeños cansados y todos celebraron al llegar a la otra orilla.",
                    "Amara claps: 'Helping each other cross hard moments makes every journey brighter!'",
                    "Amara aplaude: '¡Ayudarnos unos a otros en los momentos difíciles hace el camino más hermoso!'",
                    listOf(
                        BiChoice("Help carry a friend's basket across the sandy path", "Ayudar a llevar la canasta de un amigo", "Together you reach the sunlit shore with joyful laughter!", "¡Juntos llegan a la orilla soleada con risas alegres!", "Helpful Neighbor", "Vecino Servicial"),
                        BiChoice("Join Miriam's joyful tambourine dance of thanks", "Unirte al baile alegre con pandereta de Miriam", "Aria the Seraph adds a shimmering melody from the clouds!", "¡Aria la Serafín añade una melodía luminosa desde el cielo!", "Joyful Praise", "Alabanza Alegre")
                    )
                ),
                BiScene(
                    "Miriam's Song of Joy on the Shore", "El Canto Alegre de Miriam en la Orilla",
                    "On the safe golden beach, Moses's sister Miriam picked up her tambourine and led all the women, men, and children in a joyful song of gratitude. Whenever life looks impossible, remember the sparkling path God opened right through the sea!",
                    "En la playa dorada, Miriam la hermana de Moisés tomó su pandereta y guió a todos en un canto alegre de gratitud. Cuando algo parezca imposible, recuerda el camino brillante que Dios abrió en medio del mar.",
                    "Saint Juan Diego smiles: 'God turns big worries into songs of joy!'",
                    "San Juan Diego sonríe: '¡Dios transforma las grandes preocupaciones en cantos de alegría!'"
                )
            )
        ),

        // 4. Five Loaves & Two Fish
        BiStory(
            id = "kids_loaves_fishes",
            titleEn = "The Little Boy's Five Loaves & Two Fish",
            titleEs = "Los Cinco Panes y Dos Peces del Niño Generoso",
            subEn = "Discover how one small lunch shared with Jesus fed thousands of smiling families!",
            subEs = "¡Descubre cómo un pequeño almuerzo compartido con Jesús alimentó a miles de familias!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Generosity & Sharing", virtueEs = "Generosidad y Compartir",
            refEn = "John 6:1–13", refEs = "Juan 6:1–13",
            scenes = listOf(
                BiScene(
                    "A Big Picnic on the Green Hillside", "Un Gran Día de Campo en la Colina Verde",
                    "Overlooking the shimmering blue Sea of Galilee, thousands of mothers, fathers, grandparents, and children sat on wildflowers listening to Jesus tell wonderful stories about God's love. As the golden afternoon stretched on, tummies began to rumble—grumble, rumble!—and the nearest village was miles away.",
                    "Junto al brillante mar de Galilea, miles de mamás, papás, abuelitos y niños escuchaban a Jesús entre flores silvestres. Al caer la tarde dorada, las pancitas empezaron a sonar—¡gruñido, gruñido!—y el pueblo más cercano quedaba muy lejos.",
                    "Maya peeks over the hill: 'Everyone is hungry, and there are so many families!'",
                    "Maya mira la colina: '¡Todos tienen hambre y hay muchísimas familias!'"
                ),
                BiScene(
                    "A Small Woven Basket of Love", "Una Pequeña Canasta Tejida con Amor",
                    "Jesus's friends looked around worriedly—how could anyone possibly feed five thousand people? Suddenly a cheerful young boy stepped forward holding his mother's woven lunch basket: five warm barley loaves and two little silver fish. It looked tiny compared to the crowd, yet he offered his very best with a bright smile!",
                    "Los amigos de Jesús se preocuparon: ¿cómo alimentar a cinco mil personas? De pronto un niño alegre dio un paso adelante con su canastita: cinco panes de cebada y dos pececitos plateados. Parecía muy poquito, ¡pero lo ofreció todo con una gran sonrisa!",
                    "Saint Juan Diego beams: 'Even the smallest gift becomes mighty when we share it with love!'",
                    "San Juan Diego sonríe: '¡Hasta el regalo más pequeño se vuelve gigante cuando lo compartimos con amor!'",
                    listOf(
                        BiChoice("Offer your whole lunch basket happily to Jesus", "Ofrecer tu canasta entera con alegría a Jesús", "Jesus kneels down, smiles warmly at you, and thanks you right in front of everyone!", "¡Jesús se inclina, te sonríe con ternura y te da las gracias frente a todos!", "Generous Giver", "Corazón Generoso"),
                        BiChoice("Invite nearby kids to sit together in picnic circles", "Invitar a los niños cercanos a sentarse en círculo", "Soon families are sharing smiles and making new friends across the meadow!", "¡Pronto las familias comparten sonrisas y hacen nuevos amigos en la pradera!", "Welcoming Host", "Anfitrión Amable")
                    )
                ),
                BiScene(
                    "Jesus Blesses the Bread", "Jesús Bendice el Pan",
                    "Jesus held the five golden loaves up toward the sunlit sky, looked up with deep gratitude, and spoke a warm blessing: 'Thank You, Father, for this gift of bread and friendship!' As Jesus broke the bread and placed pieces into the baskets, something sparkling and miraculous happened...",
                    "Jesús levantó los cinco panes dorados hacia el cielo iluminado, dio gracias a Dios con alegría y dijo una bendición. Al partir el pan y ponerlo en las canastas, ocurrió un milagro brillante...",
                    "Aria the Seraph whispers: 'Watch the baskets—there is more warm bread every time someone shares!'" ,
                    "Aria la Serafín susurra: '¡Mira las canastas: aparece más pan calientito cada vez que alguien comparte!'"
                ),
                BiScene(
                    "Plenty for Every Single Person!", "¡Suficiente para Cada Persona!",
                    "Basket after basket passed down the green hillside—fresh warm bread and tasty fish for every toddler, grandparent, traveler, and neighbor! Everyone ate until they were completely full and happy, laughing beneath the golden Galilee sky.",
                    "Canasta tras canasta recorrió la colina verde: pan tibio y pescado delicioso para cada bebé, abuelito, viajero y vecino. Todos comieron hasta quedar felices y satisfechos bajo el cielo dorado de Galilea.",
                    "Mateo cheers: 'Wait—they didn't just have enough, they had TWELVE whole baskets left over so nothing was wasted!'",
                    "Mateo celebra: '¡No solo alcanzó, sino que sobraron DOCE canastas llenas para no desperdiciar nada!'",
                    listOf(
                        BiChoice("Help gather the twelve leftover baskets carefully", "Ayudar a recoger las doce canastas sobrantes", "Not a crumb goes to waste, and extra food goes home to neighbors in need!", "¡No se desperdicia nada y llevan pan extra a los vecinos!", "Zero-Waste Helper", "Ayudante Responsable"),
                        BiChoice("Share a warm thank-you hug with the helpers", "Dar un abrazo agradecido a los ayudantes", "Joy ripples across the whole lakeside crowd!", "¡La alegría recorre a toda la multitud junto al lago!", "Grateful Joy", "Alegría Agradecida")
                    )
                ),
                BiScene(
                    "Small Kindness Multiplies!", "¡La Pequeña Bondad Se Multiplica!",
                    "That evening the little boy skipped home knowing a secret for life: you never have to be grown-up or rich to make a miracle happen. Whenever you share a toy, a snack, a pencil, or a kind word, Jesus smiles and multiplies your love!",
                    "Esa tarde el niño regresó saltando a casa con un secreto para toda la vida: no necesitas ser grande ni rico para hacer un milagro. Cuando compartes un juguete, un bocadillo o una palabra amable, ¡Jesús multiplica tu amor!",
                    "Saint Juan Diego nods warmly: 'What small kindness can we share in our own home today?'",
                    "San Juan Diego sonríe: '¿Qué pequeña bondad podemos compartir hoy en nuestra casa?'"
                )
            )
        ),

        // 5. Zacchaeus
        BiStory(
            id = "kids_zacchaeus_tree",
            titleEn = "Zacchaeus Up in the Sycamore Tree",
            titleEs = "Zaqueo en lo Alto del Árbol Sicómoro",
            subEn = "How climbing a leafy tree—and one warm hello from Jesus—changed a lonely heart forever!",
            subEs = "¡Cómo trepar a un árbol y un saludo cariñoso de Jesús transformaron un corazón solitario!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Making Things Right", virtueEs = "Reparar y Compartir",
            refEn = "Luke 19:1–10", refEs = "Lucas 19:1–10",
            scenes = listOf(
                BiScene(
                    "Too Short to See Over the Crowd", "Muy Bajito para Ver Sobre la Multitud",
                    "In the sunny palm-tree city of Jericho, word spread fast: 'Jesus is walking down our street!' A short man named Zacchaeus wanted so badly to catch a glimpse of Jesus, because he had been unfair with money and felt lonely inside—and nobody in the tall crowd wanted to let him squeeze to the front.",
                    "En la soleada ciudad de Jericó corrió la noticia: '¡Jesús pasa por nuestra calle!' Un hombre bajito llamado Zaqueo quería verlo porque había sido injusto con el dinero y se sentía solo, pero nadie en la multitud le daba paso.",
                    "Amara says kindly: 'Even when someone made unfair choices, they still need kindness to help them change.'",
                    "Amara dice con dulzura: 'Aunque alguien haya cometido errores, necesita cariño para cambiar.'"
                ),
                BiScene(
                    "Climbing High Into the Leafy Branches", "Trepando Alto Entre las Ramas Verdes",
                    "Zacchaeus spotted a huge, sturdy green sycamore fig tree leaning right over the cobblestone road. Up, up, up he climbed—hands gripping the bark, sandals tapping the branches—until he perched safely among the bright green leaves and sweet figs with a bird's-eye view!",
                    "Zaqueo vio un enorme árbol de sicómoro inclinado sobre el camino. Subió y subió—agarrando las ramas fuertes—hasta acomodarse entre hojas verdes y frutos dulces con la mejor vista de toda la calle.",
                    "Lumi the Cherub giggles: 'Look at him peeking through the leaves like a curious squirrel!'",
                    "Lumi el Querubín ríe: '¡Míralo asomándose entre las hojas como una ardilla curiosa!'",
                    listOf(
                        BiChoice("Wave cheerfully from the sycamore tree to welcome Jesus", "Saludar con alegría desde el árbol a Jesús", "Jesus stops right underneath the tree and looks straight up with the warmest smile!", "¡Jesús se detiene justo debajo del árbol y mira hacia arriba con la sonrisa más cálida!", "Eager Seeker", "Buscador Alegre"),
                        BiChoice("Make room for shorter kids in the front of the crowd", "Dar lugar adelante a los niños más pequeños", "Everyone gets to see clearly and cheer together!", "¡Todos pueden ver bien y alegrarse juntos!", "Fair Friend", "Amigo Justo")
                    )
                ),
                BiScene(
                    "'Zacchaeus, Come Down—I'm Visiting Your House!'", "'¡Zaqueo, Baja Pronto, Hoy Visito Tu Casa!'",
                    "Out of hundreds of people, Jesus stopped directly under the shady tree, looked right into Zacchaeus's surprised eyes, and called him by name: 'Zacchaeus, hurry down! Today I want to have dinner at your house!' Zacchaeus's heart leaped so fast he scrambled down the trunk grinning from ear to ear!",
                    "Entre cientos de personas, Jesús se detuvo bajo el árbol, miró a Zaqueo a los ojos y lo llamó por su nombre: '¡Zaqueo, baja pronto! Hoy quiero cenar en tu casa.' ¡El corazón de Zaqueo saltó de alegría y bajó sonriendo de oreja a oreja!",
                    "Saint Juan Diego smiles: 'Jesus knows your name too, and loves visiting your heart every single day!'",
                    "San Juan Diego sonríe: '¡Jesús también conoce tu nombre y ama visitar tu corazón cada día!'"
                ),
                BiScene(
                    "Turning Unfairness Into Joyful Generosity", "Transformando Errores en Generosidad",
                    "Over warm bread and olives at Zacchaeus's table, feeling truly loved changed everything! Zacchaeus stood up eagerly and announced: 'Lord, I am giving half of everything I own to neighbors in need—and if I ever took too much from anyone, I will pay them back FOUR times as much!'",
                    "Compartiendo pan y aceitunas en casa de Zaqueo, sentirse amado lo cambió todo. Zaqueo se levantó entusiasmado y dijo: '¡Señor, daré la mitad de lo que tengo a los necesitados, y a quien haya tratado mal le devolveré cuatro veces más!'",
                    "Mateo cheers: 'Saying sorry AND making things right is superpower kindness!'",
                    "Mateo aplaude: '¡Pedir perdón y reparar lo que hicimos mal es un superpoder de bondad!'",
                    listOf(
                        BiChoice("Help Zacchaeus deliver generous gifts to neighbors", "Ayudar a Zaqueo a llevar regalos a los vecinos", "Smiles and forgiveness bloom all down Jericho's sunlit street!", "¡Sonrisas y perdón florecen por toda la calle soleada de Jericó!", "Joyful Restorer", "Corazón Reparador"),
                        BiChoice("Welcome Zacchaeus back into the neighborhood picnic", "Dar la bienvenida de nuevo a Zaqueo al vecindario", "Nobody feels left out anymore—friendship wins!", "¡Nadie se siente excluido: ganó la amistad!", "True Forgiver", "Amigo que Perdona")
                    )
                ),
                BiScene(
                    "Every Heart Can Grow New Leaves", "Cada Corazón Puede Brotar Hojas Nuevas",
                    "Jesus rejoiced and blessed Zacchaeus's home with peace. Whenever we feel small, left out, or sorry for a mistake, Jesus looks up with open arms and invites us to start fresh with love!",
                    "Jesús se alegró y bendijo el hogar de Zaqueo con paz. Cuando nos sintamos pequeños o arrepentidos de un error, ¡Jesús siempre nos mira con los brazos abiertos para comenzar de nuevo!",
                    "Saint Juan Diego waves: 'Kindness grows tallest when we share it with everyone!'",
                    "San Juan Diego saluda: '¡La bondad crece más alto cuando la compartimos con todos!'"
                )
            )
        ),

        // 6. Joseph's Coat of Many Colors
        BiStory(
            id = "kids_joseph_coat",
            titleEn = "Young Joseph & the Coat of Many Colors",
            titleEs = "El Joven José y la Túnica de Mil Colores",
            subEn = "A colorful tale of dreams, patience, wisdom, and a big family hug!",
            subEs = "¡Una historia llena de colores sobre sueños, paciencia, sabiduría y un gran abrazo familiar!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Forgiveness & Wisdom", virtueEs = "Perdón y Sabiduría",
            refEn = "Genesis 37–45", refEs = "Génesis 37–45",
            scenes = listOf(
                BiScene(
                    "A Rainbow Coat Woven With Love", "Una Túnica de Arcoíris Tejida con Amor",
                    "Young Joseph had eleven brothers and a dad who stitched him a dazzling coat woven with crimson, turquoise, saffron gold, emerald, and violet stripes! Joseph loved looking at the stars and telling his bright dreams, though sometimes his older brothers felt jealous.",
                    "El joven José tenía once hermanos y un papá que le tejió una túnica preciosa con franjas rojas, turquesa, doradas, verdes y violetas. A José le encantaba mirar las estrellas y contar sus sueños, aunque a veces sus hermanos sentían celos.",
                    "Amara reminds us gently: 'Celebrating each other's gifts keeps jealousy far away!'",
                    "Amara nos recuerda: '¡Celebrar los talentos de los demás aleja los celos!'"
                ),
                BiScene(
                    "Staying Kind in a Faraway Land", "Mantener la Bondad en una Tierra Lejana",
                    "After a very hard journey took Joseph far away to Egypt, he didn't become grumpy or mean. Instead, he worked honestly every single day, helped people who were sad, and trusted that God was still walking right beside him even far from home.",
                    "Después de un viaje muy difícil que llevó a José lejos hasta Egipto, él no se volvió rencoroso. Al contrario, trabajó con honestidad cada día, consoló a quienes estaban tristes y confió en que Dios caminaba a su lado.",
                    "Archangel Gabriel encourages: 'God can turn hard seasons into strength and wisdom!'",
                    "Arcángel Gabriel anima: '¡Dios puede transformar los tiempos difíciles en sabiduría y fortaleza!'",
                    listOf(
                        BiChoice("Stay honest and help a lonely friend in Egypt", "Ser honesto y ayudar a un amigo solitario", "Everyone notices Joseph's trustworthy heart and bright smile!", "¡Todos notan el corazón fiel y la sonrisa de José!", "Faithful Worker", "Corazón Fiel"),
                        BiChoice("Pray with gratitude even when missing home", "Orar con confianza aunque extrañe su casa", "Warm golden peace fills Joseph's room like starlight.", "Una paz dorada llena la habitación de José como luz de estrellas.", "Patient Hope", "Esperanza Paciente")
                    )
                ),
                BiScene(
                    "Saving Grain for Seven Hungry Years", "Guardando Trigo para Siete Años Difíciles",
                    "With God's wisdom, Joseph understood Pharaoh's dream: seven sunny years of bumper harvests would be followed by seven dry years when crops wouldn't grow. Joseph organized giant granaries filled with golden wheat so families across Egypt and neighboring lands would have plenty of bread!",
                    "Con la sabiduría de Dios, José entendió el sueño del faraón: vendrían siete años de cosechas abundantes y luego siete años secos. José organizó grandes graneros llenos de trigo dorado para que ninguna familia pasara hambre.",
                    "Mateo cheers: 'Planning ahead to help others is real-life wisdom!'",
                    "Mateo aplaude: '¡Planear con tiempo para ayudar a otros es verdadera sabiduría!'"
                ),
                BiScene(
                    "A Surprising Reunion & Big Hug!", "¡Un Reencuentro Sorprendente y un Gran Abrazo!",
                    "Years later, Joseph's own brothers traveled to Egypt needing grain for their families! They didn't recognize Joseph at first in his royal robes. Instead of getting even, Joseph wept happy tears, opened his arms wide, and said: 'I am your brother Joseph! Come close—God brought me here to save our whole family!'",
                    "Años después, los hermanos de José llegaron a Egipto buscando alimento. Al principio no lo reconocieron. En lugar de vengarse, José lloró de emoción, abrió sus brazos y dijo: '¡Soy su hermano José! Acérquense: ¡Dios me trajo aquí para salvar a toda nuestra familia!'",
                    "Saint Juan Diego wipes a happy tear: 'Forgiveness heals families better than anything in the world!'",
                    "San Juan Diego sonríe emocionado: '¡El perdón sana a las familias mejor que nada en el mundo!'",
                    listOf(
                        BiChoice("Give your brothers a huge forgiving hug and extra grain", "Dar a tus hermanos un gran abrazo y comida extra", "The whole family dances and laughs together in joyful peace!", "¡Toda la familia ríe y celebra reunida en paz!", "Big Forgiver", "Gran Perdonador"),
                        BiChoice("Send wagons to bring Dad safely to the feast", "Enviar carretas para traer a papá a la fiesta", "Grandpa Jacob smiles wider than the sunrise!", "¡El abuelo Jacob sonríe más brillante que el amanecer!", "Family Uniter", "Unión Familiar")
                    )
                ),
                BiScene(
                    "Love Turns Every Color Into a Rainbow", "El Amor Une Todos los Colores",
                    "Joseph showed that even when life has bumps and tears, choosing kindness, honesty, and forgiveness paints a rainbow brighter than any royal coat!",
                    "José demostró que, aunque haya momentos tristes, elegir la bondad, la honestidad y el perdón pinta un arcoíris más brillante que cualquier túnica.",
                    "Maya smiles: 'Every sibling and friend is a gift to treasure!'",
                    "Maya sonríe: '¡Cada hermano y amigo es un tesoro para cuidar!'"
                )
            )
        ),

        // 7. Queen Esther
        BiStory(
            id = "kids_queen_esther",
            titleEn = "Brave Queen Esther & the Golden Scepter",
            titleEs = "La Valiente Reina Ester y el Cetro Dorado",
            subEn = "How a gentle young queen used courage and wisdom to protect her entire people!",
            subEs = "¡Cómo una joven reina usó valentía y sabiduría para proteger a todo su pueblo!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Bravery & Standing Up", virtueEs = "Valentía y Justicia",
            refEn = "Book of Esther 4–8", refEs = "Libro de Ester 4–8",
            scenes = listOf(
                BiScene(
                    "A Kind Orphan Becomes Queen", "Una Joven Bondadosa Llega a Ser Reina",
                    "Esther was raised by her loving cousin Mordecai, who taught her to be humble, honest, and respectful to everyone—from palace guards to gardeners. When she was chosen as Queen of Persia, her gentle wisdom made the whole palace brighter.",
                    "Ester fue criada por su cariñoso primo Mardoqueo, quien le enseñó a ser humilde y respetuosa con todos. Al ser elegida Reina de Persia, su sabiduría y bondad iluminaron todo el palacio.",
                    "Amara smiles: 'True royalty is having a kind and brave heart!'",
                    "Amara sonríe: '¡La verdadera realeza es tener un corazón bueno y valiente!'"
                ),
                BiScene(
                    "'For Such a Time as This'", "'Para un Momento Como Este'",
                    "One day Mordecai sent urgent news: a mean advisor had tricked the king into passing an unfair law that put Esther's entire people in danger! Esther felt her knees shaking—entering the throne room uninvited was scary—yet Mordecai reminded her: 'Perhaps you were placed here for such a time as this!'",
                    "Un día Mardoqueo le avisó que un consejero malvado había engañado al rey con una ley injusta que ponía en peligro a su pueblo. Ester sintió nervios, pero Mardoqueo le recordó: '¡Quizás llegaste aquí precisamente para un momento como este!'",
                    "Guardian Angel Paz whispers: 'Being brave doesn't mean having zero butterflies—it means doing what's right anyway!'",
                    "Ángel de la Guarda Paz susurra: '¡Ser valiente no es no sentir nervios, sino hacer el bien a pesar de ellos!'",
                    listOf(
                        BiChoice("Ask friends and family to pray together for three days", "Pedir a familia y amigos orar juntos tres días", "Peace and steady courage fill Esther's heart like warm sunlight!", "¡La paz y la valentía llenan el corazón de Ester como luz del sol!", "Prayerful Courage", "Valentía en Oración"),
                        BiChoice("Stand up kindly for people being treated unfairly", "Defender con respeto a quienes sufren injusticia", "Archangel Gabriel cheers: 'Speaking truth with grace protects everyone!'", "¡Arcángel Gabriel celebra: 'Hablar la verdad con gracia protege a todos!'", "Justice Champion", "Defensor Justo")
                    )
                ),
                BiScene(
                    "Stepping Into the Golden Hall", "Entrando al Salón Dorado",
                    "Taking a calm breath, Queen Esther put on her royal blue robe and walked gracefully into the grand marble courtyard. All the music stopped. Would the king welcome her? The king looked up, saw Esther's serene courage, smiled warmly, and held out his shining golden scepter toward her!",
                    "Respirando con calma, la Reina Ester se puso su manto azul y caminó con serenidad al gran salón de mármol. El rey la miró, vio su valentía serena, sonrió y extendió hacia ella su cetro dorado brillante.",
                    "Maya gasps happily: 'He held out the golden scepter! God gave her favor!'",
                    "Maya exclama feliz: '¡Extendió el cetro dorado! ¡Dios estuvo con ella!'"
                ),
                BiScene(
                    "Speaking Truth With Wisdom", "Hablando la Verdad con Sabiduría",
                    "Esther invited the king to a peaceful banquet and explained calmly and honestly how the unfair law would hurt innocent families. The king listened carefully, stopped the cruel plan right away, and wrote a new law protecting every family in the kingdom!",
                    "Ester invitó al rey a un banquete tranquilo y le explicó con claridad cómo aquella ley heriría a familias inocentes. El rey escuchó con atención, detuvo el plan injusto y escribió una nueva ley para proteger a todos.",
                    "Saint Juan Diego nods: 'Calm, truthful words are stronger than any bully!'",
                    "San Juan Diego afirma: '¡Las palabras serenas y verdaderas son más fuertes que cualquier injusticia!'",
                    listOf(
                        BiChoice("Share festive sweet baskets with neighbors in celebration", "Compartir canastas festivas con los vecinos", "Joyful music and laughter fill every city square!", "¡Música alegre y risas llenan cada plaza!", "Joyful Sharer", "Alegría Compartida"),
                        BiChoice("Thank everyone who prayed beside you", "Agradecer a todos los que oraron contigo", "Gratitude turns victory into a celebration of friendship.", "La gratitud convierte el triunfo en fiesta de amistad.", "Grateful Leader", "Líder Agradecido")
                    )
                ),
                BiScene(
                    "Your Voice Can Shine Light Too!", "¡Tu Voz También Puede Llevar Luz!",
                    "Every year since, families remember brave Queen Esther by sharing gifts and sweets with friends and neighbors in need. Whenever you speak up kindly for someone who needs a friend, you shine with Esther's golden courage!",
                    "Desde entonces las familias recuerdan a la valiente Reina Ester compartiendo regalos con vecinos necesitados. ¡Cuando defiendes con cariño a alguien que necesita un amigo, brillas con la valentía de Ester!",
                    "Lumi the Cherub beams: 'Even one gentle voice can protect so many hearts!'",
                    "Lumi el Querubín sonríe: '¡Una sola voz amable puede proteger muchísimos corazones!'"
                )
            )
        ),

        // 8. Ruth & Naomi
        BiStory(
            id = "kids_ruth_naomi",
            titleEn = "Ruth & Naomi's Harvest of Loyal Love",
            titleEs = "La Cosecha de Amor Fiel de Rut y Noemí",
            subEn = "A heartwarming story of loyalty across cultures, golden wheat fields, and caring for elders!",
            subEs = "¡Una tierna historia de lealtad entre culturas, campos de trigo dorado y cariño hacia los mayores!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Loyalty & Family Care", virtueEs = "Lealtad y Amor Familiar",
            refEn = "Book of Ruth 1–4", refEs = "Libro de Rut 1–4",
            scenes = listOf(
                BiScene(
                    "A Promise Never to Leave a Loved One Alone", "La Promesa de No Dejar Sola a Quien Amas",
                    "When kind grandmother Naomi faced sad times and had to walk back to her hometown of Bethlehem, she worried about her young daughter-in-law Ruth from the land of Moab. But Ruth hugged Naomi tightly and spoke one of the loveliest promises in the Bible: 'Wherever you go, I will go! Your people will be my people, and your God my God!'",
                    "Cuando la bondadosa Noemí tuvo que regresar a su pueblo de Belén, Rut la abrazó con fuerza y le hizo una de las promesas más bellas de la Biblia: '¡A donde tú vayas, yo iré! Tu pueblo será mi pueblo y tu Dios será mi Dios.'",
                    "Saint Juan Diego smiles tenderly: 'Just like I loved my Uncle Juan Bernardino, loyal love bridges every border and culture!'",
                    "San Juan Diego sonríe tiernamente: '¡El amor leal une todos los pueblos y cuida siempre a nuestros mayores!'"
                ),
                BiScene(
                    "Golden Barley Fields in Bethlehem", "Campos de Cebada Dorada en Belén",
                    "Arriving in sunny Bethlehem during harvest time, Ruth didn't wait around—she walked into the golden fields early in the morning to gather leftover stalks of grain so Naomi would have fresh warm bread every evening. Songbirds fluttered above the swaying golden wheat!",
                    "Al llegar a Belén en tiempo de cosecha, Rut se levantó temprano para recoger espigas de trigo dorado en los campos y preparar pan calientito para Noemí cada tarde. ¡Los pajaritos cantaban sobre el trigo dorado!",
                    "Maya cheers: 'Look how hard Ruth works just to make sure Naomi is fed and smiling!'",
                    "Maya aplaude: '¡Mira con cuánto amor trabaja Rut para que Noemí tenga pan y sonría!'",
                    listOf(
                        BiChoice("Help Ruth gather golden wheat sheaves for Naomi", "Ayudar a Rut a recoger espigas doradas para Noemí", "Your basket fills to the brim as warm breeze ripples the field!", "¡Tu canasta se llena hasta el borde bajo la brisa dorada!", "Loyal Helper", "Ayudante Leal"),
                        BiChoice("Bring cool spring water to the hardworking harvesters", "Llevar agua fresca a los trabajadores del campo", "Everyone smiles gratefully under the warm harvest sun!", "¡Todos agradecen con una gran sonrisa bajo el sol!", "Kind Server", "Servidor Amable")
                    )
                ),
                BiScene(
                    "Boaz Notices Kindness & Shares Extra", "Booz Nota Su Bondad y Comparte de Más",
                    "The kind field owner, Boaz, noticed how lovingly Ruth cared for Naomi. He welcomed Ruth warmly, invited her to share lunch with his family, and quietly told his workers to leave extra handfuls of golden barley right along her path!",
                    "El bondadoso dueño del campo, Booz, vio con cuánto cariño Rut cuidaba a Noemí. La recibió con respeto, la invitó a comer y pidió en secreto a sus trabajadores dejar gavillas extra de trigo en su camino.",
                    "Archangel Raphael beams: 'God delights in rewarding quiet, everyday kindness!'",
                    "Arcángel Rafael sonríe: '¡Dios se alegra bendiciendo la bondad silenciosa de cada día!'"
                ),
                BiScene(
                    "A New Home Filled With Laughter", "Un Nuevo Hogar Lleno de Risas",
                    "Before long, kind Ruth and generous Boaz were married, and grandmother Naomi rocked their sweet new baby boy Obed on her lap—whose great-grandson would become King David, and in whose family Jesus Himself was born in Bethlehem!",
                    "Poco después, la fiel Rut y el generoso Booz formaron una hermosa familia, y la abuela Noemí acunó feliz a su nieto Obed—¡cuyo bisnieto sería el Rey David, en cuya familia nacería el mismísimo Jesús en Belén!",
                    "Aria the Seraph sings: 'A small act of loyalty planted a family tree of blessing for the whole world!'",
                    "Aria la Serafín canta: '¡Un pequeño acto de lealtad plantó un árbol de bendición para todo el mundo!'",
                    listOf(
                        BiChoice("Give a grandparent or elder a loving thank-you today", "Dar las gracias hoy a un abuelito o persona mayor", "Their eyes light up like golden stars!", "¡Sus ojos brillan como estrellas doradas!", "Elder Honorer", "Respeto a los Mayores"),
                        BiChoice("Welcome a new neighbor from another country or city", "Dar la bienvenida a un vecino nuevo de otro lugar", "Friendship blooms across every language and culture!", "¡La amistad florece en todos los idiomas y culturas!", "Bridge Builder", "Constructor de Puentes")
                    )
                ),
                BiScene(
                    "Faithful Friendship Never Fades", "La Amistad Fiel Nunca Se Apaga",
                    "Ruth and Naomi remind us that when we stick by our family and welcome strangers with warmth, God's harvest of joy overflows for generations!",
                    "Rut y Noemí nos recuerdan que cuando acompañamos a nuestra familia y recibimos con cariño a todos, ¡la cosecha de alegría de Dios dura por generaciones!",
                    "Saint Juan Diego waves warmly: 'Thank you for walking through the golden fields with us!'",
                    "San Juan Diego saluda: '¡Gracias por caminar por los campos dorados con nosotros!'"
                )
            )
        )
    )

    fun storiesFor(language: AppLanguage): List<InteractiveKidsStory> {
        val es = language == AppLanguage.SPANISH
        return stories.map { s ->
            InteractiveKidsStory(
                id = s.id,
                title = if (es) s.titleEs else s.titleEn,
                subtitle = if (es) s.subEs else s.subEn,
                ageTag = if (es) s.ageEs else s.ageEn,
                virtueFocus = if (es) s.virtueEs else s.virtueEn,
                scriptureOrSaintRef = if (es) s.refEs else s.refEn,
                scenes = s.scenes.map { sc ->
                    StoryScene(
                        heading = if (es) sc.headEs else sc.headEn,
                        narration = if (es) sc.narEs else sc.narEn,
                        speakerNote = if (es) sc.noteEs else sc.noteEn,
                        choices = sc.choices.map { ch ->
                            StoryChoice(
                                label = if (es) ch.labelEs else ch.labelEn,
                                response = if (es) ch.responseEs else ch.responseEn,
                                virtueAwarded = if (es) ch.virtueEs else ch.virtueEn
                            )
                        }
                    )
                },
                familyDiscussionQuestion = if (es) {
                    "¿Cuál fue tu parte favorita de '${s.titleEs}' y cómo podemos practicar '${s.virtueEs}' juntos en familia hoy?"
                } else {
                    "What was your favorite part of '${s.titleEn}', and how can our family practice '${s.virtueEn}' together today?"
                }
            )
        }
    }
}
