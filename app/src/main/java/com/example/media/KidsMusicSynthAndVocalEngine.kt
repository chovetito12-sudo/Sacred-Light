package com.example.media

import android.annotation.SuppressLint
import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.AudioTrack
import android.media.MediaRecorder
import androidx.annotation.DrawableRes
import com.example.data.kids.V34KidsContentLoader
import com.example.data.offline.OfflineMidiAndTablatureData
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.tanh
import kotlin.random.Random

enum class KidsStudioInstrument(
    val labelEn: String,
    val labelEs: String,
    val emoji: String
) {
    PIANO_MULTI("Piano", "Piano", "🎹"),
    XYLOPHONE("Xylophone", "Xilófono", "🌈"),
    GUITAR_STRUM("Guitar", "Guitarra", "🎸"),
    CONCERT_HARP("Harp", "Arpa", "🪉"),
    SLIDING_TROMBONE("Trombone", "Trombón", "🎺"),
    VALVE_TRUMPET("Trumpet", "Trompeta", "📯"),
    DRUM_KIT("Drum Kit", "Batería", "🥁")
}

enum class KidsPianoVoiceType(val labelEn: String, val labelEs: String) {
    GRAND("Grand Piano", "Piano de Cola"),
    ELECTRIC("Electric Piano", "Piano Eléctrico"),
    PIPE_ORGAN("Cathedral Organ", "Órgano Catedral"),
    MUSIC_BOX("Music Box", "Caja Musical")
}

data class KidsFxRackState(
    val chorus: Boolean = false,
    val reverb: Boolean = true,
    val transposeSemitones: Int = 0,
    val distortWarmth: Boolean = false,
    val delayEcho: Boolean = false,
    val velocity: Float = 0.85f,
    val speedMultiplier: Float = 1.0f,
    val metronomeOn: Boolean = false,
    val bpm: Int = 104
)

data class KidsStudioPresetSong(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val sourceLabelEn: String,
    val sourceLabelEs: String,
    val isSingAlong: Boolean,
    val keySignature: String,
    val bpm: Int,
    val chordsLine: String,
    val guitarTab: String,
    val lyricsEn: String,
    val lyricsEs: String,
    val notes: List<Int>,
    val beats: List<Float>,
    val stepLyricsEn: List<String> = emptyList(),
    val stepLyricsEs: List<String> = emptyList(),
    @DrawableRes val artworkRes: Int? = null
)

data class RecordedNoteHit(
    val offsetMs: Long,
    val midiNote: Int,
    val isDrum: Boolean,
    val instrument: KidsStudioInstrument,
    val pianoType: KidsPianoVoiceType
)

/**
 * Loads all 96 preset songs for the Kids Music Studio:
 * - 28 Complete Kids Sing-Along Songs (with lyrics, tabs, bouncing-ball syllables & artwork)
 * - 68 Offline Sacred MIDI Masterworks (with chords, 6-string guitar tabs & full note arrays)
 */
object KidsMusicPresetCatalog {
    fun loadAll96PresetSongs(context: Context): List<KidsStudioPresetSong> {
        val singAlongs = V34KidsContentLoader.loadAllSingAlongSongs28(context).map { s ->
            KidsStudioPresetSong(
                id = "sa_${s.id}",
                titleEn = s.titleEn,
                titleEs = s.titleEs,
                sourceLabelEn = "Kids Sing-Along • ${s.categoryEn}",
                sourceLabelEs = "Canto Infantil • ${s.categoryEs}",
                isSingAlong = true,
                keySignature = s.keySignature,
                bpm = s.bpm,
                chordsLine = s.steps.mapNotNull { it.chord.takeIf { c -> c.isNotBlank() } }.distinct().joinToString(" - ").ifBlank { s.keySignature },
                guitarTab = s.guitarTab,
                lyricsEn = s.fullLyricsEn,
                lyricsEs = s.fullLyricsEs,
                notes = s.steps.map { it.midiNote },
                beats = s.steps.map { it.beats },
                stepLyricsEn = s.steps.map { it.lyricEn },
                stepLyricsEs = s.steps.map { it.lyricEs },
                artworkRes = s.artworkRes
            )
        }
        val midis = OfflineMidiAndTablatureData.sacredMidiLibrary.map { m ->
            KidsStudioPresetSong(
                id = "midi_${m.id}",
                titleEn = m.titleEn,
                titleEs = m.titleEs,
                sourceLabelEn = "Sacred MIDI • ${m.composerEra}",
                sourceLabelEs = "MIDI Sagrado • ${m.composerEra}",
                isSingAlong = false,
                keySignature = m.keySignature,
                bpm = m.bpm,
                chordsLine = m.chordsLine,
                guitarTab = m.guitarTab,
                lyricsEn = "Instrumental Sacred MIDI (${m.categoryEn}) — ${m.pianoNotes}",
                lyricsEs = "MIDI Sagrado Instrumental (${m.categoryEs}) — ${m.pianoNotes}",
                notes = m.midiNotes.toList(),
                beats = m.noteBeats.toList(),
                artworkRes = null
            )
        }
        return singAlongs + midis
    }
}

