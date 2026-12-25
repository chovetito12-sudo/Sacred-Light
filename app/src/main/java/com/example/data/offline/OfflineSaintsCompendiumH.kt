package com.example.data.offline

import com.example.R
import com.example.data.model.CanonizationStatus
import com.example.data.model.CompendiumSaint
import com.example.data.model.SaintCategory

/**
 * Offline Compendium Expansion H:
 * 65+ Beatified / Blessed witnesses and additional Canonized Saints & Global Martyrs
 * spanning the 1st through 21st centuries, all bundled offline from install.
 */
object OfflineSaintsCompendiumH {

    private fun entry(
        id: String,
        nameEn: String,
        nameEs: String,
        titleEn: String,
        titleEs: String,
        month: Int,
        day: Int,
        yearDied: Int,
        eraEn: String,
        eraEs: String,
        martyr: Boolean,
        female: Boolean,
        cat: SaintCategory,
        patronEn: String,
        patronEs: String,
        bioEn: String,
        bioEs: String,
        quoteEn: String,
        quoteEs: String,
        status: CanonizationStatus,
        art: Int,
        wiki: String,
        artworkUrl: String? = null
    ) = CompendiumSaint(
        id = id,
        nameEn = nameEn,
        nameEs = nameEs,
        titleEn = titleEn,
        titleEs = titleEs,
        month = month,
        day = day,
        yearDied = yearDied,
        eraPlaceEn = eraEn,
        eraPlaceEs = eraEs,
        isMartyr = martyr,
        isFemale = female,
        category = cat,
        patronageEn = patronEn,
        patronageEs = patronEs,
        bioEn = bioEn,
        bioEs = bioEs,
        animatedSceneEn = "Golden light shines around $nameEn in $eraEn, illuminating a life of mercy, courage, and love of God.",
        animatedSceneEs = "Una luz dorada rodea a $nameEs en $eraEs, iluminando una vida de misericordia, valentía y amor a Dios.",
        quoteEn = quoteEn,
        quoteEs = quoteEs,
        artworkRes = art,
        wikiSlugEn = wiki,
        wikiSlugEs = wiki,
        canonizationStatus = status,
        artworkUrl = artworkUrl
    )

