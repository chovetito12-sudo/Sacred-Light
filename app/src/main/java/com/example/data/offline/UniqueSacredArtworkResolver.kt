package com.example.data.offline

import android.content.Context
import com.example.data.model.PrayerCategory
import com.example.data.model.RosaryMysterySet
import com.example.data.news.NewsPerspective
import kotlin.math.abs

/**
 * Resolves authentic, subject- and author-matched bundled offline artworks (from 779+ real museum
 * paintings, saint/apparition portraits, classical Bible illustrations, and historical maps):
 *  - Author & subject matching for every Prayer, Consecration, Chaplet, and Novena
 *  - Distinct, Mystery-matched artwork for EVERY INDIVIDUAL BEAD (12 beads x 5 decades x 4 sets)
 *    of the Holy Rosary + per-bead artwork for Additional Rosaries & Chaplets
 *  - Distinct, theme-matched artwork for EACH OF THE 9 DAYS (Day 1..Day 9) of every Novena
 *  - Real cover thumbnails for Gutenberg.org and Archive.org books/PDFs
 */
object UniqueSacredArtworkResolver {

    private val gutenbergIdRegex = Regex(
        """gutenberg\.org/(?:ebooks|files|cache/epub)/(\d+)""",
        RegexOption.IGNORE_CASE
    )
    private val archiveDetailsRegex = Regex(
        """archive\.org/(?:details|download|stream)/([^/?#]+)""",
        RegexOption.IGNORE_CASE
    )

    /**
     * Resolves a bundled asset key across museum, kids, and saint/apparition manifests in order.
     */
    private fun resolveAnyBundledKey(context: Context, key: String): String? =
        OfflineBundledArtResolver.museumAssetUri(context, key)
            ?: OfflineBundledArtResolver.kidsStoryAssetUri(context, key).takeIf { key.startsWith("kids_") }
            ?: OfflineBundledArtResolver.saintAssetUri(context, key)

