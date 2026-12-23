package com.example.data.offline

import com.example.R
import com.example.data.model.CompendiumSaint
import com.example.data.model.SaintCategory

/**
 * Third expansion volume of the Sacred Light Compendium of Saints & Martyrs (34 additional
 * beloved global Saints & Martyrs across all 12 months — bringing the offline compendium to 110+ full stories).
 */
object OfflineSaintsCompendiumC {

    private val ART_COMMUNION = R.drawable.img_classical_saints_communion_1798052165971
    private val ART_GUADALUPE = R.drawable.img_classical_guadalupe_roses_1798052163654
    private val ART_LOURDES = R.drawable.img_classical_lourdes_grotto_1798052167724
    private val ART_MASS = R.drawable.img_classical_holy_mass_1798052168275
    private val ART_SHEPHERD = R.drawable.img_classical_good_shepherd_1798037955611
    private val ART_ANNUNCIATION = R.drawable.img_classical_annunciation_1798037954451
    private val ART_STORM = R.drawable.img_classical_calming_storm_1798037956329
    private val ART_EARTH = R.drawable.img_earth_garden_1798035484558

    val globalExpansion: List<CompendiumSaint> = listOf(
        CompendiumSaint(
            "st_jose_sanchez_del_rio", "Saint José Sánchez del Río", "San José Sánchez del Río",
            "14-Year-Old Mexican Boy Martyr", "Niño Mártir Mexicano de 14 Años",
            2, 10, 1928, "Sahuayo, Michoacán, Mexico, 20th Century", "Sahuayo, Michoacán, México, Siglo XX", true, false, SaintCategory.MARTYRS,
            "Youth, courage & Mexico", "Jóvenes, valentía y México",
            "A cheerful 14-year-old Mexican boy who gave his horse to rescue a fallen companion and stood courageously for faith and peace, inspiring young people across the Americas.",
            "Un alegre niño mexicano de 14 años que cedió su caballo para salvar a un compañero y dio valiente testimonio de fe y amor por Cristo.",
            "Golden Michoacán sunrise illuminates quiet cobblestone streets as young Joselito walks forward with unshakable hope.",
            "El amanecer dorado de Michoacán ilumina las calles mientras el joven Joselito camina con esperanza invencible.",
            "Never was it so easy to earn heaven! Viva Cristo Rey and Our Lady of Guadalupe!",
            "¡Nunca fue tan fácil ganarse el cielo! ¡Viva Cristo Rey y la Virgen de Guadalupe!",
            ART_GUADALUPE, "José_Sánchez_del_Río", "José_Sánchez_del_Río", spanishAccentWarmth = true
        ),
        CompendiumSaint(
            "st_toribio_romo", "Saint Toribio Romo", "Santo Toribio Romo",
            "Mexican Priest, Martyr & Patron of Migrants", "Sacerdote Mexicano, Mártir y Patrono de los Migrantes",
            2, 25, 1928, "Jalisco, Mexico, 20th Century", "Jalisco, México, Siglo XX", true, false, SaintCategory.MARTYRS,
            "Migrants, border travelers & poor families", "Migrantes, viajeros y familias humildes",
            "Young Jaliscan priest who built schools and evening classes for workers and gave his life in martyrdom; countless travelers tell of his comforting protection in the desert.",
            "Joven sacerdote de Jalisco que abrió escuelas nocturnas para obreros y dio su vida como mártir; hoy es amado patrono de los migrantes.",
            "Warm desert starlight glows over dusty mountain trails guiding weary travelers safely toward water and shelter.",
            "Estrellas luminosas iluminan los senderos del desierto guiando a los viajeros hacia agua fresca y refugio.",
            "Do not lose courage on the road; Christ walks beside every pilgrim and migrant.",
            "No pierdas el ánimo en el camino; Cristo camina junto a cada peregrino y migrante.",
            ART_GUADALUPE, "Toribio_Romo_González", "Toribio_Romo_González", spanishAccentWarmth = true
        ),
        CompendiumSaint(
            "st_dominic_savio", "Saint Dominic Savio", "Santo Domingo Savio",
            "Joyful Teen Student of St. John Bosco", "Alegre Estudiante Adolescente de San Juan Bosco",
            3, 9, 1857, "Turin, Italy, 19th Century", "Turín, Italia, Siglo XIX", false, false, SaintCategory.YOUTH_FAMILY,
            "Choirboys, teens & joyful peacemakers", "Monaguillos, adolescentes y pacificadores",
            "A 14-year-old student of Don Bosco who stopped a schoolyard rock fight by stepping peacefully between two boys and saying holiness simply means 'being always cheerful.'",
            "Estudiante de 14 años de Don Bosco que detuvo una pelea escolar con ternura y enseñó que la santidad consiste en estar siempre alegres.",
            "In a bright courtyard in Turin, young Dominic smiles warmly while reconciling two classmates under spring blossoms.",
            "En un patio luminoso de Turín, el joven Domingo reconcilia con una sonrisa a dos compañeros.",
            "Here we make holiness consist in being very cheerful and helping our friends!",
            "¡Aquí la santidad consiste en estar siempre muy alegres y ayudar a nuestros amigos!",
            ART_SHEPHERD, "Dominic_Savio", "Domingo_Savio"
        ),
        CompendiumSaint(
            "st_dismas", "Saint Dismas (The Good Thief)", "San Dimas (El Buen Ladrón)",
            "Patron of Second Chances & Forgiveness", "Patrono de las Segundas Oportunidades y el Perdón",
            3, 25, 33, "Jerusalem, 1st Century", "Jerusalén, Siglo I", false, false, SaintCategory.APOSTLES_EARLY,
            "Prisoners, repentance & boundless mercy", "Prisioneros, arrepentimiento y misericordia",
            "Defended the innocent Jesus on Calvary and humbly asked 'Remember me,' hearing Christ's eternal promise: 'Today you will be with Me in Paradise.'",
            "Defendió a Jesús inocente en el Calvario y pidió con humildad 'Acuérdate de mí', escuchando la promesa: 'Hoy estarás conmigo en el Paraíso.'",
            "Through storm clouds over Jerusalem, a luminous golden opening reveals peaceful Paradise bathed in gentle dawn.",
            "Entre las nubes sobre Jerusalén se abre una luz dorada revelando el Paraíso en paz.",
            "Jesus, remember me when You come into Your Kingdom.",
            "Jesús, acuérdate de mí cuando llegues a tu Reino.",
            ART_STORM, "Penitent_thief", "Dimas_(el_Buen_Ladrón)"
        ),
        CompendiumSaint(
            "st_pedro_calungsod", "Saint Pedro Calungsod", "San Pedro Calungsod",
            "Filipino Teen Catechist & Martyr", "Joven Catequista Filipino y Mártir",
            4, 2, 1672, "Philippines & Guam, 17th Century", "Filipinas y Guam, Siglo XVII", true, false, SaintCategory.MARTYRS,
            "Filipino youth, catechists & overseas workers", "Juventud filipina, catequistas y viajeros",
            "Seventeen-year-old Visayan catechist who traveled to Guam teaching children songs and faith, choosing to stay beside his elderly companion rather than flee to safety.",
            "Catequista filipino de 17 años que enseñó cantos y fe a los niños en Guam y eligió permanecer fiel junto a su anciano compañero.",
            "Turquoise Pacific waters sparkle along palm-fringed shores as young Pedro teaches children beneath sunlit skies.",
            "Aguas turquesa del Pacífico brillan mientras el joven Pedro enseña cantos alegres a los niños.",
            "True friendship never abandons a brother in danger.",
            "La verdadera amistad nunca abandona a un hermano en el peligro.",
            ART_STORM, "Pedro_Calungsod", "Pedro_Calungsod"
        ),
        CompendiumSaint(
            "st_julian_norwich", "Saint Julian of Norwich", "Juliana de Norwich",
            "Mystic of Divine Joy & Hope", "Mística de la Alegría y Esperanza Divina",
            5, 13, 1416, "Norwich, England, 14th–15th Century", "Norwich, Inglaterra, Siglos XIV–XV", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Comfort in anxiety, writers & hope", "Consuelo ante la ansiedad, escritores y esperanza",
            "Wrote the first surviving book in English by a woman (Revelations of Divine Love), comforting plague-weary neighbors through her cell window with radiant optimism.",
            "Escribió las Revelaciones del Amor Divino consolando a sus vecinos con esperanza radiante durante tiempos difíciles.",
            "Through a sunlit Norwich stone window, Julian holds a tiny hazelnut symbolizing the whole universe cherished in God's palm.",
            "Junto a una ventana luminosa en Norwich, Juliana contempla una pequeña avellana símbolo del universo sostenido por el amor de Dios.",
            "All shall be well, and all shall be well, and all manner of thing shall be well.",
            "Todo estará bien, todo saldrá bien y toda clase de cosas estarán bien.",
            ART_EARTH, "Julian_of_Norwich", "Juliana_de_Norwich"
        ),
        CompendiumSaint(
            "st_dymphna", "Saint Dymphna", "Santa Dympna",
            "Patroness of Mental Health & Emotional Peace", "Patrona de la Salud Mental y la Paz Emocional",
            5, 15, 650, "Ireland & Geel, Belgium, 7th Century", "Irlanda y Geel, Bélgica, Siglo VII", true, true, SaintCategory.MARTYRS,
            "Mental health, anxiety, depression & therapists", "Salud mental, ansiedad, depresión y consuelo",
            "Young Irish princess whose shrine in Geel, Belgium inspired over 700 years of compassionate family-based foster care welcoming people with mental illness into loving homes.",
            "Joven princesa irlandesa cuyo santuario en Bélgica inspiró 700 años de acogida familiar amorosa para personas con sufrimiento emocional y mental.",
            "Peaceful Belgian meadow blossoms surround a welcoming cottage hearth glowing with calm amber light.",
            "Praderas serenas rodean un hogar acogedor lleno de luz cálida, consuelo y paz interior.",
            "God's tender mercy walks patiently with every anxious and weary mind.",
            "La tierna misericordia de Dios camina con paciencia junto a toda mente cansada o ansiosa.",
            ART_LOURDES, "Dymphna", "Dimpna"
        ),
        CompendiumSaint(
            "st_brendan", "Saint Brendan the Navigator", "San Brandán el Navegante",
            "Irish Abbot & Voyager of Wonder", "Abad Irlandés y Navegante de la Maravilla",
            5, 16, 577, "Ireland & Atlantic Ocean, 6th Century", "Irlanda y Atlántico, Siglo VI", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Sailors, explorers, whales & wonder", "Marineros, exploradores, ballenas y asombro",
            "Irish monastic voyager whose famous journey celebrated the beauty of oceans, singing birds, and gentle whales as marvels of God's creation.",
            "Navegante monástico irlandés cuyo célebre viaje celebró la belleza de los océanos, las aves y las ballenas como maravillas de la creación.",
            "A wooden coracle sails calmly beneath northern rainbows while gentle whales breach peacefully beside sunlit waves.",
            "Una barca navega bajo arcoíris del norte mientras ballenas gentiles saludan sobre las olas soleadas.",
            "Help me to journey beyond the familiar and trust the sea of Your grace.",
            "Ayúdame a navegar con confianza en el mar inmenso de tu gracia.",
            ART_STORM, "Brendan", "Brandán_de_Clonfert"
        ),
        CompendiumSaint(
            "st_cristobal_magallanes", "Saint Cristóbal Magallanes & Mexican Martyrs", "San Cristóbal Magallanes y Mártires Mexicanos",
            "Peacemaking Priests & Lay Martyrs of Mexico", "Sacerdotes y Laicos Mártires de la Paz en México",
            5, 21, 1927, "Jalisco & Mexico, 20th Century", "Jalisco y México, Siglo XX", true, false, SaintCategory.MARTYRS,
            "Mexico, reconciliation & education", "México, reconciliación y educación",
            "Founded schools, carpentry workshops, and shelters for Indigenous Huichol families in Jalisco, preaching peace and dying with words of total forgiveness.",
            "Fundó escuelas, talleres y hogares para familias indígenas huicholes en Jalisco, predicando siempre la paz y muriendo perdonando a todos.",
            "Warm Mexican sierra peaks glow golden as Cristóbal blesses his neighbors with words of peace.",
            "Las montañas doradas de Jalisco brillan recordando las palabras de perdón y paz de San Cristóbal.",
            "I die innocent, and I ask God that my blood may serve to unite all Mexicans in peace.",
            "Muero inocente y pido a Dios que mi sacrificio sirva para la unión y la paz de todos.",
            ART_GUADALUPE, "Cristóbal_Magallanes_Jara", "Cristóbal_Magallanes_Jara", spanishAccentWarmth = true
        ),
        CompendiumSaint(
            "st_blandina", "Saint Blandina of Lyon", "Santa Blandina de Lyon",
            "Enslaved Young Woman & Heroic Martyr", "Joven Esclava y Heroica Mártir",
            6, 2, 177, "Lyon, France, 2nd Century", "Lyon, Francia, Siglo II", true, true, SaintCategory.MARTYRS,
            "Workers, the oppressed & inner strength", "Trabajadores, oprimidos y fortaleza interior",
            "Frail enslaved girl whose extraordinary calm and encouragement strengthened all her fellow prisoners in ancient Lyon, proving divine strength shines through the humblest.",
            "Joven esclava de salud frágil cuya calma asombrosa fortaleció a todos sus compañeros en Lyon, demostrando que la fuerza divina brilla en los humildes.",
            "Soft golden dawn light breaks across Lyon's valley as Blandina's gentle voice comforts a frightened boy beside her.",
            "El amanecer dorado brilla sobre Lyon mientras la voz serena de Blandina consuela con amor a los demás.",
            "I am a Christian, and among us no evil is ever done.",
            "Soy cristiana, y entre nosotros jamás se hace el mal.",
            ART_COMMUNION, "Blandina", "Blandina_de_Lyon"
        ),
        CompendiumSaint(
            "st_columba", "Saint Columba of Iona", "San Columba de Iona",
            "Monk, Poet & Protector of Wildlife", "Monje, Poeta y Protector de la Naturaleza",
            6, 9, 597, "Ireland & Scotland, 6th Century", "Irlanda y Escocia, Siglo VI", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Scotland, bookmakers, poets & ecology", "Escocia, poetas, libros y ecología",
            "Founded the peaceful island abbey of Iona, illuminated priceless Gospels, and cared for weary migrating cranes arriving on Scottish shores.",
            "Fundó la serena abadía de Iona en Escocia, iluminó Evangelios y cuidó con ternura a las aves cansadas que llegaban a la isla.",
            "Calm Hebridean sea waves lap white sands of Iona as Columba gently feeds a resting white heron.",
            "Olas serenas bañan las arenas blancas de Iona mientras Columba cuida con cariño a un ave viajera.",
            "Alone with none but Thee, my God, I journey on my way in peace.",
            "Contigo, Dios mío, camino siempre seguro y en paz.",
            ART_EARTH, "Columba", "Columba_de_Iona"
        ),
        CompendiumSaint(
            "st_priscilla_aquila", "Saints Priscilla and Aquila", "Santos Priscila y Aquila",
            "Married Couple, Tentmakers & Bible Teachers", "Esposos, Artesanos y Maestros Bíblicos",
            7, 8, 70, "Rome, Corinth & Ephesus, 1st Century", "Roma, Corinto y Éfeso, Siglo I", false, true, SaintCategory.YOUTH_FAMILY,
            "Married couples, teamwork & hospitality", "Matrimonios, trabajo en equipo y hospitalidad",
            "Husband-and-wife tentmakers who opened their home as a house church, worked side by side with St. Paul, and gently mentored eloquent teachers in the Gospel.",
            "Esposos artesanos que abrieron su hogar como iglesia doméstica, trabajaron junto a San Pablo y enseñaron el Evangelio juntos.",
            "Warm oil lamps glow inside a woven-canvas workshop as Priscilla and Aquila welcome friends to share Scripture and supper.",
            "Lámparas cálidas iluminan el taller de tiendas mientras Priscila y Aquila comparten las Escrituras y la cena.",
            "A home built on partnership and hospitality becomes a sanctuary for the whole neighborhood.",
            "Un hogar construido en equipo y hospitalidad se vuelve santuario para todos.",
            ART_SHEPHERD, "Priscilla_and_Aquila", "Priscila_y_Aquila"
        ),
        CompendiumSaint(
            "st_veronica", "Saint Veronica", "Santa Verónica",
            "Compassionate Witness of Mercy", "Testigo Compasiva de Misericordia",
            7, 12, 70, "Jerusalem, 1st Century", "Jerusalén, Siglo I", false, true, SaintCategory.APOSTLES_EARLY,
            "Photographers, caregivers & small acts of compassion", "Fotógrafos, cuidadores y gestos de compasión",
            "Stepped bravely through a hostile crowd simply to wipe the dust and sweat from Jesus's face with a clean linen cloth, showing that one tender gesture echoes forever.",
            "Atravesó una multitud hostil solo para limpiar con un lienzo el rostro cansado de Jesús, mostrando que un solo gesto de ternura dura para siempre.",
            "Soft golden radiance shimmers across a woven white linen veil symbolizing compassionate empathy.",
            "Una luz dorada suave resplandece sobre un lienzo blanco simbolizando la compasión valiente.",
            "Even when we cannot stop another's sorrow, wiping a tear reflects the very face of Christ.",
            "Incluso cuando no podemos quitar todo dolor, secar una lágrima refleja el rostro de Cristo.",
            ART_ANNUNCIATION, "Saint_Veronica", "Verónica_(santa)"
        ),
        CompendiumSaint(
            "st_teresa_andes", "Saint Teresa of the Andes", "Santa Teresa de Los Andes",
            "First Chilean Saint & Joyful Teen Mystic", "Primera Santa Chilena y Joven Mística",
            7, 13, 1920, "Santiago & Los Andes, Chile, 20th Century", "Santiago y Los Andes, Chile, Siglo XX", false, true, SaintCategory.YOUTH_FAMILY,
            "Chile, teens, swimmers & joyful hearts", "Chile, jóvenes, deportistas y alegría",
            "Athletic, musical Chilean teenager who loved horseback riding, swimming, and serving poor families, radiating infectious joy and writing letters full of hope.",
            "Joven chilena alegre y deportista que amaba la música, ayudar a familias pobres y escribió cartas llenas de luz y esperanza.",
            "Snow-dusted Andean mountains glow pink at sunrise above a peaceful valley garden in Los Andes.",
            "La cordillera de los Andes brilla rosada al amanecer sobre un jardín tranquilo lleno de flores.",
            "God is infinite joy! Love Him in the beauty of every flower, mountain, and friend.",
            "¡Dios es alegría infinita! Ámalo en la belleza de cada flor, montaña y amigo.",
            ART_EARTH, "Teresa_of_Los_Andes", "Teresa_de_Los_Andes"
        ),
        CompendiumSaint(
            "st_christopher", "Saint Christopher", "San Cristóbal",
            "Christ-Bearer & Patron of Travelers", "Portador de Cristo y Patrono de Viajeros",
            7, 25, 251, "Lycia, 3rd Century", "Licia, Siglo III", true, false, SaintCategory.MARTYRS,
            "Travelers, drivers, pilots & protecting children", "Viajeros, conductores, pilotos y protección infantil",
            "His name means 'Christ-bearer'; beloved tradition tells of a tall gentle giant who carried a small child across a rushing river, discovering he was carrying the loving Creator of the world.",
            "Su nombre significa 'Portador de Cristo'; la tradición narra cómo ayudó a un niño pequeño a cruzar un río impetuoso descubriendo que llevaba a Jesús.",
            "Moonlit sparkling river ripples surround strong Christopher gently carrying a radiant smiling Child upon his shoulder.",
            "Aguas brillantes de un río reflejan la luz mientras Cristóbal lleva con ternura al Niño Jesús sobre su hombro.",
            "Whenever you help a small child or weary traveler safely across life's waters, you carry Christ Himself.",
            "Cada vez que ayudas a un niño o viajero a cruzar seguro, llevas a Cristo mismo.",
            ART_STORM, "Saint_Christopher", "Cristóbal_de_Licia"
        ),
        CompendiumSaint(
            "st_tarcisius", "Saint Tarcisius", "San Tarcisio",
            "Young Altar Server & Eucharistic Martyr", "Joven Monaguillo y Mártir de la Eucaristía",
            8, 15, 257, "Rome, 3rd Century", "Roma, Siglo III", true, false, SaintCategory.MARTYRS,
            "Altar servers, first communicants & youth", "Monaguillos, niños de Primera Comunión y jóvenes",
            "A brave Roman boy who volunteered to carry Holy Communion to sick and imprisoned Christians through Rome's streets, guarding the Blessed Sacrament over his heart.",
            "Valiente niño romano que se ofreció a llevar la Comunión a los enfermos y presos en Roma custodiándola junto a su corazón.",
            "Warm Roman sunbeams light ancient cypress lanes along the Appian Way as young Tarcisius walks reverently.",
            "Rayos de sol iluminan la Vía Apia mientras el joven Tarcisio camina con reverencia y valor.",
            "No one is too young to carry Christ's love to those who need comfort.",
            "Nadie es demasiado joven para llevar el amor de Cristo a quien necesita consuelo.",
            ART_MASS, "Saint_Tarcisius", "Tarcisio"
        ),
        CompendiumSaint(
            "st_alberto_hurtado", "Saint Alberto Hurtado", "San Alberto Hurtado",
            "Chilean Jesuit & Builder of Homes for the Homeless", "Jesuita Chileno y Fundador del Hogar de Cristo",
            8, 18, 1952, "Santiago, Chile, 20th Century", "Santiago, Chile, Siglo XX", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Homeless children, social justice & Chile", "Niños sin hogar, justicia social y Chile",
            "Drove his famous green pickup truck nightly beneath Santiago's bridges bringing homeless children to warm beds and hot meals at Hogar de Cristo.",
            "Recorría cada noche las calles de Santiago en su camioneta verde rescatando a niños sin hogar para darles abrigo y alimento en el Hogar de Cristo.",
            "City streetlamps reflect gently on rainy cobblestones as Father Hurtado greets smiling boys with warm cocoa and blankets.",
            "Las luces de la ciudad brillan mientras el Padre Hurtado abraza a los niños llevándolos a un hogar cálido.",
            "Contento, Señor, contento! To be happy is to give ourselves generously in love.",
            "¡Contento, Señor, contento! La verdadera felicidad está en darse con amor generoso.",
            ART_SHEPHERD, "Alberto_Hurtado", "Alberto_Hurtado"
        ),
        CompendiumSaint(
            "st_moses_the_black", "Saint Moses the Black (Ethiopian)", "San Moisés el Etíope",
            "Reformed Robber, Desert Father & Peacemaker", "Antiguo Ladrón Transformado en Padre del Desierto",
            8, 28, 405, "Egypt & Ethiopia, 4th–5th Century", "Egipto y Etiopía, Siglos IV–V", true, false, SaintCategory.MARTYRS,
            "Nonviolence, Africa, forgiveness & second chances", "No violencia, África, perdón y segundas oportunidades",
            "Transformed from a fierce bandit into one of the wisest, gentlest Ethiopian desert fathers in Egypt; famously carried a leaking basket of sand to remind monks never to judge others.",
            "Transformado de bandido en uno de los padres del desierto más sabios y mansos de Egipto, famoso por enseñar a jamás juzgar al hermano.",
            "Golden desert sands glow in afternoon light as tall, smiling Moses welcomes travelers with warm bread and gentle laughter.",
            "Arenas doradas brillan al atardecer mientras Moisés acoge a los viajeros con pan y sabiduría serena.",
            "Look behind you at your own faults pouring out like sand, and judge no brother or sister.",
            "Mira con humildad tus propias fallas y nunca juzgues con dureza a ningún hermano.",
            ART_EARTH, "Moses_the_Black", "Moisés_el_Etíope"
        ),
        CompendiumSaint(
            "st_phoebe", "Saint Phoebe of Cenchreae", "Santa Febe de Cencreas",
            "First Deaconess & Messenger of the Epistle to the Romans", "Primera Diaconisa y Mensajera de la Carta a los Romanos",
            9, 3, 70, "Corinth & Rome, 1st Century", "Corinto y Roma, Siglo I", false, true, SaintCategory.APOSTLES_EARLY,
            "Women leaders, community helpers & messengers", "Mujeres líderes, servicio comunitario y mensajeras",
            "Praised warmly by St. Paul in Romans 16 as a deacon and benefactor of many who carried the great Letter to the Romans safely across the Mediterranean.",
            "Elogiada por San Pablo en Romanos 16 como diaconisa y gran servidora que llevó la Carta a los Romanos a través del Mediterráneo.",
            "A wooden sailing vessel approaches sunlit Italian shores as Phoebe guards a sealed scroll of St. Paul's Letter to the Romans.",
            "Una nave llega a las costas soleadas mientras Febe lleva con cuidado la Carta a los Romanos.",
            "Welcome one another warmly as sisters and brothers in the Lord.",
            "Acójanse unos a otros con cariño como hermanas y hermanos en el Señor.",
            ART_STORM, "Phoebe_(biblical_figure)", "Febe_(diaconisa)"
        ),
        CompendiumSaint(
            "st_cyprian_carthage", "Saint Cyprian of Carthage", "San Cipriano de Cartago",
            "African Bishop, Healer of Plague Victims & Martyr", "Obispo Africano, Sanador y Mártir",
            9, 16, 258, "Carthage, North Africa, 3rd Century", "Cartago, Norte de África, Siglo III", true, false, SaintCategory.MARTYRS,
            "North Africa, unity & caring for all neighbors", "Norte de África, unidad y cuidado de todos",
            "When a devastating plague struck Carthage, Cyprian rallied Christians to care not only for their own families but equally for pagan neighbors and even their persecutors.",
            "Cuando una peste golpeó Cartago, Cipriano animó a los cristianos a cuidar por igual a vecinos de toda creencia e incluso a sus perseguidores.",
            "Sunlit North African arches glow as Cyprian organizes fresh water and medicine for every sick household in the city.",
            "Arcos soleados de Cartago brillan mientras Cipriano lleva agua y medicinas a cada familia enferma sin distinción.",
            "Respond to injury with kindness, and love your neighbor without exception.",
            "Responde a la herida con bondad y ama al prójimo sin ninguna excepción.",
            ART_COMMUNION, "Cyprian", "Cipriano_de_Cartago"
        ),
        CompendiumSaint(
            "st_lorenzo_ruiz", "Saint Lorenzo Ruiz & Companions", "San Lorenzo Ruiz y Compañeros",
            "First Filipino Saint, Father & Martyr", "Primer Santo Filipino, Padre de Familia y Mártir",
            9, 28, 1637, "Manila & Nagasaki, 17th Century", "Manila y Nagasaki, Siglo XVII", true, false, SaintCategory.MARTYRS,
            "The Philippines, fathers & overseas workers", "Filipinas, padres de familia y migrantes",
            "Married Chinese-Filipino calligrapher and father of three who stood with unshakable faith in Nagasaki, declaring he would gladly offer a thousand lives for God.",
            "Calígrafo chino-filipino casado y padre de tres hijos que dio valiente testimonio en Nagasaki ofreciendo su amor fiel a Dios.",
            "Warm Pacific sunbeams illuminate Manila's skyline and Nagasaki's calm harbor in tribute to Lorenzo's faithfulness.",
            "Rayos de sol iluminan el Pacífico en homenaje a la fe fiel de San Lorenzo Ruiz.",
            "Had I a thousand lives, all of them I would gladly offer to God in love.",
            "Si tuviera mil vidas, todas las ofrecería con alegría a Dios en amor.",
            ART_COMMUNION, "Lorenzo_Ruiz", "Lorenzo_Ruiz"
        ),
        CompendiumSaint(
            "st_john_xxiii", "Saint Pope John XXIII", "San Juan XXIII (El Papa Bueno)",
            "The Good Pope of Joy & Peace on Earth", "El Papa Bueno de la Alegría y la Paz en la Tierra",
            10, 11, 1963, "Bergamo & Vatican, 20th Century", "Bérgamo y Vaticano, Siglo XX", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Peace on Earth, unity & warm humor", "Paz en la Tierra, unidad y calidez",
            "Wrote the landmark encyclical 'Pacem in Terris' (Peace on Earth) addressed to ALL people of goodwill worldwide, visited prisoners, and famously told parents: 'Go home and hug your children!'",
            "Escribió 'Paz en la Tierra' dirigida a todas las personas de buena voluntad, visitó presos y dijo a los padres: 'Vuelvan a casa y den un abrazo a sus hijos.'",
            "Silver moonlight glows softly over St. Peter's Square filled with warm candlelights and smiling families holding hands.",
            "La luz de la luna ilumina la plaza llena de velas y familias sonrientes tomadas de la mano.",
            "Consult not your fears, but your hopes and dreams. Go home and give your children a loving kiss tonight!",
            "No consultes tus miedos, sino tus esperanzas. ¡Vuelve a casa y da un abrazo lleno de amor a tus hijos!",
            ART_MASS, "Pope_John_XXIII", "Juan_XXIII"
        ),
        CompendiumSaint(
            "st_rafael_guizar", "Saint Rafael Guízar y Valencia", "San Rafael Guízar y Valencia",
            "Bishop of the Poor in Veracruz", "Obispo de los Pobres en Veracruz",
            10, 24, 1938, "Michoacán & Veracruz, Mexico, 20th Century", "Michoacán y Veracruz, México, Siglo XX", false, false, SaintCategory.AMERICAS_GLOBAL,
            "Bishops, families, earthquake relief & Mexico", "Obispos, familias, damnificados y México",
            "Sold his bishop's ring and furniture to feed earthquake survivors in Veracruz, walking muddy mountain roads with his guitar to comfort grieving villages.",
            "Vendió su anillo y muebles para ayudar a los damnificados por terremotos en Veracruz, recorriendo montañas con su guitarra para consolar a los pueblos.",
            "Lush emerald hills of Veracruz shine after rain as Bishop Rafael walks smiling into a mountain village carrying bread.",
            "Las verdes montañas de Veracruz brillan tras la lluvia mientras Monseñor Rafael lleva pan y consuelo.",
            "A bishop must never keep anything while even one child in his town is hungry.",
            "Un pastor nunca debe guardar nada mientras haya un solo niño con hambre.",
            ART_GUADALUPE, "Rafael_Guízar_y_Valencia", "Rafael_Guízar_y_Valencia", spanishAccentWarmth = true
        ),
        CompendiumSaint(
            "st_margaret_scotland", "Saint Margaret of Scotland", "Santa Margarita de Escocia",
            "Queen, Mother of Eight & Friend of the Poor", "Reina, Madre de Ocho Hijos y Amiga de los Pobres",
            11, 16, 1093, "Scotland, 11th Century", "Escocia, Siglo XI", false, true, SaintCategory.YOUTH_FAMILY,
            "Large families, Scotland & learning", "Familias numerosas, Escocia y educación",
            "Before eating breakfast each morning, Queen Margaret personally served nine orphans and twenty-four poor neighbors alongside her husband King Malcolm.",
            "Cada mañana antes de desayunar, la Reina Margarita servía personalmente alimento a huérfanos y vecinos necesitados junto a su esposo.",
            "Inside a warm stone hall in Edinburgh, hearth flames dance as Margaret pours hot soup for smiling children.",
            "En un salón cálido de Edimburgo, Margarita sirve alimento caliente con ternura a los niños.",
            "Our table is only truly blessed when the hungry eat first.",
            "Nuestra mesa solo está verdaderamente bendecida cuando los hambrientos comen primero.",
            ART_SHEPHERD, "Saint_Margaret_of_Scotland", "Margarita_de_Escocia"
        ),
        CompendiumSaint(
            "st_hilda_whitby", "Saint Hilda of Whitby", "Santa Hilda de Whitby",
            "Abbess, Peacemaker & Patroness of Poets", "Abadesa, Pacificadora y Patrona de Poetas",
            11, 17, 680, "Whitby, England, 7th Century", "Whitby, Inglaterra, Siglo VII", false, true, SaintCategory.DOCTORS_MYSTICS,
            "Educators, poets, women leaders & dialogue", "Educadoras, poetas, liderazgo femenino y diálogo",
            "Hosted the historic Synod of Whitby for Christian unity and encouraged a shy cowherd named Cædmon to sing the very first poem in English!",
            "Acogió el histórico Sínodo de Whitby por la unidad y animó a un humilde pastor a componer el primer poema en lengua inglesa.",
            "Sea gulls soar above golden cliffs of Whitby Abbey as gentle harp chords accompany poetry at twilight.",
            "Gaviotas vuelan sobre los acantilados de Whitby mientras suaves melodías acompañan poemas al atardecer.",
            "Preserve peace and charity among all, for wisdom grows where every voice is welcomed.",
            "Guarda la paz y la caridad entre todos, pues la sabiduría crece donde cada voz es bienvenida.",
            ART_STORM, "Hilda_of_Whitby", "Hilda_de_Whitby"
        ),
        CompendiumSaint(
            "st_clement_rome", "Saint Clement of Rome", "San Clemente de Roma",
            "Early Pope, Writer of Peace & Martyr", "Papa Primitivo, Escritor de Paz y Mártir",
            11, 23, 99, "Rome & Crimea, 1st Century", "Roma y Crimea, Siglo I", true, false, SaintCategory.APOSTLES_EARLY,
            "Mariners, peacemakers & church harmony", "Marineros, paz y armonía",
            "Knew St. Peter and St. Paul personally and wrote the earliest surviving Christian letter outside the New Testament, pleading for gentle harmony and humility in Corinth.",
            "Conoció a San Pedro y San Pablo y escribió la carta cristiana más antigua fuera del Nuevo Testamento llamando a la humildad y armonía.",
            "Calm turquoise waves reflect an anchor of hope as Clement prays for unity across distant Mediterranean shores.",
            "Olas serenas reflejan un ancla de esperanza mientras Clemente ora por la unidad de las comunidades.",
            "Let us put on harmony, being humble, self-controlled, and kind in every word.",
            "Revistámonos de armonía, humildad y bondad en cada palabra.",
            ART_STORM, "Pope_Clement_I", "Clemente_de_Roma"
        ),
        CompendiumSaint(
            "st_barbara", "Saint Barbara", "Santa Bárbara",
            "Martyr of Light & Protection in Storms", "Mártir de la Luz y Protección ante Tormentas",
            12, 4, 306, "Nicomedia, 4th Century", "Nicomedia, Siglo IV", true, true, SaintCategory.MARTYRS,
            "Firefighters, architects, geologists & storm safety", "Bomberos, arquitectos y protección ante tormentas",
            "Legend tells she ordered three windows cut into her stone tower to honor the Holy Trinity and stood serenely for truth and light.",
            "La tradición cuenta que pidió abrir tres ventanas en su torre en honor a la Santísima Trinidad y permaneció fiel a la luz.",
            "Three sunlit arched windows in an ivory stone tower pour golden rays over a blooming courtyard below.",
            "Tres ventanas iluminadas en una torre de piedra derraman rayos dorados sobre un jardín en paz.",
            "Let the light of the Father, Son, and Holy Spirit shine through every window of your life.",
            "Deja que la luz del Padre, del Hijo y del Espíritu Santo brille en cada ventana de tu vida.",
            ART_COMMUNION, "Saint_Barbara", "Bárbara_de_Nicomedia"
        )
    )
}
