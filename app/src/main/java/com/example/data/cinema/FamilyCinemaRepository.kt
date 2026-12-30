package com.example.data.cinema

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

data class FamilyVideoSource(
    val label: String,
    val url: String
)

data class FamilyCinemaVideo(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val category: String,
    val sectionTags: List<String>,
    val kidsSafe: Boolean,
    val ageRating: String,
    val duration: String,
    val sourceName: String,
    val embedUrl: String,
    val alternateSources: List<FamilyVideoSource>,
    val thumbnailUrl: String,
    val summaryEn: String,
    val summaryEs: String,
    val storyConnectionEn: String,
    val storyConnectionEs: String,
    val isLiveSearchResult: Boolean = false
) {
    fun displayTitle(isEs: Boolean): String = if (isEs) titleEs.ifBlank { titleEn } else titleEn
    fun displaySummary(isEs: Boolean): String = if (isEs) summaryEs.ifBlank { summaryEn } else summaryEn
    fun displayStoryConnection(isEs: Boolean): String = if (isEs) storyConnectionEs.ifBlank { storyConnectionEn } else storyConnectionEn
    fun allPlayableSources(): List<FamilyVideoSource> {
        val list = mutableListOf<FamilyVideoSource>()
        if (embedUrl.isNotBlank()) {
            list.add(FamilyVideoSource(sourceName.ifBlank { "Primary Stream" }, embedUrl))
        }
        alternateSources.forEach { src ->
            if (src.url.isNotBlank() && list.none { it.url == src.url }) {
                list.add(src)
            }
        }
        return list
    }
}

enum class CinemaFilterCategory(val labelEn: String, val labelEs: String) {
    ALL("All Films & Tutorials", "Todo Cine y Tutoriales"),
    KIDS_CARTOONS("Kids Bible Cartoons", "Caricaturas Bíblicas"),
    KIDS_SINGALONGS("Kids Sing-Alongs", "Cantos Infantiles"),
    SAINTS_ROSARY("Saints, Rosary & Faith", "Santos, Rosario y Fe"),
    CONCERTS("Sacred Concerts", "Conciertos Sagrados"),
    TUTORIALS("Practical Tutorials", "Tutoriales Prácticos")
}

object FamilyCinemaRepository {

    @Volatile
    private var cachedVideos: List<FamilyCinemaVideo>? = null

    private const val USER_AGENT = "SacredLightAndroidApp/34.0 (https://sacred-light.ai.studio)"

