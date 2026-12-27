package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.network.OfflineRealMusicAudioRepository
import com.example.data.offline.OfflineSacredMusicLibraryData
import com.example.data.offline.SacredMusicCategory
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlinx.coroutines.launch
import kotlin.math.sin

/**
 * Compact mood-matched ambient music bar embedded inside Stories, Prayers,
 * Devotionals, Sacraments Prep, and HD-2D Games. Works 100% offline!
 */
@Composable
fun CompactMoodMusicBar(
    recommendedTrack: SacredMusicTrack,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val activeTrack by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val isPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val playingThis = isPlaying && activeTrack == recommendedTrack

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (playingThis) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f)
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (playingThis) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("compact_music_bar_${recommendedTrack.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = { SacredMusicEngine.toggleTrack(recommendedTrack) },
                modifier = Modifier.testTag("compact_music_toggle_${recommendedTrack.name.lowercase()}")
            ) {
                Icon(
                    imageVector = if (playingThis) Icons.Rounded.Stop else Icons.Rounded.MusicNote,
                    contentDescription = if (playingThis) {
                        if (isEs) "Detener música de fondo" else "Stop background music"
                    } else {
                        if (isEs) "Reproducir música ambiental" else "Play mood music"
                    },
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isEs) recommendedTrack.titleEs else recommendedTrack.titleEn,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (playingThis) {
                        if (isEs) "Sonando sin conexión • ${recommendedTrack.moodEs}" else "Playing offline • ${recommendedTrack.moodEn}"
                    } else {
                        if (isEs) "Toca para música ambiental sin conexión" else "Tap for offline mood music"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (playingThis) {
                MiniEqualizerBars()
            }
        }
    }
}

