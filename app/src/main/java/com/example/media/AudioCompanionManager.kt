package com.example.media

import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import com.example.data.model.AppLanguage
import com.example.data.model.JesusVoicePreset
import com.example.data.model.MaryVoicePreset
import com.example.data.model.MessageSender
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.SaintVoiceSignature
import com.example.data.model.SignConcept
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

private const val TAG = "AudioCompanion"

data class InstalledTtsVoice(
    val id: String,
    val displayLabelEn: String,
    val displayLabelEs: String,
    val isFemale: Boolean?,
    val isOfflineReady: Boolean
)

sealed interface VoiceProfile {
    val pitch: Float
    val rate: Float
    val preferFemale: Boolean?
    val speakerLabelEn: String
    val speakerLabelEs: String
    val voiceTagEn: String
    val voiceTagEs: String
    val voiceSlotSeed: Int
        get() = speakerLabelEn.hashCode()
    val characterOverrideKey: String?
        get() = null

    data object Narrator : VoiceProfile {
        override val pitch = 1.0f
        override val rate = 0.94f
        override val preferFemale: Boolean? = null
        override val speakerLabelEn = "Narrator"
        override val speakerLabelEs = "Narrador"
        override val voiceTagEn = "Peaceful Reading"
        override val voiceTagEs = "Lectura Serena"
        override val voiceSlotSeed = 0
    }

    data class Jesus(val preset: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD) : VoiceProfile {
        override val pitch = preset.pitch
        override val rate = preset.rate
        override val preferFemale: Boolean? = false
        override val speakerLabelEn = "Jesus"
        override val speakerLabelEs = "Jesús"
        override val voiceTagEn = preset.labelEn
        override val voiceTagEs = preset.labelEs
        override val voiceSlotSeed = preset.ordinal
        override val characterOverrideKey = "jesus"
    }

    data class Mary(val preset: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER) : VoiceProfile {
        override val pitch = preset.pitch
        override val rate = preset.rate
        override val preferFemale: Boolean? = true
        override val speakerLabelEn = "Holy Mother Mary"
        override val speakerLabelEs = "Santísima Madre María"
        override val voiceTagEn = preset.labelEn
        override val voiceTagEs = preset.labelEs
        override val voiceSlotSeed = preset.ordinal
        override val characterOverrideKey = "mary"
    }

    data class Saint(
        val signature: SaintVoiceSignature,
        val saintName: String
    ) : VoiceProfile {
        override val pitch = signature.pitch
        override val rate = signature.rate
        override val preferFemale: Boolean? = signature.isFemaleVoice
        override val speakerLabelEn = saintName
        override val speakerLabelEs = saintName
        override val voiceTagEn = signature.voiceLabelEn
        override val voiceTagEs = signature.voiceLabelEs
        override val voiceSlotSeed = signature.saintId.hashCode()
        override val characterOverrideKey = if (signature.saintId == "saint_juan_diego") "juan_diego" else null
    }

    data class Character(
        override val speakerLabelEn: String,
        override val speakerLabelEs: String,
        override val voiceTagEn: String,
        override val voiceTagEs: String,
        override val pitch: Float,
        override val rate: Float,
        override val preferFemale: Boolean?
    ) : VoiceProfile
}

data class LiveSubtitleState(
    val utteranceId: String,
    val speakerName: String,
    val voiceTag: String,
    val fullText: String,
    val snippetText: String,
    val highlightStart: Int = 0,
    val highlightEnd: Int = 0,
    val signConcept: SignConcept = SignConcept.WELCOME
)

private data class QueuedUtteranceMeta(
    val speakerName: String,
    val voiceTag: String,
    val text: String,
    val clearOnDone: Boolean
)

private data class PendingSpokenTurn(
    val utteranceId: String,
    val text: String,
    val profile: VoiceProfile,
    val language: AppLanguage
)

class AudioCompanionManager(context: Context) {
    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var currentLanguage: AppLanguage = AppLanguage.ENGLISH
    private val utteranceMeta = mutableMapOf<String, QueuedUtteranceMeta>()
    private val pendingTurnQueue = ArrayDeque<PendingSpokenTurn>()
    private var customVoiceOverrides: Map<String, String> = emptyMap()

