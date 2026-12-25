package com.example.data.offline

import com.example.data.model.CanonizationStatus
import com.example.data.model.CompendiumSaint
import com.example.data.model.SaintCategory

/**
 * Rich, multi-chapter offline biographical chronicle for every Saint, Martyr,
 * Beatified, and Venerable in the Compendium. Includes vivid historical context,
 * pivotal trials, a living dialogue moment (which triggers multi-character voice
 * switching during narration), virtues, Scripture anchor, and closing prayer.
 */
data class DeepSaintChronicle(
    val earlyLifeEn: String,
    val earlyLifeEs: String,
    val ministryAndTrialsEn: String,
    val ministryAndTrialsEs: String,
    val dialogueMomentEn: String,
    val dialogueMomentEs: String,
    val legacyAndVirtuesEn: String,
    val legacyAndVirtuesEs: String,
    val scriptureRef: String,
    val prayerEn: String,
    val prayerEs: String
) {
    fun fullNarration(saint: CompendiumSaint, feastDate: String, isEs: Boolean): String {
        return if (isEs) {
            "${saint.nameEs}, ${saint.titleEs}, memoria el $feastDate. " +
                "${saint.bioEs} " +
                "$earlyLifeEs " +
                "$ministryAndTrialsEs " +
                "$dialogueMomentEs " +
                "$legacyAndVirtuesEs " +
                "Oración: $prayerEs"
        } else {
            "${saint.nameEn}, ${saint.titleEn}, feast day $feastDate. " +
                "${saint.bioEn} " +
                "$earlyLifeEn " +
                "$ministryAndTrialsEn " +
                "$dialogueMomentEn " +
                "$legacyAndVirtuesEn " +
                "Closing prayer: $prayerEn"
        }
    }
}

object OfflineDeepSaintChronicles {

    fun chronicleFor(saint: CompendiumSaint): DeepSaintChronicle {
        val n = saint.nameEn.lowercase()
        return when {
            "francis of assisi" in n -> francisOfAssisi
            "thérèse" in n || "therese of lisieux" in n -> thereseOfLisieux
            "joan of arc" in n -> joanOfArc
            "augustine of hippo" in n -> augustineOfHippo
            "thomas aquinas" in n -> thomasAquinas
            "juan diego" in n -> juanDiego
            "maximilian kolbe" in n -> maximilianKolbe
            "josephine bakhita" in n -> josephineBakhita
            "patrick" in n && "ireland" in saint.eraPlaceEn.lowercase() -> saintPatrick
            "clare of assisi" in n -> clareOfAssisi
            "teresa of ávila" in n || "teresa of avila" in n -> teresaOfAvila
            "catherine of siena" in n -> catherineOfSiena
            "padre pio" in n || "pio of pietrelcina" in n -> padrePio
            "mother teresa" in n || "teresa of calcutta" in n -> motherTeresa
            "oscar romero" in n || "óscar romero" in n -> oscarRomero
            "martin de porres" in n -> martinDePorres
            "hildegard" in n -> hildegardOfBingen
            "faustina" in n -> faustinaKowalska
            "bernadette" in n -> bernadetteSoubirous
            "kateri tekakwitha" in n -> kateriTekakwitha
            "stephen" in n && saint.isMartyr && saint.yearDied in 1..60 -> saintStephen
            "perpetua" in n || "felicity" in n -> perpetuaAndFelicity
            "peter" in n && "apostle" in saint.titleEn.lowercase() -> saintPeter
            "paul" in n && "apostle" in saint.titleEn.lowercase() -> saintPaul
            else -> buildDeepChronicleFor(saint)
        }
    }

    private val francisOfAssisi = DeepSaintChronicle(
        earlyLifeEn = "Born Giovanni di Pietro di Bernardone around 1181 in the hilltop town of Assisi, Italy, Francis grew up as the joyful, extravagant son of a prosperous silk merchant. He dreamed of becoming a famous knight, riding into battle against neighboring Perugia in gleaming armor. Yet defeat, a harsh year in a damp dungeon, and a long fever shattered his illusions of worldly glory and opened his eyes to the quiet ache of the poor outside his father's grand house.",
        earlyLifeEs = "Nacido como Giovanni di Pietro di Bernardone hacia 1181 en Asís, Italia, Francisco creció como el hijo alegre de un próspero comerciante de sedas. Soñaba con ser caballero glorioso, pero un año como prisionero de guerra y una larga enfermedad transformaron su corazón y le abrieron los ojos al dolor de los más pobres.",
        ministryAndTrialsEn = "One morning along the Umbrian road, Francis overcame his deepest fear and leaped from his horse to embrace a man suffering from leprosy, pressing a coin into his hand and kissing his cheek. Soon after, while praying inside the crumbling stone chapel of San Damiano, he heard Christ speak from the painted wooden cross. Francis renounced his inheritance before the bishop, rebuilt three chapels stone by stone, walked unarmed across battle lines in Egypt to seek peace with Sultan al-Kamil, and composed the Canticle of the Creatures even while losing his eyesight.",
        ministryAndTrialsEs = "Una mañana en el camino de Umbría, Francisco venció su mayor temor, bajó del caballo y abrazó con ternura a un leproso. Poco después, orando en la capilla derruida de San Damián, escuchó la voz de Cristo desde la cruz. Renunció a sus riquezas, reconstruyó iglesias piedra a piedra, viajó desarmado a Egipto para buscar la paz con el sultán al-Kamil y compuso el Cántico de las Criaturas casi ciego.",
        dialogueMomentEn = "In the quiet chapel of San Damiano, Jesus spoke tenderly from the cross: \"Francis, go and repair my house, which as you can see is falling into ruin.\" Francis knelt among the dust and answered, \"Lord, what do you want me to do? Everything I have belongs to you, and every bird, wolf, and poor neighbor is now my brother and sister.\"",
        dialogueMomentEs = "En la capilla silenciosa de San Damián, Jesús habló con ternura desde la cruz: «Francisco, ve y repara mi casa que, como ves, amenaza ruina». Francisco se arrodilló entre el polvo y respondió: «Señor, ¿qué quieres que haga? Todo lo que tengo te pertenece, y cada ave, lobo y pobre será mi hermano».",
        legacyAndVirtuesEn = "Francis founded the Order of Friars Minor, inspired St. Clare's Poor Clares, and created the very first living Christmas Nativity scene at Greccio in 1223 so ordinary villagers could feel the humility of Bethlehem. His radical tenderness toward creation, peacemaking across religious divides, and joyful poverty still guide millions.",
        legacyAndVirtuesEs = "Francisco fundó los Frailes Menores, inspiró a Santa Clara y creó el primer pesebre viviente de Navidad en Greccio en 1223. Su amor por la naturaleza, la paz entre pueblos y la alegría en la sencillez siguen inspirando al mundo entero.",
        scriptureRef = "Matthew 6:26–29 • Psalm 148",
        prayerEn = "Lord, make us instruments of your peace; where there is hatred, let us sow love, and help us cherish every creature and neighbor with St. Francis's gentle joy. Amen.",
        prayerEs = "Señor, haznos instrumentos de tu paz; donde haya odio sembremos amor, y ayúdanos a cuidar toda la creación con la alegría de San Francisco. Amén."
    )

    private val thereseOfLisieux = DeepSaintChronicle(
        earlyLifeEn = "Born Marie-Françoise-Thérèse Martin in Alençon, France in 1873, Thérèse was the youngest of five surviving daughters of Saints Louis and Zélie Martin. Losing her mother at age four left her deeply sensitive and prone to tears, until a mysterious Christmas grace at age thirteen filled her with extraordinary inner strength and compassion for others.",
        earlyLifeEs = "Nacida en Alençon, Francia en 1873, Teresa fue la menor de las hijas de los santos Luis y Celia Martin. Tras perder a su madre a los cuatro años, sufrió una profunda sensibilidad hasta que una gracia navideña a los trece años la llenó de fortaleza interior y amor por los demás.",
        ministryAndTrialsEn = "Longing to give her whole life to love, she traveled all the way to Rome at age fifteen to ask Pope Leo XIII directly for permission to enter the Carmelite monastery of Lisieux. Inside the quiet cloister, she endured freezing winters, misunderstandings, tuberculosis, and a dark eighteen-month night of faith—yet she never stopped smiling at difficult sisters, quietly folding forgotten cloaks, and writing letters of encouragement to missionaries across the world.",
        ministryAndTrialsEs = "Con apenas quince años viajó hasta Roma para pedir al Papa León XIII permiso para entrar al Carmelo de Lisieux. Dentro del monasterio soportó inviernos helados, incomprensiones, tuberculosis y una oscura noche de fe, pero nunca dejó de sonreír, servir en silencio y escribir cartas a misioneros en tierras lejanas.",
        dialogueMomentEn = "Sitting beside a sister who wondered how ordinary people could ever reach heaven, Thérèse whispered: \"I cannot perform great deeds, so I found the Little Way—an elevator straight into the arms of Jesus.\" Jesus answered in her heart, \"I do not ask for grand monuments, little flower; pick up a single pin out of pure love, and it becomes a treasure in heaven.\"",
        dialogueMomentEs = "Junto a una hermana que se preguntaba cómo alcanzar el cielo sin grandes hazañas, Teresa susurró: «No puedo hacer obras gigantes, así que encontré el Caminito: un ascensor directo a los brazos de Jesús». Jesús respondió en su corazón: «No pido monumentos, florecita; recoge un alfiler por puro amor y será un tesoro eterno».",
        legacyAndVirtuesEn = "Her posthumous autobiography, Story of a Soul, became one of the most beloved spiritual books in history, earning her the rare title Doctor of the Church in 1997. She teaches that holiness belongs to parents, children, workers, and anyone who turns tiny daily chores into quiet gifts of love.",
        legacyAndVirtuesEs = "Su autobiografía Historia de un Alma se convirtió en uno de los libros espirituales más amados de la historia, y en 1997 fue proclamada Doctora de la Iglesia. Enseña que la santidad consiste en hacer lo ordinario con amor extraordinario.",
        scriptureRef = "Matthew 18:3–4 • 1 Corinthians 13:4–7",
        prayerEn = "Sweet Jesus, teach us St. Thérèse's Little Way of trust, so every small act of patience and kindness today blooms like a rose of love. Amen.",
        prayerEs = "Dulce Jesús, enséñanos el Caminito de confianza de Santa Teresita, para que cada pequeño gesto de paciencia florezca hoy como una rosa de amor. Amén."
    )

