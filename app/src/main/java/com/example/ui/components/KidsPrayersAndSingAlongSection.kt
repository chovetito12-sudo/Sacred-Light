package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.kids.V34KidsContentLoader
import com.example.data.offline.KidsSingAlongSong
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineKidsPrayersAndSongsData
import com.example.media.MidiInstrument
import com.example.media.MidiNoteEvent
import com.example.media.MidiSynthPlayer
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.RoseMary
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun KidsPrayersGardenSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val prayers = OfflineKidsPrayersAndSongsData.kidsPrayers
    val filtered = remember(searchQuery, isEs) {
        val q = searchQuery.trim()
        if (q.isEmpty()) prayers else prayers.filter { p ->
            p.titleEn.contains(q, ignoreCase = true) ||
                p.titleEs.contains(q, ignoreCase = true) ||
                p.meaningEn.contains(q, ignoreCase = true) ||
                p.meaningEs.contains(q, ignoreCase = true)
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
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Oraciones para Niños del Jardín (${prayers.size})" else "Kids Garden Prayer Book (${prayers.size} Full Prayers)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Cada oración incluye una explicación cariñosa, instrucciones paso a paso y el texto completo para rezar en familia (100% sin conexión)."
                    else "Every prayer includes a kid-friendly meaning, easy step-by-step instructions, full prayer words, and gentle read-aloud audio (100% offline).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar oraciones (Ángel de la Guarda, Dormir, Familia, Animales)..."
                    else "Search kids prayers (Guardian Angel, Bedtime, Family, Animals, Rosary)..."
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
                .testTag("kids_prayers_search_input")
        )

        filtered.forEach { prayer ->
            var expanded by remember(prayer.id) { mutableStateOf(prayer.id == "kp_sign_cross" || prayer.id == "kp_guardian_angel") }
            val title = if (isEs) prayer.titleEs else prayer.titleEn
            val whenTo = if (isEs) prayer.whenToPrayEs else prayer.whenToPrayEn
            val meaning = if (isEs) prayer.meaningEs else prayer.meaningEn
            val steps = if (isEs) prayer.instructionsEs else prayer.instructionsEn
            val body = if (isEs) prayer.fullPrayerEs else prayer.fullPrayerEn
            val audioId = "kids_prayer_${prayer.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("kids_prayer_card_${prayer.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = prayer.artworkRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = whenTo,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = whenTo,
                                style = MaterialTheme.typography.labelSmall,
                                color = RoseMary
                            )
                        }
                        IconButton(onClick = { expanded = !expanded }) {
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand"
                            )
                        }
                    }

                    Text(
                        text = meaning,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = if (isEs) "Cómo Rezarla Paso a Paso" else "How to Pray Step-by-Step",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            steps.forEach { step ->
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Surface(
                                color = CandleGoldLight.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = if (isEs) "Oración Completa" else "Full Prayer",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        FilledTonalButton(
                                            onClick = {
                                                onSpeak(audioId, "$title. $body", OfflineKidsGardenData.juanDiegoVoice)
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Pray Aloud"))
                                        }
                                    }
                                    Text(
                                        text = body,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurface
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KidsSingAlongSongsSection(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val songs = remember(context) { V34KidsContentLoader.loadAllSingAlongSongs28(context) }
    var selectedSong by remember(songs) { mutableStateOf(songs.first()) }
    var showTablature by remember { mutableStateOf(true) }
    var isFullscreenLyrics by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()

    DisposableEffect(Unit) {
        onDispose {
            if (MidiSynthPlayer.state.value.playingId?.startsWith("kids_song_") == true) {
                MidiSynthPlayer.stop()
            }
        }
    }

    val filteredSongs = remember(searchQuery, isEs) {
        val q = searchQuery.trim()
        if (q.isEmpty()) songs else songs.filter { s ->
            s.titleEn.contains(q, ignoreCase = true) ||
                s.titleEs.contains(q, ignoreCase = true) ||
                s.categoryEn.contains(q, ignoreCase = true) ||
                s.categoryEs.contains(q, ignoreCase = true)
        }
    }

    val activeSongId = "kids_song_${selectedSong.id}"
    val isThisSongPlaying = playback.isPlaying && playback.playingId == activeSongId
    val activeStepIdx = if (isThisSongPlaying) playback.currentStepIndex else -1

    val bounceTransition = rememberInfiniteTransition(label = "bouncing_ball")
    val bouncePhase by bounceTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = (60000 / (selectedSong.bpm * playback.tempoScale).toInt().coerceAtLeast(60)).coerceIn(260, 720), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ball_hop"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Bouncing-Ball Sing-Along Stage Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, CandleGold.copy(alpha = 0.7f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("kids_singalong_stage_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = null,
                        fallbackDrawableRes = selectedSong.artworkRes,
                        contentDescription = if (isEs) selectedSong.titleEs else selectedSong.titleEn,
                        contentScale = ContentScale.Crop,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = if (isEs) selectedSong.titleEs else selectedSong.titleEn,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (isEs) selectedSong.titleEs else selectedSong.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${if (isEs) selectedSong.categoryEs else selectedSong.categoryEn} • ${selectedSong.keySignature} • ${selectedSong.bpm} BPM",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { isFullscreenLyrics = true },
                        modifier = Modifier.testTag("kids_singalong_fullscreen_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Fullscreen,
                            contentDescription = if (isEs) "Pantalla Completa" else "Fullscreen Sing-Along Stage",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                // Visual Bouncing Ball Canvas synced to current step index
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(74.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF1A2A4A), Color(0xFF283E6B), Color(0xFF1A2A4A))
                            )
                        )
                ) {
                    Canvas(modifier = Modifier.fillMaxWidth().height(74.dp)) {
                        val total = selectedSong.steps.size.coerceAtLeast(1)
                        val clampedIdx = activeStepIdx.coerceIn(0, total - 1)
                        val progressX = if (activeStepIdx < 0) 0.08f else ((clampedIdx + 0.5f) / total.toFloat())
                        val ballX = (size.width * 0.06f) + progressX * (size.width * 0.88f)
                        val hopArc = if (isThisSongPlaying) abs(sin(bouncePhase * Math.PI)).toFloat() else 0.15f
                        val baselineY = size.height * 0.72f
                        val ballY = baselineY - hopArc * (size.height * 0.44f)

                        // Melody trail line & dots
                        for (i in 0 until total) {
                            val dotX = (size.width * 0.06f) + ((i + 0.5f) / total.toFloat()) * (size.width * 0.88f)
                            val active = i == activeStepIdx
                            drawCircle(
                                color = if (active) Color(0xFFFFD54F) else if (i < activeStepIdx) Color(0xFF81C784) else Color(0x66FFFFFF),
                                radius = if (active) 6.dp.toPx() else 3.5.dp.toPx(),
                                center = Offset(dotX, baselineY + 8.dp.toPx())
                            )
                        }

                        // Golden Bouncing Ball + Glow
                        drawCircle(
                            color = Color(0x55FFD54F),
                            radius = 18.dp.toPx(),
                            center = Offset(ballX, ballY)
                        )
                        drawCircle(
                            color = Color(0xFFFFD54F),
                            radius = 11.dp.toPx(),
                            center = Offset(ballX, ballY)
                        )
                        drawCircle(
                            color = Color.White,
                            radius = 3.5.dp.toPx(),
                            center = Offset(ballX - 3.dp.toPx(), ballY - 3.dp.toPx())
                        )
                    }
                    val currentChord = selectedSong.steps.getOrNull(activeStepIdx)?.chord?.ifBlank { selectedSong.keySignature }
                        ?: selectedSong.keySignature
                    Surface(
                        color = Color(0xAA000000),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = if (isEs) "Acorde: $currentChord" else "Chord: $currentChord",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE082),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }

                // Follow-Along Highlighted Syllables
                Surface(
                    color = CandleGoldLight.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    FlowRow(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        selectedSong.steps.forEachIndexed { idx, step ->
                            val isNow = idx == activeStepIdx
                            val isPast = activeStepIdx >= 0 && idx < activeStepIdx
                            Surface(
                                color = when {
                                    isNow -> RoseMary
                                    isPast -> CandleGold.copy(alpha = 0.35f)
                                    else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                                },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = if (isEs) step.lyricEs else step.lyricEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = if (isNow) FontWeight.ExtraBold else FontWeight.Medium,
                                    color = if (isNow) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                // Play / Stop + Tempo Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (isThisSongPlaying) {
                                MidiSynthPlayer.stop()
                            } else {
                                val events = selectedSong.steps.map { s ->
                                    MidiNoteEvent(
                                        midiNote = s.midiNote,
                                        beats = s.beats,
                                        harmonyNote = if (s.midiNote > 55) s.midiNote - 12 else 0
                                    )
                                }
                                MidiSynthPlayer.playSequence(
                                    id = activeSongId,
                                    events = events,
                                    bpm = selectedSong.bpm,
                                    instrument = playback.instrument,
                                    loop = false
                                )
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("kids_singalong_play_button")
                    ) {
                        Icon(
                            imageVector = if (isThisSongPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isThisSongPlaying) (if (isEs) "Detener Canto" else "Stop Sing-Along")
                            else (if (isEs) "Cantar con Bolita" else "Play Sing-Along")
                        )
                    }
                    OutlinedButton(
                        onClick = { showTablature = !showTablature },
                        modifier = Modifier.testTag("kids_singalong_tab_toggle")
                    ) {
                        Text(if (showTablature) (if (isEs) "Ocultar Tab" else "Hide Tab") else (if (isEs) "Ver Tablatura" else "Show Tab"))
                    }
                }

                // Tempo Controls
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = playback.tempoScale <= 0.8f,
                            onClick = { MidiSynthPlayer.setTempoScale(0.75f) },
                            label = { Text(if (isEs) "Despacio (0.75x)" else "Slow (0.75x)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = playback.tempoScale in 0.85f..1.1f,
                            onClick = { MidiSynthPlayer.setTempoScale(1.0f) },
                            label = { Text(if (isEs) "Normal (1.0x)" else "Normal (1.0x)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = playback.tempoScale >= 1.15f,
                            onClick = { MidiSynthPlayer.setTempoScale(1.22f) },
                            label = { Text(if (isEs) "Alegre (1.2x)" else "Lively (1.2x)") }
                        )
                    }
                }

                // Dedicated Instrument Switcher (Changes BOTH Live Audio & Tablature/Fingering!)
                Text(
                    text = if (isEs) "Cambiar Instrumento (Audio y Tablatura — ${MidiInstrument.entries.size} Instrumentos):"
                    else "Change Instrument (Live Audio & Tablature — ${MidiInstrument.entries.size} Instruments):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.testTag("kids_singalong_instrument_row")
                ) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = playback.instrument == inst,
                            onClick = { MidiSynthPlayer.setInstrument(inst) },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) },
                            modifier = Modifier.testTag("kids_singalong_inst_${inst.name}")
                        )
                    }
                }

                // Instrument-Adapted Tablature & Complete Multi-Verse Lyrics
                if (showTablature) {
                    val activeInstrument = playback.instrument
                    val renderedTab = remember(selectedSong.id, activeInstrument, isEs) {
                        com.example.data.offline.InstrumentTablatureRenderer.formatTablatureForInstrument(
                            instrument = activeInstrument,
                            guitarTab = selectedSong.guitarTab,
                            chordsText = selectedSong.keySignature,
                            pianoNotes = selectedSong.pianoNotes,
                            isEs = isEs
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = com.example.data.offline.InstrumentTablatureRenderer.headerForInstrument(activeInstrument, isEs),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = renderedTab,
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) "Letra Completa (Todas las Estrofas):" else "Complete Song Lyrics (All Verses):",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = if (isEs) selectedSong.fullLyricsEs else selectedSong.fullLyricsEn,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Song Picker List
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar entre ${songs.size} canciones, himnos y cánticos infantiles..."
                    else "Search ${songs.size} kids Christian & Catholic songs, hymns & canticles..."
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
                .testTag("kids_songs_search_input")
        )

        filteredSongs.forEach { song ->
            val isSelected = song.id == selectedSong.id
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedSong = song
                        MidiSynthPlayer.stop()
                    }
                    .testTag("kids_song_card_${song.id}")
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = null,
                        fallbackDrawableRes = song.artworkRes,
                        contentDescription = if (isEs) song.titleEs else song.titleEn,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (isEs) song.titleEs else song.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${if (isEs) song.categoryEs else song.categoryEn} • ${song.keySignature}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.MusicNote,
                        contentDescription = null,
                        tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (isFullscreenLyrics) {
        FullscreenLyricsStageDialog(
            title = if (isEs) selectedSong.titleEs else selectedSong.titleEn,
            subtitle = "${if (isEs) selectedSong.categoryEs else selectedSong.categoryEn} • ${selectedSong.keySignature} • ${selectedSong.bpm} BPM",
            lyrics = if (isEs) selectedSong.fullLyricsEs else selectedSong.fullLyricsEn,
            reflection = "${if (isEs) selectedSong.descriptionEs else selectedSong.descriptionEn}\n\n${selectedSong.guitarTab}",
            isEs = isEs,
            isPlaying = isThisSongPlaying,
            onTogglePlay = {
                if (isThisSongPlaying) {
                    MidiSynthPlayer.stop()
                } else {
                    val events = selectedSong.steps.map { s ->
                        MidiNoteEvent(
                            midiNote = s.midiNote,
                            beats = s.beats,
                            harmonyNote = if (s.midiNote > 55) s.midiNote - 12 else 0
                        )
                    }
                    MidiSynthPlayer.playSequence(
                        id = activeSongId,
                        events = events,
                        bpm = selectedSong.bpm,
                        instrument = playback.instrument,
                        loop = false
                    )
                }
            },
            onDismiss = { isFullscreenLyrics = false }
        )
    }
}