/**
 * Real-time low-latency offline PCM synthesizer + FX rack + simultaneous Mic & Instrument recorder
 * for Sacred Light's Interactive Kids Music Studio (v36.0).
 */
class KidsMusicAudioEngine {
    private val sampleRate = 22050
    private val synthPool = Executors.newFixedThreadPool(4)
    private val isRecording = AtomicBoolean(false)
    private val isPlayingBackTake = AtomicBoolean(false)
    private val recordedNotes = CopyOnWriteArrayList<RecordedNoteHit>()

    @Volatile
    private var recordingStartMs: Long = 0L

    @Volatile
    private var recordingDurationMs: Long = 0L

    @Volatile
    private var lastMicFile: File? = null

    @Volatile
    private var activeMicRecord: AudioRecord? = null

    fun hasRecordedTake(): Boolean {
        val micLen = lastMicFile?.takeIf { it.exists() }?.length() ?: 0L
        return recordedNotes.isNotEmpty() || micLen > 0L
    }

    fun recordedNotesCount(): Int = recordedNotes.size

    fun recordedDurationSeconds(): Float = (recordingDurationMs / 1000f).coerceAtLeast(0f)

    fun clearRecording() {
        stopRecording()
        stopPlaybackTake()
        recordedNotes.clear()
        recordingDurationMs = 0L
        runCatching { lastMicFile?.delete() }
        lastMicFile = null
    }

    fun playNote(
        midiNote: Int,
        instrument: KidsStudioInstrument,
        pianoType: KidsPianoVoiceType,
        fx: KidsFxRackState,
        durationMs: Int = 460,
        glissandoTargetMidi: Int? = null,
        recordIfActive: Boolean = true
    ) {
        if (recordIfActive && isRecording.get()) {
            recordedNotes.add(
                RecordedNoteHit(
                    offsetMs = (System.currentTimeMillis() - recordingStartMs).coerceAtLeast(0L),
                    midiNote = midiNote,
                    isDrum = false,
                    instrument = instrument,
                    pianoType = pianoType
                )
            )
        }
        val transposed = (midiNote + fx.transposeSemitones).coerceIn(33, 96)
        val targetTransposed = glissandoTargetMidi?.let { (it + fx.transposeSemitones).coerceIn(33, 96) }
        val effectiveDuration = (durationMs / fx.speedMultiplier.coerceIn(0.5f, 1.8f)).roundToInt().coerceIn(140, 1400)

        synthPool.execute {
            runCatching {
                val pcm = synthesizeNotePcm(
                    midiNote = transposed,
                    targetMidi = targetTransposed,
                    instrument = instrument,
                    pianoType = pianoType,
                    fx = fx,
                    durationMs = effectiveDuration
                )
                playPcmStatic(pcm)
            }
        }
    }

    fun playChordStrum(
        midiNotes: List<Int>,
        instrument: KidsStudioInstrument,
        pianoType: KidsPianoVoiceType,
        fx: KidsFxRackState
    ) {
        synthPool.execute {
            midiNotes.forEachIndexed { idx, n ->
                if (idx > 0) runCatching { Thread.sleep(24L) }
                playNote(
                    midiNote = n,
                    instrument = instrument,
                    pianoType = pianoType,
                    fx = fx,
                    durationMs = 640
                )
            }
        }
    }