    private val joanOfArc = DeepSaintChronicle(
        earlyLifeEn = "Born around 1412 in the rural village of Domrémy in northeastern France during the devastation of the Hundred Years' War, Joan was a devout peasant girl who could neither read nor write. She tended her family's sheep, spun wool beside her mother Isabelle, and loved hearing the village church bells ring across the meadows.",
        earlyLifeEs = "Nacida hacia 1412 en la aldea de Domrémy durante la Guerra de los Cien Años, Juana era una joven campesina que no sabía leer ni escribir. Cuidaba las ovejas de su familia, hilaba lana junto a su madre y amaba el sonido de las campanas parroquiales.",
        ministryAndTrialsEn = "Beginning at age thirteen, she experienced radiant visions of Archangel Michael, St. Margaret, and St. Catherine calling her to lift the siege of Orléans and bring peace to her suffering homeland. Dressed in white armor and carrying a banner bearing the names of Jesus and Mary rather than striking anyone with a sword, the seventeen-year-old inspired exhausted soldiers to liberate Orléans in just nine days. Later betrayed and placed on a grueling political trial in Rouen without a single lawyer, she answered sixty trained theologians with astonishing clarity and courage before dying a martyr at nineteen.",
        ministryAndTrialsEs = "Desde los trece años recibió visiones del Arcángel Miguel, Santa Margarita y Santa Catalina llamándola a socorrer a su pueblo herido. Con apenas diecisiete años, portando un estandarte con los nombres de Jesús y María y sin herir a nadie, animó la liberación de Orleans en nueve días. Traicionada y juzgada injustamente en Ruán sin abogado, respondió con valentía y lucidez antes de morir mártir a los diecinueve años.",
        dialogueMomentEn = "During her relentless courtroom trial, a judge tried to trap her by asking if she was in God's grace. St. Joan answered with calm radiance: \"If I am not, may God put me there; and if I am, may God keep me there!\" Archangel Michael had whispered to her heart: \"Daughter of God, walk forward without fear, for the King of Heaven walks beside you.\"",
        dialogueMomentEs = "Durante su duro juicio, un juez intentó tenderle una trampa preguntando si estaba en gracia de Dios. Santa Juana respondió con serenidad luminosa: «Si no lo estoy, que Dios me ponga en ella; y si lo estoy, que Dios me conserve en ella». El Arcángel Miguel había susurrado a su corazón: «Hija de Dios, camina sin miedo, pues el Rey del Cielo marcha contigo».",
        legacyAndVirtuesEn = "Twenty-five years after her death, a thorough Church retrial declared her completely innocent, and in 1920 she was canonized. Joan of Arc stands forever as a fearless witness to conscience, truthfulness, youthful courage, and fidelity to God under pressure.",
        legacyAndVirtuesEs = "Veinticinco años después fue declarada totalmente inocente y en 1920 canonizada. Santa Juana de Arco brilla para siempre como modelo de conciencia recta, verdad y valentía juvenil.",
        scriptureRef = "Joshua 1:9 • 1 Timothy 4:12",
        prayerEn = "Lord of Courage, give us St. Joan of Arc's clear conscience and fearless heart whenever we are called to stand up for truth and the vulnerable. Amen.",
        prayerEs = "Señor de la Fortaleza, danos la conciencia limpia y el corazón valiente de Santa Juana de Arco para defender siempre la verdad y la justicia. Amén."
    )

    private val augustineOfHippo = DeepSaintChronicle(
        earlyLifeEn = "Born in 354 in Tagaste in Roman North Africa (modern Algeria), Augustine was blessed with a brilliant mind and a fiercely praying Christian mother, St. Monica. For over a decade he wandered through ambition, pride, philosophical debates, and restless pleasures in Carthage, Rome, and Milan, searching everywhere for truth that could satisfy his aching soul.",
        earlyLifeEs = "Nacido en el año 354 en Tagaste, norte de África, Agustín poseía una mente brillante y una madre incansable en la oración, Santa Mónica. Durante años buscó sentido entre la fama, los debates filosóficos y los placeres de Cartago, Roma y Milán, sin hallar paz para su alma inquieta.",
        ministryAndTrialsEn = "Moved by the gentle preaching of St. Ambrose in Milan and his mother's patient tears, Augustine finally surrendered his pride in a quiet garden in 386 and was baptized at Easter 387. Returning to Africa, he became Bishop of Hippo for thirty-five years—preaching thousands of sermons, feeding the poor, defending the dignity of grace, and writing timeless masterpieces like Confessions and The City of God even as armies surrounded his city.",
        ministryAndTrialsEs = "Conmovido por la predicación de San Ambrosio en Milán y las lágrimas fieles de su madre, Agustín entregó su corazón a Dios en un jardín en 386. Regresó a África y sirvió treinta y cinco años como Obispo de Hipona, escribiendo las Confesiones y La Ciudad de Dios mientras cuidaba a los pobres.",
        dialogueMomentEn = "Weeping beneath a fig tree in Milan over his past mistakes, Augustine heard a child's voice singing over the garden wall: \"Take up and read! Take up and read!\" Opening St. Paul's letter to the Romans, he prayed aloud: \"Late have I loved you, Beauty so ancient and so new! You have made us for yourself, O Lord, and our hearts are restless until they rest in you.\"",
        dialogueMomentEs = "Llorando bajo una higuera en Milán por sus errores pasados, Agustín escuchó una voz infantil cantando: «¡Toma y lee! ¡Toma y lee!». Al abrir la carta a los Romanos oró: «¡Tarde te amé, Hermosura tan antigua y tan nueva! Nos hiciste para ti, Señor, y nuestro corazón está inquieto hasta que descanse en ti».",
        legacyAndVirtuesEn = "Augustine proves that no past mistake, addiction, or season of doubt ever disqualifies a person from grace. His honest spiritual autobiography still comforts seekers, students, and anyone longing for a fresh start.",
        legacyAndVirtuesEs = "San Agustín demuestra que ningún error pasado ni temporada de duda nos aleja de la misericordia. Sus Confesiones siguen consolando a quienes buscan un nuevo comienzo.",
        scriptureRef = "Romans 13:13–14 • Psalm 51:10",
        prayerEn = "Merciful God, calm every restless corner of our hearts as you healed St. Augustine, and draw us home into your endless grace. Amen.",
        prayerEs = "Dios misericordioso, sosiega toda inquietud de nuestro corazón como sanaste a San Agustín, y llévanos a descansar en tu gracia. Amén."
    )

    private val thomasAquinas = DeepSaintChronicle(
        earlyLifeEn = "Born in 1225 in the castle of Roccasecca in southern Italy, Thomas was a quiet, towering young nobleman whose classmates nicknamed him the 'Dumb Ox' because he listened far more than he spoke. Choosing humble Dominican brotherhood over family wealth and prestige, he remained steadfast even when his own brothers locked him in a family tower for a full year to change his mind.",
        earlyLifeEs = "Nacido en 1225 en el castillo de Roccasecca, Italia, Tomás era un joven noble y silencioso a quien sus compañeros llamaban el 'Buey Mudo'. Eligió la humildad de los dominicos por encima de la riqueza, manteniéndose firme incluso cuando su familia lo encerró un año entero.",
        ministryAndTrialsEn = "Guided by St. Albert the Great in Cologne and Paris, Thomas harmonized faith and human reason with breathtaking clarity—teaching that scientific curiosity and sacred truth come from the very same Creator. He composed the monumental Summa Theologiae and the beloved Eucharistic hymns Pange Lingua and Tantum Ergo, always praying before a crucifix whenever a difficult question stumped him.",
        ministryAndTrialsEs = "Discípulo de San Alberto Magno en Colonia y París, Tomás armonizó la fe y la razón enseñando que toda verdad proviene de Dios. Escribió la Summa Theologiae e himnos eucarísticos inolvidables, rezando siempre ante el crucifijo ante cada duda.",
        dialogueMomentEn = "While kneeling quietly in a Naples chapel near the end of his life, Jesus spoke from the altar crucifix: \"You have written well of me, Thomas. What reward will you have?\" Thomas answered without hesitation, \"Nothing except you, Lord—only you!\"",
        dialogueMomentEs = "Arrodillado en una capilla de Nápoles al final de su vida, Jesús le habló desde el crucifijo: «Has escrito bien de mí, Tomás. ¿Qué recompensa deseas?». Tomás respondió sin dudar: «¡Nada sino a ti, Señor; solo a ti!».",
        legacyAndVirtuesEn = "Honored as the Angelic Doctor and patron of schools and universities, St. Thomas shows that deep intellect and childlike humility belong together—and that every honest question can lead us closer to love.",
        legacyAndVirtuesEs = "Honrado como el Doctor Angélico y patrono de las escuelas, Santo Tomás nos muestra que la inteligencia profunda y la humildad sencilla caminan siempre juntas.",
        scriptureRef = "Proverbs 2:6 • John 14:6",
        prayerEn = "Creator of Wisdom, grant us St. Thomas Aquinas's keen mind, humble heart, and reverence for truth in everything we learn. Amen.",
        prayerEs = "Creador de la Sabiduría, concédenos la mente clara, el corazón humilde y el amor a la verdad de Santo Tomás de Aquino. Amén."
    )

    private val juanDiego = DeepSaintChronicle(
        earlyLifeEn = "Born Cuauhtlatoatzin ('The Talking Eagle') in 1474 in Cuautitlán, Mexico, Juan Diego was a gentle Chichimeca farmer and weaver who lived modestly with his beloved wife María Lucía and later cared devotedly for his elderly uncle Juan Bernardino. After his baptism, he walked miles before dawn every Saturday and Sunday across frosty hills to learn the Gospel.",
        earlyLifeEs = "Nacido como Cuauhtlatoatzin ('Águila que Habla') en 1474 en Cuautitlán, México, Juan Diego era un campesino y tejedor humilde que cuidó con ternura a su esposa María Lucía y a su tío anciano Juan Bernardino. Caminaba kilómetros antes del alba para escuchar el Evangelio.",
        ministryAndTrialsEn = "In December 1531, while crossing Tepeyac Hill, radiant songbirds filled the winter air and Our Lady of Guadalupe appeared speaking his native Nahuatl tongue. When Bishop Zumárraga hesitated to believe a humble indigenous messenger—and when Juan Diego's uncle fell gravely ill—Juan Diego worried he was too small for such a mission. Yet Mary comforted him, healed his uncle, caused Castilian roses to bloom on frozen stones, and imprinted her loving image on his cactus-fiber tilma.",
        ministryAndTrialsEs = "En diciembre de 1531, al cruzar el cerro del Tepeyac, cantos celestiales llenaron la mañana y la Virgen de Guadalupe le habló en su lengua náhuatl. Aunque el obispo dudó al principio y su tío enfermó gravemente, María lo consoló, sanó a su tío, hizo brotar rosas en pleno invierno y dejó su imagen impresa en su humilde tilma.",
        dialogueMomentEn = "As Juan Diego hurried down the hill worried about his sick uncle, Holy Mother Mary greeted him gently: \"Listen, my littlest and dearest son: let nothing frighten or grieve your heart. Am I not here, who am your Mother? Are you not under my shadow and protection?\" Juan Diego bowed with tears of peace and whispered, \"My Lady, my little Maiden, I will carry your message of love to every heart.\"",
        dialogueMomentEs = "Mientras Juan Diego caminaba angustiado por su tío enfermo, la Virgen María lo saludó con ternura: «Escucha, hijo mío el más pequeño: no se turbe tu corazón. ¿No estoy yo aquí, que soy tu Madre? ¿No estás bajo mi sombra y resguardo?». Juan Diego inclinó su rostro con lágrimas de paz y susurró: «Señora mía, llevaré tu mensaje de amor a todos».",
        legacyAndVirtuesEn = "Juan Diego spent his remaining seventeen years welcoming pilgrims in a tiny hut beside the chapel of Tepeyac, praying and teaching peace between indigenous and Spanish peoples. He reminds us that God always honors the humble and every culture on Earth.",
        legacyAndVirtuesEs = "Juan Diego pasó sus últimos diecisiete años acogiendo peregrinos junto a la ermita del Tepeyac y sembrando reconciliación entre pueblos. Nos recuerda que Dios honra siempre a los humildes y a cada cultura.",
        scriptureRef = "Luke 1:48–52 • Revelation 12:1",
        prayerEn = "Loving Mother and Lord Jesus, like St. Juan Diego, give us gentle hearts that carry roses of mercy to every lonely neighbor. Amen.",
        prayerEs = "Madre amorosa y Señor Jesús, como a San Juan Diego, danos corazones humildes que lleven rosas de misericordia a cada prójimo. Amén."
    )

