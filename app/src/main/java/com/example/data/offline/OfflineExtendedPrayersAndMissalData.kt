package com.example.data.offline

import com.example.data.model.MassMissalPart
import com.example.data.model.PrayerCategory
import com.example.data.model.SacredPrayer
import java.util.Calendar

data class MissalWebLink(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val urlEn: String,
    val urlEs: String
)

object OfflineExtendedPrayersAndMissalData {

    val extendedPrayers: List<SacredPrayer> = listOf(
        SacredPrayer(
            id = "pr_salve_regina",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Hail, Holy Queen (Salve Regina)",
            titleEs = "La Salve (Salve Regina)",
            originEn = "11th-Century Marian Hymn • Closing of the Rosary",
            originEs = "Himno Mariano del Siglo XI • Cierre del Santo Rosario",
            bodyEn = "Hail, Holy Queen, Mother of Mercy, our life, our sweetness, and our hope. To you we lift our hearts in joy and sorrow, trusting in your maternal advocacy. Turn your gentle, merciful eyes upon our families, and after our earthly journey lead us into the loving embrace of your Son Jesus. O clement, O loving, O sweet Virgin Mary. Amen.",
            bodyEs = "Dios te salve, Reina y Madre de misericordia, vida, dulzura y esperanza nuestra. A ti acudimos con confianza filial en nuestras alegrías y pruebas. Vuelve a nosotros esos tus ojos misericordiosos, y acompáñanos siempre hasta encontrarnos con el fruto bendito de tu vientre, Jesús. Oh clemente, oh piadosa, oh dulce Virgen María. Amén."
        ),
        SacredPrayer(
            id = "pr_memorare",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "The Memorare",
            titleEs = "Acordaos (Memorare)",
            originEn = "Marian Prayer of Trust • Popularized by St. Bernard",
            originEs = "Oración Mariana de Confianza • Tradición de San Bernardo",
            bodyEn = "Remember, most gracious Virgin Mary, that never was it known that anyone who sought your shelter, asked your help, or requested your intercession was left unaided. Inspired by this trust, I come to you, Mother of mercy; listen lovingly to my prayer and carry it to your Son Jesus. Amen.",
            bodyEs = "Acordaos, oh piadosísima Virgen María, que jamás se ha oído decir que ninguno de los que han acudido a tu protección e implorado tu auxilio haya sido desamparado. Animado por esta confianza acudo a ti, Madre de bondad; escucha con ternura mi súplica y preséntala a tu Hijo Jesús. Amén."
        ),
        SacredPrayer(
            id = "pr_angelus",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "The Angelus (Morning, Noon & Evening)",
            titleEs = "El Ángelus (Mañana, Mediodía y Tarde)",
            originEn = "Traditional Daily Incarnation Devotion",
            originEs = "Devoción Diaria Tradicional de la Encarnación",
            bodyEn = "The angel of the Lord brought glad tidings to Mary, and she conceived through the grace of the Holy Spirit. 'Behold the handmaid of the Lord; may it be done to me according to Your word.' And the Word became flesh and dwelt warmly among us. Pour Your grace into our hearts, Lord, that knowing the love of Christ, we may walk in the joy of His resurrection. Amen.",
            bodyEs = "El ángel del Señor anunció a María, y concibió por obra del Espíritu Santo. 'He aquí la esclava del Señor; hágase en mí según tu palabra.' Y el Verbo se hizo carne y habitó entre nosotros. Derrama, Señor, tu gracia en nuestros corazones para que caminemos siempre en la luz y alegría de Cristo resucitado. Amén."
        ),
        SacredPrayer(
            id = "pr_regina_caeli",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Regina Caeli (Easter Joy Prayer)",
            titleEs = "Reina del Cielo (Oración Pascual)",
            originEn = "Easter Season Marian Antiphon",
            originEs = "Antífona Mariana del Tiempo Pascual",
            bodyEn = "Queen of Heaven, rejoice, Alleluia! For the Son you were chosen to bear has risen in glory as He promised, Alleluia! Pray for us to God, that filled with Easter joy we may share His peace and living hope with the whole world. Amen.",
            bodyEs = "Reina del cielo, alégrate, ¡Aleluya! Porque el Señor a quien mereciste llevar ha resucitado según su palabra, ¡Aleluya! Ruega por nosotros a Dios, para que llenos de alegría pascual compartamos su paz con todo el mundo. Amén."
        ),
        SacredPrayer(
            id = "pr_magnificat",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "The Magnificat (Mary's Song of Praise)",
            titleEs = "El Magníficat (Cántico de María)",
            originEn = "Luke 1:46–55 • Evening Vespers Classic",
            originEs = "Lucas 1:46–55 • Cántico Clásico de Vísperas",
            bodyEn = "My soul proclaims the greatness of the Lord, and my spirit rejoices in God my Savior. He looks with tenderness upon the humble, fills the hungry with good things, and remembers His mercy from generation to generation. Praise be to God forever! Amen.",
            bodyEs = "Proclama mi alma la grandeza del Señor y se alegra mi espíritu en Dios mi Salvador. Él mira con ternura a los humildes, colma de bienes a los hambrientos y recuerda su misericordia de generación en generación. ¡Alabado sea Dios por siempre! Amén."
        ),
        SacredPrayer(
            id = "pr_apostles_creed",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "The Apostles' Creed",
            titleEs = "Credo de los Apóstoles",
            originEn = "Early Christian Baptismal Profession of Faith",
            originEs = "Antigua Profesión de Fe Cristiana",
            bodyEn = "I believe in God, the Almighty Father, Creator of heaven and earth, and in Jesus Christ, His only Son our Lord, born of the Virgin Mary, who suffered, died, rose on the third day, and reigns in glory. I believe in the Holy Spirit, the communion of saints, the forgiveness of sins, the resurrection of the body, and life everlasting. Amen.",
            bodyEs = "Creo en Dios, Padre todopoderoso, Creador del cielo y de la tierra. Creo en Jesucristo, su único Hijo, nuestro Señor, nacido de Santa María Virgen, que padeció, murió, resucitó al tercer día y vive glorioso. Creo en el Espíritu Santo, la comunión de los santos, el perdón de los pecados, la resurrección y la vida eterna. Amén."
        ),
        SacredPrayer(
            id = "pr_act_contrition",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Act of Contrition & Renewal",
            titleEs = "Acto de Contrición y Renovación",
            originEn = "Prayer of Humble Repentance & Mercy",
            originEs = "Oración de Humilde Arrepentimiento y Misericordia",
            bodyEn = "My God, I am sincerely sorry for all the times I failed to love You or my neighbor as I should. Because You are all-good and deserving of all my love, I choose with Your grace to make amends, forgive freely, and walk freshly in kindness and truth. Amen.",
            bodyEs = "Dios mío, me pesa de todo corazón haber faltado al amor hacia Ti y hacia mi prójimo. Porque eres infinitamente bueno y digno de todo amor, propongo con tu gracia enmendar mis pasos, perdonar con generosidad y caminar en verdad y paz. Amén."
        ),
        SacredPrayer(
            id = "pr_come_holy_spirit",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Come, Holy Spirit (Veni Sancte Spiritus)",
            titleEs = "Ven, Espíritu Santo",
            originEn = "Pentecost Invocation Across Christian Churches",
            originEs = "Invocación de Pentecostés en Todo el Cristianismo",
            bodyEn = "Come, Holy Spirit, fill the hearts of all who seek goodness and kindle in us the warm fire of Your love. Send forth Your breath of wisdom, counsel, peace, and renewal, and renew the face of our beloved Earth. Amen.",
            bodyEs = "Ven, Espíritu Santo, llena los corazones de quienes buscan el bien y enciende en nosotros el fuego cálido de tu amor. Envía tu aliento de sabiduría, consuelo y paz, y renueva la faz de nuestra amada Tierra. Amén."
        ),
        SacredPrayer(
            id = "pr_anima_christi",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Anima Christi (Soul of Christ)",
            titleEs = "Alma de Cristo (Anima Christi)",
            originEn = "14th-Century Eucharistic Prayer • Beloved by St. Ignatius",
            originEs = "Oración Eucarística del Siglo XIV • Amada por San Ignacio",
            bodyEn = "Soul of Christ, sanctify me. Body of Christ, strengthen and save me. Loving heart of Christ, fill me with mercy and wash away every fear. Keep me always close beside You, O good Jesus, that with all the angels and saints I may praise You forever. Amen.",
            bodyEs = "Alma de Cristo, santifícame. Cuerpo de Cristo, sálvame y fortaléceme. Corazón amoroso de Cristo, lléname de misericordia y aparta de mí todo temor. Guárdame siempre junto a Ti, buen Jesús, para alabarte con todos los ángeles y santos. Amén."
        ),
        SacredPrayer(
            id = "pr_divine_mercy_guide",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Divine Mercy Prayer of Trust",
            titleEs = "Oración a la Divina Misericordia",
            originEn = "Inspired by St. Faustina Kowalska",
            originEs = "Inspirada en Santa Faustina Kowalska",
            bodyEn = "Eternal Father, we lift up our world and every weary heart into the ocean of Your Divine Mercy. Have mercy on us and on the whole world. Holy God, Holy Mighty One, Holy Immortal One, pour healing, compassion, and peace over every nation. Jesus, I trust in You! Amen.",
            bodyEs = "Padre Eterno, confiamos nuestro mundo y cada corazón cansado al océano de tu Divina Misericordia. Ten misericordia de nosotros y del mundo entero. Santo Dios, Santo Fuerte, Santo Inmortal, derrama consuelo y paz sobre cada pueblo. ¡Jesús, en Ti confío! Amén."
        ),
        SacredPrayer(
            id = "pr_st_teresa_nothing",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Let Nothing Disturb You (St. Teresa of Ávila)",
            titleEs = "Nada Te Turbe (Santa Teresa de Ávila)",
            originEn = "Carmelite Contemplative Classic",
            originEs = "Clásico Contemplativo Carmelita",
            bodyEn = "Let nothing disturb you, let nothing frighten you. All passing worries fade away, while God remains steadfast and faithful. Patience obtains every blessing; whoever walks with God lacks nothing, for God's love is enough. Amen.",
            bodyEs = "Nada te turbe, nada te espante; todo pasa, mientras Dios permanece fiel y cercano. La paciencia todo lo alcanza; quien camina con Dios nada le falta, porque solo Dios basta. Amén."
        ),
        SacredPrayer(
            id = "pr_st_patrick_shield",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Christ Be With Me (St. Patrick's Breastplate)",
            titleEs = "Cristo Conmigo (Coraza de San Patricio)",
            originEn = "Irish Christian Heritage",
            originEs = "Herencia Cristiana de Irlanda",
            bodyEn = "Christ be with me, Christ before me, Christ behind me, Christ within my heart. Christ beneath me, Christ above me, Christ in every friend who greets me, and in every neighbor I serve today. Amen.",
            bodyEs = "Cristo conmigo, Cristo delante de mí, Cristo detrás de mí, Cristo en mi corazón. Cristo debajo de mí, Cristo sobre mí, Cristo en cada amigo que me saluda y en cada prójimo a quien sirvo hoy. Amén."
        ),
        SacredPrayer(
            id = "pr_st_joseph_family",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer to Saint Joseph for Families & Work",
            titleEs = "Oración a San José por las Familias y el Trabajo",
            originEn = "Patron of the Universal Church & Workers",
            originEs = "Patrono de la Iglesia Universal y los Trabajadores",
            bodyEn = "Good Saint Joseph, faithful guardian of Jesus and Mary, watch lovingly over our home and our daily labor. Teach us quiet integrity, patience, and generous care for those who depend on us, and bless every worker with dignity and peace. Amen.",
            bodyEs = "Buen San José, guardián fiel de Jesús y María, cuida con ternura nuestro hogar y nuestro trabajo diario. Enséñanos honestidad serena, paciencia y entrega generosa hacia quienes nos rodean. Amén."
        ),
        SacredPrayer(
            id = "pr_st_anthony_guidance",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer to Saint Anthony for Lost Things & Clarity",
            titleEs = "Oración a San Antonio por Claridad y Ayuda",
            originEn = "Franciscan Tradition",
            originEs = "Tradición Franciscana",
            bodyEn = "Gentle Saint Anthony, friend of the poor and guide to what is lost, help us recover not only misplaced items, but also lost peace, lost hope, and forgotten kindness, keeping our eyes centered on Christ. Amen.",
            bodyEs = "Bondadoso San Antonio, amigo de los humildes y guía de lo perdido, ayúdanos a encontrar no solo las cosas extraviadas, sino también la paz, la esperanza y la ternura en Cristo. Amén."
        ),
        SacredPrayer(
            id = "pr_st_jude_hope",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer to Saint Jude in Difficult Hours",
            titleEs = "Oración a San Judas Tadeo en Horas Difíciles",
            originEn = "Apostle of Steadfast Hope",
            originEs = "Apóstol de la Esperanza Firme",
            bodyEn = "Faithful Apostle Saint Jude, intercede for us when roads seem steep or uncertain. Bring light into worry, comfort into grief, and quiet courage to trust God's unfailing providence today. Amen.",
            bodyEs = "Fiel apóstol San Judas Tadeo, intercede por nosotros cuando el camino parece difícil. Trae luz a la preocupación, consuelo a la tristeza y valor sereno para confiar en la providencia de Dios. Amén."
        ),
        SacredPrayer(
            id = "pr_st_thomas_study",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer Before Study (St. Thomas Aquinas)",
            titleEs = "Oración Antes del Estudio (Santo Tomás de Aquino)",
            originEn = "Patron of Students & Seekers of Truth",
            originEs = "Patrono de Estudiantes y Buscadores de la Verdad",
            bodyEn = "Creator of all light and wisdom, brighten my mind as I learn today. Grant me clarity to understand, humility to listen, memory to retain what is good, and love to use all knowledge in service of others. Amen.",
            bodyEs = "Creador de toda luz y sabiduría, ilumina mi mente al estudiar hoy. Concédeme claridad para comprender, humildad para escuchar, buena memoria y amor para poner todo saber al servicio de los demás. Amén."
        ),
        SacredPrayer(
            id = "pr_morning_offering",
            category = PrayerCategory.FAMILY_MEALS,
            titleEn = "Daily Morning Offering",
            titleEs = "Ofrecimiento de la Mañana",
            originEn = "Daily Consecration of Work, Joy & Rest",
            originEs = "Consagración Diaria del Trabajo y la Alegría",
            bodyEn = "Loving God, I offer You this new morning—my prayers, my work, my laughter, my challenges, and every person I will meet. Guide my steps in gentleness and let my life reflect Your warmth today. Amen.",
            bodyEs = "Dios amoroso, te ofrezco esta nueva mañana: mis oraciones, mi trabajo, mis alegrías, mis retos y cada persona que encontraré hoy. Guía mis pasos con ternura para reflejar tu luz. Amén."
        ),
        SacredPrayer(
            id = "pr_night_compline",
            category = PrayerCategory.FAMILY_MEALS,
            titleEn = "Night Prayer for Peaceful Rest (Compline)",
            titleEs = "Oración de la Noche por el Descanso",
            originEn = "Liturgy of the Hours • Evening Peace",
            originEs = "Liturgia de las Horas • Paz Nocturna",
            bodyEn = "Into Your loving hands, Lord, I place this completed day. Thank You for every quiet mercy, forgive any hurried word, watch over our sleeping household and all who work through the night, and grant us peaceful rest. Amen.",
            bodyEs = "En tus manos amorosas, Señor, deposito este día que termina. Gracias por cada bendición, perdona cualquier falta, vela por nuestro hogar y por quienes trabajan esta noche, y concédenos un descanso en paz. Amén."
        ),
        SacredPrayer(
            id = "pr_psalm_23_prayer",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Good Shepherd Prayer (Psalm 23)",
            titleEs = "Oración del Buen Pastor (Salmo 23)",
            originEn = "Beloved Scripture Prayer Across All Faiths",
            originEs = "Salmo Amado en Todas las Tradiciones",
            bodyEn = "Lord, You are my faithful Shepherd; beside You I lack nothing. Lead me by still waters when life feels rushed, restore my weary soul, walk with me through every shadowed valley, and fill my days with goodness and mercy. Amen.",
            bodyEs = "Señor, Tú eres mi Buen Pastor y contigo nada me falta. Condúceme hacia aguas tranquilas cuando la vida corre deprisa, renueva mi alma cansada, camina conmigo en los valles oscuros y colma mis días de bondad. Amén."
        ),
        SacredPrayer(
            id = "pr_beatitudes_living",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Prayer of the Beatitudes",
            titleEs = "Oración de las Bienaventuranzas",
            originEn = "Matthew 5:3–10 • Sermon on the Mount",
            originEs = "Mateo 5:3–10 • Sermón de la Montaña",
            bodyEn = "Jesus, Teacher of the Mount, form in us humble hearts, gentle strength, hunger for justice, pure intentions, and tireless peacemaking, so that our lives bring Your blessing to everyone we meet. Amen.",
            bodyEs = "Jesús, Maestro de la Montaña, forma en nosotros corazones humildes, fuerza mansa, sed de justicia, mirada limpia y vocación de constructores de paz para bendecir a quienes nos rodean. Amén."
        ),
        SacredPrayer(
            id = "pr_for_the_sick",
            category = PrayerCategory.PEACE_ALL_FAITHS,
            titleEn = "Prayer for Healing & the Sick",
            titleEs = "Oración por los Enfermos y la Sanación",
            originEn = "Compassionate Care & Hope",
            originEs = "Compasión, Consuelo y Esperanza",
            bodyEn = "Merciful Healer, wrap Your comforting presence around everyone facing illness, pain, or recovery today. Strengthen doctors, nurses, and family caregivers with wisdom and tenderness, and renew body, mind, and spirit. Amen.",
            bodyEs = "Médico misericordioso, rodea con tu presencia consoladora a quienes atraviesan enfermedad o dolor hoy. Fortalece a médicos, enfermeras y cuidadores con sabiduría y ternura, y renueva cuerpo y espíritu. Amén."
        ),
        SacredPrayer(
            id = "pr_grace_after_meals",
            category = PrayerCategory.FAMILY_MEALS,
            titleEn = "Thanksgiving Prayer After Meals",
            titleEs = "Acción de Gracias Después de Comer",
            originEn = "Family Table Gratitude",
            originEs = "Gratitud en la Mesa Familiar",
            bodyEn = "We give You heartfelt thanks, gracious God, for this meal, for the fellowship at our table, and for all the hands across the world that helped bring nourishment to us. Move our hearts to share generously with others. Amen.",
            bodyEs = "Te damos gracias de corazón, Dios bondadoso, por estos alimentos, por la compañía en nuestra mesa y por todas las manos que hicieron posible este pan. Muévenos a compartir siempre con generosidad. Amén."
        ),
        SacredPrayer(
            id = "pr_st_juan_diego_humility",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer of Saint Juan Diego & Our Lady of Guadalupe",
            titleEs = "Oración de San Juan Diego y la Virgen de Guadalupe",
            originEn = "Tepeyac Heritage of Dignity & Unity",
            originEs = "Herencia del Tepeyac de Dignidad y Unidad",
            bodyEn = "Loving God, You chose humble Saint Juan Diego to carry roses of hope and Mary's maternal love to all peoples. Teach us to treat every culture, child, and elder with deep reverence and joyful hospitality. Amen.",
            bodyEs = "Dios amoroso, elegiste al humilde San Juan Diego para llevar rosas de esperanza y el abrazo maternal de María a todos los pueblos. Enséñanos a tratar a cada cultura, niño y anciano con respeto y alegría. Amén."
        ),
        SacredPrayer(
            id = "pr_world_peace_unity",
            category = PrayerCategory.PEACE_ALL_FAITHS,
            titleEn = "Prayer for World Peace & Interfaith Respect",
            titleEs = "Oración por la Paz Mundial y el Respeto Entre Credos",
            originEn = "Universal Prayer of Love for All Life",
            originEs = "Oración Universal de Amor por Toda Vida",
            bodyEn = "God of peace and Father of the entire human family, silence hatred and heal ancient wounds among nations and neighbors. Help people of every faith and background recognize one another as beloved brothers and sisters sharing one precious Earth. Amen.",
            bodyEs = "Dios de paz y Padre de toda la familia humana, apaga el rencor y sana las heridas entre pueblos y vecinos. Ayuda a personas de toda creencia y origen a reconocerse como hermanos que comparten una misma Tierra. Amén."
        ),
        SacredPrayer(
            id = "pr_holy_family_home",
            category = PrayerCategory.FAMILY_MEALS,
            titleEn = "Blessing of the Home (Holy Family of Nazareth)",
            titleEs = "Bendición del Hogar (Sagrada Familia de Nazaret)",
            originEn = "Domestic Church Prayer",
            originEs = "Oración de la Iglesia Doméstica",
            bodyEn = "Jesus, Mary, and Joseph, bless every room of our home with patience, truthful conversation, quick forgiveness, and warm welcome for every guest. Make our family a shelter of kindness in our neighborhood. Amen.",
            bodyEs = "Jesús, María y José, bendigan cada rincón de nuestro hogar con paciencia, diálogo sincero, perdón pronto y hospitalidad alegre. Hagan de nuestra familia un refugio de bondad en nuestra comunidad. Amén."
        )
    )

    val orderOfTheMass: List<MassMissalPart> = listOf(
        MassMissalPart(
            id = "mass_01_entrance",
            orderNumber = 1,
            titleEn = "Introductory Rites & Sign of the Cross",
            titleEs = "Ritos Iniciales y Señal de la Cruz",
            subtitleEn = "Gathering in unity before God",
            subtitleEs = "Reunidos en unidad ante Dios",
            priestOrReadingEn = "Priest: In the name of the Father, and of the Son, and of the Holy Spirit. The grace of our Lord Jesus Christ, the love of God, and the communion of the Holy Spirit be with you all.",
            priestOrReadingEs = "Sacerdote: En el nombre del Padre, y del Hijo, y del Espíritu Santo. La gracia de nuestro Señor Jesucristo, el amor del Padre y la comunión del Espíritu Santo estén con todos ustedes.",
            peopleResponseEn = "People: Amen. And with your spirit.",
            peopleResponseEs = "Asamblea: Amén. Y con tu espíritu.",
            reflectionEn = "Mass opens by gathering neighbors, strangers, families, and elders as one community welcomed by God's mercy.",
            reflectionEs = "La Misa inicia reuniendo a familias, vecinos y visitantes como una sola comunidad acogida por la misericordia de Dios."
        ),
        MassMissalPart(
            id = "mass_02_penitential",
            orderNumber = 2,
            titleEn = "Penitential Act & Kyrie",
            titleEs = "Acto Penitencial y Señor, Ten Piedad",
            subtitleEn = "Opening our hearts honestly to mercy",
            subtitleEs = "Abriendo el corazón con sinceridad a la misericordia",
            priestOrReadingEn = "Together we acknowledge our human weakness, ask forgiveness for unkindness or neglect, and call upon God's compassion: Lord, have mercy. Christ, have mercy. Lord, have mercy.",
            priestOrReadingEs = "Juntos reconocemos nuestra fragilidad, pedimos perdón por nuestras faltas de amor y clamamos con confianza: Señor, ten piedad. Cristo, ten piedad. Señor, ten piedad.",
            peopleResponseEn = "People: Lord, have mercy. Christ, have mercy. Lord, have mercy.",
            peopleResponseEs = "Asamblea: Señor, ten piedad. Cristo, ten piedad. Señor, ten piedad.",
            reflectionEn = "Before listening to Scripture, we lay down pride and receive fresh grace to love anew.",
            reflectionEs = "Antes de escuchar la Palabra, soltamos el orgullo y recibimos gracia nueva para amar mejor."
        ),
        MassMissalPart(
            id = "mass_03_gloria",
            orderNumber = 3,
            titleEn = "Gloria & Opening Collect Prayer",
            titleEs = "Gloria y Oración Colecta",
            subtitleEn = "Angels' song of peace on earth",
            subtitleEs = "Canto de los ángeles de paz en la tierra",
            priestOrReadingEn = "Glory to God in the highest, and on earth peace to people of goodwill. We praise You, we bless You, we adore You, we give You thanks for Your great glory. Then the priest offers the daily Collect gathering every silent intention.",
            priestOrReadingEs = "Gloria a Dios en el cielo, y en la tierra paz a los hombres que ama el Señor. Te alabamos, te bendecimos, te adoramos y te damos gracias por tu inmensa gloria. Luego el sacerdote eleva la Oración Colecta del día.",
            peopleResponseEn = "People: Amen.",
            peopleResponseEs = "Asamblea: Amén.",
            reflectionEn = "In silence before the Collect, place the names of loved ones and people in need gently before God.",
            reflectionEs = "En el silencio antes de la Colecta, presenta ante Dios los nombres de tus seres queridos y de quienes necesitan paz."
        ),
        MassMissalPart(
            id = "mass_04_word",
            orderNumber = 4,
            titleEn = "Liturgy of the Word (Readings & Psalm)",
            titleEs = "Liturgia de la Palabra (Lecturas y Salmo)",
            subtitleEn = "First Reading, Responsorial Psalm & Second Reading",
            subtitleEs = "Primera Lectura, Salmo Responsorial y Segunda Lectura",
            priestOrReadingEn = "The First Reading draws from the Old Testament or Acts; the Responsorial Psalm lets the congregation sing back to God in poetry; on Sundays and Solemnities a Second Reading from the New Testament letters follows.",
            priestOrReadingEs = "La Primera Lectura proviene del Antiguo Testamento o Hechos; el Salmo Responsorial responde con poesía cantada; los domingos y solemnidades sigue una Segunda Lectura de las cartas apostólicas.",
            peopleResponseEn = "Reader: The Word of the Lord. — People: Thanks be to God.",
            peopleResponseEs = "Lector: Palabra de Dios. — Asamblea: Te alabamos, Señor.",
            reflectionEn = "Listen for one single phrase or verse that speaks directly to your life today and carry it with you.",
            reflectionEs = "Escucha una sola frase o versículo que hable hoy a tu corazón y llévalo contigo durante el día."
        ),
        MassMissalPart(
            id = "mass_05_gospel",
            orderNumber = 5,
            titleEn = "Gospel Acclamation, Gospel & Homily",
            titleEs = "Aclamación, Santo Evangelio y Homilía",
            subtitleEn = "Standing in joy to hear Jesus speak",
            subtitleEs = "De pie con alegría para escuchar a Jesús",
            priestOrReadingEn = "Everyone rises singing Alleluia! Priest or Deacon: The Lord be with you. A reading from the Holy Gospel. We trace small crosses on forehead, lips, and heart so Christ's message fills mind, words, and love.",
            priestOrReadingEs = "Todos nos ponemos de pie cantando ¡Aleluya! Sacerdote o Diácono: El Señor esté con ustedes. Lectura del santo Evangelio. Nos signamos frente, labios y pecho para guardar la Palabra en mente, voz y corazón.",
            peopleResponseEn = "People: Glory to You, O Lord. ... Praise to You, Lord Jesus Christ.",
            peopleResponseEs = "Asamblea: Gloria a Ti, Señor. ... Gloria a Ti, Señor Jesús.",
            reflectionEn = "The Homily connects timeless Gospel mercy to real family life, justice, and daily hope.",
            reflectionEs = "La Homilía une la misericordia eterna del Evangelio con la vida familiar, la justicia y la esperanza cotidiana."
        ),
        MassMissalPart(
            id = "mass_06_creed_prayers",
            orderNumber = 6,
            titleEn = "Profession of Faith & Prayer of the Faithful",
            titleEs = "Credo y Oración Universal de los Fieles",
            subtitleEn = "Praying for the Church, the world & those in need",
            subtitleEs = "Orando por la Iglesia, el mundo y los necesitados",
            priestOrReadingEn = "On Sundays and solemnities we profess the Nicene or Apostles' Creed, then lift prayers for world leaders, the sick, the poor, Earth's care, and departed loved ones.",
            priestOrReadingEs = "Los domingos y solemnidades proclamamos el Credo, y luego elevamos peticiones por la paz del mundo, los enfermos, los pobres, el cuidado de la creación y los difuntos.",
            peopleResponseEn = "People: Lord, hear our prayer.",
            peopleResponseEs = "Asamblea: Te rogamos, óyenos.",
            reflectionEn = "The Prayer of the Faithful reminds us our worship always reaches outward in love for the whole human family.",
            reflectionEs = "La Oración de los Fieles nos recuerda que nuestra fe siempre abraza en amor a toda la familia humana."
        ),
        MassMissalPart(
            id = "mass_07_offertory",
            orderNumber = 7,
            titleEn = "Preparation of the Gifts (Offertory)",
            titleEs = "Presentación de las Ofrendas (Ofertorio)",
            subtitleEn = "Bringing bread, wine, and our daily lives",
            subtitleEs = "Ofreciendo el pan, el vino y nuestra vida diaria",
            priestOrReadingEn = "Bread and wine—fruit of the earth and work of human hands—are placed upon the altar. Blessed are You, Lord God of all creation, for through Your goodness we have received the bread and wine we offer.",
            priestOrReadingEs = "El pan y el vino—fruto de la tierra y del trabajo humano—se presentan en el altar. Bendito seas, Señor, Dios del universo, por este pan y este vino que recibimos de tu generosidad.",
            peopleResponseEn = "People: Blessed be God forever.",
            peopleResponseEs = "Asamblea: Bendito seas por siempre, Señor.",
            reflectionEn = "Quietly place your joys, worries, and gratitude onto the altar alongside the bread and wine.",
            reflectionEs = "Coloca en silencio tus alegrías, preocupaciones y gratitud sobre el altar junto al pan y al vino."
        ),
        MassMissalPart(
            id = "mass_08_eucharistic",
            orderNumber = 8,
            titleEn = "Preface, Sanctus & Eucharistic Prayer",
            titleEs = "Prefacio, Santo y Plegaria Eucarística",
            subtitleEn = "Giving thanks with all angels and saints",
            subtitleEs = "Dando gracias con todos los ángeles y santos",
            priestOrReadingEn = "Priest: Lift up your hearts. Let us give thanks to the Lord our God. Together we sing: Holy, Holy, Holy Lord God of hosts! Heaven and earth are full of Your glory. Hosanna in the highest! Then the words of the Last Supper are proclaimed in reverence.",
            priestOrReadingEs = "Sacerdote: Levantemos el corazón. Demos gracias al Señor nuestro Dios. Cantamos juntos: ¡Santo, Santo, Santo es el Señor, Dios del universo! Llenos están el cielo y la tierra de tu gloria. ¡Hosanna en el cielo! Luego se proclaman con reverencia las palabras de la Última Cena.",
            peopleResponseEn = "People: We lift them up to the Lord. It is right and just. ... Amen!",
            peopleResponseEs = "Asamblea: Lo tenemos levantado hacia el Señor. Es justo y necesario. ... ¡Amén!",
            reflectionEn = "Eucharist literally means 'Thanksgiving'—heaven and earth join together in gratitude for Christ's self-giving love.",
            reflectionEs = "Eucaristía significa 'Acción de Gracias': el cielo y la tierra se unen en gratitud por el amor entregado de Cristo."
        ),
        MassMissalPart(
            id = "mass_09_communion",
            orderNumber = 9,
            titleEn = "Our Father, Sign of Peace & Holy Communion",
            titleEs = "Padre Nuestro, Saludo de Paz y Sagrada Comunión",
            subtitleEn = "Sharing peace and unity at Christ's table",
            subtitleEs = "Compartiendo la paz y la unidad en la mesa de Cristo",
            priestOrReadingEn = "We pray the Our Father together, share a warm Sign of Peace with neighbors around us, pray 'Lamb of God, grant us peace,' and unite in Holy Communion or a heartfelt Spiritual Communion.",
            priestOrReadingEs = "Rezamos juntos el Padre Nuestro, intercambiamos un saludo fraterno de paz con quienes nos rodean, oramos 'Cordero de Dios, danos la paz' y nos unimos en la Comunión o en una Comunión Espiritual.",
            peopleResponseEn = "People: Peace be with you. — Lord, I am not worthy that You should enter under my roof, but only say the word and my soul shall be healed.",
            peopleResponseEs = "Asamblea: La paz esté contigo. — Señor, no soy digno de que entres en mi casa, pero una palabra tuya bastará para sanarme.",
            reflectionEn = "If praying from home, offer a Spiritual Communion: 'Jesus, come warmly into my heart and keep me united in love with You and my neighbors.'",
            reflectionEs = "Si oras desde casa, haz una Comunión Espiritual: 'Jesús, ven con ternura a mi corazón y mantenme unido en amor a Ti y a mi prójimo.'"
        ),
        MassMissalPart(
            id = "mass_10_dismissal",
            orderNumber = 10,
            titleEn = "Final Blessing & Sending Forth in Love",
            titleEs = "Bendición Final y Envío en Amor",
            subtitleEn = "Living the Mass in everyday kindness",
            subtitleEs = "Viviendo la Misa en la bondad de cada día",
            priestOrReadingEn = "Priest: May Almighty God bless you—the Father, and the Son, and the Holy Spirit. Go in peace, glorifying the Lord by your life!",
            priestOrReadingEs = "Sacerdote: La bendición de Dios todopoderoso, Padre, Hijo y Espíritu Santo, descienda sobre ustedes. Pueden ir en paz a anunciar con su vida el amor del Señor.",
            peopleResponseEn = "People: Amen. Thanks be to God!",
            peopleResponseEs = "Asamblea: Amén. Demos gracias a Dios.",
            reflectionEn = "The word 'Mass' comes from 'Missa' (sent forth): we leave strengthened to bring compassion, forgiveness, and joy into the world.",
            reflectionEs = "La palabra 'Misa' significa envío: salimos fortalecidos para llevar compasión, perdón y alegría a cada lugar."
        )
    )

    val officialMissalAndCatechismLinks: List<MissalWebLink> = listOf(
        MissalWebLink(
            id = "link_usccb_daily",
            titleEn = "USCCB Daily Mass Readings",
            titleEs = "Lecturas Diarias de la Misa (USCCB)",
            subtitleEn = "Official daily Scripture readings, responsorial psalm & Gospel",
            subtitleEs = "Lecturas bíblicas oficiales del día, salmo y Evangelio en español",
            urlEn = "https://bible.usccb.org/daily-bible-reading",
            urlEs = "https://bible.usccb.org/es/lecturas-diarias"
        ),
        MissalWebLink(
            id = "link_vatican_ccc",
            titleEn = "Catechism of the Catholic Church (Vatican.va)",
            titleEs = "Catecismo de la Iglesia Católica (Vatican.va)",
            subtitleEn = "Full official online Catechism text searchable by paragraph",
            subtitleEs = "Texto oficial completo del Catecismo en línea por numeral",
            urlEn = "https://www.vatican.va/archive/ENG0015/_INDEX.HTM",
            urlEs = "https://www.vatican.va/archive/catechism_sp/index_sp.html"
        ),
        MissalWebLink(
            id = "link_vatican_news_gospel",
            titleEn = "Vatican News — Daily Word & Liturgical Calendar",
            titleEs = "Vatican News — Evangelio del Día y Santoral",
            subtitleEn = "Daily Gospel commentary, saint of the day & global Church news",
            subtitleEs = "Comentario diario del Evangelio, santo del día y liturgia",
            urlEn = "https://www.vaticannews.va/en/word-of-the-day.html",
            urlEs = "https://www.vaticannews.va/es/evangelio-de-hoy.html"
        ),
        MissalWebLink(
            id = "link_evangelizo",
            titleEn = "Daily Gospel & Missal (Evangelizo)",
            titleEs = "Evangelio del Día y Misal (Evangelizo)",
            subtitleEn = "Daily Mass readings, saints & liturgical prayers in many languages",
            subtitleEs = "Lecturas de la Misa diaria, santos y oraciones litúrgicas",
            urlEn = "https://dailygospel.org/EN/gospel",
            urlEs = "https://evangeliodeldia.org/"
        ),
        MissalWebLink(
            id = "link_new_advent_summa",
            titleEn = "Catholic Encyclopedia & Church Fathers (New Advent)",
            titleEs = "Enciclopedia Católica y Padres de la Iglesia",
            subtitleEn = "Public-domain reference on saints, councils, theology & history",
            subtitleEs = "Referencia histórica sobre santos, concilios, teología y liturgia",
            urlEn = "https://www.newadvent.org/",
            urlEs = "https://ec.aciprensa.com/"
        )
    )

    fun currentLiturgicalSeasonBanner(isEs: Boolean): String {
        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)
        return when {
            (month == 12 && day >= 25) || (month == 1 && day <= 12) ->
                if (isEs) "Tiempo de Navidad • Luz y Paz en Belén" else "Christmas Season • Light & Peace in Bethlehem"
            month == 12 || (month == 11 && day >= 27) ->
                if (isEs) "Tiempo de Adviento • Preparación en Esperanza" else "Season of Advent • Watchful Hope & Joy"
            month == 3 || (month == 2 && day >= 18) ->
                if (isEs) "Tiempo de Cuaresma • Oración, Misericordia y Renovación" else "Season of Lent • Prayer, Mercy & Renewal"
            month == 4 || (month == 5 && day <= 20) ->
                if (isEs) "Tiempo Pascual • ¡Aleluya, Esperanza Viva!" else "Easter Season • Alleluia, Living Hope!"
            else ->
                if (isEs) "Tiempo Ordinario • Creciendo en Amor Diario" else "Ordinary Time • Growing in Daily Love"
        }
    }
}
