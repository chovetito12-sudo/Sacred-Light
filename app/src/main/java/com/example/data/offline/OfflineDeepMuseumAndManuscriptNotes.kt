package com.example.data.offline

import com.example.data.museum.LiveMuseumArtwork
import com.example.data.museum.MuseumArtCategory

data class DeepCuratorialDossier(
    val historicalOriginEn: String,
    val historicalOriginEs: String,
    val craftAndMaterialsEn: String,
    val craftAndMaterialsEs: String,
    val sacredSymbolismEn: String,
    val sacredSymbolismEs: String,
    val provenanceAndLegacyEn: String,
    val provenanceAndLegacyEs: String
)

/**
 * Rich, multi-paragraph offline curatorial dossiers for the Sacred Art Museum,
 * all 18 Historical Illuminated Manuscripts & Ancient Codices, and World Bible Traditions.
 * Works 100% offline from installation so every museum item and manuscript has deep,
 * museum-catalog quality commentary rather than brief one-line notes.
 */
object OfflineDeepMuseumAndManuscriptNotes {

    private val manuscriptDossiers: Map<String, DeepCuratorialDossier> = mapOf(
        "ms_book_of_kells" to DeepCuratorialDossier(
            historicalOriginEn = "Crafted around AD 800 by Columban monastic scribes on the remote Scottish island of Iona before being carried across the Irish Sea to the Abbey of Kells in County Meath to protect it from Viking raids. The codex preserves the four Gospels of Matthew, Mark, Luke, and John in St. Jerome's Latin Vulgate text, preceded by Eusebian canon tables and prefatory summaries.",
            historicalOriginEs = "Elaborado hacia el año 800 d. C. por monjes escribas columbanos en la remota isla escocesa de Iona antes de ser trasladado al monasterio de Kells en Irlanda para resguardarlo de las incursiones vikingas. El códice conserva los cuatro Evangelios de Mateo, Marcos, Lucas y Juan según la Vulgata latina de San Jerónimo, precedidos por tablas canónicas de Eusebio.",
            craftAndMaterialsEn = "Written in stately Insular majuscule calligraphy across 340 surviving calfskin vellum folios (requiring roughly 185 calves). Scribes ground rare pigments from across the known world: lapis lazuli blue from Afghanistan, orpiment yellow from the Mediterranean, verdigris copper green, kermes crimson, and iron-gall ink made from oak galls.",
            craftAndMaterialsEs = "Escrito en majestuosa caligrafía mayúscula insular sobre 340 folios de vitela de ternero conservados. Los monjes molieron pigmentos traídos de todo el mundo antiguo: azul lapislázuli de Afganistán, amarillo oropimente del Mediterráneo, verde cobre, carmesí de quermes y tinta ferrogálica de agallas de roble.",
            sacredSymbolismEn = "Its crown jewel, Folio 34r (the Chi-Rho page, XPI—the first Greek letters of Christ), weaves microscopic spirals, Celtic knots, angels, peacocks (symbols of Christ's incorruptibility), and even playful cats and mice guarding the Eucharistic host—proclaiming that all of creation rejoices at the Incarnation.",
            sacredSymbolismEs = "Su joya suprema, el Folio 34r (el monograma Chi-Rho, XPI, iniciales griegas de Cristo), entreteje espirales microscópicas, nudos celtas, ángeles, pavos reales (símbolo de la inmortalidad de Cristo) e incluso pequeños animales que proclaman el gozo de toda la creación ante la Encarnación.",
            provenanceAndLegacyEn = "Housed since 1661 in the Old Library of Trinity College Dublin, Ireland, where it is inscribed on UNESCO's Memory of the World Register. Scholars still marvel under magnification at spiral strokes less than a millimeter wide drawn solely by candlelight and quill.",
            provenanceAndLegacyEs = "Custodiado desde 1661 en la Antigua Biblioteca del Trinity College de Dublín, Irlanda, e inscrito en el Registro de la Memoria del Mundo de la UNESCO. Los expertos aún se asombran de sus trazos microscópicos dibujados a pulso bajo la luz de las velas."
        ),
        "ms_gutenberg_bible" to DeepCuratorialDossier(
            historicalOriginEn = "Printed between 1450 and 1455 in Mainz, Germany, by Johannes Gutenberg, Johann Fust, and Peter Schöffer. Known as the 42-Line Bible (B42), it was the first major book produced in Europe using movable metal type, launching the printing revolution that placed Sacred Scripture within reach of parishes and families worldwide.",
            historicalOriginEs = "Impresa entre 1450 y 1455 en Maguncia, Alemania, por Johannes Gutenberg, Johann Fust y Peter Schöffer. Conocida como la Biblia de 42 líneas (B42), fue el primer gran libro impreso en Europa con tipos móviles metálicos, abriendo el acceso universal a las Sagradas Escrituras.",
            craftAndMaterialsEn = "Gutenberg cast an alloy of lead, tin, and antimony into 290 distinct Gothic Textura characters so printed lines matched the organic beauty of hand-copied choir Bibles. Around 180 copies were printed—about 135 on heavy Italian rag paper and 45 on fine calfskin vellum—using dense oil-based lampblack ink, with rubricators later painting glowing initials and floral borders by hand.",
            craftAndMaterialsEs = "Gutenberg fundió una aleación de plomo, estaño y antimonio en 290 caracteres góticos textura para imitar la belleza de los códices manuscritos. Se imprimieron unos 180 ejemplares —135 en papel de trapo italiano y 45 en vitela— con tinta oleosa intensa, y luego miniaturistas pintaron a mano las letras capitales y cenefas florales.",
            sacredSymbolismEn = "Every opening balances twin 42-line columns framed by wide meditative margins meant for chanting in monastic refectories and cathedral choirs. Hand-painted red rubrics, lapis blues, and burnished gold leaf turn each printed sheet into an individual work of liturgical devotion.",
            sacredSymbolismEs = "Cada página equilibra dos columnas de 42 líneas enmarcadas por amplios márgenes para la lectura cantada en monasterios y catedrales. Las rúbricas rojas y los dorados pintados a mano convierten cada ejemplar impreso en una obra única de devoción.",
            provenanceAndLegacyEn = "Only 49 copies (21 complete) survive worldwide in collections including the Library of Congress, British Library, Vatican Library, and Gutenberg Museum in Mainz. Each surviving volume testifies to the moment faith and craftsmanship transformed human literacy forever.",
            provenanceAndLegacyEs = "Solo sobreviven 49 ejemplares (21 completos) en bibliotecas como la Biblioteca del Congreso, la Biblioteca Británica, el Vaticano y el Museo Gutenberg de Maguncia, testimoniando cómo la fe y el ingenio transformaron la historia de la lectura."
        ),
        "ms_lindisfarne_gospels" to DeepCuratorialDossier(
            historicalOriginEn = "Illuminated around AD 715–720 on Holy Island (Lindisfarne) off the northeast coast of England by a single extraordinarily gifted monk named Eadfrith, Bishop of Lindisfarne, in honor of God and Saint Cuthbert. Around AD 970, a priest named Aldred added word-for-word Old English translations between the Latin lines—the oldest surviving English translation of the Gospels.",
            historicalOriginEs = "Iluminados hacia los años 715–720 en la Isla Santa de Lindisfarne, Inglaterra, por el obispo y monje Eadfrith en honor de Dios y San Cutberto. Hacia el año 970, el sacerdote Aldred añadió glosas interlineales en inglés antiguo, constituyendo la traducción más antigua conservada de los Evangelios al inglés.",
            craftAndMaterialsEn = "Composed of 258 thick vellum folios combining Mediterranean portraits of the four Evangelists with dazzling Anglo-Saxon goldsmith interlace and Celtic spirals. Micro-analysis revealed 90+ distinct shades derived from local plants, woad, chalk, imported lapis, and mineral pigments—remarkably using almost no actual gold leaf yet achieving luminous radiance through pure color harmony.",
            craftAndMaterialsEs = "Compuesto por 258 folios de vitela que combinan retratos mediterráneos de los cuatro Evangelistas con entrelazados anglosajones y espirales celtas. El análisis microscópico reveló más de 90 tonalidades creadas con plantas locales y minerales sin apenas emplear pan de oro.",
            sacredSymbolismEn = "Five full-page 'carpet pages' woven with geometric crosses and interlacing seabirds symbolize the harmony of heaven and earth. Each Gospel opens with a majestic portrait of Matthew, Mark, Luke, or John accompanied by his winged angelic symbol.",
            sacredSymbolismEs = "Cinco páginas tapiz tejidas con cruces geométricas y aves marinas entrelazadas simbolizan la armonía del cielo y la tierra. Cada Evangelio se abre con un retrato solemne de su Evangelista acompañado por su símbolo alado.",
            provenanceAndLegacyEn = "Miraculously survived Viking sackings and a legendary fall into the Irish Sea before reaching Durham Cathedral and later the British Library in London (Cotton MS Nero D IV), where it remains an unmatched jewel of early Christian heritage.",
            provenanceAndLegacyEs = "Sobrevivió a ataques vikingos y a una caída en el mar de Irlanda antes de llegar a la Catedral de Durham y hoy a la Biblioteca Británica de Londres (Cotton MS Nero D IV)."
        ),
        "ms_codex_sinaiticus" to DeepCuratorialDossier(
            historicalOriginEn = "Copied in the mid-4th century (c. AD 330–360) in Alexandria or Caesarea during the generation following Emperor Constantine's legalization of Christianity. Preserved for over fifteen centuries in the arid mountain air of Saint Catherine's Monastery at the foot of Mount Sinai, Egypt.",
            historicalOriginEs = "Copiado a mediados del siglo IV (c. 330–360 d. C.) en Alejandría o Cesarea, conservado durante más de quince siglos en el aire seco del Monasterio de Santa Catalina al pie del Monte Sinaí, Egipto.",
            craftAndMaterialsEn = "Originally over 730 huge parchment leaves made from the skins of approximately 360 antelopes or calves. Three or four master scribes copied the entire Greek New Testament and Greek Septuagint Old Testament in crisp Alexandrian uncial capitals arranged in four narrow columns per page—creating an eight-column visual echo of an ancient open scroll.",
            craftAndMaterialsEs = "Originalmente contaba con más de 730 grandes hojas de pergamino preparadas con pieles finas. Tres o cuatro escribas maestros copiaron el Nuevo Testamento griego completo y la Septuaginta en escritura uncial alejandrina a cuatro columnas por página, evocando un rollo antiguo abierto.",
            sacredSymbolismEn = "It is the oldest complete surviving copy of the Christian New Testament in the world, also preserving early Christian witnesses such as the Epistle of Barnabas and the Shepherd of Hermas. Marginal Eusebian numbers let 4th-century readers cross-reference parallel Gospel passages instantly.",
            sacredSymbolismEs = "Es la copia completa más antigua que existe del Nuevo Testamento cristiano en todo el mundo, e incluye además la Epístola de Bernabé y el Pastor de Hermas, junto con tablas marginales de concordancia evangélica.",
            provenanceAndLegacyEn = "Today its surviving 400+ leaves are reunited digitally across the British Library, Leipzig University Library, the National Library of Russia, and Saint Catherine's Monastery—forming one of the foundational pillars of modern biblical scholarship.",
            provenanceAndLegacyEs = "Hoy sus más de 400 folios conservados están reunidos digitalmente entre la Biblioteca Británica, Leipzig, San Petersburgo y el Monasterio de Santa Catalina, siendo pilar fundamental de los estudios bíblicos."
        ),
        "ms_codex_vaticanus" to DeepCuratorialDossier(
            historicalOriginEn = "Produced in the early 4th century (c. AD 300–325), likely in Alexandria, Egypt, making Codex Vaticanus (Vat. gr. 1209) one of the two oldest nearly complete Greek Bibles on Earth. Cataloged in the Vatican Apostolic Library inventory since at least 1475.",
            historicalOriginEs = "Producido a comienzos del siglo IV (c. 300–325 d. C.), probablemente en Alejandría, Egipto, lo que convierte al Códice Vaticano (Vat. gr. 1209) en una de las dos Biblias griegas más antiguas del planeta. Figura en la Biblioteca Apostólica Vaticana al menos desde 1475.",
            craftAndMaterialsEn = "Written on extraordinarily thin, silky parchment in continuous scriptio continua Greek uncials arranged in three balanced columns per page (two in poetic books). Its minimalist beauty relies purely on proportion, parchment translucency, and immaculate geometric lettering.",
            craftAndMaterialsEs = "Escrito sobre pergamino extraordinariamente fino y sedoso en mayúsculas griegas unciales dispuestas en tres columnas equilibradas por página (dos en los libros poéticos). Su belleza sobria reside en la pureza de sus proporciones y trazos.",
            sacredSymbolismEn = "Contains almost the entire Greek Old Testament (including the Deuterocanonical books such as Wisdom, Sirach, Tobit, and Judith) and the New Testament through Hebrews 9:14, distinguished by distinctive double-dot 'umlaut' markers noting ancient textual observations.",
            sacredSymbolismEs = "Contiene casi todo el Antiguo Testamento griego (incluidos los libros deuterocanónicos como Sabiduría, Eclesiástico, Tobías y Judit) y el Nuevo Testamento hasta Hebreos 9,14.",
            provenanceAndLegacyEn = "Preserved in the climate-controlled vaults of the Biblioteca Apostolica Vaticana in Rome and fully digitized for scholars and believers around the globe as a living witness to the early Church's reverence for Scripture.",
            provenanceAndLegacyEs = "Custodiado en las bóvedas climatizadas de la Biblioteca Apostólica Vaticana en Roma y digitalizado para el mundo entero como testimonio vivo de la reverencia de la Iglesia primitiva por la Palabra de Dios."
        ),
        "ms_dead_sea_scrolls" to DeepCuratorialDossier(
            historicalOriginEn = "Discovered starting in 1946–1947 by young Bedouin shepherds inside limestone caves at Qumran overlooking the northwestern shore of the Dead Sea. Written between the 3rd century BC and AD 68, these scrolls predate previously known Hebrew Bible manuscripts by nearly a thousand years.",
            historicalOriginEs = "Descubiertos a partir de 1946–1947 por jóvenes pastores beduinos en las cuevas de piedra caliza de Qumrán junto al Mar Muerto. Escritos entre el siglo III a. C. y el año 68 d. C., anteceden en casi mil años a los manuscritos hebreos medievales conocidos hasta entonces.",
            craftAndMaterialsEn = "Inscribed primarily with carbon-black ink using reed pens on prepared leather parchment and papyrus sheets stitched together into scrolls—plus the famous Copper Scroll hammered onto metal sheets. Sealed inside tall clay jars that shielded them in bone-dry desert darkness for two millennia.",
            craftAndMaterialsEs = "Escritos con tinta de carbón y cálamos sobre rollos de cuero y papiro cosidos entre sí —además del célebre Rollo de Cobre— y sellados en tinajas de barro que los preservaron en la sequedad del desierto durante dos milenios.",
            sacredSymbolismEn = "The Great Isaiah Scroll (1QIsaa), measuring 7.34 meters long with all 66 chapters intact, confirmed with astonishing fidelity the prophecies of the Suffering Servant (Isaiah 53) and the Prince of Peace (Isaiah 9) copied centuries before Christ's birth.",
            sacredSymbolismEs = "El Gran Rollo de Isaías (1QIsaa), de 7,34 metros de longitud con los 66 capítulos íntegros, confirmó con fidelidad asombrosa las profecías del Siervo Sufriente (Isaías 53) y del Príncipe de la Paz (Isaías 9) siglos antes del nacimiento de Cristo.",
            provenanceAndLegacyEn = "Preserved in the Shrine of the Book at the Israel Museum in Jerusalem and the Jordan Museum in Amman, giving humanity an extraordinary bridge directly back to the scriptural world of Jesus and the Apostles.",
            provenanceAndLegacyEs = "Conservados en el Santuario del Libro del Museo de Israel en Jerusalén y el Museo de Jordania en Amán, ofreciendo a la humanidad un puente directo hacia el mundo bíblico de Jesús y los Apóstoles."
        ),
        "ms_tres_riches_heures" to DeepCuratorialDossier(
            historicalOriginEn = "Commissioned around 1412 by Jean, Duke of Berry, and illuminated by the legendary Limbourg brothers (Paul, Herman, and Jean) from Nijmegen, later completed by Barthélemy d'Eyck and Jean Colombe. It is the supreme pinnacle of Gothic Book of Hours illumination.",
            historicalOriginEs = "Encargado hacia 1412 por Juan, Duque de Berry, e iluminado por los célebres hermanos Limbourg (Paul, Herman y Jean), y completado posteriormente por Barthélemy d'Eyck y Jean Colombe. Es la cumbre absoluta de los Libros de Horas góticos.",
            craftAndMaterialsEn = "Painted on 206 leaves of silky vellum using crushed Afghan lapis lazuli ultramarine, real hammered gold leaf, malachite, and vermilion. Its 131 miniatures include the famed twelve Calendar pages blending seasonal farm harvests, royal castles, and zodiacal heavens.",
            craftAndMaterialsEs = "Pintado sobre 206 hojas de vitela finísima con ultramar de lapislázuli afgano, pan de oro bruñido, malaquita y bermellón. Sus 131 miniaturas incluyen las célebres doce escenas del Calendario con cosechas, castillos y cielos estrellados.",
            sacredSymbolismEn = "Designed as a personal daily sanctuary of prayer—containing the Hours of the Virgin, Penitential Psalms, Litany of the Saints, and Office of the Dead—showing that every month, season, and task on Earth unfolds beneath God's providence.",
            sacredSymbolismEs = "Concebido como un santuario diario de oración personal —con las Horas de la Virgen, Salmos Penitenciales y Letanía de los Santos— mostrando que cada estación y trabajo humano transcurre bajo la providencia divina.",
            provenanceAndLegacyEn = "Safeguarded at the Musée Condé in the Château de Chantilly, France, where its fragile pigments are kept in dim archival vaults and shared with the world through high-resolution facsimiles.",
            provenanceAndLegacyEs = "Resguardado en el Museo Condé del Castillo de Chantilly, Francia, donde sus pigmentos históricos se preservan en cámaras protegidas y se comparten con el mundo en facsímiles de alta resolución."
        ),
        "ms_garima_gospels_ethiopian" to DeepCuratorialDossier(
            historicalOriginEn = "Radiocarbon-dated to between AD 330 and 650, the Abba Garima Gospels of Tigray, Ethiopia, are the world's oldest surviving complete illustrated Christian manuscripts—named after Abba Garima, one of the Nine Saints who traveled from Syria to Ethiopia in AD 494.",
            historicalOriginEs = "Datados por radiocarbono entre los años 330 y 650 d. C., los Evangelios de Abba Garima en Tigray, Etiopía, son los manuscritos cristianos ilustrados completos más antiguos del mundo, vinculados a Abba Garima, uno de los Nueve Santos.",
            craftAndMaterialsEn = "Written in classical Ge'ez (ancient Ethiopic script) on thick goatskin parchment and bound in ornate hammered copper and wooden covers. Vibrant mineral earth reds, ochres, and turquoise blues depict canon tables, Evangelist portraits, and the Temple of Jerusalem.",
            craftAndMaterialsEs = "Escritos en ge'ez clásico (escritura etíope antigua) sobre pergamino de piel de cabra y encuadernados en cobre repujado y madera. Sus rojos minerales, ocres y turquesas ilustran tablas canónicas y retratos de los Evangelistas.",
            sacredSymbolismEn = "Stand as radiant proof of Africa's deep apostolic Christian roots—dating back to the Ethiopian official baptized by Philip in Acts 8 and the 4th-century Christian Kingdom of Aksum.",
            sacredSymbolismEs = "Constituyen un testimonio luminoso de las raíces apostólicas del cristianismo africano, remontándose al oficial etíope bautizado por Felipe en Hechos 8 y al Reino cristiano de Aksum.",
            provenanceAndLegacyEn = "Carefully guarded for over 1,500 years by monks at Abba Garima Monastery near Adwa, Ethiopia, and conserved with the Ethiopian Heritage Fund so their ancient pages remain vibrant for future generations.",
            provenanceAndLegacyEs = "Custodiados durante más de 1.500 años por los monjes del Monasterio de Abba Garima en Etiopía y conservados cuidadosamente para las generaciones futuras."
        ),
        "ms_rabbula_gospels_aramaic" to DeepCuratorialDossier(
            historicalOriginEn = "Completed in AD 586 by the scribe Rabbula at the Monastery of Saint John of Zagba in northern Mesopotamia (modern Syria). Written in classical Syriac—a direct literary dialect of the Aramaic language spoken by Jesus, Mary, and the Apostles.",
            historicalOriginEs = "Completados en el año 586 d. C. por el escriba Rábula en el Monasterio de San Juan de Zagba, en la antigua Siria. Escritos en siríaco clásico, dialecto directo del arameo hablado por Jesús, María y los Apóstoles.",
            craftAndMaterialsEn = "Contains 292 parchment folios framed by lush arcade canon tables decorated with pomegranates, gazelles, peacocks, and prophetic medallions painted in glowing Byzantine-Syriac tempera.",
            craftAndMaterialsEs = "Reúne 292 folios de pergamino enmarcados por arcadas de tablas canónicas adornadas con granadas, gacelas, pavos reales y medallones proféticos en témpera siríaco-bizantina.",
            sacredSymbolismEn = "Preserves the earliest surviving full-page illuminated miniatures of the Crucifixion, the Empty Tomb, the Ascension with Mary standing peacefully at the center of the Apostles, and the fiery descent of the Holy Spirit at Pentecost.",
            sacredSymbolismEs = "Conserva las miniaturas a página completa más antiguas que se conocen de la Crucifixión, el Sepulcro Vacío, la Ascensión con María en medio de los Apóstoles y Pentecostés.",
            provenanceAndLegacyEn = "Preserved for centuries in Lebanon before entering the Biblioteca Medicea Laurenziana in Florence, Italy (Cod. Plut. I, 56), uniting Eastern Aramaic liturgy with Western Renaissance preservation.",
            provenanceAndLegacyEs = "Conservados durante siglos en el Líbano antes de ingresar en la Biblioteca Medicea Laurenciana de Florencia, Italia (Cod. Plut. I, 56)."
        ),
        "ms_syriac_peshitta_aramaic" to DeepCuratorialDossier(
            historicalOriginEn = "The Peshitta ('Simple' or 'Clear' version) is the standard Bible of Syriac-Aramaic Christianity—translated directly from Hebrew in the 2nd century AD and unified in the New Testament by the 5th century. It preserves the sacred tongue closest to the spoken Aramaic of Nazareth and Galilee.",
            historicalOriginEs = "La Peshitta ('Versión Sencilla o Clara') es la Biblia tradicional del cristianismo siríaco-arameo, traducida desde el siglo II d. C., conservando la lengua más cercana al arameo hablado en Nazaret y Galilea.",
            craftAndMaterialsEn = "Copied in graceful Estrangela, Serto, and East Syriac calligraphic hands from right to left on durable parchment scrolls and codices across Edessa, Nisibis, Antioch, and Malabar (India).",
            craftAndMaterialsEs = "Copiada en elegante caligrafía estrangela y serto de derecha a izquierda sobre pergaminos en Edesa, Nísibis, Antioquía y Malabar (India).",
            sacredSymbolismEn = "Phrases such as 'Abba' (Father), 'Maranatha' (Come, Lord!), and 'Talitha koum' (Little girl, arise!) echo directly across its pages, letting readers hear the tender cadence of Jesus's own mother tongue.",
            sacredSymbolismEs = "Expresiones como «Abba» (Padre), «Maranatha» (¡Ven, Señor!) y «Talitha kum» (¡Niña, levántate!) resuenan directamente en sus folios, acercando al lector a la lengua materna de Jesús.",
            provenanceAndLegacyEn = "Revered continuously for over 1,800 years by Syriac Orthodox, Maronite, Chaldean, Assyrian, and Syro-Malabar churches from the Middle East to southern India.",
            provenanceAndLegacyEs = "Venerada ininterrumpidamente durante más de 1.800 años por las iglesias siríaca, maronita, caldea, asiria y siro-malabar desde Oriente Medio hasta el sur de la India."
        )
    )