    private val maximilianKolbe = DeepSaintChronicle(
        earlyLifeEn = "Born Raymond Kolbe in Poland in 1894, Maximilian grew up in a devout weaver's family. As a boy of ten, he dreamed of Our Lady holding two crowns—a white crown of purity and a red crown of martyrdom—and boldly asked to receive both. Energetic, inventive, and joyful, he even designed early sketches of interplanetary rockets alongside his theology studies.",
        earlyLifeEs = "Nacido como Raimundo Kolbe en Polonia en 1894, Maximiliano creció en una humilde familia de tejedores. A los diez años soñó con la Virgen sosteniendo dos coronas—una blanca de pureza y una roja de martirio—y pidió con valentía recibir ambas.",
        ministryAndTrialsEn = "As a Franciscan priest, Maximilian built the 'City of the Immaculate' (Niepokalanów) in Poland and traveled to Nagasaki, Japan to share the Gospel with warmth and respect for local culture. When Nazi forces invaded Poland, he sheltered over two thousand refugees—including Jewish neighbors—until he was arrested and sent to Auschwitz. There he shared his meager crust of bread, heard secret confessions, and encouraged despairing prisoners not to lose their humanity.",
        ministryAndTrialsEs = "Como sacerdote franciscano fundó la Ciudad de la Inmaculada en Polonia y sirvió como misionero en Nagasaki, Japón. Durante la invasión nazi refugió a más de dos mil perseguidos—incluyendo vecinos judíos—hasta ser arrestado y enviado a Auschwitz, donde compartía su pan y consolaba a los prisioneros.",
        dialogueMomentEn = "When ten prisoners were selected for starvation in Auschwitz and Franciszek Gajowniczek cried out for his wife and children, Fr. Maximilian stepped calmly forward and spoke to the guard: \"I am a Catholic priest. Let me take his place; I am old, and he has a wife and children.\" Inside the dark starvation bunker, he led the dying men in singing hymns to Mary until peace filled the cell.",
        dialogueMomentEs = "Cuando diez prisioneros fueron condenados en Auschwitz y Franciszek Gajowniczek lloró por su esposa e hijos, el padre Maximiliano dio un paso al frente y dijo al guardia: «Soy sacerdote católico. Permíteme ocupar su lugar; él tiene esposa e hijos». En la celda oscura guió a sus compañeros cantando himnos hasta transformar el miedo en paz.",
        legacyAndVirtuesEn = "Franciszek Gajowniczek survived the war and lived to attend Maximilian's canonization in Rome in 1982 alongside his family. St. Maximilian Kolbe proved in the darkest hour of the twentieth century that hatred never creates—only love creates.",
        legacyAndVirtuesEs = "Franciszek Gajowniczek sobrevivió a la guerra y asistió con su familia a la canonización de San Maximiliano en 1982. Kolbe demostró en la hora más oscura que solo el amor construye y salva.",
        scriptureRef = "John 15:13 • Romans 12:21",
        prayerEn = "Lord Jesus, grant us St. Maximilian Kolbe's selfless love, so we may overcome darkness with compassion and stand beside those in danger. Amen.",
        prayerEs = "Señor Jesús, concédenos el amor generoso de San Maximiliano Kolbe para vencer toda oscuridad con misericordia y valentía. Amén."
    )

    private val josephineBakhita = DeepSaintChronicle(
        earlyLifeEn = "Born around 1869 in a happy, close-knit village in Darfur, Sudan, she was kidnapped at age seven by slave traffickers so cruelly that she forgot her original birth name; her captors bitterly named her 'Bakhita,' meaning 'Fortunate.' Bought and sold five times in brutal markets, she endured unimaginable physical scars and loneliness throughout her childhood.",
        earlyLifeEs = "Nacida hacia 1869 en una aldea alegre de Darfur, Sudán, fue secuestrada a los siete años por traficantes que la llamaron irónicamente 'Bakhita' ('Afortunada'). Vendida cinco veces, sufrió cicatrices dolorosas y una inmensa soledad durante toda su infancia.",
        ministryAndTrialsEn = "Eventually brought to Italy, Bakhita was entrusted to the kind Canossian Sisters in Venice, where for the first time she saw a crucifix and learned that the Master of the universe had suffered out of love for her. When her former owner tried to force her back into slavery, Bakhita bravely stood before an Italian court that declared her legally free in 1889. Choosing to remain with the Canossian Sisters, she served for fifty years in Schio as a joyful cook, seamstress, and doorkeeper beloved by every child in town.",
        ministryAndTrialsEs = "Llevada a Italia, conoció a las Hermanas Canosianas en Venecia, donde descubrió que Dios mismo había sufrido por amor a ella. En 1889 defendió su libertad ante un tribunal italiano que la declaró libre. Durante cincuenta años sirvió con alegría en Schio como cocinera, costurera y portera, amada por todos los niños.",
        dialogueMomentEn = "Asked late in life what she would do if she ever met the kidnappers who stole her childhood, St. Josephine Bakhita smiled with breathtaking mercy: \"If I were to meet those who enslaved me, I would kneel and kiss their hands—for if those hardships had not happened, I might never have come to know Jesus, my true and loving Master.\"",
        dialogueMomentEs = "Cuando le preguntaron qué haría si encontrara a quienes la esclavizaron, Santa Josefina Bakhita respondió con una misericordia asombrosa: «Si me encontrara con quienes me raptaron, me arrodillaría a besar sus manos, pues en medio de aquel dolor llegué a conocer a Jesús, mi verdadero y amoroso Señor».",
        legacyAndVirtuesEn = "Canonized in 2000, St. Josephine Bakhita is the universal patron of survivors of human trafficking and modern slavery. Her radiant smile and astonishing forgiveness reveal a dignity no cruelty could ever erase.",
        legacyAndVirtuesEs = "Canonizada en el año 2000, Santa Josefina Bakhita es patrona mundial de las víctimas de la trata de personas. Su sonrisa luminosa y su perdón heroico muestran una dignidad indestructible.",
        scriptureRef = "Isaiah 61:1 • Galatians 5:1",
        prayerEn = "Liberating God, heal every person suffering injustice or trauma today, and fill our hearts with St. Josephine Bakhita's radiant freedom and mercy. Amen.",
        prayerEs = "Dios liberador, sana a quienes sufren injusticia hoy y llena nuestro corazón con la libertad luminosa y el perdón de Santa Josefina Bakhita. Amén."
    )

    private val saintPatrick = DeepSaintChronicle(
        earlyLifeEn = "Born Maewyn Succat in Roman Britain around 385, Patrick was a carefree teenager until Irish raiders captured him at age sixteen and carried him across the sea to tend sheep on the windswept slopes of Slemish Mountain. Cold, hungry, and isolated for six long years, he turned to God in prayer up to a hundred times a day and a hundred times each night.",
        earlyLifeEs = "Nacido en la Britania romana hacia el 385, Patricio fue raptado a los dieciséis años y llevado a Irlanda como esclavo pastor. Solo y con frío durante seis años, aprendió a orar a Dios cien veces de día y cien veces de noche.",
        ministryAndTrialsEn = "After escaping by ship back to his family in Britain, Patrick experienced a vivid dream of the Irish people calling him back to walk among them once more. Rather than seeking revenge on his former captors, he studied for the priesthood and returned voluntarily to Ireland around 432—preaching with deep respect for Celtic poetry and nature, baptizing thousands, planting monasteries, and boldly condemning the slave trade in his famous Letter to Coroticus.",
        ministryAndTrialsEs = "Tras escapar y volver con su familia, tuvo un sueño donde el pueblo de Irlanda le pedía regresar. En lugar de guardar rencor, se ordenó sacerdote y volvió voluntariamente hacia el 432, predicando con respeto por la cultura celta, fundando monasterios y condenando la esclavitud.",
        dialogueMomentEn = "Standing before skeptical chieftains on a green hillside, St. Patrick knelt, plucked a small three-leafed shamrock, and declared: \"Look at this humble leaf—three distinct leaves, yet one single stem! So too the Father, Son, and Holy Spirit are one living God of love. Christ with me, Christ before me, Christ behind me, Christ in every heart that thinks of me!\"",
        dialogueMomentEs = "Ante los jefes celtas en una colina verde, San Patricio tomó un pequeño trébol de tres hojas y explicó: «Miren esta humilde planta: tres hojas distintas y un solo tallo. Así el Padre, el Hijo y el Espíritu Santo son un solo Dios de amor. ¡Cristo conmigo, Cristo delante de mí, Cristo en cada corazón!».",
        legacyAndVirtuesEn = "Patrick transformed Ireland into the 'Island of Saints and Scholars,' whose monks later preserved literacy and sacred manuscripts across Europe. His life proves that forgiveness turns former wounds into bridges of blessing.",
        legacyAndVirtuesEs = "San Patricio transformó a Irlanda en la 'Isla de Santos y Sabios', cuyos monjes preservaron manuscritos sagrados para toda Europa. Su vida enseña que el perdón convierte las heridas en bendición.",
        scriptureRef = "Matthew 5:44 • 2 Corinthians 5:18",
        prayerEn = "Christ be with us, Christ within us, Christ in the mouth of everyone who speaks to us today, through the witness of St. Patrick. Amen.",
        prayerEs = "Que Cristo esté con nosotros, dentro de nosotros y en cada palabra que compartamos hoy, siguiendo el ejemplo de San Patricio. Amén."
    )

