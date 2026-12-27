package com.example.data.network

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log
import com.example.media.SacredMusicEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

private const val REAL_MUSIC_TAG = "OfflineRealMusicAudio"

data class RealSacredAudioSource(
    val hymnId: String,
    val directUrl: String,
    val commonsSearchQuery: String,
    val fileExtension: String = "ogg",
    val performerLabelEn: String,
    val performerLabelEs: String
)

/**
 * Manages real public-domain MP3/OGG choral, organ, orchestral, and Gregorian chant
 * recordings downloaded from Wikimedia Commons / Internet Archive and stored 100% offline
 * inside `context.filesDir/offline_music/` for native Android `MediaPlayer` playback.
 */
object OfflineRealMusicAudioRepository {

    private val _playingHymnId = MutableStateFlow<String?>(null)
    val playingHymnId: StateFlow<String?> = _playingHymnId.asStateFlow()

    private val _isPlayingRealAudio = MutableStateFlow(false)
    val isPlayingRealAudio: StateFlow<Boolean> = _isPlayingRealAudio.asStateFlow()

    private val _savedHymnIds = MutableStateFlow<Set<String>>(emptySet())
    val savedHymnIds: StateFlow<Set<String>> = _savedHymnIds.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private val playerLock = Any()

    /**
     * Curated verified public-domain choral, organ, violin, and Gregorian chant recordings
     * (Wikimedia Commons Special:FilePath resolves directly to CDN audio files, with an
     * automatic Wikimedia Commons API fallback query if a filename changes).
     */
    val curatedRealAudioSources: Map<String, RealSacredAudioSource> = listOf(
        RealSacredAudioSource(
            hymnId = "music_salve_regina",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Salve_Regina_-_Gregorian_Chant.ogg",
            commonsSearchQuery = "Salve Regina filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Monastic Gregorian Choir (Public Domain)",
            performerLabelEs = "Coro Gregoriano Monástico (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_maria_schubert",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Schubert_-_Ave_Maria.ogg",
            commonsSearchQuery = "Schubert Ave Maria filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Schubert Ave Maria Recording (Public Domain)",
            performerLabelEs = "Grabación Ave María de Schubert (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_immaculate_mary",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Lourdes_hymn.ogg",
            commonsSearchQuery = "Immaculate Mary Lourdes hymn filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Lourdes Marian Pilgrimage Recording (Public Domain)",
            performerLabelEs = "Grabación Himno de Lourdes (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_panis_angelicus",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/C%C3%A9sar_Franck_-_Panis_Angelicus.ogg",
            commonsSearchQuery = "Panis Angelicus Franck filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "César Franck Panis Angelicus (Public Domain)",
            performerLabelEs = "Panis Angelicus de César Franck (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_tantum_ergo",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Pange_lingua_gloriosi.ogg",
            commonsSearchQuery = "Pange Lingua Tantum Ergo filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Gregorian Pange Lingua / Tantum Ergo (Public Domain)",
            performerLabelEs = "Canto Gregoriano Pange Lingua / Tantum Ergo"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_verum_mozart",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Mozart_-_Ave_verum_corpus_K._618.ogg",
            commonsSearchQuery = "Mozart Ave verum corpus filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Mozart Choir & Strings K. 618 (Public Domain)",
            performerLabelEs = "Coro y Cuerdas Ave Verum Corpus de Mozart"
        ),
        RealSacredAudioSource(
            hymnId = "music_veni_creator",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Veni_Creator_Spiritus.ogg",
            commonsSearchQuery = "Veni Creator Spiritus filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Pentecost Gregorian Chant (Public Domain)",
            performerLabelEs = "Canto Gregoriano de Pentecostés (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_palestrina_sicut_cervus",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Palestrina_-_Sicut_cervus.ogg",
            commonsSearchQuery = "Palestrina Sicut cervus filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Renaissance Polyphonic Choir (Public Domain)",
            performerLabelEs = "Coro Polifónico Renacentista (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_amazing_grace",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Amazing_Grace.ogg",
            commonsSearchQuery = "Amazing Grace hymn filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Classic Hymn Recording (Public Domain)",
            performerLabelEs = "Grabación Himno Sublime Gracia (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_joyful_joyful",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Beethoven_Symphony_No._9_-_4th_movement_-_Ode_to_Joy.ogg",
            commonsSearchQuery = "Beethoven Ode to Joy Symphony 9 filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Symphony Orchestra & Chorus (Public Domain)",
            performerLabelEs = "Orquesta Sinfónica y Coro (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_holy_god_we_praise",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Grosser_Gott_wir_loben_dich.ogg",
            commonsSearchQuery = "Grosser Gott wir loben dich filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Cathedral Organ & Choir Te Deum (Public Domain)",
            performerLabelEs = "Órgano Catedralicio y Coro Te Deum"
        ),
        RealSacredAudioSource(
            hymnId = "music_jesu_joy",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Jesu_Joy_of_Man%27s_Desiring.ogg",
            commonsSearchQuery = "Jesu Joy of Man Desiring Bach filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Bach BWV 147 Instrumental/Choral (Public Domain)",
            performerLabelEs = "Bach BWV 147 Instrumental/Coral (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_handel_messiah",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_messiah_-_44_hallelujah.ogg",
            commonsSearchQuery = "Handel Messiah Hallelujah filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "MIT Concert Choir & Orchestra (Public Domain)",
            performerLabelEs = "Coro y Orquesta El Mesías de Händel (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_vivaldi_gloria",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Vivaldi_-_Gloria_RV_589_-_1._Gloria_in_excelsis_Deo.ogg",
            commonsSearchQuery = "Vivaldi Gloria RV 589 filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Baroque Choir & Strings (Public Domain)",
            performerLabelEs = "Coro Barroco y Cuerdas (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_silent_night",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Stille_Nacht_-_Silent_Night.ogg",
            commonsSearchQuery = "Silent Night Stille Nacht filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Choral Silent Night Recording (Public Domain)",
            performerLabelEs = "Grabación Coral Noche de Paz (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_o_come_all_ye_faithful",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Adeste_Fideles.ogg",
            commonsSearchQuery = "Adeste Fideles filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Adeste Fideles Organ & Choir (Public Domain)",
            performerLabelEs = "Adeste Fideles Órgano y Coro (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_holy_holy_holy",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Holy_Holy_Holy_(Nicaea).ogg",
            commonsSearchQuery = "Holy Holy Holy Nicaea filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Pipe Organ Hymn Recording (Public Domain)",
            performerLabelEs = "Grabación en Órgano de Tubos (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_abide_with_me",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Abide_with_Me.ogg",
            commonsSearchQuery = "Abide with Me hymn filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Evening Organ & Vocal Recording (Public Domain)",
            performerLabelEs = "Grabación Vespertina de Órgano y Voz"
        ),
        RealSacredAudioSource(
            hymnId = "music_adoro_te_devote",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Adoro_te_devote.ogg",
            commonsSearchQuery = "Adoro te devote filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Benedictine Chant Recording (Public Domain)",
            performerLabelEs = "Grabación de Canto Benedictino (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_ubi_caritas",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ubi_caritas.ogg",
            commonsSearchQuery = "Ubi caritas chant filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Choral Chant Recording (Public Domain)",
            performerLabelEs = "Grabación Coral Ubi Caritas (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_maris_stella",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maris_Stella.ogg",
            commonsSearchQuery = "Ave Maris Stella filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Vespers Marian Chant (Public Domain)",
            performerLabelEs = "Canto Mariano de Vísperas (Dominio Público)"
        ),
        RealSacredAudioSource(
            hymnId = "music_regina_caeli",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Regina_Caeli.ogg",
            commonsSearchQuery = "Regina Caeli chant filetype:audio",
            fileExtension = "ogg",
            performerLabelEn = "Easter Antiphon Choir (Public Domain)",
            performerLabelEs = "Coro Antífona Pascual (Dominio Público)"
        )
    ).associateBy { it.hymnId }

