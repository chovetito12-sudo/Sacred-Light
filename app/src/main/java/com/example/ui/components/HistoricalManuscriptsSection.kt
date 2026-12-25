package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.museum.ManuscriptFolioPage
import com.example.data.museum.SacredMuseumApiService
import com.example.data.offline.HistoricalManuscriptCodex
import com.example.data.offline.OfflineSacredMuseumAndManuscriptsData
import com.example.media.VoiceProfile
import kotlinx.coroutines.launch

/**
 * Historical Illuminated Manuscripts & Ancient Bibles Sanctuary:
 * Lets users browse 12 legendary historic Bibles & illuminated codices (Book of Kells,
 * Gutenberg Bible, Lindisfarne Gospels, Codex Sinaiticus, Codex Vaticanus, Codex Aureus,
 * Dead Sea Scrolls, etc.) and open an interactive page-by-page folio reader with
 * pinch-to-zoom calligraphy magnification and live digitized page loading!
 */
@Composable
fun HistoricalManuscriptsSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var searchInput by remember { mutableStateOf("") }
    var activeCodex by remember { mutableStateOf<HistoricalManuscriptCodex?>(null) }

    // Custom live manuscript folio search across Wikimedia Commons
    var searchedFolios by remember { mutableStateOf<List<ManuscriptFolioPage>>(emptyList()) }
    var isSearchingFolios by remember { mutableStateOf(false) }
    var activeSearchCodex by remember { mutableStateOf<HistoricalManuscriptCodex?>(null) }

    val filteredCodices = remember(searchInput) {
        val q = searchInput.trim()
        OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.filter { ms ->
            q.isEmpty() ||
                ms.titleEn.contains(q, ignoreCase = true) ||
                ms.titleEs.contains(q, ignoreCase = true) ||
                ms.calligraphyStyleEn.contains(q, ignoreCase = true) ||
                ms.dateAndOriginEn.contains(q, ignoreCase = true) ||
                ms.summaryEn.contains(q, ignoreCase = true) ||
                ms.summaryEs.contains(q, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("historical_manuscripts_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Grand Scriptorium Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_sacred_hearth_1798035481162),
                        contentDescription = if (isEs) "Biblia iluminada histórica abierta" else "Historic illuminated Bible codex open on lectern",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0x22000000), Color(0xCC1B130B))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.HistoryEdu,
                                contentDescription = null,
                                tint = Color(0xFFFFE29A),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isEs) "BIBLIAS HISTÓRICAS Y MANUSCRITOS ILUMINADOS" else "HISTORIC BIBLES & ILLUMINATED MANUSCRIPTS",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFFE29A),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (isEs) {
                                "Explora y Pasa las Páginas Originales"
                            } else {
                                "Scroll & Flip Through Original Historical Pages"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (isEs) {
                            "Contempla la caligrafía medieval, letras en pan de oro y miniaturas originales del Libro de Kells, Biblia de Gutenberg, Evangelios de Lindisfarne, Códice Vaticano, Códice Sinaítico y los Rollos del Mar Muerto. Toca cualquier códice para pasar sus folios página por página con lupa."
                        } else {
                            "Behold centuries-old calligraphy, burnished gold-leaf initials, and original pages from the Book of Kells, Gutenberg Bible, Lindisfarne Gospels, Codex Vaticanus, Codex Sinaiticus, and Dead Sea Scrolls. Tap any codex to flip through actual digitized pages with pinch-to-zoom!"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        // Search Manuscripts & Live Archive Folios
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchInput,
                onValueChange = { searchInput = it },
                placeholder = {
                    Text(
                        if (isEs) "Buscar Kells, Gutenberg, Salterio, Caligrafía..."
                        else "Search Kells, Gutenberg, Psalter, Calligraphy..."
                    )
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchInput.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                searchInput = ""
                                searchedFolios = emptyList()
                            }
                        ) {
                            Icon(
                                Icons.Rounded.Close,
                                contentDescription = if (isEs) "Limpiar" else "Clear"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("manuscripts_search_input")
            )
            FilledTonalButton(
                onClick = {
                    val q = searchInput.trim()
                    if (q.isNotEmpty()) {
                        scope.launch {
                            isSearchingFolios = true
                            val res = SacredMuseumApiService.searchManuscriptPages(q, offset = 0, limit = 24)
                            searchedFolios = res.pages
                            isSearchingFolios = false
                            if (res.pages.isNotEmpty()) {
                                activeSearchCodex = HistoricalManuscriptCodex(
                                    id = "search_${q.hashCode()}",
                                    titleEn = "Archive Folios: \"$q\"",
                                    titleEs = "Folios del Archivo: \"$q\"",
                                    dateAndOriginEn = "${res.pages.size} Original Scanned Folios Found",
                                    dateAndOriginEs = "${res.pages.size} Folios Originales Encontrados",
                                    calligraphyStyleEn = "Digitized Illuminated Manuscripts & Historic Bibles",
                                    calligraphyStyleEs = "Manuscritos Iluminados y Biblias Históricas",
                                    libraryEn = "Wikimedia Commons Open Cultural Archive",
                                    libraryEs = "Archivo Cultural Abierto Wikimedia Commons",
                                    summaryEn = "Original archival manuscript scans matching '$q'. Flip through each leaf and zoom in to admire the calligraphy and artwork.",
                                    summaryEs = "Folios históricos originales relacionados con '$q'. Desliza las páginas y acerca la vista para admirar la caligrafía.",
                                    officialArchiveUrl = "https://commons.wikimedia.org/wiki/Category:Illuminated_manuscripts",
                                    commonsCategory = "",
                                    coverDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
                                    curatedFolios = res.pages
                                )
                            }
                        }
                    }
                },
                enabled = !isSearchingFolios && searchInput.isNotBlank(),
                modifier = Modifier
                    .height(52.dp)
                    .testTag("manuscripts_search_archive_button")
            ) {
                if (isSearchingFolios) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                } else {
                    Text(if (isEs) "Archivo" else "Archive")
                }
            }
        }

        // List of 12 Landmark Historical Manuscripts & Bibles
        filteredCodices.forEach { codex ->
            ManuscriptCodexCard(
                codex = codex,
                isEs = isEs,
                onOpenReader = { activeCodex = codex }
            )
        }
    }

    // Interactive Page-by-Page Folio Reader Dialog
    val readerTarget = activeCodex ?: activeSearchCodex
    if (readerTarget != null) {
        ManuscriptFolioReaderDialog(
            codex = readerTarget,
            isEs = isEs,
            speakingId = speakingId,
            onDismiss = {
                activeCodex = null
                activeSearchCodex = null
            },
            onSpeak = onSpeak,
            onAskCompanion = { prompt ->
                activeCodex = null
                activeSearchCodex = null
                onAskCompanion(prompt)
            }
        )
    }
}

