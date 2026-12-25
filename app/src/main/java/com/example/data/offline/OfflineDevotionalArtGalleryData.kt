package com.example.data.offline

import androidx.annotation.DrawableRes
import com.example.R

enum class DevotionalArtTheme(
    val labelEn: String,
    val labelEs: String,
    val subtitleEn: String,
    val subtitleEs: String
) {
    ALL("All Galleries", "Todas las Galerías", "Complete offline sacred collection", "Colección sagrada completa sin conexión"),
    HOLY_MOTHER_MARY("Holy Mother Mary", "Santa Madre María", "Apparitions, icons, Renaissance Madonnas & hidden gems", "Apariciones, íconos, Madonnas y joyas poco conocidas"),
    JESUS_CHRIST("Jesus Christ", "Jesucristo", "Gospels, Sacred Heart, Good Shepherd, Pantocrator & Passion", "Evangelios, Sagrado Corazón, Buen Pastor y Pantocrátor"),
    GOD_THE_FATHER("Our Father", "Dios Nuestro Padre", "Creation of the Cosmos, Ancient of Days & Holy Trinity", "Creación del Cosmos, Trinidad y Providencia del Padre"),
    THE_HOLY_SPIRIT("The Holy Spirit", "El Espíritu Santo", "Pentecost Dove, Stained Glass Sunbeams & Living Wind", "Paloma de Pentecostés, Vitrales de Luz y Espíritu Creador"),
    EARTH_AND_CREATION("God's Earth & Creation", "La Tierra y Creación", "Eden, St. Francis & Animals, Landscapes, Seas & Cosmos", "Edén, San Francisco y Animales, Bosques, Mares y Estrellas"),
    THE_SAINTS("The Saints", "Los Santos", "Apostles, Martyrs, Mystics, Patrons & Lesser-Known Icons", "Apóstoles, Mártires, Místicos, Patronos e Íconos Históricos")
}

data class DevotionalArtworkItem(
    val id: String,
    val theme: DevotionalArtTheme,
    val titleEn: String,
    val titleEs: String,
    val artistAndYear: String,
    val sourceOrMuseum: String,
    val isLesserKnown: Boolean,
    val descriptionEn: String,
    val descriptionEs: String,
    val assetUri: String? = null, // e.g., "file:///android_asset/offline_art/museum/..."
    @DrawableRes val fallbackDrawableRes: Int
)

/**
 * 100% Offline Sacred Devotional Art Galleries organized specifically for:
 * Holy Mother Mary • Jesus Christ • God Our Father • The Holy Spirit • God's Earth & Creation • The Saints
 * Combines world-famous masterworks and lesser-known historic icons, frescoes, stained glass, and drawings—
 * every single piece bundled offline with crisp thumbnails and tap-to-fullscreen!
 */
object OfflineDevotionalArtGalleryData {

    private fun m(file: String) = "file:///android_asset/offline_art/museum/$file"

