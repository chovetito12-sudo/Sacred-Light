package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class StoryActorKind {
    ANGEL_CHORUS,
    JESUS_BLESSING,
    MARY_GRACE,
    JUAN_DIEGO_ROSES,
    KIDS_GARDEN_FRIENDS,
    SHEPHERD_AND_LAMB,
    BOAT_AND_DOVE,
    WHALE_AND_WAVES,
    MOSES_RED_SEA,
    GENTLE_LION_PRAYER,
    PENTECOST_DOVE
}

enum class StoryAtmosphereEffect {
    ROSES_FALLING,
    STARLIGHT_BETHLEHEM,
    OCEAN_WAVES_RAINBOW,
    MUSICAL_NOTES,
    BIRDS_AND_BUTTERFLIES,
    GOLDEN_FLAMES_LIGHT
}

data class StoryAnimationPlan(
    val primaryActor: StoryActorKind,
    val secondaryActor: StoryActorKind?,
    val atmosphere: StoryAtmosphereEffect,
    val actionLabelEn: String,
    val actionLabelEs: String
)

/**
 * Analyzes the actual text, heading, and speaker of any Classical or Kids Garden story scene
 * (in English or Spanish) and builds a living character + atmosphere animation plan.
 */
object StorySceneChoreographer {

    fun planFor(
        sceneHeading: String,
        sceneText: String,
        speakerHint: String = "",
        isKidsStyle: Boolean = false
    ): StoryAnimationPlan {
        val text = "$sceneHeading $sceneText $speakerHint".lowercase()

        val hasWhale = containsAny(text, "whale", "ballena", "jonah", "jonás", "jonas", "big fish", "gran pez")
        val hasRedSea = containsAny(text, "red sea", "mar rojo", "moses", "moisés", "moises", "parted", "abrió el mar", "staff", "vara")
        val hasArkOrStorm = containsAny(text, "ark", "arca", "noah", "noé", "noe", "storm", "tormenta", "boat", "barca", "ship", "barco", "galilee", "galilea", "waves", "olas", "rainbow", "arcoíris", "arcoiris")
        val hasPentecost = containsAny(text, "pentecost", "pentecostés", "pentecostes", "flame", "llama", "tongues of fire", "lenguas de fuego", "holy spirit", "espíritu santo", "espiritu santo")
        val hasLionOrWolf = containsAny(text, "lion", "león", "leon", "wolf", "lobo", "daniel", "gubbio")
        val hasRosesOrJuanDiego = containsAny(text, "juan diego", "tilma", "tepeyac", "rose", "rosa", "guadalupe", "thérèse", "therese", "teresita", "lima")
        val hasShepherdOrHarp = containsAny(text, "sheep", "oveja", "lamb", "cordero", "shepherd", "pastor", "david", "harp", "arpa", "flock", "rebaño")
        val hasAngel = containsAny(text, "angel", "ángel", "seraph", "serafín", "serafin", "cherub", "querubín", "querubin", "gabriel", "raphael", "rafael", "michael", "miguel", "wings", "alas")
        val hasMary = speakerHint.equals("MARY", ignoreCase = true) ||
            containsAny(text, "mary", "maría", "maria", "virgen", "our lady", "lourdes", "fatima", "fátima", "nazareth", "nazaret", "annunciation", "anunciación", "bernadette")
        val hasJesus = speakerHint.equals("JESUS", ignoreCase = true) ||
            containsAny(text, "jesus", "jesús", "christ", "cristo", "loaves", "panes", "sycamore", "sicómoro", "zacchaeus", "zaqueo", "samaritan", "samaritano", "emmaus", "emaús", "transfigur", "cana", "caná", "beatitud", "manger", "pesebre")
        val hasMusic = containsAny(text, "sing", "cant", "song", "canción", "harp", "arpa", "music", "música", "psalm", "salmo", "choir", "coro", "melody", "melodía")
        val hasStarOrNight = containsAny(text, "star", "estrella", "bethlehem", "belén", "belen", "night", "noche", "moon", "luna", "magi", "reyes", "nativity", "navidad")
        val hasBirdsOrGarden = containsAny(text, "bird", "pájaro", "pajaro", "dove", "paloma", "butterfly", "mariposa", "garden", "jardín", "jardin", "forest", "bosque", "creation", "creación", "francis", "francisco", "shamrock", "trébol", "kateri", "tree", "árbol")

        val primary = when {
            hasWhale -> StoryActorKind.WHALE_AND_WAVES
            hasRedSea -> StoryActorKind.MOSES_RED_SEA
            hasPentecost -> StoryActorKind.PENTECOST_DOVE
            hasLionOrWolf -> StoryActorKind.GENTLE_LION_PRAYER
            hasArkOrStorm -> StoryActorKind.BOAT_AND_DOVE
            hasRosesOrJuanDiego -> StoryActorKind.JUAN_DIEGO_ROSES
            hasShepherdOrHarp -> StoryActorKind.SHEPHERD_AND_LAMB
            hasMary -> StoryActorKind.MARY_GRACE
            hasJesus -> StoryActorKind.JESUS_BLESSING
            hasAngel -> StoryActorKind.ANGEL_CHORUS
            isKidsStyle -> StoryActorKind.KIDS_GARDEN_FRIENDS
            else -> StoryActorKind.JESUS_BLESSING
        }

        val secondary: StoryActorKind? = when {
            primary != StoryActorKind.ANGEL_CHORUS && hasAngel -> StoryActorKind.ANGEL_CHORUS
            isKidsStyle && primary != StoryActorKind.KIDS_GARDEN_FRIENDS &&
                containsAny(text, "maya", "mateo", "amara", "child", "niñ", "boy", "girl", "friend", "amigo") ->
                StoryActorKind.KIDS_GARDEN_FRIENDS
            primary == StoryActorKind.JUAN_DIEGO_ROSES && hasMary -> StoryActorKind.MARY_GRACE
            primary == StoryActorKind.BOAT_AND_DOVE && hasJesus -> StoryActorKind.JESUS_BLESSING
            else -> null
        }

        val atmosphere = when {
            hasRosesOrJuanDiego -> StoryAtmosphereEffect.ROSES_FALLING
            hasWhale || hasRedSea || hasArkOrStorm -> StoryAtmosphereEffect.OCEAN_WAVES_RAINBOW
            hasPentecost -> StoryAtmosphereEffect.GOLDEN_FLAMES_LIGHT
            hasMusic -> StoryAtmosphereEffect.MUSICAL_NOTES
            hasStarOrNight -> StoryAtmosphereEffect.STARLIGHT_BETHLEHEM
            hasBirdsOrGarden -> StoryAtmosphereEffect.BIRDS_AND_BUTTERFLIES
            else -> StoryAtmosphereEffect.GOLDEN_FLAMES_LIGHT
        }

        val (labelEn, labelEs) = when (primary) {
            StoryActorKind.WHALE_AND_WAVES -> "Whale & Rolling Sea" to "Ballena y Olas"
            StoryActorKind.MOSES_RED_SEA -> "Parting Waters" to "Aguas Abriéndose"
            StoryActorKind.PENTECOST_DOVE -> "Dove & Living Flame" to "Paloma y Llama Viva"
            StoryActorKind.GENTLE_LION_PRAYER -> "Peaceful Prayer & Lion" to "Oración y León Manso"
            StoryActorKind.BOAT_AND_DOVE -> "Sailing Waves & Dove" to "Barca, Olas y Paloma"
            StoryActorKind.JUAN_DIEGO_ROSES -> "Tilma & Blooming Roses" to "Tilma y Rosas"
            StoryActorKind.SHEPHERD_AND_LAMB -> "Shepherd & Happy Lamb" to "Pastor y Cordero"
            StoryActorKind.MARY_GRACE -> "Mother Mary's Blessing" to "Bendición de María"
            StoryActorKind.JESUS_BLESSING -> "Jesus Speaking Peace" to "Jesús Hablando Paz"
            StoryActorKind.ANGEL_CHORUS -> "Angels in Flight" to "Ángeles en Vuelo"
            StoryActorKind.KIDS_GARDEN_FRIENDS -> "Garden Friends Dancing" to "Amigos del Jardín"
        }

        return StoryAnimationPlan(
            primaryActor = primary,
            secondaryActor = secondary,
            atmosphere = atmosphere,
            actionLabelEn = labelEn,
            actionLabelEs = labelEs
        )
    }

