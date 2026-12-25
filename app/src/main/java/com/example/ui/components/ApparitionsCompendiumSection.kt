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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Verified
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.encyclopedia.SacredEncyclopediaService
import com.example.data.model.ApparitionStatus
import com.example.data.model.BookmarkType
import com.example.data.model.CompendiumApparition
import com.example.data.model.MaryVoicePreset
import com.example.data.model.PanDirection
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import com.example.data.network.PublicDomainDownloader
import com.example.data.offline.ApparitionSubjectKind
import com.example.data.offline.OfflineApparitionsAndStigmataExpansion
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.StigmataRecognition
import com.example.data.offline.StigmataRecord
import com.example.media.VoiceProfile

private enum class ApparitionFilter(val labelEn: String, val labelEs: String) {
    ALL("All Statuses", "Todas"),
    OFFICIAL("Church-Approved / Official", "Oficiales / Aprobadas"),
    REPORTED("Reported / Non-Official", "No Oficiales / En Discernimiento")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApparitionsCompendiumSection(
    isEs: Boolean,
    maryVoicePreset: MaryVoicePreset,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit
) {
    val context = LocalContext.current
    var sectionMode by remember { mutableIntStateOf(0) } // 0 = Apparitions, 1 = Stigmata
    var filter by remember { mutableStateOf(ApparitionFilter.ALL) }
    var subjectKind by remember { mutableStateOf(ApparitionSubjectKind.ALL) }
    var stigmataFilter by remember { mutableStateOf(StigmataRecognition.ALL) }
    var sortAlphabetical by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var activeApparition by remember { mutableStateOf<CompendiumApparition?>(null) }
    var activeStigmata by remember { mutableStateOf<StigmataRecord?>(null) }

    val allApparitions = remember { OfflineApparitionsCompendiumData.allApparitions }
    val allStigmata = remember { OfflineApparitionsAndStigmataExpansion.allStigmata }

    val filtered = remember(filter, subjectKind, sortAlphabetical, searchQuery, isEs) {
        val q = searchQuery.trim()
        val list = allApparitions.filter { app ->
            val statusMatch = when (filter) {
                ApparitionFilter.ALL -> true
                ApparitionFilter.OFFICIAL -> app.status == ApparitionStatus.OFFICIAL_APPROVED
                ApparitionFilter.REPORTED -> app.status == ApparitionStatus.REPORTED_UNDER_DISCERNMENT
            }
            val kindMatch = subjectKind == ApparitionSubjectKind.ALL ||
                OfflineApparitionsAndStigmataExpansion.subjectKindFor(app) == subjectKind
            val queryMatch = q.isEmpty() ||
                app.titleEn.contains(q, ignoreCase = true) ||
                app.titleEs.contains(q, ignoreCase = true) ||
                app.locationEn.contains(q, ignoreCase = true) ||
                app.locationEs.contains(q, ignoreCase = true) ||
                app.visionaryEn.contains(q, ignoreCase = true) ||
                app.visionaryEs.contains(q, ignoreCase = true) ||
                app.year.toString().contains(q)
            statusMatch && kindMatch && queryMatch
        }
        if (sortAlphabetical) {
            list.sortedBy { it.displayTitle(isEs).lowercase() }
        } else {
            list.sortedBy { it.year }
        }
    }

    val filteredStigmata = remember(stigmataFilter, searchQuery, isEs) {
        val q = searchQuery.trim()
        allStigmata.filter { rec ->
            val recMatch = stigmataFilter == StigmataRecognition.ALL || rec.recognition == stigmataFilter
            val queryMatch = q.isEmpty() ||
                rec.nameEn.contains(q, ignoreCase = true) ||
                rec.nameEs.contains(q, ignoreCase = true) ||
                rec.locationEn.contains(q, ignoreCase = true) ||
                rec.locationEs.contains(q, ignoreCase = true) ||
                rec.years.contains(q, ignoreCase = true) ||
                rec.summaryEn.contains(q, ignoreCase = true) ||
                rec.summaryEs.contains(q, ignoreCase = true)
            recMatch && queryMatch
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AnimatedArtStage(
            artworkRes = if (sectionMode == 0) {
                R.drawable.img_classical_guadalupe_roses_1798052163654
            } else {
                R.drawable.img_classical_saints_communion_1798052165971
            },
            contentDescription = if (sectionMode == 0) {
                if (isEs) "Apariciones de María, Jesús, Santos y Ángeles" else "Marian, Jesus, Saint & Angel Apparitions"
            } else {
                if (isEs) "Estigmas Religiosos Conocidos y Menos Conocidos" else "Known & Lesser-Known Religious Stigmata"
            },
            panDirection = PanDirection.ZOOM_IN_CENTER,
            isKidsStyle = false,
            badgeLabel = if (sectionMode == 0) {
                if (isEs) {
                    "Apariciones (${allApparitions.size}: María, Jesús, Santos y Ángeles)"
                } else {
                    "Apparitions (${allApparitions.size}: Marian, Jesus, Saints & Angels)"
                }
            } else {
                if (isEs) {
                    "Compendio de Estigmas (${allStigmata.size} Conocidos y Reportados)"
                } else {
                    "Religious Stigmata (${allStigmata.size} Known & Reported)"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
        )

        // Primary Mode Switcher: Apparitions vs Stigmata
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = sectionMode == 0,
                onClick = { sectionMode = 0 },
                label = {
                    Text(
                        if (isEs) "Apariciones (${allApparitions.size})" else "Apparitions (${allApparitions.size})",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("apparitions_mode_apparitions")
            )
            FilterChip(
                selected = sectionMode == 1,
                onClick = { sectionMode = 1 },
                label = {
                    Text(
                        if (isEs) "Estigmas (${allStigmata.size})" else "Stigmata (${allStigmata.size})",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("apparitions_mode_stigmata")
            )
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (sectionMode == 0) {
                        if (isEs) "Buscar aparición (María, Jesús, Santos, Ángeles, país, año)..."
                        else "Search apparition (Marian, Jesus, Saints, Angels, country, year)..."
                    } else {
                        if (isEs) "Buscar estigmatizado, país, siglo o tipo..."
                        else "Search stigmatic, country, era, or type..."
                    }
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
                .testTag("apparitions_search_input")
        )

        if (sectionMode == 0) {
            // Subject Kind Row: All | Marian | Jesus | Saints | Angels
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ApparitionSubjectKind.entries) { kind ->
                    FilterChip(
                        selected = subjectKind == kind,
                        onClick = { subjectKind = kind },
                        label = { Text(if (isEs) kind.labelEs else kind.labelEn) },
                        modifier = Modifier.testTag("apparition_kind_${kind.name.lowercase()}")
                    )
                }
            }

            // Status & Sort Row
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ApparitionFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = f },
                        label = { Text(if (isEs) f.labelEs else f.labelEn) },
                        modifier = Modifier.testTag("apparition_filter_${f.name.lowercase()}")
                    )
                }
                item {
                    FilterChip(
                        selected = !sortAlphabetical,
                        onClick = { sortAlphabetical = false },
                        label = { Text(if (isEs) "Cronológico" else "Chronological") }
                    )
                }
                item {
                    FilterChip(
                        selected = sortAlphabetical,
                        onClick = { sortAlphabetical = true },
                        label = { Text("A–Z") }
                    )
                }
            }

            filtered.forEach { app ->
                val isSaved = savedKeys.contains("${BookmarkType.APPARITION.name}:${app.id}")
                val isOfficial = app.status == ApparitionStatus.OFFICIAL_APPROVED
                val appKind = remember(app.id) { OfflineApparitionsAndStigmataExpansion.subjectKindFor(app) }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeApparition = app }
                        .testTag("apparition_card_${app.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        val verifiedUrl = remember(app.id) {
                            com.example.data.offline.OfflineBundledArtResolver.saintAssetUri(context, app.id)
                                ?: SacredEncyclopediaService.verifiedArtworkUrl(context, app.id)
                        }
                        BundledOfflineAssetImage(
                            imageUriOrPath = verifiedUrl,
                            fallbackDrawableRes = app.artworkRes,
                            contentDescription = app.displayTitle(isEs),
                            contentScale = ContentScale.Fit,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = app.displayTitle(isEs),
                            fullscreenSubtitle = "${app.displayLocation(isEs)} • ${app.year}",
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF14110E))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = if (isOfficial) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.tertiaryContainer
                                    },
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        if (isOfficial) {
                                            Icon(
                                                Icons.Rounded.Verified,
                                                contentDescription = null,
                                                modifier = Modifier.size(12.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Text(
                                            text = "${app.year} • ${if (isEs) appKind.labelEs else appKind.labelEn} • " + if (isOfficial) {
                                                if (isEs) "Oficial" else "Official"
                                            } else {
                                                if (isEs) "Reportada" else "Reported"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                            Text(
                                text = app.displayTitle(isEs),
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${app.displayLocation(isEs)} • ${app.displayVisionary(isEs)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = app.displaySummary(isEs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(
                            onClick = {
                                onToggleBookmark(
                                    app.id,
                                    BookmarkType.APPARITION,
                                    app.displayTitle(isEs),
                                    "${app.displayLocation(isEs)} (${app.year})"
                                )
                            }
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isEs) "Guardar aparición" else "Bookmark apparition",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        } else {
            // === STIGMATA MODE ===
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (isEs) "Discernimiento sobre los Estigmas Religiosos" else "Understanding & Discerning Religious Stigmata",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) {
                            "Los estigmas son marcas visibles o invisibles que corresponden a las llagas de la Pasión de Cristo. La Iglesia recuerda que la santidad se mide por el amor y la humildad, nunca por fenómenos extraordinarios. Aquí reunimos tanto a santos canonizados muy conocidos como casos históricos menos conocidos o reportados."
                        } else {
                            "Stigmata are visible or invisible marks corresponding to the wounds of Christ's Passion. Christian tradition teaches that true holiness is measured by love, humility, and mercy—never by extraordinary signs alone. Below are both well-known canonized saints and lesser-known or historically reported cases."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(StigmataRecognition.entries) { rec ->
                    FilterChip(
                        selected = stigmataFilter == rec,
                        onClick = { stigmataFilter = rec },
                        label = { Text(if (isEs) rec.labelEs else rec.labelEn) },
                        modifier = Modifier.testTag("stigmata_filter_${rec.name.lowercase()}")
                    )
                }
            }

            filteredStigmata.forEach { rec ->
                val isKnown = rec.recognition == StigmataRecognition.KNOWN_RECOGNIZED
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeStigmata = rec }
                        .testTag("stigmata_card_${rec.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = null,
                            fallbackDrawableRes = rec.artworkRes,
                            contentDescription = rec.displayName(isEs),
                            contentScale = ContentScale.Fit,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = rec.displayName(isEs),
                            fullscreenSubtitle = "${rec.displayLocation(isEs)} • ${rec.years}",
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF14110E))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Surface(
                                color = if (isKnown) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.tertiaryContainer
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${rec.years} • " + if (isEs) rec.recognition.labelEs else rec.recognition.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = rec.displayName(isEs),
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${rec.displayLocation(isEs)} • ${rec.displayType(isEs)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = rec.displaySummary(isEs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }

    val selectedStig = activeStigmata
    if (selectedStig != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeStigmata = null },
            sheetState = sheetState
        ) {
            val sAudioId = "stigmata_detail_${selectedStig.id}"
            val isSpeaking = speakingId == sAudioId
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedArtStage(
                    artworkRes = selectedStig.artworkRes,
                    contentDescription = selectedStig.displayName(isEs),
                    panDirection = PanDirection.ZOOM_IN_CENTER,
                    isKidsStyle = false,
                    badgeLabel = "${selectedStig.displayLocation(isEs)} • ${selectedStig.years}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(196.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = selectedStig.displayName(isEs),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = if (isEs) selectedStig.recognition.labelEs else selectedStig.recognition.labelEn,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    FilledTonalButton(
                        onClick = {
                            val speech = "${selectedStig.displayName(isEs)}, ${selectedStig.displayLocation(isEs)}, ${selectedStig.years}. ${selectedStig.displayType(isEs)}. ${selectedStig.displaySummary(isEs)} ${selectedStig.displayMeaning(isEs)}"
                            onSpeak(sAudioId, speech, VoiceProfile.Narrator)
                        },
                        modifier = Modifier.testTag("stigmata_detail_listen")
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
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isEs) "Tipo y Rasgos" else "Nature & Manifestation",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(text = selectedStig.displayType(isEs), style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Text(
                    text = selectedStig.displaySummary(isEs),
                    style = MaterialTheme.typography.bodyLarge
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isEs) "Significado Espiritual" else "Spiritual Meaning",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = selectedStig.displayMeaning(isEs),
                            style = MaterialTheme.typography.bodyMedium,
                            fontStyle = FontStyle.Italic
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val lang = if (isEs) "es" else "en"
                            PublicDomainDownloader.openInBrowser(
                                context,
                                "https://$lang.wikipedia.org/wiki/${selectedStig.wikiSlug}"
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Wikipedia")
                    }
                    Button(
                        onClick = {
                            val prompt = if (isEs) {
                                "Explícame con calma y equilibrio la historia espiritual de ${selectedStig.nameEs} y sus estigmas."
                            } else {
                                "Tell me thoughtfully about the life, spiritual humility, and stigmata of ${selectedStig.nameEn}."
                            }
                            activeStigmata = null
                            onAskCompanion(prompt)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Preguntar" else "Ask Guide")
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }

    val selected = activeApparition
    if (selected != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeApparition = null },
            sheetState = sheetState
        ) {
            val audioId = "apparition_detail_${selected.id}"
            val isSpeaking = speakingId == audioId
            var detailTab by remember(selected.id) { mutableIntStateOf(0) }
            val verifiedUrl = remember(selected.id) {
                com.example.data.offline.OfflineBundledArtResolver.saintAssetUri(context, selected.id)
                    ?: SacredEncyclopediaService.verifiedArtworkUrl(context, selected.id)
            }
            val deepChronicle = remember(selected.id) {
                com.example.data.offline.OfflineDeepApparitionDetails.chronicleFor(selected)
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedArtStage(
                    artworkRes = selected.artworkRes,
                    artworkUrl = verifiedUrl,
                    contentDescription = selected.displayTitle(isEs),
                    panDirection = PanDirection.ZOOM_IN_CENTER,
                    isKidsStyle = false,
                    badgeLabel = "${selected.displayLocation(isEs)} • ${selected.year}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(206.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = selected.displayTitle(isEs),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = if (isEs) selected.status.labelEs else selected.status.labelEn,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    FilledTonalButton(
                        onClick = {
                            val speech = if (isEs) {
                                "${selected.titleEs}, ${selected.locationEs}, año ${selected.year}. ${deepChronicle.historicalSettingEs} ${deepChronicle.eventsTimelineEs} ${selected.messageEs} ${selected.quoteEs}"
                            } else {
                                "${selected.titleEn}, ${selected.locationEn}, year ${selected.year}. ${deepChronicle.historicalSettingEn} ${deepChronicle.eventsTimelineEn} ${selected.messageEn} ${selected.quoteEn}"
                            }
                            onSpeak(audioId, speech, VoiceProfile.Mary(maryVoicePreset))
                        },
                        modifier = Modifier.testTag("apparition_detail_listen")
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

                // 3-Tab Switcher: Summary & Message | Full History & Data | Known Artwork & Shrine
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = detailTab == 0,
                            onClick = { detailTab = 0 },
                            label = { Text(if (isEs) "Resumen y Mensaje" else "Summary & Message") },
                            modifier = Modifier.testTag("apparition_tab_summary")
                        )
                    }
                    item {
                        FilterChip(
                            selected = detailTab == 1,
                            onClick = { detailTab = 1 },
                            label = { Text(if (isEs) "Historia Completa y Datos" else "Full History & Data") },
                            modifier = Modifier.testTag("apparition_tab_encyclopedia")
                        )
                    }
                    item {
                        FilterChip(
                            selected = detailTab == 2,
                            onClick = { detailTab = 2 },
                            label = { Text(if (isEs) "Arte y Santuario" else "Known Artwork") },
                            modifier = Modifier.testTag("apparition_tab_artwork")
                        )
                    }
                }

                when (detailTab) {
                    0 -> {
                        Text(
                            text = (if (isEs) "Vidente(s): " else "Visionary: ") + selected.displayVisionary(isEs),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Text(
                            text = selected.displaySummary(isEs),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isEs) "Corazón del Mensaje" else "Heart of the Message",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = selected.displayMessage(isEs),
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

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = if (isEs) "Contexto Histórico y Acontecimientos" else "Historical Setting & Chronology",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) deepChronicle.historicalSettingEs else deepChronicle.historicalSettingEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = if (isEs) deepChronicle.eventsTimelineEs else deepChronicle.eventsTimelineEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = if (isEs) "Sobre los Videntes" else "About the Visionary(s)",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) deepChronicle.visionaryProfileEs else deepChronicle.visionaryProfileEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = if (isEs) "Reconocimiento Eclesial y Santuario" else "Church Recognition & Shrine Heritage",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) deepChronicle.churchStatusAndShrineEs else deepChronicle.churchStatusAndShrineEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    1 -> {
                        val facts = remember(selected.id, isEs) {
                            listOf(
                                EncyclopediaFactItem("Apparition", "Aparición", selected.displayTitle(isEs)),
                                EncyclopediaFactItem("Year", "Año", selected.year.toString()),
                                EncyclopediaFactItem("Location", "Lugar", selected.displayLocation(isEs)),
                                EncyclopediaFactItem("Visionary(s)", "Vidente(s)", selected.displayVisionary(isEs)),
                                EncyclopediaFactItem("Church Status", "Estado Eclesial", if (isEs) selected.status.labelEs else selected.status.labelEn),
                                EncyclopediaFactItem("Core Message", "Mensaje Central", selected.displayMessage(isEs))
                            )
                        }
                        val deepOfflineText = if (isEs) {
                            "${deepChronicle.historicalSettingEs}\n\n${deepChronicle.eventsTimelineEs}\n\n${deepChronicle.visionaryProfileEs}\n\n${deepChronicle.churchStatusAndShrineEs}"
                        } else {
                            "${deepChronicle.historicalSettingEn}\n\n${deepChronicle.eventsTimelineEn}\n\n${deepChronicle.visionaryProfileEn}\n\n${deepChronicle.churchStatusAndShrineEn}"
                        }
                        FullEncyclopediaHistoryPanel(
                            cacheKey = "app_${selected.id}",
                            subjectTitle = selected.displayTitle(isEs),
                            wikiSlugEn = selected.wikiSlugEn,
                            wikiSlugEs = selected.wikiSlugEs,
                            isEs = isEs,
                            facts = facts,
                            offlineFallbackDeepNotes = deepOfflineText,
                            entryIdForOfflineAsset = selected.id,
                            audioId = "encyclopedia_app_${selected.id}",
                            voiceProfile = VoiceProfile.Mary(maryVoicePreset),
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }

                    2 -> {
                        KnownArtworkGalleryPanel(
                            cacheKey = "app_${selected.id}",
                            subjectNameEn = selected.titleEn,
                            subjectDisplayName = selected.displayTitle(isEs),
                            primaryArtworkUrl = verifiedUrl,
                            bundledFallbackRes = selected.artworkRes,
                            isEs = isEs
                        )
                    }
                }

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
                        onClick = {
                            val q = java.net.URLEncoder.encode(selected.titleEn, "UTF-8")
                            PublicDomainDownloader.openInBrowser(context, "https://archive.org/search?query=$q")
                        },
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
                                "Santísima Madre María y Jesús, compártanme la historia y el mensaje de paz de ${selected.titleEs}."
                            } else {
                                "Holy Mother Mary and Jesus, share with me the story and message of peace from ${selected.titleEn}."
                            }
                            activeApparition = null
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
                            val title = if (isEs) "Reflexión: ${selected.titleEs}" else "Reflection: ${selected.titleEn}"
                            activeApparition = null
                            onReflectInJournal(selected.displayTitle(isEs), title)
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