    private val museumDossiers: Map<String, DeepCuratorialDossier> = mapOf(
        "relic_three_kings_cologne" to DeepCuratorialDossier(
            historicalOriginEn = "Created between 1181 and 1225 by the master Mosan goldsmith Nicholas of Verdun and his Cologne workshop to house the venerated relics of the Three Magi brought from Milan to Cologne in 1164 by Archbishop Rainald of Dassel.",
            historicalOriginEs = "Realizada entre 1181 y 1225 por el maestro orfebre Nicolás de Verdún y su taller de Colonia para custodiar las veneradas reliquias de los Tres Reyes Magos llevadas desde Milán a Colonia en 1164.",
            craftAndMaterialsEn = "Measuring over 2.2 meters long and 1.5 meters high, it is the largest golden reliquary in Western Europe—crafted from gilded silver, copper, filigree, over 1,000 precious gemstones, classical engraved cameos, and luminous champlevé enamels shaped like a three-aisled basilica.",
            craftAndMaterialsEs = "Con más de 2,2 metros de largo y 1,5 de alto, es el mayor relicario de oro de Europa occidental: plata dorada, cobre, filigrana, más de 1.000 gemas, camafeos antiguos y esmaltes en forma de basílica.",
            sacredSymbolismEn = "Seventy-four high-relief embossed figures depict Old Testament prophets below, the Twelve Apostles above, and at the front gable the Adoration of the Magi presenting gold, frankincense, and myrrh before the Christ Child and His Mother.",
            sacredSymbolismEs = "Setenta y cuatro figuras en alto relieve representan a los profetas del Antiguo Testamento abajo, a los doce Apóstoles arriba y, en el frente, la Adoración de los Reyes Magos ante el Niño Jesús y María.",
            provenanceAndLegacyEn = "Enshrined behind the high altar of Cologne Cathedral (which was built specifically as a towering Gothic stone reliquary to house this shrine), drawing millions of pilgrims across eight centuries.",
            provenanceAndLegacyEs = "Entronizada tras el altar mayor de la Catedral de Colonia —construida precisamente como un gran relicario gótico de piedra para albergarla—, atrayendo millones de peregrinos durante ocho siglos."
        ),
        "relic_shroud_turin" to DeepCuratorialDossier(
            historicalOriginEn = "A 4.4-by-1.1-meter herringbone-weave linen cloth bearing the faint, anatomically detailed front-and-back photographic-negative image of a scourged and crucified man. Documented continuously in Europe since Lirey, France (c. 1354) and transferred to Turin in 1578 by the House of Savoy.",
            historicalOriginEs = "Lienzo de lino en espiga de 4,4 por 1,1 metros que muestra la tenue imagen frontal y dorsal, con propiedades de negativo fotográfico, de un hombre flagelado y crucificado. Documentado continuamente desde Lirey, Francia (c. 1354) y trasladado a Turín en 1578.",
            craftAndMaterialsEn = "Hand-spun flax woven in a rare 3-to-1 herringbone twill pattern. In 1898 photographer Secondo Pia discovered that its photographic negative reveals astonishing three-dimensional facial serenity, crown-of-thorns wounds, spear-side mark, and wrist/foot nail marks—while 1978 STURP scientific testing found no brush-applied pigment responsible for the body image.",
            craftAndMaterialsEs = "Lino hilado a mano en tejido de espiga 3 a 1. En 1898 el fotógrafo Secondo Pia descubrió que su negativo revela un rostro sereno tridimensional y las huellas de la Pasión; los estudios científicos de 1978 confirmaron que la imagen corporal no fue pintada con pigmentos.",
            sacredSymbolismEn = "Whether contemplated as an authentic burial relic or as a profound meditative icon, the Church calls it a 'mirror of the Gospel'—inviting believers into silent awe before Christ's self-giving love on Good Friday and the quiet hope of Easter morning.",
            sacredSymbolismEs = "La Iglesia lo contempla como un «espejo del Evangelio», invitando al creyente al silencio reverente ante el amor entregado de Cristo en el Viernes Santo y la esperanza serena de la Pascua.",
            provenanceAndLegacyEn = "Safeguarded in an argon-filled climate-controlled reliquary inside the Cathedral of Saint John the Baptist in Turin, Italy, and displayed during rare solemn expositions for pilgrims from every nation.",
            provenanceAndLegacyEs = "Custodiado en la Catedral de San Juan Bautista en Turín, Italia, y expuesto en solemnes ostensiones extraordinarias ante peregrinos de todas las naciones."
        ),
        "relic_tilma_guadalupe" to DeepCuratorialDossier(
            historicalOriginEn = "In December 1531, on Tepeyac Hill north of Mexico City, Our Lady of Guadalupe appeared four times to the humble indigenous convert Saint Juan Diego Cuauhtlatoatzin. When he opened his coarse cloak (tilma) before Bishop Juan de Zumárraga to let winter Castilian roses cascade to the floor, the luminous image of the Virgin appeared imprinted upon the cloth.",
            historicalOriginEs = "En diciembre de 1531, en el cerro del Tepeyac, la Virgen de Guadalupe se apareció cuatro veces al humilde indígena San Juan Diego Cuauhtlatoatzin. Al desplegar su tilma ante el obispo fray Juan de Zumárraga dejando caer rosas de Castilla en pleno invierno, apareció impresa la luminosa imagen de María.",
            craftAndMaterialsEn = "Woven from rough agave (maguey) cactus fibers (ayate), a textile that ordinarily disintegrates within 20 to 30 years—yet has endured nearly five centuries without cracking or flaking, even surviving a 1791 nitric-acid spill and a 1921 bomb detonation placed directly beneath the frame.",
            craftAndMaterialsEs = "Tejida con fibras ásperas de maguey (ayate), material que suele desintegrarse en 20 o 30 años, pero que ha permanecido intacto casi cinco siglos sin cuartearse, sobreviviendo incluso a un derrame de ácido en 1791 y a una explosión en 1921.",
            sacredSymbolismEn = "Every detail speaks both Christian theology and indigenous Nahuatl symbolism: the turquoise-green mantle signifies royalty; the 46 stars align with the December 1531 winter solstice sky; the black maternity ribbon (cinturón) and four-petaled Nahui Ollin jasmine flower over her womb proclaim she carries the True God for Whom we live.",
            sacredSymbolismEs = "Cada rasgo une la fe cristiana con el simbolismo náhuatl: el manto turquesa denota realeza; las 46 estrellas reflejan el cielo del solsticio de 1531; el lazo negro de maternidad y la flor de cuatro pétalos Nahui Ollin sobre su vientre anuncian al Dios Verdadero por quien se vive.",
            provenanceAndLegacyEn = "Venerated above the main altar of the Basilica of Our Lady of Guadalupe in Mexico City—the most visited Christian pilgrimage sanctuary in the world—where millions gather beneath her tender words: 'Am I not here, I who am your Mother?'",
            provenanceAndLegacyEs = "Venerada en el altar mayor de la Basílica de Guadalupe en la Ciudad de México —el santuario mariano más visitado del mundo— bajo sus tiernas palabras: «¿No estoy yo aquí, que soy tu Madre?»."
        ),
        "statue_pieta_michelangelo" to DeepCuratorialDossier(
            historicalOriginEn = "Sculpted between 1498 and 1499 by a twenty-four-year-old Michelangelo Buonarroti on commission from French Cardinal Jean de Bilhères for Old St. Peter's Basilica. It is the only sculpture Michelangelo ever signed—carving his name gently across the sash over Mary's heart.",
            historicalOriginEs = "Esculpida entre 1498 y 1499 por un joven Miguel Ángel Buonarroti de apenas veinticuatro años por encargo del cardenal francés Jean de Bilhères para la antigua Basílica de San Pedro. Es la única escultura que Miguel Ángel firmó en su vida.",
            craftAndMaterialsEn = "Carved from a single flawless block of luminous Carrara marble selected personally by Michelangelo in the Tuscan quarries. The stone is polished to a translucent ivory glow so marble folds look softer than woven silk and human skin appears almost warm to the touch.",
            craftAndMaterialsEs = "Tallada en un solo bloque impecable de mármol blanco de Carrara elegido personalmente por el artista. El pulido alcanza tal luminosidad que los pliegues parecen seda viva y la anatomía transmite ternura real.",
            sacredSymbolismEn = "Michelangelo intentionally sculpted Mary with serene, ageless youth to signify her purity and grace. Her open left palm gently invites every beholder not into despair, but into compassionate acceptance and quiet hope in the Resurrection.",
            sacredSymbolismEs = "Miguel Ángel esculpió a María con juventud serena e imperecedera como signo de pureza y gracia. Su mano izquierda abierta invita a contemplar el sacrificio con compasión y esperanza en la Resurrección.",
            provenanceAndLegacyEn = "Displayed in the first chapel on the right inside Saint Peter's Basilica, Vatican City, protected behind crystal glass since 1972 and admired daily as the summit of Renaissance sacred sculpture.",
            provenanceAndLegacyEs = "Expuesta en la primera capilla a la derecha de la Basílica de San Pedro en el Vaticano, admirada cada día como cumbre universal de la escultura sacra del Renacimiento."
        ),
        "painting_last_supper_davinci" to DeepCuratorialDossier(
            historicalOriginEn = "Painted between 1495 and 1498 by Leonardo da Vinci on the north refectory wall of the Dominican Convent of Santa Maria delle Grazie in Milan under the patronage of Duke Ludovico Sforza.",
            historicalOriginEs = "Pintada entre 1495 y 1498 por Leonardo da Vinci sobre el muro norte del refectorio del convento dominico de Santa Maria delle Grazie en Milán, bajo el mecenazgo de Ludovico Sforza.",
            craftAndMaterialsEn = "Rather than using traditional fast-drying wet buon fresco, Leonardo experimented with tempera and oil over dry plaster (a secco) so he could revise subtle emotional expressions over months. Measuring 4.6 by 8.8 meters, its daring geometry extends the monks' real dining hall straight into the Upper Room.",
            craftAndMaterialsEs = "En lugar del fresco húmedo tradicional, Leonardo experimentó con témpera y óleo sobre yeso seco para perfeccionar cada expresión durante meses. Con 4,6 por 8,8 metros, prolonga visualmente el comedor de los frailes hacia el Cenáculo.",
            sacredSymbolismEn = "Every architectural perspective line converges precisely on Christ's calm brow. Grouped in four luminous triads, the Twelve Apostles react with astonishment, sorrow, and devotion to Christ's announcement—while Jesus's outstretched hands point toward the bread and chalice of the First Eucharist.",
            sacredSymbolismEs = "Todas las líneas de perspectiva convergen exactamente en el rostro sereno de Cristo. Agrupados en cuatro tríadas, los Apóstoles reaccionan con asombro y emoción mientras las manos de Jesús señalan el pan y el cáliz de la primera Eucaristía.",
            provenanceAndLegacyEn = "A UNESCO World Heritage masterpiece that miraculously survived a World War II bomb strike in 1943 thanks to sandbags stacked around the wall, and underwent a landmark 21-year conservation completed in 1999.",
            provenanceAndLegacyEs = "Patrimonio Mundial de la UNESCO que sobrevivió milagrosamente a un bombardeo en 1943 gracias a sacos de arena, y fue restaurada meticulosamente durante 21 años hasta 1999."
        ),
        "icon_rublev_trinity" to DeepCuratorialDossier(
            historicalOriginEn = "Painted around 1411–1425 by the Russian monk-iconographer Saint Andrei Rublev for the Trinity Lavra of Saint Sergius in Sergiyev Posad, honoring Saint Sergius of Radonezh's vision of unity and peace.",
            historicalOriginEs = "Pintado hacia 1411–1425 por el monje iconógrafo ruso San Andréi Rubliov para la Laura de la Trinidad de San Sergio, en honor a la visión de unidad y paz de San Sergio de Rádonezh.",
            craftAndMaterialsEn = "Egg tempera and gold leaf over gessoed limewood panel (141.5 × 114 cm). Rublev achieved extraordinary luminosity using finely ground azurite blue, warm ochre gold, emerald green, and cherry-purple hues that seem to radiate light from within.",
            craftAndMaterialsEs = "Témpera al huevo y pan de oro sobre tabla de tilo estucada (141,5 × 114 cm). Rubliov logró una luminosidad interior inolvidable con azul azurita, oro ocre, verde esmeralda y púrpura.",
            sacredSymbolismEn = "Depicts the three heavenly visitors welcomed by Abraham at the Oak of Mamre (Genesis 18) as a serene icon of the Holy Trinity—Father, Son, and Holy Spirit—seated in an eternal circle of love around a Eucharistic chalice, leaving the fourth side of the table open to invite the viewer into divine communion.",
            sacredSymbolismEs = "Representa a los tres visitantes celestiales recibidos por Abraham junto a la encina de Mambré (Génesis 18) como ícono de la Santísima Trinidad alrededor del cáliz eucarístico, dejando el cuarto lado de la mesa abierto para invitar al espectador a la comunión.",
            provenanceAndLegacyEn = "Celebrated across both Eastern and Western Christianity as the supreme icon of divine harmony and Trinitarian hospitality, inspiring generations of contemplatives, theologians, and artists.",
            provenanceAndLegacyEs = "Celebrado tanto en Oriente como en Occidente como el ícono supremo de la armonía trinitaria y la hospitalidad divina."
        )
    )

