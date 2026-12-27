package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.SaintVoiceCatalog
import com.example.data.offline.CatechismPillar
import com.example.data.offline.OfflineFullCatechismData
import com.example.media.VoiceProfile

/**
 * Complete 4-Part Catholic Catechism Explorer (CCC §§ 1–2865) with pillar filter chips,
 * paragraph/keyword search, deep-link auto-focus from Baptism/Communion/Confirmation/Marriage prep,
 * and feminine voice narration via Our Lady of Guadalupe (Catechism Liaison).
 */
@Composable
fun FullCatechismExplorerSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    requestedSectionId: String? = null,
    onConsumeRequestedSection: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedPillar by remember { mutableStateOf<CatechismPillar?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(OfflineFullCatechismData.allSections.firstOrNull()?.id) }

    LaunchedEffect(requestedSectionId) {
        if (!requestedSectionId.isNullOrBlank()) {
            val target = OfflineFullCatechismData.findById(requestedSectionId)
            if (target != null) {
                selectedPillar = target.pillar
                searchQuery = ""
                expandedId = target.id
            }
            onConsumeRequestedSection()
        }
    }

    val filteredSections = remember(selectedPillar, searchQuery, isEs) {
        val q = searchQuery.trim()
        OfflineFullCatechismData.allSections.filter { sec ->
            val pillarOk = selectedPillar == null || sec.pillar == selectedPillar
            val queryOk = q.isEmpty() ||
                sec.titleEn.contains(q, true) ||
                sec.titleEs.contains(q, true) ||
                sec.cccRange.contains(q, true) ||
                sec.fullTeachingEn.contains(q, true) ||
                sec.fullTeachingEs.contains(q, true) ||
                sec.scriptureAnchors.contains(q, true)
            pillarOk && queryOk
        }
    }

    val guadalupeVoice = remember(isEs) { SacredLiaisonId.OUR_LADY_GUADALUPE.toVoiceProfile(isEs) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoStories,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) {
                            "Catecismo Completo de la Iglesia Católica (CIC §§ 1–2865)"
                        } else {
                            "Complete Catechism of the Catholic Church (CCC §§ 1–2865)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) {
                        "Los 4 Pilares completos —Credo (12 Artículos), Liturgia y 7 Sacramentos, Vida en Cristo y 10 Mandamientos, y Oración Cristiana con las 7 Peticiones del Padre Nuestro— 100% sin conexión."
                    } else {
                        "All 4 Pillars complete — The 12 Articles of the Creed, Liturgy & All 7 Sacraments, Life in Christ & All 10 Commandments, and Christian Prayer with the 7 Petitions of the Our Father — 100% offline."
                    },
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
                    if (isEs) "Buscar capítulo, sacramento, mandamiento o CIC §..."
                    else "Search chapter, sacrament, commandment, or CCC §..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            Icons.Rounded.Close,
                            contentDescription = if (isEs) "Limpiar búsqueda" else "Clear search"
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("full_catechism_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedPillar == null,
                    onClick = { selectedPillar = null },
                    label = {
                        Text(
                            if (isEs) "Todos los 4 Pilares (${OfflineFullCatechismData.allSections.size})"
                            else "All 4 Pillars (${OfflineFullCatechismData.allSections.size})"
                        )
                    },
                    modifier = Modifier.testTag("catechism_pillar_all")
                )
            }
            items(CatechismPillar.entries) { pillar ->
                FilterChip(
                    selected = selectedPillar == pillar,
                    onClick = { selectedPillar = if (selectedPillar == pillar) null else pillar },
                    label = { Text(if (isEs) pillar.shortLabelEs else pillar.shortLabelEn) },
                    modifier = Modifier.testTag("catechism_pillar_${pillar.name.lowercase()}")
                )
            }
        }

        filteredSections.forEach { section ->
            val isExpanded = expandedId == section.id
            val title = if (isEs) section.titleEs else section.titleEn
            val division = if (isEs) section.divisionLabelEs else section.divisionLabelEn
            val teaching = if (isEs) section.fullTeachingEs else section.fullTeachingEn
            val articles = if (isEs) section.keyArticlesEs else section.keyArticlesEn
            val practice = if (isEs) section.livingPracticeEs else section.livingPracticeEn
            val audioId = "full_ccc_${section.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = if (isExpanded) 1.5.dp else 1.dp,
                    color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("full_catechism_card_${section.id}")
            ) {
                Column(
                    modifier = Modifier
                        .clickable { expandedId = if (isExpanded) null else section.id }
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = section.cccRange,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = division,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = section.scriptureAnchors,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = teaching,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            articles.forEach { art ->
                                Text(
                                    text = "• $art",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = (if (isEs) "✦ Vivir la Fe Hoy: " else "✦ Living the Faith Today: ") + practice,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            FilledTonalButton(
                                onClick = {
                                    val fullText = "$title. ${section.cccRange}. $teaching ${articles.joinToString(" ")} $practice"
                                    onSpeak(audioId, fullText, guadalupeVoice)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("full_catechism_listen_${section.id}")
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    if (isSpeaking) {
                                        if (isEs) "Detener Narración" else "Stop Narration"
                                    } else {
                                        if (isEs) "Escuchar con Nuestra Señora de Guadalupe" else "Listen with Our Lady of Guadalupe"
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
