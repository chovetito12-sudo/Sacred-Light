package com.example.data.offline

import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.model.ApparitionStatus
import com.example.data.model.CompendiumApparition

enum class ApparitionSubjectKind(val labelEn: String, val labelEs: String) {
    ALL("All Kinds", "Todas"),
    MARIAN("Marian", "Marianas"),
    JESUS("Jesus", "Jesús"),
    SAINT("Saints", "Santos"),
    ANGEL("Angels", "Ángeles")
}

enum class StigmataRecognition(val labelEn: String, val labelEs: String) {
    ALL("All Stigmata", "Todos"),
    KNOWN_RECOGNIZED("Canonized / Well-Known", "Canonizados / Conocidos"),
    LESSER_KNOWN_REPORTED("Lesser-Known / Reported", "Menos Conocidos / Reportados")
}

data class StigmataRecord(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val years: String,
    val locationEn: String,
    val locationEs: String,
    val recognition: StigmataRecognition,
    val typeEn: String,
    val typeEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val spiritualMeaningEn: String,
    val spiritualMeaningEs: String,
    @DrawableRes val artworkRes: Int,
    val wikiSlug: String
) {
    fun displayName(isEs: Boolean) = if (isEs) nameEs else nameEn
    fun displayLocation(isEs: Boolean) = if (isEs) locationEs else locationEn
    fun displayType(isEs: Boolean) = if (isEs) typeEs else typeEn
    fun displaySummary(isEs: Boolean) = if (isEs) summaryEs else summaryEn
    fun displayMeaning(isEs: Boolean) = if (isEs) spiritualMeaningEs else spiritualMeaningEn
}

/**
 * Expands Sacred Light's Apparitions Compendium with additional Marian, Christological (Jesus),
 * Saint, and Angel apparitions plus a comprehensive bilingual compendium of both well-known
 * canonized stigmatics and lesser-known / historical / reported religious stigmata.
 */
object OfflineApparitionsAndStigmataExpansion {

    private val ART_GUADALUPE = R.drawable.img_classical_guadalupe_roses_1798052163654
    private val ART_LOURDES = R.drawable.img_classical_lourdes_grotto_1798052167724
    private val ART_ANNUNC = R.drawable.img_classical_annunciation_1798037954451
    private val ART_SAINTS = R.drawable.img_classical_saints_communion_1798052165971
    private val ART_SHEPHERD = R.drawable.img_classical_good_shepherd_1798037955611
    private val ART_MASS = R.drawable.img_classical_holy_mass_1798052168275
    private val ART_EARTH = R.drawable.img_earth_garden_1798035484558

    private fun app(
        id: String, tEn: String, tEs: String, locEn: String, locEs: String, yr: Int,
        status: ApparitionStatus, visEn: String, visEs: String,
        sumEn: String, sumEs: String, msgEn: String, msgEs: String,
        qEn: String, qEs: String, art: Int, wiki: String
    ) = CompendiumApparition(
        id = id, titleEn = tEn, titleEs = tEs, locationEn = locEn, locationEs = locEs,
        year = yr, status = status, visionaryEn = visEn, visionaryEs = visEs,
        summaryEn = sumEn, summaryEs = sumEs, messageEn = msgEn, messageEs = msgEs,
        quoteEn = qEn, quoteEs = qEs, artworkRes = art, wikiSlugEn = wiki
    )

    fun subjectKindFor(app: CompendiumApparition): ApparitionSubjectKind {
        val id = app.id.lowercase()
        return when {
            id.startsWith("app_jesus_") -> ApparitionSubjectKind.JESUS
            id.startsWith("app_saint_") -> ApparitionSubjectKind.SAINT
            id.startsWith("app_angel_") -> ApparitionSubjectKind.ANGEL
            else -> ApparitionSubjectKind.MARIAN
        }
    }

