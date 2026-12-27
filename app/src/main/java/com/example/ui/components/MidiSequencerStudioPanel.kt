package com.example.ui.components

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ClearAll
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.music.UserCreatedMusicRepository
import com.example.data.music.UserCreatedSong
import com.example.data.network.OfflineRealMusicAudioRepository
import com.example.media.MidiArrangement
import com.example.media.MidiInstrument
import com.example.media.MidiSequencerEngine
import com.example.media.MidiSynthPlayer
import com.example.media.MidiTrackRole
import com.example.media.StandardMidiFileExporter
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import java.io.File

private data class SequencerPitchRow(
    val midi: Int,
    val label: String
)

private val TreblePitchRows = listOf(
    SequencerPitchRow(76, "E5"),
    SequencerPitchRow(74, "D5"),
    SequencerPitchRow(72, "C5"),
    SequencerPitchRow(71, "B4"),
    SequencerPitchRow(69, "A4"),
    SequencerPitchRow(67, "G4"),
    SequencerPitchRow(65, "F4"),
    SequencerPitchRow(64, "E4"),
    SequencerPitchRow(62, "D4"),
    SequencerPitchRow(60, "C4")
)

private val BassPitchRows = listOf(
    SequencerPitchRow(60, "C4"),
    SequencerPitchRow(57, "A3"),
    SequencerPitchRow(55, "G3"),
    SequencerPitchRow(53, "F3"),
    SequencerPitchRow(52, "E3"),
    SequencerPitchRow(50, "D3"),
    SequencerPitchRow(48, "C3"),
    SequencerPitchRow(45, "A2"),
    SequencerPitchRow(43, "G2"),
    SequencerPitchRow(41, "F2")
)

private data class StudioRealChoirPick(
    val hymnId: String,
    val titleEn: String,
    val titleEs: String,
    val ensembleEn: String,
    val ensembleEs: String
)

private val StudioRealChoirPicks = listOf(
    StudioRealChoirPick(
        hymnId = "music_handel_messiah",
        titleEn = "Handel: Hallelujah Chorus",
        titleEs = "Händel: Coro Aleluya",
        ensembleEn = "Concert Choir & Full Orchestra",
        ensembleEs = "Coro de Concierto y Orquesta"
    ),
    StudioRealChoirPick(
        hymnId = "music_joyful_joyful",
        titleEn = "Beethoven: Ode to Joy",
        titleEs = "Beethoven: Himno a la Alegría",
        ensembleEn = "Symphony Orchestra & Chorus",
        ensembleEs = "Orquesta Sinfónica y Gran Coro"
    ),
    StudioRealChoirPick(
        hymnId = "music_ave_maria_schubert",
        titleEn = "Ave Maria (Live Choir)",
        titleEs = "Ave María (Coro Vocal)",
        ensembleEn = "Live Vocal Ensemble",
        ensembleEs = "Coro Vocal en Vivo"
    ),
    StudioRealChoirPick(
        hymnId = "music_ave_verum_mozart",
        titleEn = "Mozart: Ave Verum Corpus",
        titleEs = "Mozart: Ave Verum Corpus",
        ensembleEn = "Choir & Orchestra Strings",
        ensembleEs = "Coro y Orquesta de Cuerdas"
    )
)