@Composable
private fun ManuscriptCodexCard(
    codex: HistoricalManuscriptCodex,
    isEs: Boolean,
    onOpenReader: () -> Unit
) {
    val context = LocalContext.current
    val bundledFolios = remember(codex.id) {
        com.example.data.offline.OfflineBundledArtResolver.bundledFoliosForCodex(context, codex)
    }
    val previewImageUrl = remember(codex.id) {
        com.example.data.offline.OfflineBundledArtResolver.codexCoverUri(context, codex)
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenReader)
            .testTag("manuscript_card_${codex.id}")
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .width(96.dp)
                    .height(132.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF1F1810))
            ) {
                BundledOfflineAssetImage(
                    imageUriOrPath = previewImageUrl,
                    fallbackDrawableRes = codex.coverDrawableRes,
                    contentDescription = if (isEs) codex.titleEs else codex.titleEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    color = Color(0xCC120F0A),
                    shape = RoundedCornerShape(topEnd = 8.dp),
                    modifier = Modifier.align(Alignment.BottomStart)
                ) {
                    Text(
                        text = if (isEs) "${bundledFolios.size} offline" else "${bundledFolios.size} offline",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFE7A8),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = if (isEs) codex.titleEs else codex.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isEs) codex.dateAndOriginEs else codex.dateAndOriginEn,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isEs) codex.calligraphyStyleEs else codex.calligraphyStyleEn,
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = if (isEs) codex.summaryEs else codex.summaryEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (isEs) "Archivo: ${codex.libraryEs}" else "Preserved at: ${codex.libraryEn}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                FilledTonalButton(
                    onClick = onOpenReader,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("open_manuscript_reader_${codex.id}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "Abrir y Pasar Páginas Originales"
                        else "Open & Scroll Original Pages"
                    )
                }
            }
        }
    }
}

