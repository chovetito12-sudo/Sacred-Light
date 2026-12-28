package com.example.data.offline

import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.museum.LiveMuseumArtwork
import com.example.data.museum.ManuscriptFolioPage
import com.example.data.museum.MuseumArtCategory

data class CuratedSacredArtwork(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val artistAndYear: String,
    val locationEn: String,
    val locationEs: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val category: MuseumArtCategory,
    @DrawableRes val fallbackDrawableRes: Int,
    val remoteHdUrl: String,
    val sourcePageUrl: String
) {
    fun toLiveArtwork(isEs: Boolean, context: android.content.Context? = null): LiveMuseumArtwork {
        val offlineUri = context?.let { OfflineBundledArtResolver.museumAssetUri(it, id) }
        return LiveMuseumArtwork(
            id = id,
            title = if (isEs) titleEs else titleEn,
            artistAndDate = artistAndYear,
            institution = if (isEs) locationEs else locationEn,
            mediumOrNotes = if (isEs) descriptionEs else descriptionEn,
            imageUrl = offlineUri ?: remoteHdUrl,
            sourcePageUrl = sourcePageUrl,
            category = category,
            fallbackDrawableRes = fallbackDrawableRes,
            isOfflineBundled = true
        )
    }
}

data class HistoricalManuscriptCodex(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val dateAndOriginEn: String,
    val dateAndOriginEs: String,
    val calligraphyStyleEn: String,
    val calligraphyStyleEs: String,
    val libraryEn: String,
    val libraryEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val officialArchiveUrl: String,
    val commonsCategory: String,
    @DrawableRes val coverDrawableRes: Int,
    val curatedFolios: List<ManuscriptFolioPage>
)

/**
 * Rich offline-ready Sacred Art Museum (Paintings, Relics & Reliquaries, Statues & Sculptures,
 * Icons & Stained Glass, Cathedrals & Altars) AND 12 Landmark Historical Illuminated Manuscripts
 * & Ancient Bibles with page-by-page folio browsing (backed by live Wikimedia Commons archive
 * scans when online so users can scroll through hundreds of original pages!).
 */
object OfflineSacredMuseumAndManuscriptsData {

