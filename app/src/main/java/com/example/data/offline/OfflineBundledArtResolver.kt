package com.example.data.offline

import android.content.Context
import coil.request.ImageRequest
import com.example.data.museum.ManuscriptFolioPage
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Resolves 750+ real, verified, public-domain historical artworks, museum photographs,
 * saint/martyr/apparition paintings & archival portraits, distinct scanned manuscript folio pages,
 * and classical children's Bible illustrations bundled directly inside
 * `app/src/main/assets/offline_art/` for instant 100% offline rendering.
 */
object OfflineBundledArtResolver {

    const val SACRED_USER_AGENT = "SacredLightAndroidApp/13.0 (https://sacredlight.app; chovetito12@gmail.com)"
    private const val ASSET_URI_PREFIX = "file:///android_asset/"

    @Volatile
    private var saintsMap: Map<String, String>? = null

    @Volatile
    private var museumMap: Map<String, String>? = null

    @Volatile
    private var kidsMap: Map<String, String>? = null

    @Volatile
    private var mapsMap: Map<String, String>? = null

    @Volatile
    private var manuscriptsMap: Map<String, List<ManuscriptFolioPage>>? = null

    private val lock = Any()

    /**
     * Builds a Coil [ImageRequest] that attaches a Wikimedia-compliant User-Agent header on remote HTTPS requests.
     */
    fun buildSacredImageRequest(context: Context, imageUriOrUrl: String): ImageRequest {
        val builder = ImageRequest.Builder(context)
            .data(imageUriOrUrl)
            .crossfade(true)
        if (imageUriOrUrl.startsWith("http://") || imageUriOrUrl.startsWith("https://")) {
            builder.addHeader("User-Agent", SACRED_USER_AGENT)
        }
        return builder.build()
    }

    /**
     * Returns `file:///android_asset/offline_art/saints/<id>.jpg` if a real public-domain
     * painting or archival portrait is bundled offline for this saint, martyr, or apparition.
     */
    fun saintAssetUri(context: Context, entryId: String): String? {
        val map = ensureSaintsLoaded(context)
        val direct = map[entryId]
        if (!direct.isNullOrBlank()) return ASSET_URI_PREFIX + direct
        // Graceful alias matching for apparitions / saint slugs
        val normalized = entryId.lowercase()
        val alias = when {
            normalized.contains("guadalupe") -> map["app_guadalupe"] ?: map["saint_juan_diego"]
            normalized.contains("lourdes") -> map["app_lourdes"] ?: map["st_bernadette"]
            normalized.contains("fatima") -> map["app_fatima"] ?: map["st_jacinta_marto"]
            normalized.contains("knock") -> map["app_knock"] ?: map["app_knock_ireland"]
            normalized.contains("la_salette") || normalized.contains("salette") -> map["app_la_salette"]
            normalized.contains("rue_du_bac") || normalized.contains("miraculous") -> map["app_rue_du_bac"] ?: map["app_miraculous_medal"]
            normalized.contains("pontmain") -> map["app_pontmain"]
            normalized.contains("banneux") -> map["app_banneux"]
            normalized.contains("beauraing") -> map["app_bairns_beauraing"]
            normalized.contains("akita") -> map["app_akita"]
            normalized.contains("kibeho") -> map["app_kibeho"]
            normalized.contains("champion") -> map["app_champion"]
            normalized.contains("zeitoun") -> map["app_zeitoun"]
            normalized.contains("coromoto") -> map["app_coromoto"]
            normalized.contains("pilar") -> map["app_pilar"]
            normalized.contains("walsingham") -> map["app_walsingham"]
            normalized.contains("czestochowa") -> map["app_czestochowa"]
            normalized.contains("laus") -> map["app_laus"]
            normalized.contains("gietrzwald") -> map["app_gietrzwald"]
            normalized.contains("pellevoisin") -> map["app_pellevoisin"]
            normalized.contains("betania") -> map["app_betania"]
            normalized.contains("san_nicolas") -> map["app_san_nicolas"]
            normalized.contains("cuapa") -> map["app_cuapa"]
            normalized.contains("velankanni") -> map["app_velankanni"]
            normalized.contains("cisne") -> map["app_el_cisne"]
            normalized.contains("chiquinquira") -> map["app_chiquinquira"]
            normalized.contains("lujan") -> map["app_lujan"]
            normalized.contains("aparecida") -> map["app_aparecida"]
            normalized.contains("copacabana") -> map["app_copacabana"]
            normalized.contains("la_vang") || normalized.contains("lavang") -> map["app_lavang"]
            normalized.contains("donglu") || normalized.contains("china") -> map["app_donglu"]
            normalized.contains("montichiari") || normalized.contains("rosa_mystica") -> map["app_montichiari"]
            normalized.contains("medjugorje") -> map["app_medjugorje"]
            normalized.contains("garabandal") -> map["app_garabandal"]
            normalized.contains("divine_mercy") || normalized.contains("faustina") -> map["app_divine_mercy"] ?: map["saint_faustina"]
            normalized.contains("sacred_heart") -> map["app_sacred_heart"]
            normalized.contains("prague") -> map["app_infant_prague"]
            normalized.contains("gargano") || normalized.contains("michael") -> map["app_st_michael_gargano"]
            normalized.contains("holy_face") -> map["app_holy_face"]
            normalized.contains("siluva") -> map["app_siluva"]
            else -> null
        }
        return alias?.let { ASSET_URI_PREFIX + it }
    }

