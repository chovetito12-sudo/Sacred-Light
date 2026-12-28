package com.example.data.offline

import com.example.R
import com.example.data.model.NovenaGuide
import com.example.data.model.PrayerCategory
import com.example.data.model.RosaryMystery
import com.example.data.model.RosaryMysterySet
import com.example.data.model.SacredPrayer

object OfflinePrayersAndRosaryData {

    private val corePrayers: List<SacredPrayer> = listOf(
        SacredPrayer(
            id = "pr_our_father",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "The Lord's Prayer (Our Father)",
            titleEs = "Padre Nuestro",
            originEn = "Matthew 6:9–13 • Shared Across All Christian Traditions",
            originEs = "Mateo 6:9–13 • Compartida en Todo el Cristianismo",
            bodyEn = "Our Father, who art in heaven, hallowed be Thy name. Thy kingdom come, Thy will be done on earth as it is in heaven. Give us this day our daily bread, and forgive us our trespasses as we forgive those who trespass against us; and lead us not into temptation, but deliver us from evil. Amen.",
            bodyEs = "Padre nuestro, que estás en el cielo, santificado sea tu Nombre; venga a nosotros tu reino; hágase tu voluntad en la tierra como en el cielo. Danos hoy nuestro pan de cada día; perdona nuestras ofensas, como también nosotros perdonamos a los que nos ofenden; no nos dejes caer en la tentación, y líbranos del mal. Amén."
        ),
        SacredPrayer(
            id = "pr_hail_mary",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Hail Mary (Ave Maria)",
            titleEs = "Ave María",
            originEn = "Luke 1:28, 42 • Catholic Marian Devotion",
            originEs = "Lucas 1:28, 42 • Devoción Mariana Católica",
            bodyEn = "Hail Mary, full of grace, the Lord is with thee. Blessed art thou among women, and blessed is the fruit of thy womb, Jesus. Holy Mary, Mother of God, pray for us sinners, now and at the hour of our death. Amen.",
            bodyEs = "Dios te salve, María, llena eres de gracia, el Señor es contigo. Bendita tú eres entre todas las mujeres, y bendito es el fruto de tu vientre, Jesús. Santa María, Madre de Dios, ruega por nosotros pecadores, ahora y en la hora de nuestra muerte. Amén."
        ),
        SacredPrayer(
            id = "pr_glory_be",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Glory Be (Doxology)",
            titleEs = "Gloria al Padre",
            originEn = "Ancient Christian Prayer of Praise",
            originEs = "Antigua Oración Cristiana de Alabanza",
            bodyEn = "Glory be to the Father, and to the Son, and to the Holy Spirit, as it was in the beginning, is now, and ever shall be, world without end. Amen.",
            bodyEs = "Gloria al Padre, y al Hijo, y al Espíritu Santo. Como era en el principio, ahora y siempre, por los siglos de los siglos. Amén."
        ),
        SacredPrayer(
            id = "pr_st_francis",
            category = PrayerCategory.PEACE_ALL_FAITHS,
            titleEn = "Peace Prayer of St. Francis",
            titleEs = "Oración de la Paz de San Francisco",
            originEn = "Franciscan Tradition • Beloved Across All Faiths",
            originEs = "Tradición Franciscana • Amada en Todas las Creencias",
            bodyEn = "Lord, make me an instrument of Your peace. Where there is hatred, let me sow love; where there is injury, pardon; where there is doubt, faith; where there is despair, hope; where there is darkness, light; where there is sadness, joy. Grant that I may not so much seek to be consoled as to console, to be understood as to understand, to be loved as to love. Amen.",
            bodyEs = "Señor, hazme un instrumento de tu paz. Donde haya odio, siembre yo amor; donde haya ofensa, perdón; donde haya duda, fe; donde haya tristeza, alegría. Concédeme no buscar tanto ser consolado como consolar, ser comprendido como comprender, ser amado como amar. Amén."
        ),
        SacredPrayer(
            id = "pr_guardian_angel",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer to Our Guardian Angel",
            titleEs = "Oración al Ángel de la Guarda",
            originEn = "Traditional Catholic Family Prayer",
            originEs = "Oración Tradicional Familiar Católica",
            bodyEn = "Angel of God, my guardian dear, to whom God's love commits me here, ever this day be at my side, to light and guard, to rule and guide. Amen.",
            bodyEs = "Ángel de mi guarda, dulce compañía, no me desampares ni de noche ni de día; acompáñame siempre en paz, bondad y alegría. Amén."
        ),
        SacredPrayer(
            id = "pr_st_michael",
            category = PrayerCategory.CATHOLIC_TRADITIONAL,
            titleEn = "Prayer for Courage & Protection (St. Michael)",
            titleEs = "Oración a San Miguel Arcángel",
            originEn = "Catholic Tradition • Protection & Goodness",
            originEs = "Tradición Católica • Protección y Bien",
            bodyEn = "Saint Michael the Archangel, defend us in moments of struggle and shadow. Stand beside our families with heavenly courage, strengthen us to choose honesty, mercy, and peace, and guard all vulnerable lives under God's loving light. Amen.",
            bodyEs = "San Miguel Arcángel, defiéndenos en los momentos difíciles y de sombra. Acompaña a nuestras familias con valentía celestial, fortalécenos para elegir siempre la verdad, la misericordia y la paz. Amén."
        ),
        SacredPrayer(
            id = "pr_serenity",
            category = PrayerCategory.CHRISTIAN_CLASSIC,
            titleEn = "Prayer of Serenity",
            titleEs = "Oración de la Serenidad",
            originEn = "Christian Contemplative Classic",
            originEs = "Clásico Contemplativo Cristiano",
            bodyEn = "God, grant me the serenity to accept the things I cannot change, the courage to change the things I can, and the wisdom to know the difference. Living one day at a time, trusting in Your gentle grace. Amen.",
            bodyEs = "Señor, concédeme serenidad para aceptar las cosas que no puedo cambiar, valor para cambiar las que sí puedo y sabiduría para reconocer la diferencia, viviendo cada día con confianza en tu gracia. Amén."
        ),
        SacredPrayer(
            id = "pr_family_meal",
            category = PrayerCategory.FAMILY_MEALS,
            titleEn = "Family Blessing Before Meals",
            titleEs = "Bendición Familiar de los Alimentos",
            originEn = "Home & Gratitude Tradition",
            originEs = "Tradición de Gratitud en el Hogar",
            bodyEn = "Bless us, O Lord, and these Thy gifts which we are about to receive from Thy bounty. Bless the hands that grew and prepared this food, care for those who are hungry today, and fill our table with love and laughter. Amen.",
            bodyEs = "Bendícenos, Señor, y bendice estos alimentos que vamos a recibir de tu generosidad. Bendice las manos que cultivaron y prepararon este pan, acompaña a quienes tienen hambre y llena nuestra mesa de amor. Amén."
        ),
        SacredPrayer(
            id = "pr_all_peoples_earth",
            category = PrayerCategory.PEACE_ALL_FAITHS,
            titleEn = "Prayer of Universal Love & Earth Care",
            titleEs = "Oración de Amor Universal y Cuidado de la Tierra",
            originEn = "Inspired by Jesus, Mary & St. Francis",
            originEs = "Inspirada en Jesús, María y San Francisco",
            bodyEn = "Loving Creator, You breathe life into every person of every nation, culture, and spiritual path, and into every forest, ocean, and bird of the sky. Teach us to listen with respect, heal division with kindness, protect our shared Earth, and above all live in radiant love for one another. Amen.",
            bodyEs = "Creador amoroso, Tú das vida a cada ser humano de toda nación, cultura y creencia, y a cada bosque, mar y ave del cielo. Enséñanos a escuchar con respeto, sanar divisiones con ternura, proteger nuestra Tierra común y sobre todo vivir en amor hacia los demás. Amén."
        )
    )