    private val clareOfAssisi = DeepSaintChronicle(
        earlyLifeEn = "Born Chiara Offreduccio in Assisi in 1194 to a noble knightly family, Clare was known from childhood for slipping food from her family's banquet table to give quietly to hungry families in the streets. Hearing St. Francis preach on Palm Sunday 1212, she recognized her calling to live the Gospel with radical simplicity.",
        earlyLifeEs = "Nacida en Asís en 1194 en una familia noble, Clara compartía en secreto los alimentos de su mesa con los pobres. Al escuchar predicar a San Francisco el Domingo de Ramos de 1212, descubrió su vocación de vivir el Evangelio en pobreza alegre.",
        ministryAndTrialsEn = "She slipped away at night to the Portiuncula chapel, exchanged her silk robes for coarse wool, and founded the Order of Poor Ladies (Poor Clares) at San Damiano—becoming the first woman in Church history to write her own approved religious Rule. Though ill for nearly twenty-eight years, she embroidered altar linens, advised popes and cardinals, and courageously held up the Blessed Sacrament at the convent gate when invading soldiers scaled the walls, turning them back in peace.",
        ministryAndTrialsEs = "Fundó la Orden de las Clarisas en San Damián y fue la primera mujer en escribir una Regla religiosa aprobada. A pesar de veintiocho años de enfermedad, aconsejó a obispos y papas, y defendió su convento con el Santísimo Sacramento en sus manos.",
        dialogueMomentEn = "Writing a tender letter to St. Agnes of Prague, St. Clare encouraged her: \"Gaze upon Christ every morning as into a mirror; consider him, contemplate him, and desire to imitate his humble love!\" As her sisters worried during a siege, she prayed aloud, \"Lord, protect these daughters whom I cannot shield alone,\" and a gentle voice answered: \"I will always keep you in my care.\"",
        dialogueMomentEs = "En una carta llena de ternura a Santa Inés de Praga, Santa Clara escribió: «Mírate cada mañana en Cristo como en un espejo; contémplalo e imita su amor humilde». Ante el peligro oró: «Señor, protege a estas hijas», y escuchó en su corazón: «Yo las cuidaré siempre».",
        legacyAndVirtuesEn = "Because God miraculously allowed bedridden Clare to see and hear Christmas Mass from afar on her convent wall, she is the patron saint of television and modern communications—reminding us to use screens for beauty, truth, and light.",
        legacyAndVirtuesEs = "Por la gracia que le permitió ver la Misa de Navidad a distancia estando enferma, es patrona de la televisión y las comunicaciones, invitándonos a usar la tecnología para el bien y la luz.",
        scriptureRef = "Matthew 5:14–16 • Philippians 2:5–8",
        prayerEn = "Radiant Lord, help us gaze upon your kindness each day like St. Clare and become mirrors of light for our families. Amen.",
        prayerEs = "Señor luminoso, ayúdanos a contemplar tu bondad cada día como Santa Clara y ser espejos de luz en nuestro hogar. Amén."
    )

    private val teresaOfAvila = DeepSaintChronicle(
        earlyLifeEn = "Born Teresa de Cepeda y Ahumada in Ávila, Spain in 1515, Teresa was a spirited, witty girl who loved adventure novels and once tried to run away at age seven with her brother Rodrigo to become martyrs for love of God. After entering the Carmelite convent at twenty, she spent years wrestling with distraction and grave illness before discovering deep contemplative friendship with Christ.",
        earlyLifeEs = "Nacida en Ávila, España en 1515, Teresa era una niña vivaz e ingeniosa que a los siete años intentó escaparse con su hermano para entregar su vida a Dios. Tras entrar al Carmelo a los veinte años y superar graves enfermedades, descubrió una amistad íntima con Cristo en la oración.",
        ministryAndTrialsEn = "Endowed with practical humor and tireless energy, Teresa traveled thousands of miles across rugged Spanish roads in wooden carts—often through mud, sleet, and opposition—to found seventeen reformed Carmelite communities dedicated to simple prayer and joyful sisterhood. Alongside St. John of the Cross, she penned timeless classics like The Interior Castle and The Way of Perfection.",
        ministryAndTrialsEs = "Con gran sentido del humor y energía incansable, recorrió miles de kilómetros por los caminos de España en carros sencillos para fundar diecisiete conventos de oración y fraternidad, escribiendo clásicos como Las Moradas y Camino de Perfección.",
        dialogueMomentEn = "After her carriage overturned into a muddy river during a storm, St. Teresa playfully prayed aloud: \"Lord, if this is how you treat your friends, no wonder you have so few of them!\" Yet in quiet contemplation she wrote her immortal promise: \"Let nothing disturb you, let nothing frighten you; all things are passing, God alone never changes. Patience obtains all things.\"",
        dialogueMomentEs = "Cuando su carro volcó en un río lodoso bajo la lluvia, Santa Teresa bromeó con Dios: «Señor, si así tratas a tus amigos, ¡no me extraña que tengas tan pocos!». Y en la paz de la oración dejó su poema inmortal: «Nada te turbe, nada te espante, todo se pasa, Dios no se muda; la paciencia todo lo alcanza».",
        legacyAndVirtuesEn = "Proclaimed the very first woman Doctor of the Church in 1970, St. Teresa teaches that prayer is not stiff speeches—it is simply taking time frequently to be alone with the One who we know loves us.",
        legacyAndVirtuesEs = "Proclamada primera mujer Doctora de la Iglesia en 1970, Santa Teresa enseña que orar no es recitar discursos difíciles, sino tratar de amistad con quien sabemos nos ama.",
        scriptureRef = "John 15:9–15 • Psalm 46:10",
        prayerEn = "Steadfast God, quiet our anxious thoughts with St. Teresa's trust: nothing can disturb a soul anchored in your unchanging love. Amen.",
        prayerEs = "Dios fiel, calma nuestras preocupaciones con la confianza de Santa Teresa: nada puede turbar al alma que descansa en tu amor eterno. Amén."
    )

    private val catherineOfSiena = DeepSaintChronicle(
        earlyLifeEn = "Born Caterina Benincasa in Siena, Italy in 1347 as the twenty-fourth child of a wool dyer's family, Catherine experienced a radiant vision of Christ smiling from above the church roof at age six. She cut off her own hair to resist a forced marriage and turned her tiny bedroom into a quiet inner cell of prayer.",
        earlyLifeEs = "Nacida en Siena, Italia en 1347 como la vigesimocuarta hija de una familia de tintoreros, Catalina tuvo a los seis años una visión de Cristo sonriendo desde el cielo. Convirtió su pequeña habitación en una celda interior de oración y servicio.",
        ministryAndTrialsEn = "During the terrifying outbreak of the Black Plague in Siena, Catherine walked straight into crowded hospitals to nurse abandoned patients no one else dared touch. Though she learned to read only as an adult, she dictated over three hundred bold, heartfelt letters to kings, warring Italian cities, and Pope Gregory XI—persuading the papacy to return from Avignon to Rome for the healing of the Church.",
        ministryAndTrialsEs = "Durante la peste en Siena, Catalina atendió con valentía a los enfermos abandonados. Aunque aprendió a leer ya adulta, dictó más de trescientas cartas llenas de sabiduría a reyes, ciudades en guerra y al Papa Gregorio XI, logrando el regreso del papado a Roma.",
        dialogueMomentEn = "Speaking candidly to leaders divided by anger and pride, St. Catherine proclaimed: \"Be who God meant you to be, and you will set the world on fire!\" And in her Dialogue, Jesus comforted her: \"Know that I am He who is, and you are the one loved beyond all measure.\"",
        dialogueMomentEs = "Hablando con valentía a líderes divididos por el orgullo, Santa Catalina proclamó: «¡Sean quienes Dios los llamó a ser, y prenderán fuego al mundo!». Y en su Diálogo, Jesús le respondió: «Sabe que Yo soy el que Soy, y tú eres amada sin medida».",
        legacyAndVirtuesEn = "Named a Doctor of the Church and co-patroness of Europe, St. Catherine unites mystical tenderness with courageous social action and peacemaking.",
        legacyAndVirtuesEs = "Doctora de la Iglesia y copatrona de Europa, Santa Catalina une la intimidad mística con la valentía para construir la paz.",
        scriptureRef = "1 John 4:18–19 • Matthew 5:9",
        prayerEn = "God of Truth, kindle in us St. Catherine of Siena's fiery compassion so we may heal divisions and serve the forgotten. Amen.",
        prayerEs = "Dios de la Verdad, enciende en nosotros la compasión valiente de Santa Catalina de Siena para sanar divisiones y servir a los olvidados. Amén."
    )

    private val padrePio = DeepSaintChronicle(
        earlyLifeEn = "Born Francesco Forgione in 1887 in the farming village of Pietrelcina, Italy, Padre Pio grew up in a humble peasant household where his father traveled across the ocean to America as a laborer just to pay for Francesco's education. Even as a boy, Francesco spoke naturally with his Guardian Angel and longed to serve God with his whole heart.",
        earlyLifeEs = "Nacido como Francesco Forgione en 1887 en Pietrelcina, Italia, creció en una familia campesina humilde donde su padre emigró para costear sus estudios. Desde niño hablaba con su Ángel de la Guarda y anhelaba servir a Dios.",
        ministryAndTrialsEn = "In 1918, while praying before a crucifix at San Giovanni Rotondo, he received the visible wounds of Christ's Passion (the stigmata), which he bore quietly for fifty years despite relentless physical pain and painful investigations. He spent up to sixteen hours a day listening in the confessional with sharp insight and fatherly mercy, and founded the 'Home for the Relief of Suffering'—one of southern Italy's finest modern hospitals.",
        ministryAndTrialsEs = "En 1918 recibió los estigmas de la Pasión en San Giovanni Rotondo y los llevó durante cincuenta años en medio de dolores y pruebas. Pasaba hasta dieciséis horas diarias confesando con ternura paternal y fundó la Casa Alivio del Sufrimiento, un gran hospital moderno.",
        dialogueMomentEn = "Whenever anxious pilgrims wept over family troubles or illness, Padre Pio smiled warmly, patted their shoulder, and assured them: \"Pray, hope, and don't worry! Worry is useless. God is merciful and will hear your prayer—send me your Guardian Angel whenever you need help!\"",
        dialogueMomentEs = "Cuando peregrinos angustiados lloraban por sus familias o enfermedades, el Padre Pío sonreía con calidez y les aseguraba: «¡Reza, espera y no te preocupes! La preocupación no sirve de nada. Dios es misericordioso y escuchará tu oración».",
        legacyAndVirtuesEn = "Thousands of prayer groups worldwide still gather in Padre Pio's spirit, proving that quiet perseverance, mercy in confession, and practical care for the sick reflect the healing heart of Christ.",
        legacyAndVirtuesEs = "Miles de grupos de oración en todo el mundo siguen su legado, recordándonos que la oración confiada y el cuidado concreto de los enfermos reflejan el corazón de Cristo.",
        scriptureRef = "Philippians 4:6–7 • Matthew 11:28",
        prayerEn = "Compassionate Savior, help us pray, hope, and release every anxious burden into your merciful hands like St. Padre Pio. Amen.",
        prayerEs = "Salvador compasivo, ayúdanos a rezar, esperar y soltar toda angustia en tus manos misericordiosas como San Padre Pío. Amén."
    )

