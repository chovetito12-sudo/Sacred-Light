package com.example.data.offline

import com.example.data.model.AppLanguage
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.MarianApparition
import com.example.data.model.SaintBiography
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

object OfflineSpanishTraditionData {

    val saintsEs: List<SaintBiography> = listOf(
        SaintBiography(
            id = "saint_francis",
            name = "San Francisco de Asís",
            title = "Patrono de la Ecología, los Animales y la Paz",
            eraAndPlace = "1181–1226 • Asís, Italia",
            feastDay = "4 de octubre",
            virtues = listOf("Cuidado de la Tierra", "Humildad", "Paz", "Alegría"),
            biography = "Nacido en una familia adinerada, Francisco eligió la sencillez, sirvió a los enfermos olvidados y llamó hermanos y hermanas a todas las criaturas. En medio de una guerra, cruzó sin armas para reunirse respetuosamente con el Sultán al-Kamil en Egipto promoviendo el diálogo y la paz entre religiones.",
            visionOrMysticalInsight = "Orando ante la cruz en la pequeña capilla de San Damián escuchó la invitación: 'Francisco, repara mi casa'. Al final de su vida compuso el Cántico de las Criaturas, alabando al Hermano Sol, la Hermana Luna, la Hermana Agua y la Madre Tierra.",
            quote = "Señor, hazme un instrumento de tu paz; donde haya odio, que yo siembre amor.",
            universalLesson = "Cada ser humano—incluso de distintas creencias—y cada criatura de la naturaleza merece ternura y protección."
        ),
        SaintBiography(
            id = "saint_therese",
            name = "Santa Teresita de Lisieux",
            title = "La Florecita y Maestra del Amor Sencillo",
            eraAndPlace = "1873–1897 • Lisieux, Francia",
            feastDay = "1 de octubre",
            virtues = listOf("Bondad", "Confianza", "Paciencia"),
            biography = "Teresita descubrió el 'Camino Pequeño': no hacen falta grandes hazañas para vivir con amor, sino ofrecer una sonrisa amable, hacer las tareas del hogar con alegría y cuidar los pequeños detalles con cariño.",
            visionOrMysticalInsight = "Durante una enfermedad en su niñez, contempló una sonrisa luminosa y llena de consuelo de la Virgen María que la llenó de paz y confianza para toda su vida.",
            quote = "No pierdas ninguna oportunidad de hacer un pequeño gesto de amor, una mirada amable o una palabra dulce.",
            universalLesson = "Los pequeños gestos sinceros de bondad en casa transforman el mundo más de lo que imaginamos."
        ),
        SaintBiography(
            id = "saint_hildegard",
            name = "Santa Hildegarda de Bingen",
            title = "Mística, Naturalista y Compositora",
            eraAndPlace = "1098–1179 • Renania, Alemania",
            feastDay = "17 de septiembre",
            virtues = listOf("Sabiduría Natural", "Creatividad", "Sanación"),
            biography = "Hildegarda fue abadesa, sanadora, herbolaria y compositora que celebró la 'Viriditas'—la fuerza verde y viva que Dios sopla en las plantas, los bosques y las almas humanas.",
            visionOrMysticalInsight = "Desde niña contempló visiones de la 'Luz Viva', comprendiendo que toda la creación está abrazada por el Amor Divino y que dañar la tierra hiere también a la humanidad.",
            quote = "La tierra no debe ser herida ni destruida; cada criatura es un espejo resplandeciente de la bondad divina.",
            universalLesson = "La ciencia, la música y el respeto profundo por la naturaleza caminan en armonía con la fe."
        ),
        SaintBiography(
            id = "saint_bakhita",
            name = "Santa Josefina Bakhita",
            title = "Testigo de Perdón y Dignidad Humana",
            eraAndPlace = "1869–1947 • Darfur, Sudán e Italia",
            feastDay = "8 de febrero",
            virtues = listOf("Perdón", "Dignidad", "Dulzura"),
            biography = "Secuestrada de niña en Sudán, Bakhita sufrió terribles injusticias antes de hallar su libertad en Italia. Eligió vivir irradiando una dulzura y perdón asombrosos, acogiendo a cada persona con una sonrisa serena.",
            visionOrMysticalInsight = "Contemplando el sol, la luna y las estrellas desde niña, sintió en su corazón: '¿Quién es el Creador de cosas tan hermosas? Sentía un deseo profundo de conocerlo y agradecerle.'",
            quote = "Sean buenos, amen con sinceridad y oren por todos con un corazón compasivo.",
            universalLesson = "Toda persona de cualquier raza u origen tiene una dignidad sagrada; la misericordia vence al rencor."
        ),
        SaintBiography(
            id = "saint_juan_diego",
            name = "San Juan Diego Cuauhtlatoatzin",
            title = "Mensajero de Nuestra Señora de Guadalupe",
            eraAndPlace = "1474–1548 • Tepeyac, México",
            feastDay = "9 de diciembre",
            virtues = listOf("Humildad", "Amor Familiar", "Valentía"),
            biography = "Indígena chichimeca y sobrino devoto que cuidaba a su tío enfermo Juan Bernardino, Juan Diego fue puente de reconciliación cuando la Virgen María le habló con ternura en su lengua náhuatl en el cerro del Tepeyac.",
            visionOrMysticalInsight = "En medio del invierno escuchó cantos de aves y recogió rosas frescas en su tilma; al desplegarla apareció la imagen luminosa de Nuestra Señora de Guadalupe.",
            quote = "¿No estoy yo aquí, que soy tu Madre? ¿No estás bajo mi sombra y resguardo?",
            universalLesson = "Dios honra a los humildes y habla con ternura en la lengua y cultura de cada pueblo."
        ),
        SaintBiography(
            id = "saint_martin_de_porres",
            name = "San Martín de Porres",
            title = "Patrono de la Armonía, la Salud y los Animales",
            eraAndPlace = "1579–1639 • Lima, Perú",
            feastDay = "3 de noviembre",
            virtues = listOf("Armonía Racial", "Servicio", "Compasión Animal"),
            biography = "Hijo de padre español y madre afro-panameña libre, Martín superó prejuicios con caridad inmensa. Sanó enfermos de toda condición, fundó un hogar para niños y cuidó con ternura a perros, gatos y hasta ratoncitos.",
            visionOrMysticalInsight = "Sus amigos lo vieron rodeado de paz luminosa durante la oración mientras intercedía por los pobres, recordando que la caridad no conoce fronteras de color ni especie.",
            quote = "Incluso barrer, cuidar el huerto o atender a un enfermo se vuelve oración cuando se hace con amor.",
            universalLesson = "La verdadera virtud une a todos los pueblos en el cuidado práctico de los más vulnerables y los animales."
        ),
        SaintBiography(
            id = "saint_faustina",
            name = "Santa Faustina Kowalska",
            title = "Apóstol de la Divina Misericordia",
            eraAndPlace = "1905–1938 • Polonia",
            feastDay = "5 de octubre",
            virtues = listOf("Misericordia", "Confianza", "Compasión"),
            biography = "Humilde jardinera, cocinera y portera, Faustina escribió en su Diario sus diálogos interiores con Jesús recordando al mundo que la misericordia de Dios es más grande que cualquier fragilidad humana.",
            visionOrMysticalInsight = "Contempló a Jesús con rayos de luz brotando de su corazón como símbolo de consuelo y vida nueva, acompañado del sencillo mensaje: 'Jesús, en Ti confío.'",
            quote = "La humanidad encontrará paz cuando se vuelva con confianza hacia la misericordia.",
            universalLesson = "Soltar el miedo y ofrecer misericordia a los demás—y a nosotros mismos—trae paz profunda."
        ),
        SaintBiography(
            id = "saint_teresa_avila",
            name = "Santa Teresa de Ávila",
            title = "Maestra de Oración Interior y Alegría",
            eraAndPlace = "1515–1582 • Ávila, España",
            feastDay = "15 de octubre",
            virtues = listOf("Contemplación", "Buen Humor", "Valentía"),
            biography = "Recordada por su alegría y sencillez práctica, Teresa enseñó que orar es tratar de amistad con quien sabemos que nos ama, y recordó a las familias que Dios camina también entre las ollas de la cocina.",
            visionOrMysticalInsight = "En El Castillo Interior describió el alma humana como un luminoso castillo de cristal donde Dios habita en paz esperando recibirnos como amigo cercano.",
            quote = "Nada te turbe, nada te espante; todo se pasa, Dios no se muda. La paciencia todo lo alcanza.",
            universalLesson = "La oración puede ser una charla cercana y alegre en medio de la vida cotidiana."
        )
    )

