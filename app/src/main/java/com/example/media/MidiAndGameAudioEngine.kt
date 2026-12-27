package com.example.media

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.tanh

enum class MidiInstrument(
    val labelEn: String,
    val labelEs: String,
    val gmProgram: Int = 0
) {
    PIPE_ORGAN("Cathedral Organ", "Órgano Catedralicio", 19),
    ACOUSTIC_GUITAR("Acoustic Guitar", "Guitarra Acústica", 25),
    UKULELE("Acoustic Ukulele", "Ukelele Acústico", 24),
    GRAND_PIANO("Grand Piano", "Piano Clásico", 0),
    CELESTIAL_HARP("Celestial Harp", "Arpa Celestial", 46),
    CHOIR_STRINGS("Choir & Strings", "Coro y Cuerdas", 48),
    WOODWIND_FLUTE("Sacred Flute", "Flauta Dulce", 73),
    MANDOLIN_LUTE("Mandolin & Lute", "Mandolina y Laúd", 105),
    BELL_CARILLON("Sanctuary Bells", "Campanas Sagradas", 14),
    SYMPHONY_VIOLIN("Symphony Violin", "Violín Sinfónico", 40),
    WARM_CELLO("Orchestral Cello", "Violonchelo Orquestal", 42),
    ANGELIC_CHOIR_AAH("Angelic Choir (Ahh)", "Coro Angelical (Ahh)", 52),
    FRENCH_HORN("Cathedral French Horn", "Corno Francés", 60),
    ROYAL_TRUMPET("Royal Trumpet", "Trompeta Real", 56),
    CLASSICAL_NYLON_GUITAR("Classical Nylon Guitar", "Guitarra Clásica de Nylon", 24),
    ACOUSTIC_BASS("Orchestral Bass", "Contrabajo Acústico", 32),
    CELESTA_MUSIC_BOX("Heavenly Celesta", "Celesta Celestial", 8),
    TIMPANI_PERCUSSION("Symphonic Timpani", "Timbales Sinfónicos", 47)
}

data class MidiNoteEvent(
    val midiNote: Int, // 0 or negative = rest; 60 = Middle C (C4)
    val beats: Float = 1f,
    val harmonyNote: Int = 0 // Optional 2nd voice for rich polyphonic organ/guitar/harp sound
)

data class MidiPlaybackState(
    val playingId: String? = null,
    val currentStepIndex: Int = -1,
    val totalSteps: Int = 0,
    val instrument: MidiInstrument = MidiInstrument.CELESTIAL_HARP,
    val tempoScale: Float = 1.0f,
    val isPlaying: Boolean = false
)

/**
 * 100% offline polyphonic MIDI-note PCM synthesizer using Android AudioTrack.
 * Powers both:
 *  - Kids Sing-Along Songs with real-time bouncing ball step tracking
 *  - Sacred Music MIDI Sanctuary & Custom Tablature Studio playback
 */
object MidiSynthPlayer {
    private const val SAMPLE_RATE = 22050

    private val _state = MutableStateFlow(MidiPlaybackState())
    val state: StateFlow<MidiPlaybackState> = _state.asStateFlow()

    private val running = AtomicBoolean(false)
    private val sessionCounter = AtomicInteger(0)
    @Volatile
    private var workerThread: Thread? = null
    @Volatile
    private var activeInstrument: MidiInstrument = MidiInstrument.CELESTIAL_HARP
    @Volatile
    private var activeTempoScale: Float = 1.0f

    fun setInstrument(instrument: MidiInstrument) {
        activeInstrument = instrument
        _state.value = _state.value.copy(instrument = instrument)
    }

    fun setTempoScale(scale: Float) {
        val clamped = scale.coerceIn(0.65f, 1.45f)
        activeTempoScale = clamped
        _state.value = _state.value.copy(tempoScale = clamped)
    }

    fun stop() {
        sessionCounter.incrementAndGet()
        running.set(false)
        workerThread?.interrupt()
        workerThread = null
        _state.value = _state.value.copy(
            playingId = null,
            currentStepIndex = -1,
            isPlaying = false
        )
    }

    fun playNote(
        midi: Int,
        instrument: MidiInstrument = activeInstrument,
        durationMs: Int = 260
    ) {
        if (midi <= 0) return
        val bpm = (60_000 / durationMs.coerceIn(120, 1200)).coerceIn(50, 240)
        playSequence(
            id = "midi_note_audition",
            events = listOf(MidiNoteEvent(midiNote = midi, beats = 1f)),
            bpm = bpm,
            instrument = instrument,
            loop = false
        )
    }