    val additionalApparitions: List<CompendiumApparition> = listOf(
        // === ADDITIONAL MARIAN APPARITIONS ===
        app(
            "app_champion_good_help", "Our Lady of Champion (Good Help)", "Nuestra Señora del Buen Socorro (Champion)",
            "Wisconsin, United States", "Wisconsin, Estados Unidos", 1859, ApparitionStatus.OFFICIAL_APPROVED,
            "Adele Brise", "Adele Brise",
            "The first Marian apparition in the United States officially approved by the Catholic Church (2010). Mary appeared in radiant white to Belgian immigrant Adele Brise, asking her to gather children in the wild country and teach them faith, kindness, and the sacraments.",
            "Primera aparición mariana aprobada oficialmente en Estados Unidos (2010). María apareció vestida de blanco a Adele Brise pidiéndole enseñar la fe y el amor a los niños de la región.",
            "Gather the children in this wild country and teach them what they should know for salvation—go and fear nothing, I will help you.",
            "Reúne a los niños de esta tierra y enséñales el camino del amor y la fe; no temas nada, yo te ayudaré.",
            "Go and fear nothing; I will help you teach with love.", "Ve y no temas nada; yo te ayudaré a enseñar con amor.",
            ART_LOURDES, "National_Shrine_of_Our_Lady_of_Champion"
        ),
        app(
            "app_pontmain", "Our Lady of Hope (Pontmain)", "Nuestra Señora de la Esperanza (Pontmain)",
            "Pontmain, France", "Pontmain, Francia", 1871, ApparitionStatus.OFFICIAL_APPROVED,
            "Eugène & Joseph Barbedette and Village Children", "Eugène, Joseph Barbedette y Niños",
            "During the Franco-Prussian War, children saw Mary in a star-studded deep blue gown holding a radiant red cross beneath a glowing banner reading 'Pray, my children, God will hear you in time.' That night the advancing army halted peacefully.",
            "Durante la guerra franco-prusiana, varios niños vieron a María con manto azul estrellado y un mensaje luminoso: «Oren, hijos míos, Dios les escuchará pronto». Esa misma noche el ejército detuvo su avance.",
            "Pray, my children; God will answer you in a little while—My Son allows Himself to be moved by compassion.",
            "Oren, hijos míos; Dios les escuchará muy pronto: mi Hijo se deja conmover por el amor.",
            "Pray with hope; Christ's heart is moved by gentle trust.", "Oren con esperanza; el corazón de Cristo se conmueve con confianza.",
            ART_ANNUNC, "Our_Lady_of_Pontmain"
        ),
        app(
            "app_pellevoisin", "Our Lady of Mercy (Pellevoisin)", "Nuestra Señora de la Misericordia (Pellevoisin)",
            "Pellevoisin, France", "Pellevoisin, Francia", 1876, ApparitionStatus.OFFICIAL_APPROVED,
            "Estelle Faguette", "Estelle Faguette",
            "When Estelle lay dying of tuberculosis, Mary appeared fifteen times, healing her completely and revealing the Scapular of the Sacred Heart—received with Vatican pastoral nihil obstat in 2024.",
            "Cuando Estelle agonizaba de tuberculosis, María se apareció quince veces sanándola y mostrando el Escapulario del Sagrado Corazón; recibió nihil obstat pastoral del Vaticano en 2024.",
            "Be calm, my child; have patience and trust in the merciful Heart of my Son.",
            "Ten calma, hija mía; ten paciencia y confía en el Corazón misericordioso de mi Hijo.",
            "I am all-merciful and my Son's Heart overflows with peace.", "Soy toda misericordia y el Corazón de mi Hijo rebosa paz.",
            ART_LOURDES, "Our_Lady_of_Pellevoisin"
        ),
        app(
            "app_la_vang", "Our Lady of La Vang", "Nuestra Señora de La Vang",
            "Quảng Trị, Vietnam", "Quảng Trị, Vietnam", 1798, ApparitionStatus.OFFICIAL_APPROVED,
            "Persecuted Vietnamese Christian Families", "Familias Cristianas Perseguidas de Vietnam",
            "While families hid in dense rainforest during persecution, suffering fever and hunger, Mary appeared in a traditional Vietnamese áo dài holding the Child Jesus, showing them healing medicinal leaves in the jungle.",
            "Mientras familias se refugiaban en la selva perseguidas y enfermas, María apareció vestida con el tradicional áo dài sosteniendo al Niño Jesús, mostrándoles hojas medicinales para sanar.",
            "I have heard your prayers; from now on, all who come to pray here will find comfort and strength.",
            "He escuchado sus oraciones; quienes acudan aquí con fe hallarán consuelo y fortaleza.",
            "Even in the darkest forest, God provides healing and refuge.", "Aun en la selva más oscura, Dios ofrece sanación y refugio.",
            ART_EARTH, "Our_Lady_of_La_Vang"
        ),
        app(
            "app_laus", "Our Lady of Laus (Refuge of Sinners)", "Nuestra Señora de Laus",
            "Saint-Étienne-le-Laus, France", "Saint-Étienne-le-Laus, Francia", 1664, ApparitionStatus.OFFICIAL_APPROVED,
            "Venerable Benoîte Rencurel", "Venerable Benoîte Rencurel",
            "Over 54 years (1664–1718)—officially approved by the Church in 2008—Mary guided humble shepherdess Benoîte to welcome pilgrims into reconciliation, gentleness, and joyful conversion.",
            "Durante 54 años (aprobada oficialmente en 2008), María guió a la pastora Benoîte a acoger a peregrinos hacia la reconciliación, la ternura y la paz del corazón.",
            "Reconcile with God, with your neighbor, and with yourself through patient mercy.",
            "Reconcíliense con Dios, con el prójimo y consigo mismos mediante la misericordia.",
            "Mercy is always open like an Alpine valley in spring.", "La misericordia siempre está abierta como un valle en primavera.",
            ART_LOURDES, "Our_Lady_of_Laus"
        ),

        // === JESUS (CHRISTOLOGICAL) APPARITIONS ===
        app(
            "app_jesus_sacred_heart", "Jesus Reveals the Sacred Heart (Paray-le-Monial)", "Apariciones del Sagrado Corazón de Jesús",
            "Paray-le-Monial, France", "Paray-le-Monial, Francia", 1673, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Margaret Mary Alacoque", "Santa Margarita María de Alacoque",
            "In a series of Church-approved visions (1673–1675), Jesus revealed His radiant Sacred Heart crowned with thorns and blazing with love for humanity, calling the world away from coldness toward tender love and mercy.",
            "En visiones aprobadas por la Iglesia (1673–1675), Jesús mostró su Sagrado Corazón ardiendo de amor por la humanidad, invitando al mundo a responder con amor, gratitud y compasión.",
            "Behold this Heart which has so loved humanity that it spared nothing to pour out its love.",
            "He aquí este Corazón que tanto ha amado a la humanidad que nada se reservó para entregarse por amor.",
            "My Heart burns with love for every single soul.", "Mi Corazón arde de amor por cada persona.",
            ART_SHEPHERD, "Sacred_Heart"
        ),
        app(
            "app_jesus_divine_mercy", "Jesus of Divine Mercy (Płock & Vilnius)", "Jesús de la Divina Misericordia",
            "Płock & Vilnius, Poland/Lithuania", "Płock y Vilna, Polonia/Lituania", 1931, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Maria Faustina Kowalska", "Santa María Faustina Kowalska",
            "On February 22, 1931, Jesus appeared to St. Faustina in white garments with pale and red rays of mercy streaming from His Heart, asking for the image inscribed 'Jesus, I trust in You' and inspiring Divine Mercy Sunday worldwide.",
            "El 22 de febrero de 1931, Jesús apareció a Santa Faustina vestido de blanco con rayos pálido y rojo brotando de su Corazón, pidiendo la inscripción «Jesús, en Ti confío».",
            "Mankind will not find peace until it turns with trust to My mercy. Tell aching hearts to snuggle close to My merciful Heart.",
            "La humanidad no hallará paz hasta que se vuelva con confianza a mi misericordia.",
            "Jesus, I trust in You—My mercy is greater than every fear.", "Jesús, en Ti confío: mi misericordia es más grande que todo temor.",
            ART_SHEPHERD, "Divine_Mercy"
        ),
        app(
            "app_jesus_san_damiano", "Christ Speaks from the San Damiano Cross", "Cristo Habla desde la Cruz de San Damián",
            "Assisi, Italy", "Asís, Italia", 1205, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Francis of Assisi", "San Francisco de Asís",
            "While young Francis prayed in a crumbling wayside chapel, the painted Christ on the Byzantine crucifix came alive and spoke gently three times, launching the Franciscan renewal of peace, poverty, and care for creation.",
            "Mientras el joven Francisco oraba en una ermita en ruinas, Cristo le habló tres veces desde el crucifijo bizantino, iniciando la renovación franciscana de paz y amor a toda la creación.",
            "Francis, go and repair My house, which, as you see, is falling into ruin.",
            "Francisco, ve y repara mi casa, que como ves está en ruinas.",
            "Repair the world with humility, joy, and care for all creation.", "Repara el mundo con humildad, alegría y cuidado por toda la creación.",
            ART_EARTH, "San_Damiano_Cross"
        ),
        app(
            "app_jesus_damascus", "The Risen Jesus Appears to Saul (Damascus Road)", "Jesús Resucitado Aparece a Saulo (Damasco)",
            "Road to Damascus, Syria", "Camino a Damasco, Siria", 34, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Paul the Apostle (Acts 9)", "San Pablo Apóstol (Hechos 9)",
            "Recorded in Sacred Scripture (Acts 9, 22, 26), the Risen Christ appeared in dazzling heavenly light to Saul of Tarsus, transforming a fierce persecutor into St. Paul, Apostle of Grace to all nations.",
            "Narrado en la Sagrada Escritura (Hechos 9), Cristo resucitado apareció en luz celestial a Saulo de Tarso, transformándolo en San Pablo, Apóstol de la gracia para todas las naciones.",
            "Saul, Saul, why do you persecute Me? Rise and enter the city, and you will be told your mission of light.",
            "Saulo, Saulo, ¿por qué me persigues? Levántate y serás instrumento elegido para llevar mi luz a las naciones.",
            "Grace can transform any past into a radiant future of love.", "La gracia puede transformar cualquier pasado en un futuro de luz.",
            ART_MASS, "Conversion_of_Paul_the_Apostle"
        ),
        app(
            "app_jesus_julian_norwich", "Showings of Divine Love (Julian of Norwich)", "Revelaciones del Amor Divino (Juliana de Norwich)",
            "Norwich, England", "Norwich, Inglaterra", 1373, ApparitionStatus.OFFICIAL_APPROVED,
            "Julian of Norwich", "Juliana de Norwich",
            "During grave illness, Julian received sixteen radiant visions of Christ's compassion—including holding a tiny hazelnut representing all creation, sustained solely because God loves it.",
            "Durante una grave enfermedad, Juliana recibió dieciséis visiones de la compasión de Cristo, contemplando la creación entera sostenida en la palma de Dios únicamente por su amor.",
            "All shall be well, and all shall be well, and all manner of thing shall be well.",
            "Todo saldrá bien, todo saldrá bien, y toda clase de cosas saldrán bien.",
            "Love was His meaning—before He made us, He loved us.", "El amor es su sentido: antes de crearnos, ya nos amaba.",
            ART_SHEPHERD, "Julian_of_Norwich"
        ),
        app(
            "app_jesus_thomas_aquinas", "Christ Speaks to St. Thomas Aquinas (Naples)", "Cristo Habla a Santo Tomás de Aquino",
            "Naples, Italy", "Nápoles, Italia", 1273, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Thomas Aquinas", "Santo Tomás de Aquino",
            "While St. Thomas prayed weeping before the crucifix in San Domenico Maggiore after writing on the Eucharist, witnesses heard Christ praise his writings and offer any reward—to which Thomas answered simply: 'Nothing but You, Lord.'",
            "Mientras Santo Tomás oraba ante el crucifijo en Nápoles, testigos oyeron a Cristo alabar sus escritos y ofrecerle cualquier recompensa; Tomás respondió: «Nada sino Tú mismo, Señor».",
            "You have written well of Me, Thomas. What reward will you have for your labor?",
            "Has escrito bien de mí, Tomás. ¿Qué recompensa deseas por tu labor?",
            "Non nisi Te, Domine — Nothing but You, Lord.", "Nada sino Tú, Señor.",
            ART_MASS, "Thomas_Aquinas"
        ),
        app(
            "app_jesus_child_anthony", "The Christ Child Appears to St. Anthony of Padua", "El Niño Jesús Aparece a San Antonio de Padua",
            "Camposampiero, Italy", "Camposampiero, Italia", 1231, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Anthony of Padua & Count Tiso", "San Antonio de Padua y el Conde Tiso",
            "Shortly before his death, St. Anthony's host Count Tiso looked through a doorway bathed in golden light and beheld the Child Jesus smiling warmly and embracing St. Anthony's neck.",
            "Poco antes de partir al cielo, el conde Tiso vio la habitación de San Antonio iluminada y al Niño Jesús abrazando con dulzura al santo predicador.",
            "The Almighty enters the world with the tenderness of a little child so no one need ever fear approaching God.",
            "El Todopoderoso entra al mundo con la ternura de un niño para que nadie tema acercarse a Dios.",
            "Hold Christ gently in your arms through love for the little ones.", "Abraza a Cristo sirviendo con ternura a los más pequeños.",
            ART_SHEPHERD, "Anthony_of_Padua"
        ),

        // === SAINT APPARITIONS ===
        app(
            "app_saint_joseph_cotignac", "Apparition of Saint Joseph at Cotignac", "Aparición de San José en Cotignac",
            "Cotignac, Provence, France", "Cotignac, Provenza, Francia", 1660, ApparitionStatus.OFFICIAL_APPROVED,
            "Gaspard Ricard", "Gaspard Ricard",
            "The only Church-approved solo apparition of Saint Joseph! On a scorching June afternoon, a parched young shepherd named Gaspard saw a dignified man point to a huge boulder and say 'I am Joseph; lift it and you will drink.' Beneath it gushed a cool spring that still flows today.",
            "¡La única aparición individual de San José aprobada por la Iglesia! A un pastor sediento bajo el calor de junio, San José le indicó levantar una roca pesada bajo la cual brotó un manantial cristalino que aún fluye hoy.",
            "I am Joseph. Lift this stone with trust, and living water will refresh you and all who come here.",
            "Soy José. Levanta esta piedra con confianza y brotará agua fresca para ti y para quienes acudan aquí.",
            "Quiet, faithful fatherhood opens springs in dry deserts.", "La paternidad fiel y silenciosa abre manantiales en el desierto.",
            ART_SAINTS, "Cotignac"
        ),
        app(
            "app_saint_knock_joseph_john", "St. Joseph & St. John the Evangelist at Knock", "San José y San Juan Evangelista en Knock",
            "Knock, County Mayo, Ireland", "Knock, Irlanda", 1879, ApparitionStatus.OFFICIAL_APPROVED,
            "15 Villagers (Ages 5 to 74)", "15 Aldeanos (de 5 a 74 años)",
            "In pouring Irish rain, fifteen witnesses stood for two hours gazing at a silent luminous tableau on the church gable: Mary flanked by Saint Joseph bowing respectfully and Saint John the Evangelist holding an open Gospel beside the Lamb of God.",
            "Bajo la lluvia en Irlanda, quince testigos contemplaron durante dos horas a María acompañada por San José y San Juan Evangelista con el Evangelio abierto junto al Cordero de Dios.",
            "A silent, scriptural vision of the Holy Family, the Gospel, and the Lamb bringing hope to a famine-weary people.",
            "Una visión silenciosa y bíblica de la Sagrada Familia, el Evangelio y el Cordero llevando esperanza a un pueblo sufrido.",
            "In quiet communion, Scripture and prayer renew weary hearts.", "En serena comunión, la Escritura y la oración renuevan el alma.",
            ART_MASS, "Knock_Shrine"
        ),
        app(
            "app_saint_joan_catherine_margaret", "St. Catherine & St. Margaret Appear to St. Joan of Arc", "Santa Catalina y Santa Margarita a Santa Juana de Arco",
            "Domrémy, France", "Domrémy, Francia", 1425, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Joan of Arc", "Santa Juana de Arco",
            "Starting at age thirteen in her father's garden, young Joan experienced radiant heavenly counsel from St. Michael, St. Catherine of Alexandria, and St. Margaret of Antioch guiding her courage, integrity, and compassion.",
            "Desde los trece años en el jardín familiar, Juana recibió consejo luminoso de San Miguel, Santa Catalina de Alejandría y Santa Margarita de Antioquía, guiando su valentía y fidelidad.",
            "Be good, go to church, love truth, and walk without fear—God is with the humble.",
            "Sé buena, ama la verdad y camina sin miedo: Dios acompaña a los humildes.",
            "I am not afraid; I was born to walk in God's light.", "No tengo miedo; nací para caminar en la luz de Dios.",
            ART_SAINTS, "Joan_of_Arc"
        ),
        app(
            "app_saint_peter_paul_dominic", "St. Peter & St. Paul Appear to St. Dominic", "San Pedro y San Pablo Aparecen a Santo Domingo",
            "St. Peter's Basilica, Rome", "Basílica de San Pedro, Roma", 1216, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Dominic de Guzmán", "Santo Domingo de Guzmán",
            "While praying in Rome for the mission of the Order of Preachers, St. Dominic beheld Apostles Peter and Paul handing him a pilgrim's staff and the Book of the Gospels, sending him out to preach mercy and truth.",
            "Mientras oraba en Roma, Santo Domingo contempló a los apóstoles San Pedro y San Pablo entregándole el bastón de peregrino y el libro de los Evangelios para predicar la misericordia.",
            "Go and preach, for you have been chosen by God to share the joyful Gospel with gentleness.",
            "Ve y predica, pues has sido llamado a compartir el Evangelio con dulzura y verdad.",
            "Speak of God with truth and speak to God with love.", "Habla de Dios con verdad y habla a Dios con amor.",
            ART_SAINTS, "Saint_Dominic"
        ),
        app(
            "app_saint_bosco_savio", "St. Dominic Savio Appears in Dream to St. John Bosco", "Santo Domingo Savio en Visión a San Juan Bosco",
            "Turin, Italy", "Turín, Italia", 1876, ApparitionStatus.OFFICIAL_APPROVED,
            "St. John Bosco", "San Juan Bosco",
            "Nineteen years after teenage saint Dominic Savio died, St. John Bosco experienced a radiant, comforting vision of his former student surrounded by joyful youths in heaven, affirming that kindness and cheerful holiness save young hearts.",
            "Diecinueve años después de la muerte del joven Santo Domingo Savio, San Juan Bosco tuvo una luminosa visión de su alumno en la alegría del cielo confirmando su misión juvenil.",
            "Stay joyful, serve the young with kindness, and remember heaven's peace is brighter than any earthly sorrow.",
            "Permanezcan alegres, sirvan a los jóvenes con bondad y recuerden que la paz del cielo supera toda tristeza.",
            "Holiness consists in being always cheerful in God's love.", "La santidad consiste en estar siempre alegres en el amor de Dios.",
            ART_SAINTS, "Dominic_Savio"
        ),

        // === ANGEL APPARITIONS ===
        app(
            "app_angel_michael_gargano", "Apparition of St. Michael the Archangel (Monte Gargano)", "Aparición de San Miguel Arcángel (Monte Gargano)",
            "Monte Sant'Angelo, Italy", "Monte Sant'Angelo, Italia", 490, ApparitionStatus.OFFICIAL_APPROVED,
            "Bishop St. Laurence Maiorano & Townsfolk", "Obispo San Lorenzo Maiorano y Fieles",
            "One of the oldest Church-approved angelic shrines in Europe (490–493 AD). Archangel Michael appeared to Bishop Laurence consecrating the mountain grotto as a sanctuary of protection, mercy, and peace where millions still make pilgrimage.",
            "Uno de los santuarios angélicos aprobados más antiguos de Europa (490–493). San Miguel Arcángel apareció al obispo San Lorenzo consagrando la gruta como lugar de amparo, misericordia y paz.",
            "I am Michael the Archangel, who stand always in the presence of God; this mountain cave is dedicated to prayer and forgiveness.",
            "Soy el Arcángel Miguel, que estoy siempre en la presencia de Dios; esta gruta es casa de oración y perdón.",
            "Who is like God? Walk sheltered beneath heavenly wings.", "¿Quién como Dios? Camina amparado bajo la luz celestial.",
            ART_ANNUNC, "Sanctuary_of_Monte_Sant%27Angelo"
        ),
        app(
            "app_angel_mont_saint_michel", "St. Michael Appears at Mont-Saint-Michel", "San Miguel Arcángel en el Monte Saint-Michel",
            "Normandy, France", "Normandía, Francia", 708, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Aubert, Bishop of Avranches", "San Huberto (Auberto), Obispo de Avranches",
            "Archangel Michael appeared three times to Bishop Aubert, directing him to build a sanctuary on the tidal island rock off Normandy—becoming one of Christendom's most beloved beacons of spiritual courage.",
            "San Miguel Arcángel se apareció tres veces al obispo Auberto pidiéndole construir un santuario sobre el islote de mareas en Normandía, faro de fe y valentía por más de mil años.",
            "Build a house of prayer upon the sea-girt rock where heaven and ocean meet in praise.",
            "Construye una casa de oración sobre la roca junto al mar donde cielo y océano alaban a Dios.",
            "Stand steady upon the Rock even when the tides rise.", "Permanece firme sobre la Roca aun cuando suba la marea.",
            ART_ANNUNC, "Mont-Saint-Michel"
        ),
        app(
            "app_angel_peace_fatima", "The Angel of Peace Appears at Fatima", "El Ángel de la Paz en Fátima",
            "Loca do Cabeço, Fatima, Portugal", "Loca do Cabeço, Fátima, Portugal", 1916, ApparitionStatus.OFFICIAL_APPROVED,
            "Lucía, St. Francisco & St. Jacinta Marto", "Lucía, San Francisco y Santa Jacinta Marto",
            "One year before Our Lady of Fatima, a luminous crystal-bright angel appeared three times to the three shepherd children, introducing himself as the Angel of Peace and teaching them humble prayers of adoration and peace for the world.",
            "Un año antes de Nuestra Señora de Fátima, un ángel luminoso apareció tres veces a los tres pastorcitos presentándose como el Ángel de la Paz y enseñándoles a adorar a Dios y orar por la paz.",
            "Do not be afraid! I am the Angel of Peace. Pray with me: My God, I believe, I adore, I hope, and I love You.",
            "¡No teman! Soy el Ángel de la Paz. Oren conmigo: Dios mío, yo creo, adoro, espero y te amo.",
            "Be gentle makers of peace through humble prayer.", "Sean humildes constructores de paz mediante la oración.",
            ART_ANNUNC, "Angel_of_Portugal"
        ),
        app(
            "app_angel_gabriel_annunciation", "Archangel Gabriel at the Annunciation (Nazareth)", "Arcángel Gabriel en la Anunciación (Nazaret)",
            "Nazareth, Galilee", "Nazaret, Galilea", 1, ApparitionStatus.OFFICIAL_APPROVED,
            "Blessed Virgin Mary (Luke 1:26–38)", "Santísima Virgen María (Lucas 1:26–38)",
            "Recorded in the Gospel of Luke, Archangel Gabriel greeted young Mary in Nazareth with the joyful news of the Incarnation—respecting her free 'yes' that opened the door of salvation to the entire world.",
            "Narrado en el Evangelio de San Lucas, el Arcángel Gabriel saludó a María en Nazaret anunciando la Encarnación y respetando su libre «hágase» lleno de amor.",
            "Hail, full of grace, the Lord is with you! Do not be afraid—nothing will be impossible with God.",
            "¡Alégrate, llena de gracia, el Señor está contigo! No temas, porque nada es imposible para Dios.",
            "Nothing will be impossible with God (Luke 1:37).", "Nada es imposible para Dios (Lucas 1:37).",
            ART_ANNUNC, "Annunciation"
        ),
        app(
            "app_angel_raphael_tobias", "Archangel Raphael Walks with Tobias (Book of Tobit)", "El Arcángel Rafael Camina con Tobías",
            "Nineveh & Ecbatana (Scripture)", "Nínive y Ecbatana (Escritura)", -600, ApparitionStatus.OFFICIAL_APPROVED,
            "Tobit, Tobias & Sarah (Book of Tobit)", "Tobit, Tobías y Sara (Libro de Tobías)",
            "In the Biblical Book of Tobit, Archangel Raphael ('God Heals') disguised himself as a friendly traveler to protect young Tobias, heal Sarah's grief, restore Tobit's eyesight, and teach that God sends angels alongside our daily journeys.",
            "En el Libro bíblico de Tobías, el Arcángel Rafael («Dios sana») caminó como compañero de viaje protegiendo a Tobías, sanando a Sara y devolviendo la vista a Tobit.",
            "I am Raphael, one of the seven angels who stand before the glory of the Lord. Bless God and proclaim His wonders!",
            "Soy Rafael, uno de los siete ángeles que están ante la gloria del Señor. ¡Bendigan a Dios y anuncien sus maravillas!",
            "God's healing angels travel quietly beside every pilgrim.", "Los ángeles sanadores de Dios caminan discretamente a tu lado.",
            ART_EARTH, "Raphael_(archangel)"
        ),
        app(
            "app_angel_frances_of_rome", "Guardian Angel Visions of St. Frances of Rome", "Visiones del Ángel Guardián de Santa Francisca Romana",
            "Rome, Italy", "Roma, Italia", 1414, ApparitionStatus.OFFICIAL_APPROVED,
            "St. Frances of Rome", "Santa Francisca Romana",
            "For nearly thirty years, married mother and caregiver of the poor St. Frances of Rome beheld her radiant Guardian Angel walking visibly beside her—lighting her way in the dark while she tended plague victims and orphans.",
            "Durante casi treinta años, Santa Francisca Romana—esposa, madre y servidora de los pobres—contempló a su Ángel de la Guarda caminando a su lado mientras atendía enfermos y huérfanos.",
            "Our Guardian Angels never grow weary of guiding us toward kindness, patience, and service to the poor.",
            "Nuestros Ángeles de la Guarda jamás se cansan de guiarnos hacia la bondad, la paciencia y el servicio.",
            "You never walk in darkness when love lights your hands.", "Nunca caminas en oscuridad cuando el amor ilumina tus manos.",
            ART_SAINTS, "Frances_of_Rome"
        )
    )