/**
 * Full-Screen Interactive Page-by-Page Manuscript Folio Reader:
 * - Swipe smoothly through real scanned pages via HorizontalPager
 * - Tap any thumbnail in the bottom filmstrip to jump directly to a folio
 * - Pinch-to-zoom (1x–5x) + zoom buttons to admire gold leaf and calligraphy up close
 * - Load more original archive pages (+30) on demand
 */
@Composable
private fun ManuscriptFolioReaderDialog(
    codex: HistoricalManuscriptCodex,
    isEs: Boolean,
    speakingId: String?,
    onDismiss: () -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val bundledOfflineFolios = remember(codex.id) {
        com.example.data.offline.OfflineBundledArtResolver.bundledFoliosForCodex(context, codex)
    }
    var pages by remember(codex.id) { mutableStateOf(bundledOfflineFolios) }
    var nextContinueToken by remember(codex.id) { mutableStateOf<String?>(null) }
    var hasMoreArchivePages by remember(codex.id) { mutableStateOf(codex.commonsCategory.isNotBlank()) }
    var isLoadingArchive by remember(codex.id) { mutableStateOf(false) }

    // Default strictly to the 100% verified offline real scanned manuscript folio pages
    // so every page turn displays a genuine distinct historic page without network rate-limiting.
    // Users can tap "+30 Online Pages" in the filmstrip whenever they want extra archive scans.
    var showFullHistory by remember(codex.id) { mutableStateOf(false) }
    val codexDossier = remember(codex.id) {
        com.example.data.offline.OfflineDeepMuseumAndManuscriptNotes.manuscriptDossierFor(codex)
    }

    val pagerState = rememberPagerState(pageCount = { pages.size.coerceAtLeast(1) })
    val currentPage = pages.getOrNull(pagerState.currentPage)
    var zoomScale by remember(pagerState.currentPage) { mutableFloatStateOf(1f) }
    var panOffset by remember(pagerState.currentPage) { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            color = Color(0xFF14100B),
            modifier = Modifier
                .fillMaxSize()
                .testTag("manuscript_folio_reader_dialog")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Codex Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF1F1810))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar lector" else "Close reader",
                            tint = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) codex.titleEs else codex.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFE7AE),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isEs) {
                                "Folio ${pagerState.currentPage + 1} de ${pages.size} • ${(zoomScale * 100).toInt()}%"
                            } else {
                                "Page ${pagerState.currentPage + 1} of ${pages.size} • ${(zoomScale * 100).toInt()}%"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFD6C7AE)
                        )
                    }
                    IconButton(
                        onClick = {
                            zoomScale = (zoomScale - 0.5f).coerceAtLeast(1f)
                            if (zoomScale == 1f) panOffset = Offset.Zero
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ZoomOut,
                            contentDescription = if (isEs) "Alejar página" else "Zoom out page",
                            tint = Color.White
                        )
                    }
                    IconButton(
                        onClick = { zoomScale = (zoomScale + 0.65f).coerceAtMost(5f) }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ZoomIn,
                            contentDescription = if (isEs) "Acercar caligrafía" else "Zoom in calligraphy",
                            tint = Color.White
                        )
                    }
                }

                // Swipeable HorizontalPager of Actual Scanned Manuscript Pages
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    HorizontalPager(
                        state = pagerState,
                        userScrollEnabled = zoomScale <= 1.05f,
                        modifier = Modifier.fillMaxSize()
                    ) { pageIdx ->
                        val folio = pages.getOrNull(pageIdx)
                        if (folio != null) {
                            val fallbackRes = folio.fallbackDrawableRes ?: codex.coverDrawableRes
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clipToBounds()
                                    .pointerInput(folio.id) {
                                        detectTransformGestures { _, pan, zoom, _ ->
                                            val updated = (zoomScale * zoom).coerceIn(1f, 5f)
                                            zoomScale = updated
                                            panOffset = if (updated > 1f) {
                                                Offset(
                                                    (panOffset.x + pan.x).coerceIn(-750f, 750f),
                                                    (panOffset.y + pan.y).coerceIn(-750f, 750f)
                                                )
                                            } else {
                                                Offset.Zero
                                            }
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                BundledOfflineAssetImage(
                                    imageUriOrPath = folio.imageUrl,
                                    fallbackDrawableRes = fallbackRes,
                                    contentDescription = folio.folioTitle,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(6.dp)
                                        .graphicsLayer(
                                            scaleX = if (pageIdx == pagerState.currentPage) zoomScale else 1f,
                                            scaleY = if (pageIdx == pagerState.currentPage) zoomScale else 1f,
                                            translationX = if (pageIdx == pagerState.currentPage) panOffset.x else 0f,
                                            translationY = if (pageIdx == pagerState.currentPage) panOffset.y else 0f
                                        )
                                )
                            }
                        }
                    }

                    // Page Turn Arrow Buttons
                    if (pagerState.currentPage > 0) {
                        Surface(
                            color = Color(0xAA1F1810),
                            shape = CircleShape,
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(start = 8.dp)
                        ) {
                            IconButton(
                                onClick = {
                                    scope.launch {
                                        zoomScale = 1f
                                        panOffset = Offset.Zero
                                        pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                    }
                                },
                                modifier = Modifier.testTag("manuscript_prev_page_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = if (isEs) "Página anterior" else "Previous page",
                                    tint = Color(0xFFFFE7AE)
                                )
                            }
                        }
                    }

                    if (pagerState.currentPage < pages.lastIndex) {
                        Surface(
                            color = Color(0xAA1F1810),
                            shape = CircleShape,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .padding(end = 8.dp)
                        ) {
                            IconButton(
                                onClick = {
                                    scope.launch {
                                        zoomScale = 1f
                                        panOffset = Offset.Zero
                                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                    }
                                },
                                modifier = Modifier.testTag("manuscript_next_page_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = if (isEs) "Página siguiente" else "Next page",
                                    tint = Color(0xFFFFE7AE)
                                )
                            }
                        }
                    }

                    if (isLoadingArchive) {
                        Surface(
                            color = Color(0xCC1F1810),
                            shape = RoundedCornerShape(999.dp),
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .padding(top = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(14.dp),
                                    strokeWidth = 2.dp,
                                    color = Color(0xFFFFE29A)
                                )
                                Text(
                                    text = if (isEs) "Descargando folios originales..." else "Loading original digitized pages...",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE7AE)
                                )
                            }
                        }
                    }
                }

                // Bottom Filmstrip Thumbnail Scrubber + Folio Notes
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Thumbnail Scrubber Strip
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            contentPadding = PaddingValues(vertical = 2.dp)
                        ) {
                            itemsIndexed(pages, key = { idx, p -> "${p.id}_$idx" }) { idx, folio ->
                                val selected = idx == pagerState.currentPage
                                Box(
                                    modifier = Modifier
                                        .width(48.dp)
                                        .height(62.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFF1F1810))
                                        .clickable {
                                            scope.launch {
                                                zoomScale = 1f
                                                panOffset = Offset.Zero
                                                pagerState.animateScrollToPage(idx)
                                            }
                                        }
                                ) {
                                    BundledOfflineAssetImage(
                                        imageUriOrPath = folio.imageUrl,
                                        fallbackDrawableRes = folio.fallbackDrawableRes ?: codex.coverDrawableRes,
                                        contentDescription = folio.folioTitle,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    if (selected) {
                                        Surface(
                                            color = Color.Transparent,
                                            border = BorderStroke(2.5.dp, MaterialTheme.colorScheme.primary),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.fillMaxSize()
                                        ) {}
                                    }
                                    Surface(
                                        color = Color(0xB3000000),
                                        shape = RoundedCornerShape(topEnd = 6.dp),
                                        modifier = Modifier.align(Alignment.BottomStart)
                                    ) {
                                        Text(
                                            text = "${idx + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                        )
                                    }
                                }
                            }
                            if (hasMoreArchivePages && codex.commonsCategory.isNotBlank()) {
                                item {
                                    FilledTonalButton(
                                        onClick = {
                                            scope.launch {
                                                if (isLoadingArchive) return@launch
                                                isLoadingArchive = true
                                                val batch = SacredMuseumApiService.fetchManuscriptFolios(
                                                    commonsCategory = codex.commonsCategory,
                                                    manuscriptNameEn = codex.titleEn,
                                                    manuscriptNameEs = codex.titleEs,
                                                    continueToken = nextContinueToken,
                                                    limit = 30
                                                )
                                                if (batch.pages.isNotEmpty()) {
                                                    pages = (pages + batch.pages).distinctBy { it.imageUrl }
                                                }
                                                nextContinueToken = batch.nextContinueToken
                                                hasMoreArchivePages = batch.hasMore
                                                isLoadingArchive = false
                                            }
                                        },
                                        enabled = !isLoadingArchive,
                                        modifier = Modifier
                                            .height(62.dp)
                                            .testTag("manuscript_load_more_pages_button")
                                    ) {
                                        Text(if (isEs) "+30 Folios" else "+30 Pages")
                                    }
                                }
                            }
                        }

                        if (currentPage != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = currentPage.folioTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                androidx.compose.material3.TextButton(
                                    onClick = { showFullHistory = !showFullHistory },
                                    modifier = Modifier.testTag("manuscript_toggle_history_button")
                                ) {
                                    Text(
                                        if (showFullHistory) {
                                            if (isEs) "Ocultar Historia" else "Hide History"
                                        } else {
                                            if (isEs) "Historia Completa" else "Full History"
                                        }
                                    )
                                }
                            }
                            Text(
                                text = if (isEs) currentPage.captionEs else currentPage.captionEn,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = if (showFullHistory) 8 else 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (showFullHistory) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = if (isEs) "Origen Histórico: ${codexDossier.historicalOriginEs}" else "Historical Origin: ${codexDossier.historicalOriginEn}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = if (isEs) "Pergamino y Pigmentos: ${codexDossier.craftAndMaterialsEs}" else "Parchment & Pigments: ${codexDossier.craftAndMaterialsEn}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = if (isEs) "Simbolismo Sagrado: ${codexDossier.sacredSymbolismEs}" else "Sacred Symbolism: ${codexDossier.sacredSymbolismEn}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = if (isEs) "Legado y Archivo: ${codexDossier.provenanceAndLegacyEs}" else "Provenance & Legacy: ${codexDossier.provenanceAndLegacyEn}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val audioId = "manuscript_${codex.id}"
                            val isSpeaking = speakingId == audioId
                            FilledTonalButton(
                                onClick = {
                                    val text = if (isEs) {
                                        "${codex.titleEs}. ${codex.dateAndOriginEs}. ${codexDossier.historicalOriginEs} ${codexDossier.craftAndMaterialsEs} ${codexDossier.sacredSymbolismEs} ${currentPage?.captionEs.orEmpty()}"
                                    } else {
                                        "${codex.titleEn}. ${codex.dateAndOriginEn}. ${codexDossier.historicalOriginEn} ${codexDossier.craftAndMaterialsEn} ${codexDossier.sacredSymbolismEn} ${currentPage?.captionEn.orEmpty()}"
                                    }
                                    onSpeak(audioId, text, VoiceProfile.Narrator)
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
                                        "Estoy leyendo las páginas originales del manuscrito '${codex.titleEs}' (${currentPage?.folioTitle.orEmpty()}). ¿Podrían compartir la historia sagrada y el amor con que se copiaban estas Escrituras?"
                                    } else {
                                        "I am scrolling through original pages of '${codex.titleEn}' (${currentPage?.folioTitle.orEmpty()}). Could you share the sacred history and devotion behind copying these Scriptures?"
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
                            OutlinedButton(
                                onClick = {
                                    try {
                                        val url = codex.officialArchiveUrl.ifBlank {
                                            currentPage?.sourcePageUrl ?: "https://digi.vatlib.it/"
                                        }
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                    } catch (_: Throwable) {
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = if (isEs) "Abrir archivo oficial" else "Open official archive",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
