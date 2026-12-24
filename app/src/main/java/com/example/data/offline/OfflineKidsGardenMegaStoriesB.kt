package com.example.data.offline

import com.example.data.model.AppLanguage
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

/**
 * Mega Story Expansion Part B for Saint Juan Diego's Kids Garden:
 * 8 additional long, richly detailed 5-scene bilingual interactive stories (EN & ES)
 * covering beloved Bible parables and joyful Saints for children!
 */
object OfflineKidsGardenMegaStoriesB {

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
        // 9. Little Samuel
        BiStory(
            id = "kids_samuel_listening",
            titleEn = "Little Samuel Listening in the Quiet Night",
            titleEs = "El Pequeño Samuel Escuchando en la Noche",
            subEn = "How a helpful young boy heard God's gentle whisper by candlelight!",
            subEs = "¡Cómo un niño servicial escuchó el susurro tierno de Dios a la luz de la lámpara!",
            ageEn = "Ages 4–9", ageEs = "Edades 4–9",
            virtueEn = "Listening & Readiness", virtueEs = "Escucha y Disposición",
            refEn = "1 Samuel 3:1–10", refEs = "1 Samuel 3:1–10",
            scenes = listOf(
                BiScene(
                    "A Helper With a Tiny Linen Coat", "Un Ayudante con Túnica Pequeña",
                    "Every year Samuel's loving mother Hannah sewed him a brand-new little coat and brought it to the quiet temple where Samuel helped elderly priest Eli light the golden oil lamps, sweep the steps, and welcome praying families.",
                    "Cada año Ana, la mamá de Samuel, le cosía una túnica nueva y se la llevaba al templo donde Samuel ayudaba al anciano sacerdote Elí a encender las lámparas doradas y recibir a las familias.",
                    "Amara whispers: 'Even little hands can do big, loving work!'",
                    "Amara susurra: '¡Hasta las manos pequeñas pueden hacer grandes obras de amor!'"
                ),
                BiScene(
                    "A Gentle Voice in the Starlit Night", "Una Voz Suave en la Noche Estrellada",
                    "Late one quiet night, as the golden lamp flickered softly and stars twinkled outside the window, Samuel heard a warm whisper: 'Samuel! Samuel!' Up he jumped and ran right to Eli's bedside: 'Here I am! Did you call me?' Eli blinked sleepily: 'No, my child—go lie back down.'",
                    "Una noche tranquila, mientras brillaba la lámpara dorada y las estrellas titilaban afuera, Samuel oyó un susurro cálido: '¡Samuel! ¡Samuel!' Corrió rápido junto a Elí: '¡Aquí estoy! ¿Me llamaste?' Elí respondió: 'No, hijo, vuelve a descansar.'",
                    "Lumi the Cherub giggles: 'Look how quick Samuel was to help without grumbling!'",
                    "Lumi el Querubín ríe: '¡Mira qué rápido corrió Samuel para ayudar sin quejarse!'",
                    listOf(
                        BiChoice("Answer cheerfully right away when called to help", "Responder con alegría cuando te llaman a ayudar", "A warm golden glow shimmers across the temple lamps!", "¡Un brillo dorado ilumina las lámparas del templo!", "Cheerful Helper", "Ayudante Alegre"),
                        BiChoice("Check kindly that elderly Eli has a warm blanket", "Asegurarte de que el anciano Elí esté cómodo", "Eli smiles gratefully at your thoughtful care!", "¡Elí sonríe agradecido por tu cuidado tan atento!", "Thoughtful Heart", "Corazón Atento")
                    )
                ),
                BiScene(
                    "'Speak, Lord, Your Servant Is Listening!'", "'¡Habla, Señor, Que Tu Siervo Escucha!'",
                    "When the gentle call came a third time, wise Eli smiled and realized who was calling: 'It is God calling your name, Samuel! Next time, stay still and answer: Speak, Lord, for your servant is listening.'",
                    "Cuando la voz llamó por tercera vez, el sabio Elí comprendió: '¡Es Dios quien te llama por tu nombre, Samuel! La próxima vez responde: Habla, Señor, que tu siervo escucha.'",
                    "Guardian Angel Paz smiles: 'God doesn't wait until we grow up to speak love to our hearts!'",
                    "Ángel de la Guarda Paz sonríe: '¡Dios no espera a que seamos grandes para hablar amor a nuestro corazón!'"
                ),
                BiScene(
                    "Listening in Peace", "Escuchando en Paz",
                    "The fourth time, the golden light glowed warmly in the quiet room and Samuel listened with a wide-open heart. God shared words of truth and courage with young Samuel, who grew into a wise leader loved by all the people.",
                    "A la cuarta vez, la luz dorada brilló suavemente y Samuel escuchó con todo su corazón. Dios le confió palabras de verdad y valentía, y Samuel creció como un líder sabio y bueno.",
                    "Mateo nods: 'Sometimes turning down the noise for one quiet minute helps us hear peace inside!'",
                    "Mateo dice: '¡A veces hacer un minuto de silencio nos ayuda a escuchar la paz en el corazón!'",
                    listOf(
                        BiChoice("Take three quiet peaceful breaths and listen to God", "Tomar tres respiraciones tranquilas y escuchar a Dios", "A calm starry stillness wraps around the garden!", "¡Una calma estrellada envuelve todo el jardín!", "Peaceful Listener", "Escucha Serena"),
                        BiChoice("Share a gentle encouraging word with a friend", "Compartir una palabra amable con un amigo", "Your kind words brighten their whole day!", "¡Tus palabras amables iluminan todo su día!", "Kind Messenger", "Mensajero Amable")
                    )
                ),
                BiScene(
                    "Ready Hearts Hear Wonder", "Los Corazones Atentos Escuchan Maravillas",
                    "Whenever you pause before bed or at sunrise and whisper 'Here I am, Lord,' you join little Samuel in a friendship with God that lasts forever!",
                    "Cuando te detengas al despertar o antes de dormir y digas 'Aquí estoy, Señor', ¡te unes al pequeño Samuel en una amistad eterna con Dios!",
                    "Saint Juan Diego waves: 'Listen with love, little friend!'",
                    "San Juan Diego saluda: '¡Escucha con amor, pequeño amigo!'"
                )
            )
        ),

