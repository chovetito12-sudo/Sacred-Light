package com.example.data.offline

import com.example.data.model.InteractiveKidsStory
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

/**
 * 6 Brand-New Animated Bilingual Kids Stories celebrating Love, Compassion,
 * Caring for Earth, Plants & Animals, and Jesus Blessing the Little Children (3 Nephi 17 & Mark 10).
 */
object OfflineKidsGardenExtraStories {

    val extraStoriesEn: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_olive_tree_earth_care",
            title = "The Little Olive Tree & St. Francis's Songbirds",
            subtitle = "Caring for Plants, Water & Woodland Friends",
            ageTag = "Ages 4–10",
            virtueFocus = "Earth Care",
            scriptureOrSaintRef = "Genesis 2:15 • St. Francis of Assisi",
            scenes = listOf(
                StoryScene(
                    heading = "A Thirsty Sapling on the Hillside",
                    narration = "High on a sunny hill beside Assisi, a tiny silver-green olive tree drooped its leaves in the warm summer breeze. Two cheerful sparrows fluttered down beside Saint Francis, chirping softly: 'Look, Brother Francis! This little tree needs cool water and gentle shade!'",
                    speakerNote = "St. Juan Diego: Even small trees and flowers feel happy when we care for them!",
                    choices = listOf(
                        StoryChoice("Carry cool stream water to the roots", "The little olive tree drank deeply and perked up its shimmering green leaves!", "Earth Care"),
                        StoryChoice("Sing a joyful thank-you song with the birds", "The sparrows danced in circles while Sister Water refreshed the whole meadow!", "Gratitude")
                    )
                ),
                StoryScene(
                    heading = "A Forest of Shelter for Everyone",
                    narration = "Season after season, children watered the sapling, planted bright clover around its roots for honeybees, and kept the hillside spotless. Soon the olive tree stretched wide welcoming branches where robins built soft nests and deer rested in the cool afternoon shade!",
                    speakerNote = "Aria the Seraph: Caring for plants and animals is a beautiful song of love to our Creator!"
                )
            ),
            familyDiscussionQuestion = "What is one plant, tree, or backyard animal our family can care for this week?"
        ),
        InteractiveKidsStory(
            id = "kids_jesus_blesses_children_bountiful",
            title = "Jesus & the Angels Bless the Children One by One",
            subtitle = "Mark 10:13–16 & 3 Nephi 17 Companion Story",
            ageTag = "Ages 4–11",
            virtueFocus = "Unconditional Love",
            scriptureOrSaintRef = "Mark 10:13–16 • 3 Nephi 17:21–24",
            scenes = listOf(
                StoryScene(
                    heading = "Bring All Your Little Ones Close!",
                    narration = "Families gathered eagerly in a sunlit meadow, carrying babies and holding little children by the hand. Jesus smiled with radiant eyes, knelt right down on the soft green grass, and said warmly: 'Bring every single little child to Me!'",
                    speakerNote = "Jesus: You are never too small to be deeply loved and heard!",
                    choices = listOf(
                        StoryChoice("Run forward with a big joyful smile", "Jesus knelt warmly, placed His gentle hands upon your head, and blessed you by name!", "Joyful Trust"),
                        StoryChoice("Hold a shy friend's hand and walk together", "Jesus smiled with extra delight at your kindness and blessed both of you together!", "Compassion")
                    )
                ),
                StoryScene(
                    heading = "A Golden Circle of Singing Angels",
                    narration = "One by one, Jesus blessed every child without rushing—and wept tears of pure joy! As parents looked up in awe, glowing angels descended from heaven like gentle golden sunbeams, encircling the laughing children in warm light and peaceful melodies!",
                    speakerNote = "Holy Mother Mary: Every child on Earth is surrounded by heaven's love!"
                )
            ),
            familyDiscussionQuestion = "How does it feel to know Jesus takes time to love and bless every child one by one?"
        ),
        InteractiveKidsStory(
            id = "kids_kindness_bridge_compassion",
            title = "Maya & Mateo's Compassion Bridge",
            subtitle = "Welcoming Every Neighbor With Love",
            ageTag = "Ages 5–11",
            virtueFocus = "Compassion",
            scriptureOrSaintRef = "Luke 10:27 • John 13:34",
            scenes = listOf(
                StoryScene(
                    heading = "A New Kid Sitting Alone at the Park",
                    narration = "At the neighborhood rose park, Maya and Mateo spotted a brand-new child sitting quietly on a bench who spoke a different language and looked nervous. Their puppy wagged his tail softly toward the bench.",
                    speakerNote = "St. Juan Diego: A warm smile speaks every language in the whole world!",
                    choices = listOf(
                        StoryChoice("Offer a friendly wave and share the chalk & ball", "The new friend's face lit up like sunshine, and soon all three were drawing rainbows together!", "Compassion"),
                        StoryChoice("Teach each other how to say 'Friend' in both languages", "'Friend' and 'Amigo' made everyone giggle with joy!", "Universal Respect")
                    )
                ),
                StoryScene(
                    heading = "Building Bridges of Friendship",
                    narration = "Before sunset, five more children joined the chalk rainbow—showing that one small act of compassion turns strangers into joyful neighbors and makes Jesus' heart smile!",
                    speakerNote = "Archangel Gabriel: Kindness builds bridges everywhere we go!"
                )
            ),
            familyDiscussionQuestion = "Who is someone at school, church, or in our neighborhood we can welcome with extra kindness?"
        ),
        InteractiveKidsStory(
            id = "kids_noah_gentle_animal_keeper",
            title = "Noah's Floating Animal Sanctuary",
            subtitle = "Patience, Rescue & Loving Every Creature",
            ageTag = "Ages 4–10",
            virtueFocus = "Animal Kindness",
            scriptureOrSaintRef = "Genesis 6–9 • Psalm 145:9",
            scenes = listOf(
                StoryScene(
                    heading = "Cozy Hay & Fresh Water for Every Creature",
                    narration = "Raindrops tapped a gentle rhythm on the wooden roof of Noah's great ark! Inside, tiny hedgehogs, woolly lambs, tall giraffes, and colorful parrots waited peacefully while Noah's family brushed coats, fluffed soft straw beds, and shared fresh water.",
                    speakerNote = "Lumi the Cherub: Every animal—big or tiny—deserves patient, gentle care!",
                    choices = listOf(
                        StoryChoice("Bring crisp apples to the gentle deer and rabbits", "The rabbits twitched their noses happily and snuggled beside the lambs!", "Animal Kindness"),
                        StoryChoice("Open the skylight to send out the peaceful white dove", "The dove soared over sparkling waters and returned holding a fresh green olive leaf!", "Hope")
                    )
                ),
                StoryScene(
                    heading = "The Glowing Rainbow Promise",
                    narration = "As the ark doors swung wide onto fresh green hills, a dazzling seven-color rainbow arched across the sky—God's joyful promise to care for every human family and every living creature on Earth!",
                    speakerNote = "St. Francis: Whenever you see a rainbow, thank God for all our animal brothers and sisters!"
                )
            ),
            familyDiscussionQuestion = "What are gentle ways we can protect pets and wild creatures near our home?"
        ),
        InteractiveKidsStory(
            id = "kids_five_loaves_sharing_picnic",
            title = "The Boy Who Shared Five Warm Loaves",
            subtitle = "Generosity Turns Small Gifts Into Miracles",
            ageTag = "Ages 4–11",
            virtueFocus = "Generosity",
            scriptureOrSaintRef = "John 6:1–13",
            scenes = listOf(
                StoryScene(
                    heading = "A Hungry Crowd by the Blue Lake",
                    narration = "All afternoon, thousands of moms, dads, and children listened happily to Jesus beside the sparkling Sea of Galilee. As golden evening arrived, tummies began to rumble—and one small boy peeked into his woven picnic basket holding five barley loaves and two fish.",
                    speakerNote = "Jesus: A generous heart makes even a little gift shine huge!",
                    choices = listOf(
                        StoryChoice("Happily place the whole lunch basket into Jesus' hands", "Jesus smiled with deep gratitude, lifted the bread to heaven, and blessed it!", "Generosity"),
                        StoryChoice("Help pass warm bread baskets to every family on the grass", "Miraculously, the baskets never ran empty—everyone ate until full and happy!", "Service")
                    )
                ),
                StoryScene(
                    heading = "Twelve Baskets Left Over—Zero Waste!",
                    narration = "After the joyful feast, Jesus asked His friends to gather every single leftover crust so nothing from God's earth went to waste—filling twelve overflowing baskets to share with neighbors the next day!",
                    speakerNote = "Holy Mother Mary: Sharing generously AND not wasting food go hand in hand!"
                )
            ),
            familyDiscussionQuestion = "How can we share food generously and avoid wasting food at home this week?"
        ),
        InteractiveKidsStory(
            id = "kids_mustard_seed_wonder",
            title = "The Tiniest Seed in the Sunshine Garden",
            subtitle = "Patience, Wonder & Watching Plants Grow",
            ageTag = "Ages 4–10",
            virtueFocus = "Patience & Wonder",
            scriptureOrSaintRef = "Matthew 13:31–32",
            scenes = listOf(
                StoryScene(
                    heading = "Smaller Than a Freckle!",
                    narration = "Jesus held out a tiny mustard seed resting on His fingertip—so small you had to squint to see it! 'Even though this seed looks tiny,' Jesus winked, 'wait until you see what happens when it meets good soil, rain, and sunshine!'",
                    speakerNote = "St. Juan Diego: Small prayers and small kindnesses grow into huge trees of joy!",
                    choices = listOf(
                        StoryChoice("Plant the seed gently and water it every morning", "Day by day green leaves unfurled until branches reached high into the warm breeze!", "Patience"),
                        StoryChoice("Build a safe birdbath beneath its growing shade", "Bluebirds, finches, and butterflies arrived to sing in its branches!", "Earth Care")
                    )
                ),
                StoryScene(
                    heading = "A Sheltering Tree of Song",
                    narration = "What began as the smallest seed in the garden became a tall sheltering home for songbirds and pollinators—reminding every child that tiny acts of love grow bigger than we can ever imagine!",
                    speakerNote = "Jesus: Never think your kindness is too small—God makes it grow!"
                )
            ),
            familyDiscussionQuestion = "What tiny good habit can we plant today and watch grow strong all year?"
        )
    )

    val extraStoriesEs: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_olive_tree_earth_care",
            title = "El Pequeño Olivo y los Pajaritos de San Francisco",
            subtitle = "Cuidando Plantas, Agua y Amigos del Bosque",
            ageTag = "4–10 años",
            virtueFocus = "Cuidado de la Tierra",
            scriptureOrSaintRef = "Génesis 2:15 • San Francisco de Asís",
            scenes = listOf(
                StoryScene(
                    heading = "Un Arbolito Sediento en la Colina",
                    narration = "En una colina soleada junto a Asís, un pequeño olivo tenía sus hojitas cansadas por el calor. Dos gorriones alegres bajaron junto a San Francisco cantando: '¡Mira, Hermano Francisco, este arbolito necesita agua fresca y cariño!'",
                    speakerNote = "San Juan Diego: ¡Hasta las plantas más pequeñas se alegran cuando las cuidamos!",
                    choices = listOf(
                        StoryChoice("Llevar agua fresca del arroyo a sus raíces", "¡El pequeño olivo bebió con alegría y levantó sus hojas verdes y brillantes!", "Cuidado de la Tierra"),
                        StoryChoice("Cantar una canción de gratitud con las aves", "¡Los gorriones bailaron mientras el agua refrescaba todo el prado!", "Gratitud")
                    )
                ),
                StoryScene(
                    heading = "Un Refugio Verde Para Todos",
                    narration = "Estación tras estación, los niños regaron el olivo y plantaron flores para las abejas. Pronto sus ramas dieron sombra fresca para los venados y nidos seguros para los pajaritos.",
                    speakerNote = "Aria el Serafín: ¡Cuidar plantas y animales es una canción de amor al Creador!"
                )
            ),
            familyDiscussionQuestion = "¿Qué planta, árbol o animalito cercano podemos cuidar en familia esta semana?"
        ),
        InteractiveKidsStory(
            id = "kids_jesus_blesses_children_bountiful",
            title = "Jesús y los Ángeles Bendicen a los Niños Uno por Uno",
            subtitle = "Marcos 10:13–16 y 3 Nefi 17",
            ageTag = "4–11 años",
            virtueFocus = "Amor Incondicional",
            scriptureOrSaintRef = "Marcos 10:13–16 • 3 Nefi 17:21–24",
            scenes = listOf(
                StoryScene(
                    heading = "¡Traigan a Todos los Pequeñitos!",
                    narration = "Muchas familias se reunieron en un prado soleado llevando a sus niños de la mano. Jesús sonrió con inmensa ternura, se arrodilló sobre la hierba verde y dijo: '¡Dejen que cada niño se acerque a mí!'",
                    speakerNote = "Jesús: ¡Nunca eres demasiado pequeño para ser amado y escuchado!",
                    choices = listOf(
                        StoryChoice("Correr con una gran sonrisa hacia Jesús", "Jesús colocó sus manos con ternura sobre tu cabeza y te bendijo por tu nombre.", "Confianza Alegre"),
                        StoryChoice("Tomar de la mano a un amigo tímido para ir juntos", "¡Jesús sonrió con aún más alegría por tu bondad y los bendijo a los dos!", "Compasión")
                    )
                ),
                StoryScene(
                    heading = "Un Círculo Dorado de Ángeles Cantores",
                    narration = "Uno por uno, Jesús bendijo a cada niño sin prisa y lloró de pura alegría. Mientras los padres miraban asombrados, ángeles luminosos descendieron del cielo rodeando a los pequeños en luz dorada y canciones de paz.",
                    speakerNote = "Madre María: ¡Cada niño del mundo está rodeado por el amor del cielo!"
                )
            ),
            familyDiscussionQuestion = "¿Cómo se siente saber que Jesús bendice y ama personalmente a cada niño?"
        ),
        InteractiveKidsStory(
            id = "kids_kindness_bridge_compassion",
            title = "El Puente de Compasión de Maya y Mateo",
            subtitle = "Acogiendo con Amor a Cada Vecino",
            ageTag = "5–11 años",
            virtueFocus = "Compasión",
            scriptureOrSaintRef = "Lucas 10:27 • Juan 13:34",
            scenes = listOf(
                StoryScene(
                    heading = "Un Niño Nuevo en el Parque",
                    narration = "En el parque de las rosas, Maya y Mateo vieron a un niño nuevo sentado solito en una banca que hablaba otro idioma y parecía nervioso. Su perrito movió la cola con cariño hacia él.",
                    speakerNote = "San Juan Diego: ¡Una sonrisa amable habla todos los idiomas del mundo!",
                    choices = listOf(
                        StoryChoice("Saludarlo con cariño y compartir los gises y la pelota", "¡Su rostro brilló como el sol y pronto dibujaron juntos un arcoíris gigante!", "Compasión"),
                        StoryChoice("Aprender a decir 'Amigo' en ambos idiomas", "¡Reír y aprender nuevas palabras los volvió grandes amigos!", "Respeto Universal")
                    )
                ),
                StoryScene(
                    heading = "Puentes de Amistad",
                    narration = "Antes del atardecer, cinco niños más se unieron al juego, demostrando que un pequeño gesto de compasión convierte a desconocidos en amigos para siempre.",
                    speakerNote = "Arcángel Gabriel: ¡La bondad construye puentes dondequiera que vamos!"
                )
            ),
            familyDiscussionQuestion = "¿A quién podemos recibir con una sonrisa especial en la escuela o comunidad?"
        ),
        InteractiveKidsStory(
            id = "kids_noah_gentle_animal_keeper",
            title = "El Refugio Flotante de Animales de Noé",
            subtitle = "Paciencia y Cariño Por Cada Criatura",
            ageTag = "4–10 años",
            virtueFocus = "Bondad Animal",
            scriptureOrSaintRef = "Génesis 6–9 • Salmo 145:9",
            scenes = listOf(
                StoryScene(
                    heading = "Camitas de Paja y Agua Fresca Para Todos",
                    narration = "Las gotas de lluvia tocaban una melodía suave sobre el techo de madera del arca de Noé. Adentro, erizos, ovejitas, jirafas y loros descansaban tranquilos mientras la familia les daba agua limpia y paja suave.",
                    speakerNote = "Lumi el Querubín: ¡Cada animalito merece paciencia y cuidado tierno!",
                    choices = listOf(
                        StoryChoice("Llevar manzanas frescas a los venados y conejitos", "¡Los conejitos movieron la nariz felices junto a las ovejitas!", "Bondad Animal"),
                        StoryChoice("Abrir la ventanita para enviar a la paloma blanca", "¡La paloma regresó trayendo una hojita verde de olivo de esperanza!", "Esperanza")
                    )
                ),
                StoryScene(
                    heading = "La Promesa del Arcoíris",
                    narration = "Al abrirse el arca sobre colinas verdes, un arcoíris brillante cruzó el cielo como promesa fiel del amor de Dios por todas las familias y criaturas de la Tierra.",
                    speakerNote = "San Francisco: ¡Cada vez que veas un arcoíris, da gracias por toda la creación!"
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos cuidar con ternura a las mascotas y animales silvestres cerca de casa?"
        ),
        InteractiveKidsStory(
            id = "kids_five_loaves_sharing_picnic",
            title = "El Niño Que Compartió Cinco Panes Calientitos",
            subtitle = "La Generosidad Multiplica los Milagros",
            ageTag = "4–11 años",
            virtueFocus = "Generosidad",
            scriptureOrSaintRef = "Juan 6:1–13",
            scenes = listOf(
                StoryScene(
                    heading = "Un Picnic Junto al Lago Azul",
                    narration = "Toda la tarde miles de familias escucharon felices a Jesús junto al Mar de Galilea. Al caer el atardecer todos tenían hambre, y un niño miró su canastita con cinco panes de cebada y dos peces.",
                    speakerNote = "Jesús: ¡Un corazón generoso hace enormes los regalos pequeños!",
                    choices = listOf(
                        StoryChoice("Entregar con alegría toda su canasta en manos de Jesús", "¡Jesús sonrió agradecido, bendijo el pan y ocurrió un milagro de amor!", "Generosidad"),
                        StoryChoice("Ayudar a repartir el pan a todas las familias", "¡Las canastas nunca se vaciaron y todos comieron contentos!", "Servicio")
                    )
                ),
                StoryScene(
                    heading = "¡Doce Canastas Sobrantes Sin Desperdicio!",
                    narration = "Al terminar la fiesta, Jesús pidió recoger cada trocito sobrante para no desperdiciar nada de los frutos de la tierra, llenando doce canastas para seguir compartiendo.",
                    speakerNote = "Madre María: ¡Compartir con alegría y no desperdiciar comida caminan juntos!"
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos compartir alimentos y evitar desperdiciar comida en casa?"
        ),
        InteractiveKidsStory(
            id = "kids_mustard_seed_wonder",
            title = "La Semillita Más Pequeña del Jardín Soleado",
            subtitle = "Paciencia, Asombro y Ver Crecer las Plantas",
            ageTag = "4–10 años",
            virtueFocus = "Paciencia y Asombro",
            scriptureOrSaintRef = "Mateo 13:31–32",
            scenes = listOf(
                StoryScene(
                    heading = "¡Más Pequeña Que Una Peca!",
                    narration = "Jesús mostró una diminuta semilla de mostaza en la punta de su dedo. 'Aunque parece tan chiquita', sonrió Jesús, '¡mira qué maravilla ocurre cuando recibe buena tierra, lluvia y sol!'",
                    speakerNote = "San Juan Diego: ¡Las pequeñas oraciones y bondades crecen como árboles gigantes!",
                    choices = listOf(
                        StoryChoice("Plantar la semilla con cuidado y regarla cada mañana", "¡Día tras día crecieron hojas verdes hasta formar un árbol alto y frondoso!", "Paciencia"),
                        StoryChoice("Colocar un bebedero de agua bajo su sombra", "¡Pajaritos azules y mariposas llegaron a cantar entre sus ramas!", "Cuidado de la Tierra")
                    )
                ),
                StoryScene(
                    heading = "Un Árbol Lleno de Cantos",
                    narration = "Lo que empezó como la semillita más pequeña se convirtió en un refugio lleno de cantos de aves, recordando a cada niño que los gestos pequeños de amor crecen sin límites.",
                    speakerNote = "Jesús: ¡Nunca pienses que tu bondad es pequeña: Dios la hace florecer!"
                )
            ),
            familyDiscussionQuestion = "¿Qué pequeño buen hábito podemos plantar hoy para verlo crecer fuerte todo el año?"
        )
    )
}