    /**
     * Returns a full multi-paragraph curatorial dossier for any of the 18 Historical Manuscripts.
     */
    fun manuscriptDossierFor(codex: HistoricalManuscriptCodex): DeepCuratorialDossier {
        manuscriptDossiers[codex.id]?.let { return it }
        return DeepCuratorialDossier(
            historicalOriginEn = "${codex.titleEn} (${codex.dateAndOriginEn}) represents a landmark chapter in the sacred transmission of the Bible. ${codex.summaryEn}",
            historicalOriginEs = "${codex.titleEs} (${codex.dateAndOriginEs}) representa un capítulo luminoso en la transmisión histórica de las Sagradas Escrituras. ${codex.summaryEs}",
            craftAndMaterialsEn = "Script & Illumination: ${codex.calligraphyStyleEn}. Master monastic scribes spent months preparing fine parchment or rag sheets, ruling straight margin lines with bone styluses, and hand-mixing mineral inks and burnished gold leaf so every letter honored the sacred Word.",
            craftAndMaterialsEs = "Caligrafía e Iluminación: ${codex.calligraphyStyleEs}. Los escribas monásticos dedicaban meses a preparar pergaminos finos, trazar líneas guía y moler tintas minerales y pan de oro para honrar cada letra de la Palabra sagrada.",
            sacredSymbolismEn = "Every illuminated initial, marginal concordant number, and colored rubric guided communities in chanting Scripture aloud during liturgy and quiet Lectio Divina meditation.",
            sacredSymbolismEs = "Cada letra capital iluminada, tabla marginal y rúbrica guiaba a las comunidades en el canto litúrgico de la Escritura y la meditación pausada de la Lectio Divina.",
            provenanceAndLegacyEn = "Preserved today at ${codex.libraryEn}. You can swipe through its real digitized folio pages 100% offline right here and zoom in up to 500% to admire the original hand-lettering.",
            provenanceAndLegacyEs = "Conservado actualmente en ${codex.libraryEs}. Puedes pasar sus folios originales digitalizados 100% sin conexión aquí mismo y acercar hasta 500% para contemplar cada trazo."
        )
    }