    val apparitionsEs: List<MarianApparition> = listOf(
        MarianApparition(
            id = "app_guadalupe",
            title = "Nuestra Señora de Guadalupe",
            locationAndYear = "Cerro del Tepeyac, México • 1531",
            visionary = "San Juan Diego",
            summary = "Apareciendo como madre mestiza vestida de sol y estrellas, la Virgen María habló en náhuatl a Juan Diego, sanó a su tío y unió a pueblos diversos bajo un mismo abrazo maternal.",
            messageOfMary = "Prometió escuchar el llanto y las penas de todos los pueblos de la tierra, ofreciendo consuelo, dignidad y reconciliación.",
            keyQuote = "No se turbe tu corazón. ¿No estoy yo aquí, que soy tu Madre? ¿No estás en el cruce de mis brazos?",
            livingVirtue = "Honrar la dignidad sagrada de cada cultura, familia y vecino necesitado."
        ),
        MarianApparition(
            id = "app_lourdes",
            title = "Nuestra Señora de Lourdes",
            locationAndYear = "Gruta de Massabielle, Francia • 1858",
            visionary = "Santa Bernardita Soubirous",
            summary = "A una joven humilde que recogía leña junto al río, una señora vestida de blanco con cinta azul y rosas doradas le mostró un manantial de agua fresca y sanación.",
            messageOfMary = "Habló a Bernardita en su lengua local con profunda cortesía llamando a la oración, la humildad y el cuidado de los enfermos.",
            keyQuote = "¿Tendrías la bondad de venir aquí? Bebe de la fuente y renueva tu corazón en paz.",
            livingVirtue = "Tratar con ternura y respeto a quienes sufren o se sienten olvidados."
        ),
        MarianApparition(
            id = "app_fatima",
            title = "Nuestra Señora de Fátima",
            locationAndYear = "Cova da Iria, Portugal • 1917",
            visionary = "Lucía, Francisco y Jacinta Marto",
            summary = "En tiempos de guerra, la Santísima Madre María se apareció a tres niños pastores entre los olivos invitando a la humanidad a alejarse de la violencia y orar cada día por la paz.",
            messageOfMary = "Pidió a las familias orar juntas por la paz del mundo, practicar pequeños gestos de generosidad y confiar en que el amor vence al conflicto.",
            keyQuote = "Oren cada día con un corazón sincero para alcanzar la paz del mundo y el fin de las guerras.",
            livingVirtue = "Elegir el perdón, la calma y la oración familiar por un mundo más pacífico."
        ),
        MarianApparition(
            id = "app_kibeho",
            title = "Nuestra Señora de Kibeho (Madre de la Palabra)",
            locationAndYear = "Kibeho, Ruanda • 1981–1989",
            visionary = "Alphonsine, Nathalie y Marie Claire",
            summary = "Primera aparición mariana aprobada en África. María se presentó como 'Nyina wa Jambo' (Madre de la Palabra), llamando con urgencia maternal al perdón y la reconciliación.",
            messageOfMary = "Pidió renunciar al odio, perdonar de verdad, orar sin hipocresía y amar a cada ser humano como hermano o hermana.",
            keyQuote = "He venido a preparar el camino para mi Hijo; abran su corazón y ámense unos a otros sin hipocresía.",
            livingVirtue = "Tender puentes de reconciliación y rechazar todo prejuicio o división."
        ),
        MarianApparition(
            id = "app_knock",
            title = "Nuestra Señora de Knock",
            locationAndYear = "Condado de Mayo, Irlanda • 1879",
            visionary = "Quince vecinos de 5 a 75 años",
            summary = "En una tarde lluviosa durante tiempos de escasez, quince aldeanos contemplaron en silencio luminoso a la Virgen María junto a San José, San Juan y el Cordero de Dios.",
            messageOfMary = "Sin pronunciar una palabra, su presencia silenciosa recordó a las familias en dolor que Dios nunca las abandona.",
            keyQuote = "Presencia silenciosa de consuelo: acompañar fielmente a cada familia en la tormenta.",
            livingVirtue = "Ofrecer compañía serena y fiel a quienes atraviesan momentos difíciles."
        ),
        MarianApparition(
            id = "app_miraculous_medal",
            title = "Nuestra Señora de la Medalla Milagrosa",
            locationAndYear = "Rue du Bac, París, Francia • 1830",
            visionary = "Santa Catalina Labouré",
            summary = "En una capilla silenciosa, Catalina vio a María sobre el globo terrestre con rayos de luz brotando de sus manos abiertas como símbolo de las gracias ofrecidas a todos.",
            messageOfMary = "Explicó con ternura que las joyas sin brillo eran los bienes que las personas simplemente olvidan pedir con confianza.",
            keyQuote = "Vengan con confianza; grandes gracias serán derramadas sobre todos los que pidan con corazón sincero.",
            livingVirtue = "Acercarse cada día a la oración con esperanza y espíritu de servicio."
        )
    )