    private val coreArtworks: List<CuratedSacredArtwork> = listOf(
        // ==================== RELICS & RELIQUARIES ====================
        CuratedSacredArtwork(
            id = "relic_three_kings_cologne",
            titleEn = "Shrine of the Three Kings (Dreikönigsschrein)",
            titleEs = "Relicario de los Tres Reyes Magos (Colonia)",
            artistAndYear = "Nicholas of Verdun, c. 1190–1225",
            locationEn = "Cologne Cathedral, Germany",
            locationEs = "Catedral de Colonia, Alemania",
            descriptionEn = "The largest gilded Gothic reliquary in the Western world—fashioned in gold, gilded silver, over 1,000 jewels, and antique cameos—revered for honoring the Biblical Magi who visited the Christ Child.",
            descriptionEs = "El relicario gótico dorado más grande de Occidente, forjado en oro, plata dorada y más de mil gemas en honor a los Reyes Magos que adoraron al Niño Jesús.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/30/Dreikoenigsschrein_Koelner_Dom.jpg/960px-Dreikoenigsschrein_Koelner_Dom.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Shrine_of_the_Three_Kings"
        ),
        CuratedSacredArtwork(
            id = "relic_sainte_foy",
            titleEn = "Golden Reliquary Statue of Saint Foy",
            titleEs = "Relicario Dorado de Santa Fe de Conques",
            artistAndYear = "9th–10th Century Carolingian Treasury",
            locationEn = "Abbey of Sainte-Foy, Conques, France",
            locationEs = "Abadía de Santa Fe, Conques, Francia",
            descriptionEn = "One of the most iconic surviving medieval gold reliquaries along the Camino de Santiago pilgrimage route, adorned with rock crystal, emeralds, and filigree.",
            descriptionEs = "Uno de los relicarios medievales de oro más célebres del Camino de Santiago, engastado con cristal de roca, esmeraldas y filigrana.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/93/Reliquary_statue_of_Sainte_Foy_Conques.jpg/760px-Reliquary_statue_of_Sainte_Foy_Conques.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Reliquary_statue_of_Sainte_Foy"
        ),
        CuratedSacredArtwork(
            id = "relic_tilma_guadalupe",
            titleEn = "Sacred Tilma Relic of Our Lady of Guadalupe",
            titleEs = "Sagrada Tilma de Nuestra Señora de Guadalupe",
            artistAndYear = "December 12, 1531 • Tepeyac Hill",
            locationEn = "Basilica of Our Lady of Guadalupe, Mexico City",
            locationEs = "Basílica de Guadalupe, Ciudad de México",
            descriptionEn = "Saint Juan Diego's humble cactus-fiber tilma cloak bearing the miraculous image of Our Lady of Guadalupe—preserved in radiant clarity for nearly five centuries.",
            descriptionEs = "La humilde tilma de ayate de San Juan Diego con la imagen milagrosa de la Virgen de Guadalupe, conservada íntegra durante casi cinco siglos.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_guadalupe_roses_1798052163654,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d6/Virgen_de_guadalupe1.jpg/700px-Virgen_de_guadalupe1.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Our_Lady_of_Guadalupe"
        ),
        CuratedSacredArtwork(
            id = "relic_stavelot_triptych",
            titleEn = "The Stavelot Triptych (Reliquary of the True Cross)",
            titleEs = "Tríptico de Stavelot (Relicario de la Vera Cruz)",
            artistAndYear = "Mosan Goldsmiths, c. 1156",
            locationEn = "The Morgan Library & Museum, New York",
            locationEs = "Biblioteca y Museo Morgan, Nueva York",
            descriptionEn = "Exquisite gilded copper and Byzantine cloisonné enamel altarpiece enshrining sacred wood relics of the True Cross with vivid scenes of St. Helena and Emperor Constantine.",
            descriptionEs = "Obra maestra de cobre dorado y esmalte bizantino que resguarda reliquias de la Santa Cruz con escenas de Santa Elena.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/19/Stavelot_Triptych.jpg/960px-Stavelot_Triptych.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Stavelot_Triptych"
        ),
        CuratedSacredArtwork(
            id = "relic_holy_chalice_valencia",
            titleEn = "The Holy Chalice of Valencia (Santo Cáliz)",
            titleEs = "El Santo Cáliz de la Catedral de Valencia",
            artistAndYear = "1st-Century Agate Cup • Medieval Gold Mount",
            locationEn = "Valencia Cathedral, Spain",
            locationEs = "Catedral de Valencia, España",
            descriptionEn = "Ancient Middle Eastern polished agate vessel mounted in medieval gold, pearls, and rubies—venerated for centuries as the chalice associated with the Last Supper.",
            descriptionEs = "Antigua copa de ágata del siglo I montada en oro medieval, perlas y rubíes, venerada desde hace siglos como el Santo Cáliz.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/87/Santo_Caliz_Valencia.jpg/760px-Santo_Caliz_Valencia.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Holy_Chalice_of_Valencia"
        ),
        CuratedSacredArtwork(
            id = "relic_crown_of_thorns_notre_dame",
            titleEn = "Reliquary of the Holy Crown of Thorns",
            titleEs = "Relicario de la Santa Corona de Espinas",
            artistAndYear = "Designed by Viollet-le-Duc, 1862",
            locationEn = "Notre-Dame Cathedral Treasury, Paris",
            locationEs = "Tesoro de la Catedral de Notre-Dame, París",
            descriptionEn = "Crystal-and-gold ring reliquary housed in Paris since King St. Louis IX built the Sainte-Chapelle in 1248, rescued heroically from the 2019 fire.",
            descriptionEs = "Relicario de oro y cristal custodiado en París desde tiempos de San Luis IX en 1248, rescatado heroicamente en 2019.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a7/Sainte_Couronne_Notre-Dame_de_Paris.jpg/800px-Sainte_Couronne_Notre-Dame_de_Paris.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Crown_of_Thorns_in_Notre-Dame_de_Paris"
        ),
        CuratedSacredArtwork(
            id = "relic_arm_reliquary_met",
            titleEn = "Silver Arm Reliquary of the Apostles",
            titleEs = "Relicario de Brazo en Plata de los Apóstoles",
            artistAndYear = "Lorraine Workshop, c. 1230",
            locationEn = "The Metropolitan Museum of Art (The Cloisters)",
            locationEs = "Museo Metropolitano de Arte (The Cloisters)",
            descriptionEn = "Medieval silver-over-oak arm reliquary sculpted in a gesture of blessing, inlaid with gilded filigree cuffs and cabochon rock crystals.",
            descriptionEs = "Relicario medieval de plata sobre roble esculpido en gesto de bendición, adornado con filigrana dorada y cristales.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c8/Arm_Reliquary_MET_DP210955.jpg/720px-Arm_Reliquary_MET_DP210955.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Arm_reliquaries"
        ),
        CuratedSacredArtwork(
            id = "relic_shroud_turin",
            titleEn = "The Shroud of Turin (Sindone di Torino)",
            titleEs = "La Sábana Santa de Turín (Síndone)",
            artistAndYear = "Preserved in Turin since 1578",
            locationEn = "Cathedral of Saint John the Baptist, Turin",
            locationEs = "Catedral de San Juan Bautista, Turín",
            descriptionEn = "Ancient herringbone-weave linen cloth revered by millions of pilgrims as a profound contemplative icon of Christ's Passion and Resurrection.",
            descriptionEs = "Antiguo lienzo de lino en espiga venerado por millones de peregrinos como signo contemplativo de la Pasión y Resurrección de Cristo.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/30/Turin_shroud_positive_and_negative_displaying_original_color_information_708_x_465_pixels_94_KB.jpg/900px-Turin_shroud_positive_and_negative_displaying_original_color_information_708_x_465_pixels_94_KB.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Shroud_of_Turin"
        ),
        CuratedSacredArtwork(
            id = "relic_st_francis_tunic",
            titleEn = "Relic of Saint Francis of Assisi's Habit & Parchment Blessing",
            titleEs = "Reliquia del Hábito y Bendición de San Francisco de Asís",
            artistAndYear = "Early 13th Century, Assisi",
            locationEn = "Basilica of Saint Francis, Assisi, Italy",
            locationEs = "Basílica de San Francisco, Asís, Italia",
            descriptionEn = "The humble patched wool tunic and handwritten parchment blessing of Brother Leo—tangible witnesses to Saint Francis's joyful poverty and love for all creation.",
            descriptionEs = "La humilde túnica remendada y la bendición manuscrita de San Francisco, testigos vivos de su amor por Dios y la creación.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_earth_garden_1798035484558,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/da/Chartula_di_san_francesco.jpg/760px-Chartula_di_san_francesco.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Relics_of_Francis_of_Assisi"
        ),
        CuratedSacredArtwork(
            id = "relic_bust_st_lambert",
            titleEn = "Gilded Silver Reliquary Bust of Saint Lambert",
            titleEs = "Busto Relicario Dorado de San Lamberto",
            artistAndYear = "Hans von Reutlingen, 1508–1512",
            locationEn = "Treasury of Liège Cathedral, Belgium",
            locationEs = "Tesoro de la Catedral de Lieja, Bélgica",
            descriptionEn = "Monumental late-Gothic gilded silver reliquary bust crowned with a jewel-studded bishop's miter and detailed narrative reliefs around its pedestal.",
            descriptionEs = "Monumental busto relicario gótico en plata dorada con mitra enjoyada y relieves narrativos en su pedestal.",
            category = MuseumArtCategory.RELICS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Buste-reliquaire_de_saint_Lambert_Li%C3%A8ge.jpg/720px-Buste-reliquaire_de_saint_Lambert_Li%C3%A8ge.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Reliquary_busts"
        ),

        // ==================== STATUES & SCULPTURES ====================
        CuratedSacredArtwork(
            id = "statue_michelangelo_pieta",
            titleEn = "Pietà — Marble Masterwork of Michelangelo",
            titleEs = "La Piedad — Escultura en Mármol de Miguel Ángel",
            artistAndYear = "Michelangelo Buonarroti, 1498–1499",
            locationEn = "St. Peter's Basilica, Vatican City",
            locationEs = "Basílica de San Pedro, Ciudad del Vaticano",
            descriptionEn = "Carved from a single luminous block of Carrara marble when Michelangelo was only 24, showing the Virgin Mary cradling Jesus with breathtaking serenity and tenderness.",
            descriptionEs = "Esculpida en un solo bloque de mármol de Carrara cuando Miguel Ángel tenía 24 años, reflejando la ternura y paz infinita de la Virgen María.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1f/Michelangelo%27s_Pieta_5450_cropncleaned_edit.jpg/800px-Michelangelo%27s_Pieta_5450_cropncleaned_edit.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Michelangelo%27s_Piet%C3%A0"
        ),
        CuratedSacredArtwork(
            id = "statue_bernini_st_teresa",
            titleEn = "The Ecstasy of Saint Teresa of Ávila",
            titleEs = "El Éxtasis de Santa Teresa de Ávila",
            artistAndYear = "Gian Lorenzo Bernini, 1647–1652",
            locationEn = "Santa Maria della Vittoria, Rome",
            locationEs = "Santa María de la Victoria, Roma",
            descriptionEn = "Baroque marble sculpture suspended on sculpted clouds beneath golden rays of hidden skylight, depicting a radiant seraph angel piercing Saint Teresa's heart with divine love.",
            descriptionEs = "Escultura barroca en mármol suspendida sobre nubes bajo rayos dorados, mostrando a un ángel serafín llenando de amor divino el corazón de Santa Teresa.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6b/Ecstasy_of_Saint_Teresa_September_2015-2a.jpg/760px-Ecstasy_of_Saint_Teresa_September_2015-2a.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Ecstasy_of_Saint_Teresa"
        ),
        CuratedSacredArtwork(
            id = "statue_lourdes_immaculate",
            titleEn = "Marble Statue of Our Lady of Lourdes",
            titleEs = "Estatua de Mármol de Nuestra Señora de Lourdes",
            artistAndYear = "Joseph-Hugues Fabisch, 1864",
            locationEn = "Grotto of Massabielle, Lourdes, France",
            locationEs = "Gruta de Massabielle, Lourdes, Francia",
            descriptionEn = "Sculpted in Carrara marble following Saint Bernadette Soubirous's firsthand description of the Lady robed in white with a sky-blue sash and golden roses upon her feet.",
            descriptionEs = "Esculpida en mármol de Carrara siguiendo el testimonio directo de Santa Bernardita sobre la Señora vestida de blanco con cinta azul y rosas doradas.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f1/Statue_Notre_Dame_Lourdes_Grotte.jpg/700px-Statue_Notre_Dame_Lourdes_Grotte.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Statues_of_Our_Lady_of_Lourdes"
        ),
        CuratedSacredArtwork(
            id = "statue_christ_redeemer",
            titleEn = "Christ the Redeemer (Cristo Redentor)",
            titleEs = "Cristo Redentor del Corcovado",
            artistAndYear = "Paul Landowski & Heitor da Silva Costa, 1931",
            locationEn = "Mount Corcovado, Rio de Janeiro, Brazil",
            locationEs = "Monte Corcovado, Río de Janeiro, Brasil",
            descriptionEn = "Towering Art Deco soapstone statue standing 98 feet tall with arms outstretched in universal embrace and blessing above the mountains and sea.",
            descriptionEs = "Monumental estatua en piedra jabón de 30 metros con los brazos abiertos en abrazo universal y bendición sobre las montañas y el mar.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4f/Christ_the_Redeemer_-_Cristo_Redentor.jpg/760px-Christ_the_Redeemer_-_Cristo_Redentor.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Cristo_Redentor_(Rio_de_Janeiro)"
        ),
        CuratedSacredArtwork(
            id = "statue_st_michael_rome",
            titleEn = "Bronze Statue of Saint Michael the Archangel",
            titleEs = "Estatua de Bronce de San Miguel Arcángel",
            artistAndYear = "Peter Anton von Verschaffelt, 1753",
            locationEn = "Castel Sant'Angelo, Rome, Italy",
            locationEs = "Castillo de Sant'Angelo, Roma, Italia",
            descriptionEn = "Crowning Rome's ancient fortress above the Tiber, commemorating the 590 AD vision of Saint Michael sheathing his sword in sign of God's mercy ending a great plague.",
            descriptionEs = "Corona el Castillo de Sant'Angelo en Roma, conmemorando la visión del año 590 en que San Miguel envainó su espada en señal de misericordia.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Bronze_statue_of_Michael_the_Archangel_at_Castel_Sant%27Angelo.jpg/760px-Bronze_statue_of_Michael_the_Archangel_at_Castel_Sant%27Angelo.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Statues_of_Archangel_Michael"
        ),
        CuratedSacredArtwork(
            id = "statue_michelangelo_david",
            titleEn = "David — Biblical Shepherd King in Marble",
            titleEs = "David — El Joven Pastor Bíblico en Mármol",
            artistAndYear = "Michelangelo Buonarroti, 1501–1504",
            locationEn = "Galleria dell'Accademia, Florence, Italy",
            locationEs = "Galería de la Academia, Florencia, Italia",
            descriptionEn = "Seventeen-foot Renaissance marble sculpture portraying young David pausing in quiet courage and trust in God just before confronting Goliath with his sling.",
            descriptionEs = "Escultura renacentista de cinco metros que retrata al joven David en serena valentía y confianza en Dios antes de enfrentar a Goliat.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_story_david_harp_1798067957855,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/84/Michelangelo%27s_David_2015.jpg/700px-Michelangelo%27s_David_2015.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Michelangelo%27s_David"
        ),
        CuratedSacredArtwork(
            id = "statue_infant_prague",
            titleEn = "Statue of the Infant Jesus of Prague",
            titleEs = "Estatua del Divino Niño Jesús de Praga",
            artistAndYear = "16th-Century Spanish Wax-Coated Wood",
            locationEn = "Church of Our Lady Victorious, Prague",
            locationEs = "Iglesia de Santa María de la Victoria, Praga",
            descriptionEn = "Beloved 19-inch devotional statue of the Child Jesus raising His right hand in blessing while cradling a golden globus cruciger symbolizing peace over all the earth.",
            descriptionEs = "Querida imagen del Niño Jesús alzando su mano derecha para bendecir mientras sostiene el orbe dorado de paz sobre el mundo.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c7/Infant_Jesus_of_Prague.jpg/700px-Infant_Jesus_of_Prague.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Infant_Jesus_of_Prague"
        ),
        CuratedSacredArtwork(
            id = "statue_angel_ponte_sant_angelo",
            titleEn = "Angels of Ponte Sant'Angelo (Bernini Workshop)",
            titleEs = "Ángeles del Puente Sant'Angelo (Taller de Bernini)",
            artistAndYear = "Gian Lorenzo Bernini & Students, 1669",
            locationEn = "Ponte Sant'Angelo, Rome, Italy",
            locationEs = "Puente Sant'Angelo, Roma, Italia",
            descriptionEn = "Ten wind-swept marble angels lining the bridge leading pilgrims toward St. Peter's Basilica, each tenderly bearing a symbol of Christ's Passion.",
            descriptionEs = "Diez ángeles de mármol con vestiduras al viento que escoltan a los peregrinos hacia la Basílica de San Pedro en Roma.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_classical_lourdes_grotto_1798052167724,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bf/Angelo_con_il_cartiglio_INRI_-_Ponte_Sant%27Angelo.jpg/760px-Angelo_con_il_cartiglio_INRI_-_Ponte_Sant%27Angelo.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Angels_of_Ponte_Sant%27Angelo"
        ),
        CuratedSacredArtwork(
            id = "statue_fatima_our_lady",
            titleEn = "Statue of Our Lady of Fátima",
            titleEs = "Imagen de Nuestra Señora de Fátima",
            artistAndYear = "José Ferreira Thedim, 1920",
            locationEn = "Chapel of the Apparitions, Fátima, Portugal",
            locationEs = "Capilla de las Apariciones, Fátima, Portugal",
            descriptionEn = "Carved from Brazilian cedarwood guided by Sister Lúcia's memories of the 1917 apparitions, crowned in gold as a beacon of peace and the Holy Rosary.",
            descriptionEs = "Tallada en cedro del Brasil según el testimonio de Sor Lucía sobre las apariciones de 1917, símbolo mundial de oración por la paz.",
            category = MuseumArtCategory.STATUES,
            fallbackDrawableRes = R.drawable.img_avatar_mary_lourdes_1798070007075,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Nossa_Senhora_de_F%C3%A1tima_-_Capelinha_das_Apari%C3%A7%C3%B5es.jpg/700px-Nossa_Senhora_de_F%C3%A1tima_-_Capelinha_das_Apari%C3%A7%C3%B5es.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Statues_of_Our_Lady_of_F%C3%A1tima"
        ),

        // ==================== SACRED PAINTINGS ====================
        CuratedSacredArtwork(
            id = "paint_fra_angelico_annunciation",
            titleEn = "The Annunciation — Cortona & San Marco Fresco",
            titleEs = "La Anunciación — Fresco de Fra Angélico",
            artistAndYear = "Blessed Fra Angelico, c. 1440–1445",
            locationEn = "Convent of San Marco, Florence, Italy",
            locationEs = "Convento de San Marcos, Florencia, Italia",
            descriptionEn = "Painted in silent prayer by Dominican friar Fra Angelico, uniting luminous rainbow-winged Archangel Gabriel and Mary's serene 'Let it be done unto me.'",
            descriptionEs = "Pintado en oración silenciosa por el Beato Fra Angélico, uniendo las alas tornasoladas de San Gabriel con el sereno 'Sí' de la Virgen María.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_classical_annunciation_1798037954451,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d6/Fra_Angelico_-_The_Annunciation_-_WGA00555.jpg/960px-Fra_Angelico_-_The_Annunciation_-_WGA00555.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Annunciation_by_Fra_Angelico_(San_Marco,_Florence)"
        ),
        CuratedSacredArtwork(
            id = "paint_raphael_sistine_madonna",
            titleEn = "The Sistine Madonna (Madonna Sistina)",
            titleEs = "La Virgen Sixtina (Madonna Sistina)",
            artistAndYear = "Raphael Sanzio, 1512–1514",
            locationEn = "Gemäldegalerie Alte Meister, Dresden",
            locationEs = "Galería de los Maestros Antiguos, Dresde",
            descriptionEn = "High Renaissance oil masterwork showing Mary stepping softly through parted curtains across clouds filled with cherubs, holding the Christ Child with Saint Sixtus and Saint Barbara.",
            descriptionEs = "Obra cumbre del Renacimiento con María caminando sobre nubes rodeadas de querubines junto al Niño Jesús, San Sixto y Santa Bárbara.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_story_nativity_bethlehem_1798067957102,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7a/RAFAEL_-_Madonna_Sixtina_%28Gem%C3%A4ldegalerie_Alter_Meister%2C_Dresden%2C_1513-14._%C3%93leo_sobre_lienzo%2C_265_x_196_cm%29.jpg/760px-RAFAEL_-_Madonna_Sixtina_%28Gem%C3%A4ldegalerie_Alter_Meister%2C_Dresden%2C_1513-14._%C3%93leo_sobre_lienzo%2C_265_x_196_cm%29.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Sistine_Madonna"
        ),
        CuratedSacredArtwork(
            id = "paint_rembrandt_prodigal_son",
            titleEn = "The Return of the Prodigal Son",
            titleEs = "El Regreso del Hijo Pródigo",
            artistAndYear = "Rembrandt van Rijn, c. 1668",
            locationEn = "State Hermitage Museum, St. Petersburg",
            locationEs = "Museo del Hermitage, San Petersburgo",
            descriptionEn = "Rembrandt's final tender masterpiece—warm golden light embraces a weary child kneeling in rags as the Father lays both a strong and a gentle hand upon his shoulders.",
            descriptionEs = "Obra final de Rembrandt donde la luz dorada envuelve al hijo cansado mientras el Padre lo recibe con un abrazo de pura misericordia.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_story_loaves_fishes_1798067979215,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/93/Rembrandt_Harmensz_van_Rijn_-_Return_of_the_Prodigal_Son_-_Google_Art_Project.jpg/760px-Rembrandt_Harmensz_van_Rijn_-_Return_of_the_Prodigal_Son_-_Google_Art_Project.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:The_Return_of_the_Prodigal_Son_(Rembrandt)"
        ),
        CuratedSacredArtwork(
            id = "paint_caravaggio_calling_matthew",
            titleEn = "The Calling of Saint Matthew",
            titleEs = "La Vocación de San Mateo",
            artistAndYear = "Caravaggio, 1599–1600",
            locationEn = "San Luigi dei Francesi, Rome",
            locationEs = "Iglesia de San Luis de los Franceses, Roma",
            descriptionEn = "Dramatic shaft of heavenly sunlight cuts across a dim Roman counting room as Christ points directly toward Matthew—inviting an ordinary sinner to become an Apostle.",
            descriptionEs = "Un rayo dramático de luz celestial cruza la habitación mientras Cristo señala a Mateo, llamando a un corazón común a convertirse en Apóstol.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_classical_good_shepherd_1798037955611,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/48/The_Calling_of_Saint_Matthew-Caravaggo_%281599-1600%29.jpg/960px-The_Calling_of_Saint_Matthew-Caravaggo_%281599-1600%29.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:The_Calling_of_Saint_Matthew_by_Caravaggio"
        ),
        CuratedSacredArtwork(
            id = "paint_leonardo_last_supper",
            titleEn = "The Last Supper (Il Cenacolo)",
            titleEs = "La Última Cena (Il Cenacolo)",
            artistAndYear = "Leonardo da Vinci, 1495–1498",
            locationEn = "Santa Maria delle Grazie, Milan, Italy",
            locationEs = "Santa María delle Grazie, Milán, Italia",
            descriptionEn = "Monumental Renaissance mural uniting architectural perspective directly on the serene face of Jesus at the table where He instituted the Holy Eucharist.",
            descriptionEs = "Mural renacentista cuya perspectiva converge en el rostro sereno de Jesús en la mesa donde instituyó la Sagrada Eucaristía.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_classical_holy_mass_1798052168275,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/48/The_Last_Supper_-_Leonardo_Da_Vinci_-_High_Resolution_32x16.jpg/960px-The_Last_Supper_-_Leonardo_Da_Vinci_-_High_Resolution_32x16.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:The_Last_Supper_(Leonardo_da_Vinci)"
        ),
        CuratedSacredArtwork(
            id = "paint_murillo_immaculate",
            titleEn = "The Immaculate Conception of Los Venerables",
            titleEs = "La Inmaculada Concepción de los Venerables",
            artistAndYear = "Bartolomé Esteban Murillo, c. 1678",
            locationEn = "Museo Nacional del Prado, Madrid",
            locationEs = "Museo Nacional del Prado, Madrid",
            descriptionEn = "Luminous Spanish Golden Age canvas bathed in golden clouds and joyful cherubs celebrating Mary crowned with stars above the crescent moon.",
            descriptionEs = "Obra luminosa del Siglo de Oro español bañada en nubes doradas y querubines celebrando a la Virgen María sobre la luna creciente.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_avatar_mary_guadalupe_1798069984540,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/00/Murillo_-_Inmaculada_Concepci%C3%B3n_de_los_Venerables_%28Museo_del_Prado%2C_1678%29.jpg/720px-Murillo_-_Inmaculada_Concepci%C3%B3n_de_los_Venerables_%28Museo_del_Prado%2C_1678%29.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Immaculate_Conception_by_Murillo"
        ),
        CuratedSacredArtwork(
            id = "paint_michelangelo_creation_adam",
            titleEn = "The Creation of Adam (Sistine Chapel Ceiling)",
            titleEs = "La Creación de Adán (Capilla Sixtina)",
            artistAndYear = "Michelangelo Buonarroti, c. 1511",
            locationEn = "Vatican Museums, Sistine Chapel",
            locationEs = "Museos Vaticanos, Capilla Sixtina",
            descriptionEn = "Iconic ceiling fresco capturing the spark of life passing between the outstretched hand of the Creator and humanity.",
            descriptionEs = "Fresco icónico de la Capilla Sixtina que capta el instante en que la mano de Dios da la chispa de vida a la humanidad.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_story_creation_garden_1798067957974,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5b/Michelangelo_-_Creation_of_Adam_%28cropped%29.jpg/960px-Michelangelo_-_Creation_of_Adam_%28cropped%29.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Sistine_Chapel_ceiling_-_Creation_of_Adam"
        ),
        CuratedSacredArtwork(
            id = "paint_giotto_st_francis_birds",
            titleEn = "Saint Francis Preaching to the Birds",
            titleEs = "San Francisco Predicando a las Aves",
            artistAndYear = "Giotto di Bondone, c. 1297–1299",
            locationEn = "Upper Basilica of Saint Francis, Assisi",
            locationEs = "Basílica Superior de San Francisco, Asís",
            descriptionEn = "Joyful early Renaissance fresco showing Saint Francis bending kindly toward a flock of attentive birds to praise God for feathered wings and open skies.",
            descriptionEs = "Fresco lleno de ternura donde San Francisco se inclina hacia las aves para alabar a Dios por la belleza de toda la creación.",
            category = MuseumArtCategory.PAINTINGS,
            fallbackDrawableRes = R.drawable.img_earth_garden_1798035484558,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/26/Giotto_-_Legend_of_St_Francis_-_-15-_-_Sermon_to_the_Birds.jpg/800px-Giotto_-_Legend_of_St_Francis_-_-15-_-_Sermon_to_the_Birds.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Legend_of_St_Francis_by_Giotto"
        ),

        // ==================== ICONS & STAINED GLASS ====================
        CuratedSacredArtwork(
            id = "icon_rublev_trinity",
            titleEn = "The Holy Trinity (Hospitality of Abraham)",
            titleEs = "La Santísima Trinidad (Ícono de Andrei Rublev)",
            artistAndYear = "Saint Andrei Rublev, c. 1411–1425",
            locationEn = "Trinity Lavra / Tretyakov Heritage Collection",
            locationEs = "Patrimonio de la Tradición Iconográfica",
            descriptionEn = "Pinnacle of Byzantine iconography depicting the three heavenly visitors at Mamre seated around a chalice in an unbroken circle of divine harmony and love.",
            descriptionEs = "Obra cumbre de la iconografía bizantina que muestra a los tres ángeles en torno al cáliz en un círculo eterno de comunión y amor divino.",
            category = MuseumArtCategory.ICONS_GLASS,
            fallbackDrawableRes = R.drawable.img_classical_saints_communion_1798052165971,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0b/Angelsatmamre-trinity-rublev-1410.jpg/740px-Angelsatmamre-trinity-rublev-1410.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Trinity_by_Andrey_Rublev"
        ),
        CuratedSacredArtwork(
            id = "icon_sinai_pantocrator",
            titleEn = "Christ Pantocrator of Mount Sinai",
            titleEs = "Cristo Pantocrátor del Monte Sinaí",
            artistAndYear = "6th-Century Encaustic Icon on Wood",
            locationEn = "Saint Catherine's Monastery, Mount Sinai",
            locationEs = "Monasterio de Santa Catalina, Monte Sinaí",
            descriptionEn = "The oldest surviving icon of Christ Pantocrator—painted in warm beeswax encaustic holding a jeweled Gospel book and offering a timeless blessing.",
            descriptionEs = "El ícono más antiguo conservado de Cristo Pantocrátor, pintado en encáustica sosteniendo los Evangelios y bendiciendo al mundo.",
            category = MuseumArtCategory.ICONS_GLASS,
            fallbackDrawableRes = R.drawable.img_avatar_jesus_radiant_1798070008345,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4a/Spas_vsederzhitel_sinay.jpg/720px-Spas_vsederzhitel_sinay.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Christ_Pantocrator_(Sinai)"
        ),
        CuratedSacredArtwork(
            id = "icon_perpetual_help",
            titleEn = "Icon of Our Lady of Perpetual Help",
            titleEs = "Ícono de Nuestra Señora del Perpetuo Socorro",
            artistAndYear = "15th-Century Cretan Byzantine School",
            locationEn = "Church of Sant'Alfonso, Rome",
            locationEs = "Iglesia de San Alfonso, Roma",
            descriptionEn = "Gold-leaf Byzantine icon of Mary cradling the Child Jesus as Archangels Michael and Gabriel watch tenderly overhead.",
            descriptionEs = "Ícono bizantino en pan de oro de María abrazando al Niño Jesús mientras los Arcángeles Miguel y Gabriel velan a su lado.",
            category = MuseumArtCategory.ICONS_GLASS,
            fallbackDrawableRes = R.drawable.img_avatar_mary_guadalupe_1798069984540,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Our_Lady_of_Perpetual_Help.jpg/740px-Our_Lady_of_Perpetual_Help.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Our_Lady_of_Perpetual_Help"
        ),
        CuratedSacredArtwork(
            id = "glass_sainte_chapelle",
            titleEn = "Sainte-Chapelle Royal Stained Glass Windows",
            titleEs = "Vitrales Góticos de la Sainte-Chapelle",
            artistAndYear = "1242–1248 • Commissioned by St. Louis IX",
            locationEn = "Île de la Cité, Paris, France",
            locationEs = "Île de la Cité, París, Francia",
            descriptionEn = "Over 1,100 jewel-like medieval stained-glass scenes spanning fifteen 50-foot lancets—illustrating the entire story of Scripture from Genesis to Revelation in sapphire and ruby light.",
            descriptionEs = "Más de 1,100 escenas medievales en vitral que narran toda la Historia Sagrada desde el Génesis hasta el Apocalipsis en luz de zafiro y rubí.",
            category = MuseumArtCategory.ICONS_GLASS,
            fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/Sainte_Chapelle_-_Upper_level_1.jpg/760px-Sainte_Chapelle_-_Upper_level_1.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Stained_glass_windows_in_Sainte-Chapelle"
        ),
        CuratedSacredArtwork(
            id = "glass_chartres_rose",
            titleEn = "Chartres Cathedral North Rose Window",
            titleEs = "Rosetón Norte de la Catedral de Chartres",
            artistAndYear = "c. 1230–1235 • Chartres Blue Glass",
            locationEn = "Chartres Cathedral, France",
            locationEs = "Catedral de Chartres, Francia",
            descriptionEn = "Famous medieval rose window celebrating the Virgin and Child at the center encircled by doves, angels, and Old Testament kings and prophets.",
            descriptionEs = "Célebre rosetón gótico en azul de Chartres que glorifica a la Virgen y al Niño rodeados de palomas, ángeles y profetas.",
            category = MuseumArtCategory.ICONS_GLASS,
            fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Chartres_Cathedral_North_Rose_Window.jpg/800px-Chartres_Cathedral_North_Rose_Window.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Rose_windows_of_Chartres_Cathedral"
        ),

        // ==================== CATHEDRALS & ALTARS ====================
        CuratedSacredArtwork(
            id = "cathedral_ghent_altarpiece",
            titleEn = "The Ghent Altarpiece (Adoration of the Mystic Lamb)",
            titleEs = "Políptico de Gante (La Adoración del Cordero Místico)",
            artistAndYear = "Hubert & Jan van Eyck, 1432",
            locationEn = "St. Bavo's Cathedral, Ghent, Belgium",
            locationEs = "Catedral de San Bavón, Gante, Bélgica",
            descriptionEn = "Twelve-panel oil polyptych shimmering with microscopic floral detail, singing angels, and saints gathering from every nation around the Fountain of Life.",
            descriptionEs = "Retablo de doce paneles de extraordinaria luminosidad donde ángeles cantores y santos de todas las naciones se reúnen en torno a la Fuente de Vida.",
            category = MuseumArtCategory.CATHEDRALS,
            fallbackDrawableRes = R.drawable.img_classical_saints_communion_1798052165971,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ed/Retable_de_l%27Agneau_mystique.jpg/960px-Retable_de_l%27Agneau_mystique.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Ghent_Altarpiece"
        ),
        CuratedSacredArtwork(
            id = "cathedral_st_peters_baldacchino",
            titleEn = "St. Peter's Basilica High Altar & Baldacchino",
            titleEs = "Altar Mayor y Baldaquino de San Pedro",
            artistAndYear = "Gian Lorenzo Bernini, 1624–1633",
            locationEn = "St. Peter's Basilica, Vatican City",
            locationEs = "Basílica de San Pedro, Ciudad del Vaticano",
            descriptionEn = "Ninety-five-foot gilded bronze canopy rising directly above Saint Peter's tomb beneath Michelangelo's soaring sunlit dome.",
            descriptionEs = "Baldaquino de bronce dorado de 29 metros que se alza sobre la tumba del Apóstol San Pedro bajo la cúpula luminosa de Miguel Ángel.",
            category = MuseumArtCategory.CATHEDRALS,
            fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f8/St._Peter%27s_Basilica_Baldacchino.jpg/760px-St._Peter%27s_Basilica_Baldacchino.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Saint_Peter%27s_Baldachin"
        ),
        CuratedSacredArtwork(
            id = "cathedral_sagrada_familia",
            titleEn = "Basílica de la Sagrada Família Forest of Light",
            titleEs = "Basílica de la Sagrada Familia — Bosque de Luz",
            artistAndYear = "Venerable Antoni Gaudí, begun 1882",
            locationEn = "Barcelona, Spain",
            locationEs = "Barcelona, España",
            descriptionEn = "Branching stone tree-columns and rainbow stained-glass walls designed by Antoni Gaudí to echo God's living forest in prayerful stone and sunlight.",
            descriptionEs = "Columnas arbóreas de piedra y vitrales arcoíris diseñados por el Venerable Antoni Gaudí como un bosque vivo de oración y luz.",
            category = MuseumArtCategory.CATHEDRALS,
            fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            remoteHdUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Sagrada_Familia_nave_roof_detail.jpg/800px-Sagrada_Familia_nave_roof_detail.jpg",
            sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Interior_of_Sagrada_Fam%C3%ADlia"
        )
    )

