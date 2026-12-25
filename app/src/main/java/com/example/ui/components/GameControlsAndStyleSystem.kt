package com.example.ui.components

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

enum class GameVisualStyle(
    val labelEn: String,
    val labelEs: String,
    val badgeColor: Color
) {
    ANIME("Anime Cel-Shaded", "Estilo Anime", Color(0xFF7B3FE4)),
    CARTOONY("Cartoony Storybook", "Estilo Caricatura", Color(0xFFE67E22)),
    REALISTIC("Realistic Painterly", "Estilo Realista", Color(0xFF1F6F5B))
}

enum class GameDifficultyTier(
    val labelEn: String,
    val labelEs: String,
    val badgeColor: Color
) {
    EASY("Easy • Gentle", "Fácil • Suave", Color(0xFF2E8B57)),
    MEDIUM("Medium • Adventure", "Medio • Aventura", Color(0xFFD48806)),
    COMPLEX("Complex • Heroic", "Complejo • Heroico", Color(0xFF9C27B0))
}

enum class PlayableHeroAvatar(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val robeColor: Color,
    val mantleColor: Color,
    val accentColor: Color,
    val hairColor: Color,
    val skinColor: Color,
    val propLabelEn: String,
    val hasWings: Boolean = false,
    val hasCrown: Boolean = false,
    val hasBird: Boolean = false,
    val hasHarp: Boolean = false,
    val hasBanner: Boolean = false
) {
    JUAN_DIEGO(
        id = "juan_diego",
        nameEn = "St. Juan Diego",
        nameEs = "San Juan Diego",
        robeColor = Color(0xFFF6E9D2),
        mantleColor = Color(0xFFD6B58B),
        accentColor = Color(0xFFD93F5E),
        hairColor = Color(0xFF2E1D12),
        skinColor = Color(0xFFD39C6D),
        propLabelEn = "Rose Tilma & Staff"
    ),
    YOUNG_DAVID(
        id = "young_david",
        nameEn = "Young David",
        nameEs = "Joven David",
        robeColor = Color(0xFF3E7CB1),
        mantleColor = Color(0xFFC89B3C),
        accentColor = Color(0xFFFFD863),
        hairColor = Color(0xFF5D341A),
        skinColor = Color(0xFFE0B088),
        propLabelEn = "Golden Harp",
        hasHarp = true
    ),
    ST_FRANCIS(
        id = "st_francis",
        nameEn = "St. Francis",
        nameEs = "San Francisco",
        robeColor = Color(0xFF7A5638),
        mantleColor = Color(0xFF5A3E28),
        accentColor = Color(0xFFE8D8B5),
        hairColor = Color(0xFF3E291A),
        skinColor = Color(0xFFE4B892),
        propLabelEn = "Woodland Songbird",
        hasBird = true
    ),
    GUARDIAN_ANGEL(
        id = "guardian_angel",
        nameEn = "Guardian Angel",
        nameEs = "Ángel Guardián",
        robeColor = Color(0xFFF4F8FF),
        mantleColor = Color(0xFF81C7F5),
        accentColor = Color(0xFFFFD95E),
        hairColor = Color(0xFFD4A446),
        skinColor = Color(0xFFF2C9A8),
        propLabelEn = "Radiant Wings",
        hasWings = true
    ),
    ST_JOAN(
        id = "st_joan",
        nameEn = "St. Joan of Arc",
        nameEs = "Santa Juana",
        robeColor = Color(0xFFCBD5E1),
        mantleColor = Color(0xFF2B59A2),
        accentColor = Color(0xFFFFD54F),
        hairColor = Color(0xFF4A2E1B),
        skinColor = Color(0xFFF0C7A4),
        propLabelEn = "Silver Banner",
        hasBanner = true
    ),
    QUEEN_ESTHER(
        id = "queen_esther",
        nameEn = "Queen Esther",
        nameEs = "Reina Ester",
        robeColor = Color(0xFF8E3B76),
        mantleColor = Color(0xFF4F1F5C),
        accentColor = Color(0xFFFFD863),
        hairColor = Color(0xFF231618),
        skinColor = Color(0xFFDDA87C),
        propLabelEn = "Starlight Crown",
        hasCrown = true
    );

    companion object {
        fun fromId(id: String?): PlayableHeroAvatar =
            entries.firstOrNull { it.id == id } ?: JUAN_DIEGO
    }
}

