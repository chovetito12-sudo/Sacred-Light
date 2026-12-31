package com.example.ui.components

import android.content.Context
import android.view.KeyEvent as AndroidKeyEvent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.example.ui.theme.CandleGoldBright
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random

enum class FaithRacingGameId(
    val id: String,
    val emoji: String,
    val playerEmoji: String,
    val collectibleEmoji: String,
    val obstacleEmoji: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val virtueEn: String,
    val virtueEs: String,
    val skyTop: Color,
    val skyBottom: Color,
    val terrainColor: Color,
    val roadColor: Color,
    val stripeColor: Color,
    val accentColor: Color
) {
    CHARIOT_OF_LIGHT(
        id = "race_chariot_of_light",
        emoji = "🔥",
        playerEmoji = "🛞",
        collectibleEmoji = "📜",
        obstacleEmoji = "🌩️",
        titleEn = "Chariot of Light",
        titleEs = "Carroza de Luz",
        subtitleEn = "Race Elijah's golden sky chariot gathering radiant scrolls of wisdom!",
        subtitleEs = "¡Corre en la carroza dorada de Elías recogiendo pergaminos de luz!",
        virtueEn = "Zeal for Light",
        virtueEs = "Celo por la Luz",
        skyTop = Color(0xFF1E1B4B),
        skyBottom = Color(0xFFF59E0B),
        terrainColor = Color(0xFFFEF3C7),
        roadColor = Color(0xFF78350F),
        stripeColor = Color(0xFFFDE047),
        accentColor = Color(0xFFD97706)
    ),
    BETHLEHEM_STAR_DASH(
        id = "race_bethlehem_star_dash",
        emoji = "🌟",
        playerEmoji = "🐪",
        collectibleEmoji = "⭐",
        obstacleEmoji = "🪨",
        titleEn = "Bethlehem Star Dash",
        titleEs = "Carrera de la Estrella de Belén",
        subtitleEn = "Guide the Wise Men's starry caravan toward Bethlehem collecting golden stars!",
        subtitleEs = "¡Guía la caravana de los Reyes Magos hacia Belén recogiendo estrellas!",
        virtueEn = "Wonder & Joy",
        virtueEs = "Asombro y Gozo",
        skyTop = Color(0xFF0F172A),
        skyBottom = Color(0xFF312E81),
        terrainColor = Color(0xFFD9A05B),
        roadColor = Color(0xFF6B4F35),
        stripeColor = Color(0xFFFBBF24),
        accentColor = Color(0xFF4F46E5)
    ),
    NOAH_ARK_RIVER_RUN(
        id = "race_noah_ark_river_run",
        emoji = "🌈",
        playerEmoji = "⛵",
        collectibleEmoji = "🕊️",
        obstacleEmoji = "🪵",
        titleEn = "Noah's Ark River Run",
        titleEs = "Río del Arca de Noé",
        subtitleEn = "Steer Noah's Ark down shimmering rainbow rapids rescuing peaceful doves!",
        subtitleEs = "¡Dirige el Arca de Noé por los rápidos del arcoíris rescatando palomas!",
        virtueEn = "Peaceful Courage",
        virtueEs = "Valentía Pacífica",
        skyTop = Color(0xFF0369A1),
        skyBottom = Color(0xFF7DD3FC),
        terrainColor = Color(0xFF15803D),
        roadColor = Color(0xFF0284C7),
        stripeColor = Color(0xFFE0F2FE),
        accentColor = Color(0xFF0284C7)
    )
}

private data class RacingRoadObject(
    val lane: Int,      // -1 = left, 0 = center, +1 = right
    var z: Float,       // 0f = horizon, 1f = player plane
    val isGood: Boolean
)