    private fun containsAny(haystack: String, vararg needles: String): Boolean =
        needles.any { haystack.contains(it) }
}

/**
 * Draws living atmospheric motion + story-reactive characters directly onto the Compose Canvas.
 */
fun DrawScope.drawStoryChoreography(
    plan: StoryAnimationPlan,
    phase: Float,        // 0..2π continuous loop
    slowWave: Float,     // 0..1 reversing ease
    isSpeaking: Boolean,
    tapBurstOrigin: Offset?,
    tapBurstProgress: Float // 0..1
) {
    // 1. Living Atmosphere Layer
    when (plan.atmosphere) {
        StoryAtmosphereEffect.ROSES_FALLING -> drawFallingRoses(phase, slowWave)
        StoryAtmosphereEffect.STARLIGHT_BETHLEHEM -> drawStarlightSky(phase, slowWave)
        StoryAtmosphereEffect.OCEAN_WAVES_RAINBOW -> drawWavesAndRainbow(phase, slowWave)
        StoryAtmosphereEffect.MUSICAL_NOTES -> drawFloatingMusicNotes(phase)
        StoryAtmosphereEffect.BIRDS_AND_BUTTERFLIES -> drawBirdsAndButterflies(phase, slowWave)
        StoryAtmosphereEffect.GOLDEN_FLAMES_LIGHT -> drawGoldenSunbeamsAndFlames(phase, slowWave)
    }

    // 2. Animated Characters reacting to the scene
    val speakBoost = if (isSpeaking) 1.35f else 1.0f
    drawStoryActor(
        kind = plan.primaryActor,
        anchor = Offset(size.width * 0.78f, size.height * 0.68f),
        scale = 1.0f,
        phase = phase * speakBoost,
        slowWave = slowWave,
        isSpeaking = isSpeaking
    )

    plan.secondaryActor?.let { second ->
        val secondAnchor = if (second == StoryActorKind.ANGEL_CHORUS) {
            Offset(size.width * 0.24f, size.height * 0.34f)
        } else {
            Offset(size.width * 0.22f, size.height * 0.72f)
        }
        drawStoryActor(
            kind = second,
            anchor = secondAnchor,
            scale = 0.78f,
            phase = phase * 1.1f + 1.2f,
            slowWave = slowWave,
            isSpeaking = false
        )
    }

    // 3. Interactive Tap Sparkle Burst
    if (tapBurstOrigin != null && tapBurstProgress in 0.01f..0.99f) {
        val alpha = (1f - tapBurstProgress).coerceIn(0f, 1f)
        val radius = 14f + tapBurstProgress * 92f
        for (i in 0 until 10) {
            val angle = (i * (2.0 * PI / 10.0)).toFloat() + tapBurstProgress * 0.9f
            val pt = Offset(
                tapBurstOrigin.x + cos(angle) * radius,
                tapBurstOrigin.y + sin(angle) * radius
            )
            drawStarFourPoint(
                center = pt,
                radius = (8f * (1f - tapBurstProgress * 0.5f)).coerceAtLeast(2.5f),
                color = if (i % 2 == 0) Color(0xFFFFE58A).copy(alpha = alpha) else Color(0xFFFF8AA8).copy(alpha = alpha)
            )
        }
    }
}

