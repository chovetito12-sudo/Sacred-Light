package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.music.RealChoirTrack52
import com.example.data.music.V34MusicCatalogLoader
import com.example.data.network.OfflineRealMusicAudioRepository
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.CandleGoldGlow
import com.example.ui.theme.SanctuaryNavyCard
import com.example.ui.theme.SanctuaryNavyDeep
import kotlinx.coroutines.launch

/**
 * Complete 52+ Real Choir, Chant, Symphony & Cathedral Organ Deck with Multi-Source Failover,
 * Live Alternate Source Resolver, 1-Tap Offline Caching, and Universal Fullscreen Choir Stage.
 */
@Composable
fun RealChoirs52DeckCard(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val tracks = remember(context) { V34MusicCatalogLoader.loadRealChoirs52(context) }
    if (tracks.isEmpty()) return

    val playingId by OfflineRealMusicAudioRepository.playingHymnId.collectAsStateWithLifecycle()
    val isPlaying by OfflineRealMusicAudioRepository.isPlayingRealAudio.collectAsStateWithLifecycle()
    val isBuffering by OfflineRealMusicAudioRepository.isBufferingStream.collectAsStateWithLifecycle()
    val savedIds by OfflineRealMusicAudioRepository.savedHymnIds.collectAsStateWithLifecycle()

    var selectedCat by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var showAll by remember { mutableStateOf(false) }
    var downloadingId by remember { mutableStateOf<String?>(null) }
    var fullscreenTrack by remember { mutableStateOf<RealChoirTrack52?>(null) }
    var statusMsg by remember { mutableStateOf<String?>(null) }

    val categories = remember(tracks) { listOf("All") + tracks.map { it.category }.distinct() }
    val filtered = remember(tracks, selectedCat, search) {
        val q = search.trim()
        tracks.filter { t ->
            (selectedCat == "All" || t.category.equals(selectedCat, ignoreCase = true)) &&
                (q.isEmpty() || t.title.contains(q, true) || t.composer.contains(q, true) || t.ensemble.contains(q, true))
        }
    }
    val displayed = if (showAll) filtered else filtered.take(10)

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = SanctuaryNavyDeep),
        border = BorderStroke(1.dp, CandleGold.copy(alpha = 0.6f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("real_choirs_52_deck")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = CandleGoldBright,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.LibraryMusic,
                            contentDescription = null,
                            tint = SanctuaryNavyDeep,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "52 Grabaciones Reales de Coros, Cantos y Sinfonías" else "52 Real Choir, Chant, Symphony & Organ Recordings",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = CandleGoldGlow
                    )
                    Text(
                        text = if (isEs) "Audio real completo con fuentes espejo + caché offline en 1 toque" else "Complete real choral MP3s with live multi-source failover + 1-tap offline caching",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFD6E2F7)
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = { selectedCat = cat },
                        label = { Text(cat) }
                    )
                }
            }

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text(if (isEs) "Buscar Ave Maria, Handel, Bach, Canto Gregoriano..." else "Search Ave Maria, Handel, Bach, Gregorian Chant...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = CandleGoldBright) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF182848), RoundedCornerShape(12.dp))
                    .testTag("choir_52_search_input")
            )

            statusMsg?.let { msg ->
                Text(
                    text = msg,
                    style = MaterialTheme.typography.labelSmall,
                    color = CandleGoldGlow
                )
            }

            displayed.forEach { track ->
                val isThisPlaying = isPlaying && playingId == track.id
                val isThisSaved = savedIds.contains(track.id)
                val isThisDownloading = downloadingId == track.id

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SanctuaryNavyCard,
                    border = BorderStroke(
                        1.dp,
                        if (isThisPlaying) CandleGoldBright else Color(0xFF324872)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("choir_track_row_${track.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = {
                                if (isThisPlaying) {
                                    OfflineRealMusicAudioRepository.stopRealAudio()
                                } else {
                                    scope.launch {
                                        statusMsg = if (isEs) "Cargando ${track.title}..." else "Loading ${track.title}..."
                                        val res = OfflineRealMusicAudioRepository.playOrStreamChoir52(context, track)
                                        statusMsg = res.fold(
                                            onSuccess = { if (isEs) "Reproduciendo: ${track.title}" else "Playing: ${track.title}" },
                                            onFailure = { it.message }
                                        )
                                    }
                                }
                            },
                            modifier = Modifier.testTag("choir_play_${track.id}")
                        ) {
                            if (isBuffering && playingId == track.id) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = CandleGoldBright,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = if (isThisPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                    contentDescription = if (isThisPlaying) "Stop" else "Play",
                                    tint = CandleGoldBright
                                )
                            }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = track.title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${track.composer} • ${track.duration} • ${track.sourcesCount}x",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFBBD0F0),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        IconButton(
                            onClick = {
                                if (!isThisSaved && downloadingId == null) {
                                    scope.launch {
                                        downloadingId = track.id
                                        val r = OfflineRealMusicAudioRepository.downloadChoir52Offline(context, track)
                                        statusMsg = r.fold(
                                            onSuccess = { if (isEs) "Guardado sin conexión: ${track.title}" else "Cached offline: ${track.title}" },
                                            onFailure = { it.message }
                                        )
                                        downloadingId = null
                                    }
                                }
                            },
                            modifier = Modifier.testTag("choir_cache_${track.id}")
                        ) {
                            if (isThisDownloading) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), color = CandleGoldBright, strokeWidth = 2.dp)
                            } else {
                                Icon(
                                    imageVector = if (isThisSaved) Icons.Rounded.CheckCircle else Icons.Rounded.Download,
                                    contentDescription = if (isThisSaved) "Cached offline" else "Cache offline",
                                    tint = if (isThisSaved) Color(0xFF4ADE80) else CandleGoldGlow
                                )
                            }
                        }

                        IconButton(
                            onClick = { fullscreenTrack = track },
                            modifier = Modifier.testTag("choir_fullscreen_${track.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Fullscreen,
                                contentDescription = if (isEs) "Pantalla completa" else "Fullscreen",
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            if (filtered.size > 10) {
                FilledTonalButton(
                    onClick = { showAll = !showAll },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("choir_52_toggle_all_btn")
                ) {
                    Text(
                        if (showAll) {
                            if (isEs) "Mostrar menos grabaciones" else "Show fewer recordings"
                        } else {
                            if (isEs) "Ver todas las ${filtered.size} grabaciones reales" else "Show all ${filtered.size} real choral recordings"
                        }
                    )
                }
            }
        }
    }

    fullscreenTrack?.let { trk ->
        val isTrkPlaying = isPlaying && playingId == trk.id
        val isTrkSaved = savedIds.contains(trk.id)
        UniversalFullscreenStageDialog(
            title = trk.title,
            subtitle = "${trk.composer} • ${trk.ensemble}",
            isEs = isEs,
            darkBackdrop = true,
            onDismiss = { fullscreenTrack = null },
            testTagPrefix = "choir_fullscreen_stage"
        ) { _, _ ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = CircleShape,
                    color = CandleGoldBright.copy(alpha = 0.2f),
                    border = BorderStroke(2.dp, CandleGoldBright),
                    modifier = Modifier.size(124.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.MusicNote,
                            contentDescription = null,
                            tint = CandleGoldGlow,
                            modifier = Modifier.size(62.dp)
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    text = trk.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "${trk.composer} • ${trk.ensemble}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CandleGoldGlow
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${trk.category} • ${trk.duration} • ${if (isTrkSaved) (if (isEs) "Guardado Offline" else "Saved Offline") else (if (isEs) "Transmisión Multi-Fuente" else "Multi-Source Stream")}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFFB8CEEE)
                )
                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = {
                            if (isTrkPlaying) {
                                OfflineRealMusicAudioRepository.stopRealAudio()
                            } else {
                                scope.launch { OfflineRealMusicAudioRepository.playOrStreamChoir52(context, trk) }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isTrkPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isTrkPlaying) (if (isEs) "Detener" else "Stop") else (if (isEs) "Reproducir Coro" else "Play Choir"))
                    }
                    FilledTonalButton(
                        onClick = {
                            if (!isTrkSaved) {
                                scope.launch { OfflineRealMusicAudioRepository.downloadChoir52Offline(context, trk) }
                            }
                        },
                        enabled = !isTrkSaved
                    ) {
                        Icon(if (isTrkSaved) Icons.Rounded.CheckCircle else Icons.Rounded.Download, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(if (isTrkSaved) (if (isEs) "En Caché" else "Cached") else (if (isEs) "Guardar Offline" else "Save Offline"))
                    }
                }
            }
        }
    }
}