    /**
     * Returns `file:///android_asset/offline_art/museum/<id>.jpg` if a real public-domain
     * museum photograph or masterwork painting is bundled offline for this museum item.
     */
    fun museumAssetUri(context: Context, artworkId: String): String? {
        val rel = ensureMuseumLoaded(context)[artworkId] ?: return null
        return ASSET_URI_PREFIX + rel
    }

    /**
     * Returns `file:///android_asset/offline_art/maps/<id>.jpg` for original bundled
     * historical Biblical/Religious maps, antique cartography, and Holy Land paintings.
     */
    fun mapAssetUri(context: Context, mapId: String): String? {
        val rel = ensureMapsLoaded(context)[mapId] ?: return null
        return ASSET_URI_PREFIX + rel
    }

    /**
     * Returns `file:///android_asset/offline_art/kids/<key>.jpg` (or bundled saint painting)
     * so EVERY Kids Story and Kids Faith Book displays an authentic classical public-domain
     * Bible or Saint illustration 100% offline instead of repeating generic AI pictures.
     */
    fun kidsStoryAssetUri(context: Context, storyOrBookId: String): String? {
        val kMap = ensureKidsLoaded(context)
        val direct = kMap[storyOrBookId]
        if (!direct.isNullOrBlank()) return ASSET_URI_PREFIX + direct

        val sMap = ensureSaintsLoaded(context)
        val low = storyOrBookId.lowercase()
        val key = when {
            "creation" in low || "garden_creation" in low -> "kids_creation"
            "noah" in low || "ark" in low -> "kids_noah_ark"
            "abraham" in low || "starry" in low -> "kids_abraham_stars"
            "joseph" in low || "coat" in low -> "kids_joseph_coat"
            "baby_moses" in low || "river_basket" in low -> "kids_baby_moses"
            "moses" in low || "red_sea" in low -> "kids_red_sea"
            "joshua" in low || "jericho" in low -> "kids_joshua_jericho"
            "gideon" in low || "lantern" in low -> "kids_gideon_lanterns"
            "ruth" in low || "naomi" in low -> "kids_ruth_naomi"
            "samuel" in low -> "kids_samuel_call"
            "samson" in low -> "kids_samson"
            "goliath" in low -> "kids_david_goliath"
            "david" in low -> "kids_david_shepherd"
            "solomon" in low -> "kids_solomon_wisdom"
            "elijah" in low || "carmel" in low -> "kids_elijah_ravens"
            "elisha" in low || "oil_jar" in low -> "kids_elisha_oil"
            "esther" in low -> "kids_esther"
            "daniel" in low || "lion" in low -> "kids_daniel_lions"
            "fiery" in low || "furnace" in low || "shadrach" in low -> "kids_fiery_furnace"
            "jonah" in low || "whale" in low -> "kids_jonah_whale"
            "young_mary" in low || "annunciation" in low || "mary" in low -> "kids_annunciation"
            "wise_men" in low || "magi" in low || "epiphany" in low -> "kids_wise_men"
            "baby_jesus" in low || "nativity" in low || "christmas" in low || "bethlehem" in low -> "kids_nativity"
            "temple" in low || "twelve" in low -> "kids_boy_jesus_temple"
            "fishermen" in low || "nets" in low -> "kids_fishermen_nets"
            "storm" in low || "galilee" in low -> "kids_calming_storm"
            "walking_water" in low || "waves" in low -> "kids_walking_water"
            "loaves" in low || "fish" in low -> "kids_loaves_fishes"
            "jairus" in low -> "kids_jairus_daughter"
            "samaritan" in low || "neighbor" in low -> "kids_good_samaritan"
            "prodigal" in low -> "kids_prodigal_son"
            "lost_sheep" in low || "shepherd" in low -> "kids_lost_sheep"
            "zacchaeus" in low || "sycamore" in low -> "kids_zacchaeus"
            "leper" in low || "thank" in low -> "kids_ten_lepers"
            "builder" in low || "rock" in low -> "kids_wise_builders"
            "pearl" in low || "treasure" in low -> "kids_pearl_price"
            "children" in low || "bless" in low || "parable" in low -> "kids_bless_children"
            "palm" in low || "jerusalem" in low -> "kids_palm_sunday"
            "emmaus" in low || "easter" in low || "resurrection" in low || "pentecost" in low -> "kids_resurrection"
            "paul" in low || "silas" in low -> "kids_paul_silas"
            "francis" in low || "wolf" in low || "birds" in low || "little_flowers" in low -> "kids_francis_birds"
            "pilgrim" in low || "bunyan" in low -> "kids_pilgrim_progress"
            "angel" in low || "michael" in low || "gabriel" in low || "raphael" in low -> "kids_guardian_angel"
            "psalm" in low || "bedtime" in low -> "kids_psalms_david_harp"
            "holy_family" in low || "jesus" in low -> "kids_holy_family"
            else -> null
        }
        if (key != null) {
            val found = kMap[key]
            if (!found.isNullOrBlank()) return ASSET_URI_PREFIX + found
        }

        // Check bundled saint portraits for saint-focused kids stories!
        val saintMatch = when {
            "juan_diego" in low -> sMap["saint_juan_diego"] ?: sMap["app_guadalupe"]
            "nicholas" in low -> sMap["st_nicholas"]
            "martin" in low && "cloak" in low -> sMap["st_martin_tours"]
            "martin" in low -> sMap["saint_martin_de_porres"]
            "rose_lima" in low -> sMap["st_rose_lima"]
            "therese" in low -> sMap["saint_therese"]
            "patrick" in low -> sMap["st_patrick"]
            "bernadette" in low || "lourdes" in low -> sMap["st_bernadette"] ?: sMap["app_lourdes"]
            "kateri" in low -> sMap["st_kateri"]
            "joan" in low -> sMap["st_joan_of_arc"]
            "kolbe" in low -> sMap["st_maximilian_kolbe"]
            "bakhita" in low -> sMap["saint_bakhita"]
            "clare" in low -> sMap["st_clare"]
            "george" in low -> sMap["st_george"]
            "carlo" in low -> sMap["st_carlo_acutis"]
            "martyr" in low || "hero" in low || "saint" in low -> sMap["st_joan_of_arc"] ?: kMap["kids_holy_family"]
            else -> kMap["kids_holy_family"]
        }
        return saintMatch?.let { ASSET_URI_PREFIX + it }
    }