/**
 * Full 4-Track Polyphonic MIDI Sequencer & Orchestral Arranger Studio (18 Instruments).
 * Supports real-time multi-track editing, auto-orchestration, offline saving, Standard MIDI
 * (.mid) export via FileProvider, and instant real choir/symphony auditioning alongside compositions.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MidiSequencerStudioPanel(
    isEs: Boolean,
    initialArrangement: MidiArrangement? = null,
    onArrangementSaved: (UserCreatedSong) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val seqState by MidiSequencerEngine.state.collectAsStateWithLifecycle()
    val realPlayingId by OfflineRealMusicAudioRepository.playingHymnId.collectAsStateWithLifecycle()
    val isPlayingReal by OfflineRealMusicAudioRepository.isPlayingRealAudio.collectAsStateWithLifecycle()
    val isBufferingReal by OfflineRealMusicAudioRepository.isBufferingStream.collectAsStateWithLifecycle()
    val savedRealIds by OfflineRealMusicAudioRepository.savedHymnIds.collectAsStateWithLifecycle()

    var arrangement by remember {
        mutableStateOf(initialArrangement ?: MidiArrangement.masterpiecePresets.first())
    }
    var selectedTrackIndex by remember { mutableIntStateOf(0) }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(initialArrangement?.id) {
        if (initialArrangement != null) {
            arrangement = initialArrangement
            MidiSequencerEngine.updateLiveArrangement(initialArrangement)
        }
    }

    LaunchedEffect(arrangement) {
        MidiSequencerEngine.updateLiveArrangement(arrangement)
    }

    DisposableEffect(Unit) {
        onDispose {
            MidiSequencerEngine.stop()
        }
    }

    val safeTrackIdx = selectedTrackIndex.coerceIn(0, (arrangement.tracks.size - 1).coerceAtLeast(0))
    val activeTrack = arrangement.tracks[safeTrackIdx]
    val pitchRows = remember(activeTrack.role) {
        if (activeTrack.role == MidiTrackRole.BASS || activeTrack.role == MidiTrackRole.RHYTHM) {
            BassPitchRows
        } else {
            TreblePitchRows
        }
    }

    fun updateActiveTrack(transform: (com.example.media.MidiSequencerTrack) -> com.example.media.MidiSequencerTrack) {
        val updated = arrangement.tracks.mapIndexed { idx, trk ->
            if (idx == safeTrackIdx) transform(trk) else trk
        }
        arrangement = arrangement.copy(tracks = updated)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("midi_sequencer_studio_panel"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Real Choir & Symphony Audition Bar right inside the Studio
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Rounded.LibraryMusic,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = if (isEs) "Coros y Orquestas Sinfónicas Reales (Escucha o Guarda Offline)"
                        else "Real Choirs & Symphony Orchestras (Stream or Play Offline)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(StudioRealChoirPicks, key = { it.hymnId }) { pick ->
                        val isThisPlaying = realPlayingId == pick.hymnId && (isPlayingReal || isBufferingReal)
                        val isSaved = pick.hymnId in savedRealIds
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isThisPlaying) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                1.dp,
                                if (isThisPlaying) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .width(208.dp)
                                .testTag("studio_real_choir_${pick.hymnId}")
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isEs) pick.titleEs else pick.titleEn,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = (if (isEs) pick.ensembleEs else pick.ensembleEn) +
                                        if (isSaved) (if (isEs) " • Offline ✓" else " • Offline ✓") else "",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                FilledTonalButton(
                                    onClick = {
                                        MidiSequencerEngine.stop()
                                        scope.launch {
                                            val res = OfflineRealMusicAudioRepository.toggleStreamOrPlayRealAudio(
                                                context = context,
                                                hymnId = pick.hymnId,
                                                fallbackTitleQuery = pick.titleEn
                                            )
                                            if (res.isFailure) {
                                                statusBanner = if (isEs) {
                                                    "No se pudo conectar al audio real. Verifica tu internet o descarga en la pestaña Música."
                                                } else {
                                                    "Could not stream real choir audio right now. Check connection or download offline in Music tab."
                                                }
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(
                                        imageVector = if (isThisPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = when {
                                            isThisPlaying && isBufferingReal -> if (isEs) "Cargando..." else "Loading..."
                                            isThisPlaying -> if (isEs) "Detener Coro" else "Stop Choir"
                                            else -> if (isEs) "Oír Coro Real" else "Play Real Choir"
                                        },
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Main MIDI Sequencer & Orchestral Arranger Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Secuenciador MIDI y Arreglista Orquestal (4 Pistas)"
                            else "4-Track MIDI Sequencer & Orchestral Arranger",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) "18 instrumentos reales • Crea arreglos completos, escucha en vivo y exporta archivos .MID"
                            else "18 instruments • Build multi-track symphony arrangements, play live & export standard .MID files",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Arrangement Title
                OutlinedTextField(
                    value = arrangement.title,
                    onValueChange = { arrangement = arrangement.copy(title = it) },
                    label = { Text(if (isEs) "Título del Arreglo MIDI" else "MIDI Arrangement Title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("midi_sequencer_title_input")
                )

                // Orchestral Masterpiece Presets
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isEs) "Arreglos Maestros Preestablecidos:" else "Masterpiece Orchestral Presets:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(MidiArrangement.masterpiecePresets, key = { it.id }) { preset ->
                            FilterChip(
                                selected = arrangement.id == preset.id,
                                onClick = {
                                    arrangement = preset
                                    statusBanner = if (isEs) "Cargado: ${preset.title}" else "Loaded preset: ${preset.title}"
                                },
                                label = { Text(preset.title, maxLines = 1) },
                                modifier = Modifier.testTag("midi_preset_${preset.id}")
                            )
                        }
                    }
                }

                // Transport Bar: Play/Stop, Loop, Auto-Arrange Full Orchestra
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            if (seqState.isPlaying) {
                                MidiSequencerEngine.stop()
                            } else {
                                MidiSequencerEngine.play(arrangement, loop = seqState.looping)
                            }
                        },
                        modifier = Modifier.testTag("midi_sequencer_play_stop_button")
                    ) {
                        Icon(
                            imageVector = if (seqState.isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (seqState.isPlaying) (if (isEs) "Detener" else "Stop")
                            else (if (isEs) "Reproducir 4 Pistas" else "Play All 4 Tracks")
                        )
                    }

                    FilterChip(
                        selected = seqState.looping,
                        onClick = { MidiSequencerEngine.setLooping(!seqState.looping) },
                        leadingIcon = { Icon(Icons.Rounded.Repeat, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = { Text(if (isEs) "Bucle" else "Loop") },
                        modifier = Modifier.testTag("midi_sequencer_loop_chip")
                    )

                    FilledTonalButton(
                        onClick = {
                            val melodySteps = arrangement.tracks.firstOrNull()?.steps ?: List(16) { 0 }
                            val hasNotes = melodySteps.any { it > 0 }
                            val seedMelody = if (hasNotes) {
                                melodySteps
                            } else {
                                listOf(60, 64, 67, 72, 71, 69, 67, 64, 65, 69, 72, 69, 67, 64, 62, 60)
                            }
                            arrangement = MidiArrangement.autoArrangeFromMelody(
                                title = arrangement.title.ifBlank { if (isEs) "Arreglo Sinfónico" else "Symphony Arrangement" },
                                bpm = arrangement.bpm,
                                keySignature = arrangement.keySignature,
                                melodySteps = seedMelody,
                                melodyInstrument = arrangement.tracks.getOrNull(0)?.instrument ?: MidiInstrument.SYMPHONY_VIOLIN,
                                harmonyInstrument = arrangement.tracks.getOrNull(1)?.instrument ?: MidiInstrument.ANGELIC_CHOIR_AAH,
                                bassInstrument = arrangement.tracks.getOrNull(2)?.instrument ?: MidiInstrument.WARM_CELLO,
                                rhythmInstrument = arrangement.tracks.getOrNull(3)?.instrument ?: MidiInstrument.TIMPANI_PERCUSSION
                            )
                            statusBanner = if (isEs) {
                                "✓ Orquestación automática creada para Coro, Violonchelo y Timbales."
                            } else {
                                "✓ Auto-arranged full 4-part Choir, Cello & Timpani from Lead Melody!"
                            }
                        },
                        modifier = Modifier.testTag("midi_sequencer_auto_arrange_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Auto-Orquestar" else "Auto-Arrange Orchestra")
                    }
                }

                // BPM Slider
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isEs) "Tempo: ${arrangement.bpm} BPM" else "Tempo: ${arrangement.bpm} BPM",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = arrangement.keySignature,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Slider(
                        value = arrangement.bpm.toFloat(),
                        onValueChange = { newBpm ->
                            arrangement = arrangement.copy(bpm = newBpm.toInt().coerceIn(55, 170))
                        },
                        valueRange = 55f..170f,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("midi_sequencer_bpm_slider")
                    )
                }

                // 4-Track Mixer Tabs
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isEs) "Pistas del Arreglo (Selecciona una pista para editar):"
                        else "Arrangement Tracks (Tap a track to edit notes & instrument):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(arrangement.tracks.indices.toList()) { idx ->
                            val trk = arrangement.tracks[idx]
                            val noteCount = trk.steps.count { it > 0 }
                            val label = "${idx + 1}. ${if (isEs) trk.role.labelEs else trk.role.labelEn} ($noteCount)"
                            FilterChip(
                                selected = safeTrackIdx == idx,
                                onClick = { selectedTrackIndex = idx },
                                label = {
                                    Text(
                                        text = buildString {
                                            append(label)
                                            if (trk.muted) append(" [M]")
                                            if (trk.solo) append(" [S]")
                                        }
                                    )
                                },
                                modifier = Modifier.testTag("midi_track_tab_$idx")
                            )
                        }
                    }
                }

                // Active Track Mixer Strip: 18 Instruments + Volume + Mute/Solo/Clear
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${if (isEs) "Instrumento" else "Instrument"}: ${if (isEs) activeTrack.instrument.labelEs else activeTrack.instrument.labelEn}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "GM #${activeTrack.instrument.gmProgram + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // All 18 Instruments Picker
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(MidiInstrument.entries, key = { it.name }) { inst ->
                                FilterChip(
                                    selected = activeTrack.instrument == inst,
                                    onClick = {
                                        updateActiveTrack { it.copy(instrument = inst) }
                                        MidiSynthPlayer.playNote(
                                            midi = if (activeTrack.role == MidiTrackRole.BASS) 48 else 67,
                                            instrument = inst,
                                            durationMs = 260
                                        )
                                    },
                                    label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                                    modifier = Modifier.testTag("midi_inst_chip_${inst.name}")
                                )
                            }
                        }

                        // Track Volume + Mute + Solo + Clear
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (activeTrack.muted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Slider(
                                value = activeTrack.volume,
                                onValueChange = { v -> updateActiveTrack { it.copy(volume = v.coerceIn(0.1f, 1f)) } },
                                valueRange = 0.1f..1f,
                                modifier = Modifier.weight(1f)
                            )
                            FilterChip(
                                selected = activeTrack.muted,
                                onClick = { updateActiveTrack { it.copy(muted = !it.muted, solo = false) } },
                                label = { Text("M") },
                                modifier = Modifier.testTag("midi_track_mute_btn")
                            )
                            FilterChip(
                                selected = activeTrack.solo,
                                onClick = { updateActiveTrack { it.copy(solo = !it.solo, muted = false) } },
                                label = { Text("S") },
                                modifier = Modifier.testTag("midi_track_solo_btn")
                            )
                            OutlinedButton(
                                onClick = {
                                    updateActiveTrack { it.copy(steps = List(arrangement.stepCount) { 0 }) }
                                },
                                modifier = Modifier.testTag("midi_track_clear_btn")
                            ) {
                                Icon(
                                    Icons.Rounded.ClearAll,
                                    contentDescription = if (isEs) "Limpiar pista" else "Clear track",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Interactive 16-Step Piano-Roll Sequencer Grid
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (isEs) "Matriz MIDI de 16 Pasos (Toca cualquier cuadro para colocar o quitar una nota):"
                        else "16-Step Piano-Roll Sequencer (Tap any cell to place or clear a note):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    val gridScroll = rememberScrollState()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(gridScroll)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        // Step Numbers Header Row (with live glowing playhead)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(modifier = Modifier.width(36.dp)) {
                                Text(
                                    text = if (isEs) "Nota" else "Note",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            for (step in 0 until arrangement.stepCount) {
                                val isCurrentPlayhead = seqState.isPlaying && seqState.currentStep == step
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .width(36.dp)
                                        .height(24.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            when {
                                                isCurrentPlayhead -> MaterialTheme.colorScheme.primary
                                                step % 4 == 0 -> MaterialTheme.colorScheme.secondaryContainer
                                                else -> MaterialTheme.colorScheme.surface
                                            }
                                        )
                                ) {
                                    Text(
                                        text = "${step + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCurrentPlayhead) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        // Pitch Rows
                        pitchRows.forEach { row ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier.width(36.dp)
                                ) {
                                    Text(
                                        text = row.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                for (step in 0 until arrangement.stepCount) {
                                    val cellMidi = activeTrack.steps.getOrElse(step) { 0 }
                                    val isSelected = cellMidi == row.midi
                                    val isPlayhead = seqState.isPlaying && seqState.currentStep == step
                                    val bgColor = when {
                                        isSelected && isPlayhead -> MaterialTheme.colorScheme.tertiary
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        isPlayhead -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                        step % 4 == 0 -> MaterialTheme.colorScheme.surface
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                                    }
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .width(36.dp)
                                            .height(30.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(bgColor)
                                            .border(
                                                width = if (isSelected) 1.5.dp else 0.5.dp,
                                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.4f)
                                                else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                                                shape = RoundedCornerShape(6.dp)
                                            )
                                            .clickable {
                                                val nextVal = if (isSelected) 0 else row.midi
                                                updateActiveTrack { trk ->
                                                    val mutable = trk.steps.toMutableList()
                                                    if (step in mutable.indices) {
                                                        mutable[step] = nextVal
                                                    }
                                                    trk.copy(steps = mutable)
                                                }
                                                if (nextVal > 0) {
                                                    MidiSynthPlayer.playNote(
                                                        midi = nextVal,
                                                        instrument = activeTrack.instrument,
                                                        durationMs = 240
                                                    )
                                                }
                                            }
                                            .testTag("midi_cell_${safeTrackIdx}_${row.midi}_$step")
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Rounded.MusicNote,
                                                contentDescription = "${row.label} step ${step + 1}",
                                                tint = MaterialTheme.colorScheme.onPrimary,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Status Banner
                statusBanner?.let { msg ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("midi_sequencer_status")
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(10.dp),
                            textAlign = TextAlign.Start
                        )
                    }
                }

                // Save Offline + Export Standard .MID File Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val melodyStr = arrangement.tracks.firstOrNull()?.steps
                                ?.joinToString(" ") { midi -> midiToNoteName(midi) }
                                ?.ifBlank { "C4 E4 G4 C5" } ?: "C4 E4 G4 C5"
                            val leadInst = arrangement.tracks.firstOrNull()?.instrument ?: MidiInstrument.SYMPHONY_VIOLIN
                            val others = arrangement.tracks.drop(1).map { it.instrument.name }.distinct()
                            val composer = Firebase.auth.currentUser?.displayName?.takeIf { it.isNotBlank() }
                                ?: if (isEs) "Arreglo MIDI" else "My MIDI Arrangement"
                            val song = UserCreatedSong(
                                id = "midi_${System.currentTimeMillis()}",
                                title = arrangement.title.trim().ifBlank {
                                    if (isEs) "Arreglo MIDI Sagrado" else "Sacred MIDI Arrangement"
                                },
                                composerName = composer,
                                lyrics = if (isEs) {
                                    "Arreglo MIDI de 4 pistas (${arrangement.tracks.joinToString(", ") { it.instrument.labelEs }})"
                                } else {
                                    "4-Track MIDI Orchestral Arrangement (${arrangement.tracks.joinToString(", ") { it.instrument.labelEn }})"
                                },
                                instrument = leadInst.name,
                                secondaryInstruments = others,
                                bpm = arrangement.bpm,
                                keySignature = arrangement.keySignature,
                                chordsLine = "C - G - Am - F - C - G - C",
                                tablature = UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
                                    melodyNotes = melodyStr,
                                    chordsLine = "C - G - Am - F",
                                    keySignature = arrangement.keySignature
                                ),
                                melodyNotes = melodyStr,
                                sourceType = UserCreatedSong.SOURCE_CREATED,
                                savedAtEpochMs = System.currentTimeMillis(),
                                arrangementJson = arrangement.toJson()
                            )
                            UserCreatedMusicRepository.saveSong(context, song)
                            onArrangementSaved(song)
                            statusBanner = if (isEs) {
                                "✓ Arreglo «${song.title}» guardado 100% offline en tu biblioteca."
                            } else {
                                "✓ Saved \"${song.title}\" (4-track MIDI arrangement) 100% offline!"
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("midi_sequencer_save_offline_button")
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Guardar Offline" else "Save Offline")
                    }

                    OutlinedButton(
                        onClick = {
                            runCatching {
                                val bytes = StandardMidiFileExporter.exportToMidiBytes(arrangement)
                                val exportDir = File(context.cacheDir, "midi_exports").apply { mkdirs() }
                                val safeName = arrangement.title
                                    .lowercase()
                                    .replace(Regex("[^a-z0-9]+"), "_")
                                    .trim('_')
                                    .ifBlank { "sacred_arrangement" }
                                val outFile = File(exportDir, "${safeName}.mid")
                                outFile.writeBytes(bytes)
                                val uri = FileProvider.getUriForFile(
                                    context,
                                    "${context.packageName}.fileprovider",
                                    outFile
                                )
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "audio/midi"
                                    putExtra(Intent.EXTRA_STREAM, uri)
                                    putExtra(Intent.EXTRA_SUBJECT, "${arrangement.title} (.mid)")
                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                }
                                context.startActivity(
                                    Intent.createChooser(
                                        shareIntent,
                                        if (isEs) "Exportar archivo MIDI (.mid)" else "Export Standard MIDI (.mid)"
                                    )
                                )
                                statusBanner = if (isEs) {
                                    "✓ Archivo MIDI estándar (${bytes.size} bytes) exportado listo para compartir."
                                } else {
                                    "✓ Exported Standard MIDI file (${bytes.size} bytes) — ready for DAWs & keyboards!"
                                }
                            }.onFailure { err ->
                                statusBanner = if (isEs) {
                                    "No se pudo exportar .mid: ${err.message}"
                                } else {
                                    "Could not export .mid: ${err.message}"
                                }
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("midi_sequencer_export_mid_button")
                    ) {
                        Icon(Icons.Rounded.FileDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Exportar .MID" else "Export .MID")
                    }
                }
            }
        }
    }
}

private fun midiToNoteName(midi: Int): String {
    if (midi <= 0) return "R"
    val names = arrayOf("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B")
    val pitch = names[midi % 12]
    val octave = (midi / 12) - 1
    return "$pitch$octave"
}
