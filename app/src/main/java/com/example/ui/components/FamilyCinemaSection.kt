package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.cinema.CinemaFilterCategory
import com.example.data.cinema.FamilyCinemaRepository
import com.example.data.cinema.FamilyCinemaVideo
import com.example.data.cinema.FamilyVideoSource
import kotlinx.coroutines.launch

/**
 * Ad-Free Family Cinema, Kids Cartoons, Concerts & Practical Tutorials Hub (61+ Curated Films
 * + Live Internet Archive & Wikimedia Commons Safe Search + Multi-Source Failover + Fullscreen).
 */
@Composable
fun FamilyCinemaSection(
    isEs: Boolean,
    kidsOnly: Boolean = false,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val curatedVideos = remember(context, kidsOnly) {
        val all = FamilyCinemaRepository.loadCuratedVideos(context)
        if (kidsOnly) all.filter { it.kidsSafe } else all
    }

    var selectedCategory by remember { mutableStateOf(CinemaFilterCategory.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var liveResults by remember { mutableStateOf<List<FamilyCinemaVideo>>(emptyList()) }
    var isSearchingLive by remember { mutableStateOf(false) }
    var activeVideo by remember { mutableStateOf<FamilyCinemaVideo?>(null) }

    val filteredCurated = remember(curatedVideos, selectedCategory, searchQuery) {
        val q = searchQuery.trim()
        curatedVideos.filter { vid ->
            val catOk = FamilyCinemaRepository.matchesFilter(vid, selectedCategory)
            val queryOk = q.isEmpty() ||
                vid.titleEn.contains(q, ignoreCase = true) ||
                vid.titleEs.contains(q, ignoreCase = true) ||
                vid.summaryEn.contains(q, ignoreCase = true) ||
                vid.summaryEs.contains(q, ignoreCase = true) ||
                vid.sectionTags.any { it.contains(q, ignoreCase = true) }
            catOk && queryOk
        }
    }

    val displayedVideos = remember(filteredCurated, liveResults) {
        (filteredCurated + liveResults).distinctBy { it.id }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("family_cinema_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Hero Header
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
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
                                imageVector = Icons.Rounded.Movie,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Cine Familiar Sin Anuncios, Caricaturas y Tutoriales" else "Ad-Free Family Cinema, Kids Cartoons & Tutorials",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "${curatedVideos.size} películas/videos seleccionados • Multi-fuente (Archive.org, Wikimedia y YouTube-NoCookie)"
                            } else {
                                "${curatedVideos.size} curated ad-free films • Multi-source mirrors (Archive.org, Wikimedia & YouTube-NoCookie)"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = if (isEs) {
                        "100% libre de anuncios con guías familiares, conexiones bíblicas, cambio de fuente espejo y pantalla completa en vertical u horizontal."
                    } else {
                        "100% ad-free with bilingual family viewing guides, story connections, alternate mirror failover, and Portrait/Landscape Fullscreen."
                    },
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // Category Filter Row
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
            items(CinemaFilterCategory.entries) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                    modifier = Modifier.testTag("cinema_filter_${cat.name.lowercase()}")
                )
            }
        }

        // Search + Live Archive.org / Wikimedia Safe Search
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(if (isEs) "Buscar caricaturas, santos, guitarra, huertos..." else "Search cartoons, saints, guitar, permaculture...")
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .testTag("cinema_search_input")
            )
            FilledTonalButton(
                onClick = {
                    if (searchQuery.trim().length >= 2) {
                        scope.launch {
                            isSearchingLive = true
                            liveResults = FamilyCinemaRepository.searchSafeLiveVideos(searchQuery, kidsOnly)
                            isSearchingLive = false
                        }
                    }
                },
                enabled = !isSearchingLive && searchQuery.trim().length >= 2,
                modifier = Modifier.testTag("cinema_live_search_btn")
            ) {
                if (isSearchingLive) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                } else {
                    Icon(Icons.Rounded.LiveTv, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Archive" else "Live")
                }
            }
        }

        // Video Cards List
        displayedVideos.forEach { video ->
            FamilyCinemaVideoCard(
                video = video,
                isEs = isEs,
                onWatch = { activeVideo = video }
            )
        }
    }

    activeVideo?.let { video ->
        FamilyCinemaFullscreenPlayerDialog(
            video = video,
            isEs = isEs,
            onDismiss = { activeVideo = null }
        )
    }
}

/**
 * Compact embeddable Contextual Video Rail for Stories, Music, Homeschool, Saints, Rosary & Earth/Home sections.
 */