    /**
     * Pure-JVM deterministic author/subject artwork key matcher used by Prayers, Novenas,
     * Consecrations, and Chaplets so every devotion depicts its original author, patron saint,
     * apparition, or exact Biblical subject!
     */
    fun resolveAuthorOrSubjectArtKey(
        id: String,
        titleEn: String = "",
        authorOrSourceEn: String = "",
        categoryHint: String = ""
    ): String? {
        val text = "$id $titleEn $authorOrSourceEn $categoryHint".lowercase()
        return when {
            // Specific Marian Apparitions & Titles
            "guadalupe" in text || "juan diego" in text -> "app_guadalupe"
            "fatima" in text || "fátima" in text -> "app_fatima"
            "lourdes" in text || "bernadette" in text -> "app_lourdes"
            "miraculous" in text || "labouré" in text || "laboure" in text -> "app_miraculous_medal"
            "carmel" in text || "scapular" in text -> "app_mount_carmel"
            "perpetual help" in text || "perpetuo socorro" in text -> "icon_our_lady_perpetual_help"
            "czestochowa" in text || "częstochowa" in text -> "app_czestochowa"
            "knock" in text -> "app_knock"
            "salette" in text -> "app_la_salette"
            "walsingham" in text -> "app_walsingham"
            "undoer of knots" in text || "desata" in text -> "paint_murillo_immaculate"
            "seven sorrows" in text || "sorrows" in text || "dolorosa" in text || "stabat mater" in text -> "statue_michelangelo_pieta"
            "immaculate heart" in text || "immaculate conception" in text -> "paint_murillo_immaculate"
            "angelus" in text || "hail mary" in text || "ave maria" in text || "magnificat" in text -> "paint_fra_angelico_annunciation"
            "salve regina" in text || "hail holy queen" in text || "regina caeli" in text || "memorare" in text || "sub tuum" in text -> "paint_raphael_sistine_madonna"
            "montfort" in text -> "paint_murillo_immaculate"

            // Original Author / Creator Saints & Patrons
            "francis of assisi" in text || "assisi" in text || "canticle" in text || "instrument of your peace" in text || "peace prayer" in text -> "saint_francis"
            "teresa of avila" in text || "teresa of ávila" in text || "nada te turbe" in text || "let nothing disturb" in text -> "saint_teresa_avila"
            "therese" in text || "thérèse" in text || "little flower" in text || "lisieux" in text -> "saint_therese"
            "faustina" in text || "divine mercy" in text -> "saint_faustina"
            "padre pio" in text || "pietrelcina" in text || "stay with me" in text -> "st_padre_pio"
            "patrick" in text || "breastplate" in text -> "st_patrick"
            "michael" in text -> "statue_st_michael_rome"
            "raphael" in text -> "statue_angel_ponte_sant_angelo"
            "gabriel" in text -> "paint_fra_angelico_annunciation"
            "guardian angel" in text || "angel of god" in text -> "kids_guardian_angel"
            "thomas aquinas" in text || "aquinas" in text || "adoro te" in text || "tantum ergo" in text || "pange lingua" in text -> "st_thomas_aquinas"
            "augustine" in text -> "st_augustine"
            "ignatius of loyola" in text || "suscipe" in text || "anima christi" in text -> "st_ignatius_loyola"
            "benedict" in text -> "st_benedict"
            "bernard" in text -> "st_bernard_clairvaux"
            "joseph" in text || "san jose" in text || "san josé" in text -> "kids_holy_family"
            "jude" in text || "judas tadeo" in text -> "st_jude_thaddeus"
            "anthony of padua" in text || "anthony" in text -> "st_anthony_padua"
            "rita" in text -> "st_rita_cascia"
            "clare" in text -> "st_clare_assisi"
            "catherine of siena" in text -> "st_catherine_siena"
            "hildegard" in text -> "saint_hildegard"
            "maximilian" in text || "kolbe" in text -> "st_maximilian_kolbe"
            "dymphna" in text -> "st_dymphna"
            "peregrine" in text -> "st_peregrine"
            "expeditus" in text -> "st_george"
            "charbel" in text || "sharbel" in text -> "st_charbel_makhlouf"
            "bakhita" in text -> "saint_bakhita"
            "kateri" in text -> "st_kateri_tekakwitha"
            "martin de porres" in text -> "saint_martin_de_porres"
            "martin of tours" in text -> "st_martin_tours"
            "rose of lima" in text -> "st_rose_lima"
            "monica" in text -> "st_monica"
            "joachim" in text || "anne" in text -> "st_joachim_anne"
            "bridget" in text || "brigid" in text -> "st_bridget_sweden"
            "gertrude" in text -> "st_gertrude_great"
            "cecilia" in text -> "st_cecilia"
            "lucy" in text -> "st_lucy"
            "agnes" in text -> "st_agnes"
            "agatha" in text -> "st_agatha"
            "barbara" in text -> "st_barbara"
            "philomena" in text -> "st_philomena"
            "gianna" in text -> "st_gianna_molla"
            "elizabeth of hungary" in text -> "st_elizabeth_hungary"
            "elizabeth ann seton" in text -> "st_elizabeth_ann_seton"
            "elizabeth of the trinity" in text -> "st_elizabeth_trinity"
            "edith stein" in text -> "st_edith_stein"
            "alphonsus" in text -> "st_alphonsus_liguori"
            "john vianney" in text || "vianney" in text -> "st_john_vianney"
            "john bosco" in text || "bosco" in text -> "st_john_bosco"
            "john of the cross" in text -> "st_john_cross"
            "john henry newman" in text || "newman" in text -> "st_john_henry_newman"
            "john paul ii" in text -> "st_john_paul_ii"
            "mother teresa" in text || "calcutta" in text -> "st_teresa_calcutta"
            "oscar romero" in text || "óscar romero" in text -> "st_oscar_romero"
            "dominic" in text -> "st_dominic"
            "francis de sales" in text -> "st_francis_de_sales"
            "francis xavier" in text -> "st_francis_xavier"
            "vincent de paul" in text -> "st_vincent_de_paul"
            "camillus" in text -> "st_camillus_lellis"
            "isidore" in text -> "st_isidore_farmer"
            "nicholas" in text -> "st_nicholas"
            "christopher" in text -> "st_christopher"
            "blaise" in text -> "st_blaise"
            "sebastian" in text -> "st_sebastian"
            "stephen" in text -> "st_stephen"
            "jerome" in text -> "st_jerome"
            "ambrose" in text -> "st_ambrose"
            "gregory" in text -> "st_gregory_great"
            "luke" in text -> "st_luke"
            "peter" in text -> "st_peter"
            "paul" in text -> "st_paul"
            "john the baptist" in text -> "st_john_baptist"
            "carlo acutis" in text -> "st_carlo_acutis"

            // Specific Christological, Eucharistic, Trinitarian & Biblical Subjects
            "infant of prague" in text || "prague" in text || "divino niño" in text -> "statue_infant_prague"
            "sacred heart" in text || "sagrado corazón" in text || "heart of jesus" in text -> "statue_christ_redeemer"
            "precious blood" in text || "five wounds" in text || "holy wounds" in text -> "relic_san_damiano_cross"
            "holy face" in text || "shroud" in text -> "relic_shroud_turin"
            "eucharist" in text || "communion" in text || "blessed sacrament" in text || "adoration" in text || "spiritual communion" in text -> "relic_monstrance_toledo"
            "last supper" in text || "chalice" in text || "bread of life" in text -> "paint_leonardo_last_supper"
            "holy spirit" in text || "veni creator" in text || "pentecost" in text || "espíritu santo" in text -> "glass_dove_holy_spirit_vatican"
            "trinity" in text || "glory be" in text || "gloria" in text || "creed" in text || "credo" in text -> "icon_rublev_trinity"
            "our father" in text || "padre nuestro" in text || "lord's prayer" in text -> "icon_christ_pantocrator_sinai"
            "holy family" in text || "family" in text || "familia" in text || "home" in text || "marriage" in text -> "kids_holy_family"
            "earth" in text || "creation" in text || "laudato" in text || "nature" in text || "planet" in text || "stewardship" in text || "animal" in text -> "paint_creation_eden_garden"
            "healing" in text || "sick" in text || "hospital" in text || "sanación" in text || "enferm" in text -> "paint_good_samaritan_mercy"
            "contrition" in text || "forgiveness" in text || "mercy" in text || "repentance" in text || "confiteor" in text -> "paint_rembrandt_prodigal_son"
            "morning" in text || "dawn" in text || "offering" in text -> "paint_nativity_bethlehem_light"
            "night" in text || "evening" in text || "compline" in text || "bedtime" in text || "sleep" in text -> "kids_abraham_stars"
            "meal" in text || "grace before" in text || "grace after" in text || "table" in text -> "paint_loaves_fishes_galilee"
            "travel" in text || "journey" in text || "pilgrim" in text -> "art_caravaggio_emmaus"
            "storm" in text || "anxiety" in text || "fear" in text || "courage" in text -> "art_rembrandt_storm"
            "souls" in text || "purgatory" in text || "eternal rest" in text || "requiem" in text -> "paint_communion_of_saints_choir"
            "work" in text || "labor" in text || "student" in text || "exam" in text || "wisdom" in text -> "kids_solomon_wisdom"
            "child" in text || "children" in text || "kids" in text || "youth" in text -> "kids_bless_children"
            "cross" in text || "crucifix" in text || "passion" in text || "stations" in text -> "relic_san_damiano_cross"
            "resurrection" in text || "easter" in text -> "kids_resurrection"
            "mary" in text || "marian" in text || "our lady" in text || "virgen" in text || "maría" in text -> "paint_raphael_sistine_madonna"
            "jesus" in text || "christ" in text || "jesús" in text || "cristo" in text -> "icon_christ_pantocrator_sinai"
            else -> null
        }
    }

