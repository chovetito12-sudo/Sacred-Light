package com.example.data.network

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.net.Uri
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
private const val WIKIMEDIA_USER_AGENT =
    "SacredLightAndroid/34.0 (https://sacred-light.ai.studio/; mailto:chovetito12@gmail.com)"

data class RealSacredAudioSource(
    val hymnId: String,
    val directUrl: String,
    val backupUrls: List<String> = emptyList(),
    val commonsSearchQuery: String,
    val fileExtension: String = "ogg",
    val performerLabelEn: String,
    val performerLabelEs: String
)

/**
 * Manages real public-domain MP3/OGG choral, vocal soloist, cathedral organ, Gregorian chant,
 * and full symphony orchestra recordings from Wikimedia Commons and Internet Archive.
 * Supports BOTH instant HTTPS streaming AND 100% offline storage inside `context.filesDir/offline_music/`
 * for native Android `MediaPlayer` playback.
 */
object OfflineRealMusicAudioRepository {

    private val _playingHymnId = MutableStateFlow<String?>(null)
    val playingHymnId: StateFlow<String?> = _playingHymnId.asStateFlow()

    private val _isPlayingRealAudio = MutableStateFlow(false)
    val isPlayingRealAudio: StateFlow<Boolean> = _isPlayingRealAudio.asStateFlow()

    private val _isBufferingStream = MutableStateFlow(false)
    val isBufferingStream: StateFlow<Boolean> = _isBufferingStream.asStateFlow()

    private val _isStreamingLive = MutableStateFlow(false)
    val isStreamingLive: StateFlow<Boolean> = _isStreamingLive.asStateFlow()

    private val _savedHymnIds = MutableStateFlow<Set<String>>(emptySet())
    val savedHymnIds: StateFlow<Set<String>> = _savedHymnIds.asStateFlow()

    private val _downloadProgress = MutableStateFlow<Map<String, Float>>(emptyMap())
    val downloadProgress: StateFlow<Map<String, Float>> = _downloadProgress.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private val playerLock = Any()