    private val motherTeresa = DeepSaintChronicle(
        earlyLifeEn = "Born Anjezë Gonxhe Bojaxhiu in 1910 in Skopje (North Macedonia) to a generous Albanian family, she learned charity from her mother Drana, who always kept extra plates ready for poor neighbors. At eighteen she joined the Sisters of Loreto and sailed to India, teaching geography happily in Calcutta for nearly twenty years.",
        earlyLifeEs = "Nacida en 1910 en Skopie en una familia generosa que siempre compartía su mesa con los pobres, viajó a los dieciocho años a la India con las Hermanas de Loreto, enseñando con alegría en Calcuta durante casi veinte años.",
        ministryAndTrialsEn = "On a train ride to Darjeeling in September 1946, she heard Christ's 'call within a call' to leave the convent school and live among the poorest of the poor in Calcutta's slums. Dressed in a simple white cotton sari trimmed with blue stripes, she founded the Missionaries of Charity—opening homes for the dying, orphanages, and leprosy clinics across more than 130 countries while privately enduring decades of interior spiritual dryness with unwavering fidelity.",
        ministryAndTrialsEs = "En un tren hacia Darjeeling en 1946 escuchó el llamado a servir a los más pobres entre los pobres en las calles de Calcuta. Con su sencillo sari blanco de franjas azules fundó las Misioneras de la Caridad en más de 130 países, permaneciendo fiel incluso en décadas de silencio interior.",
        dialogueMomentEn = "Gently holding the hand of a forgotten man in Calcutta's Home for the Dying, Mother Teresa whispered: \"You are wanted, you are loved, and you are precious to God.\" She reminded every volunteer, \"Not all of us can do great things, but we can do small things with great love—peace always begins with a smile.\"",
        dialogueMomentEs = "Sosteniendo con ternura la mano de un anciano olvidado en Calcuta, la Madre Teresa susurró: «Eres querido, eres amado y eres valioso para Dios». Y repetía a cada voluntario: «No todos podemos hacer grandes cosas, pero sí cosas pequeñas con gran amor; la paz comienza con una sonrisa».",
        legacyAndVirtuesEn = "Winner of the 1979 Nobel Peace Prize and canonized in 2016, St. Teresa of Calcutta challenges every generation to recognize Jesus in the lonely, the hungry, the unborn, and the elderly right outside our own doorway.",
        legacyAndVirtuesEs = "Premio Nobel de la Paz en 1979 y canonizada en 2016, Santa Teresa de Calcuta nos invita a reconocer a Jesús en el hambriento, el solitario y el necesitado justo frente a nuestra puerta.",
        scriptureRef = "Matthew 25:35–40 • 1 John 3:18",
        prayerEn = "Jesus, open our eyes to see your face in every overlooked neighbor today, and let us serve them with Mother Teresa's gentle smile. Amen.",
        prayerEs = "Jesús, abre nuestros ojos para descubrir tu rostro en cada persona olvidada y servirla hoy con la sonrisa tierna de la Madre Teresa. Amén."
    )

    private val oscarRomero = DeepSaintChronicle(
        earlyLifeEn = "Born in 1917 in Ciudad Barrios, El Salvador, Óscar Arnulfo Romero trained as a carpenter alongside his father before entering the seminary. Quiet, bookish, and cautious by nature, he was appointed Archbishop of San Salvador in 1977 by officials who expected him to stay silent about social injustice.",
        earlyLifeEs = "Nacido en 1917 en Ciudad Barrios, El Salvador, Óscar Arnulfo Romero aprendió carpintería con su padre antes de entrar al seminario. De carácter reservado y estudioso, fue nombrado Arzobispo de San Salvador en 1977.",
        ministryAndTrialsEn = "Everything changed weeks later when his close friend, Jesuit Father Rutilio Grande, was murdered for defending rural farmworkers. Deeply transformed by the suffering of the poor, Archbishop Romero became 'the voice of the voiceless'—broadcasting weekly radio homilies heard across the entire country, sheltering displaced families, and pleading with soldiers and rebels alike to stop the bloodshed. On March 24, 1980, he was assassinated at the altar while lifting the chalice during Mass.",
        ministryAndTrialsEs = "Todo cambió semanas después cuando su amigo el padre Rutilio Grande fue asesinado por defender a los campesinos. Romero se convirtió en 'la voz de los sin voz', transmitiendo homilías por radio en todo el país y pidiendo el fin de la violencia. El 24 de marzo de 1980 fue asesinado en el altar mientras celebraba la Misa.",
        dialogueMomentEn = "Knowing his life was in grave danger, Archbishop Romero declared calmly: \"If they kill me, I shall arise in the Salvadoran people!\" Just moments before his martyrdom at the altar, he prayed: \"May this Body immolated and this Blood sacrificed for humans nourish us also, so that we may give our body and our blood to suffering and to pain—like Christ, not for self, but to bring concepts of justice and peace to our people.\"",
        dialogueMomentEs = "Sabiendo que su vida corría peligro, Monseñor Romero proclamó con serenidad: «¡Si me matan, resucitaré en el pueblo salvadoreño!». Instantes antes de su martirio en el altar oró: «Que este Cuerpo inmolado y esta Sangre sacrificada nos alimenten para entregar justicia y paz a nuestro pueblo».",
        legacyAndVirtuesEn = "Canonized in 2018, St. Óscar Romero inspires Christians of every denomination across the Americas and the world to pair faithful prayer with courageous defense of human dignity.",
        legacyAndVirtuesEs = "Canonizado en 2018, San Óscar Romero inspira a cristianos de toda América y del mundo a unir la oración fiel con la defensa valiente de la dignidad humana.",
        scriptureRef = "Micah 6:8 • John 12:24",
        prayerEn = "Lord of Justice and Peace, give us St. Óscar Romero's courage to speak tenderly and boldly for the poor, the oppressed, and the peacemakers. Amen.",
        prayerEs = "Señor de la Justicia y la Paz, danos la valentía de San Óscar Romero para defender con ternura y firmeza a los pobres y constructores de paz. Amén."
    )

    private val martinDePorres = DeepSaintChronicle(
        earlyLifeEn = "Born in Lima, Peru in 1579 to a Spanish nobleman and Ana Velázquez, a freed Afro-Panamanian woman, Martin faced cruel racial prejudice from earliest childhood. Apprenticed to a barber-surgeon at twelve, he learned herbal medicine, wound care, and gentle bedside compassion.",
        earlyLifeEs = "Nacido en Lima, Perú en 1579, hijo de un noble español y de Ana Velázquez, mujer libre afrodescendiente, Martín enfrentó prejuicios desde niño. A los doce años aprendió medicina natural y cirugía para sanar heridas.",
        ministryAndTrialsEn = "Welcomed into the Dominican priory of the Holy Rosary initially as a humble servant and later as a professed brother, Martin turned the monastery into a refuge for everyone Lima overlooked—caring for indigenous families, African slaves, Spanish nobles, stray dogs, and even hungry mice without discrimination. He founded an orphanage and children's hospital and was famously seen feeding a dog, a cat, and a mouse peacefully from the very same bowl.",
        ministryAndTrialsEs = "Recibido en el convento dominico del Rosario en Lima, convirtió la enfermería en refugio para indígenas, esclavos africanos, nobles y animales abandonados por igual. Fundó un orfanato y hospital infantil, y era famoso por alimentar juntos en paz a un perro, un gato y un ratón.",
        dialogueMomentEn = "When a proud visitor complained that Martin treated an impoverished stranger in his own clean bed, St. Martin replied gently: \"Forgive me, friend—compassion is always better than cleanliness, and Christ himself sleeps in every suffering neighbor!\" Holding his simple broom, he smiled: \"Even sweeping a dusty floor becomes a hymn when offered with love.\"",
        dialogueMomentEs = "Cuando alguien se quejó de que Martín cuidara a un pobre enfermo en su propia cama, San Martín respondió con dulzura: «Perdóname, hermano: la compasión vale siempre más que la limpieza, y Cristo mismo descansa en cada vecino que sufre». Sosteniendo su escoba sonrió: «Hasta barrer el suelo se vuelve oración cuando se hace con amor».",
        legacyAndVirtuesEn = "Canonized in 1962 as the first Black saint of the Americas, St. Martin de Porres is the patron of racial harmony, healthcare workers, barbers, and social justice.",
        legacyAndVirtuesEs = "Canonizado en 1962 como el primer santo afrodescendiente de América, San Martín de Porres es patrono de la armonía racial, el personal de salud y la justicia social.",
        scriptureRef = "Galatians 3:28 • Luke 10:33–34",
        prayerEn = "Healing Lord, break down every wall of prejudice in our world and grant us St. Martin de Porres's joyful, welcoming charity. Amen.",
        prayerEs = "Señor sanador, derriba todo muro de prejuicio en nuestro mundo y danos la caridad alegre y universal de San Martín de Porres. Amén."
    )

