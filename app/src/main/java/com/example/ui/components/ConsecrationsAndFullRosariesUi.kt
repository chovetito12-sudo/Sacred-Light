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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.FilterChip
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.ui.platform.LocalContext
import com.example.data.offline.OfflineConsecrationsAndFullRosariesData
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.RoseMary
import com.example.ui.theme.RoseMarySoft

@Composable
fun FullNovenaInstructionsBanner(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val steps = if (isEs) OfflineConsecrationsAndFullRosariesData.fullNovenaInstructionsEs else OfflineConsecrationsAndFullRosariesData.fullNovenaInstructionsEn
    val vocalPrayers = if (isEs) OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEs else OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEn
    val audioId = "novena_full_guide_vocal"
    val isSpeaking = speakingId == audioId

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("novena_full_instructions_card")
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
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Rounded.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = if (isEs) "Cómo Rezar Una Novena Completa (Paso a Paso)" else "How to Pray a Complete Novena (Step-by-Step)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEs) "Incluye Señal de la Cruz, Acto de Contrición, Padre Nuestro, Ave María y Gloria completos"
                            else "Includes full Sign of the Cross, Act of Contrition, Our Father, Hail Mary & Glory Be",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(
                    onClick = { expanded = !expanded },
                    modifier = Modifier.testTag("novena_instructions_toggle")
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand"
                    )
                }
            }

            if (expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    steps.forEach { step ->
                        Text(
                            text = "• $step",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (isEs) "Oraciones Completas para Cada Día de Novena" else "Full Core Prayers for Every Novena Day",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                IconButton(
                                    onClick = { onSpeak(audioId, vocalPrayers, VoiceProfile.Narrator) }
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = if (isSpeaking) "Stop" else "Listen",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            Text(
                                text = vocalPrayers,
                                style = MaterialTheme.typography.bodySmall,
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

@Composable
fun NovenaCompleteDailyPrayersDrawer(
    novenaId: String,
    dayNumber: Int,
    dayIntention: String,
    closingPrayer: String,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    var showFullProtocol by remember(novenaId) { mutableStateOf(false) }
    val vocalPrayers = if (isEs) OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEs else OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEn
    val audioId = "novena_complete_${novenaId}_$dayNumber"
    val isSpeaking = speakingId == audioId

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            onClick = { showFullProtocol = !showFullProtocol },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("novena_full_prayers_toggle_$novenaId")
        ) {
            Icon(
                imageVector = if (showFullProtocol) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                if (showFullProtocol) {
                    if (isEs) "Ocultar Oraciones Completas del Día $dayNumber" else "Hide Full Complete Prayers for Day $dayNumber"
                } else {
                    if (isEs) "Abrir Oraciones Completas e Instrucciones del Día $dayNumber" else "Open Complete Prayers & Step-by-Step for Day $dayNumber"
                }
            )
        }

        if (showFullProtocol) {
            val fullOrderText = if (isEs) {
                "1. SEÑAL DE LA CRUZ Y CONTRICIÓN\n$vocalPrayers\n\n" +
                    "2. INTENCIÓN DEL DÍA $dayNumber\n$dayIntention\n\n" +
                    "3. PAUSA DE SILENCIO: Presenta tu intención personal a Dios.\n\n" +
                    "4. ORACIÓN FINAL COMPLETA\n$closingPrayer\n\n" +
                    "5. BENDICIÓN FINAL: En el nombre del Padre, y del Hijo, y del Espíritu Santo. Amén."
            } else {
                "1. OPENING PRAYERS (Sign of the Cross, Act of Contrition, Our Father, Hail Mary & Glory Be)\n$vocalPrayers\n\n" +
                    "2. DAY $dayNumber INTENTION & MEDITATION\n$dayIntention\n\n" +
                    "3. QUIET MOMENT: Speak your personal intention from the heart to God.\n\n" +
                    "4. COMPLETE CLOSING PRAYER\n$closingPrayer\n\n" +
                    "5. FINAL SIGN OF THE CROSS: In the name of the Father, and of the Son, and of the Holy Spirit. Amen."
            }
            Surface(
                color = CandleGoldLight.copy(alpha = 0.42f),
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
                            text = if (isEs) "Guía Completa • Día $dayNumber de 9" else "Complete Full-Text Order • Day $dayNumber of 9",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FilledTonalButton(
                            onClick = { onSpeak(audioId, fullOrderText, VoiceProfile.Narrator) }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Todo" else "Listen Full"))
                        }
                    }
                    Text(
                        text = fullOrderText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun FullRosaryGuideAndChapletsPanel(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier,
    globalOriginalLanguage: Boolean = false
) {
    var showFullRosaryManual by remember { mutableStateOf(false) }
    val steps = if (isEs) OfflineConsecrationsAndFullRosariesData.fullRosaryStepByStepEs else OfflineConsecrationsAndFullRosariesData.fullRosaryStepByStepEn
    val openingClosing = if (isEs) OfflineConsecrationsAndFullRosariesData.fullRosaryOpeningAndClosingPrayersEs else OfflineConsecrationsAndFullRosariesData.fullRosaryOpeningAndClosingPrayersEn
    val chaplets = OfflineConsecrationsAndFullRosariesData.allAdditionalRosariesAndChaplets

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = RoseMarySoft.copy(alpha = 0.55f)),
            border = BorderStroke(1.dp, RoseMary.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("rosary_complete_guide_card")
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Guía Completa del Santo Rosario (Paso a Paso + Todas las Oraciones)" else "Complete Holy Rosary Guide (Step-by-Step + All Full Prayers)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEs) "Credo de los Apóstoles, Oración de Fátima, Salve Regina y Oración Final completas"
                            else "Full Apostles' Creed, Fatima Prayer, Hail Holy Queen (Salve Regina) & Final Rosary Prayer",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = { showFullRosaryManual = !showFullRosaryManual },
                        modifier = Modifier.testTag("rosary_complete_guide_toggle")
                    ) {
                        Icon(
                            imageVector = if (showFullRosaryManual) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = if (showFullRosaryManual) "Collapse" else "Expand"
                        )
                    }
                }

                if (showFullRosaryManual) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        steps.forEach { step ->
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                val audioId = "rosary_opening_closing_full"
                                val isSpeaking = speakingId == audioId
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = if (isEs) "Oraciones Iniciales y Finales Completas" else "Full Opening & Closing Prayers",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = RoseMary
                                    )
                                    IconButton(onClick = { onSpeak(audioId, openingClosing, VoiceProfile.Narrator) }) {
                                        Icon(
                                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = if (isSpeaking) "Stop" else "Listen",
                                            tint = RoseMary
                                        )
                                    }
                                }
                                Text(
                                    text = openingClosing,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = if (isEs) "Más Rosarios y Coronillas Completas (${chaplets.size} — 100% Sin Conexión)"
            else "More Complete Rosaries & Chaplets (${chaplets.size} — 100% Offline)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        val chapletContext = LocalContext.current
        chaplets.forEach { guide ->
            var expanded by remember(guide.id) { mutableStateOf(false) }
            var showFullscreenChaplet by remember(guide.id) { mutableStateOf(false) }
            val title = if (isEs) guide.titleEs else guide.titleEn
            val origin = if (isEs) guide.originEs else guide.originEn
            val beads = if (isEs) guide.beadStructureEs else guide.beadStructureEn
            val desc = if (isEs) guide.descriptionEs else guide.descriptionEn
            val guideSteps = if (isEs) guide.stepByStepInstructionsEs else guide.stepByStepInstructionsEn
            val fullPrayers = if (isEs) guide.completePrayersTextEs else guide.completePrayersTextEn
            val audioId = "chaplet_${guide.id}"
            val isSpeaking = speakingId == audioId
            var activeChapletStep by remember(guide.id) { mutableIntStateOf(0) }
            val uniqueChapletArt = remember(guide.id) {
                UniqueSacredArtworkResolver.uniqueArtForDevotion(
                    context = chapletContext,
                    devotionId = guide.id,
                    titleEn = guide.titleEn,
                    originOrTraditionEn = guide.originEn
                )
            }
            val stepBeadArt = remember(guide.id, activeChapletStep) {
                UniqueSacredArtworkResolver.uniqueArtForChapletBead(
                    context = chapletContext,
                    chapletId = guide.id,
                    beadIndex = activeChapletStep,
                    titleEn = guide.titleEn,
                    originEn = guide.originEn
                )
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("chaplet_card_${guide.id}")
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
                            imageUriOrPath = uniqueChapletArt,
                            fallbackDrawableRes = guide.artworkRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = origin,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = origin,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = beads,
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
                        text = desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                BundledOfflineAssetImage(
                                    imageUriOrPath = stepBeadArt ?: uniqueChapletArt,
                                    fallbackDrawableRes = guide.artworkRes,
                                    contentDescription = "$title — ${if (isEs) "Paso ${activeChapletStep + 1}" else "Step ${activeChapletStep + 1}"}",
                                    contentScale = ContentScale.Crop,
                                    enableFullscreenOnClick = true,
                                    fullscreenTitle = "$title — ${if (isEs) "Cuenta / Paso ${activeChapletStep + 1}" else "Bead / Step ${activeChapletStep + 1}"}",
                                    fullscreenSubtitle = guideSteps.getOrElse(activeChapletStep) { origin },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(144.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Cuenta ${activeChapletStep + 1}/${guideSteps.size.coerceAtLeast(1)} • Arte único" else "Bead ${activeChapletStep + 1}/${guideSteps.size.coerceAtLeast(1)} • Unique Art",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            if (guideSteps.isNotEmpty()) {
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    itemsIndexed(guideSteps) { idx, _ ->
                                        FilterChip(
                                            selected = activeChapletStep == idx,
                                            onClick = { activeChapletStep = idx },
                                            label = { Text(if (isEs) "Paso ${idx + 1}" else "Bead ${idx + 1}") }
                                        )
                                    }
                                }
                            }
                            Text(
                                text = if (isEs) "Instrucciones Paso a Paso" else "Step-by-Step Instructions",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            guideSteps.forEachIndexed { idx, s ->
                                Text(
                                    text = s,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (idx == activeChapletStep) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (idx == activeChapletStep) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Surface(
                                color = CandleGoldLight.copy(alpha = 0.42f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = if (isEs) "Oraciones Completas" else "Complete Prayers",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        FilledTonalButton(
                                            onClick = { onSpeak(audioId, "$title. $fullPrayers", VoiceProfile.Narrator) }
                                        ) {
                                            Icon(
                                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Orar" else "Listen"))
                                        }
                                    }
                                    Text(
                                        text = fullPrayers,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            OriginalLanguagePerCardSection(
                                itemId = "chaplet_${guide.id}",
                                titleEn = guide.titleEn,
                                titleEs = guide.titleEs,
                                categoryHint = guide.originEn,
                                globalOriginalEnabled = globalOriginalLanguage,
                                isEs = isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak
                            )
                            OutlinedButton(
                                onClick = { showFullscreenChaplet = true },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Pantalla Completa / Letra Grande" else "Full Screen / Large Font")
                            }
                        }
                    }
                }
            }

            if (showFullscreenChaplet) {
                FullscreenPrayerReaderDialog(
                    title = title,
                    subtitle = "$origin • $beads",
                    bodyText = "${guideSteps.joinToString("\n")}\n\n$fullPrayers",
                    artworkUri = uniqueChapletArt,
                    fallbackArtworkRes = guide.artworkRes,
                    isEs = isEs,
                    isSpeaking = isSpeaking,
                    onToggleSpeak = { onSpeak(audioId, "$title. $fullPrayers", VoiceProfile.Narrator) },
                    onDismiss = { showFullscreenChaplet = false },
                    extraNote = desc,
                    originalLanguageContent = {
                        OriginalLanguagePerCardSection(
                            itemId = "chaplet_modal_${guide.id}",
                            titleEn = guide.titleEn,
                            titleEs = guide.titleEs,
                            categoryHint = guide.originEn,
                            globalOriginalEnabled = globalOriginalLanguage,
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun ConsecrationsLibrarySection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier,
    globalOriginalLanguage: Boolean = false
) {
    var searchQuery by remember { mutableStateOf("") }
    val all = OfflineConsecrationsAndFullRosariesData.allConsecrations
    val filtered = remember(searchQuery, isEs) {
        val q = searchQuery.trim()
        if (q.isEmpty()) all else all.filter { c ->
            c.titleEn.contains(q, ignoreCase = true) ||
                c.titleEs.contains(q, ignoreCase = true) ||
                c.traditionEn.contains(q, ignoreCase = true) ||
                c.traditionEs.contains(q, ignoreCase = true) ||
                c.descriptionEn.contains(q, ignoreCase = true) ||
                c.descriptionEs.contains(q, ignoreCase = true)
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Tesoro de Consagraciones Completas (${all.size})" else "Complete Consecrations Treasury (${all.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Consagrarse significa entregar con amor tu vida, hogar, familia o labor a Dios. Cada consagración incluye descripción completa, instrucciones paso a paso, Acto completo y renovación diaria (100% sin conexión)."
                    else "Consecration means lovingly setting apart your heart, home, family, or work for God. Every consecration below includes its full description, step-by-step preparation instructions, complete Act of Consecration, and daily renewal (100% offline).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        SolemnLatinConsecrationsShowcase(
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar consagraciones (María, Sagrado Corazón, San José, Familia, Tierra)..."
                    else "Search consecrations (Mary, Sacred Heart, St. Joseph, Family, Earth, Holy Spirit)..."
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
                .testTag("consecrations_search_input")
        )

        val consContext = LocalContext.current
        filtered.forEach { item ->
            var expanded by remember(item.id) { mutableStateOf(false) }
            var showFullscreenCons by remember(item.id) { mutableStateOf(false) }
            val title = if (isEs) item.titleEs else item.titleEn
            val tradition = if (isEs) item.traditionEs else item.traditionEn
            val prep = if (isEs) item.prepDurationEs else item.prepDurationEn
            val desc = if (isEs) item.descriptionEs else item.descriptionEn
            val steps = if (isEs) item.instructionsEs else item.instructionsEn
            val fullPrayer = if (isEs) item.fullPrayerEs else item.fullPrayerEn
            val dailyRenewal = if (isEs) item.dailyRenewalEs else item.dailyRenewalEn
            val audioId = "consecration_${item.id}"
            val isSpeaking = speakingId == audioId
            val uniqueConsArt = remember(item.id) {
                UniqueSacredArtworkResolver.uniqueArtForDevotion(
                    context = consContext,
                    devotionId = item.id,
                    titleEn = item.titleEn,
                    originOrTraditionEn = item.traditionEn
                )
            }

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("consecration_card_${item.id}")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = uniqueConsArt,
                            fallbackDrawableRes = item.artworkRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = tradition,
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = prep,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = tradition,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(
                            onClick = { expanded = !expanded },
                            modifier = Modifier.testTag("consecration_expand_${item.id}")
                        ) {
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand"
                            )
                        }
                    }

                    Text(
                        text = desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (expanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = if (isEs) "Instrucciones y Preparación Paso a Paso" else "Step-by-Step Preparation & Instructions",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            steps.forEach { s ->
                                Text(
                                    text = "• $s",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            Surface(
                                color = CandleGoldLight.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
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
                                        Text(
                                            text = if (isEs) "Acto Completo de Consagración" else "Complete Act of Consecration",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        FilledTonalButton(
                                            onClick = { onSpeak(audioId, "$title. $fullPrayer", VoiceProfile.Narrator) }
                                        ) {
                                            Icon(
                                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Orar" else "Listen"))
                                        }
                                    }
                                    Text(
                                        text = fullPrayer,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Renovación Diaria Breve" else "Short Daily Renewal",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = dailyRenewal,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            OriginalLanguagePerCardSection(
                                itemId = "cons_${item.id}",
                                titleEn = item.titleEn,
                                titleEs = item.titleEs,
                                categoryHint = item.traditionEn,
                                globalOriginalEnabled = globalOriginalLanguage,
                                isEs = isEs,
                                speakingId = speakingId,
                                onSpeak = onSpeak
                            )
                            OutlinedButton(
                                onClick = { showFullscreenCons = true },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Pantalla Completa / Letra Grande" else "Full Screen / Large Font")
                            }
                        }
                    } else {
                        OriginalLanguagePerCardSection(
                            itemId = "cons_preview_${item.id}",
                            titleEn = item.titleEn,
                            titleEs = item.titleEs,
                            categoryHint = item.traditionEn,
                            globalOriginalEnabled = globalOriginalLanguage,
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                        OutlinedButton(
                            onClick = { expanded = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (isEs) "Abrir Instrucciones y Oración Completa" else "Open Step-by-Step Instructions & Full Prayer"
                            )
                        }
                    }
                }
            }

            if (showFullscreenCons) {
                FullscreenPrayerReaderDialog(
                    title = title,
                    subtitle = "$tradition • $prep",
                    bodyText = "$fullPrayer\n\n— ${if (isEs) "Renovación Diaria" else "Daily Renewal"} —\n$dailyRenewal",
                    artworkUri = uniqueConsArt,
                    fallbackArtworkRes = item.artworkRes,
                    isEs = isEs,
                    isSpeaking = isSpeaking,
                    onToggleSpeak = { onSpeak(audioId, "$title. $fullPrayer", VoiceProfile.Narrator) },
                    onDismiss = { showFullscreenCons = false },
                    extraNote = steps.joinToString("\n• ", prefix = "• "),
                    originalLanguageContent = {
                        OriginalLanguagePerCardSection(
                            itemId = "cons_modal_${item.id}",
                            titleEn = item.titleEn,
                            titleEs = item.titleEs,
                            categoryHint = item.traditionEn,
                            globalOriginalEnabled = globalOriginalLanguage,
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }
                )
            }
        }
    }
}