    fun loadCuratedVideos(context: Context): List<FamilyCinemaVideo> {
        cachedVideos?.let { return it }
        val results = mutableListOf<FamilyCinemaVideo>()
        try {
            val stream = context.assets.open("offline_data/webapp_sync/family_cinema_videos.json")
            val jsonText = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
            val root = JSONObject(jsonText)
            val arr = root.optJSONArray("videos") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val tags = mutableListOf<String>()
                val tArr = o.optJSONArray("sectionTags")
                if (tArr != null) {
                    for (t in 0 until tArr.length()) {
                        val v = tArr.optString(t).trim()
                        if (v.isNotBlank()) tags.add(v)
                    }
                }
                val alts = mutableListOf<FamilyVideoSource>()
                val aArr = o.optJSONArray("alternateSources")
                if (aArr != null) {
                    for (a in 0 until aArr.length()) {
                        val ao = aArr.optJSONObject(a)
                        if (ao != null) {
                            val label = ao.optString("label", "Mirror ${a + 1}")
                            val url = ao.optString("url", "")
                            if (url.isNotBlank()) alts.add(FamilyVideoSource(label, url))
                        } else {
                            val rawUrl = aArr.optString(a, "")
                            if (rawUrl.isNotBlank()) alts.add(FamilyVideoSource("Mirror ${a + 1}", rawUrl))
                        }
                    }
                }
                results.add(
                    FamilyCinemaVideo(
                        id = o.optString("id", "vid_$i"),
                        titleEn = o.optString("titleEn", "Sacred Family Film"),
                        titleEs = o.optString("titleEs", ""),
                        category = o.optString("category", "FAMILY_FAITH"),
                        sectionTags = tags,
                        kidsSafe = o.optBoolean("kidsSafe", true),
                        ageRating = o.optString("ageRating", "All Ages · Ad-Free"),
                        duration = o.optString("duration", "12:00"),
                        sourceName = o.optString("sourceName", "Internet Archive"),
                        embedUrl = o.optString("embedUrl", ""),
                        alternateSources = alts,
                        thumbnailUrl = o.optString("thumbnailUrl", ""),
                        summaryEn = o.optString("summaryEn", ""),
                        summaryEs = o.optString("summaryEs", ""),
                        storyConnectionEn = o.optString("storyConnectionEn", ""),
                        storyConnectionEs = o.optString("storyConnectionEs", "")
                    )
                )
            }
        } catch (_: Throwable) {
            // Return empty safely if unavailable in JVM unit test without assets
        }
        cachedVideos = results
        return results
    }

    fun videosForSection(
        context: Context,
        sectionTag: String,
        kidsOnly: Boolean = false,
        maxItems: Int = 8
    ): List<FamilyCinemaVideo> {
        val all = loadCuratedVideos(context)
        val tagLower = sectionTag.lowercase()
        val matched = all.filter { vid ->
            val safeOk = !kidsOnly || vid.kidsSafe
            val tagOk = vid.sectionTags.any { it.equals(tagLower, ignoreCase = true) || it.lowercase().contains(tagLower) } ||
                vid.category.lowercase().contains(tagLower) ||
                vid.titleEn.lowercase().contains(tagLower)
            safeOk && tagOk
        }
        return if (matched.isNotEmpty()) matched.take(maxItems) else all.filter { !kidsOnly || it.kidsSafe }.take(maxItems)
    }

    fun matchesFilter(video: FamilyCinemaVideo, filter: CinemaFilterCategory): Boolean {
        if (filter == CinemaFilterCategory.ALL) return true
        val cat = video.category.lowercase()
        val tags = video.sectionTags.joinToString(" ").lowercase()
        val title = video.titleEn.lowercase()
        return when (filter) {
            CinemaFilterCategory.KIDS_CARTOONS ->
                "cartoon" in cat || "kids_bible" in cat || "animated" in title ||
                    "beginner" in title || "davey" in title || "veggie" in title || "hanna" in title
            CinemaFilterCategory.KIDS_SINGALONGS ->
                "sing" in cat || "sing" in title || "cedarmont" in title || "praise" in title || "sunday school" in title
            CinemaFilterCategory.SAINTS_ROSARY ->
                "saint" in cat || "rosary" in cat || "documentary" in cat || "faith" in cat ||
                    "rosary" in tags || "saints" in tags
            CinemaFilterCategory.CONCERTS ->
                "concert" in cat || "music" in cat || "messiah" in title || "bach" in title || "ave maria" in title
            CinemaFilterCategory.TUTORIALS ->
                "tutorial" in cat || "how" in cat || "earth" in tags || "home" in tags ||
                    "guitar" in title || "permaculture" in title || "first aid" in title || "sewing" in title
            CinemaFilterCategory.ALL -> true
        }
    }

    /**
     * Safe, ad-free live search across Internet Archive public-domain movies & Wikimedia Commons videos.
     */
    suspend fun searchSafeLiveVideos(
        query: String,
        kidsOnly: Boolean = false
    ): List<FamilyCinemaVideo> = withContext(Dispatchers.IO) {
        val clean = query.trim()
        if (clean.length < 2) return@withContext emptyList()
        val out = mutableListOf<FamilyCinemaVideo>()

        // 1. Internet Archive curated family-safe search
        try {
            val safeTopic = if (kidsOnly) "$clean bible kids cartoon family" else "$clean christian sacred documentary music"
            val q = URLEncoder.encode("($safeTopic) AND mediatype:(movies)", "UTF-8")
            val endpoint = "https://archive.org/advancedsearch.php?q=$q&fl[]=identifier&fl[]=title&fl[]=description&fl[]=runtime&rows=12&page=1&output=json"
            val text = httpGet(endpoint)
            val docs = JSONObject(text).optJSONObject("response")?.optJSONArray("docs") ?: JSONArray()
            for (i in 0 until docs.length()) {
                val d = docs.optJSONObject(i) ?: continue
                val ident = d.optString("identifier", "").trim()
                if (ident.isBlank()) continue
                val title = d.optString("title", ident).trim()
                val lower = "$title ${d.optString("description", "")}".lowercase()
                if (isBlockedTerm(lower)) continue
                val desc = d.optString("description", "").replace(Regex("<[^>]*>"), " ").trim().take(240)
                val runtime = d.optString("runtime", "Full Feature")
                out.add(
                    FamilyCinemaVideo(
                        id = "ia_live_$ident",
                        titleEn = title,
                        titleEs = title,
                        category = if (kidsOnly) "KIDS_CARTOONS" else "DOCUMENTARY",
                        sectionTags = listOf("archive", "live"),
                        kidsSafe = true,
                        ageRating = "Public Domain · Ad-Free",
                        duration = runtime,
                        sourceName = "Internet Archive",
                        embedUrl = "https://archive.org/embed/$ident",
                        alternateSources = listOf(
                            FamilyVideoSource("Archive.org Details", "https://archive.org/details/$ident")
                        ),
                        thumbnailUrl = "https://archive.org/services/img/$ident",
                        summaryEn = desc.ifBlank { "Ad-free public-domain recording preserved on Internet Archive." },
                        summaryEs = desc.ifBlank { "Grabación de dominio público sin anuncios en Internet Archive." },
                        storyConnectionEn = "Family-safe streaming via Internet Archive Open Library.",
                        storyConnectionEs = "Reproducción segura y familiar vía Internet Archive.",
                        isLiveSearchResult = true
                    )
                )
            }
        } catch (_: Throwable) {
            // Gracefully keep offline & Wikimedia results
        }

        // 2. Wikimedia Commons educational video files
        try {
            val encoded = URLEncoder.encode("$clean sacred church choir bible filetype:video", "UTF-8")
            val endpoint = "https://commons.wikimedia.org/w/api.php?action=query&format=json&generator=search&gsrnamespace=6&gsrsearch=$encoded&gsrlimit=8&prop=imageinfo&iiprop=url|extmetadata"
            val text = httpGet(endpoint)
            val pages = JSONObject(text).optJSONObject("query")?.optJSONObject("pages")
            if (pages != null) {
                val keys = pages.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    val p = pages.optJSONObject(k) ?: continue
                    val rawTitle = p.optString("title", "").removePrefix("File:").substringBeforeLast('.').replace('_', ' ')
                    if (isBlockedTerm(rawTitle.lowercase())) continue
                    val info = p.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
                    val url = info.optString("url", "")
                    val descUrl = info.optString("descriptionurl", url)
                    if (!url.startsWith("https://")) continue
                    out.add(
                        FamilyCinemaVideo(
                            id = "wc_vid_$k",
                            titleEn = rawTitle,
                            titleEs = rawTitle,
                            category = "DOCUMENTARY",
                            sectionTags = listOf("wikimedia", "live"),
                            kidsSafe = true,
                            ageRating = "Wikimedia CC · Ad-Free",
                            duration = "Media Clip",
                            sourceName = "Wikimedia Commons",
                            embedUrl = url,
                            alternateSources = listOf(FamilyVideoSource("Wikimedia Page", descUrl)),
                            thumbnailUrl = "",
                            summaryEn = "Open-license sacred heritage media from Wikimedia Commons.",
                            summaryEs = "Video educativo de dominio abierto de Wikimedia Commons.",
                            storyConnectionEn = "Verified open-access media resource.",
                            storyConnectionEs = "Recurso multimedia verificado de acceso abierto.",
                            isLiveSearchResult = true
                        )
                    )
                }
            }
        } catch (_: Throwable) {
            // Gracefully ignore when offline
        }
        out.distinctBy { it.embedUrl }
    }

    private fun isBlockedTerm(lower: String): Boolean {
        val blocked = listOf("xxx", "porn", "nsfw", "nude", "horror", "slasher", "gore", "explicit", "adult only")
        return blocked.any { it in lower }
    }

    private fun httpGet(urlString: String): String {
        val conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10_000
            readTimeout = 10_000
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val stream = if (conn.responseCode in 200..299) conn.inputStream else conn.errorStream
            if (stream == null) throw IllegalStateException("HTTP ${conn.responseCode}")
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
        } finally {
            conn.disconnect()
        }
    }
}
