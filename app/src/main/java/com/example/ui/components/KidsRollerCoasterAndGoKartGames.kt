package com.example.ui.components

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

enum class SacredCoasterTrack(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val skyTop: Color,
    val skyBottom: Color,
    val railColor: Color,
    val accentColor: Color,
    val emoji: String,
    val waveFreq: Float,
    val waveAmp: Float
) {
    GALILEE(
        "coaster_galilee",
        "Sea of Galilee Wave Coaster",
        "Montaña Rusa del Mar de Galilea",
        "Breezy lakeside hills & shimmering golden stars!",
        "¡Colinas junto al lago y estrellas doradas!",
        Color(0xFF0D47A1),
        Color(0xFF4FC3F7),
        Color(0xFFFFD54F),
        Color(0xFF26C6DA),
        "🌊",
        1.15f,
        0.22f
    ),
    NOAHS_ARK(
        "coaster_noahs_ark",
        "Noah's Ark Rainbow Loop",
        "Rizo Arcoíris del Arca de Noé",
        "Double rainbow drops with doves & cheerful chimes!",
        "¡Caídas de arcoíris con palomas y campanas!",
        Color(0xFF1565C0),
        Color(0xFFA5D6A7),
        Color(0xFFFF7043),
        Color(0xFF66BB6A),
        "🌈",
        1.45f,
        0.26f
    ),
    TEPEYAC(
        "coaster_tepeyac",
        "Tepeyac Rose Mountain",
        "Montaña de Rosas del Tepeyac",
        "Dawn rose petals & sweeping golden valleys!",
        "¡Pétalos de rosas al alba y valles dorados!",
        Color(0xFF4A148C),
        Color(0xFFF48FB1),
        Color(0xFFFFC107),
        Color(0xFFEC407A),
        "🌹",
        1.30f,
        0.24f
    ),
    LOURDES(
        "coaster_lourdes",
        "Lourdes Starlight Express",
        "Expreso Estelar de Lourdes",
        "Sparkling mountain spring & lantern fireflies!",
        "¡Manantial brillante y luciérnagas de luz!",
        Color(0xFF0B193D),
        Color(0xFF3949AB),
        Color(0xFF81D4FA),
        Color(0xFFFFEE58),
        "✨",
        1.60f,
        0.25f
    )
}

enum class GoKartRacerPalette(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val bodyColor: Color,
    val trimColor: Color,
    val emoji: String
) {
    LEO("kart_leo", "Leo Star Turbo", "Leo Turbo Estrella", Color(0xFF00897B), Color(0xFFFFD54F), "⭐"),
    MAYA("kart_maya", "Maya Butterfly Kart", "Maya Kart Mariposa", Color(0xFF7E57C2), Color(0xFFFFEE58), "🦋"),
    CHARLIE("kart_charlie", "Charlie Cloud Wing", "Charlie Ala de Nube", Color(0xFF0288D1), Color(0xFFFFCA28), "🌈"),
    MIKE("kart_mike", "Mike Sunbeam Racer", "Mike Rayo de Sol", Color(0xFF2E7D32), Color(0xFFFFD54F), "☀️"),
    ROSITA("kart_rosita", "Rosita Bubble Splash", "Rosita Burbuja Rosa", Color(0xFFEC407A), Color(0xFF4DD0E1), "🫧"),
    PRISCILLY("kart_priscilly", "Priscilly Lily Glide", "Priscilly Lirio Veloz", Color(0xFFE91E63), Color(0xFFFFF59D), "🌷")
}

private object GoKartLeaderboardStore {
    private const val PREF = "sacred_light_gokart_leaderboard"
    private const val KEY_BEST_TIME = "best_3lap_sec"
    private const val KEY_BEST_RACER = "best_racer_name"
    private const val KEY_WINS = "championship_wins"

    data class Record(val bestSeconds: Float, val bestRacer: String, val wins: Int)

