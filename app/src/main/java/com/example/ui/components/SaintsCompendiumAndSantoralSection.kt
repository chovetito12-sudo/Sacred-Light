package com.example.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.BookmarkType
import com.example.data.model.CanonizationStatus
import com.example.data.model.CompendiumSaint
import com.example.data.model.CompendiumSortOrder
import com.example.data.model.PanDirection
import com.example.data.model.SaintCategory
import com.example.data.network.PublicDomainDownloader
import com.example.data.offline.OfflineSaintsCompendium
import com.example.media.VoiceProfile
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaintsCompendiumAndSantoralSection(
    isEs: Boolean,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    initialViewMode: Int = 0
) {
    val context = LocalContext.current
    val todayCal = remember { Calendar.getInstance() }
    val todayMonth = remember { todayCal.get(Calendar.MONTH) + 1 }
    val todayDay = remember { todayCal.get(Calendar.DAY_OF_MONTH) }

    var viewMode by remember(initialViewMode) { mutableIntStateOf(initialViewMode) } // 0 = Santoral Calendar, 1 = Compendium A-Z, 2 = Chronological Register (4,000+)
    var selectedMonth by remember { mutableIntStateOf(todayMonth) }
    var selectedDay by remember { mutableStateOf<Int?>(todayDay) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(SaintCategory.ALL) }
    var selectedCanonizationStatus by remember { mutableStateOf(CanonizationStatus.ALL) }
    var sortOrder by remember { mutableStateOf(CompendiumSortOrder.CALENDAR) }
    var activeSaint by remember { mutableStateOf<CompendiumSaint?>(null) }

    var allSaints by remember { mutableStateOf(OfflineSaintsCompendium.allSaints) }
    LaunchedEffect(Unit) {
        val expanded = withContext(Dispatchers.IO) {
            OfflineSaintsCompendium.fullOfflineCompendium(context)
        }
        if (expanded.size > allSaints.size) {
            allSaints = expanded
        }
    }

    var santoralVisibleLimit by remember(selectedMonth, selectedDay, allSaints.size) { mutableIntStateOf(60) }
    var compendiumVisibleLimit by remember(searchQuery, selectedCategory, selectedCanonizationStatus, sortOrder, allSaints.size) { mutableIntStateOf(60) }

    val monthSaints = remember(selectedMonth, allSaints) {
        allSaints.filter { it.month == selectedMonth }.sortedWith(compareBy({ it.day }, { it.nameEn }))
    }
    val distinctDaysInMonth = remember(monthSaints) { monthSaints.map { it.day }.distinct().sorted() }
    val santoralDaySaints = remember(selectedMonth, selectedDay, allSaints, monthSaints) {
        val day = selectedDay
        if (day != null) {
            val exact = allSaints.filter { it.month == selectedMonth && it.day == day }
            if (exact.isNotEmpty()) exact else OfflineSaintsCompendium.saintsForDate(selectedMonth, day)
        } else {
            monthSaints
        }
    }

    val filteredCompendium = remember(allSaints, searchQuery, selectedCategory, selectedCanonizationStatus, sortOrder, isEs) {
        val q = searchQuery.trim()
        val base = allSaints.filter { s ->
            val catMatch = when (selectedCategory) {
                SaintCategory.ALL -> true
                SaintCategory.MARTYRS -> s.isMartyr || s.category == SaintCategory.MARTYRS
                else -> s.category == selectedCategory
            }
            val statusMatch = when (selectedCanonizationStatus) {
                CanonizationStatus.ALL -> true
                else -> s.canonizationStatus == selectedCanonizationStatus
            }
            val queryMatch = q.isEmpty() ||
                s.nameEn.contains(q, ignoreCase = true) ||
                s.nameEs.contains(q, ignoreCase = true) ||
                s.titleEn.contains(q, ignoreCase = true) ||
                s.titleEs.contains(q, ignoreCase = true) ||
                s.patronageEn.contains(q, ignoreCase = true) ||
                s.patronageEs.contains(q, ignoreCase = true) ||
                s.eraPlaceEn.contains(q, ignoreCase = true) ||
                s.eraPlaceEs.contains(q, ignoreCase = true)
            catMatch && statusMatch && queryMatch
        }
        when (sortOrder) {
            CompendiumSortOrder.CALENDAR -> base.sortedWith(compareBy<CompendiumSaint> { it.month }.thenBy { it.day }.thenBy { it.displayName(isEs) })
            CompendiumSortOrder.ALPHABETICAL -> base.sortedBy { it.displayName(isEs).lowercase() }
            CompendiumSortOrder.CHRONOLOGICAL -> base.sortedWith(compareBy<CompendiumSaint> { it.yearDied }.thenBy { it.displayName(isEs) })
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Animated Hero Banner
        AnimatedArtStage(
            artworkRes = R.drawable.img_saint_blessed_witnesses,
            contentDescription = if (isEs) "Comunión de los Santos, Beatos, Venerables y Mártires en luz dorada" else "Communion of Canonized Saints, Beatified, Venerables & Martyrs in golden radiance",
            panDirection = PanDirection.ZOOM_IN_CENTER,
            isKidsStyle = false,
            badgeLabel = if (isEs) {
                "Santoral y Compendio • ${allSaints.size} Santos, Beatos y Testigos"
            } else {
                "Santoral & Compendium • ${allSaints.size} Saints, Blessed & Witnesses"
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        )

        // Full-Width 3-Mode Selector (always 100% visible without horizontal scrolling)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = viewMode == 0,
                onClick = { viewMode = 0 },
                label = {
                    Text(
                        text = if (isEs) "Santoral" else "Santoral",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("saints_mode_santoral")
            )
            FilterChip(
                selected = viewMode == 1,
                onClick = { viewMode = 1 },
                label = {
                    Text(
                        text = if (isEs) "A–Z (${allSaints.size})" else "A–Z (${allSaints.size})",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("saints_mode_compendium")
            )
            FilterChip(
                selected = viewMode == 2,
                onClick = { viewMode = 2 },
                label = {
                    Text(
                        text = if (isEs) "4,000+ Hist." else "Timeline 4k+",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(Icons.Rounded.HistoryEdu, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier
                    .weight(1.15f)
                    .testTag("saints_mode_chronological")
            )
        }

        if (viewMode != 2) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewMode = 2 }
                    .testTag("saints_chronological_banner_card")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.HistoryEdu,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) {
                                "Cronología Completa (4,000+ Santos, Beatos, Mártires y Venerables)"
                            } else {
                                "Complete Chronological Timeline (4,000+ Saints, Martyrs, Blessed & Venerables)"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Siglos I al XXI • Nacimiento, muerte, fiesta y patronazgo (offline + enlaces en la app y Wikipedia)"
                            } else {
                                "1st–21st Centuries • Birth, death, patronage & feast day (in-app stories + Wikipedia links)"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    FilledTonalButton(onClick = { viewMode = 2 }) {
                        Text(if (isEs) "Abrir" else "Open")
                    }
                }
            }
        }

        if (viewMode == 2) {
            ChronologicalSaintsTimelineSection(
                isEs = isEs,
                onOpenInAppSaint = { activeSaint = it },
                onAskCompanion = onAskCompanion
            )
        } else if (viewMode == 0) {
            // Santoral Month + Feast Day Picker
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.48f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "Santoral Diario (Múltiples Santos por Día)" else "Daily Santoral (Multiple Saints Per Day)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = if (selectedDay != null) {
                                    OfflineSaintsCompendium.formatFeastDate(selectedMonth, selectedDay!!, isEs)
                                } else {
                                    if (isEs) OfflineSaintsCompendium.monthNamesEs[selectedMonth - 1] else OfflineSaintsCompendium.monthNamesEn[selectedMonth - 1]
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                selectedMonth = todayMonth
                                selectedDay = todayDay
                            },
                            modifier = Modifier.testTag("santoral_today_button")
                        ) {
                            Icon(Icons.Rounded.Today, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Hoy" else "Today")
                        }
                    }

                    // Month chips
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items((1..12).toList()) { m ->
                            val label = if (isEs) {
                                OfflineSaintsCompendium.monthNamesEs[m - 1].take(3)
                            } else {
                                OfflineSaintsCompendium.monthNamesEn[m - 1].take(3)
                            }
                            FilterChip(
                                selected = selectedMonth == m,
                                onClick = {
                                    selectedMonth = m
                                    selectedDay = null
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag("santoral_month_$m")
                            )
                        }
                    }

                    // Day chips for feast days in selected month
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item {
                            FilterChip(
                                selected = selectedDay == null,
                                onClick = { selectedDay = null },
                                label = { Text(if (isEs) "Todo el mes (${monthSaints.size})" else "All Month (${monthSaints.size})") }
                            )
                        }
                        items(distinctDaysInMonth) { d ->
                            val count = monthSaints.count { it.day == d }
                            FilterChip(
                                selected = selectedDay == d,
                                onClick = { selectedDay = d },
                                label = { Text(if (count > 1) "$d ($count)" else "$d") }
                            )
                        }
                    }
                }
            }

            santoralDaySaints.take(santoralVisibleLimit).forEach { saint ->
                CompendiumSaintRowCard(
                    saint = saint,
                    isEs = isEs,
                    isSaved = savedKeys.contains("${BookmarkType.SAINT.name}:${saint.id}"),
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onToggleBookmark = {
                        onToggleBookmark(
                            saint.id,
                            BookmarkType.SAINT,
                            saint.displayName(isEs),
                            "${OfflineSaintsCompendium.formatFeastDate(saint.month, saint.day, isEs)} • ${saint.displayTitle(isEs)}"
                        )
                    },
                    onOpenDetail = { activeSaint = saint }
                )
            }
            if (santoralVisibleLimit < santoralDaySaints.size) {
                val rem = santoralDaySaints.size - santoralVisibleLimit
                FilledTonalButton(
                    onClick = { santoralVisibleLimit += 60 },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("santoral_load_more_button")
                ) {
                    Text(
                        if (isEs) "Cargar 60 santos más ($rem restantes)"
                        else "Load 60 More Saints ($rem remaining)"
                    )
                }
            }
        } else {
            // Full Compendium Search, Sort (A-Z, Chronological, Calendar), and Category Filters
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(if (isEs) "Buscar santo, mártir, país o patronazgo..." else "Search saint, martyr, country or patronage...")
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
                    .testTag("saints_compendium_search")
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CompendiumSortOrder.entries) { order ->
                    FilterChip(
                        selected = sortOrder == order,
                        onClick = { sortOrder = order },
                        label = { Text(if (isEs) order.labelEs else order.labelEn) },
                        modifier = Modifier.testTag("saints_sort_${order.name.lowercase()}")
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CanonizationStatus.entries) { status ->
                    val count = when (status) {
                        CanonizationStatus.ALL -> allSaints.size
                        else -> allSaints.count { it.canonizationStatus == status }
                    }
                    FilterChip(
                        selected = selectedCanonizationStatus == status,
                        onClick = { selectedCanonizationStatus = status },
                        label = { Text("${if (isEs) status.labelEs else status.labelEn} ($count)") },
                        modifier = Modifier.testTag("saints_status_${status.name.lowercase()}")
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SaintCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                        modifier = Modifier.testTag("saints_cat_${cat.name.lowercase()}")
                    )
                }
            }

            Text(
                text = if (isEs) {
                    "Mostrando ${minOf(compendiumVisibleLimit, filteredCompendium.size)} de ${filteredCompendium.size} (${allSaints.size} santos canonizados, beatos, venerables y mártires 100% offline)"
                } else {
                    "Showing ${minOf(compendiumVisibleLimit, filteredCompendium.size)} of ${filteredCompendium.size} (${allSaints.size} canonized saints, beatified, venerables & martyrs 100% offline)"
                },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            filteredCompendium.take(compendiumVisibleLimit).forEach { saint ->
                CompendiumSaintRowCard(
                    saint = saint,
                    isEs = isEs,
                    isSaved = savedKeys.contains("${BookmarkType.SAINT.name}:${saint.id}"),
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onToggleBookmark = {
                        onToggleBookmark(
                            saint.id,
                            BookmarkType.SAINT,
                            saint.displayName(isEs),
                            "${OfflineSaintsCompendium.formatFeastDate(saint.month, saint.day, isEs)} • ${saint.displayTitle(isEs)}"
                        )
                    },
                    onOpenDetail = { activeSaint = saint }
                )
            }
            if (compendiumVisibleLimit < filteredCompendium.size) {
                val rem = filteredCompendium.size - compendiumVisibleLimit
                FilledTonalButton(
                    onClick = { compendiumVisibleLimit += 60 },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("compendium_load_more_button")
                ) {
                    Text(
                        if (isEs) "Cargar 60 santos más ($rem restantes)"
                        else "Load 60 More Saints ($rem remaining)"
                    )
                }
            }
        }
    }

    val selected = activeSaint
    if (selected != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeSaint = null },
            sheetState = sheetState
        ) {
            val audioId = "compendium_saint_${selected.id}"
            val isSpeaking = speakingId == audioId
            val voiceProfile = remember(selected.id, isEs) {
                OfflineSaintsCompendium.voiceProfileFor(selected, isEs)
            }
            val feastStr = OfflineSaintsCompendium.formatFeastDate(selected.month, selected.day, isEs)

            var detailTab by remember(selected.id) { mutableIntStateOf(0) }
            val resolvedPortraitUrl = remember(selected.id) {
                OfflineSaintsCompendium.saintPortraitUrlFor(selected, context)
            }
            val bundledFallback = remember(selected.id) {
                OfflineSaintsCompendium.bundledArtworkFallbackFor(selected)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedArtStage(
                    artworkRes = bundledFallback,
                    artworkUrl = resolvedPortraitUrl,
                    contentDescription = selected.displayName(isEs),
                    panDirection = if (selected.isMartyr) PanDirection.PAN_LEFT_TO_RIGHT else PanDirection.ZOOM_IN_CENTER,
                    isKidsStyle = false,
                    badgeLabel = "$feastStr • ${selected.yearDied} AD • ${if (isEs) selected.canonizationStatus.badgeEs else selected.canonizationStatus.badgeEn}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                val chronicle = remember(selected.id) {
                    com.example.data.offline.OfflineDeepSaintChronicles.chronicleFor(selected)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = selected.displayName(isEs),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "${selected.displayTitle(isEs)} • ${selected.displayEra(isEs)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    FilledTonalButton(
                        onClick = {
                            val narration = chronicle.fullNarration(selected, feastStr, isEs)
                            onSpeak(audioId, narration, voiceProfile)
                        },
                        modifier = Modifier.testTag("saint_detail_listen_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isSpeaking) (if (isEs) "Detener" else "Stop")
                            else (if (isEs) "Escuchar Crónica" else "Listen Full Story")
                        )
                    }
                }

                // Voice gender & patronage chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, modifier = Modifier.size(14.dp))
                            Text(
                                text = if (isEs) voiceProfile.voiceTagEs else voiceProfile.voiceTagEn,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    if (selected.isMartyr) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) "Mártir" else "Martyr",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                // 3-Tab Switcher: Story Summary | Full Encyclopedia & History | Known Artwork
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = detailTab == 0,
                            onClick = { detailTab = 0 },
                            label = { Text(if (isEs) "Resumen y Crónica" else "Story & Summary") },
                            modifier = Modifier.testTag("saint_detail_tab_summary")
                        )
                    }
                    item {
                        FilterChip(
                            selected = detailTab == 1,
                            onClick = { detailTab = 1 },
                            label = { Text(if (isEs) "Enciclopedia e Historia" else "Full History & Data") },
                            modifier = Modifier.testTag("saint_detail_tab_encyclopedia")
                        )
                    }
                    item {
                        FilterChip(
                            selected = detailTab == 2,
                            onClick = { detailTab = 2 },
                            label = { Text(if (isEs) "Arte y Retratos" else "Known Artwork") },
                            modifier = Modifier.testTag("saint_detail_tab_artwork")
                        )
                    }
                }

                when (detailTab) {
                    0 -> {
                        Text(
                            text = (if (isEs) "Patronazgo: " else "Patronage: ") + selected.displayPatronage(isEs),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Text(
                            text = selected.displayBio(isEs),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        // Chapter 1: Early Life & Calling
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) "1. Orígenes y Vocación" else "1. Early Life & Calling",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) chronicle.earlyLifeEs else chronicle.earlyLifeEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Chapter 2: Pivotal Trials, Miracles & Witness
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.42f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) "2. Pruebas, Milagros y Testimonio" else "2. Pivotal Trials, Miracles & Witness",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Text(
                                    text = if (isEs) chronicle.ministryAndTrialsEs else chronicle.ministryAndTrialsEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Chapter 3: Living Dialogue Moment (multi-character narration)
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) "3. Escena y Diálogo Vivo" else "3. Living Dialogue Moment",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) chronicle.dialogueMomentEs else chronicle.dialogueMomentEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Chapter 4: Legacy, Virtues & Scripture
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) "4. Legado Espiritual • ${chronicle.scriptureRef}" else "4. Spiritual Legacy & Virtues • ${chronicle.scriptureRef}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = if (isEs) chronicle.legacyAndVirtuesEs else chronicle.legacyAndVirtuesEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Historic Quote
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "“${selected.displayQuote(isEs)}”",
                                style = MaterialTheme.typography.titleMedium,
                                fontStyle = FontStyle.Italic,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        // Chapter 5: Closing Prayer
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isEs) "5. Oración de Intercesión" else "5. Closing Prayer",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                                Text(
                                    text = if (isEs) chronicle.prayerEs else chronicle.prayerEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontStyle = FontStyle.Italic
                                )
                            }
                        }
                    }

                    1 -> {
                        val facts = remember(selected.id, isEs) {
                            listOf(
                                EncyclopediaFactItem("Full Name", "Nombre", selected.displayName(isEs)),
                                EncyclopediaFactItem("Title / Vocation", "Título / Vocación", selected.displayTitle(isEs)),
                                EncyclopediaFactItem("Canonization", "Reconocimiento", if (isEs) selected.canonizationStatus.labelEs else selected.canonizationStatus.labelEn),
                                EncyclopediaFactItem("Feast Day", "Festividad", feastStr),
                                EncyclopediaFactItem("Era & Origin", "Época y Lugar", "${selected.displayEra(isEs)} (d. ${selected.yearDied} AD)"),
                                EncyclopediaFactItem("Category", "Categoría", if (isEs) selected.category.labelEs else selected.category.labelEn),
                                EncyclopediaFactItem("Martyrdom", "Martirio", if (selected.isMartyr) (if (isEs) "Sí — Mártir de la Fe" else "Yes — Martyr of the Faith") else (if (isEs) "Confesor / Testigo" else "Confessor / Witness")),
                                EncyclopediaFactItem("Patronage", "Patronazgo", selected.displayPatronage(isEs)),
                                EncyclopediaFactItem("Scripture Anchor", "Cita Bíblica", chronicle.scriptureRef)
                            )
                        }
                        FullEncyclopediaHistoryPanel(
                            cacheKey = "saint_${selected.id}",
                            subjectTitle = selected.displayName(isEs),
                            wikiSlugEn = selected.wikiSlugEn,
                            wikiSlugEs = selected.wikiSlugEs,
                            isEs = isEs,
                            facts = facts,
                            offlineFallbackDeepNotes = chronicle.fullNarration(selected, feastStr, isEs),
                            entryIdForOfflineAsset = selected.id,
                            audioId = "encyclopedia_saint_${selected.id}",
                            voiceProfile = voiceProfile,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }

                    2 -> {
                        KnownArtworkGalleryPanel(
                            cacheKey = "saint_${selected.id}",
                            subjectNameEn = selected.nameEn,
                            subjectDisplayName = selected.displayName(isEs),
                            primaryArtworkUrl = resolvedPortraitUrl,
                            bundledFallbackRes = bundledFallback,
                            isEs = isEs
                        )
                    }
                }

                // External references (Wikipedia + Internet Archive)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { PublicDomainDownloader.openInBrowser(context, selected.wikipediaUrl(isEs)) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Wikipedia")
                    }
                    OutlinedButton(
                        onClick = { PublicDomainDownloader.openInBrowser(context, selected.internetArchiveSearchUrl()) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Archive.org")
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val prompt = if (isEs) {
                                "Cuéntenme más sobre la vida de ${selected.nameEs} (${feastStr}) y cómo podemos vivir su ejemplo de amor hoy."
                            } else {
                                "Tell me more about the life of ${selected.nameEn} (${feastStr}) and how we can live their example of love today."
                            }
                            activeSaint = null
                            onAskCompanion(prompt)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Preguntar" else "Ask Guide")
                    }
                    FilledTonalButton(
                        onClick = {
                            val title = if (isEs) "Inspirado por ${selected.nameEs}" else "Inspired by ${selected.nameEn}"
                            activeSaint = null
                            onReflectInJournal(selected.displayName(isEs), title)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Diario" else "Journal")
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun CompendiumSaintRowCard(
    saint: CompendiumSaint,
    isEs: Boolean,
    isSaved: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenDetail: () -> Unit
) {
    val feastStr = OfflineSaintsCompendium.formatFeastDate(saint.month, saint.day, isEs)
    val audioId = "card_saint_${saint.id}"
    val isSpeaking = speakingId == audioId
    val voiceProfile = remember(saint.id, isEs) {
        OfflineSaintsCompendium.voiceProfileFor(saint, isEs)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenDetail)
            .testTag("saint_card_${saint.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            val ctx = LocalContext.current
            val fallbackRes = remember(saint.id) { OfflineSaintsCompendium.bundledArtworkFallbackFor(saint) }
            val portraitUrl = remember(saint.id) { OfflineSaintsCompendium.saintPortraitUrlFor(saint, ctx) }
            BundledOfflineAssetImage(
                imageUriOrPath = portraitUrl,
                fallbackDrawableRes = fallbackRes,
                contentDescription = saint.displayName(isEs),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$feastStr • ${saint.yearDied}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    if (saint.canonizationStatus != CanonizationStatus.CANONIZED) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) saint.canonizationStatus.badgeEs else saint.canonizationStatus.badgeEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (saint.isMartyr) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.8f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) "Mártir" else "Martyr",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = saint.displayName(isEs),
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = saint.displayTitle(isEs),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = saint.displayBio(isEs),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = {
                        val narration = if (isEs) {
                            "${saint.nameEs}, fiesta el $feastStr. ${saint.bioEs}"
                        } else {
                            "${saint.nameEn}, feast day $feastStr. ${saint.bioEn}"
                        }
                        onSpeak(audioId, narration, voiceProfile)
                    }
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = if (isEs) "Escuchar historia de ${saint.nameEs}" else "Listen to ${saint.nameEn}",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isEs) "Guardar santo" else "Bookmark saint",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}