    val prayers: List<SacredPrayer> by lazy {
        (corePrayers +
            OfflineExtendedPrayersAndMissalData.extendedPrayers +
            OfflineMassivePrayersAndNovenasData.massiveExtraPrayers +
            WebAppCatalogSyncLoader.prayersDelta).distinctBy { it.id }
    }

    val rosaryMysteries: List<RosaryMystery> = listOf(
        // JOYFUL
        RosaryMystery(1, RosaryMysterySet.JOYFUL, "The Annunciation", "La Anunciación", "Luke 1:26–38", "Humility", "Humildad", "Archangel Gabriel greets Mary with peace, and her humble 'Yes' welcomes divine love into the world.", "El Arcángel Gabriel saluda a María con paz, y su humilde 'Sí' acoge el amor de Dios en el mundo."),
        RosaryMystery(2, RosaryMysterySet.JOYFUL, "The Visitation", "La Visitación", "Luke 1:39–56", "Love of Neighbor", "Amor al Prójimo", "Mary hurries across the hills to help her cousin Elizabeth, showing faith lived through joyful service.", "María camina presurosa por las colinas para ayudar a su prima Isabel, viviendo la fe con servicio alegre."),
        RosaryMystery(3, RosaryMysterySet.JOYFUL, "The Nativity of Jesus", "El Nacimiento de Jesús", "Luke 2:1–20", "Simplicity & Joy", "Sencillez y Alegría", "In a humble stable surrounded by shepherds and gentle animals, angels sing peace to all people on earth.", "En un pesebre humilde rodeado de pastores y animales, los ángeles cantan paz a toda la humanidad."),
        RosaryMystery(4, RosaryMysterySet.JOYFUL, "The Presentation in the Temple", "La Presentación en el Templo", "Luke 2:22–38", "Gratitude & Faithfulness", "Gratitud y Fidelidad", "Mary and Joseph bring infant Jesus to offer thanks, where elder Simeon calls Him a light for all nations.", "María y José presentan al niño Jesús dando gracias, y el anciano Simeón lo llama luz para todos los pueblos."),
        RosaryMystery(5, RosaryMysterySet.JOYFUL, "Finding Jesus in the Temple", "El Niño Jesús Hallado en el Templo", "Luke 2:41–52", "Seeking Wisdom", "Búsqueda de Sabiduría", "Young Jesus listens and asks thoughtful questions among teachers, then returns home to grow in grace with Mary and Joseph.", "El joven Jesús escucha y conversa con los maestros, y regresa a Nazaret creciendo en sabiduría y gracia."),

        // LUMINOUS
        RosaryMystery(1, RosaryMysterySet.LUMINOUS, "Baptism in the Jordan", "El Bautismo en el Jordán", "Matthew 3:13–17", "Openness to Grace", "Apertura a la Gracia", "In the waters of the Jordan, Jesus stands in solidarity with humanity as the dove of peace descends.", "En las aguas del Jordán, Jesús se une humildemente a la humanidad mientras desciende la paloma de paz."),
        RosaryMystery(2, RosaryMysterySet.LUMINOUS, "The Wedding at Cana", "Las Bodas de Caná", "John 2:1–11", "Trust & Attentiveness", "Confianza y Atención", "Mary gently notices the hosts' quiet need and trusts Jesus to turn scarcity into abundant family joy.", "María advierte con ternura la necesidad de los esposos y confía en Jesús para renovar la alegría familiar."),
        RosaryMystery(3, RosaryMysterySet.LUMINOUS, "Proclamation of the Kingdom", "El Anuncio del Reino", "Mark 1:14–15", "Mercy & Renewal", "Misericordia y Renovación", "Jesus walks village to village healing the sick, welcoming outsiders, and preaching forgiveness and peace.", "Jesús recorre aldeas sanando enfermos, acogiendo a todos y anunciando el perdón y la paz."),
        RosaryMystery(4, RosaryMysterySet.LUMINOUS, "The Transfiguration", "La Transfiguración", "Matthew 17:1–8", "Inner Light", "Luz Interior", "On the sunlit mountain, radiant light shines through Jesus, reminding us that divine goodness shines within all creation.", "En la montaña luminosa resplandece la luz en Jesús, recordándonos que la bondad divina ilumina toda la creación."),
        RosaryMystery(5, RosaryMysterySet.LUMINOUS, "The Shared Table of Love", "La Institución de la Eucaristía", "Luke 22:14–20", "Selfless Service", "Servicio Generoso", "At the Last Supper Jesus washes His friends' feet and shares bread, teaching that love means serving one another.", "En la Última Cena Jesús lava los pies de sus amigos y comparte el pan, enseñando que amar es servir."),

        // SORROWFUL
        RosaryMystery(1, RosaryMysterySet.SORROWFUL, "Prayer in Gethsemane", "La Oración en Getsemaní", "Matthew 26:36–46", "Honest Surrender", "Confianza en la Prueba", "Beneath the olive trees Jesus prays honestly in sorrow, showing that God meets us gently even in our deepest worry.", "Bajo los olivos Jesús ora con sinceridad en la tristeza, mostrando que Dios nos acompaña en toda angustia."),
        RosaryMystery(2, RosaryMysterySet.SORROWFUL, "Enduring with Compassion", "La Flagelación", "John 19:1", "Compassion for All Who Suffer", "Compasión por Quien Sufre", "We remember everyone in the world experiencing hardship or injustice, praying for healing and human dignity.", "Recordamos a todas las personas que sufren injusticia o dolor, orando por sanación y dignidad."),
        RosaryMystery(3, RosaryMysterySet.SORROWFUL, "Crowning with Humility", "La Coronación de Espinas", "Matthew 27:27–31", "Moral Courage", "Valentía Moral", "Jesus answers mockery not with revenge, but with serene dignity and gentle strength.", "Jesús responde a las burlas sin rencor, con serena dignidad y fortaleza humilde."),
        RosaryMystery(4, RosaryMysterySet.SORROWFUL, "Carrying the Cross", "Jesús Carga la Cruz", "Luke 23:26–32", "Helping One Another", "Ayudarnos Mutuamente", "Simon of Cyrene helps carry the heavy wood, reminding us to lighten our neighbors' burdens along life's road.", "Simón de Cirene ayuda a llevar el peso, recordándonos aliviar las cargas de nuestro prójimo en el camino."),
        RosaryMystery(5, RosaryMysterySet.SORROWFUL, "Forgiving Love on Calvary", "La Crucifixión y el Perdón", "Luke 23:33–46", "Unconditional Forgiveness", "Perdón Incondicional", "Even in suffering, Jesus prays forgiveness and entrusts His mother Mary to care tenderly for the whole human family.", "Aun en el dolor, Jesús ofrece perdón y confía a su Madre María el cuidado tierno de toda la familia humana."),

        // GLORIOUS
        RosaryMystery(1, RosaryMysterySet.GLORIOUS, "The Resurrection", "La Resurrección", "John 20:1–18", "Living Hope", "Esperanza Viva", "At sunrise in the garden, Jesus speaks Mary Magdalene's name in peace—proving love is stronger than darkness.", "Al alba en el jardín, Jesús llama por su nombre con paz, mostrando que el amor vence toda oscuridad."),
        RosaryMystery(2, RosaryMysterySet.GLORIOUS, "The Ascension", "La Ascensión", "Acts 1:6–11", "Peaceful Mission", "Misión de Paz", "Jesus blesses His friends to carry kindness, healing, and goodwill to every corner of the earth.", "Jesús bendice a sus amigos para llevar bondad, consuelo y paz a cada rincón de la tierra."),
        RosaryMystery(3, RosaryMysterySet.GLORIOUS, "Pentecost & Unity of Tongues", "Pentecostés", "Acts 2:1–12", "Unity in Diversity", "Unidad en la Diversidad", "The Holy Spirit unites people of every language and nation so each hears love spoken in their own tongue.", "El Espíritu Santo reúne a personas de toda lengua y cultura para que cada una escuche el amor en su propio idioma."),
        RosaryMystery(4, RosaryMysterySet.GLORIOUS, "The Assumption of Mary", "La Asunción de María", "Revelation 12:1", "Grace & Hope", "Gracia y Esperanza", "Mary's faithful life of humble love is honored in eternal peace, inspiring hope for every family.", "La vida humilde y fiel de María es coronada en paz eterna, inspirando esperanza a cada hogar."),
        RosaryMystery(5, RosaryMysterySet.GLORIOUS, "Mary, Queen of Peace", "Coronación de María, Reina de la Paz", "Luke 1:48–49", "Peacemaking", "Construir la Paz", "We ask Holy Mother Mary to intercede for harmony among all religions, nations, families, and living creatures.", "Pedimos a la Santísima Madre María que interceda por la armonía entre todas las familias, pueblos y criaturas.")
    )