enum class ControlHandedness(val labelEn: String, val labelEs: String) {
    RIGHT_HANDED("Right-Handed (Move Left • Action Right)", "Diestro (Mover Izq • Acción Der)"),
    LEFT_HANDED("Left-Handed (Action Left • Move Right)", "Zurdo (Acción Izq • Mover Der)"),
    COMPACT_CENTER("Compact Ergonomic (Close Thumbs)", "Compacto (Pulgares Cercanos)")
}

@Immutable
data class GameControlPrefs(
    val handedness: ControlHandedness = ControlHandedness.RIGHT_HANDED,
    val buttonSizeDp: Float = 60f,
    val buttonOpacity: Float = 0.90f,
    val bottomLiftDp: Float = 8f,
    val sfxEnabled: Boolean = true,
    val ambientEnabled: Boolean = true,
    val selectedAvatarId: String = PlayableHeroAvatar.JUAN_DIEGO.id
) {
    val avatar: PlayableHeroAvatar get() = PlayableHeroAvatar.fromId(selectedAvatarId)
}

object GameControlPrefsStore {
    private const val PREF_FILE = "sacred_light_game_controls_v1"
    private const val KEY_HAND = "handedness"
    private const val KEY_SIZE = "button_size_dp"
    private const val KEY_OPACITY = "button_opacity"
    private const val KEY_LIFT = "bottom_lift_dp"
    private const val KEY_SFX = "sfx_enabled"
    private const val KEY_AMBIENT = "ambient_enabled"
    private const val KEY_AVATAR = "selected_avatar_id"

    fun load(context: Context): GameControlPrefs {
        val sp = context.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE)
        val hand = runCatching {
            ControlHandedness.valueOf(sp.getString(KEY_HAND, ControlHandedness.RIGHT_HANDED.name) ?: "")
        }.getOrDefault(ControlHandedness.RIGHT_HANDED)
        return GameControlPrefs(
            handedness = hand,
            buttonSizeDp = sp.getFloat(KEY_SIZE, 60f).coerceIn(50f, 76f),
            buttonOpacity = sp.getFloat(KEY_OPACITY, 0.90f).coerceIn(0.45f, 1.0f),
            bottomLiftDp = sp.getFloat(KEY_LIFT, 8f).coerceIn(0f, 36f),
            sfxEnabled = sp.getBoolean(KEY_SFX, true),
            ambientEnabled = sp.getBoolean(KEY_AMBIENT, true),
            selectedAvatarId = sp.getString(KEY_AVATAR, PlayableHeroAvatar.JUAN_DIEGO.id)
                ?: PlayableHeroAvatar.JUAN_DIEGO.id
        )
    }

    fun save(context: Context, prefs: GameControlPrefs) {
        context.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE).edit()
            .putString(KEY_HAND, prefs.handedness.name)
            .putFloat(KEY_SIZE, prefs.buttonSizeDp)
            .putFloat(KEY_OPACITY, prefs.buttonOpacity)
            .putFloat(KEY_LIFT, prefs.bottomLiftDp)
            .putBoolean(KEY_SFX, prefs.sfxEnabled)
            .putBoolean(KEY_AMBIENT, prefs.ambientEnabled)
            .putString(KEY_AVATAR, prefs.selectedAvatarId)
            .apply()
    }
}