    private var continuousListeningActive = false
    private var continuousTranscriptCallback: ((String) -> Unit)? = null
    private var onPlaybackSequenceComplete: (() -> Unit)? = null
    private var pendingRelistenRunnable: Runnable? = null

    private val _speakingId = MutableStateFlow<String?>(null)
    val speakingId: StateFlow<String?> = _speakingId.asStateFlow()

    private val _subtitleState = MutableStateFlow<LiveSubtitleState?>(null)
    val subtitleState: StateFlow<LiveSubtitleState?> = _subtitleState.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _partialTranscript = MutableStateFlow("")
    val partialTranscript: StateFlow<String> = _partialTranscript.asStateFlow()

    private val _voiceError = MutableStateFlow<String?>(null)
    val voiceError: StateFlow<String?> = _voiceError.asStateFlow()

    private val _connectedAudioDeviceLabel = MutableStateFlow<String?>(null)
    val connectedAudioDeviceLabel: StateFlow<String?> = _connectedAudioDeviceLabel.asStateFlow()

    init {
        refreshConnectedAudioDevice()
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
                tts?.setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                applyLanguageLocale(currentLanguage)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        val id = utteranceId ?: return
                        val meta = utteranceMeta[id] ?: return
                        mainHandler.post {
                            _subtitleState.value = buildSubtitle(
                                utteranceId = id,
                                meta = meta,
                                rangeStart = 0,
                                rangeEnd = meta.text.indexOf(' ').coerceAtLeast(meta.text.length.coerceAtMost(24))
                            )
                        }
                    }

