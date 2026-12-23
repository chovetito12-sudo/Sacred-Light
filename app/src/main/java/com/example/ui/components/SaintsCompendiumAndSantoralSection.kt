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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.R
import com.example.data.model.BookmarkType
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
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit
) {
    val context = LocalContext.current
    val todayCal = remember { Calendar.getInstance() }
    val todayMonth = remember { todayCal.get(Calendar.MONTH) + 1 }
    val todayDay = remember { todayCal.get(Calendar.DAY_OF_MONTH) }

    var showSantoralCalendar by remember { mutableStateOf(true) }
    var selectedMonth by remember { mutableIntStateOf(todayMonth) }
    var selectedDay by remember { mutableStateOf<Int?>(todayDay) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(SaintCategory.ALL) }
    var sortOrder by remember { mutableStateOf(CompendiumSortOrder.CALENDAR) }
    var activeSaint by remember { mutableStateOf<CompendiumSaint?>(null) }

    val allSaints = remember { OfflineSaintsCompendium.allSaints }
    val monthSaints = remember(selectedMonth) { OfflineSaintsCompendium.saintsForMonth(selectedMonth) }
    val distinctDaysInMonth = remember(monthSaints) { monthSaints.map { it.day }.distinct().sorted() }
    val santoralDaySaints = remember(selectedMonth, selectedDay) {
        val day = selectedDay
        if (day != null) {
            val exact = allSaints.filter { it.month == selectedMonth && it.day == day }
            if (exact.isNotEmpty()) exact else OfflineSaintsCompendium.saintsForDate(selectedMonth, day)
        } else {
            monthSaints
        }
    }

    val filteredCompendium = remember(searchQuery, selectedCategory, sortOrder, isEs) {
        val q = searchQuery.trim()
        val base = allSaints.filter { s ->
            val catMatch = when (selectedCategory) {
                SaintCategory.ALL -> true
                SaintCategory.MARTYRS -> s.isMartyr || s.category == SaintCategory.MARTYRS
                else -> s.category == selectedCategory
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
            catMatch && queryMatch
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
            artworkRes = R.drawable.img_classical_saints_communion_1798052165971,
            contentDescription = if (isEs) "Comunión de los Santos y Mártires en luz dorada" else "Communion of Saints and Martyrs in golden radiance",
            panDirection = PanDirection.ZOOM_IN_CENTER,
            isKidsStyle = false,
            badgeLabel = if (isEs) {
                "Santoral y Compendio • ${allSaints.size} Santos y Mártires"
            } else {
                "Santoral & Compendium • ${allSaints.size} Saints & Martyrs"
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        )

        // Mode Switcher: Santoral Calendar vs Full Compendium
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = showSantoralCalendar,
                onClick = { showSantoralCalendar = true },
                label = {
                    Text(if (isEs) "Calendario Santoral" else "Santoral Calendar")
                },
                leadingIcon = {
                    Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("saints_mode_santoral")
            )
            FilterChip(
                selected = !showSantoralCalendar,
                onClick = { showSantoralCalendar = false },
                label = {
                    Text(if (isEs) "Compendio A–Z (${allSaints.size})" else "Compendium A–Z (${allSaints.size})")
                },
                leadingIcon = {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("saints_mode_compendium")
            )
        }

        if (showSantoralCalendar) {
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

            santoralDaySaints.forEach { saint ->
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
                    "Mostrando ${filteredCompendium.size} de ${allSaints.size} santos y mártires"
                } else {
                    "Showing ${filteredCompendium.size} of ${allSaints.size} saints & martyrs"
                },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            filteredCompendium.forEach { saint ->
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

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedArtStage(
                    artworkRes = selected.artworkRes,
                    contentDescription = selected.displayName(isEs),
                    panDirection = if (selected.isMartyr) PanDirection.PAN_LEFT_TO_RIGHT else PanDirection.ZOOM_IN_CENTER,
                    isKidsStyle = false,
                    badgeLabel = "$feastStr • ${selected.yearDied} AD",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(186.dp)
                )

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
                            val narration = if (isEs) {
                                "${selected.nameEs}, fiesta el $feastStr. ${selected.bioEs} ${selected.animatedSceneEs} ${selected.quoteEs}"
                            } else {
                                "${selected.nameEn}, feast day $feastStr. ${selected.bioEn} ${selected.animatedSceneEn} ${selected.quoteEn}"
                            }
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
                        Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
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

                Text(
                    text = (if (isEs) "Patronazgo: " else "Patronage: ") + selected.displayPatronage(isEs),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )

                Text(
                    text = selected.displayBio(isEs),
                    style = MaterialTheme.typography.bodyLarge
                )

                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isEs) "Escena Histórica Animada" else "Animated Story Moment",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = selected.displayScene(isEs),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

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
            Image(
                painter = painterResource(id = saint.artworkRes),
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