    /**
     * Returns a rich multi-paragraph museum-catalog curatorial note for ANY museum artwork
     * (covering all 75+ bundled offline works with bespoke essays for marquee treasures and
     * category-rich art-historical depth for every piece).
     */
    fun museumDossierFor(artwork: LiveMuseumArtwork): DeepCuratorialDossier {
        museumDossiers[artwork.id]?.let { return it }
        val (craftEn, craftEs, symEn, symEs) = when (artwork.category) {
            MuseumArtCategory.RELICS -> QuadStrings(
                "Crafted by master medieval and Renaissance goldsmiths using repoussé silver, gilded bronze, rock crystal viewing windows, cloisonné enamels, and precious stones designed to shelter sacred memory with dignity and light.",
                "Forjado por maestros orfebres medievales y renacentistas en plata repujada, bronce dorado, cristal de roca, esmaltes y piedras preciosas para resguardar con reverencia la memoria sagrada.",
                "In Christian heritage, a reliquary is never worshiped for its gold—it serves as a radiant frame reminding pilgrims that ordinary human lives and tangible moments in history can become vessels of God's enduring grace.",
                "En la tradición cristiana, un relicario nunca se adora por su oro: es un marco luminoso que recuerda a los peregrinos que la historia humana concreta puede convertirse en vaso de la gracia eterna de Dios."
            )
            MuseumArtCategory.STATUES -> QuadStrings(
                "Carved in fine marble, polychrome wood, or cast bronze with exquisite attention to drapery folds, posture, and compassionate expression so light plays gently across the figure throughout the hours of the day.",
                "Tallada en mármol fino, madera policromada o bronce fundido con atención extraordinaria a los pliegues, el gesto y la expresión compasiva para que la luz acaricie la figura a lo largo del día.",
                "Sacred sculpture invites embodied prayer—turning cold stone or bronze into a silent witness of courage, maternal tenderness, and heavenly peace that welcomes travelers and families.",
                "La escultura sagrada invita a la oración serena, transformando piedra o bronce en testigo silencioso de valentía, ternura maternal y paz celestial."
            )
            MuseumArtCategory.PAINTINGS -> QuadStrings(
                "Executed with layered oil glazes, egg tempera, or architectural fresco pigments carefully ground from lapis, ochre, umber, and vermilion—balancing dramatic chiaroscuro light with luminous focal clarity.",
                "Ejecutada con veladuras al óleo, témpera al huevo o pigmentos al fresco molidos de lapislázuli, ocre y bermellón, equilibrando claroscuro dramático y claridad luminosa.",
                "Classical Christian painters composed every gesture, gaze, and beam of light as a 'visual Gospel,' helping readers of every language and literacy level step directly inside the biblical scene.",
                "Los grandes pintores cristianos compusieron cada mirada, gesto y rayo de luz como un «Evangelio visual» que permite a personas de cualquier lengua adentrarse en la escena bíblica."
            )
            MuseumArtCategory.ICONS_GLASS -> QuadStrings(
                "Created either in luminous mouth-blown pot-metal stained glass bound in lead cames or in traditional egg tempera and hammered gold leaf on seasoned wood panels prepared with chalk gesso.",
                "Elaborada en vidrieras sopladas y emplomadas o en témpera tradicional al huevo y pan de oro bruñido sobre tabla preparada con estuco.",
                "Icons and stained glass act as 'windows into heaven'—rather than using harsh shadows, golden light radiates outward to draw the praying heart into quiet stillness and wonder.",
                "Los íconos y vitrales actúan como «ventanas hacia el cielo»: la luz dorada irradia suavemente para conducir el corazón orante hacia la calma y el asombro."
            )
            else -> QuadStrings(
                "Masterwork of sacred architecture and liturgical craftsmanship harmonizing carved limestone vaults, soaring arches, marble altars, and acoustic resonance crafted over generations of faithful artisans.",
                "Obra maestra de arquitectura sacra y artesanía litúrgica que armoniza bóvedas talladas, arcos elevados, altares de mármol y resonancia acústica edificada por generaciones de artesanos.",
                "Every stone arch, dome, and sanctuary lamp lifts the human gaze upward—teaching that beauty, proportion, and hospitable sacred space reflect the Creator's goodness.",
                "Cada arco de piedra, cúpula y lámpara del santuario eleva la mirada hacia lo alto, enseñando que la belleza y la armonía reflejan la bondad del Creador."
            )
        }
        return DeepCuratorialDossier(
            historicalOriginEn = "${artwork.title} (${artwork.artistAndDate}). ${artwork.mediumOrNotes}",
            historicalOriginEs = "${artwork.title} (${artwork.artistAndDate}). ${artwork.mediumOrNotes}",
            craftAndMaterialsEn = craftEn,
            craftAndMaterialsEs = craftEs,
            sacredSymbolismEn = symEn,
            sacredSymbolismEs = symEs,
            provenanceAndLegacyEn = "Collection & Sanctuary: ${artwork.institution}. Preserved offline inside Sacred Light's Museum Archive so you can pinch-to-zoom up to 500% and study every brushwork, stone carving, and sacred detail anytime without internet.",
            provenanceAndLegacyEs = "Colección y Santuario: ${artwork.institution}. Conservada sin conexión en el Museo de Sacred Light para que puedas acercar hasta 500% y estudiar cada pincelada, talla y detalle sagrado en cualquier momento."
        )
    }

    private data class QuadStrings(val a: String, val b: String, val c: String, val d: String)
}
