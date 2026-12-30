package com.example.data.museum

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * Gallery filter categories for the Sacred Art Museum & Relics explorer.
 */
enum class MuseumArtCategory(
    val labelEn: String,
    val labelEs: String,
    val commonsCategory: String,
    val articQuery: String,
    val metQuery: String
) {
    ALL(
        labelEn = "All Galleries",
        labelEs = "Todas las Galerías",
        commonsCategory = "Category:Christian_paintings",
        articQuery = "virgin mary christ saint angel sacred bible",
        metQuery = "virgin mary saint reliquary"
    ),
    HOLY_MOTHER_MARY(
        labelEn = "Holy Mother Mary",
        labelEs = "Santa Madre María",
        commonsCategory = "Category:Paintings_of_the_Virgin_Mary",
        articQuery = "virgin mary madonna annunciation immaculate conception",
        metQuery = "virgin mary madonna"
    ),
    JESUS_CHRIST(
        labelEn = "Jesus Christ",
        labelEs = "Jesucristo",
        commonsCategory = "Category:Paintings_of_Jesus",
        articQuery = "jesus christ nativity crucifixion resurrection good shepherd",
        metQuery = "jesus christ savior"
    ),
    GOD_THE_FATHER(
        labelEn = "Our Father",
        labelEs = "Dios Nuestro Padre",
        commonsCategory = "Category:God_the_Father_in_art",
        articQuery = "god the father holy trinity creation heaven",
        metQuery = "trinity creation god"
    ),
    THE_HOLY_SPIRIT(
        labelEn = "The Holy Spirit",
        labelEs = "El Espíritu Santo",
        commonsCategory = "Category:Holy_Spirit_in_art",
        articQuery = "pentecost dove holy spirit baptism christ stained glass",
        metQuery = "pentecost dove spirit"
    ),
    THE_SAINTS(
        labelEn = "The Saints",
        labelEs = "Los Santos",
        commonsCategory = "Category:Paintings_of_saints",
        articQuery = "saint francis therese peter paul michael angel martyr",
        metQuery = "saint martyr apostle"
    ),
    EARTH_CREATION(
        labelEn = "Earth & Creation",
        labelEs = "Tierra y Creación",
        commonsCategory = "Category:Creation_of_the_world_in_art",
        articQuery = "creation garden eden noah ark landscape nature birds",
        metQuery = "creation nature garden"
    ),
    RELICS(
        labelEn = "Relics & Reliquaries",
        labelEs = "Reliquias y Relicarios",
        commonsCategory = "Category:Reliquaries",
        articQuery = "reliquary shrine cross chalice sacred",
        metQuery = "reliquary"
    ),
    STATUES(
        labelEn = "Statues & Sculptures",
        labelEs = "Estatuas y Esculturas",
        commonsCategory = "Category:Statues_of_saints",
        articQuery = "sculpture statue virgin saint angel marble",
        metQuery = "saint statue virgin sculpture"
    ),
    PAINTINGS(
        labelEn = "Sacred Paintings",
        labelEs = "Pinturas Sagradas",
        commonsCategory = "Category:Biblical_paintings",
        articQuery = "annunciation nativity crucifixion madonna saint painting",
        metQuery = "annunciation nativity madonna"
    ),
    ICONS_GLASS(
        labelEn = "Icons & Stained Glass",
        labelEs = "Íconos y Vitrales",
        commonsCategory = "Category:Religious_stained_glass_windows",
        articQuery = "stained glass byzantine icon altar gold",
        metQuery = "stained glass saint icon"
    ),
    ILLUMINATED_MANUSCRIPTS(
        labelEn = "Illuminated Manuscripts",
        labelEs = "Manuscritos Iluminados",
        commonsCategory = "Category:Illuminated_Bibles",
        articQuery = "illuminated manuscript folio psalter book of hours bible",
        metQuery = "illuminated manuscript leaf"
    ),
    ANGELS(
        labelEn = "Angels & Archangels",
        labelEs = "Ángeles y Arcángeles",
        commonsCategory = "Category:Paintings_of_angels",
        articQuery = "archangel michael gabriel raphael guardian angel",
        metQuery = "angel archangel"
    ),
    DEVOTIONAL(
        labelEn = "Devotional Gallery",
        labelEs = "Galería Devocional",
        commonsCategory = "Category:Christian_devotional_art",
        articQuery = "rosary sacred heart divine mercy prayer devotion",
        metQuery = "devotional prayer cross"
    ),
    CATHEDRALS(
        labelEn = "Cathedrals & Altars",
        labelEs = "Catedrales y Altares",
        commonsCategory = "Category:Altarpieces",
        articQuery = "altarpiece cathedral basilica chapel mosaic",
        metQuery = "altarpiece triptych"
    )
}

