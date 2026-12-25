package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.NewReleases
import androidx.compose.material.icons.rounded.Poll
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.BuildConfig
import com.example.util.AppUpdateAndSupportHelper

data class ReleaseHighlightItem(
    val titleEn: String,
    val titleEs: String,
    val detailEn: String,
    val detailEs: String
)

data class AppReleaseNote(
    val versionCode: Int,
    val versionName: String,
    val headlineEn: String,
    val headlineEs: String,
    val highlights: List<ReleaseHighlightItem>
)

/**
 * Curated bilingual release changelog shown automatically whenever Sacred Light
 * receives an app update, and re-openable anytime from Studio Settings.
 */
object SacredLightReleaseChangelog {
    val releases: List<AppReleaseNote> = listOf(
        AppReleaseNote(
            versionCode = BuildConfig.VERSION_CODE,
            versionName = BuildConfig.VERSION_NAME,
            headlineEn = "Community Petition Polls, Automatic What's New & Auto-Update Options",
            headlineEs = "Encuestas de Sugerencias, Novedades Automáticas y Actualización Automática",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Permanent Feedback & Feature Petition Polls",
                    titleEs = "Tema Permanente de Sugerencias y Peticiones con Encuestas",
                    detailEn = "Pinned permanently at the top of the Community Bulletin Board! Post your ideas or petitions for new app features—every suggestion automatically gets a live community poll (Support / Needs Discussion / Not Needed) with real-time tallies and 1 vote per signed-in user.",
                    detailEs = "¡Fijado permanentemente al inicio del Tablón Comunitario! Propón nuevas funciones o mejoras para Luz Sagrada; cada petición crea automáticamente su propia encuesta en vivo con resultados al instante y un voto por usuario."
                ),
                ReleaseHighlightItem(
                    titleEn = "Automatic 'What's New' Update Showcase",
                    titleEs = "Resumen Automático de Novedades en Cada Actualización",
                    detailEn = "Whenever Sacred Light is updated, you automatically see a clear summary of all new features, improvements, and release history—and you can revisit it anytime in Studio Settings.",
                    detailEs = "Cada vez que Luz Sagrada se actualice, verás automáticamente un resumen claro de todas las novedades y mejoras, y podrás consultarlo cuando quieras desde el Estudio."
                ),
                ReleaseHighlightItem(
                    titleEn = "Google Play Auto-Update Option",
                    titleEs = "Opción de Actualización Automática vía Google Play",
                    detailEn = "Toggle automatic Google Play update alerts & quick Play Store auto-update setup right inside Studio Settings—100% Google Play safe with zero extra permissions.",
                    detailEs = "Activa el aviso y configuración rápida de actualización automática de Google Play desde el Estudio, 100% seguro y conforme a las políticas de Google Play."
                ),
                ReleaseHighlightItem(
                    titleEn = "Updated Privacy Policy & Interactive Tutorial",
                    titleEs = "Política de Privacidad y Tutorial Actualizados",
                    detailEn = "Both the in-app & web Privacy Policy and the onboarding walkthrough now cover every feature, including Community Petition Polls, What's New tracking, and Play Auto-Update preferences.",
                    detailEs = "La Política de Privacidad y el tutorial guiado ahora explican todas las funciones, incluyendo las Encuestas de Sugerencias, el historial de novedades y la actualización automática."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 19,
            versionName = "19.0",
            headlineEn = "Complete Novenas, 12 Consecrations, MIDI & Tablature, Art Galleries, 8 Faith Games & Community Chat",
            headlineEs = "Novenas Completas, 12 Consagraciones, MIDI y Tablatura, Galerías de Arte, 8 Juegos y Chat Comunitario",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Full Novenas, Complete Rosaries & 12 Consecrations (Offline)",
                    titleEs = "Novenas Completas, Rosarios y 12 Consagraciones (Sin Conexión)",
                    detailEn = "Every novena, rosary mystery set, and consecration (Marian, Sacred Heart, St. Joseph, Divine Mercy, Holy Spirit, Guardian Angel & more) now includes full step-by-step instructions and complete prayers offline.",
                    detailEs = "Todas las novenas, rosarios y 12 consagraciones incluyen instrucciones paso a paso y oraciones completas disponibles sin conexión."
                ),
                ReleaseHighlightItem(
                    titleEn = "Kids Prayers + 22 Bouncing-Ball Sing-Along Songs + MIDI & Tablature Studio",
                    titleEs = "Oraciones Infantiles, 22 Cantos con Bolita Saltarina, MIDI y Tablatura",
                    detailEn = "Kids Garden now includes full children's prayers, 22 sing-along Christian/Catholic songs with animated bouncing-ball karaoke & guitar/ukulele tabs, plus a 30-work offline Sacred MIDI Sanctuary and custom Tablature Studio.",
                    detailEs = "El Jardín Infantil suma oraciones para niños, 22 cantos con bolita saltarina y tablatura, además del Santuario MIDI con 30 obras sagradas y Estudio de Tablatura sin conexión."
                ),
                ReleaseHighlightItem(
                    titleEn = "6 Fullscreen Sacred Art Galleries + Auto-Moderated Community Board & Chat",
                    titleEs = "6 Galerías de Arte Sagrado en Pantalla Completa + Comunidad y Chat Moderado",
                    detailEn = "Dedicated fullscreen artwork collections for Holy Mother Mary, Jesus, Earth, the Holy Spirit, God the Father, and the Saints—plus an auto-moderated Faith Bulletin Board, Fellowship Rooms, and 1-on-1 Direct Chat.",
                    detailEs = "Galerías en pantalla completa dedicadas a María, Jesús, la Tierra, el Espíritu Santo, Dios Padre y los Santos, junto al Tablón Comunitario y Chat 1-a-1 con moderación automática."
                ),
                ReleaseHighlightItem(
                    titleEn = "8 Faith, Bible & Earth-Care Games (64 Levels, Anime / Cartoon / Realistic Styles)",
                    titleEs = "8 Juegos de Fe, Biblia y Tierra (64 Niveles en Estilos Anime, Caricatura y Realista)",
                    detailEn = "Full orientation rotation support, customizable left/right-handed controls, animated environments, story NPC dialogue, dynamic mood music, and reactive character & nature sound effects.",
                    detailEs = "Rotación de pantalla adaptable, controles personalizables para diestros y zurdos, paisajes animados, diálogos de personajes, música ambiental y sonidos interactivos."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 18,
            versionName = "18.0",
            headlineEn = "Daily Revolving Faith & Earth News, Cache/History, Apparitions & Gutenberg/Archive Libraries",
            headlineEs = "Noticias Diarias de Fe y Tierra, Caché/Historial, Apariciones y Bibliotecas Gutenberg/Archive",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Daily Faith, Earth, Science & Interfaith News with Save & Cache History",
                    titleEs = "Noticias Diarias de Fe, Tierra y Ciencia con Guardado e Historial",
                    detailEn = "Auto-cache daily stories from trusted public sources, save favorites permanently offline, clear cache anytime, and revisit past headlines in History.",
                    detailEs = "Descarga automática diaria de noticias confiables, guardado permanente de favoritas, limpieza de caché e historial consultable."
                ),
                ReleaseHighlightItem(
                    titleEn = "Expanded Apparitions, Stigmata, Chronological Saints Timeline & Sacred Libraries",
                    titleEs = "Apariciones, Estigmas, Línea Cronológica de Santos y Bibliotecas Sagradas",
                    detailEn = "Expanded Marian, Jesus, Saint, and Angel apparitions, stigmata archive, Jesus' Message of Love & Dulia/Hyperdulia guide, plus direct gutenberg.org and archive.org sacred collections.",
                    detailEs = "Archivo ampliado de apariciones y estigmas, guía del Mensaje de Amor de Jesús y Dulia/Hiperdulía, y bibliotecas religiosas en gutenberg.org y archive.org."
                )
            )
        )
    )

    val latestRelease: AppReleaseNote
        get() = releases.first()
}