@Composable
fun rememberGameControlPrefs(): MutableState<GameControlPrefs> {
    val context = LocalContext.current
    return remember { mutableStateOf(GameControlPrefsStore.load(context)) }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GameControlCustomizerDialog(
    isEs: Boolean,
    prefs: GameControlPrefs,
    onUpdate: (GameControlPrefs) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val persist: (GameControlPrefs) -> Unit = { updated ->
        GameControlPrefsStore.save(context, updated)
        onUpdate(updated)
    }
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("game_controls_customizer_dialog")
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Tune, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (isEs) "Controles, Héroe y Sonido" else "Controls, Hero & Audio",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Cerrar" else "Close")
                    }
                }

                Text(
                    text = if (isEs) "Elige tu Héroe Jugable" else "Choose Playable Hero Avatar",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PlayableHeroAvatar.entries.forEach { avatar ->
                        FilterChip(
                            selected = prefs.selectedAvatarId == avatar.id,
                            onClick = { persist(prefs.copy(selectedAvatarId = avatar.id)) },
                            label = { Text(if (isEs) avatar.nameEs else avatar.nameEn) },
                            modifier = Modifier.testTag("hero_avatar_chip_${avatar.id}")
                        )
                    }
                }

                Text(
                    text = if (isEs) "Disposición para Manos" else "Handedness & Thumb Layout",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    ControlHandedness.entries.forEach { hand ->
                        FilterChip(
                            selected = prefs.handedness == hand,
                            onClick = { persist(prefs.copy(handedness = hand)) },
                            label = { Text(if (isEs) hand.labelEs else hand.labelEn) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Column {
                    Text(
                        text = if (isEs) "Tamaño de Botones: ${prefs.buttonSizeDp.toInt()} dp" else "Button Size: ${prefs.buttonSizeDp.toInt()} dp",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Slider(
                        value = prefs.buttonSizeDp,
                        onValueChange = { persist(prefs.copy(buttonSizeDp = it.coerceIn(50f, 76f))) },
                        valueRange = 50f..76f
                    )
                }

                Column {
                    Text(
                        text = if (isEs) "Transparencia de Controles: ${(prefs.buttonOpacity * 100).toInt()}%" else "Control Opacity: ${(prefs.buttonOpacity * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Slider(
                        value = prefs.buttonOpacity,
                        onValueChange = { persist(prefs.copy(buttonOpacity = it.coerceIn(0.45f, 1.0f))) },
                        valueRange = 0.45f..1.0f
                    )
                }

                Column {
                    Text(
                        text = if (isEs) "Elevación Inferior: ${prefs.bottomLiftDp.toInt()} dp" else "Bottom Thumb Cushion: ${prefs.bottomLiftDp.toInt()} dp",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Slider(
                        value = prefs.bottomLiftDp,
                        onValueChange = { persist(prefs.copy(bottomLiftDp = it.coerceIn(0f, 36f))) },
                        valueRange = 0f..36f
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(if (isEs) "Sonidos de Personaje (Saltos/Pasos)" else "Character Action SFX (Jump/Steps/Talk)")
                    }
                    Switch(
                        checked = prefs.sfxEnabled,
                        onCheckedChange = { persist(prefs.copy(sfxEnabled = it)) }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text(if (isEs) "Sonidos Ambientales (Aves/Campanas)" else "Ambient Nature SFX (Birds & Chimes)")
                    }
                    Switch(
                        checked = prefs.ambientEnabled,
                        onCheckedChange = { persist(prefs.copy(ambientEnabled = it)) }
                    )
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("game_controls_done_button")
                ) {
                    Text(if (isEs) "Listo • Guardar Controles" else "Done • Save Controls")
                }
            }
        }
    }
}

@Composable
internal fun ErgonomicHoldButton(
    icon: ImageVector,
    contentDesc: String,
    isPressed: Boolean,
    onPressChanged: (Boolean) -> Unit,
    tag: String,
    buttonSize: Dp = 60.dp,
    opacity: Float = 0.90f
) {
    val safeSize = if (buttonSize < 48.dp) 48.dp else buttonSize
    Surface(
        shape = CircleShape,
        color = (if (isPressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer)
            .copy(alpha = opacity.coerceIn(0.45f, 1.0f)),
        border = BorderStroke(
            width = if (isPressed) 2.dp else 1.dp,
            color = if (isPressed) Color(0xFFFFE585) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        ),
        tonalElevation = if (isPressed) 6.dp else 2.dp,
        modifier = Modifier
            .size(safeSize)
            .pointerInput(Unit) {
                while (true) {
                    awaitPointerEventScope {
                        awaitFirstDown(requireUnconsumed = false)
                        onPressChanged(true)
                        waitForUpOrCancellation()
                        onPressChanged(false)
                    }
                }
            }
            .testTag(tag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDesc,
                tint = if (isPressed) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size((safeSize.value * 0.48f).dp)
            )
        }
    }
}

@Composable
fun GameNpcDialogueCard(
    speakerName: String,
    dialogueText: String,
    isEs: Boolean,
    accentColor: Color = Color(0xFFFFDC75),
    onDismiss: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xEE142642),
        border = BorderStroke(1.5.dp, accentColor),
        modifier = modifier
            .fillMaxWidth()
            .then(if (onDismiss != null) Modifier.clickable(onClick = onDismiss) else Modifier)
            .testTag("game_npc_dialogue_card")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = accentColor.copy(alpha = 0.22f),
                border = BorderStroke(1.dp, accentColor),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = speakerName,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = accentColor
                )
                Text(
                    text = dialogueText,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFFFF8E8)
                )
            }
            if (onDismiss != null) {
                Text(
                    text = if (isEs) "OK" else "NEXT",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }
        }
    }
}