    /**
     * Comprehensive bilingual compendium of both well-known canonized stigmatics and
     * lesser-known / historical / reported religious stigmata.
     */
    private val coreStigmata: List<StigmataRecord> = listOf(
        // === WELL-KNOWN / CANONIZED & CHURCH-RECOGNIZED ===
        StigmataRecord(
            id = "stig_francis_assisi",
            nameEn = "St. Francis of Assisi",
            nameEs = "San Francisco de Asís",
            years = "1224–1226",
            locationEn = "Mount La Verna, Tuscany, Italy",
            locationEs = "Monte La Verna, Toscana, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Visible 5 Wounds (First Recorded Historical Stigmatic)",
            typeEs = "5 Llagas Visibles (Primer Estigmatizado Histórico Documentado)",
            summaryEn = "During a 40-day fast on Mount La Verna in September 1224, St. Francis experienced a vision of a six-winged seraph bearing the crucified Christ and received the visible wounds in his hands, feet, and side—attested by St. Bonaventure, Brother Leo, and Pope Alexander IV.",
            summaryEs = "Durante un ayuno de 40 días en el Monte La Verna en 1224, San Francisco contempló un serafín crucificado y recibió las cinco llagas visibles en manos, pies y costado, atestiguadas por el hermano León y San Buenaventura.",
            spiritualMeaningEn = "St. Francis hid the wounds in deep humility and immediately composed his 'Praises of God' and 'Canticle of the Creatures'—showing that sharing Christ's cross overflows into love for all creation.",
            spiritualMeaningEs = "Francisco ocultó las heridas con humildad y compuso el Cántico de las Criaturas, mostrando que unirse a Cristo florece en amor hacia toda la creación.",
            artworkRes = ART_EARTH,
            wikiSlug = "Francis_of_Assisi"
        ),
        StigmataRecord(
            id = "stig_padre_pio",
            nameEn = "St. Pio of Pietrelcina (Padre Pio)",
            nameEs = "San Pío de Pietrelcina (Padre Pío)",
            years = "1918–1968 (50 Years)",
            locationEn = "San Giovanni Rotondo, Italy",
            locationEs = "San Giovanni Rotondo, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Visible 5 Wounds (Medically Examined • Vanished Without Scars at Death)",
            typeEs = "5 Llagas Visibles (Examinadas Médicamente • Desaparecieron sin Cicatriz al Morir)",
            summaryEn = "The first priest in recorded history to bear visible stigmata, examined repeatedly by skeptical and independent physicians (including Dr. Luigi Romanelli and Dr. Giorgio Festa). For fifty years the wounds never infected or healed until disappearing completely without scars on the day he died (Sept 23, 1968).",
            summaryEs = "Primer sacerdote documentado con estigmas visibles durante 50 años, examinados por numerosos médicos. Jamás se infectaron y desaparecieron por completo sin dejar cicatriz al fallecer en 1968.",
            spiritualMeaningEn = "Padre Pio begged to bear the wounds privately and spent up to 15 hours daily hearing confessions and building the Home for the Relief of Suffering hospital: 'Pray, hope, and don't worry.'",
            spiritualMeaningEs = "El Padre Pío fundó un gran hospital para los pobres y repetía siempre: «Reza, espera y no te preocupes».",
            artworkRes = ART_SAINTS,
            wikiSlug = "Padre_Pio"
        ),
        StigmataRecord(
            id = "stig_catherine_siena",
            nameEn = "St. Catherine of Siena (Doctor of the Church)",
            nameEs = "Santa Catalina de Siena (Doctora de la Iglesia)",
            years = "1375–1380",
            locationEn = "Church of Santa Cristina, Pisa, Italy",
            locationEs = "Iglesia de Santa Cristina, Pisa, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Invisible Stigmata (Became Visible Only After Her Death)",
            typeEs = "Estigmas Invisibles (Se Hicieron Visibles Solo Tras su Muerte)",
            summaryEn = "After receiving Holy Communion in Pisa in 1375, St. Catherine saw five crimson rays of light descend from the crucifix to her hands, feet, and heart. She immediately prayed that the wounds remain invisible so she would never draw attention away from Christ.",
            summaryEs = "Tras comulgar en Pisa en 1375, Santa Catalina vio cinco rayos luminosos del crucifijo tocar sus manos, pies y corazón, pidiendo al Señor que permanecieran invisibles por humildad.",
            spiritualMeaningEn = "Illustrates 'invisible stigmata'—deep union with Christ's compassion lived through peacemaking, nursing plague victims, and courageous truth.",
            spiritualMeaningEs = "Muestra los estigmas invisibles: unión interior con la compasión de Cristo vivida sirviendo a los enfermos y buscando la paz.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Catherine_of_Siena"
        ),
        StigmataRecord(
            id = "stig_rita_cascia",
            nameEn = "St. Rita of Cascia",
            nameEs = "Santa Rita de Casia",
            years = "1442–1457 (15 Years)",
            locationEn = "Cascia, Umbria, Italy",
            locationEs = "Casia, Umbría, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Crown-of-Thorns Forehead Stigmata (Partial Stigmata)",
            typeEs = "Estigma de la Espina en la Frente (Estigma Parcial)",
            summaryEn = "A widowed wife, mother, and Augustinian nun famed for forgiving her husband's killers, St. Rita received a single deep thorn wound on her forehead while meditating on Christ's Passion—bearing it patiently for fifteen years until her death.",
            summaryEs = "Esposa, madre y religiosa agustina célebre por perdonar a los asesinos de su esposo; recibió una profunda llaga de espina en la frente que llevó con serenidad quince años.",
            spiritualMeaningEn = "Patroness of impossible causes and marital reconciliation, proving forgiving love heals even the deepest wounds.",
            spiritualMeaningEs = "Patrona de las causas imposibles y la reconciliación familiar, testimonio del poder sanador del perdón.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Rita_of_Cascia"
        ),
        StigmataRecord(
            id = "stig_gemma_galgani",
            nameEn = "St. Gemma Galgani",
            nameEs = "Santa Gema Galgani",
            years = "1899–1903",
            locationEn = "Lucca, Tuscany, Italy",
            locationEs = "Lucca, Toscana, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Periodic Weekly Visible Stigmata (Thursday Evening to Friday)",
            typeEs = "Estigmas Visibles Periódicos (De Jueves por la Noche a Viernes)",
            summaryEn = "A joyful, humble orphaned laywoman in Lucca who regularly experienced visible stigmata from Thursday night to Friday afternoon, leaving pale white marks on Saturdays—documented closely by her spiritual director Venerable Germano Ruoppolo.",
            summaryEs = "Joven laica huérfana de Lucca que experimentaba estigmas visibles de jueves por la noche a viernes por la tarde, documentados por sus confesores y testigos cercanos.",
            spiritualMeaningEn = "Known as the 'Daughter of the Passion', Gemma paired extraordinary mysticism with ordinary everyday kindness, cheerfulness, and care for her younger siblings.",
            spiritualMeaningEs = "Unió su vida mística con la sencillez cotidiana, la alegría y el cuidado amoroso de su familia.",
            artworkRes = ART_LOURDES,
            wikiSlug = "Gemma_Galgani"
        ),
        StigmataRecord(
            id = "stig_veronica_giuliani",
            nameEn = "St. Veronica Giuliani",
            nameEs = "Santa Verónica Giuliani",
            years = "1697–1727 (30 Years)",
            locationEn = "Città di Castello, Italy",
            locationEs = "Città di Castello, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Visible 5 Wounds & Crown of Thorns (Strictly Tested by Bishop)",
            typeEs = "5 Llagas Visibles y Corona de Espinas (Examinadas por su Obispo)",
            summaryEn = "A Capuchin Poor Clare abbess who endured rigorous episcopal tests—including sealed bandages and isolation—to verify the authenticity of her stigmata, while keeping a monumental 22,000-page spiritual diary.",
            summaryEs = "Abadesa clarisa capuchina que superó rigurosas pruebas médicas y episcopales sobre sus estigmas mientras redactaba un monumental diario espiritual.",
            spiritualMeaningEn = "Remained an energetic, practical leader who improved her convent's water supply and welcomed the poor.",
            spiritualMeaningEs = "Mantuvo siempre un liderazgo práctico y generoso al servicio de los más necesitados.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Veronica_Giuliani"
        ),
        StigmataRecord(
            id = "stig_anne_catherine_emmerich",
            nameEn = "Blessed Anne Catherine Emmerich",
            nameEs = "Beata Ana Catalina Emmerick",
            years = "1812–1824",
            locationEn = "Dülmen, Westphalia, Germany",
            locationEs = "Dülmen, Westfalia, Alemania",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Visible Hands, Feet, Side, Forehead & Y-Shaped Chest Cross",
            typeEs = "Llagas Visibles en Manos, Pies, Costado, Frente y Cruz en el Pecho",
            summaryEn = "An Augustinian sister beatified by Pope St. John Paul II in 2004, examined by both Church and Prussian state medical commissions. Her visions of the Gospels and House of Mary near Ephesus inspired generations worldwide.",
            summaryEs = "Religiosa agustina beatificada en 2004, examinada por comisiones médicas oficiales; sus visiones del Evangelio y de la Casa de María en Éfeso inspiraron al mundo entero.",
            spiritualMeaningEn = "Beatified specifically for her heroic charity and patience during years of bedridden suffering, not merely her visions.",
            spiritualMeaningEs = "Fue beatificada sobre todo por su paciencia heroica y su caridad hacia todos los que la visitaban.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Anne_Catherine_Emmerich"
        ),
        StigmataRecord(
            id = "stig_mariam_baouardy",
            nameEn = "St. Mariam Baouardy (Little Arab)",
            nameEs = "Santa María de Jesús Crucificado (La Pequeña Árabe)",
            years = "1867–1878",
            locationEn = "Galilee / Pau, France / Bethlehem",
            locationEs = "Galilea / Pau, Francia / Belén",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Visible Hands, Feet & Pierced Heart (Canonized 2015)",
            typeEs = "Estigmas Visibles en Manos, Pies y Corazón (Canonizada en 2015)",
            summaryEn = "A Melkite Greek Catholic Carmelite from Galilee who bore visible stigmata, founded the Carmel of Bethlehem, and became a radiant bridge of peace between Eastern and Western Christians.",
            summaryEs = "Carmelita greco-católica melquita nacida en Galilea; llevó estigmas visibles, fundó el Carmelo de Belén y fue puente de unidad entre Oriente y Occidente.",
            spiritualMeaningEn = "Her beloved prayer to the Holy Spirit ('Holy Spirit, inspire me; Love of God, consume me') reflects pure joy and humility.",
            spiritualMeaningEs = "Su oración al Espíritu Santo («Espíritu Santo, inspírame») refleja alegría y abandono filial.",
            artworkRes = ART_EARTH,
            wikiSlug = "Mariam_Baouardy"
        ),
        StigmataRecord(
            id = "stig_catherine_ricci",
            nameEn = "St. Catherine of Ricci",
            nameEs = "Santa Catalina de Ricci",
            years = "1542–1554",
            locationEn = "Prato, Tuscany, Italy",
            locationEs = "Prato, Toscana, Italia",
            recognition = StigmataRecognition.KNOWN_RECOGNIZED,
            typeEn = "Weekly Passion Ecstasy & Visible Wounds",
            typeEs = "Éxtasis Semanal de la Pasión y Estigmas Visibles",
            summaryEn = "A Dominican prioress who experienced a weekly 28-hour Passion contemplation for twelve years while also corresponding wisely with bishops, popes (including St. Pius V), and grieving families.",
            summaryEs = "Priora dominica que vivió contemplaciones semanales de la Pasión durante doce años mientras aconsejaba con sabiduría a familias, obispos y papas.",
            spiritualMeaningEn = "Famous for saying that true mysticism always bears fruit in practical compassion and humility.",
            spiritualMeaningEs = "Enseñó que la verdadera vida mística siempre da frutos de compasión y humildad.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Catherine_of_Ricci"
        ),

        // === LESSER-KNOWN, HISTORICAL & REPORTED / UNOFFICIAL STIGMATA ===
        StigmataRecord(
            id = "stig_john_of_god",
            nameEn = "St. John of God (Lesser-Known Stigmatic)",
            nameEs = "San Juan de Dios (Estigma Poco Conocido)",
            years = "1539–1550",
            locationEn = "Granada, Spain",
            locationEs = "Granada, España",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Crown-of-Thorns Marks & Vision of Christ & Mary",
            typeEs = "Señales de la Corona de Espinas y Servicio a los Enfermos",
            summaryEn = "While widely known as the patron saint of hospitals and nurses, early biographies also report mystical thorn wounds and visions that strengthened St. John of God as he rescued patients from burning hospital wards.",
            summaryEs = "Muy conocido como patrono de hospitales y enfermeros, sus biografías tempranas también narran señales místicas de espinas que lo sostuvieron al rescatar enfermos.",
            spiritualMeaningEn = "Shows how mystical union with Christ immediately turns outward to feed, heal, and shelter the vulnerable.",
            spiritualMeaningEs = "Muestra cómo la unión con Cristo impulsa directamente a sanar y acoger al más vulnerable.",
            artworkRes = ART_SAINTS,
            wikiSlug = "John_of_God"
        ),
        StigmataRecord(
            id = "stig_lutgardis",
            nameEn = "St. Lutgardis of Aywières (Early Medieval Mystic)",
            nameEs = "Santa Lutgarda de Aywières (Mística Medieval)",
            years = "1216–1246",
            locationEn = "Brabant, Belgium",
            locationEs = "Brabante, Bélgica",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Bleeding Forehead & Side Marks (Pre-Modern Cistercian)",
            typeEs = "Señales en Frente y Costado (Mística Cisterciense)",
            summaryEn = "A lesser-known Belgian Cistercian nun and early pioneer of Sacred Heart devotion—contemporaries witnessed blood appearing on her forehead and hands during intense prayer for peace and the conversion of hearts.",
            summaryEs = "Monja cisterciense belga poco conocida y pionera de la devoción al Sagrado Corazón; testigos describieron señales de sangre durante su oración intensa por la paz.",
            spiritualMeaningEn = "Her spiritual motto was the exchange of hearts with Christ so we love others with His own patience.",
            spiritualMeaningEs = "Su lema espiritual fue el intercambio de corazones con Cristo para amar con su paciencia.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Lutgardis"
        ),
        StigmataRecord(
            id = "stig_alexandrina_balazar",
            nameEn = "Blessed Alexandrina Maria da Costa",
            nameEs = "Beata Alejandrina María da Costa",
            years = "1938–1955",
            locationEn = "Balazar, Portugal",
            locationEs = "Balazar, Portugal",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Invisible Friday Passion Stigmata & Eucharistic Mysticism",
            typeEs = "Estigmas Invisibles de los Viernes y Mística Eucarística",
            summaryEn = "Paralyzed at age 19 after leaping from a window to protect her dignity, Alexandrina lived 30 years bedridden with invisible stigmata—verified by physicians at the Foz do Douro clinic—offering joy and comfort to thousands of visitors.",
            summaryEs = "Paralizada a los 19 años al defender su dignidad, vivió 30 años en cama con estigmas invisibles examinados por médicos, ofreciendo consuelo y esperanza a miles de visitantes.",
            spiritualMeaningEn = "Beatified in 2004 as a witness that even profound physical limitation can radiate hope.",
            spiritualMeaningEs = "Beatificada en 2004 como testimonio de que la esperanza vence toda limitación.",
            artworkRes = ART_LOURDES,
            wikiSlug = "Alexandrina_of_Balazar"
        ),
        StigmataRecord(
            id = "stig_elena_aiello",
            nameEn = "Blessed Elena Aiello",
            nameEs = "Beata Elena Aiello",
            years = "1923–1961",
            locationEn = "Cosenza, Calabria, Italy",
            locationEs = "Cosenza, Calabria, Italia",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Good Friday Visible Stigmata & Crown of Thorns",
            typeEs = "Estigmas Visibles cada Viernes Santo y Corona de Espinas",
            summaryEn = "A lesser-known Calabrian nun beatified in 2011 who founded orphanages and homes for abandoned girls while bearing documented Good Friday stigmata every year for nearly forty years.",
            summaryEs = "Religiosa calabresa beatificada en 2011 que fundó orfanatos para niñas abandonadas mientras llevaba estigmas documentados cada Viernes Santo durante casi cuarenta años.",
            spiritualMeaningEn = "Her life paired silent mystical sharing in the Passion with tireless care for orphaned children.",
            spiritualMeaningEs = "Unió la contemplación de la Pasión con el servicio incansable a los niños huérfanos.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Elena_Aiello"
        ),
        StigmataRecord(
            id = "stig_marthe_robin",
            nameEn = "Venerable Marthe Robin",
            nameEs = "Venerable Marta Robin",
            years = "1930–1981 (50 Years)",
            locationEn = "Châteauneuf-de-Galaure, France",
            locationEs = "Châteauneuf-de-Galaure, Francia",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Reported Weekly Visible Stigmata (Declared Venerable 2014)",
            typeEs = "Estigmas Visibles Semanales Reportados (Venerable en 2014)",
            summaryEn = "A paralyzed French farmer's daughter who inspired the worldwide Foyers de Charité retreat communities from her darkened bedroom—visited by over 100,000 seekers, philosophers, and families seeking peace.",
            summaryEs = "Campesina francesa paralizada que inspiró los Hogares de Caridad en todo el mundo desde su habitación, recibiendo a más de 100,000 personas que buscaban consuelo y dirección.",
            spiritualMeaningEn = "Declared Venerable by Pope Francis in 2014 for her heroic virtue, hospitality, and joy.",
            spiritualMeaningEs = "Declarada Venerable en 2014 por sus virtudes heroicas, hospitalidad y alegría.",
            artworkRes = ART_LOURDES,
            wikiSlug = "Marthe_Robin"
        ),
        StigmataRecord(
            id = "stig_therese_neumann",
            nameEn = "Therese Neumann (Konnersreuth • Unofficial / Reported)",
            nameEs = "Teresa Neumann (Konnersreuth • Reportada / No Oficial)",
            years = "1926–1962",
            locationEn = "Konnersreuth, Bavaria, Germany",
            locationEs = "Konnersreuth, Baviera, Alemania",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Reported Visible Friday Stigmata (Under Ongoing Diocesan Cause)",
            typeEs = "Estigmas Visibles de Viernes Reportados (Causa Diocesana Abierta)",
            summaryEn = "One of the 20th century's most widely discussed reported stigmatics—a Bavarian villager who drew international medical and journalistic attention while bravely opposing Nazi ideology alongside journalist Fritz Gerlich.",
            summaryEs = "Una de las estigmatizadas reportadas más debatidas del siglo XX; joven bávara que se opuso con valentía al régimen nazi mientras su causa diocesana sigue bajo discernimiento.",
            spiritualMeaningEn = "Church authorities have not officially ruled on the supernatural origin of her stigmata; her diocesan cause opened in 2005 focusing on her charity and courage.",
            spiritualMeaningEs = "La Iglesia no ha emitido fallo oficial sobre el origen sobrenatural de los fenómenos; se estudia ante todo su caridad y valentía.",
            artworkRes = ART_SAINTS,
            wikiSlug = "Therese_Neumann"
        ),
        StigmataRecord(
            id = "stig_natuzza_evolo",
            nameEn = "Servant of God Natuzza Evolo (Reported)",
            nameEs = "Sierva de Dios Natuzza Evolo (Reportada)",
            years = "1936–2009",
            locationEn = "Paravati, Calabria, Italy",
            locationEs = "Paravati, Calabria, Italia",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Reported Lenten / Holy Week Stigmata (Diocesan Cause Opened 2019)",
            typeEs = "Estigmas Reportados en Cuaresma y Semana Santa (Causa Abierta en 2019)",
            summaryEn = "A humble married mother of five from southern Italy known for reported Lenten stigmata and decades of comforting grieving families, inspiring a major charitable foundation and senior care center.",
            summaryEs = "Humilde madre de cinco hijos en el sur de Italia conocida por estigmas reportados en Cuaresma y décadas consolando a familias en duelo.",
            spiritualMeaningEn = "Currently under careful diocesan discernment; remembered especially for humility, family devotion, and kindness to the elderly.",
            spiritualMeaningEs = "Actualmente en discernimiento diocesano; recordada por su humildad y amor a las familias y ancianos.",
            artworkRes = ART_LOURDES,
            wikiSlug = "Natuzza_Evolo"
        ),
        StigmataRecord(
            id = "stig_catalina_rivas_modern",
            nameEn = "Modern Reported & Unverified Cases (Discernment Guide)",
            nameEs = "Casos Modernos Reportados y No Verificados (Guía de Discernimiento)",
            years = "20th–21st Centuries",
            locationEn = "Worldwide (Bolivia, Italy, Philippines, Americas)",
            locationEs = "Todo el Mundo (Bolivia, Italia, Filipinas, América)",
            recognition = StigmataRecognition.LESSER_KNOWN_REPORTED,
            typeEn = "Reported / Unofficial — Church Medical & Spiritual Discernment",
            typeEs = "Reportados / No Oficiales — Discernimiento Médico y Espiritual",
            summaryEn = "Dozens of modern individuals worldwide (such as Catalina Rivas in Bolivia, Giorgio Bongiovanni, and lesser-known laypeople) have reported stigmata. The Church approaches every modern claim cautiously, requiring independent medical exams, psychological evaluation, and years of humble, obedient charity before any recognition.",
            summaryEs = "Decenas de personas contemporáneas en el mundo han reportado estigmas. La Iglesia examina cada caso con gran prudencia, exigiendo estudios médicos independientes, equilibrio psicológico y frutos de humildad y caridad.",
            spiritualMeaningEn = "Important faith note: Stigmata are private mystical signs—never required for Christian belief. True holiness is always measured by love of God and neighbor (1 Corinthians 13), not extraordinary phenomena.",
            spiritualMeaningEs = "Nota clave de fe: Los estigmas nunca son obligatorios para la fe cristiana. La verdadera santidad siempre se mide por el amor a Dios y al prójimo (1 Corintios 13).",
            artworkRes = ART_MASS,
            wikiSlug = "Stigmata"
        )
    )

    val allStigmata: List<StigmataRecord> by lazy {
        (coreStigmata + WebAppExpandedFeaturesLoader.stigmataDelta).distinctBy { it.id }
    }
}
