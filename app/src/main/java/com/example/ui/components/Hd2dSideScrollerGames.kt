package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlin.math.abs
import kotlin.math.sin

enum class SideScrollerAdventure(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val storyTagEn: String,
    val storyTagEs: String,
    val collectibleLabelEn: String,
    val collectibleLabelEs: String,
    val victoryTitleEn: String,
    val victoryTitleEs: String,
    val victoryStoryEn: String,
    val victoryStoryEs: String,
    val virtueAwardEn: String,
    val virtueAwardEs: String,
    @DrawableRes val bgArtworkRes: Int,
    val musicTrack: SacredMusicTrack,
    val groundTopColor: Color,
    val groundDeepColor: Color,
    val heroRobeColor: Color,
    val heroAccentColor: Color,
    val collectibleColor: Color
) {
    TEPEYAC_ROSE_QUEST(
        id = "game_tepeyac_roses",
        titleEn = "Tepeyac Rose Quest (HD-2D)",
        titleEs = "Aventura de Rosas del Tepeyac (HD-2D)",
        subtitleEn = "2D SNES Side-Scroller • Our Lady of Guadalupe & St. Juan Diego",
        subtitleEs = "Plataformas 2D SNES • Virgen de Guadalupe y San Juan Diego",
        storyTagEn = "Apparition Adventure",
        storyTagEs = "Aventura de Aparición",
        collectibleLabelEn = "Roses",
        collectibleLabelEs = "Rosas",
        victoryTitleEn = "Tilma Full of Winter Roses!",
        victoryTitleEs = "¡Tilma Llena de Rosas de Invierno!",
        victoryStoryEn = "You leaped across sunlit Tepeyac Hill with Saint Juan Diego, gathered all the miraculous winter roses, and reached Our Lady of Guadalupe's shining summit!",
        victoryStoryEs = "¡Saltaste por el soleado cerro del Tepeyac con San Juan Diego, recogiste todas las rosas milagrosas y llegaste a la cima luminosa de la Virgen de Guadalupe!",
        virtueAwardEn = "Tepeyac Rose Hero",
        virtueAwardEs = "Héroe de las Rosas",
        bgArtworkRes = R.drawable.img_game_hd2d_tepeyac_1798069986898,
        musicTrack = SacredMusicTrack.SNES_TEPEYAC_QUEST,
        groundTopColor = Color(0xFF478A4E),
        groundDeepColor = Color(0xFF6B4C35),
        heroRobeColor = Color(0xFFF3E5CF),
        heroAccentColor = Color(0xFFD93F5E),
        collectibleColor = Color(0xFFE53955)
    ),
    NOAH_JONAH_VOYAGE(
        id = "game_noah_jonah_voyage",
        titleEn = "Noah's Ark & Jonah's Ocean Voyage",
        titleEs = "El Arca de Noé y Viaje de Jonás",
        subtitleEn = "2D SNES Side-Scroller • Rescue Lambs, Doves & Olive Leaves",
        subtitleEs = "Plataformas 2D SNES • Rescata Corderos, Palomas y Olivos",
        storyTagEn = "Bible Sea Quest",
        storyTagEs = "Aventura Bíblica Marina",
        collectibleLabelEn = "Rescued",
        collectibleLabelEs = "Rescatados",
        victoryTitleEn = "Rainbow Promise Reached!",
        victoryTitleEs = "¡Arcoíris de la Promesa Alcanzado!",
        victoryStoryEn = "Across sparkling turquoise waves and leaping friendly whales, you rescued every animal and olive leaf safely to the sunlit rainbow shore!",
        victoryStoryEs = "¡Sobre olas brillantes y ballenas amigables, rescataste a cada animalito y hojita de olivo hasta la playa soleada del arcoíris!",
        virtueAwardEn = "Rainbow Voyager",
        virtueAwardEs = "Navegante del Arcoíris",
        bgArtworkRes = R.drawable.img_game_hd2d_ocean_ark_1798070005447,
        musicTrack = SacredMusicTrack.SNES_OCEAN_VOYAGE,
        groundTopColor = Color(0xFF2FA8C8),
        groundDeepColor = Color(0xFF155D82),
        heroRobeColor = Color(0xFF9C6639),
        heroAccentColor = Color(0xFFFAD166),
        collectibleColor = Color(0xFFF7D55E)
    )
}

private data class PlatformBlock(val x: Float, val y: Float, val w: Float)
private data class CollectibleItem(val x: Float, val y: Float, val collected: Boolean = false)
private data class CloudObstacle(val baseX: Float, val y: Float, val range: Float, val speed: Float)