/**
 * Draws living environmental layers (drifting clouds, soaring birds, twinkling stars, swaying
 * flora/trees, animated water/sunbeams) visibly tailored to the game's Visual Style.
 */
fun DrawScope.drawAnimatedGameEnvironment(
    elapsedSec: Float,
    camX: Float,
    groundYNorm: Float,
    style: GameVisualStyle,
    particleColor: Color
) {
    val w = size.width
    val h = size.height
    val gY = h * groundYNorm

    // Drifting clouds across upper sky
    val cloudAlpha = when (style) {
        GameVisualStyle.CARTOONY -> 0.55f
        GameVisualStyle.ANIME -> 0.42f
        GameVisualStyle.REALISTIC -> 0.28f
    }
    for (c in 0 until 4) {
        val cx = ((c * (w * 0.32f) + elapsedSec * (11f + c * 3f) - camX * 0.12f) % (w + 140f)) - 70f
        val cy = h * (0.11f + (c % 2) * 0.08f)
        drawOval(
            color = Color.White.copy(alpha = cloudAlpha),
            topLeft = Offset(cx, cy),
            size = Size(82f, 24f)
        )
        drawOval(
            color = Color.White.copy(alpha = cloudAlpha * 0.9f),
            topLeft = Offset(cx + 18f, cy - 10f),
            size = Size(50f, 22f)
        )
        if (style == GameVisualStyle.CARTOONY) {
            drawOval(
                color = Color(0x441B2D45),
                topLeft = Offset(cx, cy),
                size = Size(82f, 24f),
                style = Stroke(width = 2f)
            )
        }
    }

    // Soaring animated birds (flapping V-wings!)
    for (b in 0 until 3) {
        val bx = ((b * 185f + elapsedSec * (34f + b * 7f)) % (w + 90f)) - 45f
        val by = h * (0.17f + b * 0.06f) + sin(elapsedSec * 3.2f + b) * 7f
        val flap = sin(elapsedSec * 9.5f + b * 2f) * 5.5f
        val birdPath = Path().apply {
            moveTo(bx - 9f, by + flap)
            lineTo(bx, by)
            lineTo(bx + 9f, by + flap)
        }
        drawPath(
            path = birdPath,
            color = if (style == GameVisualStyle.ANIME) Color(0xDDFFF4CC) else Color(0xCC1E2C40),
            style = Stroke(width = if (style == GameVisualStyle.CARTOONY) 3.2f else 2.2f)
        )
    }

    // Gentle swaying background trees / reeds near horizon
    val treeStep = 190f
    val firstTree = ((camX * 0.45f / treeStep).toInt() - 1) * treeStep
    var tx = firstTree
    while (tx < camX * 0.45f + w + treeStep) {
        val sx = tx - camX * 0.45f
        val sway = sin(elapsedSec * 2.1f + tx * 0.01f) * 4.5f
        val treeColor = when (style) {
            GameVisualStyle.ANIME -> Color(0x44297B56)
            GameVisualStyle.CARTOONY -> Color(0x66349952)
            GameVisualStyle.REALISTIC -> Color(0x441E4C37)
        }
        drawRect(
            color = Color(0x555E3C23),
            topLeft = Offset(sx - 4f, gY - 34f),
            size = Size(8f, 34f)
        )
        drawCircle(
            color = treeColor,
            radius = 22f,
            center = Offset(sx + sway, gY - 42f)
        )
        tx += treeStep
    }

    // Style-specific atmospheric sparkles / sunbeams / fireflies
    val particleCount = when (style) {
        GameVisualStyle.ANIME -> 18
        GameVisualStyle.CARTOONY -> 12
        GameVisualStyle.REALISTIC -> 14
    }
    for (i in 0 until particleCount) {
        val fx = ((i * 79f + elapsedSec * (16f + (i % 4) * 5f)) % w)
        val fy = h * (0.12f + (i % 5) * 0.14f) + sin(elapsedSec * 2.5f + i) * 11f
        val twinkle = 0.45f + 0.45f * sin(elapsedSec * 4.2f + i * 1.3f)
        drawCircle(
            color = particleColor.copy(alpha = twinkle.coerceIn(0.2f, 0.92f)),
            radius = if (style == GameVisualStyle.ANIME && i % 3 == 0) 4.4f else 2.8f,
            center = Offset(fx, fy)
        )
    }
}

