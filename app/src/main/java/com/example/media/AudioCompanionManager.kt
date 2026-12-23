package com.example.media

import android.content.Context
import android.content.Intent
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

sealed interface VoiceProfile {
    val pitch: Float
    val rate: Float
    val preferFemale: Boolean?
    val speakerLabelEn: String
    val speakerLabelEs: String
    val voiceTagEn: String
    val voiceTagEs: String

    data object Narrator : VoiceProfile {
        override val pitch = 1.0f
        override val rate = 0.94f
        override val preferFemale: Boolean? = null
        override val speakerLabelEn = "Narrator"
        override val speakerLabelEs = "Narrador"
        override val voiceTagEn = "Peaceful Reading"
        override val voiceTagEs = "Lectura Serena"
    }

    data class Jesus(val preset: JesusVoicePreset = JesusVoicePreset.WARM_SHEPHERD) : VoiceProfile {
        override val pitch = preset.pitch
        override val rate = preset.rate
        override val preferFemale: Boolean? = false
        override val speakerLabelEn = "Jesus"
        override val speakerLabelEs = "Jesús"
        override val voiceTagEn = preset.labelEn
        override val voiceTagEs = preset.labelEs
    }

    data class Mary(val preset: MaryVoicePreset = MaryVoicePreset.TENDER_MOTHER) : VoiceProfile {
        override val pitch = preset.pitch
        override val rate = preset.rate
        override val preferFemale: Boolean? = true
        override val speakerLabelEn = "Holy Mother Mary"
        override val speakerLabelEs = "Santísima Madre María"
        override val voiceTagEn = preset.labelEn
        override val voiceTagEs = preset.labelEs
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

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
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
        if (ttsReady) {
            applyLanguageLocale(language)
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
     * Accurately classifies Google TTS & Android device voice genders across English and Spanish
     * voice IDs (e.g., en-us-x-iol/iom/tpd = male; en-us-x-sfg/sfb/tpf/tpc/iob/iog = female;
     * es-us-x-esd/esf = male; es-us-x-sfb = female; es-es-x-eed/eef = male; es-es-x-eea/eec = female).
     */
    private fun classifyVoiceGender(voice: Voice): VoiceGender {
        val name = voice.name.lowercase(Locale.ROOT)
        val features = try {
            voice.features?.joinToString(" ")?.lowercase(Locale.ROOT).orEmpty()
        } catch (_: Exception) {
            ""
        }

        // Explicit gender markers in name or features
        if (name.contains("female") || features.contains("female")) return VoiceGender.FEMALE
        if (name.contains("male") || features.contains("male")) return VoiceGender.MALE

        // Official Google TTS English & Spanish voice code classification
        val maleCodes = listOf(
            "-iol-", "-iom-", "-tpd-", "-gbb-", "-gbd-", "-rjs-", "-fis-",
            "-aub-", "-aud-", "-enc-", "-ene-",
            "-esd-", "-esf-", "-eed-", "-eef-", "-eee-", "-mxa-", "-mxb-", "-usm-"
        )
        val femaleCodes = listOf(
            "-sfg-", "-sfb-", "-tpf-", "-tpc-", "-iob-", "-iog-", "-gba-", "-gbc-",
            "-aua-", "-auc-", "-ena-", "-end-",
            "-eea-", "-eec-", "-esg-", "-mxc-", "-mxd-", "-usf-"
        )
        if (maleCodes.any { name.contains(it) }) return VoiceGender.MALE
        if (femaleCodes.any { name.contains(it) }) return VoiceGender.FEMALE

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
                        .thenBy { it.isNetworkConnectionRequired } // prefer fast offline-ready local neural voice at same quality
                        .thenBy { it.latency }
                )
                .orEmpty()
        } catch (_: Exception) {
            emptyList()
        }

        var matchedRequestedGender = false
        if (allLangVoices.isNotEmpty()) {
            val desiredGender = when (profile.preferFemale) {
                true -> VoiceGender.FEMALE
                false -> VoiceGender.MALE
                null -> VoiceGender.UNKNOWN
            }

            // Prefer regional match (US for English, MX for Saint Juan Diego in Spanish) while strictly honoring gender first!
            val genderPool = if (desiredGender != VoiceGender.UNKNOWN) {
                allLangVoices.filter { classifyVoiceGender(it) == desiredGender }
            } else {
                allLangVoices
            }

            val chosen: Voice? = if (genderPool.isNotEmpty()) {
                matchedRequestedGender = true
                val preferredCountry = when {
                    wantsGentleSpanishAccent && language == AppLanguage.SPANISH -> "MX"
                    language == AppLanguage.ENGLISH -> "US"
                    else -> "US"
                }
                val countryPool = genderPool.filter {
                    it.locale?.country.equals(preferredCountry, ignoreCase = true)
                }.ifEmpty { genderPool }

                // Give distinct characters of the same gender slightly different voices when multiple exist
                val slot = kotlin.math.abs(profile.speakerLabelEn.hashCode()) % countryPool.size
                countryPool[slot]
            } else {
                allLangVoices.firstOrNull()
            }

            if (chosen != null) {
                try {
                    engine.voice = chosen
                } catch (_: Exception) {
                }
            }
        }

        // Keep pitch warm, fluid, and natural; if a device has NO male voice installed at all and
        // a male speaker is requested, smoothly lower pitch so he clearly sounds masculine rather than female.
        val effectivePitch = when {
            profile.preferFemale == false && !matchedRequestedGender -> (profile.pitch * 0.80f).coerceIn(0.72f, 0.84f)
            profile.preferFemale == true && !matchedRequestedGender -> (profile.pitch * 1.08f).coerceIn(1.02f, 1.12f)
            else -> profile.pitch.coerceIn(0.84f, 1.15f)
        }
        val effectiveRate = profile.rate.coerceIn(0.88f, 1.04f)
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
        language: AppLanguage = currentLanguage
    ) {
        if (!ttsReady) return
        if (_speakingId.value == id) {
            stopSpeaking()
            return
        }
        val engine = tts ?: return
        pendingTurnQueue.clear()
        onPlaybackSequenceComplete = null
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