    private fun musicDir(context: Context): File =
        File(context.filesDir, "offline_music").apply { mkdirs() }

    fun localAudioFile(context: Context, hymnId: String): File? {
        val dir = musicDir(context)
        val candidates = listOf("mp3", "ogg", "m4a", "wav")
        return candidates
            .map { ext -> File(dir, "$hymnId.$ext") }
            .firstOrNull { it.exists() && it.length() > 4096L }
    }

    fun refreshSavedInventory(context: Context): Set<String> {
        val dir = musicDir(context)
        val saved = dir.listFiles()
            ?.filter { it.isFile && it.length() > 4096L }
            ?.map { it.nameWithoutExtension }
            ?.toSet()
            ?: emptySet()
        _savedHymnIds.value = saved
        return saved
    }

    fun isSavedOffline(context: Context, hymnId: String): Boolean =
        localAudioFile(context, hymnId) != null

    fun deleteOfflineRecording(context: Context, hymnId: String) {
        if (_playingHymnId.value == hymnId) {
            stopRealAudio()
        }
        localAudioFile(context, hymnId)?.delete()
        refreshSavedInventory(context)
    }

    /**
     * Downloads a real public-domain MP3/OGG recording for the requested hymn into app storage
     * so it plays 100% offline anytime via MediaPlayer. Falls back to live Wikimedia Commons
     * Audio Search API (and then Archive.org audio search) if the direct URL is unavailable.
     */
    suspend fun downloadRealAudioOffline(
        context: Context,
        hymnId: String,
        fallbackTitleQuery: String
    ): Result<File> = withContext(Dispatchers.IO) {
        val source = curatedRealAudioSources[hymnId]
        val dir = musicDir(context)

        // 1. Try curated direct Wikimedia Commons URL first
        if (source != null) {
            val directAttempt = downloadAudioFromUrl(
                urlStr = source.directUrl,
                targetFile = File(dir, "$hymnId.${source.fileExtension}")
            )
            if (directAttempt != null) {
                refreshSavedInventory(context)
                return@withContext Result.success(directAttempt)
            }
        }

        // 2. Dynamic Wikimedia Commons public-domain audio lookup (MP3/OGG/WAV)
        val query = source?.commonsSearchQuery ?: "$fallbackTitleQuery filetype:audio"
        val discoveredUrl = findWikimediaCommonsAudioUrl(query)
            ?: findWikimediaCommonsAudioUrl(fallbackTitleQuery)
        if (discoveredUrl != null) {
            val ext = when {
                discoveredUrl.endsWith(".mp3", ignoreCase = true) -> "mp3"
                discoveredUrl.endsWith(".ogg", ignoreCase = true) || discoveredUrl.endsWith(".oga", ignoreCase = true) -> "ogg"
                discoveredUrl.endsWith(".wav", ignoreCase = true) -> "wav"
                else -> "ogg"
            }
            val apiAttempt = downloadAudioFromUrl(
                urlStr = discoveredUrl,
                targetFile = File(dir, "$hymnId.$ext")
            )
            if (apiAttempt != null) {
                refreshSavedInventory(context)
                return@withContext Result.success(apiAttempt)
            }
        }

        // 3. Archive.org public-domain MP3 fallback lookup
        val archiveMp3Url = findArchiveOrgMp3Url(fallbackTitleQuery)
        if (archiveMp3Url != null) {
            val archiveAttempt = downloadAudioFromUrl(
                urlStr = archiveMp3Url,
                targetFile = File(dir, "$hymnId.mp3")
            )
            if (archiveAttempt != null) {
                refreshSavedInventory(context)
                return@withContext Result.success(archiveAttempt)
            }
        }

        Result.failure(
            IllegalStateException("Could not reach public-domain audio recording online; authentic offline melody remains ready.")
        )
    }

