package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.model.BookmarkType
import com.example.data.museum.LiveMuseumArtwork
import com.example.data.museum.MuseumArtCategory
import com.example.data.museum.SacredMuseumApiService
import com.example.data.offline.OfflineSacredMuseumAndManuscriptsData
import com.example.media.VoiceProfile
import kotlinx.coroutines.launch

/**
 * Grand Sacred Art Museum & Relics Gallery — blends curated offline-ready masterworks
 * (Relics & Reliquaries, Statues & Sculptures, Sacred Paintings, Icons & Stained Glass,
 * Cathedrals & Altars) with live paginated open-access museum archives (Wikimedia Commons &
 * Art Institute of Chicago IIIF) giving access to thousands of real public-domain artworks.
 */
@Composable
fun SacredArtMuseumSection(
    isEs: Boolean,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var showAmuletsTab by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf(MuseumArtCategory.ALL) }
    var searchInput by remember { mutableStateOf("") }
    var activeSearchQuery by remember { mutableStateOf("") }

    var liveItems by remember { mutableStateOf<List<LiveMuseumArtwork>>(emptyList()) }
    var isLoadingLive by remember { mutableStateOf(false) }
    var liveError by remember { mutableStateOf<String?>(null) }
    var nextPageIndex by remember { mutableIntStateOf(1) }
    var nextCommonsToken by remember { mutableStateOf<String?>(null) }
    var hasMoreLive by remember { mutableStateOf(true) }
    var totalEstimate by remember { mutableIntStateOf(0) }

    var zoomedArtwork by remember { mutableStateOf<LiveMuseumArtwork?>(null) }

    val allOfflineMasterworks = remember(isEs) {
        com.example.data.offline.OfflineGrandMuseumCatalog.buildAllOfflineArtworks(context, isEs)
    }

    val curatedOffline = remember(allOfflineMasterworks, selectedCategory, activeSearchQuery) {
        com.example.data.offline.OfflineGrandMuseumCatalog.filterArtworks(
            allOffline = allOfflineMasterworks,
            category = selectedCategory,
            query = activeSearchQuery
        )
    }

    var visibleOfflineLimit by remember(selectedCategory, activeSearchQuery) { mutableIntStateOf(40) }

    fun loadMuseumBatch(reset: Boolean) {
        scope.launch {
            if (isLoadingLive) return@launch
            isLoadingLive = true
            liveError = null
            val pageToLoad = if (reset) 1 else nextPageIndex
            val tokenToUse = if (reset) null else nextCommonsToken
            if (reset) {
                liveItems = emptyList()
                nextPageIndex = 1
                nextCommonsToken = null
            }

            val result = SacredMuseumApiService.fetchLiveMuseumGallery(
                category = selectedCategory,
                searchQuery = activeSearchQuery,
                pageIndex = pageToLoad,
                commonsContinueToken = tokenToUse
            )
            liveItems = if (reset) {
                result.items
            } else {
                (liveItems + result.items).distinctBy { it.imageUrl }
            }
            nextPageIndex = pageToLoad + 1
            nextCommonsToken = result.nextPageToken
            hasMoreLive = result.hasMore
            if (result.totalAvailableEstimate > 0) {
                totalEstimate = result.totalAvailableEstimate
            }
            liveError = result.errorMessage
            isLoadingLive = false
        }
    }

    // Automatically load thousands of live Wikimedia Commons & Art Institute of Chicago artworks
    // whenever online while keeping all 800+ bundled offline artworks instantly visible!
    LaunchedEffect(selectedCategory, activeSearchQuery) {
        liveItems = emptyList()
        nextPageIndex = 1
        nextCommonsToken = null
        hasMoreLive = true
        liveError = null
        loadMuseumBatch(reset = true)
    }

    val visibleOfflineSlice = remember(curatedOffline, visibleOfflineLimit) {
        curatedOffline.take(visibleOfflineLimit)
    }
    val allDisplayedArtworks = remember(visibleOfflineSlice, liveItems) {
        (visibleOfflineSlice + liveItems).distinctBy { it.imageUrl.ifBlank { it.id } }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sacred_art_museum_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Grand Museum & Devotional Galleries Hero Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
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
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Museum,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Gran Museo de Arte Sagrado, Galerías y Reliquias" else "Grand Sacred Art Museum, Galleries & Relics",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                val countLabel = if (totalEstimate > 100) "${totalEstimate}+ obras públicas en vivo" else "Miles de obras y reliquias públicas"
                                "${allOfflineMasterworks.size} obras 100% offline + $countLabel"
                            } else {
                                val countLabel = if (totalEstimate > 100) "${totalEstimate}+ live open-access works" else "Thousands of open-access works & relics"
                                "${allOfflineMasterworks.size} instant offline works + $countLabel"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "Desliza las pestañas de izquierda a derecha: Santa Madre María, Jesucristo, Dios Nuestro Padre, El Espíritu Santo, Los Santos, Tierra y Creación, Reliquias, Estatuas, Pinturas, Íconos y Catedrales. Toca cualquier obra para verla en pantalla completa HD con lupa, historia completa y enlaces."
                    } else {
                        "Swipe tabs left & right: Holy Mother Mary, Jesus Christ, Our Father, The Holy Spirit, The Saints, Earth & Creation, Relics, Statues, Paintings, Icons & Cathedrals. Tap any artwork for fullscreen HD pinch-to-zoom, full history & museum links."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Top-level Museum Wing Switcher: Grand Gallery vs Sacred Amulets & Blessed Holy Items (36)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = !showAmuletsTab,
                    onClick = { showAmuletsTab = false },
                    label = {
                        Text(
                            if (isEs) "Gran Galería (${allOfflineMasterworks.size}+ obras)"
                            else "Grand Gallery (${allOfflineMasterworks.size}+ works)"
                        )
                    },
                    modifier = Modifier.testTag("museum_wing_gallery")
                )
            }
            item {
                FilterChip(
                    selected = showAmuletsTab,
                    onClick = { showAmuletsTab = true },
                    label = {
                        Text(
                            if (isEs) "Amuletos Sagrados y Artículos Benditos (36)"
                            else "Sacred Amulets & Blessed Holy Items (36)"
                        )
                    },
                    leadingIcon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("museum_wing_sacred_amulets")
                )
            }
        }

        if (showAmuletsTab) {
            SacredAmuletsMuseumTab(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            return
        }

        // Museum Search Bar (searches 800+ offline + thousands of live archive artworks!)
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
                        if (isEs) "Buscar María, Jesús, reliquias, estatuas, San Miguel..."
                        else "Search Mary, Jesus, relics, statues, Pietà, Angels..."
                    )
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchInput.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                searchInput = ""
                                activeSearchQuery = ""
                            }
                        ) {
                            Icon(
                                Icons.Rounded.Close,
                                contentDescription = if (isEs) "Limpiar búsqueda" else "Clear search"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("museum_search_input")
            )
            FilledTonalButton(
                onClick = { activeSearchQuery = searchInput.trim() },
                modifier = Modifier
                    .height(52.dp)
                    .testTag("museum_search_go_button")
            ) {
                Text(if (isEs) "Buscar" else "Search")
            }
        }

        // Unified Horizontally Scrollable Gallery & Museum Tabs (Mary, Jesus, Father, Spirit, Saints, Earth, Relics, Statues, Paintings, Icons, Cathedrals)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp),
            modifier = Modifier.testTag("museum_category_tabs_row")
        ) {
            items(MuseumArtCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("museum_cat_${cat.name.lowercase()}")
                )
            }
        }

        // Quick Popular Search Chips
        val quickQueries = remember(isEs) {
            if (isEs) {
                listOf("Guadalupe", "Reliquary", "Statue Virgin Mary", "Jesus", "Holy Spirit", "Archangel Michael", "Saint Francis", "Pieta", "Stained Glass", "Shroud")
            } else {
                listOf("Guadalupe", "Reliquary", "Statue Virgin Mary", "Jesus", "Holy Spirit", "Archangel Michael", "Saint Francis", "Pieta", "Stained Glass", "Shroud")
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(quickQueries) { q ->
                Surface(
                    color = if (activeSearchQuery.equals(q, ignoreCase = true)) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                    },
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.clickable {
                        searchInput = q
                        activeSearchQuery = q
                    }
                ) {
                    Text(
                        text = q,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Status & Live Count Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isEs) {
                    "Mostrando ${allDisplayedArtworks.size} de ${curatedOffline.size} offline + ${liveItems.size} archivo vivo"
                } else {
                    "Showing ${allDisplayedArtworks.size} (${curatedOffline.size} offline ready + ${liveItems.size} live archive)"
                },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (isLoadingLive) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                    Text(
                        text = if (isEs) "Cargando..." else "Loading...",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        if (liveError != null && liveItems.isEmpty()) {
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CloudDone,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isEs) {
                            "Modo sin conexión: las ${curatedOffline.size} obras de esta categoría están listas offline. Conéctate para explorar miles de piezas adicionales."
                        } else {
                            "Offline mode: all ${curatedOffline.size} artworks in this gallery are ready offline. Connect online anytime to browse thousands more."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { loadMuseumBatch(reset = true) }) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = if (isEs) "Reintentar" else "Retry"
                        )
                    }
                }
            }
        }

        // Responsive 2-column Museum Gallery Grid (implemented with chunked Rows inside Treasury's LazyColumn)
        allDisplayedArtworks.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { artwork ->
                    MuseumArtworkCard(
                        artwork = artwork,
                        isEs = isEs,
                        isSaved = savedKeys.contains("${BookmarkType.DEVOTIONAL.name}:${artwork.id}"),
                        onClick = { zoomedArtwork = artwork },
                        onToggleBookmark = {
                            onToggleBookmark(
                                artwork.id,
                                BookmarkType.DEVOTIONAL,
                                artwork.title,
                                artwork.artistAndDate
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // Show More Offline Artworks button (fast progressive rendering through all 800+ bundled offline works)
        if (visibleOfflineLimit < curatedOffline.size) {
            FilledTonalButton(
                onClick = { visibleOfflineLimit += 60 },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("museum_show_more_offline_button")
            ) {
                Icon(Icons.Rounded.Museum, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                val remaining = curatedOffline.size - visibleOfflineLimit
                Text(
                    if (isEs) "Ver Más Obras Offline (+${remaining.coerceAtMost(60)} de $remaining restantes)"
                    else "Show More Offline Artworks (+${remaining.coerceAtMost(60)} of $remaining remaining)"
                )
            }
        }

        // Load More Live Archive Artworks (thousands of real Wikimedia Commons & Chicago IIIF pieces!)
        if (hasMoreLive || liveItems.isEmpty()) {
            Button(
                onClick = { loadMuseumBatch(reset = false) },
                enabled = !isLoadingLive,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("museum_load_more_button")
            ) {
                if (isLoadingLive) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(if (isEs) "Cargando más tesoros del museo..." else "Loading more museum treasures...")
                } else {
                    Icon(
                        imageVector = Icons.Rounded.Explore,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (isEs) "Cargar Más Obras, Reliquias y Estatuas en Vivo (+40)"
                        else "Load More Live Museum Artworks, Relics & Statues (+40)"
                    )
                }
            }
        }
    }

    // Full-Screen HD Pinch-to-Zoom Museum Lightbox
    zoomedArtwork?.let { selected ->
        MuseumLightboxDialog(
            artwork = selected,
            isEs = isEs,
            isSaved = savedKeys.contains("${BookmarkType.DEVOTIONAL.name}:${selected.id}"),
            isSpeaking = speakingId == "museum_${selected.id}",
            onDismiss = { zoomedArtwork = null },
            onSpeak = {
                val dossier = com.example.data.offline.OfflineDeepMuseumAndManuscriptNotes.museumDossierFor(selected)
                val narration = if (isEs) {
                    "${selected.title}. ${selected.artistAndDate}. ${selected.institution}. ${dossier.historicalOriginEs} ${dossier.craftAndMaterialsEs} ${dossier.sacredSymbolismEs}"
                } else {
                    "${selected.title}. ${selected.artistAndDate}. ${selected.institution}. ${dossier.historicalOriginEn} ${dossier.craftAndMaterialsEn} ${dossier.sacredSymbolismEn}"
                }
                onSpeak("museum_${selected.id}", narration, VoiceProfile.Narrator)
            },
            onToggleBookmark = {
                onToggleBookmark(
                    selected.id,
                    BookmarkType.DEVOTIONAL,
                    selected.title,
                    selected.artistAndDate
                )
            },
            onAskCompanion = {
                zoomedArtwork = null
                val prompt = if (isEs) {
                    "Estaba contemplando la obra sagrada '${selected.title}' (${selected.artistAndDate}). ¿Podrían compartir una reflexión espiritual sobre su belleza y significado?"
                } else {
                    "I was admiring the sacred artwork '${selected.title}' (${selected.artistAndDate}). Could you share a spiritual reflection on its beauty and meaning?"
                }
                onAskCompanion(prompt)
            },
            onOpenSource = {
                try {
                    context.startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(selected.sourcePageUrl))
                    )
                } catch (_: Throwable) {
                }
            }
        )
    }
}