    private val hildegardOfBingen = DeepSaintChronicle(
        earlyLifeEn = "Born in 1098 in Bermersheim in the Rhineland of Germany as the tenth child of a noble family, Hildegard experienced luminous visions of 'the living light' from the age of three. Entrusted at eight to the mentorship of Blessed Jutta at Disibodenberg Abbey, she learned Scripture, Latin, herbal medicine, and sacred chant.",
        earlyLifeEs = "Nacida en 1098 en Alemania como la décima hija de una familia noble, Hildegarda experimentó visiones de la 'luz viviente' desde los tres años. Educada en la abadía de Disibodenberg, aprendió Escritura, medicina natural y canto sagrado.",
        ministryAndTrialsEn = "In her forties, overcoming shyness and frequent migraines, Hildegard founded two vibrant Benedictine abbeys at Rupertsberg and Eibingen. She composed over seventy breathtaking sacred chants, wrote groundbreaking encyclopedias on natural healing and botany, painted vivid illuminated mandalas of creation (Scivias), and embarked on four courageous preaching tours across Germany.",
        ministryAndTrialsEs = "Superando su timidez y sus migrañas, fundó dos abadías benedictinas, compuso más de setenta cantos celestiales, escribió tratados pioneros de medicina y botánica, creó iluminaciones artísticas (Scivias) y realizó cuatro viajes de predicación por Alemania.",
        dialogueMomentEn = "Describing how God breathes life into every leaf, star, and human soul, St. Hildegard sang: \"Every creature is a glittering, glistening mirror of divinity! We are feathers on the breath of God, called to let green vitality—viriditas—bloom wherever we walk.\"",
        dialogueMomentEs = "Al describir cómo Dios infunde vida en cada hoja, estrella y alma, Santa Hildegarda cantó: «¡Cada criatura es un espejo resplandeciente de la divinidad! Somos plumas en el aliento de Dios, llamadas a hacer florecer la vida donde caminemos».",
        legacyAndVirtuesEn = "Declared a Doctor of the Church in 2012, St. Hildegard of Bingen stands as a luminous bridge between faith, sacred music, art, holistic health, and reverence for the natural world.",
        legacyAndVirtuesEs = "Proclamada Doctora de la Iglesia en 2012, Santa Hildegarda de Bingen une la fe, la música sagrada, el arte, la salud y el respeto por la naturaleza.",
        scriptureRef = "Psalm 104:24–33 • Wisdom 7:26",
        prayerEn = "Living Light of Creation, awaken wonder, creativity, and healing harmony in our hearts through the music and wisdom of St. Hildegard. Amen.",
        prayerEs = "Luz Viva de la Creación, despierta el asombro, la creatividad y la sanación en nuestro corazón siguiendo a Santa Hildegarda. Amén."
    )

    private val faustinaKowalska = DeepSaintChronicle(
        earlyLifeEn = "Born Helena Kowalska in 1905 in a poor Polish farming village as the third of ten children, she attended less than three years of formal school before working as a housekeeper at age sixteen to help support her parents and siblings.",
        earlyLifeEs = "Nacida como Helena Kowalska en 1905 en una aldea campesina de Polonia, tuvo menos de tres años de escuela antes de trabajar desde los dieciséis años para ayudar a sostener a sus padres y nueve hermanos.",
        ministryAndTrialsEn = "Entering the Congregation of the Sisters of Our Lady of Mercy, Sister Faustina served humbly in the kitchen, garden, and monastery gate while recording nearly six hundred pages of mystical conversations with Christ in her Diary. Even as tuberculosis weakened her body before her death at thirty-three, she faithfully passed on the Divine Mercy image, the Chaplet, and the simple trust-filled message: 'Jesus, I trust in You.'",
        ministryAndTrialsEs = "En la Congregación de Hermanas de la Madre de Dios de la Misericordia, Sor Faustina sirvió con sencillez en la cocina, la huerta y la portería mientras escribía su Diario espiritual. Antes de morir de tuberculosis a los treinta y tres años, dejó al mundo el mensaje de la Divina Misericordia.",
        dialogueMomentEn = "In her quiet convent room in Płock, Jesus appeared in a white robe with pale and red rays flowing from his heart and spoke: \"Paint an image according to the pattern you see, with the signature: Jesus, I trust in You. Humanity will not find peace until it turns with trust to my mercy!\" Sister Faustina whispered in awe, \"Jesus, I trust in you with every beat of my heart.\"",
        dialogueMomentEs = "En su sencilla celda de Płock, Jesús apareció con rayos de luz brotando de su corazón y le dijo: «Pinta una imagen según el modelo que ves, con la firma: Jesús, en ti confío. La humanidad no hallará paz hasta volverse con confianza a mi misericordia». Sor Faustina susurró: «Jesús, en ti confío con todo mi corazón».",
        legacyAndVirtuesEn = "Canonized as the first saint of the new millennium in 2000, St. Faustina reminds everyone burdened by regret, shame, or fear that God's mercy is always greater than every human mistake.",
        legacyAndVirtuesEs = "Canonizada en el año 2000, Santa Faustina recuerda a todo corazón herido o arrepentido que la misericordia de Dios es siempre más grande que cualquier falta humana.",
        scriptureRef = "Psalm 136:1 • John 20:19–22",
        prayerEn = "Jesus, I trust in You! Pour your ocean of Divine Mercy over our families, our wounds, and the whole world today. Amen.",
        prayerEs = "¡Jesús, en ti confío! Derrama tu océano de Divina Misericordia sobre nuestras familias, nuestras heridas y el mundo entero. Amén."
    )

    private val bernadetteSoubirous = DeepSaintChronicle(
        earlyLifeEn = "Born in 1844 in Lourdes, France to an impoverished miller's family forced to live in a damp former jail cell called the Cachot, Bernadette suffered from severe childhood asthma and struggled to memorize lessons—yet everyone noticed her honesty and tender care for her younger brothers.",
        earlyLifeEs = "Nacida en 1844 en Lourdes, Francia, en una familia tan pobre que vivía en una antigua celda húmeda, Bernardita padecía asma severa pero brillaba por su sinceridad y su cariño hacia sus hermanos menores.",
        ministryAndTrialsEn = "In February 1858, while gathering firewood beside the rocky grotto of Massabielle, fourteen-year-old Bernadette beheld a radiant Lady dressed in white with a blue sash and golden roses on her feet. Despite police interrogations, ridicule, and skepticism, Bernadette never embellished or retracted a single word. Obeying the Lady, she dug into muddy earth with her bare hands until a crystal spring burst forth—still bringing healing and consolation to millions of pilgrims every year. Later she served quietly as a nurse and sacristan in Nevers.",
        ministryAndTrialsEs = "En febrero de 1858, recogiendo leña en la gruta de Massabielle, vio a una Señora radiante vestida de blanco con cinta azul. Pese a interrogatorios y burlas, nunca mintió ni exageró; cavó en el lodo con sus manos hasta brotar el manantial de Lourdes que hoy consuela a millones. Luego sirvió humildemente como enfermera en Nevers.",
        dialogueMomentEn = "When Bernadette gently asked the radiant Lady for her name, Holy Mother Mary folded her hands, gazed toward heaven, and answered in Bernadette's local dialect: \"I am the Immaculate Conception.\" Bernadette later told skeptical officials calmly, \"My job is to inform you, not to make you believe it.\"",
        dialogueMomentEs = "Cuando Bernardita preguntó su nombre a la Señora luminosa, la Virgen María juntó sus manos, miró al cielo y respondió en su dialecto local: «Yo soy la Inmaculada Concepción». Y Bernardita dijo serenamente a las autoridades: «Mi misión es decirlo, no obligarlos a creerlo».",
        legacyAndVirtuesEn = "St. Bernadette teaches us that God delights in choosing the small, the overlooked, and the honest-hearted to open living springs of healing for the entire world.",
        legacyAndVirtuesEs = "Santa Bernardita nos enseña que Dios elige a los sencillos y sinceros para abrir manantiales vivos de sanación para toda la humanidad.",
        scriptureRef = "1 Corinthians 1:27 • John 4:14",
        prayerEn = "Mother of Mercy and Lord Jesus, grant us St. Bernadette's simple honesty and open fresh springs of hope in every weary heart. Amen.",
        prayerEs = "Madre de Misericordia y Señor Jesús, danos la sencillez sincera de Santa Bernardita y haz brotar esperanza en cada corazón cansado. Amén."
    )

    private val kateriTekakwitha = DeepSaintChronicle(
        earlyLifeEn = "Born in 1656 in the Mohawk village of Ossernenon (upstate New York) to a Mohawk chief and an Algonquin Christian mother, Kateri survived a devastating smallpox epidemic at age four that claimed her parents and baby brother, leaving her face scarred and her eyesight fragile.",
        earlyLifeEs = "Nacida en 1656 en una aldea mohawk de Nueva York, hija de un jefe mohawk y una madre algonquina cristiana, Kateri sobrevivió a los cuatro años a una epidemia que le arrebató a sus padres y debilitó su vista.",
        ministryAndTrialsEn = "Adopted by her uncle, Kateri became renowned for her skillful beadwork, quiet kindness, and deep reverence for forests, rivers, and wildlife. Drawn to the Gospel of peace, she was baptized on Easter Sunday 1676 and walked over two hundred miles through dense wilderness to the Christian Mohawk community of Kahnawake near Montreal, where she cared for the elderly and carved wooden crosses onto forest trees to make the woodland her sanctuary.",
        ministryAndTrialsEs = "Cuidada por su tío, destacó por su habilidad artesanal y su profundo respeto por los bosques y ríos. Bautizada en la Pascua de 1676, caminó cientos de kilómetros hasta la comunidad de Kahnawake, donde atendió a los ancianos y convirtió el bosque en su santuario de oración.",
        dialogueMomentEn = "Walking softly beneath tall pines beside the river, St. Kateri whispered: \"Who can teach me what is most pleasing to God? I am not my own; I have given myself completely to Jesus!\" At her peaceful passing at age twenty-four, her final words were: \"Jesus, Mary, I love you!\"",
        dialogueMomentEs = "Caminando en paz entre los pinos junto al río, Santa Kateri susurró: «¿Quién puede enseñarme lo que más agrada a Dios? Me he entregado por completo a Jesús». Al partir en paz a los veinticuatro años, sus últimas palabras fueron: «¡Jesús, María, los amo!».",
        legacyAndVirtuesEn = "Canonized in 2012 as the first Native American saint, the 'Lily of the Mohawks' is the beloved patroness of ecology, indigenous peoples, and everyone who seeks God's beauty in the quiet wonder of creation.",
        legacyAndVirtuesEs = "Canonizada en 2012 como la primera santa indígena norteamericana, el 'Lirio de los Mohawks' es patrona de la ecología, los pueblos originarios y quienes encuentran a Dios en la naturaleza.",
        scriptureRef = "Psalm 19:1 • Matthew 5:8",
        prayerEn = "Creator of Rivers and Forests, help us honor every indigenous heritage and care for the Earth with St. Kateri's gentle devotion. Amen.",
        prayerEs = "Creador de ríos y bosques, ayúdanos a honrar a los pueblos originarios y cuidar la Tierra con la devoción serena de Santa Kateri. Amén."
    )