    fun load(context: Context): Record {
        val sp = context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        return Record(
            bestSeconds = sp.getFloat(KEY_BEST_TIME, 0f),
            bestRacer = sp.getString(KEY_BEST_RACER, "") ?: "",
            wins = sp.getInt(KEY_WINS, 0)
        )
    }

    fun recordFinish(context: Context, seconds: Float, racerName: String, won: Boolean): Record {
        val cur = load(context)
        val bestSec = if (cur.bestSeconds <= 0f || seconds < cur.bestSeconds) seconds else cur.bestSeconds
        val bestName = if (cur.bestSeconds <= 0f || seconds < cur.bestSeconds) racerName else cur.bestRacer
        val wins = cur.wins + if (won) 1 else 0
        context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
            .putFloat(KEY_BEST_TIME, bestSec)
            .putString(KEY_BEST_RACER, bestName)
            .putInt(KEY_WINS, wins)
            .apply()
        return Record(bestSec, bestName, wins)
    }
}

/**
 * Showcase launcher card embedded in the Kids Games Hub providing instant launch for:
 * 1. Theme Park Roller Coaster Game (4 sacred tracks: Galilee, Noah's Ark, Tepeyac, Lourdes)
 * 2. Top-Down Go-Kart Championship Racing Game (6 selectable avatar palettes + local leaderboard)
 */
@Composable
fun KidsRollerCoasterAndGoKartShowcase(
    isEs: Boolean,
    onScoreSaved: (gameId: String, points: Int, score: Int, stage: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeCoasterTrack by remember { mutableStateOf<SacredCoasterTrack?>(null) }
    var activeGoKartPalette by remember { mutableStateOf<GoKartRacerPalette?>(null) }
    var selectedPalette by remember { mutableStateOf(GoKartRacerPalette.LEO) }
    val context = LocalContext.current
    var leaderboard by remember { mutableStateOf(GoKartLeaderboardStore.load(context)) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_coaster_and_gokart_showcase"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Theme Park Roller Coaster Card (4 Sacred Tracks)
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(2.dp, Color(0xFFFF7043).copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFFF7043).copy(alpha = 0.14f), MaterialTheme.colorScheme.surface)
                        )
                    )
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isEs) "🎢 Montaña Rusa del Parque Sagrado (4 Pistas)" else "🎢 Sacred Theme Park Roller Coaster (4 Tracks)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = if (isEs) "Galilea, Arca de Noé, Tepeyac y Lourdes — ¡Salta, acelera y recoge estrellas a 60fps!" else "Galilee, Noah's Ark, Tepeyac & Lourdes — Boost, jump & collect shining stars at 60fps!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(SacredCoasterTrack.entries, key = { it.id }) { track ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = track.skyTop),
                            border = BorderStroke(1.5.dp, track.railColor),
                            modifier = Modifier
                                .width(176.dp)
                                .testTag("coaster_track_card_${track.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "${track.emoji} ${if (isEs) track.titleEs else track.titleEn}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 2
                                )
                                Text(
                                    text = if (isEs) track.subtitleEs else track.subtitleEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.85f),
                                    maxLines = 2
                                )
                                FilledTonalButton(
                                    onClick = { activeCoasterTrack = track },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Text(if (isEs) "Subir" else "Ride!", maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. Top-Down Go-Kart Championship Racing Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(2.dp, Color(0xFF00897B).copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF00897B).copy(alpha = 0.14f), MaterialTheme.colorScheme.surface)
                        )
                    )
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "🏎️ Campeonato Go-Kart Vista Aérea" else "🏎️ Top-Down Go-Kart Championship",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = if (isEs) "Elige tu piloto favorito, corre 3 vueltas y marca récord local." else "Pick your favorite racer palette, race 3 laps & set the local record!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (leaderboard.bestSeconds > 0f) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFFF8E1),
                            border = BorderStroke(1.dp, Color(0xFFFFB300))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFFF57C00), modifier = Modifier.size(16.dp))
                                Text(
                                    text = "${String.format("%.1f", leaderboard.bestSeconds)}s (${leaderboard.wins}🏆)",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF5D4037)
                                )
                            }
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(GoKartRacerPalette.entries, key = { it.id }) { pal ->
                        FilterChip(
                            selected = selectedPalette == pal,
                            onClick = { selectedPalette = pal },
                            label = { Text("${pal.emoji} ${if (isEs) pal.nameEs else pal.nameEn}", maxLines = 1) }
                        )
                    }
                }

                Button(
                    onClick = { activeGoKartPalette = selectedPalette },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("launch_gokart_championship_btn")
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "¡Iniciar Carrera Go-Kart (3 Vueltas)!" else "Start Go-Kart Championship (3 Laps)!"
                    )
                }
            }
        }
    }

    activeCoasterTrack?.let { track ->
        SacredRollerCoasterGameDialog(
            track = track,
            isEs = isEs,
            onDismiss = { activeCoasterTrack = null },
            onScoreSaved = { pts, score, stage ->
                onScoreSaved(track.id, pts, score, stage)
            }
        )
    }

    activeGoKartPalette?.let { pal ->
        TopDownGoKartChampionshipDialog(
            palette = pal,
            isEs = isEs,
            onDismiss = { activeGoKartPalette = null },
            onFinishRace = { seconds, won ->
                leaderboard = GoKartLeaderboardStore.recordFinish(
                    context = context,
                    seconds = seconds,
                    racerName = if (isEs) pal.nameEs else pal.nameEn,
                    won = won
                )
                val pts = if (won) 180 else 95
                onScoreSaved("kids_gokart_championship", pts, pts, if (won) 3 else 1)
            }
        )
    }
}