    fun playDrumPad(
        padIndex: Int,
        fx: KidsFxRackState,
        recordIfActive: Boolean = true
    ) {
        if (recordIfActive && isRecording.get()) {
            recordedNotes.add(
                RecordedNoteHit(
                    offsetMs = (System.currentTimeMillis() - recordingStartMs).coerceAtLeast(0L),
                    midiNote = padIndex,
                    isDrum = true,
                    instrument = KidsStudioInstrument.DRUM_KIT,
                    pianoType = KidsPianoVoiceType.GRAND
                )
            )
        }
        synthPool.execute {
            runCatching {
                val pcm = synthesizeDrumPcm(padIndex, fx)
                playPcmStatic(pcm)
            }
        }
    }

    fun playMetronomeClick(accent: Boolean) {
        synthPool.execute {
            runCatching {
                val totalSamples = (sampleRate * 0.045f).roundToInt()
                val pcm = ShortArray(totalSamples)
                val freq = if (accent) 1320.0 else 880.0
                for (i in 0 until totalSamples) {
                    val t = i.toDouble() / sampleRate
                    val env = exp(-t * 75.0)
                    val s = sin(2.0 * PI * freq * t) * env * 0.55
                    pcm[i] = (s * Short.MAX_VALUE).roundToInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }
                playPcmStatic(pcm)
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun startRecording(context: Context, withMicrophone: Boolean): Boolean {
        if (isRecording.get()) return true
        stopPlaybackTake()
        recordedNotes.clear()
        recordingStartMs = System.currentTimeMillis()
        recordingDurationMs = 0L
        isRecording.set(true)

        val dir = File(context.applicationContext.filesDir, "kids_recordings").apply { mkdirs() }
        val file = File(dir, "take_latest.pcm")
        runCatching { if (file.exists()) file.delete() }
        lastMicFile = if (withMicrophone) file else null

        if (withMicrophone) {
            val minBuf = AudioRecord.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(2048)

            val recorder = runCatching {
                AudioRecord(
                    MediaRecorder.AudioSource.MIC,
                    sampleRate,
                    AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    minBuf * 2
                )
            }.getOrNull()

            if (recorder != null && recorder.state == AudioRecord.STATE_INITIALIZED) {
                activeMicRecord = recorder
                synthPool.execute {
                    val buf = ByteArray(minBuf)
                    runCatching {
                        recorder.startRecording()
                        FileOutputStream(file).use { fos ->
                            while (isRecording.get()) {
                                val read = recorder.read(buf, 0, buf.size)
                                if (read > 0) {
                                    fos.write(buf, 0, read)
                                }
                            }
                        }
                    }
                    runCatching { recorder.stop() }
                    runCatching { recorder.release() }
                    activeMicRecord = null
                }
            } else {
                runCatching { recorder?.release() }
                lastMicFile = null
            }
        }
        return true
    }

    fun stopRecording() {
        if (!isRecording.compareAndSet(true, false)) return
        recordingDurationMs = (System.currentTimeMillis() - recordingStartMs).coerceAtLeast(400L)
        runCatching { activeMicRecord?.stop() }
    }

    fun stopPlaybackTake() {
        isPlayingBackTake.set(false)
    }

    fun playRecordedTake(
        fx: KidsFxRackState,
        onProgress: (Float) -> Unit,
        onFinished: () -> Unit
    ) {
        if (!hasRecordedTake() || isRecording.get()) {
            onFinished()
            return
        }
        stopPlaybackTake()
        isPlayingBackTake.set(true)
        val notesSnapshot = recordedNotes.sortedBy { it.offsetMs }
        val totalMs = maxOf(
            recordingDurationMs,
            (notesSnapshot.lastOrNull()?.offsetMs ?: 0L) + 600L
        ).coerceAtLeast(600L)
        val micFile = lastMicFile?.takeIf { it.exists() && it.length() > 0L }

        // Thread 1: Mic vocal track playback
        if (micFile != null) {
            synthPool.execute {
                var track: AudioTrack? = null
                runCatching {
                    val minBuf = AudioTrack.getMinBufferSize(
                        sampleRate,
                        AudioFormat.CHANNEL_OUT_MONO,
                        AudioFormat.ENCODING_PCM_16BIT
                    ).coerceAtLeast(2048)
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
                                .setSampleRate(sampleRate)
                                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                                .build()
                        )
                        .setBufferSizeInBytes(minBuf * 2)
                        .setTransferMode(AudioTrack.MODE_STREAM)
                        .build()
                    track?.play()
                    val buf = ByteArray(minBuf)
                    FileInputStream(micFile).use { fis ->
                        while (isPlayingBackTake.get()) {
                            val n = fis.read(buf)
                            if (n <= 0) break
                            track?.write(buf, 0, n)
                        }
                    }
                }
                runCatching { track?.stop() }
                runCatching { track?.release() }
            }
        }

        // Thread 2: Synchronized instrument event timeline
        synthPool.execute {
            val start = System.currentTimeMillis()
            var nextIdx = 0
            while (isPlayingBackTake.get()) {
                val elapsed = System.currentTimeMillis() - start
                while (nextIdx < notesSnapshot.size && notesSnapshot[nextIdx].offsetMs <= elapsed) {
                    val hit = notesSnapshot[nextIdx]
                    if (hit.isDrum) {
                        playDrumPad(hit.midiNote, fx, recordIfActive = false)
                    } else {
                        playNote(
                            midiNote = hit.midiNote,
                            instrument = hit.instrument,
                            pianoType = hit.pianoType,
                            fx = fx,
                            durationMs = 420,
                            recordIfActive = false
                        )
                    }
                    nextIdx++
                }
                val progress = (elapsed.toFloat() / totalMs.toFloat()).coerceIn(0f, 1f)
                onProgress(progress)
                if (elapsed >= totalMs) break
                runCatching { Thread.sleep(16L) }
            }
            isPlayingBackTake.set(false)
            onProgress(1f)
            onFinished()
        }
    }

    fun release() {
        stopRecording()
        stopPlaybackTake()
        runCatching { synthPool.shutdownNow() }
    }

    private fun midiToHz(midi: Int): Double = 440.0 * 2.0.pow((midi - 69) / 12.0)

    private fun synthesizeNotePcm(
        midiNote: Int,
        targetMidi: Int?,
        instrument: KidsStudioInstrument,
        pianoType: KidsPianoVoiceType,
        fx: KidsFxRackState,
        durationMs: Int
    ): ShortArray {
        val extraTailMs = (if (fx.reverb) 240 else 40) + (if (fx.delayEcho) 220 else 0)
        val totalMs = durationMs + extraTailMs
        val totalSamples = ((sampleRate * totalMs) / 1000).coerceAtLeast(1024)
        val drySamples = ((sampleRate * durationMs) / 1000).coerceAtLeast(512)
        val mix = FloatArray(totalSamples)

        val f0 = midiToHz(midiNote)
        val f1 = targetMidi?.let { midiToHz(it) } ?: f0
        var phase1 = 0.0
        var phase2 = 0.0
        var phase3 = 0.0
        var chorusPhase = 0.0

        for (i in 0 until drySamples) {
            val t = i.toDouble() / sampleRate
            val frac = i.toDouble() / drySamples.toDouble()
            val curFreq = f0 + (f1 - f0) * frac
            val dPhase = 2.0 * PI * curFreq / sampleRate
            phase1 += dPhase
            phase2 += dPhase * 2.0
            phase3 += dPhase * 3.0
            chorusPhase += 2.0 * PI * (curFreq * 1.0045) / sampleRate

            val attack = (i / (sampleRate * 0.008)).coerceAtMost(1.0)
            val env = when (instrument) {
                KidsStudioInstrument.PIANO_MULTI -> when (pianoType) {
                    KidsPianoVoiceType.GRAND -> attack * exp(-t * 3.8)
                    KidsPianoVoiceType.ELECTRIC -> attack * exp(-t * 2.6) * (0.9 + 0.1 * sin(2.0 * PI * 5.2 * t))
                    KidsPianoVoiceType.PIPE_ORGAN -> attack * (if (frac > 0.85) (1.0 - (frac - 0.85) / 0.15) else 1.0)
                    KidsPianoVoiceType.MUSIC_BOX -> attack * exp(-t * 6.5)
                }
                KidsStudioInstrument.XYLOPHONE -> attack * exp(-t * 8.2)
                KidsStudioInstrument.GUITAR_STRUM -> attack * exp(-t * 4.4)
                KidsStudioInstrument.CONCERT_HARP -> attack * exp(-t * 3.2)
                KidsStudioInstrument.SLIDING_TROMBONE -> (i / (sampleRate * 0.025)).coerceAtMost(1.0) * (if (frac > 0.84) (1.0 - (frac - 0.84) / 0.16) else 1.0)
                KidsStudioInstrument.VALVE_TRUMPET -> (i / (sampleRate * 0.018)).coerceAtMost(1.0) * (if (frac > 0.84) (1.0 - (frac - 0.84) / 0.16) else 1.0)
                KidsStudioInstrument.DRUM_KIT -> attack * exp(-t * 9.0)
            }

            var raw = when (instrument) {
                KidsStudioInstrument.PIANO_MULTI -> when (pianoType) {
                    KidsPianoVoiceType.GRAND -> 0.62 * sin(phase1) + 0.24 * sin(phase2) + 0.11 * sin(phase3) + 0.05 * sin(phase1 * 4.0)
                    KidsPianoVoiceType.ELECTRIC -> 0.72 * sin(phase1) + 0.22 * sin(phase2) + 0.08 * sin(phase1 * 7.0) * exp(-t * 14.0)
                    KidsPianoVoiceType.PIPE_ORGAN -> 0.45 * sin(phase1) + 0.28 * sin(phase2) + 0.18 * sin(phase3) + 0.14 * sin(phase1 * 0.5)
                    KidsPianoVoiceType.MUSIC_BOX -> 0.65 * sin(phase1) + 0.28 * sin(phase1 * 2.98) + 0.14 * sin(phase1 * 5.4)
                }
                KidsStudioInstrument.XYLOPHONE -> 0.68 * sin(phase1) + 0.26 * sin(phase1 * 3.0) + 0.12 * sin(phase1 * 6.0) * exp(-t * 16.0)
                KidsStudioInstrument.GUITAR_STRUM -> 0.55 * sin(phase1) + 0.28 * sin(phase2) + 0.16 * sin(phase3) + 0.08 * sin(phase1 * 4.0) * exp(-t * 7.0)
                KidsStudioInstrument.CONCERT_HARP -> 0.68 * sin(phase1) + 0.22 * sin(phase2) + 0.08 * sin(phase3)
                KidsStudioInstrument.SLIDING_TROMBONE -> {
                    val brass = 0.50 * sin(phase1) + 0.30 * sin(phase2) + 0.18 * sin(phase3) + 0.12 * sin(phase1 * 4.0)
                    tanh(brass * 1.4) * 0.85
                }
                KidsStudioInstrument.VALVE_TRUMPET -> {
                    val brightBrass = 0.42 * sin(phase1) + 0.32 * sin(phase2) + 0.22 * sin(phase3) + 0.15 * sin(phase1 * 4.0) + 0.09 * sin(phase1 * 5.0)
                    tanh(brightBrass * 1.55) * 0.82
                }
                KidsStudioInstrument.DRUM_KIT -> sin(phase1)
            }

            if (fx.chorus) {
                raw = raw * 0.72 + 0.32 * sin(chorusPhase)
            }
            if (fx.distortWarmth) {
                raw = tanh(raw * 2.4) * 0.88
            }
            mix[i] = (raw * env * fx.velocity.coerceIn(0.25f, 1.0f) * 0.62).toFloat()
        }

        // Apply Delay/Echo tap
        if (fx.delayEcho) {
            val delayOffset = (sampleRate * 0.18f).roundToInt()
            for (i in delayOffset until totalSamples) {
                mix[i] += mix[i - delayOffset] * 0.36f
            }
        }

        // Apply gentle multi-tap Reverb shimmer
        if (fx.reverb) {
            val taps = intArrayOf(617, 1321, 2111)
            val gains = floatArrayOf(0.22f, 0.15f, 0.10f)
            for (tIdx in taps.indices) {
                val off = taps[tIdx]
                val g = gains[tIdx]
                for (i in off until totalSamples) {
                    mix[i] += mix[i - off] * g
                }
            }
        }

        val out = ShortArray(totalSamples)
        for (i in 0 until totalSamples) {
            val clamped = mix[i].coerceIn(-0.96f, 0.96f)
            out[i] = (clamped * Short.MAX_VALUE).roundToInt().toShort()
        }
        return out
    }

    private fun synthesizeDrumPcm(padIndex: Int, fx: KidsFxRackState): ShortArray {
        val durSec = when (padIndex) {
            3, 7 -> 0.55
            0 -> 0.28
            else -> 0.22
        }
        val totalSamples = (sampleRate * durSec).roundToInt()
        val out = ShortArray(totalSamples)
        var phase = 0.0
        val vel = fx.velocity.coerceIn(0.3f, 1.0f)

        for (i in 0 until totalSamples) {
            val t = i.toDouble() / sampleRate
            val noise = Random.nextDouble(-1.0, 1.0)
            var sample = when (padIndex) {
                0 -> { // Kick Drum
                    val f = 145.0 * exp(-t * 22.0) + 46.0
                    phase += 2.0 * PI * f / sampleRate
                    sin(phase) * exp(-t * 9.5) * 0.92
                }
                1 -> { // Snare
                    val tone = sin(2.0 * PI * 195.0 * t) * exp(-t * 24.0)
                    val snap = noise * exp(-t * 18.0)
                    (tone * 0.45 + snap * 0.65)
                }
                2 -> { // Closed Hi-Hat
                    noise * exp(-t * 48.0) * 0.55
                }
                3 -> { // Crash Cymbal
                    val metallic = sin(2.0 * PI * 3200.0 * t) * 0.25 + sin(2.0 * PI * 4700.0 * t) * 0.2
                    (noise * 0.6 + metallic) * exp(-t * 5.2) * 0.55
                }
                4 -> { // High Tom
                    val f = 260.0 * exp(-t * 12.0) + 140.0
                    phase += 2.0 * PI * f / sampleRate
                    sin(phase) * exp(-t * 11.0) * 0.80
                }
                5 -> { // Low Tom
                    val f = 170.0 * exp(-t * 10.0) + 88.0
                    phase += 2.0 * PI * f / sampleRate
                    sin(phase) * exp(-t * 9.5) * 0.82
                }
                6 -> { // Tambourine
                    val jingle = sin(2.0 * PI * 5400.0 * t) * 0.35 + noise * 0.65
                    jingle * exp(-t * 16.0) * 0.55
                }
                else -> { // Sacred Chime Bell
                    (sin(2.0 * PI * 1046.5 * t) * 0.55 +
                        sin(2.0 * PI * 2093.0 * t) * 0.28 +
                        sin(2.0 * PI * 3136.0 * t) * 0.14) * exp(-t * 5.0) * 0.72
                }
            }
            if (fx.distortWarmth) sample = tanh(sample * 1.9)
            val scaled = (sample * vel * 0.85).coerceIn(-0.96, 0.96)
            out[i] = (scaled * Short.MAX_VALUE).roundToInt().toShort()
        }
        return out
    }

    private fun playPcmStatic(pcm: ShortArray) {
        if (pcm.isEmpty()) return
        val byteLen = pcm.size * 2
        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(byteLen)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
        track.write(pcm, 0, pcm.size)
        track.play()
        val sleepMs = ((pcm.size * 1000L) / sampleRate) + 45L
        runCatching { Thread.sleep(sleepMs) }
        runCatching { track.stop() }
        runCatching { track.release() }
    }
}