private object FaithRacingScores {
    private const val PREFS = "sacred_light_faith_racing_scores_v36"
    fun loadBest(context: Context, gameId: String): Int {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt("best_$gameId", 0)
    }
    fun saveBest(context: Context, gameId: String, score: Int): Int {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val prev = prefs.getInt("best_$gameId", 0)
        val best = maxOf(prev, score)
        if (best > prev) prefs.edit().putInt("best_$gameId", best).apply()
        return best
    }
}

/**
 * 3 Smooth 60fps 2.5D Faith Racing Games section — brings Kids Mode to 31 total games!
 */
@Composable
fun KidsFaithRacingShowcaseSection(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageCleared: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var activeRace by remember { mutableStateOf<FaithRacingGameId?>(null) }
    var refreshTick by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier.fillMaxWidth().testTag("kids_faith_racing_section"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)),
            border = BorderStroke(2.dp, CandleGoldBright),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Flag, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    Text(
                        text = if (isEs) "🏁 3 Juegos de Carreras 2.5D de Fe (60fps) • Total: 31 Juegos"
                        else "🏁 3 Smooth 2.5D Faith Racing Games (60fps) • 31 Total Kids Games",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
                Text(
                    text = if (isEs) {
                        "Carreras alegres en carretera 2.5D con turbo de luz, controles táctiles, flechas y mando Bluetooth/USB (¡100% sin conexión y familiar!)."
                    } else {
                        "Smooth 2.5D perspective road racing with Light Boost turbo, swipe steering, on-screen buttons, and Bluetooth/USB Gamepad support (100% offline & family-friendly!)."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }

        FaithRacingGameId.entries.forEach { game ->
            val best = remember(game.id, refreshTick) { FaithRacingScores.loadBest(context, game.id) }
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, game.accentColor.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeRace = game }
                    .testTag("faith_racing_card_${game.id}")
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = game.accentColor.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(game.emoji, style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = if (isEs) game.titleEs else game.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isEs) game.subtitleEs else game.subtitleEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (best > 0) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(14.dp))
                                Text(
                                    text = if (isEs) "Mejor puntaje: $best" else "Best score: $best",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309)
                                )
                            }
                        }
                    }
                    Button(
                        onClick = { activeRace = game },
                        colors = ButtonDefaults.buttonColors(containerColor = game.accentColor),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("play_race_${game.id}")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Correr" else "Race")
                    }
                }
            }
        }
    }

    val current = activeRace
    if (current != null) {
        FaithRacingFullscreenDialog(
            game = current,
            isEs = isEs,
            onScoreSaved = { points, totalScore, laps ->
                FaithRacingScores.saveBest(context, current.id, totalScore)
                refreshTick++
                onRecordPoints(current.id, points, totalScore, laps)
                if (totalScore >= 80) {
                    onEarnVirtue(if (isEs) current.virtueEs else current.virtueEn)
                }
            },
            onDismiss = { activeRace = null }
        )
    }
}

