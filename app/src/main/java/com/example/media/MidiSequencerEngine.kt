package com.example.media

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.tanh

enum class MidiTrackRole(val labelEn: String, val labelEs: String) {
    MELODY("Lead Melody", "Melodía Principal"),
    HARMONY("Choir & Harmony", "Coro y Armonía"),
    BASS("Cello & Bass", "Violonchelo y Bajo"),
    RHYTHM("Timpani & Bells", "Timbales y Campanas")
}

data class MidiSequencerTrack(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val role: MidiTrackRole,
    val instrument: MidiInstrument,
    val volume: Float = 0.85f,
    val muted: Boolean = false,
    val solo: Boolean = false,
    val steps: List<Int> // Up to 64 steps (4 full 16-step measures): 0 = rest, 36..88 = MIDI pitch
)

data class MidiArrangement(
    val id: String,
    val title: String,
    val bpm: Int = 96,
    val keySignature: String = "C Major",
    val stepCount: Int = 64,
    val tracks: List<MidiSequencerTrack>
) {
    fun toJson(): String {
        val root = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("bpm", bpm)
            .put("keySignature", keySignature)
            .put("stepCount", stepCount)
        val tArr = JSONArray()
        tracks.forEach { t ->
            val sArr = JSONArray()
            t.steps.forEach { sArr.put(it) }
            tArr.put(
                JSONObject()
                    .put("id", t.id)
                    .put("nameEn", t.nameEn)
                    .put("nameEs", t.nameEs)
                    .put("role", t.role.name)
                    .put("instrument", t.instrument.name)
                    .put("volume", t.volume.toDouble())
                    .put("muted", t.muted)
                    .put("solo", t.solo)
                    .put("steps", sArr)
            )
        }
        root.put("tracks", tArr)
        return root.toString()
    }

    companion object {
        fun fromJson(raw: String): MidiArrangement? {
            if (raw.isBlank()) return null
            return runCatching {
                val root = JSONObject(raw)
                val stepCount = root.optInt("stepCount", 64).coerceIn(8, 64)
                val tArr = root.optJSONArray("tracks") ?: return null
                val tracks = mutableListOf<MidiSequencerTrack>()
                for (i in 0 until tArr.length()) {
                    val o = tArr.optJSONObject(i) ?: continue
                    val role = MidiTrackRole.entries.firstOrNull { it.name == o.optString("role") } ?: MidiTrackRole.MELODY
                    val inst = MidiInstrument.entries.firstOrNull { it.name == o.optString("instrument") } ?: MidiInstrument.GRAND_PIANO
                    val sArr = o.optJSONArray("steps")
                    val steps = MutableList(stepCount) { idx ->
                        sArr?.optInt(idx, 0) ?: 0
                    }
                    tracks.add(
                        MidiSequencerTrack(
                            id = o.optString("id", "trk_$i"),
                            nameEn = o.optString("nameEn", role.labelEn),
                            nameEs = o.optString("nameEs", role.labelEs),
                            role = role,
                            instrument = inst,
                            volume = o.optDouble("volume", 0.85).toFloat().coerceIn(0f, 1f),
                            muted = o.optBoolean("muted", false),
                            solo = o.optBoolean("solo", false),
                            steps = steps
                        )
                    )
                }
                if (tracks.isEmpty()) return null
                MidiArrangement(
                    id = root.optString("id", "arr_custom"),
                    title = root.optString("title", "Sacred Arrangement"),
                    bpm = root.optInt("bpm", 96).coerceIn(50, 180),
                    keySignature = root.optString("keySignature", "C Major"),
                    stepCount = stepCount,
                    tracks = tracks
                )
            }.getOrNull()
        }

        /**
         * Auto-arranges a full 4-track orchestral/choral arrangement from any melody step pattern (up to 64 steps).
         */
        fun autoArrangeFromMelody(
            title: String,
            bpm: Int,
            keySignature: String,
            melodySteps: List<Int>,
            melodyInstrument: MidiInstrument = MidiInstrument.SYMPHONY_VIOLIN,
            harmonyInstrument: MidiInstrument = MidiInstrument.ANGELIC_CHOIR_AAH,
            bassInstrument: MidiInstrument = MidiInstrument.WARM_CELLO,
            rhythmInstrument: MidiInstrument = MidiInstrument.TIMPANI_PERCUSSION
        ): MidiArrangement {
            val stepCount = melodySteps.size.coerceIn(8, 64)
            val normMelody = List(stepCount) { i -> melodySteps.getOrElse(i) { 0 } }
            val harmony = List(stepCount) { i ->
                val m = normMelody[i]
                when {
                    m <= 0 -> 0
                    i % 2 == 0 -> (m - 4).coerceAtLeast(48) // Lush third/sixth choral harmony
                    else -> (m - 5).coerceAtLeast(48)
                }
            }
            val bass = List(stepCount) { i ->
                val m = normMelody[i]
                when {
                    i % 4 == 0 && m > 0 -> (m - 24).coerceIn(36, 55)
                    i % 4 == 2 && m > 0 -> (m - 19).coerceIn(38, 57)
                    else -> 0
                }
            }
            val rhythm = List(stepCount) { i ->
                when {
                    i % 8 == 0 -> 48 // Deep timpani downbeat
                    i % 4 == 0 -> 43 // Secondary timpani pulse
                    i % 4 == 2 -> 72 // Light sanctuary bell chime
                    else -> 0
                }
            }
            return MidiArrangement(
                id = "arr_${System.currentTimeMillis()}",
                title = title,
                bpm = bpm.coerceIn(50, 180),
                keySignature = keySignature,
                stepCount = stepCount,
                tracks = listOf(
                    MidiSequencerTrack("trk_melody", "Lead Melody", "Melodía Principal", MidiTrackRole.MELODY, melodyInstrument, 0.92f, false, false, normMelody),
                    MidiSequencerTrack("trk_harmony", "Choir & Harmony", "Coro y Armonía", MidiTrackRole.HARMONY, harmonyInstrument, 0.78f, false, false, harmony),
                    MidiSequencerTrack("trk_bass", "Cello & Bass", "Violonchelo y Bajo", MidiTrackRole.BASS, bassInstrument, 0.82f, false, false, bass),
                    MidiSequencerTrack("trk_rhythm", "Timpani & Chimes", "Timbales y Campanas", MidiTrackRole.RHYTHM, rhythmInstrument, 0.66f, false, false, rhythm)
                )
            )
        }

        val masterpiecePresets: List<MidiArrangement> = listOf(
            // 1. Beethoven: Ode to Joy — Complete 64-step (4 full measures: A, A', Bridge B, Grand Finale A')
            MidiArrangement(
                id = "preset_symphony_ode_joy",
                title = "Ode to Joy — Full Symphony Orchestra",
                bpm = 112,
                keySignature = "C Major",
                stepCount = 64,
                tracks = listOf(
                    MidiSequencerTrack(
                        "trk_melody", "Symphony Violins", "Violines Sinfónicos", MidiTrackRole.MELODY, MidiInstrument.SYMPHONY_VIOLIN, 0.95f, false, false,
                        listOf(
                            // M1 (Phrase A)
                            64, 64, 65, 67, 67, 65, 64, 62, 60, 60, 62, 64, 64, 62, 62, 0,
                            // M2 (Phrase A' Resolved)
                            64, 64, 65, 67, 67, 65, 64, 62, 60, 60, 62, 64, 62, 60, 60, 0,
                            // M3 (Bridge B)
                            62, 62, 64, 60, 62, 64, 65, 64, 60, 62, 64, 65, 64, 62, 60, 62,
                            // M4 (Grand Finale A' + Amen)
                            64, 64, 65, 67, 67, 65, 64, 62, 60, 60, 62, 64, 62, 60, 60, 72
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_harmony", "Angelic Choir", "Coro Angelical", MidiTrackRole.HARMONY, MidiInstrument.ANGELIC_CHOIR_AAH, 0.82f, false, false,
                        listOf(
                            60, 60, 62, 64, 64, 62, 60, 59, 55, 55, 59, 60, 60, 59, 59, 0,
                            60, 60, 62, 64, 64, 62, 60, 59, 55, 55, 59, 60, 59, 55, 55, 0,
                            59, 59, 60, 55, 59, 60, 62, 60, 55, 59, 60, 62, 60, 59, 55, 59,
                            60, 60, 62, 64, 64, 62, 60, 59, 55, 55, 59, 60, 59, 55, 60, 64
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_bass", "Orchestral Cello", "Violonchelo", MidiTrackRole.BASS, MidiInstrument.WARM_CELLO, 0.85f, false, false,
                        listOf(
                            48, 0, 43, 0, 48, 0, 43, 0, 48, 0, 41, 0, 48, 0, 43, 43,
                            48, 0, 43, 0, 48, 0, 43, 0, 48, 0, 41, 0, 43, 0, 48, 0,
                            43, 0, 48, 0, 43, 0, 48, 0, 41, 0, 43, 0, 45, 0, 43, 43,
                            48, 0, 43, 0, 48, 0, 43, 0, 48, 0, 41, 0, 43, 43, 48, 48
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_rhythm", "Symphonic Timpani", "Timbales Sinfónicos", MidiTrackRole.RHYTHM, MidiInstrument.TIMPANI_PERCUSSION, 0.70f, false, false,
                        listOf(
                            48, 0, 0, 0, 43, 0, 0, 0, 48, 0, 0, 0, 43, 0, 48, 0,
                            48, 0, 0, 0, 43, 0, 0, 0, 48, 0, 43, 0, 48, 0, 48, 0,
                            43, 0, 0, 0, 48, 0, 0, 0, 43, 0, 0, 0, 43, 0, 43, 0,
                            48, 0, 43, 0, 48, 0, 43, 0, 48, 0, 43, 0, 43, 48, 48, 48
                        )
                    )
                )
            ),
            // 2. Schubert: Ave Maria — Complete 64-step (4 full measures: Prelude, Arch 1, Soaring Arch 2, Prayer Coda)
            MidiArrangement(
                id = "preset_ave_maria_cathedral",
                title = "Ave Maria — Harp, Choir & Cello",
                bpm = 74,
                keySignature = "C Major",
                stepCount = 64,
                tracks = listOf(
                    MidiSequencerTrack(
                        "trk_melody", "Angelic Choir", "Coro Angelical", MidiTrackRole.MELODY, MidiInstrument.ANGELIC_CHOIR_AAH, 0.94f, false, false,
                        listOf(
                            // M1 (Ave Maria Gratia Plena)
                            72, 72, 71, 72, 74, 72, 72, 0, 74, 74, 72, 71, 69, 67, 67, 0,
                            // M2 (Dominus Tecum)
                            72, 74, 76, 74, 72, 71, 69, 67, 69, 71, 72, 74, 72, 71, 72, 0,
                            // M3 (Sancta Maria Climactic Arch)
                            76, 76, 74, 72, 74, 76, 74, 0, 74, 72, 71, 69, 71, 72, 69, 0,
                            // M4 (Ora Pro Nobis Amen)
                            72, 71, 69, 67, 69, 71, 72, 74, 72, 71, 69, 67, 72, 72, 72, 0
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_harmony", "Celestial Harp", "Arpa Celestial", MidiTrackRole.HARMONY, MidiInstrument.CELESTIAL_HARP, 0.84f, false, false,
                        listOf(
                            60, 64, 67, 72, 60, 64, 67, 72, 59, 62, 67, 71, 59, 62, 67, 71,
                            60, 64, 67, 72, 57, 60, 64, 69, 57, 62, 65, 69, 59, 62, 67, 71,
                            60, 64, 67, 72, 59, 62, 67, 71, 57, 60, 64, 69, 57, 62, 65, 69,
                            60, 64, 67, 72, 57, 60, 65, 69, 59, 62, 67, 71, 60, 64, 67, 72
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_bass", "Warm Cello", "Violonchelo", MidiTrackRole.BASS, MidiInstrument.WARM_CELLO, 0.82f, false, false,
                        listOf(
                            48, 0, 0, 0, 48, 0, 0, 0, 43, 0, 0, 0, 43, 0, 0, 0,
                            48, 0, 0, 0, 45, 0, 0, 0, 41, 0, 0, 0, 43, 0, 0, 0,
                            48, 0, 0, 0, 43, 0, 0, 0, 45, 0, 0, 0, 41, 0, 0, 0,
                            48, 0, 45, 0, 41, 0, 43, 0, 43, 0, 43, 0, 48, 0, 48, 0
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_rhythm", "Heavenly Celesta", "Celesta Celestial", MidiTrackRole.RHYTHM, MidiInstrument.CELESTA_MUSIC_BOX, 0.56f, false, false,
                        listOf(
                            72, 0, 0, 67, 0, 0, 72, 0, 74, 0, 0, 67, 0, 0, 71, 0,
                            72, 0, 0, 69, 0, 0, 69, 0, 72, 0, 0, 71, 0, 0, 72, 0,
                            76, 0, 0, 72, 0, 0, 74, 0, 72, 0, 0, 69, 0, 0, 69, 0,
                            72, 0, 69, 0, 65, 0, 67, 0, 71, 0, 67, 0, 72, 0, 72, 0
                        )
                    )
                )
            ),
            // 3. Handel: Hallelujah Brass & Organ Fanfare — Complete 64-step (4 full jubilant measures)
            MidiArrangement(
                id = "preset_handel_fanfare",
                title = "Hallelujah Brass & Organ Fanfare",
                bpm = 116,
                keySignature = "D Major",
                stepCount = 64,
                tracks = listOf(
                    MidiSequencerTrack(
                        "trk_melody", "Royal Trumpet", "Trompeta Real", MidiTrackRole.MELODY, MidiInstrument.ROYAL_TRUMPET, 0.90f, false, false,
                        listOf(
                            // M1 (Hallelujah Opening)
                            74, 0, 69, 71, 69, 0, 0, 0, 74, 0, 69, 71, 69, 0, 74, 76,
                            // M2 (For the Lord God Omnipotent Reigneth)
                            74, 74, 73, 71, 69, 0, 71, 73, 74, 74, 73, 71, 69, 0, 69, 71,
                            // M3 (King of Kings & Lord of Lords)
                            74, 74, 74, 76, 78, 76, 74, 73, 74, 76, 78, 76, 74, 73, 71, 69,
                            // M4 (Final Hallelujah Grand Cadence)
                            74, 0, 69, 71, 69, 0, 74, 76, 78, 76, 74, 73, 74, 0, 74, 74
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_harmony", "Cathedral Organ", "Órgano Catedralicio", MidiTrackRole.HARMONY, MidiInstrument.PIPE_ORGAN, 0.84f, false, false,
                        listOf(
                            66, 66, 62, 67, 66, 0, 66, 0, 66, 66, 62, 67, 66, 0, 69, 71,
                            69, 69, 67, 66, 64, 0, 66, 67, 69, 69, 67, 66, 64, 0, 64, 66,
                            69, 69, 69, 71, 74, 71, 69, 67, 69, 71, 74, 71, 69, 67, 66, 64,
                            66, 66, 62, 67, 66, 0, 69, 71, 74, 71, 69, 67, 66, 0, 66, 66
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_bass", "French Horn & Bass", "Corno y Bajo", MidiTrackRole.BASS, MidiInstrument.FRENCH_HORN, 0.80f, false, false,
                        listOf(
                            50, 0, 50, 0, 50, 0, 57, 0, 50, 0, 50, 0, 50, 0, 57, 50,
                            50, 0, 55, 0, 57, 0, 50, 0, 50, 0, 55, 0, 57, 0, 57, 0,
                            50, 0, 50, 0, 55, 0, 57, 0, 50, 0, 55, 0, 57, 0, 57, 50,
                            50, 0, 55, 0, 57, 0, 50, 0, 55, 0, 57, 57, 50, 0, 50, 50
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_rhythm", "Symphonic Timpani", "Timbales", MidiTrackRole.RHYTHM, MidiInstrument.TIMPANI_PERCUSSION, 0.72f, false, false,
                        listOf(
                            50, 0, 45, 0, 50, 0, 0, 0, 50, 0, 45, 0, 50, 0, 50, 45,
                            50, 0, 45, 0, 50, 0, 45, 0, 50, 0, 45, 0, 45, 0, 50, 0,
                            50, 0, 50, 0, 45, 0, 50, 0, 50, 0, 45, 0, 45, 0, 50, 45,
                            50, 0, 45, 0, 50, 0, 45, 0, 50, 45, 50, 45, 50, 0, 50, 50
                        )
                    )
                )
            ),
            // 4. Tepeyac Rose Guitar & Strings — Complete 64-step (4 full Marian serenade measures)
            MidiArrangement(
                id = "preset_tepeyac_serenade",
                title = "Tepeyac Rose Guitar & Strings",
                bpm = 98,
                keySignature = "G Major",
                stepCount = 64,
                tracks = listOf(
                    MidiSequencerTrack(
                        "trk_melody", "Sacred Flute", "Flauta Dulce", MidiTrackRole.MELODY, MidiInstrument.WOODWIND_FLUTE, 0.92f, false, false,
                        listOf(
                            // M1 (Verse 1)
                            67, 71, 74, 76, 74, 71, 69, 67, 69, 71, 74, 79, 76, 74, 71, 67,
                            // M2 (Verse 1 Answer)
                            71, 74, 76, 79, 76, 74, 71, 69, 67, 69, 71, 74, 71, 69, 67, 0,
                            // M3 (Tepeyac Chorus Soar)
                            74, 76, 79, 79, 76, 74, 71, 74, 76, 79, 76, 74, 71, 69, 67, 69,
                            // M4 (Roses Finale & Resolution)
                            67, 71, 74, 76, 74, 71, 69, 67, 71, 74, 76, 74, 71, 69, 67, 67
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_harmony", "Nylon Guitar", "Guitarra de Nylon", MidiTrackRole.HARMONY, MidiInstrument.CLASSICAL_NYLON_GUITAR, 0.86f, false, false,
                        listOf(
                            62, 67, 71, 67, 62, 67, 71, 67, 60, 64, 67, 64, 62, 66, 69, 66,
                            62, 67, 71, 67, 60, 64, 67, 64, 62, 66, 69, 66, 62, 67, 71, 67,
                            60, 64, 67, 72, 62, 67, 71, 67, 60, 64, 67, 72, 62, 66, 69, 66,
                            62, 67, 71, 67, 60, 64, 67, 64, 62, 66, 69, 66, 62, 67, 71, 67
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_bass", "Acoustic Bass", "Contrabajo", MidiTrackRole.BASS, MidiInstrument.ACOUSTIC_BASS, 0.84f, false, false,
                        listOf(
                            43, 0, 50, 0, 43, 0, 50, 0, 48, 0, 50, 0, 43, 0, 50, 43,
                            43, 0, 50, 0, 48, 0, 48, 0, 50, 0, 50, 0, 43, 0, 50, 0,
                            48, 0, 48, 0, 43, 0, 50, 0, 48, 0, 48, 0, 50, 0, 50, 50,
                            43, 0, 50, 0, 48, 0, 50, 0, 43, 0, 50, 0, 43, 0, 43, 43
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_rhythm", "Mandolin Tremolo", "Mandolina", MidiTrackRole.RHYTHM, MidiInstrument.MANDOLIN_LUTE, 0.64f, false, false,
                        listOf(
                            0, 74, 0, 71, 0, 74, 0, 71, 0, 72, 0, 74, 0, 71, 0, 67,
                            0, 74, 0, 71, 0, 72, 0, 76, 0, 74, 0, 71, 0, 67, 0, 0,
                            0, 76, 0, 72, 0, 74, 0, 71, 0, 76, 0, 72, 0, 74, 0, 69,
                            0, 74, 0, 71, 0, 72, 0, 74, 0, 71, 0, 69, 0, 67, 71, 67
                        )
                    )
                )
            ),
            // 5. Amazing Grace — Complete 64-step (4 full measures: complete verse + soaring chorus reprise + Amen)
            MidiArrangement(
                id = "preset_amazing_grace_choir",
                title = "Amazing Grace — Piano, Violin & Choir",
                bpm = 82,
                keySignature = "G Major",
                stepCount = 64,
                tracks = listOf(
                    MidiSequencerTrack(
                        "trk_melody", "Symphony Violin", "Violín Sinfónico", MidiTrackRole.MELODY, MidiInstrument.SYMPHONY_VIOLIN, 0.94f, false, false,
                        listOf(
                            // M1 (Amazing Grace how sweet the sound)
                            62, 67, 71, 67, 71, 69, 67, 64, 62, 62, 67, 71, 67, 71, 69, 74,
                            // M2 (I once was lost but now am found)
                            71, 74, 71, 74, 71, 67, 62, 64, 67, 67, 64, 62, 62, 67, 71, 67,
                            // M3 (Twas Grace that taught my heart to fear)
                            74, 71, 74, 76, 74, 71, 69, 67, 69, 71, 74, 71, 69, 67, 64, 62,
                            // M4 (How precious did that grace appear + Amen)
                            62, 67, 71, 67, 71, 69, 67, 64, 67, 71, 69, 67, 67, 64, 67, 67
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_harmony", "Grand Piano", "Piano Clásico", MidiTrackRole.HARMONY, MidiInstrument.GRAND_PIANO, 0.84f, false, false,
                        listOf(
                            59, 62, 67, 62, 67, 66, 62, 60, 59, 59, 62, 67, 62, 67, 66, 69,
                            67, 71, 67, 71, 67, 62, 59, 60, 62, 62, 60, 59, 59, 62, 67, 62,
                            71, 67, 71, 72, 71, 67, 66, 62, 66, 67, 71, 67, 66, 62, 60, 59,
                            59, 62, 67, 62, 67, 66, 62, 60, 62, 67, 66, 62, 62, 60, 62, 62
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_bass", "Orchestral Cello", "Violonchelo", MidiTrackRole.BASS, MidiInstrument.WARM_CELLO, 0.84f, false, false,
                        listOf(
                            43, 0, 47, 0, 43, 0, 48, 0, 43, 0, 47, 0, 43, 0, 50, 0,
                            43, 0, 43, 0, 48, 0, 43, 0, 48, 0, 50, 0, 43, 0, 43, 0,
                            43, 0, 48, 0, 43, 0, 50, 0, 47, 0, 43, 0, 50, 0, 48, 0,
                            43, 0, 48, 0, 43, 0, 50, 0, 48, 0, 50, 0, 48, 0, 43, 43
                        )
                    ),
                    MidiSequencerTrack(
                        "trk_rhythm", "Sanctuary Bells", "Campanas", MidiTrackRole.RHYTHM, MidiInstrument.BELL_CARILLON, 0.56f, false, false,
                        listOf(
                            74, 0, 0, 0, 71, 0, 0, 0, 67, 0, 0, 0, 74, 0, 0, 0,
                            74, 0, 0, 0, 71, 0, 0, 0, 72, 0, 0, 0, 67, 0, 0, 0,
                            74, 0, 0, 0, 76, 0, 0, 0, 74, 0, 0, 0, 71, 0, 0, 0,
                            74, 0, 0, 0, 71, 0, 0, 0, 72, 0, 74, 0, 67, 0, 67, 0
                        )
                    )
                )
            )
        )
    }
}

data class MidiSequencerPlaybackState(
    val isPlaying: Boolean = false,
    val currentStep: Int = -1,
    val totalSteps: Int = 64,
    val bpm: Int = 96,
    val looping: Boolean = true
)

/**
 * Real-time polyphonic 4-track MIDI Sequencer & Orchestral Arranger audio engine.
 * Mixes up to 4 simultaneous instruments with per-track volume, mute, solo, live step playhead,
 * and warm cathedral acoustics 100% offline.
 */
object MidiSequencerEngine {
    private const val SAMPLE_RATE = 22050

    private val _state = MutableStateFlow(MidiSequencerPlaybackState())
    val state: StateFlow<MidiSequencerPlaybackState> = _state.asStateFlow()

    private val running = AtomicBoolean(false)
    private val sessionCounter = AtomicInteger(0)

    @Volatile
    private var liveArrangement: MidiArrangement = MidiArrangement.masterpiecePresets.first()

    @Volatile
    private var liveLooping: Boolean = true

    @Volatile
    private var workerThread: Thread? = null

    fun updateLiveArrangement(arrangement: MidiArrangement) {
        liveArrangement = arrangement
        _state.value = _state.value.copy(
            bpm = arrangement.bpm,
            totalSteps = arrangement.stepCount
        )
    }

    fun setLooping(loop: Boolean) {
        liveLooping = loop
        _state.value = _state.value.copy(looping = loop)
    }

    fun stop() {
        sessionCounter.incrementAndGet()
        running.set(false)
        workerThread?.interrupt()
        workerThread = null
        _state.value = _state.value.copy(isPlaying = false, currentStep = -1)
    }

    fun play(arrangement: MidiArrangement, loop: Boolean = liveLooping) {
        stop()
        SacredMusicEngine.stop()
        MidiSynthPlayer.stop()
        com.example.data.network.OfflineRealMusicAudioRepository.stopRealAudio()

        liveArrangement = arrangement
        liveLooping = loop
        val sessionId = sessionCounter.incrementAndGet()
        running.set(true)
        _state.value = MidiSequencerPlaybackState(
            isPlaying = true,
            currentStep = 0,
            totalSteps = arrangement.stepCount,
            bpm = arrangement.bpm,
            looping = loop
        )

        val t = Thread({
            var audioTrack: AudioTrack? = null
            try {
                val minBuf = AudioTrack.getMinBufferSize(
                    SAMPLE_RATE,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ).coerceAtLeast(4096)

                audioTrack = AudioTrack.Builder()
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

                audioTrack.play()

                val reverbSize = 3600
                val reverbBuf = DoubleArray(reverbSize)
                var reverbIdx = 0

                do {
                    val currentArr = liveArrangement
                    for (step in 0 until currentArr.stepCount) {
                        if (!running.get() || sessionCounter.get() != sessionId) break
                        val arrNow = liveArrangement
                        _state.value = _state.value.copy(
                            isPlaying = true,
                            currentStep = step,
                            totalSteps = arrNow.stepCount,
                            bpm = arrNow.bpm,
                            looping = liveLooping
                        )

                        // Eighth-note step resolution
                        val stepDurationSec = (60.0 / arrNow.bpm.coerceIn(50, 180)) * 0.5
                        val numSamples = (SAMPLE_RATE * stepDurationSec).toInt().coerceAtLeast(512)
                        val pcm = ShortArray(numSamples)

                        val anySolo = arrNow.tracks.any { it.solo }
                        val activeVoices = arrNow.tracks.mapNotNull { trk ->
                            val audible = if (anySolo) trk.solo else !trk.muted
                            if (!audible) return@mapNotNull null
                            val midi = trk.steps.getOrElse(step) { 0 }
                            if (midi <= 0) return@mapNotNull null
                            Triple(trk.instrument, MidiSynthPlayer.midiToFrequency(midi), trk.volume.toDouble())
                        }

                        for (i in 0 until numSamples) {
                            val timeSec = i.toDouble() / SAMPLE_RATE
                            val progress = i.toDouble() / numSamples
                            var dry = 0.0
                            for ((inst, freq, gain) in activeVoices) {
                                dry += MidiSynthPlayer.synthesizeVoiceSample(
                                    t = timeSec,
                                    progress = progress,
                                    freq = freq,
                                    freq2 = freq * 0.5,
                                    hasHarmony = false,
                                    instrument = inst
                                ) * gain * 0.48
                            }
                            val wet = reverbBuf[reverbIdx]
                            val mixed = tanh((dry * 0.84 + wet * 0.24) * 1.15)
                            reverbBuf[reverbIdx] = dry * 0.55 + wet * 0.34
                            reverbIdx = (reverbIdx + 1) % reverbSize
                            pcm[i] = (mixed * Short.MAX_VALUE * 0.82)
                                .toInt()
                                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                                .toShort()
                        }

                        var offset = 0
                        while (offset < pcm.size && running.get() && sessionCounter.get() == sessionId) {
                            val chunk = minOf(1024, pcm.size - offset)
                            audioTrack.write(pcm, offset, chunk)
                            offset += chunk
                        }
                    }
                } while (liveLooping && running.get() && sessionCounter.get() == sessionId)
            } catch (_: Throwable) {
                // Safe offline stop
            } finally {
                runCatching {
                    audioTrack?.pause()
                    audioTrack?.flush()
                    audioTrack?.release()
                }
                if (sessionCounter.get() == sessionId) {
                    running.set(false)
                    _state.value = _state.value.copy(isPlaying = false, currentStep = -1)
                }
            }
        }, "SacredMidiSequencer-$sessionId")
        t.isDaemon = true
        workerThread = t
        t.start()
    }
}

/**
 * Pure Kotlin Standard MIDI File (SMF Format 1, `.mid`) binary exporter.
 * Produces real multi-track `.mid` files compatible with GarageBand, FL Studio, MuseScore,
 * Ableton, Logic, and any MIDI keyboard or DAW.
 */
object StandardMidiFileExporter {
    private const val TICKS_PER_QUARTER = 480
    private const val TICKS_PER_STEP = 240 // Eighth-note step

    fun exportToMidiBytes(arrangement: MidiArrangement): ByteArray {
        val out = ByteArrayOutputStream()
        val tracksToWrite = arrangement.tracks.filter { !it.muted }
        val totalTracks = 1 + tracksToWrite.size // 1 tempo track + N instrument tracks

        // MThd Header Chunk (14 bytes)
        out.write("MThd".toByteArray(Charsets.US_ASCII))
        writeInt32(out, 6) // Header length
        writeInt16(out, 1) // Format 1 (multi-track synchronous)
        writeInt16(out, totalTracks)
        writeInt16(out, TICKS_PER_QUARTER)

        // Track 0: Tempo & Title Meta Track
        val tempoTrack = ByteArrayOutputStream()
        // Track Name Meta Event (FF 03 len text)
        val titleBytes = arrangement.title.take(64).toByteArray(Charsets.UTF_8)
        writeVlq(tempoTrack, 0)
        tempoTrack.write(0xFF)
        tempoTrack.write(0x03)
        writeVlq(tempoTrack, titleBytes.size)
        tempoTrack.write(titleBytes)

        // Set Tempo Meta Event (FF 51 03 tt tt tt)
        val microsPerQuarter = (60_000_000 / arrangement.bpm.coerceIn(40, 220))
        writeVlq(tempoTrack, 0)
        tempoTrack.write(0xFF)
        tempoTrack.write(0x51)
        tempoTrack.write(0x03)
        tempoTrack.write((microsPerQuarter shr 16) and 0xFF)
        tempoTrack.write((microsPerQuarter shr 8) and 0xFF)
        tempoTrack.write(microsPerQuarter and 0xFF)

        // End of Track
        writeVlq(tempoTrack, 0)
        tempoTrack.write(byteArrayOf(0xFF.toByte(), 0x2F, 0x00))
        writeChunk(out, "MTrk", tempoTrack.toByteArray())

        // Instrument Tracks (channels 0..3)
        tracksToWrite.forEachIndexed { idx, track ->
            val channel = (idx % 15).let { if (it == 9) 10 else it } // Avoid GM drum channel 9 unless percussion
            val tBuf = ByteArrayOutputStream()

            // Track Name
            val tName = track.nameEn.take(48).toByteArray(Charsets.UTF_8)
            writeVlq(tBuf, 0)
            tBuf.write(0xFF)
            tBuf.write(0x03)
            writeVlq(tBuf, tName.size)
            tBuf.write(tName)

            // Program Change (0xC0 | channel, gmProgram)
            writeVlq(tBuf, 0)
            tBuf.write(0xC0 or channel)
            tBuf.write(track.instrument.gmProgram.coerceIn(0, 127))

            // Channel Volume CC7
            val ccVol = (track.volume * 127f).toInt().coerceIn(20, 127)
            writeVlq(tBuf, 0)
            tBuf.write(0xB0 or channel)
            tBuf.write(7)
            tBuf.write(ccVol)

            var pendingRestTicks = 0
            for (step in 0 until arrangement.stepCount) {
                val note = track.steps.getOrElse(step) { 0 }
                if (note in 24..108) {
                    writeVlq(tBuf, pendingRestTicks)
                    tBuf.write(0x90 or channel)
                    tBuf.write(note)
                    tBuf.write(100) // velocity
                    pendingRestTicks = 0

                    writeVlq(tBuf, TICKS_PER_STEP - 20)
                    tBuf.write(0x80 or channel)
                    tBuf.write(note)
                    tBuf.write(0)
                    pendingRestTicks = 20
                } else {
                    pendingRestTicks += TICKS_PER_STEP
                }
            }

            writeVlq(tBuf, pendingRestTicks)
            tBuf.write(byteArrayOf(0xFF.toByte(), 0x2F, 0x00))
            writeChunk(out, "MTrk", tBuf.toByteArray())
        }

        return out.toByteArray()
    }

    private fun writeChunk(out: ByteArrayOutputStream, tag: String, data: ByteArray) {
        out.write(tag.toByteArray(Charsets.US_ASCII))
        writeInt32(out, data.size)
        out.write(data)
    }

    private fun writeInt32(out: ByteArrayOutputStream, value: Int) {
        out.write((value shr 24) and 0xFF)
        out.write((value shr 16) and 0xFF)
        out.write((value shr 8) and 0xFF)
        out.write(value and 0xFF)
    }

    private fun writeInt16(out: ByteArrayOutputStream, value: Int) {
        out.write((value shr 8) and 0xFF)
        out.write(value and 0xFF)
    }

    private fun writeVlq(out: ByteArrayOutputStream, value: Int) {
        var v = value.coerceAtLeast(0)
        var buffer = v and 0x7F
        while ((v shr 7) > 0) {
            v = v shr 7
            buffer = (buffer shl 8) or ((v and 0x7F) or 0x80)
        }
        while (true) {
            out.write(buffer and 0xFF)
            if ((buffer and 0x80) != 0) {
                buffer = buffer shr 8
            } else {
                break
            }
        }
    }
}
