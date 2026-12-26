package com.example.ui.components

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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.data.community.CommunitySharedSong
import com.example.data.music.UserCreatedMusicRepository
import com.example.data.music.UserCreatedSong
import com.example.data.offline.InstrumentTablatureRenderer
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.example.media.SacredMusicEngine
import com.example.ui.theme.CandleGoldLight
import kotlinx.coroutines.launch

/**
 * Community Shared Music Hub inside the Message Board:
 * - Share any song from the user's offline Music Studio with one tap (or open the Studio to compose).
 * - Every shared post supports LIVE INLINE AUDIO PREVIEW right on the post (with instrument switcher!),
 *   inline expandable Lyrics & Tablature preview, and one-tap "Download to My App" offline saving!
 */
@Composable
fun CommunitySharedMusicBoardView(
    sharedSongs: List<CommunitySharedSong>,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onOpenMusicCreator: () -> Unit,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val localSongs by UserCreatedMusicRepository.songs.collectAsStateWithLifecycle()

    LaunchedEffect(context) {
        UserCreatedMusicRepository.ensureLoaded(context)
    }

    DisposableEffect(Unit) {
        onDispose {
            if (MidiSynthPlayer.state.value.playingId?.startsWith("community_music_preview_") == true) {
                MidiSynthPlayer.stop()
            }
        }
    }

    var showShareLocalPicker by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("community_shared_music_view"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Share / Compose Header Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.LibraryMusic, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Música Compartida por la Comunidad (Escucha y Descarga)"
                        else "Community Shared Music (Preview & Download to App)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Escucha una vista previa de cualquier canción directamente en la publicación, cambia el instrumento, lee la letra y tablatura, y descárgala a tu app para tocarla sin conexión."
                    else "Preview any shared song right on the post, switch instruments live, inspect lyrics & tablature, and download it straight into your app for offline playback & practice!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onOpenMusicCreator,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("community_open_music_creator_button")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Crear Canción" else "Create New Song")
                    }
                    FilledTonalButton(
                        onClick = { showShareLocalPicker = !showShareLocalPicker },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("community_share_saved_song_toggle")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            if (isEs) "Publicar Mi Canción (${localSongs.size})"
                            else "Share Saved (${localSongs.size})"
                        )
                    }
                }

                if (showShareLocalPicker) {
                    val myCreations = localSongs.filter { it.sourceType == UserCreatedSong.SOURCE_CREATED }
                    if (myCreations.isEmpty()) {
                        Text(
                            text = if (isEs) "Aún no tienes canciones guardadas. Toca «Crear Canción» para componer tu primera melodía con letra y tablatura."
                            else "You don't have any created songs saved yet. Tap 'Create New Song' to compose your first song with lyrics & tablature!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = if (isEs) "Elige una de tus canciones guardadas para compartir:"
                                else "Tap one of your saved songs to share to the Message Board:",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            myCreations.forEach { song ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(song.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                            Text(
                                                "${song.keySignature} • ${song.bpm} BPM • ${if (isEs) song.primaryMidiInstrument().labelEs else song.primaryMidiInstrument().labelEn}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                        Button(
                                            onClick = {
                                                scope.launch {
                                                    repo.shareMusicPost(
                                                        title = song.title,
                                                        description = if (isEs) "Compartida desde mi Estudio Musical" else "Shared from Sacred Light Music Studio",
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
                                                        showShareLocalPicker = false
                                                        onNotice(
                                                            if (isEs) "✓ «${song.title}» publicada en el Tablón de Música."
                                                            else "✓ Shared \"${song.title}\" to the Community Music Board!",
                                                            false
                                                        )
                                                    }.onFailure { err ->
                                                        onNotice(err.message ?: "Blocked by auto-moderation.", true)
                                                    }
                                                }
                                            }
                                        ) {
                                            Text(if (isEs) "Publicar" else "Post")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (sharedSongs.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (isEs) "Sé el primero en compartir una canción sagrada aquí"
                        else "Be the first to share a faith song on the board!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "Crea una canción con letra, instrumentos y tablatura en el Estudio Musical y compártela para que toda la comunidad la escuche y la descargue."
                        else "Compose a song with lyrics, instruments, and tablature in the Music Creator Studio and post it so everyone can preview and download it to their app.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        sharedSongs.forEach { song ->
            CommunitySharedMusicPostCard(
                song = song,
                myUid = myUid,
                isAlreadyDownloaded = localSongs.any { it.sharedPostId == song.id },
                isEs = isEs,
                onDownloadToApp = {
                    UserCreatedMusicRepository.downloadSharedSongToApp(
                        context = context,
                        postId = song.id,
                        title = song.title,
                        authorName = song.authorName,
                        lyrics = song.lyrics,
                        instrument = song.instrument,
                        secondaryInstruments = song.secondaryInstruments,
                        bpm = song.bpm,
                        keySignature = song.keySignature,
                        chordsLine = song.chordsLine,
                        tablature = song.tablature,
                        melodyNotes = song.melodyNotes
                    )
                    onNotice(
                        if (isEs) "✓ «${song.title}» descargada a tu app (Música Sagrada → Crear y Compartir → Descargadas)."
                        else "✓ Downloaded \"${song.title}\" to your app! Find it offline anytime in Sacred Music → Create & Share Music.",
                        false
                    )
                },
                onStartDirectChat = { onStartDirectChat(song.authorId, song.authorName) },
                onDelete = {
                    scope.launch {
                        repo.deleteSharedSong(song.id)
                            .onSuccess {
                                onNotice(if (isEs) "Canción eliminada del tablón." else "Shared song removed.", false)
                            }
                    }
                }
            )
        }
    }
}

@Composable
fun CommunitySharedMusicPostCard(
    song: CommunitySharedSong,
    myUid: String,
    isAlreadyDownloaded: Boolean,
    isEs: Boolean,
    onDownloadToApp: () -> Unit,
    onStartDirectChat: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val playback by MidiSynthPlayer.state.collectAsStateWithLifecycle()
    val defaultInstrument = remember(song.instrument) {
        MidiInstrument.entries.firstOrNull { it.name == song.instrument } ?: MidiInstrument.ACOUSTIC_GUITAR
    }
    var previewInstrument by remember(song.id) { mutableStateOf(defaultInstrument) }
    var showFullPreview by remember(song.id) { mutableStateOf(false) }

    val playId = "community_music_preview_${song.id}"
    val isPreviewPlaying = playback.isPlaying && playback.playingId == playId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isPreviewPlaying) 1.5.dp else 1.dp,
            color = if (isPreviewPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("community_shared_music_card_${song.id}")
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
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = if (isEs) "♪ Canción Compartida" else "♪ Shared Song",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = "${song.keySignature} • ${song.bpm} BPM",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                if (song.authorId == myUid) {
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Rounded.Delete, contentDescription = if (isEs) "Eliminar publicación musical" else "Delete shared song")
                    }
                }
            }

            Text(
                text = song.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            val ensembleLabels = song.secondaryInstruments.mapNotNull { code ->
                MidiInstrument.entries.firstOrNull { it.name == code }?.let { if (isEs) it.labelEs else it.labelEn }
            }
            Text(
                text = buildString {
                    append(if (isEs) "Por " else "By ")
                    append(song.authorName)
                    append(" • ")
                    append(if (isEs) defaultInstrument.labelEs else defaultInstrument.labelEn)
                    if (ensembleLabels.isNotEmpty()) {
                        append(" + ")
                        append(ensembleLabels.joinToString(", "))
                    }
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )

            if (song.description.isNotBlank()) {
                Text(
                    text = song.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Inline Preview Lyrics Teaser right on the post
            val previewSnippet = remember(song.lyrics) {
                song.lyrics.lines().filter { it.isNotBlank() }.take(3).joinToString("\n")
            }
            if (previewSnippet.isNotBlank() && !showFullPreview) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = previewSnippet,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            // Live Audio Preview Progress Bar right on the post
            if (isPreviewPlaying && playback.totalSteps > 0) {
                val progress = ((playback.currentStepIndex + 1).toFloat() / playback.totalSteps.toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
            }

            // Primary Action Row: LIVE AUDIO PREVIEW + DOWNLOAD TO APP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = {
                        if (isPreviewPlaying) {
                            MidiSynthPlayer.stop()
                        } else {
                            val events = MidiSynthPlayer.parseNoteStringToMidi(song.melodyNotes)
                            if (events.isNotEmpty()) {
                                SacredMusicEngine.stop()
                                MidiSynthPlayer.playSequence(
                                    id = playId,
                                    events = events,
                                    bpm = song.bpm.coerceIn(50, 180),
                                    instrument = previewInstrument
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("community_music_preview_button_${song.id}")
                ) {
                    Icon(
                        imageVector = if (isPreviewPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        if (isPreviewPlaying) {
                            if (isEs) "Detener" else "Stop"
                        } else {
                            if (isEs) "Escuchar Preview" else "Preview Song"
                        }
                    )
                }

                Button(
                    onClick = onDownloadToApp,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("community_music_download_button_${song.id}")
                ) {
                    Icon(
                        imageVector = if (isAlreadyDownloaded) Icons.Rounded.CheckCircle else Icons.Rounded.CloudDownload,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        if (isAlreadyDownloaded) {
                            if (isEs) "Guardada ✓" else "In My App ✓"
                        } else {
                            if (isEs) "Descargar a App" else "Download to App"
                        }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(
                    onClick = { showFullPreview = !showFullPreview },
                    modifier = Modifier.testTag("community_music_expand_preview_${song.id}")
                ) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        if (showFullPreview) {
                            if (isEs) "Ocultar Letra y Tablatura ▲" else "Hide Full Lyrics & Tab ▲"
                        } else {
                            if (isEs) "Ver Letra, Instrumentos y Tab ▼" else "Preview Lyrics, Instruments & Tab ▼"
                        }
                    )
                }
                if (song.authorId != myUid) {
                    OutlinedButton(onClick = onStartDirectChat) {
                        Text(if (isEs) "Mensaje" else "Chat 1-on-1")
                    }
                }
            }

            if (showFullPreview) {
                Text(
                    text = if (isEs) "Cambiar instrumento para la vista previa:" else "Switch preview instrument:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MidiInstrument.entries) { inst ->
                        FilterChip(
                            selected = previewInstrument == inst,
                            onClick = {
                                previewInstrument = inst
                                MidiSynthPlayer.setInstrument(inst)
                            },
                            label = { Text(if (isEs) inst.labelEs else inst.labelEn) }
                        )
                    }
                }

                // Full Lyrics Preview
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isEs) "Letra Completa:" else "Full Lyrics:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(text = song.lyrics, style = MaterialTheme.typography.bodySmall)
                    }
                }

                // Full Instrument-Adaptive Tablature Preview
                val renderedTab = remember(song.id, previewInstrument, isEs) {
                    InstrumentTablatureRenderer.formatTablatureForInstrument(
                        instrument = previewInstrument,
                        guitarTab = song.tablature,
                        chordsText = song.chordsLine,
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
                            text = InstrumentTablatureRenderer.headerForInstrument(previewInstrument, isEs),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        if (song.chordsLine.isNotBlank()) {
                            Text(
                                text = "${if (isEs) "Acordes:" else "Chords:"} ${song.chordsLine}",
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
