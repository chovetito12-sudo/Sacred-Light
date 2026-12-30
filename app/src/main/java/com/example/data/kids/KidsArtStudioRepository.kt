package com.example.data.kids

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.util.Base64
import androidx.core.content.FileProvider
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

data class SavedKidsArtwork(
    val id: String,
    val title: String,
    val artistName: String,
    val backgroundId: String,
    val summary: String,
    val filePath: String,
    val createdAtMs: Long
)

/**
 * 100% Offline repository for Kids Art Studio ("My Art Gallery"), PNG export via FileProvider,
 * and <= 180KB WebP/JPEG data URL encoding for 1-Tap Community Board sharing.
 */
object KidsArtStudioRepository {

    private const val GALLERY_DIR = "kids_art_gallery"
    private const val INDEX_FILE = "gallery_index.json"
    private const val MAX_DATA_URL_CHARS = 175_000

    private fun galleryDir(context: Context): File {
        val dir = File(context.applicationContext.filesDir, GALLERY_DIR)
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun loadGallery(context: Context): List<SavedKidsArtwork> {
        val indexFile = File(galleryDir(context), INDEX_FILE)
        if (!indexFile.exists()) return emptyList()
        return runCatching {
            val arr = JSONArray(indexFile.readText())
            val out = mutableListOf<SavedKidsArtwork>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val path = o.optString("filePath", "")
                if (path.isNotBlank() && File(path).exists()) {
                    out.add(
                        SavedKidsArtwork(
                            id = o.optString("id", "art_$i"),
                            title = o.optString("title", "My Faith Artwork"),
                            artistName = o.optString("artistName", "Young Artist"),
                            backgroundId = o.optString("backgroundId", "white"),
                            summary = o.optString("summary", "Painted in Sacred Light Kids Art Studio"),
                            filePath = path,
                            createdAtMs = o.optLong("createdAtMs", System.currentTimeMillis())
                        )
                    )
                }
            }
            out.sortedByDescending { it.createdAtMs }
        }.getOrDefault(emptyList())
    }

    fun saveArtwork(
        context: Context,
        bitmap: Bitmap,
        title: String,
        artistName: String,
        backgroundId: String,
        summary: String,
        existingId: String? = null
    ): Result<SavedKidsArtwork> = runCatching {
        val dir = galleryDir(context)
        val id = existingId ?: "kart_${UUID.randomUUID().toString().replace("-", "").take(12)}"
        val pngFile = File(dir, "$id.png")
        FileOutputStream(pngFile).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        val entry = SavedKidsArtwork(
            id = id,
            title = title.trim().ifBlank { "My Sacred Light Painting" }.take(80),
            artistName = artistName.trim().ifBlank { "Young Artist" }.take(40),
            backgroundId = backgroundId,
            summary = summary.trim().take(160),
            filePath = pngFile.absolutePath,
            createdAtMs = System.currentTimeMillis()
        )
        val existing = loadGallery(context).filterNot { it.id == id }
        persistIndex(context, listOf(entry) + existing)
        entry
    }

    fun deleteArtwork(context: Context, id: String): List<SavedKidsArtwork> {
        val current = loadGallery(context)
        val target = current.firstOrNull { it.id == id }
        if (target != null) {
            runCatching { File(target.filePath).delete() }
        }
        val updated = current.filterNot { it.id == id }
        persistIndex(context, updated)
        return updated
    }

    fun loadBitmap(filePath: String): Bitmap? = runCatching {
        val opts = BitmapFactory.Options().apply {
            inMutable = true
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        BitmapFactory.decodeFile(filePath, opts)
    }.getOrNull()

    fun sharePngExport(context: Context, bitmap: Bitmap, title: String, isEs: Boolean): Result<Unit> = runCatching {
        val shareDir = File(context.cacheDir, "shared_kids_art").apply { mkdirs() }
        val safeName = title.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(36).ifBlank { "sacred_light_art" }
        val file = File(shareDir, "${safeName}_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, title)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(
            Intent.createChooser(
                intent,
                if (isEs) "Exportar pintura PNG" else "Export Painting PNG"
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    /**
     * Compresses a Kids Art Studio Bitmap to a <= 180,000 character WebP/JPEG data URL
     * matching the exact Firestore `/communityPosts.artworkDataUrl` contract shared with Web v34.1.
     */
    fun encodeForCommunityBoard(bitmap: Bitmap): String {
        val targetW = 720
        val targetH = ((bitmap.height.toFloat() / bitmap.width.coerceAtLeast(1).toFloat()) * targetW)
            .toInt()
            .coerceIn(360, 540)
        val scaled = Bitmap.createScaledBitmap(bitmap, targetW, targetH, true)
        val useWebp = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
        val mime = if (useWebp) "image/webp" else "image/jpeg"
        val qualities = listOf(82, 70, 58, 46, 36)
        for (q in qualities) {
            val baos = ByteArrayOutputStream()
            if (useWebp) {
                @Suppress("DEPRECATION")
                scaled.compress(Bitmap.CompressFormat.WEBP_LOSSY, q, baos)
            } else {
                scaled.compress(Bitmap.CompressFormat.JPEG, q, baos)
            }
            val b64 = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP)
            val dataUrl = "data:$mime;base64,$b64"
            if (dataUrl.length <= MAX_DATA_URL_CHARS) {
                return dataUrl
            }
        }
        // Final smaller dimension guarantee
        val small = Bitmap.createScaledBitmap(bitmap, 480, 316, true)
        val baos = ByteArrayOutputStream()
        small.compress(Bitmap.CompressFormat.JPEG, 55, baos)
        val b64 = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP)
        return "data:image/jpeg;base64,$b64".take(MAX_DATA_URL_CHARS)
    }

    private fun persistIndex(context: Context, items: List<SavedKidsArtwork>) {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject()
                    .put("id", item.id)
                    .put("title", item.title)
                    .put("artistName", item.artistName)
                    .put("backgroundId", item.backgroundId)
                    .put("summary", item.summary)
                    .put("filePath", item.filePath)
                    .put("createdAtMs", item.createdAtMs)
            )
        }
        File(galleryDir(context), INDEX_FILE).writeText(arr.toString())
    }
}