    fun playSequence(
        id: String,
        events: List<MidiNoteEvent>,
        bpm: Int = 104,
        instrument: MidiInstrument = activeInstrument,
        loop: Boolean = false
    ) {
        if (events.isEmpty()) return
        stop()
        activeInstrument = instrument
        val sessionId = sessionCounter.incrementAndGet()
        running.set(true)
        _state.value = MidiPlaybackState(
            playingId = id,
            currentStepIndex = 0,
            totalSteps = events.size,
            instrument = instrument,
            tempoScale = activeTempoScale,
            isPlaying = true
        )

        val t = Thread({
            var track: AudioTrack? = null
            try {
                val minBuf = AudioTrack.getMinBufferSize(
                    SAMPLE_RATE,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ).coerceAtLeast(4096)

                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf * 2)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                track.play()

                do {
                    for (idx in events.indices) {
                        if (!running.get() || sessionCounter.get() != sessionId) break
                        _state.value = _state.value.copy(
                            currentStepIndex = idx,
                            instrument = activeInstrument,
                            tempoScale = activeTempoScale,
                            isPlaying = true
                        )
                        val ev = events[idx]
                        val effBpm = (bpm * activeTempoScale).coerceIn(50f, 210f)
                        val seconds = ((60.0 / effBpm) * ev.beats.coerceIn(0.25f, 4.0f))
                        val pcm = synthesizeNote(
                            midiNote = ev.midiNote,
                            harmonyNote = ev.harmonyNote,
                            durationSec = seconds,
                            instrument = activeInstrument
                        )
                        var offset = 0
                        val chunkSize = 1024
                        while (offset < pcm.size && running.get() && sessionCounter.get() == sessionId) {
                            val count = minOf(chunkSize, pcm.size - offset)
                            track.write(pcm, offset, count)
                            offset += count
                        }
                    }
                } while (loop && running.get() && sessionCounter.get() == sessionId)
            } catch (_: Throwable) {
                // Safe offline fallback if audio device is busy
            } finally {
                runCatching {
                    track?.pause()
                    track?.flush()
                    track?.release()
                }
                if (sessionCounter.get() == sessionId) {
                    running.set(false)
                    _state.value = _state.value.copy(
                        playingId = null,
                        currentStepIndex = -1,
                        isPlaying = false
                    )
                }
            }
        }, "SacredMidiSynth-$sessionId")
        t.isDaemon = true
        workerThread = t
        t.start()
    }

    fun midiToFrequency(midiNote: Int): Double {
        return 440.0 * 2.0.pow((midiNote - 69) / 12.0)
    }

    /**
     * Parses simple human-readable note strings such as "C4 D4 E4 G4 A4 G4" or "G3 B3 D4 G4"
     * into playable MidiNoteEvents for the Custom Tablature Studio.
     */
    fun parseNoteStringToMidi(input: String): List<MidiNoteEvent> {
        val tokens = input.uppercase()
            .replace(",", " ")
            .replace("|", " ")
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }
        val result = mutableListOf<MidiNoteEvent>()
        for (token in tokens) {
            if (token == "-" || token == "R" || token == "REST") {
                result.add(MidiNoteEvent(0, 1f))
                continue
            }
            val match = Regex("^([A-G])([#B]?)([2-6]?)(?::([0-9.]+))?$").find(token) ?: continue
            val letter = match.groupValues[1]
            val acc = match.groupValues[2]
            val octave = match.groupValues[3].toIntOrNull() ?: 4
            val beats = match.groupValues[4].toFloatOrNull()?.coerceIn(0.25f, 4f) ?: 1f
            val baseSemitone = when (letter) {
                "C" -> 0
                "D" -> 2
                "E" -> 4
                "F" -> 5
                "G" -> 7
                "A" -> 9
                "B" -> 11
                else -> 0
            }
            val shift = when (acc) {
                "#" -> 1
                "B" -> -1
                else -> 0
            }
            val midi = ((octave + 1) * 12 + baseSemitone + shift).coerceIn(36, 96)
            result.add(MidiNoteEvent(midiNote = midi, beats = beats))
        }
        return result
    }

    internal fun synthesizeVoiceSample(
        t: Double,
        progress: Double,
        freq: Double,
        freq2: Double,
        hasHarmony: Boolean,
        instrument: MidiInstrument
    ): Double {
        val attack = (t / 0.018).coerceIn(0.0, 1.0)
        val release = ((1.0 - progress) / 0.12).coerceIn(0.0, 1.0)

        return when (instrument) {
            MidiInstrument.PIPE_ORGAN -> {
                val env = attack * release
                val wave = 0.52 * sin(2 * PI * freq * t) +
                    0.26 * sin(2 * PI * freq * 2.0 * t) +
                    0.14 * sin(2 * PI * freq * 3.0 * t) +
                    0.08 * sin(2 * PI * freq * 4.0 * t) +
                    0.22 * sin(2 * PI * freq2 * t)
                wave * env * 0.55
            }
            MidiInstrument.ACOUSTIC_GUITAR -> {
                val decay = exp(-4.2 * t)
                val wave = 0.62 * sin(2 * PI * freq * t) +
                    0.28 * sin(2 * PI * freq * 2.0 * t) * exp(-2.5 * t) +
                    0.15 * sin(2 * PI * freq * 3.0 * t) * exp(-5.0 * t) +
                    (if (hasHarmony) 0.35 * sin(2 * PI * freq2 * t) else 0.0)
                wave * attack * decay * release * 0.68
            }
            MidiInstrument.UKULELE -> {
                val fastAttack = (t / 0.008).coerceIn(0.0, 1.0)
                val brightDecay = exp(-5.8 * t)
                val wave = 0.70 * sin(2 * PI * freq * t) +
                    0.26 * sin(2 * PI * freq * 2.0 * t) * exp(-3.2 * t) +
                    0.12 * sin(2 * PI * freq * 3.0 * t) * exp(-6.0 * t) +
                    0.14 * sin(2 * PI * freq * 1.5 * t) * exp(-4.8 * t)
                wave * fastAttack * brightDecay * release * 0.72
            }
            MidiInstrument.GRAND_PIANO -> {
                val decay = exp(-2.9 * t)
                val wave = 0.65 * sin(2 * PI * freq * t) +
                    0.25 * sin(2 * PI * freq * 2.0 * t) * exp(-1.8 * t) +
                    0.10 * sin(2 * PI * freq * 3.0 * t) * exp(-3.5 * t) +
                    (if (hasHarmony) 0.35 * sin(2 * PI * freq2 * t) else 0.14 * sin(2 * PI * freq * 0.5 * t))
                wave * attack * decay * release * 0.64
            }
            MidiInstrument.CELESTIAL_HARP -> {
                val decay = exp(-3.4 * t)
                val shimmer = 1.0 + 0.04 * sin(2 * PI * 5.2 * t)
                val wave = 0.72 * sin(2 * PI * freq * t) +
                    0.24 * sin(2 * PI * freq * 2.0 * t) * exp(-2.0 * t) +
                    (if (hasHarmony) 0.38 * sin(2 * PI * freq2 * t) else 0.16 * sin(2 * PI * freq * 1.5 * t) * exp(-3.0 * t))
                wave * attack * decay * release * shimmer * 0.62
            }
            MidiInstrument.CHOIR_STRINGS -> {
                val slowAttack = (t / 0.065).coerceIn(0.0, 1.0)
                val vibrato = sin(2 * PI * 5.4 * t) * 0.004
                val fMod = freq * (1.0 + vibrato)
                val wave = 0.58 * sin(2 * PI * fMod * t) +
                    0.24 * sin(2 * PI * fMod * 2.0 * t) +
                    0.12 * sin(2 * PI * fMod * 3.0 * t) +
                    0.28 * sin(2 * PI * freq2 * t)
                wave * slowAttack * release * 0.52
            }
            MidiInstrument.WOODWIND_FLUTE -> {
                val breathAttack = (t / 0.045).coerceIn(0.0, 1.0)
                val vibrato = sin(2 * PI * 5.8 * t) * 0.005
                val fMod = freq * (1.0 + vibrato)
                val wave = 0.78 * sin(2 * PI * fMod * t) +
                    0.18 * sin(2 * PI * fMod * 2.0 * t) +
                    0.05 * sin(2 * PI * fMod * 3.0 * t)
                wave * breathAttack * release * 0.58
            }
            MidiInstrument.MANDOLIN_LUTE -> {
                val fastAttack = (t / 0.006).coerceIn(0.0, 1.0)
                val tremolo = 0.80 + 0.20 * sin(2 * PI * 11.5 * t)
                val decay = exp(-4.8 * t)
                val wave = 0.56 * sin(2 * PI * freq * t) +
                    0.32 * sin(2 * PI * freq * 2.0 * t) * exp(-2.2 * t) +
                    0.18 * sin(2 * PI * freq * 3.0 * t) * exp(-4.2 * t) +
                    0.14 * sin(2 * PI * (freq * 1.003) * t)
                wave * fastAttack * decay * release * tremolo * 0.68
            }
            MidiInstrument.BELL_CARILLON -> {
                val decay = exp(-3.8 * t)
                val wave = 0.60 * sin(2 * PI * freq * t) +
                    0.30 * sin(2 * PI * freq * 2.756 * t) * exp(-2.8 * t) +
                    0.16 * sin(2 * PI * freq * 5.404 * t) * exp(-5.0 * t)
                wave * attack * decay * release * 0.60
            }
            MidiInstrument.SYMPHONY_VIOLIN -> {
                val bowAttack = (t / 0.055).coerceIn(0.0, 1.0)
                val vibrato = sin(2 * PI * 5.8 * t) * 0.006
                val f1 = freq * (1.0 + vibrato)
                val fDetune = freq * (1.0025 + vibrato * 0.8)
                val wave = 0.48 * sin(2 * PI * f1 * t) +
                    0.22 * sin(2 * PI * fDetune * t) +
                    0.24 * sin(2 * PI * f1 * 2.0 * t) +
                    0.14 * sin(2 * PI * f1 * 3.0 * t) +
                    0.07 * sin(2 * PI * f1 * 4.0 * t)
                wave * bowAttack * release * 0.54
            }
            MidiInstrument.WARM_CELLO -> {
                val bowAttack = (t / 0.070).coerceIn(0.0, 1.0)
                val vibrato = sin(2 * PI * 4.8 * t) * 0.0045
                val fCello = (freq * 0.5) * (1.0 + vibrato)
                val wave = 0.56 * sin(2 * PI * fCello * t) +
                    0.30 * sin(2 * PI * fCello * 2.0 * t) +
                    0.16 * sin(2 * PI * fCello * 3.0 * t) +
                    0.08 * sin(2 * PI * fCello * 4.0 * t)
                wave * bowAttack * release * 0.58
            }
            MidiInstrument.ANGELIC_CHOIR_AAH -> {
                val swell = (t / 0.095).coerceIn(0.0, 1.0)
                val vib = sin(2 * PI * 5.0 * t) * 0.005
                val fVoice = freq * (1.0 + vib)
                // Warm vowel "Ahh" formant emphasis across fundamental, octave, and 3rd/5th choir overtones
                val wave = 0.52 * sin(2 * PI * fVoice * t) +
                    0.26 * sin(2 * PI * fVoice * 1.0035 * t) +
                    0.22 * sin(2 * PI * fVoice * 2.0 * t) +
                    0.14 * sin(2 * PI * fVoice * 3.0 * t) +
                    0.18 * sin(2 * PI * (fVoice * 0.5) * t)
                wave * swell * release * 0.50
            }
            MidiInstrument.FRENCH_HORN -> {
                val brassAttack = (t / 0.050).coerceIn(0.0, 1.0)
                val warmth = (0.75 + 0.25 * (t / 0.14).coerceIn(0.0, 1.0))
                val wave = 0.58 * sin(2 * PI * freq * t) +
                    0.30 * sin(2 * PI * freq * 2.0 * t) * warmth +
                    0.16 * sin(2 * PI * freq * 3.0 * t) * warmth +
                    0.06 * sin(2 * PI * freq * 4.0 * t)
                wave * brassAttack * release * 0.56
            }
            MidiInstrument.ROYAL_TRUMPET -> {
                val punchAttack = (t / 0.028).coerceIn(0.0, 1.0)
                val vib = sin(2 * PI * 5.5 * t) * 0.0035
                val fBrass = freq * (1.0 + vib)
                val wave = 0.44 * sin(2 * PI * fBrass * t) +
                    0.30 * sin(2 * PI * fBrass * 2.0 * t) +
                    0.20 * sin(2 * PI * fBrass * 3.0 * t) +
                    0.12 * sin(2 * PI * fBrass * 4.0 * t) +
                    0.06 * sin(2 * PI * fBrass * 5.0 * t)
                wave * punchAttack * release * 0.52
            }
            MidiInstrument.CLASSICAL_NYLON_GUITAR -> {
                val pluckAttack = (t / 0.010).coerceIn(0.0, 1.0)
                val decay = exp(-3.6 * t)
                val wave = 0.72 * sin(2 * PI * freq * t) +
                    0.22 * sin(2 * PI * freq * 2.0 * t) * exp(-2.8 * t) +
                    0.08 * sin(2 * PI * freq * 3.0 * t) * exp(-5.2 * t) +
                    (if (hasHarmony) 0.30 * sin(2 * PI * freq2 * t) else 0.0)
                wave * pluckAttack * decay * release * 0.68
            }
            MidiInstrument.ACOUSTIC_BASS -> {
                val pluckAttack = (t / 0.014).coerceIn(0.0, 1.0)
                val decay = exp(-2.6 * t)
                val fLow = if (freq > 180.0) freq * 0.5 else freq
                val wave = 0.78 * sin(2 * PI * fLow * t) +
                    0.24 * sin(2 * PI * fLow * 2.0 * t) * exp(-3.0 * t) +
                    0.08 * sin(2 * PI * fLow * 3.0 * t) * exp(-5.0 * t)
                wave * pluckAttack * decay * release * 0.72
            }
            MidiInstrument.CELESTA_MUSIC_BOX -> {
                val crystalAttack = (t / 0.006).coerceIn(0.0, 1.0)
                val decay = exp(-4.4 * t)
                val fHigh = freq * 2.0
                val wave = 0.68 * sin(2 * PI * fHigh * t) +
                    0.24 * sin(2 * PI * fHigh * 2.0 * t) * exp(-3.5 * t) +
                    0.12 * sin(2 * PI * fHigh * 3.01 * t) * exp(-6.0 * t)
                wave * crystalAttack * decay * release * 0.58
            }
            MidiInstrument.TIMPANI_PERCUSSION -> {
                val hitAttack = (t / 0.005).coerceIn(0.0, 1.0)
                val pitchDrop = 1.0 + 0.14 * exp(-24.0 * t)
                val fDrum = (if (freq > 200.0) freq * 0.25 else freq * 0.5) * pitchDrop
                val decay = exp(-5.2 * t)
                val wave = 0.76 * sin(2 * PI * fDrum * t) +
                    0.28 * sin(2 * PI * fDrum * 1.50 * t) * exp(-6.5 * t) +
                    0.14 * sin(2 * PI * fDrum * 1.98 * t) * exp(-9.0 * t)
                wave * hitAttack * decay * release * 0.78
            }
        }
    }

    private fun synthesizeNote(
        midiNote: Int,
        harmonyNote: Int,
        durationSec: Double,
        instrument: MidiInstrument
    ): ShortArray {
        val numSamples = (SAMPLE_RATE * durationSec).toInt().coerceAtLeast(256)
        val out = ShortArray(numSamples)
        if (midiNote <= 0) return out

        val freq = midiToFrequency(midiNote)
        val freq2 = if (harmonyNote > 0) midiToFrequency(harmonyNote) else freq * 0.5
        val hasHarmony = harmonyNote > 0

        for (i in 0 until numSamples) {
            val t = i.toDouble() / SAMPLE_RATE
            val progress = i.toDouble() / numSamples
            val sample = synthesizeVoiceSample(t, progress, freq, freq2, hasHarmony, instrument)
            val softClip = tanh(sample * 1.15)
            out[i] = (softClip * Short.MAX_VALUE * 0.82).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return out
    }
}

