package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Search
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.CompendiumSaint
import com.example.data.offline.ChronologicalSaintRecord
import com.example.data.offline.ChronologicalSaintStatus
import com.example.data.offline.OfflineChronologicalSaintsRepository
import com.example.data.offline.OfflineSaintsCompendium
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Complete 100% Offline Chronological Timeline of 4,100+ Historical Saints, Martyrs,
 * Blessed & Venerables (1st through 21st Centuries), showing Birth, Death, Patronage,
 * and Feast Day—linking every saint already inside the app directly to its full Story Page,
 * and linking all remaining historical figures directly to their Wikipedia reference page.
 */
@Composable
fun ChronologicalSaintsTimelineSection(
    isEs: Boolean,
    onOpenInAppSaint: (CompendiumSaint) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var allRecords by remember { mutableStateOf<List<ChronologicalSaintRecord>>(emptyList()) }
    var selectedCentury by remember { mutableStateOf<Int?>(null) } // null = All Centuries (1..21)
    var selectedStatus by remember { mutableStateOf(ChronologicalSaintStatus.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var visibleLimit by remember(selectedCentury, selectedStatus, searchQuery) { mutableIntStateOf(60) }

    var inAppById by remember {
        mutableStateOf(OfflineSaintsCompendium.allSaints.associateBy { it.id })
    }
    var inAppByNormName by remember {
        mutableStateOf(
            OfflineSaintsCompendium.allSaints.associateBy {
                it.nameEn.lowercase().replace(Regex("[^a-z0-9]"), "")
            }
        )
    }

    LaunchedEffect(Unit) {
        val loaded = withContext(Dispatchers.IO) {
            val recs = OfflineChronologicalSaintsRepository.loadAll(context)
            val fullSaints = OfflineSaintsCompendium.fullOfflineCompendium(context)
            Triple(
                recs,
                fullSaints.associateBy { it.id },
                fullSaints.associateBy {
                    it.nameEn.lowercase()
                        .replace(Regex("^(saint|st\\.?|blessed|venerable|san|santa|beato|beata)\\s+"), "")
                        .replace(Regex("[^a-z0-9]"), "")
                }
            )
        }
        allRecords = loaded.first
        inAppById = loaded.second
        inAppByNormName = loaded.third
    }

    val resolveFullSaint: (ChronologicalSaintRecord) -> CompendiumSaint? = { rec ->
        rec.inAppSaintId?.let { inAppById[it] }
            ?: inAppById["chrono_saint_${rec.id.removePrefix("chrono_")}"]
            ?: inAppByNormName[
                rec.name.lowercase()
                    .replace(Regex("^(saint|st\\.?|blessed|venerable|san|santa|beato|beata)\\s+"), "")
                    .replace(Regex("[^a-z0-9]"), "")
            ]
    }

    val inAppLinkedCount = remember(allRecords, inAppById) {
        allRecords.count { resolveFullSaint(it) != null }
    }

    val filteredRecords = remember(allRecords, selectedCentury, selectedStatus, searchQuery) {
        val q = searchQuery.trim()
        allRecords.filter { rec ->
            val centuryOk = selectedCentury == null || rec.century == selectedCentury
            val statusOk = when (selectedStatus) {
                ChronologicalSaintStatus.ALL -> true
                ChronologicalSaintStatus.IN_APP -> rec.inAppSaintId != null
                else -> rec.statusCode == selectedStatus.code
            }
            val queryOk = q.isEmpty() ||
                rec.name.contains(q, ignoreCase = true) ||
                (rec.nameEs?.contains(q, ignoreCase = true) == true) ||
                rec.birthDisplay.contains(q, ignoreCase = true) ||
                rec.deathDisplay.contains(q, ignoreCase = true) ||
                rec.feastDay.contains(q, ignoreCase = true) ||
                rec.patronageOrRole.contains(q, ignoreCase = true)
            centuryOk && statusOk && queryOk
        }
    }

    val openExternalSafe: (String) -> Unit = { url ->
        if (url.startsWith("https://")) {
            runCatching {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("chronological_saints_timeline_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Chronological Register Header Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f)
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
                                imageVector = Icons.Rounded.HistoryEdu,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Registro Cronológico Histórico (Siglos I–XXI)" else "Chronological Saints, Martyrs & Venerables (1st–21st c.)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "${allRecords.size} testigos históricos sin conexión • $inAppLinkedCount con historia completa en la app"
                            } else {
                                "${allRecords.size} historical witnesses offline • $inAppLinkedCount linked directly to full in-app stories"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Ordenados cronológicamente desde el siglo I hasta hoy con nacimiento, fallecimiento, patronazgo, historia completa, narración y retrato sin conexión (más enlace a Wikipedia)."
                    } else {
                        "Ordered chronologically from the 1st century to today with birth, death, patronage, full offline story, audio narration & artwork (plus Wikipedia reference link)."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Instant Search
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar por nombre, año (ej. 304, 1531), patronazgo o fiesta..."
                    else "Search name, year (e.g. 304, 1226), patronage, or feast day..."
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
                .testTag("chrono_saints_search_input")
        )

        // Status Filter Row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(ChronologicalSaintStatus.entries) { st ->
                FilterChip(
                    selected = selectedStatus == st,
                    onClick = { selectedStatus = st },
                    label = { Text(if (isEs) st.labelEs else st.labelEn) },
                    modifier = Modifier.testTag("chrono_status_${st.name.lowercase()}")
                )
            }
        }

        // Century Jump Bar (All + 1st through 21st Century)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = selectedCentury == null,
                    onClick = { selectedCentury = null },
                    label = { Text(if (isEs) "Todos (I–XXI)" else "All (1st–21st)") },
                    modifier = Modifier.testTag("chrono_century_all")
                )
            }
            items((1..21).toList()) { century ->
                FilterChip(
                    selected = selectedCentury == century,
                    onClick = { selectedCentury = if (selectedCentury == century) null else century },
                    label = {
                        Text(OfflineChronologicalSaintsRepository.centuryShortLabel(century, isEs))
                    },
                    modifier = Modifier.testTag("chrono_century_$century")
                )
            }
        }

        // Results Counter
        Text(
            text = if (isEs) {
                "Mostrando ${minOf(visibleLimit, filteredRecords.size)} de ${filteredRecords.size} registros cronológicos"
            } else {
                "Showing ${minOf(visibleLimit, filteredRecords.size)} of ${filteredRecords.size} chronological records"
            },
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Paginated Chronological Cards with Century Headers
        val slice = filteredRecords.take(visibleLimit)
        var lastHeaderCentury = -1

        slice.forEach { rec ->
            if (rec.century != lastHeaderCentury) {
                lastHeaderCentury = rec.century
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = OfflineChronologicalSaintsRepository.centuryOrdinal(rec.century, isEs),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }

            val linkedSaint = resolveFullSaint(rec)
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (linkedSaint != null) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (linkedSaint != null) {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                    } else {
                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    }
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (linkedSaint != null) {
                            onOpenInAppSaint(linkedSaint)
                        } else {
                            openExternalSafe(rec.wikipediaUrl(isEs))
                        }
                    }
                    .testTag("chrono_card_${rec.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = rec.displayName(isEs),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = when (rec.statusCode) {
                                "M" -> MaterialTheme.colorScheme.errorContainer
                                "B" -> MaterialTheme.colorScheme.tertiaryContainer
                                "V" -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.primaryContainer
                            },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = rec.statusBadge(isEs),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = when (rec.statusCode) {
                                    "M" -> MaterialTheme.colorScheme.onErrorContainer
                                    "B" -> MaterialTheme.colorScheme.onTertiaryContainer
                                    "V" -> MaterialTheme.colorScheme.onSecondaryContainer
                                    else -> MaterialTheme.colorScheme.onPrimaryContainer
                                },
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                    }

                    // Birth / Death / Feast metadata strip
                    val birthPart = if (rec.birthDisplay.isNotBlank()) {
                        if (isEs) "Nac.: ${rec.birthDisplay}" else "Born: ${rec.birthDisplay}"
                    } else null
                    val deathPart = if (rec.deathDisplay.isNotBlank()) {
                        if (isEs) "Fallec.: ${rec.deathDisplay}" else "Died: ${rec.deathDisplay}"
                    } else null
                    val feastPart = if (rec.feastDay.isNotBlank()) {
                        if (isEs) "Fiesta: ${rec.feastDay}" else "Feast: ${rec.feastDay}"
                    } else null

                    val metaLine = listOfNotNull(birthPart, deathPart, feastPart).joinToString("  •  ")
                    if (metaLine.isNotBlank()) {
                        Text(
                            text = metaLine,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (rec.patronageOrRole.isNotBlank()) {
                        Text(
                            text = "${if (isEs) "Patronazgo / Testimonio: " else "Patronage / Role: "}${rec.patronageOrRole}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Action Row: In-App Story Page vs External Wikipedia Link + Offline Ask Guide
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (linkedSaint != null) {
                            Button(
                                onClick = { onOpenInAppSaint(linkedSaint) },
                                modifier = Modifier.testTag("chrono_open_inapp_${linkedSaint.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Abrir Historia en la App" else "Open Full Story")
                            }
                            OutlinedButton(
                                onClick = { openExternalSafe(rec.wikipediaUrl(isEs)) },
                                modifier = Modifier.testTag("chrono_open_wiki_${rec.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Wiki")
                            }
                        } else {
                            FilledTonalButton(
                                onClick = { openExternalSafe(rec.wikipediaUrl(isEs)) },
                                modifier = Modifier.testTag("chrono_open_wiki_${rec.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Wikipedia")
                            }
                            OutlinedButton(
                                onClick = {
                                    val prompt = if (isEs) {
                                        "Cuéntame sobre ${rec.name} (${rec.deathDisplay}) y cómo su vida de fe inspira hoy."
                                    } else {
                                        "Tell me about ${rec.name} (${rec.deathDisplay}) and how their witness of faith inspires us today."
                                    }
                                    onAskCompanion(prompt)
                                }
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(5.dp))
                                Text(if (isEs) "Preguntar" else "Ask Guide")
                            }
                        }
                    }
                }
            }
        }

        // Load More Pagination Button
        if (visibleLimit < filteredRecords.size) {
            val remaining = filteredRecords.size - visibleLimit
            FilledTonalButton(
                onClick = { visibleLimit += 80 },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("chrono_load_more_button")
            ) {
                Text(
                    if (isEs) "Cargar 80 más ($remaining restantes)"
                    else "Load 80 More ($remaining remaining)"
                )
            }
        }
    }
}
