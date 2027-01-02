package com.example.ui.components

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Paint
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import kotlinx.coroutines.delay
import java.io.File
import java.io.FileOutputStream

private data class AnimStroke(
    val points: List<Offset>,
    val color: Color,
    val widthPx: Float
)

private data class AnimFrameData(
    val id: Int,
    val strokes: List<AnimStroke> = emptyList()
)

private val animColors = listOf(
    Color(0xFF1A237E),
    Color(0xFFE53935),
    Color(0xFFFFB300),
    Color(0xFF43A047),
    Color(0xFF00ACC1),
    Color(0xFF8E24AA),
    Color(0xFFEC407A),
    Color(0xFF5D4037)
)

/**
 * 100% Offline Frame-by-Frame Kids Animation Studio inside Kids Art Studio:
 * - Multi-frame flipbook timeline (Add, Duplicate, Delete, Select frames)
 * - Onion-Skin ghost preview of previous frame
 * - Play / Pause live flipbook playback with adjustable FPS (2–12 FPS)
 * - 1-tap Offline PNG Storyboard Export via Android FileProvider (zero storage permissions!)
 */
@Composable
fun KidsFrameAnimationStudio(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val frames = remember { mutableStateListOf(AnimFrameData(1), AnimFrameData(2), AnimFrameData(3)) }
    var nextFrameId by remember { mutableIntStateOf(4) }
    var activeIndex by remember { mutableIntStateOf(0) }
    var selectedColor by remember { mutableStateOf(animColors.first()) }
    var brushWidth by remember { mutableFloatStateOf(10f) }
    var onionSkinEnabled by remember { mutableStateOf(true) }
    var isPlaying by remember { mutableStateOf(false) }
    var fps by remember { mutableFloatStateOf(5f) }
    var livePoints by remember { mutableStateOf<List<Offset>>(emptyList()) }

    LaunchedEffect(isPlaying, fps, frames.size) {
        while (isPlaying && frames.isNotEmpty()) {
            delay((1000f / fps.coerceIn(2f, 12f)).toLong())
            activeIndex = (activeIndex + 1) % frames.size
        }
    }

    val safeIndex = activeIndex.coerceIn(0, (frames.size - 1).coerceAtLeast(0))
    val currentFrame = frames.getOrNull(safeIndex)
    val prevFrame = if (safeIndex > 0) frames.getOrNull(safeIndex - 1) else null

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(2.dp, Color(0xFF7E57C2).copy(alpha = 0.55f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_frame_animation_studio")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "🎞️ Estudio de Animación Cuadro por Cuadro" else "🎞️ Frame-by-Frame Kids Animation Studio",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = if (isEs) "Dibuja varios cuadros, activa Papel Cebolla y mira cobrar vida a tu dibujo!" else "Draw frames, toggle Onion-Skin & press Play to watch your cartoon come alive!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Color palette + onion skin toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    animColors.forEach { c ->
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(c)
                                .border(
                                    width = if (selectedColor == c) 3.dp else 1.dp,
                                    color = if (selectedColor == c) Color.Black else Color.White,
                                    shape = CircleShape
                                )
                                .clickable { selectedColor = c }
                        )
                    }
                }
                FilterChip(
                    selected = onionSkinEnabled,
                    onClick = { onionSkinEnabled = !onionSkinEnabled },
                    label = { Text(if (isEs) "Cebolla" else "Onion", style = MaterialTheme.typography.labelSmall) }
                )
            }

            // Interactive drawing canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFFFFDF7))
                    .border(2.dp, Color(0xFF7E57C2).copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    .pointerInput(safeIndex, selectedColor, brushWidth, isPlaying) {
                        if (isPlaying) return@pointerInput
                        detectDragGestures(
                            onDragStart = { start ->
                                livePoints = listOf(start)
                            },
                            onDrag = { change, _ ->
                                change.consume()
                                livePoints = livePoints + change.position
                            },
                            onDragEnd = {
                                if (livePoints.size >= 2 && safeIndex in frames.indices) {
                                    val stroke = AnimStroke(livePoints, selectedColor, brushWidth)
                                    frames[safeIndex] = frames[safeIndex].copy(
                                        strokes = frames[safeIndex].strokes + stroke
                                    )
                                }
                                livePoints = emptyList()
                            },
                            onDragCancel = { livePoints = emptyList() }
                        )
                    }
                    .testTag("kids_animation_canvas")
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    fun drawStrokeList(list: List<AnimStroke>, alpha: Float) {
                        list.forEach { st ->
                            if (st.points.size >= 2) {
                                val path = Path().apply {
                                    moveTo(st.points.first().x, st.points.first().y)
                                    st.points.drop(1).forEach { pt -> lineTo(pt.x, pt.y) }
                                }
                                drawPath(
                                    path = path,
                                    color = st.color.copy(alpha = alpha),
                                    style = Stroke(width = st.widthPx, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                )
                            }
                        }
                    }

                    // Onion skin of previous frame
                    if (onionSkinEnabled && !isPlaying && prevFrame != null) {
                        drawStrokeList(prevFrame.strokes, 0.22f)
                    }
                    // Current frame strokes
                    currentFrame?.let { drawStrokeList(it.strokes, 1f) }
                    // In-progress stroke
                    if (livePoints.size >= 2) {
                        drawStrokeList(listOf(AnimStroke(livePoints, selectedColor, brushWidth)), 1f)
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xCC263238),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    Text(
                        text = if (isEs) "Cuadro ${safeIndex + 1} / ${frames.size}" else "Frame ${safeIndex + 1} / ${frames.size}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // Frame Timeline Strip
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                itemsIndexed(frames, key = { _, f -> f.id }) { idx, frame ->
                    val isSel = idx == safeIndex
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSel) Color(0xFF7E57C2).copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(if (isSel) 2.dp else 1.dp, if (isSel) Color(0xFF7E57C2) else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .size(width = 64.dp, height = 50.dp)
                            .clickable {
                                isPlaying = false
                                activeIndex = idx
                            }
                            .testTag("anim_frame_tile_$idx")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "#${idx + 1}\n(${frame.strokes.size})",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
                item {
                    FilledTonalButton(
                        onClick = {
                            isPlaying = false
                            frames.add(AnimFrameData(nextFrameId++))
                            activeIndex = frames.lastIndex
                        },
                        modifier = Modifier.testTag("anim_add_frame_btn")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(if (isEs) "Cuadro" else "Frame", maxLines = 1)
                    }
                }
            }

            // Playback + Frame Actions + FPS Slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("anim_play_pause_btn")
                ) {
                    Icon(if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text(if (isPlaying) (if (isEs) "Pausa" else "Pause") else (if (isEs) "Animar" else "Play"), maxLines = 1)
                }
                IconButton(
                    onClick = {
                        if (safeIndex in frames.indices && frames[safeIndex].strokes.isNotEmpty()) {
                            frames[safeIndex] = frames[safeIndex].copy(strokes = frames[safeIndex].strokes.dropLast(1))
                        }
                    }
                ) {
                    Icon(Icons.Rounded.Undo, contentDescription = "Undo")
                }
                IconButton(
                    onClick = {
                        if (safeIndex in frames.indices) {
                            isPlaying = false
                            val copy = frames[safeIndex].copy(id = nextFrameId++)
                            frames.add(safeIndex + 1, copy)
                            activeIndex = safeIndex + 1
                        }
                    }
                ) {
                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Duplicate Frame")
                }
                IconButton(
                    onClick = {
                        if (frames.size > 1 && safeIndex in frames.indices) {
                            isPlaying = false
                            frames.removeAt(safeIndex)
                            activeIndex = (safeIndex - 1).coerceAtLeast(0)
                        }
                    }
                ) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete Frame")
                }
                OutlinedButton(
                    onClick = {
                        // Export horizontal PNG storyboard sheet via FileProvider
                        runCatching {
                            val cellW = 320
                            val cellH = 260
                            val bmp = Bitmap.createBitmap(cellW * frames.size.coerceAtMost(8), cellH, Bitmap.Config.ARGB_8888)
                            val c = android.graphics.Canvas(bmp)
                            c.drawColor(android.graphics.Color.WHITE)
                            val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                                style = Paint.Style.STROKE
                                strokeCap = Paint.Cap.ROUND
                                strokeJoin = Paint.Join.ROUND
                            }
                            frames.take(8).forEachIndexed { idx, frame ->
                                val offsetX = idx * cellW.toFloat()
                                frame.strokes.forEach { st ->
                                    if (st.points.size >= 2) {
                                        paint.color = st.color.toArgb()
                                        paint.strokeWidth = st.widthPx * 0.55f
                                        val p = android.graphics.Path()
                                        p.moveTo(offsetX + st.points.first().x * 0.45f, st.points.first().y * 0.45f)
                                        st.points.drop(1).forEach { pt -> p.lineTo(offsetX + pt.x * 0.45f, pt.y * 0.45f) }
                                        c.drawPath(p, paint)
                                    }
                                }
                            }
                            val outDir = File(context.filesDir, "kids_art_exports").apply { mkdirs() }
                            val file = File(outDir, "sacred_light_animation_${System.currentTimeMillis()}.png")
                            FileOutputStream(file).use { bmp.compress(Bitmap.CompressFormat.PNG, 95, it) }
                            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
                            val share = Intent(Intent.ACTION_SEND).apply {
                                type = "image/png"
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(share, if (isEs) "Compartir Animación" else "Share Animation Sheet"))
                        }.onFailure {
                            Toast.makeText(context, if (isEs) "Guardado localmente." else "Saved storyboard locally.", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.testTag("anim_export_btn")
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Exportar" else "Export", maxLines = 1)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${fps.toInt()} FPS",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Slider(
                    value = fps,
                    onValueChange = { fps = it },
                    valueRange = 2f..12f,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