@Composable
private fun SacredRollerCoasterGameDialog(
    track: SacredCoasterTrack,
    isEs: Boolean,
    onDismiss: () -> Unit,
    onScoreSaved: (Int, Int, Int) -> Unit
) {
    var trackProgress by remember(track) { mutableFloatStateOf(0f) }
    var cartJumpOffset by remember(track) { mutableFloatStateOf(0f) }
    var cartJumpVel by remember(track) { mutableFloatStateOf(0f) }
    var boostTimer by remember(track) { mutableFloatStateOf(0f) }
    var starsCollected by remember(track) { mutableIntStateOf(0) }
    var rideFinished by remember(track) { mutableStateOf(false) }
    var collectedStarIndices by remember(track) { mutableStateOf(setOf<Int>()) }

    val starPositions = remember(track) {
        (1..20).map { i ->
            val xPos = i * 0.95f
            val highJump = i % 3 == 0
            Pair(xPos, if (highJump) 76f else 18f)
        }
    }

    LaunchedEffect(track, rideFinished) {
        if (rideFinished) return@LaunchedEffect
        var lastNs = 0L
        while (!rideFinished) {
            withFrameNanos { now ->
                val dt = if (lastNs == 0L) 0.016f else ((now - lastNs) / 1_000_000_000f).coerceIn(0.004f, 0.05f)
                lastNs = now

                val speed = if (boostTimer > 0f) 2.55f else 1.45f
                if (boostTimer > 0f) boostTimer = (boostTimer - dt).coerceAtLeast(0f)
                trackProgress += dt * speed

                if (cartJumpOffset > 0f || cartJumpVel != 0f) {
                    cartJumpOffset += cartJumpVel * dt
                    cartJumpVel -= 460f * dt
                    if (cartJumpOffset <= 0f) {
                        cartJumpOffset = 0f
                        cartJumpVel = 0f
                    }
                }

                // Check star pickups
                starPositions.forEachIndexed { idx, (sx, sy) ->
                    if (idx !in collectedStarIndices && abs(sx - trackProgress) < 0.28f && abs(sy - cartJumpOffset) < 52f) {
                        collectedStarIndices = collectedStarIndices + idx
                        starsCollected += 1
                        runCatching { MidiSynthPlayer.playNote(72 + (starsCollected % 12), MidiInstrument.CELESTIAL_HARP, 110) }
                    }
                }

                if (trackProgress >= 20.4f) {
                    rideFinished = true
                    val finalScore = starsCollected * 15 + 50
                    onScoreSaved(finalScore, finalScore, 1)
                }
            }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("roller_coaster_game_dialog"),
            color = track.skyTop
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${track.emoji} ${if (isEs) track.titleEs else track.titleEn}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "⭐ $starsCollected / 20  •  ${((trackProgress / 20.4f) * 100).toInt().coerceIn(0, 100)}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFFFE082)
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close", tint = Color.White)
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(22.dp))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawRect(Brush.verticalGradient(listOf(track.skyTop, track.skyBottom)))

                        // Track height function
                        fun railYAt(worldX: Float): Float {
                            val base = size.height * 0.64f
                            val wave = sin(worldX * track.waveFreq) * size.height * track.waveAmp +
                                cos(worldX * 0.55f) * size.height * 0.08f
                            return (base + wave).coerceIn(size.height * 0.28f, size.height * 0.84f)
                        }

                        // Draw support beams
                        val cartScreenX = size.width * 0.28f
                        val pxPerUnit = size.width * 0.28f
                        val startUnit = trackProgress - 1.2f
                        val endUnit = trackProgress + 4.0f
                        var beamX = kotlin.math.floor(startUnit * 2f) / 2f
                        while (beamX <= endUnit) {
                            val sx = cartScreenX + (beamX - trackProgress) * pxPerUnit
                            val ry = railYAt(beamX)
                            drawLine(
                                color = Color.White.copy(alpha = 0.22f),
                                start = Offset(sx, ry),
                                end = Offset(sx, size.height),
                                strokeWidth = 5f
                            )
                            beamX += 0.5f
                        }

                        // Draw roller coaster rail path
                        val path = Path()
                        val steps = 64
                        for (i in 0..steps) {
                            val u = startUnit + (endUnit - startUnit) * (i / steps.toFloat())
                            val sx = cartScreenX + (u - trackProgress) * pxPerUnit
                            val ry = railYAt(u)
                            if (i == 0) path.moveTo(sx, ry) else path.lineTo(sx, ry)
                        }
                        drawPath(path, color = track.railColor, style = Stroke(width = 14f, cap = StrokeCap.Round))
                        drawPath(path, color = Color.White.copy(alpha = 0.7f), style = Stroke(width = 4f))

                        // Draw collectible stars
                        starPositions.forEachIndexed { idx, (ux, heightAbove) ->
                            if (idx !in collectedStarIndices) {
                                val sx = cartScreenX + (ux - trackProgress) * pxPerUnit
                                if (sx in -30f..(size.width + 30f)) {
                                    val sy = railYAt(ux) - heightAbove - 24f
                                    drawCircle(color = Color(0xFFFFEE58), radius = 16f, center = Offset(sx, sy))
                                    drawCircle(color = Color.White, radius = 7f, center = Offset(sx, sy))
                                }
                            }
                        }

                        // Draw coaster cart
                        val cartY = railYAt(trackProgress) - cartJumpOffset - 22f
                        val nextY = railYAt(trackProgress + 0.15f)
                        val slopeDeg = Math.toDegrees(kotlin.math.atan2((nextY - railYAt(trackProgress)).toDouble(), (0.15f * pxPerUnit).toDouble())).toFloat()
                        rotate(degrees = slopeDeg.coerceIn(-35f, 35f), pivot = Offset(cartScreenX, cartY)) {
                            drawRoundRect(
                                color = track.accentColor,
                                topLeft = Offset(cartScreenX - 36f, cartY - 22f),
                                size = Size(72f, 34f),
                                cornerRadius = CornerRadius(14f, 14f)
                            )
                            drawCircle(Color(0xFFFFF59D), radius = 11f, center = Offset(cartScreenX - 10f, cartY - 26f))
                            drawCircle(Color(0xFFFFCC80), radius = 11f, center = Offset(cartScreenX + 12f, cartY - 26f))
                            drawCircle(Color.DarkGray, radius = 9f, center = Offset(cartScreenX - 20f, cartY + 14f))
                            drawCircle(Color.DarkGray, radius = 9f, center = Offset(cartScreenX + 20f, cartY + 14f))
                        }
                    }

                    if (rideFinished) {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(20.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = if (isEs) "🎉 ¡Viaje Completado!" else "🎉 Coaster Ride Complete!",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = if (isEs) "Recogiste $starsCollected de 20 estrellas doradas!" else "You collected $starsCollected out of 20 golden stars!",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = {
                                        trackProgress = 0f
                                        starsCollected = 0
                                        collectedStarIndices = emptySet()
                                        rideFinished = false
                                    }) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) "Otra Vez" else "Ride Again")
                                    }
                                    OutlinedButton(onClick = onDismiss) {
                                        Text(if (isEs) "Salir" else "Done")
                                    }
                                }
                            }
                        }
                    }
                }

                // Touch controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            if (cartJumpOffset <= 2f) {
                                cartJumpVel = 290f
                                runCatching { MidiSynthPlayer.playNote(64, MidiInstrument.CELESTIAL_HARP, 90) }
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("coaster_jump_btn")
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "¡SALTAR!" else "HOP / JUMP!", fontWeight = FontWeight.ExtraBold)
                    }
                    FilledTonalButton(
                        onClick = {
                            boostTimer = 1.6f
                            runCatching { MidiSynthPlayer.playNote(76, MidiInstrument.PIPE_ORGAN, 120) }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("coaster_boost_btn")
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "¡TURBO!" else "STAR BOOST!", fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun TopDownGoKartChampionshipDialog(
    palette: GoKartRacerPalette,
    isEs: Boolean,
    onDismiss: () -> Unit,
    onFinishRace: (seconds: Float, won: Boolean) -> Unit
) {
    var angleRad by remember(palette) { mutableFloatStateOf(0f) }
    var radialLane by remember(palette) { mutableFloatStateOf(0f) } // -1 inner .. +1 outer
    var rival1Angle by remember(palette) { mutableFloatStateOf(0.18f) }
    var rival2Angle by remember(palette) { mutableFloatStateOf(-0.15f) }
    var speed by remember(palette) { mutableFloatStateOf(1.15f) }
    var boostSec by remember(palette) { mutableFloatStateOf(0f) }
    var elapsedSec by remember(palette) { mutableFloatStateOf(0f) }
    var raceFinished by remember(palette) { mutableStateOf(false) }
    var wonRace by remember(palette) { mutableStateOf(false) }

    val totalTargetRad = (2.0 * PI * 3.0).toFloat() // 3 laps

    LaunchedEffect(palette, raceFinished) {
        if (raceFinished) return@LaunchedEffect
        var lastNs = 0L
        while (!raceFinished) {
            withFrameNanos { now ->
                val dt = if (lastNs == 0L) 0.016f else ((now - lastNs) / 1_000_000_000f).coerceIn(0.004f, 0.05f)
                lastNs = now
                elapsedSec += dt
                if (boostSec > 0f) boostSec = (boostSec - dt).coerceAtLeast(0f)

                val laneBonus = if (abs(radialLane) < 0.35f) 1.08f else 0.96f
                val curSpeed = (speed + if (boostSec > 0f) 0.85f else 0f) * laneBonus
                angleRad += dt * curSpeed
                rival1Angle += dt * 1.24f
                rival2Angle += dt * 1.12f

                if (angleRad >= totalTargetRad) {
                    raceFinished = true
                    wonRace = angleRad >= rival1Angle && angleRad >= rival2Angle
                    onFinishRace(elapsedSec, wonRace)
                }
            }
        }
    }

    val currentLap = ((angleRad / (2f * PI.toFloat())).toInt() + 1).coerceIn(1, 3)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("gokart_championship_dialog"),
            color = Color(0xFF1B5E20)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${palette.emoji} ${if (isEs) palette.nameEs else palette.nameEn}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "${if (isEs) "Vuelta" else "Lap"} $currentLap/3  •  ${String.format("%.1f", elapsedSec)}s",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFFFF59D)
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close", tint = Color.White)
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(22.dp))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        // Sunlit meadow grass
                        drawRect(Brush.radialGradient(listOf(Color(0xFF66BB6A), Color(0xFF2E7D32))))

                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val rx = size.width * 0.37f
                        val ry = size.height * 0.34f

                        // Oval track asphalt + gold curbs
                        drawOval(
                            color = Color(0xFF455A64),
                            topLeft = Offset(cx - rx - 38f, cy - ry - 38f),
                            size = Size((rx + 38f) * 2f, (ry + 38f) * 2f),
                            style = Stroke(width = 76f)
                        )
                        drawOval(
                            color = Color.White.copy(alpha = 0.7f),
                            topLeft = Offset(cx - rx, cy - ry),
                            size = Size(rx * 2f, ry * 2f),
                            style = Stroke(width = 4f)
                        )
                        // Start/Finish checkered bar at right edge (angle = 0)
                        drawRect(
                            color = Color(0xFFFFD54F),
                            topLeft = Offset(cx + rx - 38f, cy - 8f),
                            size = Size(76f, 16f)
                        )

                        fun drawKart(theta: Float, laneOffset: Float, body: Color, trim: Color) {
                            val kx = cx + cos(theta) * (rx + laneOffset * 26f)
                            val ky = cy + sin(theta) * (ry + laneOffset * 26f)
                            val headingDeg = Math.toDegrees(theta.toDouble()).toFloat() + 90f
                            rotate(degrees = headingDeg, pivot = Offset(kx, ky)) {
                                drawRoundRect(
                                    color = body,
                                    topLeft = Offset(kx - 16f, ky - 24f),
                                    size = Size(32f, 48f),
                                    cornerRadius = CornerRadius(10f, 10f)
                                )
                                drawCircle(trim, radius = 9f, center = Offset(kx, ky - 4f))
                            }
                        }

                        drawKart(rival1Angle, -0.65f, Color(0xFFEF5350), Color.White)
                        drawKart(rival2Angle, 0.65f, Color(0xFF42A5F5), Color.White)
                        drawKart(angleRad, radialLane, palette.bodyColor, palette.trimColor)
                    }

                    if (raceFinished) {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(20.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = if (wonRace) (if (isEs) "🏆 ¡1er Lugar Campeón!" else "🏆 1st Place Champion!") else (if (isEs) "🎉 ¡Gran Carrera!" else "🎉 Awesome Race!"),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "${if (isEs) "Tiempo 3 vueltas:" else "3-Lap Time:"} ${String.format("%.1f", elapsedSec)}s",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = {
                                        angleRad = 0f
                                        rival1Angle = 0.18f
                                        rival2Angle = -0.15f
                                        elapsedSec = 0f
                                        raceFinished = false
                                    }) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) "Correr Otra Vez" else "Race Again")
                                    }
                                    OutlinedButton(onClick = onDismiss) {
                                        Text(if (isEs) "Salir" else "Done")
                                    }
                                }
                            }
                        }
                    }
                }

                // Touch steering + turbo boost controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { radialLane = (radialLane - 0.55f).coerceAtLeast(-0.9f) },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("gokart_steer_in_btn")
                    ) {
                        Text(if (isEs) "⬅ Interior" else "⬅ Inner", fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = {
                            boostSec = 1.4f
                            runCatching { MidiSynthPlayer.playNote(74, MidiInstrument.CELESTIAL_HARP, 110) }
                        },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(54.dp)
                            .testTag("gokart_boost_btn")
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null)
                        Text(if (isEs) "TURBO" else "BOOST", fontWeight = FontWeight.ExtraBold)
                    }
                    FilledTonalButton(
                        onClick = { radialLane = (radialLane + 0.55f).coerceAtMost(0.9f) },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("gokart_steer_out_btn")
                    ) {
                        Text(if (isEs) "Exterior ➡" else "Outer ➡", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
