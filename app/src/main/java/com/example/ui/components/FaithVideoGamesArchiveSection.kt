package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.UnifiedCompanionAndLiaisonCatalog
import com.example.data.offline.FaithGameEra
import com.example.data.offline.FaithGamePlatform
import com.example.data.offline.OfflineFaithVideoGamesArchiveData
import com.example.media.VoiceProfile

/**
 * Complete 115+ Faith Video Games Archive (Treasury Tab 29)
 * Guided by St. Carlo Acutis ("Stay an original, never a photocopy!").
 * STRICTLY HIDDEN whenever Kids Mode or Kids Garden is active!
 */
@Composable
fun FaithVideoGamesArchiveSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val carlo = remember { UnifiedCompanionAndLiaisonCatalog.findById("st-carlo-acutis")!! }
    var searchQuery by remember { mutableStateOf("") }
    var selectedEra by remember { mutableStateOf<FaithGameEra?>(null) }
    var selectedPlatform by remember { mutableStateOf<FaithGamePlatform?>(null) }

    val filteredGames = remember(searchQuery, selectedEra, selectedPlatform) {
        val q = searchQuery.trim().lowercase()
        OfflineFaithVideoGamesArchiveData.all115Games.filter { game ->
            val matchesEra = selectedEra == null || game.era == selectedEra
            val matchesPlatform = selectedPlatform == null || selectedPlatform in game.platforms
            val matchesQuery = q.isEmpty() ||
                game.title.lowercase().contains(q) ||
                game.developer.lowercase().contains(q) ||
                game.genreEn.lowercase().contains(q) ||
                game.genreEs.lowercase().contains(q) ||
                game.descriptionEn.lowercase().contains(q) ||
                game.descriptionEs.lowercase().contains(q) ||
                game.year.toString().contains(q)
            matchesEra && matchesPlatform && matchesQuery
        }
    }

    val carloPreview = if (LocalInspectionMode.current) painterResource(carlo.portraitRes) else null
    val carloSpeakKey = "liaison_speak_st_carlo_acutis"
    val isCarloSpeaking = speakingId == carloSpeakKey

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("faith_video_games_archive_section"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Retro/Indie Arcade Hall + St. Carlo Acutis Liaison Banner
        item(key = "carlo_banner") {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF141E3A)),
                border = BorderStroke(1.5.dp, Color(0xFF64B5F6).copy(alpha = 0.65f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF141E3A), Color(0xFF1E325C), Color(0xFF281E4A))
                            )
                        )
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(66.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, Color(0xFFFFD54F), CircleShape)
                        ) {
                            AsyncImage(
                                model = carlo.portraitRes,
                                contentDescription = if (isEs) carlo.nameEs else carlo.nameEn,
                                placeholder = carloPreview,
                                error = carloPreview,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.SportsEsports, contentDescription = null, tint = Color(0xFFFFD54F), modifier = Modifier.size(18.dp))
                                Text(
                                    text = if (isEs) "Archivo de Videojuegos de Fe (${OfflineFaithVideoGamesArchiveData.all115Games.size})" else "Faith Video Games Archive (${OfflineFaithVideoGamesArchiveData.all115Games.size})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }
                            Text(
                                text = if (isEs) "Guía: San Carlo Acutis • 1982–2026 • Consola, PC, Mac, Web, Móvil e Indie" else "Liaison: St. Carlo Acutis • 1982–2026 • Console, PC, Mac, Browser, Mobile & Indie",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFBBDEFB)
                            )
                        }
                    }
                    Text(
                        text = if (isEs) "«¡Todos nacen originales, pero muchos mueren fotocopias!» Explora más de 115 videojuegos de fe, historia bíblica y creación sana. (Oculto automáticamente en Modo Infantil)." else "“Stay an original, never a photocopy!” Explore 115+ faith-inspired video games across 44 years of Console, PC, Mobile & Indie history. (Strictly hidden in Kids Mode.)",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE3F2FD)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                onSpeak(
                                    carloSpeakKey,
                                    if (isEs) carlo.greetingEs else carlo.greetingEn,
                                    carlo.toVoiceProfile(isEs)
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isCarloSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isCarloSpeaking) (if (isEs) "Parar" else "Stop") else (if (isEs) "Oír a Carlo" else "Hear Carlo"), maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = {
                                onAskCompanion(
                                    if (isEs) "San Carlo Acutis, ¿cómo podemos usar los videojuegos y la tecnología para servir a Dios y ayudar a otros?"
                                    else "St. Carlo Acutis, how can we use video games and technology as a force for kindness and faith?"
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.Forum, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Preguntar" else "Ask Carlo", color = Color.White, maxLines = 1)
                        }
                    }
                }
            }
        }

        // Search + Era & Platform Filters
        item(key = "fvg_filters") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    placeholder = {
                        Text(if (isEs) "Buscar entre 115 videojuegos, años o creadores..." else "Search 115+ faith games, years, or creators...")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("faith_games_search_input")
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = selectedEra == null,
                            onClick = { selectedEra = null },
                            label = { Text(if (isEs) "Todas las Eras" else "All Eras") }
                        )
                    }
                    items(FaithGameEra.entries) { era ->
                        FilterChip(
                            selected = selectedEra == era,
                            onClick = { selectedEra = if (selectedEra == era) null else era },
                            label = { Text(if (isEs) era.labelEs else era.labelEn) }
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = selectedPlatform == null,
                            onClick = { selectedPlatform = null },
                            label = { Text(if (isEs) "Todas Plataformas" else "All Platforms") }
                        )
                    }
                    items(FaithGamePlatform.entries) { plat ->
                        FilterChip(
                            selected = selectedPlatform == plat,
                            onClick = { selectedPlatform = if (selectedPlatform == plat) null else plat },
                            label = { Text(if (isEs) plat.labelEs else plat.labelEn) }
                        )
                    }
                }

                Text(
                    text = if (isEs) "Mostrando ${filteredGames.size} de ${OfflineFaithVideoGamesArchiveData.all115Games.size} juegos" else "Showing ${filteredGames.size} of ${OfflineFaithVideoGamesArchiveData.all115Games.size} archived games",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Game Cards
        items(filteredGames, key = { it.id }) { game ->
            val preview = if (LocalInspectionMode.current) painterResource(game.coverRes) else null
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("faith_game_card_${game.id}")
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    AsyncImage(
                        model = game.coverRes,
                        contentDescription = game.title,
                        placeholder = preview,
                        error = preview,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(width = 82.dp, height = 96.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = game.year.toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = if (isEs) game.traditionTagEs else game.traditionTagEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = game.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${game.developer} • ${if (isEs) game.genreEs else game.genreEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = if (isEs) game.descriptionEs else game.descriptionEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = game.platforms.joinToString(" • ") { if (isEs) it.labelEs else it.labelEn },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(game.infoUrl)))
                                    }
                                },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Ver" else "Info", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
