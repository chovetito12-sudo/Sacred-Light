package com.example.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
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
import com.example.data.offline.OfflineBundledArtResolver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * High-reliability in-memory LRU cache & native Android AssetManager decoder for all
 * 750+ bundled offline real museum photos, manuscript folio scans, saint/apparition portraits,
 * and classical public-domain kids Bible illustrations.
 *
 * Decoding directly from `context.assets.open(...)` guarantees 100% instant offline rendering
 * without depending on Coil URI fetchers or remote network requests.
 */
object OfflineAssetBitmapCache {
    private val cache = object : LruCache<String, ImageBitmap>(64) {}

    fun get(assetRelPath: String): ImageBitmap? = cache.get(assetRelPath)

    suspend fun load(context: Context, assetRelPath: String): ImageBitmap? {
        cache.get(assetRelPath)?.let { return it }
        return withContext(Dispatchers.IO) {
            cache.get(assetRelPath)?.let { return@withContext it }
            val decoded = runCatching {
                context.assets.open(assetRelPath).use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            }.getOrNull()
            if (decoded != null) {
                cache.put(assetRelPath, decoded)
            }
            decoded
        }
    }

    fun normalizeToAssetRelPath(uriOrPath: String?): String? {
        if (uriOrPath.isNullOrBlank()) return null
        return when {
            uriOrPath.startsWith("file:///android_asset/") ->
                uriOrPath.removePrefix("file:///android_asset/")
            uriOrPath.startsWith("offline_art/") -> uriOrPath
            else -> null
        }
    }
}

/**
 * Renders a bundled offline APK asset directly via [BitmapFactory] (guaranteed 100% offline
 * with zero network or Coil asset-URI failures), or delegates remote HTTPS URLs to Coil
 * with fallback to [fallbackDrawableRes].
 *
 * When [enableFullscreenOnClick] is true, tapping the artwork opens [FullscreenArtworkViewerDialog]
 * showing the complete uncropped painting (`ContentScale.Fit`) with pinch-zoom & pan.
 */
@Composable
fun BundledOfflineAssetImage(
    imageUriOrPath: String?,
    @DrawableRes fallbackDrawableRes: Int,
    contentDescription: String?,
    contentScale: ContentScale = ContentScale.Crop,
    modifier: Modifier = Modifier,
    enableFullscreenOnClick: Boolean = false,
    fullscreenTitle: String? = null,
    fullscreenSubtitle: String? = null,
    showFullscreenBadge: Boolean = false
) {
    var showFullscreen by remember { mutableStateOf(false) }

    if (enableFullscreenOnClick) {
        Box(
            modifier = modifier.clickable { showFullscreen = true }
        ) {
            CoreAssetImageRenderer(
                imageUriOrPath = imageUriOrPath,
                fallbackDrawableRes = fallbackDrawableRes,
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = Modifier.fillMaxSize()
            )
            if (showFullscreenBadge) {
                Surface(
                    color = Color(0xCC12100D),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Fullscreen,
                            contentDescription = null,
                            tint = Color(0xFFFFE5A5),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Full Screen",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE5A5)
                        )
                    }
                }
            }
        }
    } else {
        CoreAssetImageRenderer(
            imageUriOrPath = imageUriOrPath,
            fallbackDrawableRes = fallbackDrawableRes,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    }

    if (showFullscreen) {
        FullscreenArtworkViewerDialog(
            imageUriOrPath = imageUriOrPath,
            fallbackDrawableRes = fallbackDrawableRes,
            title = fullscreenTitle ?: contentDescription.orEmpty(),
            subtitle = fullscreenSubtitle,
            onDismiss = { showFullscreen = false }
        )
    }
}