/**
 * Unified artwork item displayed in the Sacred Art Museum (supports both offline curated
 * pieces and live open-access museum items from Cleveland Museum of Art CC0, Wikimedia Commons,
 * Art Institute of Chicago, and The Metropolitan Museum of Art).
 */
data class LiveMuseumArtwork(
    val id: String,
    val title: String,
    val artistAndDate: String,
    val institution: String,
    val mediumOrNotes: String,
    val imageUrl: String,
    val sourcePageUrl: String,
    val category: MuseumArtCategory,
    val fallbackDrawableRes: Int? = null,
    val isOfflineBundled: Boolean = false
)

data class MuseumPageResult(
    val items: List<LiveMuseumArtwork>,
    val totalAvailableEstimate: Int,
    val nextPageToken: String?,
    val hasMore: Boolean,
    val errorMessage: String? = null
)

/**
 * Single original page/folio of a historical manuscript or ancient Bible.
 */
data class ManuscriptFolioPage(
    val id: String,
    val folioTitle: String,
    val captionEn: String,
    val captionEs: String,
    val imageUrl: String,
    val sourcePageUrl: String,
    val fallbackDrawableRes: Int? = null
)

data class ManuscriptPagesBatch(
    val pages: List<ManuscriptFolioPage>,
    val nextContinueToken: String?,
    val hasMore: Boolean,
    val errorMessage: String? = null
)

/**
 * Zero-API-key client querying world-class open-access cultural heritage repositories:
 * 1. Cleveland Museum of Art Open Access CC0 API (37,000+ CC0 public-domain works).
 * 2. Wikimedia Commons MediaWiki API (relics, cathedral statues, paintings, and digitized codices).
 * 3. Art Institute of Chicago Open Access API (100,000+ works with IIIF high-resolution images).
 */
object SacredMuseumApiService {

    private const val USER_AGENT = "SacredLightAndroidApp/34.0 (https://sacred-light.ai.studio; chovetito12@gmail.com)"
    private const val TIMEOUT_MS = 12_000