    /**
     * Returns the list of distinct, real scanned manuscript folio pages bundled offline
     * for a given historical codex ID (up to 5 distinct original digitized pages per codex).
     */
    fun bundledFoliosForCodex(
        context: Context,
        codex: HistoricalManuscriptCodex
    ): List<ManuscriptFolioPage> {
        val bundled = ensureManuscriptsLoaded(context)[codex.id]
        if (!bundled.isNullOrEmpty()) {
            return bundled.mapIndexed { idx, page ->
                page.copy(
                    fallbackDrawableRes = codex.coverDrawableRes,
                    folioTitle = if (page.folioTitle.isNotBlank()) {
                        "Folio ${idx + 1} — ${page.folioTitle}"
                    } else {
                        "${codex.titleEn} — Folio ${idx + 1}"
                    },
                    captionEn = page.captionEn.ifBlank {
                        "Original digitized folio scan #${idx + 1} from ${codex.titleEn} (${codex.dateAndOriginEn}). Pinch or use zoom controls to inspect the original script and illumination offline."
                    },
                    captionEs = page.captionEs.ifBlank {
                        "Folio original digitalizado #${idx + 1} de ${codex.titleEs} (${codex.dateAndOriginEs}). Acerca la imagen para contemplar la caligrafía y las miniaturas sin conexión."
                    }
                )
            }
        }
        return codex.curatedFolios
    }