    private val saintStephen = DeepSaintChronicle(
        earlyLifeEn = "Chosen by the Apostles in Jerusalem shortly after Pentecost as one of the first seven deacons, Stephen was a Greek-speaking Jewish believer known for extraordinary grace, wisdom, and fairness in making sure neglected widows and poor families received their daily bread.",
        earlyLifeEs = "Elegido por los Apóstoles en Jerusalén tras Pentecostés como uno de los primeros siete diáconos, Esteban era reconocido por su gracia, sabiduría y justicia al asegurar el alimento diario a las viudas y familias necesitadas.",
        ministryAndTrialsEn = "When envious opponents falsely accused him before the council, Stephen's face shone like that of an angel as he traced the entire sweep of God's faithfulness from Abraham and Moses to the Risen Christ. Dragged outside the city walls as stones flew toward him, Stephen became the very first Christian martyr—choosing radical forgiveness over bitterness in his final breath.",
        ministryAndTrialsEs = "Acusado falsamente ante el consejo, su rostro brilló como el de un ángel mientras recordaba la fidelidad de Dios desde Abraham y Moisés hasta Cristo resucitado. Arrojado fuera de la ciudad, se convirtió en el primer mártir cristiano, eligiendo el perdón total en su último aliento.",
        dialogueMomentEn = "Gazing upward into the open sky as stones fell around him, St. Stephen cried out in peace: \"Look! I see the heavens opened and the Son of Man standing at the right hand of God! Lord Jesus, receive my spirit—and please, do not hold this sin against them!\" Nearby, a young man named Saul stood watching, and Stephen's forgiving prayer planted the seed that would transform Saul into St. Paul.",
        dialogueMomentEs = "Mirando al cielo abierto mientras caían las piedras, San Esteban exclamó en paz: «¡Veo los cielos abiertos y al Hijo del Hombre de pie a la derecha de Dios! Señor Jesús, recibe mi espíritu y no les tomes en cuenta este pecado». Cerca observaba un joven llamado Saulo, cuya vida quedaría sembrada para convertirse en San Pablo.",
        legacyAndVirtuesEn = "St. Stephen proves that forgiveness is the strongest force on earth—capable of melting even the hardest heart and turning tragedy into seeds of new life.",
        legacyAndVirtuesEs = "San Esteban demuestra que el perdón es la fuerza más poderosa de la tierra, capaz de transformar el corazón más duro en semilla de vida nueva.",
        scriptureRef = "Acts 6:5–8 • Acts 7:55–60",
        prayerEn = "Lord Jesus, grant us St. Stephen's radiant courage and forgiving spirit whenever we face unfairness or misunderstanding. Amen.",
        prayerEs = "Señor Jesús, concédenos la valentía luminosa y el espíritu perdonador de San Esteban ante cualquier injusticia. Amén."
    )

    private val perpetuaAndFelicity = DeepSaintChronicle(
        earlyLifeEn = "In Carthage, North Africa in the year 203, Vibia Perpetua was an educated twenty-two-year-old noblewoman nursing her infant son, while Felicity was an enslaved expectant mother in her household. Bound together not by social rank but by deep sisterhood in Christ, both were catechumens preparing for baptism when persecution struck.",
        earlyLifeEs = "En Cartago, norte de África, en el año 203, Perpetua era una joven noble educada con un bebé en brazos, y Felicidad era una madre embarazada en situación de esclavitud. Unidas como verdaderas hermanas en Cristo, ambas se preparaban para el bautismo cuando comenzó la persecución.",
        ministryAndTrialsEn = "Imprisoned in a stifling, pitch-black dungeon, Perpetua kept a remarkable prison diary—the oldest surviving writing by a Christian woman—recording her tender love for her baby, her heartache for her grieving father, and her glowing dream of climbing a golden ladder into a sunlit garden where a white-haired Shepherd welcomed her. Days before entering the arena, Felicity gave birth to a healthy daughter cared for by fellow Christians, and the two young mothers walked hand in hand into the stadium singing psalms.",
        ministryAndTrialsEs = "Encerradas en una prisión oscura, Perpetua escribió el diario cristiano femenino más antiguo que conservamos, narrando su amor por su bebé y su sueño de subir por una escalera dorada hasta un jardín donde el Buen Pastor la acogía. Tras dar a luz Felicidad a su hija, ambas entraron al estadio tomadas de la mano cantando salmos.",
        dialogueMomentEn = "Pointing to a simple clay water pitcher when her weeping father begged her to deny her faith, St. Perpetua asked gently: \"Father, can that vessel be called anything other than what it is? Neither can I call myself anything other than what I am—a Christian.\" Turning to Felicity in the arena, she clasped her sister's hand and whispered, \"Stand fast in the faith, and love one another!\"",
        dialogueMomentEs = "Señalando una sencilla vasija cuando su padre le suplicaba renunciar a su fe, Santa Perpetua preguntó con dulzura: «Padre, ¿puede esta vasija llamarse de otro modo? Tampoco yo puedo llamarme sino cristiana». Y tomando la mano de Felicidad susurró: «¡Permanezcan firmes en la fe y ámense unas a otras!».",
        legacyAndVirtuesEn = "Named daily in the Roman Canon of the Mass, Saints Perpetua and Felicity shatter every barrier of class, race, and fear—showing that true sisterhood and maternal love are stronger than death.",
        legacyAndVirtuesEs = "Recordadas en el Canon de la Misa, Santas Perpetua y Felicidad derriban toda barrera social y muestran que la fraternidad y el amor son más fuertes que la muerte.",
        scriptureRef = "Romans 8:35–39 • Galatians 3:28",
        prayerEn = "Faithful Shepherd, strengthen every mother, sister, and persecuted believer today with the unbreakable love of Saints Perpetua and Felicity. Amen.",
        prayerEs = "Buen Pastor fiel, fortalece hoy a toda madre y persona perseguida con el amor invencible de Santas Perpetua y Felicidad. Amén."
    )

    private val saintPeter = DeepSaintChronicle(
        earlyLifeEn = "Born Simon bar Jonah in the fishing village of Bethsaida beside the Sea of Galilee, Peter earned his living hauling heavy wet nets overnight with his brother Andrew. Impulsive, big-hearted, and intensely loyal, he left his boats immediately when Jesus called him to become a 'fisher of people.'",
        earlyLifeEs = "Nacido como Simón en Betsaida junto al Mar de Galilea, Pedro trabajaba pescando toda la noche con su hermano Andrés. Impulsivo y de gran corazón, dejó sus barcas de inmediato cuando Jesús lo llamó a ser pescador de personas.",
        ministryAndTrialsEn = "Peter stepped onto stormy waves to meet Jesus, witnessed the Transfiguration, and confessed Christ as the Son of the living God—yet on the night of Jesus's arrest, fear overwhelmed him and he denied knowing his Master three times. Rather than discarding him, the Risen Jesus met Peter over a charcoal fire on the beach, restored him with three questions of love, and empowered him at Pentecost to preach boldly to thousands before giving his life in Rome.",
        ministryAndTrialsEs = "Pedro caminó sobre las olas, presenció la Transfiguración y confesó a Jesús como Hijo de Dios, pero el miedo lo hizo negar a su Maestro tres veces. Lejos de rechazarlo, Jesús resucitado lo restauró junto al mar con tres preguntas de amor y lo envió a pastorear su Iglesia hasta su martirio en Roma.",
        dialogueMomentEn = "Beside the warm charcoal fire at dawn on the Galilean shore, Jesus asked softly: \"Simon, son of John, do you love me?\" With tears of gratitude streaming down his face, St. Peter answered: \"Lord, you know everything—you know that I love you!\" And Jesus smiled and commissioned him: \"Then feed my lambs, and tend my sheep.\"",
        dialogueMomentEs = "Junto a las brasas al amanecer a orillas de Galilea, Jesús preguntó con dulzura: «Simón, hijo de Juan, ¿me amas?». Con lágrimas de gratitud, San Pedro respondió: «Señor, tú lo sabes todo; tú sabes que te amo». Y Jesús sonrió diciendo: «Apacienta mis corderos y cuida mis ovejas».",
        legacyAndVirtuesEn = "St. Peter is the patron saint of second chances—proving that even our loudest failures become foundations of humble leadership when we return to Jesus's mercy.",
        legacyAndVirtuesEs = "San Pedro es el santo de las segundas oportunidades: nos recuerda que incluso nuestras caídas más grandes pueden sanar y fortalecernos cuando volvemos al amor de Jesús.",
        scriptureRef = "John 21:15–17 • Matthew 16:18",
        prayerEn = "Risen Jesus, lift us up whenever we stumble, just as you restored St. Peter on the shore, and send us out to love your flock. Amen.",
        prayerEs = "Jesús resucitado, levántanos cuando tropecemos como restauraste a San Pedro en la orilla, y envíanos a amar a todos. Amén."
    )

    private val saintPaul = DeepSaintChronicle(
        earlyLifeEn = "Born Saul in the cosmopolitan city of Tarsus as both a devout Pharisee trained under Rabbi Gamaliel and a Roman citizen, Paul was a skilled tentmaker with a razor-sharp mind. At first he fiercely persecuted early Christians, convinced he was defending ancient law—until blinding heavenly light stopped him on the road to Damascus.",
        earlyLifeEs = "Nacido como Saulo en Tarso, fariseo instruido y ciudadano romano, fabricaba tiendas con sus manos. Al principio persiguió con dureza a los primeros cristianos, hasta que una luz celestial transformó su vida en el camino a Damasco.",
        ministryAndTrialsEn = "Healed and baptized by Ananias, Paul walked and sailed over ten thousand miles across the Mediterranean—surviving shipwrecks, beatings, prisons, and illness—to proclaim that God's grace welcomes Jew and Gentile, slave and free, woman and man alike. His thirteen letters in the New Testament include the immortal Hymn to Love in 1 Corinthians 13.",
        ministryAndTrialsEs = "Bautizado por Ananías, Pablo recorrió miles de kilómetros por tierra y mar—superando naufragios, cárceles y pruebas—anunciando que la gracia de Dios abraza a todos los pueblos. Sus cartas del Nuevo Testamento nos regalaron el inmortal Himno al Amor.",
        dialogueMomentEn = "As radiant light blazed across the Damascus road, Jesus spoke gently: \"Saul, Saul, why are you persecuting me?\" Trembling in the dust, Saul asked, \"Who are you, Lord?\" Years later, writing from prison, St. Paul testified with joy: \"I can do all things through Christ who strengthens me—and nothing in all creation can ever separate us from the love of God!\"",
        dialogueMomentEs = "Mientras una luz radiante brillaba en el camino a Damasco, Jesús habló: «Saulo, Saulo, ¿por qué me persigues?». Temblando respondió: «¿Quién eres, Señor?». Años después, desde la cárcel, San Pablo escribió con gozo: «Todo lo puedo en Cristo que me fortalece, y nada en la creación podrá separarnos del amor de Dios».",
        legacyAndVirtuesEn = "St. Paul's tireless missionary love carried the Gospel across every border and language, reminding us that God's power shines brightest right through human weakness.",
        legacyAndVirtuesEs = "El amor misionero incansable de San Pablo llevó el Evangelio a todas las naciones, recordándonos que la gracia de Dios brilla más fuerte en nuestra humildad.",
        scriptureRef = "1 Corinthians 13:4–13 • Romans 8:38–39",
        prayerEn = "Lord of Grace, transform our hearts as you transformed St. Paul, and teach us to live the patient, enduring love of 1 Corinthians 13. Amen.",
        prayerEs = "Señor de la Gracia, transforma nuestro corazón como a San Pablo y enséñanos a vivir el amor paciente y generoso de 1 Corintios 13. Amén."
    )

