package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.CompanionMode
import com.example.data.offline.HomeschoolGrade
import com.example.data.offline.HomeschoolLesson
import com.example.data.offline.HomeschoolSubject
import com.example.data.offline.OfflineHomeschoolCurriculumData
import com.example.media.VoiceProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeschoolAcademySection(
    isEs: Boolean,
    selectedGradeIndex: Int,
    completedLessonIds: Set<String>,
    speakingId: String?,
    onSelectGrade: (Int) -> Unit,
    onToggleLessonCompleted: (String) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskTutorLive: (CompanionMode, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeGrade = remember(selectedGradeIndex) { HomeschoolGrade.fromIndex(selectedGradeIndex) }
    var homeschoolSubTab by remember { mutableIntStateOf(0) } // 0 = Lessons, 1 = 8 Visual Diagrams, 2 = Parents Guide & Offline PDFs
    var selectedSubject by remember { mutableStateOf<HomeschoolSubject?>(null) }
    var activeLesson by remember { mutableStateOf<HomeschoolLesson?>(null) }

    val gradeLessons = remember(activeGrade) {
        OfflineHomeschoolCurriculumData.lessonsFor(activeGrade)
    }
    val visibleLessons = remember(activeGrade, selectedSubject) {
        OfflineHomeschoolCurriculumData.lessonsFor(activeGrade, selectedSubject)
    }
    val completedInGrade = remember(gradeLessons, completedLessonIds) {
        gradeLessons.count { it.id in completedLessonIds }
    }
    val totalCompletedAllGrades = completedLessonIds.size

    val bannerPreview = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_homeschool_academy_banner)
    } else null

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Warm Sunlit K-6 Homeschool Hero Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AsyncImage(
                    model = R.drawable.img_homeschool_academy_banner,
                    contentDescription = if (isEs) "Salón familiar de escuela en casa cristiana y católica K-6" else "Sunlit K-6 Christian and Catholic family homeschool room",
                    placeholder = bannerPreview,
                    error = bannerPreview,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                )
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = if (isEs) "Academia Cristiana en Casa (Kínder a 6.º)" else "Sacred Light Homeschool Academy (K–6)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "$totalCompletedAllGrades / ${OfflineHomeschoolCurriculumData.allLessons.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Text(
                        text = if (isEs) {
                            "Currículo completo 100% offline de Kínder a 6.º Grado en 8 materias clave (Lectura y Fonética, Gramática y Escritura, Matemáticas, Ciencias, Historia y Geografía, Biblia y Fe, Música Sagrada, Carácter y Virtudes) con ${OfflineHomeschoolCurriculumData.allLessons.size} lecciones, 8 Diagramas Visuales, Plan de 36 Semanas y exportación PDF sin conexión."
                        } else {
                            "Complete 100% offline K–6 curriculum across 8 core subjects (Reading & Phonics, Grammar & Writing, Math, Science & Nature, History & Geography, Bible & Faith, Sacred Music, Character & Virtues) with ${OfflineHomeschoolCurriculumData.allLessons.size} lessons, 8 Visual Diagrams, 36-Week Plan & 1-tap offline PDF export."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Homeschool Sub-Tab Switcher: Lessons / 8 Visual Diagrams / Parents & Teachers Guide + Offline PDFs
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = homeschoolSubTab == 0,
                    onClick = { homeschoolSubTab = 0 },
                    label = { Text(if (isEs) "Lecciones (${OfflineHomeschoolCurriculumData.allLessons.size})" else "Lessons (${OfflineHomeschoolCurriculumData.allLessons.size})") },
                    modifier = Modifier.testTag("homeschool_subtab_lessons")
                )
            }
            item {
                FilterChip(
                    selected = homeschoolSubTab == 1,
                    onClick = { homeschoolSubTab = 1 },
                    label = { Text(if (isEs) "8 Diagramas Visuales" else "8 Visual Diagrams") },
                    modifier = Modifier.testTag("homeschool_subtab_diagrams")
                )
            }
            item {
                FilterChip(
                    selected = homeschoolSubTab == 2,
                    onClick = { homeschoolSubTab = 2 },
                    label = { Text(if (isEs) "Guía Padres/Maestros y PDFs" else "Parents Guide & Offline PDFs") },
                    modifier = Modifier.testTag("homeschool_subtab_guides_pdf")
                )
            }
        }

        // Grade Selector Strip (K through 6th)
        Text(
            text = if (isEs) "Elige el Grado Escolar:" else "Choose Grade Level (K–6):",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(HomeschoolGrade.entries) { grade ->
                val selected = grade == activeGrade
                FilterChip(
                    selected = selected,
                    onClick = { onSelectGrade(grade.index) },
                    label = {
                        Text(
                            if (isEs) "${grade.shortEs} (${grade.ageRangeEs})"
                            else "${grade.shortEn} (${grade.ageRangeEn})"
                        )
                    },
                    modifier = Modifier.testTag("homeschool_grade_${grade.index}")
                )
            }
        }

        // Active Grade Progress Banner
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "${activeGrade.fullTitleEs} • ${activeGrade.ageRangeEs}" else "${activeGrade.fullTitleEn} • ${activeGrade.ageRangeEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) activeGrade.mottoEs else activeGrade.mottoEn,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic
                        )
                    }
                    Text(
                        text = "$completedInGrade/${gradeLessons.size}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                LinearProgressIndicator(
                    progress = { (completedInGrade.toFloat() / gradeLessons.size.coerceAtLeast(1)).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                )
            }
        }

        if (homeschoolSubTab == 1) {
            HomeschoolVisualDiagramsTab(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            return
        }
        if (homeschoolSubTab == 2) {
            HomeschoolParentsGuideAndPdfTab(
                activeGrade = activeGrade,
                isEs = isEs
            )
            return
        }

        // Subject Filter Row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedSubject == null,
                    onClick = { selectedSubject = null },
                    label = { Text(if (isEs) "Todas las Materias (${HomeschoolSubject.entries.size})" else "All ${HomeschoolSubject.entries.size} Subjects") },
                    modifier = Modifier.testTag("homeschool_subject_all")
                )
            }
            items(HomeschoolSubject.entries) { subj ->
                FilterChip(
                    selected = selectedSubject == subj,
                    onClick = { selectedSubject = if (selectedSubject == subj) null else subj },
                    label = { Text(if (isEs) subj.labelEs else subj.labelEn) },
                    modifier = Modifier.testTag("homeschool_subject_${subj.name.lowercase()}")
                )
            }
        }

        // Lesson Cards
        visibleLessons.forEach { lesson ->
            val isDone = lesson.id in completedLessonIds
            val lessonArtPreview = if (LocalInspectionMode.current) painterResource(lesson.artRes) else null

            Card(
                onClick = { activeLesson = lesson },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDone) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = if (isDone) 1.5.dp else 1.dp,
                    color = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("homeschool_lesson_card_${lesson.id}")
            ) {
                Column {
                    AsyncImage(
                        model = lesson.artRes,
                        contentDescription = if (isEs) lesson.titleEs else lesson.titleEn,
                        placeholder = lessonArtPreview,
                        error = lessonArtPreview,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(126.dp)
                            .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                    )
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = if (isEs) lesson.subject.labelEs else lesson.subject.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            if (isDone) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = if (isEs) "Completada" else "Completed",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                        Text(
                            text = if (isEs) lesson.titleEs else lesson.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) lesson.objectiveEs else lesson.objectiveEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { activeLesson = lesson },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("homeschool_open_${lesson.id}")
                            ) {
                                Text(if (isEs) "Abrir Lección y Quiz" else "Start Lesson & Quiz")
                            }
                            OutlinedButton(
                                onClick = {
                                    val q = if (isEs) {
                                        "Soy estudiante de ${lesson.grade.fullTitleEs} aprendiendo ${lesson.subject.labelEs}: '${lesson.titleEs}'. ¡Por favor sé mi tutor alegre y ayúdame a entender esta lección con un ejemplo divertido!"
                                    } else {
                                        "I am a ${lesson.grade.fullTitleEn} homeschool student studying ${lesson.subject.labelEn}: '${lesson.titleEn}'. Please be my cheerful tutor and help me learn this with a fun example!"
                                    }
                                    onAskTutorLive(lesson.subject.tutorMode, q)
                                },
                                modifier = Modifier.testTag("homeschool_tutor_${lesson.id}")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Tutor IA" else "AI Tutor")
                            }
                        }
                    }
                }
            }
        }
    }

    // Full Interactive Lesson + Project + Quiz + AI Tutor Modal Sheet
    activeLesson?.let { lesson ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var pickedOption by remember(lesson.id) { mutableIntStateOf(-1) }
        val isDone = lesson.id in completedLessonIds
        val audioId = "hs_audio_${lesson.id}"
        val isSpeaking = speakingId == audioId
        val modalArtPreview = if (LocalInspectionMode.current) painterResource(lesson.artRes) else null

        ModalBottomSheet(
            onDismissRequest = { activeLesson = null },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AsyncImage(
                    model = lesson.artRes,
                    contentDescription = if (isEs) lesson.titleEs else lesson.titleEn,
                    placeholder = modalArtPreview,
                    error = modalArtPreview,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(18.dp))
                )

                Text(
                    text = if (isEs) "${lesson.grade.fullTitleEs} • ${lesson.subject.labelEs}" else "${lesson.grade.fullTitleEn} • ${lesson.subject.labelEn}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) lesson.titleEs else lesson.titleEn,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                // Key Scripture Verse Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = lesson.keyScriptureRef,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "\"${if (isEs) lesson.keyScriptureEs else lesson.keyScriptureEn}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            fontStyle = FontStyle.Italic
                        )
                    }
                }

                // Read Aloud Button
                FilledTonalButton(
                    onClick = {
                        val narration = if (isEs) {
                            "${lesson.titleEs}. ${lesson.keyScriptureEs}. ${lesson.lessonTextEs} Actividad práctica: ${lesson.handsOnProjectEs}"
                        } else {
                            "${lesson.titleEn}. ${lesson.keyScriptureEn}. ${lesson.lessonTextEn} Hands-on project: ${lesson.handsOnProjectEn}"
                        }
                        onSpeak(audioId, narration, VoiceProfile.Narrator)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("homeschool_modal_listen")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isSpeaking) (if (isEs) "Detener Lectura" else "Stop Reading") else (if (isEs) "Escuchar Lección en Voz Alta" else "Listen to Lesson Aloud"))
                }

                // Guided Lesson Body
                Text(
                    text = if (isEs) lesson.lessonTextEs else lesson.lessonTextEn,
                    style = MaterialTheme.typography.bodyLarge
                )

                // Hands-On Activity / Project Card
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Eco, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isEs) "Proyecto Práctico y Actividad Familiar" else "Hands-On Homeschool Project",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (isEs) lesson.handsOnProjectEs else lesson.handsOnProjectEn,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                HorizontalDivider()

                // Interactive Check-for-Understanding Quiz
                Text(
                    text = if (isEs) "Reto Rápido de Aprendizaje" else "Quick Check-for-Understanding Quiz",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) lesson.quizQuestionEs else lesson.quizQuestionEn,
                    style = MaterialTheme.typography.bodyMedium
                )
                val opts = if (isEs) lesson.quizOptionsEs else lesson.quizOptionsEn
                opts.forEachIndexed { idx, optText ->
                    val isPicked = pickedOption == idx
                    val isRight = idx == lesson.correctOptionIndex
                    OutlinedButton(
                        onClick = {
                            pickedOption = idx
                            if (isRight && !isDone) {
                                onToggleLessonCompleted(lesson.id)
                            }
                        },
                        border = BorderStroke(
                            width = if (isPicked) 2.dp else 1.dp,
                            color = when {
                                isPicked && isRight -> MaterialTheme.colorScheme.primary
                                isPicked && !isRight -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("homeschool_quiz_opt_$idx")
                    ) {
                        Text(optText, modifier = Modifier.fillMaxWidth())
                    }
                }

                if (pickedOption >= 0) {
                    val isRight = pickedOption == lesson.correctOptionIndex
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isRight) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isRight) {
                                if (isEs) lesson.encouragementEs else lesson.encouragementEn
                            } else {
                                if (isEs) "¡Buen intento! Vuelve a leer la lección y prueba otra respuesta." else "Great try! Peek back at the lesson above and try another choice!"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                // Mark Complete Button
                Button(
                    onClick = { onToggleLessonCompleted(lesson.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("homeschool_mark_complete")
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isDone) {
                            if (isEs) "Lección Completada ★ (Toca para desmarcar)" else "Lesson Completed ★ (Tap to Toggle)"
                        } else {
                            if (isEs) "Marcar Lección Completada ★" else "Mark Lesson Completed ★"
                        }
                    )
                }

                // Live AI Character Tutors
                Text(
                    text = if (isEs) "Pide Ayuda en Vivo a Tu Tutor de Voz:" else "Ask Your Live AI Voice Tutor for Help:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val tutorButtons = listOf(
                        Triple(CompanionMode.JESUS, if (isEs) "Jesús" else "Jesus", "jesus"),
                        Triple(CompanionMode.MARY, if (isEs) "M. María" else "M. Mary", "mary"),
                        Triple(CompanionMode.JUAN_DIEGO, if (isEs) "Juan Diego" else "Juan Diego", "jd")
                    )
                    tutorButtons.forEach { (mode, label, tag) ->
                        FilledTonalButton(
                            onClick = {
                                activeLesson = null
                                val prompt = if (isEs) {
                                    "Hola! Estoy en ${lesson.grade.fullTitleEs} estudiando '${lesson.titleEs}' (${lesson.subject.labelEs}). Por favor ayúdame como tutor alegre y explícamelo paso a paso con una pregunta divertida."
                                } else {
                                    "Hi! I am in ${lesson.grade.fullTitleEn} studying '${lesson.titleEn}' (${lesson.subject.labelEn}). Please tutor me warmly step-by-step and ask me a fun practice question!"
                                }
                                onAskTutorLive(mode, prompt)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("homeschool_modal_tutor_$tag")
                        ) {
                            Text(label, maxLines = 1)
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