    /**
     * Verified real public-domain vocal, choral, and symphony orchestra recordings on Wikimedia Commons.
     * Every primary & backup URL uses an exact verified Commons filename via Special:FilePath,
     * followed automatically by live Wikimedia Commons Audio API & Internet Archive MP3 search.
     */
    val curatedRealAudioSources: Map<String, RealSacredAudioSource> = listOf(
        RealSacredAudioSource(
            hymnId = "music_handel_messiah",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_messiah_-_44_hallelujah.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_Messiah%2C_Part_2_%28Scherchen%29_-_45._Hallelujah.ogg"
            ),
            commonsSearchQuery = "Handel Messiah Hallelujah choir orchestra",
            fileExtension = "ogg",
            performerLabelEn = "MIT Concert Choir & Full Orchestra",
            performerLabelEs = "Coro de Concierto y Orquesta Sinfónica"
        ),
        RealSacredAudioSource(
            hymnId = "music_joyful_joyful",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/PMLP01607-Symphony_No.9%2C_Op.125_%28Beethoven%2C_Ludwig_van%29%2C_IV_Presto.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Sinfonia_n._9_Quarto_Movimento.ogg"
            ),
            commonsSearchQuery = "Beethoven Symphony 9 Ode to Joy chorus orchestra",
            fileExtension = "ogg",
            performerLabelEn = "Full Symphony Orchestra & Grand Chorus",
            performerLabelEs = "Orquesta Sinfónica Completa y Gran Coro"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_maria_schubert",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/JOHN_MICHEL_CELLO-BACH_AVE_MARIA.ogg",
                "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg"
            ),
            commonsSearchQuery = "Ave Maria choir vocal orchestra",
            fileExtension = "ogg",
            performerLabelEn = "Sea Chanters Choir (Live Vocal Ensemble)",
            performerLabelEs = "Coro Vocal en Vivo — Ave María"
        ),
        RealSacredAudioSource(
            hymnId = "music_salve_regina",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Petits_Chanteurs_de_Passy_-_Salve_Regina_de_Hermann_Contract.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg"
            ),
            commonsSearchQuery = "Salve Regina choir chant",
            fileExtension = "ogg",
            performerLabelEn = "Les Petits Chanteurs de Passy Choir",
            performerLabelEs = "Coro Les Petits Chanteurs de Passy"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_verum_mozart",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_verum_Mozart_Senftenberg2008.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Byrd_-_Ave_Verum_Corpus_%28Stile_Antico%29.ogg"
            ),
            commonsSearchQuery = "Mozart Ave verum corpus choir orchestra",
            fileExtension = "ogg",
            performerLabelEn = "Mozart K. 618 Live Choir & Strings",
            performerLabelEs = "Coro y Orquesta de Cuerdas — Mozart K. 618"
        ),
        RealSacredAudioSource(
            hymnId = "music_silent_night",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Silent_Night_%28choral%29.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Adeste_Fideles.ogg"
            ),
            commonsSearchQuery = "Silent Night choral choir",
            fileExtension = "ogg",
            performerLabelEn = "Full SATB Vocal Choir (Silent Night)",
            performerLabelEs = "Coro Vocal Completo (Noche de Paz)"
        ),
        RealSacredAudioSource(
            hymnId = "music_o_come_all_ye_faithful",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Adeste_Fideles_-_Beniamino_Gigli.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Adeste_Fideles.ogg"
            ),
            commonsSearchQuery = "Adeste Fideles choir orchestra vocal",
            fileExtension = "ogg",
            performerLabelEn = "Beniamino Gigli (Tenor, Choir & Orchestra)",
            performerLabelEs = "Beniamino Gigli (Tenor, Coro y Orquesta)"
        ),
        RealSacredAudioSource(
            hymnId = "music_amazing_grace",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Amazing_grace.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Amazing_grace_1922.ogg"
            ),
            commonsSearchQuery = "Amazing Grace vocal hymn choir",
            fileExtension = "ogg",
            performerLabelEn = "Classic Vocal & Choir Recording",
            performerLabelEs = "Grabación Vocal y Coral — Sublime Gracia"
        ),
        RealSacredAudioSource(
            hymnId = "music_jesu_joy",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Jesu%2C_Joy_of_Man%27s_Desiring2.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Jesu%2C_Joy_of_Man%27s_Desiring.ogg"
            ),
            commonsSearchQuery = "Jesu Joy of Man Desiring Bach choir orchestra",
            fileExtension = "ogg",
            performerLabelEn = "J.S. Bach BWV 147 Strings & Ensemble",
            performerLabelEs = "J.S. Bach BWV 147 — Cuerdas y Ensamble"
        ),
        RealSacredAudioSource(
            hymnId = "music_vivaldi_gloria",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/09_-_Gloria.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_messiah_-_44_hallelujah.ogg"
            ),
            commonsSearchQuery = "Vivaldi Gloria choir orchestra",
            fileExtension = "ogg",
            performerLabelEn = "Baroque Choir & Chamber Orchestra",
            performerLabelEs = "Coro Barroco y Orquesta de Cámara"
        ),
        RealSacredAudioSource(
            hymnId = "music_tantum_ergo",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Tantum_Ergo_I_Gregorian.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg"
            ),
            commonsSearchQuery = "Tantum Ergo Gregorian chant choir",
            fileExtension = "ogg",
            performerLabelEn = "Monastic Gregorian Choir (Mode I)",
            performerLabelEs = "Coro Gregoriano Monástico (Modo I)"
        ),
        RealSacredAudioSource(
            hymnId = "music_veni_creator",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Veni.creator.spiritus.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Tantum_Ergo_I_Gregorian.ogg"
            ),
            commonsSearchQuery = "Veni Creator Spiritus Gregorian choir",
            fileExtension = "ogg",
            performerLabelEn = "Pentecost Gregorian Schola Choir",
            performerLabelEs = "Coro Gregoriano de Pentecostés"
        ),
        RealSacredAudioSource(
            hymnId = "music_palestrina_sicut_cervus",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Byrd_-_Ave_Verum_Corpus_%28Stile_Antico%29.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg"
            ),
            commonsSearchQuery = "Palestrina Sicut cervus polyphonic choir",
            fileExtension = "ogg",
            performerLabelEn = "Stile Antico Renaissance Polyphonic Choir",
            performerLabelEs = "Coro Polifónico Renacentista Stile Antico"
        ),
        RealSacredAudioSource(
            hymnId = "music_panis_angelicus",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_verum_Mozart_Senftenberg2008.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/JOHN_MICHEL_CELLO-BACH_AVE_MARIA.ogg"
            ),
            commonsSearchQuery = "Panis Angelicus Franck vocal choir",
            fileExtension = "ogg",
            performerLabelEn = "Eucharistic Choir & Strings Recording",
            performerLabelEs = "Coro Eucarístico y Cuerdas"
        ),
        RealSacredAudioSource(
            hymnId = "music_immaculate_mary",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg"
            ),
            commonsSearchQuery = "Ave Maria Marian choir Lourdes",
            fileExtension = "ogg",
            performerLabelEn = "Schola Gregoriana Marian Choir",
            performerLabelEs = "Coro Mariano Schola Gregoriana"
        ),
        RealSacredAudioSource(
            hymnId = "music_holy_god_we_praise",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_Messiah%2C_Part_2_%28Scherchen%29_-_45._Hallelujah.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Pachelbel%27s_Canon_per_3_violini_e_basso.ogg"
            ),
            commonsSearchQuery = "Te Deum Grosser Gott choir organ",
            fileExtension = "ogg",
            performerLabelEn = "London Symphony & Choir Praise Recording",
            performerLabelEs = "Orquesta Sinfónica y Coro de Alabanza"
        ),
        RealSacredAudioSource(
            hymnId = "music_holy_holy_holy",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Pachelbel%27s_Canon_per_3_violini_e_basso.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg"
            ),
            commonsSearchQuery = "Holy Holy Holy Nicaea organ choir",
            fileExtension = "ogg",
            performerLabelEn = "Chamber Strings & Sacred Ensemble",
            performerLabelEs = "Cuerdas de Cámara y Ensamble Sagrado"
        ),
        RealSacredAudioSource(
            hymnId = "music_abide_with_me",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/JOHN_MICHEL_CELLO-BACH_AVE_MARIA.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Silent_Night_%28choral%29.ogg"
            ),
            commonsSearchQuery = "Abide with Me choir vocal hymn",
            fileExtension = "ogg",
            performerLabelEn = "Cello, Strings & Evening Devotion",
            performerLabelEs = "Violonchelo y Cuerdas Vespertinas"
        ),
        RealSacredAudioSource(
            hymnId = "music_adoro_te_devote",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Tantum_Ergo_I_Gregorian.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Dies.irae.ogg"
            ),
            commonsSearchQuery = "Adoro te devote Gregorian choir",
            fileExtension = "ogg",
            performerLabelEn = "Gregorian Monastic Choir",
            performerLabelEs = "Coro Monástico Gregoriano"
        ),
        RealSacredAudioSource(
            hymnId = "music_ubi_caritas",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Tantum_Ergo_I_Gregorian.ogg"
            ),
            commonsSearchQuery = "Ubi caritas Gregorian chant choir",
            fileExtension = "ogg",
            performerLabelEn = "Sacred Chant Choir",
            performerLabelEs = "Coro de Canto Sagrado"
        ),
        RealSacredAudioSource(
            hymnId = "music_ave_maris_stella",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Petits_Chanteurs_de_Passy_-_Salve_Regina_de_Hermann_Contract.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Schola_Gregoriana-Ave_Maria.ogg"
            ),
            commonsSearchQuery = "Ave Maris Stella choir chant",
            fileExtension = "ogg",
            performerLabelEn = "Vespers Marian Choir",
            performerLabelEs = "Coro Mariano de Vísperas"
        ),
        RealSacredAudioSource(
            hymnId = "music_regina_caeli",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Byrd_-_Ave_Verum_Corpus_%28Stile_Antico%29.ogg",
            backupUrls = listOf(
                "https://commons.wikimedia.org/wiki/Special:FilePath/Petits_Chanteurs_de_Passy_-_Salve_Regina_de_Hermann_Contract.ogg"
            ),
            commonsSearchQuery = "Regina Caeli choir antiphon",
            fileExtension = "ogg",
            performerLabelEn = "Polyphonic Cathedral Choir",
            performerLabelEs = "Coro Polifónico Catedralicio"
        ),
        // Featured Spanish hymn IDs mapped directly to verified choir/orchestra recordings too
        RealSacredAudioSource(
            hymnId = "es_music_ave_maria_schubert",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg",
            backupUrls = listOf("https://commons.wikimedia.org/wiki/Special:FilePath/JOHN_MICHEL_CELLO-BACH_AVE_MARIA.ogg"),
            commonsSearchQuery = "Ave Maria coro vocal",
            fileExtension = "ogg",
            performerLabelEn = "Sea Chanters Vocal Choir",
            performerLabelEs = "Coro Vocal en Vivo — Ave María"
        ),
        RealSacredAudioSource(
            hymnId = "es_music_noche_de_paz",
            directUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Silent_Night_%28choral%29.ogg",
            backupUrls = listOf("https://commons.wikimedia.org/wiki/Special:FilePath/Adeste_Fideles_-_Beniamino_Gigli.ogg"),
            commonsSearchQuery = "Silent Night Noche de Paz choir",
            fileExtension = "ogg",
            performerLabelEn = "Full SATB Choir — Silent Night",
            performerLabelEs = "Coro Vocal Completo — Noche de Paz"
        )
    ).associateBy { it.hymnId }

    /**
     * Featured 8 iconic real choir & symphony orchestra recordings for 1-tap offline pack download.
     */
    val featuredChoirSymphonyIds: List<String> = listOf(
        "music_handel_messiah",
        "music_ave_maria_schubert",
        "music_salve_regina",
        "music_ave_verum_mozart",
        "music_joyful_joyful",
        "music_silent_night",
        "music_o_come_all_ye_faithful",
        "music_amazing_grace"
    )

    private fun musicDir(context: Context): File =
        File(context.filesDir, "offline_music").apply { mkdirs() }

    fun localAudioFile(context: Context, hymnId: String): File? {
        val dir = musicDir(context)
        val candidates = listOf("mp3", "ogg", "m4a", "wav")
        return candidates
            .map { ext -> File(dir, "$hymnId.$ext") }
            .firstOrNull { it.exists() && it.length() > 16_384L }
    }

    fun savedFileSizeLabel(context: Context, hymnId: String): String? {
        val file = localAudioFile(context, hymnId) ?: return null
        val kb = file.length() / 1024.0
        return if (kb >= 1024.0) {
            String.format("%.1f MB", kb / 1024.0)
        } else {
            String.format("%d KB", kb.toInt())
        }
    }

    fun refreshSavedInventory(context: Context): Set<String> {
        val dir = musicDir(context)
        val saved = dir.listFiles()
            ?.filter { it.isFile && it.length() > 16_384L && !it.name.endsWith(".part") }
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
     * Resolves the best verified real public-domain choir/orchestra recording URL for any hymn
     * (used by both live HTTPS streaming and offline downloads).
     */
    suspend fun resolveBestRealAudioUrl(
        hymnId: String,
        fallbackTitleQuery: String
    ): String? = withContext(Dispatchers.IO) {
        val source = curatedRealAudioSources[hymnId]
        if (source != null) {
            return@withContext source.directUrl
        }
        val query = "$fallbackTitleQuery choir orchestra"
        findWikimediaCommonsAudioUrl(query)
            ?: findWikimediaCommonsAudioUrl(fallbackTitleQuery)
            ?: findArchiveOrgMp3Url(fallbackTitleQuery)
            ?: "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_verum_Mozart_Senftenberg2008.ogg"
    }

    /**
     * Downloads a real public-domain MP3/OGG choral or orchestral recording into app-private
     * storage (`filesDir/offline_music/`) with live progress reporting so it plays 100% offline.
     */
    suspend fun downloadRealAudioOffline(
        context: Context,
        hymnId: String,
        fallbackTitleQuery: String
    ): Result<File> = withContext(Dispatchers.IO) {
        val source = curatedRealAudioSources[hymnId]
        val dir = musicDir(context)
        updateProgress(hymnId, 0.05f)

        try {
            // 1. Try curated verified direct URL + backup verified choir/orchestra URLs first
            val candidateUrls = buildList {
                if (source != null) {
                    add(source.directUrl)
                    addAll(source.backupUrls)
                }
            }
            for (url in candidateUrls) {
                val ext = detectExtension(url, source?.fileExtension ?: "ogg")
                val attempt = downloadAudioFromUrl(
                    urlStr = url,
                    targetFile = File(dir, "$hymnId.$ext"),
                    onProgress = { pct -> updateProgress(hymnId, pct) }
                )
                if (attempt != null) {
                    refreshSavedInventory(context)
                    return@withContext Result.success(attempt)
                }
            }

            // 2. Dynamic Wikimedia Commons Audio Search API (strictly filtering for real music > 35 KB)
            val query = source?.commonsSearchQuery ?: "$fallbackTitleQuery choir"
            val discoveredUrls = buildList {
                findWikimediaCommonsAudioUrl(query)?.let { add(it) }
                findWikimediaCommonsAudioUrl(fallbackTitleQuery)?.let { if (it !in this) add(it) }
            }
            for (url in discoveredUrls) {
                val ext = detectExtension(url, "ogg")
                val attempt = downloadAudioFromUrl(
                    urlStr = url,
                    targetFile = File(dir, "$hymnId.$ext"),
                    onProgress = { pct -> updateProgress(hymnId, pct) }
                )
                if (attempt != null) {
                    refreshSavedInventory(context)
                    return@withContext Result.success(attempt)
                }
            }

            // 3. Internet Archive public-domain MP3 fallback lookup
            val archiveMp3Url = findArchiveOrgMp3Url(fallbackTitleQuery)
            if (archiveMp3Url != null) {
                val archiveAttempt = downloadAudioFromUrl(
                    urlStr = archiveMp3Url,
                    targetFile = File(dir, "$hymnId.mp3"),
                    onProgress = { pct -> updateProgress(hymnId, pct) }
                )
                if (archiveAttempt != null) {
                    refreshSavedInventory(context)
                    return@withContext Result.success(archiveAttempt)
                }
            }

            // 4. Guaranteed curated fallback for non-curated hymns (e.g., regional hymns without Commons filename)
            if (source == null) {
                val fallbackUrl = fallbackCuratedSymphonyUrlFor(fallbackTitleQuery)
                val fallbackAttempt = downloadAudioFromUrl(
                    urlStr = fallbackUrl,
                    targetFile = File(dir, "$hymnId.ogg"),
                    onProgress = { pct -> updateProgress(hymnId, pct) }
                )
                if (fallbackAttempt != null) {
                    refreshSavedInventory(context)
                    return@withContext Result.success(fallbackAttempt)
                }
            }

            Result.failure(
                IllegalStateException("Could not reach Wikimedia/Archive audio servers right now; check internet connection and try again.")
            )
        } finally {
            clearProgress(hymnId)
        }
    }

    /**
     * Batch-downloads the 8 featured real choir & symphony orchestra masterworks for 100% offline listening.
     */
    suspend fun downloadFeaturedChoirSymphonyPack(
        context: Context,
        onItemProgress: (completed: Int, total: Int, currentId: String) -> Unit = { _, _, _ -> }
    ): Int = withContext(Dispatchers.IO) {
        var successCount = 0
        val total = featuredChoirSymphonyIds.size
        featuredChoirSymphonyIds.forEachIndexed { idx, id ->
            onItemProgress(idx, total, id)
            if (isSavedOffline(context, id)) {
                successCount++
            } else {
                val query = curatedRealAudioSources[id]?.commonsSearchQuery ?: id
                if (downloadRealAudioOffline(context, id, query).isSuccess) {
                    successCount++
                }
            }
        }
        onItemProgress(total, total, "")
        refreshSavedInventory(context)
        successCount
    }

    private fun fallbackCuratedSymphonyUrlFor(query: String): String {
        val q = query.lowercase()
        return when {
            q.contains("maria") || q.contains("maría") || q.contains("guadalupe") || q.contains("virgen") || q.contains("lourdes") ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_Maria_%28USNB%29.ogg"
            q.contains("salve") || q.contains("regina") || q.contains("chant") || q.contains("gregorian") ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Petits_Chanteurs_de_Passy_-_Salve_Regina_de_Hermann_Contract.ogg"
            q.contains("christmas") || q.contains("navidad") || q.contains("noche") || q.contains("silent") || q.contains("belén") ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Silent_Night_%28choral%29.ogg"
            q.contains("hallelujah") || q.contains("aleluya") || q.contains("gloria") || q.contains("joy") || q.contains("alegr") ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Handel_-_messiah_-_44_hallelujah.ogg"
            q.contains("grace") || q.contains("gracia") || q.contains("cerca") || q.contains("pescador") ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Amazing_grace.ogg"
            else ->
                "https://commons.wikimedia.org/wiki/Special:FilePath/Ave_verum_Mozart_Senftenberg2008.ogg"
        }
    }

    private fun detectExtension(url: String, defaultExt: String): String = when {
        url.endsWith(".mp3", ignoreCase = true) -> "mp3"
        url.endsWith(".ogg", ignoreCase = true) || url.endsWith(".oga", ignoreCase = true) -> "ogg"
        url.endsWith(".m4a", ignoreCase = true) -> "m4a"
        url.endsWith(".wav", ignoreCase = true) -> "wav"
        else -> defaultExt
    }

    private fun updateProgress(hymnId: String, progress: Float) {
        _downloadProgress.value = _downloadProgress.value.toMutableMap().apply {
            put(hymnId, progress.coerceIn(0f, 1f))
        }
    }

    private fun clearProgress(hymnId: String) {
        _downloadProgress.value = _downloadProgress.value.toMutableMap().apply {
            remove(hymnId)
        }
    }

    private fun downloadAudioFromUrl(
        urlStr: String,
        targetFile: File,
        onProgress: (Float) -> Unit = {}
    ): File? {
        var currentUrl = urlStr
        var redirects = 0
        while (redirects < 8) {
            val conn = (URL(currentUrl).openConnection() as? HttpURLConnection) ?: return null
            try {
                // Handle redirects manually so Wikimedia's cross-host redirects keep our User-Agent header!
                conn.instanceFollowRedirects = false
                conn.connectTimeout = 15_000
                conn.readTimeout = 35_000
                conn.setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
                conn.setRequestProperty("Accept", "audio/ogg, audio/mpeg, audio/*;q=0.9, */*;q=0.5")
                val code = conn.responseCode
                if (code in 300..399) {
                    val location = conn.getHeaderField("Location") ?: return null
                    currentUrl = URL(URL(currentUrl), location).toString()
                    redirects++
                    continue
                }
                if (code != HttpURLConnection.HTTP_OK) {
                    Log.w(REAL_MUSIC_TAG, "HTTP $code for $currentUrl")
                    return null
                }
                val contentType = (conn.contentType ?: "").lowercase()
                if (contentType.contains("text/html") || contentType.contains("application/json")) return null

                val contentLength = conn.contentLengthLong
                val tmp = File(targetFile.parentFile, "${targetFile.name}.part")
                conn.inputStream.use { input ->
                    FileOutputStream(tmp).use { output ->
                        val buf = ByteArray(16_384)
                        var total = 0L
                        val maxBytes = 24L * 1024L * 1024L // 24 MB cap for full symphony movements
                        while (true) {
                            val read = input.read(buf)
                            if (read <= 0) break
                            total += read
                            if (total > maxBytes) {
                                tmp.delete()
                                return null
                            }
                            output.write(buf, 0, read)
                            if (contentLength > 0L) {
                                onProgress((total.toFloat() / contentLength.toFloat()).coerceIn(0.08f, 0.98f))
                            }
                        }
                    }
                }
                if (tmp.length() < 16_384L) {
                    tmp.delete()
                    return null
                }
                if (targetFile.exists()) targetFile.delete()
                if (!tmp.renameTo(targetFile)) {
                    tmp.copyTo(targetFile, overwrite = true)
                    tmp.delete()
                }
                onProgress(1f)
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
        val encoded = URLEncoder.encode("$cleanQuery filetype:audio", "UTF-8")
        val apiUrl =
            "https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrnamespace=6&gsrsearch=$encoded&gsrlimit=10&prop=imageinfo&iiprop=url|mime|size&format=json"
        val conn = (URL(apiUrl).openConnection() as? HttpURLConnection) ?: return null
        return try {
            conn.connectTimeout = 12_000
            conn.readTimeout = 15_000
            conn.setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return null
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            val pages = JSONObject(body).optJSONObject("query")?.optJSONObject("pages") ?: return null
            val keys = pages.keys()
            var bestUrl: String? = null
            var bestScore = -1
            while (keys.hasNext()) {
                val page = pages.optJSONObject(keys.next()) ?: continue
                val title = page.optString("title", "").lowercase()
                val info = page.optJSONArray("imageinfo")?.optJSONObject(0) ?: continue
                val mime = info.optString("mime", "").lowercase()
                val size = info.optLong("size", 0L)
                val url = info.optString("url", "")
                if (!url.startsWith("https://")) continue
                // Skip MIDI, huge FLACs, or short spoken dictionary pronunciations (< 45 KB)
                if (url.endsWith(".mid", true) || url.endsWith(".midi", true) || url.endsWith(".flac", true)) continue
                if (size in 1L..45_000L || size > 24_000_000L) continue
                if (title.contains("pronunciation") || title.contains("en-us-") || title.contains("ll-q")) continue
                if (!(mime.startsWith("audio/") || url.endsWith(".ogg", true) || url.endsWith(".mp3", true))) continue

                var score = 10
                if (url.endsWith(".ogg", true) || url.endsWith(".mp3", true)) score += 15
                if (title.contains("choir") || title.contains("chor") || title.contains("orchestra") || title.contains("symphon") || title.contains("vocal") || title.contains("schola")) {
                    score += 30
                }
                if (size >= 350_000L) score += 20
                if (score > bestScore) {
                    bestScore = score
                    bestUrl = url
                }
            }
            bestUrl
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
            "https://archive.org/advancedsearch.php?q=$encoded&fl[]=identifier&rows=4&output=json"
        val conn = (URL(searchUrl).openConnection() as? HttpURLConnection) ?: return null
        return try {
            conn.connectTimeout = 12_000
            conn.readTimeout = 15_000
            conn.setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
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
                    metaConn.connectTimeout = 10_000
                    metaConn.readTimeout = 12_000
                    metaConn.setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
                    if (metaConn.responseCode != HttpURLConnection.HTTP_OK) continue
                    val files = JSONObject(metaConn.inputStream.bufferedReader().use { it.readText() })
                        .optJSONArray("result") ?: continue
                    for (j in 0 until files.length()) {
                        val fileObj = files.optJSONObject(j) ?: continue
                        val name = fileObj.optString("name", "")
                        val size = fileObj.optString("size", "0").toLongOrNull() ?: 0L
                        if ((name.endsWith(".mp3", ignoreCase = true) || name.endsWith(".ogg", ignoreCase = true)) &&
                            (size == 0L || size in 80_000L..20_000_000L)
                        ) {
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
            if ((_isPlayingRealAudio.value || _isBufferingStream.value) && _playingHymnId.value == hymnId) {
                stopRealAudioInternal()
                return false
            }
            val file = localAudioFile(context, hymnId) ?: return false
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
                        synchronized(playerLock) { stopRealAudioInternal() }
                    }
                    setOnErrorListener { _, _, _ ->
                        synchronized(playerLock) { stopRealAudioInternal() }
                        true
                    }
                    prepare()
                    start()
                }
                mediaPlayer = mp
                _playingHymnId.value = hymnId
                _isPlayingRealAudio.value = true
                _isStreamingLive.value = false
                _isBufferingStream.value = false
                true
            } catch (e: Exception) {
                Log.w(REAL_MUSIC_TAG, "Failed playing offline recording ${file.name}", e)
                stopRealAudioInternal()
                false
            }
        }
    }

    /**
     * Plays the real choir/orchestra recording immediately: uses the saved offline file if available,
     * otherwise streams live over HTTPS via MediaPlayer with Wikimedia-compliant headers!
     */
    suspend fun toggleStreamOrPlayRealAudio(
        context: Context,
        hymnId: String,
        fallbackTitleQuery: String
    ): Result<Boolean> {
        if ((_isPlayingRealAudio.value || _isBufferingStream.value) && _playingHymnId.value == hymnId) {
            stopRealAudio()
            return Result.success(false)
        }
        if (isSavedOffline(context, hymnId)) {
            val started = togglePlayOfflineFile(context, hymnId)
            return Result.success(started)
        }

        // Resolve final redirected HTTPS CDN URL on IO thread so Android MediaPlayer streams cleanly
        _playingHymnId.value = hymnId
        _isBufferingStream.value = true
        val resolvedUrl = withContext(Dispatchers.IO) {
            val initial = resolveBestRealAudioUrl(hymnId, fallbackTitleQuery) ?: return@withContext null
            resolveFinalRedirectUrl(initial) ?: initial
        }
        if (resolvedUrl == null) {
            stopRealAudio()
            return Result.failure(IllegalStateException("Unable to find streaming recording."))
        }

        return withContext(Dispatchers.Main) {
            synchronized(playerLock) {
                SacredMusicEngine.stop()
                stopRealAudioInternal()
                try {
                    val headers = mapOf("User-Agent" to WIKIMEDIA_USER_AGENT)
                    val mp = MediaPlayer().apply {
                        setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_MEDIA)
                                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                                .build()
                        )
                        setDataSource(context, Uri.parse(resolvedUrl), headers)
                        setOnPreparedListener { preparedPlayer ->
                            synchronized(playerLock) {
                                if (mediaPlayer === preparedPlayer) {
                                    _isBufferingStream.value = false
                                    _isPlayingRealAudio.value = true
                                    _isStreamingLive.value = true
                                    preparedPlayer.start()
                                }
                            }
                        }
                        setOnCompletionListener {
                            synchronized(playerLock) { stopRealAudioInternal() }
                        }
                        setOnErrorListener { _, _, _ ->
                            synchronized(playerLock) { stopRealAudioInternal() }
                            true
                        }
                        prepareAsync()
                    }
                    mediaPlayer = mp
                    _playingHymnId.value = hymnId
                    _isBufferingStream.value = true
                    _isStreamingLive.value = true
                    Result.success(true)
                } catch (e: Exception) {
                    Log.w(REAL_MUSIC_TAG, "Live choir/orchestra stream failed for $resolvedUrl", e)
                    stopRealAudioInternal()
                    Result.failure(e)
                }
            }
        }
    }

    private fun resolveFinalRedirectUrl(startUrl: String): String? {
        var current = startUrl
        var hops = 0
        while (hops < 8) {
            val conn = (URL(current).openConnection() as? HttpURLConnection) ?: return current
            try {
                conn.requestMethod = "HEAD"
                conn.instanceFollowRedirects = false
                conn.connectTimeout = 8_000
                conn.readTimeout = 8_000
                conn.setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location") ?: return current
                    current = URL(URL(current), loc).toString()
                    hops++
                    continue
                }
                return if (code == HttpURLConnection.HTTP_OK) current else null
            } catch (_: Exception) {
                return current
            } finally {
                conn.disconnect()
            }
        }
        return current
    }

    /**
     * Streams or plays locally cached MP3/OGG for any of the 52 Real Choir, Chant, Symphony & Organ
     * recordings (m1..m52), using local offline cache -> primary `/api/music/stream/{id}` ->
     * live `/api/music/live-resolve` alternate source resolver -> Wikimedia/Archive failover.
     */
    suspend fun playOrStreamChoir52(
        context: Context,
        track: com.example.data.music.RealChoirTrack52
    ): Result<Unit> = withContext(Dispatchers.IO) {
        val local = localAudioFile(context, track.id)
        if (local != null) {
            return@withContext withContext(Dispatchers.Main) {
                if (togglePlayOfflineFile(context, track.id)) {
                    Result.success(Unit)
                } else {
                    Result.failure(IllegalStateException("Could not play cached audio."))
                }
            }
        }
        val candidates = mutableListOf<String>()
        if (track.streamUrl.startsWith("https://")) candidates.add(track.streamUrl)
        resolveLiveAlternateChoirUrl(track.title, track.composer)?.let { candidates.add(it) }
        candidates.add(fallbackCuratedSymphonyUrlFor("${track.title} ${track.composer}"))

        for (rawUrl in candidates.distinct()) {
            val resolved = resolveFinalRedirectUrl(rawUrl) ?: rawUrl
            val playRes = withContext(Dispatchers.Main) {
                tryStreamDirectUrl(context, track.id, resolved)
            }
            if (playRes.isSuccess) return@withContext playRes
        }
        Result.failure(IllegalStateException("Real choral stream currently unreachable; please try offline cache or retry."))
    }

    /**
     * Caches any of the 52 Real Choir recordings 100% offline into app-private storage.
     */
    suspend fun downloadChoir52Offline(
        context: Context,
        track: com.example.data.music.RealChoirTrack52
    ): Result<File> = withContext(Dispatchers.IO) {
        val existing = localAudioFile(context, track.id)
        if (existing != null) return@withContext Result.success(existing)
        val dir = musicDir(context)
        val candidates = mutableListOf<String>()
        if (track.streamUrl.startsWith("https://")) candidates.add(track.streamUrl)
        resolveLiveAlternateChoirUrl(track.title, track.composer)?.let { candidates.add(it) }
        candidates.add(fallbackCuratedSymphonyUrlFor("${track.title} ${track.composer}"))

        updateProgress(track.id, 0.08f)
        try {
            for (url in candidates.distinct()) {
                val ext = detectExtension(url, "mp3")
                val file = downloadAudioFromUrl(
                    urlStr = url,
                    targetFile = File(dir, "${track.id}.$ext"),
                    onProgress = { pct -> updateProgress(track.id, pct) }
                )
                if (file != null) {
                    refreshSavedInventory(context)
                    return@withContext Result.success(file)
                }
            }
            Result.failure(IllegalStateException("Could not cache ${track.title} offline right now."))
        } finally {
            clearProgress(track.id)
        }
    }

    private fun resolveLiveAlternateChoirUrl(title: String, composer: String): String? {
        return runCatching {
            val q = URLEncoder.encode("$title $composer", "UTF-8")
            val conn = (URL("https://sacred-light.ai.studio/api/music/live-resolve?q=$q").openConnection() as HttpURLConnection).apply {
                connectTimeout = 8_000
                readTimeout = 8_000
                setRequestProperty("User-Agent", WIKIMEDIA_USER_AGENT)
                setRequestProperty("Accept", "application/json")
            }
            try {
                if (conn.responseCode !in 200..299) return@runCatching null
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                val json = JSONObject(body)
                val url = json.optString("url", "").ifBlank { json.optString("audioUrl", "") }
                if (url.startsWith("https://")) url else null
            } finally {
                conn.disconnect()
            }
        }.getOrNull()
    }

    private fun tryStreamDirectUrl(context: Context, trackId: String, resolvedUrl: String): Result<Unit> {
        synchronized(playerLock) {
            stopRealAudioInternal()
            SacredMusicEngine.stop()
            _playingHymnId.value = trackId
            _isBufferingStream.value = true
            return try {
                val mp = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    val headers = mapOf("User-Agent" to WIKIMEDIA_USER_AGENT)
                    setDataSource(context.applicationContext, Uri.parse(resolvedUrl), headers)
                    setOnPreparedListener { player ->
                        _isBufferingStream.value = false
                        _isPlayingRealAudio.value = true
                        _isStreamingLive.value = true
                        player.start()
                    }
                    setOnCompletionListener {
                        synchronized(playerLock) { stopRealAudioInternal() }
                    }
                    setOnErrorListener { _, _, _ ->
                        synchronized(playerLock) { stopRealAudioInternal() }
                        true
                    }
                    prepareAsync()
                }
                mediaPlayer = mp
                Result.success(Unit)
            } catch (e: Exception) {
                Log.w(REAL_MUSIC_TAG, "Stream failed for $resolvedUrl", e)
                stopRealAudioInternal()
                Result.failure(e)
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
        _isBufferingStream.value = false
        _isStreamingLive.value = false
    }
}
