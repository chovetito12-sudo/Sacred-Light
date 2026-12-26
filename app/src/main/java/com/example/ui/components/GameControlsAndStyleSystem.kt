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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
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
import androidx.compose.ui.graphics.drawscope.scale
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

enum class GameGenreTag(
    val labelEn: String,
    val labelEs: String,
    val accentColor: Color
) {
    SIDE_SCROLLER("Side-Scroller Action", "Acción Lateral 2D", Color(0xFFD94F6D)),
    PLATFORMER("Precision Platformer", "Plataformas de Salto", Color(0xFF1E88E5)),
    METROIDVANIA("Metroidvania Quest", "Metroidvania de Reliquias", Color(0xFF8E24AA)),
    ROGUELITE("Roguelite Grace Trials", "Roguelite de Bendiciones", Color(0xFF2E7D32)),
    TOP_DOWN_RPG("Top-Down Action RPG", "RPG de Exploración", Color(0xFF00897B)),
    STRATEGY("Sanctuary Strategy", "Estrategia Ecológica", Color(0xFFEF6C00)),
    CARTOONY_PUZZLE("Cartoony Bible Puzzles", "Rompecabezas Bíblicos", Color(0xFFE53935)),
    CARTOONY_QUIZ("Cartoony Story Quiz", "Quiz Bíblico Ilustrado", Color(0xFFF9A825))
}

enum class ParallaxBiomeTheme {
    TEPEYAC_SUNRISE,
    OCEAN_ARK_HARBOR,
    GALILEE_VALLEY,
    STARLIGHT_NIGHT,
    REDWOOD_FOREST,
    SOLAR_MEADOW,
    CELESTIAL_CLOUDS,
    DESERT_CANYON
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
        const val AUTO_STORY_MATCH_ID = "auto_story_hero"

        fun fromId(id: String?): PlayableHeroAvatar =
            entries.firstOrNull { it.id == id } ?: JUAN_DIEGO