/**
 * Fullscreen Lyrics Stage Dialog for Sacred Hymns & Kids Sing-Alongs.
 */
@Composable
fun FullscreenLyricsStageDialog(
    title: String,
    subtitle: String,
    lyrics: String,
    reflection: String,
    isEs: Boolean,
    isPlaying: Boolean,
    onTogglePlay: () -> Unit,
    onDismiss: () -> Unit
) {
    UniversalFullscreenStageDialog(
        title = title,
        subtitle = subtitle,
        isEs = isEs,
        darkBackdrop = true,
        onDismiss = onDismiss,
        testTagPrefix = "fullscreen_lyrics_stage",
        topActions = {
            FilledTonalButton(onClick = onTogglePlay) {
                Icon(
                    imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(if (isPlaying) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Play"))
            }
        }
    ) { _, _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = lyrics.ifBlank { reflection },
                style = MaterialTheme.typography.headlineSmall.copy(lineHeight = 36.sp),
                color = Color(0xFFFFF8E7),
                fontWeight = FontWeight.Medium
            )
            if (reflection.isNotBlank() && lyrics.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF19243D),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = reflection,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFD6E2F5),
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

/**
 * Fullscreen 6-String Guitar Tablature & Piano Score Viewer Dialog.
 */
@Composable
fun FullscreenTablatureViewerDialog(
    title: String,
    subtitle: String,
    chords: String,
    guitarTab: String,
    pianoNotes: String,
    isEs: Boolean,
    isPlaying: Boolean,
    onTogglePlay: () -> Unit,
    onDismiss: () -> Unit
) {
    UniversalFullscreenStageDialog(
        title = title,
        subtitle = subtitle,
        isEs = isEs,
        darkBackdrop = true,
        onDismiss = onDismiss,
        testTagPrefix = "fullscreen_tab_viewer",
        topActions = {
            FilledTonalButton(onClick = onTogglePlay) {
                Icon(
                    imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(if (isPlaying) (if (isEs) "Detener" else "Stop") else (if (isEs) "Tocar MIDI" else "Play MIDI"))
            }
        }
    ) { _, _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (chords.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF1E2B48),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${if (isEs) "Acordes" else "Chords"}: $chords",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = CandleGoldGlow,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0E1626),
                border = BorderStroke(1.dp, CandleGold.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = guitarTab,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 24.sp
                    ),
                    color = Color(0xFFFDF8EC),
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(16.dp)
                )
            }
            if (pianoNotes.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF18243E),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${if (isEs) "Notas de Piano / Melodía" else "Piano / Melody Notes"}:\n$pianoNotes",
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFFCDE0FF),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