    private val coreNovenas: List<NovenaGuide> = listOf(
        NovenaGuide(
            id = "nov_guadalupe",
            titleEn = "Novena to Our Lady of Guadalupe",
            titleEs = "Novena a Nuestra Señora de Guadalupe",
            patronEn = "Mother of All Peoples & Reconciliation",
            patronEs = "Madre de Todos los Pueblos y la Reconciliación",
            overviewEn = "Nine days of maternal comfort inspired by Mary's tender words to Saint Juan Diego on Tepeyac Hill: 'Am I not here, who am your Mother?'",
            overviewEs = "Nueve días de consuelo maternal inspirados en las palabras de María a San Juan Diego en el Tepeyac: '¿No estoy yo aquí, que soy tu Madre?'",
            dailyIntentionsEn = listOf(
                "Day 1: Trusting God when our hearts feel anxious or uncertain.",
                "Day 2: Respect and dignity for every culture, ethnicity, and language.",
                "Day 3: Healing for sick family members, just as Mary healed Juan Bernardino.",
                "Day 4: Humility and courage like Saint Juan Diego.",
                "Day 5: Peace and unity in our homes and neighborhoods.",
                "Day 6: Caring for the poor, migrants, and anyone feeling forgotten.",
                "Day 7: Joyful gratitude for flowers, birds, and the beauty of Earth.",
                "Day 8: Raising children with gentleness, honesty, and love.",
                "Day 9: Walking forward under Mary's mantle as builders of peace."
            ),
            dailyIntentionsEs = listOf(
                "Día 1: Confiar en Dios cuando el corazón siente preocupación.",
                "Día 2: Respeto y dignidad para toda cultura, origen e idioma.",
                "Día 3: Sanación para los familiares enfermos, como el tío Juan Bernardino.",
                "Día 4: Humildad y valentía como San Juan Diego.",
                "Día 5: Paz y armonía en nuestros hogares y comunidades.",
                "Día 6: Cuidar a los necesitados y a quienes se sienten solos.",
                "Día 7: Gratitud por las flores, las aves y la belleza de la Tierra.",
                "Día 8: Educar a los niños con ternura, verdad y alegría.",
                "Día 9: Caminar bajo el manto de María sembrando paz."
            ),
            closingPrayerEn = "Sweet Mother of Guadalupe, hold our families and every neighbor on earth in the crossing of your arms. Lead us gently to your Son Jesus in love and peace. Amen.",
            closingPrayerEs = "Dulce Madre de Guadalupe, guarda a nuestras familias y a cada hermano de la tierra en el cruce de tus brazos. Guíanos con ternura hacia tu Hijo Jesús. Amén.",
            feastDayEn = "December 12",
            feastDayEs = "12 de diciembre",
            artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        NovenaGuide(
            id = "nov_sacred_heart",
            titleEn = "Novena to the Sacred Heart of Jesus",
            titleEs = "Novena al Sagrado Corazón de Jesús",
            patronEn = "Meek & Humble Love",
            patronEs = "Amor Manso y Humilde",
            overviewEn = "Nine days resting in Jesus's promise: 'Come to me all who are weary, for I am gentle and humble in heart.'",
            overviewEs = "Nueve días descansando en la promesa de Jesús: 'Vengan a mí los cansados, que soy manso y humilde de corazón.'",
            dailyIntentionsEn = listOf(
                "Day 1: Rest for tired minds and heavy hearts.",
                "Day 2: Learning patience and gentle speech at home.",
                "Day 3: Forgiving someone who hurt us.",
                "Day 4: Compassion for strangers and neighbors in need.",
                "Day 5: Gratitude for daily blessings big and small.",
                "Day 6: Strength to stay honest and faithful in small things.",
                "Day 7: Peace between people of differing backgrounds.",
                "Day 8: Joy and wonder in children and elders alike.",
                "Day 9: Making our hearts a quiet home of unconditional love."
            ),
            dailyIntentionsEs = listOf(
                "Día 1: Descanso para las mentes cansadas y corazones cargados.",
                "Día 2: Aprender paciencia y palabras suaves en casa.",
                "Día 3: Perdonar de corazón a quien nos lastimó.",
                "Día 4: Compasión por desconocidos y vecinos necesitados.",
                "Día 5: Gratitud por las bendiciones pequeñas y grandes.",
                "Día 6: Fortaleza para vivir con honestidad cada día.",
                "Día 7: Paz entre personas de distintas historias y creencias.",
                "Día 8: Alegría para los niños y respeto para los mayores.",
                "Día 9: Hacer de nuestro corazón un hogar de amor sin condiciones."
            ),
            closingPrayerEn = "Jesus, meek and humble of heart, make our hearts gentle, forgiving, and radiant like Yours. Amen.",
            closingPrayerEs = "Jesús, manso y humilde de corazón, haz nuestro corazón tierno, misericordioso y semejante al tuyo. Amén.",
            feastDayEn = "Friday after Corpus Christi",
            feastDayEs = "Viernes tras Corpus Christi",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        NovenaGuide(
            id = "nov_st_francis_earth",
            titleEn = "Novena of St. Francis for Creation & Peace",
            titleEs = "Novena de San Francisco por la Creación y la Paz",
            patronEn = "Ecology, Animals & Universal Brotherhood",
            patronEs = "Ecología, Animales y Fraternidad Universal",
            overviewEn = "Nine days of joyful thanksgiving for Brother Sun, Sister Water, Mother Earth, and peaceful friendship among all faiths.",
            overviewEs = "Nueve días de gratitud por el Hermano Sol, la Hermana Agua, la Madre Tierra y la amistad pacífica entre todas las religiones.",
            dailyIntentionsEn = listOf(
                "Day 1: Gratitude for Brother Sun and the gift of daylight.",
                "Day 2: Protecting Sister Water—clean rivers, rain, and oceans.",
                "Day 3: Kindness toward all pets, wild animals, and birds.",
                "Day 4: Caring for forests, pollinators, and living soil.",
                "Day 5: Living simply and sharing generously with the hungry.",
                "Day 6: Respectful friendship across all spiritual traditions.",
                "Day 7: Choosing gentle dialogue instead of anger.",
                "Day 8: Teaching children to marvel at nature.",
                "Day 9: Becoming an instrument of peace wherever we walk."
            ),
            dailyIntentionsEs = listOf(
                "Día 1: Gratitud por el Hermano Sol y la luz de cada día.",
                "Día 2: Proteger a la Hermana Agua—ríos, lluvias y mares.",
                "Día 3: Ternura hacia las mascotas, aves y fauna silvestre.",
                "Día 4: Cuidar los bosques, flores y la tierra fértil.",
                "Día 5: Vivir con sencillez y compartir con quien tiene hambre.",
                "Día 6: Amistad respetuosa entre todas las tradiciones espirituales.",
                "Día 7: Elegir el diálogo sereno en lugar del enojo.",
                "Día 8: Enseñar a los niños a maravillarse con la naturaleza.",
                "Día 9: Ser instrumentos de paz en cada paso."
            ),
            closingPrayerEn = "Praised be You, my Lord, through all Your creatures. Help us guard our common home and love every living being with peace. Amen.",
            closingPrayerEs = "Alabado seas, mi Señor, por todas tus criaturas. Ayúdanos a cuidar nuestra casa común y amar toda vida en paz. Amén.",
            feastDayEn = "October 4",
            feastDayEs = "4 de octubre",
            artworkRes = R.drawable.img_saint_francis_assisi
        ),
        NovenaGuide(
            id = "nov_st_jude",
            titleEn = "Novena to St. Jude of Hope",
            titleEs = "Novena a San Judas Tadeo (Esperanza)",
            patronEn = "Hope in Difficult Moments",
            patronEs = "Esperanza en Momentos Difíciles",
            overviewEn = "Nine days of steadfast hope when life feels steep, trusting that divine light never abandons us.",
            overviewEs = "Nueve días de esperanza firme cuando el camino parece cuesta arriba, confiando en que la luz de Dios nunca nos abandona.",
            dailyIntentionsEn = listOf(
                "Day 1: Bringing our hardest worries honestly to God.",
                "Day 2: Finding calm courage for today's single next step.",
                "Day 3: Praying for friends facing illness or grief.",
                "Day 4: Letting go of despair and welcoming small sparks of hope.",
                "Day 5: Surrounding our family with patience during tough seasons.",
                "Day 6: Asking wisdom for important decisions ahead.",
                "Day 7: Remembering past moments when grace carried us through.",
                "Day 8: Reaching out to encourage someone else who feels stuck.",
                "Day 9: Giving thanks in advance for peace and new beginnings."
            ),
            dailyIntentionsEs = listOf(
                "Día 1: Entregar con sinceridad nuestras mayores preocupaciones a Dios.",
                "Día 2: Hallar valentía serena para el paso de hoy.",
                "Día 3: Orar por amigos que atraviesan enfermedad o duelo.",
                "Día 4: Soltar el desánimo y acoger chispas de esperanza.",
                "Día 5: Rodear a la familia de paciencia en tiempos difíciles.",
                "Día 6: Pedir sabiduría para las decisiones importantes.",
                "Día 7: Recordar cuántas veces la gracia ya nos sostuvo.",
                "Día 8: Animar a alguien más que necesita una mano amiga.",
                "Día 9: Dar gracias con fe por la paz y los nuevos comienzos."
            ),
            closingPrayerEn = "Faithful friend St. Jude, walk beside us in challenging hours and point our hearts toward the mercy and hope of Christ. Amen.",
            closingPrayerEs = "Fiel amigo San Judas, acompáñanos en las horas difíciles y guía nuestro corazón hacia la misericordia y esperanza de Cristo. Amén.",
            feastDayEn = "October 28",
            feastDayEs = "28 de octubre",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719
        )
    )

    val novenas: List<NovenaGuide> by lazy {
        (coreNovenas +
            OfflineMassivePrayersAndNovenasData.extraNovenas +
            OfflineExpandedNovenasTreasury.allExtraNovenas +
            WebAppCatalogSyncLoader.novenasDelta).distinctBy { it.id }
    }
}