    val curatedArtworks: List<CuratedSacredArtwork> by lazy {
        (coreArtworks + OfflineSacredMuseumExpansionData.extraCuratedArtworks + WebAppCatalogSyncLoader.museumArtworksDelta)
            .distinctBy { it.id }
    }

    /**
     * 28 Legendary Historical Illuminated Manuscripts & Ancient Bibles —
     * each ships with curated high-res original folios ready offline/online PLUS connects
     * directly to its full Wikimedia Commons archive category so users can scroll page-by-page
     * through dozens to hundreds of real scanned folios!
     */
    private val coreManuscripts: List<HistoricalManuscriptCodex> = listOf(
        HistoricalManuscriptCodex(
            id = "ms_book_of_kells",
            titleEn = "The Book of Kells (Codex Cenannensis)",
            titleEs = "El Libro de Kells (Codex Cenannensis)",
            dateAndOriginEn = "c. 800 AD • Iona & Kells, Ireland",
            dateAndOriginEs = "c. 800 d. C. • Iona y Kells, Irlanda",
            calligraphyStyleEn = "Insular Majuscule Calligraphy • Gold, Lapis Lazuli & Celtic Knotwork",
            calligraphyStyleEs = "Caligrafía Mayúscula Insular • Oro, Lapislázuli y Entrelazado Celta",
            libraryEn = "Trinity College Library, Dublin",
            libraryEs = "Biblioteca del Trinity College, Dublín",
            summaryEn = "Ireland's national treasure: an illuminated Latin Gospel manuscript famed for microscopic Celtic spirals, angels, peacocks, and the dazzling Chi Rho monogram of Christ's name.",
            summaryEs = "Tesoro medieval irlandés de los cuatro Evangelios en latín, célebre por sus espirales celtas microscópicas, ángeles y el resplandeciente monograma Chi Rho de Cristo.",
            officialArchiveUrl = "https://digitalcollections.tcd.ie/concern/works/hm50tr726",
            commonsCategory = "Category:Book_of_Kells",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "kells_chi_rho",
                    folioTitle = "Folio 34r — The Chi Rho Monogram (XPI)",
                    captionEn = "The most famous illuminated page in medieval art: the Greek initials of Christ (Chi-Rho-Iota) opening Matthew 1:18, woven with hidden angels, moths, and golden spirals.",
                    captionEs = "La página iluminada más célebre del arte medieval: las iniciales griegas de Cristo (Chi-Rho-Iota) al inicio de Mateo 1:18, entretejidas con ángeles y espirales doradas.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/25/KellsFol034rChiRhoMonogram.jpg/900px-KellsFol034rChiRhoMonogram.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:KellsFol034rChiRhoMonogram.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                ),
                ManuscriptFolioPage(
                    id = "kells_virgin_child",
                    folioTitle = "Folio 7v — Virgin Mary & Christ Child Enthroned",
                    captionEn = "The oldest surviving full-page image of the Virgin and Child in a Western Gospel manuscript, surrounded by four protective winged angels.",
                    captionEs = "La imagen a página completa más antigua conservada de la Virgen y el Niño en un Evangelio occidental, rodeada de cuatro ángeles.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3a/KellsFol007vMadonnaChild.jpg/900px-KellsFol007vMadonnaChild.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:KellsFol007vMadonnaChild.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                ),
                ManuscriptFolioPage(
                    id = "kells_st_john",
                    folioTitle = "Folio 291v — Portrait of Saint John the Evangelist",
                    captionEn = "Full-page geometric portrait of Saint John holding his quill and Gospel book within an ornate jewel-colored Insular frame.",
                    captionEs = "Retrato geométrico de San Juan Evangelista sosteniendo su pluma y su Evangelio dentro de un marco celta lleno de color.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/59/KellsFol291vPortraitJohn.jpg/900px-KellsFol291vPortraitJohn.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:KellsFol291vPortraitJohn.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                ),
                ManuscriptFolioPage(
                    id = "kells_in_principio",
                    folioTitle = "Folio 292r — 'In Principio' (Gospel of John)",
                    captionEn = "Soaring illuminated calligraphy opening 'In the beginning was the Word' (John 1:1) with intricate ribbon interlace.",
                    captionEs = "Caligrafía monumental iluminada que abre 'En el principio existía la Palabra' (Juan 1:1) con delicados lazos de tinta y color.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/75/KellsFol292rIncipJohn.jpg/900px-KellsFol292rIncipJohn.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:KellsFol292rIncipJohn.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_gutenberg_bible",
            titleEn = "The Gutenberg Bible (42-Line Illuminated Edition)",
            titleEs = "La Biblia de Gutenberg (Edición Iluminada de 42 Líneas)",
            dateAndOriginEn = "1455 • Mainz, Germany",
            dateAndOriginEs = "1455 • Maguncia, Alemania",
            calligraphyStyleEn = "Gothic Textura Blackletter Type with Hand-Painted Gold Floral Illumination",
            calligraphyStyleEs = "Tipografía Gótica Textura con Miniaturas Florales en Pan de Oro Pintadas a Mano",
            libraryEn = "Library of Congress / British Library / Staatsbibliothek Berlin",
            libraryEs = "Biblioteca del Congreso / Biblioteca Británica / Berlín",
            summaryEn = "Johannes Gutenberg's landmark first printed Bible—where crisp two-column Gothic calligraphy meets hand-gilded illuminator vines, birds, and scarlet rubricated capitals.",
            summaryEs = "La histórica primera Biblia impresa por Johannes Gutenberg, uniendo tipografía gótica en dos columnas con bordes dorados, flores y aves pintadas a mano.",
            officialArchiveUrl = "https://www.loc.gov/exhibits/bibles/the-gutenberg-bible.html",
            commonsCategory = "Category:Gutenberg_Bible",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "gutenberg_genesis",
                    folioTitle = "Genesis 1 — 'In Principio Creavit Deus'",
                    captionEn = "Opening of Genesis illuminated with hand-painted acanthus scrolls, shimmering burnished gold leaf, and scarlet hand-rubricated initials.",
                    captionEs = "Inicio del Génesis iluminado con hojas de acanto pintadas a mano, pan de oro bruñido e iniciales en rojo bermellón.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b6/Gutenberg_Bible%2C_Lenox_Copy%2C_New_York_Public_Library%2C_2009._Pic_01.jpg/900px-Gutenberg_Bible%2C_Lenox_Copy%2C_New_York_Public_Library%2C_2009._Pic_01.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Gutenberg_Bible",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                ),
                ManuscriptFolioPage(
                    id = "gutenberg_jerome_prologue",
                    folioTitle = "Folio 1r — St. Jerome's Epistle Prologue",
                    captionEn = "The celebrated Berlin vellum copy decorated with peacocks, roses, and delicate marginal calligraphy around Gutenberg's 42-line columns.",
                    captionEs = "El célebre ejemplar en pergamino decorado con pavos reales, rosas y delicadas cenefas alrededor de las 42 líneas de Gutenberg.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a2/Gutenberg_bible_Old_Testament_Epistle_of_St_Jerome.jpg/900px-Gutenberg_bible_Old_Testament_Epistle_of_St_Jerome.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:Gutenberg_bible_Old_Testament_Epistle_of_St_Jerome.jpg",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_lindisfarne_gospels",
            titleEn = "The Lindisfarne Gospels",
            titleEs = "Los Evangelios de Lindisfarne",
            dateAndOriginEn = "c. 715 AD • Lindisfarne Abbey, Northumbria",
            dateAndOriginEs = "c. 715 d. C. • Abadía de Lindisfarne, Inglaterra",
            calligraphyStyleEn = "Insular Half-Uncial Latin + Earliest Old English Interlinear Translation",
            calligraphyStyleEs = "Semiuncial Insular Latina + Primera Traducción Interlineal al Inglés Antiguo",
            libraryEn = "The British Library, London",
            libraryEs = "Biblioteca Británica, Londres",
            summaryEn = "Crafted in solitary devotion by Bishop Eadfrith—featuring mesmerizing cross-carpet pages built from compass-drawn geometry and hundreds of interlaced golden birds.",
            summaryEs = "Creado en oración por el obispo Eadfrith, célebre por sus páginas-tapiz con cruces geométricas y cientos de aves doradas entrelazadas.",
            officialArchiveUrl = "https://www.bl.uk/collection-items/lindisfarne-gospels",
            commonsCategory = "Category:Lindisfarne_Gospels",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "lindisfarne_carpet",
                    folioTitle = "Folio 26v — Cross-Carpet Page (Gospel of Matthew)",
                    captionEn = "Dazzling geometric tapestry cross woven from red, emerald, lapis, and gold animal interlace.",
                    captionEs = "Deslumbrante página-tapiz con una cruz tejida en trazos rojos, esmeralda, azul y oro.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/64/Lindisfarne_Fol26v_Cross_Carpet.jpg/850px-Lindisfarne_Fol26v_Cross_Carpet.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:Lindisfarne_Fol26v_Cross_Carpet.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                ),
                ManuscriptFolioPage(
                    id = "lindisfarne_matthew_incipit",
                    folioTitle = "Folio 27r — 'Liber Generationis' Incipit",
                    captionEn = "Magnificent opening of St. Matthew's Gospel showing both Latin calligraphy and Aldred's 10th-century Old English gloss written gently between the lines.",
                    captionEs = "Magnífico inicio del Evangelio de San Mateo mostrando la caligrafía latina y la glosa en inglés antiguo entre líneas.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/45/Lindisfarne_StMatthew_Incipit_f27r.jpg/850px-Lindisfarne_StMatthew_Incipit_f27r.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:Lindisfarne_StMatthew_Incipit_f27r.jpg",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_tres_riches_heures",
            titleEn = "Les Très Riches Heures du Duc de Berry",
            titleEs = "Las Muy Ricas Horas del Duque de Berry",
            dateAndOriginEn = "c. 1412–1416 • Bourges, France",
            dateAndOriginEs = "c. 1412–1416 • Bourges, Francia",
            calligraphyStyleEn = "International Gothic Book of Hours • Ultramarine & Gold Leaf Miniatures",
            calligraphyStyleEs = "Libro de Horas Gótico Internacional • Miniaturas en Azul Ultramar y Oro",
            libraryEn = "Musée Condé, Château de Chantilly",
            libraryEs = "Museo Condé, Castillo de Chantilly",
            summaryEn = "The jewel of Gothic prayer books painted by the Limbourg brothers—filled with luminous lapis lazuli skies, biblical scenes, prayers of the Virgin, and seasonal calendar art.",
            summaryEs = "La joya de los libros de horas góticos pintada por los hermanos Limbourg, con cielos en lapislázuli, escenas bíblicas y oraciones marianas.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Tr%C3%A8s_Riches_Heures_du_Duc_de_Berry",
            commonsCategory = "Category:Très_Riches_Heures_du_Duc_de_Berry",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "trh_annunciation",
                    folioTitle = "Folio 26r — The Annunciation to Mary",
                    captionEn = "Radiant ultramarine vaulting and gilded Gothic tracery framing Archangel Gabriel greeting the Virgin Mary.",
                    captionEs = "Bóvedas azul ultramar y arcos góticos dorados enmarcando la Anunciación a la Virgen María.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Folio_26r_-_The_Annunciation.jpg/850px-Folio_26r_-_The_Annunciation.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:Folio_26r_-_The_Annunciation.jpg",
                    fallbackDrawableRes = R.drawable.img_classical_annunciation_1798037954451
                ),
                ManuscriptFolioPage(
                    id = "trh_eden",
                    folioTitle = "Folio 25v — The Garden of Eden",
                    captionEn = "Encircled walled paradise painted with a Gothic golden fountain of life, emerald meadows, and luminous dawn skies.",
                    captionEs = "Jardín del Edén pintado con una fuente dorada de la vida, praderas esmeralda y cielos luminosos.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/60/Folio_25v_-_The_Garden_of_Eden.jpg/850px-Folio_25v_-_The_Garden_of_Eden.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/File:Folio_25v_-_The_Garden_of_Eden.jpg",
                    fallbackDrawableRes = R.drawable.img_story_creation_garden_1798067957974
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_codex_sinaiticus",
            titleEn = "Codex Sinaiticus (4th-Century Complete New Testament)",
            titleEs = "Códice Sinaítico (Nuevo Testamento Completo del Siglo IV)",
            dateAndOriginEn = "c. 330–360 AD • Ancient Mediterranean / Mount Sinai",
            dateAndOriginEs = "c. 330–360 d. C. • Monasterio de Santa Catalina, Sinaí",
            calligraphyStyleEn = "Biblical Greek Majuscule (Four-Column Scriptio Continua on Parchment)",
            calligraphyStyleEs = "Mayúscula Griega Bíblica (Cuatro Columnas en Pergamino)",
            libraryEn = "British Library & St. Catherine's Monastery Digital Project",
            libraryEs = "Biblioteca Británica y Monasterio de Santa Catalina",
            summaryEn = "One of the world's oldest surviving hand-copied Greek Bibles—written in poised four-column calligraphy on fine calfskin parchment more than 1,650 years ago.",
            summaryEs = "Una de las Biblias griegas manuscritas más antiguas del mundo, copiada a cuatro columnas sobre fino pergamino hace más de 1,650 años.",
            officialArchiveUrl = "https://codexsinaiticus.org/en/",
            commonsCategory = "Category:Codex_Sinaiticus",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "sinaiticus_esther",
                    folioTitle = "Codex Sinaiticus — Four-Column Greek Parchment Spread",
                    captionEn = "Extraordinarily even 4th-century Greek uncial calligraphy arranged in four crisp columns per parchment leaf.",
                    captionEs = "Caligrafía griega uncial del siglo IV dispuesta en cuatro columnas impecables por folio.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/da/Codex_Sinaiticus_open_full.jpg/960px-Codex_Sinaiticus_open_full.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Sinaiticus",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_codex_vaticanus",
            titleEn = "Codex Vaticanus (Vat. gr. 1209)",
            titleEs = "Códice Vaticano (Vat. gr. 1209)",
            dateAndOriginEn = "c. 300–325 AD • Vatican Apostolic Library",
            dateAndOriginEs = "c. 300–325 d. C. • Biblioteca Apostólica Vaticana",
            calligraphyStyleEn = "Early 4th-Century Three-Column Greek Uncial on Fine Vellum",
            calligraphyStyleEs = "Uncial Griega del Siglo IV a Tres Columnas en Vitela Fina",
            libraryEn = "Biblioteca Apostolica Vaticana (DigiVatLib)",
            libraryEs = "Biblioteca Apostólica Vaticana (DigiVatLib)",
            summaryEn = "Treasured in the Vatican Library since at least 1475, Codex Vaticanus is among the oldest and most prized complete Greek Bible manuscripts in existence.",
            summaryEs = "Custodiado en la Biblioteca Vaticana desde al menos 1475, es uno de los manuscritos bíblicos griegos más antiguos y valiosos del mundo.",
            officialArchiveUrl = "https://digi.vatlib.it/view/MSS_Vat.gr.1209",
            commonsCategory = "Category:Codex_Vaticanus",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "vaticanus_hebrews",
                    folioTitle = "Codex Vaticanus — Three-Column Greek Folio",
                    captionEn = "Serene three-column parchment page preserving ancient Scripture in timeless Greek uncial letters.",
                    captionEs = "Serena página en pergamino a tres columnas conservando las Sagradas Escrituras en letras unciales griegas.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5d/Codex_Vaticanus_B%2C_2Thess._3%2C11-18%2C_Hebr._1%2C1-2%2C2.jpg/900px-Codex_Vaticanus_B%2C_2Thess._3%2C11-18%2C_Hebr._1%2C1-2%2C2.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Vaticanus",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_codex_aureus_lorsch",
            titleEn = "Codex Aureus of Lorsch (The Golden Gospels)",
            titleEs = "Códice Áureo de Lorsch (Evangelios de Oro)",
            dateAndOriginEn = "c. 778–820 AD • Charlemagne's Court School",
            dateAndOriginEs = "c. 778–820 d. C. • Escuela Palatina de Carlomagno",
            calligraphyStyleEn = "Entirely Hand-Written in Liquid Gold Ink & Purple-Dyed Vellum",
            calligraphyStyleEs = "Escrito Íntegramente en Tinta de Oro Líquido y Vitela Púrpura",
            libraryEn = "Vatican Apostolic Library & Batthyaneum Library",
            libraryEs = "Biblioteca Vaticana y Biblioteca Batthyaneum",
            summaryEn = "A breathtaking Carolingian Gospel book whose entire Latin text glimmers in real gold ink framed by Romanesque arches and radiant Evangelist portraits.",
            summaryEs = "Impresionante Evangeliario carolingio escrito por completo en auténtica tinta de oro con arcos románicos y retratos dorados de los Evangelistas.",
            officialArchiveUrl = "https://bibliotheca-laureshamensis-digital.de/en/index.html",
            commonsCategory = "Category:Codex_Aureus_of_Lorsch",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "lorsch_christ_majesty",
                    folioTitle = "Codex Aureus — Christ in Majesty & Gold Script",
                    captionEn = "Imperial purple-and-gold illumination of Christ blessing from His heavenly throne amid the four winged symbols of the Gospels.",
                    captionEs = "Iluminación imperial en púrpura y oro de Cristo en Majestad rodeado de los cuatro símbolos de los Evangelios.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Lorscher_Evangeliar_Christus_in_der_Mandorla.jpg/850px-Lorscher_Evangeliar_Christus_in_der_Mandorla.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Aureus_of_Lorsch",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_winchester_bible",
            titleEn = "The Winchester Bible",
            titleEs = "La Biblia de Winchester",
            dateAndOriginEn = "c. 1160–1175 • Winchester Cathedral, England",
            dateAndOriginEs = "c. 1160–1175 • Catedral de Winchester, Inglaterra",
            calligraphyStyleEn = "Monumental Romanesque Protogothic Script • Lapis & Gold Historiated Initials",
            calligraphyStyleEs = "Escritura Románica Monumental • Iniciales Historiadas en Oro y Lapislázuli",
            libraryEn = "Winchester Cathedral Library",
            libraryEs = "Biblioteca de la Catedral de Winchester",
            summaryEn = "England's grandest surviving 12th-century Bible, famous for towering illuminated opening letters packed with vividly painted Old and New Testament stories.",
            summaryEs = "La Biblia románica más majestuosa del siglo XII, célebre por sus enormes iniciales iluminadas llenas de historias bíblicas en oro y azul.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Winchester_Bible",
            commonsCategory = "Category:Winchester_Bible",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "winchester_jeremiah",
                    folioTitle = "Winchester Bible — Illuminated Initial of Prophet Jeremiah",
                    captionEn = "Jewel-bright Romanesque miniature tucked directly inside the gold initial letter opening the Book of Jeremiah.",
                    captionEs = "Miniatura románica repleta de color engastada dentro de la letra inicial dorada del Libro de Jeremías.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/75/Winchester_Bible_f148r_Jeremiah.jpg/850px-Winchester_Bible_f148r_Jeremiah.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Winchester_Bible",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_catherine_cleves",
            titleEn = "The Hours of Catherine of Cleves",
            titleEs = "El Libro de Horas de Catalina de Cléveris",
            dateAndOriginEn = "c. 1440 • Utrecht, Netherlands",
            dateAndOriginEs = "c. 1440 • Utrecht, Países Bajos",
            calligraphyStyleEn = "Dutch Gothic Textualis • Storytelling Floral & Saintly Borders",
            calligraphyStyleEs = "Gótica Textualis Neerlandesa • Cenefas de Flores, Aves y Santos",
            libraryEn = "The Morgan Library & Museum, New York",
            libraryEs = "Biblioteca y Museo Morgan, Nueva York",
            summaryEn = "Renowned for 157 luminous miniatures full of warm human charm—showing the Holy Family at home in Nazareth, St. Joseph working as a carpenter, and angels playing harps.",
            summaryEs = "Célebre por sus 157 miniaturas llenas de calidez humana: la Sagrada Familia en Nazaret, San José carpintero y ángeles tocando arpas.",
            officialArchiveUrl = "https://www.themorgan.org/collection/Hours-of-Catherine-of-Cleves",
            commonsCategory = "Category:Hours_of_Catherine_of_Cleves",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "cleves_holy_family",
                    folioTitle = "Hours of Catherine of Cleves — Holy Family at Supper",
                    captionEn = "Heartwarming 15th-century miniature depicting the Virgin Mary, St. Joseph, and young Jesus sharing a cozy hearthside meal.",
                    captionEs = "Tierna miniatura del siglo XV que muestra a la Virgen María, San José y el Niño Jesús compartiendo el hogar en Nazaret.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a3/Hours_of_Catherine_of_Cleves_-_Holy_Family_at_Supper.jpg/850px-Hours_of_Catherine_of_Cleves_-_Holy_Family_at_Supper.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Hours_of_Catherine_of_Cleves",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_dead_sea_scrolls",
            titleEn = "The Dead Sea Scrolls — Great Isaiah Scroll",
            titleEs = "Los Rollos del Mar Muerto — Gran Rollo de Isaías",
            dateAndOriginEn = "c. 125 BC • Qumran Caves, Judea",
            dateAndOriginEs = "c. 125 a. C. • Cuevas de Qumrán, Judea",
            calligraphyStyleEn = "Ancient Square Hebrew Bookhand on Sewn Parchment Sheets",
            calligraphyStyleEs = "Caligrafía Hebrea Antigua sobre Láminas de Pergamino Cosidas",
            libraryEn = "Israel Museum (Digital Dead Sea Scrolls)",
            libraryEs = "Museo de Israel (Rollos Digitales del Mar Muerto)",
            summaryEn = "Over 2,100 years old and remarkably intact—all 66 chapters of the Prophet Isaiah handwritten a century before the birth of Jesus.",
            summaryEs = "Con más de 2,100 años y asombrosamente intacto: los 66 capítulos del profeta Isaías escritos a mano un siglo antes del nacimiento de Jesús.",
            officialArchiveUrl = "https://dss.collections.imj.org.il/isaiah",
            commonsCategory = "Category:Dead_Sea_Scrolls",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "dss_isaiah_scroll",
                    folioTitle = "Great Isaiah Scroll (1QIsa-a) — Ancient Hebrew Columns",
                    captionEn = "Original 2nd-century BC parchment columns preserving Isaiah's prophecies of peace and hope.",
                    captionEs = "Columnas originales del siglo II a. C. conservando las profecías de paz y esperanza de Isaías.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Great_Isaiah_Scroll_Ch_53.jpg/960px-Great_Isaiah_Scroll_Ch_53.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Dead_Sea_Scrolls",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_rossano_gospels",
            titleEn = "Rossano Gospels (Codex Purpureus Rossanensis)",
            titleEs = "Evangelios de Rossano (Códice Púrpura)",
            dateAndOriginEn = "6th Century AD • Byzantine Syria / Calabria",
            dateAndOriginEs = "Siglo VI d. C. • Tradición Bizantina / Calabria",
            calligraphyStyleEn = "Silver & Gold Greek Uncial Calligraphy on Imperial Purple Parchment",
            calligraphyStyleEs = "Caligrafía Griega en Tinta de Plata y Oro sobre Pergamino Púrpura",
            libraryEn = "Diocesan Museum of Rossano (UNESCO Memory of the World)",
            libraryEs = "Museo Diocesano de Rossano (Patrimonio UNESCO)",
            summaryEn = "One of the earliest illustrated New Testament manuscripts on earth—every page dyed royal purple and lettered in gleaming silver and gold ink.",
            summaryEs = "Uno de los manuscritos ilustrados del Nuevo Testamento más antiguos del mundo, teñido en púrpura imperial y caligrafiado en plata y oro.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Rossano_Gospels",
            commonsCategory = "Category:Rossano_Gospels",
            coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "rossano_good_samaritan",
                    folioTitle = "Rossano Gospels — The Parable of the Good Samaritan",
                    captionEn = "6th-century narrative miniature on purple vellum illustrating Christ's parable of compassionate mercy.",
                    captionEs = "Miniatura narrativa del siglo VI sobre pergamino púrpura ilustrando la parábola del Buen Samaritano.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/87/RossanoGospelsFolio007vGoodSamaritan.jpg/850px-RossanoGospelsFolio007vGoodSamaritan.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Rossano_Gospels",
                    fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_aberdeen_psalter_bibles",
            titleEn = "Illuminated Medieval Psalters & Vatican Bibles",
            titleEs = "Salterios Iluminados y Biblias Históricas Medievales",
            dateAndOriginEn = "12th–15th Centuries • Europe & Vatican Archives",
            dateAndOriginEs = "Siglos XII–XV • Europa y Archivos Vaticanos",
            calligraphyStyleEn = "Gothic Calligraphy, Burnished Gold Capitals & Musical Neumes",
            calligraphyStyleEs = "Caligrafía Gótica, Iniciales en Oro Bruñido y Neumas Musicales",
            libraryEn = "Wikimedia Commons Illuminated Bibles & Vatican DigiVatLib",
            libraryEs = "Wikimedia Commons Biblias Iluminadas y DigiVatLib",
            summaryEn = "Explore hundreds of richly gilded medieval Bible leaves, illuminated Psalms, choir books, and monastic calligraphy pages from cathedrals across Europe.",
            summaryEs = "Explora cientos de folios de Biblias medievales doradas, salterios iluminados y libros corales de catedrales europeas.",
            officialArchiveUrl = "https://digi.vatlib.it/",
            commonsCategory = "Category:Illuminated_Bibles",
            coverDrawableRes = R.drawable.img_sacred_hearth_1798035481162,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "illuminated_bible_sample",
                    folioTitle = "Medieval Illuminated Bible — Gold-Leaf Calligraphy Folio",
                    captionEn = "Authentic monastic craftsmanship blending burnished gold capitals, floral marginalia, and sacred Latin verse.",
                    captionEs = "Artesanía monástica medieval combinando iniciales en oro bruñido, cenefas florales y versículos sagrados.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b7/Bible_historiale_-_BNF_Fr.159_f.1.jpg/850px-Bible_historiale_-_BNF_Fr.159_f.1.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Illuminated_Bibles",
                    fallbackDrawableRes = R.drawable.img_sacred_hearth_1798035481162
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_garima_gospels_ethiopian",
            titleEn = "The Garima Gospels (Oldest Ethiopian Ge'ez Bible)",
            titleEs = "Los Evangelios de Garima (Biblia Etíope Ge'ez Más Antigua)",
            dateAndOriginEn = "c. 390–660 AD • Abba Garima Monastery, Tigray, Ethiopia",
            dateAndOriginEs = "c. 390–660 d. C. • Monasterio Abba Garima, Etiopía",
            calligraphyStyleEn = "Ancient Classical Ge'ez Script with Luminous Ethiopian Canon Tables",
            calligraphyStyleEs = "Escritura Antigua Ge'ez con Tablas Canónicas Iluminadas",
            libraryEn = "Abba Garima Monastery Heritage Archive (UNESCO Heritage)",
            libraryEs = "Archivo del Monasterio Abba Garima (Patrimonio Etíope)",
            summaryEn = "The world's earliest surviving complete illuminated Christian Gospel manuscripts—hand-lettered in ancient Ethiopian Ge'ez with radiant portraits of the Evangelists and gilded arches.",
            summaryEs = "Los manuscritos iluminados completos de los Evangelios más antiguos del mundo, escritos a mano en antiguo Ge'ez etíope con retratos de los Evangelistas y arcos dorados.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Garima_Gospels",
            commonsCategory = "Category:Garima_Gospels",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "garima_canon_table",
                    folioTitle = "Garima Gospels — Ancient Illuminated Ethiopian Canon Table",
                    captionEn = "5th–6th century Ge'ez manuscript folio crowned with birds, botanical arches, and luminous pigments.",
                    captionEs = "Folio etíope del siglo V–VI adornado con aves, arcos florales y pigmentos minerales.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Garima_Gospels_canon_table.jpg/800px-Garima_Gospels_canon_table.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Garima_Gospels",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_rabbula_gospels_aramaic",
            titleEn = "The Rabbula Gospels (Ancient Syriac Aramaic)",
            titleEs = "Los Evangelios de Rábula (Arameo Siríaco Antiguo)",
            dateAndOriginEn = "586 AD • Monastery of St. John of Zagba (Syria)",
            dateAndOriginEs = "586 d. C. • Monasterio de San Juan de Zagba (Siria)",
            calligraphyStyleEn = "Classical Syriac Aramaic Estrangela Script & Luminous Miniatures",
            calligraphyStyleEs = "Caligrafía Aramea Siríaca Estrangela con Miniaturas Luminosas",
            libraryEn = "Biblioteca Medicea Laurenziana, Florence",
            libraryEs = "Biblioteca Laurenciana, Florencia",
            summaryEn = "One of the finest ancient Aramaic-Syriac Peshitta Gospel books ever created—dated precisely to 586 AD by the monk Rabbula with vivid Ascension, Pentecost, and Annunciation paintings.",
            summaryEs = "Una de las joyas más antiguas de los Evangelios en arameo siríaco Peshitta, fechada en 586 d. C. por el monje Rábula.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Rabbula_Gospels",
            commonsCategory = "Category:Rabbula_Gospels",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "rabbula_ascension",
                    folioTitle = "Rabbula Gospels (586 AD) — Syriac Aramaic Miniature",
                    captionEn = "Original 6th-century Syriac Aramaic illumination depicting Christ, Holy Mother Mary, and the Apostles.",
                    captionEs = "Iluminación original del siglo VI en arameo siríaco con Cristo, la Virgen María y los Apóstoles.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7f/RabbulaGospelsFolio13vAscension.jpg/800px-RabbulaGospelsFolio13vAscension.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Rabbula_Gospels",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_syriac_peshitta_aramaic",
            titleEn = "Ancient Syriac Peshitta Bible Manuscripts (Aramaic)",
            titleEs = "Manuscritos Antiguos de la Biblia Peshitta (Arameo)",
            dateAndOriginEn = "5th–11th Centuries AD • Mesopotamia & Near East",
            dateAndOriginEs = "Siglos V–XI d. C. • Mesopotamia y Oriente Próximo",
            calligraphyStyleEn = "Aramaic Estrangela & Serto Calligraphy on Vellum",
            calligraphyStyleEs = "Caligrafía Aramea Estrangela y Serto sobre Pergamino",
            libraryEn = "British Library & Wikimedia Syriac Archives",
            libraryEs = "Biblioteca Británica y Archivos Siríacos",
            summaryEn = "Original handwritten Aramaic Bibles closely mirroring the native language spoken by Jesus in Galilee, preserved faithfully by Syriac churches for nearly two millennia.",
            summaryEs = "Biblias manuscritas en arameo muy cercanas al idioma hablado por Jesús en Galilea, preservadas durante casi dos milenios.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Peshitta",
            commonsCategory = "Category:Peshitta",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "peshitta_ms_leaf",
                    folioTitle = "Syriac Peshitta (464 AD, British Library Add. 14425)",
                    captionEn = "The oldest dated Biblical manuscript in any language—ancient Aramaic columns penned in 464 AD.",
                    captionEs = "El manuscrito bíblico fechado más antiguo en cualquier idioma: columnas arameas copiadas en el año 464 d. C.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/14/British_Library_Add_MS_14425.jpg/800px-British_Library_Add_MS_14425.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Peshitta",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_codex_alexandrinus_greek",
            titleEn = "Codex Alexandrinus (5th-Century Greek Bible)",
            titleEs = "Códice Alejandrino (Biblia Griega del Siglo V)",
            dateAndOriginEn = "c. 400–440 AD • Alexandria, Egypt",
            dateAndOriginEs = "c. 400–440 d. C. • Alejandría, Egipto",
            calligraphyStyleEn = "Early Greek Uncial Majuscule Script in Two Columns",
            calligraphyStyleEs = "Escritura Griega Uncial Temprana en Dos Columnas",
            libraryEn = "The British Library, London",
            libraryEs = "Biblioteca Británica, Londres",
            summaryEn = "One of the four Great Uncial Greek Bibles—containing both the Septuagint Old Testament (including Psalm 151 and Odes) and almost the entire Koine Greek New Testament.",
            summaryEs = "Uno de los cuatro grandes códices bíblicos en griego, con la Septuaginta y casi todo el Nuevo Testamento en griego koiné.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Alexandrinus",
            commonsCategory = "Category:Codex_Alexandrinus",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "alexandrinus_luke",
                    folioTitle = "Codex Alexandrinus — Gospel of Luke in Koine Greek",
                    captionEn = "5th-century parchment folio penned in clear Greek uncial letters with enlarged chapter initials.",
                    captionEs = "Folio de pergamino del siglo V escrito en elegantes letras griegas unciales.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e1/Codex_Alexandrinus_Luke_12_54-13_4.jpg/800px-Codex_Alexandrinus_Luke_12_54-13_4.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Alexandrinus",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_codex_amiatinus_latin",
            titleEn = "Codex Amiatinus (Earliest Complete Latin Vulgate)",
            titleEs = "Códice Amiatino (Primera Vulgata Latina Completa)",
            dateAndOriginEn = "c. 700–716 AD • Wearmouth-Jarrow, Northumbria",
            dateAndOriginEs = "c. 700–716 d. C. • Monasterio de Jarrow, Inglaterra",
            calligraphyStyleEn = "Monumental Roman Uncial Latin Calligraphy (1,030 Folios)",
            calligraphyStyleEs = "Caligrafía Latina Uncial Monumental (1,030 Folios)",
            libraryEn = "Biblioteca Medicea Laurenziana, Florence",
            libraryEs = "Biblioteca Laurenciana, Florencia",
            summaryEn = "The earliest surviving complete single-volume manuscript of St. Jerome's Latin Vulgate—weighing over 75 pounds and created as a gift for Rome by Abbot Ceolfrith and St. Bede's monastery.",
            summaryEs = "El manuscrito completo más antiguo que se conserva de la Vulgata Latina de San Jerónimo, creado en el monasterio de San Beda.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Amiatinus",
            commonsCategory = "Category:Codex_Amiatinus",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "amiatinus_ezra",
                    folioTitle = "Codex Amiatinus (c. 716 AD) — Ezra the Scribe & Sacred Armarium",
                    captionEn = "Famous full-page miniature depicting the scribe writing Scripture before a cabinet holding the nine volumes of the Latin Bible.",
                    captionEs = "Famosa miniatura que muestra al escriba copiando la Escritura ante el armario de los libros bíblicos.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/13/Codex_Amiatinus_f5r_Ezra.jpg/800px-Codex_Amiatinus_f5r_Ezra.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Codex_Amiatinus",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        ),
        HistoricalManuscriptCodex(
            id = "ms_ethiopian_psalter_enoch",
            titleEn = "Illuminated Ethiopian Ge'ez Psalters & Sacred Codices",
            titleEs = "Salterios y Códices Etíopes Ge'ez Iluminados",
            dateAndOriginEn = "14th–18th Centuries • Gondar & Lake Tana Monasteries, Ethiopia",
            dateAndOriginEs = "Siglos XIV–XVIII • Monasterios de Gondar y Lago Tana, Etiopía",
            calligraphyStyleEn = "Rubricated Red & Black Ge'ez Script with Geometric Harag Borders",
            calligraphyStyleEs = "Escritura Ge'ez en Tinta Roja y Negra con Cenefas Harag",
            libraryEn = "Wikimedia Commons Ethiopian Manuscripts & British Library",
            libraryEs = "Archivos de Manuscritos Etíopes y Biblioteca Británica",
            summaryEn = "Hand-bound wooden-board Ethiopian Bible codices featuring the Psalms (Dawit), 1 Enoch, Marian hymns, and radiant geometric harag calligraphy.",
            summaryEs = "Códices bíblicos etíopes encuadernados en madera con los Salmos (Dawit), 1 Enoc, himnos marianos y ornamentación geométrica harag.",
            officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Ethiopian_illuminated_manuscripts",
            commonsCategory = "Category:Ethiopian_illuminated_manuscripts",
            coverDrawableRes = R.drawable.img_ancient_bibles_codex,
            curatedFolios = listOf(
                ManuscriptFolioPage(
                    id = "ethiopian_harag_folio",
                    folioTitle = "Ethiopian Illuminated Gospel & Ge'ez Calligraphy",
                    captionEn = "Traditional red and black Ge'ez calligraphy adorned with sacred Ethiopian iconography.",
                    captionEs = "Caligrafía tradicional Ge'ez en rojo y negro adornada con iconografía sagrada etíope.",
                    imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a9/Ethiopian_manuscript_Walters_W850.jpg/800px-Ethiopian_manuscript_Walters_W850.jpg",
                    sourcePageUrl = "https://commons.wikimedia.org/wiki/Category:Ethiopian_illuminated_manuscripts",
                    fallbackDrawableRes = R.drawable.img_ancient_bibles_codex
                )
            )
        )
    )

    val historicalManuscripts: List<HistoricalManuscriptCodex> by lazy {
        (coreManuscripts + WebAppCatalogSyncLoader.manuscriptsDelta).distinctBy { it.id }
    }
}