@Composable
private fun MuseumArtworkCard(
    artwork: LiveMuseumArtwork,
    isEs: Boolean,
    isSaved: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val fallbackRes = artwork.fallbackDrawableRes ?: when (artwork.category) {
        MuseumArtCategory.RELICS -> R.drawable.img_classical_holy_mass_1798052168275
        MuseumArtCategory.STATUES -> R.drawable.img_classical_lourdes_grotto_1798052167724
        else -> R.drawable.img_sacred_hearth_1798035481162
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag("museum_card_${artwork.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
                    .background(Color(0xFF1A1612))
            ) {
                val resolvedUri = remember(artwork.id, artwork.imageUrl) {
                    com.example.data.offline.OfflineBundledArtResolver.museumAssetUri(context, artwork.id)
                        ?: artwork.imageUrl
                }
                BundledOfflineAssetImage(
                    imageUriOrPath = resolvedUri,
                    fallbackDrawableRes = fallbackRes,
                    contentDescription = artwork.title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0x99000000))
                            )
                        )
                )
                Surface(
                    color = Color(0xB3120F0A),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp)
                ) {
                    Text(
                        text = if (isEs) artwork.category.labelEs else artwork.category.labelEn,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFE7A8),
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isEs) "Guardar obra" else "Save artwork",
                        tint = if (isSaved) Color(0xFFFFD86B) else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = artwork.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = artwork.artistAndDate,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = artwork.institution,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun MuseumLightboxDialog(
    artwork: LiveMuseumArtwork,
    isEs: Boolean,
    isSaved: Boolean,
    isSpeaking: Boolean,
    onDismiss: () -> Unit,
    onSpeak: () -> Unit,
    onToggleBookmark: () -> Unit,
    onAskCompanion: () -> Unit,
    onOpenSource: () -> Unit
) {
    val context = LocalContext.current
    val fallbackRes = artwork.fallbackDrawableRes ?: R.drawable.img_classical_holy_mass_1798052168275
    var scale by remember(artwork.id) { mutableFloatStateOf(1f) }
    var offset by remember(artwork.id) { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            color = Color(0xFF100E0C),
            modifier = Modifier
                .fillMaxSize()
                .testTag("museum_lightbox_dialog")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar visor" else "Close viewer",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = "${(scale * 100).toInt()}% HD",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFFFFE4A0)
                    )
                    Row {
                        IconButton(
                            onClick = {
                                scale = (scale - 0.5f).coerceAtLeast(1f)
                                if (scale == 1f) offset = Offset.Zero
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomOut,
                                contentDescription = if (isEs) "Alejar" else "Zoom out",
                                tint = Color.White
                            )
                        }
                        IconButton(
                            onClick = { scale = (scale + 0.6f).coerceAtMost(5f) }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomIn,
                                contentDescription = if (isEs) "Acercar" else "Zoom in",
                                tint = Color.White
                            )
                        }
                        IconButton(onClick = onToggleBookmark) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isEs) "Guardar" else "Bookmark",
                                tint = if (isSaved) Color(0xFFFFD86B) else Color.White
                            )
                        }
                    }
                }

                // Pinch-to-Zoom HD Canvas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clipToBounds()
                        .pointerInput(artwork.id) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val newScale = (scale * zoom).coerceIn(1f, 5f)
                                scale = newScale
                                offset = if (newScale > 1f) {
                                    Offset(
                                        (offset.x + pan.x).coerceIn(-600f, 600f),
                                        (offset.y + pan.y).coerceIn(-600f, 600f)
                                    )
                                } else {
                                    Offset.Zero
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    val resolvedUri = remember(artwork.id, artwork.imageUrl) {
                        com.example.data.offline.OfflineBundledArtResolver.museumAssetUri(context, artwork.id)
                            ?: artwork.imageUrl
                    }
                    BundledOfflineAssetImage(
                        imageUriOrPath = resolvedUri,
                        fallbackDrawableRes = fallbackRes,
                        contentDescription = artwork.title,
                        contentScale = ContentScale.Fit,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = artwork.title,
                        fullscreenSubtitle = artwork.artistAndDate,
                        showFullscreenBadge = true,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            )
                    )
                }

                // Curator Plaque & Deep Offline Art-History Dossier
                val dossier = remember(artwork.id) {
                    com.example.data.offline.OfflineDeepMuseumAndManuscriptNotes.museumDossierFor(artwork)
                }
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = artwork.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${artwork.artistAndDate} • ${artwork.institution}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) dossier.historicalOriginEs else dossier.historicalOriginEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(
                                    text = if (isEs) "Técnica y Materiales" else "Technique & Craftsmanship",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) dossier.craftAndMaterialsEs else dossier.craftAndMaterialsEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) "Iconografía y Significado Sagrado" else "Iconography & Sacred Meaning",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) dossier.sacredSymbolismEs else dossier.sacredSymbolismEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) dossier.provenanceAndLegacyEs else dossier.provenanceAndLegacyEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilledTonalButton(
                                onClick = onSpeak,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                            }
                            FilledTonalButton(
                                onClick = onAskCompanion,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Reflexionar" else "Reflect")
                            }
                        }
                        OutlinedButton(
                            onClick = onOpenSource,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Ver Ficha Oficial del Museo" else "Open Official Museum Archive")
                        }
                    }
                }
            }
        }
    }
}
