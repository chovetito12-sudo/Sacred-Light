package com.example.ui.components

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Piano
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.offline.OfflineMidiAndTablatureData
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.example.media.SacredMusicEngine
import com.example.ui.theme.CandleGoldLight
import org.json.JSONArray
import org.json.JSONObject

@Composable
fun InlineHymnTablatureDrawer(
    hymnId: String,
    title: String,
    keyOrTone: String,
    isEs: Boolean
) {
    var showTab by remember(hymnId) { mutableStateOf(false) }
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()
    val sheet = remember(hymnId, title, keyOrTone) {
        OfflineMidiAndTablatureData.tablatureForSacredHymn(hymnId, title, keyOrTone)
    }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        TextButton(
            onClick = { showTab = !showTab },
            modifier = Modifier.testTag("music_hymn_tab_toggle_$hymnId")
        ) {
            Icon(Icons.Rounded.MusicNote, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(4.dp))
            Text(
                if (showTab) {
                    if (isEs) "Ocultar Tablatura e Instrumentos ▲" else "Hide Tablature & Instruments ▲"
                } else {
                    if (isEs) "Ver Tablatura y Cambiar Instrumento ▼" else "Show Tablature & Change Instrument ▼"
                }
            )
        }
        if (showTab) {
            val renderedTab = remember(hymnId, playback.instrument, isEs) {
                com.example.data.offline.InstrumentTablatureRenderer.formatTablatureForInstrument(
                    instrument = playback.instrument,
                    guitarTab = sheet.guitarTab,
                    chordsText = sheet.chords,
                    pianoNotes = sheet.pianoNotes,
                    isEs = isEs
                )
            }
            Surface(
                color = CandleGoldLight.copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(MidiInstrument.entries) { inst ->
                            FilterChip(
                                selected = playback.instrument == inst,
                                onClick = { MidiSynthPlayer.setInstrument(inst) },
                                label = { Text(if (isEs) inst.labelEs else inst.labelEn) }
                            )
                        }
                    }
                    Text(
                        text = com.example.data.offline.InstrumentTablatureRenderer.headerForInstrument(playback.instrument, isEs),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = sheet.chords,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = renderedTab,
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun SacredMidiSanctuaryTab(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }
    var filterMode by remember { mutableIntStateOf(0) } // 0 = All, 1 = Classics, 2 = Lesser-Known Gems
    val allPieces = OfflineMidiAndTablatureData.sacredMidiLibrary
    val hiddenCount = remember(allPieces) { allPieces.count { it.isLesserKnown } }
    val classicCount = allPieces.size - hiddenCount

    DisposableEffect(Unit) {
        onDispose {
            if (MidiSynthPlayer.state.value.playingId?.startsWith("midi_lib_") == true) {
                MidiSynthPlayer.stop()
            }
        }
    }

    val filtered = remember(searchQuery, filterMode, isEs) {
        val q = searchQuery.trim()
        allPieces.filter { p ->
            val matchFilter = when (filterMode) {
                1 -> !p.isLesserKnown
                2 -> p.isLesserKnown
                else -> true
            }
            val matchQ = q.isEmpty() ||
                p.titleEn.contains(q, ignoreCase = true) ||
                p.titleEs.contains(q, ignoreCase = true) ||
                p.composerEra.contains(q, ignoreCase = true) ||
                p.categoryEn.contains(q, ignoreCase = true) ||
                p.categoryEs.contains(q, ignoreCase = true)
            matchFilter && matchQ
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.Piano, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Santuario MIDI Católico y Cristiano (${allPieces.size} Obras Sin Conexión)"
                        else "Catholic & Christian MIDI Sanctuary (${allPieces.size} Offline Works)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Cantos gregorianos conocidos y joyas históricas poco conocidas con sintetizador MIDI real (Órgano, Guitarra, Piano, Arpa, Coro y Campanas) + tablaturas."
                    else "Known Gregorian chants, beloved Catholic hymns & lesser-known historic gems with live offline MIDI synthesis (Pipe Organ, Guitar, Piano, Harp, Choir & Bells) + guitar/piano tablature.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) "Instrumento MIDI Activo:" else "Active MIDI Instrument:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = playback.instrument == inst,
                            onClick = { MidiSynthPlayer.setInstrument(inst) },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                            modifier = Modifier.testTag("midi_instrument_${inst.name.lowercase()}")
                        )
                    }
                }
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar MIDI (Pange Lingua, Salve Regina, Sub Tuum, Rorate Caeli, Mozart)..."
                    else "Search MIDI works (Pange Lingua, Salve Regina, Sub Tuum, Rorate Caeli, Mozart)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("midi_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = filterMode == 0,
                    onClick = { filterMode = 0 },
                    label = { Text(if (isEs) "Todas (${allPieces.size})" else "All (${allPieces.size})") }
                )
            }
            item {
                FilterChip(
                    selected = filterMode == 1,
                    onClick = { filterMode = 1 },
                    label = { Text(if (isEs) "Clásicas ($classicCount)" else "Well-Known ($classicCount)") }
                )
            }
            item {
                FilterChip(
                    selected = filterMode == 2,
                    onClick = { filterMode = 2 },
                    label = { Text(if (isEs) "Joyas Poco Conocidas ($hiddenCount)" else "Lesser-Known Gems ($hiddenCount)") }
                )
            }
        }

        filtered.forEach { piece ->
            val playId = "midi_lib_${piece.id}"
            val isThisPlaying = playback.isPlaying && playback.playingId == playId
            var showTab by remember(piece.id) { mutableStateOf(false) }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = if (isThisPlaying) 1.5.dp else 1.dp,
                    color = if (isThisPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("midi_card_${piece.id}")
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
                                    color = if (piece.isLesserKnown) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (piece.isLesserKnown) {
                                            if (isEs) "Joya Histórica" else "Hidden Gem"
                                        } else {
                                            if (isEs) piece.categoryEs else piece.categoryEn
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "${piece.keySignature} • ${piece.bpm} BPM",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Text(
                                text = if (isEs) piece.titleEs else piece.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = piece.composerEra,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                if (isThisPlaying) {
                                    MidiSynthPlayer.stop()
                                } else {
                                    SacredMusicEngine.stop()
                                    MidiSynthPlayer.playSequence(
                                        id = playId,
                                        events = piece.toMidiEvents(),
                                        bpm = piece.bpm,
                                        instrument = playback.instrument,
                                        loop = false
                                    )
                                }
                            },
                            modifier = Modifier.testTag("midi_play_${piece.id}")
                        ) {
                            Icon(
                                imageVector = if (isThisPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isThisPlaying) (if (isEs) "Detener" else "Stop") else "MIDI")
                        }
                    }

                    if (isThisPlaying && playback.totalSteps > 0) {
                        val progress = ((playback.currentStepIndex + 1).toFloat() / playback.totalSteps.toFloat()).coerceIn(0f, 1f)
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    TextButton(
                        onClick = { showTab = !showTab }
                    ) {
                        Text(
                            if (showTab) (if (isEs) "Ocultar Tablatura y Piano ▲" else "Hide Guitar Tab & Piano Notes ▲")
                            else (if (isEs) "Ver Tablatura de Guitarra y Notas de Piano ▼" else "Show Guitar Tab & Piano Notes ▼")
                        )
                    }

                    if (showTab) {
                        Surface(
                            color = CandleGoldLight.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "${if (isEs) "Acordes:" else "Chords:"} ${piece.chordsLine}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = piece.guitarTab,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontFamily = FontFamily.Monospace,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${if (isEs) "Piano / Notas:" else "Piano / Notes:"} ${piece.pianoNotes}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                var showMidiFullscreen by remember(piece.id) { mutableStateOf(false) }
                                FullscreenActionChip(
                                    isEs = isEs,
                                    onClick = { showMidiFullscreen = true },
                                    labelEn = "Fullscreen Score & Tab",
                                    labelEs = "Partitura y Tab Pantalla Completa",
                                    testTag = "midi_fullscreen_btn_${piece.id}"
                                )
                                if (showMidiFullscreen) {
                                    val midiPlayId = "midi_lib_${piece.id}"
                                    val playingMidi = playback.isPlaying && playback.playingId == midiPlayId
                                    FullscreenTablatureViewerDialog(
                                        title = if (isEs) piece.titleEs else piece.titleEn,
                                        subtitle = "${piece.composerEra} • ${piece.keySignature} • ${piece.bpm} BPM",
                                        chords = piece.chordsLine,
                                        guitarTab = piece.guitarTab,
                                        pianoNotes = piece.pianoNotes,
                                        isEs = isEs,
                                        isPlaying = playingMidi,
                                        onTogglePlay = {
                                            if (playingMidi) {
                                                MidiSynthPlayer.stop()
                                            } else {
                                                SacredMusicEngine.stop()
                                                MidiSynthPlayer.playSequence(
                                                    id = midiPlayId,
                                                    events = piece.toMidiEvents(),
                                                    bpm = piece.bpm,
                                                    instrument = playback.instrument
                                                )
                                            }
                                        },
                                        onDismiss = { showMidiFullscreen = false }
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

private data class CustomUserTab(
    val id: String,
    val title: String,
    val chordsAndTab: String,
    val melodyNotes: String
)

private const val PREF_CUSTOM_TABS = "sacred_light_custom_tabs_v1"

private fun loadCustomTabs(context: Context): List<CustomUserTab> {
    val raw = context.getSharedPreferences(PREF_CUSTOM_TABS, Context.MODE_PRIVATE)
        .getString("tabs_json", null) ?: return emptyList()
    return runCatching {
        val arr = JSONArray(raw)
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            CustomUserTab(
                id = o.optString("id"),
                title = o.optString("title"),
                chordsAndTab = o.optString("chordsAndTab"),
                melodyNotes = o.optString("melodyNotes")
            )
        }
    }.getOrDefault(emptyList())
}

private fun saveCustomTabs(context: Context, list: List<CustomUserTab>) {
    val arr = JSONArray()
    list.forEach { t ->
        arr.put(
            JSONObject()
                .put("id", t.id)
                .put("title", t.title)
                .put("chordsAndTab", t.chordsAndTab)
                .put("melodyNotes", t.melodyNotes)
        )
    }
    context.getSharedPreferences(PREF_CUSTOM_TABS, Context.MODE_PRIVATE)
        .edit()
        .putString("tabs_json", arr.toString())
        .apply()
}

@Composable
fun UniversalTablatureStudioTab(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()
    var transposeSteps by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    var customTitle by remember { mutableStateOf("") }
    var customTabText by remember { mutableStateOf("Chords: C - G - Am - F\ne|--0--1--3--5--3--1--0--|\nB|--1--------------------|") }
    var customNotesText by remember { mutableStateOf("C4 E4 G4 A4 G4 E4 D4 C4") }
    var savedCustomTabs by remember { mutableStateOf(loadCustomTabs(context)) }

    val catalog = OfflineMidiAndTablatureData.standaloneTablatureLibrary
    val filtered = remember(searchQuery, isEs) {
        val q = searchQuery.trim()
        if (q.isEmpty()) catalog else catalog.filter { s ->
            s.titleEn.contains(q, ignoreCase = true) ||
                s.titleEs.contains(q, ignoreCase = true) ||
                s.artistOrTradition.contains(q, ignoreCase = true)
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Custom Tablature Studio & Offline Transposer/Player
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("custom_tablature_studio_card")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isEs) "Estudio de Tablaturas Sin Conexión (Para Cualquier Canción)"
                    else "Offline Tablature Studio & Transposer (For Any Song!)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = if (isEs) "Agrega y guarda tablaturas de cualquier himno o canción que no esté en la app, transpon acordes (+/- semitonos) y escucha tus notas sin conexión."
                    else "Create and save guitar/piano tablature for any song not yet in the app, transpose chords (+/- semitones), and hear your melody notes offline!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Transponer Acordes:" else "Transpose Chords:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    IconButton(
                        onClick = { transposeSteps = (transposeSteps - 1).coerceAtLeast(-5) },
                        modifier = Modifier.testTag("tab_transpose_down")
                    ) {
                        Icon(Icons.Rounded.Remove, contentDescription = "Transpose down")
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = if (transposeSteps > 0) "+$transposeSteps" else "$transposeSteps",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    IconButton(
                        onClick = { transposeSteps = (transposeSteps + 1).coerceAtMost(7) },
                        modifier = Modifier.testTag("tab_transpose_up")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Transpose up")
                    }
                    if (transposeSteps != 0) {
                        TextButton(onClick = { transposeSteps = 0 }) {
                            Text(if (isEs) "Reiniciar" else "Reset")
                        }
                    }
                }

                Text(
                    text = if (isEs) "Instrumento de Reproducción y Tablatura (${MidiInstrument.entries.size} Instrumentos):"
                    else "Instrument for Audio & Tablature (${MidiInstrument.entries.size} Instruments):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.testTag("tablature_studio_instrument_row")
                ) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = playback.instrument == inst,
                            onClick = { MidiSynthPlayer.setInstrument(inst) },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                            modifier = Modifier.testTag("tablature_inst_${inst.name}")
                        )
                    }
                }

                OutlinedTextField(
                    value = customTitle,
                    onValueChange = { customTitle = it },
                    label = { Text(if (isEs) "Título de Tu Canción / Himno" else "Your Song / Hymn Title") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = customTabText,
                    onValueChange = { customTabText = it },
                    label = { Text(if (isEs) "Tablatura de Guitarra / Acordes" else "Guitar Tablature / Chords") },
                    minLines = 3,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = customNotesText,
                    onValueChange = { customNotesText = it },
                    label = { Text(if (isEs) "Notas para Reproducir (ej. C4 D4 E4 G4 A4 G4)" else "Playable Melody Notes (e.g., C4 D4 E4 G4 A4 G4)") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val customPlayId = "custom_tab_preview"
                    val isPlayingCustom = playback.isPlaying && playback.playingId == customPlayId
                    FilledTonalButton(
                        onClick = {
                            if (isPlayingCustom) {
                                MidiSynthPlayer.stop()
                            } else {
                                val events = MidiSynthPlayer.parseNoteStringToMidi(customNotesText)
                                if (events.isNotEmpty()) {
                                    SacredMusicEngine.stop()
                                    MidiSynthPlayer.playSequence(
                                        id = customPlayId,
                                        events = events,
                                        bpm = 96,
                                        instrument = playback.instrument
                                    )
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (isPlayingCustom) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isPlayingCustom) (if (isEs) "Detener" else "Stop") else (if (isEs) "Probar Notas" else "Play Notes"))
                    }
                    Button(
                        onClick = {
                            if (customTitle.isNotBlank()) {
                                val entry = CustomUserTab(
                                    id = "ct_${System.currentTimeMillis()}",
                                    title = customTitle.trim(),
                                    chordsAndTab = customTabText.trim(),
                                    melodyNotes = customNotesText.trim()
                                )
                                val updated = listOf(entry) + savedCustomTabs
                                savedCustomTabs = updated
                                saveCustomTabs(context, updated)
                                customTitle = ""
                            }
                        },
                        enabled = customTitle.isNotBlank(),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("save_custom_tab_button")
                    ) {
                        Text(if (isEs) "Guardar Sin Conexión" else "Save Offline Tab")
                    }
                }

                if (savedCustomTabs.isNotEmpty()) {
                    Text(
                        text = if (isEs) "Mis Tablaturas Guardadas (${savedCustomTabs.size})" else "My Saved Offline Tabs (${savedCustomTabs.size})",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    savedCustomTabs.forEach { ct ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(ct.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    IconButton(
                                        onClick = {
                                            val updated = savedCustomTabs.filterNot { it.id == ct.id }
                                            savedCustomTabs = updated
                                            saveCustomTabs(context, updated)
                                        }
                                    ) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Delete custom tab")
                                    }
                                }
                                Text(
                                    text = OfflineMidiAndTablatureData.transposeChords(ct.chordsAndTab, transposeSteps),
                                    style = MaterialTheme.typography.bodySmall,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    }
                }
            }
        }

        // Additional 16-Song Universal Tablature Library
        Text(
            text = if (isEs) "Biblioteca Extra de Tablaturas (${catalog.size} Himnos y Cantos Adicionales)"
            else "Bonus Sacred Tablature Library (${catalog.size} Additional Songs Not in Main List)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar tablaturas (La Guadalupana, Pescador de Hombres, Bach, Greensleeves)..."
                    else "Search tablature library (How Great Thou Art, Bach, Greensleeves, La Guadalupana)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("standalone_tabs_search_input")
        )

        filtered.forEach { tab ->
            val playId = "standalone_tab_${tab.id}"
            val isThisPlaying = playback.isPlaying && playback.playingId == playId
            val transposedChords = remember(tab.chordsProgression, transposeSteps) {
                OfflineMidiAndTablatureData.transposeChords(tab.chordsProgression, transposeSteps)
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("standalone_tab_card_${tab.id}")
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) tab.titleEs else tab.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${tab.artistOrTradition} • ${tab.keySignature} • ${tab.capo}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                if (isThisPlaying) {
                                    MidiSynthPlayer.stop()
                                } else {
                                    val events = MidiSynthPlayer.parseNoteStringToMidi(tab.playableNoteString)
                                    SacredMusicEngine.stop()
                                    MidiSynthPlayer.playSequence(
                                        id = playId,
                                        events = events,
                                        bpm = 96,
                                        instrument = playback.instrument
                                    )
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isThisPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isThisPlaying) (if (isEs) "Detener" else "Stop") else (if (isEs) "Oír" else "Hear"))
                        }
                    }

                    Text(
                        text = "${if (isEs) "Rasgueo:" else "Strum:"} ${tab.strummingPattern}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )

                    val renderedInstrumentTab = remember(tab.id, playback.instrument, transposedChords, isEs) {
                        com.example.data.offline.InstrumentTablatureRenderer.formatTablatureForInstrument(
                            instrument = playback.instrument,
                            guitarTab = tab.guitarTab,
                            chordsText = transposedChords,
                            pianoNotes = tab.playableNoteString,
                            isEs = isEs
                        )
                    }
                    Surface(
                        color = CandleGoldLight.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = com.example.data.offline.InstrumentTablatureRenderer.headerForInstrument(playback.instrument, isEs),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "${if (isEs) "Acordes:" else "Chords:"} $transposedChords",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = renderedInstrumentTab,
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${if (isEs) "Piano:" else "Piano:"} ${tab.pianoNotes}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            var showTabFullscreen by remember(tab.id) { mutableStateOf(false) }
                            FullscreenActionChip(
                                isEs = isEs,
                                onClick = { showTabFullscreen = true },
                                labelEn = "Fullscreen 6-String Tab",
                                labelEs = "Tablatura 6 Cuerdas Pantalla Completa",
                                testTag = "tab_fullscreen_btn_${tab.id}"
                            )
                            if (showTabFullscreen) {
                                FullscreenTablatureViewerDialog(
                                    title = if (isEs) tab.titleEs else tab.titleEn,
                                    subtitle = "${tab.artistOrTradition} • ${tab.keySignature} • ${tab.capo}",
                                    chords = transposedChords,
                                    guitarTab = renderedInstrumentTab,
                                    pianoNotes = tab.pianoNotes,
                                    isEs = isEs,
                                    isPlaying = isThisPlaying,
                                    onTogglePlay = {
                                        if (isThisPlaying) {
                                            MidiSynthPlayer.stop()
                                        } else {
                                            val events = MidiSynthPlayer.parseNoteStringToMidi(tab.playableNoteString)
                                            SacredMusicEngine.stop()
                                            MidiSynthPlayer.playSequence(
                                                id = playId,
                                                events = events,
                                                bpm = 96,
                                                instrument = playback.instrument
                                            )
                                        }
                                    },
                                    onDismiss = { showTabFullscreen = false }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