enum class GameSfxType {
    JUMP,
    FOOTSTEP,
    COLLECT_ROSE,
    NPC_TALK,
    BLESSING_CHIME,
    DASH_WHOOSH,
    WATER_SPLASH,
    GENTLE_BUMP,
    VICTORY_FANFARE,
    AMBIENT_BIRD,
    AMBIENT_BELL
}

/**
 * Lightweight procedural character & environment sound effects engine for all Sacred Light games.
 * Runs off-UI thread using single-shot AudioTrack bursts so gameplay stays silky 60fps.
 */
object GameSoundEffectsEngine {
    private const val SAMPLE_RATE = 22050
    private val executor = Executors.newFixedThreadPool(2)
    @Volatile
    var enabled: Boolean = true
    @Volatile
    private var lastFootstepMs: Long = 0L

    fun play(type: GameSfxType) {
        if (!enabled) return
        val now = System.currentTimeMillis()
        if (type == GameSfxType.FOOTSTEP) {
            if (now - lastFootstepMs < 190L) return
            lastFootstepMs = now
        }
        executor.execute {
            runCatching {
                val pcm = buildSfxPcm(type)
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes((pcm.size * 2).coerceAtLeast(2048))
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, pcm.size)
                track.play()
                val ms = ((pcm.size.toDouble() / SAMPLE_RATE) * 1000.0).toLong() + 40L
                Thread.sleep(ms.coerceIn(50L, 1200L))
                track.stop()
                track.release()
            }
        }
    }

    private fun buildSfxPcm(type: GameSfxType): ShortArray {
        val durationSec = when (type) {
            GameSfxType.FOOTSTEP -> 0.055
            GameSfxType.JUMP -> 0.14
            GameSfxType.COLLECT_ROSE -> 0.24
            GameSfxType.NPC_TALK -> 0.12
            GameSfxType.BLESSING_CHIME -> 0.36
            GameSfxType.DASH_WHOOSH -> 0.16
            GameSfxType.WATER_SPLASH -> 0.22
            GameSfxType.GENTLE_BUMP -> 0.14
            GameSfxType.VICTORY_FANFARE -> 0.56
            GameSfxType.AMBIENT_BIRD -> 0.26
            GameSfxType.AMBIENT_BELL -> 0.48
        }
        val n = (SAMPLE_RATE * durationSec).toInt().coerceAtLeast(256)
        val out = ShortArray(n)
        var phase = 0.0

        for (i in 0 until n) {
            val t = i.toDouble() / SAMPLE_RATE
            val p = i.toDouble() / n
            val env = ((t / 0.008).coerceIn(0.0, 1.0)) * ((1.0 - p).coerceIn(0.0, 1.0))

            val sample = when (type) {
                GameSfxType.JUMP -> {
                    val f = 310.0 + 420.0 * p
                    phase += 2 * PI * f / SAMPLE_RATE
                    sin(phase) * env * 0.45
                }
                GameSfxType.FOOTSTEP -> {
                    val f = 145.0 - 55.0 * p
                    phase += 2 * PI * f / SAMPLE_RATE
                    sin(phase) * exp(-28.0 * t) * 0.32
                }
                GameSfxType.COLLECT_ROSE -> {
                    val f = if (p < 0.5) 659.25 else 987.77
                    sin(2 * PI * f * t) * exp(-6.0 * t) * 0.52 + 0.2 * sin(2 * PI * f * 2.0 * t) * exp(-9.0 * t)
                }
                GameSfxType.NPC_TALK -> {
                    val f = 440.0 + 90.0 * sin(2 * PI * 14.0 * t)
                    sin(2 * PI * f * t) * env * 0.34
                }
                GameSfxType.BLESSING_CHIME -> {
                    val s1 = sin(2 * PI * 523.25 * t) * exp(-4.5 * t)
                    val s2 = sin(2 * PI * 659.25 * t) * exp(-4.0 * t)
                    val s3 = sin(2 * PI * 783.99 * t) * exp(-3.5 * t)
                    (s1 + s2 + s3) * 0.26
                }
                GameSfxType.DASH_WHOOSH -> {
                    val f = 520.0 - 300.0 * p
                    phase += 2 * PI * f / SAMPLE_RATE
                    sin(phase) * env * 0.38
                }
                GameSfxType.WATER_SPLASH -> {
                    val f = 260.0 + 380.0 * sin(2 * PI * 18.0 * t) * (1.0 - p)
                    phase += 2 * PI * f / SAMPLE_RATE
                    sin(phase) * exp(-7.5 * t) * 0.40
                }
                GameSfxType.GENTLE_BUMP -> {
                    val f = 180.0 - 90.0 * p
                    phase += 2 * PI * f / SAMPLE_RATE
                    sin(phase) * exp(-14.0 * t) * 0.48
                }
                GameSfxType.VICTORY_FANFARE -> {
                    val f = when {
                        p < 0.25 -> 523.25
                        p < 0.50 -> 659.25
                        p < 0.75 -> 783.99
                        else -> 1046.50
                    }
                    (0.65 * sin(2 * PI * f * t) + 0.25 * sin(2 * PI * f * 2.0 * t)) * env * 0.50
                }
                GameSfxType.AMBIENT_BIRD -> {
                    val chirp = 1650.0 + 620.0 * sin(2 * PI * 11.0 * t)
                    phase += 2 * PI * chirp / SAMPLE_RATE
                    sin(phase) * exp(-6.5 * t) * 0.24
                }
                GameSfxType.AMBIENT_BELL -> {
                    (0.6 * sin(2 * PI * 440.0 * t) + 0.3 * sin(2 * PI * 880.0 * t)) * exp(-4.2 * t) * 0.28
                }
            }
            out[i] = (sample * Short.MAX_VALUE * 0.80).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return out
    }
}