private fun DrawScope.drawStoryActor(
    kind: StoryActorKind,
    anchor: Offset,
    scale: Float,
    phase: Float,
    slowWave: Float,
    isSpeaking: Boolean
) {
    val bobY = sin(phase) * 7f * scale
    val swayX = cos(phase * 0.5f) * 8f * scale
    val pos = Offset(anchor.x + swayX, anchor.y + bobY)

    // Soft glowing aura behind active character (pulses stronger while narrating!)
    val auraRadius = (46f + if (isSpeaking) sin(phase * 2f) * 9f else 0f) * scale
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                Color(0xFFFFEEAA).copy(alpha = if (isSpeaking) 0.52f else 0.30f),
                Color.Transparent
            ),
            center = pos,
            radius = auraRadius
        ),
        radius = auraRadius,
        center = pos
    )

    when (kind) {
        StoryActorKind.ANGEL_CHORUS -> drawAnimatedAngel(
            center = Offset(pos.x, pos.y - 28f * scale),
            scale = scale,
            phase = phase
        )
        StoryActorKind.JESUS_BLESSING -> drawAnimatedRoedFigure(
            center = pos,
            scale = scale,
            phase = phase,
            robeColor = Color(0xFFFAF5EA),
            mantleColor = Color(0xFFB8323B),
            skinColor = Color(0xFFD9A37C),
            haloGold = true,
            raiseRightHand = true,
            holdRoses = false
        )
        StoryActorKind.MARY_GRACE -> drawAnimatedRoedFigure(
            center = pos,
            scale = scale,
            phase = phase,
            robeColor = Color(0xFFF6EFE6),
            mantleColor = Color(0xFF1F5EA8),
            skinColor = Color(0xFFE3B694),
            haloGold = true,
            raiseRightHand = false,
            holdRoses = false,
            starryHalo = true
        )
        StoryActorKind.JUAN_DIEGO_ROSES -> drawAnimatedRoedFigure(
            center = pos,
            scale = scale,
            phase = phase,
            robeColor = Color(0xFFE5D2B5),
            mantleColor = Color(0xFFC99B63),
            skinColor = Color(0xFFC48A62),
            haloGold = true,
            raiseRightHand = false,
            holdRoses = true
        )
        StoryActorKind.KIDS_GARDEN_FRIENDS -> {
            val hop1 = kotlin.math.abs(sin(phase * 1.4f)) * -12f * scale
            val hop2 = kotlin.math.abs(sin(phase * 1.4f + 1.1f)) * -12f * scale
            drawAnimatedKid(
                center = Offset(pos.x - 24f * scale, pos.y + hop1),
                scale = scale * 0.85f,
                phase = phase,
                shirtColor = Color(0xFFE95C78),
                skinColor = Color(0xFFD1936A)
            )
            drawAnimatedKid(
                center = Offset(pos.x + 14f * scale, pos.y + hop2),
                scale = scale * 0.85f,
                phase = phase + 1.2f,
                shirtColor = Color(0xFF2FA48F),
                skinColor = Color(0xFF9C6644)
            )
        }
        StoryActorKind.SHEPHERD_AND_LAMB -> {
            drawAnimatedRoedFigure(
                center = Offset(pos.x - 10f * scale, pos.y),
                scale = scale * 0.92f,
                phase = phase,
                robeColor = Color(0xFFE8D7B9),
                mantleColor = Color(0xFF4F7A4D),
                skinColor = Color(0xFFD8A07A),
                haloGold = false,
                raiseRightHand = true,
                holdRoses = false
            )
            val lambHop = kotlin.math.abs(sin(phase * 1.6f)) * -8f * scale
            drawAnimatedLamb(
                center = Offset(pos.x + 26f * scale, pos.y + 18f * scale + lambHop),
                scale = scale * 0.9f
            )
        }
        StoryActorKind.BOAT_AND_DOVE -> {
            drawAnimatedBoat(
                center = Offset(pos.x - 8f * scale, pos.y + 8f * scale),
                scale = scale,
                tiltDeg = sin(phase) * 9f
            )
            drawAnimatedDove(
                center = Offset(
                    size.width * (0.25f + slowWave * 0.52f),
                    size.height * (0.28f + sin(phase * 1.5f) * 0.05f)
                ),
                scale = scale * 0.95f,
                wingFlap = sin(phase * 3.2f)
            )
        }
        StoryActorKind.WHALE_AND_WAVES -> {
            val leap = sin(phase) * 14f * scale
            drawAnimatedWhale(
                center = Offset(pos.x - 10f * scale, pos.y - leap * 0.6f),
                scale = scale,
                phase = phase
            )
        }
        StoryActorKind.MOSES_RED_SEA -> {
            drawAnimatedRoedFigure(
                center = pos,
                scale = scale,
                phase = phase,
                robeColor = Color(0xFFD6B991),
                mantleColor = Color(0xFF6B4E37),
                skinColor = Color(0xFFCFA07B),
                haloGold = false,
                raiseRightHand = true,
                holdRoses = false,
                holdStaff = true
            )
        }
        StoryActorKind.GENTLE_LION_PRAYER -> {
            drawAnimatedLion(
                center = Offset(pos.x - 12f * scale, pos.y + 12f * scale),
                scale = scale,
                phase = phase
            )
            drawAnimatedAngel(
                center = Offset(pos.x + 12f * scale, pos.y - 44f * scale),
                scale = scale * 0.68f,
                phase = phase + 0.8f
            )
        }
        StoryActorKind.PENTECOST_DOVE -> {
            drawAnimatedDove(
                center = Offset(size.width * 0.5f, size.height * 0.34f + sin(phase) * 8f),
                scale = scale * 1.35f,
                wingFlap = sin(phase * 2.4f),
                glowGolden = true
            )
        }
    }
}

