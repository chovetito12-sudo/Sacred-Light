package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.offline.DevotionalArtTheme
import com.example.data.offline.OfflineDevotionalArtGalleryData
import com.example.media.VoiceProfile

@Composable
fun SacredDevotionalArtGallerySection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTheme by remember { mutableStateOf(DevotionalArtTheme.ALL) }
    var gemFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Famous Masterworks, 2 = Lesser-Known Gems
    var searchQuery by remember { mutableStateOf("") }

    val allWorks = OfflineDevotionalArtGalleryData.allDevotionalArtworks
    val filtered = remember(selectedTheme, gemFilter, searchQuery, isEs) {
        val q = searchQuery.trim()
        allWorks.filter { art ->
            val themeOk = selectedTheme == DevotionalArtTheme.ALL || art.theme == selectedTheme
            val gemOk = when (gemFilter) {
                1 -> !art.isLesserKnown
                2 -> art.isLesserKnown
                else -> true
            }
            val qOk = q.isEmpty() ||
                art.titleEn.contains(q, ignoreCase = true) ||
                art.titleEs.contains(q, ignoreCase = true) ||
                art.artistAndYear.contains(q, ignoreCase = true) ||
                art.descriptionEn.contains(q, ignoreCase = true) ||
                art.descriptionEs.contains(q, ignoreCase = true)
            themeOk && gemOk && qOk
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("devotional_art_gallery_section"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Galerías Devocionales Sin Conexión (${allWorks.size} Obras)"
                        else "Offline Sacred Devotional Galleries (${allWorks.size} Artworks)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Santa Madre María • Jesús • Nuestro Padre • Espíritu Santo • La Tierra y Creación • Los Santos. Toca cualquier miniatura para verla en pantalla completa con zoom (100% sin conexión)."
                    else "Holy Mother Mary • Jesus Christ • God Our Father • The Holy Spirit • God's Earth & Creation • The Saints. Tap any thumbnail for crystal-clear full-screen zoom (100% offline).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        // Theme Selector Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(DevotionalArtTheme.entries) { theme ->
                val count = if (theme == DevotionalArtTheme.ALL) allWorks.size else allWorks.count { it.theme == theme }
                FilterChip(
                    selected = selectedTheme == theme,
                    onClick = { selectedTheme = theme },
                    label = { Text("${if (isEs) theme.labelEs else theme.labelEn} ($count)") },
                    modifier = Modifier.testTag("devotional_theme_${theme.name.lowercase()}")
                )
            }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = gemFilter == 0,
                    onClick = { gemFilter = 0 },
                    label = { Text(if (isEs) "Todas" else "All Works") }
                )
            }
            item {
                FilterChip(
                    selected = gemFilter == 1,
                    onClick = { gemFilter = 1 },
                    label = { Text(if (isEs) "Obras Maestras" else "Known Masterworks") }
                )
            }
            item {
                FilterChip(
                    selected = gemFilter == 2,
                    onClick = { gemFilter = 2 },
                    label = { Text(if (isEs) "Joyas Poco Conocidas" else "Lesser-Known Gems") }
                )
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar pinturas, íconos, frescos o dibujos (María, Jesús, Padre, Espíritu, Tierra, Santos)..."
                    else "Search paintings, icons, frescoes & drawings (Mary, Jesus, Father, Holy Spirit, Earth, Saints)..."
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
                .testTag("devotional_art_search_input")
        )

        // Responsive 2-column thumbnail showcase with tap-to-fullscreen on every painting
        val rows = remember(filtered) { filtered.chunked(2) }
        rows.forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { art ->
                    val title = if (isEs) art.titleEs else art.titleEn
                    val desc = if (isEs) art.descriptionEs else art.descriptionEn
                    val audioId = "dev_art_${art.id}"
                    val isSpeaking = speakingId == audioId

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("devotional_art_card_${art.id}")
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            BundledOfflineAssetImage(
                                imageUriOrPath = art.assetUri,
                                fallbackDrawableRes = art.fallbackDrawableRes,
                                contentDescription = title,
                                contentScale = ContentScale.Crop,
                                enableFullscreenOnClick = true,
                                fullscreenTitle = title,
                                fullscreenSubtitle = "${art.artistAndYear} • ${art.sourceOrMuseum}\n$desc",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(142.dp)
                                    .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                            )
                            Column(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Surface(
                                        color = if (art.isLesserKnown) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = if (art.isLesserKnown) {
                                                if (isEs) "Poco Conocida" else "Hidden Gem"
                                            } else {
                                                if (isEs) art.theme.labelEs else art.theme.labelEn
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { onSpeak(audioId, "$title. ${art.artistAndYear}. $desc", VoiceProfile.Narrator) }
                                    ) {
                                        Icon(
                                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = if (isSpeaking) "Stop" else "Listen",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = art.artistAndYear,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Fullscreen,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (isEs) "Toca la imagen para pantalla completa" else "Tap artwork for full-screen",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
                if (pair.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}