        // 10. Good Samaritan
        BiStory(
            id = "kids_good_samaritan",
            titleEn = "The Good Samaritan's Kind Rescue",
            titleEs = "El Rescate Bondadoso del Buen Samaritano",
            subEn = "Jesus's beloved story showing that EVERY person from every place is our neighbor!",
            subEs = "¡La hermosa historia de Jesús que enseña que TODA persona es nuestro prójimo!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Compassion for All", virtueEs = "Compasión por Todos",
            refEn = "Luke 10:25–37", refEs = "Lucas 10:25–37",
            scenes = listOf(
                BiScene(
                    "A Rocky Road Between Two Cities", "Un Camino Rocoso Entre Dos Ciudades",
                    "Jesus told a story about a traveler walking down the winding sunny road from Jerusalem to Jericho. Suddenly bandits knocked him down, took his pack, and left him scraped and hurting beside the dusty path.",
                    "Jesús contó sobre un viajero que caminaba por el camino soleado de Jerusalén a Jericó. De pronto unos bandidos lo empujaron, le quitaron su mochila y lo dejaron lastimado a un lado del sendero.",
                    "Maya frowns gently: 'Oh no! He really needs someone kind to stop and help!'",
                    "Maya dice preocupada: '¡Oh no! ¡Necesita a alguien amable que se detenga a ayudarlo!'"
                ),
                BiScene(
                    "Two Travelers Hurry Right Past", "Dos Viajeros Pasan de Largo",
                    "First one busy traveler hurried down the road, glanced over, and crossed to the far side because he didn't want to be late. Soon a second traveler came by—and he walked past too! The hurt man sighed, hoping someone would notice him.",
                    "Primero pasó un viajero muy apurado, miró de reojo y cruzó al otro lado para no llegar tarde. Luego vino otro viajero y también siguió de largo. El hombre lastimado esperaba que alguien se detuviera.",
                    "Saint Juan Diego asks gently: 'What would YOU do if you saw someone left out or hurt?'",
                    "San Juan Diego pregunta con ternura: '¿Qué harías TÚ si vieras a alguien herido o solo?'",
                    listOf(
                        BiChoice("Stop immediately and ask how you can help", "Detenerte enseguida y preguntar cómo ayudar", "Archangel Raphael cheers: 'Stopping to care is where healing begins!'", "¡Arcángel Rafael aplaude: 'Detenerse a cuidar es donde comienza la sanación!'", "Compassionate Helper", "Ayudante Compasivo"),
                        BiChoice("Bring cool water and clean bandages right away", "Traer agua fresca y vendas limpias", "Your gentle hands bring instant comfort and relief!", "¡Tus manos tiernas traen consuelo inmediato!", "Healing Hands", "Manos que Sanan")
                    )
                ),
                BiScene(
                    "A Stranger From Another Land Stops!", "¡Un Extranjero de Otra Tierra Se Detiene!",
                    "Clip-clop! Along came a traveler from Samaria—a different region whose people didn't usually mix with Jerusalem folks. Yet the moment the Samaritan saw the hurt stranger, his heart filled with love! He knelt right down, cleaned every scrape with soothing oil, wrapped soft bandages, and gave him cool water.",
                    "¡Clic-cloc! Llegó un viajero de Samaria, una región distinta. En cuanto vio al desconocido lastimado, su corazón se llenó de compasión: se arrodilló, limpió sus heridas con aceite suave, las vendó y le dio agua fresca.",
                    "Amara smiles bright: 'He didn't care where the man came from—he only saw a friend who needed love!'",
                    "Amara sonríe feliz: '¡No le importó de dónde venía, solo vio a un hermano que necesitaba amor!'"
                ),
                BiScene(
                    "Riding Safely to a Cozy Inn", "Llevándolo Seguro a una Posada",
                    "The Good Samaritan lifted the traveler gently onto his own steady donkey, walked beside him all the way to a warm village inn, and paid the innkeeper two silver coins: 'Please take wonderful care of him until he is completely better!'",
                    "El Buen Samaritano subió al viajero suavemente sobre su propio burrito, caminó a su lado hasta una posada acogedora y pagó al posadero: 'Por favor cuídalo muy bien hasta que sane por completo.'",
                    "Mateo grins: 'That's why Jesus said: Go and do likewise!'",
                    "Mateo sonríe: '¡Por eso Jesús dijo: Ve y haz tú lo mismo!'",
                    listOf(
                        BiChoice("Invite a lonely classmate to play at recess", "Invitar a jugar a un compañero que está solo", "A brand-new friendship sparkles like gold!", "¡Una nueva amistad brilla como el oro!", "True Neighbor", "Buen Prójimo"),
                        BiChoice("Offer a kind band-aid or hug when someone scrapes a knee", "Ofrecer consuelo o un abrazo a alguien lastimado", "Love heals hearts faster than anything else!", "¡El amor sana los corazones más rápido que nada!", "Mercy Hero", "Héroe de Misericordia")
                    )
                ),
                BiScene(
                    "Every Person Is Our Neighbor", "Cada Persona Es Nuestro Prójimo",
                    "Jesus taught that loving our neighbor means showing warmth and respect to people of every country, color, language, and background. Every time we stop to help, we walk in Jesus's footsteps!",
                    "Jesús enseñó que amar al prójimo significa tratar con respeto y cariño a personas de todo país, idioma y cultura. ¡Cada vez que nos detenemos a ayudar, seguimos las huellas de Jesús!",
                    "Saint Juan Diego beams: 'Our garden welcomes EVERY child in the whole world!'",
                    "San Juan Diego sonríe: '¡Nuestro jardín recibe con amor a TODOS los niños del mundo!'"
                )
            )
        ),

