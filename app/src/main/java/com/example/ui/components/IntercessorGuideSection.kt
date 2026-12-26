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
import androidx.compose.foundation.layout.height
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolunteerActivism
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
import com.example.data.offline.IntercessionNeedCategory
import com.example.data.offline.IntercessorGuideStep
import com.example.data.offline.OfflineIntercessorGuideData
import com.example.media.VoiceProfile

/**
 * Extensive 100% Offline Intercessors & Saints Intercession Guide:
 * - Sub-tab 0: Petitions & Needs Directory (36 life needs -> Patron Saints, Patronage, Why Go to Them,
 *              Step-by-Step Instructions, Scripture, Full Complete Prayers, Listen TTS, Jump to Santoral & Community)
 * - Sub-tab 1: How to Be an Intercessor (7 complete steps + Intercessor Consecration Prayer)
 * - Sub-tab 2: How to Ask for Intercession (6 complete steps + Latria vs. Dulia clarity)
 */
@Composable
fun IntercessorGuideSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    onOpenSaintsCompendium: () -> Unit,
    onOpenCommunityPrayersBoard: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeSubTab by remember { mutableIntStateOf(0) } // 0 = Petitions & Saints, 1 = Be an Intercessor, 2 = Ask for Intercession
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(IntercessionNeedCategory.ALL) }
    var expandedPetitionId by remember { mutableStateOf<String?>(OfflineIntercessorGuideData.allPetitions.firstOrNull()?.id) }

    val filteredPetitions = remember(searchQuery, selectedCategory) {
        val q = searchQuery.trim()
        OfflineIntercessorGuideData.allPetitions.filter { entry ->
            val catOk = selectedCategory == IntercessionNeedCategory.ALL || entry.category == selectedCategory
            val qOk = q.isEmpty() ||
                entry.needTitleEn.contains(q, ignoreCase = true) ||
                entry.needTitleEs.contains(q, ignoreCase = true) ||
                entry.patronSaintsEn.contains(q, ignoreCase = true) ||
                entry.patronSaintsEs.contains(q, ignoreCase = true) ||
                entry.patronageSummaryEn.contains(q, ignoreCase = true) ||
                entry.patronageSummaryEs.contains(q, ignoreCase = true) ||
                entry.whyGoToThemEn.contains(q, ignoreCase = true) ||
                entry.fullPrayerEn.contains(q, ignoreCase = true)
            catOk && qOk
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("intercessor_guide_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.VolunteerActivism,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Guía Completa de Intercesores y Santos Patronos" else "Complete Intercessors & Patron Saints Guide",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${OfflineIntercessorGuideData.allPetitions.size} Necesidades y Peticiones • Cómo Ser Intercesor • Cómo Pedir Intercesión • 100% Offline"
                            } else {
                                "${OfflineIntercessorGuideData.allPetitions.size} Life Petitions & Saints • How to Be an Intercessor • How to Ask • 100% Offline"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Aprende paso a paso cómo interceder por otros, cómo pedir oración a amigos en la tierra y a los Santos en el cielo (recordando que la Adoración es solo a Dios), y encuentra la oración completa y el Santo patrono ideal para cada necesidad."
                    } else {
                        "Learn step by step how to stand in the gap for others, how to ask friends on earth and Saints in heaven for prayer (always honoring God alone with adoration), and find full prayers and Patron Saints for every life need."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = onOpenSaintsCompendium,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("intercessor_jump_santoral_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Ver Santoral" else "Open Santoral")
                    }
                    OutlinedButton(
                        onClick = onOpenCommunityPrayersBoard,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("intercessor_jump_community_btn")
                    ) {
                        Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Pedir Oración" else "Post Request")
                    }
                }
            }
        }

        // 3 Sub-Tabs
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            item {
                FilterChip(
                    selected = activeSubTab == 0,
                    onClick = { activeSubTab = 0 },
                    label = {
                        Text(
                            if (isEs) "Peticiones y Santos (${OfflineIntercessorGuideData.allPetitions.size})"
                            else "Petitions & Saints (${OfflineIntercessorGuideData.allPetitions.size})"
                        )
                    },
                    modifier = Modifier.testTag("intercessor_subtab_petitions")
                )
            }
            item {
                FilterChip(
                    selected = activeSubTab == 1,
                    onClick = { activeSubTab = 1 },
                    label = { Text(if (isEs) "Cómo Ser Intercesor" else "How to Be an Intercessor") },
                    modifier = Modifier.testTag("intercessor_subtab_how_to_be")
                )
            }
            item {
                FilterChip(
                    selected = activeSubTab == 2,
                    onClick = { activeSubTab = 2 },
                    label = { Text(if (isEs) "Cómo Pedir Intercesión" else "How to Ask for Intercession") },
                    modifier = Modifier.testTag("intercessor_subtab_how_to_ask")
                )
            }
        }

        when (activeSubTab) {
            0 -> {
                // Search + Category Filter
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            if (isEs) "Buscar necesidad o santo (cáncer, empleo, ansiedad, San Judas...)"
                            else "Search need or saint (cancer, job, anxiety, St. Jude, travel...)"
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
                        .testTag("intercessor_search_input")
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(IntercessionNeedCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                            modifier = Modifier.testTag("intercessor_cat_${cat.name.lowercase()}")
                        )
                    }
                }

                Text(
                    text = if (isEs) {
                        "Mostrando ${filteredPetitions.size} de ${OfflineIntercessorGuideData.allPetitions.size} peticiones y santos intercesores"
                    } else {
                        "Showing ${filteredPetitions.size} of ${OfflineIntercessorGuideData.allPetitions.size} life petitions & patron saints"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                filteredPetitions.forEach { entry ->
                    val isExpanded = expandedPetitionId == entry.id
                    val audioId = "intercessor_${entry.id}"
                    val isSpeaking = speakingId == audioId
                    val needTitle = if (isEs) entry.needTitleEs else entry.needTitleEn
                    val saints = if (isEs) entry.patronSaintsEs else entry.patronSaintsEn
                    val patronage = if (isEs) entry.patronageSummaryEs else entry.patronageSummaryEn
                    val whyGo = if (isEs) entry.whyGoToThemEs else entry.whyGoToThemEn
                    val howTo = if (isEs) entry.howToPrayInstructionsEs else entry.howToPrayInstructionsEn
                    val prayer = if (isEs) entry.fullPrayerEs else entry.fullPrayerEn

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            width = if (isExpanded) 1.5.dp else 1.dp,
                            color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedPetitionId = if (isExpanded) null else entry.id }
                            .testTag("intercessor_card_${entry.id}")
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
                                        text = "${if (isEs) entry.category.labelEs else entry.category.labelEn} • ${entry.feastDay}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = needTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = (if (isEs) "Intercesores: " else "Patron Saints: ") + saints,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Icon(
                                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (isExpanded) {
                                        if (isEs) "Contraer" else "Collapse"
                                    } else {
                                        if (isEs) "Expandir" else "Expand"
                                    }
                                )
                            }

                            Text(
                                text = patronage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            AnimatedVisibility(visible = isExpanded) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = if (isEs) "¿Por qué acudir a ellos?" else "Why Go to Them for Intercession",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            Text(
                                                text = whyGo,
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                            Text(
                                                text = (if (isEs) "Escritura: " else "Scripture Anchor: ") + entry.scriptureRef,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontStyle = FontStyle.Italic,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = if (isEs) "Instrucciones Paso a Paso" else "Step-by-Step Praying Instructions",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer
                                            )
                                            Text(
                                                text = howTo,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = if (isEs) "Oración Completa de Intercesión" else "Complete Intercession Prayer",
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = prayer,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontStyle = FontStyle.Italic
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        FilledTonalButton(
                                            onClick = {
                                                val fullSpeech = "$needTitle. $saints. $whyGo. $prayer"
                                                onSpeak(audioId, fullSpeech, VoiceProfile.Narrator)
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
                                        OutlinedButton(
                                            onClick = {
                                                onReflectInJournal(
                                                    entry.scriptureRef,
                                                    if (isEs) "Intercesión: $needTitle ($saints)" else "Intercession: $needTitle ($saints)"
                                                )
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(Icons.Rounded.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Diario" else "Journal")
                                        }
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = onOpenSaintsCompendium,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Biografía en Santoral" else "Read in Santoral")
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                val q = if (isEs) {
                                                    "Ayúdame a orar con fe por '$needTitle' junto a $saints (${entry.scriptureRef})."
                                                } else {
                                                    "Please pray with me and offer gentle encouragement for '$needTitle' with the example of $saints (${entry.scriptureRef})."
                                                }
                                                onAskCompanion(q)
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Orar con Guía" else "Pray With Guide")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                // How to Be an Intercessor
                IntercessorStepsView(
                    isEs = isEs,
                    headerTitle = if (isEs) "Cómo Ser un Intercesor Fiel (7 Pasos)" else "How to Be a Faithful Intercessor (7 Steps)",
                    headerSubtitle = if (isEs) {
                        "Todo creyente está llamado a ponerse en la brecha con amor por su familia, sus amigos y el mundo. Sigue estos 7 pasos bíblicos y prácticos."
                    } else {
                        "Every believer is invited to stand in the gap in love for family, neighbors, and the whole world. Walk through these 7 biblical, practical steps."
                    },
                    steps = OfflineIntercessorGuideData.howToBeIntercessorSteps,
                    closingPrayerTitle = if (isEs) "Oración de Consagración del Intercesor" else "Daily Intercessor's Offering Prayer",
                    closingPrayerText = if (isEs) OfflineIntercessorGuideData.intercessorConsecrationPrayerEs else OfflineIntercessorGuideData.intercessorConsecrationPrayerEn,
                    speakingId = speakingId,
                    audioId = "intercessor_consecration_prayer",
                    onSpeak = onSpeak
                )
            }

            2 -> {
                // How to Ask Someone (Earth or Heaven) for Intercession
                IntercessorStepsView(
                    isEs = isEs,
                    headerTitle = if (isEs) "Cómo Pedir Intercesión a Hermanos y Santos (6 Pasos)" else "How to Ask Friends & Saints for Intercession (6 Steps)",
                    headerSubtitle = if (isEs) {
                        "La adoración (Latría) pertenece solo a Dios. Pedir intercesión es invitar a hermanos en la tierra y a los Santos vivos en Cristo en el cielo a orar contigo ante nuestro Padre."
                    } else {
                        "Adoration (Latria) belongs to God alone. Asking for intercession simply invites loving brothers and sisters on earth—and Saints alive in Christ in heaven—to pray with you to our Father."
                    },
                    steps = OfflineIntercessorGuideData.howToAskForIntercessionSteps,
                    closingPrayerTitle = if (isEs) "Modelo Sencillo Para Pedir Intercesión" else "Simple Model Prayer to Ask for Intercession",
                    closingPrayerText = if (isEs) {
                        "Dios Todopoderoso, El Elyon, pongo hoy mi necesidad de [tu intención] en Tus manos amorosas. Santa Madre María y [Nombre del Santo Patrono], amigos fieles de Jesús en el cielo, les pido humildemente que unan sus oraciones a las mías ante el trono de Dios. Que se haga Tu santa voluntad con paz y misericordia. Por Jesucristo nuestro Señor. Amén."
                    } else {
                        "Almighty God, El Elyon, I place my need for [your intention] into Your loving hands today. Holy Mother Mary and [Patron Saint Name], faithful friends of Jesus alive in heaven, please unite your prayers with mine before the throne of God. May Your healing will be done with mercy and peace. Through Jesus Christ our Lord. Amen."
                    },
                    speakingId = speakingId,
                    audioId = "intercessor_how_to_ask_model",
                    onSpeak = onSpeak
                )
            }
        }
    }
}

@Composable
private fun IntercessorStepsView(
    isEs: Boolean,
    headerTitle: String,
    headerSubtitle: String,
    steps: List<IntercessorGuideStep>,
    closingPrayerTitle: String,
    closingPrayerText: String,
    speakingId: String?,
    audioId: String,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    val isSpeaking = speakingId == audioId
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.Groups, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(headerTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Text(headerSubtitle, style = MaterialTheme.typography.bodySmall)
        }
    }

    steps.forEach { step ->
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = step.number.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    Text(
                        text = if (isEs) step.titleEs else step.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                }
                Text(
                    text = if (isEs) step.detailEs else step.detailEn,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = (if (isEs) "Referencia Bíblica: " else "Scripture: ") + step.scriptureRef,
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(closingPrayerTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Text(
                text = closingPrayerText,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic
            )
            Spacer(Modifier.height(2.dp))
            FilledTonalButton(
                onClick = { onSpeak(audioId, "$closingPrayerTitle. $closingPrayerText", VoiceProfile.Narrator) },
                modifier = Modifier.testTag("listen_$audioId")
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Oración" else "Listen to Prayer"))
            }
        }
    }
}
