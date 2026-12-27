package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TipsAndUpdates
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PublicDomainItem
import com.example.data.network.InAppEbookRepository
import com.example.data.network.SavedInAppEbook
import com.example.data.offline.FamilyHowToCategory
import com.example.data.offline.FamilyHowToDeepSupplement
import com.example.data.offline.FamilyHowToGuide
import com.example.data.offline.FamilyHowToHandbook
import com.example.data.offline.OfflineFamilyHomeHowToData
import com.example.data.offline.OfflineFamilyHowToHandbooksData
import com.example.media.VoiceProfile

@Composable
fun FamilyHomeAndHowToSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var modeFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Family/Values, 2 = Practical How-To, 3 = Handbooks Library
    var selectedCategory by remember { mutableStateOf<FamilyHowToCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf<String?>(OfflineFamilyHomeHowToData.guides.firstOrNull()?.id) }
    val checkedSteps = remember { mutableStateMapOf<String, Boolean>() }

    var savedEbooks by remember { mutableStateOf<List<SavedInAppEbook>>(emptyList()) }
    var viewingPublicHandbook by remember { mutableStateOf<PublicDomainItem?>(null) }
    var viewingSavedHandbook by remember { mutableStateOf<SavedInAppEbook?>(null) }

    LaunchedEffect(context) {
        savedEbooks = InAppEbookRepository.loadSavedEbooks(context)
    }

    val savedHandbookIds = remember(savedEbooks) { savedEbooks.map { it.id }.toSet() }
    val savedHowToHandbooks = remember(savedEbooks) {
        val knownIds = OfflineFamilyHowToHandbooksData.handbooks.map { it.id }.toSet()
        savedEbooks.filter { it.id in knownIds }
    }

    val openExternalUrl: (String) -> Unit = { url ->
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    val openHandbookInApp: (FamilyHowToHandbook) -> Unit = { hb ->
        val existingSaved = savedEbooks.firstOrNull { it.id == hb.id }
        if (existingSaved != null) {
            viewingSavedHandbook = existingSaved
            viewingPublicHandbook = null
        } else {
            viewingPublicHandbook = hb.toPublicDomainItem(isEs)
            viewingSavedHandbook = null
        }
    }

    val filteredGuides = remember(modeFilter, selectedCategory, searchQuery, isEs) {
        val q = searchQuery.trim()
        OfflineFamilyHomeHowToData.guides.filter { g ->
            val matchMode = when (modeFilter) {
                1 -> !g.category.isPracticalHowTo
                2 -> g.category.isPracticalHowTo
                else -> true
            }
            val matchCat = selectedCategory == null || g.category == selectedCategory
            val matchQuery = q.isEmpty() ||
                g.titleEn.contains(q, ignoreCase = true) ||
                g.titleEs.contains(q, ignoreCase = true) ||
                g.subtitleEn.contains(q, ignoreCase = true) ||
                g.subtitleEs.contains(q, ignoreCase = true) ||
                g.category.labelEn.contains(q, ignoreCase = true) ||
                g.category.labelEs.contains(q, ignoreCase = true) ||
                g.stepsEn.any { it.contains(q, ignoreCase = true) } ||
                g.stepsEs.any { it.contains(q, ignoreCase = true) }
            matchMode && matchCat && matchQuery
        }
    }

    val filteredHandbooks = remember(selectedCategory, searchQuery, isEs) {
        val q = searchQuery.trim()
        OfflineFamilyHowToHandbooksData.handbooks.filter { hb ->
            val matchCat = selectedCategory == null || hb.category == selectedCategory
            val matchQuery = q.isEmpty() ||
                hb.titleEn.contains(q, ignoreCase = true) ||
                hb.titleEs.contains(q, ignoreCase = true) ||
                hb.author.contains(q, ignoreCase = true) ||
                hb.summaryEn.contains(q, ignoreCase = true) ||
                hb.summaryEs.contains(q, ignoreCase = true) ||
                hb.category.labelEn.contains(q, ignoreCase = true) ||
                hb.category.labelEs.contains(q, ignoreCase = true)
            matchCat && matchQuery
        }
    }

    val valuesCount = remember { OfflineFamilyHomeHowToData.guides.count { !it.category.isPracticalHowTo } }
    val practicalCount = remember { OfflineFamilyHomeHowToData.guides.count { it.category.isPracticalHowTo } }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("family_home_howto_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Warm Hearth & Hands-On Workshop Hero Banner
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(id = R.drawable.img_earth_garden_1798035484558),
                    contentDescription = if (isEs) "Hogar familiar, huerta y taller artesanal" else "Family home, garden, and wholesome craft workshop",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(156.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(156.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Black.copy(alpha = 0.20f),
                                    Color(0xFF1F2B1D).copy(alpha = 0.90f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            Icons.Rounded.Home,
                            contentDescription = null,
                            tint = Color(0xFFFFE082),
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (isEs) {
                                "${OfflineFamilyHomeHowToData.guides.size} GUÍAS OFFLINE • ${OfflineFamilyHowToHandbooksData.handbooks.size} MANUALES DESCARGABLES"
                            } else {
                                "${OfflineFamilyHomeHowToData.guides.size} OFFLINE GUIDES • ${OfflineFamilyHowToHandbooksData.handbooks.size} DOWNLOADABLE HANDBOOKS"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFE082)
                        )
                    }
                    Text(
                        text = if (isEs) "Familia, Moral, Superación y Taller «Cómo Hacer»"
                        else "Family, Home, Ethics, Self-Help & Practical How-To Workshop",
                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.Serif),
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = if (isEs) {
                            "Instrucciones detalladas paso a paso, trucos de taller, solución de problemas y manuales completos de Gutenberg.org y Archive.org para guardar en la app."
                        } else {
                            "Detailed step-by-step instructions, measurements, workshop pro-tips, troubleshooting & full public-domain handbooks you can download right into the app."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        // Saved Offline Handbooks Quick Shelf (when user has downloaded any handbook into the app)
        if (savedHowToHandbooks.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(
                            Icons.Rounded.BookmarkAdded,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isEs) "Tus Manuales Guardados Offline (${savedHowToHandbooks.size})"
                            else "Your Downloaded Offline Handbooks (${savedHowToHandbooks.size})",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(savedHowToHandbooks, key = { it.id }) { saved ->
                            FilledTonalButton(
                                onClick = {
                                    viewingSavedHandbook = saved
                                    viewingPublicHandbook = null
                                }
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(saved.title.take(28), maxLines = 1)
                            }
                        }
                    }
                }
            }
        }

        // Primary Mode Toggle: All | Family/Values | Hands-On How-To | Downloadable Handbooks
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = modeFilter == 0,
                    onClick = {
                        modeFilter = 0
                        selectedCategory = null
                    },
                    label = {
                        Text(
                            if (isEs) "Todas las Guías (${OfflineFamilyHomeHowToData.guides.size})"
                            else "All Guides (${OfflineFamilyHomeHowToData.guides.size})"
                        )
                    },
                    modifier = Modifier.testTag("family_howto_mode_all")
                )
            }
            item {
                FilterChip(
                    selected = modeFilter == 1,
                    onClick = {
                        modeFilter = 1
                        selectedCategory = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Favorite, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Familia y Valores ($valuesCount)" else "Family & Self-Help ($valuesCount)") },
                    modifier = Modifier.testTag("family_howto_mode_values")
                )
            }
            item {
                FilterChip(
                    selected = modeFilter == 2,
                    onClick = {
                        modeFilter = 2
                        selectedCategory = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.Build, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = { Text(if (isEs) "Taller «Cómo Hacer» ($practicalCount)" else "How-To Workshop ($practicalCount)") },
                    modifier = Modifier.testTag("family_howto_mode_howto")
                )
            }
            item {
                FilterChip(
                    selected = modeFilter == 3,
                    onClick = {
                        modeFilter = 3
                        selectedCategory = null
                    },
                    leadingIcon = { Icon(Icons.Rounded.DownloadForOffline, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    label = {
                        Text(
                            if (isEs) "Manuales Descargables (${OfflineFamilyHowToHandbooksData.handbooks.size})"
                            else "Handbooks to Download (${OfflineFamilyHowToHandbooksData.handbooks.size})"
                        )
                    },
                    modifier = Modifier.testTag("family_howto_mode_handbooks")
                )
            }
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar guías o manuales (tejer, coser, pan, huerta, pesca, carpintería, soldadura...)"
                    else "Search guides or handbooks (knitting, sewing, bread, garden, fishing, carpentry, welding...)"
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar búsqueda" else "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("family_howto_search_input")
        )

        // Category Filter Row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text(if (isEs) "Todas las Categorías" else "All Topics") }
                )
            }
            items(FamilyHowToCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = {
                        selectedCategory = if (selectedCategory == cat) null else cat
                    },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("family_howto_cat_${cat.name.lowercase()}")
                )
            }
        }

        if (modeFilter == 3) {
            // Dedicated Downloadable Handbooks Library View
            if (filteredHandbooks.isEmpty()) {
                Text(
                    text = if (isEs) "No se encontraron manuales con esa búsqueda."
                    else "No handbooks matched your search.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            } else {
                filteredHandbooks.forEach { hb ->
                    HandbookDownloadCard(
                        handbook = hb,
                        isSavedOffline = hb.id in savedHandbookIds,
                        isEs = isEs,
                        onReadAndDownload = { openHandbookInApp(hb) },
                        onOpenWeb = { openExternalUrl(hb.pageUrl) }
                    )
                }
            }
        } else {
            if (filteredGuides.isEmpty()) {
                Text(
                    text = if (isEs) "No se encontraron guías con esa búsqueda. Prueba con otra palabra clave."
                    else "No guides matched your search. Try another skill or topic.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            }

            filteredGuides.forEach { guide ->
                val isExpanded = expandedId == guide.id
                val supplement = remember(guide.category) {
                    OfflineFamilyHowToHandbooksData.supplementFor(guide)
                }
                val matchingHandbooks = remember(guide.category) {
                    OfflineFamilyHowToHandbooksData.handbooksFor(guide.category)
                }
                FamilyHowToGuideCard(
                    guide = guide,
                    supplement = supplement,
                    handbooks = matchingHandbooks,
                    savedHandbookIds = savedHandbookIds,
                    isEs = isEs,
                    isExpanded = isExpanded,
                    speakingId = speakingId,
                    checkedSteps = checkedSteps,
                    onToggleExpand = { expandedId = if (isExpanded) null else guide.id },
                    onToggleStep = { stepKey ->
                        checkedSteps[stepKey] = !(checkedSteps[stepKey] ?: false)
                    },
                    onReadAndDownloadHandbook = openHandbookInApp,
                    onOpenHandbookWeb = openExternalUrl,
                    onSpeak = onSpeak,
                    onAskCompanion = onAskCompanion
                )
            }
        }
    }

    if (viewingPublicHandbook != null || viewingSavedHandbook != null) {
        InAppEbookViewerDialog(
            bookItem = viewingPublicHandbook,
            savedBook = viewingSavedHandbook,
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            onSavedLibraryChanged = { updated -> savedEbooks = updated },
            onDismiss = {
                viewingPublicHandbook = null
                viewingSavedHandbook = null
            }
        )
    }
}

@Composable
private fun HandbookDownloadCard(
    handbook: FamilyHowToHandbook,
    isSavedOffline: Boolean,
    isEs: Boolean,
    onReadAndDownload: () -> Unit,
    onOpenWeb: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isSavedOffline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("howto_handbook_card_${handbook.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "${if (isEs) handbook.category.labelEs else handbook.category.labelEn} • ${if (isEs) handbook.source.labelEs else handbook.source.labelEn}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                if (isSavedOffline) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = if (isEs) "Guardado Offline" else "Saved in App",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Text(
                text = handbook.displayTitle(isEs),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = handbook.author,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = handbook.displaySummary(isEs),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = onReadAndDownload,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("howto_download_handbook_${handbook.id}")
                ) {
                    Icon(
                        imageVector = if (isSavedOffline) Icons.AutoMirrored.Rounded.MenuBook else Icons.Rounded.DownloadForOffline,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isSavedOffline) {
                            if (isEs) "Leer Offline" else "Read Offline"
                        } else {
                            if (isEs) "Leer y Guardar en App" else "Read & Save to App"
                        },
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = onOpenWeb,
                    modifier = Modifier.testTag("howto_web_handbook_${handbook.id}")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Enlace" else "Web")
                }
            }
        }
    }
}