        // 11. The Lost Sheep
        BiStory(
            id = "kids_lost_sheep",
            titleEn = "The Lost Sheep & the Joyful Shepherd",
            titleEs = "La Oveja Perdida y el Pastor Alegre",
            subEn = "Count all 99 fluffy sheep and follow the Good Shepherd up the hills to find little Pip!",
            subEs = "¡Cuenta las 99 ovejitas y acompaña al Buen Pastor a buscar a la pequeña ovejita perdida!",
            ageEn = "Ages 3–9", ageEs = "Edades 3–9",
            virtueEn = "Every Child Matters", virtueEs = "Cada Niño Es Valioso",
            refEn = "Luke 15:1–7", refEs = "Lucas 15:1–7",
            scenes = listOf(
                BiScene(
                    "Counting Sheep at Sunset", "Contando Ovejas al Atardecer",
                    "As golden sunset painted the Judean hills, the kind Shepherd stood by the wooden gate counting his fluffy flock: '...97, 98, 99...' Wait a second! One tiny white lamb was missing! Its soft woolly coat wasn't anywhere in the meadow.",
                    "Al pintarse las colinas de dorado al atardecer, el buen Pastor contaba su rebaño junto al portón: '...97, 98, 99...' ¡Un momento! Faltaba una ovejita blanca muy pequeñita.",
                    "Maya counts eagerly: 'Ninety-nine are safe—let's help find number one hundred!'",
                    "Maya cuenta atenta: '¡Noventa y nueve están seguras: vamos a buscar a la número cien!'"
                ),
                BiScene(
                    "Searching Through Hills & Wildflowers", "Buscando por Colinas y Flores",
                    "The Good Shepherd made sure the ninety-nine sheep were cozy and safe, picked up his lantern and wooden crook, and climbed through rocky paths and breezy meadows calling gently: 'Little lamb, where are you? I'm coming to find you!'",
                    "El Buen Pastor dejó seguras a las noventa y nueve ovejas, tomó su linterna y su cayado, y subió por senderos y praderas llamando con dulzura: '¡Ovejita, dónde estás? ¡Voy a buscarte!'",
                    "Guardian Angel Paz glows softly: 'Jesus NEVER gives up looking for someone who feels lost!'",
                    "Ángel de la Guarda Paz brilla suave: '¡Jesús NUNCA se rinde cuando alguien se siente perdido!'",
                    listOf(
                        BiChoice("Listen carefully for a tiny 'baa!' behind the blackberry bush", "Escuchar con atención un pequeño '¡bee!' tras el arbusto", "Baa! There it is—curled up near a mossy rock with a leaf on its nose!", "¡Bee! ¡Allí está, acurrucada junto a una roca con una hojita en la nariz!", "Careful Finder", "Buscador Atento"),
                        BiChoice("Shine your warm lantern down the shady trail", "Iluminar el sendero con tu linterna cálida", "Golden light makes the whole hillside feel safe and bright!", "¡La luz dorada hace que toda la colina se sienta segura!", "Light Bringer", "Portador de Luz")
                    )
                ),
                BiScene(
                    "Lifted Gently Onto Strong Shoulders", "Cargada con Ternura en los Hombros",
                    "Did the Shepherd scold the little lamb for wandering off? Not at all! He scooped the trembling lamb up in a big warm hug, lifted it right onto his strong shoulders, and walked home humming a happy tune under the twinkling stars!",
                    "¿Acaso el Pastor regañó a la ovejita por alejarse? ¡Para nada! La abrazó con ternura, la subió sobre sus hombros fuertes y regresó a casa tarareando una canción alegre bajo las estrellas.",
                    "Aria the Seraph sings: 'Look how safe and cozy the little lamb feels riding on the Shepherd's shoulders!'",
                    "Aria la Serafín canta: '¡Mira qué segura y feliz viaja la ovejita sobre los hombros del Pastor!'"
                ),
                BiScene(
                    "A Big Joyful Celebration With Friends!", "¡Una Gran Fiesta de Alegría con Amigos!",
                    "When the Shepherd reached home, he invited all the neighbors and children over to rejoice: 'Celebrate with me—I found my lost little lamb!' Jesus smiled and told everyone that all the angels in heaven throw a joyful celebration whenever one single heart comes home to love!",
                    "Al llegar a casa, el Pastor invitó a todos los vecinos y niños: '¡Alégrense conmigo, porque encontré a mi ovejita perdida!' Jesús dijo que todos los ángeles del cielo hacen fiesta cuando un solo corazón vuelve al amor.",
                    "Lumi the Cherub twirls in the air: 'We angels LOVE cheering for you every single day!'",
                    "Lumi el Querubín gira feliz: '¡A los ángeles nos ENCANTA celebrar por ti cada día!'",
                    listOf(
                        BiChoice("Join the angels' joyful welcome song", "Unirte al canto alegre de bienvenida de los ángeles", "Musical stars shimmer across the whole meadow!", "¡Estrellas musicales brillan por toda la pradera!", "Joyful Celebrator", "Corazón Festivo"),
                        BiChoice("Remind a friend that they are deeply loved and special", "Recordar a un amigo que es muy amado y especial", "Their face lights up with a huge smile!", "¡Su rostro se ilumina con una gran sonrisa!", "Love Reminder", "Mensajero de Amor")
                    )
                ),
                BiScene(
                    "You Are Always Treasured", "Siempre Eres un Tesoro",
                    "No matter how big the world is, Jesus knows you by name and treasures you more than all the stars in the sky!",
                    "Sin importar cuán grande sea el mundo, ¡Jesús te conoce por tu nombre y te quiere más que a todas las estrellas del cielo!",
                    "Saint Juan Diego smiles: 'You are never forgotten in our Good Shepherd's garden!'",
                    "San Juan Diego sonríe: '¡Nunca serás olvidado en el jardín del Buen Pastor!'"
                )
            )
        ),

