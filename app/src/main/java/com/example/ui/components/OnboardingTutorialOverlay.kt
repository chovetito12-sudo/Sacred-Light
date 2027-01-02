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

    val metrics = com.example.data.offline.SacredLightCatalogMetrics
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        EditionChoiceCard(
            title = if (isEs) "Solo Niños" else "Kids-Only Edition",
            subtitle = if (isEs) {
                "Jardín de Cuento: ${metrics.kidsBaseStoriesCount}+ cuentos con voces reales de niños y Divino Niño Jesús (EN/ES), ${metrics.kidsSingAlongSongsCount} cantos con ${metrics.playableInstrumentsCount} instrumentos, ${metrics.kidsFaithBooksCount} libros de fe, 10 juegos, Homeschool K–6 y chat infantil"
            } else {
                "Cartoony Storybook Garden: ${metrics.kidsBaseStoriesCount}+ stories with authentic little kids & Infant Jesus voices (EN/ES), ${metrics.kidsSingAlongSongsCount} sing-along songs with ${metrics.playableInstrumentsCount} instruments, ${metrics.kidsFaithBooksCount} Faith Books, 10 games, K–6 Homeschool & kids voice chat"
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
                "Todo 100% offline: ${metrics.offlineBiblesCount} Biblias, 4,400+ Santos, Santuario de Ángeles con pinturas clásicas, Catecismo Completo, Coros y Orquestas Reales + Secuenciador MIDI 4 Pistas (${metrics.playableInstrumentsCount} instrumentos), Jardín Infantil, Diario, Tierra, 10 Juegos, Noticias y Comunidad"
            } else {
                "Everything 100% offline: ${metrics.offlineBiblesCount} Bibles, 4,400+ Saints, Angels Sanctuary with classical paintings, Complete Catechism, Real Choirs & Orchestras + 4-Track MIDI Sequencer (${metrics.playableInstrumentsCount} instruments), Kids Garden, Journal, Earth, 10 Games, News & Community"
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
                    "Muchas pestañas superiores (en Tesoro, Jardín Infantil, Museo de Arte, Música y Tablón Comunitario) se deslizan horizontalmente para mostrar más secciones:\n• HOY: Evangelio y Reflexión Diaria (${m.dailyGospelReadingsCount} ciclos), Corazón de la Fe (8 pilares y 222 Nombres de Dios desde El Elyon), Oración y Devocional Diario Rotativo, Vista Previa de Noticias Diarias, Lecturas de Misa, Plan Bíblico (${m.dailyBiblePlanDaysCount} días) y Misiones de Bondad Infantil en Modo Niños.\n• CHAT: Conversa con Jesús, Madre María (8 voces femeninas cálidas en acento Mexicano, Estadounidense o Castellano) y San Juan Diego; crea Oraciones Únicas en el Estudio de Oración IA y disfruta Preguntas de Aventura en Modo Caricatura Infantil.\n• JARDÍN INFANTIL Y MODO CARICATURA EN TODA LA APP (Desliza ◀ ▶): Activa el Modo Infantil para transformar TODA la app en un colorido mundo de caricatura con ${m.kidsAnimatedMoviesCount} Películas Animadas Offline con voz y arpa, ${m.kidsMiniEbooksCount} Mini-Ebooks, ${m.kidsCraftsCount} Manualidades Familiares, ${m.kidsInteractiveExercisesCount} Retos Interactivos, ${m.kidsBaseStoriesCount}+ Cuentos + 48 Relatos de Biblia y Ángeles, ${m.kidsPrayersCount} Oraciones, ${m.kidsSingAlongSongsCount} Cantos con ${m.playableInstrumentsCount} Instrumentos, 24 Juegos Jugables, $kidsBooksCount Libros y Homeschool K–6 (${m.homeschoolLessonsCount} lecciones).\n• TESORO (Ambiente Catedral/Museo/Biblioteca • Desliza ◀ ▶): ✦ Enciclopedia Sagrada (${m.relicsAndShrinesCount} Reliquias y Santuarios, ${m.greatAuthorsCount} Grandes Autores y Traductores, ${m.bibleTranslationsGuidesCount} Guías de Traducción Bíblica, ${m.musicCreatorDossiersCount} Compositores y ${m.extraInstrumentChordsCount} Acordes de Ukelele/Mandolina/Piano), ✦ Centro de Todas las Fes y Tradiciones (${m.multiFaithTraditionsCount} tradiciones globales), $syncedBiblesCount Biblias Offline + Historia Bíblica (${m.bibleHistoryChaptersCount} cap.), Suite de Estudio Bíblico Profundo (${m.scriptureBooksStudyCount} Libros, Lectio Divina Guiada, ${m.biblicalLexiconCount} raíces de Léxico Hebreo/Griego y ${m.biblicalCovenantsCount} Alianzas) + ${m.scripturesPassagesCount} Escrituras, ${m.prayersCount} Oraciones y ${m.novenasCount} Novenas, Guía de Intercesores (${m.intercessorPetitionsCount}), $liveChronoSaints Santos, Santuario de Ángeles (${m.angelChoirsCount} Coros, ${m.namedAngelsCount} Conocidos, ${m.unnamedAngelsCount} Bíblicos y ${m.angelArtworksCount} Obras), Catecismo Católico Completo en 4 Partes (${m.fullCatechismSectionsCount} secciones) y 4 Sacramentos, ${m.classicalStoriesCount} Historias Clásicas, $apparitionsCount Apariciones y ${m.stigmataCount} Estigmas, Gran Museo ($liveMuseumArt obras), ${m.manuscriptsCount} Manuscritos, Música (9 Estaciones de Radio Sagrada en Vivo 24/7 + ${m.realAudioRecordingsCatalogCount} Coros y Orquestas Reales + Secuenciador MIDI de 4 Pistas y ${m.playableInstrumentsCount} Instrumentos .MID + $musicTracksCount pistas, $hymnsCount himnos y ${m.midiWorksCount} MIDIs), Tierra y Medicina Herbal (${m.earthStewardshipTopicsCount} temas), Hogar y Cómo Hacer (${m.familyHowToGuidesCount} guías + ${m.familyHowToHandbooksCount} manuales), Noticias Diarias, Visor de Ebooks, Glosario ($glossaryCount términos), $mapsCount Mapas y Tablón Comunitario.\n• DIARIO (Biblioteca Acogedora / Diario de Alegría en Modo Infantil): Guarda reflexiones, Lectio Divina, chats IA, oraciones de la Comunidad y publica tus notas.\n• ESTUDIO (Ícono superior derecho): Modo Caricatura Infantil para toda la app, Voces y Acentos Regionales, 9 Guías Removibles, Lengua de Señas (42 avatares a 0.8×), 11 Temas, Enlace App Web (sacred-light.ai.studio), Recordatorios, Auto-Actualización, Privacidad y Tutorial."
                } else {
                    "Many top tab bars and filter strips (inside Treasury, Kids Garden, Art Museum, Music & Community Board) scroll sideways—swipe left and right ◀ ▶ to discover every tool!\n• TODAY: Front-Page Daily Gospel & Reflection (${m.dailyGospelReadingsCount} cycles), Heart of the Faith (8 pillars & 222 Sacred Names of God starting with El Elyon), Revolving Daily Prayer & Devotional, Daily News Preview, Mass Readings, ${m.dailyBiblePlanDaysCount}-Day Bible Plan & interactive Kindness Star Missions in Kids Mode.\n• CHAT: Natural voice/text companion with Jesus, Holy Mother Mary (8 verified warm feminine voices with Mexican, US/American & select Castilian Spanish accents) & St. Juan Diego, AI Custom Prayer Studio, fun Kids Adventure Chat Prompts & 1-tap Save to Journal!\n• KIDS GARDEN & WHOLE-APP CARTOONY KIDS MODE (Swipe ◀ ▶): Turn on Kids Mode to transform the ENTIRE app into a bright colorful storybook-cartoon world with ${m.kidsAnimatedMoviesCount} Offline Animated Kids Movies (with voice & live harp chimes), ${m.kidsMiniEbooksCount} Kids Mini-Ebooks, ${m.kidsCraftsCount} Family Crafts, ${m.kidsInteractiveExercisesCount} Interactive Quizzes, ${m.kidsBaseStoriesCount}+ Animated Stories + 48 Illustrated Kids Bible Stories & Angels, ${m.kidsPrayersCount} Kids Prayers, ${m.kidsSingAlongSongsCount} Full Sing-Along Songs with ${m.playableInstrumentsCount} Instruments, 24 Playable Games, $kidsBooksCount Faith Books & K–6 Homeschool (${m.homeschoolLessonsCount} lessons).\n• TREASURY (Cathedral / Museum / Library Vibe • Swipe ◀ ▶): ✦ Sacred Encyclopedia (${m.relicsAndShrinesCount} Relics & Shrines, ${m.greatAuthorsCount} Great Sacred Authors & Translators, ${m.bibleTranslationsGuidesCount} Bible Translation & Four-Senses Guides, ${m.musicCreatorDossiersCount} Composer Dossiers & ${m.extraInstrumentChordsCount} Ukulele/Mandolin/Piano Chords), ✦ All Faiths & Traditions Hub (${m.multiFaithTraditionsCount} global traditions), $syncedBiblesCount Offline Bibles + ${m.bibleHistoryChaptersCount}-Chapter Bible History, 4-Tab Deep Scripture Study Suite (All ${m.scriptureBooksStudyCount} Books, Guided Lectio Divina, ${m.biblicalLexiconCount} Hebrew/Greek Lexicon & ${m.biblicalCovenantsCount} Covenants) + ${m.scripturesPassagesCount} Scriptures, ${m.prayersCount} Prayers & ${m.novenasCount} Novenas, Intercessors Guide (${m.intercessorPetitionsCount} petitions), $liveChronoSaints Timeline Saints, Angels Sanctuary (${m.angelChoirsCount} Choirs, ${m.namedAngelsCount} Named, ${m.unnamedAngelsCount} Unnamed & ${m.angelArtworksCount} Gallery Works), Complete 4-Part Catholic Catechism (${m.fullCatechismSectionsCount} sections) & 4 Sacraments, ${m.classicalStoriesCount} Classical Stories, $apparitionsCount Apparitions & ${m.stigmataCount} Stigmata, Grand Art & Relics Museum ($liveMuseumArt works), ${m.manuscriptsCount} Manuscripts & Codices, Sacred Music (9 Live 24/7 Sacred Radio Stations + ${m.realAudioRecordingsCatalogCount} Real Human Choirs & Symphony Orchestras + 4-Track ${m.playableInstrumentsCount}-Instrument MIDI Sequencer & .MID Exporter + $musicTracksCount tracks, $hymnsCount hymns & ${m.midiWorksCount} MIDIs), Majestic Earth & Herbal Medicine (${m.earthStewardshipTopicsCount} topics), Home How-To (${m.familyHowToGuidesCount} guides + ${m.familyHowToHandbooksCount} handbooks), Daily News, Ebook Viewer, Glossary ($glossaryCount terms), $mapsCount Maps & Community Board.\n• JOURNAL (Cozy Library Scriptorium / Sunshine Gratitude Diary in Kids Mode): Save Lectio Divina reflections, AI chats, download Community prayers & post entries!\n• STUDIO (Top-right icon): Whole-App Cartoony Kids Mode, Regional Spanish Accents, 9 Removable Liaisons, Switchable Sign Language Avatar, 11 Visual Themes, Official Web App Link (sacred-light.ai.studio), Reminders, Auto-Update, Privacy Policy & Replay Tutorial."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }

    FeatureHighlightCard(
        icon = Icons.Rounded.AutoAwesome,
        title = if (isEs) "NUEVO v37.0: Guías Flotantes (María/Sara y Charlie/Mike), 54+ Avatares IA Offline y 9 Amigos del Jardín" else "NEW v37.0: Floating Guides (Mary/Sarah & Charlie/Mike), 54+ Offline AI Personas & 9 Kids Friends",
        body = if (isEs) {
            "Toca a tu Ángel Guía flotante (María o Sara en el Santuario; Querubines Charlie o Mike en Modo Infantil) para escuchar recorridos guiados de cada pantalla, cambiar de guía o fijarlo. Conversa 100% sin internet con 54+ Santos, 30 Guías de Sección y 9 Amigos Infantiles incluyendo a Priscilly Lilly, Rosita el Ajolote Rosa, Leo y Maya en sillas de ruedas llenas de alegría."
        } else {
            "Tap your Floating Tutorial Guide (Guardian Angels Mary or Sarah in the Sanctuary; Cherubims Charlie or Mike in Kids Mode) for spoken tours of every screen, quick switching, or pinning. Chat 100% offline with 54+ Saints, 30 Section Liaisons & 9 Kids Garden Friends including Priscilly Lilly, Rosita the Pink Axolotl, Leo & Maya in joyful decorated wheelchairs!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.VideogameAsset,
        title = if (isEs) "NUEVO v37.0: 115+ Videojuegos de Fe, Montaña Rusa, Go-Karts, Animación Cuadro por Cuadro y Control Parental" else "NEW v37.0: 115+ Faith Games Archive, Roller Coaster, Go-Karts, Animation Studio & Parental Controls",
        body = if (isEs) {
            "Explora 115+ Videojuegos de Fe con San Carlo Acutis en Tesoro (oculto automáticamente en Modo Infantil). Los niños disfrutan la Montaña Rusa Sagrada (4 pistas), Campeonato de Go-Karts (6 paletas + récords = 33+ juegos infantiles) y el Estudio de Animación Cuadro por Cuadro con papel cebolla y exportación PNG. En la nueva 6ª Pestaña de Ajustes, configura PIN Parental de 4 dígitos, límite diario, Horario Nocturno y revisa la Bóveda 100% Offline."
        } else {
            "Explore 115+ curated Faith Video Games with St. Carlo Acutis in Treasury (strictly hidden in Kids Mode!). Kids get a 60fps Theme Park Roller Coaster (4 sacred tracks), Top-Down Go-Kart Championship (6 palettes + leaderboard = 33+ kids games), and a Frame-by-Frame Animation Studio with onion skinning & PNG export. Visit the new 6th Settings tab for 4-digit Parental PIN, daily limits, Bedtime Quiet Hours & Offline Vault status!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Translate,
        title = if (isEs) "NUEVO v36.0: Oraciones en Idioma Original, 6 Consagraciones en Latín, 36 Amuletos y Escuela K–6 con PDFs" else "NEW v36.0: Original-Language Prayers, 6 Latin Consecrations, 36 Sacred Amulets & K–6 PDF Workbooks",
        body = if (isEs) {
            "Activa «Idioma Original» en TODAS las Oraciones, Rosarios, Coronillas, Misterios, Novenas y Consagraciones (Griego Koiné, Arameo, Hebreo RTL, Náhuatl, Polaco, Francés, Italiano, Castellano, Portugués, Irlandés Antiguo y Latín) con transliteración, pronunciación y audio TTS. Explora 36 Amuletos Sagrados en el Gran Museo y descarga gratis en 1 toque la Guía de Padres, Cuaderno Escolar y 8 Diagramas Visuales K–6 en PDF sin conexión."
        } else {
            "Toggle “Original Language” across EVERY Prayer, Rosary/Chaplet bead, Mystery, Novena & Consecration (Koine Greek, Aramaic, Hebrew RTL, Nahuatl, Polish, French, Italian, Castilian, Portuguese, Old Irish & Latin) with transliteration, pronunciation & Listen Original TTS. Discover 36 Sacred Amulets & Medals in the Grand Museum and export K–6 Teacher Guides, Student Workbooks & 8 Interactive Visual Diagrams as offline PDFs!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MusicNote,
        title = if (isEs) "NUEVO v36.0: 50 Páginas de Arte, Estudio Musical Infantil (7 Instrumentos / 96 Canciones), 3 Carreras 2.5D y 42 Avatares Lip-Sync" else "NEW v36.0: 50 Coloring Pages, Kids Music Studio (7 Instruments / 96 Songs), 3 Faith Racing Games & 42 Lip-Synced Avatars",
        body = if (isEs) {
            "Pinta 50 Páginas Sagradas con 14 herramientas creativas, toca 7 instrumentos en el Estudio Musical Infantil con Voces Cantantes, grabadora Mic + Instrumento, Rack FX, 96 canciones y Secuenciador de 64 pasos, compite en 3 Juegos de Carreras 2.5D de Fe (31 juegos infantiles en total), usa los Accesos Rápidos de Portada, disfruta 42 avatares ASL/LSM con lip-sync y voces únicas, y elige exactamente qué secciones descargar offline (Sí/No + EN/ES/Ambos)."
        } else {
            "Color 50 Sacred Coloring Pages with 14 creative art tools, jam on 7 live instruments in the Kids Music Studio with Singing Character Voices, Mic + Instrument recording, FX Rack, all 96 Preset Songs & Kids 64-Step MIDI Sequencer, race in 3 smooth 2.5D Faith Racing Games (31 total kids games!), jump anywhere via Front-Page Quick-Launch Buttons, enjoy 42 articulate lip-synced ASL/LSM avatars with distinct voices, and customize your Selective Offline Sanctuary pack (Yes/No + EN/ES/Both)!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.VideogameAsset,
        title = if (isEs) "NUEVO v34.0: Pantalla Completa Universal, 2,564+ Obras, 61+ Videos Familiares, 52 Coros, Arte Infantil y 8 Arcade 60fps" else "NEW v34.0: Universal Fullscreen, 2,564+ Artworks, 61+ Family Cinema, 52 Choirs, Kids Art Studio & 8 60fps Arcade Games",
        body = if (isEs) {
            "Rota libremente en vertical u horizontal y abre Pantalla Completa en Videos, Coros, Letras, Tablaturas, Secuenciador, Cantos, Arcade y el NUEVO Estudio de Arte Infantil Offline (6 pinceles, 18 colores, 6 plantillas, 16 stickers, PNG y compartir). Explora 2,564+ obras del Gran Museo (1,413+ Cleveland CC0 + buscador en vivo), 61+ videos de Cine Familiar sin anuncios, 52 coros reales, 66 cuentos infantiles, 28 cantos y 8 juegos Arcade de Fe a 60fps con cruceta táctil o 1–4 controles Bluetooth/USB—más un portal de juegos itch.io estrictamente moderado (sin contenido 18+, violencia, diablos/demonios/infierno ni GameJolt)."
        } else {
            "Rotate freely between Portrait & Landscape and open Universal Fullscreen on Videos, Choirs, Lyrics, 6-String Tabs, Sequencer, Sing-Alongs, Arcade & the NEW Offline Fullscreen Kids Art Studio (6 brushes, 18 colors, 6 coloring templates, 16 stickers, PNG export & share). Explore 2,564+ Grand Museum artworks (1,413+ Cleveland CC0 + live search), 61+ Ad-Free Family Cinema videos, 52 real choirs, 66 kids stories, 28 sing-alongs & 8 built-in 60fps Faith Arcade Games with Touch D-Pad/ABXY or 1–4 Bluetooth/USB Gamepads—plus a strictly moderated itch.io family portal (no 18+, violence, devils/demons/hell, profanity or GameJolt)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.CloudDone,
        title = if (isEs) "Tablón de Bondad en Tiempo Real (Web + Android), Descargador Offline 1 Toque y Folleto QR" else "Real-Time Kindness Community Board (Web + Android), 1-Tap Offline Downloader & Printable QR Flyer",
        body = if (isEs) {
            "Comparte Arte Infantil, Oraciones, Poemas y Testimonios entre Web y Android con 10 Stickers de Ánimo Bilingües y Motor Anti-Acoso (1 Tes 5:11). En Ajustes de Estudio, descarga los 52 coros offline en 1 toque o imprime/guarda como PDF un Folleto Promocional Bilingüe 8.5×11 con códigos QR generados 100% sin conexión."
        } else {
            "Share Kids Artwork, Prayers, Poems & Testimonies across Web + Android with 10 Bilingual Positive Cheer Stickers and our Anti-Bullying Kindness Engine (1 Thess 5:11). Inside Studio Settings, tap once to cache all 52 real choirs offline or print/save a Bilingual 8.5×11 Promo Flyer with 100% offline-generated scannable QR codes!"
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Favorite,
        title = if (isEs) "Estudio de Oración Única IA, Chats al Diario, Comunidad ↔ Diario y ${m.familyHowToHandbooksCount} Manuales del Hogar" else "AI One-of-a-Kind Prayer Studio, Save AI Chats, Community ↔ Journal & ${m.familyHowToHandbooksCount} Home Handbooks",
        body = if (isEs) {
            "Personaliza oraciones irrepetibles en Conversar según tu circunstancia, situación y petición (basadas en la Escritura, historias de Santos y Nombres de Dios desde El Elyon). Guarda cualquier chat IA o cualquier oración de la Comunidad directo a tu Diario, publica desde tu Diario a la Comunidad, y descarga ${m.familyHowToHandbooksCount} manuales gratuitos del Hogar para leer sin conexión."
        } else {
            "Craft one-of-a-kind prayers inside Converse tailored to your circumstance, situation & petition (grounded in Scripture, Saints' stories & Names of God starting with El Elyon). Save any AI chat or Community prayer straight to your Journal, post directly from Journal to Community, and download ${m.familyHowToHandbooksCount} free self-sufficiency handbooks right inside the Home How-To Workshop."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MusicNote,
        title = if (isEs) "Coros y Orquestas Sinfónicas Reales + Secuenciador MIDI de 4 Pistas (${m.playableInstrumentsCount} Instrumentos y .MID)" else "Real Choirs & Symphony Orchestras + 4-Track MIDI Sequencer (${m.playableInstrumentsCount} Instruments & .MID Export)",
        body = if (isEs) {
            "Escucha al instante ${m.realAudioRecordingsCatalogCount} grabaciones reales con coros humanos y orquestas sinfónicas o descarga el Paquete Offline de 8 obras con 1 toque. En el Estudio Creador, compone arreglos completos en el Secuenciador MIDI de 4 Pistas (Melodía, Armonía, Bajo y Percusión) con ${m.playableInstrumentsCount} instrumentos orquestales, Auto-Orquestación, 5 plantillas, exportación a archivo .MID y música compartida en el Tablón Comunitario."
        } else {
            "Stream ${m.realAudioRecordingsCatalogCount} real human choir & symphony orchestra recordings instantly or grab the 1-tap 8-track Offline Choir & Symphony Pack! Inside Music Creator Studio, arrange multi-part compositions on the 4-Track MIDI Sequencer (Melody, Harmony, Bass & Rhythm) with ${m.playableInstrumentsCount} orchestral instruments, Auto-Orchestrate, 5 orchestral presets, Standard .MID export, plus 6-string guitar tabs & Community Board sharing!"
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
        title = if (isEs) "Evangelio Diario, Santuario de Ángeles con Pinturas Clásicas Reales, 9 Guías y Catecismo Completo" else "Daily Gospel, Angels Sanctuary with Matched Classical Paintings, 9 Liaisons & Complete Catechism",
        body = if (isEs) {
            "Inicia cada mañana con el Evangelio y Reflexión del Día en portada, explora el Santuario de Ángeles (${m.angelChoirsCount} Coros, ${m.namedAngelsCount} Ángeles Conocidos, ${m.unnamedAngelsCount} Bíblicos sin Nombre y ${m.angelArtworksCount} Obras) ilustrado con pinturas reales de museo emparejadas a cada ángel (Rafael, Fra Angelico, Botticelli, Guido Reni, Murillo, Rembrandt y más + 5 óleos clásicos offline), el Catecismo Católico Completo en 4 Partes (CIC §§ 1–2865) enlazado a Bautismo, Primera Comunión, Confirmación y Matrimonio, y 9 Guías Sagrados removibles."
        } else {
            "Begin every morning with the rotating Front-Page Daily Gospel & Reflection, explore the Angels Sanctuary (${m.angelChoirsCount} Choirs, ${m.namedAngelsCount} Named Angels, ${m.unnamedAngelsCount} Unnamed Biblical Angels & ${m.angelArtworksCount} Gallery Artworks) illustrated with matched classical museum paintings for every single angel (Raphael, Fra Angelico, Botticelli, Guido Reni, Murillo, Rembrandt & more + 5 bespoke offline classical paintings), the Complete 4-Part Catholic Catechism (CCC §§ 1–2865) linked into Baptism, First Communion, Confirmation & Marriage, and 9 optional Section Liaisons!"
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
        title = if (isEs) "Voces Infantiles Reales, Acentos Mexicano/EE.UU./Castellano y Chat IA Natural" else "Authentic Little Kids & Infant Jesus Voices, Mexican/US/Castilian Spanish & Natural AI Chat",
        body = if (isEs) {
            "Los niños, niñas y el Divino Niño Jesús suenan como pequeños de verdad en Inglés y Español. En Español predomina el cálido acento Mexicano y Estadounidense (conservando Castellano selecto en santos españoles). Las citas bíblicas siempre se leen como «Capítulo X, Versículo Y» y Jesús, Madre María y San Juan Diego conversan con fluidez natural online u offline."
        } else {
            "Little boys, little girls & Infant Jesus now sound genuinely childlike in both English & Spanish! Spanish voices favor warm Mexican & American/US Spanish accents (while preserving select Castilian Spanish for classic Spanish saints). Bible references are spoken naturally as “Chapter X, Verse Y”, and Jesus, Holy Mother Mary & St. Juan Diego respond with fluid warmth online or offline."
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
        title = if (isEs) "Estudio de Voz, Acentos Mexicano/EE.UU./Castellano y Voces Infantiles" else "Voice Studio, Mexican/US/Castilian Spanish & Authentic Kids Voices",
        body = if (isEs) {
            "Personaliza las voces de Jesús, Madre María, Santos, niños, niñas y el Divino Niño Jesús en EN y ES; elige acentos Mexicano, Estadounidense o Castellano selecto en español; asigna voces del teléfono por personaje; o activa Manos Libres Bluetooth."
        } else {
            "Tune Jesus, Holy Mother Mary, Saints, little kids & Infant Jesus voice profiles in EN & ES; enjoy Mexican, US/American & select Castilian Spanish accents; assign device voices per speaker; or enable Bluetooth Hands-Free listening."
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
                val m = com.example.data.offline.SacredLightCatalogMetrics
                Text(
                    text = if (isEs) {
                        "Desde que instalas la app tienes 100% offline: ${m.offlineBiblesCount} Biblias sincronizadas (300,000+ versículos), Evangelio Diario (${m.dailyGospelReadingsCount} ciclos), 4,400+ Santos/Santoral, Santuario de Ángeles (${m.angelChoirsCount} Coros, ${m.namedAngelsCount} Conocidos, ${m.unnamedAngelsCount} Bíblicos y pinturas clásicas), Catecismo Completo en 4 Partes y 4 Sacramentos, 46+ Novenas, Rosarios y 12 Consagraciones (A-/A+), ${m.kidsPrayersCount} Oraciones y ${m.kidsSingAlongSongsCount} Cantos Infantiles con voces de niños y Divino Niño, Secuenciador MIDI de 4 Pistas y ${m.playableInstrumentsCount} Instrumentos (.MID) + Paquete Offline de Coros y Orquestas Reales, 800+ obras de Arte y Reliquias, 18 códices completos, ${m.familyHowToHandbooksCount} manuales del Hogar, ${m.glossaryTermsCount}+ Glosario, ${m.biblicalMapsCount} mapas, 30 libros clásicos, ${m.kidsBaseStoriesCount}+ cuentos, ${m.kidsFaithBooksCount} libros infantiles, 10 juegos, Homeschool K–6, Chat IA Offline, Subtítulos y Lengua de Señas (${m.signLanguageAvatarsCount} avatares)."
                    } else {
                        "Ready 100% offline right from install: ${m.offlineBiblesCount} synced Bibles (300,000+ verses), Daily Gospel (${m.dailyGospelReadingsCount} cycles), 4,400+ Saints/Santoral, Angels Sanctuary (${m.angelChoirsCount} Choirs, ${m.namedAngelsCount} Named, ${m.unnamedAngelsCount} Unnamed & classical paintings), Complete 4-Part Catechism & 4 Sacraments, 46+ Novenas, Rosaries & 12 Consecrations (A-/A+), ${m.kidsPrayersCount} Kids Prayers & ${m.kidsSingAlongSongsCount} Sing-Along Songs with little kids & Infant Jesus voices, 4-Track ${m.playableInstrumentsCount}-Instrument MIDI Sequencer (.MID) + Real Choir & Symphony Offline Pack, 800+ offline Art & Relics, 18 multi-page manuscripts, ${m.familyHowToHandbooksCount} Home Handbooks, ${m.glossaryTermsCount}+ Glossary, ${m.biblicalMapsCount} maps, 30 classic books, ${m.kidsBaseStoriesCount}+ kids stories, ${m.kidsFaithBooksCount} Kids Faith Books, 10 games, K–6 Homeschool, Offline AI Chat, Live Captions & Switchable Sign Avatar (${m.signLanguageAvatarsCount} avatars)."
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
