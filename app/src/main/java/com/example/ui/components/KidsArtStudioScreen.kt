package com.example.ui.components

import android.graphics.Bitmap
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Color as AndroidColor
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Redo
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunityContentModerator
import com.example.data.kids.ColoringPageCategory
import com.example.data.kids.KidsArtStudioRepository
import com.example.data.kids.KidsColoringPages50Catalog
import com.example.data.kids.SavedKidsArtwork
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

private const val CANVAS_W = 1000
private const val CANVAS_H = 660
private const val MAX_UNDO = 20

enum class ArtTool(val emoji: String, val labelEn: String, val labelEs: String) {
    BRUSH("🖌️", "Brush", "Pincel"),
    CRAYON("🖍️", "Crayon", "Crayón"),
    MARKER("🖊️", "Marker", "Marcador"),
    CALLIGRAPHY("✒️", "Calligraphy", "Caligrafía"),
    AIRBRUSH("💨", "Airbrush", "Aerógrafo"),
    NEON_GLOW("⚡", "Neon Glow", "Neón"),
    RAINBOW("🌈", "Rainbow", "Arcoíris"),
    WATERCOLOR("💧", "Watercolor", "Acuarela"),
    SPARKLE("✨", "Sparkle", "Brillos"),
    ERASER("🧽", "Eraser", "Borrador"),
    BUCKET("🪣", "Fill Bucket", "Relleno"),
    STICKER("🕊️", "Stickers", "Stickers"),
    LINE("📏", "Line", "Línea"),
    SHAPE("⭐", "Shapes", "Formas")
}

enum class ArtSymmetry(val labelEn: String, val labelEs: String) {
    OFF("Symmetry: Off", "Simetría: No"),
    MIRROR_2X("Mirror 2×", "Espejo 2×"),
    ROSE_8X("Rose Window 8×", "Vitral 8×")
}

enum class ArtShapeKind(val emoji: String, val labelEn: String, val labelEs: String) {
    STAR("⭐", "Star", "Estrella"),
    HEART("💖", "Heart", "Corazón"),
    CIRCLE("⚪", "Circle", "Círculo"),
    CROSS("✝️", "Cross", "Cruz"),
    SQUARE("⬜", "Square", "Cuadrado")
}

data class ArtBackgroundOption(
    val id: String,
    val emoji: String,
    val labelEn: String,
    val labelEs: String,
    val isColoringPage: Boolean
)

private val ArtBackgroundOptions = listOf(
    ArtBackgroundOption("white", "📄", "White Paper", "Papel Blanco", false),
    ArtBackgroundOption("parchment", "📜", "Parchment", "Pergamino", false),
    ArtBackgroundOption("sky", "🌤️", "Morning Sky", "Cielo Azul", false),
    ArtBackgroundOption("starry", "🌌", "Starry Night", "Noche Estrellada", false),
    ArtBackgroundOption("noah_ark", "⛵", "Noah's Ark", "Arca de Noé", true),
    ArtBackgroundOption("rose_window", "🪟", "Rose Window", "Vitral Catedral", true),
    ArtBackgroundOption("little_lamb", "🐑", "Little Lamb", "Corderito", true),
    ArtBackgroundOption("guardian_angel", "👼", "Guardian Angel", "Ángel Guardián", true),
    ArtBackgroundOption("bethlehem_star", "🌟", "Bethlehem Star", "Estrella Belén", true),
    ArtBackgroundOption("dove_peace", "🕊️", "Dove of Peace", "Paloma de Paz", true),
    ArtBackgroundOption("friendly_whale", "🐳", "Friendly Whale", "Ballena Amiga", true),
    ArtBackgroundOption("creation_garden", "🌻", "Creation Garden", "Jardín Creación", true)
)

private val BrightColorSwatches = listOf(
    Color(0xFFE11D48), Color(0xFFFF5E7E), Color(0xFFF97316), Color(0xFFFFB703),
    Color(0xFFFACC15), Color(0xFF84CC16), Color(0xFF22C55E), Color(0xFF10B981),
    Color(0xFF06B6D4), Color(0xFF38BDF8), Color(0xFF2563EB), Color(0xFF4F46E5),
    Color(0xFF8B5CF6), Color(0xFFD946EF), Color(0xFF92400E), Color(0xFF57534E),
    Color(0xFF1E293B), Color(0xFFFFFFFF)
)

private val FaithAndCreationStickers40 = listOf(
    "✝️", "🕊️", "🌈", "☀️", "⭐", "🌟", "👼", "🐑",
    "⛵", "🐳", "🦁", "👑", "💛", "💖", "🌹", "🕯️",
    "🎵", "🎶", "⛪", "📖", "🦋", "🌸", "🌻", "🌳",
    "⛰️", "🌊", "☁️", "🌙", "🔔", "🎺", "🍞", "🐟",
    "🌿", "🛡️", "🏮", "🐦", "🐢", "🦒", "🐘", "🏆"
)

private val BrushSizeOptions = listOf(
    "S" to 8f,
    "M" to 18f,
    "L" to 32f,
    "XL" to 52f
)

/**
 * 100% Offline Fullscreen Kids Art Studio with 9 tools, Stained-Glass Symmetry, 12 coloring pages
 * & paper backgrounds, 40 stickers, 18 color swatches + custom picker, 20-step Undo/Redo,
 * gentle chime SFX, My Art Gallery, PNG Export, and 1-Tap Community Board Sharing!
 */