        // 12. Saint Rose of Lima
        BiStory(
            id = "kids_st_rose_lima",
            titleEn = "Saint Rose of Lima & the Singing Garden",
            titleEs = "Santa Rosa de Lima y el Jardín Cantor",
            subEn = "Meet the first saint of the Americas who grew flowers, sang with birds, and helped the poor!",
            subEs = "¡Conoce a la primera santa de América que cultivaba flores, cantaba con pajaritos y ayudaba a los pobres!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Kindness & Nature Joy", virtueEs = "Bondad y Alegría Natural",
            refEn = "Lima, Peru • Feast Aug 23", refEs = "Lima, Perú • Fiesta 23 de Ago",
            scenes = listOf(
                BiScene(
                    "A Baby Whose Cheeks Looked Like a Rose", "Una Bebé con Mejillas Como una Rosa",
                    "In sunny Lima, Peru, a baby girl named Isabel had such sweet rosy cheeks that everyone lovingly called her Rosa—Rose! Growing up, she loved weaving colorful embroidery and tending a blooming garden of lilies, roses, and herbs right behind her family's house.",
                    "En la soleada ciudad de Lima, Perú, nació una niña llamada Isabel con mejillas tan dulces que todos la llamaron Rosa. Al crecer, le encantaba bordar y cuidar un hermoso jardín de lirios, rosas y hierbas detrás de su casa.",
                    "Saint Juan Diego beams: 'Santa Rosa is my dear friend from Peru—we both love roses and singing birds!'",
                    "San Juan Diego sonríe: '¡Santa Rosa es mi querida amiga del Perú: ambos amamos las rosas y los pajaritos!'"
                ),
                BiScene(
                    "Duet With a Little Singing Bird", "Un Dueto con un Pajarito Cantor",
                    "Every evening at sunset, a cheerful little bird flew down to a tree branch outside Rose's tiny garden cottage. Rose would sing a verse praising God, then pause—and the little bird would chirp back its own sweet melody until sunset turned the garden gold!",
                    "Cada tarde al atardecer, un pajarito alegre volaba a una rama frente a la casita del jardín de Rosa. Ella cantaba una estrofa alabando a Dios, hacía una pausa, ¡y el pajarito respondía con su propia melodía dulce!",
                    "Maya listens closely: 'Tweet-tweet! Even the little songbirds loved praying alongside Santa Rosa!'",
                    "Maya escucha atenta: '¡Pío-pío! ¡Hasta los pajaritos cantaban junto a Santa Rosa!'",
                    listOf(
                        BiChoice("Sing a joyful thank-you duet with the garden birds", "Cantar un dueto agradecido con los pajaritos", "Three golden songbirds swoop gracefully around the rosebushes!", "¡Tres pajaritos vuelan alegres alrededor de los rosales!", "Joyful Singer", "Cantor Alegre"),
                        BiChoice("Help Rose tend the blooming roses and healing herbs", "Ayudar a Rosa a cuidar las rosas y hierbas", "Sweet fragrance fills the warm evening breeze!", "¡Un dulce aroma llena la brisa de la tarde!", "Garden Tender", "Cuidador del Jardín")
                    )
                ),
                BiScene(
                    "Turning Her Home Into a Clinic of Love", "Convirtiendo Su Casa en un Refugio de Amor",
                    "Rose didn't keep her flowers or embroidery money for herself—she sold bouquets at the market to buy food and medicine for hungry families, sick elders, and indigenous neighbors who had nowhere else to go, welcoming them warmly into a cozy room in her home!",
                    "Rosa no guardaba sus flores ni bordados para sí misma: vendía ramos para comprar alimento y medicinas para familias necesitadas, ancianos y vecinos indígenas, recibiéndolos con cariño en su propia casa.",
                    "Archangel Raphael nods warmly: 'Healing bodies and cheering hearts go hand in hand!'",
                    "Arcángel Rafael asiente: '¡Sanar cuerpos y alegrar corazones siempre van de la mano!'"
                ),
                BiScene(
                    "Peaceful Courage & Gentle Patience", "Valentía Serena y Paciencia",
                    "When hard days came, Rose never lost her sunny gentleness. She reminded kids and grown-ups alike that every small act of patience—helping with chores, sharing dinner, speaking politely—is like placing a fresh rose petal at Jesus's feet.",
                    "En los días difíciles, Rosa nunca perdió su dulzura. Recordaba a niños y grandes que cada pequeño acto de paciencia—ayudar en casa, compartir, hablar con respeto—es como regalar un pétalo de rosa a Jesús.",
                    "Amara smiles: 'Let's place kind rose petals everywhere we walk today!'",
                    "Amara sonríe: '¡Dejemos pétalos de bondad por donde caminemos hoy!'",
                    listOf(
                        BiChoice("Prepare a bouquet of kind notes for your family", "Preparar un ramo de notas amables para tu familia", "Everyone in the house beams with warm hugs!", "¡Todos en casa sonríen con abrazos cálidos!", "Rose of Kindness", "Rosa de Bondad"),
                        BiChoice("Share part of your allowance or toys with someone in need", "Compartir juguetes o ayuda con alguien que lo necesite", "Your generous heart shines like Lima's golden sun!", "¡Tu corazón generoso brilla como el sol de Lima!", "Generous Saint-Friend", "Amigo Generoso")
                    )
                ),
                BiScene(
                    "Patroness of Gardens & the Americas", "Patrona de los Jardines y de América",
                    "Today Saint Rose of Lima inspires children across North, Central, and South America to care for nature, sing with joy, and welcome every neighbor with open arms!",
                    "Hoy Santa Rosa de Lima inspira a niños de toda América a cuidar la naturaleza, cantar con alegría y recibir a cada vecino con los brazos abiertos.",
                    "Saint Juan Diego waves: 'May your heart always bloom like Santa Rosa's garden!'",
                    "San Juan Diego saluda: '¡Que tu corazón florezca siempre como el jardín de Santa Rosa!'"
                )
            )
        ),

