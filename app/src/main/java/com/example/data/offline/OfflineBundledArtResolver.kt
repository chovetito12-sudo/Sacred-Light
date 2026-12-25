package com.example.data.offline

import android.content.Context
import coil.request.ImageRequest
import com.example.data.museum.ManuscriptFolioPage
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Resolves 650+ real, verified, public-domain historical artworks, museum photographs,
 * saint/martyr paintings & archival portraits, and distinct scanned manuscript folio pages
 * bundled directly inside `app/src/main/assets/offline_art/` for instant 100% offline rendering.
 *
 * Uses Coil's native `file:///android_asset/...` URI loader so local bundled images render
 * immediately with zero network dependency and zero Wikimedia CDN rate-limiting, while
 * attaching a Wikimedia-compliant User-Agent header on all live remote HTTPS requests.
 */
object OfflineBundledArtResolver {

    const val SACRED_USER_AGENT = "SacredLightAndroidApp/13.0 (https://sacredlight.app; chovetito12@gmail.com)"
    private const val ASSET_URI_PREFIX = "file:///android_asset/"

    @Volatile
    private var saintsMap: Map<String, String>? = null

    @Volatile
    private var museumMap: Map<String, String>? = null

    @Volatile
    private var manuscriptsMap: Map<String, List<ManuscriptFolioPage>>? = null

    private val lock = Any()

    /**
     * Builds a Coil [ImageRequest] that loads `file:///android_asset/...` instantly offline
     * and attaches the Wikimedia-compliant `User-Agent` header on remote HTTPS requests.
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
        val rel = ensureSaintsLoaded(context)[entryId] ?: return null
        return ASSET_URI_PREFIX + rel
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