        fun defaultForGame(gameId: String): PlayableHeroAvatar = when (gameId) {
            "game_tepeyac_roses", "tepeyac_rose_quest" -> JUAN_DIEGO
            "game_noah_jonah_voyage", "noah_jonah_voyage" -> YOUNG_DAVID
            "game_prophets_heroes", "prophets_heroes_light" -> ST_JOAN
            "game_earth_rangers", "earth_rangers_rescue" -> ST_FRANCIS
            "rpg_galilee_assisi", "galilee_assisi_rpg" -> ST_FRANCIS
            "rpg_lourdes_daniel", "lourdes_daniel_rpg" -> GUARDIAN_ANGEL
            "rpg_guardians_earth", "guardians_earth_rpg" -> ST_FRANCIS
            "rpg_parables_kingdom", "parables_kingdom_rpg" -> QUEEN_ESTHER
            else -> JUAN_DIEGO
        }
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
    val selectedAvatarId: String = PlayableHeroAvatar.AUTO_STORY_MATCH_ID
) {
    val avatar: PlayableHeroAvatar
        get() = if (selectedAvatarId.isBlank() || selectedAvatarId == PlayableHeroAvatar.AUTO_STORY_MATCH_ID) {
            PlayableHeroAvatar.JUAN_DIEGO
        } else {
            PlayableHeroAvatar.fromId(selectedAvatarId)
        }

    fun resolveAvatarForGame(gameId: String): PlayableHeroAvatar =
        if (selectedAvatarId.isBlank() || selectedAvatarId == PlayableHeroAvatar.AUTO_STORY_MATCH_ID) {
            PlayableHeroAvatar.defaultForGame(gameId)
        } else {
            PlayableHeroAvatar.fromId(selectedAvatarId)
        }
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
            selectedAvatarId = sp.getString(KEY_AVATAR, PlayableHeroAvatar.AUTO_STORY_MATCH_ID)
                ?: PlayableHeroAvatar.AUTO_STORY_MATCH_ID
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
                    FilterChip(
                        selected = prefs.selectedAvatarId == PlayableHeroAvatar.AUTO_STORY_MATCH_ID || prefs.selectedAvatarId.isBlank(),
                        onClick = { persist(prefs.copy(selectedAvatarId = PlayableHeroAvatar.AUTO_STORY_MATCH_ID)) },
                        label = { Text(if (isEs) "Auto • Héroe de Cada Historia" else "Auto • Story-Matched Hero") },
                        modifier = Modifier.testTag("hero_avatar_chip_auto")
                    )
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
    // CRITICAL FIX: always invoke the latest callback across stage/level transitions so movement NEVER locks!
    val latestOnPressChanged by rememberUpdatedState(onPressChanged)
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
                        latestOnPressChanged(true)
                        waitForUpOrCancellation()
                        latestOnPressChanged(false)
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
 * Draws a full 5-layer scrolling parallax scenic biome (sky gradient + celestial body, distant
 * mountain peaks 0.14x, mid rolling hills & arches/trees 0.34x, near swaying foliage/waves 0.64x,
 * and drifting atmospheric clouds, birds & sparkles) — replacing character-portrait backgrounds!
 */
fun DrawScope.drawMultiLayerParallaxBiome(
    biome: ParallaxBiomeTheme,
    elapsedSec: Float,
    camX: Float,
    groundYNorm: Float,
    style: GameVisualStyle,
    particleColor: Color
) {
    val w = size.width
    val h = size.height
    val gY = h * groundYNorm

    val (skyTop, skyMid, skyHorizon) = when (biome) {
        ParallaxBiomeTheme.TEPEYAC_SUNRISE -> Triple(Color(0xFF283C78), Color(0xFFC2647A), Color(0xFFFFCA86))
        ParallaxBiomeTheme.OCEAN_ARK_HARBOR -> Triple(Color(0xFF14528A), Color(0xFF3E9BD4), Color(0xFFB5E8F7))
        ParallaxBiomeTheme.GALILEE_VALLEY -> Triple(Color(0xFF2B6CA3), Color(0xFF6BB5D6), Color(0xFFEAF6D4))
        ParallaxBiomeTheme.STARLIGHT_NIGHT -> Triple(Color(0xFF0A122E), Color(0xFF1A2959), Color(0xFF384D82))
        ParallaxBiomeTheme.REDWOOD_FOREST -> Triple(Color(0xFF1A4F48), Color(0xFF478E7B), Color(0xFFC7E6B8))
        ParallaxBiomeTheme.SOLAR_MEADOW -> Triple(Color(0xFF247BA0), Color(0xFF70C1B3), Color(0xFFFFF3B0))
        ParallaxBiomeTheme.CELESTIAL_CLOUDS -> Triple(Color(0xFF3C5AA6), Color(0xFF8AA8E6), Color(0xFFFFE5B8))
        ParallaxBiomeTheme.DESERT_CANYON -> Triple(Color(0xFF4E3D7A), Color(0xFFD67856), Color(0xFFFFCE85))
    }

    // Layer 0: Multi-stop Sky Gradient
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(skyTop, skyMid, skyHorizon),
            startY = 0f,
            endY = gY + 18f
        ),
        topLeft = Offset.Zero,
        size = Size(w, gY + 24f)
    )

    // Radiant Sun / Crescent Moon & Starfield
    val sunX = w * 0.78f - (camX * 0.03f) % (w * 0.35f)
    val sunY = h * 0.21f
    if (biome == ParallaxBiomeTheme.STARLIGHT_NIGHT) {
        for (s in 0 until 28) {
            val sx = ((s * 67f + 23f) % w)
            val sy = ((s * 39f + 17f) % (gY * 0.65f))
            val alpha = 0.45f + 0.50f * sin(elapsedSec * 3.1f + s)
            drawCircle(Color(0xFFFFF7C2).copy(alpha = alpha.coerceIn(0.2f, 0.95f)), radius = if (s % 4 == 0) 2.6f else 1.5f, center = Offset(sx, sy))
        }
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x88FFF3C4), Color.Transparent),
                center = Offset(sunX, sunY),
                radius = 56f
            ),
            radius = 56f,
            center = Offset(sunX, sunY)
        )
        drawCircle(Color(0xFFFFF7D6), radius = 22f, center = Offset(sunX, sunY))
    } else {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xBBFFF1A8), Color(0x44FFD470), Color.Transparent),
                center = Offset(sunX, sunY),
                radius = 78f
            ),
            radius = 78f,
            center = Offset(sunX, sunY)
        )
        drawCircle(Color(0xFFFFF3B8), radius = 25f, center = Offset(sunX, sunY))
    }

    // Layer 1 (0.14x Parallax): Distant Mountain Peaks / Canyon Mesas / Ocean Horizon
    val farColor = when (biome) {
        ParallaxBiomeTheme.TEPEYAC_SUNRISE -> Color(0xFF5D4B7A)
        ParallaxBiomeTheme.OCEAN_ARK_HARBOR -> Color(0xFF2B6A99)
        ParallaxBiomeTheme.GALILEE_VALLEY -> Color(0xFF53869C)
        ParallaxBiomeTheme.STARLIGHT_NIGHT -> Color(0xFF1F2F5C)
        ParallaxBiomeTheme.REDWOOD_FOREST -> Color(0xFF28594B)
        ParallaxBiomeTheme.SOLAR_MEADOW -> Color(0xFF478B84)
        ParallaxBiomeTheme.CELESTIAL_CLOUDS -> Color(0xFF7B94CC)
        ParallaxBiomeTheme.DESERT_CANYON -> Color(0xFF9C5249)
    }
    val farSpan = 240f
    val farOffset = -(camX * 0.14f) % farSpan
    val farPath = Path().apply {
        moveTo(farOffset - farSpan, gY)
        var x = farOffset - farSpan
        var idx = 0
        while (x < w + farSpan * 2) {
            val peakH = h * (0.24f + ((idx * 37) % 13) * 0.012f)
            if (biome == ParallaxBiomeTheme.DESERT_CANYON) {
                lineTo(x + farSpan * 0.25f, gY - peakH)
                lineTo(x + farSpan * 0.72f, gY - peakH)
                lineTo(x + farSpan, gY - peakH * 0.35f)
            } else {
                lineTo(x + farSpan * 0.5f, gY - peakH)
                lineTo(x + farSpan, gY - peakH * 0.22f)
            }
            x += farSpan
            idx++
        }
        lineTo(w + farSpan, gY + 12f)
        lineTo(-farSpan, gY + 12f)
        close()
    }
    drawPath(farPath, color = farColor.copy(alpha = 0.82f))

    // Layer 2 (0.34x Parallax): Midground Rolling Hills + Landmarks (Chapels, Pines, Sails, Solar Towers)
    val midColor = when (biome) {
        ParallaxBiomeTheme.TEPEYAC_SUNRISE -> Color(0xFF4C6B4E)
        ParallaxBiomeTheme.OCEAN_ARK_HARBOR -> Color(0xFF1D7CA8)
        ParallaxBiomeTheme.GALILEE_VALLEY -> Color(0xFF4B8F5E)
        ParallaxBiomeTheme.STARLIGHT_NIGHT -> Color(0xFF253C63)
        ParallaxBiomeTheme.REDWOOD_FOREST -> Color(0xFF236647)
        ParallaxBiomeTheme.SOLAR_MEADOW -> Color(0xFF4FA361)
        ParallaxBiomeTheme.CELESTIAL_CLOUDS -> Color(0xFFD6E4FA)
        ParallaxBiomeTheme.DESERT_CANYON -> Color(0xFFC47A4E)
    }
    val midSpan = 210f
    val midOffset = -(camX * 0.34f) % midSpan
    var mx = midOffset - midSpan
    var mIdx = 0
    while (mx < w + midSpan) {
        val hillH = if (biome == ParallaxBiomeTheme.OCEAN_ARK_HARBOR) 44f else 66f + (mIdx % 3) * 18f
        drawOval(
            color = midColor.copy(alpha = 0.90f),
            topLeft = Offset(mx - 20f, gY - hillH),
            size = Size(midSpan + 52f, hillH * 2f)
        )
        // Biome-specific mid landmark
        if (biome == ParallaxBiomeTheme.OCEAN_ARK_HARBOR && mIdx % 2 == 0) {
            val waveBob = sin(elapsedSec * 2.5f + mIdx) * 3f
            drawArc(
                color = Color(0xFF6E4427),
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(mx + 60f, gY - 56f + waveBob),
                size = Size(44f, 22f)
            )
            drawLine(Color(0xFFFFF5DC), Offset(mx + 82f, gY - 45f + waveBob), Offset(mx + 82f, gY - 76f + waveBob), strokeWidth = 2.5f)
        } else if ((biome == ParallaxBiomeTheme.SOLAR_MEADOW || biome == ParallaxBiomeTheme.REDWOOD_FOREST) && mIdx % 2 == 1) {
            // Eco Wind Turbine gently spinning in midground!
            val tx = mx + 92f
            val ty = gY - hillH - 36f
            drawLine(Color(0xFFEAF4F8), Offset(tx, gY - hillH + 8f), Offset(tx, ty), strokeWidth = 3f)
            for (blade in 0 until 3) {
                val angle = elapsedSec * 1.9f + blade * 2.094f
                drawLine(
                    color = Color(0xFFF8FCFF),
                    start = Offset(tx, ty),
                    end = Offset(tx + cos(angle) * 18f, ty + sin(angle) * 18f),
                    strokeWidth = 2.4f
                )
            }
        }
        mx += midSpan
        mIdx++
    }

    // Layer 3 (0.64x Parallax): Near Swaying Cypresses/Pines/Palms + Wildflowers/Ripples
    val nearSpan = 165f
    val firstNear = ((camX * 0.64f / nearSpan).toInt() - 1) * nearSpan
    var nx = firstNear
    while (nx < camX * 0.64f + w + nearSpan) {
        val sx = nx - camX * 0.64f
        val sway = sin(elapsedSec * 2.2f + nx * 0.012f) * 4.5f
        when (biome) {
            ParallaxBiomeTheme.OCEAN_ARK_HARBOR -> {
                // Shimmering animated sea foam wave crests
                val waveY = gY - 10f + sin(elapsedSec * 3.8f + nx * 0.04f) * 4f
                drawArc(
                    color = Color(0x99E0F7FF),
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(sx - 28f, waveY),
                    size = Size(56f, 18f),
                    style = Stroke(width = 3f)
                )
            }
            ParallaxBiomeTheme.DESERT_CANYON -> {
                // Desert palms / sandstone arches
                drawRoundRect(Color(0xFF7B4D2B), topLeft = Offset(sx - 4f, gY - 46f), size = Size(8f, 46f), cornerRadius = CornerRadius(3f, 3f))
                drawOval(Color(0xFF3E8A47), topLeft = Offset(sx - 22f + sway, gY - 56f), size = Size(44f, 16f))
            }
            else -> {
                // Lush layered storybook trees with textured crowns
                val trunkColor = Color(0xFF5D3A22)
                val crownBase = when (biome) {
                    ParallaxBiomeTheme.STARLIGHT_NIGHT -> Color(0xFF1E4C4A)
                    ParallaxBiomeTheme.CELESTIAL_CLOUDS -> Color(0xFF6AA889)
                    else -> Color(0xFF2D7A47)
                }
                val crownHighlight = crownBase.copy(
                    red = (crownBase.red + 0.14f).coerceAtMost(1f),
                    green = (crownBase.green + 0.16f).coerceAtMost(1f)
                )
                drawRect(trunkColor, topLeft = Offset(sx - 5f, gY - 42f), size = Size(10f, 42f))
                drawCircle(crownBase, radius = 26f, center = Offset(sx + sway, gY - 52f))
                drawCircle(crownHighlight, radius = 17f, center = Offset(sx - 8f + sway, gY - 60f))
                if (style == GameVisualStyle.CARTOONY) {
                    drawCircle(Color(0x5518291E), radius = 26f, center = Offset(sx + sway, gY - 52f), style = Stroke(width = 2.2f))
                }
                // Blooming wildflowers near tree roots
                drawCircle(Color(0xFFFFE066), radius = 3.2f, center = Offset(sx + 18f, gY - 5f))
                drawCircle(Color(0xFFFF7A9A), radius = 3.0f, center = Offset(sx - 19f, gY - 4f))
            }
        }
        nx += nearSpan
    }

    // Layer 4: Drifting clouds, soaring birds & atmospheric sparkles
    drawAnimatedGameEnvironment(
        elapsedSec = elapsedSec,
        camX = camX,
        groundYNorm = groundYNorm,
        style = style,
        particleColor = particleColor
    )
}