        // 13. Saint Patrick
        BiStory(
            id = "kids_st_patrick_shamrock",
            titleEn = "Saint Patrick & the Three-Leaf Shamrock",
            titleEs = "San Patricio y el Trébol de Tres Hojas",
            subEn = "Journey to emerald green hills to see how a tiny clover taught a big lesson of love!",
            subEs = "¡Viaja a las colinas verdes para ver cómo un pequeño trébol enseñó una gran lección de amor!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Forgiveness & Teaching", virtueEs = "Perdón y Enseñanza",
            refEn = "Ireland • Feast March 17", refEs = "Irlanda • Fiesta 17 de Marzo",
            scenes = listOf(
                BiScene(
                    "A Lonely Shepherd Under Irish Skies", "Un Joven Pastor Bajo los Cielos de Irlanda",
                    "When Patrick was just a teenager, pirates carried him far from his parents to tend sheep on rainy green hills in Ireland. Cold and homesick, Patrick discovered a wonderful secret: praying under the open sky turned his lonely hillside into a place of peace and friendship with God!",
                    "Cuando Patricio era adolescente, unos piratas lo llevaron lejos de su familia a cuidar ovejas en las colinas verdes de Irlanda. Aunque sentía frío y extrañaba su hogar, descubrió que orar bajo el cielo llenaba su corazón de paz y amistad con Dios.",
                    "Mateo says thoughtfully: 'He prayed a hundred times a day while watching the fluffy sheep!'",
                    "Mateo comenta: '¡Oraba muchísimo cada día mientras cuidaba las ovejas!'"
                ),
                BiScene(
                    "Returning With Forgiveness Instead of Anger", "Regresando con Perdón en Lugar de Enojo",
                    "After Patrick escaped safely home to his family, something amazing happened: instead of staying angry at Ireland, he felt love in his heart for the people there! He grew up, learned Scripture, and sailed back to Ireland to bring kindness, peace, and friendship to every village.",
                    "Tras volver a salvo con su familia, ocurrió algo asombroso: en vez de guardar rencor, sintió amor por la gente de Irlanda. Estudió las Escrituras y regresó en barco para llevar amistad, paz y bondad a cada aldea.",
                    "Archangel Gabriel smiles: 'Returning kindness for hurt is one of the bravest things a person can ever do!'",
                    "Arcángel Gabriel sonríe: '¡Devolver bondad donde hubo dolor es una de las mayores valentías!'",
                    listOf(
                        BiChoice("Choose forgiveness and sail back with a heart of peace", "Elegir el perdón y llevar un mensaje de paz", "Warm sunbeams break through the mist over the emerald coast!", "¡Rayos dorados atraviesan la neblina sobre la costa verde!", "Brave Forgiver", "Perdón Valiente"),
                        BiChoice("Write a prayer of protection like Patrick's Breastplate", "Rezar la oración de protección de San Patricio", "Christ before you, Christ behind you, Christ beside every step!", "¡Cristo delante de ti, detrás de ti y a tu lado en cada paso!", "Shield of Peace", "Escudo de Paz")
                    )
                ),
                BiScene(
                    "The Little Three-Leaf Shamrock", "El Pequeño Trébol de Tres Hojas",
                    "One bright spring day, curious villagers asked Patrick how God could be Father, Son, and Holy Spirit—yet still ONE God of love! Patrick smiled, bent down into the dewy clover grass, and plucked a bright green three-leaf shamrock: 'Look! Three little heart-shaped leaves—yet one single living plant!'",
                    "Un día de primavera, la gente preguntó a Patricio cómo Dios podía ser Padre, Hijo y Espíritu Santo y a la vez un solo Dios de amor. Patricio sonrió, se inclinó al pasto y tomó un trébol verde: '¡Miren! Tres hojitas en forma de corazón, ¡y una sola planta viva!'",
                    "Lumi the Cherub claps: 'Nature is full of clues that teach us about God's love!'",
                    "Lumi el Querubín aplaude: '¡La naturaleza está llena de pistas sobre el amor de Dios!'"
                ),
                BiScene(
                    "Peace Across Every Hill and Valley", "Paz por Todas las Colinas y Valles",
                    "Patrick walked across Ireland lighting bonfires of hope, freeing people who were mistreated, singing joyful psalms, and teaching children how to read and care for one another. His famous prayer reminded everyone: 'Christ with me, Christ before me, Christ in every eye that sees me!'",
                    "Patricio recorrió Irlanda llevando esperanza, ayudando a quienes sufrían, cantando salmos y enseñando a los niños a cuidarse unos a otros. Su oración decía: '¡Cristo conmigo, Cristo delante de mí, Cristo en cada mirada!'",
                    "Maya spins happily: 'Look at all the green shamrocks sparkling in the sunshine!'",
                    "Maya gira feliz: '¡Mira cuántos tréboles verdes brillan bajo el sol!'",
                    listOf(
                        BiChoice("Teach a younger friend a simple truth with patience", "Enseñar algo bueno a un amigo pequeño con paciencia", "Their eyes sparkle as they understand and smile!", "¡Sus ojos brillan al comprender y sonreír!", "Patient Teacher", "Maestro Paciente"),
                        BiChoice("Pray Patrick's blessing for your home and school", "Rezar la bendición de San Patricio por tu hogar", "Peace settles gently over every room!", "¡La paz llena suavemente cada rincón!", "Blessing Sharer", "Portador de Bendición")
                    )
                ),
                BiScene(
                    "Surrounded by Love Everywhere You Go", "Rodeado de Amor Dondequiera Que Vayas",
                    "Whenever you spot a little clover leaf in the grass, remember brave Saint Patrick—and know that God's love walks before you, behind you, and right beside you!",
                    "Cuando veas un trébol en el pasto, recuerda al valiente San Patricio: ¡el amor de Dios camina delante, detrás y justo a tu lado!",
                    "Saint Juan Diego smiles: 'Peace to every emerald hill and every joyful child!'",
                    "San Juan Diego sonríe: '¡Paz para cada colina verde y cada niño feliz!'"
                )
            )
        ),

