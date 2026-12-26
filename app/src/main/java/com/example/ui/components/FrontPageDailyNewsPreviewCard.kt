package com.example.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.news.NewsArticle
import com.example.data.news.NewsDesk
import com.example.data.news.SacredNewsRepository
import com.example.data.offline.UniqueSacredArtworkResolver
import kotlinx.coroutines.launch

/**
 * Prominent front-page Daily Faith & Earth News Preview card shown near the top of TodayScreen.
 * Displays a featured hero story thumbnail + 2 revolving Earth & Faith headlines with thumbnails,
 * and opens the full Daily Faith & Earth News Hub with one tap.
 */
@Composable
fun FrontPageDailyNewsPreviewCard(
    isEs: Boolean,
    onOpenFullNews: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var newsState by remember { mutableStateOf(SacredNewsRepository.loadLocalState(context)) }

    LaunchedEffect(Unit) {
        if (newsState.lastRefreshDate != SacredNewsRepository.todayKey()) {
            newsState = newsState.copy(isRefreshing = true)
            val updated = SacredNewsRepository.refreshDailyFeeds(context, isEs)
            newsState = updated.copy(isRefreshing = false)
        }
    }

    val previewStories: List<NewsArticle> = remember(newsState.cachedArticles) {
        val pool = newsState.cachedArticles.ifEmpty {
            SacredNewsRepository.curatedOfflineFallbackArticles()
        }
        val earthStories = pool.filter { it.desk == NewsDesk.EARTH_SCIENCE_SPACE }
        val faithStories = pool.filter { it.desk == NewsDesk.RELIGIOUS_PERSPECTIVES }
        buildList {
            earthStories.firstOrNull()?.let { add(it) }
            faithStories.firstOrNull()?.let { add(it) }
            earthStories.getOrNull(1)?.let { add(it) }
            faithStories.getOrNull(1)?.let { add(it) }
        }.distinctBy { it.id }.take(3)
    }

    val lead = previewStories.firstOrNull()
    val secondary = previewStories.drop(1)

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("today_daily_news_preview_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Newspaper,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(8.dp).size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isEs) "Noticias Diarias • Fe, Tierra y Espacio" else "Daily News Preview • Faith, Earth & Space",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEs) {
                                "Fuentes públicas confiables • Caché offline y guardados"
                            } else {
                                "Trusted public feeds • Offline cache, saved & history"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
                if (newsState.isRefreshing) {
                    CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                } else {
                    IconButton(
                        onClick = {
                            scope.launch {
                                newsState = newsState.copy(isRefreshing = true)
                                val updated = SacredNewsRepository.refreshDailyFeeds(context, isEs)
                                newsState = updated.copy(isRefreshing = false)
                            }
                        },
                        modifier = Modifier.testTag("today_news_preview_refresh")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = if (isEs) "Actualizar noticias" else "Refresh daily news",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            if (lead != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenFullNews),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val leadThumb = remember(lead.id, lead.imageUrl) {
                        lead.imageUrl ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(context, lead.id, lead.perspective)
                    }
                    BundledOfflineAssetImage(
                        imageUriOrPath = leadThumb,
                        fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(lead.perspective),
                        contentDescription = lead.title,
                        contentScale = ContentScale.Crop,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = lead.title,
                        fullscreenSubtitle = lead.sourceName,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "${lead.sourceName} • ${if (isEs) lead.perspective.labelEs else lead.perspective.labelEn}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = lead.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = lead.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (secondary.isNotEmpty()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                secondary.forEach { story ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(onClick = onOpenFullNews)
                            .padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val storyThumb = remember(story.id, story.imageUrl) {
                            story.imageUrl ?: UniqueSacredArtworkResolver.uniqueArtForNewsFallback(context, story.id, story.perspective)
                        }
                        BundledOfflineAssetImage(
                            imageUriOrPath = storyThumb,
                            fallbackDrawableRes = SacredNewsRepository.fallbackArtworkResFor(story.perspective),
                            contentDescription = story.title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = story.title,
                            fullscreenSubtitle = story.sourceName,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "${story.sourceName} • ${if (isEs) story.perspective.labelEs else story.perspective.labelEn}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = story.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onOpenFullNews,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("today_open_full_news_button")
            ) {
                Icon(Icons.Rounded.Newspaper, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    if (isEs) "Abrir Noticias Diarias Completas (Tierra y Fe)"
                    else "Open Full Daily Faith & Earth News Hub"
                )
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        }
    }
}
