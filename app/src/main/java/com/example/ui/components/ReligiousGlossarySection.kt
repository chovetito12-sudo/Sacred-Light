package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Straighten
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.GlossaryCategory
import com.example.data.offline.OfflineReligiousGlossaryData
import com.example.media.VoiceProfile

/**
 * Complete 100% Offline A–Z Religious, Biblical, Liturgical, Sacramental & Theological Glossary
 * with instant search, A–Z letter jump bar, category filters, etymologies, Scripture references,
 * Read-Aloud audio narration, and Ask Guide integration.
 */
@Composable
fun ReligiousGlossarySection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var glossarySubTab by remember { mutableIntStateOf(0) } // 0 = A-Z Terms, 1 = Weights & Measures, 2 = Biblical & Historical Maps
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(GlossaryCategory.ALL) }
    var selectedLetter by remember { mutableStateOf<Char?>(null) }
    var expandedId by remember { mutableStateOf<String?>(null) }

    val allTerms = remember(isEs) {
        OfflineReligiousGlossaryData.allTerms.sortedBy { it.displayTerm(isEs).lowercase() }
    }
    val availableLetters = remember(allTerms, isEs) {
        allTerms.map { it.firstLetter(isEs) }.distinct().sorted()
    }

    val filteredTerms = remember(allTerms, searchQuery, selectedCategory, selectedLetter, isEs) {
        val q = searchQuery.trim()
        allTerms.filter { item ->
            val catOk = selectedCategory == GlossaryCategory.ALL || item.category == selectedCategory
            val letterOk = selectedLetter == null || item.firstLetter(isEs) == selectedLetter
            val queryOk = q.isEmpty() ||
                item.termEn.contains(q, ignoreCase = true) ||
                item.termEs.contains(q, ignoreCase = true) ||
                item.etymology.contains(q, ignoreCase = true) ||
                item.definitionEn.contains(q, ignoreCase = true) ||
                item.definitionEs.contains(q, ignoreCase = true) ||
                item.reference.contains(q, ignoreCase = true)
            catOk && letterOk && queryOk
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("religious_glossary_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 3-Tab Sacred Reference Switcher: A–Z Glossary | Weights & Measures | Biblical & Historical Maps
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = glossarySubTab == 0,
                    onClick = { glossarySubTab = 0 },
                    label = {
                        Text(if (isEs) "Glosario A–Z (${allTerms.size})" else "A–Z Terms (${allTerms.size})")
                    },
                    leadingIcon = {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("glossary_subtab_terms")
                )
            }
            item {
                FilterChip(
                    selected = glossarySubTab == 1,
                    onClick = { glossarySubTab = 1 },
                    label = {
                        Text(if (isEs) "Pesos y Medidas" else "Weights & Measures")
                    },
                    leadingIcon = {
                        Icon(Icons.Rounded.Straighten, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("glossary_subtab_weights")
                )
            }
            item {
                FilterChip(
                    selected = glossarySubTab == 2,
                    onClick = { glossarySubTab = 2 },
                    label = {
                        Text(if (isEs) "Mapas Bíblicos (22)" else "Biblical Maps (22)")
                    },
                    leadingIcon = {
                        Icon(Icons.Rounded.Map, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.testTag("glossary_subtab_maps")
                )
            }
        }

        if (glossarySubTab == 1) {
            BiblicalWeightsAndMeasuresSection(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak,
                onAskCompanion = onAskCompanion
            )
        } else if (glossarySubTab == 2) {
            BiblicalHistoricalMapsSection(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak,
                onAskCompanion = onAskCompanion
            )
        } else {
            // Glossary Header Card
            Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Glosario Completo de Términos Religiosos" else "Complete Religious Terms Glossary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${allTerms.size} palabras bíblicas, litúrgicas y teológicas A–Z • 100% sin conexión"
                            } else {
                                "${allTerms.size} biblical, liturgical, sacramental & theological terms A–Z • 100% offline"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Explora el origen hebreo, griego, arameo o latín, definiciones claras y citas bíblicas de cada palabra sagrada, con lectura en voz alta."
                    } else {
                        "Explore Hebrew, Greek, Aramaic, and Latin roots, plain-language definitions, and Scripture references for sacred words—with instant Read-Aloud."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Instant Search Field
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar palabra, raíz griega/hebrea o significado..."
                    else "Search word, Hebrew/Greek/Latin root, or meaning..."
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
                .testTag("glossary_search_input")
        )

        // Category Filter Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(GlossaryCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("glossary_cat_${cat.name.lowercase()}")
                )
            }
        }

        // A–Z Quick-Jump Bar
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = selectedLetter == null,
                    onClick = { selectedLetter = null },
                    label = { Text(if (isEs) "A–Z" else "All") }
                )
            }
            items(availableLetters) { letter ->
                FilterChip(
                    selected = selectedLetter == letter,
                    onClick = { selectedLetter = if (selectedLetter == letter) null else letter },
                    label = { Text(letter.toString()) },
                    modifier = Modifier.testTag("glossary_letter_$letter")
                )
            }
        }

        Text(
            text = if (isEs) {
                "Mostrando ${filteredTerms.size} de ${allTerms.size} términos"
            } else {
                "Showing ${filteredTerms.size} of ${allTerms.size} terms"
            },
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (filteredTerms.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isEs) {
                        "No se encontraron términos con ese filtro. Prueba otra letra o palabra clave."
                    } else {
                        "No terms matched that filter. Try clearing the search or choosing another letter."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            filteredTerms.forEach { term ->
                val isExpanded = expandedId == term.id
                val audioId = "glossary_${term.id}"
                val isSpeaking = speakingId == audioId
                val title = term.displayTerm(isEs)
                val definition = term.displayDefinition(isEs)

                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        width = if (isExpanded) 1.5.dp else 1.dp,
                        color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedId = if (isExpanded) null else term.id }
                        .testTag("glossary_card_${term.id}")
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
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Text(
                                    text = "${if (isEs) term.category.labelEs else term.category.labelEn} • ${term.etymology}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (isExpanded) {
                                    if (isEs) "Contraer" else "Collapse"
                                } else {
                                    if (isEs) "Expandir" else "Expand"
                                },
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = definition,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = if (isExpanded) 12 else 2
                        )

                        AnimatedVisibility(visible = isExpanded) {
                            Column(
                                modifier = Modifier.padding(top = 6.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = if (isEs) {
                                            "Referencia Bíblica / Tradición: ${term.reference}"
                                        } else {
                                            "Scripture / Tradition Reference: ${term.reference}"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilledTonalButton(
                                        onClick = {
                                            val speech = "$title. ${term.etymology}. $definition"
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
                                    FilledTonalButton(
                                        onClick = {
                                            val prompt = if (isEs) {
                                                "Explíquenme con más profundidad y ejemplos cotidianos el significado espiritual del término '$title' (${term.reference})."
                                            } else {
                                                "Please explain the spiritual meaning of '$title' (${term.reference}) with warm everyday examples for our family."
                                            }
                                            onAskCompanion(prompt)
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) "Preguntar" else "Ask Guide")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        }
    }
}