        // 14. Saint Bernadette at Lourdes
        BiStory(
            id = "kids_st_bernadette_lourdes",
            titleEn = "Saint Bernadette & the Sparkling Spring at Lourdes",
            titleEs = "Santa Bernardita y el Manantial Brillante de Lourdes",
            subEn = "A radiant meeting with Holy Mother Mary by a quiet hillside stream in France!",
            subEs = "¡Un encuentro luminoso con la Virgen María junto a una gruta tranquila en Francia!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Humility & Truth", virtueEs = "Humildad y Verdad",
            refEn = "Lourdes, France • 1858", refEs = "Lourdes, Francia • 1858",
            scenes = listOf(
                BiScene(
                    "Gathering Firewood by the River", "Recogiendo Leña Junto al Río",
                    "Fourteen-year-old Bernadette lived in a tiny, very poor room in Lourdes, France, and often coughed from asthma. One crisp February morning, she walked with her sister and friend down to the riverside grotto to gather dry sticks so her family could have a warm fire.",
                    "Bernardita, de catorce años, vivía con su humilde familia en Lourdes, Francia. Una mañana fresca de febrero salió con su hermana y una amiga junto al río para recoger leña seca y calentar su casita.",
                    "Saint Juan Diego smiles warmly: 'Just like me on Tepeyac Hill, Holy Mother Mary loves visiting humble, kind kids!'",
                    "San Juan Diego sonríe: '¡Igual que a mí en el Tepeyac, la Virgen María ama visitar a los niños humildes!'"
                ),
                BiScene(
                    "The Smiling Lady in White & Blue", "La Dama Sonriente de Blanco y Azul",
                    "Suddenly a soft breeze rustled the wild rosebush at the rocky cave—yet no other trees moved! Golden light spilled from the stone niche, and a radiant, gentle Lady appeared in a snow-white dress with a sky-blue sash, golden roses on her feet, and a sparkling Rosary in her hands.",
                    "De pronto una brisa suave movió el rosal silvestre de la gruta. Una luz dorada iluminó la roca y apareció una Dama dulce y radiante vestida de blanco, con cinta azul celeste, rosas doradas en los pies y un Rosario brillante en las manos.",
                    "Aria the Seraph whispers: 'Look how politely Holy Mother Mary greeted Bernadette—as a treasured friend!'",
                    "Aria la Serafín susurra: '¡Mira con qué cariño saludó la Virgen María a Bernardita!'",
                    listOf(
                        BiChoice("Pray a peaceful Hail Mary together with the Radiant Lady", "Rezar un Ave María en paz junto a la Dama Radiante", "Warm golden light dances softly around the mossy grotto!", "¡Una luz dorada baila suavemente alrededor de la gruta!", "Rosary Friend", "Amigo del Rosario"),
                        BiChoice("Listen carefully to Mother Mary's gentle message", "Escuchar con atención el mensaje de Madre María", "Mary smiles tenderly and speaks words of peace and prayer!", "¡María sonríe con ternura y comparte palabras de paz!", "Attentive Heart", "Corazón Atento")
                    )
                ),
                BiScene(
                    "Digging in the Mud to Find a Crystal Spring!", "¡Cavando en el Barro Hasta Brotar Agua Cristalina!",
                    "One day the Lady pointed to dry dirt on the cave floor and asked Bernadette to dig with her bare hands. At first only muddy water appeared and some onlookers laughed—but Bernadette trusted! By the next day, a clear, sparkling fresh spring bubbled up and flowed into a stream that still brings comfort and healing to millions today!",
                    "Un día la Señora señaló la tierra seca y pidió a Bernardita cavar con sus manos. Al principio solo salió agua lodosa y algunos se rieron, pero Bernardita confió. ¡Al día siguiente brotó un manantial cristalino que hoy sigue trayendo consuelo y sanación a millones!",
                    "Archangel Raphael cheers: 'Never be embarrassed to trust God—small faithful steps open rivers of grace!'",
                    "Arcángel Rafael celebra: '¡Nunca temas confiar en Dios: los pasos humildes abren ríos de gracia!'"
                ),
                BiScene(
                    "Standing Calmly for the Truth", "Hablando la Verdad con Serenidad",
                    "Even when important grown-ups questioned Bernadette again and again, she never exaggerated and never changed her honest story. She gently told them: 'My job is only to tell you—not to make you believe it.' And she shared the Lady's loving name: 'I am the Immaculate Conception.'",
                    "Aunque personas importantes le hicieron muchas preguntas, Bernardita siempre dijo la verdad con sencillez y paz, sin exagerar nunca, compartiendo el hermoso nombre de la Señora: 'Yo soy la Inmaculada Concepción.'",
                    "Maya nods admiringly: 'Calm honesty shines brighter than shouting!'",
                    "Maya admira: '¡La honestidad serena brilla más que cualquier grito!'",
                    listOf(
                        BiChoice("Tell the truth calmly even when others doubt you", "Decir la verdad con calma aunque otros duden", "Peace and respect surround you like a clear spring!", "¡La paz y el respeto te rodean como un manantial limpio!", "Truthful Witness", "Testigo Sincero"),
                        BiChoice("Pray for someone who is sick and needs comfort", "Orar por alguien enfermo que necesita consuelo", "Guardian Angel Paz carries your loving prayer straight to heaven!", "¡Ángel Paz lleva tu oración de amor directo al cielo!", "Prayerful Healer", "Oración Sanadora")
                    )
                ),
                BiScene(
                    "A Spring of Hope for the Whole World", "Un Manantial de Esperanza para el Mundo",
                    "Millions of families—especially sick people and children—still visit Lourdes every year with glowing candles, singing songs to Holy Mother Mary. Remember Bernadette: God chooses the humble to share His brightest light!",
                    "Millones de familias visitan Lourdes cada año con velitas encendidas cantando a la Virgen María. ¡Recuerda a Bernardita: Dios elige a los humildes para compartir Su luz más brillante!",
                    "Saint Juan Diego smiles: 'Our Lady of Guadalupe and Our Lady of Lourdes both bring us straight to Jesus!'",
                    "San Juan Diego sonríe: '¡La Virgen de Guadalupe y de Lourdes nos llevan siempre al corazón de Jesús!'"
                )
            )
        ),

