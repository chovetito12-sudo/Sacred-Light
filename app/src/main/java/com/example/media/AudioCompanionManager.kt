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
    val signConcept: SignConcept = SignConcept.WELCOME,
    val spokenWord: String = "",
    val fingerspellLetter: Char? = null
)

private data class QueuedUtteranceMeta(
    val speakerName: String,
    val voiceTag: String,
    val text: String,
    val clearOnDone: Boolean,
    val speechRate: Float = 0.94f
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
    private var activeJesusPreset: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD
    private var activeMaryPreset: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER

    private var continuousListeningActive = false
    private var continuousTranscriptCallback: ((String) -> Unit)? = null
    private var onPlaybackSequenceComplete: (() -> Unit)? = null
    private var pendingRelistenRunnable: Runnable? = null
    private var wordFallbackRunnable: Runnable? = null
    private var realRangeSeenForId: String? = null
    private var activeRootSpeakingId: String? = null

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
                            val firstWordEnd = meta.text.indexOfFirst { it.isWhitespace() }
                                .takeIf { it > 0 } ?: meta.text.length.coerceAtMost(24)
                            _subtitleState.value = buildSubtitle(
                                utteranceId = id,
                                meta = meta,
                                rangeStart = 0,
                                rangeEnd = firstWordEnd
                            )
                            startWordProgressFallback(id, meta)
                        }
                    }

                    override fun onRangeStart(utteranceId: String?, start: Int, end: Int, frame: Int) {
                        val id = utteranceId ?: return
                        val meta = utteranceMeta[id] ?: return
                        mainHandler.post {
                            realRangeSeenForId = id
                            stopWordProgressFallback()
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
                            stopWordProgressFallback()
                            if (pendingTurnQueue.isNotEmpty()) {
                                playNextQueuedTurn()
                                return@post
                            }
                            if (meta == null || meta.clearOnDone) {
                                if (_speakingId.value == id ||
                                    _speakingId.value == activeRootSpeakingId ||
                                    _speakingId.value?.startsWith("seq_") == true
                                ) {
                                    _speakingId.value = null
                                    activeRootSpeakingId = null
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
                            stopWordProgressFallback()
                            if (pendingTurnQueue.isNotEmpty()) {
                                playNextQueuedTurn()
                                return@post
                            }
                            if (_speakingId.value == id ||
                                _speakingId.value == activeRootSpeakingId ||
                                _speakingId.value?.startsWith("seq_") == true
                            ) {
                                _speakingId.value = null
                                activeRootSpeakingId = null
                            }
                            if (_subtitleState.value?.utteranceId == id) {
                                _subtitleState.value = null
                            }
                        }
                    }
                })
                // If an utterance was requested right during startup before TTS finished initializing, play it now with exact gender matching.
                mainHandler.post {
                    if (pendingTurnQueue.isNotEmpty()) {
                        playNextQueuedTurn()
                    }
                }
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

    fun updateVoicePresets(jesus: JesusVoicePreset, mary: MaryVoicePreset) {
        activeJesusPreset = jesus
        activeMaryPreset = mary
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

    internal enum class VoiceGender { MALE, FEMALE, UNKNOWN }

    private fun classifyVoiceGender(voice: Voice): VoiceGender {
        val features = try {
            voice.features?.joinToString(" ").orEmpty()
        } catch (_: Exception) {
            ""
        }
        return VoiceGenderClassifier.classify(voice.name, features)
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

        val langPrefix = language.code
        val online = isDeviceOnline()
        val allLangVoices = try {
            engine.voices
                ?.filter { v ->
                    v.locale?.language.equals(langPrefix, ignoreCase = true) &&
                        (!v.isNetworkConnectionRequired || online)
                }
                ?.sortedWith(
                    // Prefer highest naturalness/neural quality first so voices sound fluid, warm & human
                    compareByDescending<Voice> { voiceNaturalnessScore(it, online) }
                        .thenByDescending { it.quality }
                        .thenBy { it.latency }
                        .thenBy { it.name }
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
            val oppositeGender = when (desiredGender) {
                VoiceGender.FEMALE -> VoiceGender.MALE
                VoiceGender.MALE -> VoiceGender.FEMALE
                VoiceGender.UNKNOWN -> VoiceGender.UNKNOWN
            }

            val genderPool = if (desiredGender != VoiceGender.UNKNOWN) {
                allLangVoices.filter { classifyVoiceGender(it) == desiredGender }
            } else {
                allLangVoices
            }

            if (genderPool.isNotEmpty()) {
                matchedRequestedGender = true
                val distinctSpeakers = genderPool.distinctBy { voice ->
                    voice.name
                        .lowercase(Locale.ROOT)
                        .replace("-local", "")
                        .replace("-network", "")
                }
                val preferredCountries = when {
                    wantsGentleSpanishAccent && language == AppLanguage.SPANISH -> listOf("MX", "US", "ES")
                    language == AppLanguage.SPANISH -> listOf("US", "MX", "ES")
                    language == AppLanguage.ENGLISH -> listOf("US", "GB", "AU")
                    else -> emptyList()
                }
                val regionalPool = if (preferredCountries.isNotEmpty()) {
                    distinctSpeakers.filter { v ->
                        preferredCountries.any { c -> v.locale?.country.equals(c, ignoreCase = true) }
                    }.ifEmpty { distinctSpeakers }
                } else {
                    distinctSpeakers
                }
                val selectionPool = if (regionalPool.size >= 2) regionalPool else distinctSpeakers
                val slot = kotlin.math.abs(profile.voiceSlotSeed) % selectionPool.size
                chosen = selectionPool[slot]
            } else {
                // Never pick an opposite-gender voice if any neutral/unknown voice exists
                val nonOpposite = if (oppositeGender != VoiceGender.UNKNOWN) {
                    allLangVoices.filter { classifyVoiceGender(it) != oppositeGender }
                } else {
                    allLangVoices
                }
                chosen = nonOpposite.firstOrNull() ?: allLangVoices.firstOrNull()
            }
        }

        // Apply locale FIRST only if no specific Voice object was found, OR set voice directly
        // so engine.setLanguage() never overwrites the gender-matched voice back to system default!
        if (chosen != null) {
            try {
                engine.language = chosen.locale
                engine.voice = chosen
            } catch (_: Exception) {
                applyLanguageLocale(language)
            }
        } else {
            if (wantsGentleSpanishAccent && language == AppLanguage.SPANISH) {
                val mxLocale = Locale.forLanguageTag("es-MX")
                val res = engine.setLanguage(mxLocale)
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    applyLanguageLocale(language)
                }
            } else {
                applyLanguageLocale(language)
            }
        }

        // Natural, fluid vocal timbre: keep pitch close to 1.0 when native gender voice is matched
        // so Mary, Jesus, and St. Juan Diego sound warm, expressive, and never robotic or choppy.
        val effectivePitch = when {
            profile.preferFemale == false && !matchedRequestedGender -> (profile.pitch * 0.78f).coerceIn(0.68f, 0.80f)
            profile.preferFemale == true && !matchedRequestedGender -> (profile.pitch * 1.12f).coerceIn(1.06f, 1.16f)
            profile is VoiceProfile.Mary && language == AppLanguage.SPANISH -> profile.pitch.coerceIn(1.01f, 1.09f)
            profile.preferFemale == true -> profile.pitch.coerceIn(0.97f, 1.08f)
            profile.preferFemale == false -> profile.pitch.coerceIn(0.82f, 0.96f)
            else -> profile.pitch.coerceIn(0.85f, 1.08f)
        }
        val effectiveRate = when (profile) {
            is VoiceProfile.Mary -> profile.rate.coerceIn(0.90f, 1.03f)
            is VoiceProfile.Jesus -> profile.rate.coerceIn(0.89f, 1.03f)
            else -> profile.rate.coerceIn(0.88f, 1.06f)
        }
        engine.setPitch(effectivePitch)
        engine.setSpeechRate(effectiveRate)
    }

    private fun voiceNaturalnessScore(voice: Voice, isOnline: Boolean): Int {
        val name = voice.name.lowercase(Locale.ROOT)
        var score = 0
        // High-definition Neural / WaveNet / Studio / Chirp voices sound dramatically warmer & smoother
        if (name.contains("neural") || name.contains("wavenet") || name.contains("studio") || name.contains("chirp")) {
            score += 40
        }
        if (voice.quality >= Voice.QUALITY_VERY_HIGH) {
            score += 30
        } else if (voice.quality >= Voice.QUALITY_HIGH) {
            score += 20
        } else if (voice.quality >= Voice.QUALITY_NORMAL) {
            score += 10
        }
        // When online, Google's -network voices are noticeably smoother & more human than compact local voices;
        // when offline, only local voices pass the filter above.
        if (isOnline && voice.isNetworkConnectionRequired) {
            score += 12
        } else if (!voice.isNetworkConnectionRequired && voice.quality >= Voice.QUALITY_HIGH) {
            score += 8
        }
        // Known warm conversational Google EN/ES voices get a gentle smoothness boost
        if (name.contains("tpf") || name.contains("iog") || name.contains("sfg") || name.contains("esf") ||
            name.contains("sfb") || name.contains("eea") || name.contains("tpd") || name.contains("iom") ||
            name.contains("iol") || name.contains("esd") || name.contains("eed") || name.contains("eef")
        ) {
            score += 6
        }
        return score
    }

    private fun prepareNaturalSpeechText(raw: String): String {
        // Gentle phrasing cleanup so TTS reads warmly, smoothly, and fluidly without choppy pauses or symbols
        return raw
            .replace("*", "")
            .replace("#", "")
            .replace("•", ", ")
            .replace("—", ", ")
            .replace("–", ", ")
            .replace("...", ", ")
            .replace("…", ", ")
            .replace(Regex("\\s{2,}"), " ")
            .trim()
    }

    fun speak(
        id: String,
        text: String,
        profile: VoiceProfile = VoiceProfile.Narrator,
        language: AppLanguage = currentLanguage,
        enableMultiVoiceDialogue: Boolean = true,
        onFinished: (() -> Unit)? = null
    ) {
        if (_speakingId.value == id) {
            stopSpeaking()
            return
        }
        if (profile is VoiceProfile.Jesus) activeJesusPreset = profile.preset
        if (profile is VoiceProfile.Mary) activeMaryPreset = profile.preset

        val cleanText = prepareNaturalSpeechText(text)
        if (cleanText.isBlank()) {
            onFinished?.invoke()
            return
        }
        currentLanguage = language
        stopWordProgressFallback()

        val castSegments = if (enableMultiVoiceDialogue) {
            DialogueVoiceParser.parse(
                rawText = cleanText,
                defaultProfile = profile,
                language = language,
                jesusPreset = activeJesusPreset,
                maryPreset = activeMaryPreset
            )
        } else {
            listOf(CastSpeechSegment(cleanText, profile))
        }

        pendingTurnQueue.clear()
        tts?.stop()
        utteranceMeta.clear()
        onPlaybackSequenceComplete = onFinished
        activeRootSpeakingId = id
        _speakingId.value = id

        castSegments.forEachIndexed { idx, segment ->
            val turnUtteranceId = if (idx == castSegments.lastIndex) id else "${id}_cast_$idx"
            pendingTurnQueue.addLast(
                PendingSpokenTurn(
                    utteranceId = turnUtteranceId,
                    text = segment.text,
                    profile = segment.profile,
                    language = language
                )
            )
        }

        if (ttsReady) {
            playNextQueuedTurn()
        }
    }

    fun speakTurnSequence(
        turns: List<Pair<MessageSender, String>>,
        jesusPreset: JesusVoicePreset,
        maryPreset: MaryVoicePreset,
        language: AppLanguage = currentLanguage,
        onSequenceFinished: (() -> Unit)? = null
    ) {
        if (turns.isEmpty()) {
            onSequenceFinished?.invoke()
            return
        }
        activeJesusPreset = jesusPreset
        activeMaryPreset = maryPreset
        pauseListeningOnly()
        stopWordProgressFallback()
        pendingTurnQueue.clear()
        tts?.stop()
        utteranceMeta.clear()
        currentLanguage = language
        onPlaybackSequenceComplete = onSequenceFinished

        val sequenceId = "seq_${UUID.randomUUID()}"
        activeRootSpeakingId = sequenceId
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
        if (ttsReady) {
            playNextQueuedTurn()
        }
    }

    private fun playNextQueuedTurn() {
        val engine = tts ?: return
        val next = pendingTurnQueue.removeFirstOrNull() ?: return
        val isLast = pendingTurnQueue.isEmpty()

        stopWordProgressFallback()
        realRangeSeenForId = null
        selectBestVoiceFor(next.profile, next.language)

        val speakerName = if (next.language == AppLanguage.SPANISH) next.profile.speakerLabelEs else next.profile.speakerLabelEn
        val voiceTag = if (next.language == AppLanguage.SPANISH) next.profile.voiceTagEs else next.profile.voiceTagEn
        val meta = QueuedUtteranceMeta(
            speakerName = speakerName,
            voiceTag = voiceTag,
            text = next.text,
            clearOnDone = isLast,
            speechRate = next.profile.rate.coerceIn(0.76f, 1.14f)
        )
        utteranceMeta[next.utteranceId] = meta
        val firstWordEnd = next.text.indexOfFirst { it.isWhitespace() }
            .takeIf { it > 0 } ?: next.text.length.coerceAtMost(24)
        _subtitleState.value = buildSubtitle(next.utteranceId, meta, 0, firstWordEnd)
        engine.speak(next.text, TextToSpeech.QUEUE_FLUSH, null, next.utteranceId)
    }

    fun stopSpeaking() {
        stopWordProgressFallback()
        pendingTurnQueue.clear()
        onPlaybackSequenceComplete = null
        activeRootSpeakingId = null
        tts?.stop()
        utteranceMeta.clear()
        _speakingId.value = null
        _subtitleState.value = null
    }

    private fun stopWordProgressFallback() {
        wordFallbackRunnable?.let { mainHandler.removeCallbacks(it) }
        wordFallbackRunnable = null
    }

    private fun startWordProgressFallback(utteranceId: String, meta: QueuedUtteranceMeta) {
        stopWordProgressFallback()
        val wordSpans = Regex("\\S+").findAll(meta.text).map { it.range }.toList()
        if (wordSpans.size <= 1) return

        var wordIndex = 0
        val stepRunnable = object : Runnable {
            override fun run() {
                if (realRangeSeenForId == utteranceId || utteranceMeta[utteranceId] == null) {
                    return
                }
                wordIndex++
                if (wordIndex >= wordSpans.size) return
                val span = wordSpans[wordIndex]
                _subtitleState.value = buildSubtitle(
                    utteranceId = utteranceId,
                    meta = meta,
                    rangeStart = span.first,
                    rangeEnd = (span.last + 1).coerceAtMost(meta.text.length)
                )
                val token = meta.text.substring(span.first, (span.last + 1).coerceAtMost(meta.text.length))
                // Estimate natural word duration (~370ms base adjusted by word length, punctuation, and speech rate)
                val baseMs = (240L + token.length * 32L).coerceIn(240L, 640L)
                val pauseBonus = when {
                    token.endsWith('.') || token.endsWith('!') || token.endsWith('?') -> 280L
                    token.endsWith(',') || token.endsWith(';') || token.endsWith(':') -> 140L
                    else -> 0L
                }
                val delayMs = ((baseMs + pauseBonus) / meta.speechRate.coerceAtLeast(0.7f)).toLong().coerceIn(210L, 950L)
                wordFallbackRunnable = this
                mainHandler.postDelayed(this, delayMs)
            }
        }
        wordFallbackRunnable = stepRunnable
        val initialDelay = (360L / meta.speechRate.coerceAtLeast(0.7f)).toLong().coerceIn(220L, 520L)
        mainHandler.postDelayed(stepRunnable, initialDelay)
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

        val rawActiveWord = full.substring(safeStart, safeEnd).trim()
            .ifBlank { snippet.substringBefore(' ').trim() }
        val cleanSpokenWord = rawActiveWord.trim { !it.isLetter() }

        val conceptWindowStart = (safeStart - 18).coerceAtLeast(0)
        val conceptWindowEnd = (safeEnd + 28).coerceAtMost(full.length)
        val conceptSlice = full.substring(conceptWindowStart, conceptWindowEnd)
        val (signConcept, fingerspellLetter) = SignConcept.detectFromWordAndContext(
            spokenWord = cleanSpokenWord,
            contextPhrase = conceptSlice.ifBlank { snippet }
        )

        return LiveSubtitleState(
            utteranceId = utteranceId,
            speakerName = meta.speakerName,
            voiceTag = meta.voiceTag,
            fullText = full,
            snippetText = snippet.ifEmpty { full.take(120) },
            highlightStart = relStart,
            highlightEnd = relEnd,
            signConcept = signConcept,
            spokenWord = cleanSpokenWord,
            fingerspellLetter = fingerspellLetter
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

/**
 * Token-aware voice gender classifier covering Google Speech Services (with or without
 * -local/-network suffixes), Samsung TTS, AOSP/Pixel, Polly & Azure EN/ES voices.
 */
internal object VoiceGenderClassifier {
    private val TOKEN_SPLIT_REGEX = Regex("[^a-z0-9]+")

    private val FEMALE_TOKENS = setOf(
        // Google TTS English female voice codes (US, GB, AU, IN)
        "sfg", "sfb", "tpf", "tpc", "iob", "iog", "iog",
        "gba", "gbc", "gbg", "fis",
        "aua", "auc", "afh",
        "ena", "enc", "end", "ahp", "cxx", "usf", "ief", "ing", "inc", "ine",
        // Google TTS Spanish female voice codes (es-US, es-ES, es-MX)
        // VERIFIED Google Speech Services genders:
        //   es-US FEMALE: sfb, esc
        //   es-US MALE:   esd, esf (es-us-x-esf is MALE!)
        //   es-ES FEMALE: eea, eec, eee
        //   es-ES MALE:   eed, eef
        "esc",
        "eea", "eec", "eee",
        "mxc", "mxd", "mxf",
        // Google Cloud / Neural2 / Wavenet female suffixes
        "studioo",
        // Samsung / OEM / generic female codes
        "female", "mujer", "femenina", "femenino", "f", "sf", "f00", "f01", "f02", "f03", "f04", "f1", "f2",
        // Named voices (EN & ES)
        "elena", "monica", "paulina", "lucia", "sofia", "marisol", "conchita",
        "penelope", "lupe", "dalia", "paloma", "samantha", "victoria", "karen",
        "joanna", "salli", "kendra", "jenny", "carmen", "valeria", "isabella",
        "maria", "clara", "hannah", "aria", "emma", "olivia", "ava", "sophia", "mia",
        "laura", "camila", "gabriela", "natalia", "veronica", "angelica", "jimena", "rosa", "grace"
    )

    private val MALE_TOKENS = setOf(
        // Google TTS English male voice codes (US, GB, AU, IN)
        "iol", "iom", "tpd", "tpe",
        "gbb", "gbd", "rjs",
        "aub", "aud",
        "ene", "usm", "iem", "ind", "inf", "cid",
        // Google TTS Spanish male voice codes (es-US, es-ES, es-MX)
        "esd", "ese", "esf", "eed", "eef", "mxa", "mxb", "mxe",
        // Google Cloud / Neural2 / Wavenet male suffixes
        "studioq",
        // Samsung / OEM / generic male codes
        "male", "hombre", "masculino", "masculina", "m", "sm", "m00", "m01", "m02", "m03", "m04", "m1", "m2",
        // Named voices (EN & ES)
        "jorge", "carlos", "diego", "enrique", "miguel", "andres", "alvaro",
        "sergio", "tomas", "matthew", "joey", "justin", "daniel", "arthur", "alex",
        "david", "gabriel", "mateo", "rafael", "jose", "antonio", "pedro", "lucas",
        "noah", "liam", "ethan", "james", "william", "rodrigo", "pablo", "hector", "raul", "luis", "juan"
    )

    fun classify(voiceName: String, featuresRaw: String = ""): AudioCompanionManager.VoiceGender {
        val lowerName = voiceName.lowercase(Locale.ROOT)
        val lowerFeatures = featuresRaw.lowercase(Locale.ROOT)
        val combinedTokens = (lowerName.split(TOKEN_SPLIT_REGEX) + lowerFeatures.split(TOKEN_SPLIT_REGEX))
            .filter { it.isNotBlank() }
            .toSet()

        // Explicit female indicators first (since "female" contains "male")
        if ("female" in combinedTokens || lowerName.contains("female") || lowerFeatures.contains("female") ||
            lowerName.contains("femenin") || lowerName.contains("mujer")
        ) {
            return AudioCompanionManager.VoiceGender.FEMALE
        }
        if ("male" in combinedTokens || lowerFeatures.contains("gender=male") ||
            lowerName.contains("masculin") || lowerName.contains("hombre")
        ) {
            return AudioCompanionManager.VoiceGender.MALE
        }

        // Exact token match against verified Google/Samsung/Android EN & ES voice IDs
        if (combinedTokens.any { it in FEMALE_TOKENS }) {
            return AudioCompanionManager.VoiceGender.FEMALE
        }
        if (combinedTokens.any { it in MALE_TOKENS }) {
            return AudioCompanionManager.VoiceGender.MALE
        }

        // Standard Google Neural2 / Wavenet EN/ES letter convention (e.g. en-us-wavenet-d = male, -f = female)
        if (lowerName.contains("wavenet") || lowerName.contains("neural2") || lowerName.contains("standard")) {
            val lastSeg = lowerName.substringAfterLast('-')
            when (lastSeg) {
                "a", "b", "d", "i", "j" -> if (lowerName.startsWith("en-us") && lastSeg != "c" && lastSeg != "e" && lastSeg != "f" && lastSeg != "g" && lastSeg != "h") {
                    return AudioCompanionManager.VoiceGender.MALE
                }
                "c", "e", "f", "g", "h" -> return AudioCompanionManager.VoiceGender.FEMALE
            }
            if (lowerName.startsWith("es-")) {
                when (lastSeg) {
                    "b", "c" -> return AudioCompanionManager.VoiceGender.MALE
                    "a", "d", "f" -> return AudioCompanionManager.VoiceGender.FEMALE
                }
            }
        }

        // Substring check for compound names without delimiters (e.g. "SamsungFemale01", "en-US-SMTm00", "en-US-SMTf00")
        if (lowerName.contains("smtf") || lowerName.endsWith("f00") || lowerName.endsWith("f01")) {
            return AudioCompanionManager.VoiceGender.FEMALE
        }
        if (lowerName.contains("smtm") || lowerName.endsWith("m00") || lowerName.endsWith("m01")) {
            return AudioCompanionManager.VoiceGender.MALE
        }
        if (lowerName.contains("male") && !lowerName.contains("female")) {
            return AudioCompanionManager.VoiceGender.MALE
        }
        return AudioCompanionManager.VoiceGender.UNKNOWN
    }
}