@Composable
fun WhatsNewUpdateDialog(
    isEs: Boolean,
    autoUpdateEnabled: Boolean,
    onToggleAutoUpdate: (Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var selectedReleaseIdx by remember { mutableIntStateOf(0) }
    val activeRelease = SacredLightReleaseChangelog.releases[selectedReleaseIdx]

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = 680.dp)
                .testTag("whats_new_update_dialog")
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.NewReleases,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isEs) "¡Novedades en Luz Sagrada!" else "What's New in Sacred Light!",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) "Versión actual: v${BuildConfig.VERSION_NAME} (Compilación ${BuildConfig.VERSION_CODE})"
                                else "Current Version: v${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("whats_new_close_icon")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar novedades" else "Close What's New"
                        )
                    }
                }

                // Version selector row so users can also browse recent updates
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SacredLightReleaseChangelog.releases.forEachIndexed { idx, rel ->
                        val isSelected = idx == selectedReleaseIdx
                        Surface(
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(50),
                            onClick = { selectedReleaseIdx = idx },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("whats_new_version_chip_${rel.versionCode}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (idx == 0) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = "v${rel.versionName}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Scrollable Highlights
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isEs) activeRelease.headlineEs else activeRelease.headlineEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    activeRelease.highlights.forEach { item ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(18.dp)
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = if (isEs) item.titleEs else item.titleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (isEs) item.detailEs else item.detailEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider()

                    // Automatic Update Preference inside What's New footer
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.SystemUpdate,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Column {
                                        Text(
                                            text = if (isEs) "Actualización Automática (Google Play)"
                                            else "Automatic Updates (Google Play)",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                        Text(
                                            text = AppUpdateAndSupportHelper.getPlayAutoUpdateGuidance(isEs),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                    }
                                }
                                Switch(
                                    checked = autoUpdateEnabled,
                                    onCheckedChange = onToggleAutoUpdate,
                                    modifier = Modifier.testTag("whats_new_auto_update_switch")
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    AppUpdateAndSupportHelper.openPlayStoreUpdatePage(context, isEs)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("whats_new_open_play_auto_update")
                            ) {
                                Icon(Icons.Rounded.SystemUpdate, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    if (isEs) "Abrir Google Play (Activar Auto-Actualizar)"
                                    else "Open Google Play (Enable Auto-Update)"
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("whats_new_continue_button")
                ) {
                    Icon(Icons.Rounded.Poll, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(if (isEs) "Explorar Novedades" else "Explore New Features")
                }
            }
        }
    }
}
