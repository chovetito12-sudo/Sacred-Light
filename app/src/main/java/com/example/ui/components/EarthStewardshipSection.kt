package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Newspaper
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PanDirection
import com.example.data.network.PublicDomainDownloader
import com.example.data.offline.EarthTopicCategory
import com.example.data.offline.OfflineEarthStewardshipData
import com.example.media.VoiceProfile

@Composable
fun EarthStewardshipSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onOpenDailyNews: () -> Unit = {}
) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf<EarthTopicCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(OfflineEarthStewardshipData.entries.firstOrNull()?.id) }

    val filtered = remember(selectedCategory, searchQuery, isEs) {
        val q = searchQuery.trim()
        OfflineEarthStewardshipData.entries.filter { item ->
            val catMatch = selectedCategory == null || item.category == selectedCategory
            val qMatch = q.isEmpty() ||
                item.titleEn.contains(q, ignoreCase = true) ||
                item.titleEs.contains(q, ignoreCase = true) ||
                item.summaryEn.contains(q, ignoreCase = true) ||
                item.summaryEs.contains(q, ignoreCase = true) ||
                item.detailEn.contains(q, ignoreCase = true) ||
                item.detailEs.contains(q, ignoreCase = true)
            catMatch && qMatch
        }
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.testTag("earth_stewardship_section")
    ) {
        AnimatedArtStage(
            artworkRes = R.drawable.img_earth_garden_1798035484558,
            contentDescription = if (isEs) "Amor y Cuidado de la Tierra, Ciencia y Espacio" else "Love & Care for Earth, Science & Space",
            panDirection = PanDirection.ZOOM_IN_CENTER,
            isKidsStyle = false,
            badgeLabel = if (isEs) {
                "La Majestuosa Creación de Dios • Tierra, Ciencia y Espacio"
            } else {
                "God's Majestic Creation • Earth, Science & Space"
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(186.dp)
                .clip(RoundedCornerShape(22.dp))
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(22.dp)
                )
        )

        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isEs) {
                        "Amar a Dios, Amar al Prójimo y Cuidar Nuestra Casa Común"
                    } else {
                        "Love God, Love Every Neighbor & Care for Our Common Home"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif
                    ),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isEs) {
                        "«¡Cuán numerosas son tus obras, Señor! Todas las hiciste con sabiduría; la tierra está llena de tus criaturas.» (Salmo 104:24) • Inspirado en el Cántico de las Criaturas de San Francisco de Asís y Laudato Si'."
                    } else {
                        "“How many are Your works, O Lord! In wisdom You made them all; the earth is full of Your living creatures.” (Psalm 104:24) • Inspired by St. Francis of Assisi's Canticle of the Sun & Laudato Si'."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) {
                        "Explora organizaciones ambientales, pioneros, medicina natural, energías limpias, especies en peligro, acciones cotidianas y la maravilla del espacio y la tecnología ética — todo disponible offline con enlaces oficiales."
                    } else {
                        "Explore environmental organizations, conservation pioneers, natural medicine & earth science, clean energy, endangered species, practical actions, and space & ethical technology—available offline with verified official links."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                FilledTonalButton(
                    onClick = onOpenDailyNews,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("earth_open_daily_news_button")
                ) {
                    Icon(Icons.Rounded.Newspaper, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (isEs) "Ver Noticias Diarias de Tierra, Ciencia, Espacio y Fe"
                        else "Open Daily Earth, Science, Space & Faith News"
                    )
                }
            }
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar grupos, pioneros, energía, medicina, especies, espacio..."
                    else "Search groups, pioneers, energy, medicine, species, space..."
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
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("earth_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text(if (isEs) "Todo (${OfflineEarthStewardshipData.entries.size})" else "All (${OfflineEarthStewardshipData.entries.size})") },
                    modifier = Modifier.testTag("earth_cat_all")
                )
            }
            items(EarthTopicCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("earth_cat_${cat.name.lowercase()}")
                )
            }
        }

        filtered.forEach { entry ->
            val isExpanded = expandedId == entry.id
            val audioId = "earth_${entry.id}"
            val isSpeaking = speakingId == audioId
            val earthThumbRes = when (entry.category) {
                EarthTopicCategory.GROUPS -> R.drawable.img_earth_garden_1798035484558
                EarthTopicCategory.PIONEERS -> R.drawable.img_saint_francis_assisi
                EarthTopicCategory.SCIENCE_MEDICINE -> R.drawable.img_homeschool_earth_care
                EarthTopicCategory.CLIMATE_CHANGE -> R.drawable.img_classical_calming_storm_1798037956329
                EarthTopicCategory.MEDICINE_WELLNESS -> R.drawable.img_classical_lourdes_grotto_1798052167724
                EarthTopicCategory.CLEAN_ENERGY -> R.drawable.img_hero_sanctuary_1798035482719
                EarthTopicCategory.ENDANGERED_SPECIES -> R.drawable.img_story_creation_garden_1798067957974
                EarthTopicCategory.HOW_TO_HELP -> R.drawable.img_story_good_samaritan
                EarthTopicCategory.SPACE_TECH_SPIRIT -> R.drawable.img_kids_angels_chorus_1798052168993
            }
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandedId = if (isExpanded) null else entry.id }
                    .testTag("earth_card_${entry.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = earthThumbRes,
                            contentDescription = entry.displayTitle(isEs),
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = entry.displayTitle(isEs),
                            fullscreenSubtitle = if (isEs) entry.category.labelEs else entry.category.labelEn,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${if (isEs) entry.category.labelEs else entry.category.labelEn} • ${entry.displayBadge(isEs)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = entry.displayTitle(isEs),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (isExpanded) "Collapse" else "Expand",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    Text(
                        text = entry.displaySummary(isEs),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    AnimatedVisibility(visible = isExpanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = entry.displayDetail(isEs),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Mirada Espiritual" else "Spiritual Perspective",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = entry.displaySpiritualLens(isEs),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val speech = "${entry.displayTitle(isEs)}. ${entry.displaySummary(isEs)} ${entry.displayDetail(isEs)} ${entry.displaySpiritualLens(isEs)}"
                                        onSpeak(audioId, speech, VoiceProfile.Narrator)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                                }
                                if (!entry.url.isNullOrBlank()) {
                                    OutlinedButton(
                                        onClick = { PublicDomainDownloader.openInBrowser(context, entry.url) },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) entry.urlLabelEs else entry.urlLabelEn)
                                    }
                                }
                            }
                            Button(
                                onClick = {
                                    val prompt = if (isEs) {
                                        "Explícame más sobre ${entry.titleEs} y cómo podemos cuidar mejor la Tierra, los animales y a nuestro prójimo con fe y ciencia."
                                    } else {
                                        "Tell me more about ${entry.titleEn} and practical ways to care for Earth, creatures, and fellow humanity with faith and science."
                                    }
                                    onAskCompanion(prompt)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Profundizar con el Guía IA" else "Explore Deeper with AI Guide")
                            }
                        }
                    }
                }
            }
        }
    }
}