    private fun downloadAudioFromUrl(urlStr: String, targetFile: File): File? {
        var currentUrl = urlStr
        var redirects = 0
        while (redirects < 5) {
            val conn = (URL(currentUrl).openConnection() as? HttpURLConnection) ?: return null
            try {
                conn.instanceFollowRedirects = true
                conn.connectTimeout = 10_000
                conn.readTimeout = 20_000
                conn.setRequestProperty(
                    "User-Agent",
                    "SacredLightAndroid/27.0 (https://sacredlight.app; devotional public-domain audio)"
                )
                val code = conn.responseCode
                if (code in 300..399) {
                    val location = conn.getHeaderField("Location") ?: return null
                    currentUrl = URL(URL(currentUrl), location).toString()
                    redirects++
                    continue
                }
                if (code != HttpURLConnection.HTTP_OK) return null
                val contentType = (conn.contentType ?: "").lowercase()
                if (contentType.contains("text/html")) return null

                val tmp = File(targetFile.parentFile, "${targetFile.name}.part")
                conn.inputStream.use { input ->
                    FileOutputStream(tmp).use { output ->
                        val buf = ByteArray(16_384)
                        var total = 0L
                        val maxBytes = 14L * 1024L * 1024L // 14 MB cap per hymn recording
                        while (true) {
                            val read = input.read(buf)
                            if (read <= 0) break
                            total += read
                            if (total > maxBytes) {
                                tmp.delete()
                                return null
                            }
                            output.write(buf, 0, read)
                        }
                    }
                }
                if (tmp.length() < 4096L) {
                    tmp.delete()
                    return null
                }
                if (targetFile.exists()) targetFile.delete()
                tmp.renameTo(targetFile)
                return targetFile
            } catch (e: Exception) {
                Log.w(REAL_MUSIC_TAG, "Audio download failed for $currentUrl", e)
                return null
            } finally {
                conn.disconnect()
            }
        }
        return null
    }