                    override fun onRangeStart(utteranceId: String?, start: Int, end: Int, frame: Int) {
                        val id = utteranceId ?: return
                        val meta = utteranceMeta[id] ?: return
                        mainHandler.post {
                            _subtitleState.value = buildSubtitle(
                                utteranceId = id,
                                meta = meta,
                                rangeStart = start,
                                rangeEnd = end
                            )
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        val id = utteranceId ?: return
                        val meta = utteranceMeta.remove(id)
                        mainHandler.post {
                            if (pendingTurnQueue.isNotEmpty()) {
                                playNextQueuedTurn()
                                return@post
                            }
                            if (meta == null || meta.clearOnDone) {
                                if (_speakingId.value == id || _speakingId.value?.startsWith("seq_") == true) {
                                    _speakingId.value = null
                                }
                                if (_subtitleState.value?.utteranceId == id) {
                                    _subtitleState.value = null
                                }
                                val doneCallback = onPlaybackSequenceComplete
                                onPlaybackSequenceComplete = null
                                doneCallback?.invoke()
                            }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        val id = utteranceId ?: return
                        utteranceMeta.remove(id)
                        mainHandler.post {
                            if (pendingTurnQueue.isNotEmpty()) {
                                playNextQueuedTurn()
                                return@post
                            }
                            if (_speakingId.value == id || _speakingId.value?.startsWith("seq_") == true) {
                                _speakingId.value = null
                            }
                            if (_subtitleState.value?.utteranceId == id) {
                                _subtitleState.value = null
                            }
                        }
                    }
                })
            } else {
                Log.w(TAG, "TextToSpeech initialization returned status=$status")
            }
        }
    }

    fun setLanguage(language: AppLanguage) {
        currentLanguage = language
        refreshConnectedAudioDevice()
        if (ttsReady) {
            applyLanguageLocale(language)
        }
    }

    fun refreshConnectedAudioDevice() {
        try {
            val am = appContext.getSystemService(AudioManager::class.java) ?: return
            val outputs = am.getDevices(AudioManager.GET_DEVICES_OUTPUTS)
            val isEs = currentLanguage == AppLanguage.SPANISH
            val label = outputs.firstNotNullOfOrNull { dev ->
                when (dev.type) {
                    AudioDeviceInfo.TYPE_BLUETOOTH_SCO,
                    AudioDeviceInfo.TYPE_BLUETOOTH_A2DP -> if (isEs) "Bluetooth Listo" else "Bluetooth Headset"
                    AudioDeviceInfo.TYPE_WIRED_HEADSET,
                    AudioDeviceInfo.TYPE_WIRED_HEADPHONES -> if (isEs) "Audífonos Listos" else "Wired Headset"
                    AudioDeviceInfo.TYPE_USB_HEADSET -> if (isEs) "Audífonos USB" else "USB Headset"
                    else -> {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                            (dev.type == AudioDeviceInfo.TYPE_BLE_HEADSET || dev.type == AudioDeviceInfo.TYPE_BLE_SPEAKER)
                        ) {
                            if (isEs) "Bluetooth LE Listo" else "Bluetooth LE Headset"
                        } else {
                            null
                        }
                    }
                }
            }
            _connectedAudioDeviceLabel.value = label
        } catch (_: Exception) {
            _connectedAudioDeviceLabel.value = null
        }
    }

    fun updateCustomVoiceOverrides(overrides: Map<String, String>) {
        customVoiceOverrides = overrides
    }

    fun availableVoicesFor(language: AppLanguage): List<InstalledTtsVoice> {
        val engine = tts ?: return emptyList()
        val langPrefix = language.code
        val online = isDeviceOnline()
        val voices = try {
            engine.voices
                ?.filter { v ->
                    v.locale?.language.equals(langPrefix, ignoreCase = true) &&
                        (!v.isNetworkConnectionRequired || online)
                }
                ?.sortedWith(
                    compareByDescending<Voice> { it.quality }
                        .thenBy { it.isNetworkConnectionRequired }
                        .thenBy { it.name }
                )
                ?.distinctBy { v ->
                    v.name.lowercase(Locale.ROOT)
                        .substringBeforeLast("-local")
                        .substringBeforeLast("-network")
                }
                .orEmpty()
        } catch (_: Exception) {
            emptyList()
        }

        var maleIdx = 0
        var femaleIdx = 0
        var neutralIdx = 0
        return voices.take(12).map { voice ->
            val gender = classifyVoiceGender(voice)
            val region = voice.locale?.country?.takeIf { it.isNotBlank() } ?: langPrefix.uppercase(Locale.ROOT)
            val offlineTagEn = if (!voice.isNetworkConnectionRequired) " • Offline" else ""
            val offlineTagEs = if (!voice.isNetworkConnectionRequired) " • Sin internet" else ""
            when (gender) {
                VoiceGender.MALE -> {
                    maleIdx++
                    InstalledTtsVoice(
                        id = voice.name,
                        displayLabelEn = "Male $maleIdx ($region)$offlineTagEn",
                        displayLabelEs = "Voz Masculina $maleIdx ($region)$offlineTagEs",
                        isFemale = false,
                        isOfflineReady = !voice.isNetworkConnectionRequired
                    )
                }
                VoiceGender.FEMALE -> {
                    femaleIdx++
                    InstalledTtsVoice(
                        id = voice.name,
                        displayLabelEn = "Female $femaleIdx ($region)$offlineTagEn",
                        displayLabelEs = "Voz Femenina $femaleIdx ($region)$offlineTagEs",
                        isFemale = true,
                        isOfflineReady = !voice.isNetworkConnectionRequired
                    )
                }
                VoiceGender.UNKNOWN -> {
                    neutralIdx++
                    InstalledTtsVoice(
                        id = voice.name,
                        displayLabelEn = "Voice $neutralIdx ($region)$offlineTagEn",
                        displayLabelEs = "Voz $neutralIdx ($region)$offlineTagEs",
                        isFemale = null,
                        isOfflineReady = !voice.isNetworkConnectionRequired
                    )
                }
            }
        }
    }

    private fun applyLanguageLocale(language: AppLanguage) {
        val locale = Locale.forLanguageTag(language.localeTag)
        val result = tts?.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            val fallback = if (language == AppLanguage.SPANISH) Locale("es") else Locale.US
            tts?.setLanguage(fallback)
        }
    }

    private enum class VoiceGender { MALE, FEMALE, UNKNOWN }

    /**
     * Accurately classifies Google TTS, Samsung TTS & Android voice genders across English and Spanish.
     * Verified Google Android Speech Services Spanish codes:
     *   FEMALE: es-us-x-sfb, es-us-x-esf, es-es-x-eea, es-es-x-eec, es-es-x-eed
     *   MALE:   es-us-x-esd, es-es-x-eef, es-es-x-eee
     * Verified English codes:
     *   FEMALE: en-us-x-sfg, sfb, tpf, tpc, iob, iog, en-gb-x-gba, gbc, en-au-x-aua, auc
     *   MALE:   en-us-x-iol, iom, tpd, en-gb-x-gbb, gbd, rjs, fis, en-au-x-aub, aud
     */
    private fun classifyVoiceGender(voice: Voice): VoiceGender {
        val name = voice.name.lowercase(Locale.ROOT)
        val features = try {
            voice.features?.joinToString(" ")?.lowercase(Locale.ROOT).orEmpty()
        } catch (_: Exception) {
            ""
        }

        // Check female BEFORE male because "female" contains the substring "male"!
        if (name.contains("female") || features.contains("female") ||
            name.contains("mujer") || name.contains("femenin") ||
            name.contains("-f-") || name.contains("_f_")
        ) {
            return VoiceGender.FEMALE
        }
        if (name.contains("male") || features.contains("male") ||
            name.contains("hombre") || name.contains("masculin") ||
            name.contains("-m-") || name.contains("_m_")
        ) {
            return VoiceGender.MALE
        }

        val femaleCodes = listOf(
            // English Google TTS female voices
            "-sfg-", "-sfb-", "-tpf-", "-tpc-", "-iob-", "-iog-",
            "-gba-", "-gbc-", "-aua-", "-auc-", "-ena-", "-end-", "-usf-",
            // Spanish Google TTS female voices (es-us-x-sfb, es-us-x-esf, es-es-x-eea/eec/eed)
            "-esf-", "-eea-", "-eec-", "-eed-", "-esg-", "-mxc-", "-mxd-",
            // Common OEM / Samsung / Polly / Azure female voice names
            "elena", "monica", "paulina", "lucia", "sofia", "marisol", "conchita",
            "penelope", "lupe", "dalia", "paloma", "samantha", "victoria", "karen",
            "joanna", "salli", "kendra", "jenny"
        )
        val maleCodes = listOf(
            // English Google TTS male voices
            "-iol-", "-iom-", "-tpd-", "-gbb-", "-gbd-", "-rjs-", "-fis-",
            "-aub-", "-aud-", "-enc-", "-ene-", "-usm-",
            // Spanish Google TTS male voices (es-us-x-esd, es-es-x-eef/eee)
            "-esd-", "-eef-", "-eee-", "-mxa-", "-mxb-",
            // Common OEM / Samsung / Polly / Azure male voice names
            "jorge", "carlos", "diego", "enrique", "miguel", "andres", "alvaro",
            "sergio", "tomas", "matthew", "joey", "justin", "daniel", "arthur", "alex"
        )

        if (femaleCodes.any { name.contains(it) }) return VoiceGender.FEMALE
        if (maleCodes.any { name.contains(it) }) return VoiceGender.MALE

        return VoiceGender.UNKNOWN
    }

    private fun isDeviceOnline(): Boolean {
        return try {
            val cm = appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as? android.net.ConnectivityManager
            val network = cm?.activeNetwork ?: return false
            val caps = cm.getNetworkCapabilities(network) ?: return false
            caps.hasCapability(android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET)
        } catch (_: Exception) {
            false
        }
    }

    private fun selectBestVoiceFor(profile: VoiceProfile, language: AppLanguage) {
        val engine = tts ?: return
        val wantsGentleSpanishAccent = (profile as? VoiceProfile.Saint)?.signature?.spanishAccentWarmth == true

        if (wantsGentleSpanishAccent && language == AppLanguage.SPANISH) {
            val mxLocale = Locale.forLanguageTag("es-MX")
            val res = engine.setLanguage(mxLocale)
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                applyLanguageLocale(language)
            }
        } else {
            applyLanguageLocale(language)
        }

        val langPrefix = language.code
        val online = isDeviceOnline()
        val allLangVoices = try {
            engine.voices
                ?.filter { v ->
                    v.locale?.language.equals(langPrefix, ignoreCase = true) &&
                        (!v.isNetworkConnectionRequired || online)
                }
                ?.sortedWith(
                    compareByDescending<Voice> { it.quality }
                        .thenBy { it.isNetworkConnectionRequired }
                        .thenBy { it.latency }
                )
                .orEmpty()
        } catch (_: Exception) {
            emptyList()
        }

        var matchedRequestedGender = false
        var chosen: Voice? = null

        // 1. Honor explicit user-picked custom voice override for this character & language (EN or ES)
        val overrideKey = profile.characterOverrideKey?.let { "${it}_${language.code}" }
        val customVoiceId = overrideKey?.let { customVoiceOverrides[it] }
        if (!customVoiceId.isNullOrBlank()) {
            chosen = allLangVoices.firstOrNull { it.name == customVoiceId }
            if (chosen != null) {
                matchedRequestedGender = true
            }
        }

        // 2. Otherwise strictly match requested gender first across all voices of the target language
        if (chosen == null && allLangVoices.isNotEmpty()) {
            val desiredGender = when (profile.preferFemale) {
                true -> VoiceGender.FEMALE
                false -> VoiceGender.MALE
                null -> VoiceGender.UNKNOWN
            }

            val genderPool = if (desiredGender != VoiceGender.UNKNOWN) {
                allLangVoices.filter { classifyVoiceGender(it) == desiredGender }
            } else {
                allLangVoices
            }

            if (genderPool.isNotEmpty()) {
                matchedRequestedGender = true
                // Deduplicate Google TTS "-local" vs "-network" pairs of the SAME speaker so different presets
                // pick genuinely distinct voice actors instead of clones of the same voice.
                val distinctSpeakers = genderPool.distinctBy { voice ->
                    voice.name
                        .lowercase(Locale.ROOT)
                        .replace("-local", "")
                        .replace("-network", "")
                }
                val preferredCountry = when {
                    wantsGentleSpanishAccent && language == AppLanguage.SPANISH -> "MX"
                    language == AppLanguage.ENGLISH -> "US"
                    else -> null
                }
                val regionalPool = if (preferredCountry != null) {
                    distinctSpeakers.filter { it.locale?.country.equals(preferredCountry, ignoreCase = true) }
                        .ifEmpty { distinctSpeakers }
                } else {
                    distinctSpeakers
                }
                // Use all distinct matching-gender speakers across regions (e.g. en-US/GB/AU or es-US/ES/MX)
                // whenever the single region has fewer than 3 distinct voices so every preset sounds distinct!
                val selectionPool = if (regionalPool.size >= 3) regionalPool else distinctSpeakers
                val slot = kotlin.math.abs(profile.voiceSlotSeed) % selectionPool.size
                chosen = selectionPool[slot]
            } else {
                chosen = allLangVoices.firstOrNull()
            }
        }

        if (chosen != null) {
            try {
                engine.voice = chosen
            } catch (_: Exception) {
            }
        }

        // Preserve clearly audible pitch & pace differences across all character presets while
        // still enforcing unmistakable male/female differentiation when a gender voice pack is missing.
        val effectivePitch = when {
            profile.preferFemale == false && !matchedRequestedGender -> (profile.pitch * 0.78f).coerceIn(0.68f, 0.84f)
            profile.preferFemale == true && !matchedRequestedGender -> (profile.pitch * 1.12f).coerceIn(1.06f, 1.22f)
            else -> profile.pitch.coerceIn(0.72f, 1.22f)
        }
        val effectiveRate = profile.rate.coerceIn(0.76f, 1.14f)
        engine.setPitch(effectivePitch)
        engine.setSpeechRate(effectiveRate)
    }

    private fun prepareNaturalSpeechText(raw: String): String {
        // Gentle phrasing cleanup so TTS reads warmly and fluidly without reading stray markdown symbols
        return raw
            .replace("*", "")
            .replace("#", "")
            .replace("—", ", ")
            .replace("–", ", ")
            .trim()
    }

    fun speak(
        id: String,
        text: String,
        profile: VoiceProfile = VoiceProfile.Narrator,
        language: AppLanguage = currentLanguage,
        onFinished: (() -> Unit)? = null
    ) {
        if (!ttsReady) return
        if (_speakingId.value == id) {
            stopSpeaking()
            return
        }
        val engine = tts ?: return
        pendingTurnQueue.clear()
        onPlaybackSequenceComplete = onFinished
        engine.stop()
        utteranceMeta.clear()

        currentLanguage = language
        selectBestVoiceFor(profile, language)

        val cleanText = prepareNaturalSpeechText(text)
        val speakerName = if (language == AppLanguage.SPANISH) profile.speakerLabelEs else profile.speakerLabelEn
        val voiceTag = if (language == AppLanguage.SPANISH) profile.voiceTagEs else profile.voiceTagEn
        val meta = QueuedUtteranceMeta(
            speakerName = speakerName,
            voiceTag = voiceTag,
            text = cleanText,
            clearOnDone = true
        )
        utteranceMeta[id] = meta
        _speakingId.value = id
        _subtitleState.value = buildSubtitle(id, meta, 0, cleanText.length.coerceAtMost(28))
        engine.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, id)
    }

    fun speakTurnSequence(
        turns: List<Pair<MessageSender, String>>,
        jesusPreset: JesusVoicePreset,
        maryPreset: MaryVoicePreset,
        language: AppLanguage = currentLanguage,
        onSequenceFinished: (() -> Unit)? = null
    ) {
        if (!ttsReady || turns.isEmpty()) {
            onSequenceFinished?.invoke()
            return
        }
        val engine = tts ?: return
        pauseListeningOnly()
        pendingTurnQueue.clear()
        engine.stop()
        utteranceMeta.clear()
        currentLanguage = language
        onPlaybackSequenceComplete = onSequenceFinished

        val sequenceId = "seq_${UUID.randomUUID()}"
        _speakingId.value = sequenceId

        turns.forEachIndexed { index, (sender, text) ->
            val profile: VoiceProfile = when (sender) {
                MessageSender.JESUS -> VoiceProfile.Jesus(jesusPreset)
                MessageSender.MARY -> VoiceProfile.Mary(maryPreset)
                MessageSender.JUAN_DIEGO -> VoiceProfile.Saint(
                    signature = SaintVoiceCatalog.forSaint("saint_juan_diego"),
                    saintName = if (language == AppLanguage.SPANISH) "San Juan Diego" else "Saint Juan Diego"
                )
                MessageSender.USER -> VoiceProfile.Narrator
            }
            val isLast = index == turns.lastIndex
            val utteranceId = if (isLast) sequenceId else "${sequenceId}_$index"
            pendingTurnQueue.addLast(
                PendingSpokenTurn(
                    utteranceId = utteranceId,
                    text = prepareNaturalSpeechText(text),
                    profile = profile,
                    language = language
                )
            )
        }
        playNextQueuedTurn()
    }

    private fun playNextQueuedTurn() {
        val engine = tts ?: return
        val next = pendingTurnQueue.removeFirstOrNull() ?: return
        val isLast = pendingTurnQueue.isEmpty()

        selectBestVoiceFor(next.profile, next.language)

        val speakerName = if (next.language == AppLanguage.SPANISH) next.profile.speakerLabelEs else next.profile.speakerLabelEn
        val voiceTag = if (next.language == AppLanguage.SPANISH) next.profile.voiceTagEs else next.profile.voiceTagEn
        val meta = QueuedUtteranceMeta(
            speakerName = speakerName,
            voiceTag = voiceTag,
            text = next.text,
            clearOnDone = isLast
        )
        utteranceMeta[next.utteranceId] = meta
        _subtitleState.value = buildSubtitle(next.utteranceId, meta, 0, next.text.length.coerceAtMost(28))
        engine.speak(next.text, TextToSpeech.QUEUE_FLUSH, null, next.utteranceId)
    }

    fun stopSpeaking() {
        pendingTurnQueue.clear()
        onPlaybackSequenceComplete = null
        tts?.stop()
        utteranceMeta.clear()
        _speakingId.value = null
        _subtitleState.value = null
    }

    private fun buildSubtitle(
        utteranceId: String,
        meta: QueuedUtteranceMeta,
        rangeStart: Int,
        rangeEnd: Int
    ): LiveSubtitleState {
        val full = meta.text
        val safeStart = rangeStart.coerceIn(0, full.length)
        val safeEnd = rangeEnd.coerceIn(safeStart, full.length)

        // Extract a comfortable ~120-character window centered on the currently spoken word
        val windowStart = (safeStart - 45).coerceAtLeast(0).let { idx ->
            if (idx == 0) 0 else full.indexOf(' ', idx).takeIf { it in 0..safeStart }?.plus(1) ?: idx
        }
        val windowEnd = (safeEnd + 75).coerceAtMost(full.length).let { idx ->
            if (idx == full.length) full.length else full.lastIndexOf(' ', idx).takeIf { it >= safeEnd } ?: idx
        }
        val snippet = full.substring(windowStart, windowEnd).trim()
        val relStart = (safeStart - windowStart).coerceIn(0, snippet.length)
        val relEnd = (safeEnd - windowStart).coerceIn(relStart, snippet.length)

        val conceptWindowStart = (safeStart - 16).coerceAtLeast(0)
        val conceptWindowEnd = (safeEnd + 32).coerceAtMost(full.length)
        val conceptSlice = full.substring(conceptWindowStart, conceptWindowEnd)
        val signConcept = SignConcept.detectFromText(conceptSlice.ifBlank { snippet })

        return LiveSubtitleState(
            utteranceId = utteranceId,
            speakerName = meta.speakerName,
            voiceTag = meta.voiceTag,
            fullText = full,
            snippetText = snippet.ifEmpty { full.take(120) },
            highlightStart = relStart,
            highlightEnd = relEnd,
            signConcept = signConcept
        )
    }

    fun setContinuousListening(
        enabled: Boolean,
        language: AppLanguage = currentLanguage,
        onFinalTranscript: ((String) -> Unit)? = null
    ) {
        currentLanguage = language
        continuousListeningActive = enabled
        if (enabled && onFinalTranscript != null) {
            continuousTranscriptCallback = onFinalTranscript
            if (_speakingId.value == null && !_isListening.value) {
                startVoiceRecognition(language, onFinalTranscript)
            }
        } else if (!enabled) {
            continuousTranscriptCallback = null
            cancelPendingRelisten()
            stopVoiceRecognition()
        }
    }

    fun resumeContinuousListeningAfterReply() {
        if (!continuousListeningActive) return
        val callback = continuousTranscriptCallback ?: return
        scheduleRelisten(delayMs = 550L, language = currentLanguage, callback = callback)
    }

    private fun cancelPendingRelisten() {
        pendingRelistenRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingRelistenRunnable = null
    }

    private fun scheduleRelisten(
        delayMs: Long,
        language: AppLanguage,
        callback: (String) -> Unit
    ) {
        cancelPendingRelisten()
        val runnable = Runnable {
            if (continuousListeningActive && _speakingId.value == null) {
                startVoiceRecognition(language, callback)
            }
        }
        pendingRelistenRunnable = runnable
        mainHandler.postDelayed(runnable, delayMs)
    }

    private fun pauseListeningOnly() {
        cancelPendingRelisten()
        mainHandler.post {
            _isListening.value = false
            _partialTranscript.value = ""
            try {
                speechRecognizer?.cancel()
            } catch (_: Exception) {
            }
        }
    }

    fun startVoiceRecognition(
        language: AppLanguage = currentLanguage,
        onFinalTranscript: (String) -> Unit
    ) {
        currentLanguage = language
        cancelPendingRelisten()
        mainHandler.post {
            _voiceError.value = null
            stopSpeaking()
            if (!SpeechRecognizer.isRecognitionAvailable(appContext)) {
                continuousListeningActive = false
                _voiceError.value = if (language == AppLanguage.SPANISH) {
                    "El reconocimiento de voz no está disponible en este dispositivo. Puedes escribir tu mensaje."
                } else {
                    "Voice recognition service is unavailable on this device. You can type your message anytime."
                }
                return@post
            }

            try {
                speechRecognizer?.destroy()
                val recognizer = SpeechRecognizer.createSpeechRecognizer(appContext)
                speechRecognizer = recognizer

                recognizer.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _isListening.value = true
                        _partialTranscript.value = ""
                    }

                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {
                        _isListening.value = false
                    }

                    override fun onError(error: Int) {
                        _isListening.value = false
                        _partialTranscript.value = ""
                        val isEs = language == AppLanguage.SPANISH
                        if (continuousListeningActive &&
                            (error == SpeechRecognizer.ERROR_NO_MATCH ||
                                error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT ||
                                error == SpeechRecognizer.ERROR_RECOGNIZER_BUSY)
                        ) {
                            // Calmly keep listening in hands-free mode without intrusive errors
                            val cb = continuousTranscriptCallback ?: onFinalTranscript
                            scheduleRelisten(delayMs = 1100L, language = language, callback = cb)
                            return
                        }
                        if (error == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS) {
                            continuousListeningActive = false
                        }
                        _voiceError.value = when (error) {
                            SpeechRecognizer.ERROR_NO_MATCH -> if (isEs) "No pude escucharte bien—toca el micrófono para intentar de nuevo." else "I didn't catch that—tap the mic to try speaking again."
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> if (isEs) "No se escuchó voz. Toca el micrófono cuando estés listo." else "No speech heard. Tap the mic when you are ready."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> if (isEs) "Se requiere permiso de micrófono para hablar por voz." else "Microphone permission is required for voice chat."
                            else -> if (isEs) "La entrada de voz se pausó. Inténtalo de nuevo o escribe tu mensaje." else "Voice input paused. Feel free to try again or type your message."
                        }
                    }

                    override fun onResults(results: Bundle?) {
                        _isListening.value = false
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val spoken = matches?.firstOrNull()?.trim().orEmpty()
                        _partialTranscript.value = ""
                        if (spoken.isNotEmpty()) {
                            onFinalTranscript(spoken)
                        } else if (continuousListeningActive) {
                            val cb = continuousTranscriptCallback ?: onFinalTranscript
                            scheduleRelisten(delayMs = 900L, language = language, callback = cb)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            .orEmpty()
                        if (partial.isNotBlank()) {
                            _partialTranscript.value = partial
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })

                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(
                        RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                        RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                    )
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.localeTag)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, language.localeTag)
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                }
                recognizer.startListening(intent)
            } catch (e: Exception) {
                Log.e(TAG, "Failed to start voice recognition", e)
                _isListening.value = false
                _voiceError.value = if (language == AppLanguage.SPANISH) {
                    "No se pudo activar el micrófono en este dispositivo."
                } else {
                    "Could not start microphone on this device."
                }
            }
        }
    }

    fun stopVoiceRecognition() {
        cancelPendingRelisten()
        mainHandler.post {
            _isListening.value = false
            _partialTranscript.value = ""
            try {
                speechRecognizer?.stopListening()
            } catch (_: Exception) {
            }
        }
    }

    fun clearVoiceError() {
        _voiceError.value = null
    }

    fun release() {
        continuousListeningActive = false
        continuousTranscriptCallback = null
        onPlaybackSequenceComplete = null
        cancelPendingRelisten()
        mainHandler.post {
            try {
                speechRecognizer?.destroy()
                speechRecognizer = null
            } catch (_: Exception) {
            }
            try {
                tts?.stop()
                tts?.shutdown()
                tts = null
            } catch (_: Exception) {
            }
        }
    }
}