    /**
     * Returns the primary cover folio URI (`file:///android_asset/...`) for a historical codex card.
     */
    fun codexCoverUri(context: Context, codex: HistoricalManuscriptCodex): String {
        val bundledFirst = ensureManuscriptsLoaded(context)[codex.id]?.firstOrNull()?.imageUrl
        if (!bundledFirst.isNullOrBlank()) return bundledFirst
        return codex.curatedFolios.firstOrNull()?.imageUrl.orEmpty()
    }

    fun bundledSaintCount(context: Context): Int = ensureSaintsLoaded(context).size

    fun bundledMuseumCount(context: Context): Int = ensureMuseumLoaded(context).size

    fun bundledKidsCount(context: Context): Int = ensureKidsLoaded(context).size

    fun bundledMapsCount(context: Context): Int = ensureMapsLoaded(context).size

    fun bundledManuscriptFolioCount(context: Context): Int =
        ensureManuscriptsLoaded(context).values.sumOf { it.size }

    private fun ensureSaintsLoaded(context: Context): Map<String, String> {
        saintsMap?.let { return it }
        return synchronized(lock) {
            saintsMap?.let { return@synchronized it }
            val parsed = loadFlatManifest(context, "offline_art/saints_manifest.json")
            saintsMap = parsed
            parsed
        }
    }

    private fun ensureMuseumLoaded(context: Context): Map<String, String> {
        museumMap?.let { return it }
        return synchronized(lock) {
            museumMap?.let { return@synchronized it }
            val parsed = loadFlatManifest(context, "offline_art/museum_manifest.json")
            museumMap = parsed
            parsed
        }
    }

    private fun ensureKidsLoaded(context: Context): Map<String, String> {
        kidsMap?.let { return it }
        return synchronized(lock) {
            kidsMap?.let { return@synchronized it }
            val parsed = loadFlatManifest(context, "offline_art/kids_manifest.json")
            kidsMap = parsed
            parsed
        }
    }

    private fun ensureMapsLoaded(context: Context): Map<String, String> {
        mapsMap?.let { return it }
        return synchronized(lock) {
            mapsMap?.let { return@synchronized it }
            val parsed = loadFlatManifest(context, "offline_art/maps_manifest.json")
            mapsMap = parsed
            parsed
        }
    }

    private fun ensureManuscriptsLoaded(context: Context): Map<String, List<ManuscriptFolioPage>> {
        manuscriptsMap?.let { return it }
        return synchronized(lock) {
            manuscriptsMap?.let { return@synchronized it }
            val parsed = runCatching {
                val raw = context.assets.open("offline_art/manuscript_manifest.json").use {
                    BufferedReader(InputStreamReader(it, Charsets.UTF_8)).readText()
                }
                val root = JSONObject(raw)
                val out = HashMap<String, List<ManuscriptFolioPage>>(root.length())
                val keys = root.keys()
                while (keys.hasNext()) {
                    val codexId = keys.next()
                    val arr = root.optJSONArray(codexId) ?: continue
                    val list = ArrayList<ManuscriptFolioPage>(arr.length())
                    for (i in 0 until arr.length()) {
                        val obj = arr.optJSONObject(i) ?: continue
                        val assetRel = obj.optString("asset", "")
                        if (assetRel.isBlank()) continue
                        val cap = obj.optString("caption", "")
                        list.add(
                            ManuscriptFolioPage(
                                id = obj.optString("id", "${codexId}_p${i + 1}"),
                                folioTitle = obj.optString("title", "Folio ${i + 1}"),
                                captionEn = cap,
                                captionEs = cap,
                                imageUrl = ASSET_URI_PREFIX + assetRel,
                                sourcePageUrl = obj.optString("sourceUrl", "")
                            )
                        )
                    }
                    if (list.isNotEmpty()) out[codexId] = list
                }
                out
            }.getOrDefault(emptyMap())
            manuscriptsMap = parsed
            parsed
        }
    }

    private fun loadFlatManifest(context: Context, assetPath: String): Map<String, String> {
        return runCatching {
            val raw = context.assets.open(assetPath).use {
                BufferedReader(InputStreamReader(it, Charsets.UTF_8)).readText()
            }
            val root = JSONObject(raw)
            val out = HashMap<String, String>(root.length())
            val keys = root.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = root.optString(k, "")
                if (v.isNotBlank()) out[k] = v
            }
            out
        }.getOrDefault(emptyMap())
    }
}