    val allDevotionalArtworks: List<DevotionalArtworkItem> = listOf(
        // ==================== HOLY MOTHER MARY (12 works) ====================
        DevotionalArtworkItem(
            "dev_mary_star_sea", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Our Lady, Star of the Sea (Stella Maris)", "Nuestra Señora, Estrella del Mar",
            "Sacred Light Classical Oil Collection", "Offline Devotional Gallery", false,
            "Mary dressed in a star-spangled sapphire mantle holding a guiding star over dawn waters—honoring her role as gentle mother guiding sailors and families safely to Jesus.",
            "María vestida de manto azul estrellado guiando a las familias hacia Jesús.",
            null, R.drawable.img_art_mary_star_sea
        ),
        DevotionalArtworkItem(
            "dev_mary_guadalupe_tilma", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Our Lady of Guadalupe (Sacred Tilma of Tepeyac)", "Nuestra Señora de Guadalupe (Tilma Sagrada)",
            "1531 • Basilica of Guadalupe, Mexico City", "Wikimedia Public Domain • Offline", false,
            "The miraculous tilma woven of cactus fiber presented to St. Juan Diego in December 1531—showing Mary clothed with the sun, standing on the crescent moon, wearing the turquoise mantle of heaven.",
            "La milagrosa tilma de San Juan Diego en el Tepeyac (1531), símbolo de ternura y unidad.",
            m("relic_tilma_guadalupe.jpg"), R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        DevotionalArtworkItem(
            "dev_mary_perpetual_help", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Our Lady of Perpetual Help (Cretan Byzantine Icon)", "Nuestra Señora del Perpetuo Socorro (Ícono Bizantino)",
            "15th c. Cretan School • Church of St. Alphonsus, Rome", "Byzantine Icon Archive • Offline", false,
            "Gold-leaf icon where the Child Jesus grasps His Mother's hand while Archangels Michael and Gabriel show the instruments of His love; Mary's eyes gaze tenderly at the viewer.",
            "Ícono bizantino en oro donde el Niño Jesús sostiene la mano de María mientras los arcángeles lo acompañan.",
            m("icon_our_lady_perpetual_help.jpg"), R.drawable.img_avatar_mary_guadalupe_1798069984540
        ),
        DevotionalArtworkItem(
            "dev_mary_sistine_madonna", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "The Sistine Madonna", "La Madonna Sixtina",
            "Raphael Sanzio • 1512–1514", "Gemäldegalerie Alte Meister • Offline", false,
            "Raphael's radiant altar painting showing Mary stepping gently through parted clouds carrying the Christ Child to offer Him to the world.",
            "Obra maestra de Rafael mostrando a María acercando con dulzura al Niño Jesús al mundo.",
            m("paint_raphael_sistine_madonna.jpg"), R.drawable.img_classical_annunciation_1798037954451
        ),
        DevotionalArtworkItem(
            "dev_mary_fra_angelico_annunciation", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "The Annunciation Fresco of San Marco", "Fresco de la Anunciación de San Marcos",
            "Bl. Fra Angelico • c. 1442 • Florence", "Convent of San Marco • Offline", false,
            "Painted in a serene Dominican cloister, Bl. Fra Angelico depicts Mary's humble 'Fiat'—bowing with crossed arms as Archangel Gabriel greets her in a sunlit garden.",
            "Fresco pintado por el Beato Fra Angélico mostrando el humilde «Hágase» de María.",
            m("paint_fra_angelico_annunciation.jpg"), R.drawable.img_classical_annunciation_1798037954451
        ),
        DevotionalArtworkItem(
            "dev_mary_murillo_immaculate", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "The Immaculate Conception of Los Venerables", "La Inmaculada Concepción de los Venerables",
            "Bartolomé Esteban Murillo • 1678", "Museo del Prado • Offline", false,
            "Surrounded by golden light and joyful cherubs, Murillo's beloved Spanish masterpiece celebrates Mary's pure 'yes' to God from the first moment of her life.",
            "Obra cumbre de Murillo celebrando la pureza luminosa de María rodeada de ángeles.",
            m("paint_murillo_immaculate.jpg"), R.drawable.img_avatar_mary_lourdes_1798070007075
        ),
        DevotionalArtworkItem(
            "dev_mary_lourdes_grotto", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Our Lady of Lourdes at the Massabielle Grotto", "Nuestra Señora de Lourdes en la Gruta",
            "1858 Sanctuary Devotional Sculpture & Painting", "Lourdes Archive • Offline", false,
            "Mary in white with a sky-blue sash and golden roses upon her feet appearing to young St. Bernadette Soubirous beside the healing spring of Lourdes.",
            "María vestida de blanco con cinta azul apareciendo a Santa Bernardita junto a la fuente de sanación.",
            m("statue_our_lady_lourdes_grotto.jpg"), R.drawable.img_classical_lourdes_grotto_1798052167724
        ),
        DevotionalArtworkItem(
            "dev_mary_fatima_pilgrim", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Our Lady of Fátima (Cova da Iria)", "Nuestra Señora de Fátima",
            "José Ferreira Thedim • 1920 • Fátima, Portugal", "Sanctuary of Fátima • Offline", true,
            "Carved from Brazilian cedar according to Sister Lucia's memory, honoring Mary's urgent 1917 call to daily prayer, conversion of heart, and world peace.",
            "Talla histórica inspirada en las apariciones de 1917 llamando a la oración por la paz mundial.",
            m("statue_fatima_our_lady.jpg"), R.drawable.img_avatar_mary_lourdes_1798070007075
        ),
        DevotionalArtworkItem(
            "dev_mary_pieta_marble", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Pietà (Mother of Sorrows & Compassion)", "La Piedad (Madre de Compasión)",
            "Michelangelo Buonarroti • 1499 • St. Peter's Basilica", "Vatican Archive • Offline", false,
            "Carved from a single block of Carrara marble when Michelangelo was only 24—expressing quiet motherly love, dignity, and sorrow that heals every broken heart.",
            "Esculpida en mármol de Carrara por Miguel Ángel, símbolo de amor maternal y compasión infinita.",
            m("statue_michelangelo_pieta.jpg"), R.drawable.img_museum_marble_pieta_statue
        ),
        DevotionalArtworkItem(
            "dev_mary_guadalupe_roses", DevotionalArtTheme.HOLY_MOTHER_MARY,
            "Miracle of the Winter Castilian Roses", "Milagro de las Rosas de Castilla en Invierno",
            "Classical Mexican Devotional Painting", "Offline Sanctuary Collection", true,
            "St. Juan Diego gathering blooming Castilian roses atop frozen Tepeyac Hill in December—Mary's loving sign to the Bishop and to every humble person.",
            "San Juan Diego recogiendo rosas de Castilla en pleno diciembre sobre el cerro del Tepeyac.",
            null, R.drawable.img_classical_guadalupe_roses_1798052163654
        ),

        // ==================== JESUS CHRIST (14 works) ====================
        DevotionalArtworkItem(
            "dev_jesus_sacred_heart", DevotionalArtTheme.JESUS_CHRIST,
            "Sacred Heart of Jesus & the Good Shepherd", "Sagrado Corazón de Jesús y Buen Pastor",
            "Sacred Light Classical Oil Collection", "Offline Devotional Gallery", false,
            "Jesus radiating warm golden love from His Sacred Heart while cradling a lamb beside a glowing lantern—reminding us His love is patient, tender, and never abandons anyone.",
            "Jesús irradiando amor desde su Sagrado Corazón mientras abraza un cordero bajo luz de linterna.",
            null, R.drawable.img_art_jesus_sacred_heart
        ),
        DevotionalArtworkItem(
            "dev_jesus_pantocrator_sinai", DevotionalArtTheme.JESUS_CHRIST,
            "Christ Pantocrator of Mount Sinai (Oldest Encaustic Icon)", "Cristo Pantocrátor del Sinaí (Siglo VI)",
            "6th Century Encaustic on Wood • St. Catherine's Monastery", "Ancient Christian Icon • Offline", false,
            "One of the oldest surviving icons of Jesus in the world (c. 550 AD), masterfully showing His gentle mercy on one side and His divine majesty on the other.",
            "Uno de los íconos más antiguos de Jesús (s. VI), mostrando su misericordia y majestad divina.",
            m("icon_christ_pantocrator_sinai.jpg"), R.drawable.img_avatar_jesus_radiant_1798070008345
        ),
        DevotionalArtworkItem(
            "dev_jesus_last_supper", DevotionalArtTheme.JESUS_CHRIST,
            "The Last Supper (Il Cenacolo)", "La Última Cena",
            "Leonardo da Vinci • 1495–1498 • Santa Maria delle Grazie", "Milan Archive • Offline", false,
            "Jesus at the center of the table instituting the Eucharist and sharing His final evening meal with His twelve Apostles.",
            "Jesús en el centro de la mesa instituyendo la Eucaristía con sus doce Apóstoles.",
            m("paint_leonardo_last_supper.jpg"), R.drawable.img_classical_holy_mass_1798052168275
        ),
        DevotionalArtworkItem(
            "dev_jesus_transfiguration", DevotionalArtTheme.JESUS_CHRIST,
            "The Transfiguration on Mount Tabor", "La Transfiguración en el Monte Tabor",
            "Raphael Sanzio • 1516–1520 • Vatican Museums", "Vatican Pinacoteca • Offline", false,
            "Raphael's final masterpiece uniting the radiant glory of Christ shining between Moses and Elijah above with the compassionate healing of a suffering boy below.",
            "Obra final de Rafael mostrando la luz gloriosa de Cristo en el Tabor y su compasión por los que sufren.",
            m("art_raphael_transfiguration.jpg"), R.drawable.img_avatar_jesus_radiant_1798070008345
        ),
        DevotionalArtworkItem(
            "dev_jesus_supper_emmaus", DevotionalArtTheme.JESUS_CHRIST,
            "Supper at Emmaus (Breaking of the Bread)", "Cena de Emaús (Fracción del Pan)",
            "Caravaggio • 1601 • National Gallery, London", "Baroque Masterwork • Offline", false,
            "The exact moment the risen Jesus blesses and breaks bread, opening the astonished eyes of the two weary disciples on the road to Emmaus (Luke 24).",
            "El instante en que Jesús resucitado parte el pan y los discípulos lo reconocen llenos de asombro.",
            m("art_caravaggio_emmaus.jpg"), R.drawable.img_classical_holy_mass_1798052168275
        ),
        DevotionalArtworkItem(
            "dev_jesus_calming_storm", DevotionalArtTheme.JESUS_CHRIST,
            "Christ in the Storm on the Sea of Galilee", "Jesús Calma la Tormenta en Galilea",
            "Rembrandt van Rijn • 1633 • Classical Seascape", "Dutch Golden Age • Offline", false,
            "Amid towering waves and frightened fishermen, Jesus speaks 'Peace, be still!'—bringing calm to the sea and to anxious hearts.",
            "En medio de olas inmensas, Jesús dice «¡Paz, cálmate!» trayendo serenidad al mar y al corazón.",
            m("art_rembrandt_storm.jpg"), R.drawable.img_classical_calming_storm_1798037956329
        ),
        DevotionalArtworkItem(
            "dev_jesus_calling_matthew", DevotionalArtTheme.JESUS_CHRIST,
            "The Calling of Saint Matthew", "La Vocación de San Mateo",
            "Caravaggio • 1599–1600 • San Luigi dei Francesi, Rome", "Baroque Masterwork • Offline", false,
            "A dramatic shaft of sunlight accompanies Jesus' outstretched hand calling Matthew from his tax table into a new life of mercy and discipleship.",
            "Un rayo de luz acompaña la mano de Jesús llamando a Mateo a una vida nueva de amor y servicio.",
            m("paint_caravaggio_calling_matthew.jpg"), R.drawable.img_classical_good_shepherd_1798037955611
        ),
        DevotionalArtworkItem(
            "dev_jesus_san_damiano", DevotionalArtTheme.JESUS_CHRIST,
            "The San Damiano Cross (Which Spoke to St. Francis)", "Cruz de San Damián (Asís)",
            "12th c. Umbrian Master • Basilica of St. Clare, Assisi", "Lesser-Known Franciscan Treasure • Offline", true,
            "The historic Romanesque crucifix before which St. Francis heard Christ's gentle call: 'Rebuild My Church'—showing Jesus serene, alive, and surrounded by saints and angels.",
            "El crucifijo románico del siglo XII ante el cual San Francisco escuchó el llamado de Jesús.",
            m("relic_san_damiano_cross.jpg"), R.drawable.img_saint_francis_assisi
        ),
        DevotionalArtworkItem(
            "dev_jesus_botticelli_nativity", DevotionalArtTheme.JESUS_CHRIST,
            "The Mystical Nativity of Bethlehem", "La Natividad Mística de Belén",
            "Sandro Botticelli • 1500 • National Gallery", "Florentine Renaissance • Offline", true,
            "Angels dance in a golden ring above the Bethlehem stable while shepherds and heavenly messengers embrace in peace on earth.",
            "Ángeles danzan en ronda dorada sobre el pesebre de Belén celebrando la paz en la tierra.",
            m("art_botticelli_nativity.jpg"), R.drawable.img_story_nativity_bethlehem_1798067957102
        ),
        DevotionalArtworkItem(
            "dev_jesus_shroud_meditation", DevotionalArtTheme.JESUS_CHRIST,
            "Holy Shroud of Turin (Contemplative Study)", "Sábana Santa de Turín",
            "Cathedral of St. John the Baptist, Turin", "Historic Relic Study • Offline", true,
            "A reverent visual meditation on the ancient linen cloth kept in Turin, drawing believers into quiet reflection on Christ's sacrifice and Resurrection.",
            "Estudio contemplativo del histórico lienzo custodiado en Turín sobre el amor redentor de Cristo.",
            m("relic_shroud_turin.jpg"), R.drawable.img_museum_marble_pieta_statue
        ),
        DevotionalArtworkItem(
            "dev_jesus_redeemer_rio", DevotionalArtTheme.JESUS_CHRIST,
            "Christ the Redeemer Embracing the World", "Cristo Redentor Abrazando al Mundo",
            "Paul Landowski & Heitor da Silva Costa • 1931 • Rio", "World Monument • Offline", false,
            "Standing atop Mount Corcovado with arms opened wide in universal welcome, blessing every neighbor, ocean, and mountain.",
            "Con los brazos abiertos sobre el monte Corcovado bendiciendo a toda la humanidad y la creación.",
            m("statue_christ_redeemer.jpg"), R.drawable.img_avatar_jesus_radiant_1798070008345
        ),
        DevotionalArtworkItem(
            "dev_jesus_infant_prague", DevotionalArtTheme.JESUS_CHRIST,
            "Infant Jesus of Prague (Childlike Trust)", "Niño Jesús de Praga",
            "16th c. Spanish-Czech Wax & Wood Statue • Prague", "Lesser-Known Carmelite Devotion • Offline", true,
            "Honors Jesus' humility as a little child holding the globe in one hand and blessing with the other—reminding us that 'the more you honor Me, the more I will bless you.'",
            "Honra la humildad de Jesús Niño sosteniendo el mundo con ternura en su mano.",
            m("statue_infant_prague.jpg"), R.drawable.img_story_nativity_bethlehem_1798067957102
        ),

        // ==================== GOD OUR FATHER (8 works) ====================
        DevotionalArtworkItem(
            "dev_father_creation_cosmos", DevotionalArtTheme.GOD_THE_FATHER,
            "Our Father Blessing the Cosmos & Earth", "Dios Nuestro Padre Bendiciendo el Cosmos",
            "Sacred Light Classical Fresco Collection", "Offline Devotional Gallery", false,
            "A reverent fresco depicting our loving Heavenly Father extending His hands in blessing over swirling galaxies, sunrise mountains, oceans, and the Dove of the Spirit.",
            "Fresco reverente de Dios Padre bendiciendo las galaxias, montañas, mares y la Paloma del Espíritu.",
            null, R.drawable.img_art_god_father_creation
        ),
        DevotionalArtworkItem(
            "dev_father_rublev_trinity", DevotionalArtTheme.GOD_THE_FATHER,
            "The Holy Trinity (Hospitality of Abraham)", "La Santísima Trinidad (Andrei Rublev)",
            "St. Andrei Rublev • c. 1425 • Moscow", "Masterpiece of Eastern Christian Iconography • Offline", false,
            "Celebrated worldwide as the summit of Trinitarian art: Father, Son, and Holy Spirit seated in tender circular communion with an open seat at the front inviting humanity to the table of love.",
            "Cumbre del arte cristiano oriental: Padre, Hijo y Espíritu Santo en círculo de amor invitándonos a su mesa.",
            m("icon_rublev_trinity.jpg"), R.drawable.img_art_god_father_creation
        ),
        DevotionalArtworkItem(
            "dev_father_prodigal_son", DevotionalArtTheme.GOD_THE_FATHER,
            "The Return of the Prodigal Son (Father's Embrace)", "El Regreso del Hijo Pródigo (El Abrazo del Padre)",
            "Rembrandt van Rijn • c. 1669 • Hermitage", "Dutch Golden Age Masterwork • Offline", false,
            "Jesus' supreme portrait of God our Father (Luke 15): welcoming His returning child with both a fatherly and motherly hand resting gently upon weary shoulders.",
            "El retrato más tierno de Dios Padre según Jesús (Lucas 15): abrazando con misericordia al hijo que vuelve.",
            m("paint_rembrandt_prodigal_son.jpg"), R.drawable.img_story_prodigal_son_embrace
        ),
        DevotionalArtworkItem(
            "dev_father_creation_adam", DevotionalArtTheme.GOD_THE_FATHER,
            "The Creation of Humanity (Sistine Ceiling Detail)", "La Creación (Detalle de la Capilla Sixtina)",
            "Michelangelo Buonarroti • 1511 • Vatican", "Sistine Chapel • Offline", false,
            "God the Father reaching out with living energy to awaken human dignity, creativity, and soul—showing every human being is made in God's image.",
            "Dios Padre extendiendo su mano creadora para dar vida, dignidad y alma a la humanidad.",
            m("paint_michelangelo_creation_adam.jpg"), R.drawable.img_art_god_father_creation
        ),
        DevotionalArtworkItem(
            "dev_father_ghent_altarpiece", DevotionalArtTheme.GOD_THE_FATHER,
            "Adoration of the Mystic Lamb (Ghent Altarpiece)", "Adoración del Cordero Místico (Retablo de Gante)",
            "Hubert & Jan van Eyck • 1432 • St. Bavo Cathedral", "Lesser-Known Northern Renaissance Gem • Offline", true,
            "Monumental polyptych uniting God the Father enthroned in majesty, the Holy Spirit descending as a dove, and the Lamb surrounded by saints from every nation in a blooming meadow.",
            "Retablo monumental de 1432 reuniendo al Padre Eterno, al Espíritu Santo y a todos los santos en un prado en flor.",
            m("cathedral_ghent_altarpiece.jpg"), R.drawable.img_museum_stained_glass_cathedral
        ),
        DevotionalArtworkItem(
            "dev_father_dore_creation", DevotionalArtTheme.GOD_THE_FATHER,
            "Let There Be Light (Biblical Engraving)", "Hágase la Luz (Grabado Bíblico de Doré)",
            "Gustave Doré • 1866 • Historic Bible Illustration", "Lesser-Known Wood Engraving • Offline", true,
            "Iconic monochrome drawing capturing the first sunrise of Genesis 1 as light pierces the primordial waters at God's spoken word.",
            "Célebre grabado clásico ilustrando el primer amanecer del Génesis cuando Dios dijo «Hágase la luz».",
            m("art_dore_bible_archive.jpg"), R.drawable.img_story_creation_garden_1798067957974
        ),

        // ==================== THE HOLY SPIRIT (8 works) ====================
        DevotionalArtworkItem(
            "dev_spirit_pentecost_glory", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Pentecost Glory — Dove of the Holy Spirit", "Gloria de Pentecostés — Paloma del Espíritu Santo",
            "Sacred Light Cathedral Collection", "Offline Devotional Gallery", false,
            "Radiant white dove of the Holy Spirit pouring golden rays of wisdom, peace, and courage upon Mary and the Apostles in the Upper Room.",
            "La paloma luminosa del Espíritu Santo derramando rayos dorados de sabiduría y paz sobre María y los Apóstoles.",
            null, R.drawable.img_art_holy_spirit_glory
        ),
        DevotionalArtworkItem(
            "dev_spirit_bernini_vatican_dove", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Alabaster Window of the Holy Spirit (St. Peter's Basilica)", "Vitral de Alabastro del Espíritu Santo (Vaticano)",
            "Gian Lorenzo Bernini • 1666 • Apse of St. Peter's, Rome", "Baroque Stained Glass • Offline", false,
            "Thin translucent Bohemian alabaster illuminated by the morning sun, surrounding the Holy Spirit dove with golden sculpted rays and rejoicing angels.",
            "Vitral de alabastro esculpido por Bernini en la Basílica de San Pedro irradiando luz dorada.",
            m("glass_dove_holy_spirit_vatican.jpg"), R.drawable.img_story_pentecost_dove_1798068006120
        ),
        DevotionalArtworkItem(
            "dev_spirit_pentecost_upper_room", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Descent of the Holy Spirit in the Upper Room", "Venida del Espíritu Santo en el Cenáculo",
            "Classical Sacred Painting • Acts 2", "Offline Sanctuary Gallery", false,
            "Tongues of gentle flame rest upon the gathered community as fear transforms into bold, joyful love for every language and nation.",
            "Lenguas de fuego suave descienden sobre los discípulos transformando el miedo en amor y valentía.",
            m("paint_pentecost_upper_room_master.jpg"), R.drawable.img_story_pentecost_upper_room
        ),
        DevotionalArtworkItem(
            "dev_spirit_chartres_rose", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Chartres Cathedral Rose Window (Light of the Spirit)", "Rosetón de la Catedral de Chartres",
            "13th Century French Gothic Glass • Chartres", "Gothic Stained Glass • Offline", true,
            "Twelve glowing cobalt and ruby petals radiating from the center, reflecting the Seven Gifts of the Holy Spirit in living sunlight.",
            "Vitral gótico del siglo XIII reflejando los siete dones del Espíritu Santo en luz viva.",
            m("glass_chartres_rose.jpg"), R.drawable.img_museum_stained_glass_cathedral
        ),
        DevotionalArtworkItem(
            "dev_spirit_sainte_chapelle", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Sainte-Chapelle Jewelled Sanctuary of Light", "Sainte-Chapelle de París (Santuario de Luz)",
            "Built by St. Louis IX • 1248 • Paris", "Lesser-Known Gothic Wonder • Offline", true,
            "Towering walls of 1,113 stained-glass Bible scenes turning the entire chapel into a glowing lantern of the Holy Spirit.",
            "Muros de vitrales construidos por San Luis IX que transforman toda la capilla en una lámpara viva.",
            m("glass_sainte_chapelle.jpg"), R.drawable.img_museum_stained_glass_cathedral
        ),
        DevotionalArtworkItem(
            "dev_spirit_dove_children", DevotionalArtTheme.THE_HOLY_SPIRIT,
            "Dove of Peace & Seven Gifts of the Spirit", "Paloma de Paz y Siete Dones del Espíritu",
            "Sacred Light Devotional Illustration", "Offline Devotional Gallery", true,
            "Wisdom, Understanding, Counsel, Fortitude, Knowledge, Piety, and Wonder in God's presence—symbolized by the gentle white dove.",
            "Sabiduría, Entendimiento, Consejo, Fortaleza, Ciencia, Piedad y Temor de Dios.",
            null, R.drawable.img_story_pentecost_dove_1798068006120
        ),

        // ==================== GOD'S EARTH & CREATION (10 works) ====================
        DevotionalArtworkItem(
            "dev_earth_canticle_master", DevotionalArtTheme.EARTH_AND_CREATION,
            "Canticle of the Sun — Forest, Waterfall & Creatures", "Cántico del Sol — Bosques, Agua y Criaturas",
            "Sacred Light Creation Oil Collection", "Offline Devotional Gallery", false,
            "Inspired by St. Francis of Assisi and Psalm 104: golden sunbeams illuminating emerald trees, crystal water, deer, birds, and wildflowers in harmonious creation.",
            "Inspirado en San Francisco y el Salmo 104: luz dorada iluminando bosques, cascadas, aves y flores.",
            null, R.drawable.img_art_earth_canticle
        ),
        DevotionalArtworkItem(
            "dev_earth_giotto_francis_birds", DevotionalArtTheme.EARTH_AND_CREATION,
            "St. Francis Preaching to the Birds (Assisi Fresco)", "San Francisco Predicando a las Aves",
            "Giotto di Bondone • c. 1297 • Basilica of St. Francis, Assisi", "Early Renaissance Fresco • Offline", false,
            "St. Francis bends warmly toward listening birds, reminding them to praise the Creator who gave them feathered wings, clean air, and song.",
            "San Francisco se inclina con ternura hacia las aves invitándolas a alabar al Creador.",
            m("art_giotto_birds.jpg"), R.drawable.img_saint_francis_assisi
        ),
        DevotionalArtworkItem(
            "dev_earth_eden_garden", DevotionalArtTheme.EARTH_AND_CREATION,
            "The Garden of Creation (Genesis 1–2)", "El Jardín de la Creación (Génesis 1–2)",
            "Classical Landscape Painting", "Offline Sanctuary Collection", false,
            "Lush valleys, gentle rivers, and peaceful wildlife celebrating God's call to 'till and keep' (Genesis 2:15) our shared planetary home.",
            "Valles fértiles, ríos cristalinos y fauna en paz celebrando nuestra vocación de cuidar la Tierra.",
            m("paint_creation_eden_garden.jpg"), R.drawable.img_earth_garden_1798035484558
        ),
        DevotionalArtworkItem(
            "dev_earth_sagrada_familia", DevotionalArtTheme.EARTH_AND_CREATION,
            "Sagrada Família — Forest of Stone & Sunlight", "La Sagrada Familia — Bosque de Piedra y Luz",
            "Ven. Antoni Gaudí • Barcelona (1882–present)", "Bio-Inspired Sacred Architecture • Offline", false,
            "Gaudí designed the basilica's branching columns after living trees and forest canopies, declaring that 'nature is the great book written by God.'",
            "Gaudí diseñó las columnas como un bosque vivo, llamando a la naturaleza el gran libro de Dios.",
            m("cathedral_sagrada_familia.jpg"), R.drawable.img_homeschool_earth_care
        ),
        DevotionalArtworkItem(
            "dev_earth_noah_ark_rainbow", DevotionalArtTheme.EARTH_AND_CREATION,
            "Noah's Ark & the Covenant Rainbow of All Species", "El Arca de Noé y el Arcoíris de la Alianza",
            "Sacred Light Creation Storybook Art", "Offline Devotional Gallery", false,
            "God's first ecological covenant in Genesis 9 was made not only with humans, but with 'every living creature on the earth.'",
            "La alianza del arcoíris en Génesis 9 incluye a la humanidad y a toda criatura viviente.",
            null, R.drawable.img_kids_ark_wonder_1798037955431
        ),
        DevotionalArtworkItem(
            "dev_earth_daniel_peaceful_lions", DevotionalArtTheme.EARTH_AND_CREATION,
            "Daniel in Harmony with the Lions", "Daniel en Paz con los Leones",
            "Classical Biblical Painting", "Offline Museum Collection", true,
            "Prayer and trust transform even fierce beasts into peaceful companions—echoing Isaiah's vision of harmony across all creation.",
            "La fe confiada trae armonía con las criaturas, recordando la visión de paz del profeta Isaías.",
            m("paint_daniel_peaceful_lions.jpg"), R.drawable.img_story_daniel_lions_1798068002475
        ),
        DevotionalArtworkItem(
            "dev_earth_loaves_galilee", DevotionalArtTheme.EARTH_AND_CREATION,
            "Green Hills of Galilee & Multiplication of Bread", "Colinas Verdes de Galilea y Pan Compartido",
            "Classical Biblical Landscape", "Offline Museum Collection", true,
            "When a child shares five barley loaves and two fish on the grassy hillside, God's abundance feeds five thousand—with zero waste left behind.",
            "Un niño comparte panes y peces sobre la hierba verde y nada se desperdicia.",
            m("paint_loaves_fishes_galilee.jpg"), R.drawable.img_story_loaves_fishes_1798067979215
        ),
        DevotionalArtworkItem(
            "dev_earth_lalibela_rock", DevotionalArtTheme.EARTH_AND_CREATION,
            "Rock-Hewn Church of St. George, Lalibela (Carved from Living Earth)", "Iglesia Tallada en Roca Viva de Lalibela (Etiopía)",
            "12th Century Ethiopian Orthodox Heritage • UNESCO", "Lesser-Known World Christian Wonder • Offline", true,
            "Carved downward out of a single living volcanic stone hillside in Ethiopia—a breathtaking fusion of faith, geology, and reverence for the earth.",
            "Esculpida en una sola roca volcánica viva en Etiopía en el siglo XII, prodigio de fe y naturaleza.",
            m("cathedral_lalibela_rock_church.jpg"), R.drawable.img_earth_garden_1798035484558
        ),

        // ==================== THE SAINTS (12 works) ====================
        DevotionalArtworkItem(
            "dev_saint_communion_choir", DevotionalArtTheme.THE_SAINTS,
            "The Communion of All Saints in Glory", "La Comunión de Todos los Santos",
            "Classical Cathedral Painting", "Offline Sanctuary Gallery", false,
            "Prophets, Apostles, martyrs, mothers, scholars, and children of every era and continent united in praise around Christ.",
            "Profetas, apóstoles, mártires y familias de toda época y continente unidos en alabanza a Dios.",
            m("paint_communion_of_saints_choir.jpg"), R.drawable.img_classical_saints_communion_1798052165971
        ),
        DevotionalArtworkItem(
            "dev_saint_francis_bronze", DevotionalArtTheme.THE_SAINTS,
            "St. Francis of Assisi (Patron of Ecology & Peace)", "San Francisco de Asís (Patrono de la Ecología)",
            "Assisi Classical Bronze & Painting", "Assisi Archive • Offline", false,
            "Honoring the humble friar of Assisi who embraced poverty, healed divisions, and sang the Canticle of Brother Sun.",
            "Honrando al humilde santo de Asís que amó la paz, a los pobres y a toda la creación.",
            m("statue_st_francis_assisi_bronze.jpg"), R.drawable.img_saint_francis_assisi
        ),
        DevotionalArtworkItem(
            "dev_saint_therese_roses", DevotionalArtTheme.THE_SAINTS,
            "St. Thérèse of Lisieux & Her Shower of Roses", "Santa Teresita de Lisieux y su Lluvia de Rosas",
            "Carmelite Devotional Painting • Doctor of the Church", "Offline Devotional Gallery", false,
            "Doctor of the 'Little Way': doing the smallest daily chores with extraordinary love and promising to spend her heaven doing good upon earth.",
            "Doctora del «Caminito»: hacer las tareas más pequeñas con amor extraordinario.",
            m("paint_therese_shower_roses.jpg"), R.drawable.img_saint_therese_roses
        ),
        DevotionalArtworkItem(
            "dev_saint_michael_mont", DevotionalArtTheme.THE_SAINTS,
            "St. Michael the Archangel at Mont-Saint-Michel", "San Miguel Arcángel en el Monte Saint-Michel",
            "Emmanuel Frémiet • 1897 • Normandy", "French Sanctuary • Offline", false,
            "Gilded statue soaring atop the tidal island abbey of Mont-Saint-Michel, defending the vulnerable and proclaiming 'Who is like God?'",
            "Estatua dorada sobre la abadía del Monte Saint-Michel defendiendo a los humildes.",
            m("statue_st_michael_mont.jpg"), R.drawable.img_saint_michael_archangel
        ),
        DevotionalArtworkItem(
            "dev_saint_teresa_bernini", DevotionalArtTheme.THE_SAINTS,
            "St. Teresa of Ávila (Doctor of Prayer)", "Santa Teresa de Ávila (Doctora de la Oración)",
            "Gian Lorenzo Bernini • 1652 • Santa Maria della Vittoria, Rome", "Baroque Sculpture • Offline", false,
            "Bernini's luminous marble masterpiece portraying the Spanish Carmelite mystic who taught that prayer is simply 'an intimate sharing between friends.'",
            "Obra maestra de Bernini dedicando honor a la mística española que enseñó que orar es tratar de amistad con Dios.",
            m("statue_bernini_st_teresa.jpg"), R.drawable.img_saint_blessed_witnesses
        ),
        DevotionalArtworkItem(
            "dev_saint_sainte_foy", DevotionalArtTheme.THE_SAINTS,
            "Reliquary Statue of St. Foy of Conques (Young Martyr)", "Relicario de Santa Fe de Conques (Joven Mártir)",
            "9th–10th Century Gold & Gemstones • Conques, France", "Lesser-Known Medieval Treasure • Offline", true,
            "One of the most extraordinary surviving gold reliquaries of the Middle Ages, honoring a courageous 12-year-old third-century martyr along the Camino de Santiago.",
            "Tesoro medieval del siglo IX en el Camino de Santiago honrando a una valiente joven mártir.",
            m("relic_sainte_foy.jpg"), R.drawable.img_saint_martyrs_crown
        ),
        DevotionalArtworkItem(
            "dev_saint_three_kings", DevotionalArtTheme.THE_SAINTS,
            "Shrine of the Three Wise Men (Cologne Cathedral)", "Relicario de los Tres Reyes Magos (Colonia)",
            "Nicholas of Verdun • c. 1190–1225 • Cologne", "Lesser-Known Romanesque Masterpiece • Offline", true,
            "The largest golden reliquary in the Western world, honoring Sts. Caspar, Melchior, and Balthazar who followed the Bethlehem star from the East.",
            "El mayor relicario dorado de Occidente honrando a los Santos Reyes Magos que siguieron la estrella.",
            m("relic_three_kings_cologne.jpg"), R.drawable.img_museum_golden_reliquary_chalice
        ),
        DevotionalArtworkItem(
            "dev_saint_joan_arc", DevotionalArtTheme.THE_SAINTS,
            "St. Joan of Arc (Courageous Maid of Orléans)", "Santa Juana de Arco",
            "Sacred Light Classical Portrait", "Offline Saints Gallery", false,
            "Young peasant girl of Domrémy whose unshakeable faith, honesty, and love for God gave her extraordinary courage at age 17.",
            "Joven de fe inquebrantable y valentía luminosa al servicio de Dios y su pueblo.",
            null, R.drawable.img_saint_joan_of_arc
        ),
        DevotionalArtworkItem(
            "dev_saint_padre_pio", DevotionalArtTheme.THE_SAINTS,
            "St. Pio of Pietrelcina (Padre Pio — Pray, Hope & Don't Worry)", "San Pío de Pietrelcina (Padre Pío)",
            "Capuchin Franciscan Devotional Portrait", "Offline Saints Gallery", false,
            "Beloved 20th-century Italian friar who bore the stigmata for 50 years, built the Home for the Relief of Suffering hospital, and consoled millions.",
            "Querido fraile capuchino del siglo XX que fundó un gran hospital y consoló a millones: «Reza, espera y no te preocupes».",
            null, R.drawable.img_saint_padre_pio_friar
        ),
        DevotionalArtworkItem(
            "dev_saint_peter_paul", DevotionalArtTheme.THE_SAINTS,
            "Sts. Peter & Paul (Pillars of the Early Church)", "San Pedro y San Pablo (Columnas de la Iglesia)",
            "Classical Apostolic Iconography", "Offline Saints Gallery", false,
            "The humble fisherman of Galilee and the tireless missionary to the nations whose letters and witness spread Jesus' Gospel across the Mediterranean.",
            "El pescador de Galilea y el apóstol de las naciones que llevaron el Evangelio por el mundo.",
            null, R.drawable.img_saint_peter_paul
        ),
        DevotionalArtworkItem(
            "dev_saint_patrick_bishop", DevotionalArtTheme.THE_SAINTS,
            "St. Patrick of Ireland (Breastplate Prayer)", "San Patricio de Irlanda",
            "Celtic Christian Devotional Art", "Offline Saints Gallery", true,
            "Once kidnapped as a boy, Patrick forgave his captors and returned to Ireland to share the Trinity with a shamrock and compose the famous Breastplate Prayer.",
            "Perdonó a quienes lo esclavizaron y regresó a Irlanda para compartir el amor de la Trinidad.",
            null, R.drawable.img_saint_patrick_bishop
        ),
        DevotionalArtworkItem(
            "dev_saint_michelangelo_moses", DevotionalArtTheme.THE_SAINTS,
            "Moses Bearing the Tablets of God's Law", "Moisés Portando las Tablas de la Ley",
            "Michelangelo Buonarroti • 1515 • San Pietro in Vincoli, Rome", "High Renaissance Marble • Offline", true,
            "Powerful sculpture of the great Hebrew prophet and lawgiver with rays of Sinai light shining from his brow.",
            "Escultura monumental del profeta Moisés irradiando la luz del Monte Sinaí.",
            m("statue_michelangelo_moses.jpg"), R.drawable.img_story_red_sea_parting_1798067980189
        )
    )
}
