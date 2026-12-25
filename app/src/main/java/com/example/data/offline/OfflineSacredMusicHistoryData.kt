package com.example.data.offline

import com.example.media.SacredMusicTrack

data class SacredMusicCreatorDossier(
    val creatorBioEn: String,
    val creatorBioEs: String,
    val creationStoryEn: String,
    val creationStoryEs: String,
    val yearAndPlace: String,
    val styleAndLiturgicalUseEn: String,
    val styleAndLiturgicalUseEs: String
)

/**
 * Rich, detailed bilingual composer biographies, historical creation stories,
 * years/locations of origin, and liturgical background for EVERY sacred hymn,
 * chant, radio tradition, and built-in offline melody in Sacred Light.
 */
object OfflineSacredMusicHistoryData {

    private val hymnDossiers: Map<String, SacredMusicCreatorDossier> = mapOf(
        "music_salve_regina" to SacredMusicCreatorDossier(
            creatorBioEn = "Attributed to Blessed Hermann of Reichenau (1013–1054), known as Hermann the Lame—a brilliant Benedictine monk, astronomer, mathematician, and musician at Reichenau Abbey on Lake Constance who lived with severe physical disabilities yet radiated immense spiritual joy.",
            creatorBioEs = "Atribuida al Beato Germán de Reichenau (1013–1054), brillante monje benedictino, astrónomo, matemático y músico de la Abadía de Reichenau que vivió con severa discapacidad física irradiando una profunda alegría espiritual.",
            creationStoryEn = "Composed in the 11th century as an evening Marian antiphon sung by monks at Compline before resting for the night. Saint Bernard of Clairvaux is traditionally credited with adding the tender final threefold exclamation—'O clement, O loving, O sweet Virgin Mary'—in Speyer Cathedral in 1146.",
            creationStoryEs = "Compuesta en el siglo XI como antífona mariana nocturna cantada al concluir Completas. La tradición atribuye a San Bernardo de Claraval la tierna exclamación final («¡Oh clemente, oh piadosa, oh dulce Virgen María!») en la Catedral de Espira en 1146.",
            yearAndPlace = "c. 1050 • Reichenau Abbey, Germany",
            styleAndLiturgicalUseEn = "Gregorian Chant (Mode I Dorian / Solemn Tone) • Sung nightly at Compline and at the close of the Holy Rosary worldwide.",
            styleAndLiturgicalUseEs = "Canto Gregoriano (Modo I Dórico) • Cantada cada noche en Completas y al finalizar el Santo Rosario en todo el mundo."
        ),
        "music_ave_maria_schubert" to SacredMusicCreatorDossier(
            creatorBioEn = "Franz Schubert (1797–1828) was a Viennese early-Romantic composer who wrote over 600 sublime art songs (Lieder), nine symphonies, and luminous sacred Masses before his death at age 31.",
            creatorBioEs = "Franz Schubert (1797–1828) fue un compositor romántico vienés que creó más de 600 Lieder, nueve sinfonías y misas luminosas antes de morir a los 31 años.",
            creationStoryEn = "Originally composed in April 1825 as 'Ellens dritter Gesang' (Ellen's Third Song, Op. 52 No. 6) from Sir Walter Scott's epic poem The Lady of the Lake, depicting a young woman praying to the Virgin Mary for refuge beside a Scottish loch. Schubert wrote to his father that listeners were amazed by the piece's genuine devotion—and soon the traditional Latin Hail Mary was united with his melody forever.",
            creationStoryEs = "Compuesta en abril de 1825 como «Tercer Canto de Ellen» (Op. 52 n.º 6) sobre el poema La Dama del Lago de Walter Scott, retratando a una joven orando a María junto a un lago escocés. Schubert escribió a su padre sobre la honda piedad que despertaba su melodía, pronto unida para siempre al Ave María latino.",
            yearAndPlace = "1825 • Vienna, Austria",
            styleAndLiturgicalUseEn = "Romantic Lyrical Lied (Harp/Piano arpeggios & Soprano/Tenor melody) • Beloved for Marian feasts, weddings, and quiet evening prayer.",
            styleAndLiturgicalUseEs = "Lied Lírico Romántico (arpegios de arpa/piano y voz) • Muy amada en fiestas marianas, bodas y oración vespertina."
        ),
        "music_immaculate_mary" to SacredMusicCreatorDossier(
            creatorBioEn = "Lyrics inspired by French pilgrims to Lourdes (adapted into English by Jeremiah Cummings, 1814–1866), paired with a traditional 19th-century French Pyrenees folk hymn tune.",
            creatorBioEs = "Letra inspirada por los peregrinos franceses en Lourdes (adaptada al inglés por Jeremiah Cummings, 1814–1866), sobre una melodía tradicional francesa de los Pirineos.",
            creationStoryEn = "Born in 1873 during the first great candlelight torchlight processions at the Sanctuary of Our Lady of Lourdes, fifteen years after Saint Bernadette Soubirous's 1858 apparitions. Every single night since, thousands of pilgrims from dozens of countries raise glowing candles during the refrain 'Ave, Ave, Ave Maria!'",
            creationStoryEs = "Nacido en 1873 durante las primeras grandes procesiones de antorchas en el Santuario de Lourdes, quince años después de las apariciones a Santa Bernardita en 1858. Desde entonces, cada noche miles de peregrinos alzan sus velas cantando «¡Ave, Ave, Ave María!».",
            yearAndPlace = "1873 • Lourdes, Pyrenees, France",
            styleAndLiturgicalUseEn = "Processional Marian Hymn in 3/4 waltz meter • Sung nightly at the Lourdes candlelight procession and Marian celebrations worldwide.",
            styleAndLiturgicalUseEs = "Himno Procesional Mariano en compás ternario • Cantado cada noche en la procesión de las antorchas de Lourdes."
        ),
        "music_la_guadalupana" to SacredMusicCreatorDossier(
            creatorBioEn = "Composed by Mexican songwriter Manuel Esperón (1911–2011) with lyrics by Ernesto Cortázar, celebrating the 1531 apparition of Our Lady of Guadalupe to Saint Juan Diego.",
            creatorBioEs = "Compuesta por el compositor mexicano Manuel Esperón (1911–2011) con letra de Ernesto Cortázar, celebrando la aparición de 1531 de la Virgen de Guadalupe a San Juan Diego.",
            creationStoryEn = "Written in Mexico City in the mid-20th century to tell the entire story of Tepeyac Hill—from the December morning when roses bloomed in frost to the tilma unfolding before Bishop Zumárraga—in warm folk melody that grandparents and children alike memorize by heart.",
            creationStoryEs = "Escrita en la Ciudad de México a mediados del siglo XX para narrar toda la historia del Tepeyac —desde la mañana de diciembre en que florecieron las rosas hasta la tilma desplegada ante el obispo— en una melodía entrañable aprendida de generación en generación.",
            yearAndPlace = "c. 1950 • Mexico City, Mexico",
            styleAndLiturgicalUseEn = "Traditional Mexican Folk Serenade (Guitar, Strings & Choir) • Sung every December 12 at Las Mañanitas across the Americas.",
            styleAndLiturgicalUseEs = "Serenata Folclórica Mexicana (guitarra, cuerdas y coro) • Cantada cada 12 de diciembre en Las Mañanitas por toda América."
        ),
        "music_panis_angelicus" to SacredMusicCreatorDossier(
            creatorBioEn = "Text written by Saint Thomas Aquinas (1225–1274), the 'Angelic Doctor'; most famous musical setting composed in 1872 by Belgian-French organist César Franck (1822–1890) at Sainte-Clotilde Basilica in Paris.",
            creatorBioEs = "Texto escrito por Santo Tomás de Aquino (1225–1274); su célebre música fue compuesta en 1872 por el organista belga-francés César Franck (1822–1890) en la Basílica de Santa Clotilde en París.",
            creationStoryEn = "Saint Thomas wrote the Latin verses in 1264 at Pope Urban IV's request for the newly instituted Feast of Corpus Christi. Six centuries later, César Franck composed his luminous setting for tenor, harp, cello, and organ as an insert for his Messe à trois voix—creating one of the tenderest Communion prayers in musical history.",
            creationStoryEs = "Santo Tomás escribió los versos latinos en 1264 a pedido del Papa Urbano IV para la fiesta del Corpus Christi. Seis siglos después, César Franck creó su luminosa melodía para tenor, arpa, violonchelo y órgano en París.",
            yearAndPlace = "Text 1264 (Orvieto, Italy) • Music 1872 (Paris, France)",
            styleAndLiturgicalUseEn = "Sacred Eucharistic Motet (Voice, Harp, Cello & Pipe Organ) • Sung during Holy Communion and Eucharistic Adoration.",
            styleAndLiturgicalUseEs = "Motete Eucarístico Sagrado (voz, arpa, violonchelo y órgano) • Cantado durante la Comunión y la Adoración Eucarística."
        ),
        "music_tantum_ergo" to SacredMusicCreatorDossier(
            creatorBioEn = "Written by Dominican theologian Saint Thomas Aquinas (1225–1274) as the final two stanzas of his majestic hymn Pange Lingua Gloriosi.",
            creatorBioEs = "Escrito por el teólogo dominico Santo Tomás de Aquino (1225–1274) como las dos estrofas finales de su majestuoso himno Pange Lingua Gloriosi.",
            creationStoryEn = "Composed in Orvieto, Italy in 1264 for the inaugural celebration of Corpus Christi. Set to an ancient Phrygian-mode chant melody (Mode III) and later harmonized by Palestrina, Mozart, Schubert, Bruckner, and Duruflé.",
            creationStoryEs = "Compuesto en Orvieto, Italia, en 1264 para la primera celebración del Corpus Christi. Cantado en modo frigio antiguo (Modo III) y armonizado luego por Palestrina, Mozart, Schubert, Bruckner y Duruflé.",
            yearAndPlace = "1264 • Orvieto, Italy",
            styleAndLiturgicalUseEn = "Gregorian Mode III Phrygian Chant & Polyphony • Sung at Benediction of the Blessed Sacrament and Holy Thursday night.",
            styleAndLiturgicalUseEs = "Canto Gregoriano Modo III Frigio y Polifonía • Cantado en la Bendición Eucarística y la noche del Jueves Santo."
        ),
        "music_ave_verum_mozart" to SacredMusicCreatorDossier(
            creatorBioEn = "Wolfgang Amadeus Mozart (1756–1791), prodigy of Salzburg and Vienna whose sacred works include the Great Mass in C Minor, Coronation Mass, and Requiem.",
            creatorBioEs = "Wolfgang Amadeus Mozart (1756–1791), genio de Salzburgo y Viena autor de la Gran Misa en Do menor, la Misa de la Coronación y el Réquiem.",
            creationStoryEn = "Composed in just one serene burst on June 17, 1791 in Baden bei Wien—less than six months before Mozart's death—as a heartfelt gift for Anton Stoll, a humble parish choirmaster who had cared kindly for Mozart's wife Constanze. Just 46 measures long, its quiet D-major harmonies are hailed as musical perfection.",
            creationStoryEs = "Compuesto el 17 de junio de 1791 en Baden bei Wien —apenas seis meses antes de la muerte de Mozart— como regalo de gratitud para Anton Stoll, un humilde director de coro parroquial. Sus 46 compases son considerados pura perfección celestial.",
            yearAndPlace = "June 17, 1791 • Baden bei Wien, Austria",
            styleAndLiturgicalUseEn = "Classical Sacred Motet (SATB Choir, Strings & Organ, K. 618) • Sung during Corpus Christi, Good Friday reflection, and Communion.",
            styleAndLiturgicalUseEs = "Motete Sacro Clásico (Coro SATB, Cuerdas y Órgano, K. 618) • Cantado en Corpus Christi y Comunión."
        ),
        "music_veni_creator" to SacredMusicCreatorDossier(
            creatorBioEn = "Written by Saint Rabanus Maurus (c. 780–856), Benedictine Abbot of Fulda and Archbishop of Mainz, one of the foremost teachers of the Carolingian Renaissance.",
            creatorBioEs = "Escrito por San Rábano Mauro (c. 780–856), abad benedictino de Fulda y arzobispo de Maguncia, uno de los mayores maestros del Renacimiento carolingio.",
            creationStoryEn = "Composed in the early 9th century as a solemn invocation to the Holy Spirit. For more than a millennium it has opened church councils, priestly ordinations, papal conclaves in the Sistine Chapel, and Pentecost Vespers across Christendom.",
            creationStoryEs = "Compuesto a comienzos del siglo IX como invocación solemne al Espíritu Santo. Durante más de mil años ha abierto concilios, ordenaciones, cónclaves en la Capilla Sixtina y Vísperas de Pentecostés.",
            yearAndPlace = "c. 809 • Fulda Abbey, Germany",
            styleAndLiturgicalUseEn = "Gregorian Chant (Mode VIII Hypomixolydian) • Sung at Pentecost, Confirmation, ordinations, and moments seeking wisdom.",
            styleAndLiturgicalUseEs = "Canto Gregoriano (Modo VIII Hipomixolidio) • Cantado en Pentecostés, Confirmaciones y momentos de discernimiento."
        ),
        "music_palestrina_sicut_cervus" to SacredMusicCreatorDossier(
            creatorBioEn = "Giovanni Pierluigi da Palestrina (c. 1525–1594), choirmaster of the Julian Chapel at St. Peter's Basilica in Rome and master of Renaissance sacred polyphony.",
            creatorBioEs = "Giovanni Pierluigi da Palestrina (c. 1525–1594), maestro de capilla de la Basílica de San Pedro en Roma y cumbre de la polifonía sacra renacentista.",
            creationStoryEn = "Published posthumously in 1604 in Venice, setting Psalm 42 ('As the deer longs for running streams, so my soul longs for You, O God'). Four independent vocal lines enter gently one after another like rippling woodland brooks converging into peaceful harmony.",
            creationStoryEs = "Publicado póstumamente en 1604 en Venecia sobre el Salmo 42 («Como busca la cierva corrientes de agua, así mi alma te busca a ti, Dios mío»). Sus cuatro voces entran suavemente como arroyos que se funden en paz.",
            yearAndPlace = "c. 1580s (Published 1604) • Rome, Italy",
            styleAndLiturgicalUseEn = "High Renaissance A Cappella Polyphony (SATB) • Sung at the Easter Vigil before the blessing of baptismal waters.",
            styleAndLiturgicalUseEs = "Polifonía Renacentista A Cappella (SATB) • Cantado en la Vigilia Pascual antes de la bendición del agua bautismal."
        ),
        "music_amazing_grace" to SacredMusicCreatorDossier(
            creatorBioEn = "Lyrics written by John Newton (1725–1807), a former English sea captain who underwent a dramatic spiritual conversion during a fierce Atlantic storm, became an Anglican pastor, and mentored William Wilberforce in abolishing the British slave trade.",
            creatorBioEs = "Letra escrita por John Newton (1725–1807), antiguo capitán de barco que vivió una profunda conversión en medio de una tormenta atlántica, se ordenó pastor y apoyó a William Wilberforce para abolir la esclavitud.",
            creationStoryEn = "Written in Olney, England for New Year's Day 1773 (published in Olney Hymns, 1779) to illustrate his sermon on 1 Chronicles 17:16–17 ('Who am I, O Lord God?'). In 1835 American composer William Walker united Newton's words with the pentatonic shape-note melody 'New Britain,' creating one of humanity's most beloved songs of redemption.",
            creationStoryEs = "Escrita en Olney, Inglaterra, para el Día de Año Nuevo de 1773 como sermón cantado de gratitud. En 1835 el compositor estadounidense William Walker unió estos versos con la melodía pentatónica «New Britain», creando uno de los himnos de redención más queridos de la humanidad.",
            yearAndPlace = "Lyrics 1773 (Olney, England) • Tune 'New Britain' 1835 (USA)",
            styleAndLiturgicalUseEn = "Pentatonic Gospel & Folk Chorale • Sung across Christian denominations for gratitude, comfort, healing, and renewal.",
            styleAndLiturgicalUseEs = "Coral Pentatónico y Gospel • Cantado en todas las tradiciones cristianas para gratitud, consuelo y renovación."
        ),
        "music_be_thou_my_vision" to SacredMusicCreatorDossier(
            creatorBioEn = "Ancient Irish poem 'Rop tú mo baile' traditionally attributed to the 6th-century blind Irish poet Saint Dallán Forgaill; translated into English by Mary Byrne (1905) and versified by Eleanor Hull (1912).",
            creatorBioEs = "Antiguo poema irlandés «Rop tú mo baile» atribuido tradicionalmente al poeta ciego del siglo VI San Dallán Forgaill; traducido al inglés por Mary Byrne (1905) y versificado por Eleanor Hull (1912).",
            creationStoryEn = "Paired in 1919 with the ancient Irish folk melody 'Slane'—named after the Hill of Slane in County Meath where Saint Patrick famously lit the forbidden Easter paschal fire in AD 433 to proclaim Christ as the Light of Ireland.",
            creationStoryEs = "Unido en 1919 a la antigua melodía tradicional irlandesa «Slane», llamada así por la colina de Slane donde San Patricio encendió el fuego pascual en el año 433 para anunciar a Cristo como Luz de Irlanda.",
            yearAndPlace = "Text c. 6th–8th c. (Ireland) • English versification 1912",
            styleAndLiturgicalUseEn = "Celtic Ballad Hymn (3/4 Irish Harp & Voice) • Beloved for morning consecration, guidance, and spiritual protection.",
            styleAndLiturgicalUseEs = "Himno Celta (arpa irlandesa y voz en 3/4) • Amado para la consagración matutina y guía espiritual."
        ),
        "music_joyful_joyful" to SacredMusicCreatorDossier(
            creatorBioEn = "Music by Ludwig van Beethoven (1770–1827), composed while profoundly deaf; English hymn lyrics written in 1907 by Presbyterian minister and poet Henry van Dyke (1852–1933).",
            creatorBioEs = "Música de Ludwig van Beethoven (1770–1827), compuesta estando completamente sordo; letra inglesa escrita en 1907 por el pastor y poeta Henry van Dyke (1852–1933).",
            creationStoryEn = "Beethoven premiered his 'Ode to Joy' finale of Symphony No. 9 in Vienna in 1824. Nearly a century later, Henry van Dyke was staying in the Berkshire Mountains of Massachusetts as guest preacher at Williams College; inspired by the autumn sunrise over the peaks, he laid the poem on the breakfast table saying it must be sung to Beethoven's Hymn to Joy.",
            creationStoryEs = "Beethoven estrenó el final «Himno a la Alegría» de su Novena Sinfonía en Viena en 1824. En 1907, Henry van Dyke, maravillado ante el amanecer en las montañas Berkshire de Massachusetts, escribió estos versos especialmente para la melodía de Beethoven.",
            yearAndPlace = "Music 1824 (Vienna) • Lyrics 1907 (Massachusetts, USA)",
            styleAndLiturgicalUseEn = "Symphonic Choral Hymn • Sung at Easter, Thanksgiving, joyful worship, and celebrations of creation.",
            styleAndLiturgicalUseEs = "Himno Coral Sinfónico • Cantado en Pascua, Acción de Gracias y celebraciones gozosas de la creación."
        ),
        "music_holy_god_we_praise" to SacredMusicCreatorDossier(
            creatorBioEn = "German paraphrase ('Großer Gott, wir loben dich') written in 1771 by Catholic priest Ignaz Franz (1719–1790), based on the 4th-century Te Deum; translated to English in 1858 by Fr. Clarence Walworth.",
            creatorBioEs = "Paráfrasis alemana («Großer Gott, wir loben dich») escrita en 1771 por el sacerdote católico Ignaz Franz sobre el antiguo Te Deum del siglo IV; traducida al inglés en 1858 por el P. Clarence Walworth.",
            creationStoryEn = "Set to the stately 1774 Vienna Catholic hymnal melody 'Grosser Gott,' this soaring hymn unites Catholic, Lutheran, and ecumenical congregations around the globe in echoing the eternal song of Cherubim and Seraphim.",
            creationStoryEs = "Unido a la solemne melodía del himnario católico de Viena de 1774, este himno une a comunidades católicas y cristianas de todo el mundo en el canto eterno de Querubines y Serafines.",
            yearAndPlace = "1771–1774 • Silesia & Vienna, Austria",
            styleAndLiturgicalUseEn = "Festal Processional Chorale (Organ & Brass) • Sung at Te Deum thanksgivings, Benediction, and cathedral solemnities.",
            styleAndLiturgicalUseEs = "Coral Festivo Procesional (órgano y metales) • Cantado en acciones de gracias, Bendición y grandes solemnidades."
        ),
        "music_jesu_joy" to SacredMusicCreatorDossier(
            creatorBioEn = "Johann Sebastian Bach (1685–1750), Kantor of St. Thomas Church in Leipzig who signed his manuscripts 'Soli Deo Gloria' (To God Alone Be Glory); chorale text by Martin Jahn (1661).",
            creatorBioEs = "Johann Sebastian Bach (1685–1750), cantor de Santo Tomás en Leipzig quien firmaba sus partituras «Soli Deo Gloria»; texto coral de Martin Jahn (1661).",
            creationStoryEn = "Composed in July 1723 for the Feast of the Visitation of Mary as the serene closing chorale of Cantata BWV 147 ('Herz und Mund und Tat und Leben'). Flowing triplet strings weave an unbroken river of peace around the simple devotional choir melody.",
            creationStoryEs = "Compuesto en julio de 1723 para la Fiesta de la Visitación de María como coral final de la Cantata BWV 147. Los tresillos fluidos de las cuerdas tejen un río de paz alrededor del canto coral.",
            yearAndPlace = "July 2, 1723 • Leipzig, Germany",
            styleAndLiturgicalUseEn = "Baroque Orchestral Chorale (Oboe, Strings & Choir) • Beloved for Marian feasts, weddings, and contemplative reflection.",
            styleAndLiturgicalUseEs = "Coral Orquestal Barroco (oboe, cuerdas y coro) • Amado en fiestas marianas, bodas y oración contemplativa."
        ),
        "music_handel_messiah" to SacredMusicCreatorDossier(
            creatorBioEn = "George Frideric Handel (1685–1759), German-British Baroque master whose libretto for Messiah was compiled entirely from Scripture by Charles Jennens.",
            creatorBioEs = "Georg Friedrich Händel (1685–1759), maestro barroco germano-británico cuyo libreto de El Mesías fue compilado íntegramente con textos bíblicos por Charles Jennens.",
            creationStoryEn = "Handel composed the entire 260-page oratorio in an astonishing 24 days during August–September 1741 in London, weeping with emotion as he penned the Hallelujah Chorus ('I did think I did see all Heaven before me'). Its April 1742 premiere in Dublin was a charity concert that freed 142 people from debtors' prison!",
            creationStoryEs = "Händel compuso las 260 páginas del oratorio en apenas 24 días en 1741 en Londres, emocionado hasta las lágrimas al escribir el coro Aleluya. Su estreno en Dublín en abril de 1742 fue un concierto benéfico que liberó a 142 personas de la prisión por deudas.",
            yearAndPlace = "1741 (London) • Premiered April 13, 1742 (Dublin, Ireland)",
            styleAndLiturgicalUseEn = "Baroque Sacred Oratorio (Orchestra, Trumpets, Timpani & Chorus) • Performed worldwide at Christmas and Easter.",
            styleAndLiturgicalUseEs = "Oratorio Sacro Barroco (orquesta, trompetas y coro) • Interpretado en todo el mundo en Navidad y Pascua."
        ),
        "music_vivaldi_gloria" to SacredMusicCreatorDossier(
            creatorBioEn = "Father Antonio Vivaldi (1678–1741), ordained Catholic priest (known as 'The Red Priest') and master violinist who taught orphaned girls at the Ospedale della Pietà in Venice.",
            creatorBioEs = "Padre Antonio Vivaldi (1678–1741), sacerdote católico veneciano conocido como «El Cura Rojo» y maestro violinista que enseñó música a niñas huérfanas en el Ospedale della Pietà de Venecia.",
            creationStoryEn = "Written around 1715 specifically for the astonishing all-female orchestra and choir of the Venetian orphanage where Vivaldi served for decades. Rediscovered in Turin in the 1920s, its radiant D-major opening bursts with trumpet-like joy.",
            creationStoryEs = "Escrita hacia 1715 para la extraordinaria orquesta y coro femenino del orfanato veneciano donde sirvió durante décadas. Redescubierta en Turín en la década de 1920, brilla con alegría luminosa.",
            yearAndPlace = "c. 1715 • Venice, Italy",
            styleAndLiturgicalUseEn = "Venetian Baroque Choral Masterwork (RV 589) • Celebrated during Christmas, Easter, and festive liturgical concerts.",
            styleAndLiturgicalUseEs = "Obra Maestra Coral Barroca Veneciana (RV 589) • Celebrada en Navidad, Pascua y conciertos litúrgicos."
        ),
        "music_how_great_thou_art_hymn" to SacredMusicCreatorDossier(
            creatorBioEn = "Original Swedish poem 'O Store Gud' written in 1885 by pastor Carl Boberg (1859–1940); translated into English with added verses in 1949 by missionary Stuart K. Hine (1899–1989).",
            creatorBioEs = "Poema sueco original «O Store Gud» escrito en 1885 por el pastor Carl Boberg (1859–1940); traducido al inglés en 1949 por el misionero Stuart K. Hine.",
            creationStoryEn = "Walking home along the Swedish coast after a sudden summer thunderstorm gave way to sparkling calm, church bells, and birdsong in the oaks, Carl Boberg fell to his knees in awe and penned nine stanzas praising the Creator—later carried across Russia, Ukraine, and the whole world.",
            creationStoryEs = "Al regresar por la costa sueca tras una tormenta de verano que dio paso a una calma resplandeciente con campanas y canto de aves, Carl Boberg se arrodilló sobrecogido y escribió sus estrofas de alabanza al Creador.",
            yearAndPlace = "1885 (Mönsterås, Sweden) • English adaptation 1949",
            styleAndLiturgicalUseEn = "Swedish Folk Hymn Melody • Sung across every Christian tradition to marvel at God's creation and redeeming grace.",
            styleAndLiturgicalUseEs = "Melodía Folclórica Sueca • Cantada en todo el mundo cristiano para alabar la creación y la redención."
        ),
        "music_canticle_sun" to SacredMusicCreatorDossier(
            creatorBioEn = "Composed by Saint Francis of Assisi (1181–1226) in Umbrian Italian—considered the very first great poem written in the Italian vernacular.",
            creatorBioEs = "Compuesto por San Francisco de Asís (1181–1226) en italiano umbro, considerado el primer gran poema literario de la lengua italiana.",
            creationStoryEn = "Dictated in the spring of 1225 while Francis lay nearly blind and in severe pain inside a tiny reed hut beside San Damiano monastery. Rather than complaining, he sang out with joy welcoming Brother Sun, Sister Moon, Brother Wind, Sister Water, and Mother Earth—and later added a verse of forgiveness that reconciled the feuding Bishop and Mayor of Assisi!",
            creationStoryEs = "Dictado en la primavera de 1225 mientras Francisco yacía casi ciego en una pequeña choza junto a San Damián. En vez de quejarse, cantó al Hermano Sol, la Hermana Luna y la Madre Tierra, añadiendo luego la estrofa del perdón que reconcilió al obispo y al alcalde de Asís.",
            yearAndPlace = "1225 • San Damiano, Assisi, Italy",
            styleAndLiturgicalUseEn = "Franciscan Canticle of Creation • Celebrated on the Feast of St. Francis (Oct 4) and in creation-care prayer.",
            styleAndLiturgicalUseEs = "Cántico Franciscano de la Creación • Celebrado el 4 de octubre y en la oración por el cuidado de la casa común."
        ),
        "music_silent_night" to SacredMusicCreatorDossier(
            creatorBioEn = "Poem 'Stille Nacht' written in 1816 by young Austrian parish priest Fr. Joseph Mohr (1792–1848); gentle melody composed on Christmas Eve 1818 by village schoolmaster and organist Franz Xaver Gruber (1787–1863).",
            creatorBioEs = "Poema «Stille Nacht» escrito en 1816 por el joven sacerdote austríaco P. Joseph Mohr; melodía compuesta en la Nochebuena de 1818 por el maestro y organista Franz Xaver Gruber.",
            creationStoryEn = "On December 24, 1818 in Oberndorf near Salzburg, the church's pipe organ had been damaged by river flooding and cold. Fr. Mohr walked over to his friend Franz Gruber asking for a quiet melody playable on a single acoustic guitar for Midnight Mass—and within hours the two friends sang 'Silent Night' together by candlelight, gifting the world its most peaceful Christmas carol (and even inspiring the 1914 World War I Christmas Truce!).",
            creationStoryEs = "El 24 de diciembre de 1818 en Oberndorf, Austria, el órgano de la iglesia estaba averiado. El P. Mohr pidió a su amigo Franz Gruber una melodía sencilla para guitarra para la Misa de Gallo; horas después la cantaron juntos a la luz de las velas, regalando al mundo el villancico más pacífico de la historia.",
            yearAndPlace = "December 24, 1818 • Oberndorf bei Salzburg, Austria",
            styleAndLiturgicalUseEn = "6/8 Pastoral Lullaby (Guitar, Choir & Harp) • Inscribed on UNESCO Intangible Cultural Heritage; sung in 300+ languages at Christmas.",
            styleAndLiturgicalUseEs = "Nana Pastoral en 6/8 (guitarra, coro y arpa) • Patrimonio Cultural Inmaterial de la UNESCO; cantada en más de 300 idiomas."
        ),
        "music_adoro_te_devote" to SacredMusicCreatorDossier(
            creatorBioEn = "Composed by Saint Thomas Aquinas (1225–1274) as a deeply personal private prayer of Eucharistic adoration.",
            creatorBioEs = "Compuesto por Santo Tomás de Aquino (1225–1274) como oración personal íntima de adoración eucarística.",
            creationStoryEn = "Written in the 1260s and paired with a luminous 13th-century French Benedictine chant melody in Mode V (Lydian). Its tender poetic image of the 'loving pelican' feeding its young with its own life became one of the most beloved Eucharistic metaphors in Christian art.",
            creationStoryEs = "Escrito hacia 1264 y unido a una luminosa melodía benedictina francesa en Modo V (Lidio). Su tierna imagen del «pelícano piadoso» se convirtió en uno de los símbolos eucarísticos más amados del arte cristiano.",
            yearAndPlace = "c. 1264 • Italy & Solesmes Chant Tradition",
            styleAndLiturgicalUseEn = "Gregorian Mode V Eucharistic Hymn • Sung during Holy Hour, Communion meditation, and Corpus Christi.",
            styleAndLiturgicalUseEs = "Himno Eucarístico Gregoriano Modo V • Cantado en la Hora Santa, Comunión y Corpus Christi."
        ),
        "music_ubi_caritas" to SacredMusicCreatorDossier(
            creatorBioEn = "Attributed to Saint Paulinus of Aquileia (c. 726–802), Lombard scholar, poet, and Patriarch of Aquileia.",
            creatorBioEs = "Atribuido a San Paulino de Aquileia (c. 726–802), sabio, poeta y patriarca de Aquileia.",
            creationStoryEn = "Composed around AD 796 for a gathering of bishops and pilgrims to proclaim that 'where charity and love are, God is there.' Later set to iconic modern choral versions by Maurice Duruflé (1960), Ola Gjeilo, and the ecumenical Taizé Community in France.",
            creationStoryEs = "Compuesto hacia el año 796 para proclamar que «donde hay caridad y amor, allí está Dios». Más tarde recibió célebres versiones corales de Maurice Duruflé (1960), Ola Gjeilo y la comunidad ecuménica de Taizé.",
            yearAndPlace = "c. 796 • Aquileia, Northern Italy",
            styleAndLiturgicalUseEn = "Gregorian Mode VI Antiphon & Taizé Ostinato • Sung during the Washing of the Feet on Holy Thursday.",
            styleAndLiturgicalUseEs = "Antífona Gregoriana Modo VI y Canto de Taizé • Cantado en el Lavatorio de los Pies del Jueves Santo."
        ),
        "music_it_is_well" to SacredMusicCreatorDossier(
            creatorBioEn = "Words written by Chicago lawyer Horatio Spafford (1828–1888); steadfast chorale melody ('Ville du Havre') composed in 1876 by gospel singer-composer Philip Bliss (1838–1876).",
            creatorBioEs = "Letra escrita por el abogado de Chicago Horatio Spafford (1828–1888); música compuesta en 1876 por Philip Bliss.",
            creationStoryEn = "After losing his property in the 1871 Great Chicago Fire and tragically losing his four young daughters in the 1873 Atlantic shipwreck of the SS Ville du Havre, Spafford sailed across the exact spot in the ocean where his daughters perished. Looking out over the dark waves, he wrote 'When peace like a river attendeth my way... it is well with my soul'—an enduring testimony of unshakable trust amid grief.",
            creationStoryEs = "Tras perder sus bienes en el gran incendio de Chicago y sufrir la trágica pérdida de sus cuatro hijas en el naufragio del SS Ville du Havre en 1873, Spafford cruzó en barco el mismo punto del océano donde perecieron y escribió estas palabras inmortales de confianza en medio del dolor.",
            yearAndPlace = "November 1873 • Mid-Atlantic Ocean (Music 1876, USA)",
            styleAndLiturgicalUseEn = "Classic 4-Part Gospel Hymn • Sung for deep comfort, bereavement, courage in trials, and peace of soul.",
            styleAndLiturgicalUseEs = "Himno Clásico a Cuatro Voces • Cantado para consuelo profundo, esperanza en la prueba y paz del alma."
        ),
        "music_holy_holy_holy" to SacredMusicCreatorDossier(
            creatorBioEn = "Lyrics by Bishop Reginald Heber (1783–1826) of Calcutta; triumphant melody 'Nicaea' composed in 1861 by English parish organist Rev. John Bacchus Dykes (1823–1876).",
            creatorBioEs = "Letra del obispo Reginald Heber (1783–1826); melodía triunfal «Nicaea» compuesta en 1861 por el organista inglés Rev. John Bacchus Dykes.",
            creationStoryEn = "Written in rural Shropshire, England around 1820 specifically for Trinity Sunday, weaving Revelation 4's heavenly vision of the four living creatures and golden crowns cast before the glassy sea. Dykes named the tune 'Nicaea' in honor of the AD 325 First Council of Nicaea.",
            creationStoryEs = "Escrito en Inglaterra hacia 1820 para el Domingo de la Santísima Trinidad inspirándose en Apocalipsis 4. Dykes bautizó la melodía «Nicaea» en honor al Primer Concilio de Nicea del año 325.",
            yearAndPlace = "Lyrics c. 1820 (England) • Tune 'Nicaea' 1861 (Durham, England)",
            styleAndLiturgicalUseEn = "Majestic Trinitarian Processional Hymn • Sung on Trinity Sunday and morning worship worldwide.",
            styleAndLiturgicalUseEs = "Himno Procesional Trinitario • Cantado el Domingo de la Trinidad y en la alabanza matutina."
        ),
        "music_abide_with_me" to SacredMusicCreatorDossier(
            creatorBioEn = "Written by Scottish-born Anglican pastor Henry Francis Lyte (1793–1847); moving chordal tune 'Eventide' composed in 1861 by William Henry Monk (1823–1889).",
            creatorBioEs = "Escrito por el pastor anglicano Henry Francis Lyte (1793–1847); conmovedora melodía «Eventide» compuesta en 1861 por William Henry Monk.",
            creationStoryEn = "In September 1847, gravely ill with tuberculosis in Brixham, England, Lyte preached his farewell sermon to his fishing parish and walked along the sea at sunset, handing his family this prayer modeled on the Emmaus disciples' plea (Luke 24:29). William Monk composed the tune 'Eventide' in just ten minutes while grieving the loss of his young daughter.",
            creationStoryEs = "En septiembre de 1847, gravemente enfermo en Brixham, Inglaterra, Lyte predicó su último sermón y paseó junto al mar al atardecer escribiendo esta súplica inspirada en Emaús (Lucas 24,29). William Monk compuso la música en diez minutos en medio de su propio duelo.",
            yearAndPlace = "1847 (Devon, England) • Tune 'Eventide' 1861 (London)",
            styleAndLiturgicalUseEn = "Evening Prayer & Remembrance Chorale • Sung at Vespers, twilight prayer, and solemn memorials.",
            styleAndLiturgicalUseEs = "Coral de Oración Vespertina y Memoria • Cantado al atardecer, en Vísperas y ceremonias solemnes."
        ),
        "music_o_come_all_ye_faithful" to SacredMusicCreatorDossier(
            creatorBioEn = "Latin text 'Adeste Fideles' and melody written by English Catholic music copyist John Francis Wade (1711–1786) while living in exile in Douai, France; English translation by Fr. Frederick Oakeley (1841).",
            creatorBioEs = "Texto latino «Adeste Fideles» y melodía escritos por el copista musical católico inglés John Francis Wade (1711–1786) en Douai, Francia; traducido al inglés en 1841 por el P. Frederick Oakeley.",
            creationStoryEn = "First inscribed by hand in Wade's 1743–1751 calligraphic choir books for English Catholic seminarians in France, and soon adopted at the Portuguese Embassy Chapel in London (earning the melody nickname 'Portuguese Hymn'). Today its joyful invitation 'Come, let us adore Him!' resounds at Christmas Midnight Mass on every continent.",
            creationStoryEs = "Copiado a mano por Wade entre 1743 y 1751 para seminaristas católicos ingleses en Francia y popularizado en Londres. Hoy su invitación gozosa («¡Venid, adoremos!») resuena en la Misa de Gallo en todos los continentes.",
            yearAndPlace = "c. 1743 • Douai, France",
            styleAndLiturgicalUseEn = "Festive Christmas Processional Carol (Organ, Choir & Bells) • Traditional entrance hymn of Christmas Midnight Mass.",
            styleAndLiturgicalUseEs = "Villancico Procesional de Navidad (órgano, coro y campanas) • Himno tradicional de entrada en la Misa de Gallo."
        ),
        "music_st_patrick_breastplate" to SacredMusicCreatorDossier(
            creatorBioEn = "Ancient Irish Lorica prayer attributed to Saint Patrick (c. 385–461), Apostle of Ireland; versified in 1889 by Cecil Frances Alexander and set to two ancient Irish melodies ('St. Patrick' & 'Deirdre') by Sir Charles Villiers Stanford.",
            creatorBioEs = "Antigua oración irlandesa Lorica atribuida a San Patricio (c. 385–461), Apóstol de Irlanda; versificada en 1889 por Cecil Frances Alexander sobre melodías irlandesas antiguas.",
            creationStoryEn = "Tradition holds that Patrick chanted this prayer of divine protection as he and his companions walked toward King Lóegaire's court at Tara on Easter morning—praying 'Christ with me, Christ before me, Christ behind me, Christ in me.'",
            creationStoryEs = "La tradición cuenta que San Patricio entonó esta oración de protección divina camino a la corte del rey en Tara la mañana de Pascua: «Cristo conmigo, Cristo ante mí, Cristo detrás de mí, Cristo en mí».",
            yearAndPlace = "Text c. 5th–8th c. (Ireland) • Arrangement 1889–1902",
            styleAndLiturgicalUseEn = "Celtic Liturgical Hymn of Protection • Sung on St. Patrick's Day (March 17) and Trinity Sunday.",
            styleAndLiturgicalUseEs = "Himno Celta de Protección • Cantado el Día de San Patricio (17 de marzo) y el Domingo de la Trinidad."
        ),
        "music_cherubic_byzantine" to SacredMusicCreatorDossier(
            creatorBioEn = "Byzantine liturgical hymn ('Cheroubikon') introduced in AD 573 under Emperor Justin II in Constantinople; set across centuries in Byzantine chant and sublime Slavic harmonies by Dmitry Bortniansky, Pyotr Tchaikovsky, and Pavel Chesnokov.",
            creatorBioEs = "Himno litúrgico bizantino («Querúbico») introducido en el año 573 en Constantinopla; musicalizado durante siglos en canto bizantino y polifonía eslava por Bortniansky, Chaikovski y Chesnokov.",
            creationStoryEn = "Sung during the Great Entrance of the Divine Liturgy of Saint John Chrysostom, inviting the entire congregation to 'lay aside all earthly cares' as mystically representing the Cherubim welcoming the King of All.",
            creationStoryEs = "Cantado durante la Gran Entrada de la Divina Liturgia de San Juan Crisóstomo, invitando a la asamblea a «dejar a un lado toda preocupación terrenal» para acoger místicamente al Rey del universo.",
            yearAndPlace = "AD 573 • Hagia Sophia, Constantinople",
            styleAndLiturgicalUseEn = "Byzantine Octoechos Chant (with Ison drone) & Eastern Choral Polyphony • Heart of the Eastern Divine Liturgy.",
            styleAndLiturgicalUseEs = "Canto Bizantino con Ison y Polifonía Oriental • Corazón de la Divina Liturgia Oriental."
        ),
        "music_ethiopian_tewahedo_praise" to SacredMusicCreatorDossier(
            creatorBioEn = "Rooted in the sacred musical notation (Zema) invented in the 6th century by Saint Yared of Aksum (505–571), father of Ethiopian sacred music and hymnody.",
            creatorBioEs = "Arraigada en la notación musical sagrada (Zema) creada en el siglo VI por San Yared de Aksum (505–571), padre de la música sagrada etíope.",
            creationStoryEn = "Inspired by watching a caterpillar climb a tree seven times until it succeeded and by listening to three heavenly birds singing in Aksum, Saint Yared created three sacred musical modes—Ge'ez, Ezil, and Araray—accompanied by prayer staffs (mequamia), silver sistra (tsenatsil), and kebero drums.",
            creationStoryEs = "Inspirado por la perseverancia de una oruga y el canto de tres aves celestiales en Aksum, San Yared creó los tres modos sagrados —Ge'ez, Ezil y Araray— acompañados por sistros (tsenatsil) y tambores kebero.",
            yearAndPlace = "6th Century AD • Aksum, Ethiopia",
            styleAndLiturgicalUseEn = "Ge'ez Zema Liturgical Chant & Krar Lyre • Sung at Meskel, Timkat (Epiphany), and Sunday Qidase liturgy.",
            styleAndLiturgicalUseEs = "Canto Litúrgico Zema en Ge'ez y Lira Krar • Cantado en Meskel, Timkat (Epifanía) y la liturgia dominical."
        )
    )