@Composable
private fun FaithRacingFullscreenDialog(
    game: FaithRacingGameId,
    isEs: Boolean,
    onScoreSaved: (pointsEarned: Int, runTotalScore: Int, lapsCleared: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    var playerLane by remember(game) { mutableFloatStateOf(0f) } // -1f .. +1f smooth lerp
    var targetLane by remember(game) { mutableIntStateOf(0) }    // -1, 0, +1
    var score by remember(game) { mutableIntStateOf(0) }
    var hearts by remember(game) { mutableIntStateOf(3) }
    var distanceMeters by remember(game) { mutableFloatStateOf(0f) }
    var boostTimer by remember(game) { mutableFloatStateOf(0f) }
    var roadPhase by remember(game) { mutableFloatStateOf(0f) }
    var curveOffset by remember(game) { mutableFloatStateOf(0f) }
    var isGameOver by remember(game) { mutableStateOf(false) }
    var spawnAccumulator by remember(game) { mutableFloatStateOf(0f) }
    val roadObjects = remember(game) { mutableStateListOf<RacingRoadObject>() }

    fun resetRace() {
        playerLane = 0f
        targetLane = 0
        score = 0
        hearts = 3
        distanceMeters = 0f
        boostTimer = 0f
        roadPhase = 0f
        curveOffset = 0f
        spawnAccumulator = 0f
        roadObjects.clear()
        isGameOver = false
    }

    LaunchedEffect(Unit) {
        runCatching { focusRequester.requestFocus() }
    }

    // 60fps smooth 2.5D racing loop
    LaunchedEffect(game, isGameOver) {
        if (isGameOver) return@LaunchedEffect
        var lastNanos = 0L
        while (!isGameOver) {
            withFrameNanos { now ->
                if (lastNanos == 0L) {
                    lastNanos = now
                    return@withFrameNanos
                }
                val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = now

                val speedMult = if (boostTimer > 0f) 1.65f else 1.0f
                if (boostTimer > 0f) boostTimer = (boostTimer - dt).coerceAtLeast(0f)

                val baseSpeed = (0.58f + (distanceMeters / 1600f).coerceAtMost(0.45f)) * speedMult
                roadPhase = (roadPhase + dt * baseSpeed * 5.2f) % 1f
                distanceMeters += dt * baseSpeed * 75f
                curveOffset = sin(distanceMeters * 0.014f) * 0.22f

                // Smoothly glide vehicle toward target lane
                playerLane += (targetLane.toFloat() - playerLane) * (dt * 14f).coerceAtMost(1f)

                // Spawn road objects
                spawnAccumulator += dt * speedMult
                if (spawnAccumulator >= 0.72f) {
                    spawnAccumulator = 0f
                    val lane = listOf(-1, 0, 1).random()
                    val isGood = Random.nextFloat() < 0.68f
                    roadObjects.add(RacingRoadObject(lane = lane, z = 0.04f, isGood = isGood))
                }

                // Advance objects & handle collisions near z = 0.88..0.98
                val iter = roadObjects.listIterator()
                while (iter.hasNext()) {
                    val obj = iter.next()
                    obj.z += dt * baseSpeed * 0.82f
                    if (obj.z in 0.84f..0.98f && abs(obj.lane - playerLane) < 0.48f) {
                        if (obj.isGood) {
                            score += if (boostTimer > 0f) 25 else 15
                            runCatching {
                                MidiSynthPlayer.playNote(72 + (score % 12), MidiInstrument.CELESTIAL_HARP, 110)
                            }
                        } else {
                            if (boostTimer <= 0f) {
                                hearts = (hearts - 1).coerceAtLeast(0)
                                runCatching {
                                    MidiSynthPlayer.playNote(48, MidiInstrument.GRAND_PIANO, 140)
                                }
                                if (hearts == 0) {
                                    isGameOver = true
                                    onScoreSaved(score, score, (distanceMeters / 250f).toInt().coerceAtLeast(1))
                                }
                            }
                        }
                        iter.remove()
                    } else if (obj.z > 1.12f) {
                        iter.remove()
                    }
                }
            }
        }
    }

    Dialog(
        onDismissRequest = {
            if (score > 0) onScoreSaved(score, score, (distanceMeters / 250f).toInt().coerceAtLeast(1))
            onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        BackHandler {
            if (score > 0) onScoreSaved(score, score, (distanceMeters / 250f).toInt().coerceAtLeast(1))
            onDismiss()
        }
        Surface(
            color = Color(0xFF0A0F1E),
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { ev ->
                    if (ev.type == KeyEventType.KeyDown) {
                        when (ev.nativeKeyEvent.keyCode) {
                            AndroidKeyEvent.KEYCODE_DPAD_LEFT, AndroidKeyEvent.KEYCODE_A -> {
                                targetLane = (targetLane - 1).coerceAtLeast(-1)
                                true
                            }
                            AndroidKeyEvent.KEYCODE_DPAD_RIGHT, AndroidKeyEvent.KEYCODE_D -> {
                                targetLane = (targetLane + 1).coerceAtMost(1)
                                true
                            }
                            AndroidKeyEvent.KEYCODE_BUTTON_A, AndroidKeyEvent.KEYCODE_SPACE -> {
                                boostTimer = 1.8f
                                true
                            }
                            else -> false
                        }
                    } else false
                }
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top HUD
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF111827))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${game.emoji} ${if (isEs) game.titleEs else game.titleEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${if (isEs) "Puntos" else "Score"}: $score  •  ${distanceMeters.toInt()}m  •  ${"❤️".repeat(hearts)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CandleGoldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(
                        onClick = {
                            if (score > 0) onScoreSaved(score, score, (distanceMeters / 250f).toInt().coerceAtLeast(1))
                            onDismiss()
                        },
                        modifier = Modifier.testTag("faith_racing_close_btn")
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Cerrar carrera" else "Close race", tint = Color.White)
                    }
                }

                // 2.5D Perspective Racing Canvas
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .pointerInput(game) {
                            var accumDx = 0f
                            detectHorizontalDragGestures(
                                onDragEnd = { accumDx = 0f }
                            ) { _, dragAmount ->
                                accumDx += dragAmount
                                if (accumDx > 48f) {
                                    targetLane = (targetLane + 1).coerceAtMost(1)
                                    accumDx = 0f
                                } else if (accumDx < -48f) {
                                    targetLane = (targetLane - 1).coerceAtLeast(-1)
                                    accumDx = 0f
                                }
                            }
                        }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val horizonY = h * 0.34f

                        // Sky gradient
                        drawRect(
                            brush = Brush.verticalGradient(listOf(game.skyTop, game.skyBottom)),
                            topLeft = Offset.Zero,
                            size = Size(w, horizonY)
                        )
                        // Horizon glowing sun/star
                        val horizonCenterX = w * 0.5f + curveOffset * w * 0.45f
                        drawCircle(
                            color = CandleGoldBright.copy(alpha = 0.85f),
                            radius = w * 0.08f,
                            center = Offset(horizonCenterX, horizonY * 0.58f)
                        )
                        // Terrain ground
                        drawRect(
                            color = game.terrainColor,
                            topLeft = Offset(0f, horizonY),
                            size = Size(w, h - horizonY)
                        )

                        // 2.5D Perspective Road Trapezoid with dynamic curve
                        val topHalfW = w * 0.09f
                        val botHalfW = w * 0.46f
                        val roadPath = Path().apply {
                            moveTo(horizonCenterX - topHalfW, horizonY)
                            lineTo(horizonCenterX + topHalfW, horizonY)
                            lineTo(w * 0.5f + botHalfW, h)
                            lineTo(w * 0.5f - botHalfW, h)
                            close()
                        }
                        drawPath(roadPath, color = game.roadColor)

                        // Animated perspective stripes & lane dividers
                        val slices = 14
                        for (i in 0 until slices) {
                            val z0 = ((i + roadPhase) / slices).coerceIn(0.01f, 1f)
                            val z1 = ((i + 0.55f + roadPhase) / slices).coerceIn(0.01f, 1f)
                            val p0 = z0 * z0
                            val p1 = z1 * z1
                            val y0 = horizonY + (h - horizonY) * p0
                            val y1 = horizonY + (h - horizonY) * p1
                            val cx0 = horizonCenterX + (w * 0.5f - horizonCenterX) * p0
                            val cx1 = horizonCenterX + (w * 0.5f - horizonCenterX) * p1
                            val hw0 = topHalfW + (botHalfW - topHalfW) * p0
                            val hw1 = topHalfW + (botHalfW - topHalfW) * p1

                            // Left & Right road lane dividers
                            for (laneDiv in listOf(-0.33f, 0.33f)) {
                                drawLine(
                                    color = game.stripeColor.copy(alpha = 0.8f),
                                    start = Offset(cx0 + hw0 * laneDiv, y0),
                                    end = Offset(cx1 + hw1 * laneDiv, y1),
                                    strokeWidth = (2f + p1 * 5f)
                                )
                            }
                        }

                        // Draw depth-sorted collectibles & obstacles
                        val emojiPaint = android.graphics.Paint().apply {
                            textAlign = android.graphics.Paint.Align.CENTER
                            isAntiAlias = true
                        }
                        roadObjects.sortedBy { it.z }.forEach { obj ->
                            val p = (obj.z * obj.z).coerceIn(0.01f, 1.2f)
                            val y = horizonY + (h - horizonY) * p
                            val cx = horizonCenterX + (w * 0.5f - horizonCenterX) * p
                            val hw = topHalfW + (botHalfW - topHalfW) * p
                            val x = cx + obj.lane * (hw * 0.62f)
                            val radius = (12f + p * 34f)

                            drawCircle(
                                color = if (obj.isGood) CandleGoldBright.copy(alpha = 0.38f) else Color(0xFFDC2626).copy(alpha = 0.35f),
                                radius = radius,
                                center = Offset(x, y)
                            )
                            emojiPaint.textSize = (20f + p * 46f)
                            drawContext.canvas.nativeCanvas.drawText(
                                if (obj.isGood) game.collectibleEmoji else game.obstacleEmoji,
                                x,
                                y + emojiPaint.textSize * 0.34f,
                                emojiPaint
                            )
                        }

                        // Player vehicle at bottom center
                        val playerY = h * 0.86f
                        val playerX = w * 0.5f + playerLane * (botHalfW * 0.62f)
                        if (boostTimer > 0f) {
                            drawCircle(
                                color = CandleGoldBright.copy(alpha = 0.55f),
                                radius = 56f,
                                center = Offset(playerX, playerY)
                            )
                        }
                        drawRoundRect(
                            color = game.accentColor,
                            topLeft = Offset(playerX - 42f, playerY - 26f),
                            size = Size(84f, 52f),
                            cornerRadius = CornerRadius(18f, 18f)
                        )
                        emojiPaint.textSize = 56f
                        drawContext.canvas.nativeCanvas.drawText(
                            game.playerEmoji,
                            playerX,
                            playerY + 18f,
                            emojiPaint
                        )
                    }

                    if (isGameOver) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.72f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Card(
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                modifier = Modifier.padding(24.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "🏆 ¡Gran Carrera de Luz!" else "🏆 Great Race of Light!",
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Text(
                                        text = if (isEs) "Puntaje: $score  •  Distancia: ${distanceMeters.toInt()}m"
                                        else "Score: $score  •  Distance: ${distanceMeters.toInt()}m",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Button(
                                            onClick = { resetRace() },
                                            modifier = Modifier.testTag("faith_racing_play_again_btn")
                                        ) {
                                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(if (isEs) "Correr de Nuevo" else "Race Again")
                                        }
                                        FilledTonalButton(onClick = onDismiss) {
                                            Text(if (isEs) "Salir" else "Exit")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Bottom Touch Steering & Light Boost Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF111827))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { targetLane = (targetLane - 1).coerceAtLeast(-1) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(52.dp).weight(1f).testTag("race_steer_left_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = if (isEs) "Izquierda" else "Steer Left")
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Izq" else "Left")
                    }
                    Spacer(Modifier.width(10.dp))
                    Button(
                        onClick = { boostTimer = 1.8f },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(52.dp).weight(1f).testTag("race_turbo_btn")
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Luz Turbo" else "Light Boost")
                    }
                    Spacer(Modifier.width(10.dp))
                    Button(
                        onClick = { targetLane = (targetLane + 1).coerceAtMost(1) },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(52.dp).weight(1f).testTag("race_steer_right_btn")
                    ) {
                        Text(if (isEs) "Der" else "Right")
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = if (isEs) "Derecha" else "Steer Right")
                    }
                }
            }
        }
    }
}
