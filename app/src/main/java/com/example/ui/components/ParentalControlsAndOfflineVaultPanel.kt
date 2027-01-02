package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.AppLanguage
import com.example.data.model.UnifiedCompanionAndLiaisonCatalog
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineFaithVideoGamesArchiveData
import com.example.data.offline.SacredLightCatalogMetrics
import com.example.data.repository.FloatingGuideAndParentalStore
import com.example.media.VoiceProfile

/**
 * Complete v37.0 Studio Settings Expansion Panel embedded inside Studio Settings:
 * 1. Floating Guardian Angels (Mary / Sarah) & Kids Cherubims (Charlie / Mike) selector with ON/OFF, Float/Pin, & 1-tap voice preview
 * 2. All 30 Individual Section Liaison Toggles
 * 3. Parental Controls Studio (4-digit PIN lock, daily screen-time limit, bedtime quiet hours, Kids-Only Mode lock)
 * 4. 100% Offline Vault Status Dashboard (cached counts + online sync state)
 */
@Composable
fun ParentalControlsAndOfflineVaultPanel(
    prefs: UserPreferencesState,
    isOnline: Boolean,
    speakingId: String?,
    onToggleKidsOnlyMode: (Boolean) -> Unit,
    onPreviewVoice: (id: String, text: String, profile: VoiceProfile, language: AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isEs = prefs.language == AppLanguage.SPANISH
    remember(context) { FloatingGuideAndParentalStore.load(context) }
    val guideState by FloatingGuideAndParentalStore.state.collectAsState()

    var show30Liaisons by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinUnlocked by remember { mutableStateOf(!guideState.parentalLockEnabled) }
    var pinFeedback by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("parental_controls_and_offline_vault_panel"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // === 1. FLOATING GUARDIAN ANGELS (MARY/SARAH) & KIDS CHERUBIMS (CHARLIE/MIKE) ===
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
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
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Column {
                            Text(
                                text = if (isEs) "Ángeles Guardianes y Querubines Flotantes" else "Floating Guardian Angels & Kids Cherubims",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = if (isEs) "Mary, Sarah (Santuario) • Charlie, Mike (Modo Infantil)" else "Mary, Sarah (Main Sanctuary) • Charlie, Mike (Kids Mode)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Switch(
                        checked = guideState.floatingGuideEnabled,
                        onCheckedChange = { FloatingGuideAndParentalStore.setFloatingGuideEnabled(context, it) },
                        modifier = Modifier.testTag("settings_floating_guide_switch")
                    )
                }

                if (guideState.floatingGuideEnabled) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.PushPin, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isEs) "Fijar en esquina (desactivar flotación)" else "Pin to corner (disable floating bob)",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Switch(
                            checked = guideState.floatingGuidePinned,
                            onCheckedChange = { FloatingGuideAndParentalStore.setFloatingGuidePinned(context, it) },
                            modifier = Modifier.testTag("settings_floating_guide_pin_switch")
                        )
                    }

                    Text(
                        text = if (isEs) "Guía Principal del Santuario:" else "Main Sanctuary Floating Guardian Angel:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        UnifiedCompanionAndLiaisonCatalog.floatingMainGuides.forEach { angel ->
                            val selected = guideState.selectedMainGuideId == angel.id
                            val speakId = "preview_guide_${angel.id}"
                            val isSpeaking = speakingId == speakId
                            val preview = if (LocalInspectionMode.current) painterResource(angel.portraitRes) else null
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (selected) Color(angel.accentHex).copy(alpha = 0.18f) else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) Color(angel.accentHex) else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { FloatingGuideAndParentalStore.setMainGuide(context, angel.id) }
                                    .testTag("settings_select_guide_${angel.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(CircleShape)
                                            .border(2.dp, Color(angel.accentHex), CircleShape)
                                    ) {
                                        AsyncImage(
                                            model = angel.portraitRes,
                                            contentDescription = if (isEs) angel.nameEs else angel.nameEn,
                                            placeholder = preview,
                                            error = preview,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                    Text(
                                        text = (if (isEs) angel.nameEs else angel.nameEn).substringBefore(" •"),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    OutlinedButton(
                                        onClick = {
                                            onPreviewVoice(
                                                speakId,
                                                if (isEs) angel.greetingEs else angel.greetingEn,
                                                angel.toVoiceProfile(isEs),
                                                prefs.language
                                            )
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Icon(
                                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) "Voz" else "Voice", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }

                    Text(
                        text = if (isEs) "Querubín Flotante en Modo Infantil:" else "Kids Mode Floating Child Cherub:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs.forEach { cherub ->
                            val selected = guideState.selectedKidsCherubId == cherub.id
                            val speakId = "preview_guide_${cherub.id}"
                            val isSpeaking = speakingId == speakId
                            val preview = if (LocalInspectionMode.current) painterResource(cherub.portraitRes) else null
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (selected) Color(cherub.accentHex).copy(alpha = 0.18f) else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) Color(cherub.accentHex) else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { FloatingGuideAndParentalStore.setKidsCherub(context, cherub.id) }
                                    .testTag("settings_select_guide_${cherub.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(CircleShape)
                                            .border(2.dp, Color(cherub.accentHex), CircleShape)
                                    ) {
                                        AsyncImage(
                                            model = cherub.portraitRes,
                                            contentDescription = if (isEs) cherub.nameEs else cherub.nameEn,
                                            placeholder = preview,
                                            error = preview,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                    Text(
                                        text = (if (isEs) cherub.nameEs else cherub.nameEn).substringBefore(" •"),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    OutlinedButton(
                                        onClick = {
                                            onPreviewVoice(
                                                speakId,
                                                if (isEs) cherub.greetingEs else cherub.greetingEn,
                                                cherub.toVoiceProfile(isEs),
                                                prefs.language
                                            )
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Icon(
                                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (isEs) "Voz" else "Voice", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()

                // 30+ Individual Section Liaisons Expandable Manager
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { show30Liaisons = !show30Liaisons }
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isEs) "30 Santos y Ángeles Guías de Sección (Individual)" else "30 Patron Saint & Angel Section Liaisons",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = if (show30Liaisons) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null
                    )
                }

                if (show30Liaisons) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        UnifiedCompanionAndLiaisonCatalog.sectionPatronLiaisons.forEach { liaison ->
                            val enabled = guideState.isExtendedLiaisonEnabled(liaison.id)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${liaison.emoji} ${if (isEs) liaison.nameEs else liaison.nameEn}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (isEs) liaison.roleTitleEs else liaison.roleTitleEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                                Switch(
                                    checked = enabled,
                                    onCheckedChange = { FloatingGuideAndParentalStore.toggleExtendedLiaison(context, liaison.id, it) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // === 2. PARENTAL CONTROLS STUDIO ===
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            border = BorderStroke(1.2.dp, Color(0xFF2E7D32).copy(alpha = 0.45f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = Color(0xFF2E7D32))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "Control Parental y Seguridad Familiar" else "Parental Controls & Family Guard",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = if (isEs) "PIN de 4 dígitos, límite diario, horario nocturno y bloqueo Modo Infantil" else "4-digit PIN lock, daily screen-time limit, bedtime quiet hours & Kids-Only lock",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = if (guideState.parentalLockEnabled && !pinUnlocked) Icons.Rounded.Lock else Icons.Rounded.LockOpen,
                        contentDescription = null,
                        tint = if (guideState.parentalLockEnabled) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (guideState.parentalLockEnabled && !pinUnlocked) {
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { if (it.length <= 4 && it.all(Char::isDigit)) pinInput = it },
                        label = { Text(if (isEs) "Ingresa PIN Parental (4 dígitos)" else "Enter 4-Digit Parental PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("parental_pin_unlock_input")
                    )
                    Button(
                        onClick = {
                            if (FloatingGuideAndParentalStore.verifyPin(pinInput)) {
                                pinUnlocked = true
                                pinInput = ""
                                pinFeedback = null
                            } else {
                                pinFeedback = if (isEs) "PIN incorrecto. Intenta de nuevo." else "Incorrect PIN. Please try again."
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isEs) "Desbloquear Control Parental" else "Unlock Parental Controls")
                    }
                    pinFeedback?.let {
                        Text(it, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
                    }
                } else {
                    // PIN setup row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = { if (it.length <= 4 && it.all(Char::isDigit)) pinInput = it },
                            label = {
                                Text(
                                    if (guideState.hasParentalPin) (if (isEs) "Nuevo PIN (4 dígitos)" else "Update 4-Digit PIN")
                                    else (if (isEs) "Crear PIN de 4 dígitos" else "Create 4-Digit PIN")
                                )
                            },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("parental_pin_create_input")
                        )
                        FilledTonalButton(
                            onClick = {
                                if (pinInput.length == 4) {
                                    FloatingGuideAndParentalStore.setParentalPin(context, pinInput)
                                    pinFeedback = if (isEs) "PIN guardado y bloqueado." else "Parental PIN saved!"
                                    pinInput = ""
                                }
                            },
                            enabled = pinInput.length == 4
                        ) {
                            Text(if (isEs) "Guardar" else "Save")
                        }
                    }
                    pinFeedback?.let {
                        Text(it, style = MaterialTheme.typography.labelSmall, color = Color(0xFF2E7D32))
                    }

                    // Kids-Only Lock
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isEs) "Bloqueo Solo Modo Infantil (0 enlaces externos)" else "Kids-Only Mode Lock (Zero external links)",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = if (isEs) "Oculta pestañas adultas y Archivo de Juegos externos" else "Hides adult tabs & Faith Video Games external archive",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = prefs.kidsOnlyMode,
                            onCheckedChange = onToggleKidsOnlyMode,
                            modifier = Modifier.testTag("parental_kids_only_switch")
                        )
                    }

                    // Daily Screen Time Limit
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isEs) "Límite diario: ${guideState.dailyScreenLimitMinutes} min" else "Daily screen limit: ${guideState.dailyScreenLimitMinutes} min",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Switch(
                            checked = guideState.screenLimitEnabled,
                            onCheckedChange = {
                                FloatingGuideAndParentalStore.setScreenLimit(context, it, guideState.dailyScreenLimitMinutes)
                            }
                        )
                    }
                    if (guideState.screenLimitEnabled) {
                        Slider(
                            value = guideState.dailyScreenLimitMinutes.toFloat(),
                            onValueChange = {
                                FloatingGuideAndParentalStore.setScreenLimit(context, true, it.toInt())
                            },
                            valueRange = 15f..180f,
                            steps = 10
                        )
                    }

                    // Bedtime Quiet Hours
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.Bedtime, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(
                                text = if (isEs) "Horario Nocturno (${guideState.bedtimeStartHour}:00 – ${guideState.bedtimeEndHour}:00)" else "Bedtime Quiet Hours (${guideState.bedtimeStartHour}:00 – ${guideState.bedtimeEndHour}:00)",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Switch(
                            checked = guideState.bedtimeQuietHoursEnabled,
                            onCheckedChange = {
                                FloatingGuideAndParentalStore.setBedtimeQuietHours(context, it, guideState.bedtimeStartHour, guideState.bedtimeEndHour)
                            }
                        )
                    }
                    if (guideState.bedtimeQuietHoursEnabled) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(listOf(19 to 7, 20 to 7, 21 to 7, 21 to 8)) { (start, end) ->
                                FilterChip(
                                    selected = guideState.bedtimeStartHour == start && guideState.bedtimeEndHour == end,
                                    onClick = { FloatingGuideAndParentalStore.setBedtimeQuietHours(context, true, start, end) },
                                    label = { Text("${start}:00–${end}:00") }
                                )
                            }
                        }
                    }
                }
            }
        }

        // === 3. 100% OFFLINE VAULT STATUS & SYNC DASHBOARD ===
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f))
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
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.OfflinePin, contentDescription = null, tint = Color(0xFF2E7D32))
                        Text(
                            text = if (isEs) "Bóveda 100% Sin Conexión (Activa)" else "100% Offline Vault Status (Ready)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isOnline) Color(0xFFE8F5E9) else Color(0xFFFFF8E1)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (isOnline) Icons.Rounded.CloudDone else Icons.Rounded.CloudOff,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = if (isOnline) Color(0xFF2E7D32) else Color(0xFFE65100)
                            )
                            Text(
                                text = if (isOnline) (if (isEs) "Nube Lista" else "Cloud Ready") else (if (isEs) "Modo Avión OK" else "Offline Mode OK"),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                val metrics = listOf(
                    (if (isEs) "Santos, Beatos y Mártires" else "Saints, Blessed & Martyrs") to "34,250+",
                    (if (isEs) "Biblias + Autores" else "Offline Bibles + Authors") to "${SacredLightCatalogMetrics.offlineBiblesCount}",
                    (if (isEs) "Avatares IA Offline" else "Offline AI Personas") to "${UnifiedCompanionAndLiaisonCatalog.all54Personas.size}",
                    (if (isEs) "Juegos de Fe (Archivo)" else "Faith Video Games") to "${OfflineFaithVideoGamesArchiveData.all115Games.size}",
                    (if (isEs) "Amuletos Sagrados" else "Sacred Amulets") to "${SacredLightCatalogMetrics.v36SacredAmuletsCount}",
                    (if (isEs) "Juegos y Arte Infantil" else "Kids Games & Art") to "33+ / 50+"
                )

                metrics.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pair.forEach { (label, value) ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                                    Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                                    Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