    /**
     * Extracts a real cover/PDF thumbnail URL for Project Gutenberg or Internet Archive links,
     * falling back to a unique bundled offline classical/saint portrait when no direct ID is found.
     */
    fun bookCoverThumbnailUrl(
        bookUrl: String?,
        context: Context,
        fallbackId: String
    ): String? {
        val url = bookUrl.orEmpty().trim()
        if (url.isNotBlank()) {
            gutenbergIdRegex.find(url)?.groupValues?.getOrNull(1)?.let { id ->
                return "https://www.gutenberg.org/cache/epub/$id/pg$id.cover.medium.jpg"
            }
            archiveDetailsRegex.find(url)?.groupValues?.getOrNull(1)?.let { identifier ->
                if (identifier.lowercase() !in setOf("religion", "texts", "books", "americana")) {
                    return "https://archive.org/services/img/$identifier"
                }
            }
        }
        return uniqueArtFromCombinedPool(context, "book_$fallbackId")
    }

    /**
     * Pure-JVM helper for unit testing real Gutenberg / Archive.org cover URL resolution.
     */
    fun resolveRemoteBookCoverUrl(bookUrl: String?): String? {
        val url = bookUrl.orEmpty().trim()
        if (url.isBlank()) return null
        gutenbergIdRegex.find(url)?.groupValues?.getOrNull(1)?.let { id ->
            return "https://www.gutenberg.org/cache/epub/$id/pg$id.cover.medium.jpg"
        }
        archiveDetailsRegex.find(url)?.groupValues?.getOrNull(1)?.let { identifier ->
            if (identifier.lowercase() !in setOf("religion", "texts", "books", "americana")) {
                return "https://archive.org/services/img/$identifier"
            }
        }
        return null
    }

    /**
     * Returns an authentic, author- or subject-matched bundled classical/saint artwork URI for ANY Prayer.
     */
    fun uniqueArtForPrayer(
        context: Context,
        prayerId: String,
        category: PrayerCategory,
        titleEn: String = "",
        originEn: String = ""
    ): String? {
        val matchedKey = resolveAuthorOrSubjectArtKey(
            id = prayerId,
            titleEn = titleEn,
            authorOrSourceEn = originEn,
            categoryHint = category.name
        )
        if (matchedKey != null) {
            resolveAnyBundledKey(context, matchedKey)?.let { return it }
        }

        // Category-tailored classical fallback pool so even rare prayers match their devotional theme
        val themePool = when (category) {
            PrayerCategory.CATHOLIC_TRADITIONAL -> listOf(
                "paint_fra_angelico_annunciation", "paint_raphael_sistine_madonna",
                "paint_murillo_immaculate", "icon_our_lady_perpetual_help",
                "paint_leonardo_last_supper", "relic_monstrance_toledo",
                "app_guadalupe", "app_lourdes", "app_fatima", "saint_francis"
            )
            PrayerCategory.CHRISTIAN_CLASSIC -> listOf(
                "icon_christ_pantocrator_sinai", "icon_rublev_trinity",
                "glass_dove_holy_spirit_vatican", "art_raphael_transfiguration",
                "art_caravaggio_emmaus", "paint_pentecost_upper_room_master",
                "st_augustine", "st_patrick", "st_thomas_aquinas"
            )
            PrayerCategory.FAMILY_MEALS -> listOf(
                "kids_holy_family", "paint_loaves_fishes_galilee",
                "kids_bless_children", "paint_nativity_bethlehem_light",
                "kids_abraham_stars", "cathedral_sanctuary_hearth",
                "kids_guardian_angel", "st_joachim_anne"
            )
            PrayerCategory.PEACE_ALL_FAITHS -> listOf(
                "paint_creation_eden_garden", "paint_giotto_st_francis_birds",
                "paint_good_samaritan_mercy", "paint_rembrandt_prodigal_son",
                "kids_francis_birds", "glass_chartres_rose",
                "paint_communion_of_saints_choir", "cathedral_ghent_altarpiece"
            )
        }.mapNotNull { resolveAnyBundledKey(context, it) }

        if (themePool.isNotEmpty()) {
            return pickDeterministic(themePool, "prayer_${category.name}_$prayerId")
        }
        return uniqueArtFromCombinedPool(context, "prayer_${category.name}_$prayerId")
    }