    val beatifiedAndGlobalSaints: List<CompendiumSaint> = listOf(
        entry(
            "bl_carlo_acutis", "Blessed Carlo Acutis", "Beato Carlo Acutis",
            "Youth Apostle of the Eucharist", "Joven Apóstol de la Eucaristía",
            10, 12, 2006, "Milan, Italy", "Milán, Italia", false, false, SaintCategory.YOUTH_FAMILY,
            "Youth, computer programmers & the internet", "Jóvenes, programadores e internet",
            "Italian teenager who loved soccer, computers, and the poor, cataloging Eucharistic miracles online before offering his leukemia for the Church.",
            "Adolescente italiano que amaba el fútbol, las computadoras y los pobres, catalogando milagros eucarísticos antes de ofrecer su enfermedad por la Iglesia.",
            "The Eucharist is my highway to heaven.", "La Eucaristía es mi autopista al cielo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Carlo_Acutis"
        ),
        entry(
            "bl_pier_giorgio_frassati", "Blessed Pier Giorgio Frassati", "Beato Pier Giorgio Frassati",
            "Man of the Beatitudes & Mountaineer", "Hombre de las Bienaventuranzas y Montañista",
            7, 4, 1925, "Turin, Italy", "Turín, Italia", false, false, SaintCategory.YOUTH_FAMILY,
            "Students, young adults & mountaineers", "Estudiantes, jóvenes y montañistas",
            "Joyful young mountaineer from Turin who secretly spent his allowance feeding the poor and caring for the sick in slums.",
            "Alegre joven montañista de Turín que gastaba en secreto sus ahorros alimentando a los pobres y visitando enfermos.",
            "Verso l'alto — to the heights!", "¡Verso l'alto — hacia lo alto!",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Pier_Giorgio_Frassati",
            "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Pier_Giorgio_Frassati.jpg/440px-Pier_Giorgio_Frassati.jpg"
        ),
        entry(
            "bl_chiara_badano", "Blessed Chiara Luce Badano", "Beata Chiara Luce Badano",
            "Radiant Youth Witness", "Testigo Juvenil Radiante",
            10, 29, 1990, "Sassello, Italy", "Sassello, Italia", false, true, SaintCategory.YOUTH_FAMILY,
            "Youth & those enduring illness", "Jóvenes y quienes padecen enfermedad",
            "Athletic, joyful Italian teenager who faced bone cancer without painkillers so she could stay lucid and offer her smile to Jesus.",
            "Alegre adolescente italiana que enfrentó el cáncer con una sonrisa luminosa, ofreciendo cada día con amor a Jesús.",
            "If You want it, Jesus, so do I.", "Si Tú lo quieres, Jesús, yo también lo quiero.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Chiara_Badano"
        ),
        entry(
            "bl_miguel_pro", "Blessed Miguel Agustín Pro", "Beato Miguel Agustín Pro",
            "Jesuit Priest & Martyr", "Sacerdote Jesuita y Mártir",
            11, 23, 1927, "Mexico City, Mexico", "Ciudad de México, México", true, false, SaintCategory.MARTYRS,
            "Persecuted Christians & Mexico", "Cristianos perseguidos y México",
            "Joyful Mexican Jesuit who disguised himself to bring sacraments to families during the Cristero persecution and forgave his executioners.",
            "Alegre jesuita mexicano que se disfrazaba para llevar los sacramentos a las familias perseguidas y perdonó a sus verdugos.",
            "Viva Cristo Rey!", "¡Viva Cristo Rey!",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Miguel_Pro",
            "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1c/Miguel_Agustin_Pro.jpg/440px-Miguel_Agustin_Pro.jpg"
        ),
        entry(
            "bl_solanus_casey", "Blessed Solanus Casey", "Beato Solano Casey",
            "Capuchin Porter & Healer", "Portero Capuchino y Sanador",
            7, 30, 1957, "Detroit, USA", "Detroit, EE. UU.", false, false, SaintCategory.AMERICAS_GLOBAL,
            "The sick, the anxious & Detroit", "Enfermos, afligidos y Detroit",
            "Humble Capuchin doorkeeper who welcomed thousands of visitors at St. Bonaventure Monastery, praying for miraculous healings and feeding the hungry.",
            "Humilde portero capuchino que recibía a miles de personas orando por sanaciones y dando de comer a los necesitados.",
            "Thank God ahead of time.", "Da gracias a Dios por adelantado.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_francis_assisi, "Solanus_Casey",
            "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d3/Solanus_Casey.jpg/440px-Solanus_Casey.jpg"
        ),
        entry(
            "bl_stanley_rother", "Blessed Stanley Rother", "Beato Stanley Rother",
            "Missionary Priest & Martyr", "Sacerdote Misionero y Mártir",
            7, 28, 1981, "Oklahoma & Guatemala", "Oklahoma y Guatemala", true, false, SaintCategory.AMERICAS_GLOBAL,
            "Missionaries & indigenous communities", "Misioneros y pueblos indígenas",
            "Oklahoma farm boy ordained a priest who learned Tz'utujil in Guatemala, translated the New Testament, and refused to abandon his flock.",
            "Sacerdote de Oklahoma que aprendió tz'utujil en Guatemala, tradujo el Nuevo Testamento y permaneció fiel junto a su pueblo.",
            "The shepherd cannot run at the first sign of danger.", "El pastor no puede huir ante el primer peligro.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Stanley_Rother"
        ),
        entry(
            "bl_michael_mcgivney", "Blessed Michael J. McGivney", "Beato Michael J. McGivney",
            "Parish Priest & Founder", "Párroco y Fundador",
            8, 13, 1890, "New Haven, USA", "New Haven, EE. UU.", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Widows, orphans & parish families", "Viudas, huérfanos y familias parroquiales",
            "Compassionate Connecticut parish priest who founded the Knights of Columbus to protect immigrant widows and orphans from poverty.",
            "Compasivo párroco que fundó los Caballeros de Colón para proteger a las viudas y huérfanos inmigrantes.",
            "Unity and charity strengthen every home.", "La unidad y la caridad fortalecen cada hogar.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Michael_J._McGivney",
            "https://upload.wikimedia.org/wikipedia/commons/thumb/3/38/Father_Michael_J._McGivney.jpg/440px-Father_Michael_J._McGivney.jpg"
        ),
        entry(
            "bl_fra_angelico", "Blessed Fra Angelico", "Beato Fra Angélico",
            "Dominican Painter of Heaven", "Pintor Dominico del Cielo",
            2, 18, 1455, "Florence, Italy", "Florencia, Italia", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Artists & sacred painters", "Artistas y pintores sagrados",
            "Dominican friar who prayed before every brushstroke, painting luminous frescoes of the Annunciation and saints in Florence and Rome.",
            "Fraile dominico que oraba antes de cada pincelada, pintando frescos luminosos de la Anunciación y los santos.",
            "To paint the things of Christ, one must live with Christ.", "Para pintar las cosas de Cristo, hay que vivir con Cristo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Fra_Angelico"
        ),
        entry(
            "bl_john_duns_scotus", "Blessed John Duns Scotus", "Beato Juan Duns Escoto",
            "Subtle Doctor & Marian Theologian", "Doctor Sutil y Teólogo Mariano",
            11, 8, 1308, "Scotland & Cologne", "Escocia y Colonia", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Theologians & defenders of Mary", "Teólogos y defensores de María",
            "Franciscan philosopher who brilliantly articulated the Immaculate Conception of Mary and the primacy of Christ's love in creation.",
            "Filósofo franciscano que explicó brillantemente la Inmaculada Concepción de María y la primacía del amor de Cristo.",
            "God loves first, and His love calls all creation into beauty.", "Dios ama primero, y su amor llama a toda la creación a la belleza.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_francis_assisi, "Duns_Scotus"
        ),
        entry(
            "bl_pauline_jaricot", "Blessed Pauline Jaricot", "Beata Paulina Jaricot",
            "Laywoman & Missionary Founder", "Laica y Fundadora Misionera",
            1, 9, 1862, "Lyon, France", "Lyon, Francia", false, true, SaintCategory.AMERICAS_GLOBAL,
            "World missions & the Living Rosary", "Misiones mundiales y Rosario Viviente",
            "French laywoman who founded the Society for the Propagation of the Faith and the Living Rosary to unite everyday workers in prayer.",
            "Laica francesa que fundó la Propagación de la Fe y el Rosario Viviente para unir a obreros y familias en oración.",
            "A single match can kindle a great fire of charity.", "Una sola chispa puede encender un gran fuego de caridad.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Pauline_Jaricot"
        ),
        entry(
            "bl_bartolo_longo", "Blessed Bartolo Longo", "Beato Bartolo Longo",
            "Apostle of the Rosary of Pompeii", "Apóstol del Rosario de Pompeya",
            10, 5, 1926, "Pompeii, Italy", "Pompeya, Italia", false, false, SaintCategory.MARIAN_VISIONARIES,
            "Converts, seekers & the Rosary", "Conversos, buscadores y el Rosario",
            "Former skeptic who returned to Christ through the Rosary, building the Shrine of Our Lady of Pompeii and homes for children of prisoners.",
            "Antiguo escéptico que regresó a Cristo por el Rosario, construyendo el Santuario de Pompeya y hogares para niños vulnerables.",
            "Whoever spreads the Rosary is saved.", "Quien propaga el Rosario camina en la luz de la salvación.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Bartolo_Longo"
        ),
        entry(
            "bl_franz_jagerstatter", "Blessed Franz Jägerstätter", "Beato Franz Jägerstätter",
            "Austrian Farmer, Father & Martyr", "Campesino Austriaco, Padre y Mártir",
            5, 21, 1943, "St. Radegund, Austria", "St. Radegund, Austria", true, false, SaintCategory.MARTYRS,
            "Conscience, fathers & peacemakers", "Conciencia, padres de familia y pacificadores",
            "Devoted husband and father of three daughters who refused to serve the Nazi military out of Christian conscience and died peacefully for truth.",
            "Esposo y padre fiel que se negó por conciencia cristiana a servir al régimen nazi, muriendo en paz por la verdad.",
            "Neither prison nor chains nor sentence of death can separate a soul from God's love.", "Ni la prisión ni la muerte pueden separar el alma del amor de Dios.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Franz_J%C3%A4gerst%C3%A4tter"
        ),
        entry(
            "bl_imelda_lambertini", "Blessed Imelda Lambertini", "Beata Imelda Lambertini",
            "Patroness of First Communicants", "Patrona de la Primera Comunión",
            5, 12, 1333, "Bologna, Italy", "Bolonia, Italia", false, true, SaintCategory.YOUTH_FAMILY,
            "First Communion children", "Niños de Primera Comunión",
            "Eleven-year-old girl whose deep longing to receive Jesus in the Eucharist led to a miraculous First Communion in Bologna.",
            "Niña de once años cuyo profundo amor por Jesús en la Eucaristía llevó a una milagrosa Primera Comunión en Bolonia.",
            "Tell me, can anyone receive Jesus into their heart and not overflow with joy?", "Dime, ¿puede alguien recibir a Jesús en su corazón y no desbordar de alegría?",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Imelda_Lambertini"
        ),
        entry(
            "bl_karl_austria", "Blessed Karl of Austria", "Beato Carlos de Austria",
            "Peacemaker Emperor & Father", "Emperador Pacificador y Padre",
            10, 21, 1922, "Austria & Madeira", "Austria y Madeira", false, false, SaintCategory.YOUTH_FAMILY,
            "Peacemakers & Christian leaders", "Pacificadores y gobernantes cristianos",
            "Last Emperor of Austria who worked tirelessly to end World War I, served his family with devotion, and accepted exile with forgiveness.",
            "Último emperador de Austria que luchó sin descanso por la paz en la Primera Guerra Mundial y aceptó el exilio perdonando.",
            "Now we must help each other get to heaven.", "Ahora debemos ayudarnos mutuamente a llegar al cielo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Charles_I_of_Austria"
        ),
        entry(
            "bl_frederic_ozanam", "Blessed Frédéric Ozanam", "Beato Federico Ozanam",
            "Scholar & Friend of the Poor", "Académico y Amigo de los Pobres",
            9, 8, 1853, "Paris, France", "París, Francia", false, false, SaintCategory.YOUTH_FAMILY,
            "Students & charitable outreach", "Estudiantes y obras de caridad",
            "Sorbonne professor and devoted husband who founded the Society of St. Vincent de Paul at age twenty to visit poor families in Paris.",
            "Profesor universitario y esposo fiel que fundó a los veinte años la Sociedad de San Vicente de Paúl para acompañar a familias pobres.",
            "Let us go to the poor.", "Vayamos hacia los pobres.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Fr%C3%A9d%C3%A9ric_Ozanam"
        ),
        entry(
            "bl_jose_gregorio", "Blessed José Gregorio Hernández", "Beato José Gregorio Hernández",
            "Doctor of the Poor", "El Médico de los Pobres",
            10, 26, 1919, "Caracas, Venezuela", "Caracas, Venezuela", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Physicians, patients & Venezuela", "Médicos, pacientes y Venezuela",
            "Beloved Venezuelan doctor and university professor who treated poor patients free of charge and even bought their medicines.",
            "Querido médico venezolano que atendía gratuitamente a los pobres y les compraba sus medicinas con humildad cristiana.",
            "Healing the body with science and the heart with Christ's mercy.", "Sanar el cuerpo con ciencia y el corazón con la misericordia de Cristo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Jos%C3%A9_Gregorio_Hern%C3%A1ndez"
        ),
        entry(
            "bl_laura_vicuna", "Blessed Laura Vicuña", "Beata Laura Vicuña",
            "Young Daughter of Sacrificial Love", "Joven Hija de Amor Sacrificial",
            1, 22, 1904, "Chile & Argentina", "Chile y Argentina", false, true, SaintCategory.YOUTH_FAMILY,
            "Abused youth & broken families", "Jóvenes y familias heridas",
            "Twelve-year-old Salesian student in Patagonia who offered her prayers and life for her mother's safety and spiritual renewal.",
            "Estudiante salesiana de doce años en la Patagonia que ofreció sus oraciones y su vida por el bienestar y la paz de su madre.",
            "For me, living and loving God are the same.", "Para mí, vivir y amar a Dios son lo mismo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Laura_Vicu%C3%B1a"
        ),
        entry(
            "bl_ceferino_namuncura", "Blessed Ceferino Namuncurá", "Beato Ceferino Namuncurá",
            "Mapuche Youth & Lily of Patagonia", "Joven Mapuche y Lirio de la Patagonia",
            8, 26, 1905, "Patagonia, Argentina", "Patagonia, Argentina", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Indigenous youth & students", "Jóvenes indígenas y estudiantes",
            "Son of a Mapuche chief who studied joyfully with the Salesians hoping to return home as a priest and teacher for his people.",
            "Hijo de un cacique mapuche que estudió con alegría junto a los salesianos deseando servir a su pueblo con amor y educación.",
            "I want to study so I can be useful to my people.", "Quiero estudiar para ser útil a mi gente.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Ceferino_Namuncur%C3%A1"
        ),
        entry(
            "bl_sandra_sabattini", "Blessed Sandra Sabattini", "Beata Sandra Sabattini",
            "Medical Student & Servant of the Disabled", "Estudiante de Medicina y Servidora",
            5, 4, 1984, "Rimini, Italy", "Rímini, Italia", false, true, SaintCategory.YOUTH_FAMILY,
            "Engaged couples & medical students", "Novios y estudiantes de medicina",
            "Engaged Italian medical student who spent her days assisting people with disabilities and addictions with radiant faith.",
            "Estudiante italiana de medicina que dedicó sus días a servir con fe radiante a personas con discapacidad y adicciones.",
            "A life lived without God is just passing time; with Him every minute shines.", "Con Dios cada minuto de la vida brilla con propósito.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Sandra_Sabattini"
        ),
        entry(
            "bl_conchita_cabrera", "Blessed Concepción Cabrera de Armida", "Beata Conchita Cabrera de Armida",
            "Wife, Mother of Nine & Mystic", "Esposa, Madre de Nueve y Mística",
            3, 3, 1937, "San Luis Potosí, Mexico", "San Luis Potosí, México", false, true, SaintCategory.AMERICAS_GLOBAL,
            "Mothers, widows & spiritual writers", "Madres, viudas y escritores espirituales",
            "Mexican wife and mother of nine whose profound mystical writings inspired the Missionaries of the Holy Spirit.",
            "Esposa y madre mexicana de nueve hijos cuyos escritos espirituales inspiraron a los Misioneros del Espíritu Santo.",
            "Jesus, Savior of the world, save us by Your love!", "¡Jesús, Salvador del mundo, sálvanos por tu amor!",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Concepci%C3%B3n_Cabrera_de_Armida"
        ),
        entry(
            "bl_anacleto_gonzalez", "Blessed Anacleto González Flores", "Beato Anacleto González Flores",
            "Lay Lawyer, Father & Martyr", "Abogado Laico, Padre y Mártir",
            4, 1, 1927, "Guadalajara, Mexico", "Guadalajara, México", true, false, SaintCategory.MARTYRS,
            "Lay peacemakers & defenders of liberty", "Laicos pacificadores y defensores de la libertad",
            "Peaceful Mexican lawyer and catechist who championed non-violent civic courage and forgave his killers with serenity.",
            "Abogado y catequista mexicano que promovió la valentía pacífica y perdonó a quienes le quitaron la vida.",
            "Hear this: I die, yet God does not die.", "Oigan bien: yo muero, pero Dios no muere.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Anacleto_Gonz%C3%A1lez_Flores"
        ),
        entry(
            "bl_jerzy_popieluszko", "Blessed Jerzy Popiełuszko", "Beato Jerzy Popiełuszko",
            "Priest of Solidarity & Martyr", "Sacerdote de la Solidaridad y Mártir",
            10, 19, 1984, "Warsaw, Poland", "Varsovia, Polonia", true, false, SaintCategory.MARTYRS,
            "Workers & defenders of human dignity", "Trabajadores y defensores de la dignidad humana",
            "Polish priest who preached St. Paul's call to overcome evil with good during martial law and laid down his life for workers' freedom.",
            "Sacerdote polaco que predicó vencer el mal con el bien durante la opresión y entregó su vida por la dignidad de los trabajadores.",
            "Do not be conquered by evil, but conquer evil with good.", "No te dejes vencer por el mal; antes bien, vence el mal con el bien.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Jerzy_Popie%C5%82uszko"
        ),
        entry(
            "bl_rani_maria", "Blessed Rani Maria Vattalil", "Beata Rani María Vattalil",
            "Franciscan Sister & Martyr of the Poor", "Religiosa Franciscana y Mártir",
            2, 25, 1995, "Kerala & Madhya Pradesh, India", "Kerala y Madhya Pradesh, India", true, true, SaintCategory.MARTYRS,
            "Rural women, mercy & forgiveness", "Mujeres rurales, misericordia y perdón",
            "Indian Clarist sister who empowered landless villagers and prayed for Jesus as she was martyred; her family later forgave her assassin, who converted.",
            "Religiosa india que ayudaba a campesinos sin tierra; tras su martirio, el perdón de su familia transformó el corazón de su agresor.",
            "Jesus, have mercy and bless every village.", "Jesús, ten misericordia y bendice cada aldea.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Rani_Maria_Vattalil"
        ),
        entry(
            "bl_justo_takayama", "Blessed Justo Takayama Ukon", "Beato Justo Takayama Ukon",
            "Samurai Lord & Confessor of Christ", "Señor Samurái y Confesor de Cristo",
            2, 3, 1615, "Japan & Manila", "Japón y Manila", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Exiles, persecuted believers & Japan", "Exiliados, creyentes perseguidos y Japón",
            "Japanese feudal lord and master of tea ceremony who surrendered castle, rank, and wealth rather than renounce Jesus Christ.",
            "Señor samurái japonés que renunció a castillos, honores y riquezas antes que negar a Jesucristo, muriendo fiel en el exilio.",
            "No earthly honor compares to walking with Christ.", "Ningún honor terrenal se compara con caminar con Cristo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_michael_archangel, "Dom_Justo_Takayama"
        ),
        entry(
            "bl_francis_seelos", "Blessed Francis Xavier Seelos", "Beato Francisco Javier Seelos",
            "Cheerful Redemptorist Confessor", "Alegre Confesor Redentorista",
            10, 5, 1867, "New Orleans, USA", "Nueva Orleans, EE. UU.", false, false, SaintCategory.AMERICAS_GLOBAL,
            "The sick & immigrants", "Enfermos e inmigrantes",
            "German-born Redemptorist missionary across America who served yellow-fever victims in New Orleans with tireless joy until catching the fever himself.",
            "Misionero redentorista que sirvió con alegría incansable a los enfermos de fiebre amarilla en Nueva Orleans.",
            "Come to God with a joyful heart, for His mercy never runs dry.", "Ven a Dios con corazón alegre, pues su misericordia nunca se agota.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Francis_Xavier_Seelos"
        ),
        entry(
            "bl_dina_belanger", "Blessed Dina Bélanger", "Beata Dina Bélanger",
            "Concert Pianist & Mystic", "Pianista de Concierto y Mística",
            9, 4, 1929, "Quebec, Canada", "Quebec, Canadá", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Musicians & contemplative souls", "Músicos y almas contemplativas",
            "Gifted Canadian concert pianist who entered religious life and offered her music and suffering in loving union with Christ.",
            "Talentosa pianista canadiense que consagró su música y su vida a la unión amorosa con Cristo.",
            "Love, and let Jesus play the melody of your heart.", "Ama, y deja que Jesús toque la melodía de tu corazón.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Dina_B%C3%A9langer"
        ),
        entry(
            "bl_maria_romero", "Blessed María Romero Meneses", "Beata María Romero Meneses",
            "Social Apostle of Costa Rica", "Apóstol Social de Costa Rica",
            7, 7, 1977, "Nicaragua & Costa Rica", "Nicaragua y Costa Rica", false, true, SaintCategory.AMERICAS_GLOBAL,
            "Poor families, clinics & Costa Rica", "Familias pobres, clínicas y Costa Rica",
            "Salesian sister who built clinics, schools, and homes for impoverished families in San José while trusting Mary Help of Christians.",
            "Religiosa salesiana que fundó clínicas, escuelas y hogares para familias necesitadas confiando plenamente en María Auxiliadora.",
            "Put your hand in Mary's, and she will provide for the poor.", "Pon tu mano en la de María y ella proveerá para los pobres.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Mar%C3%ADa_Romero_Meneses"
        ),
        entry(
            "bl_clelia_merloni", "Blessed Clelia Merloni", "Beata Clelia Merloni",
            "Founder of the Apostles of the Sacred Heart", "Fundadora de las Apóstoles del Sagrado Corazón",
            11, 20, 1930, "Italy", "Italia", false, true, SaintCategory.YOUTH_FAMILY,
            "Forgiveness & educators", "Perdón y educadores",
            "Italian foundress who endured misunderstanding and exile from her own community with extraordinary forgiveness and charity.",
            "Fundadora italiana que soportó incomprensiones con extraordinario perdón, fundando escuelas y hogares llenos de caridad.",
            "In the Heart of Jesus every wound learns to forgive.", "En el Corazón de Jesús toda herida aprende a perdonar.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Clelia_Merloni"
        ),
        entry(
            "bl_anna_katharina_emmerich", "Blessed Anne Catherine Emmerich", "Beata Ana Catalina Emmerick",
            "Augustinian Mystic & Visionary", "Mística Agustina y Vidente",
            2, 9, 1824, "Dülmen, Germany", "Dülmen, Alemania", false, true, SaintCategory.DOCTORS_MYSTICS,
            "The homebound & contemplatives", "Enfermos en casa y contemplativos",
            "Augustinian nun who spent years bedridden praying for suffering souls and sharing vivid meditations on the life of Jesus and Mary.",
            "Religiosa agustina que pasó años postrada orando por los que sufren y compartiendo meditaciones sobre la vida de Jesús y María.",
            "Every tiny act of patience offered in love brings light to the world.", "Cada pequeño acto de paciencia ofrecido con amor ilumina al mundo.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Anne_Catherine_Emmerich"
        ),
        entry(
            "bl_isidore_bakanja", "Blessed Isidore Bakanja", "Beato Isidoro Bakanja",
            "Congolese Layman & Martyr of the Scapular", "Laico Congoleño y Mártir del Escapulario",
            8, 15, 1909, "DR Congo", "RD del Congo", true, false, SaintCategory.MARTYRS,
            "Young African Christians & forgiveness", "Jóvenes cristianos africanos y perdón",
            "Young Congolese bricklayer beaten for wearing Mary's Brown Scapular and praying the Rosary; before dying he promised to pray for his persecutor in heaven.",
            "Joven albañil congoleño perseguido por llevar el Escapulario y rezar el Rosario; al morir prometió orar en el cielo por su agresor.",
            "When I am in heaven, I will pray very much for him.", "Cuando esté en el cielo, rezaré mucho por él.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Isidore_Bakanja"
        ),
        entry(
            "bl_cyprian_tansi", "Blessed Cyprian Michael Iwene Tansi", "Beato Cipriano Michael Iwene Tansi",
            "Nigerian Priest & Trappist Monk", "Sacerdote Nigeriano y Monje Trapense",
            1, 20, 1964, "Nigeria & England", "Nigeria e Inglaterra", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Nigeria, clergy & contemplative monks", "Nigeria, sacerdotes y monjes",
            "Nigerian diocesan priest who walked miles to catechize villages before becoming a Trappist monk whose joyful holiness inspired generations.",
            "Sacerdote nigeriano que recorría largas distancias para catequizar aldeas antes de hacerse monje trapense de profunda santidad.",
            "If you are going to be a Christian, live it completely with joy.", "Si vas a ser cristiano, vívelo plenamente con alegría.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_francis_assisi, "Michael_Iwene_Tansi"
        ),
        entry(
            "bl_anwarite_nengapeta", "Blessed Marie-Clémentine Anuarite Nengapeta", "Beata María Clementina Anuarite",
            "Congolese Religious & Martyr", "Religiosa Congoleña y Mártir",
            12, 1, 1964, "Isiro, DR Congo", "Isiro, RD del Congo", true, true, SaintCategory.MARTYRS,
            "Purity, courage & peace in Africa", "Pureza, valentía y paz en África",
            "Congolese religious sister who defended her dignity and faith during civil conflict, forgiving her attacker with her final breath.",
            "Religiosa congoleña que defendió su dignidad y su fe en medio del conflicto, perdonando a su agresor con su último aliento.",
            "I forgive you, for you do not know what you are doing.", "Te perdono, porque no sabes lo que haces.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Anuarite_Nengapeta"
        ),
        entry(
            "bl_victoria_rasoamanarivo", "Blessed Victoire Rasoamanarivo", "Beata Victoria Rasoamanarivo",
            "Lay Leader of Madagascar", "Líder Laica de Madagascar",
            8, 21, 1894, "Antananarivo, Madagascar", "Antananarivo, Madagascar", false, true, SaintCategory.AMERICAS_GLOBAL,
            "Lay catechists, wives & Madagascar", "Catequistas laicos, esposas y Madagascar",
            "Noblewoman of Madagascar who kept the Christian community alive in prayer and charity when foreign missionaries were expelled.",
            "Mujer noble de Madagascar que mantuvo viva la fe y la caridad de la comunidad cristiana cuando los misioneros fueron expulsados.",
            "Even if every church door closes, prayer keeps Christ present among us.", "Aunque se cierren las puertas, la oración mantiene a Cristo presente.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Victoire_Rasoamanarivo"
        ),
        entry(
            "bl_ulma_family", "Blessed Józef & Wiktoria Ulma and Children", "Beatos Józef y Wiktoria Ulma e Hijos",
            "Martyr Family of Hospitality", "Familia Mártir de la Hospitalidad",
            3, 24, 1944, "Markowa, Poland", "Markowa, Polonia", true, false, SaintCategory.YOUTH_FAMILY,
            "Families & defenders of human life", "Familias y defensores de la vida humana",
            "Polish farming parents and their seven children who sheltered eight Jewish neighbors during the Holocaust, inspired by the Good Samaritan.",
            "Padres campesinos polacos y sus siete hijos que refugiaron a ocho vecinos judíos durante el Holocausto, inspirados por el Buen Samaritano.",
            "Love your neighbor without counting the cost.", "Ama a tu prójimo sin calcular el precio.",
            CanonizationStatus.BEATIFIED, R.drawable.img_story_good_samaritan, "J%C3%B3zef_and_Wiktoria_Ulma"
        ),
        entry(
            "bl_tiberine_monks", "Blessed Martyrs of Tibhirine", "Beatos Mártires de Tibhirine",
            "Trappist Peacemakers of Algeria", "Monjes Trapenses Pacificadores de Argelia",
            5, 21, 1996, "Atlas Mountains, Algeria", "Montes Atlas, Argelia", true, false, SaintCategory.MARTYRS,
            "Interfaith friendship & peacemakers", "Amistad interreligiosa y pacificadores",
            "Seven Trappist monks who lived as gentle neighbors and healers among Muslim villagers in Algeria, staying out of love even in grave danger.",
            "Siete monjes trapenses que sirvieron como vecinos y médicos entre aldeanos en Argelia, permaneciendo por amor incluso ante el peligro.",
            "If we are called to give our lives, let our last word be love and gratitude.", "Que nuestra última palabra sea siempre amor y gratitud.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_francis_assisi, "Assassination_of_the_monks_of_Tibhirine"
        ),
        entry(
            "bl_rutilio_grande", "Blessed Rutilio Grande", "Beato Rutilio Grande",
            "Jesuit Friend of the Poor & Martyr", "Jesuita Amigo de los Pobres y Mártir",
            3, 12, 1977, "Aguilares, El Salvador", "Aguilares, El Salvador", true, false, SaintCategory.AMERICAS_GLOBAL,
            "Rural communities & El Salvador", "Comunidades rurales y El Salvador",
            "Salvadoran Jesuit priest whose courageous love for campesinos inspired his dear friend St. Óscar Romero to speak boldly for justice.",
            "Sacerdote jesuita salvadoreño cuyo amor valiente por los campesinos inspiró a su gran amigo San Óscar Romero.",
            "At God's table there is a place and a tablecloth for everyone.", "En la mesa de Dios hay lugar y mantel para todos.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "Rutilio_Grande"
        ),
        entry(
            "bl_james_miller", "Blessed James Miller", "Beato Santiago Miller",
            "De La Salle Brother & Martyr", "Hermano de La Salle y Mártir",
            2, 13, 1982, "Wisconsin & Guatemala", "Wisconsin y Guatemala", true, false, SaintCategory.AMERICAS_GLOBAL,
            "Teachers & indigenous youth", "Maestros y jóvenes indígenas",
            "American Christian Brother who taught farming and literacy to Mayan teenagers in Huehuetenango and stayed to protect his students.",
            "Hermano de La Salle que enseñaba agricultura y lectura a jóvenes mayas en Guatemala y dio su vida defendiendo a sus alumnos.",
            "I pray to God for the grace and strength to serve the poor faithfully.", "Pido a Dios gracia y fortaleza para servir fielmente a los pobres.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "James_Miller_(martyr)"
        ),
        entry(
            "bl_miriam_teresa", "Blessed Miriam Teresa Demjanovich", "Beata Miriam Teresa Demjanovich",
            "Spiritual Writer of Universal Holiness", "Escritora de la Santidad Universal",
            5, 8, 1927, "New Jersey, USA", "Nueva Jersey, EE. UU.", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Everyday holiness & students", "Santidad cotidiana y estudiantes",
            "Byzantine-Catholic sister from New Jersey whose luminous conferences taught that every person in every vocation is called to deep union with God.",
            "Religiosa de Nueva Jersey cuyas conferencias enseñaron que toda persona, en cualquier vocación, está llamada a la unión con Dios.",
            "Greater perfection means simply doing ordinary things with extraordinary love.", "La mayor perfección es hacer lo ordinario con amor extraordinario.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_therese_roses, "Miriam_Teresa_Demjanovich"
        ),
        entry(
            "bl_john_sullivan", "Blessed John Sullivan", "Beato John Sullivan",
            "Jesuit Teacher & Healer of Ireland", "Maestro Jesuita y Sanador de Irlanda",
            2, 19, 1933, "Dublin, Ireland", "Dublín, Irlanda", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Christian unity & the sick", "Unidad cristiana y enfermos",
            "Irish scholar and convert who became a humble Jesuit teacher at Clongowes, walking miles in the rain to pray beside sick neighbors.",
            "Académico irlandés que se hizo humilde maestro jesuita, caminando largas distancias bajo la lluvia para orar junto a enfermos.",
            "Be always kind, for everyone carries a hidden cross.", "Sé siempre bondadoso, porque cada persona lleva una cruz oculta.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_blessed_witnesses, "John_Sullivan_(Jesuit)"
        ),
        entry(
            "bl_dominic_barberi", "Blessed Dominic Barberi", "Beato Domingo Barberi",
            "Passionist Apostle of Reconciliation", "Pasionista Apóstol de la Reconciliación",
            8, 27, 1849, "Italy & England", "Italia e Inglaterra", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Christian dialogue & seekers", "Diálogo cristiano y buscadores",
            "Gentle Italian Passionist priest who received St. John Henry Newman into the Catholic Church and won hearts through humility.",
            "Humilde sacerdote pasionista italiano que acogió a San John Henry Newman y ganó corazones con mansedumbre.",
            "Kindness opens doors that arguments never can.", "La bondad abre puertas que los argumentos nunca logran abrir.",
            CanonizationStatus.BEATIFIED, R.drawable.img_saint_francis_assisi, "Dominic_Barberi"
        ),
        entry(
            "bl_margaret_castello", "Blessed Margaret of Castello", "Santa Margarita de Castello",
            "Blind & Disabled Patroness of Joy", "Patrona de la Alegría y la Discapacidad",
            4, 13, 1320, "Città di Castello, Italy", "Città di Castello, Italia", false, true, SaintCategory.YOUTH_FAMILY,
            "People with disabilities & the unwanted", "Personas con discapacidad y rechazados",
            "Born blind and physically disabled and abandoned by her parents, Margaret became a Dominican tertiary beloved for visiting prisoners and the sick with radiant joy.",
            "Nacida ciega y con discapacidad física, se convirtió en terciaria dominica amada por visitar presos y enfermos con alegría radiante.",
            "If you only knew what treasure lives inside a thankful heart!", "¡Si supieras qué tesoro vive dentro de un corazón agradecido!",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Margaret_of_Castello"
        ),
        entry(
            "st_ephrem_syrian", "St. Ephrem the Syrian", "San Efrén de Siria",
            "Harp of the Holy Spirit & Doctor", "Arpa del Espíritu Santo y Doctor",
            6, 9, 373, "Nisibis & Edessa, Syria", "Nísibis y Edesa, Siria", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Poets, choirs & Syriac Christians", "Poetas, coros y cristianos siríacos",
            "Deacon and poet who wrote over 400 Aramaic-Syriac hymns sung by women's choirs to teach Scripture with unforgettable beauty.",
            "Diácono y poeta que compuso cientos de himnos en siríaco-arameo para cantar la Escritura con belleza inolvidable.",
            "Blessed is He who clothed Himself in our human words so we might hear His love.", "Bendito sea quien se vistió de palabras humanas para hablarnos de su amor.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Ephrem_the_Syrian"
        ),
        entry(
            "st_isaac_nineveh", "St. Isaac of Nineveh", "San Isaac de Nínive",
            "Mystic of Boundless Mercy", "Místico de la Misericordia Sin Límites",
            1, 28, 700, "Qatar & Nineveh", "Catar y Nínive", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Mercy toward all creation & animals", "Misericordia con toda la creación y animales",
            "Seventh-century Syriac bishop and hermit who wrote that a merciful heart burns with love for every human being, bird, and creature on earth.",
            "Obispo y ermitaño siríaco del siglo VII que escribió que un corazón misericordioso arde de amor por cada persona, ave y criatura.",
            "What is a merciful heart? A heart burning with love for the whole of creation.", "¿Qué es un corazón misericordioso? Un corazón que arde de amor por toda la creación.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Isaac_of_Nineveh"
        ),
        entry(
            "st_tekla_haymanot", "St. Tekle Haymanot", "San Tekle Haymanot",
            "Pillar of Ethiopian Christianity", "Pilar del Cristianismo Etíope",
            8, 24, 1313, "Debre Libanos, Ethiopia", "Debre Libanos, Etiopía", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Ethiopia & tireless prayer", "Etiopía y oración constante",
            "Revered Ethiopian monk and peacemaker who founded Debre Libanos Monastery and spread the Gospel across the highlands with extraordinary devotion.",
            "Venerado monje y pacificador etíope que fundó el monasterio de Debre Libanos y llevó el Evangelio con profunda devoción.",
            "Stand steadfast in prayer, for God upholds the humble.", "Permanece firme en oración, pues Dios sostiene a los humildes.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Tekle_Haymanot"
        ),
        entry(
            "st_yared_ethiopia", "St. Yared of Aksum", "San Yared de Aksum",
            "Father of Ethiopian Sacred Chant", "Padre del Canto Sagrado Etíope",
            5, 19, 571, "Aksum, Ethiopia", "Aksum, Etiopía", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Sacred musicians & Ethiopian liturgy", "Músicos sagrados y liturgia etíope",
            "Sixth-century Aksumite composer who invented Ethiopian musical notation and liturgical chant after watching a caterpillar persist seven times up a tree.",
            "Compositor etíope del siglo VI que creó la notación musical y el canto litúrgico sagrado tras aprender perseverancia de la naturaleza.",
            "Sing to the Lord a melody born of patience and wonder.", "Canta al Señor una melodía nacida de la paciencia y el asombro.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Yared"
        ),
        entry(
            "st_moses_black", "St. Moses the Ethiopian", "San Moisés el Etíope",
            "Desert Father of Radical Transformation", "Padre del Desierto y Conversión",
            8, 28, 405, "Scetis, Egypt", "Escete, Egipto", true, false, SaintCategory.MARTYRS,
            "Recovery, non-violence & new beginnings", "Recuperación, no violencia y nuevos comienzos",
            "Former outlaw who transformed into a gentle, hospitable Desert Father in Egypt and welcomed raiders with peace rather than lifting a sword.",
            "Antiguo bandido transformado en un Padre del Desierto lleno de hospitalidad y mansedumbre que eligió la paz antes que la violencia.",
            "Carry your own faults behind you, and do not judge your neighbor.", "Mira con humildad tus propias faltas y nunca juzgues a tu hermano.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Moses_the_Black"
        ),
        entry(
            "st_mary_egypt", "St. Mary of Egypt", "Santa María Egipcíaca",
            "Penitent Hermit of the Jordan", "Ermitaña Penitente del Jordán",
            4, 1, 421, "Alexandria & Jordan Desert", "Alejandría y Desierto del Jordán", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Repentance, renewal & second chances", "Arrepentimiento, renovación y segundas oportunidades",
            "After a profound conversion before the Cross in Jerusalem, Mary lived forty-seven years in quiet prayer in the desert, testifying that no one is beyond God's mercy.",
            "Tras una profunda conversión en Jerusalén, vivió cuarenta y siete años en oración en el desierto, probando que nadie está fuera de la misericordia de Dios.",
            "With God's Mother as my guide, mercy made all things new.", "Con la Madre de Dios como guía, la misericordia hizo nuevas todas las cosas.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Mary_of_Egypt"
        ),
        entry(
            "st_seraphim_sarov", "St. Seraphim of Sarov", "San Serafín de Sarov",
            "Joyful Mystic of the Holy Spirit", "Místico Alegre del Espíritu Santo",
            1, 2, 1833, "Sarov, Russia", "Sarov, Rusia", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Inner peace & friendship with animals", "Paz interior y amistad con los animales",
            "Beloved hermit who greeted every visitor year-round with 'My joy, Christ is risen!' and gently fed wild bears from his hand.",
            "Querido ermitaño que saludaba a cada visitante diciendo '¡Alegría mía, Cristo ha resucitado!' y compartía el pan con los animales del bosque.",
            "Acquire a peaceful spirit, and thousands around you will be saved.", "Adquiere un espíritu de paz, y miles a tu alrededor encontrarán luz.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Seraphim_of_Sarov"
        ),
        entry(
            "st_herman_alaska", "St. Herman of Alaska", "San Germán de Alaska",
            "Protector of Native Peoples & Nature", "Protector de los Pueblos Nativos y la Naturaleza",
            12, 13, 1836, "Spruce Island, Alaska", "Isla Spruce, Alaska", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Alaska, orphans & creation care", "Alaska, huérfanos y cuidado de la creación",
            "Humble monk on Spruce Island who defended the Aleut people from mistreatment, ran an orphanage, and prayed among sea birds and bears.",
            "Humilde monje en Alaska que defendió a los pueblos aleutianos, cuidó huérfanos y oraba rodeado de aves marinas y bosques.",
            "From this day, from this hour, from this minute, let us love God above all!", "¡Desde hoy, desde esta hora y minuto, amemos a Dios sobre todo!",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Herman_of_Alaska"
        ),
        entry(
            "st_kassia_constantinople", "St. Kassia of Constantinople", "Santa Casia de Constantinopla",
            "Hymnographer & Poet", "Himnógrafa y Poeta",
            9, 7, 865, "Constantinople", "Constantinopla", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Women composers & sacred poetry", "Mujeres compositoras y poesía sagrada",
            "Ninth-century abbess and the earliest woman composer whose liturgical hymns and music survive and are still sung during Holy Week.",
            "Abadesa del siglo IX y primera mujer compositora cuyos himnos litúrgicos se cantan aún hoy en Semana Santa.",
            "Lord, receive my tears as myrrh and lift my heart in mercy.", "Señor, recibe mis lágrimas como perfume y levanta mi corazón con misericordia.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Kassia"
        ),
        entry(
            "st_brigid_sweden_daughter_catherine", "St. Catherine of Sweden", "Santa Catalina de Suecia",
            "Peacemaker Abbess", "Abadesa Pacificadora",
            3, 24, 1381, "Vadstena, Sweden", "Vadstena, Suecia", false, true, SaintCategory.YOUTH_FAMILY,
            "Mothers & pilgrims", "Madres y peregrinos",
            "Daughter of St. Bridget of Sweden who traveled across Europe caring for the poor and leading Vadstena Abbey with wisdom.",
            "Hija de Santa Brígida de Suecia que cuidó a los pobres y guió la abadía de Vadstena con sabiduría y ternura.",
            "Where humility dwells, Christ builds His home.", "Donde habita la humildad, Cristo construye su hogar.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Catherine_of_Vadstena"
        ),
        entry(
            "st_columba_iona", "St. Columba of Iona", "San Columba de Iona",
            "Missionary & Scribe of Scotland", "Misionero y Escriba de Escocia",
            6, 9, 597, "Ireland & Iona, Scotland", "Irlanda e Iona, Escocia", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Bookbinders, poets & Scotland", "Escribas, poetas y Escocia",
            "Irish monk who founded the luminous island abbey of Iona, copied hundreds of Gospel manuscripts, and brought peace across Scotland.",
            "Monje irlandés que fundó la luminosa abadía de Iona, copió cientos de manuscritos bíblicos y sembró paz en Escocia.",
            "Be a bright flame before me, O Guiding Star above.", "Sé una llama brillante ante mí, oh Estrella que nos guía.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Columba"
        ),
        entry(
            "st_cuthbert_lindisfarne", "St. Cuthbert of Lindisfarne", "San Cutberto de Lindisfarne",
            "Shepherd Bishop & Friend of Seabirds", "Obispo Pastor y Amigo de las Aves",
            3, 20, 687, "Northumbria, England", "Northumbria, Inglaterra", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Wildlife protection & northern England", "Protección de la fauna y pastores",
            "Gentle Anglo-Saxon bishop who established the earliest known bird sanctuary laws on the Farne Islands to protect eider ducks.",
            "Bondadoso obispo anglosajón que estableció leyes para proteger a las aves marinas en las islas Farne.",
            "Peace and charity toward every living creature honor the Creator.", "La paz y el cuidado hacia toda criatura viva honran al Creador.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Cuthbert"
        ),
        entry(
            "st_kevin_glendalough", "St. Kevin of Glendalough", "San Kevin de Glendalough",
            "Hermit & Friend of the Blackbird", "Ermitaño y Amigo del Mirlo",
            6, 3, 618, "Wicklow, Ireland", "Wicklow, Irlanda", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Nature lovers & Ireland", "Amantes de la naturaleza e Irlanda",
            "Irish abbot who famously held his outstretched hand still in prayer until a blackbird finished nesting and hatching her chicks in his palm.",
            "Abad irlandés que mantuvo quieta su mano extendida en oración hasta que un mirlo crió sus polluelos en su palma.",
            "Stillness in prayer makes room for God's smallest wonders.", "La quietud en la oración da espacio a las maravillas más pequeñas de Dios.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Kevin_of_Glendalough"
        ),
        entry(
            "st_genevieve_paris", "St. Genevieve of Paris", "Santa Genoveva de París",
            "Courageous Protector of Paris", "Valiente Protectora de París",
            1, 3, 512, "Paris, France", "París, Francia", false, true, SaintCategory.YOUTH_FAMILY,
            "Paris, peacemakers & disasters", "París, pacificadores y emergencias",
            "Young woman who calmed panic through prayer when armies approached Paris and led riverboats carrying grain to feed the starving city.",
            "Joven valiente que calmó a París con oración ante las invasiones y organizó barcos de trigo para alimentar a los hambrientos.",
            "Pray with steady courage, for God never abandons His people.", "Ora con valentía serena, porque Dios nunca abandona a su pueblo.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Genevieve"
        ),
        entry(
            "st_olga_kiev", "St. Olga of Kyiv", "Santa Olga de Kiev",
            "Equal-to-the-Apostles Grandmother", "Abuela Igual a los Apóstoles",
            7, 11, 969, "Kyiv, Ukraine", "Kiev, Ucrania", false, true, SaintCategory.AMERICAS_GLOBAL,
            "Widows, converts & Ukraine", "Viudas, conversos y Ucrania",
            "Ruler of Kyivan Rus whose conversion to Christ planted the seed of faith in her grandson St. Vladimir and across Eastern Europe.",
            "Gobernante cuya conversión a Cristo sembró la fe en su nieto San Vladimiro y en toda Europa del Este.",
            "Walk in the dawn of Christ, and a whole people will see the light.", "Camina en el alba de Cristo y todo un pueblo verá la luz.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Olga_of_Kiev"
        ),
        entry(
            "st_nino_georgia", "St. Nino of Georgia", "Santa Ninó de Georgia",
            "Enlightener with the Grapevine Cross", "Evangelizadora de la Cruz de Vid",
            1, 14, 338, "Mtskheta, Georgia", "Mtsjeta, Georgia", false, true, SaintCategory.APOSTLES_EARLY,
            "Georgia & women evangelists", "Georgia y mujeres evangelizadoras",
            "Fourth-century Cappadocian woman who carried a cross of woven grapevine branches into Georgia, healing the sick and bringing a nation to Christ.",
            "Mujer del siglo IV que llevó una cruz tejida de sarmientos de vid a Georgia, sanando enfermos y anunciando a Cristo.",
            "The humble cross of Christ blossoms like a living vine.", "La humilde cruz de Cristo florece como una vid viva.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Saint_Nino"
        ),
        entry(
            "st_gregory_illuminator", "St. Gregory the Illuminator", "San Gregorio el Iluminador",
            "Apostle of Armenia", "Apóstol de Armenia",
            9, 30, 331, "Armenia", "Armenia", false, false, SaintCategory.APOSTLES_EARLY,
            "Armenia & steadfast faith", "Armenia y fe inquebrantable",
            "Imprisoned in a deep pit for thirteen years for refusing to deny Christ, Gregory emerged to heal King Tiridates and lead Armenia to become the first Christian nation.",
            "Tras trece años en un pozo por negarse a renunciar a Cristo, sanó al rey y guió a Armenia hacia la fe cristiana.",
            "Out of the darkest pit, the Light of Christ rises victorious.", "Desde el pozo más oscuro, la Luz de Cristo se levanta victoriosa.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Gregory_the_Illuminator"
        ),
        entry(
            "st_maron_lebanon", "St. Maron", "San Marón",
            "Syriac Hermit & Father of the Maronites", "Ermitaño Siríaco y Padre de los Maronitas",
            2, 9, 410, "Syria & Lebanon", "Siria y Líbano", false, false, SaintCategory.APOSTLES_EARLY,
            "Lebanon & spiritual healing", "Líbano y sanación espiritual",
            "Fourth-century Syriac monk who prayed beneath the open sky on a mountainside, healing bodies and souls with tender prayer.",
            "Monje siríaco del siglo IV que oraba bajo el cielo abierto en la montaña, sanando cuerpos y corazones.",
            "Under the open sky of heaven, every breath becomes praise.", "Bajo el cielo abierto, cada respiro se vuelve alabanza.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Maron"
        ),
        entry(
            "st_charbel_makhlouf", "St. Charbel Makhlouf", "San Chárbel Makhlouf",
            "Hermit & Wonderworker of Lebanon", "Ermitaño y Taumaturgo del Líbano",
            7, 24, 1898, "Annaya, Lebanon", "Annaya, Líbano", false, false, SaintCategory.DOCTORS_MYSTICS,
            "Healing of body and soul & Lebanon", "Sanación del cuerpo y alma y Líbano",
            "Maronite monk who lived twenty-three years in silent hermitage in the mountains of Lebanon, beloved worldwide for thousands of reported healings.",
            "Monje maronita que vivió veintitrés años en silencio y oración en las montañas del Líbano, amado en todo el mundo por sus milagros.",
            "Silence is the language in which God speaks most clearly to the heart.", "El silencio es el idioma en que Dios habla más claro al corazón.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Charbel_Makhlouf",
            "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a2/Saint_Charbel_Makhlouf.jpg/440px-Saint_Charbel_Makhlouf.jpg"
        ),
        entry(
            "st_rafqa_lebanon", "St. Rafqa Pietra Choboq Ar-Rayès", "Santa Rafqa del Líbano",
            "Maronite Nun of Redemptive Patience", "Religiosa Maronita de Paciencia Redentora",
            3, 23, 1914, "Lebanon", "Líbano", false, true, SaintCategory.DOCTORS_MYSTICS,
            "The blind, chronic pain & orphans", "Personas ciegas, dolor crónico y huérfanos",
            "Lebanese Maronite teacher and nun who bore blindness and illness with serene gratitude, comforting visitors from her monastery cell.",
            "Maestra y religiosa maronita libanesa que llevó la ceguera y la enfermedad con serena gratitud, consolando a cuantos la visitaban.",
            "In union with Jesus, even weakness becomes a fountain of grace.", "En unión con Jesús, hasta la debilidad se vuelve fuente de gracia.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Rafqa_Pietra_Choboq_Ar-Ray%C3%A8s"
        ),
        entry(
            "st_kuriakose_chavara", "St. Kuriakose Elias Chavara", "San Kuriakose Elías Chavara",
            "Educator & Reformer of Kerala", "Educador y Reformador de Kerala",
            1, 3, 1871, "Kerala, India", "Kerala, India", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Schools, literacy & families", "Escuelas, alfabetización y familias",
            "Syro-Malabar priest who ordered every parish in Kerala to open a free school welcoming children of all castes and religions, plus midday meals for the poor.",
            "Sacerdote de Kerala que impulsó escuelas gratuitas en cada parroquia abiertas a niños de todas las comunidades y comidas para los pobres.",
            "A school beside every church lights the future for every child.", "Una escuela junto a cada iglesia ilumina el futuro de cada niño.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_blessed_witnesses, "Kuriakose_Elias_Chavara"
        ),
        entry(
            "st_mariam_baouardy", "St. Mariam Baouardy (The Little Arab)", "Santa Mariam Baouardy",
            "Carmelite Mystic of Bethlehem", "Mística Carmelita de Belén",
            8, 26, 1878, "Galilee & Bethlehem", "Galilea y Belén", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Peace in the Holy Land & the Holy Spirit", "Paz en Tierra Santa y el Espíritu Santo",
            "Palestinian Melkite Carmelite mystic born near Nazareth who founded the Carmel of Bethlehem and taught a simple, radiant prayer to the Holy Spirit.",
            "Mística carmelita palestina nacida cerca de Nazaret que fundó el Carmelo de Belén y enseñó una oración luminosa al Espíritu Santo.",
            "Holy Spirit, inspire me. Love of God, consume me.", "Espíritu Santo, inspírame. Amor de Dios, lléname.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Mariam_Baouardy"
        ),
        entry(
            "st_elizabeth_trinity", "St. Elizabeth of the Trinity", "Santa Isabel de la Trinidad",
            "Carmelite Musician & Mystic", "Carmelita Mística y Músico",
            11, 8, 1906, "Dijon, France", "Dijón, Francia", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Inner stillness & musicians", "Quietud interior y músicos",
            "Prize-winning French pianist who entered Carmel in Dijon and taught that God's Trinity dwells lovingly within every human soul.",
            "Pianista francesa que entró al Carmelo de Dijón y enseñó que la Trinidad habita con amor dentro de cada alma.",
            "I have found my heaven on earth, for heaven is God, and God is in my soul.", "He hallado mi cielo en la tierra, pues Dios habita en mi alma.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_therese_roses, "Elizabeth_of_the_Trinity"
        ),
        entry(
            "st_charles_foucauld", "St. Charles de Foucauld", "San Carlos de Foucauld",
            "Universal Brother of the Sahara", "Hermano Universal del Sahara",
            12, 1, 1916, "Tamanrasset, Algeria", "Tamanrasset, Argelia", true, false, SaintCategory.AMERICAS_GLOBAL,
            "Universal brotherhood & seekers", "Fraternidad universal y buscadores",
            "Former explorer who found Christ and lived in humble friendship among the Tuareg people of the Sahara, composing the beloved Prayer of Abandonment.",
            "Antiguo explorador que encontró a Cristo y vivió en amistad humilde entre el pueblo tuareg del Sahara, escribiendo la Oración de Abandono.",
            "Father, I abandon myself into Your hands; do with me what You will.", "Padre, me pongo en tus manos; haz de mí lo que quieras.",
            CanonizationStatus.CANONIZED, R.drawable.img_saint_francis_assisi, "Charles_de_Foucauld"
        )
    )
}