/**
 * Multi-layered hero sprite renderer that adapts visibly to ANIME, CARTOONY, and REALISTIC styles
 * and renders the player's chosen PlayableHeroAvatar with animated stride, props, wings, and aura!
 */
fun DrawScope.drawStylizedHeroSprite(
    cx: Float,
    footY: Float,
    facingRight: Boolean,
    isMoving: Boolean,
    elapsedSec: Float,
    avatar: PlayableHeroAvatar,
    style: GameVisualStyle,
    shieldActive: Boolean,
    dashActive: Boolean = false
) {
    val dir = if (facingRight) 1f else -1f
    val stride = if (isMoving) sin(elapsedSec * 16f) * 6.5f else 0f
    val bounce = if (isMoving) abs(sin(elapsedSec * 16f)) * (if (style == GameVisualStyle.CARTOONY) 4.5f else 2.2f) else 0f
    val sy = footY - bounce
    val outlineStroke = when (style) {
        GameVisualStyle.CARTOONY -> 3.0f
        GameVisualStyle.ANIME -> 1.6f
        GameVisualStyle.REALISTIC -> 0f
    }

    // Ground shadow
    drawOval(
        color = Color(0x55000000),
        topLeft = Offset(cx - 19f, footY - 4f),
        size = Size(38f, 10f)
    )

    // Dash speedlines (especially vivid in Anime style!)
    if (dashActive) {
        for (l in 0 until 4) {
            val ly = sy - 14f - l * 9f
            drawLine(
                color = Color(0xCCFFF2A6),
                start = Offset(cx - dir * 16f, ly),
                end = Offset(cx - dir * (38f + l * 6f), ly),
                strokeWidth = 3f
            )
        }
    }

    // Protective Shield Bubble
    if (shieldActive) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x187EE8FF), Color(0x667EE8FF)),
                center = Offset(cx, sy - 28f),
                radius = 36f
            ),
            radius = 36f + sin(elapsedSec * 8f) * 2.5f,
            center = Offset(cx, sy - 28f)
        )
    }

    // Guardian Angel animated feathered wings!
    if (avatar.hasWings) {
        val wingFlap = sin(elapsedSec * 8f) * 4f
        drawOval(
            color = Color(0xEEFFFFFF),
            topLeft = Offset(cx - 28f, sy - 44f + wingFlap),
            size = Size(20f, 26f)
        )
        drawOval(
            color = Color(0xEEFFFFFF),
            topLeft = Offset(cx + 8f, sy - 44f + wingFlap),
            size = Size(20f, 26f)
        )
    }

    // Radiant Halo behind head
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xAAFFE98A), Color.Transparent),
            center = Offset(cx, sy - 48f),
            radius = if (style == GameVisualStyle.ANIME) 22f else 17f
        ),
        radius = if (style == GameVisualStyle.ANIME) 22f else 17f,
        center = Offset(cx, sy - 48f)
    )

    // Flowing Mantle / Cape behind hero
    val capeFlutter = if (isMoving) sin(elapsedSec * 14f) * 5f else sin(elapsedSec * 3f) * 1.5f
    drawRoundRect(
        color = avatar.mantleColor,
        topLeft = Offset(cx - 14f - dir * 8f, sy - 39f + capeFlutter * 0.25f),
        size = Size(16f, 27f),
        cornerRadius = CornerRadius(5f, 5f)
    )

    // Animated Boots / Legs
    drawRoundRect(
        color = Color(0xFF4A2E1B),
        topLeft = Offset(cx - 9f + stride, sy - 11f),
        size = Size(7.5f, 11f),
        cornerRadius = CornerRadius(2.5f, 2.5f)
    )
    drawRoundRect(
        color = Color(0xFF4A2E1B),
        topLeft = Offset(cx + 2f - stride, sy - 11f),
        size = Size(7.5f, 11f),
        cornerRadius = CornerRadius(2.5f, 2.5f)
    )

    // Tunic / Robe with Painterly Gradient (Realistic) or Crisp Cel-Shading (Anime/Cartoony)
    val robeTopLeft = Offset(cx - 12.5f, sy - 38f)
    val robeSize = Size(25f, 29f)
    if (style == GameVisualStyle.REALISTIC) {
        drawRoundRect(
            brush = Brush.horizontalGradient(
                colors = listOf(avatar.robeColor.copy(alpha = 0.85f), avatar.robeColor, avatar.mantleColor)
            ),
            topLeft = robeTopLeft,
            size = robeSize,
            cornerRadius = CornerRadius(6f, 6f)
        )
    } else {
        drawRoundRect(
            color = avatar.robeColor,
            topLeft = robeTopLeft,
            size = robeSize,
            cornerRadius = CornerRadius(if (style == GameVisualStyle.CARTOONY) 9f else 6f, 6f)
        )
    }
    if (outlineStroke > 0f) {
        drawRoundRect(
            color = Color(0xFF1F1612),
            topLeft = robeTopLeft,
            size = robeSize,
            cornerRadius = CornerRadius(6f, 6f),
            style = Stroke(width = outlineStroke)
        )
    }
    // Sash / Belt
    drawRect(
        color = avatar.accentColor,
        topLeft = Offset(cx - 12.5f, sy - 23f),
        size = Size(25f, 5.5f)
    )

    // Signature Avatar Prop (Harp, Songbird, Banner, or Pilgrim Rose Staff!)
    when {
        avatar.hasHarp -> {
            drawOval(
                color = Color(0xFFFFD863),
                topLeft = Offset(cx + dir * 10f, sy - 37f),
                size = Size(12f, 18f),
                style = Stroke(width = 3f)
            )
        }
        avatar.hasBird -> {
            val birdBob = sin(elapsedSec * 7f) * 2.5f
            drawCircle(
                color = Color(0xFF3FA9F5),
                radius = 5f,
                center = Offset(cx + dir * 15f, sy - 42f + birdBob)
            )
            drawCircle(
                color = Color(0xFFFFC107),
                radius = 2f,
                center = Offset(cx + dir * 19f, sy - 42f + birdBob)
            )
        }
        avatar.hasBanner -> {
            drawRect(color = Color(0xFFE2E8F0), topLeft = Offset(cx + dir * 13f, sy - 54f), size = Size(3f, 44f))
            drawRoundRect(
                color = Color(0xFF2B59A2),
                topLeft = Offset(cx + dir * 15f, sy - 53f),
                size = Size(16f, 12f),
                cornerRadius = CornerRadius(2f, 2f)
            )
        }
        else -> {
            drawRect(
                color = Color(0xFF6B4226),
                topLeft = Offset(cx + dir * 13f, sy - 45f),
                size = Size(3.5f, 37f)
            )
            drawCircle(
                color = avatar.accentColor,
                radius = 5f,
                center = Offset(cx + dir * 14.5f, sy - 46f)
            )
        }
    }

    // Head (Cartoony slightly larger head, Anime sleek, Realistic proportional)
    val headRadius = when (style) {
        GameVisualStyle.CARTOONY -> 13.5f
        GameVisualStyle.ANIME -> 11.8f
        GameVisualStyle.REALISTIC -> 10.5f
    }
    val headCenterY = sy - 38f - headRadius + 1f
    drawCircle(color = avatar.skinColor, radius = headRadius, center = Offset(cx, headCenterY))
    if (outlineStroke > 0f) {
        drawCircle(
            color = Color(0xFF1F1612),
            radius = headRadius,
            center = Offset(cx, headCenterY),
            style = Stroke(width = outlineStroke)
        )
    }

    // Hair / Crown
    drawArc(
        color = avatar.hairColor,
        startAngle = 185f,
        sweepAngle = 170f,
        useCenter = true,
        topLeft = Offset(cx - headRadius - 0.5f, headCenterY - headRadius - 0.5f),
        size = Size(headRadius * 2f + 1f, headRadius * 1.55f)
    )
    if (avatar.hasCrown) {
        drawRoundRect(
            color = Color(0xFFFFD863),
            topLeft = Offset(cx - 9f, headCenterY - headRadius - 5f),
            size = Size(18f, 6f),
            cornerRadius = CornerRadius(2f, 2f)
        )
    }

    // Style-Distinctive Expressive Eyes!
    when (style) {
        GameVisualStyle.ANIME -> {
            // Large expressive anime eyes with sparkling specular highlights
            drawOval(
                color = Color(0xFF1E1B3A),
                topLeft = Offset(cx + dir * 2.2f - 2.2f, headCenterY - 2.5f),
                size = Size(4.4f, 6.2f)
            )
            drawOval(
                color = Color(0xFF1E1B3A),
                topLeft = Offset(cx + dir * 7.8f - 2.2f, headCenterY - 2.5f),
                size = Size(4.4f, 6.2f)
            )
            drawCircle(color = Color.White, radius = 1.4f, center = Offset(cx + dir * 2.8f, headCenterY - 1.2f))
            drawCircle(color = Color.White, radius = 1.4f, center = Offset(cx + dir * 8.4f, headCenterY - 1.2f))
        }
        GameVisualStyle.CARTOONY -> {
            // Big friendly cartoon eyes + rosy cheeks
            drawCircle(color = Color.White, radius = 3.6f, center = Offset(cx + dir * 3.2f, headCenterY - 1f))
            drawCircle(color = Color.White, radius = 3.6f, center = Offset(cx + dir * 8.6f, headCenterY - 1f))
            drawCircle(color = Color(0xFF181414), radius = 1.9f, center = Offset(cx + dir * 4.0f, headCenterY - 1f))
            drawCircle(color = Color(0xFF181414), radius = 1.9f, center = Offset(cx + dir * 9.4f, headCenterY - 1f))
            drawCircle(color = Color(0x77FF7690), radius = 2.6f, center = Offset(cx + dir * 1.2f, headCenterY + 3.2f))
        }
        GameVisualStyle.REALISTIC -> {
            drawCircle(color = Color(0xFF2B1C14), radius = 1.8f, center = Offset(cx + dir * 3.0f, headCenterY - 0.8f))
            drawCircle(color = Color(0xFF2B1C14), radius = 1.8f, center = Offset(cx + dir * 7.2f, headCenterY - 0.8f))
        }
    }
}