    /**
     * Returns an authentic, patron-matched bundled artwork URI for any 9-Day Novena (Day 1 cover).
     */
    fun uniqueArtForNovena(
        context: Context,
        novenaId: String,
        titleEn: String = "",
        patronEn: String = ""
    ): String? {
        val matchedKey = resolveAuthorOrSubjectArtKey(
            id = novenaId,
            titleEn = titleEn,
            authorOrSourceEn = patronEn
        )
        if (matchedKey != null) {
            resolveAnyBundledKey(context, matchedKey)?.let { return it }
        }
        val cleanSlug = novenaId.removePrefix("nov_")
        val saintMatch = OfflineBundledArtResolver.saintAssetUri(context, novenaId)
            ?: OfflineBundledArtResolver.saintAssetUri(context, cleanSlug)
            ?: OfflineBundledArtResolver.saintAssetUri(context, "st_$cleanSlug")
            ?: OfflineBundledArtResolver.saintAssetUri(context, "saint_$cleanSlug")
            ?: OfflineBundledArtResolver.saintAssetUri(context, "app_$cleanSlug")
        if (saintMatch != null) return saintMatch

        return uniqueArtFromCombinedPool(context, "novena_$novenaId")
    }

    /**
     * Pure-JVM helper returning 9 DISTINCT themed artwork keys for Day 1..Day 9 of ANY Novena!
     * Day 1 (index 0) is ALWAYS the primary patron/apparition/subject painting, and Days 2..9 each
     * present a fresh, distinct complementary painting aligned to that novena's spiritual theme.
     */
    fun novenaDayArtworkKeys(
        novenaId: String,
        titleEn: String = "",
        patronEn: String = ""
    ): List<String> {
        val primary = resolveAuthorOrSubjectArtKey(novenaId, titleEn, patronEn)
        val low = "$novenaId $titleEn $patronEn".lowercase()
        val themeDeck = when {
            "mary" in low || "lady" in low || "guadalupe" in low || "fatima" in low || "lourdes" in low || "carmel" in low || "knot" in low || "marian" in low || "immaculate" in low || "sorrows" in low -> listOf(
                "app_guadalupe", "paint_fra_angelico_annunciation", "paint_raphael_sistine_madonna",
                "paint_murillo_immaculate", "icon_our_lady_perpetual_help", "app_lourdes",
                "app_fatima", "app_miraculous_medal", "statue_lourdes_immaculate",
                "app_czestochowa", "relic_tilma_guadalupe"
            )
            "jesus" in low || "heart" in low || "mercy" in low || "infant" in low || "prague" in low || "blood" in low || "eucharist" in low || "christ" in low || "cross" in low -> listOf(
                "icon_christ_pantocrator_sinai", "statue_christ_redeemer", "paint_leonardo_last_supper",
                "relic_monstrance_toledo", "art_raphael_transfiguration", "paint_good_samaritan_mercy",
                "paint_rembrandt_prodigal_son", "relic_san_damiano_cross", "kids_resurrection",
                "art_caravaggio_emmaus", "relic_golden_eucharistic_chalice"
            )
            "spirit" in low || "pentecost" in low || "trinity" in low -> listOf(
                "glass_dove_holy_spirit_vatican", "paint_pentecost_upper_room_master", "icon_rublev_trinity",
                "glass_chartres_rose", "glass_sainte_chapelle", "cathedral_ghent_altarpiece",
                "paint_communion_of_saints_choir", "cathedral_st_peters_baldacchino", "glass_cathedral_rose_masterpiece",
                "kids_paul_silas", "art_raphael_transfiguration"
            )
            "francis" in low || "earth" in low || "creation" in low || "isidore" in low || "nature" in low || "animal" in low -> listOf(
                "saint_francis", "paint_giotto_st_francis_birds", "paint_creation_eden_garden",
                "kids_francis_birds", "statue_st_francis_assisi_bronze", "relic_san_damiano_cross",
                "relic_st_francis_tunic", "kids_noah_ark", "kids_creation",
                "kids_david_shepherd", "cathedral_sagrada_familia"
            )
            "angel" in low || "michael" in low || "raphael" in low || "gabriel" in low -> listOf(
                "statue_st_michael_rome", "statue_st_michael_mont", "statue_angel_ponte_sant_angelo",
                "statue_bernini_angels_bridge", "kids_guardian_angel", "paint_fra_angelico_annunciation",
                "kids_daniel_lions", "kids_fiery_furnace", "cathedral_ghent_altarpiece",
                "glass_sainte_chapelle_paris", "glass_cathedral_rose_masterpiece"
            )
            "joseph" in low || "family" in low || "anne" in low || "monica" in low || "gianna" in low -> listOf(
                "kids_holy_family", "art_botticelli_nativity", "paint_nativity_bethlehem_light",
                "kids_boy_jesus_temple", "kids_bless_children", "st_joachim_anne",
                "paint_loaves_fishes_galilee", "cathedral_sanctuary_hearth", "paint_prodigal_son_embrace",
                "kids_ruth_naomi", "glass_chartres_rose"
            )
            else -> listOf(
                "paint_communion_of_saints_choir", "cathedral_ghent_altarpiece", "glass_sainte_chapelle",
                "paint_good_samaritan_mercy", "art_caravaggio_emmaus", "relic_monstrance_toledo",
                "paint_pentecost_upper_room_master", "glass_chartres_rose", "cathedral_st_peters_baldacchino",
                "icon_rublev_trinity", "art_raphael_transfiguration"
            )
        }
        val ordered = LinkedHashSet<String>()
        if (primary != null) ordered.add(primary)
        // Rotate deck slightly by novenaId so different novenas in the same family also feel fresh!
        val shift = abs(novenaId.hashCode()) % themeDeck.size
        for (i in themeDeck.indices) {
            ordered.add(themeDeck[(i + shift) % themeDeck.size])
            if (ordered.size >= 9) break
        }
        return ordered.take(9)
    }

