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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.network.PublicDomainDownloader
import com.example.data.news.NewsArticle
import com.example.data.news.NewsDesk
import com.example.data.news.NewsHistoryEntry
import com.example.data.news.NewsPerspective
import com.example.data.news.SacredNewsRepository
import com.example.data.news.SacredNewsState
import androidx.compose.ui.graphics.luminance
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.VoiceProfile
import com.example.ui.theme.SectionAtmosphere
import com.example.ui.theme.SectionAtmosphereCrestBanner
import com.example.ui.theme.colorSchemeForAtmosphere
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SacredNewsHubSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var newsState by remember { mutableStateOf(SacredNewsRepository.loadLocalState(context)) }
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Earth/Space, 1 = Faith Perspectives, 2 = Saved on Phone, 3 = History
    var selectedPerspective by remember { mutableStateOf<NewsPerspective?>(null) }
    var readerArticle by remember { mutableStateOf<NewsArticle?>(null) }
    var feedbackBanner by remember { mutableStateOf<String?>(null) }
    var downloadingHistoryId by remember { mutableStateOf<String?>(null) }

    // Daily automatic check on first open if today hasn't been fetched yet
    LaunchedEffect(Unit) {
        if (newsState.lastRefreshDate != SacredNewsRepository.todayKey()) {
            newsState = newsState.copy(isRefreshing = true)
            val updated = SacredNewsRepository.refreshDailyFeeds(context, isEs)
            newsState = updated.copy(isRefreshing = false)
        }
    }

    val savedIds = remember(newsState.savedArticles) {
        newsState.savedArticles.map { it.id }.toSet()
    }

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.25f
    val newsColorScheme = if (activeTab == 0) {
        colorSchemeForAtmosphere(SectionAtmosphere.MAJESTIC_CREATION_EARTH, isDark)
    } else {
        MaterialTheme.colorScheme
    }

    MaterialTheme(colorScheme = newsColorScheme) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.testTag("sacred_news_hub_section")
    ) {
        if (activeTab == 0) {
            SectionAtmosphereCrestBanner(
                atmosphere = SectionAtmosphere.MAJESTIC_CREATION_EARTH,
                isEs = isEs
            )
        }

        // Header & Storage Control Panel
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f)
            ),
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
                            text = if (isEs) "Noticias Diarias • Tierra, Espacio y Fe" else "Daily Revolving News • Earth, Space & Faith",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Fuentes públicas confiables • Caché: ${SacredNewsRepository.formatBytes(newsState.cacheBytes)} • Guardadas: ${newsState.savedArticles.size} • Historial: ${newsState.historyEntries.size}"
                            } else {
                                "Trusted public sources • Cache: ${SacredNewsRepository.formatBytes(newsState.cacheBytes)} • Saved: ${newsState.savedArticles.size} • History: ${newsState.historyEntries.size}"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    if (newsState.isRefreshing) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.5.dp)
                    }
                }

                // Auto-download to cache toggle
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "Descargar automáticamente al caché" else "Auto-download stories to app cache",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = if (isEs) {
                                    "Guarda las noticias diarias para leer offline; borra el caché cuando quieras sin perder favoritos ni historial."
                                } else {
                                    "Caches daily stories for offline reading; clear cache anytime while keeping Saved stories & History."
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = newsState.autoDownloadCache,
                            onCheckedChange = { enabled ->
                                SacredNewsRepository.setAutoDownloadCache(context, enabled)
                                newsState = newsState.copy(autoDownloadCache = enabled)
                            },
                            modifier = Modifier.testTag("news_auto_cache_switch")
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            scope.launch {
                                newsState = newsState.copy(isRefreshing = true)
                                val updated = SacredNewsRepository.refreshDailyFeeds(context, isEs)
                                newsState = updated.copy(isRefreshing = false)
                                feedbackBanner = updated.statusMessage
                            }
                        },
                        enabled = !newsState.isRefreshing,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("news_refresh_daily_button")
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Actualizar Hoy" else "Refresh Daily")
                    }
                    OutlinedButton(
                        onClick = {
                            newsState = SacredNewsRepository.clearArticleCache(context)
                            feedbackBanner = if (isEs) {
                                "Caché limpiado. Tus artículos guardados y tu historial siguen intactos."
                            } else {
                                "Cache cleared! Your Saved articles and History remain safe."
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("news_clear_cache_button")
                    ) {
                        Icon(Icons.Rounded.CleaningServices, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Limpiar Caché" else "Clear Cache")
                    }
                }

                val bannerText = feedbackBanner ?: newsState.statusMessage
                if (!bannerText.isNullOrBlank()) {
                    Text(
                        text = bannerText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // 4 Main News Views: Earth & Space | Faith Perspectives | Saved on Phone | History
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = activeTab == 0,
                    onClick = {
                        activeTab = 0
                        selectedPerspective = null
                    },
                    label = { Text(if (isEs) "Tierra, Ciencia y Espacio" else "Earth, Science & Space") },
                    modifier = Modifier.testTag("news_tab_earth")
                )
            }
            item {
                FilterChip(
                    selected = activeTab == 1,
                    onClick = {
                        activeTab = 1
                        selectedPerspective = null
                    },
                    label = { Text(if (isEs) "Perspectivas de Fe" else "Faith Perspectives") },
                    modifier = Modifier.testTag("news_tab_faith")
                )
            }
            item {
                FilterChip(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    label = {
                        Text(
                            if (isEs) "Guardadas (${newsState.savedArticles.size})"
                            else "Saved (${newsState.savedArticles.size})"
                        )
                    },
                    modifier = Modifier.testTag("news_tab_saved")
                )
            }
            item {
                FilterChip(
                    selected = activeTab == 3,
                    onClick = { activeTab = 3 },
                    label = {
                        Text(
                            if (isEs) "Historial (${newsState.historyEntries.size})"
                            else "History (${newsState.historyEntries.size})"
                        )
                    },
                    modifier = Modifier.testTag("news_tab_history")
                )
            }
        }

        when (activeTab) {
            0, 1 -> {
                val targetDesk = if (activeTab == 0) NewsDesk.EARTH_SCIENCE_SPACE else NewsDesk.RELIGIOUS_PERSPECTIVES
                val deskPerspectives = remember(targetDesk) {
                    NewsPerspective.entries.filter { it.desk == targetDesk }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedPerspective == null,
                            onClick = { selectedPerspective = null },
                            label = { Text(if (isEs) "Todas las Secciones" else "All Perspectives") }
                        )
                    }
                    items(deskPerspectives) { p ->
                        FilterChip(
                            selected = selectedPerspective == p,
                            onClick = { selectedPerspective = p },
                            label = { Text(if (isEs) p.labelEs else p.labelEn) },
                            modifier = Modifier.testTag("news_perspective_${p.name.lowercase()}")
                        )
                    }
                }

                val deskArticles = remember(newsState.cachedArticles, targetDesk, selectedPerspective) {
                    newsState.cachedArticles.filter { a ->
                        a.desk == targetDesk && (selectedPerspective == null || a.perspective == selectedPerspective)
                    }
                }

                if (deskArticles.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = if (isEs) {
                                    "Caché vacío para esta sección. Toca «Actualizar Hoy» para descargar noticias diarias o revisa tu Historial."
                                } else {
                                    "Cache is empty for this section. Tap 'Refresh Daily' to download today's stories, or visit History to re-download past stories."
                                },
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                } else {
                    val leadArticle = deskArticles.first()
                    FeaturedNewsHeroCard(
                        article = leadArticle,
                        isEs = isEs,
                        isSaved = savedIds.contains(leadArticle.id),
                        onOpen = { readerArticle = leadArticle },
                        onToggleSave = {
                            newsState = SacredNewsRepository.toggleSaveArticleToPhone(context, leadArticle)
                        },
                        onExport = { SacredNewsRepository.shareOrExportArticle(context, leadArticle) }
                    )
                    deskArticles.drop(1).forEach { article ->
                        NewsArticleCard(
                            article = article,
                            isEs = isEs,
                            isSaved = savedIds.contains(article.id),
                            onOpen = { readerArticle = article },
                            onToggleSave = {
                                newsState = SacredNewsRepository.toggleSaveArticleToPhone(context, article)
                            },
                            onExport = { SacredNewsRepository.shareOrExportArticle(context, article) }
                        )
                    }
                }
            }

            2 -> {
                // Saved permanently on phone
                if (newsState.savedArticles.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isEs) {
                                "Aún no has guardado artículos. Toca el ícono de guardar en cualquier noticia para conservarla en tu teléfono incluso al limpiar el caché."
                            } else {
                                "No saved articles yet. Tap the Save bookmark on any story to keep it permanently on your phone—even when you clear the cache."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    newsState.savedArticles.forEach { article ->
                        NewsArticleCard(
                            article = article,
                            isEs = isEs,
                            isSaved = true,
                            onOpen = { readerArticle = article },
                            onToggleSave = {
                                newsState = SacredNewsRepository.toggleSaveArticleToPhone(context, article)
                            },
                            onExport = { SacredNewsRepository.shareOrExportArticle(context, article) }
                        )
                    }
                }
            }

            3 -> {
                // Persistent History — revisit & re-download even after Clear Cache!
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isEs) {
                                "El historial conserva todas las noticias vistas incluso tras limpiar el caché. Puedes volver a abrirlas o descargarlas al app cuando gustes."
                            } else {
                                "History keeps a lightweight log of past stories even after you clear the cache. Re-open any story or download it back into the app anytime."
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (newsState.historyEntries.isEmpty()) {
                    Text(
                        text = if (isEs) "El historial se llenará automáticamente al actualizar las noticias diarias." else "History populates automatically as you fetch or read daily stories.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(12.dp)
                    )
                } else {
                    newsState.historyEntries.forEach { entry ->
                        val isDownloading = downloadingHistoryId == entry.id
                        HistoryEntryCard(
                            entry = entry,
                            isEs = isEs,
                            isSaved = savedIds.contains(entry.id),
                            isDownloading = isDownloading,
                            onDownloadToApp = {
                                scope.launch {
                                    downloadingHistoryId = entry.id
                                    newsState = SacredNewsRepository.downloadHistoryEntryByUrl(
                                        context = context,
                                        entry = entry,
                                        savePermanently = false
                                    )
                                    downloadingHistoryId = null
                                    feedbackBanner = if (isEs) "Artículo descargado nuevamente al caché del app." else "Article downloaded back into app cache."
                                }
                            },
                            onSaveToPhone = {
                                scope.launch {
                                    downloadingHistoryId = entry.id
                                    newsState = SacredNewsRepository.downloadHistoryEntryByUrl(
                                        context = context,
                                        entry = entry,
                                        savePermanently = true
                                    )
                                    downloadingHistoryId = null
                                    feedbackBanner = if (isEs) "Artículo guardado permanentemente en tu teléfono." else "Article saved permanently to your phone."
                                }
                            },
                            onOpenSource = { PublicDomainDownloader.openInBrowser(context, entry.sourceUrl) }
                        )
                    }
                }
            }
        }
    }

    val activeArticle = readerArticle
    if (activeArticle != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val isSaved = savedIds.contains(activeArticle.id)
        val audioId = "news_audio_${activeArticle.id}"
        val isSpeaking = speakingId == audioId
        ModalBottomSheet(
            onDismissRequest = { readerArticle = null },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val activeThumb = activeArticle.imageUrl
                    ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(context, activeArticle.id, activeArticle.perspective)
                BundledOfflineAssetImage(
                    imageUriOrPath = activeThumb,
                    fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(activeArticle.perspective),
                    contentDescription = activeArticle.title,
                    contentScale = ContentScale.Crop,
                    enableFullscreenOnClick = true,
                    fullscreenTitle = activeArticle.title,
                    fullscreenSubtitle = activeArticle.sourceName,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(192.dp)
                        .clip(RoundedCornerShape(18.dp))
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${activeArticle.sourceName} • ${if (isEs) activeArticle.perspective.labelEs else activeArticle.perspective.labelEn}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = activeArticle.title,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = activeArticle.publishedDate,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = activeArticle.fullBody.ifBlank { activeArticle.summary },
                    style = MaterialTheme.typography.bodyLarge
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            onSpeak(
                                audioId,
                                "${activeArticle.title}. ${activeArticle.sourceName}. ${activeArticle.fullBody.ifBlank { activeArticle.summary }}",
                                VoiceProfile.Narrator
                            )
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
                    Button(
                        onClick = {
                            newsState = SacredNewsRepository.toggleSaveArticleToPhone(context, activeArticle)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            if (isSaved) (if (isEs) "Guardado" else "Saved")
                            else (if (isEs) "Guardar" else "Save")
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { SacredNewsRepository.shareOrExportArticle(context, activeArticle) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Exportar / Compartir" else "Export / Share")
                    }
                    OutlinedButton(
                        onClick = { PublicDomainDownloader.openInBrowser(context, activeArticle.sourceUrl) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Fuente Original" else "Full Source")
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
    }
}

@Composable
private fun FeaturedNewsHeroCard(
    article: NewsArticle,
    isEs: Boolean,
    isSaved: Boolean,
    onOpen: () -> Unit,
    onToggleSave: () -> Unit,
    onExport: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
            .testTag("news_featured_hero_card")
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            val context = LocalContext.current
            val heroThumb = remember(article.id, article.imageUrl) {
                article.imageUrl ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(context, article.id, article.perspective)
            }
            BundledOfflineAssetImage(
                imageUriOrPath = heroThumb,
                fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(article.perspective),
                contentDescription = article.title,
                contentScale = ContentScale.Crop,
                enableFullscreenOnClick = true,
                fullscreenTitle = article.title,
                fullscreenSubtitle = article.sourceName,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(188.dp)
            )
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${if (isEs) "DESTACADO" else "FEATURED"} • ${article.sourceName}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Row {
                        IconButton(onClick = onExport) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = if (isEs) "Exportar o compartir" else "Export or share",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(onClick = onToggleSave) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isSaved) {
                                    if (isEs) "Quitar de guardados" else "Remove from saved"
                                } else {
                                    if (isEs) "Guardar en el teléfono" else "Save to phone"
                                },
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = article.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${if (isEs) article.perspective.labelEs else article.perspective.labelEn} • ${article.publishedDate}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun NewsArticleCard(
    article: NewsArticle,
    isEs: Boolean,
    isSaved: Boolean,
    onOpen: () -> Unit,
    onToggleSave: () -> Unit,
    onExport: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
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
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Text(
                        text = "${article.sourceName} • ${if (isEs) article.perspective.labelEs else article.perspective.labelEn}",
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Row {
                    IconButton(onClick = onExport) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = if (isEs) "Exportar o compartir" else "Export or share",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onToggleSave) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (isSaved) {
                                if (isEs) "Quitar de guardados" else "Remove from saved"
                            } else {
                                if (isEs) "Guardar en el teléfono" else "Save to phone"
                            },
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                val cardContext = LocalContext.current
                val cardThumb = remember(article.id, article.imageUrl) {
                    article.imageUrl ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(cardContext, article.id, article.perspective)
                }
                BundledOfflineAssetImage(
                    imageUriOrPath = cardThumb,
                    fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(article.perspective),
                    contentDescription = article.title,
                    contentScale = ContentScale.Crop,
                    enableFullscreenOnClick = true,
                    fullscreenTitle = article.title,
                    fullscreenSubtitle = article.sourceName,
                    modifier = Modifier
                        .size(84.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = article.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = article.publishedDate,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun HistoryEntryCard(
    entry: NewsHistoryEntry,
    isEs: Boolean,
    isSaved: Boolean,
    isDownloading: Boolean,
    onDownloadToApp: () -> Unit,
    onSaveToPhone: () -> Unit,
    onOpenSource: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                val histContext = LocalContext.current
                val histThumb = remember(entry.id, entry.imageUrl) {
                    entry.imageUrl ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(histContext, entry.id, entry.perspective)
                }
                BundledOfflineAssetImage(
                    imageUriOrPath = histThumb,
                    fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(entry.perspective),
                    contentDescription = entry.title,
                    contentScale = ContentScale.Crop,
                    enableFullscreenOnClick = true,
                    fullscreenTitle = entry.title,
                    fullscreenSubtitle = entry.sourceName,
                    modifier = Modifier
                        .size(62.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "${entry.sourceName} • ${if (isEs) entry.perspective.labelEs else entry.perspective.labelEn} • ${entry.publishedDate}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = entry.snippet,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = onDownloadToApp,
                    enabled = !isDownloading,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Descargar" else "Download", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onSaveToPhone,
                    enabled = !isDownloading,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(if (isSaved) (if (isEs) "Guardado" else "Saved") else (if (isEs) "Guardar" else "Save"), maxLines = 1)
                }
                IconButton(onClick = onOpenSource) {
                    Icon(
                        Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = if (isEs) "Abrir fuente" else "Open source"
                    )
                }
            }
        }
    }
}