    fun dossierForHymn(entry: PublicSacredMusicEntry): SacredMusicCreatorDossier {
        hymnDossiers[entry.id]?.let { return it }
        return SacredMusicCreatorDossier(
            creatorBioEn = "Creator & Heritage: ${entry.composerAndEra}. Preserved across centuries of Christian worship and shared through ${entry.publicAccessSource}.",
            creatorBioEs = "Creador y Herencia: ${entry.composerAndEra}. Preservada a lo largo de siglos de adoración cristiana y compartida a través de ${entry.publicAccessSource}.",
            creationStoryEn = "${entry.reflectionEn} This piece belongs to the enduring treasury of sacred song composed so believers—whether in grand cathedrals, rural chapels, or quiet family homes—could lift scripture and devotion on the wings of melody.",
            creationStoryEs = "${entry.reflectionEs} Esta obra forma parte del tesoro vivo de la música sagrada compuesta para que creyentes en catedrales, ermitas y hogares eleven la Palabra y la oración mediante la melodía.",
            yearAndPlace = entry.composerAndEra,
            styleAndLiturgicalUseEn = "${entry.categoryEn} • Includes instant offline instrumental playback paired with the full lyrical excerpt above.",
            styleAndLiturgicalUseEs = "${entry.categoryEs} • Incluye reproducción instrumental instantánea sin conexión acompañada del texto lírico."
        )
    }

