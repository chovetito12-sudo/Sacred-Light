package com.example.data.offline

import com.example.data.model.QuizQuestion

data class SacramentEssentialPrayer(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val tracks: Set<SacramentTrack>,
    val cccReference: String,
    val cccSectionId: String,
    val textEn: String,
    val textEs: String,
    val tipEn: String,
    val tipEs: String
)

/**
 * Extended offline Sacraments Preparation data:
 * - Complete Baptism & Holy Matrimony lesson tracks (4 lessons each)
 * - 15 Essential Catholic Prayers required to succeed in Baptism, First Communion, Confirmation & Marriage
 * - Interactive Baptism & Marriage readiness quizzes
 * - Direct deep-link helpers into the Complete 4-Part Catechism (OfflineFullCatechismData)
 */
object OfflineSacramentsExpandedData {

    fun catechismSectionIdFor(track: SacramentTrack): String = when (track) {
        SacramentTrack.BAPTISM -> "ccc_p2_baptism"
        SacramentTrack.FIRST_COMMUNION -> "ccc_p2_eucharist"
        SacramentTrack.CONFIRMATION -> "ccc_p2_confirmation"
        SacramentTrack.MARRIAGE -> "ccc_p2_matrimony"
    }

    fun catechismRangeFor(track: SacramentTrack): String = when (track) {
        SacramentTrack.BAPTISM -> "CCC §§ 1213–1284"
        SacramentTrack.FIRST_COMMUNION -> "CCC §§ 1322–1419"
        SacramentTrack.CONFIRMATION -> "CCC §§ 1285–1321"
        SacramentTrack.MARRIAGE -> "CCC §§ 1601–1666"
    }

    fun catechismSectionIdForLesson(lesson: SacramentLesson): String = when {
        lesson.id.contains("reconciliation") -> "ccc_p2_reconciliation"
        lesson.id.contains("prayers") || lesson.id.contains("thanksgiving") -> "ccc_p4_prayer_life"
        lesson.id.contains("seven_gifts") || lesson.id.contains("twelve_fruits") -> "ccc_p3_beatitudes_virtues"
        else -> catechismSectionIdFor(lesson.track)
    }