        // 15. Saint Thérèse's Shower of Roses
        BiStory(
            id = "kids_st_therese_roses",
            titleEn = "Saint Thérèse's Little Way & Shower of Roses",
            titleEs = "El Caminito y la Lluvia de Rosas de Santa Teresita",
            subEn = "Learn how tiny everyday kindnesses become a sparkling shower of roses!",
            subEs = "¡Aprende cómo las pequeñas bondades diarias se vuelven una lluvia brillante de rosas!",
            ageEn = "Ages 4–10", ageEs = "Edades 4–10",
            virtueEn = "Little Acts of Great Love", virtueEs = "Pequeños Actos con Gran Amor",
            refEn = "Lisieux, France • Feast Oct 1", refEs = "Lisieux, Francia • Fiesta 1 de Oct",
            scenes = listOf(
                BiScene(
                    "The Little Flower Among Tall Trees", "La Florecita Entre Grandes Árboles",
                    "Young Thérèse in France looked at tall oak trees and bright lilies in the meadow and noticed tiny daisies and violets blooming near the grass. She smiled and realized: 'God's garden needs BOTH giant oaks and little wildflowers—every single one makes the world more beautiful!'",
                    "La joven Teresita en Francia miró los grandes árboles y notó las pequeñas margaritas y violetas en el pasto. Sonrió y comprendió: 'El jardín de Dios necesita tanto árboles grandes como florecitas pequeñas: ¡cada una embellece el mundo!'",
                    "Amara giggles: 'You don't have to be the biggest kid to do wonderful things!'",
                    "Amara ríe feliz: '¡No tienes que ser el más grande para hacer cosas maravillosas!'"
                ),
                BiScene(
                    "Inventing 'The Little Way'", "Descubriendo 'El Caminito'",
                    "Thérèse discovered a joyful secret she called the Little Way: you don't need castles or superhero capes to become a saint! Picking up a dropped crayon with a smile, saying thank you, listening politely, or forgiving a brother or sister—done with HUGE love—makes heaven clap!",
                    "Teresita descubrió un secreto alegre llamado el Caminito: no necesitas castillos ni capas para ser santo. Recoger un lápiz caído con una sonrisa, dar las gracias, escuchar con cariño o perdonar—hecho con GRAN amor—hace aplaudir al cielo.",
                    "Saint Juan Diego tosses rose petals in the air: 'Little things done with great love are pure gold!'",
                    "San Juan Diego lanza pétalos al aire: '¡Las cosas pequeñas hechas con gran amor valen oro puro!'",
                    listOf(
                        BiChoice("Pick up a mess quietly to surprise your parents", "Ordenar un cuarto en silencio para sorprender a tus papás", "A cascade of glowing pink and gold rose petals drifts through the air!", "¡Una lluvia de pétalos rosados y dorados cae brillando por el aire!", "Little Way Star", "Estrella del Caminito"),
                        BiChoice("Smile kindly at someone who seems grumpy today", "Sonreír con cariño a alguien que está serio hoy", "Their frown melts right into a surprised smile!", "¡Su gesto serio se derrite en una sonrisa!", "Sunbeam Giver", "Rayito de Sol")
                    )
                ),
                BiScene(
                    "The Elevator of Jesus's Arms", "El Elevador de los Brazos de Jesús",
                    "When Thérèse saw a brand-new invention called an elevator, she laughed with joy: 'Stairs are too tall for little feet—so Jesus's loving arms are my elevator lifting me straight up into God's peace!'",
                    "Cuando Teresita conoció un invento nuevo llamado ascensor, sonrió feliz: '¡Las escaleras son muy altas para pies pequeños, así que los brazos amorosos de Jesús son mi ascensor hacia la paz de Dios!'",
                    "Guardian Angel Paz smiles: 'Whenever something feels too big for you, let Jesus lift you up!'",
                    "Ángel Paz sonríe: '¡Cuando algo parezca muy grande para ti, deja que Jesús te abrace y te levante!'"
                ),
                BiScene(
                    "Promising a Shower of Roses", "Prometiendo una Lluvia de Rosas",
                    "Thérèse promised that from heaven she would spend her time doing good on earth—sending down a 'shower of roses,' which means surprising little blessings and reminders of God's love whenever people pray!",
                    "Teresita prometió que desde el cielo pasaría su tiempo haciendo el bien en la tierra, enviando una 'lluvia de rosas': pequeñas bendiciones y señales del amor de Dios cuando oramos.",
                    "Aria the Seraph sings: 'Look up—roses of kindness are blooming all over Saint Juan Diego's Garden!'",
                    "Aria la Serafín canta: '¡Mira arriba: rosas de bondad florecen por todo el Jardín de San Juan Diego!'",
                    listOf(
                        BiChoice("Do three secret kind deeds before bedtime tonight", "Hacer tres bondades secretas antes de dormir hoy", "You just started your very own shower of roses!", "¡Acabas de comenzar tu propia lluvia de rosas!", "Secret Rose Giver", "Lluvia de Rosas"),
                        BiChoice("Thank God for three tiny happy moments from today", "Agradecer a Dios por tres pequeños momentos felices de hoy", "Gratitude turns ordinary days into treasures!", "¡La gratitud convierte los días comunes en tesoros!", "Little Flower Joy", "Alegría de Florecita")
                    )
                ),
                BiScene(
                    "Small Love Shines Forever", "El Amor Sencillo Brilla Siempre",
                    "Remember Saint Thérèse's sunny motto: 'Everything is grace!' Even your smallest smile today makes the whole world warmer!",
                    "Recuerda el lema alegre de Santa Teresita: '¡Todo es gracia!' ¡Hasta tu sonrisa más pequeña hoy hace el mundo más cálido!",
                    "Saint Juan Diego waves: 'Let's scatter little roses of kindness everywhere we go!'",
                    "San Juan Diego saluda: '¡Esparzamos pequeñas rosas de bondad dondequiera que vayamos!'"
                )
            )
        ),

