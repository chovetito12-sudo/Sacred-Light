package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Close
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.offline.BiblicalMeasureCategory
import com.example.data.offline.OfflineBiblicalWeightsAndMeasuresData
import com.example.media.VoiceProfile

/**
 * 100% Offline Biblical Weights, Measures, Coinage & Sacred Time Guide
 * featuring an Interactive Biblical Unit Converter with famous Scripture presets
 * (Noah's Ark, Goliath, Cana Stone Jars, Road to Emmaus, 30 Shekels, 10,000 Talents).
 */
@Composable
fun BiblicalWeightsAndMeasuresSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf(BiblicalMeasureCategory.ALL) }
    var searchQuery by remember { mutableStateOf("") }

    // Interactive Offline Converter state
    val converterUnits = OfflineBiblicalWeightsAndMeasuresData.converterUnits
    var selectedUnitId by remember { mutableStateOf("len_cubit") }
    var quantityInput by remember { mutableStateOf("300") }
    var activePresetNote by remember {
        mutableStateOf<String?>(
            if (isEs) "Génesis 6:15 — 300 codos de largo del Arca de Noé."
            else "Genesis 6:15 — 300 cubits: Length of Noah's Ark."
        )
    }

    val activeUnit = remember(selectedUnitId) {
        converterUnits.firstOrNull { it.id == selectedUnitId } ?: converterUnits.first()
    }
    val parsedQty = quantityInput.replace(",", "").toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0

    val filteredUnits = remember(selectedCategory, searchQuery) {
        val q = searchQuery.trim()
        OfflineBiblicalWeightsAndMeasuresData.allUnits.filter { unit ->
            val catOk = selectedCategory == BiblicalMeasureCategory.ALL || unit.category == selectedCategory
            val qOk = q.isEmpty() ||
                unit.nameEn.contains(q, ignoreCase = true) ||
                unit.nameEs.contains(q, ignoreCase = true) ||
                unit.ancientTerm.contains(q, ignoreCase = true) ||
                unit.explanationEn.contains(q, ignoreCase = true) ||
                unit.explanationEs.contains(q, ignoreCase = true) ||
                unit.scriptureRefs.contains(q, ignoreCase = true)
            catOk && qOk
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("biblical_weights_measures_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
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
                        color = MaterialTheme.colorScheme.secondary,
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Straighten,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Pesos, Medidas y Monedas Bíblicas" else "Biblical Weights, Measures & Coins",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${OfflineBiblicalWeightsAndMeasuresData.allUnits.size} unidades sagradas + conversor instantáneo sin conexión"
                            } else {
                                "${OfflineBiblicalWeightsAndMeasuresData.allUnits.size} ancient Bible units + instant offline converter"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Convierte codos, siclos, talentos, denarios, efás, metretas y estadios a medidas modernas métricas e imperiales con ejemplos bíblicos reales."
                    } else {
                        "Convert cubits, shekels, talents, denarii, ephahs, metretes, and stadia into modern Metric & US units with Scripture context."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        // Interactive Offline Biblical Converter Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("biblical_converter_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Calculate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) "Conversor Bíblico Instantáneo" else "Interactive Biblical Converter",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Famous Bible Measurement Presets
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(OfflineBiblicalWeightsAndMeasuresData.famousPresets, key = { it.id }) { preset ->
                        FilterChip(
                            selected = selectedUnitId == preset.unitId && parsedQty == preset.quantity,
                            onClick = {
                                selectedUnitId = preset.unitId
                                quantityInput = if (preset.quantity == preset.quantity.toLong().toDouble()) {
                                    preset.quantity.toLong().toString()
                                } else {
                                    preset.quantity.toString()
                                }
                                activePresetNote = if (isEs) preset.contextEs else preset.contextEn
                            },
                            label = {
                                Text(
                                    text = if (isEs) preset.labelEs else preset.labelEn,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            modifier = Modifier.testTag("preset_${preset.id}")
                        )
                    }
                }

                // Unit selector chips
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(converterUnits, key = { it.id }) { unit ->
                        FilterChip(
                            selected = selectedUnitId == unit.id,
                            onClick = {
                                selectedUnitId = unit.id
                                activePresetNote = null
                            },
                            label = { Text(unit.displayName(isEs), style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }

                OutlinedTextField(
                    value = quantityInput,
                    onValueChange = { next ->
                        if (next.length <= 12 && next.all { it.isDigit() || it == '.' }) {
                            quantityInput = next
                            activePresetNote = null
                        }
                    },
                    label = {
                        Text(
                            if (isEs) "Cantidad en ${activeUnit.displayName(true)}"
                            else "Quantity in ${activeUnit.displayName(false)}"
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("biblical_converter_input")
                )

                // Computed Metric + US Imperial readout
                val metricTotal = (activeUnit.metricPerUnit ?: 0.0) * parsedQty
                val imperialTotal = (activeUnit.imperialPerUnit ?: 0.0) * parsedQty
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isEs) "Sistema Métrico" else "Metric",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${OfflineBiblicalWeightsAndMeasuresData.formatQuantity(metricTotal)} ${activeUnit.metricUnitSymbol}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isEs) "EE. UU. / Imperial" else "US / Imperial",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                            Text(
                                text = "${OfflineBiblicalWeightsAndMeasuresData.formatQuantity(imperialTotal)} ${activeUnit.imperialUnitSymbol}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }

                if (!activePresetNote.isNullOrBlank()) {
                    Text(
                        text = activePresetNote!!,
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Search & Category Filters
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(if (isEs) "Buscar codo, siclo, talento, denario, vigilia..." else "Search cubit, shekel, talent, denarius, watch...")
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
                .testTag("weights_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(BiblicalMeasureCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("weights_cat_${cat.name.lowercase()}")
                )
            }
        }

        // Detailed Unit Cards
        filteredUnits.forEach { unit ->
            val audioId = "weight_${unit.id}"
            val isSpeaking = speakingId == audioId
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("measure_card_${unit.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = unit.displayName(isEs),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = unit.ancientTerm,
                                style = MaterialTheme.typography.labelSmall,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) unit.category.labelEs else unit.category.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (isEs) "Métrico" else "Metric",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = unit.displayMetric(isEs),
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (isEs) "Imperial / EE. UU." else "US / Imperial",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Text(
                                    text = unit.displayImperial(isEs),
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Text(
                        text = unit.displayExplanation(isEs),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = if (isEs) "Ejemplo Bíblico (${unit.scriptureRefs})" else "Bible Example (${unit.scriptureRefs})",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = unit.displayExample(isEs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalButton(
                            onClick = {
                                val speech = "${unit.displayName(isEs)}. ${unit.displayMetric(isEs)}. ${unit.displayExplanation(isEs)} ${unit.displayExample(isEs)}"
                                onSpeak(audioId, speech, VoiceProfile.Narrator)
                            }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Read Aloud"))
                        }
                        FilledTonalButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Explícame con ejemplos de la Biblia qué era la medida '${unit.nameEs}' (${unit.ancientTerm}) y cómo ayuda a entender las Escrituras."
                                } else {
                                    "Explain the biblical measure '${unit.nameEn}' (${unit.ancientTerm}) with Scripture stories and why it matters."
                                }
                                onAskCompanion(prompt)
                            }
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Preguntar" else "Ask Guide")
                        }
                    }
                }
            }
        }
    }
}