@Composable
private fun MiniEqualizerBars() {
    val infinite = rememberInfiniteTransition(label = "music_eq")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6.28318f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Restart),
        label = "eq_phase"
    )
    Row(
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.Bottom,
        modifier = Modifier.height(22.dp)
    ) {
        for (i in 0 until 4) {
            val h = 6f + 14f * ((sin(phase + i * 1.15f) + 1f) * 0.5f)
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(h.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
    }
}

/**
 * Full Sacred Music Sanctuary & Public-Access Religious Music Library tab.
 * Combines 10 offline synthesized mood & 16-bit SNES game soundtracks +
 * 12 public-domain sacred masterworks with offline lyrics and museum/archive audio links.
 */
@Composable
fun SacredMusicSanctuarySection(
    isEs: Boolean,
    onRequestSignIn: () -> Unit = {},
    onOpenCommunitySharedMusic: () -> Unit = {},
    initialSubTab: Int = 0,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val activeTrack by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val isPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val volume by SacredMusicEngine.volume.collectAsStateWithLifecycle()
    val playingRealHymnId by OfflineRealMusicAudioRepository.playingHymnId.collectAsStateWithLifecycle()
    val isPlayingRealAudio by OfflineRealMusicAudioRepository.isPlayingRealAudio.collectAsStateWithLifecycle()
    val isBufferingRealAudio by OfflineRealMusicAudioRepository.isBufferingStream.collectAsStateWithLifecycle()
    val isStreamingRealAudio by OfflineRealMusicAudioRepository.isStreamingLive.collectAsStateWithLifecycle()
    val savedRealAudioIds by OfflineRealMusicAudioRepository.savedHymnIds.collectAsStateWithLifecycle()
    val downloadProgressMap by OfflineRealMusicAudioRepository.downloadProgress.collectAsStateWithLifecycle()
    var downloadingHymnId by remember { mutableStateOf<String?>(null) }
    var isDownloadingPack by remember { mutableStateOf(false) }
    var packProgressText by remember { mutableStateOf<String?>(null) }
    var downloadStatusMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        OfflineRealMusicAudioRepository.refreshSavedInventory(context)
    }

    var musicSubTab by remember(initialSubTab) { mutableIntStateOf(initialSubTab.coerceIn(0, 3)) } // 0 = Hymns + Real Choirs, 1 = MIDI Sanctuary, 2 = Tablature Studio, 3 = Music Studio & MIDI Sequencer

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = musicSubTab == 0,
                    onClick = { musicSubTab = 0 },
                    label = { Text(if (isEs) "Himnos y Tabs" else "Hymns & Tabs") },
                    modifier = Modifier.testTag("music_subtab_hymns")
                )
            }
            item {
                FilterChip(
                    selected = musicSubTab == 3,
                    onClick = { musicSubTab = 3 },
                    label = { Text(if (isEs) "★ Estudio MIDI y Arreglos (18 Inst.)" else "★ MIDI Sequencer & Studio (18 Inst.)") },
                    modifier = Modifier.testTag("music_subtab_creator_studio")
                )
            }
            item {
                FilterChip(
                    selected = musicSubTab == 1,
                    onClick = { musicSubTab = 1 },
                    label = { Text(if (isEs) "Santuario MIDI (30)" else "MIDI Sanctuary (30)") },
                    modifier = Modifier.testTag("music_subtab_midi")
                )
            }
            item {
                FilterChip(
                    selected = musicSubTab == 2,
                    onClick = { musicSubTab = 2 },
                    label = { Text(if (isEs) "Estudio de Tablaturas" else "Tablature Studio") },
                    modifier = Modifier.testTag("music_subtab_tablature")
                )
            }
        }

        if (musicSubTab == 3) {
            UserMusicCreatorStudioSection(
                isEs = isEs,
                onRequestSignIn = onRequestSignIn,
                onOpenCommunitySharedMusic = onOpenCommunitySharedMusic
            )
            return
        }
        if (musicSubTab == 1) {
            SacredMidiSanctuaryTab(isEs = isEs)
            return
        }
        if (musicSubTab == 2) {
            UniversalTablatureStudioTab(isEs = isEs)
            return
        }

        // Offline Built-In Sacred Soundtrack Jukebox
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) {
                                "Música Sagrada Integrada (100% Sin Conexión)"
                            } else {
                                "Built-In Sacred Soundtracks (100% Offline)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${SacredMusicTrack.entries.size} melodías auténticas sin conexión (Ave María de Schubert, Salve Regina, Panis Angelicus, La Guadalupana, Pescador de Hombres, Sublime Gracia, Noche de Paz) + ${savedRealAudioIds.size} grabaciones MP3/OGG guardadas offline."
                            } else {
                                "${SacredMusicTrack.entries.size} authentic offline hymn melodies (Schubert Ave Maria, Salve Regina, Panis Angelicus, La Guadalupana, Amazing Grace, Silent Night, Handel Messiah) + ${savedRealAudioIds.size} saved offline MP3/OGG recordings."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    if (isPlaying || isPlayingRealAudio) {
                        IconButton(
                            onClick = {
                                SacredMusicEngine.stop()
                                OfflineRealMusicAudioRepository.stopRealAudio()
                            },
                            modifier = Modifier.testTag("sacred_music_stop_all")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MusicOff,
                                contentDescription = if (isEs) "Detener música" else "Stop music",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                // 1-Tap Real Choirs & Symphony Orchestras Offline Pack Downloader
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isEs) {
                                "🎻 Coros Reales, Cantantes y Orquestas Sinfónicas (Streaming + Offline)"
                            } else {
                                "🎻 Real Choirs, Vocalists & Symphony Orchestras (Stream + Offline)"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Escucha grabaciones auténticas de dominio público (El Mesías de Händel con Coro y Orquesta, Sinfonía 9 de Beethoven, Ave María coral, Mozart K. 618, Salve Regina, Noche de Paz coral, Beniamino Gigli) en vivo o descárgalas offline en la app."
                            } else {
                                "Listen to real public-domain choirs, solo singers & full symphony orchestras (Handel Messiah Hallelujah, Beethoven Symphony 9 Chorus, Sea Chanters Ave Maria, Mozart Ave Verum, Les Petits Chanteurs Salve Regina, Beniamino Gigli) live or saved offline!"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Button(
                            enabled = !isDownloadingPack,
                            onClick = {
                                isDownloadingPack = true
                                packProgressText = if (isEs) "Preparando paquete sinfónico y coral..." else "Preparing Choir & Symphony pack..."
                                scope.launch {
                                    val savedCount = OfflineRealMusicAudioRepository.downloadFeaturedChoirSymphonyPack(context) { done, total, _ ->
                                        packProgressText = if (isEs) {
                                            "Descargando obras reales ($done/$total)..."
                                        } else {
                                            "Downloading real choir & symphony recordings ($done/$total)..."
                                        }
                                    }
                                    isDownloadingPack = false
                                    packProgressText = null
                                    downloadStatusMessage = if (savedCount > 0) {
                                        if (isEs) "✓ $savedCount grabaciones reales de coros y orquestas guardadas offline en la app!"
                                        else "✓ Saved $savedCount real choir & symphony orchestra recordings offline in Sacred Light!"
                                    } else {
                                        if (isEs) "Sin conexión ahora: conecta a internet para descargar los coros reales."
                                        else "Offline right now: connect to internet to download the real choir & orchestra pack."
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("music_download_featured_symphony_pack")
                        ) {
                            if (isDownloadingPack) {
                                CircularProgressIndicator(
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(packProgressText ?: if (isEs) "Descargando..." else "Downloading...")
                            } else {
                                Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    if (isEs) "Descargar Paquete Real (8 Coros y Sinfonías Offline)"
                                    else "Download Real Choir & Symphony Pack (8 Offline)"
                                )
                            }
                        }
                    }
                }

                downloadStatusMessage?.let { msg ->
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                // Soft volume slider so user can blend music softly under spoken prayers/stories
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isEs) "Volumen" else "Volume",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Slider(
                        value = volume,
                        onValueChange = { SacredMusicEngine.setVolume(it) },
                        valueRange = 0.10f..1.0f,
                        modifier = Modifier.weight(1f)
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(SacredMusicTrack.entries) { track ->
                        val selected = isPlaying && activeTrack == track
                        FilterChip(
                            selected = selected,
                            onClick = { SacredMusicEngine.toggleTrack(track) },
                            leadingIcon = {
                                Icon(
                                    imageVector = when {
                                        selected -> Icons.Rounded.Stop
                                        track.isRetroGame -> Icons.Rounded.VideogameAsset
                                        else -> Icons.Rounded.MusicNote
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(if (isEs) track.titleEs else track.titleEn)
                            },
                            modifier = Modifier.testTag("music_track_chip_${track.name.lowercase()}")
                        )
                    }
                }

                activeTrack?.let { currentTrack ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = com.example.data.offline.OfflineSacredMusicHistoryData.dossierForOfflineTrack(currentTrack, isEs),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        var selectedCategory by remember { mutableStateOf(SacredMusicCategory.ALL) }
        val filteredMusic = remember(selectedCategory) {
            if (selectedCategory == SacredMusicCategory.ALL) {
                OfflineSacredMusicLibraryData.publicAccessHymns
            } else {
                OfflineSacredMusicLibraryData.publicAccessHymns.filter { it.category == selectedCategory }
            }
        }

        Text(
            text = if (isEs) {
                "Música Católica y Cristiana de Acceso Gratuito (${filteredMusic.size}/${OfflineSacredMusicLibraryData.publicAccessHymns.size})"
            } else {
                "Free-Access Catholic & Christian Music (${filteredMusic.size}/${OfflineSacredMusicLibraryData.publicAccessHymns.size})"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = if (isEs) {
                "Canto gregoriano, himnos cristianos clásicos, radio católica y cristiana 24/7 gratis (EWTN, Radio Vaticano, Relevant Radio, Musopen, Archive, CPDL), con letras y audio sin conexión."
            } else {
                "Gregorian chant, timeless Christian hymns, Marian devotion & free 24/7 Catholic/Christian radio (EWTN, Vatican Radio, Relevant Radio, Ancient Faith, Musopen & Archive)—plus offline lyrics & melody playback!"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SacredMusicCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("music_category_${cat.name.lowercase()}")
                )
            }
        }

        filteredMusic.forEach { entry ->
            val title = if (isEs) entry.titleEs else entry.titleEn
            val cat = if (isEs) entry.categoryEs else entry.categoryEn
            val note = if (isEs) entry.reflectionEs else entry.reflectionEn
            val isSavedRealMp3 = savedRealAudioIds.contains(entry.id)
            val playingRealMp3 = isPlayingRealAudio && playingRealHymnId == entry.id
            val isDownloadingThis = downloadingHymnId == entry.id
            val playingPreview = (isPlaying && activeTrack == entry.matchingOfflineTrack) || playingRealMp3
            val realAudioMeta = remember(entry.id) { OfflineRealMusicAudioRepository.curatedRealAudioSources[entry.id] }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("public_music_card_${entry.id}")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = cat,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = entry.composerAndEra,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = if (playingPreview) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clickable {
                                    if (isSavedRealMp3) {
                                        OfflineRealMusicAudioRepository.togglePlayOfflineFile(context, entry.id)
                                    } else {
                                        SacredMusicEngine.toggleTrack(entry.matchingOfflineTrack)
                                    }
                                }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (playingPreview) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                    contentDescription = if (playingPreview) {
                                        if (isEs) "Detener melodía" else "Stop melody"
                                    } else {
                                        if (isEs) "Escuchar melodía sin conexión" else "Play offline melody"
                                    },
                                    tint = if (playingPreview) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    }
                                )
                            }
                        }
                    }

                    val creatorDossier = remember(entry.id) {
                        com.example.data.offline.OfflineSacredMusicHistoryData.dossierForHymn(entry)
                    }
                    var showCreatorHistory by remember(entry.id) { mutableStateOf(false) }

                    Text(
                        text = note,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "“${entry.offlineLyricExcerpt}”",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(10.dp)
                        )
                    }

                    androidx.compose.material3.TextButton(
                        onClick = { showCreatorHistory = !showCreatorHistory },
                        modifier = Modifier.testTag("music_creator_history_${entry.id}")
                    ) {
                        Text(
                            if (showCreatorHistory) {
                                if (isEs) "Ocultar Historia del Compositor y Creación ▲" else "Hide Creator & Creation Story ▲"
                            } else {
                                if (isEs) "Historia del Compositor y Creación ▼" else "Creator & Creation Story ▼"
                            }
                        )
                    }

                    if (showCreatorHistory) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) "Origen: ${creatorDossier.yearAndPlace}" else "Origin: ${creatorDossier.yearAndPlace}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) "Sobre los Creadores: ${creatorDossier.creatorBioEs}" else "About the Creators: ${creatorDossier.creatorBioEn}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) "Cómo Fue Creada: ${creatorDossier.creationStoryEs}" else "How It Was Created: ${creatorDossier.creationStoryEn}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) creatorDossier.styleAndLiturgicalUseEs else creatorDossier.styleAndLiturgicalUseEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    InlineHymnTablatureDrawer(
                        hymnId = entry.id,
                        title = entry.titleEn,
                        keyOrTone = entry.composerAndEra,
                        isEs = isEs
                    )

                    // Real Public-Domain Choir, Vocal & Symphony Orchestra Streaming + Offline Download Row
                    if (entry.category != SacredMusicCategory.FREE_RADIO_STREAMS) {
                        val isBufferingThis = isBufferingRealAudio && playingRealHymnId == entry.id
                        val downloadPct = downloadProgressMap[entry.id]
                        val fileSizeBadge = remember(entry.id, savedRealAudioIds) {
                            OfflineRealMusicAudioRepository.savedFileSizeLabel(context, entry.id)
                        }
                        if (realAudioMeta != null) {
                            Text(
                                text = if (isEs) {
                                    "🎻 Intérprete real: ${realAudioMeta.performerLabelEs}"
                                } else {
                                    "🎻 Real Recording: ${realAudioMeta.performerLabelEn}"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (isDownloadingThis && downloadPct != null) {
                            LinearProgressIndicator(
                                progress = { downloadPct },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (isSavedRealMp3) {
                                Button(
                                    onClick = {
                                        OfflineRealMusicAudioRepository.togglePlayOfflineFile(context, entry.id)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("music_play_saved_mp3_${entry.id}")
                                ) {
                                    Icon(
                                        imageVector = if (playingRealMp3) Icons.Rounded.Stop else Icons.Rounded.GraphicEq,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        if (playingRealMp3) {
                                            if (isEs) "Detener Coro/Orquesta" else "Stop Real Audio"
                                        } else {
                                            val sizeSuffix = fileSizeBadge?.let { " ($it)" }.orEmpty()
                                            if (isEs) "Escuchar Real Offline$sizeSuffix" else "Play Real Choir/Orch Offline$sizeSuffix"
                                        },
                                        maxLines = 1
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        OfflineRealMusicAudioRepository.deleteOfflineRecording(context, entry.id)
                                        downloadStatusMessage = if (isEs) {
                                            "Grabación eliminada de la memoria local."
                                        } else {
                                            "Removed offline recording from device storage."
                                        }
                                    },
                                    modifier = Modifier.testTag("music_delete_mp3_${entry.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.DeleteOutline,
                                        contentDescription = if (isEs) "Eliminar audio guardado" else "Delete saved audio",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                // Instant Live Stream of Real Choir / Orchestra + 1-Tap Offline Download
                                Button(
                                    enabled = !isBufferingThis,
                                    onClick = {
                                        scope.launch {
                                            val res = OfflineRealMusicAudioRepository.toggleStreamOrPlayRealAudio(
                                                context = context,
                                                hymnId = entry.id,
                                                fallbackTitleQuery = entry.titleEn.substringBefore("(").trim()
                                            )
                                            if (res.isFailure) {
                                                downloadStatusMessage = if (isEs) {
                                                    "No se pudo conectar al streaming real ahora; toca Descargar o Melodía Offline."
                                                } else {
                                                    "Could not start live stream right now; try Download Offline or Offline Melody."
                                                }
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("music_stream_real_${entry.id}")
                                ) {
                                    if (isBufferingThis) {
                                        CircularProgressIndicator(
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isEs) "Cargando..." else "Loading...", maxLines = 1)
                                    } else {
                                        Icon(
                                            imageVector = if (playingRealMp3 && isStreamingRealAudio) Icons.Rounded.Stop else Icons.Rounded.GraphicEq,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(5.dp))
                                        Text(
                                            if (playingRealMp3 && isStreamingRealAudio) {
                                                if (isEs) "Detener Real" else "Stop Stream"
                                            } else {
                                                if (isEs) "Coro/Orquesta Real" else "Play Real Choir"
                                            },
                                            maxLines = 1
                                        )
                                    }
                                }
                                OutlinedButton(
                                    enabled = !isDownloadingThis,
                                    onClick = {
                                        downloadingHymnId = entry.id
                                        downloadStatusMessage = if (isEs) {
                                            "Descargando coro/orquesta real de dominio público para «$title»..."
                                        } else {
                                            "Downloading real choir/orchestra recording for \"$title\"..."
                                        }
                                        scope.launch {
                                            val result = OfflineRealMusicAudioRepository.downloadRealAudioOffline(
                                                context = context,
                                                hymnId = entry.id,
                                                fallbackTitleQuery = entry.titleEn.substringBefore("(").trim()
                                            )
                                            downloadingHymnId = null
                                            downloadStatusMessage = if (result.isSuccess) {
                                                val sz = OfflineRealMusicAudioRepository.savedFileSizeLabel(context, entry.id).orEmpty()
                                                if (isEs) {
                                                    "✓ «$title» ($sz) guardado offline en la app!"
                                                } else {
                                                    "✓ Saved \"$title\" ($sz) offline inside Sacred Light!"
                                                }
                                            } else {
                                                if (isEs) {
                                                    "No se pudo descargar ahora; verifica internet e intenta de nuevo."
                                                } else {
                                                    "Download failed right now; check internet connection and try again."
                                                }
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("music_download_mp3_${entry.id}")
                                ) {
                                    if (isDownloadingThis) {
                                        CircularProgressIndicator(
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        val pctLabel = downloadPct?.let { "${(it * 100).toInt()}%" } ?: "..."
                                        Text(if (isEs) "Bajando $pctLabel" else "Saving $pctLabel", maxLines = 1)
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.Download,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(5.dp))
                                        Text(
                                            if (isEs) "Guardar Offline" else "Save Offline",
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val playingSynth = isPlaying && activeTrack == entry.matchingOfflineTrack
                        FilledTonalButton(
                            onClick = { SacredMusicEngine.toggleTrack(entry.matchingOfflineTrack) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (playingSynth) Icons.Rounded.Stop else Icons.Rounded.MusicNote,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                if (playingSynth) {
                                    if (isEs) "Detener Melodía" else "Stop Melody"
                                } else {
                                    if (isEs) "Melodía Auténtica" else "Authentic Melody"
                                },
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = { openSafeExternalUrl(context, entry.publicAccessUrl) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = entry.publicAccessSource,
                                maxLines = 1,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