    fun dossierForOfflineTrack(track: SacredMusicTrack, isEs: Boolean): String {
        return when (track) {
            SacredMusicTrack.AMAZING_GRACE_CHORALE -> if (isEs) {
                "Basada en la melodía pentatónica «New Britain» (1835) unida al poema de conversión de John Newton (Olney, 1773)."
            } else {
                "Based on the 1835 'New Britain' pentatonic melody paired with former sea captain John Newton's 1773 Olney hymn of grace."
            }
            SacredMusicTrack.BE_THOU_MY_VISION_HARP -> if (isEs) {
                "Arreglo para arpa de la antigua melodía irlandesa «Slane» unida al poema del siglo VI atribuido a San Dallán Forgaill."
            } else {
                "Harp arrangement of the ancient Irish 'Slane' melody paired with the 6th-century prayer attributed to St. Dallán Forgaill."
            }
            SacredMusicTrack.JOYFUL_ODE_CREATION -> if (isEs) {
                "Inspirada en el «Himno a la Alegría» de la Novena Sinfonía de Ludwig van Beethoven (Viena, 1824) y los versos de Henry van Dyke (1907)."
            } else {
                "Inspired by Ludwig van Beethoven's 1824 Ninth Symphony 'Ode to Joy' (Vienna) and Henry van Dyke's 1907 hymn of creation."
            }
            SacredMusicTrack.SILENT_NIGHT_LULLABY -> if (isEs) {
                "Nana pastoral compuesta por Franz Xaver Gruber sobre el poema del P. Joseph Mohr en la Nochebuena de 1818 en Oberndorf, Austria."
            } else {
                "Pastoral lullaby composed by Franz Xaver Gruber for Fr. Joseph Mohr's poem on Christmas Eve 1818 in Oberndorf, Austria."
            }
            SacredMusicTrack.GREGORIAN_VESPERS -> if (isEs) {
                "Canto modal dórico inspirado en la tradición monástica benedictina de Solesmes y los oficios vespertinos medievales."
            } else {
                "Dorian modal chant inspired by the medieval Benedictine monastic tradition of Solesmes and candlelight Vespers."
            }
            SacredMusicTrack.GUADALUPE_SERENADE -> if (isEs) {
                "Serenata cálida inspirada en las guitarras y cantos de Las Mañanitas al pie del cerro del Tepeyac en honor a la Virgen de Guadalupe."
            } else {
                "Warm acoustic serenade inspired by traditional Tepeyac guitars and Las Mañanitas honoring Our Lady of Guadalupe."
            }
            SacredMusicTrack.BYZANTINE_CHERUBIC -> if (isEs) {
                "Polifonía meditativa con bordón ison inspirada en el Himno Querúbico de Constantinopla (año 573)."
            } else {
                "Meditative ison-drone harmony inspired by the AD 573 Cherubic Hymn of Hagia Sophia in Constantinople."
            }
            SacredMusicTrack.ETHIOPIAN_KRAR_HYMN -> if (isEs) {
                "Melodía pentatónica para lira krar inspirada en los modos sagrados Zema de San Yared de Aksum (siglo VI)."
            } else {
                "Pentatonic krar lyre melody inspired by St. Yared of Aksum's 6th-century sacred Zema modes in Ethiopia."
            }
            else -> if (isEs) {
                "Composición sagrada original integrada en Sacred Light (100% sin conexión) — ${track.moodEs}."
            } else {
                "Original built-in offline sacred soundtrack crafted for Sacred Light — ${track.moodEn}."
            }
        }
    }
}