        // 16. Saint Kateri Tekakwitha
        BiStory(
            id = "kids_st_kateri_forest",
            titleEn = "Saint Kateri Tekakwitha, Lily of the Forest",
            titleEs = "Santa Kateri Tekakwitha, Lirio del Bosque",
            subEn = "Walk through sunlit pines with the first Native American saint who saw God's beauty in every tree and stream!",
            subEs = "¡Camina entre pinos soleados con la primera santa indígena norteamericana que veía a Dios en cada árbol y río!",
            ageEn = "Ages 5–11", ageEs = "Edades 5–11",
            virtueEn = "Peace & Respect for Creation", virtueEs = "Paz y Respeto por la Creación",
            refEn = "Mohawk Nation • Feast July 14", refEs = "Nación Mohawk • Fiesta 14 de Julio",
            scenes = listOf(
                BiScene(
                    "Gentle Hands Along the Mohawk River", "Manos Dulces Junto al Río Mohawk",
                    "Long ago along the shimmering Mohawk River in New York, a gentle Mohawk girl named Kateri Tekakwitha loved weaving bright beadwork, gathering berries for elders, and listening to the wind whisper through tall pine trees. After an illness weakened her eyesight, her hands became extra careful and artistic.",
                    "Hace tiempo junto al brillante río Mohawk, una niña indígena Mohawk llamada Kateri Tekakwitha amaba tejer bellos adornos, recoger frutos para los ancianos y escuchar el viento entre los pinos altos.",
                    "Saint Juan Diego smiles proudly: 'Kateri is my sister in faith—honoring indigenous wisdom, nature, and Christ's peace!'",
                    "San Juan Diego sonríe con orgullo: '¡Kateri honra la sabiduría indígena, la naturaleza y la paz de Cristo!'"
                ),
                BiScene(
                    "Making Little Wooden Crosses in the Woods", "Haciendo Pequeñas Cruces de Madera en el Bosque",
                    "Kateri loved praying outdoors in the sunlit forest where deer grazed softly and bluejays sang overhead. She tied slender twigs together into tiny wooden crosses and placed them beside forest trails so anyone walking past would pause, breathe peacefully, and feel God's love.",
                    "A Kateri le encantaba orar en el bosque soleado donde caminaban venaditos y cantaban los pájaros. Ataba ramitas en pequeñas cruces junto a los senderos para que quien pasara respirara paz y sintiera el amor de Dios.",
                    "Maya smiles: 'The whole forest became Kateri's sunlit outdoor cathedral!'",
                    "Maya sonríe: '¡Todo el bosque se convirtió en la catedral soleada de Kateri!'",
                    listOf(
                        BiChoice("Pause outside to notice five beautiful gifts in nature", "Detenerte afuera a observar cinco regalos de la naturaleza", "Butterflies, birds, leaves, clouds, and warm sunbeams greet you!", "¡Mariposas, pájaros, hojas, nubes y rayos de sol te saludan!", "Nature Listener", "Amigo de la Naturaleza"),
                        BiChoice("Help an elder carry firewood or groceries kindly", "Ayudar con cariño a un anciano a cargar algo", "Just like Kateri, your quiet service honors every generation!", "¡Como Kateri, tu servicio honra a todas las generaciones!", "Gentle Helper", "Ayudante Generoso")
                    )
                ),
                BiScene(
                    "Brave Heart Walking to Peace", "Corazón Valiente Caminando Hacia la Paz",
                    "When some people teased Kateri for her peaceful faith, she never answered back with anger. Instead she stayed kind, traveled safely by canoe down rivers to a welcoming community by the St. Lawrence River, and became known for her luminous joy and care for the sick.",
                    "Cuando algunos se burlaron de su fe pacífica, Kateri nunca respondió con enojo. Siguió siendo amable, viajó en canoa hacia una comunidad acogedora y fue amada por su alegría serena y su cuidado de los enfermos.",
                    "Mateo nods: 'Staying gentle even when people tease you shows real strength!'",
                    "Mateo dice: '¡Mantener la dulzura incluso cuando otros se burlan demuestra gran fortaleza!'"
                ),
                BiScene(
                    "Protector of Earth, Forests & Wildlife", "Protectora de la Tierra, Bosques y Animales",
                    "Kateri taught children that rivers, forests, birds, and animals are living gifts from the Creator meant to be protected with gratitude—never wasted or harmed. Because of her deep love for Creation, she is honored today as a patron saint of ecology and the environment!",
                    "Kateri enseñó a los niños que los ríos, bosques, aves y animales son regalos vivos del Creador que debemos proteger con gratitud. Hoy es honrada como santa patrona de la ecología y del cuidado de la Tierra.",
                    "Aria the Seraph sings: 'Caring for Earth is a love song to our Creator!'",
                    "Aria la Serafín canta: '¡Cuidar la Tierra es una canción de amor a nuestro Creador!'",
                    listOf(
                        BiChoice("Pick up litter and keep parks & streams clean", "Recoger basura y cuidar los parques y ríos", "Doves and woodland deer gather happily in the clean sunlit meadow!", "¡Palomas y venaditos se alegran en el prado limpio y soleado!", "Earth Guardian", "Guardián de la Tierra"),
                        BiChoice("Pray Kateri's simple words: 'Jesus, I love You!'", "Rezar las palabras de Kateri: '¡Jesús, te amo!'", "Warm golden light shines gently through the tall pines!", "¡Luz dorada brilla suavemente entre los pinos altos!", "Lily of Peace", "Lirio de Paz")
                    )
                ),
                BiScene(
                    "Walk Gently Upon God's Earth", "Camina con Ternura Sobre la Tierra",
                    "Saint Kateri Tekakwitha reminds every child that God shines in the sunrise, the forest breeze, and every kind heart that protects people and planet alike!",
                    "Santa Kateri Tekakwitha recuerda a cada niño que Dios brilla en el amanecer, la brisa del bosque y en cada corazón que cuida a las personas y al planeta.",
                    "Saint Juan Diego waves: 'Thank you for walking through the sunlit forest with Kateri and our friends!'",
                    "San Juan Diego saluda: '¡Gracias por caminar por el bosque soleado con Kateri y nuestros amigos!'"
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
                    "¿Qué te inspiró más de '${s.titleEs}' y cómo podemos vivir '${s.virtueEs}' en nuestra casa y comunidad hoy?"
                } else {
                    "What inspired you most in '${s.titleEn}', and how can we live out '${s.virtueEn}' in our home and neighborhood today?"
                }
            )
        }
    }
}
