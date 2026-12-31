package com.example.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.HomeschoolGrade
import com.example.data.offline.HomeschoolVisualDiagram
import com.example.data.offline.HomeschoolVisualDiagramsAndPdfExporter
import com.example.data.offline.VisualDiagramKind
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGoldLight
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HomeschoolVisualDiagramsTab(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val diagrams = HomeschoolVisualDiagramsAndPdfExporter.all8VisualDiagrams
    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("homeschool_visual_diagrams_tab"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (isEs) "Atlas de 8 Diagramas Visuales Interactivos (K–6)"
                    else "8 Interactive Visual Diagrams Atlas (K–6)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) "Ilustraciones vectoriales nítidas con ejemplos resueltos paso a paso para matemáticas, gramática, ciencias, historia, música y virtudes."
                    else "Crisp interactive vector diagrams with step-by-step worked examples for Math, Grammar, Science, History, Music & Character.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        diagrams.forEach { diagram ->
            val title = if (isEs) diagram.titleEs else diagram.titleEn
            val summary = if (isEs) diagram.summaryEs else diagram.summaryEn
            val worked = if (isEs) diagram.workedExampleEs else diagram.workedExampleEn
            val takeaways = if (isEs) diagram.keyTakeawaysEs else diagram.keyTakeawaysEn
            val audioId = "hs_diag_${diagram.id}"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("homeschool_diagram_${diagram.id}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${if (isEs) diagram.subjectLabelEs else diagram.subjectLabelEn} • ${if (isEs) diagram.gradeBandEs else diagram.gradeBandEn}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        FilledTonalButton(
                            onClick = { onSpeak(audioId, "$title. $summary $worked", VoiceProfile.Narrator) }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                        }
                    }

                    VisualDiagramCanvasArtwork(
                        diagram = diagram,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(148.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFFAF6EE))
                    )

                    Text(
                        text = summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        color = CandleGoldLight.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = worked,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    takeaways.forEach { bullet ->
                        Text(
                            text = "• $bullet",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VisualDiagramCanvasArtwork(
    diagram: HomeschoolVisualDiagram,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        when (diagram.kind) {
            VisualDiagramKind.PLACE_VALUE_FRACTIONS -> {
                val barH = h / 5.4f
                val padX = w * 0.06f
                val barW = w - padX * 2f
                val rows = listOf(1 to Color(0xFF2E6F95), 2 to Color(0xFF45A29E), 4 to Color(0xFFE09F3E), 8 to Color(0xFFC8553D))
                rows.forEachIndexed { rowIdx, (parts, color) ->
                    val topY = 12f + rowIdx * (barH + 8f)
                    val segW = barW / parts
                    for (i in 0 until parts) {
                        drawRoundRect(
                            color = if (i < parts / 2 || parts == 1) color else color.copy(alpha = 0.25f),
                            topLeft = Offset(padX + i * segW + 2f, topY),
                            size = Size(segW - 4f, barH),
                            cornerRadius = CornerRadius(6f, 6f)
                        )
                    }
                }
            }
            VisualDiagramKind.SENTENCE_GRAMMAR_TREE -> {
                val root = Offset(w * 0.5f, h * 0.18f)
                val left = Offset(w * 0.26f, h * 0.52f)
                val right = Offset(w * 0.74f, h * 0.52f)
                val ll = Offset(w * 0.15f, h * 0.84f)
                val lr = Offset(w * 0.37f, h * 0.84f)
                val rl = Offset(w * 0.62f, h * 0.84f)
                val rr = Offset(w * 0.85f, h * 0.84f)
                val branchColor = Color(0xFF6B4F2C)
                drawLine(branchColor, root, left, strokeWidth = 5f)
                drawLine(branchColor, root, right, strokeWidth = 5f)
                drawLine(branchColor, left, ll, strokeWidth = 4f)
                drawLine(branchColor, left, lr, strokeWidth = 4f)
                drawLine(branchColor, right, rl, strokeWidth = 4f)
                drawLine(branchColor, right, rr, strokeWidth = 4f)
                listOf(
                    root to Color(0xFF1D4E89),
                    left to Color(0xFF2A9D8F),
                    right to Color(0xFFE76F51),
                    ll to Color(0xFFE9C46A),
                    lr to Color(0xFF2A9D8F),
                    rl to Color(0xFFF4A261),
                    rr to Color(0xFFE76F51)
                ).forEach { (pt, c) ->
                    drawCircle(c, radius = 16f, center = pt)
                }
            }
            VisualDiagramKind.WATER_CYCLE_CREATION -> {
                // Ocean + Mountain + Sun + Cloud + Raindrops
                drawCircle(Color(0xFFF4B942), radius = 24f, center = Offset(w * 0.16f, h * 0.24f))
                drawRect(Color(0xFF2B8CBE), topLeft = Offset(0f, h * 0.74f), size = Size(w * 0.55f, h * 0.26f))
                val mtn = Path().apply {
                    moveTo(w * 0.45f, h)
                    lineTo(w * 0.74f, h * 0.34f)
                    lineTo(w, h)
                    close()
                }
                drawPath(mtn, Color(0xFF5D8A5A))
                // Cloud
                listOf(Offset(w * 0.60f, h * 0.26f) to 22f, Offset(w * 0.68f, h * 0.22f) to 26f, Offset(w * 0.76f, h * 0.26f) to 20f).forEach { (c, r) ->
                    drawCircle(Color(0xFFD6E6F2), radius = r, center = c)
                }
                // Evaporation rising lines & rain drops
                for (i in 0..2) {
                    val x = w * (0.20f + i * 0.08f)
                    drawLine(Color(0xFF2B8CBE), Offset(x, h * 0.68f), Offset(x + 12f, h * 0.42f), strokeWidth = 4f)
                }
                for (i in 0..4) {
                    val rx = w * (0.58f + i * 0.045f)
                    drawLine(Color(0xFF1F6FA8), Offset(rx, h * 0.38f), Offset(rx - 4f, h * 0.50f), strokeWidth = 3f)
                }
            }
            VisualDiagramKind.SOLAR_SYSTEM_TILT -> {
                drawRect(Color(0xFF0E1A36), size = size)
                val sun = Offset(w * 0.14f, h * 0.5f)
                drawCircle(Color(0xFFFFC947), radius = 26f, center = sun)
                val planetColors = listOf(
                    Color(0xFFB5A7A7), Color(0xFFE0B36B), Color(0xFF3E8EDE), Color(0xFFD65A31),
                    Color(0xFFD9A066), Color(0xFFE5C687), Color(0xFF7FD1E8), Color(0xFF4361EE)
                )
                val radii = listOf(5f, 7f, 8.5f, 6.5f, 15f, 12f, 9f, 9f)
                planetColors.forEachIndexed { idx, col ->
                    val px = w * (0.25f + idx * 0.095f)
                    val py = h * 0.5f + sin(idx * 0.8f) * 18f
                    drawCircle(col, radius = radii[idx], center = Offset(px, py))
                    if (idx == 5) {
                        drawOval(Color(0xFFEAD29A), topLeft = Offset(px - 20f, py - 5f), size = Size(40f, 10f), style = Stroke(2.5f))
                    }
                    if (idx == 2) {
                        // Earth 23.5 degree axial tilt line
                        drawLine(Color.White, Offset(px - 6f, py - 15f), Offset(px + 6f, py + 15f), strokeWidth = 2f)
                    }
                }
            }
            VisualDiagramKind.BIBLICAL_WORLD_TIMELINE -> {
                val midY = h * 0.52f
                drawLine(Color(0xFF7C4D1E), Offset(w * 0.06f, midY), Offset(w * 0.94f, midY), strokeWidth = 6f)
                val nodeColors = listOf(
                    Color(0xFF2A9D8F), Color(0xFFE9C46A), Color(0xFFF4A261),
                    Color(0xFFC1121F), Color(0xFF1D4E89), Color(0xFF6A4C93), Color(0xFF386641)
                )
                nodeColors.forEachIndexed { idx, c ->
                    val x = w * (0.10f + idx * 0.133f)
                    val up = idx % 2 == 0
                    drawLine(c, Offset(x, midY), Offset(x, if (up) midY - 34f else midY + 34f), strokeWidth = 3f)
                    drawCircle(c, radius = 11f, center = Offset(x, midY))
                    drawRoundRect(
                        color = c.copy(alpha = 0.25f),
                        topLeft = Offset(x - 20f, if (up) midY - 56f else midY + 34f),
                        size = Size(40f, 20f),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                }
            }
            VisualDiagramKind.MUSIC_STAFF_RHYTHM -> {
                val staffTop = h * 0.22f
                val spacing = h * 0.13f
                for (i in 0..4) {
                    val y = staffTop + i * spacing
                    drawLine(Color(0xFF2B2D42), Offset(w * 0.08f, y), Offset(w * 0.92f, y), strokeWidth = 2.5f)
                }
                val noteSteps = listOf(4, 3, 2, 1, 0, 1, 2)
                noteSteps.forEachIndexed { idx, step ->
                    val nx = w * (0.20f + idx * 0.11f)
                    val ny = staffTop + step * spacing
                    drawOval(Color(0xFF1D4E89), topLeft = Offset(nx - 10f, ny - 7f), size = Size(20f, 14f))
                    drawLine(Color(0xFF1D4E89), Offset(nx + 9f, ny), Offset(nx + 9f, ny - 34f), strokeWidth = 3f)
                }
            }
            VisualDiagramKind.PLANT_CELL_PHOTOSYNTHESIS -> {
                drawRoundRect(Color(0xFF386641), topLeft = Offset(w * 0.14f, h * 0.10f), size = Size(w * 0.72f, h * 0.80f), cornerRadius = CornerRadius(22f, 22f))
                drawRoundRect(Color(0xFFA7C957), topLeft = Offset(w * 0.18f, h * 0.16f), size = Size(w * 0.64f, h * 0.68f), cornerRadius = CornerRadius(16f, 16f))
                // Vacuole
                drawOval(Color(0xFF8ECAE6), topLeft = Offset(w * 0.44f, h * 0.26f), size = Size(w * 0.30f, h * 0.44f))
                // Nucleus
                drawCircle(Color(0xFF7B2CBF), radius = 22f, center = Offset(w * 0.31f, h * 0.48f))
                // Chloroplasts
                listOf(Offset(w * 0.26f, h * 0.28f), Offset(w * 0.34f, h * 0.72f), Offset(w * 0.70f, h * 0.74f)).forEach { pt ->
                    drawOval(Color(0xFF2D6A4F), topLeft = Offset(pt.x - 14f, pt.y - 7f), size = Size(28f, 14f))
                }
            }
            VisualDiagramKind.VIRTUES_BEATITUDES_COMPASS -> {
                val cx = w * 0.5f
                val cy = h * 0.5f
                val radius = h * 0.38f
                drawCircle(Color(0xFFDAA520), radius = radius, center = Offset(cx, cy), style = Stroke(5f))
                val colors = listOf(Color(0xFFC1121F), Color(0xFF1D4E89), Color(0xFF2A9D8F), Color(0xFFE09F3E))
                for (i in 0..3) {
                    val angle = (i * 90.0 - 90.0) * PI / 180.0
                    val tx = cx + cos(angle).toFloat() * radius
                    val ty = cy + sin(angle).toFloat() * radius
                    drawLine(colors[i], Offset(cx, cy), Offset(tx, ty), strokeWidth = 6f)
                    drawCircle(colors[i], radius = 12f, center = Offset(tx, ty))
                }
                drawCircle(Color(0xFFFFD166), radius = 16f, center = Offset(cx, cy))
            }
        }
    }
}

@Composable
fun HomeschoolParentsGuideAndPdfTab(
    activeGrade: HomeschoolGrade,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val guidePairs = if (isEs) HomeschoolVisualDiagramsAndPdfExporter.parentsTeachersMasterGuideEs
    else HomeschoolVisualDiagramsAndPdfExporter.parentsTeachersMasterGuideEn
    val quarters = HomeschoolVisualDiagramsAndPdfExporter.scopeAndSequence36Weeks
    val gradeTitle = if (isEs) activeGrade.fullTitleEs else activeGrade.fullTitleEn

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("homeschool_parents_guide_tab"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1-Tap Offline PDF Exports Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Exportación PDF 100% Sin Conexión ($gradeTitle)"
                        else "1-Tap Offline PDF Printable Packs ($gradeTitle)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) "Genera PDFs al instante en tu dispositivo sin internet ni permisos de almacenamiento amplio."
                    else "Generate print-ready PDFs offline instantly using Android PdfDocument & secure FileProvider.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Button(
                    onClick = {
                        val res = HomeschoolVisualDiagramsAndPdfExporter.exportAndSharePdf(
                            context = context,
                            grade = activeGrade,
                            exportType = HomeschoolVisualDiagramsAndPdfExporter.PdfExportType.TEACHER_GUIDE,
                            isEs = isEs
                        )
                        val msg = res.fold(
                            onSuccess = { if (isEs) "PDF Guía del Maestro creado: ${it.name}" else "Teacher Guide PDF ready: ${it.name}" },
                            onFailure = { if (isEs) "No se pudo exportar el PDF." else "Could not export PDF." }
                        )
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pdf_export_teacher_guide")
                ) {
                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "1. Guía Completa del Maestro + Claves ($gradeTitle)"
                        else "1. Complete Grade Teacher Guide + Answer Keys ($gradeTitle)"
                    )
                }

                FilledTonalButton(
                    onClick = {
                        val res = HomeschoolVisualDiagramsAndPdfExporter.exportAndSharePdf(
                            context = context,
                            grade = activeGrade,
                            exportType = HomeschoolVisualDiagramsAndPdfExporter.PdfExportType.STUDENT_WORKBOOK,
                            isEs = isEs
                        )
                        val msg = res.fold(
                            onSuccess = { if (isEs) "Cuaderno del Estudiante creado: ${it.name}" else "Student Workbook PDF ready: ${it.name}" },
                            onFailure = { if (isEs) "No se pudo exportar el PDF." else "Could not export PDF." }
                        )
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pdf_export_student_workbook")
                ) {
                    Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "2. Cuaderno Imprimible del Estudiante ($gradeTitle)"
                        else "2. Printable Student Workbook ($gradeTitle)"
                    )
                }

                OutlinedButton(
                    onClick = {
                        val res = HomeschoolVisualDiagramsAndPdfExporter.exportAndSharePdf(
                            context = context,
                            grade = activeGrade,
                            exportType = HomeschoolVisualDiagramsAndPdfExporter.PdfExportType.VISUAL_DIAGRAMS_ATLAS,
                            isEs = isEs
                        )
                        val msg = res.fold(
                            onSuccess = { if (isEs) "Atlas de Diagramas creado: ${it.name}" else "Visual Diagrams Atlas PDF ready: ${it.name}" },
                            onFailure = { if (isEs) "No se pudo exportar el PDF." else "Could not export PDF." }
                        )
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pdf_export_diagrams_atlas")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "3. Atlas de 8 Diagramas Visuales (K–6)"
                        else "3. Visual Diagrams Atlas (All 8 Diagrams)"
                    )
                }
            }
        }

        // Parents & Teachers Master Guide
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isEs) "Guía Maestra para Padres y Maestros" else "Parents & Teachers Master Guide",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                guidePairs.forEach { (heading, body) ->
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // 36-Week Scope & Sequence
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isEs) "Plan Anual de 36 Semanas (Alcance y Secuencia K–6)"
                    else "36-Week Scope & Sequence (Full Academic Year)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                quarters.forEach { q ->
                    Surface(
                        color = CandleGoldLight.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (isEs) q.weeksRangeEs else q.weeksRangeEn,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            (if (isEs) q.milestonesEs else q.milestonesEn).forEach { m ->
                                Text(
                                    text = "• $m",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