/**
 * Draws an interactive friendly NPC with a gently bobbing speech beacon [!].
 */
fun DrawScope.drawStylizedNpcSprite(
    cx: Float,
    footY: Float,
    robeColor: Color,
    accentColor: Color,
    talked: Boolean,
    elapsedSec: Float,
    style: GameVisualStyle
) {
    val bob = sin(elapsedSec * 3.4f + cx * 0.02f) * 2.5f
    drawOval(color = Color(0x44000000), topLeft = Offset(cx - 15f, footY - 4f), size = Size(30f, 8f))
    drawRoundRect(
        color = robeColor,
        topLeft = Offset(cx - 11f, footY - 33f + bob * 0.3f),
        size = Size(22f, 30f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRect(
        color = accentColor,
        topLeft = Offset(cx - 11f, footY - 20f + bob * 0.3f),
        size = Size(22f, 4.5f)
    )
    drawCircle(color = Color(0xFFE2B48C), radius = 9.5f, center = Offset(cx, footY - 41f + bob * 0.3f))
    if (style == GameVisualStyle.CARTOONY) {
        drawCircle(
            color = Color(0xFF1E1612),
            radius = 9.5f,
            center = Offset(cx, footY - 41f + bob * 0.3f),
            style = Stroke(width = 2.4f)
        )
    }
    // Floating Golden Speech Beacon above NPC if not talked to yet
    val beaconY = footY - 60f + bob
    drawCircle(
        color = if (talked) Color(0xAA62E39E) else Color(0xEEFFE066),
        radius = 8.5f,
        center = Offset(cx, beaconY)
    )
    drawCircle(
        color = Color(0xFF1A2538),
        radius = 2.5f,
        center = Offset(cx, beaconY)
    )
}
