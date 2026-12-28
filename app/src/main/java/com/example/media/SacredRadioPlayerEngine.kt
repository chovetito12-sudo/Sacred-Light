package com.example.media

import android.media.AudioAttributes
import android.media.MediaPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class SacredRadioCategory(val labelEn: String, val labelEs: String) {
    ALL("All Stations (9)", "Todas (9)"),
    CATHOLIC("Catholic", "Católica"),
    ORTHODOX("Orthodox", "Ortodoxa"),
    ESPANOL("Español", "Español"),
    SACRED_CLASSICAL("Sacred Classical", "Clásica Sacra"),
    CHRISTIAN_WORSHIP("Christian & Worship", "Alabanza y Biblia")
}

data class SacredRadioStation(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val taglineEn: String,
    val taglineEs: String,
    val category: SacredRadioCategory,
    val streamUrl: String,
    val fallbackStreamUrl: String? = null,
    val websiteUrl: String,
    val languageBadge: String,
    val is24x7: Boolean = true
) {
    fun displayName(isEs: Boolean): String = if (isEs) nameEs else nameEn
    fun displayTagline(isEs: Boolean): String = if (isEs) taglineEs else taglineEn
}

data class SacredRadioPlaybackState(
    val activeStationId: String? = null,
    val isBuffering: Boolean = false,
    val isPlaying: Boolean = false,
    val volume: Float = 0.85f,
    val isMuted: Boolean = false,
    val errorMessage: String? = null
)

/**
 * 24/7 Live Sacred Radio catalog & HTTPS live stream player synchronized with
 * https://sacred-light.ai.studio/api/radio/stream/<id>.
 * Uses standard MediaPlayer without foreground-service permissions (Play Creator compliant).
 */
object SacredRadioPlayerEngine {

    const val WEB_APP_RADIO_PROXY_BASE = "https://sacred-light.ai.studio/api/radio/stream/"