    /**
     * Returns a DISTINCT bundled offline artwork URI for EACH of the 9 days (dayIndex 0..8) of a Novena!
     */
    fun uniqueArtForNovenaDay(
        context: Context,
        novenaId: String,
        dayIndex: Int,
        titleEn: String = "",
        patronEn: String = ""
    ): String? {
        val safeDay = dayIndex.coerceIn(0, 8)
        if (safeDay == 0) {
            uniqueArtForNovena(context, novenaId, titleEn, patronEn)?.let { return it }
        }
        val keys = novenaDayArtworkKeys(novenaId, titleEn, patronEn)
        val chosenKey = keys.getOrNull(safeDay)
        if (chosenKey != null) {
            resolveAnyBundledKey(context, chosenKey)?.let { return it }
        }
        return uniqueArtFromCombinedPool(context, "novena_${novenaId}_day_$safeDay")
    }

    /**
     * Pure-JVM per-bead artwork key deck for ALL 20 Rosary Mysteries x 12 beads (Our Father + 10 Hail Marys + Glory Be)!
     * Every single bead (0..11) in every decade gets a DISTINCT, mystery-related painting!
     */
    fun rosaryBeadArtworkKeys(set: RosaryMysterySet, decadeIndex: Int): List<String> = when (set) {
        RosaryMysterySet.JOYFUL -> when (decadeIndex.coerceIn(0, 4)) {
            0 -> listOf( // 1. The Annunciation
                "paint_fra_angelico_annunciation", "kids_annunciation", "statue_angel_ponte_sant_angelo",
                "glass_dove_holy_spirit_vatican", "paint_murillo_immaculate", "app_miraculous_medal",
                "icon_our_lady_perpetual_help", "paint_raphael_sistine_madonna", "app_guadalupe",
                "app_lourdes", "relic_tilma_guadalupe", "glass_chartres_rose"
            )
            1 -> listOf( // 2. The Visitation
                "st_elizabeth_zechariah", "kids_holy_family", "st_john_baptist",
                "app_guadalupe", "paint_murillo_immaculate", "paint_raphael_sistine_madonna",
                "icon_our_lady_perpetual_help", "app_fatima", "statue_lourdes_immaculate",
                "app_walsingham", "kids_annunciation", "glass_cathedral_rose_masterpiece"
            )
            2 -> listOf( // 3. The Nativity
                "art_botticelli_nativity", "kids_nativity", "paint_nativity_bethlehem_light",
                "kids_wise_men", "relic_three_kings_cologne", "kids_holy_family",
                "statue_infant_prague", "app_snows", "kids_david_shepherd",
                "statue_bernini_angels_bridge", "paint_raphael_sistine_madonna", "cathedral_sagrada_familia"
            )
            3 -> listOf( // 4. The Presentation in the Temple
                "kids_holy_family", "st_joachim_anne", "statue_infant_prague",
                "kids_boy_jesus_temple", "kids_wise_men", "icon_our_lady_perpetual_help",
                "cathedral_st_peters_baldacchino", "glass_sainte_chapelle", "relic_monstrance_toledo",
                "paint_raphael_sistine_madonna", "app_guadalupe", "glass_chartres_rose"
            )
            else -> listOf( // 5. Finding in the Temple
                "kids_boy_jesus_temple", "kids_holy_family", "statue_michelangelo_moses",
                "kids_solomon_wisdom", "kids_samuel_call", "kids_bless_children",
                "art_dore_bible_archive", "icon_christ_pantocrator_sinai", "cathedral_sagrada_familia",
                "glass_sainte_chapelle_paris", "statue_infant_prague", "cathedral_ghent_altarpiece"
            )
        }
        RosaryMysterySet.LUMINOUS -> when (decadeIndex.coerceIn(0, 4)) {
            0 -> listOf( // 1. Baptism in the Jordan
                "st_john_baptist", "glass_dove_holy_spirit_vatican", "icon_rublev_trinity",
                "kids_red_sea", "paint_red_sea_deliverance", "kids_walking_water",
                "icon_christ_pantocrator_sinai", "kids_fishermen_nets", "paint_creation_eden_garden",
                "art_rembrandt_storm", "statue_christ_redeemer", "glass_chartres_rose"
            )
            1 -> listOf( // 2. Wedding at Cana
                "icon_our_lady_perpetual_help", "relic_holy_chalice_valencia", "kids_loaves_fishes",
                "paint_loaves_fishes_galilee", "paint_murillo_immaculate", "relic_ardeagh_chalice",
                "app_guadalupe", "kids_holy_family", "relic_golden_eucharistic_chalice",
                "paint_raphael_sistine_madonna", "app_lourdes", "cathedral_sanctuary_hearth"
            )
            2 -> listOf( // 3. Proclamation of the Kingdom
                "paint_caravaggio_calling_matthew", "kids_bless_children", "kids_good_samaritan",
                "paint_good_samaritan_mercy", "kids_lost_sheep", "kids_prodigal_son",
                "paint_rembrandt_prodigal_son", "kids_zacchaeus", "paint_zacchaeus_sycamore",
                "kids_pearl_price", "kids_ten_lepers", "kids_wise_builders"
            )
            3 -> listOf( // 4. The Transfiguration
                "art_raphael_transfiguration", "statue_michelangelo_moses", "kids_elijah_ravens",
                "icon_christ_pantocrator_sinai", "icon_sinai_pantocrator", "cathedral_ghent_altarpiece",
                "glass_sainte_chapelle", "statue_christ_redeemer_rio", "kids_abraham_stars",
                "kids_walking_water", "glass_cathedral_rose_masterpiece", "icon_rublev_trinity"
            )
            else -> listOf( // 5. Institution of the Eucharist
                "paint_leonardo_last_supper", "relic_golden_eucharistic_chalice", "relic_holy_chalice_valencia",
                "relic_monstrance_toledo", "kids_loaves_fishes", "paint_loaves_fishes_galilee",
                "relic_ardeagh_chalice", "art_caravaggio_emmaus", "cathedral_ghent_altarpiece",
                "cathedral_st_peters_baldacchino", "icon_rublev_trinity", "glass_sainte_chapelle_paris"
            )
        }
        RosaryMysterySet.SORROWFUL -> when (decadeIndex.coerceIn(0, 4)) {
            0 -> listOf( // 1. Agony in the Garden
                "art_rembrandt_storm", "kids_calming_storm", "statue_angel_ponte_sant_angelo",
                "relic_holy_chalice_valencia", "relic_san_damiano_cross", "statue_bernini_angels_bridge",
                "paint_creation_eden_garden", "kids_daniel_lions", "kids_fiery_furnace",
                "cathedral_lalibela_rock_church", "relic_shroud_turin", "icon_christ_pantocrator_sinai"
            )
            1 -> listOf( // 2. Scourging at the Pillar
                "relic_shroud_turin", "relic_shroud_turin_meditation", "relic_san_damiano_cross",
                "statue_christ_redeemer", "icon_sinai_pantocrator", "relic_cross_of_cong",
                "kids_good_samaritan", "paint_good_samaritan_mercy", "kids_ten_lepers",
                "relic_stavelot_triptych", "cathedral_lalibela_rock_church", "glass_sainte_chapelle"
            )
            2 -> listOf( // 3. Crowning with Thorns
                "relic_crown_of_thorns_notre_dame", "relic_shroud_turin", "icon_christ_pantocrator_sinai",
                "relic_shroud_turin_meditation", "glass_sainte_chapelle_paris", "relic_san_damiano_cross",
                "relic_cross_of_cong", "statue_christ_redeemer_rio", "kids_palm_sunday",
                "cathedral_ghent_altarpiece", "relic_stavelot_triptych", "icon_sinai_pantocrator"
            )
            3 -> listOf( // 4. Carrying of the Cross
                "relic_san_damiano_cross", "relic_cross_of_cong", "kids_palm_sunday",
                "relic_stavelot_triptych", "relic_crown_of_thorns_notre_dame", "statue_marble_pieta_sanctuary",
                "relic_shroud_turin", "kids_lost_sheep", "paint_prodigal_son_embrace",
                "cathedral_lalibela_rock_church", "icon_our_lady_perpetual_help", "statue_christ_redeemer"
            )
            else -> listOf( // 5. The Crucifixion
                "statue_michelangelo_pieta", "statue_marble_pieta_sanctuary", "relic_san_damiano_cross",
                "relic_shroud_turin", "relic_crown_of_thorns_notre_dame", "relic_cross_of_cong",
                "relic_shroud_turin_meditation", "relic_stavelot_triptych", "icon_our_lady_perpetual_help",
                "cathedral_ghent_altarpiece", "statue_christ_redeemer", "glass_sainte_chapelle"
            )
        }
        RosaryMysterySet.GLORIOUS -> when (decadeIndex.coerceIn(0, 4)) {
            0 -> listOf( // 1. The Resurrection
                "kids_resurrection", "art_caravaggio_emmaus", "icon_christ_pantocrator_sinai",
                "statue_christ_redeemer", "cathedral_ghent_altarpiece", "kids_red_sea",
                "paint_red_sea_deliverance", "kids_jonah_whale", "kids_jairus_daughter",
                "glass_cathedral_rose_masterpiece", "statue_angel_ponte_sant_angelo", "icon_sinai_pantocrator"
            )
            1 -> listOf( // 2. The Ascension
                "art_raphael_transfiguration", "statue_christ_redeemer_rio", "kids_walking_water",
                "kids_elijah_ravens", "statue_bernini_angels_bridge", "cathedral_st_peters_baldacchino",
                "glass_chartres_rose", "icon_rublev_trinity", "kids_abraham_stars",
                "cathedral_sagrada_familia", "icon_christ_pantocrator_sinai", "cathedral_ghent_altarpiece"
            )
            2 -> listOf( // 3. Descent of the Holy Spirit
                "paint_pentecost_upper_room_master", "glass_dove_holy_spirit_vatican", "kids_paul_silas",
                "paint_communion_of_saints_choir", "kids_fishermen_nets", "kids_fiery_furnace",
                "glass_sainte_chapelle_paris", "icon_rublev_trinity", "glass_chartres_rose",
                "cathedral_st_peters_baldacchino", "paint_murillo_immaculate", "cathedral_ghent_altarpiece"
            )
            3 -> listOf( // 4. The Assumption of Mary
                "paint_murillo_immaculate", "app_guadalupe", "statue_lourdes_immaculate",
                "statue_fatima_our_lady", "app_lourdes", "app_fatima",
                "paint_raphael_sistine_madonna", "app_miraculous_medal", "app_snows",
                "app_walsingham", "statue_bernini_angels_bridge", "glass_cathedral_rose_masterpiece"
            )
            else -> listOf( // 5. The Coronation of Mary
                "paint_raphael_sistine_madonna", "app_guadalupe", "paint_communion_of_saints_choir",
                "app_czestochowa", "icon_our_lady_perpetual_help", "app_fatima",
                "app_mount_carmel", "app_pillar", "app_aparecida",
                "app_lujan", "glass_chartres_rose", "cathedral_ghent_altarpiece"
            )
        }
    }