private fun DrawScope.drawAnimatedAngel(center: Offset, scale: Float, phase: Float) {
    val flap = sin(phase * 2.6f) * 16f
    // Left & Right sweeping golden-white wings
    rotate(degrees = -18f - flap, pivot = center) {
        drawOval(
            color = Color(0xFFFFF8E1).copy(alpha = 0.88f),
            topLeft = Offset(center.x - 42f * scale, center.y - 14f * scale),
            size = Size(38f * scale, 18f * scale)
        )
    }
    rotate(degrees = 18f + flap, pivot = center) {
        drawOval(
            color = Color(0xFFFFF8E1).copy(alpha = 0.88f),
            topLeft = Offset(center.x + 4f * scale, center.y - 14f * scale),
            size = Size(38f * scale, 18f * scale)
        )
    }
    // Luminous robe
    val robe = Path().apply {
        moveTo(center.x, center.y - 8f * scale)
        lineTo(center.x - 15f * scale, center.y + 26f * scale)
        lineTo(center.x + 15f * scale, center.y + 26f * scale)
        close()
    }
    drawPath(robe, color = Color(0xFFFFFDF7))
    // Head
    drawCircle(
        color = Color(0xFFF2C9A4),
        radius = 8.5f * scale,
        center = Offset(center.x, center.y - 14f * scale)
    )
    // Glowing golden halo
    drawOval(
        color = Color(0xFFFFD86B),
        topLeft = Offset(center.x - 11f * scale, center.y - 28f * scale),
        size = Size(22f * scale, 6f * scale),
        style = Stroke(width = 2.6f * scale)
    )
}

