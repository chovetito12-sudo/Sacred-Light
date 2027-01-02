package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SignLanguage
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.rounded.DashboardCustomize
import androidx.compose.material.icons.rounded.NewReleases
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.example.BuildConfig
import com.example.data.model.AppFeatureModule
import com.example.data.model.AppGuiLayout
import com.example.data.model.AppLanguage
import com.example.data.model.AppThemeStyle
import com.example.data.model.BibleTranslation
import com.example.data.model.FeatureCustomizationPreset
import com.example.data.model.InterpretationLens
import com.example.data.model.JesusVoicePreset
import com.example.data.model.MaryVoicePreset
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.UserAgeGroup
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineSpanishTraditionData
import com.example.media.InstalledTtsVoice
import com.example.media.VoiceProfile
import com.example.notifications.DailyReminderReceiver
import com.example.notifications.DailyReminderScheduler
import com.example.util.AppUpdateAndSupportHelper

private val studioReminderTimes = listOf(
    7 to 0,
    8 to 0,
    12 to 0,
    18 to 0,
    20 to 30
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioPreferencesSheet(
    prefs: UserPreferencesState,
    speakingId: String?,
    onDismiss: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectTranslation: (BibleTranslation) -> Unit,
    onSelectInterpretation: (InterpretationLens) -> Unit,
    onSelectJesusVoice: (JesusVoicePreset) -> Unit,
    onSelectMaryVoice: (MaryVoicePreset) -> Unit,
    onToggleSubtitles: (Boolean) -> Unit,
    onToggleSignLanguage: (Boolean) -> Unit,
    onSelectSignLanguageAvatar: (String) -> Unit = {},
    onToggleAutoSpeak: (Boolean) -> Unit,
    onToggleContinuousListening: (Boolean) -> Unit,
    onToggleKidsMode: (Boolean) -> Unit,
    onToggleKidsOnlyMode: (Boolean) -> Unit,
    onSelectAgeGroup: (UserAgeGroup) -> Unit,
    onSetDailyReminder: (enabled: Boolean, hour: Int, minute: Int) -> Unit,
    availableDeviceVoices: List<InstalledTtsVoice> = emptyList(),
    onSetCustomVoiceOverride: (characterKey: String, language: AppLanguage, voiceId: String?) -> Unit = { _, _, _ -> },
    isOnline: Boolean = false,
    onToggleAutoCheckUpdates: (Boolean) -> Unit = {},
    onToggleAutoUpdate: (Boolean) -> Unit = {},
    onOpenWhatsNew: () -> Unit = {},
    onSelectThemeStyle: (AppThemeStyle) -> Unit = {},
    onSelectGuiLayout: (AppGuiLayout) -> Unit = {},
    onToggleFeatureModule: (featureId: String, enabled: Boolean) -> Unit = { _, _ -> },
    onApplyCustomizationPreset: (FeatureCustomizationPreset) -> Unit = {},
    onToggleShowSectionLiaisons: (Boolean) -> Unit = {},
    onToggleLiaison: (liaisonId: String, enabled: Boolean) -> Unit = { _, _ -> },
    onReplayTutorial: () -> Unit,
    onPreviewVoice: (id: String, text: String, profile: VoiceProfile, language: AppLanguage) -> Unit,
    asBottomSheet: Boolean = true
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val isEs = prefs.language == AppLanguage.SPANISH
    val translationsForLang = remember(prefs.language) {
        BibleTranslation.forLanguage(prefs.language)
    }
    val saintsForLang = remember(prefs.language) {
        OfflineSpanishTraditionData.saintsFor(prefs.language)
    }
    var showAllSaintVoices by remember { mutableStateOf(false) }
    var showIndividualLiaisonToggles by remember { mutableStateOf(false) }
    var reminderStatusNote by remember { mutableStateOf<String?>(null) }
    var showPrivacyPolicy by remember { mutableStateOf(false) }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onSetDailyReminder(true, prefs.dailyReminderHour, prefs.dailyReminderMinute)
            reminderStatusNote = if (isEs) {
                "Recordatorio diario activado."
            } else {
                "Daily prayer reminder enabled."
            }
        } else {
            onSetDailyReminder(false, prefs.dailyReminderHour, prefs.dailyReminderMinute)
            reminderStatusNote = if (isEs) {
                "Permite notificaciones en Android para recibir recordatorios diarios."
            } else {
                "Allow notifications in Android settings to receive daily reminders."
            }
        }
    }

    val renderBody: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = if (isEs) "Estudio de Idioma, Biblia, Voces y Control Parental" else "Settings, Bible, Voices & Parental Studio",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            // v37.0 Floating Guides (Mary/Sarah/Charlie/Mike), 30 Section Liaisons, Parental Controls PIN/Limits & 100% Offline Vault Status
            ParentalControlsAndOfflineVaultPanel(
                prefs = prefs,
                isOnline = isOnline,
                speakingId = speakingId,
                onToggleKidsOnlyMode = onToggleKidsOnlyMode,
                onPreviewVoice = onPreviewVoice
            )

            HorizontalDivider()

            // 1. LANGUAGE SELECTOR
            StudioSectionHeader(
                icon = Icons.Rounded.Language,
                title = if (isEs) "Idioma de la App y Audio" else "App & Audio Language"
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppLanguage.entries.forEach { lang ->
                    val selected = prefs.language == lang
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectLanguage(lang) },
                        label = {
                            Text(
                                text = lang.nativeLabel,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("studio_lang_${lang.code}")
                    )
                }
            }

            HorizontalDivider()

            // 1B. THEMES, GUI LAYOUT & FEATURE CUSTOMIZER
            var showIndividualFeatureToggles by remember { mutableStateOf(false) }
            StudioSectionHeader(
                icon = Icons.Rounded.Palette,
                title = if (isEs) "Temas Visuales (${AppThemeStyle.entries.size})" else "Visual Themes (${AppThemeStyle.entries.size})"
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(AppThemeStyle.entries) { style ->
                    val selected = prefs.themeStyle == style
                    Surface(
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .width(164.dp)
                            .clickable { onSelectThemeStyle(style) }
                            .testTag("studio_theme_${style.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(style.primaryPreviewHex))
                                )
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(style.surfacePreviewHex))
                                )
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(style.accentPreviewHex))
                                )
                            }
                            Text(
                                text = if (isEs) style.labelEs else style.labelEn,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                            Text(
                                text = if (isEs) style.subtitleEs else style.subtitleEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
            }

            StudioSectionHeader(
                icon = Icons.Rounded.DashboardCustomize,
                title = if (isEs) "Estilo de Interfaz (GUI) y Presets" else "GUI Layout & Experience Style"
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppGuiLayout.entries.forEach { layout ->
                    val selected = prefs.guiLayout == layout
                    Surface(
                        color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            width = if (selected) 1.6.dp else 1.dp,
                            color = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectGuiLayout(layout) }
                            .testTag("studio_gui_${layout.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = if (isEs) layout.labelEs else layout.labelEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) layout.descEs else layout.descEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Quick 1-Tap Feature Presets + Individual Feature Hide/Show Switchboard
            StudioSectionHeader(
                icon = Icons.Rounded.Tune,
                title = if (isEs) "Personalizar Funciones (Ocultar o Mostrar)" else "Customize Features (Remove What You Don't Need)"
            )
            Text(
                text = if (isEs) {
                    "Elige un perfil rápido o desactiva cualquier sección que no necesites para simplificar la app a tu gusto."
                } else {
                    "Pick a 1-tap preset or turn off any tab or section you don't need—making the app as simple or full-featured as you want."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(FeatureCustomizationPreset.entries) { preset ->
                    val active = prefs.disabledFeatures == preset.disabledFeatureIds
                    FilterChip(
                        selected = active,
                        onClick = { onApplyCustomizationPreset(preset) },
                        label = {
                            Text(
                                text = if (isEs) preset.labelEs else preset.labelEn,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.testTag("studio_preset_${preset.name.lowercase()}")
                    )
                }
            }

            OutlinedButton(
                onClick = { showIndividualFeatureToggles = !showIndividualFeatureToggles },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("studio_toggle_feature_list")
            ) {
                val activeCount = AppFeatureModule.entries.count { prefs.isFeatureEnabled(it) }
                Text(
                    text = if (showIndividualFeatureToggles) {
                        if (isEs) "Ocultar lista de funciones ($activeCount/${AppFeatureModule.entries.size} activas)"
                        else "Hide Feature Switches ($activeCount/${AppFeatureModule.entries.size} Active)"
                    } else {
                        if (isEs) "Activar / Quitar funciones individuales ($activeCount/${AppFeatureModule.entries.size} activas)"
                        else "Choose Individual Features to Keep or Hide ($activeCount/${AppFeatureModule.entries.size} Active)"
                    }
                )
            }

            if (showIndividualFeatureToggles) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    AppFeatureModule.entries.forEach { module ->
                        val enabled = prefs.isFeatureEnabled(module)
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                    Text(
                                        text = if (isEs) module.labelEs else module.labelEn,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = if (isEs) module.descEs else module.descEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = enabled,
                                    onCheckedChange = { onToggleFeatureModule(module.id, it) },
                                    modifier = Modifier.testTag("studio_feature_switch_${module.id}")
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider()

            // SACRED SECTION LIAISONS (MASTER REMOVE / INDIVIDUAL SWITCHBOARD + VOICE PREVIEW)
            StudioSectionHeader(
                icon = Icons.Rounded.AutoAwesome,
                title = if (isEs) "Guías Sagrados de Sección (Liaisons)" else "Sacred Section Liaisons (Keep or Remove)"
            )
            Text(
                text = if (isEs) {
                    "Activa o quita los Guías con avatar, voz y ambiente propio en Catecismo (Guadalupe), Escuela K–6 (Sta. Teresita), Hogar (Sta. Brígida), Biblioteca (Sta. Odilia y Sta. Clara), Tierra (San José Benito Labre), Museo (Sta. María Magdalena) y Jardín Infantil (Divino Niño)."
                } else {
                    "Show or remove section Liaisons with portraits, EN/ES voices & matching themes in Catechism (Our Lady of Guadalupe), Homeschool (St. Thérèse), Home (St. Bridget of Sweden), Library (St. Odilia & St. Clare), Earth (St. Benedict Joseph Labre), Art Museum (St. Mary Magdalene), and Kids Garden (Infant Jesus)."
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Text(
                            text = if (isEs) "Mostrar Guías Sagrados en Secciones" else "Show Sacred Section Liaisons",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (prefs.showSectionLiaisons) {
                                if (isEs) "Activos — apaga para quitarlos de todas las secciones"
                                else "Enabled — turn off to remove all Liaisons across the app"
                            } else {
                                if (isEs) "Quitados — las secciones se muestran sin tarjetas de Guías"
                                else "Removed — all sections render cleanly without Liaison banners"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = prefs.showSectionLiaisons,
                        onCheckedChange = onToggleShowSectionLiaisons,
                        modifier = Modifier.testTag("studio_master_liaisons_switch")
                    )
                }
            }

            if (prefs.showSectionLiaisons) {
                OutlinedButton(
                    onClick = { showIndividualLiaisonToggles = !showIndividualLiaisonToggles },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("studio_toggle_individual_liaisons")
                ) {
                    val activeLiaisons = SacredLiaisonId.entries.count { prefs.isLiaisonEnabled(it.id) }
                    Text(
                        text = if (showIndividualLiaisonToggles) {
                            if (isEs) "Ocultar lista de Guías ($activeLiaisons/${SacredLiaisonId.entries.size} activos)"
                            else "Hide Individual Liaisons ($activeLiaisons/${SacredLiaisonId.entries.size} Active)"
                        } else {
                            if (isEs) "Elegir o quitar Guías individuales + Escuchar voces ($activeLiaisons/${SacredLiaisonId.entries.size})"
                            else "Keep or Remove Individual Liaisons + Preview Voices ($activeLiaisons/${SacredLiaisonId.entries.size})"
                        }
                    )
                }

                if (showIndividualLiaisonToggles) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SacredLiaisonId.entries.forEach { liaison ->
                            val enabled = prefs.isLiaisonEnabled(liaison.id)
                            val previewId = "studio_preview_${liaison.id}"
                            val isPlaying = speakingId == previewId
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    IconButton(
                                        onClick = {
                                            onPreviewVoice(
                                                previewId,
                                                if (isEs) liaison.greetingEs else liaison.greetingEn,
                                                liaison.toVoiceProfile(isEs),
                                                prefs.language
                                            )
                                        },
                                        modifier = Modifier.testTag("studio_liaison_preview_${liaison.id}")
                                    ) {
                                        Icon(
                                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = if (isEs) "Escuchar voz de ${liaison.nameEs}" else "Preview ${liaison.nameEn} voice",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isEs) liaison.nameEs else liaison.nameEn,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = if (isEs) liaison.sectionEs else liaison.sectionEn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Switch(
                                        checked = enabled,
                                        onCheckedChange = { onToggleLiaison(liaison.id, it) },
                                        modifier = Modifier.testTag("studio_liaison_switch_${liaison.id}")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            HorizontalDivider()

            // 2. BIBLE TRANSLATION SELECTOR
            StudioSectionHeader(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                title = if (isEs) {
                    "Versión de la Biblia (${translationsForLang.size} en Español)"
                } else {
                    "Bible Translation (${translationsForLang.size} English Versions)"
                }
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                translationsForLang.forEach { translation ->
                    val selected = prefs.activeTranslation == translation
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        },
                        border = BorderStroke(
                            width = if (selected) 1.5.dp else 1.dp,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectTranslation(translation) }
                            .testTag("studio_translation_${translation.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = translation.shortCode,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = translation.displayName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isEs) translation.styleDescriptionEs else translation.styleDescriptionEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider()

            // 3. INTERPRETATION LENS
            StudioSectionHeader(
                icon = Icons.Rounded.AutoAwesome,
                title = if (isEs) "Perspectiva e Interpretación Bíblica" else "Scripture Interpretation Lens"
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(InterpretationLens.entries) { lens ->
                    FilterChip(
                        selected = prefs.interpretationLens == lens,
                        onClick = { onSelectInterpretation(lens) },
                        label = { Text(if (isEs) lens.labelEs else lens.labelEn) },
                        modifier = Modifier.testTag("studio_lens_${lens.name.lowercase()}")
                    )
                }
            }
            Text(
                text = if (isEs) prefs.interpretationLens.descriptionEs else prefs.interpretationLens.descriptionEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider()

            // 4. VOICE STUDIO — JESUS, HOLY MOTHER MARY, AND ALL 8 SAINTS
            StudioSectionHeader(
                icon = Icons.Rounded.RecordVoiceOver,
                title = if (isEs) "Estudio de Voces (Jesús, Madre María y Santos)" else "Voice Studio (Jesus, Mother Mary & Saints)"
            )

            // Jesus voice selector + preview
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.WbSunny, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
                    Text(
                        text = if (isEs) "Voz de Jesús" else "Jesus's Voice",
                        style = MaterialTheme.typography.titleSmall
                    )
                }
                val jesusPreviewId = "preview_jesus"
                val isPlayingJesus = speakingId == jesusPreviewId
                FilledTonalButton(
                    onClick = {
                        val sample = if (isEs) {
                            "La paz sea contigo y con tu hogar. Siéntate conmigo y hablemos con confianza."
                        } else {
                            "Peace be with you and your home. Sit with me and let us speak with open hearts."
                        }
                        onPreviewVoice(jesusPreviewId, sample, VoiceProfile.Jesus(prefs.jesusVoice), prefs.language)
                    },
                    modifier = Modifier.testTag("preview_jesus_voice_button")
                ) {
                    Icon(
                        imageVector = if (isPlayingJesus) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isPlayingJesus) (if (isEs) "Detener" else "Stop") else (if (isEs) "Probar" else "Preview"))
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(JesusVoicePreset.entries) { preset ->
                    FilterChip(
                        selected = prefs.jesusVoice == preset,
                        onClick = {
                            onSetCustomVoiceOverride("jesus", prefs.language, null)
                            onSelectJesusVoice(preset)
                            val sample = if (isEs) {
                                "La paz sea contigo. Esta es mi voz de ${preset.labelEs}."
                            } else {
                                "Peace be with you. This is my ${preset.labelEn} voice."
                            }
                            onPreviewVoice(
                                "preview_jesus_${preset.name}",
                                sample,
                                VoiceProfile.Jesus(preset),
                                prefs.language
                            )
                        },
                        label = { Text(if (isEs) preset.labelEs else preset.labelEn) },
                        modifier = Modifier.testTag("jesus_voice_${preset.name.lowercase()}")
                    )
                }
            }

            // Mary voice selector + preview
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.Spa, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                    Text(
                        text = if (isEs) "Voz de Madre María" else "Holy Mother Mary's Voice",
                        style = MaterialTheme.typography.titleSmall
                    )
                }
                val maryPreviewId = "preview_mary"
                val isPlayingMary = speakingId == maryPreviewId
                FilledTonalButton(
                    onClick = {
                        val sample = if (isEs) {
                            "No se turbe tu corazón. ¿No estoy yo aquí, que soy tu Madre? Que el amor y la calma llenen tu hogar."
                        } else {
                            "Do not let your heart be troubled. Am I not here, who am your Mother? May gentle peace fill your home."
                        }
                        onPreviewVoice(maryPreviewId, sample, VoiceProfile.Mary(prefs.maryVoice), prefs.language)
                    },
                    modifier = Modifier.testTag("preview_mary_voice_button")
                ) {
                    Icon(
                        imageVector = if (isPlayingMary) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (isPlayingMary) (if (isEs) "Detener" else "Stop") else (if (isEs) "Probar" else "Preview"))
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(MaryVoicePreset.entries) { preset ->
                    FilterChip(
                        selected = prefs.maryVoice == preset,
                        onClick = {
                            onSetCustomVoiceOverride("mary", prefs.language, null)
                            onSelectMaryVoice(preset)
                            val sample = if (isEs) {
                                "No se turbe tu corazón. Esta es mi voz de ${preset.labelEs}."
                            } else {
                                "Do not let your heart be troubled. This is my ${preset.labelEn} voice."
                            }
                            onPreviewVoice(
                                "preview_mary_${preset.name}",
                                sample,
                                VoiceProfile.Mary(preset),
                                prefs.language
                            )
                        },
                        label = { Text(if (isEs) preset.labelEs else preset.labelEn) },
                        modifier = Modifier.testTag("mary_voice_${preset.name.lowercase()}")
                    )
                }
            }

            // Exact Installed Device Voice Picker for EN & ES (Jesus, Mother Mary, Saint Juan Diego)
            var showDeviceVoicePicker by remember { mutableStateOf(false) }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) {
                                    "Selector de Voz Exacta por Género (${prefs.language.nativeLabel})"
                                } else {
                                    "Exact Gender Voice Picker (${prefs.language.nativeLabel})"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = if (isEs) {
                                    "Asigna voces masculinas/femeninas instaladas para Jesús, Madre María y San Juan Diego"
                                } else {
                                    "Assign installed male/female Android voices for Jesus, Mother Mary & St. Juan Diego"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        FilledTonalButton(
                            onClick = { showDeviceVoicePicker = !showDeviceVoicePicker },
                            modifier = Modifier.testTag("toggle_device_voice_picker")
                        ) {
                            Text(
                                if (showDeviceVoicePicker) {
                                    if (isEs) "Cerrar" else "Hide"
                                } else {
                                    if (isEs) "Elegir" else "Choose"
                                }
                            )
                        }
                    }

                    if (showDeviceVoicePicker) {
                        val characters = listOf(
                            Triple("jesus", if (isEs) "Jesús (Voz Masculina)" else "Jesus (Male Voice)", false),
                            Triple("mary", if (isEs) "Madre María (Voz Femenina)" else "Holy Mother Mary (Female Voice)", true),
                            Triple("juan_diego", if (isEs) "San Juan Diego (Voz Masculina)" else "Saint Juan Diego (Male Voice)", false)
                        )
                        characters.forEach { (charKey, label, preferFem) ->
                            val currentOverride = prefs.voiceOverrideFor(charKey, prefs.language)
                            val matchingVoices = availableDeviceVoices.sortedByDescending { v ->
                                (v.isFemale == preferFem)
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    val previewId = "preview_override_$charKey"
                                    val isPlaying = speakingId == previewId
                                    IconButton(
                                        onClick = {
                                            val (sample, profile) = when (charKey) {
                                                "jesus" -> (if (isEs) "La paz sea contigo, amigo mío." else "Peace be with you, my dear friend.") to VoiceProfile.Jesus(prefs.jesusVoice)
                                                "mary" -> (if (isEs) "No temas, hijo mío, aquí estoy contigo." else "Do not be afraid, my child, I am right here with you.") to VoiceProfile.Mary(prefs.maryVoice)
                                                else -> (if (isEs) "¡Hola amiguitos! Soy San Juan Diego, bienvenidos al jardín." else "Hola little friends! I am Saint Juan Diego, welcome to our garden.") to VoiceProfile.Saint(SaintVoiceCatalog.forSaint("saint_juan_diego"), if (isEs) "San Juan Diego" else "Saint Juan Diego")
                                            }
                                            onPreviewVoice(previewId, sample, profile, prefs.language)
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = if (isEs) "Probar voz" else "Preview voice",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    item {
                                        FilterChip(
                                            selected = currentOverride == null,
                                            onClick = { onSetCustomVoiceOverride(charKey, prefs.language, null) },
                                            label = {
                                                Text(if (isEs) "Automática (Género)" else "Auto (Gender-Matched)")
                                            }
                                        )
                                    }
                                    items(matchingVoices.take(8)) { voice ->
                                        FilterChip(
                                            selected = currentOverride == voice.id,
                                            onClick = { onSetCustomVoiceOverride(charKey, prefs.language, voice.id) },
                                            label = {
                                                Text(if (isEs) voice.displayLabelEs else voice.displayLabelEn)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Distinct Voices for Featured Saints
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "Voces Distintas para los 8 Santos" else "Distinct Voices for All 8 Saints",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = if (isEs) {
                                    "Cada santo narra su historia con su propio timbre y ritmo"
                                } else {
                                    "Each saint speaks their story with their own vocal tone & pace"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        FilledTonalButton(
                            onClick = { showAllSaintVoices = !showAllSaintVoices },
                            modifier = Modifier.testTag("toggle_saint_voices_list")
                        ) {
                            Text(
                                if (showAllSaintVoices) {
                                    if (isEs) "Ocultar" else "Hide"
                                } else {
                                    if (isEs) "Escuchar" else "Sample"
                                }
                            )
                        }
                    }

                    if (showAllSaintVoices) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            saintsForLang.forEach { saint ->
                                val sig = SaintVoiceCatalog.forSaint(saint.id)
                                val previewId = "preview_${saint.id}"
                                val isPlaying = speakingId == previewId
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = saint.name,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = if (isEs) sig.voiceLabelEs else sig.voiceLabelEn,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                onPreviewVoice(
                                                    previewId,
                                                    saint.quote,
                                                    VoiceProfile.Saint(sig, saint.name),
                                                    prefs.language
                                                )
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = if (isPlaying) {
                                                    if (isEs) "Detener voz de ${saint.name}" else "Stop ${saint.name} voice"
                                                } else {
                                                    if (isEs) "Escuchar voz de ${saint.name}" else "Preview ${saint.name} voice"
                                                },
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            HorizontalDivider()

            // 5. INCLUSIVE ACCESSIBILITY: LIVE SUBTITLES & SIGN LANGUAGE AVATAR
            StudioSectionHeader(
                icon = Icons.Rounded.SignLanguage,
                title = if (isEs) "Accesibilidad Inclusiva" else "Inclusive Accessibility"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.ClosedCaption,
                title = if (isEs) "Subtítulos en Vivo (CC)" else "Live Synchronized Subtitles (CC)",
                subtitle = if (isEs) {
                    "Muestra el texto hablado resaltado palabra por palabra durante todo audio"
                } else {
                    "Displays live captions with active word highlighting whenever audio plays"
                },
                checked = prefs.subtitlesEnabled,
                onCheckedChange = onToggleSubtitles,
                tag = "studio_toggle_subtitles"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.SignLanguage,
                title = if (isEs) "Avatar de Lengua de Señas (LSM / ASL)" else "Sign Language Companion Avatar (ASL / LSM)",
                subtitle = if (isEs) {
                    "Se sincroniza palabra por palabra (velocidad 0.8× suave) y permite cambiar entre cualquier avatar o guía de la app"
                } else {
                    "Word-synced signing (gentle 0.8× pace for clarity) — switchable across all in-app avatars & section Liaisons"
                },
                checked = prefs.signLanguageEnabled,
                onCheckedChange = onToggleSignLanguage,
                tag = "studio_toggle_sign_language"
            )

            SignLanguageAvatarPickerStrip(
                selectedAvatarId = prefs.signLanguageAvatarId,
                isEs = isEs,
                onSelect = onSelectSignLanguageAvatar,
                darkSurface = false
            )

            PreferenceToggleRow(
                icon = Icons.AutoMirrored.Rounded.VolumeUp,
                title = if (isEs) "Leer Respuestas Automáticamente" else "Auto-Speak Companion Replies",
                subtitle = if (isEs) {
                    "Jesús, Madre María y San Juan Diego leen sus respuestas con sus voces cálidas"
                } else {
                    "Jesus, Mother Mary & St. Juan Diego automatically read replies aloud"
                },
                checked = prefs.autoSpeakReplies,
                onCheckedChange = onToggleAutoSpeak,
                tag = "studio_toggle_autospeak"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.Hearing,
                title = if (isEs) "Escucha Continua Manos Libres (En Segundo Plano)" else "Hands-Free Continuous Listening (Background)",
                subtitle = if (isEs) {
                    "Mantiene el diálogo fluido escuchándote automáticamente tras cada respuesta con notificación activa"
                } else {
                    "Keeps listening seamlessly after each spoken reply with an active background notification"
                },
                checked = prefs.continuousListeningEnabled,
                onCheckedChange = onToggleContinuousListening,
                tag = "studio_toggle_continuous_listening"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.AutoAwesome,
                title = if (isEs) "Modo Niños y Familia" else "Kids & Family Mode",
                subtitle = if (isEs) {
                    "Vocabulario tierno y alegre para niños en toda la aplicación"
                } else {
                    "Gentle, joyful child-friendly language across chat and devotionals"
                },
                checked = prefs.kidsMode,
                onCheckedChange = onToggleKidsMode,
                tag = "studio_toggle_kids_mode"
            )

            HorizontalDivider()

            // 6. AGE & EXPERIENCE EDITION (KIDS-ONLY VS FULL-FEATURED)
            StudioSectionHeader(
                icon = Icons.Rounded.ChildCare,
                title = if (isEs) "Edad y Modo de Experiencia" else "Age Group & App Edition"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.ChildCare,
                title = if (isEs) "Edición Solo Niños (Jardín de San Juan Diego)" else "Kids-Only Garden Edition",
                subtitle = if (isEs) {
                    "Muestra solo el Jardín Infantil, cuentos, juegos, ángeles y charla infantil. Puedes volver a la versión completa cuando gustes."
                } else {
                    "Focuses the app on Saint Juan Diego's Kids Garden, stories, games, angels & kids chat. Switch back to Full-Featured anytime."
                },
                checked = prefs.kidsOnlyMode,
                onCheckedChange = onToggleKidsOnlyMode,
                tag = "studio_toggle_kids_only_mode"
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(UserAgeGroup.entries) { age ->
                    FilterChip(
                        selected = prefs.userAgeGroup == age,
                        onClick = { onSelectAgeGroup(age) },
                        label = { Text(if (isEs) age.labelEs else age.labelEn) },
                        modifier = Modifier.testTag("studio_age_${age.name.lowercase()}")
                    )
                }
            }

            HorizontalDivider()

            // 7. DAILY PRAYER REMINDERS & NOTIFICATIONS
            StudioSectionHeader(
                icon = Icons.Rounded.NotificationsActive,
                title = if (isEs) "Recordatorios Diarios de Oración" else "Daily Prayer Reminders"
            )

            PreferenceToggleRow(
                icon = Icons.Rounded.NotificationsActive,
                title = if (isEs) "Notificaciones Diarias de Bendición" else "Daily Devotional Notifications",
                subtitle = if (isEs) {
                    "Recibe una invitación diaria a orar y reflexionar (puedes apagarlas en cualquier momento)"
                } else {
                    "Receive a gentle daily prayer & scripture notification (turn off anytime)"
                },
                checked = prefs.dailyReminderEnabled,
                onCheckedChange = { wantEnable ->
                    if (!wantEnable) {
                        onSetDailyReminder(false, prefs.dailyReminderHour, prefs.dailyReminderMinute)
                        reminderStatusNote = if (isEs) "Recordatorios apagados." else "Daily reminders turned off."
                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        val granted = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) == PackageManager.PERMISSION_GRANTED
                        if (granted) {
                            onSetDailyReminder(true, prefs.dailyReminderHour, prefs.dailyReminderMinute)
                            reminderStatusNote = if (isEs) "Recordatorio diario programado." else "Daily reminder scheduled."
                        } else {
                            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    } else {
                        onSetDailyReminder(true, prefs.dailyReminderHour, prefs.dailyReminderMinute)
                        reminderStatusNote = if (isEs) "Recordatorio diario programado." else "Daily reminder scheduled."
                    }
                },
                tag = "studio_toggle_daily_reminder"
            )

            if (prefs.dailyReminderEnabled) {
                val notifsReady = DailyReminderScheduler.areNotificationsReady(context)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (notifsReady) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    } else {
                        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (notifsReady) {
                                if (isEs) {
                                    "✓ Activo y verificado (resiste reinicios y ahorro de batería) • Próxima hora: ${DailyReminderScheduler.formatReminderTime(prefs.dailyReminderHour, prefs.dailyReminderMinute, true)}"
                                } else {
                                    "✓ Active & Doze-ready (auto-rearms after reboot) • Daily time: ${DailyReminderScheduler.formatReminderTime(prefs.dailyReminderHour, prefs.dailyReminderMinute, false)}"
                                }
                            } else {
                                if (isEs) {
                                    "⚠ Las notificaciones están bloqueadas en los Ajustes de Android. Toca «Abrir Ajustes» abajo para activarlas."
                                } else {
                                    "⚠ Notifications are currently blocked in Android Settings. Tap 'Open OS Settings' below to enable them."
                                }
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (notifsReady) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(studioReminderTimes) { (hour, minute) ->
                        val selected = prefs.dailyReminderHour == hour && prefs.dailyReminderMinute == minute
                        FilterChip(
                            selected = selected,
                            onClick = {
                                onSetDailyReminder(true, hour, minute)
                                DailyReminderScheduler.scheduleDailyReminder(context, hour, minute, isEs)
                                reminderStatusNote = if (isEs) {
                                    "Programado para las ${DailyReminderScheduler.formatReminderTime(hour, minute, true)}"
                                } else {
                                    "Scheduled for ${DailyReminderScheduler.formatReminderTime(hour, minute, false)}"
                                }
                            },
                            label = { Text(DailyReminderScheduler.formatReminderTime(hour, minute, isEs)) },
                            modifier = Modifier.testTag("studio_reminder_time_${hour}_${minute}")
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            DailyReminderScheduler.scheduleDailyReminder(
                                context = context,
                                hour = prefs.dailyReminderHour,
                                minute = prefs.dailyReminderMinute,
                                isSpanish = isEs
                            )
                            val shown = DailyReminderReceiver.showReminderNotification(
                                context = context,
                                isSpanish = isEs,
                                isTest = true
                            )
                            reminderStatusNote = if (shown) {
                                if (isEs) "Notificación de prueba enviada y recordatorio reprogramado." else "Test reminder sent & daily schedule refreshed!"
                            } else {
                                if (isEs) "Activa el permiso de notificaciones en Ajustes de Android para ver el aviso." else "Enable notifications in Android Settings to receive reminders."
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("studio_test_reminder_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.NotificationsActive,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Probar Ahora" else "Test Now")
                    }
                    OutlinedButton(
                        onClick = { DailyReminderScheduler.openAppNotificationSettings(context) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("studio_open_os_notif_settings_button")
                    ) {
                        Text(if (isEs) "Ajustes Android" else "OS Settings")
                    }
                }
            }

            if (reminderStatusNote != null) {
                Text(
                    text = reminderStatusNote.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider()

            // 8. 100% OFFLINE READY MEDIA, SCRIPTURE, GAMES & SIGN AVATAR + REPLAY TUTORIAL
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CloudDone,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(22.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isEs) "Biblioteca 100% Disponible Sin Internet" else "100% Offline Ready Library & Avatar",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Todas las 11 versiones de la Biblia, cuentos animados clásicos e infantiles, juegos HD-2D de 5 niveles, música sagrada, Rosario, Novenas, lectura en audio, subtítulos y el Avatar de Lengua de Señas están guardados en la app para usarse sin conexión."
                            } else {
                                "All 11 Bible translations, classical & kids animated stories, 5-level HD-2D games, sacred music, Holy Rosary, Novenas, audio listening, live subtitles, and the Sign Language Avatar are bundled inside the app for offline viewing & listening."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            // 9. ONLINE APP UPDATES & CREATOR CONTACT
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StudioSectionHeader(
                            icon = Icons.Rounded.SystemUpdate,
                            title = if (isEs) "Actualizaciones y Contacto" else "App Updates & Contact"
                        )
                        Surface(
                            color = if (isOnline) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHighest
                            },
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = if (isOnline) Icons.Rounded.Wifi else Icons.Rounded.WifiOff,
                                    contentDescription = null,
                                    tint = if (isOnline) {
                                        MaterialTheme.colorScheme.tertiary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (isOnline) {
                                        if (isEs) "En línea • v${BuildConfig.VERSION_NAME}" else "Online • v${BuildConfig.VERSION_NAME}"
                                    } else {
                                        if (isEs) "Sin conexión • v${BuildConfig.VERSION_NAME}" else "Offline • v${BuildConfig.VERSION_NAME}"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    PreferenceToggleRow(
                        icon = Icons.Rounded.SystemUpdate,
                        title = if (isEs) "Avisar actualizaciones al conectar" else "Auto-Check Updates When Online",
                        subtitle = if (isEs) {
                            "Muestra un aviso rápido para actualizar Luz Sagrada en Google Play al volver a tener internet."
                        } else {
                            "Shows a quick prompt to update Sacred Light on Google Play whenever you reconnect."
                        },
                        checked = prefs.autoCheckUpdatesOnline,
                        onCheckedChange = onToggleAutoCheckUpdates,
                        tag = "studio_toggle_auto_check_updates"
                    )

                    PreferenceToggleRow(
                        icon = Icons.Rounded.SystemUpdate,
                        title = if (isEs) "Actualización Automática (Google Play)" else "Automatic Updates (Google Play)",
                        subtitle = AppUpdateAndSupportHelper.getPlayAutoUpdateGuidance(isEs),
                        checked = prefs.autoUpdateEnabled,
                        onCheckedChange = onToggleAutoUpdate,
                        tag = "studio_toggle_auto_update"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                AppUpdateAndSupportHelper.openPlayStoreUpdatePage(context, isEs)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("studio_check_play_updates_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SystemUpdate,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isEs) "Google Play" else "Play Store"
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                onDismiss()
                                onOpenWhatsNew()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("studio_open_whats_new_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.NewReleases,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isEs) "Novedades v${BuildConfig.VERSION_NAME}" else "What's New v${BuildConfig.VERSION_NAME}"
                            )
                        }
                    }

                    HorizontalDivider()

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isEs) "Contacto del Creador y Soporte" else "Creator Contact & Feedback",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isEs) {
                                "¿Ideas, oraciones o ayuda con la app? Escríbenos directamente."
                            } else {
                                "Questions, prayer requests, or feature ideas? Reach out anytime."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                AppUpdateAndSupportHelper.emailDeveloperSupport(context, isEs)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("studio_email_developer_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Email,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Enviar Correo" else "Email Creator")
                        }
                        OutlinedButton(
                            onClick = {
                                AppUpdateAndSupportHelper.copyDeveloperEmail(context, isEs)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("studio_copy_email_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Copiar Correo" else "Copy Email")
                        }
                    }

                    FilledTonalButton(
                        onClick = {
                            AppUpdateAndSupportHelper.openDeveloperFacebook(context, isEs)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("studio_facebook_developer_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Perfil de Facebook del Creador" else "Creator Facebook Profile")
                    }

                    // Official Sacred Light Web App Companion Link under Contacts
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                AppUpdateAndSupportHelper.openOfficialWebApp(context, isEs)
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .testTag("studio_webapp_link_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "App Web (sacred-light.ai.studio)" else "Web App (sacred-light.ai.studio)")
                        }
                        OutlinedButton(
                            onClick = {
                                AppUpdateAndSupportHelper.copyOfficialWebAppUrl(context, isEs)
                            },
                            modifier = Modifier
                                .weight(0.75f)
                                .testTag("studio_copy_webapp_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = if (isEs) "Copiar enlace web" else "Copy Web App URL",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Copiar" else "Copy")
                        }
                    }

                    OutlinedButton(
                        onClick = { showPrivacyPolicy = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("studio_privacy_policy_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PrivacyTip,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(if (isEs) "Ver Política de Privacidad" else "Open Privacy Policy")
                    }
                }
            }

            OfflineSanctuaryAndPromoFlyerCard(isEs = isEs)

            OutlinedButton(
                onClick = {
                    onDismiss()
                    onReplayTutorial()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("studio_replay_tutorial_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(if (isEs) "Repetir Tutorial de Bienvenida" else "Replay Beginner's Welcome Tutorial")
            }

            Spacer(Modifier.height(96.dp))
        }
    }

    if (asBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState
        ) {
            renderBody()
        }
    } else {
        renderBody()
    }

    if (showPrivacyPolicy) {
        PrivacyPolicyDialog(
            isEs = isEs,
            onDismiss = { showPrivacyPolicy = false }
        )
    }
}

@Composable
private fun StudioSectionHeader(
    icon: ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun PreferenceToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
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