@Composable
fun KidsArtStudioScreen(
    isEs: Boolean,
    openDirectlyFullscreen: Boolean = true,
    onRequestSignIn: () -> Unit = {},
    onExitStudio: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val communityRepo = remember(context) { CommunityBoardRepository(context) }

    // Persistent canvas bitmap survives Fullscreen toggle & Portrait <-> Landscape rotation
    val baseBitmap = remember { createCanvasWithBackground("noah_ark") }
    var activeBackgroundId by remember { mutableStateOf("noah_ark") }
    var canvasVersion by remember { mutableIntStateOf(0) }
    val undoStack = remember { mutableListOf<Bitmap>() }
    val redoStack = remember { mutableListOf<Bitmap>() }

    var isFullscreen by remember { mutableStateOf(openDirectlyFullscreen) }
    var activeTool by remember { mutableStateOf(ArtTool.MARKER) }
    var activeSymmetry by remember { mutableStateOf(ArtSymmetry.OFF) }
    var activeShape by remember { mutableStateOf(ArtShapeKind.STAR) }
    var activeSticker by remember { mutableStateOf(FaithAndCreationStickers40.first()) }
    var activeColor by remember { mutableStateOf(BrightColorSwatches[0]) }
    var brushSizeIndex by remember { mutableIntStateOf(1) }
    var chimeSfxEnabled by remember { mutableStateOf(true) }
    var rainbowHue by remember { mutableFloatStateOf(0f) }

    var showCustomColorDialog by remember { mutableStateOf(false) }
    var show50ColoringPagesDialog by remember { mutableStateOf(false) }
    var selectedColoringCategory by remember { mutableStateOf(ColoringPageCategory.OUR_LORD_JESUS) }
    var showGalleryDialog by remember { mutableStateOf(false) }
    var showShareDialog by remember { mutableStateOf(false) }
    var shareTargetBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var shareDefaultTitle by remember { mutableStateOf("") }
    var editingArtworkId by remember { mutableStateOf<String?>(null) }

    var galleryItems by remember { mutableStateOf(KidsArtStudioRepository.loadGallery(context)) }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    fun playGentleChime(step: Int = 0) {
        if (!chimeSfxEnabled) return
        val notes = intArrayOf(72, 74, 76, 79, 81, 84)
        MidiSynthPlayer.playNote(notes[abs(step) % notes.size], MidiInstrument.CELESTA_MUSIC_BOX)
    }

    fun pushUndoSnapshot() {
        undoStack.add(baseBitmap.copy(Bitmap.Config.ARGB_8888, true))
        if (undoStack.size > MAX_UNDO) {
            undoStack.removeAt(0).recycle()
        }
        redoStack.forEach { it.recycle() }
        redoStack.clear()
    }

    fun performUndo() {
        if (undoStack.isEmpty()) return
        redoStack.add(baseBitmap.copy(Bitmap.Config.ARGB_8888, true))
        val prev = undoStack.removeAt(undoStack.lastIndex)
        AndroidCanvas(baseBitmap).drawBitmap(prev, 0f, 0f, null)
        prev.recycle()
        canvasVersion++
        playGentleChime(1)
    }

    fun performRedo() {
        if (redoStack.isEmpty()) return
        undoStack.add(baseBitmap.copy(Bitmap.Config.ARGB_8888, true))
        val next = redoStack.removeAt(redoStack.lastIndex)
        AndroidCanvas(baseBitmap).drawBitmap(next, 0f, 0f, null)
        next.recycle()
        canvasVersion++
        playGentleChime(3)
    }

    fun applyBackground(bgId: String) {
        pushUndoSnapshot()
        activeBackgroundId = bgId
        drawBackgroundOntoCanvas(AndroidCanvas(baseBitmap), bgId)
        canvasVersion++
        playGentleChime(2)
    }

    fun currentBrushWidth(): Float = BrushSizeOptions[brushSizeIndex].second

    fun paintSegment(p0: Offset, p1: Offset) {
        val canvas = AndroidCanvas(baseBitmap)
        val width = currentBrushWidth()
        val drawColor = when (activeTool) {
            ArtTool.RAINBOW -> {
                rainbowHue = (rainbowHue + 4.5f) % 360f
                AndroidColor.HSVToColor(floatArrayOf(rainbowHue, 0.92f, 0.98f))
            }
            ArtTool.ERASER -> AndroidColor.WHITE
            else -> activeColor.toArgb()
        }
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = drawColor
            strokeWidth = width
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            style = Paint.Style.STROKE
            alpha = when (activeTool) {
                ArtTool.WATERCOLOR -> 72
                ArtTool.CRAYON -> 195
                else -> 255
            }
        }

        val transformedPairs = buildSymmetryPairs(p0, p1, activeSymmetry)
        transformedPairs.forEach { (a, b) ->
            when (activeTool) {
                ArtTool.BRUSH -> {
                    val softPaint = Paint(paint).apply {
                        alpha = 215
                        strokeWidth = width * 1.15f
                    }
                    canvas.drawLine(a.x, a.y, b.x, b.y, softPaint)
                }
                ArtTool.CALLIGRAPHY -> {
                    val nibPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = drawColor
                        style = Paint.Style.FILL
                    }
                    val dx = width * 0.55f
                    val dy = width * 0.24f
                    val ribbon = Path().apply {
                        moveTo(a.x - dx, a.y + dy)
                        lineTo(a.x + dx, a.y - dy)
                        lineTo(b.x + dx, b.y - dy)
                        lineTo(b.x - dx, b.y + dy)
                        close()
                    }
                    canvas.drawPath(ribbon, nibPaint)
                }
                ArtTool.AIRBRUSH -> {
                    val mistPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = drawColor
                        style = Paint.Style.FILL
                        alpha = 64
                    }
                    repeat(22) {
                        val angle = Random.nextFloat() * 2f * PI.toFloat()
                        val dist = Random.nextFloat() * width * 1.35f
                        canvas.drawCircle(
                            b.x + cos(angle) * dist,
                            b.y + sin(angle) * dist,
                            max(1.5f, width * 0.09f),
                            mistPaint
                        )
                    }
                }
                ArtTool.NEON_GLOW -> {
                    val outerGlow = Paint(paint).apply {
                        strokeWidth = width * 1.85f
                        alpha = 65
                    }
                    val midGlow = Paint(paint).apply {
                        strokeWidth = width * 1.15f
                        alpha = 145
                    }
                    val core = Paint(paint).apply {
                        color = AndroidColor.WHITE
                        strokeWidth = max(3f, width * 0.34f)
                        alpha = 240
                    }
                    canvas.drawLine(a.x, a.y, b.x, b.y, outerGlow)
                    canvas.drawLine(a.x, a.y, b.x, b.y, midGlow)
                    canvas.drawLine(a.x, a.y, b.x, b.y, core)
                }
                ArtTool.CRAYON -> {
                    canvas.drawLine(a.x, a.y, b.x, b.y, paint)
                    val speckPaint = Paint(paint).apply { style = Paint.Style.FILL; alpha = 150 }
                    repeat(8) {
                        val ox = (Random.nextFloat() - 0.5f) * width * 1.15f
                        val oy = (Random.nextFloat() - 0.5f) * width * 1.15f
                        canvas.drawCircle(b.x + ox, b.y + oy, max(2f, width * 0.14f), speckPaint)
                    }
                }
                ArtTool.SPARKLE -> {
                    val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = AndroidColor.rgb(255, 215, 70)
                        alpha = 180
                        style = Paint.Style.FILL
                    }
                    canvas.drawCircle(b.x, b.y, width * 0.36f, glowPaint)
                    val starPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = if (Random.nextBoolean()) AndroidColor.WHITE else drawColor
                        strokeWidth = max(2f, width * 0.12f)
                        strokeCap = Paint.Cap.ROUND
                    }
                    val r = width * 0.72f
                    canvas.drawLine(b.x - r, b.y, b.x + r, b.y, starPaint)
                    canvas.drawLine(b.x, b.y - r, b.x, b.y + r, starPaint)
                }
                else -> {
                    canvas.drawLine(a.x, a.y, b.x, b.y, paint)
                }
            }
        }
        canvasVersion++
    }

    fun stampAt(pt: Offset) {
        pushUndoSnapshot()
        val canvas = AndroidCanvas(baseBitmap)
        when (activeTool) {
            ArtTool.BUCKET -> {
                floodFillProtected(
                    bitmap = baseBitmap,
                    startX = pt.x.toInt().coerceIn(0, CANVAS_W - 1),
                    startY = pt.y.toInt().coerceIn(0, CANVAS_H - 1),
                    replacementColor = activeColor.toArgb()
                )
                playGentleChime(4)
            }
            ArtTool.STICKER -> {
                val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    textSize = 46f + brushSizeIndex * 22f
                    textAlign = Paint.Align.CENTER
                }
                buildSymmetryPoints(pt, activeSymmetry).forEach { sp ->
                    canvas.drawText(activeSticker, sp.x, sp.y + textPaint.textSize * 0.35f, textPaint)
                }
                playGentleChime(5)
            }
            ArtTool.SHAPE -> {
                val r = 28f + brushSizeIndex * 18f
                val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = activeColor.toArgb()
                    style = Paint.Style.FILL
                }
                val outlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = AndroidColor.rgb(36, 30, 78)
                    strokeWidth = 4f
                    style = Paint.Style.STROKE
                }
                buildSymmetryPoints(pt, activeSymmetry).forEach { sp ->
                    drawShapeOnCanvas(canvas, activeShape, sp.x, sp.y, r, fillPaint, outlinePaint)
                }
                playGentleChime(3)
            }
            else -> {
                paintSegment(pt, Offset(pt.x + 0.5f, pt.y + 0.5f))
                playGentleChime(0)
            }
        }
        canvasVersion++
    }

    val studioBody: @Composable (Boolean) -> Unit = { fullScreenMode ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8E8))
                .then(if (fullScreenMode) Modifier.windowInsetsPadding(WindowInsets.safeDrawing) else Modifier)
                .testTag("kids_art_studio_root")
        ) {
            val isLandscape = maxWidth > maxHeight
            val isCompactH = maxHeight < 500.dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = if (isCompactH) 6.dp else 10.dp, vertical = if (isCompactH) 4.dp else 6.dp),
                verticalArrangement = Arrangement.spacedBy(if (isCompactH) 4.dp else 6.dp)
            ) {
                // Top Action Header
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF2D2A5E),
                    contentColor = Color.White,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        IconButton(
                            onClick = {
                                if (fullScreenMode && onExitStudio != null) {
                                    isFullscreen = false
                                } else {
                                    isFullscreen = !isFullscreen
                                }
                            },
                            modifier = Modifier.testTag("art_studio_fullscreen_toggle")
                        ) {
                            Icon(
                                imageVector = if (fullScreenMode) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                                contentDescription = if (fullScreenMode) {
                                    if (isEs) "Salir de pantalla completa" else "Exit Fullscreen"
                                } else {
                                    if (isEs) "Pantalla completa" else "Fullscreen"
                                },
                                tint = Color(0xFFFFE066)
                            )
                        }

                        Text(
                            text = if (isEs) "🎨 Estudio de Arte Infantil" else "🎨 Kids Art Studio",
                            style = if (isCompactH) MaterialTheme.typography.labelLarge else MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = { performUndo() },
                            enabled = undoStack.isNotEmpty(),
                            modifier = Modifier.testTag("art_studio_undo_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = if (isEs) "Deshacer" else "Undo")
                        }
                        IconButton(
                            onClick = { performRedo() },
                            enabled = redoStack.isNotEmpty(),
                            modifier = Modifier.testTag("art_studio_redo_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Redo, contentDescription = if (isEs) "Rehacer" else "Redo")
                        }
                        IconButton(
                            onClick = { chimeSfxEnabled = !chimeSfxEnabled },
                            modifier = Modifier.testTag("art_studio_sfx_btn")
                        ) {
                            Icon(
                                imageVector = if (chimeSfxEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                                contentDescription = if (isEs) "Sonidos suaves" else "Gentle chime SFX"
                            )
                        }
                        IconButton(
                            onClick = {
                                galleryItems = KidsArtStudioRepository.loadGallery(context)
                                showGalleryDialog = true
                            },
                            modifier = Modifier.testTag("art_studio_gallery_btn")
                        ) {
                            Icon(Icons.Rounded.Collections, contentDescription = if (isEs) "Mi Galería" else "My Art Gallery")
                        }
                        IconButton(
                            onClick = {
                                val bgName = ArtBackgroundOptions.firstOrNull { it.id == activeBackgroundId }
                                    ?.let { if (isEs) it.labelEs else it.labelEn } ?: "Sacred Light"
                                val res = KidsArtStudioRepository.saveArtwork(
                                    context = context,
                                    bitmap = baseBitmap,
                                    title = bgName,
                                    artistName = Firebase.auth.currentUser?.displayName ?: (if (isEs) "Pequeño Artista" else "Young Artist"),
                                    backgroundId = activeBackgroundId,
                                    summary = "${activeTool.labelEn} • ${activeSymmetry.labelEn}",
                                    existingId = editingArtworkId
                                )
                                res.onSuccess { saved ->
                                    editingArtworkId = saved.id
                                    galleryItems = KidsArtStudioRepository.loadGallery(context)
                                    playGentleChime(5)
                                    statusBanner = if (isEs) "✓ ¡Guardado en Mi Galería sin conexión!" else "✓ Saved to offline My Art Gallery!"
                                }
                            },
                            modifier = Modifier.testTag("art_studio_save_btn")
                        ) {
                            Icon(Icons.Rounded.Save, contentDescription = if (isEs) "Guardar" else "Save", tint = Color(0xFF4ADE80))
                        }
                        IconButton(
                            onClick = {
                                KidsArtStudioRepository.sharePngExport(
                                    context = context,
                                    bitmap = baseBitmap,
                                    title = "SacredLight_KidsArt",
                                    isEs = isEs
                                )
                            },
                            modifier = Modifier.testTag("art_studio_export_png_btn")
                        ) {
                            Icon(Icons.Rounded.Download, contentDescription = if (isEs) "Exportar PNG" else "Export PNG")
                        }
                        IconButton(
                            onClick = {
                                shareTargetBitmap = baseBitmap.copy(Bitmap.Config.ARGB_8888, false)
                                val bgOpt = ArtBackgroundOptions.firstOrNull { it.id == activeBackgroundId }
                                shareDefaultTitle = if (isEs) {
                                    "Mi Dibujo: ${bgOpt?.labelEs ?: "Luz Sagrada"}"
                                } else {
                                    "My Painting: ${bgOpt?.labelEn ?: "Sacred Light"}"
                                }
                                showShareDialog = true
                            },
                            modifier = Modifier.testTag("art_studio_share_board_btn")
                        ) {
                            Icon(Icons.Rounded.Public, contentDescription = if (isEs) "Compartir al Muro" else "Share to Community Board", tint = Color(0xFFFFB703))
                        }
                    }
                }

                statusBanner?.let { msg ->
                    Surface(
                        color = Color(0xFFDCFCE7),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF166534),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                // Easel Canvas + Toolbars (adaptive side-by-side in Landscape, stacked in Portrait)
                val canvasPane: @Composable (Modifier) -> Unit = { boxMod ->
                    var boxSize by remember { mutableStateOf(IntSize(CANVAS_W, CANVAS_H)) }
                    var lastCanvasPt by remember { mutableStateOf<Offset?>(null) }

                    fun mapTouchToCanvas(touch: Offset): Offset {
                        val bw = boxSize.width.coerceAtLeast(1).toFloat()
                        val bh = boxSize.height.coerceAtLeast(1).toFloat()
                        val scale = min(bw / CANVAS_W.toFloat(), bh / CANVAS_H.toFloat())
                        val drawW = CANVAS_W * scale
                        val drawH = CANVAS_H * scale
                        val offsetX = (bw - drawW) / 2f
                        val offsetY = (bh - drawH) / 2f
                        val cx = ((touch.x - offsetX) / scale).coerceIn(0f, (CANVAS_W - 1).toFloat())
                        val cy = ((touch.y - offsetY) / scale).coerceIn(0f, (CANVAS_H - 1).toFloat())
                        return Offset(cx, cy)
                    }

                    Box(
                        modifier = boxMod
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFFE2E8F0))
                            .border(3.dp, Color(0xFF2D2A5E), RoundedCornerShape(18.dp))
                            .onSizeChanged { boxSize = it }
                            .pointerInput(activeTool, activeSymmetry, activeColor, brushSizeIndex, activeSticker, activeShape) {
                                detectTapGestures { offset ->
                                    stampAt(mapTouchToCanvas(offset))
                                }
                            }
                            .pointerInput(activeTool, activeSymmetry, activeColor, brushSizeIndex, activeShape) {
                                var lineEndPt: Offset? = null
                                detectDragGestures(
                                    onDragStart = { start ->
                                        if (activeTool != ArtTool.BUCKET && activeTool != ArtTool.STICKER) {
                                            pushUndoSnapshot()
                                            val pt = mapTouchToCanvas(start)
                                            lastCanvasPt = pt
                                            lineEndPt = pt
                                            if (activeTool != ArtTool.SHAPE && activeTool != ArtTool.LINE) {
                                                paintSegment(pt, Offset(pt.x + 0.5f, pt.y + 0.5f))
                                            }
                                        }
                                    },
                                    onDrag = { change, _ ->
                                        if (activeTool == ArtTool.LINE) {
                                            change.consume()
                                            lineEndPt = mapTouchToCanvas(change.position)
                                        } else if (activeTool != ArtTool.BUCKET && activeTool != ArtTool.STICKER && activeTool != ArtTool.SHAPE) {
                                            change.consume()
                                            val curr = mapTouchToCanvas(change.position)
                                            val prev = lastCanvasPt ?: curr
                                            paintSegment(prev, curr)
                                            lastCanvasPt = curr
                                        }
                                    },
                                    onDragEnd = {
                                        if (activeTool == ArtTool.LINE) {
                                            val s = lastCanvasPt
                                            val e = lineEndPt
                                            if (s != null && e != null) {
                                                paintSegment(s, e)
                                                playGentleChime(2)
                                            }
                                        } else if (activeTool == ArtTool.SHAPE) {
                                            lastCanvasPt?.let { startPt ->
                                                stampAt(startPt)
                                            }
                                        }
                                        lastCanvasPt = null
                                        lineEndPt = null
                                    },
                                    onDragCancel = {
                                        lastCanvasPt = null
                                        lineEndPt = null
                                    }
                                )
                            }
                            .testTag("kids_art_canvas"),
                        contentAlignment = Alignment.Center
                    ) {
                        val imgBitmap = remember(canvasVersion) { baseBitmap.asImageBitmap() }
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val scale = min(size.width / CANVAS_W.toFloat(), size.height / CANVAS_H.toFloat())
                            val drawW = (CANVAS_W * scale).toInt()
                            val drawH = (CANVAS_H * scale).toInt()
                            val ox = ((size.width - drawW) / 2f).toInt()
                            val oy = ((size.height - drawH) / 2f).toInt()
                            drawImage(
                                image = imgBitmap,
                                dstOffset = IntOffset(ox, oy),
                                dstSize = IntSize(drawW, drawH)
                            )
                        }
                    }
                }

                val controlsPane: @Composable (Modifier) -> Unit = { colMod ->
                    Column(
                        modifier = colMod.verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // 9 Creative Tools
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(ArtTool.entries) { tool ->
                                FilterChip(
                                    selected = activeTool == tool,
                                    onClick = {
                                        activeTool = tool
                                        playGentleChime(tool.ordinal)
                                    },
                                    label = { Text("${tool.emoji} ${if (isEs) tool.labelEs else tool.labelEn}") },
                                    modifier = Modifier.testTag("art_tool_${tool.name.lowercase()}")
                                )
                            }
                        }

                        // Contextual Sub-Selector: Shapes or 40 Stickers
                        if (activeTool == ArtTool.SHAPE) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(ArtShapeKind.entries) { shp ->
                                    FilterChip(
                                        selected = activeShape == shp,
                                        onClick = { activeShape = shp },
                                        label = { Text("${shp.emoji} ${if (isEs) shp.labelEs else shp.labelEn}") }
                                    )
                                }
                            }
                        } else if (activeTool == ArtTool.STICKER) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(FaithAndCreationStickers40) { stk ->
                                    Surface(
                                        onClick = {
                                            activeSticker = stk
                                            playGentleChime(2)
                                        },
                                        shape = CircleShape,
                                        color = if (activeSticker == stk) Color(0xFFFFB703) else Color.White,
                                        border = BorderStroke(
                                            if (activeSticker == stk) 2.5.dp else 1.dp,
                                            Color(0xFF2D2A5E)
                                        ),
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(text = stk, style = MaterialTheme.typography.titleMedium)
                                        }
                                    }
                                }
                            }
                        }

                        // Symmetry + 4 Brush Sizes + Custom Color
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            item {
                                FilterChip(
                                    selected = activeSymmetry != ArtSymmetry.OFF,
                                    onClick = {
                                        val entries = ArtSymmetry.entries
                                        activeSymmetry = entries[(activeSymmetry.ordinal + 1) % entries.size]
                                        playGentleChime(4)
                                    },
                                    label = {
                                        Text("🪟 ${if (isEs) activeSymmetry.labelEs else activeSymmetry.labelEn}")
                                    },
                                    modifier = Modifier.testTag("art_symmetry_toggle")
                                )
                            }
                            items(BrushSizeOptions.indices.toList()) { idx ->
                                val (lbl, _) = BrushSizeOptions[idx]
                                FilterChip(
                                    selected = brushSizeIndex == idx,
                                    onClick = { brushSizeIndex = idx },
                                    label = { Text(lbl, fontWeight = FontWeight.Bold) },
                                    modifier = Modifier.testTag("art_size_$lbl")
                                )
                            }
                            item {
                                FilterChip(
                                    selected = false,
                                    onClick = { showCustomColorDialog = true },
                                    label = { Text(if (isEs) "🎨 Color Libre" else "🎨 Custom Color") },
                                    modifier = Modifier.testTag("art_custom_color_btn")
                                )
                            }
                        }

                        // 18 Bright Color Swatches
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(BrightColorSwatches) { swatch ->
                                val selected = activeColor == swatch
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clickable {
                                            activeColor = swatch
                                            if (activeTool == ArtTool.ERASER) activeTool = ArtTool.MARKER
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(if (selected) 36.dp else 30.dp)
                                            .clip(CircleShape)
                                            .background(swatch)
                                            .border(
                                                width = if (selected) 3.dp else 1.5.dp,
                                                color = if (selected) Color(0xFF2D2A5E) else Color(0xFF94A3B8),
                                                shape = CircleShape
                                            )
                                    )
                                }
                            }
                        }

                        // 50 Sacred Coloring Pages (8 Categories) + Paper Backgrounds
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            item {
                                FilterChip(
                                    selected = activeBackgroundId.startsWith("cp_"),
                                    onClick = { show50ColoringPagesDialog = true },
                                    label = {
                                        Text(
                                            if (isEs) "📖 50 Páginas para Colorear (8 Cat.)"
                                            else "📖 50 Coloring Pages (8 Categories)",
                                            fontWeight = FontWeight.Bold
                                        )
                                    },
                                    modifier = Modifier.testTag("art_50_coloring_pages_btn")
                                )
                            }
                            items(ArtBackgroundOptions) { bg ->
                                FilterChip(
                                    selected = activeBackgroundId == bg.id,
                                    onClick = { applyBackground(bg.id) },
                                    label = { Text("${bg.emoji} ${if (isEs) bg.labelEs else bg.labelEn}") },
                                    modifier = Modifier.testTag("art_bg_${bg.id}")
                                )
                            }
                        }
                    }
                }

                if (isLandscape) {
                    Row(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        canvasPane(Modifier.weight(0.66f).fillMaxSize())
                        controlsPane(Modifier.weight(0.34f).fillMaxSize())
                    }
                } else {
                    canvasPane(
                        Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                    controlsPane(
                        Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                    )
                }
            }
        }
    }

    if (isFullscreen) {
        Dialog(
            onDismissRequest = { isFullscreen = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false
            )
        ) {
            BackHandler {
                isFullscreen = false
                onExitStudio?.invoke()
            }
            studioBody(true)
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .height(640.dp)
        ) {
            studioBody(false)
        }
    }

    if (show50ColoringPagesDialog) {
        val catPages = KidsColoringPages50Catalog.all50Pages.filter { it.category == selectedColoringCategory }
        AlertDialog(
            onDismissRequest = { show50ColoringPagesDialog = false },
            title = {
                Text(
                    if (isEs) "📖 50 Páginas Sagradas para Colorear (8 Categorías)"
                    else "📖 50 Sacred Coloring Pages (8 Categories)",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(ColoringPageCategory.entries) { cat ->
                            val cCount = KidsColoringPages50Catalog.all50Pages.count { it.category == cat }
                            FilterChip(
                                selected = selectedColoringCategory == cat,
                                onClick = { selectedColoringCategory = cat },
                                label = { Text("${cat.emoji} ${if (isEs) cat.labelEs else cat.labelEn} ($cCount)") },
                                modifier = Modifier.testTag("coloring_cat_${cat.name.lowercase()}")
                            )
                        }
                    }
                    catPages.forEach { page ->
                        OutlinedButton(
                            onClick = {
                                applyBackground(page.id)
                                show50ColoringPagesDialog = false
                                statusBanner = if (isEs) "🎨 Lista para colorear: ${page.titleEs}" else "🎨 Ready to color: ${page.titleEn}"
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("coloring_page_${page.id}")
                        ) {
                            Text("${page.emoji} ${if (isEs) page.titleEs else page.titleEn}")
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { show50ColoringPagesDialog = false }) {
                    Text(if (isEs) "Cerrar" else "Close")
                }
            }
        )
    }

    // Custom Color Picker Dialog
    if (showCustomColorDialog) {
        var hue by remember { mutableFloatStateOf(210f) }
        var sat by remember { mutableFloatStateOf(0.85f) }
        var light by remember { mutableFloatStateOf(0.92f) }
        val previewColor = Color(AndroidColor.HSVToColor(floatArrayOf(hue, sat, light)))
        AlertDialog(
            onDismissRequest = { showCustomColorDialog = false },
            title = { Text(if (isEs) "Selector de Color Personalizado" else "Custom Color Picker") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(previewColor)
                            .border(2.dp, Color(0xFF2D2A5E), RoundedCornerShape(14.dp))
                    )
                    Text(if (isEs) "Tono (Hue): ${hue.toInt()}°" else "Hue: ${hue.toInt()}°")
                    Slider(value = hue, onValueChange = { hue = it }, valueRange = 0f..360f)
                    Text(if (isEs) "Saturación: ${(sat * 100).toInt()}%" else "Saturation: ${(sat * 100).toInt()}%")
                    Slider(value = sat, onValueChange = { sat = it }, valueRange = 0.1f..1f)
                    Text(if (isEs) "Brillo: ${(light * 100).toInt()}%" else "Brightness: ${(light * 100).toInt()}%")
                    Slider(value = light, onValueChange = { light = it }, valueRange = 0.2f..1f)
                }
            },
            confirmButton = {
                Button(onClick = {
                    activeColor = previewColor
                    showCustomColorDialog = false
                }) {
                    Text(if (isEs) "Usar Color" else "Use Color")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCustomColorDialog = false }) {
                    Text(if (isEs) "Cancelar" else "Cancel")
                }
            }
        )
    }

    // Offline "My Art Gallery" Dialog
    if (showGalleryDialog) {
        AlertDialog(
            onDismissRequest = { showGalleryDialog = false },
            title = { Text(if (isEs) "🖼️ Mi Galería de Arte (${galleryItems.size})" else "🖼️ My Offline Art Gallery (${galleryItems.size})") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (galleryItems.isEmpty()) {
                        Text(
                            text = if (isEs) "¡Toca el botón Guardar para conservar tus dibujos aquí sin conexión!" else "Tap Save on the easel to keep your paintings here offline!",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        galleryItems.forEach { item ->
                            val thumb = remember(item.filePath) { KidsArtStudioRepository.loadBitmap(item.filePath) }
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    thumb?.let { bmp ->
                                        Image(
                                            bitmap = bmp.asImageBitmap(),
                                            contentDescription = item.title,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(110.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                        )
                                    }
                                    Text(item.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        FilledTonalButton(
                                            onClick = {
                                                val loaded = KidsArtStudioRepository.loadBitmap(item.filePath)
                                                if (loaded != null) {
                                                    pushUndoSnapshot()
                                                    AndroidCanvas(baseBitmap).drawBitmap(
                                                        Bitmap.createScaledBitmap(loaded, CANVAS_W, CANVAS_H, true),
                                                        0f,
                                                        0f,
                                                        null
                                                    )
                                                    activeBackgroundId = item.backgroundId
                                                    editingArtworkId = item.id
                                                    canvasVersion++
                                                    showGalleryDialog = false
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text(if (isEs) "Pintar" else "Re-Open")
                                        }
                                        Button(
                                            onClick = {
                                                val loaded = KidsArtStudioRepository.loadBitmap(item.filePath)
                                                if (loaded != null) {
                                                    shareTargetBitmap = loaded
                                                    shareDefaultTitle = item.title
                                                    showGalleryDialog = false
                                                    showShareDialog = true
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text(if (isEs) "Al Muro" else "Share")
                                        }
                                        IconButton(
                                            onClick = {
                                                galleryItems = KidsArtStudioRepository.deleteArtwork(context, item.id)
                                            }
                                        ) {
                                            Icon(Icons.Rounded.DeleteOutline, contentDescription = if (isEs) "Borrar" else "Delete")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showGalleryDialog = false }) {
                    Text(if (isEs) "Cerrar" else "Close")
                }
            }
        )
    }

    // 1-Tap Share Kids Artwork to Community Board Dialog (with Kindness Moderation!)
    if (showShareDialog && shareTargetBitmap != null) {
        var artTitle by remember(shareDefaultTitle) { mutableStateOf(shareDefaultTitle) }
        var artCaption by remember {
            mutableStateOf(
                if (isEs) "Dibujé esta obra con alegría para compartir el amor de Dios." else "I painted this artwork with joy to share God's love!"
            )
        }
        var artistNick by remember { mutableStateOf("") }
        var shareError by remember { mutableStateOf<String?>(null) }
        var isPublishing by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { if (!isPublishing) showShareDialog = false },
            title = { Text(if (isEs) "🎨 Compartir en el Muro Comunitario" else "🎨 Share Artwork to Community Board") },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = if (isEs) {
                            "Tu pintura se guardará en el Muro de Amabilidad para que las familias te envíen ánimos y pegatinas positivas."
                        } else {
                            "Your painting will appear on the Kindness-Moderated Community Board so families can send warm positive cheer stickers!"
                        },
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = artTitle,
                        onValueChange = { artTitle = it.take(100) },
                        label = { Text(if (isEs) "Título de la obra" else "Artwork Title") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = artistNick,
                        onValueChange = { artistNick = it.take(40) },
                        label = { Text(if (isEs) "Apodo del artista (sin apellidos ni correo)" else "Artist Nickname (first name only)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = artCaption,
                        onValueChange = { artCaption = it.take(240) },
                        label = { Text(if (isEs) "Mensaje amable sobre tu dibujo" else "Kind note about your painting") },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    shareError?.let { err ->
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = err,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = !isPublishing,
                    onClick = {
                        if (Firebase.auth.currentUser == null) {
                            showShareDialog = false
                            onRequestSignIn()
                            return@Button
                        }
                        val check = CommunityContentModerator.moderateKidsArtworkPost(
                            title = artTitle,
                            caption = artCaption,
                            artistNickname = artistNick
                        )
                        if (!check.allowed) {
                            shareError = if (isEs) check.reasonEs else check.reasonEn
                            return@Button
                        }
                        isPublishing = true
                        scope.launch {
                            val dataUrl = KidsArtStudioRepository.encodeForCommunityBoard(shareTargetBitmap!!)
                            val res = communityRepo.publishCommunityPost(
                                type = "kids-art",
                                title = artTitle,
                                content = artCaption,
                                artistNickname = artistNick,
                                artworkDataUrl = dataUrl,
                                artworkSummary = "${activeTool.labelEn} • ${activeSymmetry.labelEn}",
                                ageGroup = "kids",
                                isEs = isEs
                            )
                            isPublishing = false
                            res.onSuccess {
                                showShareDialog = false
                                playGentleChime(5)
                                statusBanner = if (isEs) "🎉 ¡Obra infantil compartida en el Muro Comunitario!" else "🎉 Kids artwork shared to the Community Board!"
                            }.onFailure { err ->
                                shareError = err.message
                            }
                        }
                    }
                ) {
                    Text(if (isPublishing) (if (isEs) "Enviando..." else "Sharing...") else (if (isEs) "Compartir" else "Share Now"))
                }
            },
            dismissButton = {
                TextButton(onClick = { if (!isPublishing) showShareDialog = false }) {
                    Text(if (isEs) "Cancelar" else "Cancel")
                }
            }
        )
    }
}

private fun buildSymmetryPoints(p: Offset, sym: ArtSymmetry): List<Offset> {
    val cx = CANVAS_W / 2f
    val cy = CANVAS_H / 2f
    return when (sym) {
        ArtSymmetry.OFF -> listOf(p)
        ArtSymmetry.MIRROR_2X -> listOf(p, Offset(CANVAS_W - p.x, p.y))
        ArtSymmetry.ROSE_8X -> {
            val dx = p.x - cx
            val dy = p.y - cy
            (0 until 8).map { i ->
                val angle = (i * PI / 4.0)
                val cosA = cos(angle).toFloat()
                val sinA = sin(angle).toFloat()
                Offset(cx + dx * cosA - dy * sinA, cy + dx * sinA + dy * cosA)
            }
        }
    }
}

private fun buildSymmetryPairs(p0: Offset, p1: Offset, sym: ArtSymmetry): List<Pair<Offset, Offset>> {
    val s0 = buildSymmetryPoints(p0, sym)
    val s1 = buildSymmetryPoints(p1, sym)
    return s0.zip(s1)
}

private fun drawShapeOnCanvas(
    canvas: AndroidCanvas,
    kind: ArtShapeKind,
    cx: Float,
    cy: Float,
    r: Float,
    fill: Paint,
    outline: Paint
) {
    when (kind) {
        ArtShapeKind.CIRCLE -> {
            canvas.drawCircle(cx, cy, r, fill)
            canvas.drawCircle(cx, cy, r, outline)
        }
        ArtShapeKind.SQUARE -> {
            val rect = RectF(cx - r, cy - r, cx + r, cy + r)
            canvas.drawRoundRect(rect, 12f, 12f, fill)
            canvas.drawRoundRect(rect, 12f, 12f, outline)
        }
        ArtShapeKind.CROSS -> {
            val arm = r * 0.34f
            val path = Path().apply {
                addRoundRect(RectF(cx - arm, cy - r, cx + arm, cy + r), 8f, 8f, Path.Direction.CW)
                addRoundRect(RectF(cx - r * 0.8f, cy - r * 0.45f, cx + r * 0.8f, cy + arm * 0.6f), 8f, 8f, Path.Direction.CW)
            }
            canvas.drawPath(path, fill)
            canvas.drawPath(path, outline)
        }
        ArtShapeKind.STAR -> {
            val path = Path()
            for (i in 0 until 10) {
                val rad = if (i % 2 == 0) r else r * 0.45f
                val angle = -PI / 2.0 + i * PI / 5.0
                val x = cx + (rad * cos(angle)).toFloat()
                val y = cy + (rad * sin(angle)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            canvas.drawPath(path, fill)
            canvas.drawPath(path, outline)
        }
        ArtShapeKind.HEART -> {
            val path = Path().apply {
                moveTo(cx, cy + r * 0.85f)
                cubicTo(cx - r * 1.25f, cy + r * 0.1f, cx - r * 0.95f, cy - r * 0.95f, cx, cy - r * 0.25f)
                cubicTo(cx + r * 0.95f, cy - r * 0.95f, cx + r * 1.25f, cy + r * 0.1f, cx, cy + r * 0.85f)
                close()
            }
            canvas.drawPath(path, fill)
            canvas.drawPath(path, outline)
        }
    }
}

private fun createCanvasWithBackground(bgId: String): Bitmap {
    val bmp = Bitmap.createBitmap(CANVAS_W, CANVAS_H, Bitmap.Config.ARGB_8888)
    drawBackgroundOntoCanvas(AndroidCanvas(bmp), bgId)
    return bmp
}

private fun drawBackgroundOntoCanvas(canvas: AndroidCanvas, bgId: String) {
    KidsColoringPages50Catalog.byId(bgId)?.let { sacredPage ->
        KidsColoringPages50Catalog.drawColoringPageOnto(canvas, sacredPage, CANVAS_W.toFloat(), CANVAS_H.toFloat())
        return
    }
    val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = AndroidColor.rgb(24, 24, 34)
        strokeWidth = 7f
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    when (bgId) {
        "parchment" -> canvas.drawColor(AndroidColor.rgb(249, 240, 218))
        "sky" -> {
            val p = Paint().apply {
                shader = LinearGradient(0f, 0f, 0f, CANVAS_H.toFloat(), AndroidColor.rgb(186, 230, 253), AndroidColor.rgb(254, 249, 195), Shader.TileMode.CLAMP)
            }
            canvas.drawRect(0f, 0f, CANVAS_W.toFloat(), CANVAS_H.toFloat(), p)
        }
        "starry" -> {
            val p = Paint().apply {
                shader = LinearGradient(0f, 0f, 0f, CANVAS_H.toFloat(), AndroidColor.rgb(18, 28, 64), AndroidColor.rgb(49, 46, 129), Shader.TileMode.CLAMP)
            }
            canvas.drawRect(0f, 0f, CANVAS_W.toFloat(), CANVAS_H.toFloat(), p)
            val starP = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = AndroidColor.rgb(254, 240, 138) }
            for (i in 0 until 42) {
                val sx = ((i * 197) % (CANVAS_W - 40)) + 20f
                val sy = ((i * 131) % (CANVAS_H - 120)) + 20f
                canvas.drawCircle(sx, sy, if (i % 4 == 0) 4.5f else 2.5f, starP)
            }
        }
        else -> canvas.drawColor(AndroidColor.WHITE)
    }

    // Procedural high-contrast black-outline coloring pages
    when (bgId) {
        "noah_ark" -> {
            // Rainbow arcs
            for (r in listOf(340f, 305f, 270f)) {
                canvas.drawArc(RectF(500f - r, 410f - r, 500f + r, 410f + r), 180f, 180f, false, linePaint)
            }
            // Ark hull & cabin
            val hull = Path().apply {
                moveTo(210f, 370f); lineTo(790f, 370f); lineTo(710f, 520f); lineTo(290f, 520f); close()
            }
            canvas.drawPath(hull, linePaint)
            canvas.drawRect(320f, 260f, 680f, 370f, linePaint)
            val roof = Path().apply { moveTo(295f, 260f); lineTo(500f, 195f); lineTo(705f, 260f); close() }
            canvas.drawPath(roof, linePaint)
            canvas.drawCircle(410f, 315f, 24f, linePaint)
            canvas.drawCircle(500f, 315f, 24f, linePaint)
            canvas.drawCircle(590f, 315f, 24f, linePaint)
            // Ocean waves
            val wave = Path().apply {
                moveTo(0f, 540f)
                var x = 0f
                while (x < CANVAS_W) {
                    quadTo(x + 50f, 510f, x + 100f, 540f)
                    x += 100f
                }
            }
            canvas.drawPath(wave, linePaint)
        }
        "rose_window" -> {
            val cx = 500f; val cy = 330f
            for (r in listOf(280f, 210f, 130f, 55f)) canvas.drawCircle(cx, cy, r, linePaint)
            for (i in 0 until 12) {
                val a = i * PI / 6.0
                canvas.drawLine(cx + (55f * cos(a)).toFloat(), cy + (55f * sin(a)).toFloat(), cx + (280f * cos(a)).toFloat(), cy + (280f * sin(a)).toFloat(), linePaint)
                val px = cx + (245f * cos(a + PI / 12.0)).toFloat()
                val py = cy + (245f * sin(a + PI / 12.0)).toFloat()
                canvas.drawCircle(px, py, 24f, linePaint)
            }
        }
        "little_lamb" -> {
            // Fluffy wool clouds body
            for ((x, y, r) in listOf(Triple(420f, 350f, 75f), Triple(500f, 320f, 80f), Triple(580f, 355f, 75f), Triple(500f, 405f, 80f))) {
                canvas.drawCircle(x, y, r, linePaint)
            }
            canvas.drawOval(RectF(285f, 290f, 405f, 395f), linePaint) // head
            canvas.drawOval(RectF(260f, 305f, 315f, 345f), linePaint) // ear
            canvas.drawCircle(335f, 330f, 8f, linePaint)
            // Legs + meadow hill
            canvas.drawRect(410f, 465f, 442f, 560f, linePaint)
            canvas.drawRect(548f, 465f, 580f, 560f, linePaint)
            canvas.drawArc(RectF(-100f, 535f, 1100f, 750f), 180f, 180f, false, linePaint)
            canvas.drawCircle(830f, 130f, 56f, linePaint) // sun
        }
        "guardian_angel" -> {
            canvas.drawOval(RectF(420f, 70f, 580f, 108f), linePaint) // halo
            canvas.drawCircle(500f, 190f, 68f, linePaint) // head
            val robe = Path().apply { moveTo(455f, 255f); lineTo(545f, 255f); lineTo(630f, 575f); lineTo(370f, 575f); close() }
            canvas.drawPath(robe, linePaint)
            // Wings
            canvas.drawOval(RectF(195f, 200f, 455f, 415f), linePaint)
            canvas.drawOval(RectF(545f, 200f, 805f, 415f), linePaint)
            // Heart in hands
            drawShapeOnCanvas(canvas, ArtShapeKind.HEART, 500f, 365f, 44f, Paint().apply { color = AndroidColor.WHITE }, linePaint)
        }
        "bethlehem_star" -> {
            drawShapeOnCanvas(canvas, ArtShapeKind.STAR, 500f, 185f, 115f, Paint().apply { color = AndroidColor.WHITE }, linePaint)
            // Stable + Manger
            val stable = Path().apply { moveTo(280f, 360f); lineTo(500f, 270f); lineTo(720f, 360f) }
            canvas.drawPath(stable, linePaint)
            canvas.drawLine(320f, 345f, 320f, 560f, linePaint)
            canvas.drawLine(680f, 345f, 680f, 560f, linePaint)
            canvas.drawRect(425f, 470f, 575f, 555f, linePaint)
            canvas.drawCircle(500f, 452f, 28f, linePaint)
            canvas.drawLine(80f, 560f, 920f, 560f, linePaint)
        }
        "dove_peace" -> {
            canvas.drawOval(RectF(340f, 275f, 660f, 445f), linePaint) // body
            canvas.drawCircle(340f, 280f, 52f, linePaint) // head
            val beak = Path().apply { moveTo(290f, 272f); lineTo(240f, 286f); lineTo(292f, 300f); close() }
            canvas.drawPath(beak, linePaint)
            // Raised wings
            canvas.drawOval(RectF(410f, 105f, 565f, 315f), linePaint)
            canvas.drawOval(RectF(515f, 130f, 685f, 320f), linePaint)
            // Olive branch
            canvas.drawLine(250f, 290f, 160f, 355f, linePaint)
            canvas.drawOval(RectF(145f, 315f, 195f, 345f), linePaint)
            canvas.drawOval(RectF(185f, 335f, 235f, 365f), linePaint)
        }
        "friendly_whale" -> {
            canvas.drawOval(RectF(210f, 235f, 710f, 495f), linePaint)
            val tail = Path().apply { moveTo(690f, 360f); lineTo(855f, 245f); lineTo(820f, 365f); lineTo(865f, 470f); close() }
            canvas.drawPath(tail, linePaint)
            canvas.drawCircle(320f, 340f, 16f, linePaint) // eye
            canvas.drawArc(RectF(240f, 365f, 405f, 445f), 15f, 145f, false, linePaint) // smile
            // Water spout
            canvas.drawArc(RectF(330f, 110f, 445f, 245f), 180f, 95f, false, linePaint)
            canvas.drawArc(RectF(445f, 110f, 560f, 245f), 265f, 95f, false, linePaint)
            canvas.drawLine(40f, 540f, 960f, 540f, linePaint)
        }
        "creation_garden" -> {
            // Tree of life
            canvas.drawRect(455f, 340f, 545f, 560f, linePaint)
            canvas.drawCircle(500f, 245f, 130f, linePaint)
            canvas.drawCircle(390f, 295f, 85f, linePaint)
            canvas.drawCircle(610f, 295f, 85f, linePaint)
            // Sun & flowers
            canvas.drawCircle(160f, 130f, 60f, linePaint)
            for (fx in listOf(220f, 330f, 690f, 810f)) {
                canvas.drawLine(fx, 480f, fx, 565f, linePaint)
                canvas.drawCircle(fx, 455f, 28f, linePaint)
            }
            canvas.drawLine(40f, 565f, 960f, 565f, linePaint)
        }
    }
}

/**
 * Fast iterative scanline flood-fill that respects dark coloring-page outlines (RGB < 70)
 * so kids can tap-fill inside Noah's Ark, Lamb, Rose Window, etc., cleanly without leaking!
 */
private fun floodFillProtected(bitmap: Bitmap, startX: Int, startY: Int, replacementColor: Int) {
    val w = bitmap.width
    val h = bitmap.height
    val pixels = IntArray(w * h)
    bitmap.getPixels(pixels, 0, w, 0, 0, w, h)

    val targetColor = pixels[startY * w + startX]
    if (targetColor == replacementColor) return
    if (isDarkOutlinePixel(targetColor)) return

    val tolerance = 48
    fun matchesTarget(c: Int): Boolean {
        if (isDarkOutlinePixel(c)) return false
        val dr = abs(AndroidColor.red(c) - AndroidColor.red(targetColor))
        val dg = abs(AndroidColor.green(c) - AndroidColor.green(targetColor))
        val db = abs(AndroidColor.blue(c) - AndroidColor.blue(targetColor))
        return dr <= tolerance && dg <= tolerance && db <= tolerance
    }

    val stack = IntArray(w * h)
    var sp = 0
    stack[sp++] = startY * w + startX
    val visited = BooleanArray(w * h)

    while (sp > 0) {
        val idx = stack[--sp]
        if (visited[idx]) continue
        visited[idx] = true
        if (!matchesTarget(pixels[idx])) continue
        pixels[idx] = replacementColor
        val x = idx % w
        val y = idx / w
        if (x > 0 && !visited[idx - 1]) stack[sp++] = idx - 1
        if (x + 1 < w && !visited[idx + 1]) stack[sp++] = idx + 1
        if (y > 0 && !visited[idx - w]) stack[sp++] = idx - w
        if (y + 1 < h && !visited[idx + w]) stack[sp++] = idx + w
    }
    bitmap.setPixels(pixels, 0, w, 0, 0, w, h)
}

private fun isDarkOutlinePixel(c: Int): Boolean {
    val r = AndroidColor.red(c)
    val g = AndroidColor.green(c)
    val b = AndroidColor.blue(c)
    return r < 72 && g < 72 && b < 72
}
