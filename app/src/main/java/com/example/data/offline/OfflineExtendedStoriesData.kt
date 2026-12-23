package com.example.data.offline

import com.example.R
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.PanDirection
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

/**
 * Extended bilingual Classical Animated Stories (10 additional -> 14 total) and
 * Extended Interactive Kids Stories for Saint Juan Diego's Kids Garden (6 additional -> 10 total).
 */
object OfflineExtendedStoriesData {

    val extraClassicalStories: List<ClassicalAnimatedStory> = listOf(
        ClassicalAnimatedStory(
            id = "story_nativity_bethlehem",
            titleEn = "The Nativity & Song of Bethlehem",
            titleEs = "La Natividad y el Canto de Belén",
            subtitleEn = "Humble light entering the world beneath a starry night",
            subtitleEs = "Luz humilde que entra al mundo bajo el cielo estrellado",
            artworkRes = R.drawable.img_classical_annunciation_1798037954451,
            classicalReferenceEn = "Inspired by Sandro Botticelli's Mystic Nativity (1500, National Gallery London) & Gerard van Honthorst's Adoration of the Shepherds",
            classicalReferenceEs = "Inspirada en la Natividad Mística de Sandro Botticelli (1500) y la Adoración de los Pastores de Honthorst",
            museumUrl = "https://www.nationalgallery.org.uk/paintings/sandro-botticelli-mystic-nativity",
            museumLabelEn = "View Botticelli's Mystic Nativity (National Gallery)",
            museumLabelEs = "Ver la Natividad Mística de Botticelli",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Quiet Shelter in Bethlehem",
                    headingEs = "Un Humilde Refugio en Belén",
                    narrationEn = "When no inn had room for Mary and Joseph, a warm stable became a sanctuary of wonder. Classical painters bathed the manger in gentle golden light radiating from the newborn Child.",
                    narrationEs = "Cuando no hubo lugar en la posada para María y José, un pesebre humilde se volvió santuario de ternura. Los maestros clásicos pintaron una luz dorada naciendo suavemente del Niño recién nacido.",
                    scriptureRef = "Luke 2:6–7",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Shepherds & Angels Singing Peace",
                    headingEs = "Pastores y Ángeles Cantando Paz",
                    narrationEn = "First to hear heaven's melody were humble night shepherds watching their flocks. Angels filled the sky proclaiming peace on earth and goodwill toward every person.",
                    narrationEs = "Los primeros en escuchar la melodía del cielo fueron pastores humildes cuidando su rebaño. Los ángeles llenaron la noche anunciando paz en la tierra a toda la humanidad.",
                    scriptureRef = "Luke 2:8–14",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Treasuring Wonder in the Heart",
                    headingEs = "Guardando el Asombro en el Corazón",
                    narrationEn = "Mary held every quiet moment in her heart—teaching us that God's greatest blessings often arrive in simplicity, tenderness, and unexpected kindness.",
                    narrationEs = "María guardaba cada instante en su corazón, enseñándonos que las mayores bendiciones de Dios suelen llegar con sencillez, ternura y bondad inesperada.",
                    scriptureRef = "Luke 2:19",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_wedding_cana",
            titleEn = "The Wedding at Cana",
            titleEs = "Las Bodas de Caná",
            subtitleEn = "Mary's attentive heart and Jesus's joy of abundance",
            subtitleEs = "El corazón atento de María y la alegría abundante de Jesús",
            artworkRes = R.drawable.img_classical_holy_mass_1798052168275,
            classicalReferenceEn = "Inspired by Paolo Veronese's The Wedding Feast at Cana (1563, Louvre Museum) & Duccio's Maestà panels",
            classicalReferenceEs = "Inspirada en Las Bodas de Caná de Paolo Veronese (1563, Museo del Louvre)",
            museumUrl = "https://collections.louvre.fr/en/ark:/53355/cl010064382",
            museumLabelEn = "Explore Veronese's Wedding at Cana (Louvre)",
            museumLabelEs = "Explorar Las Bodas de Caná de Veronese (Louvre)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Noticing a Quiet Need",
                    headingEs = "Advertir una Necesidad Silenciosa",
                    narrationEn = "Amid music and laughter at a village wedding in Galilee, the wine ran dry. Before anyone felt embarrassed, Mary noticed quietly and whispered to her Son: 'They have no more wine.'",
                    narrationEs = "Entre música y alegría en una boda de Galilea, se acabó el vino. Antes de que los novios pasaran vergüenza, María lo notó en silencio y dijo con ternura a su Hijo: 'No tienen vino.'",
                    scriptureRef = "John 2:1–3",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "'Do Whatever He Tells You'",
                    headingEs = "'Hagan lo Que Él Les Diga'",
                    narrationEn = "Mary turned to the servers with luminous confidence: 'Do whatever He tells you.' Those five words remain her timeless invitation to trust Jesus's compassionate heart.",
                    narrationEs = "María dijo a los sirvientes con plena confianza: 'Hagan lo que Él les diga.' Esas palabras siguen siendo su invitación serena a confiar siempre en el corazón de Jesús.",
                    scriptureRef = "John 2:5",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Ordinary Water Turned Into Joy",
                    headingEs = "Agua Sencilla Transformada en Alegría",
                    narrationEn = "When the servants filled six stone jars to the brim with plain water, Jesus transformed them into the finest vintage—reminding us that Christ delights in family celebration and abundant grace.",
                    narrationEs = "Al llenar los sirvientes seis tinajas de agua hasta el borde, Jesús las transformó en el mejor vino, recordándonos que Cristo se alegra con la fiesta familiar y la gracia abundante.",
                    scriptureRef = "John 2:7–11",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_sermon_mount",
            titleEn = "The Sermon on the Mount & Beatitudes",
            titleEs = "El Sermón de la Montaña y las Bienaventuranzas",
            subtitleEn = "Blessings for the gentle, merciful, and peacemakers",
            subtitleEs = "Bendiciones para los mansos, misericordiosos y constructores de paz",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611,
            classicalReferenceEn = "Inspired by Cosimo Rosselli's Sermon on the Mount (1481, Sistine Chapel) & Carl Bloch's sunlit Galilee scenes",
            classicalReferenceEs = "Inspirada en El Sermón de la Montaña de Cosimo Rosselli (1481, Capilla Sixtina)",
            museumUrl = "https://www.museivaticani.va/content/museivaticani/en/collezioni/musei/cappella-sistina.html",
            museumLabelEn = "Explore Sistine Chapel Frescoes (Vatican Museums)",
            museumLabelEs = "Explorar Frescos de la Capilla Sixtina (Museos Vaticanos)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Sitting Upon the Sunlit Hillside",
                    headingEs = "En la Ladera Iluminada por el Sol",
                    narrationEn = "Crowds from every town and borderland climbed the grassy slope above the lake. Jesus sat down gently—as a teacher welcoming friends—and began speaking words that changed human history.",
                    narrationEs = "Multitudes de todos los pueblos subieron la colina verde sobre el lago. Jesús se sentó con serenidad—como un maestro recibiendo amigos—y pronunció palabras que transformaron la historia.",
                    scriptureRef = "Matthew 5:1–2",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Blessed Are the Peacemakers",
                    headingEs = "Bienaventurados los Que Trabajan por la Paz",
                    narrationEn = "Blessed are the gentle, those who hunger for justice, the merciful, the pure in heart, and every peacemaker—for they shine as children of God across every nation and generation.",
                    narrationEs = "Bienaventurados los humildes, los que tienen hambre de justicia, los misericordiosos, los limpios de corazón y quienes construyen la paz, porque serán llamados hijos de Dios.",
                    scriptureRef = "Matthew 5:3–9",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Salt of the Earth & Light of the World",
                    headingEs = "Sal de la Tierra y Luz del Mundo",
                    narrationEn = "Let your kindness shine openly without pride—not to boast, but so weary travelers see warm light and feel hope renewed.",
                    narrationEs = "Deja brillar tu bondad sin vanidad, para que quienes caminan cansados descubran una luz cálida y renueven su esperanza.",
                    scriptureRef = "Matthew 5:13–16",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_prodigal_son",
            titleEn = "The Father's Welcome (Prodigal Son)",
            titleEs = "El Abrazo del Padre (El Hijo Pródigo)",
            subtitleEn = "Unconditional mercy running down the road to meet us",
            subtitleEs = "Misericordia sin límites que corre a abrazarnos",
            artworkRes = R.drawable.img_sacred_hearth_1798035481162,
            classicalReferenceEn = "Inspired by Rembrandt van Rijn's Return of the Prodigal Son (c. 1669, Hermitage Museum) & Bartolomé Esteban Murillo",
            classicalReferenceEs = "Inspirada en El Regreso del Hijo Pródigo de Rembrandt van Rijn (c. 1669) y Murillo",
            museumUrl = "https://en.wikipedia.org/wiki/The_Return_of_the_Prodigal_Son_(Rembrandt)",
            museumLabelEn = "Read about Rembrandt's Return of the Prodigal Son",
            museumLabelEs = "Leer sobre El Regreso del Hijo Pródigo de Rembrandt",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Far From Home",
                    headingEs = "Lejos del Hogar",
                    narrationEn = "After wandering into a distant land and losing everything, the younger son realized he missed not merely bread, but the warmth of his father's house, and turned his steps homeward.",
                    narrationEs = "Tras alejarse a tierras lejanas y perderlo todo, el hijo menor comprendió que extrañaba el calor del hogar de su padre y emprendió con humildad el regreso.",
                    scriptureRef = "Luke 15:17–20",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "Seen From Afar & Embraced",
                    headingEs = "Visto de Lejos y Abrazado",
                    narrationEn = "While the son was still far down the dusty road, the father spotted him, ran with open arms, and wrapped him in a tender embrace—showing in Rembrandt's famous hands both fatherly strength and motherly gentleness.",
                    narrationEs = "Cuando aún estaba lejos en el camino, su padre lo vio, corrió a su encuentro y lo estrechó con ternura—reflejado en las manos de Rembrandt llenas de fuerza paterna y dulzura materna.",
                    scriptureRef = "Luke 15:20–24",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "A Feast Where Everyone Belongs",
                    headingEs = "Una Fiesta Donde Todos Tienen Lugar",
                    narrationEn = "No mistake is too large for divine mercy, and no older sibling is ever forgotten. God's table always has room for forgiveness, music, and fresh beginnings.",
                    narrationEs = "Ningún error es más grande que la misericordia de Dios, ni ningún hermano es olvidado. En la mesa divina siempre hay perdón, música y nuevos comienzos.",
                    scriptureRef = "Luke 15:31–32",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_good_samaritan",
            titleEn = "The Good Samaritan",
            titleEs = "El Buen Samaritano",
            subtitleEn = "Compassion that crosses every border and creed",
            subtitleEs = "Compasión que cruza toda frontera y diferencia",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719,
            classicalReferenceEn = "Inspired by Vincent van Gogh's The Good Samaritan (1890, Kröller-Müller Museum) & Rembrandt's etching",
            classicalReferenceEs = "Inspirada en El Buen Samaritano de Vincent van Gogh (1890) y Rembrandt",
            museumUrl = "https://krollermuller.nl/en/vincent-van-gogh-the-good-samaritan-after-delacroix",
            museumLabelEn = "Explore Van Gogh's Good Samaritan (Kröller-Müller)",
            museumLabelEs = "Explorar El Buen Samaritano de Van Gogh",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Who Is My Neighbor?",
                    headingEs = "¿Quién Es Mi Prójimo?",
                    narrationEn = "When a scholar asked how far love should stretch, Jesus told of a wounded traveler left beside the lonely road from Jerusalem to Jericho.",
                    narrationEs = "Cuando un maestro preguntó hasta dónde debe llegar el amor, Jesús narró la historia de un viajero herido junto al camino de Jerusalén a Jericó.",
                    scriptureRef = "Luke 10:29–32",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Stopping With Mercy",
                    headingEs = "Detenerse Con Misericordia",
                    narrationEn = "A Samaritan—someone from a different religious community often treated as an outsider—stopped immediately, bandaged the stranger's wounds, lifted him gently onto his own mount, and paid for his full care.",
                    narrationEs = "Un samaritano—de una comunidad distinta que muchos evitaban—se detuvo al instante, vendó las heridas del desconocido, lo llevó con cuidado a una posada y cubrió todos sus gastos.",
                    scriptureRef = "Luke 10:33–35",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Go and Do Likewise",
                    headingEs = "Ve y Haz Tú lo Mismo",
                    narrationEn = "Every person of every background, nationality, and faith is our neighbor. Love is proven whenever we pause to heal, shelter, and uplift another soul.",
                    narrationEs = "Toda persona de cualquier origen, país o creencia es nuestro prójimo. El amor verdadero se demuestra cada vez que nos detenemos a sanar y acompañar.",
                    scriptureRef = "Luke 10:36–37",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_guadalupe_tepeyac",
            titleEn = "Our Lady of Guadalupe & St. Juan Diego",
            titleEs = "Nuestra Señora de Guadalupe y San Juan Diego",
            subtitleEn = "Winter Castilian roses & the tilma of unity (1531)",
            subtitleEs = "Rosas de invierno y la tilma de unidad (1531)",
            artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654,
            classicalReferenceEn = "Inspired by Miguel Cabrera's Maravilla Americana (1756) & the Sacred Tilma of Tepeyac, Mexico City",
            classicalReferenceEs = "Inspirada en la Maravilla Americana de Miguel Cabrera (1756) y la Tilma del Tepeyac",
            museumUrl = "https://en.wikipedia.org/wiki/Our_Lady_of_Guadalupe",
            museumLabelEn = "Explore History & Art of Our Lady of Guadalupe",
            museumLabelEs = "Explorar Historia y Arte de Nuestra Señora de Guadalupe",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Dawn Song on Tepeyac Hill",
                    headingEs = "Canto del Alba en el Cerro del Tepeyac",
                    narrationEn = "On December 9, 1531, humble Nahua widower Juan Diego heard heavenly birdsong on Tepeyac Hill and beheld Holy Mother Mary radiant in sunlight, speaking gently in his native Nahuatl language.",
                    narrationEs = "El 9 de diciembre de 1531, el humilde indígena Juan Diego oyó un canto celestial de aves en el Tepeyac y contempló a la Virgen María rodeada de luz hablándole en su propia lengua náhuatl.",
                    scriptureRef = "Nican Mopohua • Dec 9, 1531",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "'Am I Not Here, Who Am Your Mother?'",
                    headingEs = "'¿No Estoy Yo Aquí, Que Soy Tu Madre?'",
                    narrationEn = "When Juan Diego worried about his sick uncle Juan Bernardino, Mary comforted him with unforgettable tenderness: 'Let nothing trouble your heart. Am I not here, who am your Mother? Are you not in the crossing of my arms?'",
                    narrationEs = "Cuando Juan Diego temía por la salud de su tío Juan Bernardino, María lo consoló con inmensa ternura: 'No se turbe tu corazón. ¿No estoy yo aquí, que soy tu Madre? ¿No estás acaso en el cruce de mis brazos?'",
                    scriptureRef = "Nican Mopohua • Dec 12, 1531",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Roses & Reconciliation of Peoples",
                    headingEs = "Rosas y Reconciliación de los Pueblos",
                    narrationEn = "Fresh Castilian roses tumbled from Juan Diego's woven tilma, revealing the starry image of Mary uniting Indigenous and European heritage in dignity, compassion, and maternal love.",
                    narrationEs = "Al desplegar su tilma cayeron frescas rosas de Castilla, revelando la imagen estrellada de María que unió a los pueblos en dignidad, ternura y paz.",
                    scriptureRef = "Basilica of Guadalupe • Mexico City",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_lourdes_spring",
            titleEn = "Our Lady of Lourdes & St. Bernadette",
            titleEs = "Nuestra Señora de Lourdes y Santa Bernardita",
            subtitleEn = "The hidden healing spring of Massabielle (1858)",
            subtitleEs = "El manantial escondido de sanación en Massabielle (1858)",
            artworkRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            classicalReferenceEn = "Inspired by 19th-century French sanctuary paintings & the Grotto of Massabielle, Pyrenees",
            classicalReferenceEs = "Inspirada en pinturas clásicas francesas y la Gruta de Massabielle en los Pirineos",
            museumUrl = "https://en.wikipedia.org/wiki/Our_Lady_of_Lourdes",
            museumLabelEn = "Learn about the Sanctuary of Lourdes",
            museumLabelEs = "Conocer el Santuario de Lourdes",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Gentle Lady at the Grotto",
                    headingEs = "Una Señora Serena en la Gruta",
                    narrationEn = "In February 1858, fourteen-year-old Bernadette Soubirous went gathering firewood by the Gave River and saw a luminous Lady in white with a blue sash smiling calmly from a rock niche.",
                    narrationEs = "En febrero de 1858, Bernardita Soubirous, de catorce años, recogía leña junto al río Gave y vio a una Señora luminosa vestida de blanco con cinta azul sonriendo con paz en la roca.",
                    scriptureRef = "Lourdes • Feb 11, 1858",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Digging for Clear Water in Faith",
                    headingEs = "Descubriendo el Manantial con Fe",
                    narrationEn = "Asked to drink from the spring, Bernadette gently brushed aside muddy earth with her hands. Within hours a clear stream flowed forth—becoming a place of comfort and care for millions of sick pilgrims worldwide.",
                    narrationEs = "Al pedirle beber de la fuente, Bernardita apartó la tierra húmeda con sus manos. En pocas horas brotó un agua cristalina que hoy consuela a millones de peregrinos enfermos de todo el mundo.",
                    scriptureRef = "Lourdes • Feb 25, 1858",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "Dignity for the Poor & Suffering",
                    headingEs = "Dignidad Para los Humildes y Enfermos",
                    narrationEn = "Lourdes teaches that heaven speaks first to the humble, honors the dignity of every sick person, and invites us to serve one another with tender hands.",
                    narrationEs = "Lourdes enseña que el cielo habla primero a los sencillos, honra la dignidad de cada enfermo y nos llama a servirnos unos a otros con manos compasivas.",
                    scriptureRef = "Matthew 11:25",
                    speakerHint = "MARY",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_road_emmaus",
            titleEn = "The Road to Emmaus",
            titleEs = "El Camino de Emaús",
            subtitleEn = "Hearts burning with hope at the breaking of bread",
            subtitleEs = "Corazones encendidos de esperanza al partir el pan",
            artworkRes = R.drawable.img_classical_holy_mass_1798052168275,
            classicalReferenceEn = "Inspired by Caravaggio's Supper at Emmaus (1601, National Gallery London) & Rembrandt's Pilgrims at Emmaus (Louvre)",
            classicalReferenceEs = "Inspirada en La Cena de Emaús de Caravaggio (1601) y Rembrandt (Louvre)",
            museumUrl = "https://www.nationalgallery.org.uk/paintings/michelangelo-merisi-da-caravaggio-the-supper-at-emmaus",
            museumLabelEn = "View Caravaggio's Supper at Emmaus (National Gallery)",
            museumLabelEs = "Ver La Cena de Emaús de Caravaggio",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Walking Beside the Grieving",
                    headingEs = "Caminando Junto a los Tristes",
                    narrationEn = "Two heartbroken friends walked seven miles from Jerusalem at dusk. Quietly, the risen Jesus stepped beside them as a gentle fellow traveler and listened first to all their sorrow.",
                    narrationEs = "Dos amigos tristes caminaban hacia Emaús al caer la tarde. Con suavidad, Jesús resucitado se acercó como compañero de camino y escuchó primero todo su dolor.",
                    scriptureRef = "Luke 24:13–19",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "'Stay With Us, Evening Is Near'",
                    headingEs = "'Quédate Con Nosotros, Que Atardece'",
                    narrationEn = "Because His words filled their hearts with warmth, they invited the stranger indoors for supper. Hospitality turned a quiet table into a moment of radiant recognition.",
                    narrationEs = "Como sus palabras encendieron su corazón de paz, invitaron al caminante a cenar. La hospitalidad transformó una mesa sencilla en un instante de luz inolvidable.",
                    scriptureRef = "Luke 24:28–31",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Known in the Breaking of Bread",
                    headingEs = "Reconocido al Partir el Pan",
                    narrationEn = "When Jesus blessed and broke the bread, their eyes opened in joy—a timeless emblem of the Eucharist and every shared meal offered in friendship.",
                    narrationEs = "Cuando Jesús bendijo y partió el pan, sus ojos se abrieron con alegría—signo eterno de la Eucaristía y de cada mesa compartida con amor.",
                    scriptureRef = "Luke 24:32–35",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_pentecost_unity",
            titleEn = "Pentecost & the Unity of All Tongues",
            titleEs = "Pentecostés y la Unidad de Todas las Lenguas",
            subtitleEn = "The Holy Spirit welcoming every culture and language",
            subtitleEs = "El Espíritu Santo acogiendo toda cultura e idioma",
            artworkRes = R.drawable.img_classical_saints_communion_1798052165971,
            classicalReferenceEn = "Inspired by El Greco's Pentecost (c. 1600, Prado Museum) & Giotto's Scrovegni Chapel frescoes",
            classicalReferenceEs = "Inspirada en Pentecostés de El Greco (c. 1600, Museo del Prado) y Giotto",
            museumUrl = "https://www.museodelprado.es/en/the-collection/art-work/pentecost/3464b748-4138-4510-b127-9d160728557f",
            museumLabelEn = "Explore El Greco's Pentecost (Prado Museum)",
            museumLabelEs = "Explorar Pentecostés de El Greco (Museo del Prado)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "Gathered Together With Mary",
                    headingEs = "Reunidos en Oración Con María",
                    narrationEn = "In the upper room, Mary and the disciples prayed together in quiet expectation. Suddenly a fresh wind filled the house and gentle tongues of light rested warmly above each head.",
                    narrationEs = "En el cenáculo, María y los discípulos oraban unidos en paz. De pronto un viento suave llenó la casa y llamas luminosas se posaron con dulzura sobre cada uno.",
                    scriptureRef = "Acts 1:14 • Acts 2:1–4",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Every Language Honored",
                    headingEs = "Cada Idioma Honrado",
                    narrationEn = "Pilgrims from Africa, Asia, Rome, Greece, and Judea marveled to hear God's wonders spoken in their own native tongues—showing that the Holy Spirit honors every culture without erasing anyone's identity.",
                    narrationEs = "Peregrinos de África, Asia, Roma, Grecia y Judea se maravillaron al escuchar el amor de Dios en su propia lengua materna, mostrando que el Espíritu honra cada cultura.",
                    scriptureRef = "Acts 2:5–12",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Fruits of the Spirit in Daily Life",
                    headingEs = "Frutos del Espíritu en la Vida Diaria",
                    narrationEn = "Love, joy, peace, patience, kindness, goodness, faithfulness, gentleness, and self-control—these nine living fruits blossom wherever hearts welcome the Holy Spirit.",
                    narrationEs = "Amor, alegría, paz, paciencia, amabilidad, bondad, fidelidad, mansedumbre y dominio propio: estos nueve frutos florecen donde el corazón acoge al Espíritu Santo.",
                    scriptureRef = "Galatians 5:22–23",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_communion_saints",
            titleEn = "The Great Communion of Saints & Martyrs",
            titleEs = "La Gran Comunión de los Santos y Mártires",
            subtitleEn = "Witnesses of love from every century and continent",
            subtitleEs = "Testigos de amor de cada siglo y continente",
            artworkRes = R.drawable.img_classical_saints_communion_1798052165971,
            classicalReferenceEn = "Inspired by Fra Angelico's Coronation & All Saints Panels (National Gallery) & Raphael's Disputa (Vatican)",
            classicalReferenceEs = "Inspirada en los Paneles de Todos los Santos de Fra Angelico y Rafael (Vaticano)",
            museumUrl = "https://www.nationalgallery.org.uk/paintings/fra-angelico-christ-glorified-in-the-court-of-heaven",
            museumLabelEn = "View Fra Angelico's Court of Heaven (National Gallery)",
            museumLabelEs = "Ver la Corte Celestial de Fra Angelico",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "A Cloud of Witnesses Across Time",
                    headingEs = "Una Nube de Testigos a Través del Tiempo",
                    narrationEn = "From early martyrs Perpetua and Felicity in North Africa to St. Josephine Bakhita, St. Kateri Tekakwitha, St. Martin de Porres, and St. Oscar Romero—holiness wears the face of every race, age, and vocation.",
                    narrationEs = "Desde las mártires Perpetua y Felicidad en África hasta Santa Bakhita, Santa Kateri Tekakwitha, San Martín de Porres y San Óscar Romero, la santidad tiene el rostro de todos los pueblos.",
                    scriptureRef = "Hebrews 12:1 • Revelation 7:9",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "Ordinary Hands Doing Little Things With Great Love",
                    headingEs = "Manos Sencillas Haciendo Cosas Pequeñas Con Gran Amor",
                    narrationEn = "Saints were not distant statues; they laughed, struggled, prayed through doubts, fed the hungry, and loved their enemies—proving that small everyday mercies shine forever.",
                    narrationEs = "Los santos no fueron estatuas lejanas: rieron, lucharon, oraron en sus dudas, alimentaron al hambriento y amaron a todos, probando que las pequeñas bondades brillan para siempre.",
                    scriptureRef = "1 Corinthians 13:4–8",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "Walking Together Today",
                    headingEs = "Caminando Juntos Hoy",
                    narrationEn = "Whenever we check the daily Santoral and imitate one saint's kindness—forgiving a friend, protecting creation, or comforting the lonely—we join that joyful chorus of love.",
                    narrationEs = "Cada vez que abrimos el Santoral diario e imitamos la bondad de un santo—perdonar, cuidar la creación o consolar a alguien solo—nos unimos a ese coro alegre de amor.",
                    scriptureRef = "Matthew 5:14–16",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                )
            )
        )
    )

    val extraKidsStoriesEn: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_baby_jesus_angels",
            title = "Baby Jesus & the Singing Starlight Angels",
            subtitle = "Aria the Seraph & shepherds welcome the newborn Prince of Peace",
            ageTag = "Ages 4–10",
            virtueFocus = "Joy & Welcome",
            scriptureOrSaintRef = "Luke 2:1–20",
            scenes = listOf(
                StoryScene(
                    heading = "A Twinkling Choir Over Bethlehem",
                    narration = "Saint Juan Diego whispers softly: 'Look up at the velvet night sky! Aria the Seraph and hundreds of joyful Cherubim are singing over the green hills where friendly shepherds are warming by a campfire!'",
                    speakerNote = "Aria the Seraph twirls her six glowing wings: 'Glory to God in the highest and peace to every family on Earth!'"
                ),
                StoryScene(
                    heading = "Tiploeing Into the Warm Stable",
                    narration = "Maya, Mateo, and the shepherds follow the golden star to a cozy stable where gentle lambs and a sleepy donkey look on. Baby Jesus is smiling in Mother Mary's arms! What sweet gift should we share?",
                    speakerNote = "Lumi the Cherub smiles: 'You don't need shiny gold to bring a wonderful gift!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Sing a soft lullaby with Aria the Seraph",
                            response = "Baby Jesus giggles happily as soft starlight fills the whole stable and Mother Mary thanks you with a warm smile!",
                            virtueAwarded = "Joyful Singer"
                        ),
                        StoryChoice(
                            label = "Share a warm woolen blanket with the little lamb beside the manger",
                            response = "Saint Joseph nods gratefully and the little lamb curls up snuggly while everyone feels cozy and loved!",
                            virtueAwarded = "Kind Welcomer"
                        )
                    )
                ),
                StoryScene(
                    heading = "Carrying Christmas Kindness All Year",
                    narration = "Holy Mother Mary gently waves goodbye as the shepherds skip home singing. Every time we welcome a new friend or share a gentle hug, the light of Bethlehem shines right inside our hearts!",
                    speakerNote = "Saint Juan Diego beams: 'Christmas love isn't just one night—it glows every single day!'"
                )
            ),
            familyDiscussionQuestion = "What is one simple, loving gift (like a hug, song, or helping hand) you can give someone in your family today?"
        ),
        InteractiveKidsStory(
            id = "kids_david_harp",
            title = "Young David & the Gentle Harp",
            subtitle = "How brave kindness and sweet music calmed a worried king",
            ageTag = "Ages 5–11",
            virtueFocus = "Courage & Music",
            scriptureOrSaintRef = "1 Samuel 16 • Psalm 23",
            scenes = listOf(
                StoryScene(
                    heading = "Singing Psalms Beneath the Olive Trees",
                    narration = "Out in the breezy hills, young shepherd David protected his fluffy sheep and played cheerful songs on his wooden harp—writing Psalm 23: 'The Lord is my shepherd!'",
                    speakerNote = "Mateo strums an air-harp: 'Even the little lambs loved listening to David's peaceful tunes!'"
                ),
                StoryScene(
                    heading = "Helping a Sad & Grumpy King",
                    narration = "One day King Saul felt very gloomy and worried inside his big stone palace. David was invited to visit with his harp. How should David encourage the worried king?",
                    speakerNote = "Archangel Raphael whispers: 'Gentle music and patience can soothe even the heaviest heart!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Play a calm, grateful melody thanking God for peace",
                            response = "Soft golden notes float through the hall! King Saul takes a deep breath and smiles for the first time all week!",
                            virtueAwarded = "Peaceful Musician"
                        ),
                        StoryChoice(
                            label = "Tell a cheerful story about God caring for every little sheep",
                            response = "King Saul laughs softly and remembers that God never forgets anyone—even when days feel heavy!",
                            virtueAwarded = "Brave Encourager"
                        )
                    )
                ),
                StoryScene(
                    heading = "Small Hearts Can Shine Big Courage",
                    narration = "Even though David was the youngest brother in his family, God saw his kind, honest heart. You are never too young to bring peace, courage, and music into the world!",
                    speakerNote = "Saint Juan Diego cheers: 'God looks right at the goodness inside your heart!'"
                )
            ),
            familyDiscussionQuestion = "What song or happy memory helps you feel calm and brave when you are worried?"
        ),
        InteractiveKidsStory(
            id = "kids_daniel_lions",
            title = "Daniel & the Sleepy Gentle Lions",
            subtitle = "An angel's visit turns a scary den into a cozy slumber party",
            ageTag = "Ages 5–11",
            virtueFocus = "Trust & Honesty",
            scriptureOrSaintRef = "Daniel 6",
            scenes = listOf(
                StoryScene(
                    heading = "Praying With an Open Window",
                    narration = "Daniel loved saying thank-you prayers to God three times every single day by his sunny window. Even when unfair people tried to stop him, Daniel stayed honest, gentle, and respectful.",
                    speakerNote = "Guardian Angel Paz says: 'Being faithful and polite at the same time is real bravery!'"
                ),
                StoryScene(
                    heading = "A Shining Angel Visits the Lions",
                    narration = "When Daniel was placed in the lions' den overnight, big golden lions padded closer—then suddenly a bright angel stepped right between them! The lions yawned wide and became as gentle as giant house cats! What should Daniel do?",
                    speakerNote = "Amara giggles: 'Look at that fluffy mane—the lion looks ready for a nap!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Thank God together with the shining angel in quiet peace",
                            response = "The lions purr like thunderclouds and curl up right beside Daniel as cozy furry pillows until sunrise!",
                            virtueAwarded = "Peaceful Trust"
                        ),
                        StoryChoice(
                            label = "Speak kindly to the lions and promise to help care for them",
                            response = "The biggest lion blinks happily and rests his chin gently on his paws while the angel glows like starlight!",
                            virtueAwarded = "Gentle Heart"
                        )
                    )
                ),
                StoryScene(
                    heading = "Morning Sunshine & Friendship",
                    narration = "At sunrise the king ran to the den and cheered with joy when Daniel waved back unharmed! Honest hearts and quiet trust in God are stronger than any fear.",
                    speakerNote = "Saint Juan Diego smiles: 'Your Guardian Angel is always cheering for you to do what is right!'"
                )
            ),
            familyDiscussionQuestion = "When is a moment when telling the truth or being kind felt a little hard, and how did you stay brave?"
        ),
        InteractiveKidsStory(
            id = "kids_francis_birds",
            title = "St. Francis & the Chorus of Little Birds",
            subtitle = "Listening to sparrows, doves, and flowers praise the Creator",
            ageTag = "Ages 4–10",
            virtueFocus = "Nature Gratitude",
            scriptureOrSaintRef = "Assisi • c. 1220",
            scenes = listOf(
                StoryScene(
                    heading = "A Meadow Full of Fluttering Wings",
                    narration = "Saint Juan Diego leads Maya and Amara down a sunlit Italian path where gentle Saint Francis spots hundreds of robins, swallows, and doves fluttering in the olive trees!",
                    speakerNote = "Maya whispers: 'Look! Not a single bird flew away when Saint Francis smiled at them!'"
                ),
                StoryScene(
                    heading = "Sister Birds' Thank-You Song",
                    narration = "Saint Francis greets them warmly: 'My dear little Sister Birds! God dressed you in bright feathers, gave you clean mountain streams, and taught you to dance on the wind!' How should we join in?",
                    speakerNote = "Lumi the Cherub flutters beside a robin: 'Every creature has its own happy thank-you song!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Scatter seeds and fresh water gently for the backyard birds",
                            response = "Dozens of cheerful songbirds hop closer, chirp a joyful chorus, and flap their wings like a rainbow cloud!",
                            virtueAwarded = "Creation Friend"
                        ),
                        StoryChoice(
                            label = "Clap along to Brother Sun and Sister Water with Saint Francis",
                            response = "The swallows swoop in happy circles across the blue sky as Saint Francis laughs with pure joy!",
                            virtueAwarded = "Joyful Steward"
                        )
                    )
                ),
                StoryScene(
                    heading = "Being Kind to Every Creature",
                    narration = "Saint Francis blessed the little birds before they soared upward in four joyful flocks. Taking care of pets, trees, bees, and rivers is a beautiful way to love God every day!",
                    speakerNote = "Saint Juan Diego smiles: 'Let's always leave nature even cleaner and happier than we found it!'"
                )
            ),
            familyDiscussionQuestion = "What birds, insects, or animals live near your home, and how can we be good neighbors to them?"
        ),
        InteractiveKidsStory(
            id = "kids_st_nicholas_gold",
            title = "Saint Nicholas & the Secret Gift of Kindness",
            subtitle = "How quiet generosity inspired joyful giving around the world",
            ageTag = "Ages 5–11",
            virtueFocus = "Secret Generosity",
            scriptureOrSaintRef = "Myra • 4th Century",
            scenes = listOf(
                StoryScene(
                    heading = "Hearing About a Neighbor in Need",
                    narration = "Long ago in the sunny seaside town of Myra, kindly Bishop Nicholas learned that a loving father and his three daughters had no money for food or warm winter coats.",
                    speakerNote = "Mateo asks: 'How can Nicholas help them without making them feel embarrassed?'"
                ),
                StoryScene(
                    heading = "Tiptoeing Beneath the Starlight",
                    narration = "Under the sparkling stars, Nicholas wrapped shiny gold coins in soft cloth and approached the family's open window where wool stockings were drying by the hearth. What should Nicholas do?",
                    speakerNote = "Archangel Gabriel winks: 'Secret kindness makes heaven's angels smile extra wide!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Toss the gift bag softly through the window and tiptoe away smiling",
                            response = "Clink-jingle! Right into a cozy stocking! In the morning the family dances with happy tears of gratitude!",
                            virtueAwarded = "Secret Giver"
                        ),
                        StoryChoice(
                            label = "Leave warm oranges and sweet bread on the doorstep with a blessing",
                            response = "Sweet citrus fragrance greets the family at sunrise—reminding them that loving neighbors care deeply!",
                            virtueAwarded = "Thoughtful Helper"
                        )
                    )
                ),
                StoryScene(
                    heading = "The True Joy of Giving",
                    narration = "Saint Nicholas showed the whole world that giving quietly—just to make someone else happy, without asking for applause—is the brightest magic of all!",
                    speakerNote = "Saint Juan Diego cheers: 'Try doing one secret kindness at home today—like tidying up without being asked!'"
                )
            ),
            familyDiscussionQuestion = "What secret act of kindness could you surprise a parent, sibling, or friend with this week?"
        ),
        InteractiveKidsStory(
            id = "kids_st_martin_cloak",
            title = "Saint Martin Shares His Warm Cloak",
            subtitle = "Cutting a cozy cape in half on a snowy winter road",
            ageTag = "Ages 4–10",
            virtueFocus = "Sharing & Compassion",
            scriptureOrSaintRef = "Amiens • 4th Century",
            scenes = listOf(
                StoryScene(
                    heading = "A Frosty Winter Breeze",
                    narration = "Snowflakes drifted gently down as young Martin rode past the stone city gate wearing a thick red wool cloak. By the archway sat a shivering neighbor with no winter coat.",
                    speakerNote = "Amara hugs her shoulders: 'Brrr! That poor traveler looks so cold—someone needs to help him!'"
                ),
                StoryScene(
                    heading = "Sharing What We Have",
                    narration = "Martin had no coins in his pocket—only his own warm red cloak! What loving choice can Martin make right now?",
                    speakerNote = "Guardian Angel Paz smiles brightly: 'Sharing half of what we have doubles the warmth in both hearts!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Divide the warm cloak cleanly in two and wrap half around the neighbor",
                            response = "The shivering neighbor beams with relief and warmth! Martin rides on wearing half a cloak, feeling warmer inside than ever before!",
                            virtueAwarded = "Generous Sharer"
                        ),
                        StoryChoice(
                            label = "Pause to check on the neighbor and invite him toward the warm hearth",
                            response = "Kind words plus a warm red cloak turn a freezing afternoon into a joyful friendship!",
                            virtueAwarded = "Compassionate Friend"
                        )
                    )
                ),
                StoryScene(
                    heading = "Jesus's Smile in a Dream",
                    narration = "That very night Martin dreamed of smiling angels and Jesus Himself wearing the half-cloak Martin had shared—reminding us that every time we help someone in need, we love Jesus too!",
                    speakerNote = "Saint Juan Diego smiles: 'Sharing a snack, a toy, or a jacket shines like pure gold in heaven!'"
                )
            ),
            familyDiscussionQuestion = "Are there toys, books, or warm clothes we have outgrown that we could donate to help another family?"
        )
    )

    val extraKidsStoriesEs: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_baby_jesus_angels",
            title = "El Niño Jesús y los Ángeles Cantores",
            subtitle = "Aria la Serafín y los pastores dan la bienvenida al Príncipe de Paz",
            ageTag = "4–10 años",
            virtueFocus = "Alegría y Acogida",
            scriptureOrSaintRef = "Lucas 2:1–20",
            scenes = listOf(
                StoryScene(
                    heading = "Un Coro Luminoso Sobre Belén",
                    narration = "San Juan Diego susurra alegre: '¡Mira el cielo lleno de estrellas! Aria la Serafín y cientos de Querubines cantan sobre las colinas verdes donde pastores amables descansan junto al fuego!'",
                    speakerNote = "Aria la Serafín agita sus seis alas brillantes: '¡Gloria a Dios en el cielo y paz a todas las familias de la Tierra!'"
                ),
                StoryScene(
                    heading = "Entrando Despacito al Pesebre",
                    narration = "Maya, Mateo y los pastores siguen la estrella dorada hasta un pesebre tibiecito donde el Niño Jesús sonríe en brazos de la Virgen María. ¿Qué lindo regalo podemos ofrecerle?",
                    speakerNote = "Lumi el Querubín sonríe: '¡No necesitas oro para dar un regalo maravilloso!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Cantar una dulce canción de cuna con Aria la Serafín",
                            response = "¡El Niño Jesús sonríe feliz mientras una luz suave llena el pesebre y la Virgen María te agradece con ternura!",
                            virtueAwarded = "Cantor Alegre"
                        ),
                        StoryChoice(
                            label = "Compartir una mantita tibia con el corderito junto al pesebre",
                            response = "¡San José sonríe agradecido y el corderito se acurruca calientito sintiendo el cariño de todos!",
                            virtueAwarded = "Corazón Acogedor"
                        )
                    )
                ),
                StoryScene(
                    heading = "Llevar la Luz de Belén Todo el Año",
                    narration = "Cada vez que recibimos con cariño a un nuevo amigo o regalamos un abrazo sincero, la alegría de Belén vuelve a brillar en nuestro corazón.",
                    speakerNote = "San Juan Diego celebra: '¡El amor de Navidad brilla todos los días del año!'"
                )
            ),
            familyDiscussionQuestion = "¿Qué regalo sencillo y lleno de cariño (como un abrazo, canción o ayuda) puedes dar hoy en casa?"
        ),
        InteractiveKidsStory(
            id = "kids_david_harp",
            title = "El Joven David y el Arpa Dulce",
            subtitle = "Cómo la música amable y la valentía alegraron a un rey triste",
            ageTag = "5–11 años",
            virtueFocus = "Valentía y Música",
            scriptureOrSaintRef = "1 Samuel 16 • Salmo 23",
            scenes = listOf(
                StoryScene(
                    heading = "Cantando Salmos Bajo los Olivos",
                    narration = "En las colinas soleadas, el joven pastor David cuidaba con cariño sus ovejas y tocaba melodías alegres en su arpa de madera, cantando el Salmo 23: '¡El Señor es mi pastor!'",
                    speakerNote = "Mateo sonríe: '¡Hasta las ovejitas disfrutaban escuchar las canciones tranquilas de David!'"
                ),
                StoryScene(
                    heading = "Consolando a un Rey Preocupado",
                    narration = "Un día el rey Saúl se sentía muy triste y nervioso en su palacio. Invitaron a David con su arpa. ¿Cómo debería animar David al rey?",
                    speakerNote = "El Arcángel Rafael susurra: '¡La música serena y la paciencia calman el corazón cansado!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Tocar una melodía suave dando gracias a Dios por la paz",
                            response = "¡Notas doradas llenan el salón! El rey Saúl respira profundo y sonríe por primera vez en toda la semana.",
                            virtueAwarded = "Músico de Paz"
                        ),
                        StoryChoice(
                            label = "Contar cómo Dios cuida con ternura a cada pequeña oveja",
                            response = "¡El rey Saúl se alegra y recuerda que Dios nunca olvida a ninguno de sus hijos!",
                            virtueAwarded = "Amigo Valiente"
                        )
                    )
                ),
                StoryScene(
                    heading = "Corazones Pequeños Con Gran Valor",
                    narration = "Aunque David era el hermano menor de su casa, Dios vio su corazón bueno y honesto. ¡Nunca eres demasiado pequeño para llevar paz y alegría al mundo!",
                    speakerNote = "San Juan Diego aplaude: '¡Dios mira la bondad hermosa dentro de tu corazón!'"
                )
            ),
            familyDiscussionQuestion = "¿Qué canción o recuerdo bonito te ayuda a sentir calma y valentía cuando estás preocupado?"
        ),
        InteractiveKidsStory(
            id = "kids_daniel_lions",
            title = "Daniel y los Leones Dormilones",
            subtitle = "Un ángel luminoso convierte el miedo en paz tranquila",
            ageTag = "5–11 años",
            virtueFocus = "Confianza y Honestidad",
            scriptureOrSaintRef = "Daniel 6",
            scenes = listOf(
                StoryScene(
                    heading = "Orando Junto a la Ventana Soleada",
                    narration = "A Daniel le encantaba dar gracias a Dios tres veces cada día junto a su ventana. Incluso cuando personas injustas quisieron detenerlo, Daniel siguió siendo honesto y respetuoso.",
                    speakerNote = "El Ángel de la Guarda Paz dice: '¡Ser fiel y amable al mismo tiempo es verdadera valentía!'"
                ),
                StoryScene(
                    heading = "Un Ángel Visita a los Leones",
                    narration = "Durante la noche en el foso, un ángel brillante apareció entre los grandes leones dorados, ¡y los leones bostezaron con sueño como gatitos gigantes! ¿Qué debe hacer Daniel?",
                    speakerNote = "Amara sonríe: '¡Mira qué melena tan esponjosa, ese león solo quiere dormir la siesta!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Dar gracias a Dios junto al ángel con serena confianza",
                            response = "¡Los leones ronronean suavemente y se acuestan tranquilos junto a Daniel hasta que sale el sol!",
                            virtueAwarded = "Confianza Serena"
                        ),
                        StoryChoice(
                            label = "Hablar con dulzura a los leones respetando a cada criatura",
                            response = "¡El león más grande parpadea contento y apoya su carita en sus patas mientras brilla el ángel!",
                            virtueAwarded = "Corazón Tierno"
                        )
                    )
                ),
                StoryScene(
                    heading = "Amanecer de Alegría",
                    narration = "Al amanecer el rey corrió y celebró con alegría al ver a Daniel sano y salvo. ¡La verdad y la confianza en Dios son más fuertes que cualquier temor!",
                    speakerNote = "San Juan Diego sonríe: '¡Tu Ángel de la Guarda siempre te acompaña cuando eliges el bien!'"
                )
            ),
            familyDiscussionQuestion = "¿Recuerdas alguna vez en que decir la verdad o ser amable costó un poquito y fuiste valiente?"
        ),
        InteractiveKidsStory(
            id = "kids_francis_birds",
            title = "San Francisco y el Coro de Pajaritos",
            subtitle = "Escuchando a las aves y flores dar gracias al Creador",
            ageTag = "4–10 años",
            virtueFocus = "Gratitud por la Naturaleza",
            scriptureOrSaintRef = "Asís • c. 1220",
            scenes = listOf(
                StoryScene(
                    heading = "Un Prado Lleno de Alas Alegres",
                    narration = "San Juan Diego lleva a Maya y Amara por un camino soleado en Italia donde el bondadoso San Francisco ve cientos de golondrinas, palomas y gorriones cantando en los olivos.",
                    speakerNote = "Maya susurra: '¡Mira! Ningún pajarito se asustó cuando San Francisco les sonrió.'"
                ),
                StoryScene(
                    heading = "El Canto de las Hermanas Aves",
                    narration = "San Francisco les dice con ternura: '¡Queridas Hermanas Aves! Dios les regaló plumas de colores, arroyos claros y el viento para volar.' ¿Cómo participamos en su fiesta?",
                    speakerNote = "Lumi el Querubín revolotea feliz: '¡Cada criatura tiene su propia canción de gracias!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Compartir semillitas y agua fresca para las aves del jardín",
                            response = "¡Decenas de pajaritos se acercan cantando a coro y pintan el cielo como una nube alegre!",
                            virtueAwarded = "Amigo de la Creación"
                        ),
                        StoryChoice(
                            label = "Aplaudir alegres dando gracias por el Hermano Sol y la Hermana Agua",
                            response = "¡Las golondrinas dibujan círculos felices en el cielo azul mientras San Francisco ríe de alegría!",
                            virtueAwarded = "Guardián Alegre"
                        )
                    )
                ),
                StoryScene(
                    heading = "Cuidar a Cada Criatura",
                    narration = "Cuidar a las mascotas, árboles, abejas y ríos es una forma preciosa de agradecer a Dios todos los días.",
                    speakerNote = "San Juan Diego dice: '¡Dejemos siempre la naturaleza más limpia y feliz de como la encontramos!'"
                )
            ),
            familyDiscussionQuestion = "¿Qué aves, insectos o animalitos viven cerca de tu casa y cómo podemos cuidarlos?"
        ),
        InteractiveKidsStory(
            id = "kids_st_nicholas_gold",
            title = "San Nicolás y los Regalos Secretos",
            subtitle = "Cómo la generosidad silenciosa alegró a todo el mundo",
            ageTag = "5–11 años",
            virtueFocus = "Generosidad Secreta",
            scriptureOrSaintRef = "Mira • Siglo IV",
            scenes = listOf(
                StoryScene(
                    heading = "Ayudando a una Familia Vecina",
                    narration = "Hace mucho tiempo junto al mar, el amable obispo San Nicolás supo que un papá trabajador y sus tres hijas necesitaban comida y abrigos calientitos para el invierno.",
                    speakerNote = "Mateo pregunta: '¿Cómo puede ayudarlos Nicolás sin hacerlos sentir apenados?'"
                ),
                StoryScene(
                    heading = "Caminando de Puntitas Bajo las Estrellas",
                    narration = "Bajo la luz de las estrellas, Nicolás envolvió monedas doradas en tela suave cerca de la ventana donde se secaban unas medias de lana. ¿Qué debería hacer?",
                    speakerNote = "El Arcángel Gabriel guiña un ojo: '¡Las bondades en secreto hacen sonreír muchísimo al cielo!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Dejar el regalito suavemente por la ventana e irse sonriendo en silencio",
                            response = "¡Tintín! Cayó justo en la media tibia. ¡Al amanecer la familia bailó de alegría dando gracias!",
                            virtueAwarded = "Regalador Secreto"
                        ),
                        StoryChoice(
                            label = "Dejar naranjas dulces y pan calientito en la puerta con una bendición",
                            response = "¡Un aroma delicioso despertó a la familia recordándoles que siempre hay vecinos amorosos!",
                            virtueAwarded = "Ayudante Generoso"
                        )
                    )
                ),
                StoryScene(
                    heading = "La Alegría de Dar Sin Presumir",
                    narration = "San Nicolás enseñó al mundo entero que dar en silencio—solo por ver feliz a otro—es la magia más hermosa del corazón.",
                    speakerNote = "San Juan Diego propone: '¡Intenta hacer hoy una ayuda secreta en casa, como ordenar sin que te lo pidan!'"
                )
            ),
            familyDiscussionQuestion = "¿Con qué pequeño detalle secreto podrías sorprender esta semana a alguien de tu familia?"
        ),
        InteractiveKidsStory(
            id = "kids_st_martin_cloak",
            title = "San Martín Comparte Su Capa Calientita",
            subtitle = "Dividiendo un abrigo en dos en un día nevado de invierno",
            ageTag = "4–10 años",
            virtueFocus = "Compartir y Compasión",
            scriptureOrSaintRef = "Amiens • Siglo IV",
            scenes = listOf(
                StoryScene(
                    heading = "Una Tarde Muy Fría de Invierno",
                    narration = "Caían suaves copos de nieve cuando el joven Martín cruzó la puerta de la ciudad con su gruesa capa roja de lana. Junto al muro había un vecino temblando sin abrigo.",
                    speakerNote = "Amara se abraza los hombros: '¡Brrr! Ese amigo tiene mucho frío, ¡ayudémoslo!'"
                ),
                StoryScene(
                    heading = "Compartir lo Que Tenemos",
                    narration = "Martín no tenía monedas en el bolsillo, ¡solo su propia capa roja! ¿Qué decisión llena de amor puede tomar ahora mismo?",
                    speakerNote = "El Ángel de la Guarda Paz sonríe: '¡Compartir la mitad multiplica el calor en dos corazones!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Dividir la capa en dos partes y abrigar con cariño al vecino",
                            response = "¡El vecino sonríe aliviado y calientito, y Martín siente en su corazón más calor que nunca!",
                            virtueAwarded = "Amigo Generoso"
                        ),
                        StoryChoice(
                            label = "Acompañar con palabras amables al vecino hacia un lugar seguro y cálido",
                            response = "¡Palabras tiernas y una capa compartida convirtieron un día helado en una gran amistad!",
                            virtueAwarded = "Corazón Compasivo"
                        )
                    )
                ),
                StoryScene(
                    heading = "La Sonrisa de Jesús",
                    narration = "Esa noche Martín soñó con Jesús sonriendo envuelto en la mitad de su capa, recordándonos que cada vez que ayudamos a quien pasa necesidad, ¡amamos directamente a Jesús!",
                    speakerNote = "San Juan Diego sonríe: '¡Compartir un juguete, fruta o abrigo brilla como oro puro en el cielo!'"
                )
            ),
            familyDiscussionQuestion = "¿Hay juguetes, libros o ropa calientita que ya no usemos y podamos regalar a otra familia?"
        )
    )
}
