package com.example.data.offline

import com.example.R
import com.example.data.model.ApparitionStatus
import com.example.data.model.CompendiumApparition

/**
 * Bilingual compendium of 22 Marian & Sacred Apparitions — organized clearly into
 * Church-Approved / Official Apparitions and Reported / Non-Official Devotions.
 */
object OfflineApparitionsCompendiumData {

    private val ART_GUADALUPE = R.drawable.img_classical_guadalupe_roses_1798052163654
    private val ART_LOURDES = R.drawable.img_classical_lourdes_grotto_1798052167724
    private val ART_ANNUNCIATION = R.drawable.img_classical_annunciation_1798037954451
    private val ART_COMMUNION = R.drawable.img_classical_saints_communion_1798052165971
    private val ART_SHEPHERD = R.drawable.img_classical_good_shepherd_1798037955611
    private val ART_MASS = R.drawable.img_classical_holy_mass_1798052168275
    private val ART_EARTH = R.drawable.img_earth_garden_1798035484558

    private val coreApparitions: List<CompendiumApparition> = listOf(
        // === CHURCH-APPROVED / OFFICIAL APPARITIONS ===
        CompendiumApparition(
            "app_pillar", "Our Lady of the Pillar", "Nuestra Señora del Pilar",
            "Zaragoza, Spain", "Zaragoza, España", 40, ApparitionStatus.OFFICIAL_APPROVED,
            "Saint James the Greater", "Santiago Apóstol",
            "Early Spanish Christian heritage recalls Mary encouraging the Apostle James beside the Ebro River upon a jasper pillar so his mission of hope would endure.",
            "La antigua tradición española recuerda a María animando a Santiago junto al río Ebro sobre un pilar de jaspe para sostener su esperanza.",
            "Remain steadfast in quiet trust; love and faith will shine in this land across generations.",
            "Permanece firme en la confianza serena; el amor y la fe brillarán aquí por generaciones.",
            "Grace stands steady like a pillar of light in every trial.",
            "La gracia permanece firme como un pilar de luz en cada prueba.",
            ART_COMMUNION, "Our_Lady_of_the_Pillar", "Virgen_del_Pilar"
        ),
        CompendiumApparition(
            "app_walsingham", "Our Lady of Walsingham", "Nuestra Señora de Walsingham",
            "Norfolk, England", "Norfolk, Inglaterra", 1061, ApparitionStatus.OFFICIAL_APPROVED,
            "Richeldis de Faverches", "Richeldis de Faverches",
            "Medieval English pilgrimage tradition honors Mary inviting Richeldis to build a simple replica of the Nazareth home where pilgrims find calm and hospitality.",
            "La tradición inglesa recuerda a María invitando a Richeldis a levantar una casa sencilla inspirada en Nazaret para acoger a los peregrinos.",
            "Welcome every weary heart into the quiet joy and humility of Nazareth.",
            "Acoge a cada corazón cansado en la alegría sencilla y humildad de Nazaret.",
            "Peace rests on every home that welcomes others with kindness.",
            "La paz descansa en cada hogar que recibe a los demás con bondad.",
            ART_ANNUNCIATION, "Our_Lady_of_Walsingham", "Nuestra_Señora_de_Walsingham"
        ),
        CompendiumApparition(
            "app_guadalupe", "Our Lady of Guadalupe", "Nuestra Señora de Guadalupe",
            "Tepeyac Hill, Mexico City", "Cerro del Tepeyac, México", 1531, ApparitionStatus.OFFICIAL_APPROVED,
            "Saint Juan Diego Cuauhtlatoatzin", "San Juan Diego Cuauhtlatoatzin",
            "Addressing humble Indigenous layman Juan Diego in Nahuatl, Mary sent miraculous winter Castilian roses in his tilma and left her luminous portrait uniting diverse peoples across the Americas.",
            "Hablando en náhuatl al humilde indígena San Juan Diego, María le entregó rosas en invierno en su tilma y dejó su imagen luminosa uniendo a todos los pueblos de América.",
            "I walk with you as a compassionate Mother for every person of every culture who seeks comfort and peace.",
            "Camino contigo como Madre compasiva para toda persona de cualquier cultura que busque consuelo y paz.",
            "Do not let worry trouble your heart — am I not here beside you as your Mother?",
            "No dejes que la angustia turbe tu corazón: ¿no estoy yo aquí contigo, que soy tu Madre?",
            ART_GUADALUPE, "Our_Lady_of_Guadalupe", "Nuestra_Señora_de_Guadalupe"
        ),
        CompendiumApparition(
            "app_coromoto", "Our Lady of Coromoto", "Nuestra Señora de Coromoto",
            "Guanare, Venezuela", "Guanare, Venezuela", 1652, ApparitionStatus.OFFICIAL_APPROVED,
            "Chief Coromoto and his family", "Cacique Coromoto y su familia",
            "In colonial Venezuela, Mary appeared gently to Chief Coromoto and his household, leaving a small luminous emblem cherished today as Patroness of Venezuela.",
            "En Venezuela, María se mostró con ternura al cacique Coromoto y su familia, dejando una pequeña imagen venerada como Patrona del país.",
            "Receive the gift of peace and living water that gathers every household in friendship.",
            "Recibe el don de la paz y del agua viva que reúne a las familias en hermandad.",
            "May harmony and gentle light abide within your family.",
            "Que la armonía y la luz serena habiten en tu familia.",
            ART_EARTH, "Our_Lady_of_Coromoto", "Virgen_de_Coromoto"
        ),
        CompendiumApparition(
            "app_laus", "Our Lady of Laus", "Nuestra Señora de Laus",
            "French Alps", "Alpes Franceses", 1664, ApparitionStatus.OFFICIAL_APPROVED,
            "Venerable Benoîte Rencurel", "Venerable Benoîte Rencurel",
            "Across five decades in an Alpine valley, Mary guided shepherdess Benoîte to welcome pilgrims seeking forgiveness, inner healing, and renewed friendship with God.",
            "Durante décadas en un valle alpino, María guió a la pastora Benoîte a acoger a peregrinos que buscaban perdón, sanación interior y paz.",
            "This peaceful valley is a place where tired hearts rediscover mercy and fresh beginnings.",
            "Este valle sereno es un lugar donde los corazones cansados redescubren la misericordia.",
            "Forgiveness lifts every burden and opens the door to joy.",
            "El perdón alivia toda carga y abre la puerta a la alegría.",
            ART_LOURDES, "Our_Lady_of_Laus", "Nuestra_Señora_de_Laus"
        ),
        CompendiumApparition(
            "app_miraculous_medal", "Our Lady of the Miraculous Medal", "Nuestra Señora de la Medalla Milagrosa",
            "Rue du Bac, Paris, France", "Rue du Bac, París, Francia", 1830, ApparitionStatus.OFFICIAL_APPROVED,
            "Saint Catherine Labouré", "Santa Catalina Labouré",
            "Inside the Sisters of Charity chapel in Paris, Mary appeared with bright rays of grace streaming from her hands toward the globe, inspiring the Miraculous Medal devotion worldwide.",
            "En la capilla de Rue du Bac en París, María apareció con rayos luminosos brotando de sus manos hacia el mundo, inspirando la devoción de la Medalla Milagrosa.",
            "Bring your hopes and needs to the altar; abundant graces wait for all who ask with trust.",
            "Trae tus esperanzas y necesidades al altar; abundantes gracias esperan a quienes piden con confianza.",
            "Trust in God's grace — ask simply and receive with an open heart.",
            "Confía en la gracia de Dios: pide con sencillez y recibe con corazón abierto.",
            ART_ANNUNCIATION, "Miraculous_Medal", "Medalla_Milagrosa"
        ),
        CompendiumApparition(
            "app_la_salette", "Our Lady of La Salette", "Nuestra Señora de La Salette",
            "Isère, French Alps", "Isère, Alpes Franceses", 1846, ApparitionStatus.OFFICIAL_APPROVED,
            "Mélanie Calvat and Maximin Giraud", "Mélanie Calvat y Maximin Giraud",
            "On a high alpine pasture, Mary comforted two young shepherds in their everyday local speech, inviting families back to Sunday rest, truthful words, and daily prayer.",
            "En una pradera alpina, María consoló a dos jóvenes pastores en su habla cotidiana, invitando a las familias al descanso dominical, la verdad y la oración.",
            "Draw close without fear; even a brief sincere prayer from your heart reaches heaven.",
            "Acérquense sin temor; hasta una oración breve y sincera llega al cielo.",
            "Speak gently, rest on the Lord's day, and share bread with neighbors in need.",
            "Hablen con bondad, descansen el día del Señor y compartan el pan con quien lo necesita.",
            ART_SHEPHERD, "Our_Lady_of_La_Salette", "Nuestra_Señora_de_La_Salette"
        ),
        CompendiumApparition(
            "app_lourdes", "Our Lady of Lourdes", "Nuestra Señora de Lourdes",
            "Lourdes, France", "Lourdes, Francia", 1858, ApparitionStatus.OFFICIAL_APPROVED,
            "Saint Bernadette Soubirous", "Santa Bernardita Soubirous",
            "Across eighteen gentle encounters at Massabielle Grotto, Mary guided young Bernadette to uncover a clear spring that remains a global sanctuary of hope for the sick and their caregivers.",
            "En dieciocho encuentros serenos en la gruta de Massabielle, María guió a Bernardita a descubrir un manantial que hoy es santuario mundial de consuelo para los enfermos.",
            "Pray with humility, care for those who suffer, and refresh your spirit at the spring of grace.",
            "Ora con humildad, cuida a quienes sufren y renueva tu espíritu en la fuente de gracia.",
            "Compassion for the sick and humble prayer bring heavenly peace.",
            "La compasión por los enfermos y la oración humilde traen paz celestial.",
            ART_LOURDES, "Our_Lady_of_Lourdes", "Nuestra_Señora_de_Lourdes"
        ),
        CompendiumApparition(
            "app_champion", "Our Lady of Champion", "Nuestra Señora de Champion",
            "Wisconsin, USA", "Wisconsin, EE. UU.", 1859, ApparitionStatus.OFFICIAL_APPROVED,
            "Adele Brise", "Adele Brise",
            "The first Church-approved Marian apparition in the United States, where Mary commissioned Belgian immigrant Adele Brise to walk across frontier forests teaching children faith and kindness.",
            "Primera aparición mariana aprobada en Estados Unidos, donde María animó a Adele Brise a enseñar la fe y la bondad a los niños del campo.",
            "Gather the children around you and share the beauty of faith and loving service — have no fear.",
            "Reúne a los niños y comparte con ellos la belleza de la fe y el servicio amoroso, sin temor.",
            "Go forward with courage; loving help walks beside you.",
            "Camina adelante con valentía; ayuda amorosa marcha a tu lado.",
            ART_EARTH, "Our_Lady_of_Champion", "Nuestra_Señora_del_Buen_Socorro"
        ),
        CompendiumApparition(
            "app_pontmain", "Our Lady of Hope of Pontmain", "Nuestra Señora de la Esperanza de Pontmain",
            "Pontmain, France", "Pontmain, Francia", 1871, ApparitionStatus.OFFICIAL_APPROVED,
            "Village children of Pontmain", "Niños del pueblo de Pontmain",
            "On a wintry starry evening during wartime, village children saw Mary smiling in a star-studded blue cloak with a bright call to steady prayer and calm trust.",
            "En una noche estrellada en tiempos de guerra, los niños vieron a María sonriendo en un manto azul lleno de estrellas llamando a orar con calma y esperanza.",
            "Keep praying in unity, dear children — God hears humble pleas and answers with mercy.",
            "Sigan orando unidos, queridos hijos: Dios escucha las súplicas humildes con compasión.",
            "Hope shines brightest under a dark winter sky.",
            "La esperanza brilla con más fuerza bajo un cielo de invierno.",
            ART_ANNUNCIATION, "Our_Lady_of_Pontmain", "Nuestra_Señora_de_Pontmain"
        ),
        CompendiumApparition(
            "app_knock", "Our Lady of Knock", "Nuestra Señora de Knock",
            "County Mayo, Ireland", "Condado de Mayo, Irlanda", 1879, ApparitionStatus.OFFICIAL_APPROVED,
            "Fifteen local villagers", "Quince aldeanos de Knock",
            "Amid evening rain in western Ireland, fifteen witnesses beheld a silent luminous vision of Mary, St. Joseph, St. John, and the Lamb on an altar, offering quiet comfort to hurting families.",
            "Bajo la lluvia en Irlanda, quince testigos contemplaron una visión silenciosa y luminosa de María, San José, San Juan y el Cordero, trayendo consuelo a familias afligidas.",
            "Even in silence, heaven's presence stands faithfully beside every grieving community.",
            "Incluso en silencio, la presencia del cielo acompaña fielmente a toda comunidad que sufre.",
            "Quiet love speaks louder than fear in the middle of the storm.",
            "El amor sereno habla más fuerte que el miedo en medio de la tormenta.",
            ART_MASS, "Knock_Shrine", "Santuario_de_Knock"
        ),
        CompendiumApparition(
            "app_fatima", "Our Lady of Fatima", "Nuestra Señora de Fátima",
            "Fatima, Portugal", "Fátima, Portugal", 1917, ApparitionStatus.OFFICIAL_APPROVED,
            "Lúcia, Sts. Francisco & Jacinta Marto", "Lucía y Santos Francisco y Jacinta",
            "During World War I, three Portuguese shepherd children witnessed six luminous apparitions calling all nations to daily Rosary prayer, kindness, and reconciliation.",
            "Durante la Primera Guerra Mundial, tres niños pastores presenciaron seis apariciones llamando a todas las naciones al Rosario diario, la bondad y la paz.",
            "Pray the Rosary each day for peace among nations and healing in every family.",
            "Recen el Rosario cada día por la paz entre las naciones y la armonía familiar.",
            "A compassionate heart always triumphs over hatred and war.",
            "Un corazón compasivo siempre triunfa sobre el odio y la guerra.",
            ART_SHEPHERD, "Our_Lady_of_Fátima", "Nuestra_Señora_de_Fátima"
        ),
        CompendiumApparition(
            "app_beauraing", "Our Lady of Beauraing (Golden Heart)", "Nuestra Señora de Beauraing (Corazón de Oro)",
            "Beauraing, Belgium", "Beauraing, Bélgica", 1932, ApparitionStatus.OFFICIAL_APPROVED,
            "Five local Belgian children", "Cinco niños de Beauraing",
            "Appearing near a hawthorn tree to five school children, Mary revealed a glowing golden heart and asked simply for goodness, love for Jesus, and faithful prayer.",
            "Apareciéndose junto a un espino a cinco niños escolares, María mostró un corazón luminoso pidiendo bondad, amor a Jesús y oración fiel.",
            "Be always good, love my Son deeply, and never stop praying for one another.",
            "Sean siempre buenos, amen profundamente a mi Hijo y nunca dejen de orar unos por otros.",
            "A golden heart welcomes every neighbor with warmth.",
            "Un corazón de oro acoge a cada prójimo con calidez.",
            ART_ANNUNCIATION, "Our_Lady_of_Beauraing", "Nuestra_Señora_de_Beauraing"
        ),
        CompendiumApparition(
            "app_banneux", "Our Lady of the Poor (Banneux)", "Nuestra Señora de los Pobres (Banneux)",
            "Banneux, Belgium", "Banneux, Bélgica", 1933, ApparitionStatus.OFFICIAL_APPROVED,
            "Mariette Beco", "Mariette Beco",
            "In a small Belgian village during economic hardship, Mary guided eleven-year-old Mariette to a roadside spring intended for all peoples seeking relief and hope.",
            "En una pequeña aldea belga durante tiempos difíciles, María guió a la niña Mariette hacia un manantial dedicado a aliviar a los enfermos de todas las naciones.",
            "This spring is offered for every nation to bring gentle relief to the sick and sorrowful.",
            "Esta fuente se ofrece a todas las naciones para traer alivio sereno a los enfermos.",
            "Trust in God's tenderness — mercy flows for every nation alike.",
            "Confía en la ternura de Dios: su misericordia brota para todas las naciones.",
            ART_LOURDES, "Our_Lady_of_Banneux", "Virgen_de_los_Pobres"
        ),
        CompendiumApparition(
            "app_akita", "Our Lady of Akita", "Nuestra Señora de Akita",
            "Akita, Japan", "Akita, Japón", 1973, ApparitionStatus.OFFICIAL_APPROVED,
            "Sister Agnes Katsuko Sasagawa", "Hermana Inés Katsuko Sasagawa",
            "Approved locally by the Bishop of Niigata in 1984; a Japanese religious sister who had been deaf received heartfelt messages calling for Rosary prayer, humility, and love for humanity.",
            "Aprobada por el obispo local en 1984; una religiosa japonesa recibió llamados profundos a la oración del Rosario, la humildad y el amor fraterno.",
            "Pray sincerely with the Rosary and offer daily acts of kindness for the renewal of the world.",
            "Oren con sinceridad el Rosario y ofrezcan gestos diarios de bondad por la paz del mundo.",
            "Humility and faithful prayer heal a divided earth.",
            "La humildad y la oración fiel sanan una tierra dividida.",
            ART_ANNUNCIATION, "Our_Lady_of_Akita", "Nuestra_Señora_de_Akita"
        ),
        CompendiumApparition(
            "app_kibeho", "Our Lady of Kibeho", "Nuestra Señora de Kibeho",
            "Kibeho, Rwanda", "Kibeho, Ruanda", 1981, ApparitionStatus.OFFICIAL_APPROVED,
            "Alphonsine, Nathalie & Marie Claire", "Alphonsine, Nathalie y Marie Claire",
            "First Vatican-approved Marian apparition in Africa; Mary appeared to Rwandan students urging everyone across the world to reject hatred, forgive sincerely, and love every neighbor.",
            "Primera aparición mariana aprobada por el Vaticano en África; María llamó a estudiantes ruandesas a rechazar el odio, perdonar de corazón y amar sin barreras.",
            "Love one another sincerely without hatred — my call as Mother of the Word is meant for the entire world.",
            "Ámense unos a otros sin odio: mi llamado como Madre del Verbo es para el mundo entero.",
            "Open your heart to reconciliation and sincere prayer every day.",
            "Abre tu corazón a la reconciliación y a la oración sincera cada día.",
            ART_COMMUNION, "Our_Lady_of_Kibeho", "Nuestra_Señora_de_Kibeho"
        ),
        CompendiumApparition(
            "app_san_nicolas", "Our Lady of the Rosary of San Nicolás", "María del Rosario de San Nicolás",
            "San Nicolás, Argentina", "San Nicolás, Argentina", 1983, ApparitionStatus.OFFICIAL_APPROVED,
            "Gladys Quiroga de Motta", "Gladys Quiroga de Motta",
            "Approved by the local diocesan bishop in 2016; encourages daily Bible reading at home, praying the Rosary together, and deepening love for Jesus in the Eucharist.",
            "Aprobada por el obispo diocesano en 2016; invita a las familias a leer la Biblia cada día, rezar el Rosario juntas y amar a Jesús.",
            "Open the Scriptures daily in your home so God's living Word illuminates your family's path.",
            "Abran la Escritura cada día en su hogar para que la Palabra de Dios ilumine su camino.",
            "A mother's heart stays open to every child who calls with trust.",
            "El corazón de una madre siempre está abierto a quien llama con confianza.",
            ART_GUADALUPE, "Our_Lady_of_the_Rosary_of_San_Nicolás", "María_del_Rosario_de_San_Nicolás"
        ),

        // === REPORTED / NON-OFFICIAL DEVOTIONS & UNDER DISCERNMENT ===
        CompendiumApparition(
            "app_tre_fontane", "Our Lady of Revelation (Tre Fontane)", "Virgen de la Revelación (Tre Fontane)",
            "Rome, Italy", "Roma, Italia", 1947, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Bruno Cornacchiola and his children", "Bruno Cornacchiola y sus hijos",
            "A Roman grotto devotion where a father and three children reported seeing Mary holding Scripture; public prayer is welcomed at the shrine while supernatural status remains non-official.",
            "Devoción romana en una gruta donde un padre y sus hijos relataron ver a María sosteniendo la Biblia; santuario abierto a la oración como devoción no oficial.",
            "Cherish the Bible, live in Christian charity, and pray for unity among all believers.",
            "Valora la Biblia, vive en caridad cristiana y ora por la unidad entre todos los creyentes.",
            "Hold close to Scripture and respond to anger with gentle mercy.",
            "Guarda cerca la Escritura y responde al enojo con misericordia.",
            ART_LOURDES, "Virgin_of_Revelation", "Virgen_de_la_Revelación"
        ),
        CompendiumApparition(
            "app_lipa", "Mary Mediatrix of All Grace (Lipa)", "María Medianera de Todas las Gracias (Lipa)",
            "Batangas, Philippines", "Batangas, Filipinas", 1948, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Teresita Castillo", "Teresita Castillo",
            "Cherished Filipino private devotion linked to accounts of falling rose petals inviting humility and gentle prayer; note that the Vatican has not officially approved the reported apparition.",
            "Querida devoción privada en Filipinas asociada a relatos de pétalos de rosas invitando a la humildad; no cuenta con aprobación oficial del Vaticano.",
            "Walk humbly, pray quietly, and trust always in the tender mercy of Christ.",
            "Camina con humildad, ora en sencillez y confía siempre en la misericordia de Cristo.",
            "Gentle humility opens every door to grace.",
            "La humildad sencilla abre todas las puertas de la gracia.",
            ART_GUADALUPE, "Our_Lady_of_Lipa", "Nuestra_Señora_de_Lipa"
        ),
        CompendiumApparition(
            "app_garabandal", "Our Lady of Mount Carmel of Garabandal", "Nuestra Señora del Carmen de Garabandal",
            "Cantabria, Spain", "Cantabria, España", 1961, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Four village girls of Garabandal", "Cuatro niñas de Garabandal",
            "Widely discussed reported apparitions in northern Spain emphasizing kindness, repentance, and love for the Eucharist; the Church has not formally declared them supernatural.",
            "Conocidas apariciones reportadas en el norte de España sobre ser muy buenos y amar la Eucaristía; no han sido declaradas oficialmente sobrenaturales por la Iglesia.",
            "Be very good to one another, pray with sincerity, and honor Christ with daily acts of love.",
            "Sean muy buenos unos con otros, oren con sinceridad y honren a Cristo con amor cotidiano.",
            "Above all things, choose goodness and compassion toward every person.",
            "Ante todo, elijan la bondad y la compasión hacia cada persona.",
            ART_SHEPHERD, "Garabandal_apparitions", "Apariciones_de_Garabandal"
        ),
        CompendiumApparition(
            "app_zeitoun", "Our Lady of Zeitoun", "Nuestra Señora de Zeitún",
            "Cairo, Egypt", "El Cairo, Egipto", 1968, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Coptic Christian & Muslim crowds in Cairo", "Multitudes cristianas coptas y musulmanas en El Cairo",
            "Recognized by the Coptic Orthodox Patriarchate (not formally adjudicated by Rome); luminous figures and white doves seen above St. Mary's Church united Egyptians of diverse beliefs in silent wonder.",
            "Reconocida por la Iglesia Ortodoxa Copta (no formalmente por Roma); figuras luminosas y palomas blancas sobre la iglesia reunieron a vecinos de distintas creencias en paz.",
            "A wordless luminous blessing inviting unity, healing, and neighborly respect across all faiths.",
            "Una bendición luminosa en silencio que invita a la unidad, sanación y respeto entre creencias.",
            "Heaven's peace shines over every neighbor regardless of background.",
            "La paz del cielo brilla sobre cada prójimo sin distinción.",
            ART_COMMUNION, "Our_Lady_of_Zeitoun", "Nuestra_Señora_de_Zeitún"
        ),
        CompendiumApparition(
            "app_cuapa", "Our Lady of Cuapa", "Nuestra Señora de Cuapa",
            "Cuapa, Nicaragua", "Cuapa, Nicaragua", 1980, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Bernardo Martínez", "Bernardo Martínez",
            "Locally venerated Nicaraguan shrine devotion centered on a heartfelt call to build peace actively in homes and communities rather than waiting passively during conflict.",
            "Querida devoción en Nicaragua centrada en el llamado a construir activamente la paz en los hogares y comunidades con perdón y diálogo.",
            "Do not only ask for peace — build peace every day with your own words, forgiveness, and deeds.",
            "No solo pidan la paz: constrúyanla cada día con sus palabras, perdón y obras.",
            "Reconciliation starts inside our own hearts and families.",
            "La reconciliación comienza en nuestro propio corazón y familia.",
            ART_GUADALUPE, "Our_Lady_of_Cuapa", "Virgen_de_Cuapa"
        ),
        CompendiumApparition(
            "app_medjugorje", "Our Lady Queen of Peace (Medjugorje)", "Reina de la Paz (Medjugorje)",
            "Bosnia and Herzegovina", "Bosnia y Herzegovina", 1981, ApparitionStatus.REPORTED_UNDER_DISCERNMENT,
            "Six young parishioners of Medjugorje", "Seis jóvenes de Medjugorje",
            "In 2024 the Vatican issued a Nihil Obstat praising the pastoral fruits of prayer, peace, and reconciliation in Medjugorje while refraining from an official declaration on the supernatural origin of reported apparitions.",
            "En 2024 el Vaticano otorgó el Nihil Obstat reconociendo sus frutos pastorales de oración y reconciliación, sin pronunciarse oficialmente sobre el origen sobrenatural de las apariciones.",
            "Seek peace between God and humanity and among all neighbors through heartfelt prayer and Scripture.",
            "Busquen la paz entre Dios y la humanidad y entre todos los pueblos mediante la oración del corazón.",
            "Read the Bible daily, forgive freely, and walk as gentle peacemakers.",
            "Lean la Biblia cada día, perdonen con libertad y caminen como constructores de paz.",
            ART_LOURDES, "Our_Lady_of_Medjugorje", "Apariciones_marianas_de_Medjugorje"
        )
    )

    val allApparitions: List<CompendiumApparition> by lazy {
        (coreApparitions +
            OfflineApparitionsCompendiumExtra.extraApparitions +
            OfflineApparitionsAndStigmataExpansion.additionalApparitions +
            WebAppCatalogSyncLoader.apparitionsDelta).distinctBy { it.id }
    }
}