@Composable
fun ContextualVideoRail(
    sectionTag: String,
    titleEn: String,
    titleEs: String,
    isEs: Boolean,
    kidsOnly: Boolean = false,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val videos = remember(context, sectionTag, kidsOnly) {
        FamilyCinemaRepository.videosForSection(context, sectionTag, kidsOnly = kidsOnly, maxItems = 8)
    }
    if (videos.isEmpty()) return

    var activeVideo by remember { mutableStateOf<FamilyCinemaVideo?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("contextual_video_rail_$sectionTag"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Movie,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = if (isEs) titleEs else titleEn,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = if (isEs) "${videos.size} sin anuncios" else "${videos.size} ad-free",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
            items(videos, key = { it.id }) { vid ->
                Card(
                    onClick = { activeVideo = vid },
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    modifier = Modifier
                        .width(220.dp)
                        .testTag("video_rail_card_${vid.id}")
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(112.dp)
                                .background(Color(0xFF131B2E)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (vid.thumbnailUrl.isNotBlank()) {
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(vid.thumbnailUrl)
                                        .crossfade(true)
                                        .build(),
                                    placeholder = painterResource(R.drawable.img_classical_good_shepherd_1798037955611),
                                    error = painterResource(R.drawable.img_classical_good_shepherd_1798037955611),
                                    contentDescription = vid.displayTitle(isEs),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = Color(0xCC0F172A),
                                contentColor = Color.White,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayArrow,
                                        contentDescription = if (isEs) "Reproducir" else "Play",
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xCC0F172A),
                                contentColor = Color(0xFFFFE599),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(6.dp)
                            ) {
                                Text(
                                    text = vid.duration,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = vid.displayTitle(isEs),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${vid.sourceName} • ${vid.ageRating}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }

    activeVideo?.let { video ->
        FamilyCinemaFullscreenPlayerDialog(
            video = video,
            isEs = isEs,
            onDismiss = { activeVideo = null }
        )
    }
}

@Composable
private fun FamilyCinemaVideoCard(
    video: FamilyCinemaVideo,
    isEs: Boolean,
    onWatch: () -> Unit
) {
    val context = LocalContext.current
    Card(
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cinema_card_${video.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 112.dp, height = 76.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF131B2E))
                        .clickable(onClick = onWatch),
                    contentAlignment = Alignment.Center
                ) {
                    if (video.thumbnailUrl.isNotBlank()) {
                        AsyncImage(
                            model = ImageRequest.Builder(context)
                                .data(video.thumbnailUrl)
                                .crossfade(true)
                                .build(),
                            placeholder = painterResource(R.drawable.img_classical_good_shepherd_1798037955611),
                            error = painterResource(R.drawable.img_classical_good_shepherd_1798037955611),
                            contentDescription = video.displayTitle(isEs),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color(0xCC0F172A),
                        contentColor = Color.White,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(22.dp))
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = video.displayTitle(isEs),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${video.sourceName} • ${video.duration} • ${video.ageRating}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = video.displaySummary(isEs),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (video.displayStoryConnection(isEs).isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = video.displayStoryConnection(isEs),
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onWatch,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("cinema_watch_btn_${video.id}")
                ) {
                    Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Ver en Pantalla Completa" else "Watch Fullscreen")
                }
                val allSources = video.allPlayableSources()
                val mirrorCount = allSources.size
                if (mirrorCount > 1) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                    ) {
                        Text(
                            text = if (isEs) "$mirrorCount fuentes" else "$mirrorCount mirrors",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                        )
                    }
                }
            }
            val mirrorSources = video.allPlayableSources()
            if (mirrorSources.isNotEmpty()) {
                val cardCtx = LocalContext.current
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(mirrorSources.size) { idx ->
                        val src = mirrorSources[idx]
                        AssistChip(
                            onClick = {
                                runCatching {
                                    cardCtx.startActivity(
                                        Intent(Intent.ACTION_VIEW, Uri.parse(src.url))
                                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    )
                                }
                            },
                            label = {
                                Text(
                                    text = if (idx == 0) {
                                        if (isEs) "Fuente 1: ${src.label}" else "Source 1: ${src.label}"
                                    } else {
                                        if (isEs) "Respaldo ${idx + 1}: ${src.label}" else "Mirror ${idx + 1}: ${src.label}"
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            modifier = Modifier.testTag("cinema_card_mirror_${video.id}_$idx")
                        )
                    }
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun FamilyCinemaFullscreenPlayerDialog(
    video: FamilyCinemaVideo,
    isEs: Boolean,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val sources = remember(video.id) { video.allPlayableSources() }
    var activeSourceIndex by remember(video.id) { mutableIntStateOf(0) }
    val currentSource: FamilyVideoSource? = sources.getOrNull(activeSourceIndex)

    UniversalFullscreenStageDialog(
        title = video.displayTitle(isEs),
        subtitle = "${currentSource?.label ?: video.sourceName} • ${video.duration} • ${video.ageRating}",
        isEs = isEs,
        darkBackdrop = true,
        onDismiss = onDismiss,
        testTagPrefix = "cinema_fullscreen",
        topActions = {
            if (sources.size > 1) {
                FilledTonalButton(
                    onClick = { activeSourceIndex = (activeSourceIndex + 1) % sources.size },
                    modifier = Modifier.testTag("cinema_switch_mirror_btn")
                ) {
                    Icon(Icons.Rounded.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("${activeSourceIndex + 1}/${sources.size}")
                }
            }
        }
    ) { isLandscape, _ ->
        val playerBlock: @Composable (Modifier) -> Unit = { boxMod ->
            Box(
                modifier = boxMod
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                val playUrl = currentSource?.url.orEmpty()
                if (playUrl.isNotBlank()) {
                    val htmlWrapper = remember(playUrl) {
                        val safe = playUrl.replace("\"", "%22")
                        val lower = playUrl.lowercase()
                        if (lower.endsWith(".mp4") || lower.endsWith(".webm") || lower.endsWith(".ogv")) {
                            """
                            <!doctype html><html><body style="margin:0;background:#000;display:flex;align-items:center;justify-content:center;height:100vh;">
                            <video controls autoplay playsinline style="width:100%;height:100%;max-height:100vh;background:#000;" src="$safe"></video>
                            </body></html>
                            """.trimIndent()
                        } else {
                            """
                            <!doctype html><html><body style="margin:0;background:#000;height:100vh;overflow:hidden;">
                            <iframe src="$safe" style="border:0;width:100%;height:100%;" allow="autoplay; fullscreen; picture-in-picture" allowfullscreen referrerpolicy="strict-origin-when-cross-origin"></iframe>
                            </body></html>
                            """.trimIndent()
                        }
                    }
                    AndroidView(
                        factory = { ctx ->
                            WebView(ctx).apply {
                                setBackgroundColor(android.graphics.Color.BLACK)
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.mediaPlaybackRequiresUserGesture = false
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true
                                settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                                webChromeClient = WebChromeClient()
                                webViewClient = object : WebViewClient() {
                                    override fun shouldOverrideUrlLoading(
                                        view: WebView?,
                                        request: WebResourceRequest?
                                    ): Boolean {
                                        val host = request?.url?.host?.lowercase().orEmpty()
                                        val allowed = host.contains("archive.org") ||
                                            host.contains("wikimedia.org") ||
                                            host.contains("youtube-nocookie.com") ||
                                            host.contains("sacred-light.ai.studio")
                                        return !allowed
                                    }
                                }
                                loadDataWithBaseURL("https://sacred-light.ai.studio/", htmlWrapper, "text/html", "UTF-8", null)
                            }
                        },
                        update = { webView ->
                            if (webView.tag != playUrl) {
                                webView.tag = playUrl
                                webView.loadDataWithBaseURL("https://sacred-light.ai.studio/", htmlWrapper, "text/html", "UTF-8", null)
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = if (isEs) "Sin fuente disponible sin conexión." else "No playable stream available offline.",
                        color = Color.White
                    )
                }
            }
        }

        val infoBlock: @Composable (Modifier) -> Unit = { colMod ->
            Column(
                modifier = colMod
                    .verticalScroll(rememberScrollState())
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (sources.size > 1) {
                    Text(
                        text = if (isEs) "Fuentes Espejo Sin Anuncios:" else "Ad-Free Alternate Mirrors:",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFFFE599),
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(sources.indices.toList()) { idx ->
                            val src = sources[idx]
                            FilterChip(
                                selected = idx == activeSourceIndex,
                                onClick = { activeSourceIndex = idx },
                                label = { Text(src.label, maxLines = 1) }
                            )
                        }
                    }
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFF182238),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isEs) "Guía Familiar y Resumen" else "Family Viewing Guide & Summary",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFFFFE599),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = video.displaySummary(isEs),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF3EBDD)
                        )
                        if (video.displayStoryConnection(isEs).isNotBlank()) {
                            Text(
                                text = video.displayStoryConnection(isEs),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFB8D4FF)
                            )
                        }
                    }
                }
                currentSource?.url?.takeIf { it.startsWith("https://") }?.let { extUrl ->
                    OutlinedButton(
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(extUrl)))
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Abrir fuente directa en navegador" else "Open Direct Source in Browser")
                    }
                }
            }
        }

        if (isLandscape) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                playerBlock(Modifier.weight(0.65f).fillMaxSize())
                infoBlock(Modifier.weight(0.35f).fillMaxSize())
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                playerBlock(Modifier.fillMaxWidth().aspectRatio(16f / 9f))
                infoBlock(Modifier.weight(1f).fillMaxWidth())
            }
        }
    }
}