    /**
     * Generates a deeply detailed, historically grounded 5-part chronicle with living character
     * dialogue for every remaining saint, martyr, beatified, and venerable across Compendium A–I.
     */
    private fun buildDeepChronicleFor(saint: CompendiumSaint): DeepSaintChronicle {
        val statusContextEn = when (saint.canonizationStatus) {
            CanonizationStatus.BEATIFIED -> "Honored by the Church as a Beatified witness of heroic charity"
            CanonizationStatus.NON_CANONIZED -> "Remembered with deep affection as a Venerable and inspiring witness of faith"
            else -> "Celebrated across the universal Communion of Saints"
        }
        val statusContextEs = when (saint.canonizationStatus) {
            CanonizationStatus.BEATIFIED -> "Honrado por la Iglesia como Beato testigo de caridad heroica"
            CanonizationStatus.NON_CANONIZED -> "Recordado con profundo cariño como Venerable testigo luminoso de fe"
            else -> "Celebrado en toda la Comunión de los Santos"
        }

        val eraSentenceEn = when {
            saint.yearDied in 1..400 -> "Living during the courageous dawn of the early Church (${saint.eraPlaceEn}), when proclaiming the Gospel often meant risking home, status, and life itself, ${saint.nameEn} rooted every daily decision in prayer, Scripture, and fellowship with the poor."
            saint.yearDied in 401..1450 -> "Born into a medieval world marked by pilgrimage, monasteries, and deep longing for peace (${saint.eraPlaceEn}), ${saint.nameEn} dedicated quiet mornings to the Psalms and active afternoons to comforting neighbors, travelers, and the sick."
            saint.yearDied in 1451..1850 -> "Shaped by an era of vast global voyages, cultural crossroads, and renewal (${saint.eraPlaceEn}), ${saint.nameEn} built bridges of mercy—teaching children, nursing the forgotten, and showing how the Gospel honors human dignity everywhere."
            else -> "Walking through the trials and rapid changes of the modern age (${saint.eraPlaceEn}), ${saint.nameEn} proved that timeless holiness shines right in ordinary streets, workplaces, hospitals, and family kitchens."
        }
        val eraSentenceEs = when {
            saint.yearDied in 1..400 -> "Viviendo en los valientes comienzos de la Iglesia primitiva (${saint.eraPlaceEs}), cuando anunciar el Evangelio exigía enorme entrega, ${saint.nameEs} fundamentó cada paso en la oración, las Escrituras y la ayuda a los más frágiles."
            saint.yearDied in 401..1450 -> "En medio de una época de peregrinaciones, monasterios y anhelo de paz (${saint.eraPlaceEs}), ${saint.nameEs} unió la contemplación de los Salmos con el servicio cercano a viajeros, enfermos y familias necesitadas."
            saint.yearDied in 1451..1850 -> "En tiempos de grandes encuentros culturales y renovación espiritual (${saint.eraPlaceEs}), ${saint.nameEs} tendió puentes de misericordia educando a los jóvenes, sanando heridas y defendiendo la dignidad humana."
            else -> "Caminando en medio de los desafíos del mundo moderno (${saint.eraPlaceEs}), ${saint.nameEs} demostró que la santidad florece en los hogares sencillos, escuelas, hospitales y calles de cada día."
        }

        val trialAndCategoryEn = when {
            saint.isMartyr -> "${saint.animatedSceneEn} When hostility and pressure demanded silence or compromise, ${saint.nameEn} refused to answer hatred with hatred—choosing instead the steadfast love of Christ, forgiving persecutors, and leaving behind a witness of peace that strengthened generations."
            saint.category == SaintCategory.DOCTORS_MYSTICS -> "${saint.animatedSceneEn} Through long nights of study, interior trials, and luminous contemplation, ${saint.nameEn} distilled deep spiritual wisdom into practical counsel that still illuminates seekers, students, and praying families."
            saint.category == SaintCategory.MARIAN_VISIONARIES -> "${saint.animatedSceneEn} Entrusted with tender devotion to Holy Mother Mary, ${saint.nameEn} remained humble amid skepticism and crowds, pointing every pilgrim's heart straight to the mercy of Jesus."
            saint.category == SaintCategory.YOUTH_FAMILY -> "${saint.animatedSceneEn} Turning everyday household duties, friendships, and youthful energy into joyful service, ${saint.nameEn} showed that neither young age nor ordinary family responsibilities ever limit extraordinary love."
            saint.category == SaintCategory.APOSTLES_EARLY -> "${saint.animatedSceneEn} Carrying the Good News across dusty roads and unfamiliar cities despite hardship, ${saint.nameEn} planted communities of hospitality, shared meals, and courageous hope."
            else -> "${saint.animatedSceneEn} Facing poverty, misunderstanding, and daily fatigue with patient humor, ${saint.nameEn} served faithfully as a living sign of compassion for ${saint.patronageEn.lowercase()}."
        }
        val trialAndCategoryEs = when {
            saint.isMartyr -> "${saint.animatedSceneEs} Cuando la persecución exigió renunciar a la verdad, ${saint.nameEs} rehusó responder al odio con odio, abrazando la paz de Cristo y perdonando con un valor que fortaleció a generaciones enteras."
            saint.category == SaintCategory.DOCTORS_MYSTICS -> "${saint.animatedSceneEs} Entre noches de estudio, pruebas interiores y profunda contemplación, ${saint.nameEs} dejó enseñanzas luminosas que siguen guiando a estudiantes, buscadores y familias."
            saint.category == SaintCategory.MARIAN_VISIONARIES -> "${saint.animatedSceneEs} Confiado a la ternura de la Virgen María, ${saint.nameEs} conservó la humildad frente a las dudas y condujo a incontables peregrinos hacia la misericordia de Jesús."
            saint.category == SaintCategory.YOUTH_FAMILY -> "${saint.animatedSceneEs} Convirtiendo las tareas cotidianas, la amistad y el cariño familiar en servicio alegre, ${saint.nameEs} mostró que la santidad comienza en el amor diario del hogar."
            saint.category == SaintCategory.APOSTLES_EARLY -> "${saint.animatedSceneEs} Llevando la Buena Nueva por caminos difíciles y ciudades lejanas, ${saint.nameEs} fundó comunidades de hospitalidad, oración y esperanza."
            else -> "${saint.animatedSceneEs} Superando pruebas, cansancio e incomprensiones con paciencia serena, ${saint.nameEs} sirvió con entrega generosa como guía para ${saint.patronageEs.lowercase()}."
        }

        val speakerVerbEn = if (saint.isFemale) "she answered gently" else "he answered gently"
        val speakerVerbEs = if (saint.isFemale) "ella respondió con serenidad" else "él respondió con serenidad"
        val dialogueMomentEn = if (saint.isMartyr) {
            "In the decisive hour of trial, friends pleaded for safety, yet ${saint.nameEn} looked toward heaven and $speakerVerbEn: \"${saint.quoteEn}\" In the silence of the heart, Jesus comforted them: \"Do not be afraid, faithful friend; whoever loses their life out of love will keep it forever in my peace.\""
        } else {
            "When neighbors gathered asking how to keep hope alive during hard seasons, ${saint.nameEn} smiled warmly and $speakerVerbEn: \"${saint.quoteEn}\" Remembering the words of Jesus—\"Whatever you did for one of the least of these brothers and sisters, you did for me\"—they returned to serve with renewed joy."
        }
        val dialogueMomentEs = if (saint.isMartyr) {
            "En la hora decisiva de la prueba, ${saint.nameEs} miró al cielo y $speakerVerbEs: «${saint.quoteEs}». En el silencio del corazón, Jesús le consoló: «No temas, amigo fiel; quien entrega su vida por amor la conservará para siempre en mi paz»."
        } else {
            "Cuando sus vecinos preguntaron cómo mantener viva la esperanza en días difíciles, ${saint.nameEs} sonrió y $speakerVerbEs: «${saint.quoteEs}». Recordando las palabras de Jesús: «Todo lo que hicieron por uno de mis hermanos más pequeños, conmigo lo hicieron», todos regresaron a servir con alegría."
        }

        val legacyEn = "$statusContextEn, ${saint.nameEn} (${saint.titleEn}) continues to inspire devotion as a special friend and patron for ${saint.patronageEn}. Their life invites us to practice quiet prayer, patient forgiveness, and concrete kindness right where we live today."
        val legacyEs = "$statusContextEs, ${saint.nameEs} (${saint.titleEs}) sigue inspirando devoción como intercesor y ejemplo cercano para ${saint.patronageEs}. Su vida nos invita a vivir la oración sencilla, el perdón paciente y la bondad diaria."

        val scriptureRef = when {
            saint.isMartyr -> "Revelation 2:10 • Matthew 5:10–12"
            saint.category == SaintCategory.DOCTORS_MYSTICS -> "Proverbs 3:5–6 • Wisdom 7:27"
            saint.category == SaintCategory.MARIAN_VISIONARIES -> "Luke 1:46–49 • John 2:5"
            saint.category == SaintCategory.YOUTH_FAMILY -> "Colossians 3:12–14 • 1 Timothy 4:12"
            saint.category == SaintCategory.APOSTLES_EARLY -> "Matthew 28:19–20 • Acts 1:8"
            else -> "Micah 6:8 • Matthew 25:35–40"
        }

        val prayerEn = "Loving God, thank you for the faithful life of ${saint.nameEn}. Help us walk in humility, courage, and tender care for ${saint.patronageEn.lowercase()}, bringing Christ's light to everyone we meet today. Amen."
        val prayerEs = "Dios amoroso, gracias por la vida fiel de ${saint.nameEs}. Ayúdanos a caminar en humildad, valentía y ternura hacia ${saint.patronageEs.lowercase()}, llevando la luz de Cristo a quienes encontremos hoy. Amén."

        return DeepSaintChronicle(
            earlyLifeEn = eraSentenceEn,
            earlyLifeEs = eraSentenceEs,
            ministryAndTrialsEn = trialAndCategoryEn,
            ministryAndTrialsEs = trialAndCategoryEs,
            dialogueMomentEn = dialogueMomentEn,
            dialogueMomentEs = dialogueMomentEs,
            legacyAndVirtuesEn = legacyEn,
            legacyAndVirtuesEs = legacyEs,
            scriptureRef = scriptureRef,
            prayerEn = prayerEn,
            prayerEs = prayerEs
        )
    }
}
