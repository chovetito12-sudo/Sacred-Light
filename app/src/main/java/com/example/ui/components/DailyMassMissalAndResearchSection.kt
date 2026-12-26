package com.example.ui.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.DownloadableAsset
import com.example.data.model.PanDirection
import com.example.data.model.PublicDomainItem
import com.example.data.model.ResearchSource
import com.example.data.network.InAppEbookRepository
import com.example.data.network.PublicDomainDownloader
import com.example.data.network.PublicDomainResearchService
import com.example.data.network.SavedInAppEbook
import com.example.data.offline.OfflineExtendedPrayersAndMissalData
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.VoiceProfile
import kotlinx.coroutines.launch

private val quickResearchTopicsEn = listOf(
    "Lives of the Saints",
    "Catholic Catechism",
    "Roman Missal Daily Mass",
    "Marian Apparitions",
    "Douay Rheims Bible",
    "Sacred Classical Paintings",
    "Saint Francis of Assisi"
)

private val quickResearchTopicsEs = listOf(
    "Vidas de los Santos",
    "Catecismo Iglesia Catolica",
    "Misal Romano Misa Diaria",
    "Apariciones Marianas",
    "Biblia Reina Valera",
    "Pintura Sacra Clasica",
    "Virgen de Guadalupe"
)