    /**
     * Fetches paginated real public-domain sacred artworks from Cleveland Museum of Art CC0,
     * Wikimedia Commons, and Art Institute of Chicago.
     */
    suspend fun fetchLiveMuseumGallery(
        category: MuseumArtCategory,
        searchQuery: String,
        pageIndex: Int,
        commonsContinueToken: String? = null
    ): MuseumPageResult = withContext(Dispatchers.IO) {
        val trimmed = searchQuery.trim()
        val combined = mutableListOf<LiveMuseumArtwork>()
        var nextToken: String? = null
        var totalEst = 0
        var lastErr: String? = null

        // Source 1: Cleveland Museum of Art Open Access (CC0)
        try {
            val cmaQuery = if (trimmed.isNotEmpty()) trimmed else category.metQuery
            val cmaResult = fetchClevelandMuseumCc0(
                query = cmaQuery,
                category = category,
                skip = (pageIndex - 1) * 20,
                limit = 20
            )
            combined.addAll(cmaResult.items)
            totalEst += cmaResult.totalAvailableEstimate
        } catch (t: Throwable) {
            lastErr = t.message
        }

        // Source 2: Wikimedia Commons (richest for actual photos of relics, cathedral statues, icons, and biblical paintings)
        try {
            val commonsResult = if (trimmed.isNotEmpty()) {
                fetchWikimediaSearchImages(
                    query = "$trimmed ${categoryKeywordHint(category)}",
                    category = category,
                    offset = (pageIndex - 1) * 24,
                    limit = 24
                )
            } else {
                fetchWikimediaCategoryImages(
                    commonsCategory = category.commonsCategory,
                    category = category,
                    continueToken = commonsContinueToken,
                    limit = 28
                )
            }
            combined.addAll(commonsResult.items)
            nextToken = commonsResult.nextPageToken
            totalEst += commonsResult.totalAvailableEstimate
        } catch (t: Throwable) {
            if (lastErr == null) lastErr = t.message
        }

        // Source 3: Art Institute of Chicago IIIF Open Access (super clean paintings, sculptures, medieval reliquaries)
        try {
            val articQuery = if (trimmed.isNotEmpty()) trimmed else category.articQuery
            val articResult = fetchArtInstituteOfChicago(
                query = articQuery,
                category = category,
                page = pageIndex,
                limit = 20
            )
            combined.addAll(articResult.items)
            totalEst += articResult.totalAvailableEstimate
        } catch (t: Throwable) {
            if (lastErr == null) lastErr = t.message
        }

        val deduped = combined.distinctBy { it.imageUrl }
        MuseumPageResult(
            items = deduped,
            totalAvailableEstimate = maxOf(totalEst, deduped.size),
            nextPageToken = nextToken,
            hasMore = nextToken != null || deduped.size >= 16,
            errorMessage = if (deduped.isEmpty()) lastErr else null
        )
    }