private fun DrawScope.drawAnimatedRoedFigure(
    center: Offset,
    scale: Float,
    phase: Float,
    robeColor: Color,
    mantleColor: Color,
    skinColor: Color,
    haloGold: Boolean,
    raiseRightHand: Boolean,
    holdRoses: Boolean,
    starryHalo: Boolean = false,
    holdStaff: Boolean = false
) {
    val armWave = sin(phase * 1.8f) * 7f * scale

    // Halo
    if (haloGold) {
        drawCircle(
            color = Color(0xFFFFDF7A).copy(alpha = 0.72f),
            radius = 15f * scale,
            center = Offset(center.x, center.y - 26f * scale)
        )
    }
    if (starryHalo) {
        for (i in 0 until 7) {
            val a = (-PI + i * (PI / 6.0)).toFloat()
            val sx = center.x + cos(a) * 20f * scale
            val sy = center.y - 26f * scale + sin(a) * 16f * scale
            drawCircle(
                color = Color(0xFFFFF3B0),
                radius = (2.1f + sin(phase + i) * 0.7f) * scale,
                center = Offset(sx, sy)
            )
        }
    }

    // Robe body
    val body = Path().apply {
        moveTo(center.x - 11f * scale, center.y - 12f * scale)
        lineTo(center.x + 11f * scale, center.y - 12f * scale)
        lineTo(center.x + 18f * scale, center.y + 30f * scale)
        lineTo(center.x - 18f * scale, center.y + 30f * scale)
        close()
    }
    drawPath(body, color = robeColor)

    // Mantle / Cloak drape
    val mantle = Path().apply {
        moveTo(center.x - 12f * scale, center.y - 12f * scale)
        lineTo(center.x + 4f * scale, center.y - 10f * scale)
        lineTo(center.x - 6f * scale, center.y + 28f * scale)
        lineTo(center.x - 19f * scale, center.y + 26f * scale)
        close()
    }
    drawPath(mantle, color = mantleColor)

    // Head
    drawCircle(
        color = skinColor,
        radius = 9.5f * scale,
        center = Offset(center.x, center.y - 24f * scale)
    )

    // Expressive gesturing arms
    val rightEnd = if (raiseRightHand) {
        Offset(center.x + 22f * scale, center.y - 20f * scale + armWave)
    } else {
        Offset(center.x + 17f * scale, center.y + 2f * scale + armWave * 0.4f)
    }
    drawLine(
        color = skinColor,
        start = Offset(center.x + 9f * scale, center.y - 8f * scale),
        end = rightEnd,
        strokeWidth = 4.2f * scale,
        cap = StrokeCap.Round
    )
    drawLine(
        color = skinColor,
        start = Offset(center.x - 9f * scale, center.y - 8f * scale),
        end = Offset(center.x - 18f * scale, center.y + 2f * scale - armWave * 0.4f),
        strokeWidth = 4.2f * scale,
        cap = StrokeCap.Round
    )

    // Wooden staff for Moses
    if (holdStaff) {
        drawLine(
            color = Color(0xFF7D532D),
            start = Offset(rightEnd.x, rightEnd.y - 20f * scale),
            end = Offset(rightEnd.x + 2f * scale, center.y + 32f * scale),
            strokeWidth = 3.5f * scale,
            cap = StrokeCap.Round
        )
    }

    // Blooming roses spilling from Juan Diego's tilma
    if (holdRoses) {
        val roseColors = listOf(Color(0xFFE63956), Color(0xFFFF758F), Color(0xFFFFD166))
        for (i in 0 until 5) {
            val rx = center.x + (-10f + i * 5.2f) * scale
            val ry = center.y + (2f + sin(phase * 2f + i) * 3f) * scale
            drawCircle(
                color = roseColors[i % roseColors.size],
                radius = 4.5f * scale,
                center = Offset(rx, ry)
            )
        }
    }
}