    /**
     * Returns a DISTINCT, mystery-matched bundled offline artwork URI for EVERY individual bead
     * (`beadStep` 0..11) in any Rosary Mystery decade!
     */
    fun uniqueArtForRosaryBead(
        context: Context,
        set: RosaryMysterySet,
        decadeIndex: Int,
        beadStep: Int
    ): String? {
        val keys = rosaryBeadArtworkKeys(set, decadeIndex)
        val safeBead = beadStep.coerceIn(0, keys.lastIndex)
        val key = keys[safeBead]
        resolveAnyBundledKey(context, key)?.let { return it }
        return uniqueArtFromCombinedPool(context, "rosary_${set.name}_${decadeIndex}_bead_$safeBead")
    }

    /**
     * Returns a concise bilingual meditation cue for EACH individual bead (0..11) of a Rosary decade,
     * paired with its distinct per-bead sacred artwork.
     */
    fun rosaryBeadMeditationCue(
        set: RosaryMysterySet,
        decadeIndex: Int,
        beadStep: Int,
        isEs: Boolean
    ): String {
        val en = when (beadStep) {
            0 -> "Opening Bead — Offer this decade to the Father with open, trusting hands."
            1 -> "Bead 1 — Enter the Gospel scene in silence and notice Christ's presence."
            2 -> "Bead 2 — Contemplate Mary's humble 'Yes' and tender maternal love."
            3 -> "Bead 3 — Ask for grace to live the spiritual fruit of this mystery today."
            4 -> "Bead 4 — Lift up your family, loved ones, and neighbors in prayer."
            5 -> "Bead 5 — Pray for peace in our world and healing for the suffering."
            6 -> "Bead 6 — Offer gratitude for hidden blessings in your daily life."
            7 -> "Bead 7 — Unite any worry or burden gently with the Heart of Jesus."
            8 -> "Bead 8 — Pray for unity among all Christians and respect for all humanity."
            9 -> "Bead 9 — Pray for care of God's creation and the vulnerable poor."
            10 -> "Bead 10 — Rest in the light of Christ's mercy as this decade completes."
            else -> "Glory Be — Praise the Father, Son, and Holy Spirit for every grace received."
        }
        val es = when (beadStep) {
            0 -> "Cuenta Inicial — Ofrece esta decena al Padre con corazón abierto y confiado."
            1 -> "Cuenta 1 — Entra en la escena del Evangelio en silencio y contempla a Cristo."
            2 -> "Cuenta 2 — Medita el «Sí» humilde de María y su ternura maternal."
            3 -> "Cuenta 3 — Pide la gracia de vivir hoy el fruto espiritual de este misterio."
            4 -> "Cuenta 4 — Eleva en oración a tu familia, seres queridos y vecinos."
            5 -> "Cuenta 5 — Ruega por la paz del mundo y el consuelo de los que sufren."
            6 -> "Cuenta 6 — Da gracias por las bendiciones sencillas de cada día."
            7 -> "Cuenta 7 — Entrega con paz tus preocupaciones al Corazón de Jesús."
            8 -> "Cuenta 8 — Ora por la unidad de los cristianos y el respeto a toda persona."
            9 -> "Cuenta 9 — Pide por el cuidado de la creación y por los más necesitados."
            10 -> "Cuenta 10 — Descansa en la misericordia de Cristo al concluir la decena."
            else -> "Gloria — Alaba al Padre, al Hijo y al Espíritu Santo por cada gracia recibida."
        }
        val prefix = if (isEs) "${set.titleEs} • Misterio ${decadeIndex + 1}" else "${set.titleEn} • Mystery ${decadeIndex + 1}"
        return "$prefix — ${if (isEs) es else en}"
    }

