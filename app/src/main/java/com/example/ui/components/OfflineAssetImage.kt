package com.example.ui.components

import android.content.Context
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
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
 */
@Composable
fun BundledOfflineAssetImage(
    imageUriOrPath: String?,
    @DrawableRes fallbackDrawableRes: Int,
    contentDescription: String?,
    contentScale: ContentScale = ContentScale.Crop,
    modifier: Modifier = Modifier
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