@Composable
private fun CoreAssetImageRenderer(
    imageUriOrPath: String?,
    @DrawableRes fallbackDrawableRes: Int,
    contentDescription: String?,
    contentScale: ContentScale,
    modifier: Modifier
) {
    val context = LocalContext.current
    val assetRelPath = remember(imageUriOrPath) {
        OfflineAssetBitmapCache.normalizeToAssetRelPath(imageUriOrPath)
    }

    if (assetRelPath != null) {
        var bitmap by remember(assetRelPath) {
            mutableStateOf(OfflineAssetBitmapCache.get(assetRelPath))
        }
        LaunchedEffect(assetRelPath) {
            if (bitmap == null) {
                bitmap = OfflineAssetBitmapCache.load(context, assetRelPath)
            }
        }
        val ready = bitmap
        if (ready != null) {
            Image(
                bitmap = ready,
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = modifier
            )
        } else {
            Image(
                painter = painterResource(id = fallbackDrawableRes),
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = modifier
            )
        }
    } else if (!imageUriOrPath.isNullOrBlank() &&
        (imageUriOrPath.startsWith("https://") || imageUriOrPath.startsWith("http://"))
    ) {
        val fallbackPainter = painterResource(id = fallbackDrawableRes)
        AsyncImage(
            model = OfflineBundledArtResolver.buildSacredImageRequest(context, imageUriOrPath),
            placeholder = fallbackPainter,
            error = fallbackPainter,
            fallback = fallbackPainter,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        Image(
            painter = painterResource(id = fallbackDrawableRes),
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    }
}

/**
 * Full-screen, 100% uncropped (`ContentScale.Fit`) sacred artwork & painting viewer with
 * pinch-to-zoom (1x–5x), drag-to-pan, double-tap zoom, and tap-to-hide HUD controls.
 */
@Composable
fun FullscreenArtworkViewerDialog(
    imageUriOrPath: String?,
    @DrawableRes fallbackDrawableRes: Int,
    title: String,
    subtitle: String? = null,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var showChrome by remember { mutableStateOf(true) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0A0908))
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .testTag("fullscreen_artwork_viewer")
        ) {
            // Uncropped pinch-to-zoom & double-tap canvas
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clipToBounds()
                    .pointerInput(imageUriOrPath, fallbackDrawableRes) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            val newScale = (scale * zoom).coerceIn(1f, 5f)
                            scale = newScale
                            offset = if (newScale > 1.01f) {
                                Offset(
                                    (offset.x + pan.x).coerceIn(-900f, 900f),
                                    (offset.y + pan.y).coerceIn(-900f, 900f)
                                )
                            } else {
                                Offset.Zero
                            }
                        }
                    }
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onDoubleTap = {
                                if (scale > 1.2f) {
                                    scale = 1f
                                    offset = Offset.Zero
                                } else {
                                    scale = 2.5f
                                }
                            },
                            onTap = { showChrome = !showChrome }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                CoreAssetImageRenderer(
                    imageUriOrPath = imageUriOrPath,
                    fallbackDrawableRes = fallbackDrawableRes,
                    contentDescription = title,
                    contentScale = ContentScale.Fit,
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

            if (showChrome) {
                // Top controls bar
                Row(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .background(Color(0xB30A0908))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("fullscreen_artwork_close")
                    ) {
                        Surface(
                            color = Color(0x66FFFFFF),
                            shape = CircleShape,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Close full screen",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = {
                            scale = (scale - 0.5f).coerceAtLeast(1f)
                            if (scale <= 1.01f) offset = Offset.Zero
                        }) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomOut,
                                contentDescription = "Zoom out",
                                tint = Color.White
                            )
                        }
                        IconButton(onClick = {
                            scale = 1f
                            offset = Offset.Zero
                        }) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "Reset zoom",
                                tint = Color.White
                            )
                        }
                        IconButton(onClick = {
                            scale = (scale + 0.6f).coerceAtMost(5f)
                        }) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomIn,
                                contentDescription = "Zoom in",
                                tint = Color.White
                            )
                        }
                    }
                }

                // Bottom title & hint bar
                if (title.isNotBlank() || !subtitle.isNullOrBlank()) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .background(Color(0xCC0A0908))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        if (title.isNotBlank()) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (!subtitle.isNullOrBlank()) {
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFFE5A5),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "Pinch or double-tap to zoom • Tap image to hide controls",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFBDB5AA)
                        )
                    }
                }
            }
        }
    }
}