    /**
     * Backwards-compatible decade cover artwork resolver (delegates to bead 0 of the mystery).
     */
    fun uniqueArtForRosaryMystery(
        context: Context,
        set: RosaryMysterySet,
        decadeIndex: Int
    ): String? = uniqueArtForRosaryBead(context, set, decadeIndex, 0)

    /**
     * Returns an authentic, patron- or subject-matched bundled artwork URI for any Consecration or Chaplet.
     */
    fun uniqueArtForDevotion(
        context: Context,
        devotionId: String,
        titleEn: String = "",
        originOrTraditionEn: String = ""
    ): String? {
        val matchedKey = resolveAuthorOrSubjectArtKey(
            id = devotionId,
            titleEn = titleEn,
            authorOrSourceEn = originOrTraditionEn
        )
        if (matchedKey != null) {
            resolveAnyBundledKey(context, matchedKey)?.let { return it }
        }
        val direct = OfflineBundledArtResolver.saintAssetUri(context, devotionId)
        if (direct != null) return direct
        return uniqueArtFromCombinedPool(context, "devotion_$devotionId")
    }

    /**
     * Returns a DISTINCT themed artwork for each step/bead (0..6) of any Additional Rosary or Chaplet!
     */
    fun uniqueArtForChapletBead(
        context: Context,
        chapletId: String,
        beadIndex: Int,
        titleEn: String = "",
        originEn: String = ""
    ): String? {
        val keys = novenaDayArtworkKeys(chapletId, titleEn, originEn)
        val safeIdx = beadIndex.coerceAtLeast(0) % keys.size
        resolveAnyBundledKey(context, keys[safeIdx])?.let { return it }
        return uniqueArtFromCombinedPool(context, "chaplet_${chapletId}_bead_$safeIdx")
    }