@Composable
fun Hd2dSideScrollerGamePlay(
    adventure: SideScrollerAdventure,
    isEs: Boolean,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val worldWidth = 2100f
    val groundY = 0.78f

    val platforms = remember(adventure) {
        listOf(
            PlatformBlock(220f, 0.62f, 150f),
            PlatformBlock(450f, 0.50f, 150f),
            PlatformBlock(700f, 0.60f, 160f),
            PlatformBlock(940f, 0.46f, 160f),
            PlatformBlock(1200f, 0.58f, 170f),
            PlatformBlock(1460f, 0.46f, 150f),
            PlatformBlock(1720f, 0.56f, 170f)
        )
    }

    val initialCollectibles = remember(adventure) {
        listOf(
            CollectibleItem(280f, 0.53f),
            CollectibleItem(510f, 0.41f),
            CollectibleItem(770f, 0.51f),
            CollectibleItem(1010f, 0.37f),
            CollectibleItem(1270f, 0.49f),
            CollectibleItem(1520f, 0.37f),
            CollectibleItem(1790f, 0.47f),
            CollectibleItem(1940f, 0.68f)
        )
    }

    val obstacles = remember(adventure) {
        listOf(
            CloudObstacle(580f, 0.72f, 95f, 1.3f),
            CloudObstacle(1100f, 0.72f, 105f, 1.55f),
            CloudObstacle(1620f, 0.72f, 95f, 1.45f)
        )
    }

    var playerX by remember(adventure) { mutableFloatStateOf(90f) }
    var playerY by remember(adventure) { mutableFloatStateOf(groundY) }
    var velY by remember(adventure) { mutableFloatStateOf(0f) }
    var facingRight by remember(adventure) { mutableStateOf(true) }
    var movingLeft by remember(adventure) { mutableStateOf(false) }
    var movingRight by remember(adventure) { mutableStateOf(false) }
    var jumpQueued by remember(adventure) { mutableStateOf(false) }
    var collectibles by remember(adventure) { mutableStateOf(initialCollectibles) }
    var hearts by remember(adventure) { mutableIntStateOf(3) }
    var invulnTimer by remember(adventure) { mutableFloatStateOf(0f) }
    var won by remember(adventure) { mutableStateOf(false) }
    var elapsedSec by remember(adventure) { mutableFloatStateOf(0f) }
    var gameKey by remember(adventure) { mutableIntStateOf(0) }

    val activeMusic by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val musicPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val playingGameMusic = musicPlaying && activeMusic == adventure.musicTrack

    DisposableEffect(adventure) {
        SacredMusicEngine.play(adventure.musicTrack)
        onDispose {
            if (SacredMusicEngine.activeTrack.value == adventure.musicTrack) {
                SacredMusicEngine.stop()
            }
        }
    }

    LaunchedEffect(adventure, gameKey, won) {
        if (won) return@LaunchedEffect
        var lastNanos = 0L
        while (!won) {
            withFrameNanos { now ->
                if (lastNanos == 0L) {
                    lastNanos = now
                    return@withFrameNanos
                }
                val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = now
                elapsedSec += dt
                if (invulnTimer > 0f) invulnTimer = (invulnTimer - dt).coerceAtLeast(0f)

                val moveSpeed = 240f
                if (movingLeft) {
                    playerX = (playerX - moveSpeed * dt).coerceAtLeast(36f)
                    facingRight = false
                }
                if (movingRight) {
                    playerX = (playerX + moveSpeed * dt).coerceAtMost(worldWidth - 40f)
                    facingRight = true
                }

                // Check grounded
                var floorY = groundY
                for (p in platforms) {
                    if (playerX in (p.x - 16f)..(p.x + p.w + 16f) && playerY <= p.y + 0.03f && velY >= 0f) {
                        floorY = minOf(floorY, p.y)
                    }
                }

                if (jumpQueued && abs(playerY - floorY) < 0.03f) {
                    velY = -1.28f
                    jumpQueued = false
                } else {
                    jumpQueued = false
                }

                velY += 2.75f * dt
                playerY += velY * dt
                if (playerY >= floorY) {
                    playerY = floorY
                    velY = 0f
                }

                // Collect items
                var changed = false
                val updated = collectibles.map { item ->
                    if (!item.collected && abs(playerX - item.x) < 34f && abs(playerY - item.y) < 0.11f) {
                        changed = true
                        item.copy(collected = true)
                    } else {
                        item
                    }
                }
                if (changed) collectibles = updated

                // Gentle obstacles (frost puffs / storm puffs)
                if (invulnTimer <= 0f) {
                    for (ob in obstacles) {
                        val ox = ob.baseX + sin(elapsedSec * ob.speed) * ob.range
                        if (abs(playerX - ox) < 28f && abs(playerY - ob.y) < 0.09f) {
                            invulnTimer = 1.4f
                            velY = -0.75f
                            if (hearts > 1) {
                                hearts -= 1
                            } else {
                                // Gentle kids reset to last safe spot without frustrating game-over!
                                hearts = 3
                                playerX = (playerX - 180f).coerceAtLeast(60f)
                            }
                            break
                        }
                    }
                }

                // Reach golden goal shrine or collect all 8!
                val collectedCount = collectibles.count { it.collected }
                if (playerX >= worldWidth - 110f || collectedCount == collectibles.size) {
                    won = true
                    onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                }
            }
        }
    }

    val collectedCount = collectibles.count { it.collected }
    val cameraRatio = (playerX / worldWidth).coerceIn(0f, 1f)

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("hd2d_sidescroller_${adventure.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top Arcade HUD
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(onClick = onClose, modifier = Modifier.testTag("arcade_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = if (isEs) "Salir del juego" else "Exit game"
                        )
                    }
                    Column {
                        Text(
                            text = if (isEs) adventure.titleEs else adventure.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (isEs) adventure.collectibleLabelEs else adventure.collectibleLabelEn}: $collectedCount/${collectibles.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(hearts) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFE0485A),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    IconButton(
                        onClick = { SacredMusicEngine.toggleTrack(adventure.musicTrack) },
                        modifier = Modifier.testTag("arcade_music_toggle")
                    ) {
                        Icon(
                            imageVector = if (playingGameMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                            contentDescription = if (isEs) "Música del juego" else "Game music",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // HD-2D Viewport with Octopath-style parallax depth & tilt-shift focus
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(238.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF102236))
            ) {
                // Parallax lush HD-2D background painting
                Image(
                    painter = painterResource(id = adventure.bgArtworkRes),
                    contentDescription = if (isEs) adventure.titleEs else adventure.titleEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = 1.45f
                            scaleY = 1.18f
                            translationX = (0.5f - cameraRatio) * 180f
                        }
                )

                // Pixel-Art HD-2D Gameplay World Canvas
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val viewW = size.width
                    val viewH = size.height
                    val camX = (playerX - viewW * 0.35f).coerceIn(0f, (worldWidth - viewW).coerceAtLeast(1f))

                    // Warm Octopath-style diagonal golden sunbeams
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0x36FFE699),
                                Color.Transparent,
                                Color(0x22FFE699),
                                Color.Transparent
                            ),
                            start = Offset(viewW * 0.15f - camX * 0.08f, 0f),
                            end = Offset(viewW * 0.78f - camX * 0.08f, viewH)
                        )
                    )

                    // Lush foreground ground / ocean strip with 16-bit pixel block border
                    val gY = viewH * groundY
                    drawRect(
                        color = adventure.groundDeepColor.copy(alpha = 0.90f),
                        topLeft = Offset(0f, gY),
                        size = Size(viewW, viewH - gY)
                    )
                    drawRect(
                        color = adventure.groundTopColor,
                        topLeft = Offset(0f, gY),
                        size = Size(viewW, 12.dp.toPx())
                    )
                    // Crisp SNES pixel grass/wave teeth
                    val stepPx = 18.dp.toPx()
                    val offsetPx = (camX % stepPx)
                    var gx = -offsetPx
                    while (gx < viewW + stepPx) {
                        val bob = if (adventure == SideScrollerAdventure.NOAH_JONAH_VOYAGE) {
                            sin(elapsedSec * 4f + gx * 0.05f) * 3.dp.toPx()
                        } else {
                            0f
                        }
                        drawRect(
                            color = Color(0x55FFFFFF),
                            topLeft = Offset(gx, gY + 2.dp.toPx() + bob),
                            size = Size(9.dp.toPx(), 4.dp.toPx())
                        )
                        gx += stepPx
                    }

                    // Terraced HD-2D pixel stone / timber platforms with drop shadows
                    platforms.forEach { p ->
                        val sx = p.x - camX
                        if (sx + p.w > -40f && sx < viewW + 40f) {
                            val py = viewH * p.y
                            drawRoundRect(
                                color = Color(0x55000000),
                                topLeft = Offset(sx + 4f, py + 6f),
                                size = Size(p.w, 16.dp.toPx()),
                                cornerRadius = CornerRadius(6.dp.toPx())
                            )
                            drawRoundRect(
                                color = adventure.groundDeepColor,
                                topLeft = Offset(sx, py),
                                size = Size(p.w, 15.dp.toPx()),
                                cornerRadius = CornerRadius(5.dp.toPx())
                            )
                            drawRoundRect(
                                color = adventure.groundTopColor,
                                topLeft = Offset(sx, py),
                                size = Size(p.w, 6.dp.toPx()),
                                cornerRadius = CornerRadius(4.dp.toPx())
                            )
                        }
                    }

                    // Sparkling Collectibles (Castilian Roses or Golden Doves/Olive Stars)
                    collectibles.forEachIndexed { idx, item ->
                        if (!item.collected) {
                            val sx = item.x - camX
                            if (sx in -30f..(viewW + 30f)) {
                                val bob = sin(elapsedSec * 4.5f + idx) * 5.dp.toPx()
                                val cy = viewH * item.y + bob
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        listOf(Color(0x99FFF2A6), Color.Transparent),
                                        center = Offset(sx, cy),
                                        radius = 18.dp.toPx()
                                    ),
                                    radius = 18.dp.toPx(),
                                    center = Offset(sx, cy)
                                )
                                // Pixel flower/dove core
                                drawRect(
                                    color = adventure.collectibleColor,
                                    topLeft = Offset(sx - 7.dp.toPx(), cy - 7.dp.toPx()),
                                    size = Size(14.dp.toPx(), 14.dp.toPx())
                                )
                                drawRect(
                                    color = Color(0xFFFFF3B0),
                                    topLeft = Offset(sx - 3.dp.toPx(), cy - 3.dp.toPx()),
                                    size = Size(6.dp.toPx(), 6.dp.toPx())
                                )
                            }
                        }
                    }

                    // Moving frost / storm clouds to jump over
                    obstacles.forEach { ob ->
                        val ox = ob.baseX + sin(elapsedSec * ob.speed) * ob.range - camX
                        if (ox in -40f..(viewW + 40f)) {
                            val oy = viewH * ob.y - 10.dp.toPx()
                            drawCircle(Color(0xCC5B6E8C), radius = 13.dp.toPx(), center = Offset(ox, oy))
                            drawCircle(Color(0xDD8EA7C7), radius = 10.dp.toPx(), center = Offset(ox - 8.dp.toPx(), oy + 3.dp.toPx()))
                            drawCircle(Color(0xDD8EA7C7), radius = 10.dp.toPx(), center = Offset(ox + 8.dp.toPx(), oy + 3.dp.toPx()))
                        }
                    }

                    // Golden Goal Shrine at end of level
                    val goalX = (worldWidth - 90f) - camX
                    if (goalX < viewW + 60f) {
                        val gy = viewH * groundY
                        drawCircle(
                            brush = Brush.radialGradient(
                                listOf(Color(0xBBFFE588), Color.Transparent),
                                center = Offset(goalX, gy - 34.dp.toPx()),
                                radius = 44.dp.toPx()
                            ),
                            radius = 44.dp.toPx(),
                            center = Offset(goalX, gy - 34.dp.toPx())
                        )
                        drawRoundRect(
                            color = Color(0xFFFFD86E),
                            topLeft = Offset(goalX - 18.dp.toPx(), gy - 54.dp.toPx()),
                            size = Size(36.dp.toPx(), 54.dp.toPx()),
                            cornerRadius = CornerRadius(18.dp.toPx())
                        )
                        drawCircle(
                            color = Color(0xFF4EC2B0),
                            radius = 11.dp.toPx(),
                            center = Offset(goalX, gy - 30.dp.toPx())
                        )
                    }

                    // 16-Bit Pixel-Art Hero Sprite (St. Juan Diego or Noah's Ark Hero) with drop shadow
                    val px = playerX - camX
                    val py = viewH * playerY
                    val blinkHide = invulnTimer > 0f && ((elapsedSec * 14f).toInt() % 2 == 0)
                    if (!blinkHide) {
                        val u = 4.dp.toPx()
                        val stride = if (movingLeft || movingRight) sin(elapsedSec * 14f) * u else 0f
                        // Ground shadow for 2.5D depth perception
                        drawOval(
                            color = Color(0x66000000),
                            topLeft = Offset(px - 3.5f * u, py - u * 0.6f),
                            size = Size(7f * u, 2f * u)
                        )
                        // Golden halo glow
                        drawCircle(
                            color = Color(0x77FFE58A),
                            radius = 3.5f * u,
                            center = Offset(px, py - 9.2f * u)
                        )
                        // Feet
                        drawRect(Color(0xFF4E342E), Offset(px - 2.2f * u + stride * 0.4f, py - 2f * u), Size(1.8f * u, 2f * u))
                        drawRect(Color(0xFF4E342E), Offset(px + 0.4f * u - stride * 0.4f, py - 2f * u), Size(1.8f * u, 2f * u))
                        // Tunic / Tilma body
                        drawRect(adventure.heroRobeColor, Offset(px - 2.8f * u, py - 7f * u), Size(5.6f * u, 5.2f * u))
                        // Accent sash / roses
                        drawRect(adventure.heroAccentColor, Offset(px - 2.6f * u, py - 5.2f * u), Size(5.2f * u, 1.5f * u))
                        // Head
                        drawRect(Color(0xFFD9A37C), Offset(px - 2.2f * u, py - 10.2f * u), Size(4.4f * u, 3.4f * u))
                        // Hair
                        drawRect(Color(0xFF3E2723), Offset(px - 2.4f * u, py - 10.6f * u), Size(4.8f * u, 1.4f * u))
                        // Eye pixel facing direction
                        val eyeX = if (facingRight) px + 0.7f * u else px - 1.5f * u
                        drawRect(Color(0xFF1B1B1B), Offset(eyeX, py - 8.8f * u), Size(0.8f * u, 0.9f * u))
                    }

                    // Octopath Traveler style top & bottom soft depth-of-field lens vignette + fireflies
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0x4A0C1B2E), Color.Transparent),
                            startY = 0f,
                            endY = viewH * 0.20f
                        )
                    )
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0x550C1B2E)),
                            startY = viewH * 0.84f,
                            endY = viewH
                        )
                    )
                    for (f in 0 until 10) {
                        val fx = ((f * 137f + elapsedSec * (18f + f * 3f)) % viewW)
                        val fy = viewH * (0.14f + (f % 4) * 0.16f) + sin(elapsedSec * 2f + f) * 8f
                        drawCircle(Color(0xAAFFF3B0), radius = 2.4.dp.toPx(), center = Offset(fx, fy))
                    }
                }

                // Victory celebration overlay
                if (won) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xCC11243A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFD86E),
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = if (isEs) adventure.victoryTitleEs else adventure.victoryTitleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = if (isEs) adventure.victoryStoryEs else adventure.victoryStoryEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFF3E7CE)
                            )
                            Button(
                                onClick = {
                                    playerX = 90f
                                    playerY = groundY
                                    velY = 0f
                                    hearts = 3
                                    collectibles = initialCollectibles
                                    won = false
                                    gameKey += 1
                                },
                                modifier = Modifier.testTag("sidescroller_play_again")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Jugar Otra Vez" else "Play Again")
                            }
                        }
                    }
                }
            }

            // Responsive Arcade Controls (48dp+ tactile SNES gamepad buttons)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ArcadeHoldButton(
                        icon = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = if (isEs) "Mover a la izquierda" else "Move left",
                        onHoldChanged = { movingLeft = it },
                        tag = "arcade_btn_left"
                    )
                    ArcadeHoldButton(
                        icon = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = if (isEs) "Mover a la derecha" else "Move right",
                        onHoldChanged = { movingRight = it },
                        tag = "arcade_btn_right"
                    )
                }
                FilledTonalButton(
                    onClick = { jumpQueued = true },
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("arcade_btn_jump")
                ) {
                    Icon(Icons.Rounded.ArrowUpward, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "SALTAR" else "JUMP", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
internal fun ArcadeHoldButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onHoldChanged: (Boolean) -> Unit,
    tag: String
) {
    var pressed by remember { mutableStateOf(false) }
    Surface(
        shape = CircleShape,
        color = if (pressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier
            .size(54.dp)
            .testTag(tag)
            .pointerInput(Unit) {
                while (true) {
                    awaitPointerEventScope {
                        awaitFirstDown(requireUnconsumed = false)
                        pressed = true
                        onHoldChanged(true)
                        waitForUpOrCancellation()
                        pressed = false
                        onHoldChanged(false)
                    }
                }
            }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (pressed) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}