    val kidsStoriesEs: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_loaves_fish",
            title = "El Niño Que Compartió Su Almuerzo",
            subtitle = "Cómo cinco panecitos y dos peces alimentaron a toda una colina",
            ageTag = "4–10 años",
            virtueFocus = "Generosidad",
            scriptureOrSaintRef = "Juan 6:1–14",
            scenes = listOf(
                StoryScene(
                    heading = "Un Picnic Junto al Lago",
                    narration = "Miles de familias descansaban sobre la hierba verde junto al lago de Galilea escuchando las historias de Jesús sobre el amor de Dios. Al llegar la tarde, ¡todas las pancitas empezaron a sonar de hambre!",
                    speakerNote = "Jesús sonrió a sus amigos y preguntó: '¿Cómo podemos compartir comida con todas estas familias?'"
                ),
                StoryScene(
                    heading = "Una Canasta Pequeña, Un Corazón Grande",
                    narration = "Un niño llevaba cinco panecitos calientes y dos peces pequeños que su mamá le había preparado. Parecía muy poquito para tanta gente… ¿qué debería hacer?",
                    speakerNote = "Madre María susurra: '¡Hasta el regalo más chiquito se vuelve enorme cuando se comparte con amor!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Compartir toda mi canasta con Jesús",
                            response = "¡Das un paso adelante con valentía! Los ojos de Jesús brillan de alegría, te da las gracias por tu nombre y bendice los panes.",
                            virtueAwarded = "Corazón Generoso"
                        ),
                        StoryChoice(
                            label = "Ofrecer la mitad e invitar a mi amigo a compartir también",
                            response = "¡Qué gran idea! Al ver tu bondad, otros niños también abren su merienda y Jesús los bendice con una gran sonrisa.",
                            virtueAwarded = "Amigo Solidario"
                        )
                    )
                ),
                StoryScene(
                    heading = "¡Doce Canastas de Sobras!",
                    narration = "Jesús dio gracias a Dios y repartió el pan hasta que todos quedaron felices y satisfechos. Luego pidió recoger las sobras para no desperdiciar nada de la tierra buena de Dios—¡y llenaron doce canastas enteras!",
                    speakerNote = "Jesús dice: '¡Cuando compartimos con cariño y cuidamos los alimentos, siempre alcanza para todos!'"
                )
            ),
            familyDiscussionQuestion = "¿Qué pequeña cosa—un juguete, una merienda o una mano amiga—podemos compartir con alegría esta semana?"
        ),
        InteractiveKidsStory(
            id = "kids_francis_wolf",
            title = "San Francisco y el Hermano Lobo",
            subtitle = "Hacer las paces con bondad en lugar de miedo",
            ageTag = "5–11 años",
            virtueFocus = "Paz y Cuidado Animal",
            scriptureOrSaintRef = "Vida de San Francisco de Asís",
            scenes = listOf(
                StoryScene(
                    heading = "Un Pueblo Asustado",
                    narration = "Hace mucho tiempo en el pueblito de Gubbio, un lobo hambriento se acercaba a las puertas. Los vecinos tenían miedo y el lobo estaba solo y con frío en el bosque.",
                    speakerNote = "San Francisco escuchó a todos con calma y dijo: '¡Saludemos a cada criatura con paz!'"
                ),
                StoryScene(
                    heading = "Encuentro en el Bosque",
                    narration = "Francisco caminó tranquilo fuera del pueblo sin palos ni enojo. Cuando el lobo se acercó gruñendo despacito, ¿cuál es la manera más valiente y amable de actuar?",
                    speakerNote = "Jesús nos recuerda: 'Las palabras suaves calman el miedo y ayudan a entendernos.'",
                    choices = listOf(
                        StoryChoice(
                            label = "Hablarle con dulzura y llamarlo 'Hermano Lobo'",
                            response = "¡El lobo se detiene sorprendido! Al escuchar una voz cariñosa en lugar de gritos, baja la cabecita y escucha en paz.",
                            virtueAwarded = "Valentía Pacífica"
                        ),
                        StoryChoice(
                            label = "Preguntarle si tiene hambre y ofrecerle comida",
                            response = "¡Descubres que solo tenía mucha hambre! Francisco promete que si vive en paz, todo el pueblo compartirá su cena con él.",
                            virtueAwarded = "Escucha Compasiva"
                        )
                    )
                ),
                StoryScene(
                    heading = "Amigos Para Siempre",
                    narration = "El Hermano Lobo puso su gran pata en la mano de San Francisco como promesa. Desde ese día paseó feliz por Gubbio, los niños lo acariciaban y todos recordaron que la bondad cura el miedo.",
                    speakerNote = "Madre María sonríe: 'Cada animalito de la tierra de Dios merece respeto y cuidado.'"
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos cuidar a las mascotas, aves o animalitos cerca de nuestra casa?"
        ),
        InteractiveKidsStory(
            id = "kids_good_neighbor",
            title = "El Viajero Bondadoso del Camino",
            subtitle = "La historia de Jesús sobre ser un buen vecino con todos",
            ageTag = "4–10 años",
            virtueFocus = "Respeto Universal",
            scriptureOrSaintRef = "Lucas 10:25–37",
            scenes = listOf(
                StoryScene(
                    heading = "Un Camino Polvoriento",
                    narration = "Jesús contó la historia de un viajero que tropezó y se lastimó en un camino de piedras. Dos personas muy apuradas pasaron de largo sin detenerse a mirar.",
                    speakerNote = "Jesús pregunta: '¿Quién crees que mostró amor de verdad ese día?'"
                ),
                StoryScene(
                    heading = "Detenerse a Ayudar",
                    narration = "Entonces pasó un viajero de una tierra lejana llamada Samaria. Aunque hablaba distinto y venía de otra cultura, vio a alguien lastimado. ¿Qué debería hacer?",
                    speakerNote = "Madre María dice: 'El amor ve a un amigo en cada persona de la tierra.'",
                    choices = listOf(
                        StoryChoice(
                            label = "Parar, curar sus raspones y llevarlo a descansar seguro",
                            response = "¡Maravillosa elección! El buen viajero limpió sus heridas, compartió agua fresca y lo cuidó hasta que estuvo a salvo.",
                            virtueAwarded = "Buen Vecino"
                        ),
                        StoryChoice(
                            label = "Quedarme a su lado y compartir mi agua y abrigo",
                            response = "¡Qué gesto tan tierno! Acompañar a quien tiene miedo le muestra que nunca está solo.",
                            virtueAwarded = "Protector Amable"
                        )
                    )
                ),
                StoryScene(
                    heading = "Ve y Haz Tú Lo Mismo",
                    narration = "Jesús sonrió y explicó: 'Cualquier persona que necesite ayuda es nuestro prójimo, sin importar de dónde venga, cómo se vea o qué idioma hable.'",
                    speakerNote = "Jesús dice: '¡Cada vez que incluyes a alguien que se siente solo, alegras mi corazón!'"
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos hacer que un niño nuevo en la escuela o un vecino se sienta bienvenido?"
        ),
        InteractiveKidsStory(
            id = "kids_young_mary",
            title = "El Viaje Alegre de María Por las Colinas",
            subtitle = "Ayudar a la familia con el corazón cantando",
            ageTag = "4–9 años",
            virtueFocus = "Amor Familiar",
            scriptureOrSaintRef = "Lucas 1:39–56",
            scenes = listOf(
                StoryScene(
                    heading = "Una Gran Noticia",
                    narration = "Cuando la joven María supo que su prima mayor Isabel estaba esperando un bebé, pensó enseguida en viajar para ayudarla en su casa con mucho cariño.",
                    speakerNote = "Madre María sonríe: '¡La alegría crece al doble cuando la llevamos a quienes amamos!'"
                ),
                StoryScene(
                    heading = "Preparándose Para Ayudar",
                    narration = "Isabel vivía lejos, cruzando colinas llenas de olivos y flores. ¿Qué debería llevar María en su corazón durante el viaje?",
                    speakerNote = "Jesús dice: 'Mi Madre siempre era la primera en notar cuándo alguien necesitaba una mano amiga.'",
                    choices = listOf(
                        StoryChoice(
                            label = "Una canción alegre de gratitud y manos listas para ayudar",
                            response = "En cuanto María saludó a Isabel con su voz alegre, ¡toda la casa se llenó de risas y paz!",
                            virtueAwarded = "Ayudante Alegre"
                        ),
                        StoryChoice(
                            label = "Paciencia, cariño y té calentito para su prima",
                            response = "¡Qué dulce! María se quedó tres meses enteros ayudando a cocinar y cuidar el hogar hasta que nació el bebé Juan.",
                            virtueAwarded = "Corazón Familiar"
                        )
                    )
                ),
                StoryScene(
                    heading = "La Canción de Gracias",
                    narration = "María cantó una hermosa canción agradeciendo a Dios por cuidar de los sencillos y de todas las familias de la tierra.",
                    speakerNote = "Madre María susurra: 'Ayudar en casa con una sonrisa es una de las oraciones más bonitas.'"
                )
            ),
            familyDiscussionQuestion = "¿Qué sorpresa amable podemos hacer hoy por alguien de nuestra familia?"
        )
    )

    fun saintsFor(language: AppLanguage): List<SaintBiography> =
        if (language == AppLanguage.SPANISH) saintsEs else OfflineTraditionData.saints

    fun apparitionsFor(language: AppLanguage): List<MarianApparition> =
        if (language == AppLanguage.SPANISH) apparitionsEs else OfflineTraditionData.apparitions

    fun kidsStoriesFor(language: AppLanguage): List<InteractiveKidsStory> =
        if (language == AppLanguage.SPANISH) kidsStoriesEs else OfflineTraditionData.kidsStories
}