    private fun findWikimediaCommonsAudioUrl(query: String): String? {
        val cleanQuery = query.replace(Regex("[^A-Za-z0-9\\sáéíóúñÁÉÍÓÚÑ:]"), " ").trim()
        if (cleanQuery.isBlank()) return null
        val encoded = URLEncoder.encode(cleanQuery, "UTF-8")
        val apiUrl =
            "https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrnamespace=6&gsrsearch=$encoded&gsrlimit=6&prop=imageinfo&iiprop=url|mime&format=json"
        val conn = (URL(apiUrl).openConnection() as? HttpURLConnection) ?: return null
        return try {
            conn.connectTimeout = 8_000
            conn.readTimeout = 10_000
            conn.setRequestProperty("User-Agent", "SacredLightAndroid/27.0")
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return null
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            val pages = JSONObject(body).optJSONObject("query")?.optJSONObject("pages") ?: return null
            val keys = pages.keys()
            while (keys.hasNext()) {
                val page = pages.optJSONObject(keys.next()) ?: continue
                val info = page.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
                val mime = info.optString("mime", "").lowercase()
                val url = info.optString("url", "")
                if (url.startsWith("https://") && (mime.startsWith("audio/") || url.endsWith(".ogg", true) || url.endsWith(".mp3", true))) {
                    return url
                }
            }
            null
        } catch (e: Exception) {
            Log.w(REAL_MUSIC_TAG, "Commons audio API search failed", e)
            null
        } finally {
            conn.disconnect()
        }
    }

    private fun findArchiveOrgMp3Url(query: String): String? {
        val cleanQuery = query.replace(Regex("[^A-Za-z0-9\\sáéíóúñÁÉÍÓÚÑ]"), " ").trim()
        if (cleanQuery.isBlank()) return null
        val encoded = URLEncoder.encode("($cleanQuery) AND mediatype:audio", "UTF-8")
        val searchUrl =
            "https://archive.org/advancedsearch.php?q=$encoded&fl[]=identifier&rows=3&output=json"
        val conn = (URL(searchUrl).openConnection() as? HttpURLConnection) ?: return null
        return try {
            conn.connectTimeout = 8_000
            conn.readTimeout = 10_000
            conn.setRequestProperty("User-Agent", "SacredLightAndroid/27.0")
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return null
            val docs = JSONObject(conn.inputStream.bufferedReader().use { it.readText() })
                .optJSONObject("response")
                ?.optJSONArray("docs") ?: return null
            for (i in 0 until docs.length()) {
                val identifier = docs.optJSONObject(i)?.optString("identifier").orEmpty()
                if (identifier.isBlank()) continue
                val metaUrl = "https://archive.org/metadata/$identifier/files"
                val metaConn = (URL(metaUrl).openConnection() as? HttpURLConnection) ?: continue
                try {
                    metaConn.connectTimeout = 6_000
                    metaConn.readTimeout = 8_000
                    metaConn.setRequestProperty("User-Agent", "SacredLightAndroid/27.0")
                    if (metaConn.responseCode != HttpURLConnection.HTTP_OK) continue
                    val files = JSONObject(metaConn.inputStream.bufferedReader().use { it.readText() })
                        .optJSONArray("result") ?: continue
                    for (j in 0 until files.length()) {
                        val fileObj = files.optJSONObject(j) ?: continue
                        val name = fileObj.optString("name", "")
                        if (name.endsWith(".mp3", ignoreCase = true) || name.endsWith(".ogg", ignoreCase = true)) {
                            val encName = URLEncoder.encode(name, "UTF-8").replace("+", "%20")
                            return "https://archive.org/download/$identifier/$encName"
                        }
                    }
                } finally {
                    metaConn.disconnect()
                }
            }
            null
        } catch (e: Exception) {
            Log.w(REAL_MUSIC_TAG, "Archive.org audio search failed", e)
            null
        } finally {
            conn.disconnect()
        }
    }

    /**
     * Plays a downloaded local MP3/OGG recording offline using Android's MediaPlayer.
     */
    fun togglePlayOfflineFile(context: Context, hymnId: String): Boolean {
        synchronized(playerLock) {
            if (_isPlayingRealAudio.value && _playingHymnId.value == hymnId) {
                stopRealAudioInternal()
                return false
            }
            val file = localAudioFile(context, hymnId) ?: return false
            // Stop synth track so only one music source plays at a time
            SacredMusicEngine.stop()
            stopRealAudioInternal()
            return try {
                val mp = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    setDataSource(file.absolutePath)
                    setOnCompletionListener {
                        synchronized(playerLock) {
                            stopRealAudioInternal()
                        }
                    }
                    setOnErrorListener { _, _, _ ->
                        synchronized(playerLock) {
                            stopRealAudioInternal()
                        }
                        true
                    }
                    prepare()
                    start()
                }
                mediaPlayer = mp
                _playingHymnId.value = hymnId
                _isPlayingRealAudio.value = true
                true
            } catch (e: Exception) {
                Log.w(REAL_MUSIC_TAG, "Failed playing offline recording ${file.name}", e)
                stopRealAudioInternal()
                false
            }
        }
    }

    fun stopRealAudio() {
        synchronized(playerLock) {
            stopRealAudioInternal()
        }
    }

    private fun stopRealAudioInternal() {
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        _playingHymnId.value = null
        _isPlayingRealAudio.value = false
    }
}