@Composable
private fun FamilyHowToGuideCard(
    guide: FamilyHowToGuide,
    supplement: FamilyHowToDeepSupplement?,
    handbooks: List<FamilyHowToHandbook>,
    savedHandbookIds: Set<String>,
    isEs: Boolean,
    isExpanded: Boolean,
    speakingId: String?,
    checkedSteps: Map<String, Boolean>,
    onToggleExpand: () -> Unit,
    onToggleStep: (String) -> Unit,
    onReadAndDownloadHandbook: (FamilyHowToHandbook) -> Unit,
    onOpenHandbookWeb: (String) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val speakKey = "family_howto_${guide.id}"
    val isSpeaking = speakingId == speakKey
    val steps = guide.displaySteps(isEs)
    val completedCount = steps.indices.count { idx -> checkedSteps["${guide.id}_$idx"] == true }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("family_howto_card_${guide.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = if (guide.category.isPracticalHowTo) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.primaryContainer
                            },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (isEs) guide.category.labelEs else guide.category.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = guide.displayLevel(isEs),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Text(
                        text = guide.displayTitle(isEs),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = guide.displaySubtitle(isEs),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onToggleExpand) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (isExpanded) {
                            if (isEs) "Contraer guía" else "Collapse guide"
                        } else {
                            if (isEs) "Abrir guía paso a paso" else "Expand step-by-step guide"
                        }
                    )
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Estimated Time & Preparation Checklist
                    if (supplement != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.40f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = if (isEs) "Tiempo y Preparación: ${supplement.estimatedTimeEs}"
                                        else "Time & Preparation: ${supplement.estimatedTimeEn}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                val prepList = if (isEs) supplement.prepChecklistEs else supplement.prepChecklistEn
                                prepList.forEach { prep ->
                                    Text(
                                        text = "✓ $prep",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    // Tools & Materials
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (isEs) "Herramientas y Materiales Necesarios" else "Tools & Materials Needed",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            guide.displayTools(isEs).forEach { tool ->
                                Text(
                                    text = "• $tool",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Bespoke Instructional Visual Picture & Schematic Matching This Tutorial
                    HowToStepVisualCard(
                        guide = guide,
                        isEs = isEs
                    )

                    // Step-by-Step Interactive Checklist
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isEs) "Guía Paso a Paso (Toca para marcar completado)"
                            else "Step-by-Step Instructions (Tap to check off)",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (completedCount > 0) {
                            Text(
                                text = "$completedCount/${steps.size}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    steps.forEachIndexed { idx, stepText ->
                        val stepKey = "${guide.id}_$idx"
                        val done = checkedSteps[stepKey] == true
                        Surface(
                            color = if (done) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                1.dp,
                                if (done) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                                else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onToggleStep(stepKey) }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    contentDescription = if (done) "Step completed" else "Mark step complete",
                                    tint = if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(20.dp)
                                )
                                Text(
                                    text = "${idx + 1}. $stepText",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Detailed Measurements, Pro Techniques & Troubleshooting Tips
                    if (supplement != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.30f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.TipsAndUpdates, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = if (isEs) "Medidas Exactas y Consejos de Taller" else "Exact Measurements & Pro Workshop Techniques",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                val proList = if (isEs) supplement.proTechniquesEs else supplement.proTechniquesEn
                                proList.forEach { tip ->
                                    Text(
                                        text = "★ $tip",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = if (isEs) "Solución de Problemas Comunes" else "Common Mistakes & Quick Fixes",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                val fixes = if (isEs) supplement.troubleshootingEs else supplement.troubleshootingEn
                                fixes.forEach { fix ->
                                    Text(
                                        text = "• $fix",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    // Safety & Ethics Callout
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Shield,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(18.dp)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = if (isEs) "Seguridad y Ética Responsable" else "Safety & Responsible Stewardship",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    text = guide.displaySafety(isEs),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }

                    // Faith & Virtue Reflection
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = guide.displayVirtue(isEs),
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    // External Handbooks & Manuals Downloadable Directly to the App
                    if (handbooks.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = if (isEs) "Manuales Completos para Leer y Descargar en la App (${handbooks.size})"
                                else "Complete Handbooks — Read & Download Into App (${handbooks.size})",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            handbooks.forEach { hb ->
                                HandbookDownloadCard(
                                    handbook = hb,
                                    isSavedOffline = hb.id in savedHandbookIds,
                                    isEs = isEs,
                                    onReadAndDownload = { onReadAndDownloadHandbook(hb) },
                                    onOpenWeb = { onOpenHandbookWeb(hb.pageUrl) }
                                )
                            }
                        }
                    }

                    // Audio Narration + Ask Companion
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val spoken = buildString {
                                    append(guide.displayTitle(isEs)).append(". ")
                                    append(guide.displaySubtitle(isEs)).append(". ")
                                    steps.forEachIndexed { idx, s ->
                                        append("${if (isEs) "Paso" else "Step"} ${idx + 1}: $s ")
                                    }
                                    supplement?.let { sup ->
                                        val tips = if (isEs) sup.proTechniquesEs else sup.proTechniquesEn
                                        tips.forEach { append(it).append(" ") }
                                    }
                                    append(guide.displaySafety(isEs))
                                }
                                onSpeak(speakKey, spoken, VoiceProfile.Narrator)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar Guía" else "Listen"))
                        }
                        OutlinedButton(
                            onClick = {
                                val prompt = if (isEs) {
                                    "Ayúdame con instrucciones detalladas, medidas y valores familiares sobre: ${guide.titleEs}."
                                } else {
                                    "Please share detailed workshop tips, measurements, and family guidance about: ${guide.titleEn}."
                                }
                                onAskCompanion(prompt)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Preguntar Más" else "Ask More")
                        }
                    }
                }
            }
        }
    }
}