    val stations: List<SacredRadioStation> = listOf(
        SacredRadioStation(
            id = "ewtn-en",
            nameEn = "EWTN Global Catholic Radio",
            nameEs = "EWTN Radio Católica Global (Inglés)",
            taglineEn = "Daily Mass, Holy Rosary, Catholic Scripture & live call-in faith programs",
            taglineEs = "Santa Misa diaria, Santo Rosario, Escritura y programas católicos en vivo",
            category = SacredRadioCategory.CATHOLIC,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}ewtn-en",
            websiteUrl = "https://www.ewtn.com/radio",
            languageBadge = "EN • 24/7"
        ),
        SacredRadioStation(
            id = "ewtn-es",
            nameEn = "EWTN Radio Católica Mundial (Español)",
            nameEs = "EWTN Radio Católica Mundial (Español)",
            taglineEn = "24/7 Spanish Catholic Mass, Rosary, saints reflections & family prayer",
            taglineEs = "Santa Misa, Santo Rosario, reflexiones de santos y oración familiar 24/7",
            category = SacredRadioCategory.ESPANOL,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}ewtn-es",
            websiteUrl = "https://www.ewtn.com/es/radio",
            languageBadge = "ES • 24/7"
        ),
        SacredRadioStation(
            id = "relevant-radio",
            nameEn = "Relevant Radio — Family Prayer & Rosary",
            nameEs = "Relevant Radio — Rosario y Fe Familiar",
            taglineEn = "Family Rosary Across America, Divine Mercy Chaplet & uplifting Catholic conversation",
            taglineEs = "Rosario familiar, Coronilla de la Divina Misericordia y fe cotidiana",
            category = SacredRadioCategory.CATHOLIC,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}relevant-radio",
            websiteUrl = "https://relevantradio.com/",
            languageBadge = "EN • 24/7"
        ),
        SacredRadioStation(
            id = "ancient-faith-music",
            nameEn = "Ancient Faith Radio — 24/7 Sacred Music",
            nameEs = "Ancient Faith Radio — Música Sacra Ortodoxa",
            taglineEn = "Continuous Byzantine chant, choral liturgies & contemplative Eastern Christian hymns",
            taglineEs = "Canto bizantino continuo, liturgias corales e himnos cristianos orientales",
            category = SacredRadioCategory.ORTHODOX,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}ancient-faith-music",
            websiteUrl = "https://www.ancientfaith.com/radio",
            languageBadge = "CHANT • 24/7"
        ),
        SacredRadioStation(
            id = "ancient-faith-talk",
            nameEn = "Ancient Faith Radio — Scripture & Fathers",
            nameEs = "Ancient Faith Radio — Escritura y Padres",
            taglineEn = "Early Church Fathers, Orthodox theology, Bible study & peaceful spiritual talks",
            taglineEs = "Padres de la Iglesia, estudio bíblico y charlas espirituales serenas",
            category = SacredRadioCategory.ORTHODOX,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}ancient-faith-talk",
            websiteUrl = "https://www.ancientfaith.com/radio",
            languageBadge = "EN • 24/7"
        ),
        SacredRadioStation(
            id = "vatican-radio",
            nameEn = "Vatican Radio — Live Multilingual Stream",
            nameEs = "Radio Vaticano — Transmisión en Vivo",
            taglineEn = "Papal Angelus, Vatican liturgy, global Church news & sacred choral broadcasts",
            taglineEs = "Ángelus papal, liturgia vaticana, noticias de la Iglesia y música sacra",
            category = SacredRadioCategory.CATHOLIC,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}vatican-radio",
            websiteUrl = "https://www.vaticannews.va/en/epg.html",
            languageBadge = "GLOBAL • LIVE"
        ),
        SacredRadioStation(
            id = "guadalupe-radio-es",
            nameEn = "Guadalupe Radio — Español",
            nameEs = "Guadalupe Radio — Señal del Cielo (Español)",
            taglineEn = "Hispanic Catholic radio dedicated to Our Lady of Guadalupe, Rosary & family hope",
            taglineEs = "Radio católica hispana dedicada a la Virgen de Guadalupe, Rosario y familia",
            category = SacredRadioCategory.ESPANOL,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}guadalupe-radio-es",
            websiteUrl = "https://www.guadaluperadio.com/",
            languageBadge = "ES • 24/7"
        ),
        SacredRadioStation(
            id = "venice-classic",
            nameEn = "Venice Classic Radio — Sacred & Baroque Orchestra",
            nameEs = "Venice Classic Radio — Orquesta Sacra y Barroca",
            taglineEn = "Timeless Bach, Vivaldi, Mozart, Palestrina & serene cathedral classical masterworks",
            taglineEs = "Obras clásicas de Bach, Vivaldi, Mozart, Palestrina y música sacra orquestal",
            category = SacredRadioCategory.SACRED_CLASSICAL,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}venice-classic",
            websiteUrl = "https://www.veniceclassicradio.eu/",
            languageBadge = "CLASSICAL • 24/7"
        ),
        SacredRadioStation(
            id = "moody-worship",
            nameEn = "Moody Radio — Praise, Hymns & Scripture",
            nameEs = "Moody Radio — Alabanza, Himnos y Escritura",
            taglineEn = "Uplifting Christian hymns, Bible teaching, devotional reflections & family encouragement",
            taglineEs = "Himnos cristianos, enseñanza bíblica y reflexiones devocionales para el hogar",
            category = SacredRadioCategory.CHRISTIAN_WORSHIP,
            streamUrl = "${WEB_APP_RADIO_PROXY_BASE}moody-worship",
            websiteUrl = "https://www.moodyradio.org/",
            languageBadge = "EN • 24/7"
        )
    )

    private val _state = MutableStateFlow(SacredRadioPlaybackState())
    val state: StateFlow<SacredRadioPlaybackState> = _state.asStateFlow()

    @Volatile
    private var mediaPlayer: MediaPlayer? = null

    fun playStation(station: SacredRadioStation) {
        // Stop overlapping in-app music players cleanly
        runCatching { SacredMusicEngine.stop() }
        runCatching { MidiSynthPlayer.stop() }
        stopInternal(clearStation = false)

        _state.value = _state.value.copy(
            activeStationId = station.id,
            isBuffering = true,
            isPlaying = false,
            errorMessage = null
        )

        try {
            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(station.streamUrl)
                val vol = if (_state.value.isMuted) 0f else _state.value.volume
                setVolume(vol, vol)
                setOnPreparedListener { player ->
                    if (mediaPlayer === player) {
                        player.start()
                        _state.value = _state.value.copy(
                            isBuffering = false,
                            isPlaying = true,
                            errorMessage = null
                        )
                    }
                }
                setOnErrorListener { _, what, extra ->
                    _state.value = _state.value.copy(
                        isBuffering = false,
                        isPlaying = false,
                        errorMessage = "Live stream temporarily unavailable (code $what/$extra). Tap Retry or try another station."
                    )
                    true
                }
                setOnCompletionListener {
                    _state.value = _state.value.copy(
                        isBuffering = false,
                        isPlaying = false
                    )
                }
                prepareAsync()
            }
            mediaPlayer = mp
        } catch (e: Exception) {
            _state.value = _state.value.copy(
                isBuffering = false,
                isPlaying = false,
                errorMessage = e.localizedMessage ?: "Unable to connect to live radio stream."
            )
        }
    }

    fun toggleStation(station: SacredRadioStation) {
        val cur = _state.value
        if (cur.activeStationId == station.id && (cur.isPlaying || cur.isBuffering)) {
            stop()
        } else {
            playStation(station)
        }
    }

    fun setVolume(volume: Float) {
        val clamped = volume.coerceIn(0f, 1f)
        _state.value = _state.value.copy(volume = clamped, isMuted = clamped <= 0.01f)
        val eff = if (_state.value.isMuted) 0f else clamped
        runCatching { mediaPlayer?.setVolume(eff, eff) }
    }

    fun toggleMute() {
        val nextMuted = !_state.value.isMuted
        _state.value = _state.value.copy(isMuted = nextMuted)
        val eff = if (nextMuted) 0f else _state.value.volume
        runCatching { mediaPlayer?.setVolume(eff, eff) }
    }

    fun stop() {
        stopInternal(clearStation = true)
    }

    private fun stopInternal(clearStation: Boolean) {
        val old = mediaPlayer
        mediaPlayer = null
        if (old != null) {
            runCatching {
                if (old.isPlaying) old.stop()
            }
            runCatching { old.reset() }
            runCatching { old.release() }
        }
        _state.value = _state.value.copy(
            activeStationId = if (clearStation) null else _state.value.activeStationId,
            isBuffering = false,
            isPlaying = false,
            errorMessage = null
        )
    }
}