    val essentialSacramentPrayers: List<SacramentEssentialPrayer> = listOf(
        SacramentEssentialPrayer(
            id = "pray_sign_of_cross",
            titleEn = "Sign of the Cross",
            titleEs = "La Señal de la Cruz",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 232, 2157",
            cccSectionId = "ccc_p1_creed_father",
            textEn = "In the name of the Father, and of the Son, and of the Holy Spirit. Amen.",
            textEs = "En el nombre del Padre, y del Hijo, y del Espíritu Santo. Amén.",
            tipEn = "Begins and ends every Mass, prayer, and sacrament—remembering our Baptism into the Holy Trinity.",
            tipEs = "Inicia y cierra toda Misa, oración y sacramento recordando nuestro Bautismo en la Santísima Trinidad."
        ),
        SacramentEssentialPrayer(
            id = "pray_our_father",
            titleEn = "The Our Father (Lord's Prayer)",
            titleEs = "El Padre Nuestro",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 2759–2865",
            cccSectionId = "ccc_p4_our_father",
            textEn = "Our Father, who art in heaven, hallowed be thy name; thy kingdom come, thy will be done on earth as it is in heaven. Give us this day our daily bread, and forgive us our trespasses, as we forgive those who trespass against us; and lead us not into temptation, but deliver us from evil. Amen.",
            textEs = "Padre nuestro que estás en el cielo, santificado sea tu Nombre; venga a nosotros tu reino; hágase tu voluntad en la tierra como en el cielo. Danos hoy nuestro pan de cada día; perdona nuestras ofensas, como también nosotros perdonamos a los que nos ofenden; no nos dejes caer en la tentación, y líbranos del mal. Amén.",
            tipEn = "Jesus's own prayer—recited at every Mass right before Holy Communion and taught in Part Four of the Catechism.",
            tipEs = "La oración que Jesús mismo enseñó—rezada en cada Misa antes de la Comunión y explicada en la Cuarta Parte del Catecismo."
        ),
        SacramentEssentialPrayer(
            id = "pray_hail_mary",
            titleEn = "Hail Mary",
            titleEs = "Ave María",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 2676–2677",
            cccSectionId = "ccc_p4_prayer_life",
            textEn = "Hail Mary, full of grace, the Lord is with thee. Blessed art thou amongst women, and blessed is the fruit of thy womb, Jesus. Holy Mary, Mother of God, pray for us sinners, now and at the hour of our death. Amen.",
            textEs = "Dios te salve, María, llena eres de gracia, el Señor es contigo. Bendita tú eres entre todas las mujeres, y bendito es el fruto de tu vientre, Jesús. Santa María, Madre de Dios, ruega por nosotros, pecadores, ahora y en la hora de nuestra muerte. Amén.",
            tipEn = "Rooted in Archangel Gabriel's greeting (Luke 1:28) and Elizabeth's blessing (Luke 1:42).",
            tipEs = "Basada en el saludo del Arcángel Gabriel (Lucas 1:28) y la bendición de Isabel (Lucas 1:42)."
        ),
        SacramentEssentialPrayer(
            id = "pray_glory_be",
            titleEn = "Glory Be (Doxology)",
            titleEs = "Gloria al Padre",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 232–267",
            cccSectionId = "ccc_p1_creed_father",
            textEn = "Glory be to the Father, and to the Son, and to the Holy Spirit, as it was in the beginning, is now, and ever shall be, world without end. Amen.",
            textEs = "Gloria al Padre, y al Hijo, y al Espíritu Santo. Como era en el principio, ahora y siempre, por los siglos de los siglos. Amén.",
            tipEn = "A joyful hymn of praise honoring the Father, Son, and Holy Spirit.",
            tipEs = "Un himno breve de alabanza para honrar al Padre, al Hijo y al Espíritu Santo."
        ),
        SacramentEssentialPrayer(
            id = "pray_act_of_contrition",
            titleEn = "Act of Contrition (For First Reconciliation & Confession)",
            titleEs = "Acto de Contrición (Para Confesión)",
            tracks = setOf(SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 1451–1454",
            cccSectionId = "ccc_p2_reconciliation",
            textEn = "My God, I am sorry for my sins with all my heart. In choosing to do wrong and failing to do good, I have sinned against You whom I should love above all things. I firmly intend, with Your help, to do penance, to sin no more, and to avoid whatever leads me to sin. Our Savior Jesus Christ suffered and died for us. In His name, my God, have mercy. Amen.",
            textEs = "Dios mío, me arrepiento de todo corazón de todos mis pecados y los aborrezco, porque al pecar, no sólo merezco las penas establecidas por Ti justamente, sino principalmente porque te ofendí, a Ti sumo Bien y digno de amor por encima de todas las cosas. Por eso propongo firmemente, con ayuda de tu gracia, no pecar más en adelante y huir de toda ocasión de pecado. Amén.",
            tipEn = "Essential to know before First Reconciliation, Confirmation, and Holy Matrimony.",
            tipEs = "Fundamental para tu Primera Confesión, Confirmación y preparación al Matrimonio."
        ),
        SacramentEssentialPrayer(
            id = "pray_apostles_creed",
            titleEn = "The Apostles' Creed",
            titleEs = "El Credo de los Apóstoles",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION),
            cccReference = "CCC §§ 185–197",
            cccSectionId = "ccc_p1_creed_father",
            textEn = "I believe in God, the Father Almighty, Creator of heaven and earth, and in Jesus Christ, His only Son, our Lord, who was conceived by the Holy Spirit, born of the Virgin Mary, suffered under Pontius Pilate, was crucified, died and was buried; He descended into hell; on the third day He rose again from the dead; He ascended into heaven, and is seated at the right hand of God the Father Almighty; from there He will come to judge the living and the dead. I believe in the Holy Spirit, the holy catholic Church, the communion of saints, the forgiveness of sins, the resurrection of the body, and life everlasting. Amen.",
            textEs = "Creo en Dios, Padre Todopoderoso, Creador del cielo y de la tierra. Creo en Jesucristo, su único Hijo, nuestro Señor, que fue concebido por obra y gracia del Espíritu Santo, nació de Santa María Virgen, padeció bajo el poder de Poncio Pilato, fue crucificado, muerto y sepultado, descendió a los infiernos, al tercer día resucitó de entre los muertos, subió a los cielos y está sentado a la derecha de Dios, Padre todopoderoso. Desde allí ha de venir a juzgar a vivos y muertos. Creo en el Espíritu Santo, la santa Iglesia católica, la comunión de los santos, el perdón de los pecados, la resurrección de la carne y la vida eterna. Amén.",
            tipEn = "The ancient baptismal profession of faith—summarized across Part One of the Catechism.",
            tipEs = "La antigua profesión de fe bautismal, explicada a lo largo de la Primera Parte del Catecismo."
        ),
        SacramentEssentialPrayer(
            id = "pray_nicene_creed",
            titleEn = "The Nicene Creed (Sunday Mass)",
            titleEs = "El Credo Niceno-Constantinopolitano (Misa Dominical)",
            tracks = setOf(SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 195–197",
            cccSectionId = "ccc_p1_creed_son",
            textEn = "I believe in one God, the Father almighty, maker of heaven and earth, of all things visible and invisible. I believe in one Lord Jesus Christ, the Only Begotten Son of God, born of the Father before all ages. God from God, Light from Light, true God from true God, begotten, not made, consubstantial with the Father; through him all things were made. For us men and for our salvation he came down from heaven, and by the Holy Spirit was incarnate of the Virgin Mary, and became man. For our sake he was crucified under Pontius Pilate, he suffered death and was buried, and rose again on the third day in accordance with the Scriptures. He ascended into heaven and is seated at the right hand of the Father. He will come again in glory to judge the living and the dead and his kingdom will have no end. I believe in the Holy Spirit, the Lord, the giver of life, who proceeds from the Father and the Son, who with the Father and the Son is adored and glorified, who has spoken through the prophets. I believe in one, holy, catholic and apostolic Church. I confess one Baptism for the forgiveness of sins and I look forward to the resurrection of the dead and the life of the world to come. Amen.",
            textEs = "Creo en un solo Dios, Padre todopoderoso, Creador del cielo y de la tierra, de todo lo visible y lo invisible. Creo en un solo Señor, Jesucristo, Hijo único de Dios, nacido del Padre antes de todos los siglos: Dios de Dios, Luz de Luz, Dios verdadero de Dios verdadero, engendrado, no creado, de la misma naturaleza del Padre, por quien todo fue hecho; que por nosotros, los hombres, y por nuestra salvación bajó del cielo, y por obra del Espíritu Santo se encarnó de María, la Virgen, y se hizo hombre; y por nuestra causa fue crucificado en tiempos de Poncio Pilato; padeció y fue sepultado, y resucitó al tercer día, según las Escrituras, y subió al cielo, y está sentado a la derecha del Padre; y de nuevo vendrá con gloria para juzgar a vivos y muertos, y su reino no tendrá fin. Creo en el Espíritu Santo, Señor y dador de vida, que procede del Padre y del Hijo, que con el Padre y el Hijo recibe una misma adoración y gloria, y que habló por los profetas. Creo en la Iglesia, que es una, santa, católica y apostólica. Confieso que hay un solo Bautismo para el perdón de los pecados. Espero la resurrección de los muertos y la vida del mundo futuro. Amén.",
            tipEn = "Proclaimed aloud together every Sunday and solemnity at Mass.",
            tipEs = "Se proclama en comunidad cada domingo y solemnidad durante la Santa Misa."
        ),
        SacramentEssentialPrayer(
            id = "pray_baptismal_promises",
            titleEn = "Renewal of Baptismal Promises",
            titleEs = "Renovación de las Promesas Bautismales",
            tracks = setOf(SacramentTrack.BAPTISM, SacramentTrack.CONFIRMATION),
            cccReference = "CCC §§ 1237, 1298",
            cccSectionId = "ccc_p2_baptism",
            textEn = "Celebrant: Do you renounce Satan, and all his works, and all his empty promises? — Response: I do.\nCelebrant: Do you believe in God, the Father Almighty, Creator of heaven and earth? — Response: I do.\nCelebrant: Do you believe in Jesus Christ, His only Son, our Lord? — Response: I do.\nCelebrant: Do you believe in the Holy Spirit, the holy Catholic Church, the communion of saints, the forgiveness of sins, the resurrection of the body, and life everlasting? — Response: I do.",
            textEs = "Celebrante: ¿Renuncian a Satanás, a todas sus obras y a todas sus seducciones? — Respuesta: Sí, renuncio.\nCelebrante: ¿Creen en Dios, Padre todopoderoso, Creador del cielo y de la tierra? — Respuesta: Sí, creo.\nCelebrante: ¿Creen en Jesucristo, su único Hijo, nuestro Señor? — Respuesta: Sí, creo.\nCelebrante: ¿Creen en el Espíritu Santo, en la santa Iglesia católica, en la comunión de los santos, en el perdón de los pecados, en la resurrección de la carne y en la vida eterna? — Respuesta: Sí, creo.",
            tipEn = "Spoken aloud by parents/godparents at infant Baptism, and personally by you at Confirmation!",
            tipEs = "Pronunciadas por padres y padrinos en el Bautismo infantil, ¡y por ti mismo en tu Confirmación!"
        ),
        SacramentEssentialPrayer(
            id = "pray_before_communion",
            titleEn = "Prayer Before Holy Communion (Centurion's Prayer)",
            titleEs = "Oración Antes de la Comunión (Oración del Centurión)",
            tracks = setOf(SacramentTrack.FIRST_COMMUNION),
            cccReference = "CCC §§ 1385–1386",
            cccSectionId = "ccc_p2_eucharist",
            textEn = "Lord, I am not worthy that You should enter under my roof, but only say the word and my soul shall be healed. Jesus, come into my heart with Your love and peace. Amen.",
            textEs = "Señor, no soy digno de que entres en mi casa, pero una palabra tuya bastará para sanarme. Jesús, ven a mi corazón con tu amor y tu paz. Amén.",
            tipEn = "Said right before walking up to receive Holy Communion (inspired by Matthew 8:8).",
            tipEs = "Se reza justo antes de pasar a comulgar (inspirada en Mateo 8:8)."
        ),
        SacramentEssentialPrayer(
            id = "pray_anima_christi",
            titleEn = "Anima Christi (After-Communion Thanksgiving)",
            titleEs = "Alma de Cristo (Acción de Gracias Después de Comulgar)",
            tracks = setOf(SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION),
            cccReference = "CCC §§ 1391–1396",
            cccSectionId = "ccc_p2_eucharist",
            textEn = "Soul of Christ, sanctify me. Body of Christ, save me. Blood of Christ, inebriate me. Water from the side of Christ, wash me. Passion of Christ, strengthen me. O good Jesus, hear me. Within Thy wounds hide me. Suffer me not to be separated from Thee. From the malicious enemy defend me. In the hour of my death call me, and bid me come unto Thee, that with Thy saints I may praise Thee forever and ever. Amen.",
            textEs = "Alma de Cristo, santifícame. Cuerpo de Cristo, sálvame. Sangre de Cristo, embriágame. Agua del costado de Cristo, lávame. Pasión de Cristo, confórtame. ¡Oh, buen Jesús!, óyeme. Dentro de tus llagas, escóndeme. No permitas que me aparte de Ti. Del maligno enemigo, defiéndeme. En la hora de mi muerte, llámame. Y mándame ir a Ti, para que con tus santos te alabe por los siglos de los siglos. Amén.",
            tipEn = "One of the Church's most beloved prayers to pray quietly right after receiving Communion.",
            tipEs = "Una de las oraciones más queridas de la Iglesia para rezar en silencio tras comulgar."
        ),
        SacramentEssentialPrayer(
            id = "pray_come_holy_spirit",
            titleEn = "Come, Holy Spirit (Confirmation Prayer)",
            titleEs = "Ven, Espíritu Santo (Oración de Confirmación)",
            tracks = setOf(SacramentTrack.CONFIRMATION, SacramentTrack.BAPTISM),
            cccReference = "CCC §§ 1302–1305, 2670",
            cccSectionId = "ccc_p2_confirmation",
            textEn = "Come, Holy Spirit, fill the hearts of Your faithful and kindle in them the fire of Your love. Send forth Your Spirit and they shall be created, and You shall renew the face of the earth. O God, who by the light of the Holy Spirit did instruct the hearts of the faithful, grant that by the same Holy Spirit we may be truly wise and ever enjoy His consolations. Through Christ our Lord. Amen.",
            textEs = "Ven, Espíritu Santo, llena los corazones de tus fieles y enciende en ellos el fuego de tu amor. Envía tu Espíritu y todo será creado, y renovarás la faz de la tierra. Oh Dios, que has iluminado los corazones de tus hijos con la luz del Espíritu Santo; haznos dóciles a sus inspiraciones para gustar siempre el bien y gozar de su consuelo. Por Jesucristo nuestro Señor. Amén.",
            tipEn = "Pray this daily during your Confirmation preparation to welcome the 7 Gifts of the Spirit.",
            tipEs = "Rézala cada día durante tu preparación para abrir el corazón a los 7 Dones del Espíritu."
        ),
        SacramentEssentialPrayer(
            id = "pray_seven_gifts_spirit",
            titleEn = "Prayer for the Seven Gifts of the Holy Spirit",
            titleEs = "Oración por los Siete Dones del Espíritu Santo",
            tracks = setOf(SacramentTrack.CONFIRMATION),
            cccReference = "CCC §§ 1830–1831",
            cccSectionId = "ccc_p3_beatitudes_virtues",
            textEn = "Lord Jesus Christ, send upon me Your Holy Spirit with His sevenfold gifts: the Spirit of Wisdom, Understanding, Counsel, Fortitude, Knowledge, Piety, and holy Wonder and Awe in Your presence. Strengthen me to live Your Gospel with joy, courage, and peace. Amen.",
            textEs = "Señor Jesucristo, derrama sobre mí tu Espíritu Santo con sus siete dones: Sabiduría, Entendimiento, Consejo, Fortaleza, Ciencia, Piedad y santo Temor de Dios. Fortaléceme para vivir tu Evangelio con alegría, valentía y paz. Amén.",
            tipEn = "Directly mirrors the Bishop's prayer during the Laying On of Hands in Confirmation!",
            tipEs = "¡Refleja directamente la oración del Obispo en la Imposición de Manos de la Confirmación!"
        ),
        SacramentEssentialPrayer(
            id = "pray_theological_virtues",
            titleEn = "Acts of Faith, Hope, and Charity (Love)",
            titleEs = "Actos de Fe, Esperanza y Caridad",
            tracks = setOf(SacramentTrack.FIRST_COMMUNION, SacramentTrack.CONFIRMATION, SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 1812–1829",
            cccSectionId = "ccc_p3_beatitudes_virtues",
            textEn = "Faith: O my God, I firmly believe all the truths You have revealed through Your Church, because You can neither deceive nor be deceived.\nHope: O my God, relying on Your infinite mercy and promises, I hope to obtain pardon of my sins, the help of Your grace, and life everlasting.\nCharity: O my God, I love You above all things with my whole heart and soul, and I love my neighbor as myself for love of You. Amen.",
            textEs = "Fe: Dios mío, creo firmemente todas las verdades que has revelado y nos enseñas por tu Iglesia, porque Tú no puedes engañarte ni engañarnos.\nEsperanza: Dios mío, confío en tu misericordia infinita y espero recibir tu gracia en esta vida y la vida eterna.\nCaridad: Dios mío, te amo sobre todas las cosas con todo mi corazón y amo a mi prójimo como a mí mismo por amor a Ti. Amén.",
            tipEn = "Strengthens the three theological virtues poured into our souls at Baptism.",
            tipEs = "Fortalece las tres virtudes teologales infundidas en nuestra alma desde el Bautismo."
        ),
        SacramentEssentialPrayer(
            id = "pray_marriage_vows_rings",
            titleEn = "Catholic Marriage Vows & Exchange of Rings",
            titleEs = "Promesas Matrimoniales y Entrega de Anillos",
            tracks = setOf(SacramentTrack.MARRIAGE),
            cccReference = "CCC §§ 1625–1632",
            cccSectionId = "ccc_p2_matrimony",
            textEn = "Vows: I, [Name], take you, [Name], to be my wife/husband. I promise to be faithful to you in good times and in bad, in sickness and in health, to love you and to honor you all the days of my life.\nRings: [Name], receive this ring as a sign of my love and fidelity. In the name of the Father, and of the Son, and of the Holy Spirit.",
            textEs = "Promesas: Yo, [Nombre], te recibo a ti, [Nombre], como mi esposa/esposo, y me entrego a ti, y prometo serte fiel en la prosperidad y en la adversidad, en la salud y en la enfermedad, y así amarte y respetarte todos los días de mi vida.\nAnillos: [Nombre], recibe esta alianza en señal de mi amor y fidelidad a ti. En el nombre del Padre, y del Hijo, y del Espíritu Santo.",
            tipEn = "In the Latin Rite, the bride and groom themselves are the ministers of Christ's grace to one another through free, lifelong consent.",
            tipEs = "En el Rito Latino, los propios esposos son los ministros de la gracia de Cristo al otorgarse su consentimiento libre para toda la vida."
        ),
        SacramentEssentialPrayer(
            id = "pray_domestic_church_blessing",
            titleEn = "Prayer for a Newlywed Couple & Domestic Church",
            titleEs = "Oración por los Esposos y la Iglesia Doméstica",
            tracks = setOf(SacramentTrack.MARRIAGE, SacramentTrack.BAPTISM),
            cccReference = "CCC §§ 1655–1658",
            cccSectionId = "ccc_p2_matrimony",
            textEn = "Heavenly Father, bless our marriage and home as a true Domestic Church. Make our love patient, forgiving, joyful, and generous. Welcome Christ at our table, guard any children entrusted to our care, and let our family radiate Your peace to every neighbor. Through Jesus Christ, with the prayers of Mary and Saint Joseph. Amen.",
            textEs = "Padre Celestial, bendice nuestro matrimonio y nuestro hogar como una verdadera Iglesia Doméstica. Haz nuestro amor paciente, generoso, alegre y capaz de perdonar siempre. Acompáñanos a nuestra mesa, protege a los hijos que nos confíes y haz que nuestra familia irradie tu paz. Por Jesucristo nuestro Señor, con María y San José. Amén.",
            tipEn = "CCC § 1656 calls the Christian family the 'Domestic Church'—where faith, prayer, and mercy are first learned.",
            tipEs = "El Catecismo (§ 1656) llama a la familia cristiana 'Iglesia Doméstica', el primer lugar donde se aprende la fe y el amor."
        )
    )

    val baptismAndMarriageLessons: List<SacramentLesson> = listOf(
        // BAPTISM TRACK (4 detailed lessons)
        SacramentLesson(
            id = "bp_01_gateway_new_life",
            track = SacramentTrack.BAPTISM,
            stepNumber = 1,
            titleEn = "Baptism: The Gateway to New Life in Christ",
            titleEs = "Bautismo: La Puerta de la Vida Nueva en Cristo",
            scriptureRef = "Matthew 28:19 • John 3:5 • CCC §§ 1213–1228",
            summaryEn = "Holy Baptism is the foundation of the whole Christian life and the gateway to all the other sacraments. Through water and the Holy Spirit, we are freed from original sin, reborn as beloved daughters and sons of God, and welcomed into the Body of Christ.",
            summaryEs = "El Santo Bautismo es el fundamento de toda la vida cristiana y la puerta de entrada a los demás sacramentos. Por el agua y el Espíritu Santo somos liberados del pecado original, renacemos como hijos amados de Dios e ingresamos en el Cuerpo de Cristo.",
            keyStepsEn = listOf(
                "Baptism leaves an indelible spiritual mark (character) on the soul—it is received once and lasts forever.",
                "Essential Rite: Pouring or immersion in water with the Trinitarian words: 'I baptize you in the name of the Father, and of the Son, and of the Holy Spirit.'",
                "God welcomes both infants (brought in the faith of parents and the Church) and adults/youth (through OCIA)."
            ),
            keyStepsEs = listOf(
                "El Bautismo imprime un sello espiritual indeleble en el alma—se recibe una sola vez para toda la eternidad.",
                "Rito esencial: inmersión o infusión con agua pronunciando: 'Yo te bautizo en el nombre del Padre, y del Hijo, y del Espíritu Santo'.",
                "La Iglesia acoge tanto a niños pequeños (en la fe de padres y padrinos) como a jóvenes y adultos (mediante RICA)."
            ),
            guideSpeakerNameEn = "Jesus",
            guideSpeakerNameEs = "Jesús",
            guideLineEn = "When I stepped into the Jordan River, the heavens opened and the Father declared His delight. In Baptism, Heaven speaks that same love over you: 'You are My beloved child!'",
            guideLineEs = "Cuando entré al río Jordán, se abrió el cielo y el Padre expresó su amor. En el Bautismo, el cielo repite sobre ti: '¡Tú eres mi hijo amado!'",
            liveChatPromptEn = "Lord Jesus, can You explain the meaning of Catholic Baptism and why it is called the gateway to the sacraments in CCC 1213?",
            liveChatPromptEs = "Señor Jesús, ¿puedes explicarme el sentido del Bautismo católico y por qué el Catecismo (1213) lo llama la puerta de los sacramentos?"
        ),
        SacramentLesson(
            id = "bp_02_sacred_symbols",
            track = SacramentTrack.BAPTISM,
            stepNumber = 2,
            titleEn = "Sacred Symbols: Water, Oil, White Garment & Candle",
            titleEs = "Símbolos Sagrados: Agua, Óleos, Vestidura Blanca y Cirio",
            scriptureRef = "Romans 6:3–4 • Galatians 3:27 • CCC §§ 1234–1245",
            summaryEn = "Every visible sign in the Baptismal Rite reveals an invisible gift of grace—cleansing water, strengthening Oil of Catechumens, royal Sacred Chrism, a bright white garment, and the flame of the Paschal Candle.",
            summaryEs = "Cada signo visible del Bautismo revela un don invisible de gracia: el agua que purifica, el Óleo de los Catecúmenos, el Santo Crisma, la vestidura blanca y la luz del Cirio Pascual.",
            keyStepsEn = listOf(
                "Sign of the Cross on the forehead: Marks the person as belonging to Christ.",
                "Water & Sacred Chrism: Washes away sin and anoints the baptized as priest, prophet, and king with Christ.",
                "White Garment & Baptismal Candle: Signifies putting on Christ's purity and keeping His light burning brightly."
            ),
            keyStepsEs = listOf(
                "Señal de la Cruz en la frente: Marca al bautizado como perteneciente a Cristo.",
                "Agua y Santo Crisma: Purifica del pecado y unge como sacerdote, profeta y rey en Cristo.",
                "Vestidura Blanca y Cirio Bautismal: Significan revestirse de la luz de Cristo y mantener encendida su llama."
            ),
            guideSpeakerNameEn = "Holy Mother Mary",
            guideSpeakerNameEs = "Santísima Madre María",
            guideLineEn = "Whenever you light a baptismal candle on your child's baptism anniversary, remember that the Light of Christ shines within your home.",
            guideLineEs = "Cada vez que enciendan el cirio bautismal en su aniversario, recuerden que la Luz de Cristo brilla en su hogar.",
            liveChatPromptEn = "Holy Mother Mary, what do the white garment, Sacred Chrism, and baptismal candle mean during the Rite of Baptism?",
            liveChatPromptEs = "Madre María, ¿qué significan la vestidura blanca, el Santo Crisma y el cirio durante el Rito del Bautismo?"
        ),
        SacramentLesson(
            id = "bp_03_parents_godparents",
            track = SacramentTrack.BAPTISM,
            stepNumber = 3,
            titleEn = "Role of Parents & Godparents (Sponsors)",
            titleEs = "Misión de Padres y Padrinos de Bautismo",
            scriptureRef = "Deuteronomy 6:6–7 • CCC §§ 1253–1255",
            summaryEn = "Baptism grows inside a loving community of faith. Parents are the first teachers of prayer, and Godparents promise to walk beside the child or adult as living examples of Catholic faith.",
            summaryEs = "La gracia bautismal florece en comunidad. Los padres son los primeros educadores en la fe, y los padrinos se comprometen a acompañar al bautizado con su ejemplo y oración.",
            keyStepsEn = listOf(
                "At least one Godparent (Sponsor) must be a practicing Confirmed Catholic (age 16+, not the child's parent).",
                "Parents and Godparents attend a short parish Baptism preparation class together.",
                "Bring the child's birth certificate (or adult ID) and coordinate a celebration date with your local parish."
            ),
            keyStepsEs = listOf(
                "Al menos un padrino o madrina debe ser católico confirmado y practicante (mayor de 16 años, distinto de los padres).",
                "Padres y padrinos asisten juntos a las pláticas prebautismales de la parroquia.",
                "Preparen el acta de nacimiento y acuerden la fecha de celebración con la oficina parroquial."
            ),
            guideSpeakerNameEn = "Saint Juan Diego",
            guideSpeakerNameEs = "San Juan Diego",
            guideLineEn = "Being asked to serve as a Godparent is a sacred honor—pray for your godchild by name every week and cheer them on toward First Communion and Confirmation!",
            guideLineEs = "Ser elegido padrino o madrina es un honor sagrado—ora por tu ahijado por su nombre cada semana y acompáñalo hasta su Comunión y Confirmación.",
            liveChatPromptEn = "Saint Juan Diego, what are the requirements and spiritual responsibilities of Catholic godparents at Baptism?",
            liveChatPromptEs = "San Juan Diego, ¿cuáles son los requisitos y responsabilidades espirituales de los padrinos de Bautismo?"
        ),
        SacramentLesson(
            id = "bp_04_adult_baptism_ocia",
            track = SacramentTrack.BAPTISM,
            stepNumber = 4,
            titleEn = "Adult Baptism (OCIA) & Baptismal Checklist",
            titleEs = "Bautismo de Adultos (RICA) y Lista de Preparación",
            scriptureRef = "Acts 2:38 • CCC §§ 1247–1252",
            summaryEn = "Adults and older children seeking Baptism enter the Order of Christian Initiation of Adults (OCIA), culminating in the joyful Easter Vigil where Baptism, Confirmation, and First Eucharist are celebrated together!",
            summaryEs = "Los adultos y jóvenes mayores que desean bautizarse recorren el Ritual de Iniciación Cristiana de Adultos (RICA), que culmina en la alegre Vigilia Pascual recibiendo Bautismo, Confirmación y Eucaristía.",
            keyStepsEn = listOf(
                "Practice the Renewal of Baptismal Promises and the Apostles' Creed (see Essential Prayers below!).",
                "Keep your Baptism Certificate safely—it will be needed later for First Communion, Confirmation, and Marriage.",
                "Celebrate your Baptism anniversary each year as your 'spiritual birthday'!"
            ),
            keyStepsEs = listOf(
                "Practica la Renovación de Promesas Bautismales y el Credo de los Apóstoles (en Oraciones Esenciales).",
                "Guarda con cariño tu Acta de Bautismo—la necesitarás para Primera Comunión, Confirmación y Matrimonio.",
                "¡Celebra cada año el aniversario de tu Bautismo como tu cumpleaños espiritual!"
            ),
            guideSpeakerNameEn = "Jesus & Holy Mother Mary",
            guideSpeakerNameEs = "Jesús y Madre María",
            guideLineEn = "It is never too early and never too late to step into the living waters of grace. The whole communion of saints rejoices at every Baptism!",
            guideLineEs = "Nunca es demasiado temprano ni demasiado tarde para entrar en las aguas vivas de la gracia. ¡Todo el cielo celebra cada Bautismo!",
            liveChatPromptEn = "Jesus and Mother Mary, how does Adult Baptism through OCIA work and how can I prepare my heart?",
            liveChatPromptEs = "Jesús y Madre María, ¿cómo funciona el Bautismo de adultos en RICA y cómo preparo mi corazón?"
        ),

        // HOLY MATRIMONY (MARRIAGE) TRACK (4 detailed lessons)
        SacramentLesson(
            id = "mr_01_covenant_of_love",
            track = SacramentTrack.MARRIAGE,
            stepNumber = 1,
            titleEn = "Holy Matrimony: A Lifelong Covenant Reflecting Christ's Love",
            titleEs = "Santo Matrimonio: Alianza de Amor para Toda la Vida",
            scriptureRef = "Genesis 2:24 • Ephesians 5:25–32 • CCC §§ 1601–1617",
            summaryEn = "Catholic Marriage is a sacred covenant by which a man and a woman establish a lifelong partnership of love ordered toward the good of the spouses and the welcoming and education of children—elevated by Christ to the dignity of a Sacrament.",
            summaryEs = "El Matrimonio católico es una alianza sagrada por la cual un hombre y una mujer forman una comunidad íntima de vida y amor ordenada al bien de los esposos y a la acogida y educación de los hijos, elevada por Cristo a la dignidad de Sacramento.",
            keyStepsEn = listOf(
                "Marriage is more than a legal contract—it is a covenant witnessed by God that pours out daily sacramental grace.",
                "Three pillars of valid Catholic consent: Free & total self-gift, Lifelong Fidelity (unity & indissolubility), and Openness to Life.",
                "Jesus performed His very first miracle at the Wedding at Cana (John 2), blessing married joy with abundance!"
            ),
            keyStepsEs = listOf(
                "El Matrimonio es más que un contrato civil—es una alianza ante Dios que derrama gracia sacramental cada día.",
                "Tres pilares del consentimiento válido: entrega libre y total, fidelidad indisoluble de por vida y apertura a la vida.",
                "¡Jesús realizó su primer milagro en las Bodas de Caná (Juan 2), bendiciendo la alegría de los esposos!"
            ),
            guideSpeakerNameEn = "Jesus & Holy Mother Mary",
            guideSpeakerNameEs = "Jesús y Madre María",
            guideLineEn = "At Cana, I noticed when the wine ran low and brought the couple straight to My Son. Invite Jesus and me into every season of your marriage—and love will never run dry!",
            guideLineEs = "En Caná noté que faltaba el vino y llevé a los novios directo a mi Hijo. Inviten a Jesús y a mí en cada etapa de su matrimonio, ¡y el amor nunca se agotará!",
            liveChatPromptEn = "Jesus and Mother Mary, what makes Catholic Matrimony a sacrament according to CCC 1601–1617, and how can couples keep Christ at the center?",
            liveChatPromptEs = "Jesús y Madre María, ¿qué hace que el Matrimonio católico sea un sacramento según el Catecismo (1601–1617) y cómo mantener a Cristo en el centro?"
        ),
        SacramentLesson(
            id = "mr_02_consent_and_vows",
            track = SacramentTrack.MARRIAGE,
            stepNumber = 2,
            titleEn = "Matrimonial Consent, Vows & Exchange of Rings",
            titleEs = "El Consentimiento, las Promesas y los Anillos",
            scriptureRef = "Mark 10:6–9 • 1 Corinthians 13:4–7 • CCC §§ 1625–1632",
            summaryEn = "In the Catholic Wedding Rite, the bride and groom themselves are the ministers of Christ's grace, conferring the Sacrament upon one another as they freely exchange vows before the priest or deacon and two witnesses.",
            summaryEs = "En el Rito del Matrimonio, los mismos novios son los ministros de la gracia de Cristo, otorgándose el Sacramento al expresar libremente su consentimiento ante el sacerdote o diácono y dos testigos.",
            keyStepsEn = listOf(
                "Questions Before Consent: Confirming you come freely without coercion, promise lifelong fidelity, and will lovingly accept children from God.",
                "Exchange of Vows & Rings: Speak your vows aloud (practice them in Essential Prayers below!).",
                "Nuptial Blessing & Unity: The Church invokes the Holy Spirit to strengthen your home in patience, mercy, and joy."
            ),
            keyStepsEs = listOf(
                "Escrutinio antes del consentimiento: Confirmar libertad total, fidelidad para toda la vida y apertura generosa a los hijos.",
                "Promesas y Anillos: Pronuncien sus votos con serenidad (¡practíquenlos en Oraciones Esenciales!).",
                "Bendición Nupcial: La Iglesia invoca al Espíritu Santo para fortalecer su hogar con paciencia, perdón y alegría."
            ),
            guideSpeakerNameEn = "Holy Mother Mary",
            guideSpeakerNameEs = "Santísima Madre María",
            guideLineEn = "Saint Joseph and I built our Nazareth home on quiet faithfulness, deep respect, and trusting God together—those simple virtues make every vow shine.",
            guideLineEs = "San José y yo construimos el hogar de Nazaret con fidelidad silenciosa, respeto profundo y confianza en Dios—esas virtudes hacen brillar cada promesa.",
            liveChatPromptEn = "Holy Mother Mary, can you walk us through the Catholic Wedding vows, rings, and Nuptial Blessing so we feel ready?",
            liveChatPromptEs = "Madre María, ¿puedes explicarnos paso a paso las promesas matrimoniales, los anillos y la Bendición Nupcial?"
        ),
        SacramentLesson(
            id = "mr_03_domestic_church",
            track = SacramentTrack.MARRIAGE,
            stepNumber = 3,
            titleEn = "Building a 'Domestic Church' & Daily Mercy",
            titleEs = "Construyendo una 'Iglesia Doméstica' de Amor y Perdón",
            scriptureRef = "Colossians 3:12–17 • CCC §§ 1655–1658",
            summaryEn = "The Catechism calls the Christian family the 'Domestic Church'—a sanctuary where spouses pray together, forgive swiftly, welcome guests with hospitality, and pass on faith and character to the next generation.",
            summaryEs = "El Catecismo llama a la familia cristiana 'Iglesia Doméstica': un santuario donde los esposos oran juntos, perdonan pronto, practican la hospitalidad y transmiten la fe y los valores.",
            keyStepsEn = listOf(
                "Pray together daily—even two quiet minutes holding hands before sleep transforms a marriage.",
                "Practice the three golden words of family peace: 'Please,' 'Thank you,' and 'I'm sorry.'",
                "Celebrate Sunday Mass together and seek Reconciliation whenever hurts need gentle healing."
            ),
            keyStepsEs = listOf(
                "Oren juntos cada día—incluso dos minutos tomados de la mano antes de dormir transforman el hogar.",
                "Practiquen las tres palabras de oro en casa: 'Con permiso / Por favor', 'Gracias' y 'Perdóname'.",
                "Participen juntos en la Misa dominical y acudan a la Reconciliación cuando haga falta sanar heridas."
            ),
            guideSpeakerNameEn = "Saint Juan Diego",
            guideSpeakerNameEs = "San Juan Diego",
            guideLineEn = "My beloved wife María Lucía and I walked together in humility and prayer! A marriage anchored in kindness and daily gratitude becomes a light for the whole neighborhood.",
            guideLineEs = "¡Mi amada esposa María Lucía y yo caminamos juntos en humildad y oración! Un matrimonio anclado en la bondad ilumina a todo el vecindario.",
            liveChatPromptEn = "Saint Juan Diego, what practical habits help a married couple build a warm, peaceful Domestic Church?",
            liveChatPromptEs = "San Juan Diego, ¿qué hábitos sencillos ayudan a un matrimonio a construir una Iglesia Doméstica llena de paz?"
        ),
        SacramentLesson(
            id = "mr_04_parish_marriage_prep",
            track = SacramentTrack.MARRIAGE,
            stepNumber = 4,
            titleEn = "Parish Marriage Preparation (Pre-Cana) Checklist",
            titleEs = "Lista Práctica de Preparación Matrimonial (Pláticas Prematrimoniales)",
            scriptureRef = "Proverbs 3:5–6 • CCC §§ 1632–1637",
            summaryEn = "Preparing early with your local parish ensures every spiritual, liturgical, and canonical detail unfolds peacefully before your wedding day.",
            summaryEs = "Prepararse con anticipación en tu parroquia permite vivir cada paso espiritual, litúrgico y documental con calma y alegría.",
            keyStepsEn = listOf(
                "Contact your parish 6–12 months before your wedding date to meet with a priest or deacon.",
                "Gather recent copies (issued within 6 months) of Baptism and Confirmation certificates from the parishes where they were received.",
                "Complete Pre-Cana / Engaged Encounter formation, Natural Family Planning introduction, and celebrate Reconciliation prior to the wedding Mass."
            ),
            keyStepsEs = listOf(
                "Acérquense a su parroquia entre 6 y 12 meses antes de la boda para conversar con el sacerdote o diácono.",
                "Soliciten actas actualizadas de Bautismo y Confirmación en las parroquias donde recibieron esos sacramentos.",
                "Completen las pláticas prematrimoniales y celebren el sacramento de la Reconciliación antes de la Misa nupcial."
            ),
            guideSpeakerNameEn = "Jesus",
            guideSpeakerNameEs = "Jesús",
            guideLineEn = "Build your marriage on the solid rock of My Word and daily grace—then no storm can shake the love I weave between your hearts.",
            guideLineEs = "Edifiquen su matrimonio sobre la roca firme de Mi Palabra y la gracia diaria—así ninguna tormenta podrá derrumbar su amor.",
            liveChatPromptEn = "Lord Jesus, can You help us prepare spiritually and practically for Pre-Cana and our Catholic wedding day?",
            liveChatPromptEs = "Señor Jesús, ¿nos ayudas a prepararnos espiritual y prácticamente para nuestras pláticas prematrimoniales y nuestra boda católica?"
        )
    )

    val baptismQuiz: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "bp_q1",
            promptEn = "Why does the Catechism (CCC § 1213) call Baptism the 'gateway' of the sacraments?",
            promptEs = "¿Por qué el Catecismo (§ 1213) llama al Bautismo la 'puerta' de los sacramentos?",
            optionsEn = listOf(
                "It opens access to new life in Christ and all the other sacraments",
                "It is only celebrated outdoors",
                "It replaces Sunday Mass",
                "It is repeated every year"
            ),
            optionsEs = listOf(
                "Abre el acceso a la vida nueva en Cristo y a todos los demás sacramentos",
                "Solo se celebra al aire libre",
                "Sustituye la Misa dominical",
                "Se repite cada año"
            ),
            correctIndex = 0,
            explanationEn = "Baptism frees us from sin, makes us adopted children of God and members of Christ, and opens the door to all the other sacraments!",
            explanationEs = "¡El Bautismo nos libera del pecado, nos hace hijos de Dios y abre la puerta a los demás sacramentos!",
            speakerNoteEn = "Jesus: Through water and the Spirit, you are forever welcomed into My Father's family.",
            speakerNoteEs = "Jesús: Por el agua y el Espíritu quedas acogido para siempre en la familia de Mi Padre."
        ),
        QuizQuestion(
            id = "bp_q2",
            promptEn = "Which words are essential to the Rite of Baptism as commanded by Jesus in Matthew 28:19?",
            promptEs = "¿Qué palabras son esenciales en el Rito del Bautismo según el mandato de Jesús en Mateo 28:19?",
            optionsEn = listOf(
                "I baptize you in the name of the Father, and of the Son, and of the Holy Spirit",
                "Peace and blessings upon your house",
                "May wisdom be yours forever",
                "Welcome to the parish community"
            ),
            optionsEs = listOf(
                "Yo te bautizo en el nombre del Padre, y del Hijo, y del Espíritu Santo",
                "Paz y bendición para tu casa",
                "Que la sabiduría esté contigo",
                "Bienvenido a la parroquia"
            ),
            correctIndex = 0,
            explanationEn = "Water plus the Trinitarian formula ('Father, Son, and Holy Spirit') constitutes the essential rite of Baptism (CCC § 1240).",
            explanationEs = "El agua junto con la fórmula trinitaria ('Padre, Hijo y Espíritu Santo') forman el rito esencial del Bautismo (CCC § 1240).",
            speakerNoteEn = "Holy Mother Mary: Every Sign of the Cross reminds us of our Trinitarian Baptism!",
            speakerNoteEs = "Madre María: ¡Cada Señal de la Cruz nos recuerda nuestro Bautismo trinitario!"
        ),
        QuizQuestion(
            id = "bp_q3",
            promptEn = "What does the white garment given at Baptism symbolize?",
            promptEs = "¿Qué simboliza la vestidura blanca entregada en el Bautismo?",
            optionsEn = listOf(
                "That the baptized person has 'put on Christ' and risen with Him",
                "Winter weather protection",
                "A choir uniform",
                "A pilgrimage souvenir"
            ),
            optionsEs = listOf(
                "Que el bautizado se ha 'revestido de Cristo' y resucitado con Él",
                "Abrigo para el invierno",
                "Uniforme del coro",
                "Un recuerdo de viaje"
            ),
            correctIndex = 0,
            explanationEn = "CCC § 1243 explains that the white garment signifies putting on Christ and being called to bring that dignity unstained into eternal life.",
            explanationEs = "El Catecismo (§ 1243) enseña que la vestidura blanca simboliza revestirse de Cristo y conservar limpia esa dignidad.",
            speakerNoteEn = "St. Juan Diego: May your baptismal candle and white garment shine with gentle kindness!",
            speakerNoteEs = "San Juan Diego: ¡Que tu cirio y vestidura blanca brillen siempre con bondad!"
        ),
        QuizQuestion(
            id = "bp_q4",
            promptEn = "How many times can a person validly receive the Sacrament of Baptism?",
            promptEs = "¿Cuántas veces puede una persona recibir válidamente el Sacramento del Bautismo?",
            optionsEn = listOf("Once in a lifetime—it leaves an indelible spiritual seal", "Every Easter", "Three times", "Whenever moving parishes"),
            optionsEs = listOf("Una sola vez en la vida—imprime un sello espiritual indeleble", "Cada Pascua", "Tres veces", "Al cambiar de parroquia"),
            correctIndex = 0,
            explanationEn = "Baptism imprints a permanent, indelible spiritual seal (character) on the soul and can never be repeated (CCC § 1272).",
            explanationEs = "El Bautismo imprime un sello espiritual permanente en el alma y nunca se repite (CCC § 1272).",
            speakerNoteEn = "Jesus: Once sealed in My love, you belong to God forever!",
            speakerNoteEs = "Jesús: ¡Una vez sellado en Mi amor, perteneces a Dios para siempre!"
        )
    )