    /**
     * Fetches actual digitized original pages/folios of a historical manuscript or ancient Bible
     * from its Wikimedia Commons archive category so users can flip and zoom through real scans!
     */
    suspend fun fetchManuscriptFolios(
        commonsCategory: String,
        manuscriptNameEn: String,
        manuscriptNameEs: String,
        continueToken: String? = null,
        limit: Int = 30
    ): ManuscriptPagesBatch = withContext(Dispatchers.IO) {
        try {
            val encodedCat = URLEncoder.encode(commonsCategory, "UTF-8")
            val continueParam = if (!continueToken.isNullOrBlank()) {
                "&gcmcontinue=${URLEncoder.encode(continueToken, "UTF-8")}"
            } else {
                ""
            }
            val endpoint = "https://commons.wikimedia.org/w/api.php" +
                "?action=query&format=json&generator=categorymembers" +
                "&gcmtitle=$encodedCat&gcmtype=file&gcmlimit=$limit$continueParam" +
                "&prop=imageinfo&iiprop=url|extmetadata&iiurlwidth=960"

            val jsonText = httpGet(endpoint)
            val root = JSONObject(jsonText)
            val nextToken = root.optJSONObject("continue")?.optString("gcmcontinue")
                ?.takeIf { it.isNotBlank() }

            val pagesObj = root.optJSONObject("query")?.optJSONObject("pages")
            val folios = mutableListOf<ManuscriptFolioPage>()
            if (pagesObj != null) {
                val keys = pagesObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val pageObj = pagesObj.optJSONObject(key) ?: continue
                    val rawTitle = pageObj.optString("title", "")
                    val infoArr = pageObj.optJSONArray("imageinfo") ?: continue
                    val info = infoArr.optJSONObject(0) ?: continue
                    val thumbUrl = info.optString("thumburl", "").ifBlank { info.optString("url", "") }
                    if (!isSupportedImageUrl(thumbUrl)) continue

                    val descUrl = info.optString("descriptionurl", thumbUrl)
                    val meta = info.optJSONObject("extmetadata")
                    val cleanDesc = stripHtml(
                        meta?.optJSONObject("ImageDescription")?.optString("value").orEmpty()
                    ).take(260)
                    val prettyTitle = cleanCommonsFileName(rawTitle)

                    folios.add(
                        ManuscriptFolioPage(
                            id = "folio_${key}_${prettyTitle.hashCode()}",
                            folioTitle = prettyTitle,
                            captionEn = cleanDesc.ifBlank {
                                "Original archival folio scan from $manuscriptNameEn. Pinch or use zoom controls to inspect the calligraphy and illumination."
                            },
                            captionEs = cleanDesc.ifBlank {
                                "Folio original digitalizado de $manuscriptNameEs. Acerca la imagen para contemplar la caligrafía y las miniaturas originales."
                            },
                            imageUrl = thumbUrl,
                            sourcePageUrl = descUrl
                        )
                    )
                }
            }

            // Sort alphabetically by folio title so pages flow naturally (f. 1r, f. 1v, f. 2r...)
            val sortedFolios = folios.sortedBy { it.folioTitle.lowercase() }
            ManuscriptPagesBatch(
                pages = sortedFolios,
                nextContinueToken = nextToken,
                hasMore = nextToken != null
            )
        } catch (t: Throwable) {
            ManuscriptPagesBatch(
                pages = emptyList(),
                nextContinueToken = null,
                hasMore = false,
                errorMessage = t.message
            )
        }
    }

    /**
     * Searches Wikimedia Commons specifically for historical illuminated Bible/manuscript pages.
     */
    suspend fun searchManuscriptPages(
        query: String,
        offset: Int = 0,
        limit: Int = 24
    ): ManuscriptPagesBatch = withContext(Dispatchers.IO) {
        try {
            val encodedQ = URLEncoder.encode("$query illuminated manuscript folio", "UTF-8")
            val endpoint = "https://commons.wikimedia.org/w/api.php" +
                "?action=query&format=json&generator=search" +
                "&gsrnamespace=6&gsrsearch=$encodedQ&gsrlimit=$limit&gsroffset=$offset" +
                "&prop=imageinfo&iiprop=url|extmetadata&iiurlwidth=960"

            val jsonText = httpGet(endpoint)
            val root = JSONObject(jsonText)
            val hasMore = root.has("continue")
            val pagesObj = root.optJSONObject("query")?.optJSONObject("pages")
            val folios = mutableListOf<ManuscriptFolioPage>()
            if (pagesObj != null) {
                val keys = pagesObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val pageObj = pagesObj.optJSONObject(key) ?: continue
                    val rawTitle = pageObj.optString("title", "")
                    val info = pageObj.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
                    val thumbUrl = info.optString("thumburl", "").ifBlank { info.optString("url", "") }
                    if (!isSupportedImageUrl(thumbUrl)) continue
                    val descUrl = info.optString("descriptionurl", thumbUrl)
                    val meta = info.optJSONObject("extmetadata")
                    val cleanDesc = stripHtml(
                        meta?.optJSONObject("ImageDescription")?.optString("value").orEmpty()
                    ).take(260)
                    val prettyTitle = cleanCommonsFileName(rawTitle)
                    folios.add(
                        ManuscriptFolioPage(
                            id = "ms_search_${key}_${prettyTitle.hashCode()}",
                            folioTitle = prettyTitle,
                            captionEn = cleanDesc.ifBlank { "Digitized historical manuscript folio from Wikimedia Commons." },
                            captionEs = cleanDesc.ifBlank { "Folio de manuscrito histórico digitalizado de Wikimedia Commons." },
                            imageUrl = thumbUrl,
                            sourcePageUrl = descUrl
                        )
                    )
                }
            }
            ManuscriptPagesBatch(
                pages = folios,
                nextContinueToken = if (hasMore) (offset + limit).toString() else null,
                hasMore = hasMore
            )
        } catch (t: Throwable) {
            ManuscriptPagesBatch(
                pages = emptyList(),
                nextContinueToken = null,
                hasMore = false,
                errorMessage = t.message
            )
        }
    }

    private fun fetchWikimediaCategoryImages(
        commonsCategory: String,
        category: MuseumArtCategory,
        continueToken: String?,
        limit: Int
    ): MuseumPageResult {
        val encodedCat = URLEncoder.encode(commonsCategory, "UTF-8")
        val continueParam = if (!continueToken.isNullOrBlank()) {
            "&gcmcontinue=${URLEncoder.encode(continueToken, "UTF-8")}"
        } else {
            ""
        }
        val endpoint = "https://commons.wikimedia.org/w/api.php" +
            "?action=query&format=json&generator=categorymembers" +
            "&gcmtitle=$encodedCat&gcmtype=file&gcmlimit=$limit$continueParam" +
            "&prop=imageinfo&iiprop=url|extmetadata&iiurlwidth=500"

        val jsonText = httpGet(endpoint)
        val root = JSONObject(jsonText)
        val nextToken = root.optJSONObject("continue")?.optString("gcmcontinue")
            ?.takeIf { it.isNotBlank() }
        val items = parseWikimediaImagePages(root, category)
        return MuseumPageResult(
            items = items,
            totalAvailableEstimate = 2500,
            nextPageToken = nextToken,
            hasMore = nextToken != null
        )
    }

    private fun fetchWikimediaSearchImages(
        query: String,
        category: MuseumArtCategory,
        offset: Int,
        limit: Int
    ): MuseumPageResult {
        val encodedQ = URLEncoder.encode(query, "UTF-8")
        val endpoint = "https://commons.wikimedia.org/w/api.php" +
            "?action=query&format=json&generator=search" +
            "&gsrnamespace=6&gsrsearch=$encodedQ&gsrlimit=$limit&gsroffset=$offset" +
            "&prop=imageinfo&iiprop=url|extmetadata&iiurlwidth=500"

        val jsonText = httpGet(endpoint)
        val root = JSONObject(jsonText)
        val hasMore = root.has("continue")
        val items = parseWikimediaImagePages(root, category)
        return MuseumPageResult(
            items = items,
            totalAvailableEstimate = 1500,
            nextPageToken = if (hasMore) (offset + limit).toString() else null,
            hasMore = hasMore
        )
    }

    private fun parseWikimediaImagePages(
        root: JSONObject,
        category: MuseumArtCategory
    ): List<LiveMuseumArtwork> {
        val pagesObj = root.optJSONObject("query")?.optJSONObject("pages") ?: return emptyList()
        val list = mutableListOf<LiveMuseumArtwork>()
        val keys = pagesObj.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            val pageObj = pagesObj.optJSONObject(key) ?: continue
            val rawTitle = pageObj.optString("title", "")
            val info = pageObj.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
            val thumbUrl = info.optString("thumburl", "").ifBlank { info.optString("url", "") }
            if (!isSupportedImageUrl(thumbUrl)) continue

            val descUrl = info.optString("descriptionurl", thumbUrl)
            val meta = info.optJSONObject("extmetadata")
            val artist = stripHtml(meta?.optJSONObject("Artist")?.optString("value").orEmpty()).take(90)
            val date = stripHtml(meta?.optJSONObject("DateTimeOriginal")?.optString("value").orEmpty()).take(40)
            val desc = stripHtml(meta?.optJSONObject("ImageDescription")?.optString("value").orEmpty()).take(220)
            val license = stripHtml(meta?.optJSONObject("LicenseShortName")?.optString("value").orEmpty())
            val title = cleanCommonsFileName(rawTitle)
            val byline = listOf(artist, date).filter { it.isNotBlank() }.joinToString(" • ")
                .ifBlank { "Sacred Heritage Archive" }

            list.add(
                LiveMuseumArtwork(
                    id = "wc_${key}_${title.hashCode()}",
                    title = title,
                    artistAndDate = byline,
                    institution = if (license.isNotBlank()) "Wikimedia Commons ($license)" else "Wikimedia Commons Archive",
                    mediumOrNotes = desc.ifBlank { "Public-access sacred heritage photograph from Wikimedia Commons." },
                    imageUrl = thumbUrl,
                    sourcePageUrl = descUrl,
                    category = category
                )
            )
        }
        return list
    }

    private fun fetchArtInstituteOfChicago(
        query: String,
        category: MuseumArtCategory,
        page: Int,
        limit: Int
    ): MuseumPageResult {
        val encodedQ = URLEncoder.encode(query, "UTF-8")
        val endpoint = "https://api.artic.edu/api/v1/artworks/search" +
            "?q=$encodedQ&query[term][is_public_domain]=true" +
            "&fields=id,title,artist_display,date_display,medium_display,image_id,artwork_type_title,place_of_origin" +
            "&limit=$limit&page=$page"

        val jsonText = httpGet(endpoint)
        val root = JSONObject(jsonText)
        val pagination = root.optJSONObject("pagination")
        val total = pagination?.optInt("total", 0) ?: 0
        val iiifBase = root.optJSONObject("config")?.optString("iiif_url")
            ?.takeIf { it.isNotBlank() } ?: "https://www.artic.edu/iiif/2"

        val dataArr = root.optJSONArray("data") ?: return MuseumPageResult(emptyList(), total, null, false)
        val results = mutableListOf<LiveMuseumArtwork>()
        for (i in 0 until dataArr.length()) {
            val obj = dataArr.optJSONObject(i) ?: continue
            val imageId = obj.optString("image_id", "")
            if (imageId.isBlank() || imageId == "null") continue

            val artId = obj.optInt("id", i)
            val title = obj.optString("title", "Sacred Masterwork").trim()
            val artist = obj.optString("artist_display", "").replace("\n", " ").trim().take(100)
            val date = obj.optString("date_display", "").trim()
            val medium = obj.optString("medium_display", "").trim()
            val origin = obj.optString("place_of_origin", "").trim()
            val artType = obj.optString("artwork_type_title", "").trim()

            val byline = listOf(artist, date).filter { it.isNotBlank() }.joinToString(" • ")
                .ifBlank { "Historic Masterwork" }
            val notes = listOf(artType, medium, origin).filter { it.isNotBlank() }.joinToString(" • ")
                .ifBlank { "Public-domain work from the Art Institute of Chicago Open Access collection." }

            results.add(
                LiveMuseumArtwork(
                    id = "artic_$artId",
                    title = title,
                    artistAndDate = byline,
                    institution = "Art Institute of Chicago (CC0 Public Domain)",
                    mediumOrNotes = notes,
                    imageUrl = "$iiifBase/$imageId/full/843,/0/default.jpg",
                    sourcePageUrl = "https://www.artic.edu/artworks/$artId",
                    category = category
                )
            )
        }
        return MuseumPageResult(
            items = results,
            totalAvailableEstimate = total,
            nextPageToken = null,
            hasMore = (page * limit) < total
        )
    }

    private fun fetchClevelandMuseumCc0(
        query: String,
        category: MuseumArtCategory,
        skip: Int,
        limit: Int
    ): MuseumPageResult {
        val encodedQ = URLEncoder.encode(query, "UTF-8")
        val endpoint = "https://openaccess-api.clevelandart.org/api/artworks/" +
            "?cc0&has_image=1&q=$encodedQ&limit=$limit&skip=$skip"
        val jsonText = httpGet(endpoint)
        val root = JSONObject(jsonText)
        val total = root.optJSONObject("info")?.optInt("total", 0) ?: 0
        val dataArr = root.optJSONArray("data") ?: return MuseumPageResult(emptyList(), total, null, false)
        val results = mutableListOf<LiveMuseumArtwork>()
        for (i in 0 until dataArr.length()) {
            val obj = dataArr.optJSONObject(i) ?: continue
            val images = obj.optJSONObject("images")
            val webUrl = images?.optJSONObject("web")?.optString("url").orEmpty()
            if (!isSupportedImageUrl(webUrl)) continue
            val idVal = obj.optInt("id", i)
            val title = obj.optString("title", "Sacred Masterwork").trim()
            val creatorsArr = obj.optJSONArray("creators")
            val artist = buildString {
                if (creatorsArr != null && creatorsArr.length() > 0) {
                    append(creatorsArr.optJSONObject(0)?.optString("description").orEmpty())
                }
            }.trim().take(100)
            val date = obj.optString("creation_date", "").trim()
            val technique = obj.optString("technique", "").trim()
            val measurements = obj.optString("measurements", "").trim()
            val wallDesc = obj.optString("wall_description", "").trim()
            val department = obj.optString("department", "").trim()
            val pageUrl = obj.optString("url", "https://www.clevelandart.org/art/$idVal")

            val byline = listOf(artist, date).filter { it.isNotBlank() }.joinToString(" • ")
                .ifBlank { "Cleveland Museum of Art" }
            val notes = buildString {
                if (wallDesc.isNotBlank()) append(wallDesc)
                val meta = listOf(department, technique, measurements).filter { it.isNotBlank() }.joinToString(" • ")
                if (meta.isNotBlank()) {
                    if (isNotEmpty()) append("\n\n")
                    append(meta)
                }
                if (isEmpty()) append("CC0 Public Domain sacred artwork from the Cleveland Museum of Art Open Access archive.")
            }

            results.add(
                LiveMuseumArtwork(
                    id = "cma_live_$idVal",
                    title = title,
                    artistAndDate = byline,
                    institution = "Cleveland Museum of Art (CC0 Public Domain)",
                    mediumOrNotes = notes,
                    imageUrl = webUrl,
                    sourcePageUrl = pageUrl,
                    category = category
                )
            )
        }
        return MuseumPageResult(
            items = results,
            totalAvailableEstimate = total,
            nextPageToken = null,
            hasMore = (skip + limit) < total
        )
    }

    private fun categoryKeywordHint(category: MuseumArtCategory): String = when (category) {
        MuseumArtCategory.ALL -> "christian sacred art"
        MuseumArtCategory.HOLY_MOTHER_MARY -> "virgin mary madonna annunciation"
        MuseumArtCategory.JESUS_CHRIST -> "jesus christ savior gospel nativity"
        MuseumArtCategory.GOD_THE_FATHER -> "god the father creation trinity"
        MuseumArtCategory.THE_HOLY_SPIRIT -> "holy spirit pentecost dove"
        MuseumArtCategory.THE_SAINTS -> "christian saint martyr apostle"
        MuseumArtCategory.EARTH_CREATION -> "creation garden nature eden francis"
        MuseumArtCategory.RELICS -> "reliquary relic"
        MuseumArtCategory.STATUES -> "statue sculpture saint virgin"
        MuseumArtCategory.PAINTINGS -> "painting bible saint"
        MuseumArtCategory.ICONS_GLASS -> "icon stained glass"
        MuseumArtCategory.ILLUMINATED_MANUSCRIPTS -> "illuminated manuscript folio codex"
        MuseumArtCategory.ANGELS -> "archangel michael gabriel raphael angel"
        MuseumArtCategory.DEVOTIONAL -> "devotional rosary sacred heart cross"
        MuseumArtCategory.CATHEDRALS -> "cathedral altar basilica"
    }

    private fun httpGet(urlString: String): String {
        val conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            if (stream == null) {
                throw IllegalStateException("HTTP $code")
            }
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }

    private fun isSupportedImageUrl(url: String): Boolean {
        if (url.isBlank()) return false
        val lower = url.lowercase()
        if (lower.endsWith(".ogg") || lower.endsWith(".ogv") || lower.endsWith(".webm") ||
            lower.endsWith(".pdf") || lower.endsWith(".djvu") || lower.endsWith(".svg") ||
            lower.endsWith(".mp4") || lower.endsWith(".wav")
        ) {
            return false
        }
        return lower.startsWith("https://")
    }

    private fun cleanCommonsFileName(raw: String): String {
        return raw
            .removePrefix("File:")
            .substringBeforeLast('.')
            .replace('_', ' ')
            .replace(Regex("\\s+"), " ")
            .trim()
            .ifBlank { "Sacred Artwork" }
    }

    private fun stripHtml(input: String): String {
        if (input.isBlank()) return ""
        return input
            .replace(Regex("<[^>]*>"), " ")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#039;", "'")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
