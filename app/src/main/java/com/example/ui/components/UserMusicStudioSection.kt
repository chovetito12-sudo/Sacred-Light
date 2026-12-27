package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.community.CommunityBoardRepository
import com.example.data.music.UserCreatedMusicRepository
import com.example.data.music.UserCreatedSong
import com.example.data.offline.InstrumentTablatureRenderer
import com.example.data.offline.OfflineMidiAndTablatureData
import com.example.media.MidiArrangement
import com.example.media.MidiInstrument
import com.example.media.MidiSequencerEngine
import com.example.media.MidiSynthPlayer
import com.example.media.SacredMusicEngine
import com.example.ui.theme.CandleGoldLight
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

/**
 * Interactive In-App Music Creator Studio & Saved/Downloaded Song Library:
 * - Compose songs with lyrics, primary + ensemble instruments, BPM, key signature,
 *   tap-to-play melody note pad, chords & auto-generated/custom tablature.
 * - Save 100% offline in app-private storage.
 * - Share directly to the Faith Community Message Board (with pre-upload auto-moderation)
 *   so other users can preview right on the post and download to their app!
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UserMusicCreatorStudioSection(
    isEs: Boolean,
    onRequestSignIn: () -> Unit = {},
    onOpenCommunitySharedMusic: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()
    val savedSongs by UserCreatedMusicRepository.songs.collectAsStateWithLifecycle()
    val communityRepo = remember(context) { CommunityBoardRepository(context) }

    LaunchedEffect(context) {
        UserCreatedMusicRepository.ensureLoaded(context)
    }

    DisposableEffect(Unit) {
        onDispose {
            if (MidiSynthPlayer.state.value.playingId?.startsWith("user_studio_") == true) {
                MidiSynthPlayer.stop()
            }
        }
    }

    var editingSongId by remember { mutableStateOf<String?>(null) }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var lyrics by remember { mutableStateOf("") }
    var keySignature by remember { mutableStateOf("C Major") }
    var bpm by remember { mutableIntStateOf(98) }
    var primaryInstrument by remember { mutableStateOf(MidiInstrument.ACOUSTIC_GUITAR) }
    var secondaryInstruments by remember { mutableStateOf<Set<MidiInstrument>>(setOf(MidiInstrument.CELESTIAL_HARP)) }
    var chordsLine by remember { mutableStateOf("C - G - Am - F - C - G7 - C") }
    var melodyNotes by remember { mutableStateOf("C4 E4 G4 A4 G4 E4 D4 C4") }
    var tablature by remember {
        mutableStateOf(
            UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
                melodyNotes = "C4 E4 G4 A4 G4 E4 D4 C4",
                chordsLine = "C - G - Am - F - C - G7 - C",
                keySignature = "C Major"
            )
        )
    }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var isErrorStatus by remember { mutableStateOf(false) }
    var isSharing by remember { mutableStateOf(false) }

    var studioMode by remember { mutableIntStateOf(0) } // 0 = 4-Track MIDI Sequencer & Arranger, 1 = Songwriter & Lyrics
    var loadedArrangement by remember { mutableStateOf<MidiArrangement?>(null) }
    var libraryFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Created, 2 = Downloaded
    var transposeSteps by remember { mutableIntStateOf(0) }

    val keysCatalog = remember { listOf("C Major", "G Major", "D Major", "F Major", "A Minor", "E Minor") }
    val tapNotes = remember { listOf("C4", "D4", "E4", "F4", "G4", "A4", "B4", "C5", "D5", "E5", "R") }

    val buildDraftSong: () -> UserCreatedSong = {
        val currentUser = Firebase.auth.currentUser
        val composer = currentUser?.displayName?.takeIf { it.isNotBlank() }
            ?: if (isEs) "Mi Composición" else "My Composition"
        val cleanTab = tablature.trim().ifBlank {
            UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(melodyNotes, chordsLine, keySignature)
        }
        UserCreatedSong(
            id = editingSongId ?: "usong_${System.currentTimeMillis()}",
            title = title.trim().ifBlank { if (isEs) "Mi Canto Sagrado" else "My Sacred Song" },
            composerName = composer,
            lyrics = lyrics.trim(),
            instrument = primaryInstrument.name,
            secondaryInstruments = secondaryInstruments.filter { it != primaryInstrument }.take(4).map { it.name },
            bpm = bpm.coerceIn(50, 180),
            keySignature = keySignature,
            chordsLine = chordsLine.trim(),
            tablature = cleanTab,
            melodyNotes = melodyNotes.trim().ifBlank { "C4 E4 G4 A4 G4 E4 D4 C4" },
            sourceType = UserCreatedSong.SOURCE_CREATED,
            savedAtEpochMs = System.currentTimeMillis()
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("user_music_creator_studio"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Studio Hero Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.LibraryMusic, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isEs) "Estudio de Creación Musical y Comunidad"
                            else "Music Creator Studio & Community Sharing",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Text(
                    text = if (isEs) "Crea y guarda tu propia música sin conexión con letra, instrumentos, notas y tablatura. ¡Compártela en el Tablón Comunitario para que otros la escuchen ahí mismo y la descarguen a su app!"
                    else "Compose & save original faith music offline with lyrics, instruments, playable notes & tablature. Share straight to the Message Board so others can preview right on your post and download it into their app!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                FilledTonalButton(
                    onClick = onOpenCommunitySharedMusic,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("studio_open_community_music_button")
                ) {
                    Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "Explorar Música Compartida en el Tablón"
                        else "Browse & Download Community Shared Music"
                    )
                }
            }
        }

        statusMessage?.let { msg ->
            Surface(
                color = if (isErrorStatus) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("music_studio_status_banner")
            ) {
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isErrorStatus) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        // Studio Mode Switcher: 4-Track MIDI Sequencer & Arranger vs Songwriter & Lyrics
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = studioMode == 0,
                onClick = { studioMode = 0 },
                label = {
                    Text(
                        if (isEs) "Secuenciador MIDI (4 Pistas • 18 Inst.)"
                        else "MIDI Sequencer (4 Tracks • 18 Inst.)"
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("studio_mode_midi_sequencer")
            )
            FilterChip(
                selected = studioMode == 1,
                onClick = { studioMode = 1 },
                label = {
                    Text(
                        if (isEs) "Compositor, Letra y Tab"
                        else "Songwriter, Lyrics & Tab"
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("studio_mode_songwriter")
            )
        }

        if (studioMode == 0) {
            MidiSequencerStudioPanel(
                isEs = isEs,
                initialArrangement = loadedArrangement,
                onArrangementSaved = { saved ->
                    statusMessage = if (isEs) {
                        "✓ Arreglo MIDI «${saved.title}» guardado offline abajo."
                    } else {
                        "✓ Saved 4-track MIDI arrangement \"${saved.title}\" offline below!"
                    }
                    isErrorStatus = false
                }
            )
        } else {
        // Composer Form Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (editingSongId != null) {
                        if (isEs) "Editando Tu Canción" else "Editing Your Song"
                    } else {
                        if (isEs) "Componer Nueva Canción o Himno" else "Compose a New Song or Hymn"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                // Quick Starter Templates
                Text(
                    text = if (isEs) "Plantillas Rápidas de Inicio:" else "Quick Starter Templates:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.secondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(UserCreatedMusicRepository.starterTemplates) { tpl ->
                        FilterChip(
                            selected = false,
                            onClick = {
                                editingSongId = null
                                title = if (isEs) tpl.titleEs else tpl.titleEn
                                lyrics = if (isEs) tpl.lyricsEs else tpl.lyricsEn
                                keySignature = tpl.keySignature
                                bpm = tpl.bpm
                                primaryInstrument = tpl.instrument
                                chordsLine = tpl.chordsLine
                                melodyNotes = tpl.melodyNotes
                                tablature = UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
                                    melodyNotes = tpl.melodyNotes,
                                    chordsLine = tpl.chordsLine,
                                    keySignature = tpl.keySignature
                                )
                                statusMessage = if (isEs) "Plantilla cargada. ¡Edita la letra, notas e instrumentos a tu gusto!" else "Starter template loaded—customize lyrics, notes, instruments & tab!"
                                isErrorStatus = false
                            },
                            label = { Text(if (isEs) tpl.labelEs else tpl.labelEn) },
                            modifier = Modifier.testTag("music_template_${tpl.id}")
                        )
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(if (isEs) "Título de la Canción / Himno *" else "Song / Hymn Title *") },
                    placeholder = { Text(if (isEs) "Ej. Canto de Esperanza y Paz" else "e.g., Hymn of Peace & Gratitude") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_title_input")
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(if (isEs) "Nota o Historia de la Canción (Opcional)" else "Song Story / Dedication (Optional)") },
                    placeholder = { Text(if (isEs) "Comparte qué inspiró tu canción..." else "Share what inspired your song for the community...") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                // Key Signature & BPM Row
                Text(
                    text = if (isEs) "Tonalidad y Tempo ($bpm BPM):" else "Key Signature & Tempo ($bpm BPM):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(keysCatalog) { keyName ->
                        FilterChip(
                            selected = keySignature == keyName,
                            onClick = { keySignature = keyName },
                            label = { Text(keyName) }
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Velocidad (BPM):" else "Tempo (BPM):",
                        style = MaterialTheme.typography.labelMedium
                    )
                    IconButton(onClick = { bpm = (bpm - 6).coerceAtLeast(56) }) {
                        Icon(Icons.Rounded.Remove, contentDescription = "Slower tempo")
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "$bpm BPM",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    IconButton(onClick = { bpm = (bpm + 6).coerceAtMost(176) }) {
                        Icon(Icons.Rounded.Add, contentDescription = "Faster tempo")
                    }
                }

                // Primary Instrument Selector
                Text(
                    text = if (isEs) "Instrumento Principal (Reproducción y Tablatura):" else "Primary Instrument (Audio & Tablature):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = primaryInstrument == inst,
                            onClick = {
                                primaryInstrument = inst
                                MidiSynthPlayer.setInstrument(inst)
                            },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                            modifier = Modifier.testTag("music_creator_inst_${inst.name.lowercase()}")
                        )
                    }
                }

                // Ensemble / Accompanying Instruments
                Text(
                    text = if (isEs) "Instrumentos de Acompañamiento (Opcional, hasta 3):" else "Accompanying Ensemble Instruments (Optional, up to 3):",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MidiInstrument.entries.filter { it != primaryInstrument }) { inst ->
                        val picked = inst in secondaryInstruments
                        FilterChip(
                            selected = picked,
                            onClick = {
                                secondaryInstruments = if (picked) {
                                    secondaryInstruments - inst
                                } else if (secondaryInstruments.size < 3) {
                                    secondaryInstruments + inst
                                } else {
                                    secondaryInstruments
                                }
                            },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) }
                        )
                    }
                }

                // Lyrics Editor
                OutlinedTextField(
                    value = lyrics,
                    onValueChange = { lyrics = it },
                    label = { Text(if (isEs) "Letra Completa de Tu Canción *" else "Full Song Lyrics *") },
                    placeholder = {
                        Text(
                            if (isEs) "Estrofa 1:\n...\n\nCoro:\n..."
                            else "Verse 1:\n...\n\nChorus:\n..."
                        )
                    },
                    minLines = 4,
                    maxLines = 10,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_lyrics_input")
                )

                // Interactive Tap-to-Compose Melody Pad
                Text(
                    text = if (isEs) "Teclado Musical Táctil (Toca notas para agregar y escuchar):"
                    else "Tap-to-Compose Melody Pad (Tap notes to hear & add):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    tapNotes.forEach { noteToken ->
                        FilledTonalButton(
                            onClick = {
                                melodyNotes = (melodyNotes.trim() + " " + noteToken).trim()
                                val singleEv = MidiSynthPlayer.parseNoteStringToMidi(noteToken)
                                if (singleEv.isNotEmpty() && singleEv.first().midiNote > 0) {
                                    SacredMusicEngine.stop()
                                    MidiSynthPlayer.playSequence(
                                        id = "user_studio_tap_$noteToken",
                                        events = singleEv,
                                        bpm = 135,
                                        instrument = primaryInstrument
                                    )
                                }
                            },
                            modifier = Modifier.testTag("music_pad_note_$noteToken")
                        ) {
                            Text(if (noteToken == "R") (if (isEs) "Pausa" else "Rest") else noteToken)
                        }
                    }
                    OutlinedButton(
                        onClick = {
                            val parts = melodyNotes.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
                            melodyNotes = parts.dropLast(1).joinToString(" ")
                        }
                    ) {
                        Icon(Icons.Rounded.Backspace, contentDescription = "Undo last note", modifier = Modifier.size(16.dp))
                    }
                }

                OutlinedTextField(
                    value = melodyNotes,
                    onValueChange = { melodyNotes = it },
                    label = { Text(if (isEs) "Secuencia de Notas Reproducibles (MIDI)" else "Playable Melody Notes (MIDI)") },
                    singleLine = false,
                    maxLines = 3,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_notes_input")
                )

                OutlinedTextField(
                    value = chordsLine,
                    onValueChange = { chordsLine = it },
                    label = { Text(if (isEs) "Progresión de Acordes (ej. C - G - Am - F)" else "Chord Progression (e.g., C - G - Am - F)") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_chords_input")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isEs) "Tablatura:" else "Tablature:",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    TextButton(
                        onClick = {
                            tablature = UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
                                melodyNotes = melodyNotes,
                                chordsLine = chordsLine,
                                keySignature = keySignature
                            )
                        },
                        modifier = Modifier.testTag("music_auto_generate_tab_button")
                    ) {
                        Icon(Icons.Rounded.AutoFixHigh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Auto-Generar Tablatura" else "Auto-Build Tab from Notes")
                    }
                }

                OutlinedTextField(
                    value = tablature,
                    onValueChange = { tablature = it },
                    label = { Text(if (isEs) "Tablatura de Guitarra / Instrumento" else "Guitar / Instrument Tablature") },
                    minLines = 4,
                    maxLines = 8,
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_tab_input")
                )

                // Live Preview + Save Offline + Share to Community Board Buttons
                val previewId = "user_studio_draft_preview"
                val isPreviewingDraft = playback.isPlaying && playback.playingId == previewId

                if (isPreviewingDraft && playback.totalSteps > 0) {
                    val progress = ((playback.currentStepIndex + 1).toFloat() / playback.totalSteps.toFloat()).coerceIn(0f, 1f)
                    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            if (isPreviewingDraft) {
                                MidiSynthPlayer.stop()
                            } else {
                                val events = MidiSynthPlayer.parseNoteStringToMidi(melodyNotes)
                                if (events.isNotEmpty()) {
                                    SacredMusicEngine.stop()
                                    MidiSynthPlayer.playSequence(
                                        id = previewId,
                                        events = events,
                                        bpm = bpm,
                                        instrument = primaryInstrument
                                    )
                                } else {
                                    statusMessage = if (isEs) "Agrega al menos una nota (ej. C4 E4 G4) para escuchar." else "Add at least one melody note (e.g., C4 E4 G4) to preview."
                                    isErrorStatus = true
                                }
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("music_creator_preview_button")
                    ) {
                        Icon(
                            imageVector = if (isPreviewingDraft) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isPreviewingDraft) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Preview"))
                    }

                    Button(
                        onClick = {
                            if (title.isBlank()) {
                                statusMessage = if (isEs) "Escribe un título para guardar tu canción." else "Please enter a song title before saving."
                                isErrorStatus = true
                                return@Button
                            }
                            val saved = buildDraftSong()
                            UserCreatedMusicRepository.saveSong(context, saved)
                            editingSongId = null
                            statusMessage = if (isEs) "✓ «${saved.title}» guardada en tu app 100% sin conexión." else "✓ Saved \"${saved.title}\" offline inside your app!"
                            isErrorStatus = false
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("music_creator_save_offline_button")
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Guardar en App" else "Save Offline")
                    }
                }

                Button(
                    onClick = {
                        if (Firebase.auth.currentUser == null) {
                            statusMessage = if (isEs) "Inicia sesión con Google para compartir tu música en el Tablón Comunitario." else "Sign in with Google to share your song on the Community Message Board."
                            isErrorStatus = true
                            onRequestSignIn()
                            return@Button
                        }
                        if (title.isBlank() || lyrics.isBlank()) {
                            statusMessage = if (isEs) "Ingresa título y letra de fe para compartir en el Tablón." else "Please add a song title and wholesome faith lyrics to share on the Message Board."
                            isErrorStatus = true
                            return@Button
                        }
                        val song = buildDraftSong()
                        UserCreatedMusicRepository.saveSong(context, song)
                        isSharing = true
                        scope.launch {
                            communityRepo.shareMusicPost(
                                title = song.title,
                                description = description.trim(),
                                lyrics = song.lyrics,
                                instrument = song.instrument,
                                secondaryInstruments = song.secondaryInstruments,
                                bpm = song.bpm,
                                keySignature = song.keySignature,
                                chordsLine = song.chordsLine,
                                tablature = song.tablature,
                                melodyNotes = song.melodyNotes,
                                isEs = isEs
                            ).onSuccess {
                                isSharing = false
                                editingSongId = null
                                statusMessage = if (isEs) {
                                    "✓ ¡«${song.title}» guardada y publicada en el Tablón Comunitario! Otros usuarios ya pueden escucharla y descargarla a su app."
                                } else {
                                    "✓ \"${song.title}\" saved & shared to the Message Board! Others can now preview it right on your post and download it to their app."
                                }
                                isErrorStatus = false
                            }.onFailure { err ->
                                isSharing = false
                                statusMessage = err.message ?: if (isEs) "No se pudo compartir la canción." else "Could not share song."
                                isErrorStatus = true
                            }
                        }
                    },
                    enabled = !isSharing,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("music_creator_share_board_button")
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isSharing) {
                            if (isEs) "Verificando y Publicando..." else "Auto-Checking & Sharing..."
                        } else {
                            if (isEs) "Guardar y Compartir en el Tablón Comunitario"
                            else "Save & Share to Community Message Board"
                        }
                    )
                }
            }
        }
        }

        // Saved & Downloaded Offline Songs Shelf
        val filteredSaved = remember(savedSongs, libraryFilter) {
            when (libraryFilter) {
                1 -> savedSongs.filter { it.sourceType == UserCreatedSong.SOURCE_CREATED }
                2 -> savedSongs.filter { it.sourceType == UserCreatedSong.SOURCE_DOWNLOADED }
                else -> savedSongs
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isEs) "Mi Música Guardada y Descargada (${savedSongs.size})"
                else "My Saved & Downloaded Songs (${savedSongs.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { transposeSteps = (transposeSteps - 1).coerceAtLeast(-5) }) {
                    Icon(Icons.Rounded.Remove, contentDescription = "Transpose down")
                }
                Text(
                    text = if (transposeSteps >= 0) "+$transposeSteps" else "$transposeSteps",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = { transposeSteps = (transposeSteps + 1).coerceAtMost(7) }) {
                    Icon(Icons.Rounded.Add, contentDescription = "Transpose up")
                }
            }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = libraryFilter == 0,
                    onClick = { libraryFilter = 0 },
                    label = { Text(if (isEs) "Todas (${savedSongs.size})" else "All (${savedSongs.size})") }
                )
            }
            item {
                val createdCount = savedSongs.count { it.sourceType == UserCreatedSong.SOURCE_CREATED }
                FilterChip(
                    selected = libraryFilter == 1,
                    onClick = { libraryFilter = 1 },
                    label = { Text(if (isEs) "Mis Creaciones ($createdCount)" else "My Creations ($createdCount)") }
                )
            }
            item {
                val dlCount = savedSongs.count { it.sourceType == UserCreatedSong.SOURCE_DOWNLOADED }
                FilterChip(
                    selected = libraryFilter == 2,
                    onClick = { libraryFilter = 2 },
                    leadingIcon = { Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Descargadas ($dlCount)" else "Downloaded ($dlCount)") }
                )
            }
        }

        if (filteredSaved.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (isEs) "Aún no tienes canciones guardadas aquí." else "No saved songs here yet!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "Usa una plantilla rápida arriba para crear tu primera canción con letra y tablatura, o descarga música compartida en el Tablón Comunitario."
                        else "Tap a Quick Starter Template above to compose your first song with lyrics & tablature, or download songs shared by fellow musicians on the Community Board!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        filteredSaved.forEach { song ->
            SavedUserSongCard(
                song = song,
                isEs = isEs,
                transposeSteps = transposeSteps,
                playback = playback,
                onEdit = {
                    val decodedArr = MidiArrangement.fromJson(song.arrangementJson)
                    if (decodedArr != null) {
                        loadedArrangement = decodedArr
                        studioMode = 0
                        statusMessage = if (isEs) {
                            "Arreglo MIDI «${song.title}» cargado en el Secuenciador de 4 pistas."
                        } else {
                            "Loaded \"${song.title}\" into the 4-Track MIDI Sequencer above!"
                        }
                        isErrorStatus = false
                    } else {
                        editingSongId = song.id
                        title = song.title
                        lyrics = song.lyrics
                        keySignature = song.keySignature
                        bpm = song.bpm
                        primaryInstrument = song.primaryMidiInstrument()
                        secondaryInstruments = song.ensembleInstruments().toSet()
                        chordsLine = song.chordsLine
                        melodyNotes = song.melodyNotes
                        tablature = song.tablature
                        studioMode = 1
                        statusMessage = if (isEs) "Canción cargada en el editor arriba." else "Loaded \"${song.title}\" into the studio editor above."
                        isErrorStatus = false
                    }
                },
                onShare = {
                    if (Firebase.auth.currentUser == null) {
                        statusMessage = if (isEs) "Inicia sesión con Google para compartir en el Tablón." else "Sign in with Google to share on the Message Board."
                        isErrorStatus = true
                        onRequestSignIn()
                    } else {
                        scope.launch {
                            communityRepo.shareMusicPost(
                                title = song.title,
                                description = if (isEs) "Compartida desde mi Estudio Musical" else "Shared from my Music Studio",
                                lyrics = song.lyrics.ifBlank { song.title },
                                instrument = song.instrument,
                                secondaryInstruments = song.secondaryInstruments,
                                bpm = song.bpm,
                                keySignature = song.keySignature,
                                chordsLine = song.chordsLine,
                                tablature = song.tablature,
                                melodyNotes = song.melodyNotes,
                                isEs = isEs
                            ).onSuccess {
                                statusMessage = if (isEs) "✓ «${song.title}» compartida en el Tablón Comunitario." else "✓ Shared \"${song.title}\" to the Community Message Board!"
                                isErrorStatus = false
                            }.onFailure { err ->
                                statusMessage = err.message ?: "Could not share."
                                isErrorStatus = true
                            }
                        }
                    }
                },
                onDelete = {
                    UserCreatedMusicRepository.deleteSong(context, song.id)
                }
            )
        }
    }
}

@Composable
private fun SavedUserSongCard(
    song: UserCreatedSong,
    isEs: Boolean,
    transposeSteps: Int,
    playback: com.example.media.MidiPlaybackState,
    onEdit: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    var expanded by remember(song.id) { mutableStateOf(false) }
    var activeInstrument by remember(song.id) { mutableStateOf(song.primaryMidiInstrument()) }
    val playId = "user_studio_saved_${song.id}"
    val isPlayingThis = playback.isPlaying && playback.playingId == playId

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isPlayingThis) 1.5.dp else 1.dp,
            color = if (isPlayingThis) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_user_song_card_${song.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = if (song.sourceType == UserCreatedSong.SOURCE_DOWNLOADED) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (song.sourceType == UserCreatedSong.SOURCE_DOWNLOADED) {
                                    if (isEs) "Descargada • Offline" else "Downloaded • Offline"
                                } else {
                                    if (isEs) "Mi Creación • Offline" else "My Creation • Offline"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "${song.keySignature} • ${song.bpm} BPM",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Text(
                        text = song.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    val instLabel = if (isEs) activeInstrument.labelEs else activeInstrument.labelEn
                    val ensembleText = song.ensembleInstruments().joinToString(", ") { if (isEs) it.labelEs else it.labelEn }
                    Text(
                        text = buildString {
                            append(song.composerName)
                            append(" • ")
                            append(instLabel)
                            if (ensembleText.isNotBlank()) append(" (+ $ensembleText)")
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                FilledTonalButton(
                    onClick = {
                        val decodedArr = MidiArrangement.fromJson(song.arrangementJson)
                        if (decodedArr != null) {
                            if (MidiSequencerEngine.state.value.isPlaying) {
                                MidiSequencerEngine.stop()
                            } else {
                                MidiSequencerEngine.play(decodedArr, loop = false)
                            }
                        } else if (isPlayingThis) {
                            MidiSynthPlayer.stop()
                        } else {
                            val events = MidiSynthPlayer.parseNoteStringToMidi(song.melodyNotes)
                            if (events.isNotEmpty()) {
                                SacredMusicEngine.stop()
                                MidiSynthPlayer.playSequence(
                                    id = playId,
                                    events = events,
                                    bpm = song.bpm,
                                    instrument = activeInstrument
                                )
                            }
                        }
                    },
                    modifier = Modifier.testTag("saved_song_play_${song.id}")
                ) {
                    Icon(
                        imageVector = if (isPlayingThis) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(if (isPlayingThis) (if (isEs) "Detener" else "Stop") else (if (isEs) "Oír" else "Play"))
                }
            }

            if (isPlayingThis && playback.totalSteps > 0) {
                val progress = ((playback.currentStepIndex + 1).toFloat() / playback.totalSteps.toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { expanded = !expanded }) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        if (expanded) {
                            if (isEs) "Ocultar Letra y Tablatura ▲" else "Hide Lyrics & Tablature ▲"
                        } else {
                            if (isEs) "Ver Letra, Instrumentos y Tablatura ▼" else "Show Lyrics, Instruments & Tab ▼"
                        }
                    )
                }
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Rounded.Edit, contentDescription = if (isEs) "Editar canción" else "Edit song")
                    }
                    IconButton(onClick = onShare) {
                        Icon(Icons.Rounded.Share, contentDescription = if (isEs) "Compartir en Tablón" else "Share to Message Board")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Rounded.Delete, contentDescription = if (isEs) "Eliminar canción" else "Delete song")
                    }
                }
            }

            if (expanded) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = activeInstrument == inst,
                            onClick = {
                                activeInstrument = inst
                                MidiSynthPlayer.setInstrument(inst)
                            },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) }
                        )
                    }
                }

                if (song.lyrics.isNotBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (isEs) "Letra:" else "Lyrics:",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(text = song.lyrics, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                val transposedChords = remember(song.chordsLine, transposeSteps) {
                    OfflineMidiAndTablatureData.transposeChords(song.chordsLine, transposeSteps)
                }
                val renderedTab = remember(song.id, activeInstrument, transposedChords, isEs) {
                    InstrumentTablatureRenderer.formatTablatureForInstrument(
                        instrument = activeInstrument,
                        guitarTab = song.tablature.ifBlank {
                            UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
                                song.melodyNotes,
                                transposedChords,
                                song.keySignature
                            )
                        },
                        chordsText = transposedChords,
                        pianoNotes = song.melodyNotes,
                        isEs = isEs
                    )
                }
                Surface(
                    color = CandleGoldLight.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = InstrumentTablatureRenderer.headerForInstrument(activeInstrument, isEs),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        if (transposedChords.isNotBlank()) {
                            Text(
                                text = "${if (isEs) "Acordes:" else "Chords:"} $transposedChords",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = renderedTab,
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}