private fun DrawScope.drawAnimatedKid(
    center: Offset,
    scale: Float,
    phase: Float,
    shirtColor: Color,
    skinColor: Color
) {
    val wave = sin(phase * 2.5f) * 9f * scale
    // Cheerful shirt
    drawRoundRect(
        color = shirtColor,
        topLeft = Offset(center.x - 10f * scale, center.y - 8f * scale),
        size = Size(20f * scale, 24f * scale),
        cornerRadius = CornerRadius(8f * scale, 8f * scale)
    )
    // Head
    drawCircle(
        color = skinColor,
        radius = 9f * scale,
        center = Offset(center.x, center.y - 18f * scale)
    )
    // Waving arms
    drawLine(
        color = skinColor,
        start = Offset(center.x - 9f * scale, center.y - 4f * scale),
        end = Offset(center.x - 19f * scale, center.y - 14f * scale + wave),
        strokeWidth = 3.8f * scale,
        cap = StrokeCap.Round
    )
    drawLine(
        color = skinColor,
        start = Offset(center.x + 9f * scale, center.y - 4f * scale),
        end = Offset(center.x + 19f * scale, center.y - 14f * scale - wave),
        strokeWidth = 3.8f * scale,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawAnimatedLamb(center: Offset, scale: Float) {
    // Fluffy cloud body
    drawCircle(Color(0xFFFFFDF8), 11f * scale, center)
    drawCircle(Color(0xFFFFFDF8), 8f * scale, Offset(center.x - 8f * scale, center.y + 1f * scale))
    drawCircle(Color(0xFFFFFDF8), 8f * scale, Offset(center.x + 8f * scale, center.y + 1f * scale))
    // Head
    drawCircle(Color(0xFF4A423D), 6f * scale, Offset(center.x - 13f * scale, center.y - 4f * scale))
    // Legs
    drawLine(Color(0xFF4A423D), Offset(center.x - 6f * scale, center.y + 9f * scale), Offset(center.x - 6f * scale, center.y + 17f * scale), 2.8f * scale)
    drawLine(Color(0xFF4A423D), Offset(center.x + 6f * scale, center.y + 9f * scale), Offset(center.x + 6f * scale, center.y + 17f * scale), 2.8f * scale)
}

private fun DrawScope.drawAnimatedLion(center: Offset, scale: Float, phase: Float) {
    // Swishing tail
    val tailTip = Offset(center.x + 28f * scale, center.y - 8f * scale + sin(phase * 2.5f) * 9f * scale)
    drawLine(
        color = Color(0xFFD99A3B),
        start = Offset(center.x + 14f * scale, center.y + 2f * scale),
        end = tailTip,
        strokeWidth = 3.5f * scale,
        cap = StrokeCap.Round
    )
    drawCircle(Color(0xFF9C5E22), 4.5f * scale, tailTip)
    // Resting body
    drawOval(
        color = Color(0xFFE6A94C),
        topLeft = Offset(center.x - 18f * scale, center.y - 8f * scale),
        size = Size(36f * scale, 22f * scale)
    )
    // Golden mane + gentle face
    drawCircle(Color(0xFF9C5E22), 14f * scale, Offset(center.x - 15f * scale, center.y - 6f * scale))
    drawCircle(Color(0xFFF0BE6B), 9.5f * scale, Offset(center.x - 15f * scale, center.y - 6f * scale))
}

private fun DrawScope.drawAnimatedBoat(center: Offset, scale: Float, tiltDeg: Float) {
    rotate(degrees = tiltDeg, pivot = center) {
        // Wooden hull
        val hull = Path().apply {
            moveTo(center.x - 34f * scale, center.y)
            lineTo(center.x + 34f * scale, center.y)
            lineTo(center.x + 22f * scale, center.y + 18f * scale)
            lineTo(center.x - 22f * scale, center.y + 18f * scale)
            close()
        }
        drawPath(hull, color = Color(0xFF8C5328))
        // Cabin / Sail
        drawRect(
            color = Color(0xFFB57641),
            topLeft = Offset(center.x - 14f * scale, center.y - 16f * scale),
            size = Size(28f * scale, 16f * scale)
        )
        val roof = Path().apply {
            moveTo(center.x - 18f * scale, center.y - 16f * scale)
            lineTo(center.x, center.y - 28f * scale)
            lineTo(center.x + 18f * scale, center.y - 16f * scale)
            close()
        }
        drawPath(roof, color = Color(0xFFD69F5C))
    }
}

private fun DrawScope.drawAnimatedWhale(center: Offset, scale: Float, phase: Float) {
    // Sparkling water spout
    val spoutHeight = (16f + sin(phase * 2.2f) * 8f) * scale
    drawLine(
        color = Color(0xFFB8F2FF).copy(alpha = 0.85f),
        start = Offset(center.x - 10f * scale, center.y - 14f * scale),
        end = Offset(center.x - 14f * scale, center.y - 14f * scale - spoutHeight),
        strokeWidth = 3f * scale,
        cap = StrokeCap.Round
    )
    drawLine(
        color = Color(0xFFB8F2FF).copy(alpha = 0.85f),
        start = Offset(center.x - 10f * scale, center.y - 14f * scale),
        end = Offset(center.x - 4f * scale, center.y - 14f * scale - spoutHeight),
        strokeWidth = 3f * scale,
        cap = StrokeCap.Round
    )
    // Gentle blue whale body
    drawOval(
        color = Color(0xFF2874A6),
        topLeft = Offset(center.x - 32f * scale, center.y - 16f * scale),
        size = Size(56f * scale, 30f * scale)
    )
    // Tail fluke wagging
    val tailWag = sin(phase * 2.4f) * 6f * scale
    val tail = Path().apply {
        moveTo(center.x + 20f * scale, center.y)
        lineTo(center.x + 36f * scale, center.y - 12f * scale + tailWag)
        lineTo(center.x + 32f * scale, center.y + 8f * scale + tailWag)
        close()
    }
    drawPath(tail, color = Color(0xFF1F5F8B))
    // Friendly eye
    drawCircle(Color.White, 3.2f * scale, Offset(center.x - 18f * scale, center.y - 4f * scale))
    drawCircle(Color(0xFF102030), 1.6f * scale, Offset(center.x - 18f * scale, center.y - 4f * scale))
}

private fun DrawScope.drawAnimatedDove(
    center: Offset,
    scale: Float,
    wingFlap: Float,
    glowGolden: Boolean = false
) {
    if (glowGolden) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFF4B8).copy(alpha = 0.62f), Color.Transparent),
                center = center,
                radius = 48f * scale
            ),
            radius = 48f * scale,
            center = center
        )
    }
    val flapY = wingFlap * 14f * scale
    val leftWing = Path().apply {
        moveTo(center.x, center.y)
        quadraticTo(center.x - 16f * scale, center.y - 20f * scale + flapY, center.x - 28f * scale, center.y - 6f * scale + flapY)
        lineTo(center.x - 6f * scale, center.y + 4f * scale)
        close()
    }
    val rightWing = Path().apply {
        moveTo(center.x, center.y)
        quadraticTo(center.x + 16f * scale, center.y - 20f * scale + flapY, center.x + 28f * scale, center.y - 6f * scale + flapY)
        lineTo(center.x + 6f * scale, center.y + 4f * scale)
        close()
    }
    drawPath(leftWing, color = Color(0xFFFFFDF8))
    drawPath(rightWing, color = Color(0xFFFFFDF8))
    drawOval(
        color = Color.White,
        topLeft = Offset(center.x - 10f * scale, center.y - 5f * scale),
        size = Size(20f * scale, 11f * scale)
    )
}