/**
 * Draws a rich, textured, sunlit top-down scenic world (lush meadows, meandering cobblestone paths,
 * shimmering springs, canopy trees with shadows, flowers & glowing fireflies) — zero portrait images!
 */
fun DrawScope.drawLivingTopDownBiomeTerrain(
    biome: ParallaxBiomeTheme,
    elapsedSec: Float,
    heroX: Float,
    heroY: Float,
    style: GameVisualStyle
) {
    val w = size.width
    val h = size.height
    val (grassA, grassB, pathCol, waterCol) = when (biome) {
        ParallaxBiomeTheme.GALILEE_VALLEY -> listOf(Color(0xFF4B9456), Color(0xFF3C7C49), Color(0xFFDDC599), Color(0xFF399FD4))
        ParallaxBiomeTheme.STARLIGHT_NIGHT -> listOf(Color(0xFF1D3557), Color(0xFF162845), Color(0xFF8396B5), Color(0xFF2B6CB0))
        ParallaxBiomeTheme.SOLAR_MEADOW -> listOf(Color(0xFF5CA858), Color(0xFF448E48), Color(0xFFE7D3A4), Color(0xFF34B3D8))
        ParallaxBiomeTheme.DESERT_CANYON -> listOf(Color(0xFFD19A66), Color(0xFFB87F4C), Color(0xFFEED3A7), Color(0xFF3C98B8))
        else -> listOf(Color(0xFF478F58), Color(0xFF347346), Color(0xFFD9C091), Color(0xFF3698C8))
    }

    // Base textured meadow/sand gradient
    drawRect(
        brush = Brush.verticalGradient(colors = listOf(grassA, grassB)),
        topLeft = Offset.Zero,
        size = Size(w, h)
    )

    // Subtle parallax camera offset tied to hero position
    val shiftX = (0.5f - heroX) * 28f
    val shiftY = (0.5f - heroY) * 20f

    // Sunlit grassy patches for natural depth
    for (p in 0 until 8) {
        val px = ((p * 0.17f + 0.08f) * w + shiftX * 0.4f) % (w + 60f)
        val py = ((p * 0.23f + 0.11f) * h + shiftY * 0.4f) % (h + 40f)
        drawOval(
            color = Color.White.copy(alpha = 0.07f),
            topLeft = Offset(px - 45f, py - 24f),
            size = Size(90f, 48f)
        )
    }

    // Shimmering stream / sacred spring along top-right corner
    val waterPath = Path().apply {
        moveTo(w * 0.72f + shiftX, -10f)
        quadraticTo(w * 0.86f + shiftX, h * 0.30f + shiftY, w + 15f, h * 0.42f + shiftY)
        lineTo(w + 15f, -10f)
        close()
    }
    drawPath(waterPath, color = waterCol.copy(alpha = 0.85f))
    val ripple = sin(elapsedSec * 3.5f) * 6f
    drawLine(
        color = Color(0x99E0F7FF),
        start = Offset(w * 0.81f + shiftX + ripple, h * 0.14f + shiftY),
        end = Offset(w * 0.92f + shiftX + ripple, h * 0.17f + shiftY),
        strokeWidth = 3f
    )

    // Warm Cobblestone Village Crossroads
    drawRoundRect(
        color = pathCol.copy(alpha = 0.78f),
        topLeft = Offset(0f, h * 0.46f + shiftY),
        size = Size(w, h * 0.11f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawRoundRect(
        color = pathCol.copy(alpha = 0.78f),
        topLeft = Offset(w * 0.45f + shiftX, 0f),
        size = Size(w * 0.10f, h),
        cornerRadius = CornerRadius(12f, 12f)
    )
    // Center plaza fountain/medallion
    drawCircle(
        color = pathCol,
        radius = 34f,
        center = Offset(w * 0.50f + shiftX, h * 0.515f + shiftY)
    )
    drawCircle(
        color = Color(0x55FFFFFF),
        radius = 24f,
        center = Offset(w * 0.50f + shiftX, h * 0.515f + shiftY),
        style = Stroke(width = 2.5f)
    )

    // Border canopy trees & wildflowers around the clearing edges
    val treeSpots = listOf(
        Offset(0.08f, 0.12f), Offset(0.24f, 0.08f), Offset(0.92f, 0.84f),
        Offset(0.10f, 0.86f), Offset(0.27f, 0.90f), Offset(0.88f, 0.62f)
    )
    treeSpots.forEachIndexed { idx, pt ->
        val tx = w * pt.x + shiftX * 0.85f
        val ty = h * pt.y + shiftY * 0.85f
        val sway = sin(elapsedSec * 2.3f + idx) * 2.5f
        drawCircle(Color(0x44000000), radius = 24f, center = Offset(tx + 5f, ty + 7f))
        drawCircle(Color(0xFF24613B), radius = 24f, center = Offset(tx + sway, ty))
        drawCircle(Color(0xFF3E9457), radius = 16f, center = Offset(tx - 5f + sway, ty - 5f))
        if (style == GameVisualStyle.CARTOONY) {
            drawCircle(Color(0x55102619), radius = 24f, center = Offset(tx + sway, ty), style = Stroke(width = 2.2f))
        }
    }

    // Scattered blooming wildflowers & animated fireflies
    for (f in 0 until 14) {
        val fx = ((f * 97f + 35f) % (w - 24f)) + 12f
        val fy = ((f * 61f + 22f) % (h - 24f)) + 12f
        val petalCol = when (f % 3) {
            0 -> Color(0xFFFFE57F)
            1 -> Color(0xFFFF8BA7)
            else -> Color(0xFFFFFFFF)
        }
        drawCircle(petalCol.copy(alpha = 0.82f), radius = 3.2f, center = Offset(fx, fy))
    }
    for (i in 0 until 12) {
        val fx = ((i * 83f + elapsedSec * (14f + (i % 3) * 4f)) % w)
        val fy = ((i * 57f + sin(elapsedSec * 2.0f + i) * 18f) % h).coerceIn(10f, h - 10f)
        drawCircle(color = Color(0x88FFF2A6), radius = 3.0f, center = Offset(fx, fy))
    }
}

/**
 * Draws living environmental overlays (drifting clouds, soaring birds, atmospheric sparkles)
 * visibly tailored to the game's Visual Style.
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

    // Drifting clouds across upper sky
    val cloudAlpha = when (style) {
        GameVisualStyle.CARTOONY -> 0.72f
        GameVisualStyle.ANIME -> 0.56f
        GameVisualStyle.REALISTIC -> 0.38f
    }
    for (c in 0 until 4) {
        val cx = ((c * (w * 0.32f) + elapsedSec * (11f + c * 3f) - camX * 0.12f) % (w + 140f)) - 70f
        val cy = h * (0.10f + (c % 2) * 0.08f)
        drawOval(
            color = Color.White.copy(alpha = cloudAlpha),
            topLeft = Offset(cx, cy),
            size = Size(86f, 26f)
        )
        drawOval(
            color = Color.White.copy(alpha = cloudAlpha * 0.92f),
            topLeft = Offset(cx + 18f, cy - 11f),
            size = Size(54f, 24f)
        )
        if (style == GameVisualStyle.CARTOONY) {
            drawOval(
                color = Color(0x441B2D45),
                topLeft = Offset(cx, cy),
                size = Size(86f, 26f),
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
            color = if (style == GameVisualStyle.ANIME) Color(0xEEFFF4CC) else Color(0xCC1E2C40),
            style = Stroke(width = if (style == GameVisualStyle.CARTOONY) 3.2f else 2.2f)
        )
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
 * Large, rich, textured hero sprite renderer (~1.36x larger!) that adapts visibly to ANIME,
 * CARTOONY, and REALISTIC styles and renders the story-matched or chosen PlayableHeroAvatar
 * with layered robe folds, collar trim, specular highlights, animated stride, props, and wings!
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
    dashActive: Boolean = false,
    scaleFactor: Float = 1.36f
) {
    scale(scaleX = scaleFactor, scaleY = scaleFactor, pivot = Offset(cx, footY)) {
        val dir = if (facingRight) 1f else -1f
        val stride = if (isMoving) sin(elapsedSec * 16f) * 6.5f else 0f
        val bounce = if (isMoving) abs(sin(elapsedSec * 16f)) * (if (style == GameVisualStyle.CARTOONY) 4.5f else 2.2f) else 0f
        val sy = footY - bounce
        val outlineStroke = when (style) {
            GameVisualStyle.CARTOONY -> 2.8f
            GameVisualStyle.ANIME -> 1.5f
            GameVisualStyle.REALISTIC -> 0.8f
        }

        // Ground shadow
        drawOval(
            color = Color(0x55000000),
            topLeft = Offset(cx - 20f, footY - 4f),
            size = Size(40f, 10f)
        )

        // Dash speedlines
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
                    radius = 37f
                ),
                radius = 37f + sin(elapsedSec * 8f) * 2.5f,
                center = Offset(cx, sy - 28f)
            )
        }

        // Guardian Angel animated layered feathered wings!
        if (avatar.hasWings) {
            val wingFlap = sin(elapsedSec * 8f) * 4f
            drawOval(color = Color(0xEEFFFFFF), topLeft = Offset(cx - 30f, sy - 45f + wingFlap), size = Size(22f, 28f))
            drawOval(color = Color(0xCCBCE6FF), topLeft = Offset(cx - 26f, sy - 41f + wingFlap), size = Size(14f, 18f))
            drawOval(color = Color(0xEEFFFFFF), topLeft = Offset(cx + 8f, sy - 45f + wingFlap), size = Size(22f, 28f))
            drawOval(color = Color(0xCCBCE6FF), topLeft = Offset(cx + 12f, sy - 41f + wingFlap), size = Size(14f, 18f))
        }

        // Radiant Halo behind head
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xBBFFE98A), Color.Transparent),
                center = Offset(cx, sy - 49f),
                radius = if (style == GameVisualStyle.ANIME) 23f else 18f
            ),
            radius = if (style == GameVisualStyle.ANIME) 23f else 18f,
            center = Offset(cx, sy - 49f)
        )

        // Flowing Textured Mantle / Cape behind hero
        val capeFlutter = if (isMoving) sin(elapsedSec * 14f) * 5.5f else sin(elapsedSec * 3f) * 1.5f
        drawRoundRect(
            brush = Brush.verticalGradient(
                colors = listOf(avatar.mantleColor, avatar.mantleColor.copy(alpha = 0.85f))
            ),
            topLeft = Offset(cx - 15f - dir * 8f, sy - 40f + capeFlutter * 0.25f),
            size = Size(17f, 29f),
            cornerRadius = CornerRadius(6f, 6f)
        )

        // Animated Boots / Legs with Highlight
        drawRoundRect(
            color = Color(0xFF4A2E1B),
            topLeft = Offset(cx - 9.5f + stride, sy - 11.5f),
            size = Size(8f, 11.5f),
            cornerRadius = CornerRadius(3f, 3f)
        )
        drawRoundRect(
            color = Color(0xFF4A2E1B),
            topLeft = Offset(cx + 2f - stride, sy - 11.5f),
            size = Size(8f, 11.5f),
            cornerRadius = CornerRadius(3f, 3f)
        )

        // Richly Textured Tunic / Robe with Layered Gradient Shading & Drapery Folds
        val robeTopLeft = Offset(cx - 13.5f, sy - 39f)
        val robeSize = Size(27f, 30f)
        drawRoundRect(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    avatar.robeColor.copy(alpha = 0.88f),
                    avatar.robeColor,
                    avatar.mantleColor.copy(alpha = 0.92f)
                )
            ),
            topLeft = robeTopLeft,
            size = robeSize,
            cornerRadius = CornerRadius(if (style == GameVisualStyle.CARTOONY) 9f else 6f, 6f)
        )
        // Fabric drapery folds & sunlit shoulder highlight
        drawLine(
            color = Color(0x33FFFFFF),
            start = Offset(cx - 5f, sy - 36f),
            end = Offset(cx - 6.5f, sy - 12f),
            strokeWidth = 2.0f
        )
        drawLine(
            color = Color(0x28000000),
            start = Offset(cx + 4f, sy - 35f),
            end = Offset(cx + 5.5f, sy - 11f),
            strokeWidth = 1.8f
        )
        // Embroidered Collar Trim
        drawRoundRect(
            color = avatar.accentColor.copy(alpha = 0.9f),
            topLeft = Offset(cx - 9f, sy - 39f),
            size = Size(18f, 4f),
            cornerRadius = CornerRadius(2f, 2f)
        )
        if (outlineStroke > 0f) {
            drawRoundRect(
                color = Color(0xFF1F1612),
                topLeft = robeTopLeft,
                size = robeSize,
                cornerRadius = CornerRadius(6f, 6f),
                style = Stroke(width = outlineStroke)
            )
        }
        // Sash / Belt with Golden Clasp
        drawRect(
            color = avatar.accentColor,
            topLeft = Offset(cx - 13.5f, sy - 23f),
            size = Size(27f, 5.5f)
        )
        drawCircle(
            color = Color(0xFFFFE57F),
            radius = 3.0f,
            center = Offset(cx + dir * 2f, sy - 20.2f)
        )

        // Signature Avatar Prop (Harp, Songbird, Banner, or Pilgrim Rose Staff!)
        when {
            avatar.hasHarp -> {
                drawOval(
                    color = Color(0xFFFFD863),
                    topLeft = Offset(cx + dir * 11f, sy - 38f),
                    size = Size(12f, 19f),
                    style = Stroke(width = 3f)
                )
            }
            avatar.hasBird -> {
                val birdBob = sin(elapsedSec * 7f) * 2.5f
                drawCircle(color = Color(0xFF3FA9F5), radius = 5.4f, center = Offset(cx + dir * 16f, sy - 43f + birdBob))
                drawCircle(color = Color(0xFFFFC107), radius = 2.2f, center = Offset(cx + dir * 20.5f, sy - 43f + birdBob))
            }
            avatar.hasBanner -> {
                drawRect(color = Color(0xFFE2E8F0), topLeft = Offset(cx + dir * 14f, sy - 56f), size = Size(3f, 46f))
                drawRoundRect(
                    color = Color(0xFF2B59A2),
                    topLeft = Offset(cx + dir * 16f, sy - 55f),
                    size = Size(17f, 13f),
                    cornerRadius = CornerRadius(2f, 2f)
                )
                drawLine(Color(0xFFFFD863), Offset(cx + dir * 24f, sy - 53f), Offset(cx + dir * 24f, sy - 44f), strokeWidth = 2f)
            }
            else -> {
                drawRect(color = Color(0xFF6B4226), topLeft = Offset(cx + dir * 14f, sy - 46f), size = Size(3.6f, 38f))
                drawCircle(color = avatar.accentColor, radius = 5.5f, center = Offset(cx + dir * 15.5f, sy - 47f))
                drawCircle(color = Color(0xFFFFE588), radius = 2.2f, center = Offset(cx + dir * 15.5f, sy - 47f))
            }
        }

        // Head with Soft Shading
        val headRadius = when (style) {
            GameVisualStyle.CARTOONY -> 13.8f
            GameVisualStyle.ANIME -> 12.2f
            GameVisualStyle.REALISTIC -> 11.2f
        }
        val headCenterY = sy - 39f - headRadius + 1f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(avatar.skinColor, avatar.skinColor.copy(alpha = 0.88f)),
                center = Offset(cx - 2f, headCenterY - 2f),
                radius = headRadius
            ),
            radius = headRadius,
            center = Offset(cx, headCenterY)
        )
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
                topLeft = Offset(cx - 9.5f, headCenterY - headRadius - 5.5f),
                size = Size(19f, 6.5f),
                cornerRadius = CornerRadius(2f, 2f)
            )
        }

        // Style-Distinctive Expressive Eyes & Warm Smile
        when (style) {
            GameVisualStyle.ANIME -> {
                drawOval(color = Color(0xFF1E1B3A), topLeft = Offset(cx + dir * 2.2f - 2.2f, headCenterY - 2.5f), size = Size(4.4f, 6.2f))
                drawOval(color = Color(0xFF1E1B3A), topLeft = Offset(cx + dir * 7.8f - 2.2f, headCenterY - 2.5f), size = Size(4.4f, 6.2f))
                drawCircle(color = Color.White, radius = 1.5f, center = Offset(cx + dir * 2.8f, headCenterY - 1.2f))
                drawCircle(color = Color.White, radius = 1.5f, center = Offset(cx + dir * 8.4f, headCenterY - 1.2f))
            }
            GameVisualStyle.CARTOONY -> {
                drawCircle(color = Color.White, radius = 3.7f, center = Offset(cx + dir * 3.2f, headCenterY - 1f))
                drawCircle(color = Color.White, radius = 3.7f, center = Offset(cx + dir * 8.6f, headCenterY - 1f))
                drawCircle(color = Color(0xFF181414), radius = 2.0f, center = Offset(cx + dir * 4.0f, headCenterY - 1f))
                drawCircle(color = Color(0xFF181414), radius = 2.0f, center = Offset(cx + dir * 9.4f, headCenterY - 1f))
                drawCircle(color = Color(0x77FF7690), radius = 2.7f, center = Offset(cx + dir * 1.2f, headCenterY + 3.2f))
            }
            GameVisualStyle.REALISTIC -> {
                drawCircle(color = Color(0xFF2B1C14), radius = 1.9f, center = Offset(cx + dir * 3.0f, headCenterY - 0.8f))
                drawCircle(color = Color(0xFF2B1C14), radius = 1.9f, center = Offset(cx + dir * 7.2f, headCenterY - 0.8f))
            }
        }
        drawArc(
            color = Color(0xFF6B3A2A),
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(cx + dir * 2f - 2f, headCenterY + 2.5f),
            size = Size(6.5f, 4.2f),
            style = Stroke(width = 1.5f)
        )
    }
}

/**
 * Draws a larger, textured interactive friendly NPC with a gently bobbing speech beacon.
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
    scale(scaleX = 1.24f, scaleY = 1.24f, pivot = Offset(cx, footY)) {
        val bob = sin(elapsedSec * 3.4f + cx * 0.02f) * 2.5f
        drawOval(color = Color(0x44000000), topLeft = Offset(cx - 15f, footY - 4f), size = Size(30f, 8f))
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(robeColor.copy(alpha = 0.88f), robeColor, robeColor.copy(alpha = 0.78f))),
            topLeft = Offset(cx - 11.5f, footY - 34f + bob * 0.3f),
            size = Size(23f, 31f),
            cornerRadius = CornerRadius(6f, 6f)
        )
        drawRect(
            color = accentColor,
            topLeft = Offset(cx - 11.5f, footY - 20f + bob * 0.3f),
            size = Size(23f, 4.8f)
        )
        drawCircle(color = Color(0xFFE2B48C), radius = 10f, center = Offset(cx, footY - 42f + bob * 0.3f))
        if (style == GameVisualStyle.CARTOONY) {
            drawCircle(
                color = Color(0xFF1E1612),
                radius = 10f,
                center = Offset(cx, footY - 42f + bob * 0.3f),
                style = Stroke(width = 2.4f)
            )
        }
        drawCircle(color = Color(0xFF2B1C14), radius = 1.7f, center = Offset(cx - 3.2f, footY - 43f + bob * 0.3f))
        drawCircle(color = Color(0xFF2B1C14), radius = 1.7f, center = Offset(cx + 3.2f, footY - 43f + bob * 0.3f))

        // Floating Golden Speech Beacon above NPC if not talked to yet
        val beaconY = footY - 62f + bob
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
}
