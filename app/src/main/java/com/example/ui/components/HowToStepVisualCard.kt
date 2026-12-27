package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.FamilyHowToCategory
import com.example.data.offline.FamilyHowToGuide

/**
 * Bespoke instructional visual diagrams tailored to each Family & Home How-To tutorial category.
 * Gives learners an exact visual schematic matching the measurements, knots, angles, ratios,
 * and techniques described in the step-by-step instructions.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HowToStepVisualCard(
    guide: FamilyHowToGuide,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val onSurface = MaterialTheme.colorScheme.onSurface
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant

    val spec = diagramSpecFor(guide.category, isEs)

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, primary.copy(alpha = 0.35f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("howto_visual_diagram_${guide.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Architecture,
                    contentDescription = null,
                    tint = primary,
                    modifier = Modifier.size(18.dp)
                )
                Column {
                    Text(
                        text = spec.title,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = primary
                    )
                    Text(
                        text = spec.subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = surfaceVariant.copy(alpha = 0.38f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .padding(12.dp)
                ) {
                    when (guide.category) {
                        FamilyHowToCategory.KNITTING_SEWING ->
                            drawKnittingSewingDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.COOKING_PRESERVING ->
                            drawCookingCanningDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.GARDENING_NATURE ->
                            drawGardeningCompostDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.FISHING_OUTDOORS ->
                            drawPalomarKnotDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.CARPENTRY_WELDING ->
                            drawCarpentryWeldingDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.SCIENCE_PROSPECTING ->
                            drawPlacerAndMohsDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.ENGINEERING_ARCHITECTURE ->
                            drawTrussAndSolarDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.SELF_SUFFICIENCY ->
                            drawRainwaterAndFifoDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.FAMILY_VALUES_ETHICS ->
                            drawFamilyValuesBalanceDiagram(primary, secondary, tertiary, onSurface)
                        FamilyHowToCategory.SELF_HELP_WELLNESS ->
                            drawDailyAnchorLoopDiagram(primary, secondary, tertiary, onSurface)
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                spec.callouts.forEach { badge ->
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

private data class HowToDiagramSpec(
    val title: String,
    val subtitle: String,
    val callouts: List<String>
)

private fun diagramSpecFor(category: FamilyHowToCategory, isEs: Boolean): HowToDiagramSpec = when (category) {
    FamilyHowToCategory.KNITTING_SEWING -> HowToDiagramSpec(
        title = if (isEs) "Diagrama Visual: Costura (Pespunte) y Lazos de Tejido" else "Visual Diagram: Backstitch Seam & Knit Loop Alignment",
        subtitle = if (isEs) "Margen de costura uniforme + dirección de la hebra detrás de la aguja" else "Even 1/4\" seam allowance + working yarn behind needle for knit stitch",
        callouts = if (isEs) {
            listOf("① Margen 6–10 mm", "② Pespunte (1 atrás, 2 adelante)", "③ Hebra por detrás al tejer", "④ Largo hilo ~45 cm")
        } else {
            listOf("① 1/4\"–3/8\" Seam", "② Backstitch (1 back, 2 forward)", "③ Working yarn in back", "④ Thread ≤ 18\" forearm")
        }
    )
    FamilyHowToCategory.COOKING_PRESERVING -> HowToDiagramSpec(
        title = if (isEs) "Diagrama Visual: Espacio de Cabeza en Conservas y Horneado" else "Visual Diagram: Jar Headspace, Water Bath & Bake Temps",
        subtitle = if (isEs) "Frasco sumergido +2.5 cm de agua hirviendo y centro del pan a 95°C" else "Water 1\" above jar lid + 1/4\"–1/2\" headspace + 205°F bread core",
        callouts = if (isEs) {
            listOf("① Levadura 40–43°C", "② Pan listo 93–96°C", "③ Espacio frasco 6–12 mm", "④ Agua +2.5 cm sobre tapa")
        } else {
            listOf("① Yeast 105–110°F", "② Bread core 200–205°F", "③ 1/4\"–1/2\" Headspace", "④ 1\" Boiling Water Over Lid")
        }
    )
    FamilyHowToCategory.GARDENING_NATURE -> HowToDiagramSpec(
        title = if (isEs) "Diagrama Visual: Corte de Bancal, Profundidad y Composta 3:1" else "Visual Cutaway: Raised Bed, 2× Seed Depth & 3:1 Compost",
        subtitle = if (isEs) "Arco solar 6–8 h • 5 cm acolchado • 3 partes cafés por 1 verde" else "6–8h Sun Arc • 2\" Straw Mulch • 3 Parts Browns to 1 Part Greens",
        callouts = if (isEs) {
            listOf("① Sol 6–8 h/día", "② Semilla = 2× su tamaño", "③ Acolchado 5–7 cm", "④ Composta 3 Cafés : 1 Verde")
        } else {
            listOf("① 6–8h Full Sun", "② Seed Depth = 2× Width", "③ 2–3\" Straw Mulch", "④ Compost 3 Browns : 1 Green")
        }
    )
    FamilyHowToCategory.FISHING_OUTDOORS -> HowToDiagramSpec(
        title = if (isEs) "Diagrama Visual: Nudo Palomar en 3 Pasos (~95% Resistencia)" else "Visual Step Guide: 3-Step Palomar Knot (~95% Strength)",
        subtitle = if (isEs) "Dobla la línea, haz nudo simple, pasa el anzuelo por el lazo y humedece" else "Double line through eye, tie overhand, pass hook through loop & wet",
        callouts = if (isEs) {
            listOf("① Dobla 15 cm y pasa por ojal", "② Nudo simple flojo", "③ Pasa anzuelo por el lazo", "④ Moja línea y aprieta")
        } else {
            listOf("① Double 6\" through eye", "② Loose overhand knot", "③ Pass hook through loop", "④ Wet line before cinching")
        }
    )
    FamilyHowToCategory.CARPENTRY_WELDING -> HowToDiagramSpec(
        title = if (isEs) "Diagrama de Taller: Escuadra 3-4-5, Corte Kerf y Ángulo 15°" else "Shop Schematic: 3-4-5 Square, Saw Kerf 'X' & 15° Weld Arc",
        subtitle = if (isEs) "Diagonales iguales = 90° exactos • Hoja sobre el lado 'X' sobrante" else "Equal diagonals = True 90° • Blade on 'X' waste side • Tight 1/8\" arc",
        callouts = if (isEs) {
            listOf("① Triángulo 3-4-5 = 90°", "② Sierra en lado sobrante (X)", "③ Arco corto 3 mm", "④ Arrastre 10–15°")
        } else {
            listOf("① 3-4-5 Triangle = 90°", "② Cut on 'X' waste side", "③ 1/8\" Tight Arc Gap", "④ 10–15° Drag Angle")
        }
    )
    FamilyHowToCategory.SCIENCE_PROSPECTING -> HowToDiagramSpec(
        title = if (isEs) "Diagrama de Campo: Curva de Río (Oro) y Escala Mohs" else "Field Schematic: River Inside-Bend Placer Trap & Mohs Scale",
        subtitle = if (isEs) "Minerales densos se depositan en la curva interior sobre roca madre" else "Heavy minerals settle on inside river bends & bedrock riffles",
        callouts = if (isEs) {
            listOf("① Curva interior = agua lenta", "② Oro denso al fondo", "③ Uña 2.5 • Cobre 3.5", "④ Acero 5.5 • Cuarzo 7.0")
        } else {
            listOf("① Inside bend slows flow", "② Heavy gold sinks low", "③ Nail 2.5 • Penny 3.5", "④ Steel 5.5 • Quartz 7.0")
        }
    )
    FamilyHowToCategory.ENGINEERING_ARCHITECTURE -> HowToDiagramSpec(
        title = if (isEs) "Esquema Estructural: Armadura Triangular y Alero Solar Pasivo" else "Structural Schematic: Rigid Triangle Truss & Passive Solar Eave",
        subtitle = if (isEs) "Triángulos bloquean carga • Alero da sombra en verano y sol en invierno" else "Triangles lock load rigid • Overhang shades summer sun & admits winter sun",
        callouts = if (isEs) {
            listOf("① Armadura triangular rígida", "② Sol alto verano = sombra", "③ Sol bajo invierno = calor", "④ Pendiente drenaje ≥ 2%")
        } else {
            listOf("① Rigid Triangle Truss", "② High Summer Sun Shaded", "③ Low Winter Sun Enters", "④ ≥ 2% Runoff Slope")
        }
    )
    FamilyHowToCategory.SELF_SUFFICIENCY -> HowToDiagramSpec(
        title = if (isEs) "Esquema de Hogar Sostenible: Barril de Lluvia y Despensa FIFO" else "Homestead Schematic: Rainwater Barrel & FIFO Pantry Flow",
        subtitle = if (isEs) "Malla anti-hojas + desvío + base elevada • Lo más antiguo sale primero" else "Mesh screen + elevated blocks + overflow • First-In, First-Out rotation",
        callouts = if (isEs) {
            listOf("① Malla fina superior", "② Desagüe de rebose", "③ Base elevada 40 cm", "④ FIFO: Nuevo atrás / Viejo al frente")
        } else {
            listOf("① Fine Debris Screen", "② Directed Overflow Hose", "③ Elevated Cinder Base", "④ FIFO: New Back / Old Front")
        }
    )
    FamilyHowToCategory.FAMILY_VALUES_ETHICS -> HowToDiagramSpec(
        title = if (isEs) "Esquema Familiar: Equilibrio 5 a 1 y Cuatro Pilares del Hogar" else "Family Visual: 5-to-1 Affirmation Ratio & 4 Pillars of Home",
        subtitle = if (isEs) "Cinco reconocimientos concretos sostienen cada corrección amorosa" else "Five warm appreciations anchor every single gentle correction",
        callouts = if (isEs) {
            listOf("① 5 Elogios : 1 Corrección", "② Mesa sin pantallas", "③ Pausa de Paz 10 min", "④ Consejo Dominical")
        } else {
            listOf("① 5 Praises : 1 Correction", "② Screen-Free Table", "③ 10-Min Peace Pause", "④ Sunday Family Council")
        }
    )
    FamilyHowToCategory.SELF_HELP_WELLNESS -> HowToDiagramSpec(
        title = if (isEs) "Ciclo Visual: Hábito Ancla, Top 3 Diario y Regla 2 Minutos" else "Daily Rhythm Loop: Anchor Habit, Top 3 Priorities & 2-Min Rule",
        subtitle = if (isEs) "Mañana serena → Acción inmediata (<2 min) → Gratitud nocturna" else "Calm Morning Anchor → 2-Min Momentum → Evening Gratitude",
        callouts = if (isEs) {
            listOf("① Máximo 3 Prioridades", "② Regla de 2 Minutos", "③ Nunca fallar 2 días", "④ 3 Gratitudes nocturnas")
        } else {
            listOf("① Max 3 Priorities", "② 2-Minute Action Rule", "③ Never Miss Twice", "④ 3 Evening Gratitudes")
        }
    )
}

private fun DrawScope.drawKnittingSewingDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Left side: Fabric seam with dashed 1/4" margin + backstitch pattern
    drawRoundRect(
        color = primary.copy(alpha = 0.14f),
        topLeft = Offset(w * 0.04f, h * 0.14f),
        size = Size(w * 0.42f, h * 0.72f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawLine(
        color = ink.copy(alpha = 0.45f),
        start = Offset(w * 0.04f, h * 0.34f),
        end = Offset(w * 0.46f, h * 0.34f),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
    )
    // Backstitch solid bold overlapping segments
    for (i in 0..4) {
        val sx = w * (0.08f + i * 0.072f)
        drawLine(
            color = primary,
            start = Offset(sx, h * 0.56f),
            end = Offset(sx + w * 0.052f, h * 0.56f),
            strokeWidth = 6f,
            cap = StrokeCap.Round
        )
    }
    // Right side: Two crossed knitting needles with yarn loops
    drawLine(
        color = secondary,
        start = Offset(w * 0.56f, h * 0.82f),
        end = Offset(w * 0.90f, h * 0.18f),
        strokeWidth = 7f,
        cap = StrokeCap.Round
    )
    drawLine(
        color = tertiary,
        start = Offset(w * 0.92f, h * 0.82f),
        end = Offset(w * 0.58f, h * 0.18f),
        strokeWidth = 7f,
        cap = StrokeCap.Round
    )
    for (i in 0..3) {
        val cx = w * (0.63f + i * 0.06f)
        val cy = h * (0.68f - i * 0.11f)
        drawCircle(color = primary, radius = 9f, center = Offset(cx, cy), style = Stroke(width = 4f))
    }
}

private fun DrawScope.drawCookingCanningDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Boiling water pot outline
    drawRoundRect(
        color = tertiary.copy(alpha = 0.18f),
        topLeft = Offset(w * 0.08f, h * 0.12f),
        size = Size(w * 0.40f, h * 0.78f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    // Water level line (+1" over lid)
    drawLine(
        color = tertiary,
        start = Offset(w * 0.08f, h * 0.24f),
        end = Offset(w * 0.48f, h * 0.24f),
        strokeWidth = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 6f))
    )
    // Glass canning jar inside pot
    drawRoundRect(
        color = primary.copy(alpha = 0.22f),
        topLeft = Offset(w * 0.17f, h * 0.34f),
        size = Size(w * 0.22f, h * 0.50f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    // Jar lid + headspace gap
    drawRect(color = secondary, topLeft = Offset(w * 0.19f, h * 0.30f), size = Size(w * 0.18f, h * 0.06f))
    drawLine(
        color = primary,
        start = Offset(w * 0.17f, h * 0.44f),
        end = Offset(w * 0.39f, h * 0.44f),
        strokeWidth = 4f
    )
    // Right side: Rustic Bread Loaf Dome + Internal Temp Probe
    val loafPath = Path().apply {
        moveTo(w * 0.56f, h * 0.80f)
        quadraticTo(w * 0.74f, h * 0.14f, w * 0.92f, h * 0.80f)
        close()
    }
    drawPath(loafPath, color = secondary.copy(alpha = 0.30f))
    drawPath(loafPath, color = secondary, style = Stroke(width = 5f))
    // Thermometer probe into center
    drawLine(color = primary, start = Offset(w * 0.74f, h * 0.16f), end = Offset(w * 0.74f, h * 0.58f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawCircle(color = primary, radius = 9f, center = Offset(w * 0.74f, h * 0.58f))
    drawCircle(color = ink.copy(alpha = 0.25f), radius = 16f, center = Offset(w * 0.74f, h * 0.58f), style = Stroke(3f))
}

private fun DrawScope.drawGardeningCompostDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Sun arc top-left
    drawCircle(color = Color(0xFFFFB300), radius = 18f, center = Offset(w * 0.14f, h * 0.20f))
    // Raised bed soil layers (left)
    drawRect(color = Color(0xFF6D4C41).copy(alpha = 0.40f), topLeft = Offset(w * 0.06f, h * 0.56f), size = Size(w * 0.44f, h * 0.34f))
    // Mulch top layer
    drawRect(color = Color(0xFFD4A359).copy(alpha = 0.65f), topLeft = Offset(w * 0.06f, h * 0.48f), size = Size(w * 0.44f, h * 0.08f))
    // Sprout & roots
    drawLine(color = Color(0xFF2E7D32), start = Offset(w * 0.28f, h * 0.52f), end = Offset(w * 0.28f, h * 0.24f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawCircle(color = Color(0xFF43A047), radius = 12f, center = Offset(w * 0.24f, h * 0.30f))
    drawCircle(color = Color(0xFF43A047), radius = 12f, center = Offset(w * 0.32f, h * 0.28f))
    // Seed at 2x depth
    drawCircle(color = primary, radius = 6f, center = Offset(w * 0.16f, h * 0.64f))
    drawLine(color = ink.copy(alpha = 0.5f), start = Offset(w * 0.16f, h * 0.48f), end = Offset(w * 0.16f, h * 0.64f), strokeWidth = 3f)
    // Right side: 3:1 Compost Bin Stripes (3 Brown : 1 Green)
    val binLeft = w * 0.60f
    val binW = w * 0.32f
    val layerH = h * 0.15f
    listOf(
        Color(0xFF8D6E63) to 0,
        Color(0xFF43A047) to 1,
        Color(0xFF8D6E63) to 2,
        Color(0xFF6D4C41) to 3
    ).forEach { (col, idx) ->
        drawRect(
            color = col.copy(alpha = 0.65f),
            topLeft = Offset(binLeft, h * 0.22f + idx * layerH),
            size = Size(binW, layerH - 3f)
        )
    }
    drawRoundRect(
        color = primary,
        topLeft = Offset(binLeft, h * 0.20f),
        size = Size(binW, layerH * 4f + 4f),
        cornerRadius = CornerRadius(10f, 10f),
        style = Stroke(4f)
    )
}

private fun DrawScope.drawPalomarKnotDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Step 1: Hook eye + doubled loop
    drawCircle(color = ink, radius = 12f, center = Offset(w * 0.16f, h * 0.50f), style = Stroke(5f))
    drawLine(color = primary, start = Offset(w * 0.04f, h * 0.44f), end = Offset(w * 0.28f, h * 0.44f), strokeWidth = 5f)
    drawLine(color = primary, start = Offset(w * 0.04f, h * 0.56f), end = Offset(w * 0.28f, h * 0.56f), strokeWidth = 5f)
    // Step 2: Loose overhand loop
    drawCircle(color = secondary, radius = 26f, center = Offset(w * 0.50f, h * 0.48f), style = Stroke(6f))
    drawLine(color = primary, start = Offset(w * 0.36f, h * 0.48f), end = Offset(w * 0.64f, h * 0.48f), strokeWidth = 5f)
    // Step 3: Hook passed through loop & cinched tight
    drawCircle(color = tertiary, radius = 14f, center = Offset(w * 0.80f, h * 0.42f), style = Stroke(5f))
    val hookPath = Path().apply {
        moveTo(w * 0.80f, h * 0.50f)
        lineTo(w * 0.80f, h * 0.78f)
        quadraticTo(w * 0.88f, h * 0.90f, w * 0.93f, h * 0.72f)
    }
    drawPath(hookPath, color = ink, style = Stroke(width = 6f, cap = StrokeCap.Round))
    drawLine(color = primary, start = Offset(w * 0.70f, h * 0.30f), end = Offset(w * 0.80f, h * 0.42f), strokeWidth = 6f)
}

private fun DrawScope.drawCarpentryWeldingDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Left: 3-4-5 Right Triangle Square Check
    val tri = Path().apply {
        moveTo(w * 0.08f, h * 0.82f)
        lineTo(w * 0.42f, h * 0.82f)
        lineTo(w * 0.08f, h * 0.22f)
        close()
    }
    drawPath(tri, color = primary.copy(alpha = 0.16f))
    drawPath(tri, color = primary, style = Stroke(width = 5f))
    // 90° corner box
    drawRect(color = secondary, topLeft = Offset(w * 0.08f, h * 0.68f), size = Size(18f, 18f), style = Stroke(3f))
    // Saw kerf dashed line + X waste mark
    drawLine(
        color = tertiary,
        start = Offset(w * 0.47f, h * 0.16f),
        end = Offset(w * 0.47f, h * 0.84f),
        strokeWidth = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )
    // Right: Welding plate + 15° Electrode + Glowing Arc Puddle
    drawRect(color = ink.copy(alpha = 0.30f), topLeft = Offset(w * 0.56f, h * 0.70f), size = Size(w * 0.38f, h * 0.16f))
    drawLine(
        color = secondary,
        start = Offset(w * 0.82f, h * 0.16f),
        end = Offset(w * 0.72f, h * 0.64f),
        strokeWidth = 7f,
        cap = StrokeCap.Round
    )
    // Arc flash glow
    drawCircle(color = Color(0xFFFFB300), radius = 14f, center = Offset(w * 0.71f, h * 0.68f))
    drawCircle(color = Color.White, radius = 6f, center = Offset(w * 0.71f, h * 0.68f))
}

private fun DrawScope.drawPlacerAndMohsDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Left: Curved river bend showing heavy gold settling on inside bend
    val river = Path().apply {
        moveTo(w * 0.06f, h * 0.80f)
        quadraticTo(w * 0.24f, h * 0.08f, w * 0.48f, h * 0.78f)
    }
    drawPath(river, color = Color(0xFF1E88E5).copy(alpha = 0.45f), style = Stroke(width = 28f, cap = StrokeCap.Round))
    // Gold dots on inside bend
    listOf(Offset(w * 0.22f, h * 0.54f), Offset(w * 0.26f, h * 0.58f), Offset(w * 0.30f, h * 0.62f)).forEach { pt ->
        drawCircle(color = Color(0xFFFFB300), radius = 7f, center = pt)
    }
    // Right: Mohs Hardness Step Bar Chart (2.5 -> 3.5 -> 5.5 -> 7.0)
    val bars = listOf(0.28f to primary, 0.42f to secondary, 0.66f to tertiary, 0.88f to Color(0xFF7B1FA2))
    bars.forEachIndexed { idx, (ratio, col) ->
        val bx = w * (0.56f + idx * 0.10f)
        val bh = h * 0.72f * ratio
        drawRoundRect(
            color = col.copy(alpha = 0.75f),
            topLeft = Offset(bx, h * 0.84f - bh),
            size = Size(w * 0.075f, bh),
            cornerRadius = CornerRadius(6f, 6f)
        )
    }
}

private fun DrawScope.drawTrussAndSolarDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Triangle roof truss with internal web triangles
    val roof = Path().apply {
        moveTo(w * 0.08f, h * 0.58f)
        lineTo(w * 0.36f, h * 0.18f)
        lineTo(w * 0.64f, h * 0.58f)
        close()
    }
    drawPath(roof, color = primary.copy(alpha = 0.16f))
    drawPath(roof, color = primary, style = Stroke(width = 5f))
    // Internal triangular struts
    drawLine(color = primary, start = Offset(w * 0.36f, h * 0.18f), end = Offset(w * 0.36f, h * 0.58f), strokeWidth = 4f)
    drawLine(color = primary, start = Offset(w * 0.22f, h * 0.38f), end = Offset(w * 0.36f, h * 0.58f), strokeWidth = 4f)
    drawLine(color = primary, start = Offset(w * 0.50f, h * 0.38f), end = Offset(w * 0.36f, h * 0.58f), strokeWidth = 4f)
    // Walls & Overhang
    drawRect(color = ink.copy(alpha = 0.14f), topLeft = Offset(w * 0.14f, h * 0.58f), size = Size(w * 0.44f, h * 0.30f))
    // High Summer Sun (blocked by overhang) vs Low Winter Sun (enters window)
    drawCircle(color = Color(0xFFFFA000), radius = 14f, center = Offset(w * 0.84f, h * 0.18f))
    drawLine(color = Color(0xFFFFA000), start = Offset(w * 0.82f, h * 0.24f), end = Offset(w * 0.64f, h * 0.56f), strokeWidth = 4f)
    drawCircle(color = secondary, radius = 12f, center = Offset(w * 0.88f, h * 0.56f))
    drawLine(
        color = secondary,
        start = Offset(w * 0.86f, h * 0.58f),
        end = Offset(w * 0.42f, h * 0.78f),
        strokeWidth = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))
    )
}

private fun DrawScope.drawRainwaterAndFifoDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Left: Rainwater Barrel elevated on cinder blocks with top mesh screen + downspout + spigot
    drawRect(color = ink.copy(alpha = 0.35f), topLeft = Offset(w * 0.12f, h * 0.76f), size = Size(w * 0.28f, h * 0.12f))
    drawRoundRect(
        color = Color(0xFF0288D1).copy(alpha = 0.28f),
        topLeft = Offset(w * 0.14f, h * 0.26f),
        size = Size(w * 0.24f, h * 0.50f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawRoundRect(
        color = primary,
        topLeft = Offset(w * 0.14f, h * 0.26f),
        size = Size(w * 0.24f, h * 0.50f),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(4f)
    )
    // Spigot + Overflow pipe
    drawLine(color = secondary, start = Offset(w * 0.38f, h * 0.66f), end = Offset(w * 0.45f, h * 0.66f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawLine(color = tertiary, start = Offset(w * 0.38f, h * 0.34f), end = Offset(w * 0.46f, h * 0.34f), strokeWidth = 5f, cap = StrokeCap.Round)
    // Right: FIFO Pantry Shelf Arrows (Back -> Front)
    for (row in 0..1) {
        val ry = h * (0.30f + row * 0.34f)
        drawLine(color = ink.copy(alpha = 0.4f), start = Offset(w * 0.56f, ry + 26f), end = Offset(w * 0.94f, ry + 26f), strokeWidth = 4f)
        for (jar in 0..2) {
            drawRoundRect(
                color = if (jar == 2) primary else secondary.copy(alpha = 0.55f),
                topLeft = Offset(w * (0.58f + jar * 0.11f), ry - 6f),
                size = Size(w * 0.08f, 30f),
                cornerRadius = CornerRadius(6f, 6f)
            )
        }
    }
}

private fun DrawScope.drawFamilyValuesBalanceDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    // Warm hearth house frame with 5 golden praise dots + 1 gentle anchor dot
    val center = Offset(w * 0.50f, h * 0.52f)
    drawCircle(color = primary.copy(alpha = 0.15f), radius = h * 0.38f, center = center)
    drawCircle(color = primary, radius = h * 0.38f, center = center, style = Stroke(4f))
    // 5 Affirmation Stars on left-top arc
    for (i in 0..4) {
        val px = w * (0.14f + i * 0.08f)
        val py = h * (0.64f - (i % 2) * 0.22f)
        drawCircle(color = Color(0xFFFFB300), radius = 11f, center = Offset(px, py))
    }
    // 1 Gentle Correction Anchor on right
    drawCircle(color = secondary, radius = 13f, center = Offset(w * 0.80f, h * 0.52f))
    drawLine(color = ink.copy(alpha = 0.4f), start = Offset(w * 0.12f, h * 0.82f), end = Offset(w * 0.88f, h * 0.82f), strokeWidth = 5f, cap = StrokeCap.Round)
}

private fun DrawScope.drawDailyAnchorLoopDiagram(primary: Color, secondary: Color, tertiary: Color, ink: Color) {
    val w = size.width
    val h = size.height
    val nodes = listOf(
        Offset(w * 0.20f, h * 0.50f) to primary,
        Offset(w * 0.50f, h * 0.28f) to secondary,
        Offset(w * 0.80f, h * 0.50f) to tertiary,
        Offset(w * 0.50f, h * 0.74f) to primary.copy(alpha = 0.75f)
    )
    // Connecting loop
    for (i in nodes.indices) {
        val a = nodes[i].first
        val b = nodes[(i + 1) % nodes.size].first
        drawLine(color = ink.copy(alpha = 0.35f), start = a, end = b, strokeWidth = 5f)
    }
    nodes.forEach { (pt, col) ->
        drawCircle(color = col.copy(alpha = 0.22f), radius = 22f, center = pt)
        drawCircle(color = col, radius = 12f, center = pt)
    }
}
