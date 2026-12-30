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
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.graphics.Color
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
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.MarianIndigo
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.SanctuaryBorderGold
import com.example.ui.theme.SanctuaryNavyCard
import com.example.ui.theme.SanctuaryNavyDeep
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import java.io.File

private val CelestialBlueGlow = Color(0xFF5FA4FF)
private val StudioGridWell = Color(0xFF0E1B33)
private val StudioCellIdle = Color(0xFF1A2D4F)
private val StudioCellBeat = Color(0xFF223963)

private data class SequencerPitchRow(
    val midi: Int,
    val label: String
)

private val TreblePitchRows = listOf(
    SequencerPitchRow(79, "G5"),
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
 * Full 4-Track Polyphonic MIDI Sequencer & Orchestral Arranger Studio (18 Instruments, up to 64 steps / 4 full measures).
 * Styled in our Royal Sapphire Navy & Burnished Gold studio aesthetic with glowing gold & celestial blue note blocks,
 * 4-measure page selector with live playhead tracking, auto-orchestration, offline saving, and Standard MIDI (.mid) export.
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
    var selectedMeasure by remember { mutableIntStateOf(0) }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(initialArrangement?.id) {
        if (initialArrangement != null) {
            arrangement = initialArrangement
            selectedMeasure = 0
            MidiSequencerEngine.updateLiveArrangement(initialArrangement)
        }
    }

    LaunchedEffect(arrangement) {
        MidiSequencerEngine.updateLiveArrangement(arrangement)
    }

    val totalMeasures = remember(arrangement.stepCount) {
        ((arrangement.stepCount + 15) / 16).coerceAtLeast(1)
    }
    val safeMeasure = selectedMeasure.coerceIn(0, totalMeasures - 1)

    // Auto-follow live playhead across all 4 measures during playback
    LaunchedEffect(seqState.isPlaying, seqState.currentStep) {
        if (seqState.isPlaying && seqState.currentStep >= 0) {
            val activeMeasure = (seqState.currentStep / 16).coerceIn(0, totalMeasures - 1)
            if (activeMeasure != selectedMeasure) {
                selectedMeasure = activeMeasure
            }
        }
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
    val activeNoteAccent = remember(activeTrack.role) {
        if (activeTrack.role == MidiTrackRole.MELODY || activeTrack.role == MidiTrackRole.HARMONY) {
            CandleGoldBright
        } else {
            CelestialBlueGlow
        }
    }

    val measureStartStep = safeMeasure * 16
    val measureEndExclusive = minOf(arrangement.stepCount, measureStartStep + 16)

    fun updateActiveTrack(transform: (com.example.media.MidiSequencerTrack) -> com.example.media.MidiSequencerTrack) {
        val updated = arrangement.tracks.mapIndexed { idx, trk ->
            if (idx == safeTrackIdx) transform(trk) else trk
        }
        arrangement = arrangement.copy(tracks = updated)
    }

    var isSequencerFullscreen by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("midi_sequencer_studio_panel"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (!isSequencerFullscreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                FullscreenActionChip(
                    isEs = isEs,
                    onClick = { isSequencerFullscreen = true },
                    labelEn = "Fullscreen 4-Track Studio",
                    labelEs = "Estudio 4 Pistas Pantalla Completa",
                    testTag = "midi_sequencer_fullscreen_btn"
                )
            }
        }

        // Real Choir & Symphony Audition Bar right inside the Studio
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = ParchmentSurface),
            border = BorderStroke(1.dp, SanctuaryBorderGold),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Rounded.LibraryMusic,
                        contentDescription = null,
                        tint = CandleGold
                    )
                    Text(
                        text = if (isEs) "Coros y Orquestas Sinfónicas Reales (Escucha o Guarda Offline)"
                        else "Real Choirs & Symphony Orchestras (Stream or Play Offline)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MarianIndigo
                    )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(StudioRealChoirPicks, key = { it.hymnId }) { pick ->
                        val isThisPlaying = realPlayingId == pick.hymnId && (isPlayingReal || isBufferingReal)
                        val isSaved = pick.hymnId in savedRealIds
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isThisPlaying) SanctuaryNavyDeep else Color.White,
                            border = BorderStroke(
                                width = if (isThisPlaying) 1.5.dp else 1.dp,
                                color = if (isThisPlaying) CandleGoldBright else SanctuaryBorderGold
                            ),
                            modifier = Modifier
                                .width(214.dp)
                                .testTag("studio_real_choir_${pick.hymnId}")
                        ) {
                            Column(
                                modifier = Modifier.padding(11.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    text = if (isEs) pick.titleEs else pick.titleEn,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isThisPlaying) Color.White else MarianIndigo,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = (if (isEs) pick.ensembleEs else pick.ensembleEn) +
                                        if (isSaved) " • Offline ✓" else "",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isThisPlaying) CandleGoldGlow else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Button(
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
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isThisPlaying) CandleGoldBright else SanctuaryNavyDeep,
                                        contentColor = if (isThisPlaying) SanctuaryNavyDeep else Color.White
                                    ),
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
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Main Royal Sapphire Dark 4-Track MIDI Sequencer & Orchestral Arranger Studio Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SanctuaryNavyDeep),
            border = BorderStroke(1.2.dp, CandleGold.copy(alpha = 0.55f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Estudio Secuenciador MIDI (4 Pistas • Canciones Completas)"
                            else "4-Track MIDI Sequencer Studio (Full Multi-Measure Songs)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isEs) "18 instrumentos reales • 4 compases completos (64 pasos) • Exporta archivos .MID"
                            else "18 instruments • 4 full measures (64 steps) • Glowing gold & celestial piano-roll + .MID export",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.78f)
                        )
                    }
                }

                // Arrangement Title
                OutlinedTextField(
                    value = arrangement.title,
                    onValueChange = { arrangement = arrangement.copy(title = it) },
                    label = { Text(if (isEs) "Título del Arreglo MIDI" else "MIDI Arrangement Title") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = CandleGoldBright,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.30f),
                        focusedLabelColor = CandleGoldGlow,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.68f),
                        cursorColor = CandleGoldBright,
                        focusedContainerColor = SanctuaryNavyCard,
                        unfocusedContainerColor = SanctuaryNavyCard.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("midi_sequencer_title_input")
                )

                // Orchestral Masterpiece Presets (Full 64-Step Songs)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isEs) "Obras Maestras Completas (64 pasos / 4 compases):"
                        else "Complete 4-Measure Orchestral Presets (64 Steps):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = CandleGoldGlow
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(MidiArrangement.masterpiecePresets, key = { it.id }) { preset ->
                            val isSelected = arrangement.id == preset.id
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    arrangement = preset
                                    selectedMeasure = 0
                                    statusBanner = if (isEs) {
                                        "Cargada obra completa (${preset.stepCount} pasos): ${preset.title}"
                                    } else {
                                        "Loaded full ${preset.stepCount}-step symphony: ${preset.title}"
                                    }
                                },
                                label = { Text(preset.title, maxLines = 1, fontWeight = FontWeight.SemiBold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = CandleGoldBright,
                                    selectedLabelColor = SanctuaryNavyDeep,
                                    containerColor = SanctuaryNavyCard,
                                    labelColor = Color.White
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = Color.White.copy(alpha = 0.25f),
                                    selectedBorderColor = CandleGoldGlow
                                ),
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
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CandleGoldBright,
                            contentColor = SanctuaryNavyDeep
                        ),
                        modifier = Modifier.testTag("midi_sequencer_play_stop_button")
                    ) {
                        Icon(
                            imageVector = if (seqState.isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (seqState.isPlaying) (if (isEs) "Detener" else "Stop")
                            else (if (isEs) "Reproducir 4 Pistas" else "Play All 4 Tracks"),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    FilterChip(
                        selected = seqState.looping,
                        onClick = { MidiSequencerEngine.setLooping(!seqState.looping) },
                        leadingIcon = { Icon(Icons.Rounded.Repeat, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = { Text(if (isEs) "Bucle" else "Loop", fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CelestialBlueGlow.copy(alpha = 0.28f),
                            selectedLabelColor = Color.White,
                            selectedLeadingIconColor = CelestialBlueGlow,
                            containerColor = SanctuaryNavyCard,
                            labelColor = Color.White.copy(alpha = 0.8f),
                            iconColor = Color.White.copy(alpha = 0.7f)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = seqState.looping,
                            borderColor = Color.White.copy(alpha = 0.25f),
                            selectedBorderColor = CelestialBlueGlow
                        ),
                        modifier = Modifier.testTag("midi_sequencer_loop_chip")
                    )

                    FilledTonalButton(
                        onClick = {
                            val melodySteps = arrangement.tracks.firstOrNull()?.steps ?: List(64) { 0 }
                            val hasNotes = melodySteps.any { it > 0 }
                            val seedMelody = if (hasNotes) {
                                melodySteps
                            } else {
                                listOf(
                                    60, 64, 67, 72, 71, 69, 67, 64, 65, 69, 72, 69, 67, 64, 62, 60,
                                    64, 67, 72, 74, 72, 71, 69, 67, 65, 67, 69, 71, 72, 71, 72, 0
                                )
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
                                "✓ Orquestación automática creada para Coro, Violonchelo y Timbales (${arrangement.stepCount} pasos)."
                            } else {
                                "✓ Auto-arranged full 4-part Choir, Cello & Timpani (${arrangement.stepCount} steps)!"
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = SanctuaryNavyCard,
                            contentColor = CandleGoldGlow
                        ),
                        border = BorderStroke(1.dp, CandleGold.copy(alpha = 0.55f)),
                        modifier = Modifier.testTag("midi_sequencer_auto_arrange_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Auto-Orquestar" else "Auto-Orchestrate", fontWeight = FontWeight.SemiBold)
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
                            text = "Tempo: ${arrangement.bpm} BPM",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "${arrangement.keySignature} • ${arrangement.stepCount} ${if (isEs) "pasos" else "steps"}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CandleGoldGlow
                        )
                    }
                    Slider(
                        value = arrangement.bpm.toFloat(),
                        onValueChange = { newBpm ->
                            arrangement = arrangement.copy(bpm = newBpm.toInt().coerceIn(55, 170))
                        },
                        valueRange = 55f..170f,
                        colors = SliderDefaults.colors(
                            thumbColor = CandleGoldBright,
                            activeTrackColor = CandleGoldBright,
                            inactiveTrackColor = Color.White.copy(alpha = 0.22f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("midi_sequencer_bpm_slider")
                    )
                }

                // 4-Track Mixer Tabs (Gold for Melody/Harmony, Celestial Blue for Bass/Rhythm)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (isEs) "Pistas del Arreglo (Selecciona una pista para editar):"
                        else "Arrangement Tracks (Tap a track to edit notes & instrument):",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(arrangement.tracks.indices.toList()) { idx ->
                            val trk = arrangement.tracks[idx]
                            val noteCount = trk.steps.count { it > 0 }
                            val isSelected = safeTrackIdx == idx
                            val chipAccent = if (trk.role == MidiTrackRole.MELODY || trk.role == MidiTrackRole.HARMONY) {
                                CandleGoldBright
                            } else {
                                CelestialBlueGlow
                            }
                            val label = "${idx + 1}. ${if (isEs) trk.role.labelEs else trk.role.labelEn} ($noteCount)"
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedTrackIndex = idx },
                                label = {
                                    Text(
                                        text = buildString {
                                            append(label)
                                            if (trk.muted) append(" [M]")
                                            if (trk.solo) append(" [S]")
                                        },
                                        fontWeight = FontWeight.SemiBold
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = chipAccent,
                                    selectedLabelColor = SanctuaryNavyDeep,
                                    containerColor = SanctuaryNavyCard,
                                    labelColor = Color.White
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = chipAccent.copy(alpha = 0.4f),
                                    selectedBorderColor = chipAccent
                                ),
                                modifier = Modifier.testTag("midi_track_tab_$idx")
                            )
                        }
                    }
                }

                // Active Track Mixer Strip: 18 Instruments + Volume + Mute/Solo/Clear
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SanctuaryNavyCard,
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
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
                                color = CandleGoldGlow
                            )
                            Text(
                                text = "GM #${activeTrack.instrument.gmProgram + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }

                        // All 18 Instruments Picker
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(MidiInstrument.entries, key = { it.name }) { inst ->
                                val isSel = activeTrack.instrument == inst
                                FilterChip(
                                    selected = isSel,
                                    onClick = {
                                        updateActiveTrack { it.copy(instrument = inst) }
                                        MidiSynthPlayer.playNote(
                                            midi = if (activeTrack.role == MidiTrackRole.BASS) 48 else 67,
                                            instrument = inst,
                                            durationMs = 260
                                        )
                                    },
                                    label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = activeNoteAccent,
                                        selectedLabelColor = SanctuaryNavyDeep,
                                        containerColor = SanctuaryNavyDeep,
                                        labelColor = Color.White.copy(alpha = 0.9f)
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = isSel,
                                        borderColor = Color.White.copy(alpha = 0.2f),
                                        selectedBorderColor = activeNoteAccent
                                    ),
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
                                tint = CandleGoldGlow,
                                modifier = Modifier.size(18.dp)
                            )
                            Slider(
                                value = activeTrack.volume,
                                onValueChange = { v -> updateActiveTrack { it.copy(volume = v.coerceIn(0.1f, 1f)) } },
                                valueRange = 0.1f..1f,
                                colors = SliderDefaults.colors(
                                    thumbColor = activeNoteAccent,
                                    activeTrackColor = activeNoteAccent,
                                    inactiveTrackColor = Color.White.copy(alpha = 0.2f)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            FilterChip(
                                selected = activeTrack.muted,
                                onClick = { updateActiveTrack { it.copy(muted = !it.muted, solo = false) } },
                                label = { Text("M", fontWeight = FontWeight.Bold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFDC6868),
                                    selectedLabelColor = Color.White,
                                    containerColor = SanctuaryNavyDeep,
                                    labelColor = Color.White
                                ),
                                modifier = Modifier.testTag("midi_track_mute_btn")
                            )
                            FilterChip(
                                selected = activeTrack.solo,
                                onClick = { updateActiveTrack { it.copy(solo = !it.solo, muted = false) } },
                                label = { Text("S", fontWeight = FontWeight.Bold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = CandleGoldBright,
                                    selectedLabelColor = SanctuaryNavyDeep,
                                    containerColor = SanctuaryNavyDeep,
                                    labelColor = Color.White
                                ),
                                modifier = Modifier.testTag("midi_track_solo_btn")
                            )
                            OutlinedButton(
                                onClick = {
                                    updateActiveTrack { it.copy(steps = List(arrangement.stepCount) { 0 }) }
                                },
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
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

                // 4-Measure Page Selector (M1 | M2 | M3 | M4) when song has > 16 steps
                if (totalMeasures > 1) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (m in 0 until totalMeasures) {
                            val isSelectedMeasure = safeMeasure == m
                            val isPlayingMeasure = seqState.isPlaying && seqState.currentStep in (m * 16 until (m + 1) * 16)
                            val measureLabel = when (m) {
                                0 -> if (isEs) "Compás 1" else "M1 Intro"
                                1 -> if (isEs) "Compás 2" else "M2 Verse"
                                2 -> if (isEs) "Compás 3" else "M3 Chorus"
                                else -> if (isEs) "Compás ${m + 1}" else "M${m + 1} Finale"
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = when {
                                    isSelectedMeasure -> CandleGoldBright
                                    isPlayingMeasure -> CelestialBlueGlow.copy(alpha = 0.35f)
                                    else -> SanctuaryNavyCard
                                },
                                border = BorderStroke(
                                    1.dp,
                                    when {
                                        isSelectedMeasure -> CandleGoldGlow
                                        isPlayingMeasure -> CelestialBlueGlow
                                        else -> Color.White.copy(alpha = 0.18f)
                                    }
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { selectedMeasure = m }
                                    .testTag("midi_measure_tab_$m")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                                ) {
                                    Text(
                                        text = measureLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelectedMeasure) SanctuaryNavyDeep else Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                // Interactive Dark Navy Piano-Roll Sequencer Grid with Glowing Gold & Celestial Note Blocks
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(
                        text = if (isEs) {
                            "Matriz MIDI • Pasos ${measureStartStep + 1}–$measureEndExclusive de ${arrangement.stepCount} (Toca para editar):"
                        } else {
                            "Piano-Roll Grid • Steps ${measureStartStep + 1}–$measureEndExclusive of ${arrangement.stepCount} (Tap cells to edit):"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = CandleGoldGlow
                    )
                    val gridScroll = rememberScrollState()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(gridScroll)
                            .clip(RoundedCornerShape(16.dp))
                            .background(StudioGridWell)
                            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(16.dp))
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
                                    color = CandleGoldGlow
                                )
                            }
                            for (step in measureStartStep until measureEndExclusive) {
                                val isCurrentPlayhead = seqState.isPlaying && seqState.currentStep == step
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .width(36.dp)
                                        .height(24.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            when {
                                                isCurrentPlayhead -> CandleGoldBright
                                                step % 4 == 0 -> StudioCellBeat
                                                else -> StudioCellIdle
                                            }
                                        )
                                ) {
                                    Text(
                                        text = "${step + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCurrentPlayhead) SanctuaryNavyDeep else Color.White.copy(alpha = 0.85f)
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
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                }
                                for (step in measureStartStep until measureEndExclusive) {
                                    val cellMidi = activeTrack.steps.getOrElse(step) { 0 }
                                    val isSelected = cellMidi == row.midi
                                    val isPlayhead = seqState.isPlaying && seqState.currentStep == step
                                    val bgColor = when {
                                        isSelected && isPlayhead -> Color.White
                                        isSelected -> activeNoteAccent
                                        isPlayhead -> CandleGoldBright.copy(alpha = 0.28f)
                                        step % 4 == 0 -> StudioCellBeat
                                        else -> StudioCellIdle
                                    }
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .width(36.dp)
                                            .height(30.dp)
                                            .clip(RoundedCornerShape(7.dp))
                                            .background(bgColor)
                                            .border(
                                                width = if (isSelected) 1.5.dp else 0.5.dp,
                                                color = when {
                                                    isSelected && isPlayhead -> CandleGoldBright
                                                    isSelected -> Color.White.copy(alpha = 0.72f)
                                                    isPlayhead -> CandleGoldGlow.copy(alpha = 0.7f)
                                                    else -> Color.White.copy(alpha = 0.08f)
                                                },
                                                shape = RoundedCornerShape(7.dp)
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
                                                tint = SanctuaryNavyDeep,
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
                        color = SanctuaryNavyCard,
                        border = BorderStroke(1.dp, CandleGold.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("midi_sequencer_status")
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = CandleGoldGlow,
                            modifier = Modifier.padding(10.dp),
                            textAlign = TextAlign.Start
                        )
                    }
                }

                // Save Offline + Export Standard .MID File Bold Pill Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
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
                                    "Arreglo MIDI de 4 pistas (${arrangement.stepCount} pasos • ${arrangement.tracks.joinToString(", ") { it.instrument.labelEs }})"
                                } else {
                                    "4-Track MIDI Orchestral Arrangement (${arrangement.stepCount} steps • ${arrangement.tracks.joinToString(", ") { it.instrument.labelEn }})"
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
                                "✓ Arreglo completo «${song.title}» guardado 100% offline en tu biblioteca."
                            } else {
                                "✓ Saved full \"${song.title}\" (${arrangement.stepCount}-step 4-track MIDI) offline!"
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CandleGoldBright,
                            contentColor = SanctuaryNavyDeep
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("midi_sequencer_save_offline_button")
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Guardar Offline" else "Save Offline", fontWeight = FontWeight.Bold)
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
                                    "✓ Archivo MIDI completo (${bytes.size} bytes) exportado listo para compartir."
                                } else {
                                    "✓ Exported full Standard MIDI file (${bytes.size} bytes) — ready for DAWs & keyboards!"
                                }
                            }.onFailure { err ->
                                statusBanner = if (isEs) {
                                    "No se pudo exportar .mid: ${err.message}"
                                } else {
                                    "Could not export .mid: ${err.message}"
                                }
                            }
                        },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.2.dp, Color.White.copy(alpha = 0.65f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("midi_sequencer_export_mid_button")
                    ) {
                        Icon(Icons.Rounded.FileDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Exportar .MID" else "Export .MID", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

    if (isSequencerFullscreen) {
        UniversalFullscreenStageDialog(
            title = if (isEs) "Estudio MIDI de 4 Pistas (18 Instrumentos)" else "4-Track MIDI Arranger Studio (18 Instruments)",
            subtitle = "${arrangement.title} • ${arrangement.bpm} BPM • ${arrangement.keySignature}",
            isEs = isEs,
            darkBackdrop = true,
            onDismiss = { isSequencerFullscreen = false },
            testTagPrefix = "midi_sequencer_fullscreen",
            topActions = {
                FilledTonalButton(
                    onClick = {
                        if (seqState.isPlaying) {
                            MidiSequencerEngine.stop()
                        } else {
                            MidiSequencerEngine.play(arrangement)
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (seqState.isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(if (seqState.isPlaying) (if (isEs) "Detener" else "Stop") else (if (isEs) "Tocar" else "Play"))
                }
            }
        ) { _, _ ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    arrangement.tracks.forEachIndexed { idx, trk ->
                        FilterChip(
                            selected = idx == safeTrackIdx,
                            onClick = { selectedTrackIndex = idx },
                            label = { Text("${idx + 1}: ${if (isEs) trk.role.labelEs else trk.role.labelEn}") }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (m in 0 until totalMeasures) {
                        FilterChip(
                            selected = m == safeMeasure,
                            onClick = { selectedMeasure = m },
                            label = { Text("M${m + 1}") }
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = "${arrangement.bpm} BPM",
                        color = CandleGoldGlow,
                        fontWeight = FontWeight.Bold
                    )
                }
                // Full-width horizontal scrollable 16-step piano roll grid for active track
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    pitchRows.forEach { row ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = row.label,
                                color = CandleGoldGlow,
                                fontFamily = FontFamily.Monospace,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.width(34.dp)
                            )
                            for (step in measureStartStep until measureEndExclusive) {
                                val currentMidi = activeTrack.steps.getOrElse(step) { 0 }
                                val isActive = currentMidi == row.midi
                                val isPlayhead = seqState.isPlaying && seqState.currentStep == step
                                Box(
                                    modifier = Modifier
                                        .size(width = 36.dp, height = 32.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            when {
                                                isActive -> activeNoteAccent
                                                isPlayhead -> Color(0xFF3A5B96)
                                                step % 4 == 0 -> StudioCellBeat
                                                else -> StudioCellIdle
                                            }
                                        )
                                        .clickable {
                                            updateActiveTrack { trk ->
                                                val nextSteps = trk.steps.toMutableList()
                                                while (nextSteps.size < arrangement.stepCount) nextSteps.add(0)
                                                nextSteps[step] = if (nextSteps[step] == row.midi) 0 else row.midi
                                                trk.copy(steps = nextSteps)
                                            }
                                            MidiSynthPlayer.playNote(row.midi, activeTrack.instrument)
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isActive) {
                                        Text(
                                            text = row.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SanctuaryNavyDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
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