@Composable
fun DailyMassMissalAndResearchSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var showMissalTab by remember { mutableStateOf(true) }
    var expandedMassPartId by remember { mutableStateOf<String?>("mass_01_entrance") }

    // Public-Domain Research, Growing Catholic/Christian Catalog & In-App Offline Ebook Library
    var query by remember { mutableStateOf(if (isEs) "Vidas de los Santos" else "Lives of the Saints") }
    var selectedSource by remember { mutableStateOf<ResearchSource?>(null) }
    var isSearching by remember { mutableStateOf(false) }
    var hasSearched by remember { mutableStateOf(false) }
    var searchResults by remember { mutableStateOf<List<PublicDomainItem>>(emptyList()) }
    var downloadStatusMessage by remember { mutableStateOf<String?>(null) }
    var curatedBooks by remember { mutableStateOf(InAppEbookRepository.loadAllCuratedAndDiscoveredBooks(context)) }
    var isDiscoveringNewBooks by remember { mutableStateOf(false) }
    var savedEbooks by remember { mutableStateOf(InAppEbookRepository.loadSavedEbooks(context)) }
    var savingBookId by remember { mutableStateOf<String?>(null) }
    var viewerBookItem by remember { mutableStateOf<PublicDomainItem?>(null) }
    var viewerSavedBook by remember { mutableStateOf<SavedInAppEbook?>(null) }
    var viewerPreferredAsset by remember { mutableStateOf<DownloadableAsset?>(null) }
    var libraryFilterMode by remember { mutableStateOf(0) } // 0 = Curated & Growing Catholic/Christian, 1 = Live Search, 2 = Saved in App

    fun performSearch(searchTerm: String, source: ResearchSource?) {
        val trimmed = searchTerm.trim()
        if (trimmed.isBlank()) return
        libraryFilterMode = 1
        scope.launch {
            isSearching = true
            hasSearched = true
            searchResults = PublicDomainResearchService.searchAll(
                query = trimmed,
                isSpanish = isEs,
                sourceFilter = source
            )
            isSearching = false
        }
    }

    LaunchedEffect(showMissalTab) {
        if (!showMissalTab) {
            savedEbooks = InAppEbookRepository.loadSavedEbooks(context)
            curatedBooks = InAppEbookRepository.loadAllCuratedAndDiscoveredBooks(context)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AnimatedArtStage(
            artworkRes = R.drawable.img_classical_holy_mass_1798052168275,
            contentDescription = if (isEs) "Santa Misa Diaria y Biblioteca Sagrada" else "Daily Holy Mass and Sacred Library",
            panDirection = PanDirection.ZOOM_IN_CENTER,
            isKidsStyle = false,
            badgeLabel = OfflineExtendedPrayersAndMissalData.currentLiturgicalSeasonBanner(isEs),
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = showMissalTab,
                onClick = { showMissalTab = true },
                label = { Text(if (isEs) "Misal Diario y Catecismo" else "Daily Mass Missal") },
                leadingIcon = { Icon(Icons.Rounded.Church, contentDescription = null, modifier = Modifier.size(16.dp)) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("missal_subtab_mass")
            )
            FilterChip(
                selected = !showMissalTab,
                onClick = { showMissalTab = false },
                label = { Text(if (isEs) "Descargas PDF/Ebook" else "Free PDF & Ebooks") },
                leadingIcon = { Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp)) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("missal_subtab_downloads")
            )
        }

        if (showMissalTab) {
            // Official Daily Readings & Catechism Online Cards
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.48f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Lecturas Diarias de la Misa y Catecismo Oficial" else "Live Daily Mass Readings & Official Catechism",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    OfflineExtendedPrayersAndMissalData.officialMissalAndCatechismLinks.forEachIndexed { idx, link ->
                        val linkThumb = when (idx % 3) {
                            0 -> R.drawable.img_classical_holy_mass_1798052168275
                            1 -> R.drawable.img_ancient_bibles_codex
                            else -> R.drawable.img_sacred_library_banner
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    PublicDomainDownloader.openInBrowser(
                                        context,
                                        if (isEs) link.urlEs else link.urlEn
                                    )
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                val uniqueLinkArt = remember(link.id) {
                                    UniqueSacredArtworkResolver.uniqueArtFromCombinedPool(context, "missal_link_${link.id}")
                                }
                                BundledOfflineAssetImage(
                                    imageUriOrPath = uniqueLinkArt,
                                    fallbackDrawableRes = linkThumb,
                                    contentDescription = if (isEs) link.titleEs else link.titleEn,
                                    contentScale = ContentScale.Crop,
                                    enableFullscreenOnClick = true,
                                    fullscreenTitle = if (isEs) link.titleEs else link.titleEn,
                                    fullscreenSubtitle = if (isEs) link.subtitleEs else link.subtitleEn,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isEs) link.titleEs else link.titleEn,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Text(
                                        text = if (isEs) link.subtitleEs else link.subtitleEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            Text(
                text = if (isEs) "Ordinario Completo de la Santa Misa (Offline)" else "Complete Order of the Holy Mass (Offline Ready)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            OfflineExtendedPrayersAndMissalData.orderOfTheMass.forEach { part ->
                val expanded = expandedMassPartId == part.id
                val audioId = "mass_${part.id}"
                val isSpeaking = speakingId == audioId
                val title = if (isEs) part.titleEs else part.titleEn
                val subtitle = if (isEs) part.subtitleEs else part.subtitleEn
                val priest = if (isEs) part.priestOrReadingEs else part.priestOrReadingEn
                val response = if (isEs) part.peopleResponseEs else part.peopleResponseEn
                val reflection = if (isEs) part.reflectionEs else part.reflectionEn

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            expandedMassPartId = if (expanded) null else part.id
                        }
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
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "${part.orderNumber}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                                Column {
                                    Text(text = title, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        text = subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    onSpeak(audioId, "$title. $priest $response $reflection", VoiceProfile.Narrator)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = if (isEs) "Escuchar parte de la Misa" else "Listen to Mass section",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = null
                            )
                        }

                        if (expanded) {
                            Text(text = priest, style = MaterialTheme.typography.bodyMedium)
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = response,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                            Text(
                                text = reflection,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            // Free Public-Domain Search & Downloads (Archive.org, Wikipedia/Commons, Gutenberg.org)
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LibraryBooks,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(24.dp)
                        )
                        Column {
                            Text(
                                text = if (isEs) "Archive.org y Gutenberg.org (PDF, EPUB, TXT e Imágenes)" else "Archive.org & Gutenberg.org Free Library (PDF, EPUB, TXT & Art)",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = if (isEs) {
                                    "Busca y descarga Biblias, santos, misales, catecismos y arte sagrado gratis desde archive.org, gutenberg.org y Wikipedia."
                                } else {
                                    "Search & download free Bibles, saints biographies, catechisms, missals, ebooks & sacred art directly from archive.org, gutenberg.org & Wikipedia."
                                },
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = { PublicDomainDownloader.openInBrowser(context, "https://www.gutenberg.org/ebooks/bookshelf/20") },
                            modifier = Modifier.weight(1f).testTag("open_gutenberg_org_direct_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Gutenberg.org", maxLines = 1)
                        }
                        FilledTonalButton(
                            onClick = { PublicDomainDownloader.openInBrowser(context, "https://archive.org/details/religion") },
                            modifier = Modifier.weight(1f).testTag("open_archive_org_direct_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Archive.org", maxLines = 1)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = {
                        Text(if (isEs) "Buscar en archive.org, gutenberg.org, Wikipedia..." else "Search archive.org, gutenberg.org, Wikipedia...")
                    },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("public_domain_search_input")
                )
                Button(
                    onClick = { performSearch(query, selectedSource) },
                    enabled = !isSearching && query.isNotBlank(),
                    modifier = Modifier.testTag("public_domain_search_button")
                ) {
                    Text(if (isEs) "Buscar" else "Search")
                }
            }

            // Source filter chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedSource == null,
                        onClick = {
                            selectedSource = null
                            performSearch(query, null)
                        },
                        label = { Text(if (isEs) "Todas las Fuentes" else "All Sources") }
                    )
                }
                items(ResearchSource.entries) { src ->
                    FilterChip(
                        selected = selectedSource == src,
                        onClick = {
                            selectedSource = src
                            performSearch(query, src)
                        },
                        label = { Text(if (isEs) src.labelEs else src.labelEn) }
                    )
                }
            }

            // Quick topic chips
            val topics = if (isEs) quickResearchTopicsEs else quickResearchTopicsEn
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(topics) { topic ->
                    AssistChip(
                        onClick = {
                            query = topic
                            performSearch(topic, selectedSource)
                        },
                        label = { Text(topic) }
                    )
                }
            }

            // Library View Selector: Featured Catholic/Christian | Live Search | Saved Offline in App
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = libraryFilterMode == 0,
                        onClick = { libraryFilterMode = 0 },
                        label = {
                            Text(
                                if (isEs) "Católicos y Cristianos (${curatedBooks.size})"
                                else "Christian & Catholic (${curatedBooks.size})"
                            )
                        },
                        modifier = Modifier.testTag("ebook_tab_curated_christian")
                    )
                }
                item {
                    FilterChip(
                        selected = libraryFilterMode == 2,
                        onClick = {
                            savedEbooks = InAppEbookRepository.loadSavedEbooks(context)
                            libraryFilterMode = 2
                        },
                        label = {
                            Text(
                                if (isEs) "Guardados en la App (${savedEbooks.size})"
                                else "Saved in App (${savedEbooks.size})"
                            )
                        },
                        modifier = Modifier.testTag("ebook_tab_saved_in_app")
                    )
                }
                item {
                    FilterChip(
                        selected = libraryFilterMode == 1,
                        onClick = {
                            libraryFilterMode = 1
                            if (!hasSearched) performSearch(query, selectedSource)
                        },
                        label = {
                            Text(
                                if (isEs) "Resultados en Vivo (${searchResults.size})"
                                else "Live Search (${searchResults.size})"
                            )
                        },
                        modifier = Modifier.testTag("ebook_tab_live_search")
                    )
                }
            }

            if (libraryFilterMode == 0) {
                FilledTonalButton(
                    onClick = {
                        if (!isDiscoveringNewBooks) {
                            scope.launch {
                                isDiscoveringNewBooks = true
                                val before = curatedBooks.size
                                curatedBooks = InAppEbookRepository.discoverMoreChristianCatholicBooks(context, isEs)
                                val added = (curatedBooks.size - before).coerceAtLeast(0)
                                downloadStatusMessage = if (added > 0) {
                                    if (isEs) "¡Se añadieron $added nuevos libros Cristianos y Católicos desde Gutenberg.org y Archive.org!"
                                    else "Added $added new Christian & Catholic books from Gutenberg.org & Archive.org!"
                                } else {
                                    if (isEs) "Catálogo actualizado con ${curatedBooks.size} libros gratuitos."
                                    else "Catalog refreshed with ${curatedBooks.size} free Christian & Catholic books."
                                }
                                isDiscoveringNewBooks = false
                            }
                        }
                    },
                    enabled = !isDiscoveringNewBooks,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("discover_more_catholic_books_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isDiscoveringNewBooks) {
                            if (isEs) "Buscando nuevos libros en Gutenberg y Archive..." else "Adding new books from Gutenberg & Archive..."
                        } else if (isEs) {
                            "Añadir Nuevos Libros Católicos y Cristianos (Gutenberg / Archive)"
                        } else {
                            "Discover & Add More Christian & Catholic Books"
                        }
                    )
                }
            }

            if (downloadStatusMessage != null) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = downloadStatusMessage.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            val savedIds = remember(savedEbooks) { savedEbooks.map { it.id }.toSet() }

            if (libraryFilterMode == 2) {
                // Dedicated "Saved Offline Inside App" Shelf
                if (savedEbooks.isEmpty()) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isEs) "Aún no tienes libros guardados dentro de la app" else "No ebooks saved inside the app yet",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) {
                                    "Toca «Guardar en App» en cualquier libro de Gutenberg.org o Archive.org para leerlo en el visor integrado 100% sin internet."
                                } else {
                                    "Tap “Save in App” on any Gutenberg.org or Archive.org book to store its EPUB, TXT, HTML, or PDF inside Sacred Light for 100% offline reading."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    savedEbooks.forEach { saved ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("saved_in_app_book_${saved.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    BundledOfflineAssetImage(
                                        imageUriOrPath = saved.thumbnailUrl
                                            ?: UniqueSacredArtworkResolver.bookCoverThumbnailUrl(saved.sourcePageUrl, context, saved.id),
                                        fallbackDrawableRes = R.drawable.img_sacred_library_banner,
                                        contentDescription = saved.title,
                                        contentScale = ContentScale.Crop,
                                        enableFullscreenOnClick = true,
                                        fullscreenTitle = saved.title,
                                        fullscreenSubtitle = saved.creator,
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                    )
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Text(
                                                text = "${saved.format} • ${InAppEbookRepository.formatFileSize(saved.sizeBytes)} • Offline",
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                        Text(
                                            text = saved.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = saved.creator,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            savedEbooks = InAppEbookRepository.deleteSavedEbook(context, saved.id)
                                        }
                                    ) {
                                        Icon(
                                            Icons.Rounded.DeleteOutline,
                                            contentDescription = if (isEs) "Eliminar libro guardado" else "Remove saved book",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                                Button(
                                    onClick = {
                                        viewerBookItem = null
                                        viewerSavedBook = saved
                                        viewerPreferredAsset = null
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Leer Offline en Visor Integrado" else "Read Offline in App Viewer")
                                }
                            }
                        }
                    }
                }
            } else {
                val displayedBooks = if (libraryFilterMode == 0) {
                    curatedBooks.filter { selectedSource == null || it.source == selectedSource }
                } else {
                    searchResults
                }

                if (libraryFilterMode == 1 && isSearching) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
                        Spacer(Modifier.width(10.dp))
                        Text(if (isEs) "Buscando en bibliotecas públicas..." else "Searching public-domain libraries...")
                    }
                } else if (displayedBooks.isEmpty()) {
                    Text(
                        text = if (isEs) {
                            "No se encontraron resultados o sin conexión a internet. Prueba la pestaña Católicos y Cristianos o tus Libros Guardados."
                        } else {
                            "No live results found or currently offline. Explore the Christian & Catholic catalog or your Saved in App library."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(8.dp)
                    )
                } else {
                    displayedBooks.forEach { item ->
                        val isSavedInApp = savedIds.contains(item.id)
                        val isCurrentlySaving = savingBookId == item.id
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("public_book_card_${item.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    val fallbackArtRes = when (item.source) {
                                        ResearchSource.INTERNET_ARCHIVE -> R.drawable.img_sacred_library_banner
                                        ResearchSource.PROJECT_GUTENBERG -> R.drawable.img_ancient_bibles_codex
                                        ResearchSource.WIKIPEDIA -> R.drawable.img_classical_saints_communion_1798052165971
                                    }
                                    val resolvedCover = remember(item.id, item.thumbnailUrl, item.pageUrl) {
                                        item.thumbnailUrl?.takeIf { it.isNotBlank() }
                                            ?: UniqueSacredArtworkResolver.bookCoverThumbnailUrl(
                                                bookUrl = item.pageUrl,
                                                context = context,
                                                fallbackId = item.id
                                            )
                                    }
                                    BundledOfflineAssetImage(
                                        imageUriOrPath = resolvedCover,
                                        fallbackDrawableRes = fallbackArtRes,
                                        contentDescription = item.title,
                                        contentScale = ContentScale.Crop,
                                        enableFullscreenOnClick = true,
                                        fullscreenTitle = item.title,
                                        fullscreenSubtitle = item.creator,
                                        modifier = Modifier
                                            .size(74.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                    )
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Surface(
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text(
                                                    text = if (isEs) item.source.labelEs else item.source.labelEn,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                )
                                            }
                                            if (isSavedInApp) {
                                                Surface(
                                                    color = MaterialTheme.colorScheme.primaryContainer,
                                                    shape = RoundedCornerShape(50)
                                                ) {
                                                    Text(
                                                        text = if (isEs) "Offline" else "Saved",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = item.creator,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                Text(
                                    text = item.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis
                                )

                                // Primary Actions: Read Inside Dedicated Ebook Viewer + Save Inside App Offline
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            viewerBookItem = item
                                            viewerSavedBook = savedEbooks.firstOrNull { it.id == item.id }
                                            viewerPreferredAsset = InAppEbookRepository.pickBestReadableAsset(item)
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("read_in_app_book_${item.id}")
                                    ) {
                                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(5.dp))
                                        Text(if (isEs) "Leer en App" else "Read in App")
                                    }
                                    FilledTonalButton(
                                        onClick = {
                                            if (isSavedInApp) {
                                                savedEbooks = InAppEbookRepository.deleteSavedEbook(context, item.id)
                                                downloadStatusMessage = if (isEs) "Libro eliminado de almacenamiento interno." else "Removed from app offline shelf."
                                            } else if (savingBookId == null) {
                                                scope.launch {
                                                    savingBookId = item.id
                                                    val res = InAppEbookRepository.downloadAndStoreBookInApp(context, item)
                                                    res.onSuccess { rec ->
                                                        savedEbooks = InAppEbookRepository.loadSavedEbooks(context)
                                                        downloadStatusMessage = if (isEs) {
                                                            "«${rec.title}» guardado offline en la app (${rec.format}, ${InAppEbookRepository.formatFileSize(rec.sizeBytes)})!"
                                                        } else {
                                                            "Saved “${rec.title}” inside app (${rec.format}, ${InAppEbookRepository.formatFileSize(rec.sizeBytes)})!"
                                                        }
                                                    }.onFailure { err ->
                                                        downloadStatusMessage = err.localizedMessage
                                                            ?: if (isEs) "Error al guardar libro." else "Could not store book right now."
                                                    }
                                                    savingBookId = null
                                                }
                                            }
                                        },
                                        enabled = !isCurrentlySaving,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("save_in_app_book_${item.id}")
                                    ) {
                                        Icon(
                                            if (isSavedInApp) Icons.Rounded.BookmarkAdded else Icons.Rounded.DownloadForOffline,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(5.dp))
                                        Text(
                                            when {
                                                isCurrentlySaving -> if (isEs) "Guardando..." else "Saving..."
                                                isSavedInApp -> if (isEs) "Guardado ✓" else "Saved ✓"
                                                else -> if (isEs) "Guardar App" else "Save in App"
                                            }
                                        )
                                    }
                                }

                                // Format chips open directly in the dedicated viewer (EPUB/PDF/TXT/HTML) or download
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(item.downloads) { asset ->
                                        val viewableInApp = asset.format.uppercase() in setOf("EPUB", "TXT", "PDF", "HTML")
                                        OutlinedButton(
                                            onClick = {
                                                if (viewableInApp) {
                                                    viewerBookItem = item
                                                    viewerSavedBook = null
                                                    viewerPreferredAsset = asset
                                                } else {
                                                    downloadStatusMessage = PublicDomainDownloader.downloadAsset(
                                                        context = context,
                                                        title = item.title,
                                                        asset = asset,
                                                        isSpanish = isEs
                                                    )
                                                }
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (viewableInApp) Icons.Rounded.MenuBook else Icons.Rounded.Download,
                                                contentDescription = null,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(asset.format)
                                        }
                                    }
                                    item {
                                        OutlinedButton(
                                            onClick = { PublicDomainDownloader.openInBrowser(context, item.pageUrl) }
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                                contentDescription = null,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Web" else "Web")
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

    if (viewerBookItem != null || viewerSavedBook != null) {
        InAppEbookViewerDialog(
            bookItem = viewerBookItem,
            savedBook = viewerSavedBook,
            preferredAsset = viewerPreferredAsset,
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            onSavedLibraryChanged = { updated -> savedEbooks = updated },
            onDismiss = {
                viewerBookItem = null
                viewerSavedBook = null
                viewerPreferredAsset = null
            }
        )
    }
}