    /**
     * Returns a unique, non-repeating bundled classical illustration for a Bible / Saint Story.
     */
    fun uniqueArtForStory(context: Context, storyId: String): String? {
        val kids = OfflineBundledArtResolver.kidsStoryAssetUri(context, storyId)
        if (kids != null) return kids
        val saint = OfflineBundledArtResolver.saintAssetUri(context, storyId)
        if (saint != null) return saint
        return uniqueArtFromCombinedPool(context, "story_$storyId")
    }

    /**
     * Returns a unique, non-repeating bundled offline image for news articles that lack a live RSS/OG image,
     * eliminating generic repeated AI placeholders!
     */
    fun uniqueArtForNewsFallback(
        context: Context,
        articleId: String,
        perspective: NewsPerspective
    ): String? {
        val pool = when (perspective) {
            NewsPerspective.ENVIRONMENT_CLIMATE,
            NewsPerspective.WILDLIFE_NATURE,
            NewsPerspective.SCIENCE_MEDICINE_ENERGY,
            NewsPerspective.SPACE_TECH -> {
                val kids = OfflineBundledArtResolver.allKidsIllustrationEntries(context).map { it.second }
                val museum = OfflineBundledArtResolver.allMuseumAssetEntries(context).map { it.second }
                (kids + museum).distinct()
            }
            else -> combinedArtPool(context)
        }
        if (pool.isEmpty()) return null
        return pickDeterministic(pool, "news_${perspective.name}_$articleId")
    }

    fun uniqueArtFromCombinedPool(context: Context, key: String): String? {
        val pool = combinedArtPool(context)
        if (pool.isEmpty()) return null
        return pickDeterministic(pool, key)
    }

    private fun combinedArtPool(context: Context): List<String> {
        val museum = OfflineBundledArtResolver.allMuseumAssetEntries(context).map { it.second }
        val kids = OfflineBundledArtResolver.allKidsIllustrationEntries(context).map { it.second }
        val saints = OfflineBundledArtResolver.allSaintAssetEntries(context).map { it.second }
        return (museum + kids + saints).distinct()
    }

    private fun pickDeterministic(pool: List<String>, seed: String): String {
        val hash = abs(seed.hashCode().toLong())
        val index = (hash % pool.size.toLong()).toInt()
        return pool[index]
    }
}
