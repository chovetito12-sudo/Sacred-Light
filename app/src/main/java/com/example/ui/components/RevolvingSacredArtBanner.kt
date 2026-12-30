package com.example.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.museum.LiveMuseumArtwork
import com.example.data.offline.OfflineGrandMuseumCatalog
import com.example.ui.theme.CandleGoldBright
import kotlinx.coroutines.delay

/**
 * Auto-revolving, story-matched Sacred Artwork banner for Today's Daily Reflection/Gospel
 * and age-appropriate revolving Storybook Artwork banner for Kids Garden.
 * Tapping opens 1x-5x Fullscreen Curatorial Zoom!
 */
@Composable
fun AutoRevolvingSacredArtBanner(
    isEs: Boolean,
    matchQuery: String,
    kidsStorybookMode: Boolean = false,
    onOpenMuseum: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val artworks = remember(isEs, matchQuery, kidsStorybookMode) {
        OfflineGrandMuseumCatalog.revolvingArtworksFor(
            context = context,
            isEs = isEs,
            topicHint = matchQuery,
            kidsOnly = kidsStorybookMode,
            maxItems = 12
        )
    }
    if (artworks.isEmpty()) return

    var activeIndex by remember(artworks) { mutableIntStateOf(0) }
    var zoomedItem by remember { mutableStateOf<LiveMuseumArtwork?>(null) }

    LaunchedEffect(artworks) {
        while (true) {
            delay(8500L)
            activeIndex = (activeIndex + 1) % artworks.size
        }
    }

    val current = artworks[activeIndex.coerceIn(0, artworks.lastIndex)]
    val cardBorderColor = if (kidsStorybookMode) Color(0xFF2D2A5E) else CandleGoldBright.copy(alpha = 0.65f)
    val cardShape = RoundedCornerShape(if (kidsStorybookMode) 24.dp else 18.dp)

    Card(
        shape = cardShape,
        border = BorderStroke(if (kidsStorybookMode) 2.5.dp else 1.dp, cardBorderColor),
        colors = CardDefaults.cardColors(
            containerColor = if (kidsStorybookMode) Color(0xFFFFF8E1) else MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag(if (kidsStorybookMode) "kids_revolving_storybook_banner" else "today_revolving_sacred_art_banner")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (kidsStorybookMode) 172.dp else 184.dp)
                    .clickable { zoomedItem = current }
            ) {
                Crossfade(
                    targetState = current,
                    animationSpec = tween(durationMillis = 650),
                    label = "revolving_art_crossfade"
                ) { art ->
                    val fallbackRes = art.fallbackDrawableRes
                        ?: R.drawable.img_classical_good_shepherd_1798037955611
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(art.imageUrl.ifBlank { fallbackRes })
                            .crossfade(true)
                            .build(),
                        placeholder = painterResource(fallbackRes),
                        error = painterResource(fallbackRes),
                        contentDescription = art.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Bottom readability scrim
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(86.dp)
                        .align(Alignment.BottomCenter)
                        .clip(RoundedCornerShape(bottomStart = 0.dp, bottomEnd = 0.dp))
                ) {
                    Surface(
                        color = Color.Transparent,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color(0xD80A1020))
                                )
                            )
                        }
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = current.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${current.artistAndDate} • ${current.institution}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE7A3),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Top badge + zoom button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (kidsStorybookMode) Color(0xFFFF5E7E) else Color(0xCC131B2E),
                        contentColor = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (kidsStorybookMode) {
                                    if (isEs) "Galería Infantil (${activeIndex + 1}/${artworks.size})"
                                    else "Kids Storybook Art (${activeIndex + 1}/${artworks.size})"
                                } else {
                                    if (isEs) "Arte Sagrado del Día (${activeIndex + 1}/${artworks.size})"
                                    else "Daily Sacred Art (${activeIndex + 1}/${artworks.size})"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = Color(0xCC131B2E),
                        contentColor = Color.White
                    ) {
                        IconButton(
                            onClick = { zoomedItem = current },
                            modifier = Modifier.testTag(
                                if (kidsStorybookMode) "kids_banner_fullscreen_btn" else "today_banner_fullscreen_btn"
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Fullscreen,
                                contentDescription = if (isEs) "Ver en pantalla completa" else "View fullscreen",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            // Compact caption & prev/next controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        activeIndex = if (activeIndex == 0) artworks.lastIndex else activeIndex - 1
                    },
                    modifier = Modifier.testTag("revolving_art_prev_btn")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ChevronLeft,
                        contentDescription = if (isEs) "Obra anterior" else "Previous artwork"
                    )
                }

                Text(
                    text = current.mediumOrNotes.lineSequence().firstOrNull().orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenMuseum?.invoke() ?: run { zoomedItem = current } }
                )

                IconButton(
                    onClick = {
                        activeIndex = (activeIndex + 1) % artworks.size
                    },
                    modifier = Modifier.testTag("revolving_art_next_btn")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = if (isEs) "Siguiente obra" else "Next artwork"
                    )
                }
            }
        }
    }

    zoomedItem?.let { art ->
        UniversalFullscreenStageDialog(
            title = art.title,
            subtitle = "${art.artistAndDate} • ${art.institution}",
            isEs = isEs,
            darkBackdrop = true,
            onDismiss = { zoomedItem = null },
            testTagPrefix = "revolving_art_zoom"
        ) { _, _ ->
            val fallbackRes = art.fallbackDrawableRes ?: R.drawable.img_classical_good_shepherd_1798037955611
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(art.imageUrl.ifBlank { fallbackRes })
                        .crossfade(true)
                        .build(),
                    placeholder = painterResource(fallbackRes),
                    error = painterResource(fallbackRes),
                    contentDescription = art.title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
                Surface(
                    color = Color(0xFF182238),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = art.mediumOrNotes,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFF3EBDD),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