private fun DrawScope.drawFallingRoses(phase: Float, slowWave: Float) {
    val w = size.width
    val h = size.height
    val colors = listOf(Color(0xFFE63956), Color(0xFFFF8FA3), Color(0xFFFFD166), Color(0xFFF72585))
    for (i in 0 until 12) {
        val progress = ((phase / (2f * PI.toFloat())) + i * 0.19f) % 1f
        val x = ((i * 0.085f + 0.05f) + sin(phase + i * 1.3f) * 0.04f).coerceIn(0.03f, 0.97f) * w
        val y = (progress * 1.05f - 0.05f) * h
        val alpha = (1f - kotlin.math.abs(progress - 0.5f) * 1.5f).coerceIn(0.2f, 0.85f)
        rotate(degrees = (phase * 40f + i * 33f) % 360f, pivot = Offset(x, y)) {
            drawOval(
                color = colors[i % colors.size].copy(alpha = alpha),
                topLeft = Offset(x - 6f, y - 4f),
                size = Size(12f + (i % 3) * 2f, 8f)
            )
        }
    }
    // Gentle sun glow
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFE599).copy(alpha = 0.16f + slowWave * 0.10f), Color.Transparent),
            center = Offset(w * 0.5f, h * 0.2f),
            radius = w * 0.45f
        ),
        radius = w * 0.45f,
        center = Offset(w * 0.5f, h * 0.2f)
    )
}

private fun DrawScope.drawStarlightSky(phase: Float, slowWave: Float) {
    val w = size.width
    val h = size.height
    // Radiant Bethlehem star beam
    val starCenter = Offset(w * 0.52f, h * 0.22f)
    val pulse = 14f + sin(phase * 2f) * 5f
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFF3B0).copy(alpha = 0.55f), Color.Transparent),
            center = starCenter,
            radius = pulse * 3.4f
        ),
        radius = pulse * 3.4f,
        center = starCenter
    )
    drawStarFourPoint(starCenter, pulse, Color(0xFFFFF8D6))
    for (i in 0 until 12) {
        val sx = (0.08f + ((i * 37) % 86) / 100f) * w
        val sy = (0.08f + ((i * 23) % 48) / 100f) * h
        val a = (0.25f + 0.65f * ((sin(phase * 1.8f + i * 0.9f) + 1f) * 0.5f))
        drawStarFourPoint(Offset(sx, sy), 3.5f + (i % 3) * 1.5f, Color(0xFFFFF3C4).copy(alpha = a))
    }
}

private fun DrawScope.drawWavesAndRainbow(phase: Float, slowWave: Float) {
    val w = size.width
    val h = size.height
    // Shimmering 5-band rainbow arch
    val rainbowColors = listOf(
        Color(0xFFFF6B6B),
        Color(0xFFFFB347),
        Color(0xFFFFE66D),
        Color(0xFF4ECDC4),
        Color(0xFF6C9BFF)
    )
    rainbowColors.forEachIndexed { idx, col ->
        val inset = idx * 7f
        drawArc(
            color = col.copy(alpha = 0.22f + slowWave * 0.14f),
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(w * 0.08f + inset, h * 0.12f + inset),
            size = Size(w * 0.84f - inset * 2, h * 0.95f - inset * 2),
            style = Stroke(width = 6f, cap = StrokeCap.Round)
        )
    }
    // Two translucent animated rolling ocean wave crests along bottom
    for (layer in 0..1) {
        val path = Path().apply {
            val baseY = h * (0.86f + layer * 0.05f)
            moveTo(0f, h)
            lineTo(0f, baseY)
            val steps = 16
            for (s in 0..steps) {
                val x = (s / steps.toFloat()) * w
                val y = baseY + sin(phase * (1.4f + layer * 0.5f) + s * 0.7f) * (7f - layer * 2f)
                lineTo(x, y)
            }
            lineTo(w, h)
            close()
        }
        drawPath(
            path = path,
            color = if (layer == 0) Color(0xFF2EA3D0).copy(alpha = 0.32f) else Color(0xFF176996).copy(alpha = 0.38f)
        )
    }
}