    val marriageQuiz: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "mr_q1",
            promptEn = "In the Latin Catholic Church, who confers the Sacrament of Matrimony upon one another?",
            promptEs = "En la Iglesia Católica de Rito Latino, ¿quiénes se confieren mutuamente el Sacramento del Matrimonio?",
            optionsEn = listOf(
                "The bride and groom themselves through their free exchange of consent",
                "Only the best man and maid of honor",
                "The parish choir",
                "The civil courthouse clerk"
            ),
            optionsEs = listOf(
                "Los propios esposos mediante su consentimiento libre ante la Iglesia",
                "Solo los padrinos de lazo",
                "El coro parroquial",
                "El registro civil"
            ),
            correctIndex = 0,
            explanationEn = "CCC § 1623 teaches that the spouses themselves mutually confer the sacrament of Matrimony by expressing their consent before the Church's witness!",
            explanationEs = "El Catecismo (§ 1623) enseña que los esposos mismos se confieren el sacramento al expresar su consentimiento ante la Iglesia.",
            speakerNoteEn = "Jesus: Your free 'I do' makes My covenant love visible in the world!",
            speakerNoteEs = "Jesús: ¡Tu 'Sí' libre hace visible Mi amor de alianza en el mundo!"
        ),
        QuizQuestion(
            id = "mr_q2",
            promptEn = "At which wedding did Jesus perform His first public miracle?",
            promptEs = "¿En qué boda realizó Jesús su primer milagro público?",
            optionsEn = listOf("The Wedding at Cana", "A banquet in Rome", "The Feast in Capernaum", "A dinner in Jericho"),
            optionsEs = listOf("Las Bodas de Caná", "Un banquete en Roma", "La fiesta en Cafarnaúm", "Una cena en Jericó"),
            correctIndex = 0,
            explanationEn = "At the Wedding at Cana (John 2:1–11), at Mary's gentle request, Jesus turned water into choice wine—honoring marriage as a sacred sign of joy (CCC § 1613).",
            explanationEs = "En las Bodas de Caná (Juan 2:1–11), a pedido de María, Jesús convirtió el agua en el mejor vino, bendiciendo la alegría matrimonial (CCC § 1613).",
            speakerNoteEn = "Holy Mother Mary: Do whatever He tells you, and He will bless your home abundantly!",
            speakerNoteEs = "Madre María: ¡Hagan todo lo que Él les diga y bendecirá su hogar en abundancia!"
        ),
        QuizQuestion(
            id = "mr_q3",
            promptEn = "What beautiful title does the Catechism (CCC § 1656) give to the Christian family?",
            promptEs = "¿Qué hermoso título da el Catecismo (§ 1656) a la familia cristiana?",
            optionsEn = listOf("The Domestic Church", "The Private Guild", "The Outer Court", "The Silent Tower"),
            optionsEs = listOf("La Iglesia Doméstica", "El Gremio Privado", "El Atrio Exterior", "La Torre Silenciosa"),
            correctIndex = 0,
            explanationEn = "The Christian home is the 'Domestic Church'—a living community of grace, prayer, forgiveness, and hospitality!",
            explanationEs = "¡El hogar cristiano es la 'Iglesia Doméstica': una comunidad viva de gracia, oración, perdón y hospitalidad!",
            speakerNoteEn = "St. Juan Diego: Every prayer spoken around the family table turns your house into a chapel!",
            speakerNoteEs = "San Juan Diego: ¡Cada oración en la mesa familiar convierte tu casa en una capilla!"
        ),
        QuizQuestion(
            id = "mr_q4",
            promptEn = "Which three essential qualities belong to valid Catholic matrimonial consent?",
            promptEs = "¿Qué tres cualidades esenciales pertenecen al consentimiento matrimonial católico válido?",
            optionsEn = listOf(
                "Freedom, lifelong fidelity, and openness to children",
                "Wealth, fame, and a large banquet",
                "Temporary trial, secrecy, and wealth",
                "Living in the same city forever"
            ),
            optionsEs = listOf(
                "Libertad, fidelidad para toda la vida y apertura a la vida",
                "Riqueza, fama y un gran banquete",
                "Prueba temporal y secreto",
                "Vivir siempre en la misma ciudad"
            ),
            correctIndex = 0,
            explanationEn = "CCC §§ 1625–1654 highlight full freedom, unity & indissoluble fidelity, and generous openness to life as the pillars of Christian marriage.",
            explanationEs = "El Catecismo (§§ 1625–1654) enseña la plena libertad, la unidad y fidelidad indisoluble, y la generosa apertura a la vida.",
            speakerNoteEn = "Jesus & Mary: May your covenant radiate mercy, joy, and lifelong faithfulness!",
            speakerNoteEs = "Jesús y María: ¡Que su alianza irradie misericordia, alegría y fidelidad toda la vida!"
        )
    )
}
