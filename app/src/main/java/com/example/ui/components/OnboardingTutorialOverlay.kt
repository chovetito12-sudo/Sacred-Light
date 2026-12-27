package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.BuildConfig
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.UserAgeGroup
import com.example.data.model.UserPreferencesState
import com.example.data.offline.CompleteOfflineBibleRepository
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineBiblicalMapsData
import com.example.data.offline.OfflineKidsFaithBooksData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineReligiousGlossaryData
import com.example.data.offline.OfflineSacredMusicLibraryData
import com.example.data.offline.OfflineSaintsCompendium
import com.example.data.offline.OfflineWorldBiblesAndHistoryData
import com.example.media.SacredMusicTrack
import com.example.notifications.DailyReminderScheduler

private val reminderTimePresets = listOf(
    7 to 0,
    8 to 0,
    12 to 0,
    18 to 0,
    20 to 30
)

@Composable
fun OnboardingTutorialOverlay(
    initialPrefs: UserPreferencesState,
    onSkip: () -> Unit,
    onComplete: (
        language: AppLanguage,
        ageGroup: UserAgeGroup,
        kidsOnlyMode: Boolean,
        subtitlesEnabled: Boolean,
        signLanguageEnabled: Boolean,
        dailyReminderEnabled: Boolean,
        dailyReminderHour: Int,
        dailyReminderMinute: Int
    ) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var step by remember { mutableIntStateOf(0) }
    var selectedLanguage by remember { mutableStateOf(initialPrefs.language) }
    var selectedAgeGroup by remember { mutableStateOf(initialPrefs.userAgeGroup) }
    var kidsOnlyMode by remember { mutableStateOf(initialPrefs.kidsOnlyMode) }
    var subtitlesEnabled by remember { mutableStateOf(initialPrefs.subtitlesEnabled) }
    var signLanguageEnabled by remember { mutableStateOf(initialPrefs.signLanguageEnabled) }
    var reminderEnabled by remember { mutableStateOf(initialPrefs.dailyReminderEnabled) }
    var reminderHour by remember { mutableIntStateOf(initialPrefs.dailyReminderHour) }
    var reminderMinute by remember { mutableIntStateOf(initialPrefs.dailyReminderMinute) }

    val isEs = selectedLanguage == AppLanguage.SPANISH
    val totalSteps = 5

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        reminderEnabled = granted
    }

    BackHandler {
        if (step > 0) {
            step -= 1
        } else {
            onSkip()
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top progress & Skip row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(totalSteps) { index ->
                            val active = index == step
                            val completed = index < step
                            Box(
                                modifier = Modifier
                                    .height(8.dp)
                                    .width(if (active) 28.dp else 10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            active -> MaterialTheme.colorScheme.primary
                                            completed -> MaterialTheme.colorScheme.secondary
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                    )
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "${step + 1}/$totalSteps",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    TextButton(
                        onClick = onSkip,
                        modifier = Modifier.testTag("onboarding_skip_button")
                    ) {
                        Text(
                            text = if (isEs) "Omitir tutorial" else "Skip Tutorial",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                // Step content
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    when (step) {
                        0 -> WelcomeStepContent(
                            selectedLanguage = selectedLanguage,
                            onSelectLanguage = { selectedLanguage = it }
                        )

                        1 -> AgeAndModeStepContent(
                            isEs = isEs,
                            selectedAgeGroup = selectedAgeGroup,
                            kidsOnlyMode = kidsOnlyMode,
                            onSelectAgeGroup = { age ->
                                selectedAgeGroup = age
                                kidsOnlyMode = age.defaultKidsOnly
                            },
                            onSelectKidsOnly = { kidsOnlyMode = it }
                        )

                        2 -> FeaturesTourStepContent(isEs = isEs)

                        3 -> StudioSettingsGuideStepContent(isEs = isEs)

                        4 -> AccessibilityAndRemindersStepContent(
                            isEs = isEs,
                            subtitlesEnabled = subtitlesEnabled,
                            signLanguageEnabled = signLanguageEnabled,
                            reminderEnabled = reminderEnabled,
                            reminderHour = reminderHour,
                            reminderMinute = reminderMinute,
                            onToggleSubtitles = { subtitlesEnabled = it },
                            onToggleSignLanguage = { signLanguageEnabled = it },
                            onToggleReminder = { wantEnable ->
                                if (!wantEnable) {
                                    reminderEnabled = false
                                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.POST_NOTIFICATIONS
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        reminderEnabled = true
                                    } else {
                                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    }
                                } else {
                                    reminderEnabled = true
                                }
                            },
                            onSelectTime = { h, m ->
                                reminderHour = h
                                reminderMinute = m
                            }
                        )
                    }
                }

                // Bottom navigation buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (step > 0) {
                        OutlinedButton(
                            onClick = { step -= 1 },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("onboarding_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Atrás" else "Back")
                        }
                    }

                    Button(
                        onClick = {
                            if (step < totalSteps - 1) {
                                step += 1
                            } else {
                                onComplete(
                                    selectedLanguage,
                                    selectedAgeGroup,
                                    kidsOnlyMode,
                                    subtitlesEnabled,
                                    signLanguageEnabled,
                                    reminderEnabled,
                                    reminderHour,
                                    reminderMinute
                                )
                            }
                        },
                        modifier = Modifier
                            .weight(if (step > 0) 1.4f else 1f)
                            .testTag("onboarding_next_button")
                    ) {
                        Text(
                            text = when {
                                step < totalSteps - 1 -> if (isEs) "Siguiente" else "Next"
                                else -> if (isEs) "Entrar a Luz Sagrada" else "Enter Sacred Light"
                            }
                        )
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            imageVector = if (step < totalSteps - 1) {
                                Icons.AutoMirrored.Rounded.ArrowForward
                            } else {
                                Icons.Rounded.CheckCircle
                            },
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeStepContent(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit
) {
    val isEs = selectedLanguage == AppLanguage.SPANISH

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_sanctuary_1798035482719),
            contentDescription = if (isEs) "Amanecer pacífico sobre las aguas" else "Peaceful sunlit waters at dawn",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0x18000000), Color(0xC8132640))
                    )
                )
        )
        Surface(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.92f),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(14.dp)
                .testTag("onboarding_version_badge")
        ) {
            Text(
                text = "v${BuildConfig.VERSION_NAME}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = if (isEs) "Bienvenido a Luz Sagrada" else "Welcome to Sacred Light",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            Text(
                text = if (isEs) {
                    "Un hogar de paz, Escritura, oración y amor para toda la familia"
                } else {
                    "A peaceful home of Scripture, prayer, stories, and love for all ages"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFF3ECE1)
            )
        }
    }

    Text(
        text = if (isEs) {
            "Esta breve guía te ayuda a personalizar tu idioma, edad, modo infantil o completo, accesibilidad y recordatorios diarios. Puedes cambiar cualquier ajuste cuando quieras."
        } else {
            "This quick welcome tour helps you personalize your language, age experience, accessibility, and daily reminders. You can change any setting anytime in Studio Settings."
        },
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Text(
        text = if (isEs) "Elige tu idioma / Choose Your Language" else "Choose Your Language / Elige tu idioma",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AppLanguage.entries.forEach { lang ->
            val selected = selectedLanguage == lang
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (selected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                },
                border = BorderStroke(
                    width = if (selected) 2.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSelectLanguage(lang) }
                    .testTag("onboarding_lang_${lang.code}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Translate,
                        contentDescription = null,
                        tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = lang.nativeLabel,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun AgeAndModeStepContent(
    isEs: Boolean,
    selectedAgeGroup: UserAgeGroup,
    kidsOnlyMode: Boolean,
    onSelectAgeGroup: (UserAgeGroup) -> Unit,
    onSelectKidsOnly: (Boolean) -> Unit
) {
    Text(
        text = if (isEs) "¿Para quién es esta experiencia?" else "Who Will Be Using Sacred Light?",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )
    Text(
        text = if (isEs) {
            "Elige tu grupo de edad y si deseas comenzar en el Jardín Solo Niños o la Versión Completa. Siempre podrás cambiar con un toque."
        } else {
            "Choose an age group and pick either the focused Kids-Only Garden Edition or the Full-Featured Edition. You can always switch back and forth anytime."
        },
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        UserAgeGroup.entries.forEach { age ->
            val selected = selectedAgeGroup == age
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (selected) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                } else {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                },
                border = BorderStroke(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectAgeGroup(age) }
                    .testTag("onboarding_age_${age.name.lowercase()}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (isEs) age.labelEs else age.labelEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) age.descEs else age.descEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    Text(
        text = if (isEs) "Elige el Modo de App (Siempre Cambiable)" else "Choose App Edition (Always Switchable)",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        EditionChoiceCard(
            title = if (isEs) "Solo Niños" else "Kids-Only Edition",
            subtitle = if (isEs) {
                "Jardín de Cuento (estilo caricatura): 50+ cuentos bíblicos, 24 cantos completos con 9 instrumentos, 11 libros de fe, 10 juegos, Homeschool K–6 y chat infantil"
            } else {
                "Cartoony Storybook Garden: 50+ Bible stories, 24 full sing-along songs with 9 instruments, 11 Faith Books, 10 games, K–6 Homeschool & kids voice chat"
            },
            icon = Icons.Rounded.ChildCare,
            selected = kidsOnlyMode,
            onClick = { onSelectKidsOnly(true) },
            modifier = Modifier
                .weight(1f)
                .testTag("onboarding_edition_kids_only")
        )
        EditionChoiceCard(
            title = if (isEs) "Versión Completa" else "Full-Featured",
            subtitle = if (isEs) {
                "Todo 100% offline: ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount} Biblias, 4,400+ Santos/Santoral, Tesoro estilo Catedral/Museo, Jardín Infantil, Diario Biblioteca, Tierra Majestuosa, 9 Instrumentos, 10 Juegos, Noticias y Comunidad"
            } else {
                "Everything 100% offline: ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount} Bibles, 4,400+ Saints/Santoral, Cathedral-Museum Treasury, Cartoony Kids Garden, Library Journal, Majestic Earth, 9 Instruments, 10 Games, News & Community"
            },
            icon = Icons.Rounded.AutoAwesome,
            selected = !kidsOnlyMode,
            onClick = { onSelectKidsOnly(false) },
            modifier = Modifier
                .weight(1f)
                .testTag("onboarding_edition_full")
        )
    }
}

@Composable
private fun EditionChoiceCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (selected) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f)
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
        },
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FeaturesTourStepContent(isEs: Boolean) {
    val context = LocalContext.current
    val m = com.example.data.offline.SacredLightCatalogMetrics
    val apparitionsCount = m.apparitionsCount
    val syncedBiblesCount = m.offlineBiblesCount
    val glossaryCount = m.glossaryTermsCount
    val mapsCount = m.biblicalMapsCount
    val kidsBooksCount = m.kidsFaithBooksCount
    val musicTracksCount = m.offlineMusicTracksCount
    val hymnsCount = m.hymnsCount
    val liveChronoSaints = remember(context) { m.chronologicalSaintsCount(context) }
    val liveMuseumArt = remember(context) { m.offlineMuseumArtworksCount(context) }

    Text(
        text = if (isEs) "Dónde Encontrar Cada Función (Guía Rápida)" else "Where to Find Every Feature & Quick Tour",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    // Prominent Navigation & Horizontal Swipe Tip Card!
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth().testTag("onboarding_navigation_map_card")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isEs) "◀ ▶ ¡Desliza a la Izquierda y Derecha en los Menús y Pestañas!" else "◀ ▶ Tip: Swipe Left & Right Across Menus & Tab Bars!",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = if (isEs) {
                    "Muchas pestañas superiores (en Tesoro, Jardín Infantil, Museo de Arte, Música y Tablón Comunitario) se deslizan horizontalmente para mostrar más secciones:\n• HOY: Corazón de la Fe (8 pilares: Amor de Jesús, Adoración, Dulía, Hiperdulía, Cristiano, Católico, Ecumenismo y Nombres de Dios desde El Elyon), Oración, Devocional y Reflexión Diaria Rotativa, Vista Previa de Noticias Diarias, Lectura Diaria y Plan Bíblico (${m.dailyBiblePlanDaysCount} días).\n• CHAT: Conversa por voz o texto con Jesús, Madre María (8 voces femeninas cálidas y fluidas en EN y ES) y San Juan Diego, crea Oraciones Únicas a la Medida con el Estudio de Oración IA (por circunstancia, situación, petición, Escritura e historias de Santos), y guarda cualquier respuesta o conversación completa en tu Diario.\n• JARDÍN INFANTIL (Estilo Caricatura • Desliza ◀ ▶): ${m.kidsBaseStoriesCount}+ Cuentos (+ relatos semanales auto-generados), ${m.kidsPrayersCount} Oraciones Infantiles, ${m.kidsSingAlongSongsCount} Cantos Completos con ${m.playableInstrumentsCount} Instrumentos, 10 Juegos, $kidsBooksCount Libros y Homeschool K–6 (${m.homeschoolLessonsCount} lecciones).\n• TESORO (Ambiente Catedral/Museo/Biblioteca • Desliza ◀ ▶): $syncedBiblesCount Biblias Offline + Historia Bíblica (${m.bibleHistoryChaptersCount} cap.) + Perspectiva Testigos de Jehová, ${m.scripturesPassagesCount} Escrituras, ${m.prayersCount} Oraciones y ${m.novenasCount} Novenas con Letra Grande, Guía de Intercesores (${m.intercessorPetitionsCount} necesidades), $liveChronoSaints Santos (${m.santoralSaintsCount} en Santoral), ${m.classicalStoriesCount} Historias Clásicas, $apparitionsCount Apariciones y ${m.stigmataCount} Estigmas, Gran Museo ($liveMuseumArt obras), ${m.manuscriptsCount} Manuscritos completos, Música (${m.totalMusicWorksCount} obras: $musicTracksCount pistas, $hymnsCount himnos, ${m.midiWorksCount} MIDIs y Creador Propio), Tierra Majestuosa (${m.earthStewardshipTopicsCount} temas), Hogar y Cómo Hacer (${m.familyHowToGuidesCount} guías detalladas + ${m.familyHowToHandbooksCount} manuales descargables), Noticias Diarias, Gutenberg/Archive.org con Visor de Ebooks, Glosario ($glossaryCount términos), $mapsCount Mapas y Tablón Comunitario (con Oraciones/Testimonios descargables al Diario y Música Compartida).\n• DIARIO (Ambiente Biblioteca Acogedora): Guarda reflexiones, chats IA, oraciones de la Comunidad y publica tus notas directo a la Comunidad.\n• ESTUDIO (Ícono superior derecho): Voces, Idioma, Recordatorios Diarios, Temas, Auto-Actualización, Privacidad y Tutorial."
                } else {
                    "Many top tab bars and filter strips (inside Treasury, Kids Garden, Art Museum, Music & Community Board) scroll sideways—swipe left and right ◀ ▶ to discover every tool!\n• TODAY: Heart of the Faith (8 pillars: Jesus' Love, Adoration, Dulia, Hyperdulia, Christian, Catholic, Ecumenism & Names of God starting with El Elyon), Revolving Daily Prayer, Devotional & Reflection, Daily News Preview, Daily Mass Readings & ${m.dailyBiblePlanDaysCount}-Day Bible Plan.\n• CHAT: Voice/text companion with Jesus, Holy Mother Mary (8 verified warm feminine voices in EN & ES) & St. Juan Diego, AI Custom Prayer Studio (craft one-of-a-kind prayers by circumstance, situation, petition, Scripture & Saints' stories), plus 1-tap Save AI Reply or Full Chat to Journal!\n• KIDS GARDEN (Cartoony Storybook Style • Swipe ◀ ▶): ${m.kidsBaseStoriesCount}+ Stories (+ weekly auto-generated stories), ${m.kidsPrayersCount} Kids Prayers, ${m.kidsSingAlongSongsCount} Full Sing-Along Songs with ${m.playableInstrumentsCount} Instruments, 10 Multi-Genre Games, $kidsBooksCount Faith Books & K–6 Homeschool (${m.homeschoolLessonsCount} lessons).\n• TREASURY (Cathedral / Museum / Library Vibe • Swipe ◀ ▶): $syncedBiblesCount Offline Bibles + ${m.bibleHistoryChaptersCount}-Chapter Bible History + Jehovah's Witnesses Perspective, ${m.scripturesPassagesCount} Scriptures, ${m.prayersCount} Prayers & ${m.novenasCount} Novenas with Large-Font Reader, Intercessors Guide (${m.intercessorPetitionsCount} petitions), $liveChronoSaints Timeline Saints (${m.santoralSaintsCount} Santoral), ${m.classicalStoriesCount} Classical Stories, $apparitionsCount Apparitions & ${m.stigmataCount} Stigmata, Grand Art & Relics Museum ($liveMuseumArt works), ${m.manuscriptsCount} Manuscripts, Sacred Music (${m.totalMusicWorksCount} works: $musicTracksCount tracks, $hymnsCount hymns, ${m.midiWorksCount} MIDIs + Music Creator), Majestic Earth (${m.earthStewardshipTopicsCount} topics), Home How-To (${m.familyHowToGuidesCount} detailed guides + ${m.familyHowToHandbooksCount} downloadable handbooks), Daily News, Gutenberg/Archive.org Ebook Viewer, Glossary ($glossaryCount terms), $mapsCount Maps & Community Board (download prayers to Journal & share Music!).\n• JOURNAL (Cozy Library Scriptorium): Save AI chats, download Community prayers & post your own entries directly to the Community Board!\n• STUDIO (Top-right icon): Voices, Language, Reliable Daily Reminders, Themes, Auto-Update, Privacy Policy & Replay Tutorial."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }

    FeatureHighlightCard(
        icon = Icons.Rounded.Favorite,
        title = if (isEs) "Estudio de Oración Única IA, Chats al Diario, Comunidad ↔ Diario y Manuales del Hogar" else "AI One-of-a-Kind Prayer Studio, Save AI Chats, Community ↔ Journal & 22 Home Handbooks",
        body = if (isEs) {
            "Personaliza oraciones irrepetibles en Conversar según tu circunstancia, situación y petición (basadas en la Escritura, historias de Santos y Nombres de Dios desde El Elyon). Guarda cualquier chat IA o cualquier oración de la Comunidad directo a tu Diario, publica desde tu Diario a la Comunidad, y descarga ${m.familyHowToHandbooksCount} manuales gratuitos del Hogar para leer sin conexión."
        } else {
            "Craft one-of-a-kind prayers inside Converse tailored to your circumstance, situation & petition (grounded in Scripture, Saints' stories & Names of God starting with El Elyon). Save any AI chat or Community prayer straight to your Journal, post directly from Journal to Community, and download ${m.familyHowToHandbooksCount} free self-sufficiency handbooks right inside the Home How-To Workshop."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MusicNote,
        title = if (isEs) "Estudio Creador de Música, ${m.playableInstrumentsCount} Instrumentos y Música Compartida en el Tablón" else "Create & Save Your Own Music + Share, Preview & Download on the Message Board",
        body = if (isEs) {
            "Compón y guarda tus propias canciones offline con letra, ${m.playableInstrumentsCount} instrumentos en vivo, teclado de notas y tablatura automática de 6 cuerdas—y compártelas en el Tablón Comunitario donde otros escuchan la vista previa directo en la publicación y la descargan a su app con 1 toque. Incluye ${m.kidsSingAlongSongsCount} cantos infantiles completos, $musicTracksCount pistas, $hymnsCount himnos y ${m.midiWorksCount} MIDIs."
        } else {
            "Compose and save your own songs offline with lyrics, ${m.playableInstrumentsCount} live playable instruments, tap-to-play melody pad & auto-generated 6-string guitar tablature—then share directly to the Community Message Board where others preview audio, switch instruments, read lyrics/tabs right on the post, and tap Download to App! Includes ${m.kidsSingAlongSongsCount} full kids songs, $musicTracksCount soundtracks, $hymnsCount hymns & ${m.midiWorksCount} MIDIs."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MenuBook,
        title = if (isEs) "Nuevas Historias Semanales (Clásicas e Infantiles) + Visor de Ebooks Gutenberg/Archive.org" else "Weekly Auto-Generated Stories + Dedicated In-App Ebook Viewer (Gutenberg & Archive.org)",
        body = if (isEs) {
            "Cada semana se añaden automáticamente nuevas historias de Santos y de la Biblia con narración por voz y arte propio o descargado de dominio público, conservando siempre las anteriores en la lista. Además, abre libros EPUB, TXT, HTML y PDF de Gutenberg.org y Archive.org con portadas en el Visor Integrado y guárdalos dentro de la app para leer sin conexión."
        } else {
            "Fresh Saint & Bible stories with audio narration and matched/weekly public-domain artwork are auto-generated each week in both Classical & Kids Stories while keeping every past story in your archive. Browse 30+ growing Christian & Catholic books from Gutenberg.org & Archive.org with cover previews, read EPUB/TXT/HTML/PDF inside the dedicated In-App Ebook Viewer, and save them offline inside the app!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.AutoAwesome,
        title = if (isEs) "Evangelio Diario, Santuario de Ángeles, 9 Guías Sagrados y Catecismo Completo" else "Daily Gospel, Angels Sanctuary, 9 Section Liaisons & Complete Catholic Catechism",
        body = if (isEs) {
            "Disfruta cada mañana el Evangelio y Reflexión del Día en portada, explora el nuevo Santuario de Ángeles (9 Coros, 14 Ángeles Conocidos, 12 Bíblicos sin Nombre y 14 Obras), el Catecismo Católico Completo en 4 Partes (CIC §§ 1–2865) conectado a Bautismo, Primera Comunión, Confirmación y Matrimonio, 9 Guías Sagrados con voces EN/ES y temas propios (removibles en Ajustes), 42 manuales del Hogar con diagramas paso a paso y música sagrada con melodías reales + MP3/OGG offline."
        } else {
            "Begin every morning with the rotating Front-Page Daily Gospel & Reflection, explore the Angels Sanctuary (9 Choirs, 14 Named Angels, 12 Unnamed Biblical Angels & 14 Artworks), the Complete 4-Part Catholic Catechism (CCC §§ 1–2865) deep-linked into Baptism, First Communion, Confirmation & Marriage prep, 9 optional Section Liaisons with EN/ES voices & matching themes, 42 Home How-To handbooks with step diagrams, and authentic sacred music melodies + downloadable offline MP3/OGG recordings!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Eco,
        title = if (isEs) "Tierra (Ciencia, Cambio Climático y Medicina) + Taller Familiar, Valores y Autosuficiencia" else "Expanded Earth Care (Climate, Science & Medicine) + Family, Values & Self-Sufficient How-To",
        body = if (isEs) {
            "Explora Ciencia Ambiental, Cambio Climático, Medicina y Salud, Energía Limpia y Espacio bajo la atmósfera de Creación Majestuosa—más la nueva pestaña Familia, Hogar, Moral, Ética, Autoayuda y Guías Prácticas «Cómo Hacer» (tejido, costura, cocina, huerta, pesca, carpintería, soldadura, experimentos científicos, prospección, ingeniería, arquitectura y vida autosuficiente)."
        } else {
            "Explore Environmental Science, Climate Change, Medicine & Healing, Clean Energy & Space under God's Majestic Creation theme—plus the new Family, Home, Morals, Ethics, Self-Help & Self-Sufficient How-To Workshop tab (knitting, sewing, cooking, gardening, fishing, carpentry, welding, science projects, prospecting, engineering, architecture & sustainable living)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Palette,
        title = if (isEs) "4 Ambientes Visuales Inmersivos por Sección" else "4 Immersive Full-Section Visual Atmospheres",
        body = if (isEs) {
            "Cada sección transforma su atmósfera automáticamente: Tesoro adopta un ambiente de Catedral, Museo y Biblioteca iluminada; el Jardín Infantil luce un estilo alegre de cuento y caricatura; el Diario ofrece una acogedora Biblioteca de madera y pergamino; y las secciones de Tierra, Ciencia y Espacio reflejan la Majestuosa Creación de Dios."
        } else {
            "Each section transforms its entire look automatically: Treasury wraps you in a gilded Cathedral, Museum & illuminated Library; Kids Garden comes alive with a bright, joyful Cartoony Storybook sky & meadow; Journal becomes a Cozy Wooden Library scriptorium; and Earth, Science & Space sections glow with God's Majestic Creation."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MenuBook,
        title = if (isEs) "$syncedBiblesCount Biblias 100% Offline y 4,400+ Santos/Santoral" else "$syncedBiblesCount Offline Bibles & 4,400+ Offline Saints & Santoral",
        body = if (isEs) {
            "Todas las $syncedBiblesCount ediciones bíblicas están sincronizadas desde la instalación sin descargas. Explora 4,400+ Santos, Mártires, Beatos y Venerables offline (incluyendo 65+ testigos contemporáneos del siglo XIX–XXI) en el Santoral Diario, Compendio y Cronología, con historia, patronazgo, audio y arte."
        } else {
            "All $syncedBiblesCount Bible editions are synced offline right from install—zero downloads needed! Explore 4,400+ offline Saints, Martyrs, Blessed & Venerables (including 65+ modern 19th–21st c. witnesses) across the Daily Santoral, Compendium & Timeline with full stories, patronage, audio & art."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Forum,
        title = if (isEs) "Chat IA con Voces Naturales (EN/ES), Buscador Bíblico y Ecumenismo" else "AI Chat: Natural EN/ES Voices, Bible Verse Finder & Heart of Faith",
        body = if (isEs) {
            "Jesús y San Juan Diego hablan con voces masculinas verificadas en Español e Inglés, y Madre María ofrece 8 voces femeninas cálidas y fluidas. Pregunta «¿Dónde dice la Biblia...?», sobre Santos, Apariciones o Ecumenismo online u offline."
        } else {
            "Jesus & St. Juan Diego use verified masculine voices in English & Spanish, and Holy Mother Mary offers 8 warm, fluid feminine voices. Ask “Where in the Bible does it say...?” or explore Saints, Apparitions & Ecumenism online or offline."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.HistoryEdu,
        title = if (isEs) "Arte por Autor en Oraciones, Imagen por Cuenta del Rosario y por Día de Novena" else "Author-Matched Prayer Art, Per-Bead Rosary Art & Per-Day Novena Art",
        body = if (isEs) {
            "Cada Oración, Consagración (12), Coronilla y Novena (46+) muestra arte acorde a su santo autor o tema. En el Rosario, cada cuenta individual muestra una pintura distinta de su Misterio; cada Novena cambia de arte cada Día (1–9); y todo incluye Lector Pantalla Completa con Letra Grande (A-/A+)."
        } else {
            "Every Prayer, Consecration (12), Chaplet & Novena (46+) pairs artwork to its original author saint or subject. Every Rosary bead (12 per decade) reveals a fresh Mystery artwork, every Novena Day (1–9) displays distinct art, and all include a Fullscreen Large-Font Reader (A-/A+)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Museum,
        title = if (isEs) "Gran Museo de Arte y Reliquias (800+ Offline + Miles en Vivo) y 18 Manuscritos" else "Grand Art & Relics Museum (800+ Offline + Thousands Live) & 18 Complete Manuscripts",
        body = if (isEs) {
            "Explora pestañas dedicadas a Madre María, Jesús, Dios Padre, Espíritu Santo, Santos, Tierra, Reliquias, Estatuas, Pinturas, Iconos y Catedrales con miniaturas reales, zoom 1x–5x, historia y enlaces—más los 18 manuscritos y códices con todas sus páginas 100% offline."
        } else {
            "Browse dedicated tabs for Holy Mother Mary, Jesus Christ, Our Father, Holy Spirit, The Saints, Earth & Creation, Relics, Statues, Paintings, Icons & Cathedrals with real previews, 1x–5x fullscreen zoom, full history & links—plus all 18 ancient manuscripts complete multi-page offline."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.VideogameAsset,
        title = if (isEs) "10 Juegos Multi-Género, Noticias con Fotos, $glossaryCount+ Glosario y $mapsCount Mapas" else "10 Multi-Genre Games, Real-Photo Daily News, $glossaryCount+ Glossary & $mapsCount Maps",
        body = if (isEs) {
            "Incluye 10 juegos multi-género con Rompecabezas y Quiz de Caricatura, Noticias diarias con fotos reales, $apparitionsCount apariciones, $kidsBooksCount libros infantiles, Homeschool K–6 y Tablón Comunitario con Encuestas de Sugerencias, Música Compartida y aviso por correo al creador."
        } else {
            "Play 10 multi-genre offline games (including Cartoony Bible Puzzles & 12-story Illustrated Quiz), Daily Faith & Earth News with real photos, $apparitionsCount apparitions, $kidsBooksCount Kids Faith Books, K–6 Homeschool & Community Petition Polls + Shared Music."
        }
    )
}

@Composable
private fun StudioSettingsGuideStepContent(isEs: Boolean) {
    Text(
        text = if (isEs) "Guía de Ajustes del Estudio (Ícono Superior)" else "Studio Settings & Controls Guide (Top Icon)",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    Text(
        text = if (isEs) {
            "Toca el ícono de deslizadores (Estudio) en la esquina superior derecha en cualquier momento para personalizar toda la aplicación:"
        } else {
            "Tap the top-right Studio Settings sliders icon anytime to customize every part of Sacred Light:"
        },
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Translate,
        title = if (isEs) "Idioma, Biblias y Perspectiva de Fe" else "Language, Bible Edition & Faith Perspective",
        body = if (isEs) {
            "Cambia entre Inglés y Español al instante, elige tu Biblia preferida y selecciona tu perspectiva (Universal, Católica y Mariana, Ortodoxa, Evangelio, Histórica, Familia y Tierra, Etíope 81 Libros, Iglesia de Jesucristo SUD / Libro de Mormón, o Testigos de Jehová)."
        } else {
            "Switch English/Español instantly, choose your Bible translation, and set your interpretation perspective (Universal, Catholic & Marian, Orthodox, Gospel, Historical, Family & Earth Care, Ethiopian 81-Book, Church of Jesus Christ LDS & Book of Mormon, or Jehovah's Witnesses)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Palette,
        title = if (isEs) "6 Temas Visuales, 4 Diseños y Personalizador Modular" else "6 Visual Themes, 4 GUI Layouts & Feature Customizer",
        body = if (isEs) {
            "Elige entre 6 temas sagrados, 4 estilos de pantalla y activa o simplifica cualquiera de las 14 secciones de la app (con 4 perfiles rápidos: Completo, Oración Sencilla, Estudio Bíblico o Familia)."
        } else {
            "Pick from 6 sacred color themes, 4 screen layouts, and toggle any of the 14 app modules on or off (or tap 4 instant presets: Complete, Quiet Prayer, Bible Scholar, or Family)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.RecordVoiceOver,
        title = if (isEs) "Estudio de Voz, Voces del Dispositivo y Auto-Lectura" else "Voice Studio, Device Voices & Auto-Speak",
        body = if (isEs) {
            "Personaliza las voces de Jesús, Madre María y Santos, asigna voces específicas instaladas en tu teléfono para cada personaje, disfruta diálogos con cambio automático de voz, o activa el modo Manos Libres Bluetooth."
        } else {
            "Tune Jesus, Holy Mother Mary & Saint voice presets, assign specific device voices per speaker, enjoy multi-character story voice switching, toggle Auto-Speak, or enable Bluetooth Hands-Free listening."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.School,
        title = if (isEs) "Modo Solo Niños, Guías de Sección, Subtítulos (CC) y Avatar de Señas Intercambiable" else "Kids-Only Mode, Removable Liaisons, Live Captions & Switchable Sign Avatar",
        body = if (isEs) {
            "Activa el Modo Solo Niños, activa o quita cualquiera de los 9 Guías de Sección, y activa Subtítulos sincronizados + el Avatar de Lengua de Señas (ritmo 0.8× suave para claridad) pudiendo cambiar entre cualquiera de los 42 Avatares y Guías de la app."
        } else {
            "Toggle Kids-Only Mode, keep or remove any of the 9 Section Liaisons, and enable synced Live Captions (CC) plus the Sign Language Avatar (gentle 0.8× synced pace) switchable across all 42 in-app Companion Avatars & Section Liaisons!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.PrivacyTip,
        title = if (isEs) "Novedades Automáticas, Auto-Actualización, Privacidad y Contacto" else "Automatic What's New, Auto-Update, Privacy Policy & Contact",
        body = if (isEs) {
            "Cada vez que la app se actualice verás automáticamente un resumen de Novedades (también accesible en Estudio). Activa la Actualización Automática vía Google Play, consulta la Política de Privacidad completa, repite esta guía cuando desees, o escribe al creador a chovetito12@gmail.com."
        } else {
            "Whenever Sacred Light receives an update, an automatic What's New dialog highlights every new addition (and you can re-open it anytime in Studio). Toggle Google Play Automatic Updates, read/copy the complete offline Privacy Policy, replay this tutorial, or email chovetito12@gmail.com."
        }
    )
}

@Composable
private fun FeatureHighlightCard(
    icon: ImageVector,
    title: String,
    body: String
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AccessibilityAndRemindersStepContent(
    isEs: Boolean,
    subtitlesEnabled: Boolean,
    signLanguageEnabled: Boolean,
    reminderEnabled: Boolean,
    reminderHour: Int,
    reminderMinute: Int,
    onToggleSubtitles: (Boolean) -> Unit,
    onToggleSignLanguage: (Boolean) -> Unit,
    onToggleReminder: (Boolean) -> Unit,
    onSelectTime: (Int, Int) -> Unit
) {
    Text(
        text = if (isEs) "Offline, Accesibilidad y Recordatorios" else "Offline Ready, Accessibility & Daily Reminders",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    // 100% Offline Ready reassurance card
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.CloudDone,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(24.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (isEs) "100% Listo Sin Internet (Offline)" else "100% Ready Offline",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Text(
                    text = if (isEs) {
                        "Desde que instalas la app tienes 100% offline (sin descargas): ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount} Biblias sincronizadas (300,000+ versículos), 4,000+ Santos/Mártires/Beatos/Venerables, 46+ Novenas completas, Rosarios y 12 Consagraciones con Lector Pantalla Completa (A-/A+), 15 Oraciones y 22 Cantos Infantiles, 32+ Himnos en Español, 68+ obras MIDI y 46+ Tablaturas, 800+ obras de Arte y Reliquias (María, Jesús, Padre, Espíritu, Tierra y Santos), 18 códices completos con todas sus páginas, Glosario, Pesos/Medidas, ${OfflineBiblicalMapsData.allMaps.size} mapas, 30 libros clásicos, 50+ cuentos, ${OfflineKidsFaithBooksData.allBooks.size} libros infantiles, 10 juegos multi-género con Rompecabezas y Quiz de Caricatura, Homeschool K–6, Chat IA Offline, Subtítulos y Lengua de Señas."
                    } else {
                        "Ready 100% offline right from install (no downloads needed): ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount} synced Bibles (300,000+ verses), 4,000+ Chronological Saints/Martyrs/Blessed/Venerables, 46+ full Novenas, Complete Rosaries & 12 Consecrations with Fullscreen Large-Font Reader (A-/A+), 15 Kids Prayers & 22 Sing-Along Songs, 32+ Spanish Hymns, 68+ MIDI works & 46+ Tablatures, 800+ offline Art & Relics (Mary, Jesus, Father, Holy Spirit, Earth & Saints), all 18 multi-page manuscripts, A–Z Glossary, Biblical Weights & Measures, ${OfflineBiblicalMapsData.allMaps.size} maps, 30 classic books, 50+ kids stories, ${OfflineKidsFaithBooksData.allBooks.size} Kids Faith Books, 10 multi-genre games + Cartoony Puzzles & Illustrated Quiz, K–6 Homeschool, Offline AI Chat, Subtitles & Sign Avatar."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }
    }

    OnboardingSwitchRow(
        icon = Icons.Rounded.ClosedCaption,
        title = if (isEs) "Subtítulos en Vivo (CC)" else "Live Subtitles (CC)",
        subtitle = if (isEs) "Texto resaltado palabra por palabra con cualquier audio" else "Word-highlighted live captions for all offline & online audio",
        checked = subtitlesEnabled,
        onCheckedChange = onToggleSubtitles,
        tag = "onboarding_switch_subtitles"
    )

    OnboardingSwitchRow(
        icon = Icons.Rounded.SignLanguage,
        title = if (isEs) "Avatar de Lengua de Señas (LSM / ASL)" else "Sign Language Avatar (ASL / LSM)",
        subtitle = if (isEs) "Avatar animado que acompaña las lecturas y cuentos incluso sin internet" else "Animated signing companion for readings & stories even offline",
        checked = signLanguageEnabled,
        onCheckedChange = onToggleSignLanguage,
        tag = "onboarding_switch_sign_language"
    )

    OnboardingSwitchRow(
        icon = Icons.Rounded.NotificationsActive,
        title = if (isEs) "Recordatorios Diarios de Oración" else "Daily Prayer Reminders",
        subtitle = if (isEs) {
            "Recibe una bendición diaria a la hora que prefieras (puedes apagarlo cuando gustes)"
        } else {
            "Receive a gentle daily devotional notification at your chosen time (turn off anytime)"
        },
        checked = reminderEnabled,
        onCheckedChange = onToggleReminder,
        tag = "onboarding_switch_daily_reminder"
    )

    if (reminderEnabled) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = if (isEs) "Hora del recordatorio diario:" else "Daily reminder time:",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(reminderTimePresets) { (h, m) ->
                    val selected = reminderHour == h && reminderMinute == m
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectTime(h, m) },
                        label = { Text(DailyReminderScheduler.formatReminderTime(h, m, isEs)) },
                        modifier = Modifier.testTag("onboarding_reminder_time_${h}_${m}")
                    )
                }
            }
        }
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.Tune,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = if (isEs) {
                "Puedes repetir este tutorial o ajustar todo en el menú de Estudio arriba."
            } else {
                "You can replay this tutorial or change any option anytime from the top Studio Settings button."
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun OnboardingSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = Modifier.testTag(tag)
            )
        }
    }
}