private fun DrawScope.drawFloatingMusicNotes(phase: Float) {
    val w = size.width
    val h = size.height
    for (i in 0 until 8) {
        val p = ((phase / (2f * PI.toFloat())) + i * 0.14f) % 1f
        val x = (0.12f + i * 0.10f + sin(phase + i) * 0.03f) * w
        val y = (0.88f - p * 0.76f) * h
        val alpha = (1f - kotlin.math.abs(p - 0.5f) * 1.6f).coerceIn(0.18f, 0.88f)
        val noteColor = if (i % 2 == 0) Color(0xFFFFE58A).copy(alpha = alpha) else Color(0xFFFFC2D4).copy(alpha = alpha)
        drawOval(noteColor, Offset(x - 5f, y - 3.5f), Size(10f, 7f))
        drawLine(noteColor, Offset(x + 4f, y), Offset(x + 4f, y - 18f), strokeWidth = 2.4f)
        drawLine(noteColor, Offset(x + 4f, y - 18f), Offset(x + 12f, y - 14f), strokeWidth = 2.4f)
    }
}

private fun DrawScope.drawBirdsAndButterflies(phase: Float, slowWave: Float) {
    val w = size.width
    val h = size.height
    // 3 fluttering songbirds gliding across top sky
    for (i in 0 until 3) {
        val bx = (((phase / (2f * PI.toFloat())) + i * 0.33f) % 1f) * w
        val by = h * (0.18f + i * 0.08f) + sin(phase * 2f + i) * 10f
        val wingLift = sin(phase * 4.5f + i) * 6f
        val path = Path().apply {
            moveTo(bx - 12f, by - wingLift)
            quadraticTo(bx - 5f, by - 8f, bx, by)
            quadraticTo(bx + 5f, by - 8f, bx + 12f, by - wingLift)
        }
        drawPath(path, color = Color(0xFFFFF8E6).copy(alpha = 0.85f), style = Stroke(width = 2.6f, cap = StrokeCap.Round))
    }
    // 4 colorful butterflies bobbing through the garden
    val bColors = listOf(Color(0xFFFFB703), Color(0xFFFB8500), Color(0xFFFF758F), Color(0xFF8ECAE6))
    for (i in 0 until 4) {
        val x = (0.16f + i * 0.21f + cos(phase + i * 1.5f) * 0.06f) * w
        val y = (0.42f + (i % 2) * 0.18f + sin(phase * 1.7f + i) * 0.06f) * h
        val wingW = 7f + kotlin.math.abs(sin(phase * 5f + i)) * 5f
        val c = bColors[i % bColors.size].copy(alpha = 0.82f)
        drawOval(c, Offset(x - wingW, y - 5f), Size(wingW, 9f))
        drawOval(c, Offset(x, y - 5f), Size(wingW, 9f))
    }
    drawGoldenSunbeamsAndFlames(phase, slowWave)
}

private fun DrawScope.drawGoldenSunbeamsAndFlames(phase: Float, slowWave: Float) {
    val w = size.width
    val h = size.height
    // Warm sunlit rays sweeping gently from top-center
    val rayOrigin = Offset(w * 0.5f, -h * 0.1f)
    for (i in -2..2) {
        val angle = i * 0.18f + sin(phase * 0.5f) * 0.06f
        val endX = w * 0.5f + sin(angle) * w * 0.9f
        val ray = Path().apply {
            moveTo(rayOrigin.x - 10f, rayOrigin.y)
            lineTo(rayOrigin.x + 10f, rayOrigin.y)
            lineTo(endX + 46f, h)
            lineTo(endX - 46f, h)
            close()
        }
        drawPath(
            path = ray,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFFFFF0B8).copy(alpha = 0.16f + slowWave * 0.08f),
                    Color.Transparent
                )
            )
        )
    }
    // Floating warm golden motes / tongues of light
    for (i in 0 until 12) {
        val seed = i * 0.67f
        val px = ((i * 0.09f + 0.05f) + sin(phase + seed) * 0.03f).coerceIn(0.03f, 0.97f) * w
        val py = ((0.16f + (i % 4) * 0.2f) - slowWave * 0.08f + sin(phase * 1.4f + seed) * 0.03f).coerceIn(0.05f, 0.92f) * h
        val alpha = (0.28f + 0.45f * ((sin(phase * 1.8f + i) + 1f) * 0.5f)).coerceIn(0.15f, 0.78f)
        drawCircle(
            color = Color(0xFFFFE599).copy(alpha = alpha),
            radius = 3.2f + (i % 3) * 2.1f,
            center = Offset(px, py)
        )
    }
}

private fun DrawScope.drawStarFourPoint(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}
