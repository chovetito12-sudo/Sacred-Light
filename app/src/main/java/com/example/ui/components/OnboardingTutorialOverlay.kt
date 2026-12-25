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
                "Jardín de San Juan Diego: 50+ cuentos bíblicos largos, 11 libros infantiles de fe, juegos HD-2D, Homeschool K–6 y chat infantil"
            } else {
                "St. Juan Diego's Kids Garden: 50+ long Bible stories, 11 Kids Faith Books, HD-2D games, K–6 Homeschool & kids voice chat"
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
                "Todo incluido offline: 12 Biblias completas, Cronología de 4,000+ Santos/Mártires, Museo y Manuscritos reales, Glosario, Medidas y 22 Mapas, Música, Homeschool K–6 y Diario"
            } else {
                "Everything offline: 12 Complete Bibles, 4,000+ Chronological Saints Timeline, real Art Museum & Manuscripts, Glossary, Weights & 22 Maps, Music, K–6 Homeschool & Journal"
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
    val saintsCount = OfflineSaintsCompendium.allSaints.size
    val apparitionsCount = OfflineApparitionsCompendiumData.allApparitions.size
    val prayersCount = OfflinePrayersAndRosaryData.prayers.size
    val momentsCount = OfflineLifeMomentsScriptureData.entries.size
    val completeBiblesCount = CompleteOfflineBibleRepository.editions.size
    val worldBiblesCount = OfflineWorldBiblesAndHistoryData.allWorldEditions.size
    val glossaryCount = OfflineReligiousGlossaryData.allTerms.size
    val mapsCount = OfflineBiblicalMapsData.allMaps.size
    val kidsBooksCount = OfflineKidsFaithBooksData.allBooks.size
    val musicTracksCount = SacredMusicTrack.entries.size
    val hymnsCount = OfflineSacredMusicLibraryData.publicAccessHymns.size

    Text(
        text = if (isEs) "Descubre Todo tu Santuario" else "Tour Every Sanctuary & Feature",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Forum,
        title = if (isEs) "Chat IA Buscador Bíblico, Santos y Visiones + 32 Avatares" else "AI Chat: Bible Verse Finder, Saints & Visions + 32 Avatars",
        body = if (isEs) {
            "Conversa con Jesús, Madre María y San Juan Diego online o al instante sin internet. Pregunta «¿Dónde dice la Biblia...?» para localizar citas exactas, consulta sobre cualquier Santo, Beato, Mártir o Venerable, o pregunta sobre Apariciones, Visiones y Profecías. Incluye 32 avatares y Manos Libres Bluetooth."
        } else {
            "Speak or type with Jesus, Holy Mother Mary & St. Juan Diego online or instantly offline. Ask “Where in the Bible does it say...?” to pinpoint exact verses, ask about any Saint, Blessed, Martyr, or Venerable, or explore Apparitions, Visions & Prophecies. Includes 32 avatars & Bluetooth Hands-Free."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MenuBook,
        title = if (isEs) "$completeBiblesCount Biblias Completas Offline (300k+ Versículos) y $worldBiblesCount Ediciones" else "$completeBiblesCount Complete Offline Bibles (300k+ Verses) & $worldBiblesCount Editions",
        body = if (isEs) {
            "Lee y busca todos los capítulos y versículos sin internet en BSB, Católica CPDV (73 libros), KJV, Douay-Rheims, Platense Católica (73 libros), Reina-Valera, Vulgata Latina, Griego Koiné, Arameo Peshitta y Libro de Mormón, más historia bíblica, Plan Diario con Pausa y Continuar, y 30 clásicos espirituales offline."
        } else {
            "Read & search every book, chapter & verse completely offline across BSB, Catholic CPDV (73 books), KJV, Douay-Rheims, ASV, BBE, Spanish Platense (73 books), Reina-Valera, Latin Vulgate, Koine Greek NT, Aramaic Peshitta NT & Book of Mormon, plus Daily Bible Plan with Pause/Continue & 30 offline classics."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Favorite,
        title = if (isEs) "Guía Inicial: Amor de Jesús, Dulía/Hiperdulía, «Cristiano» y «Católico»" else "Front-Page Faith Guide: Jesus' Love, Dulia/Hyperdulia, Christian & Catholic",
        body = if (isEs) {
            "Al frente de Hoy encontrarás en orden claro: (1) el mensaje de amor y respeto de Jesús hacia todos y toda la creación, (2) Adoración (solo a Dios), Dulía (santos) e Hiperdulía (María), (3) qué significa ser Cristiano y (4) el significado universal de «Católico»."
        } else {
            "Right at the front of Today in clear order: (1) Jesus' message of love and respect for everyone and all creation, (2) Adoration (Latria—God alone), Dulia (saints) & Hyperdulia (Mary), (3) What It Means to Be Christian, and (4) the universal meaning of “Catholic”."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.HistoryEdu,
        title = if (isEs) "Novenas Completas, Rosarios, 12 Consagraciones y 4,000+ Santos" else "Full Novenas, Complete Rosaries, 12 Consecrations & 4,000+ Saints",
        body = if (isEs) {
            "Reza 46+ Novenas con instrucciones paso a paso y oraciones completas, Rosarios y Coronillas completas, y una nueva sección de 12 Consagraciones detalladas (María, Sagrado Corazón, San José, Familia y más), junto a 4,000+ santos cronológicos, $apparitionsCount apariciones y 17 estigmas."
        } else {
            "Pray 46+ complete 9-day Novenas with full daily instructions & prayers, complete Rosaries & 8 additional Chaplets, and 12 step-by-step Consecrations (Mary, Sacred Heart, St. Joseph, Family & more)—plus 4,000+ chronological saints, $apparitionsCount apparitions & 17 stigmata."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.MusicNote,
        title = if (isEs) "Santuario MIDI (30 Obras), Tablaturas en Himnos y Estudio de Tablatura" else "Offline MIDI Sanctuary (30 Works), Hymn Tabs & Universal Tablature Studio",
        body = if (isEs) {
            "Disfruta $musicTracksCount pistas sagradas, $hymnsCount himnos con tablatura de guitarra/piano integrada, 30 obras católicas/cristianas en sintetizador MIDI (órgano, arpa, guitarra, piano, cuerdas y campanas) y un Estudio de Tablatura con transpositor para canciones fuera de la app—100% offline."
        } else {
            "Enjoy $musicTracksCount soundtracks, $hymnsCount hymns with built-in guitar/piano tablature, 30 known & hidden-gem Catholic/Christian MIDI works on 6 offline synth instruments, and a Universal Tablature Studio with chord transposer & custom song composer—100% offline."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Museum,
        title = if (isEs) "Galerías Devocionales (María, Jesús, Padre, Espíritu, Tierra y Santos)" else "Devotional Art Galleries (Mary, Jesus, Father, Holy Spirit, Earth & Saints)",
        body = if (isEs) {
            "Explora 54+ pinturas, iconos y dibujos conocidos y menos conocidos organizados por Madre María, Jesús, Dios Padre, Espíritu Santo, Tierra/Creación y Santos con miniaturas y pantalla completa sin recortes (zoom 1x–5x), además del Museo de Arte y 18 códices antiguos offline."
        } else {
            "Browse 54+ known & lesser-known paintings, icons & drawings organized by Holy Mother Mary, Jesus, Our Father, Holy Spirit, Earth & Creation, and the Saints with thumbnails & uncropped fullscreen zoom (1x–5x), plus the Art Museum & 18 ancient codices offline."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Forum,
        title = if (isEs) "Tablón, Encuestas de Sugerencias y Chat Comunitario (Auto-Moderado)" else "Auto-Moderated Community Board, Feature Petition Polls & Chat",
        body = if (isEs) {
            "En Tesoro → Comunidad publica peticiones de oración, testimonios o preguntas bíblicas, entra al tema permanente de Sugerencias y Peticiones (donde cada idea de función tiene su propia encuesta en vivo para votar), únete a salas de fe o chatea 1 a 1 (con Google Sign-In). Un filtro automático previo bloquea contenido sexual, grosero o inapropiado antes de subir."
        } else {
            "In Treasury → Community share prayer intentions & faith topics, visit the permanent pinned Feedback & Feature Petitions topic (where every user suggestion gets its own live community poll!), join fellowship rooms, or send 1-on-1 direct messages (Google Sign-In required). Pre-upload auto-moderation blocks explicit, profane, or inappropriate content."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Eco,
        title = if (isEs) "Tierra, Ciencia, Energía, Fauna, Espacio y Noticias Diarias" else "Earth Care, Science, Clean Energy, Wildlife, Space & Daily News",
        body = if (isEs) {
            "Explora organizaciones ambientales, medicina natural, energías limpias, especies en peligro y el espacio con sentido espiritual, más Noticias Diarias de Tierra y Fe (con vista previa en Hoy, caché offline, favoritos guardados e historial)."
        } else {
            "Explore conservation groups, natural medicine, clean energy, endangered species & spiritual space stewardship, plus Daily Earth & Multi-Faith News (with front-page Today preview, offline cache, saved favorites & History)."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.Map,
        title = if (isEs) "Glosario ($glossaryCount+), Medidas Bíblicas, $mapsCount Mapas y Recursos" else "Glossary ($glossaryCount+), Biblical Measures, $mapsCount Maps & Archives",
        body = if (isEs) {
            "Consulta más de $glossaryCount términos A–Z, convierte Pesos y Medidas Bíblicas, explora $mapsCount mapas históricos offline y accede a enlaces verificados con miniaturas de Gutenberg.org y Archive.org."
        } else {
            "Explore $glossaryCount+ A–Z religious terms, convert Biblical Weights & Measures, zoom into $mapsCount historical maps offline, and browse curated religious resources with thumbnails from Gutenberg.org & Archive.org."
        }
    )

    FeatureHighlightCard(
        icon = Icons.Rounded.VideogameAsset,
        title = if (isEs) "Jardín Infantil: Oraciones, Cantos con Pelota Saltarina y 8 Juegos Multi-Estilo" else "Kids Garden: Kids Prayers, Bouncing-Ball Sing-Along & 8 Multi-Style Games",
        body = if (isEs) {
            "Incluye 15 oraciones infantiles guiadas, 22 cantos e himnos con pelota saltarina y tablatura, 50+ cuentos bíblicos, $kidsBooksCount libros de fe, Homeschool K–6 y 8 aventuras de 8 niveles (64 niveles) en estilos Anime, Caricatura y Realista con rotación de pantalla, NPCs, 6 héroes, controles ajustables y SFX."
        } else {
            "Features 15 step-by-step Kids Prayers, 22 Kids Sing-Along Songs with animated bouncing ball & tabs, 50+ Bible stories, $kidsBooksCount Faith Books, K–6 Homeschool & 8 epic 8-level games (64 levels!) in Anime, Cartoony & Realistic styles with screen rotation, story NPCs, 6 playable heroes, custom hand controls & SFX."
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
            "Cambia entre Inglés y Español al instante, elige tu Biblia preferida y selecciona tu perspectiva (Universal, Católica y Mariana, Ortodoxa, Evangelio, Histórica, Familia y Tierra, Etíope 81 Libros, o Iglesia de Jesucristo SUD / Libro de Mormón)."
        } else {
            "Switch English/Español instantly, choose your Bible translation, and set your interpretation perspective (Universal, Catholic & Marian, Orthodox, Gospel, Historical, Family & Earth Care, Ethiopian 81-Book, or Church of Jesus Christ LDS & Book of Mormon)."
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
        title = if (isEs) "Modo Solo Niños, Subtítulos (CC) y Avatar de Señas" else "Kids-Only Mode, Live Subtitles & Sign Language Avatar",
        body = if (isEs) {
            "Activa el Modo Solo Niños para enfocar la app en el Jardín Infantil y Homeschool, y activa Subtítulos en Vivo (CC) más el Avatar de Lengua de Señas sincronizado palabra por palabra (con Zoom Manos)."
        } else {
            "Toggle Kids-Only Mode for a focused Kids Garden & Homeschool sanctuary, and enable Live Subtitles (CC) plus the word-synced Sign Language Avatar (tap anytime for Hands Close-Up zoom)."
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
                        "Desde que instalas la app tienes 100% offline: ${CompleteOfflineBibleRepository.editions.size} Biblias completas (300,000+ versículos), 4,000+ Santos/Mártires/Beatos/Venerables, 46+ Novenas completas, Rosarios y 12 Consagraciones, 15 Oraciones y 22 Cantos Infantiles con pelota saltarina y tablatura, 30 obras MIDI y Estudio de Tablatura, Galerías Devocionales (María, Jesús, Padre, Espíritu, Tierra y Santos), 18 códices, Glosario, Pesos/Medidas, ${OfflineBiblicalMapsData.allMaps.size} mapas, 30 libros clásicos, 50+ cuentos, ${OfflineKidsFaithBooksData.allBooks.size} libros infantiles, 8 juegos multi-estilo (64 niveles Anime/Caricatura/Realista), Homeschool K–6, Chat IA Offline, Subtítulos y Lengua de Señas."
                    } else {
                        "Ready 100% offline right from install: ${CompleteOfflineBibleRepository.editions.size} complete Bibles (300,000+ verses), 4,000+ Chronological Saints/Martyrs/Blessed/Venerables, 46+ full Novenas, Complete Rosaries & 12 Consecrations, 15 Kids Prayers & 22 Bouncing-Ball Sing-Along Songs with tabs, 30 MIDI works & Universal Tablature Studio, Devotional Art Galleries (Mary, Jesus, Father, Holy Spirit, Earth & Saints), 18 codices, A–Z Glossary, Biblical Weights & Measures, ${OfflineBiblicalMapsData.allMaps.size} historical maps, 30 classic books, 50+ kids stories, ${OfflineKidsFaithBooksData.allBooks.size} Kids Faith Books, 8 multi-style games (64 Anime/Cartoony/Realistic levels), K–6 Homeschool, Offline AI Chat, Subtitles & Sign Avatar."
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
