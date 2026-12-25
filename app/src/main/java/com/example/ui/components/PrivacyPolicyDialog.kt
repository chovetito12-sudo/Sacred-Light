package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.util.AppUpdateAndSupportHelper

data class PrivacyPolicySectionItem(
    val titleEn: String,
    val titleEs: String,
    val bodyEn: String,
    val bodyEs: String
)

object SacredLightPrivacyPolicyContent {
    const val EFFECTIVE_DATE_EN = "Effective Date: December 25, 2026"
    const val EFFECTIVE_DATE_ES = "Fecha de vigencia: 25 de diciembre de 2026"
    const val PACKAGE_ID = "com.aistudio.sacredlight.vkpqrm"

    val sections: List<PrivacyPolicySectionItem> = listOf(
        PrivacyPolicySectionItem(
            titleEn = "1. Offline-First & Zero-Ads Commitment",
            titleEs = "1. Compromiso Sin Conexión y Cero Anuncios",
            bodyEn = "Sacred Light ($PACKAGE_ID) is a spiritual, educational, and family companion designed to work offline right from installation. Our Bibles, saint biographies, chronological register of 4,000+ historical saints and martyrs, 60+ Marian/Jesus/Saint/Angel apparitions and stigmata compendium, tap-to-fullscreen sacred art museum, manuscripts, Earth/Science/Energy/Wildlife/Space stewardship hub, kids stories, faith books, glossary, weights & measures, and historical maps are bundled locally on your device. Sacred Light contains NO third-party advertising SDKs and NEVER sells or rents personal data.",
            bodyEs = "Sacred Light ($PACKAGE_ID) es un compañero espiritual y familiar diseñado para funcionar sin conexión desde su instalación. Las Biblias, vidas de santos, cronología de más de 4,000 santos y mártires, 60+ apariciones y compendio de estigmas, museo de arte en pantalla completa, manuscritos, guía de Tierra/Ciencia/Energía/Fauna/Espacio, historias infantiles, libros de fe, glosario, medidas y mapas están almacenados localmente en tu dispositivo. Sacred Light NO contiene anuncios de terceros y NUNCA vende datos personales."
        ),
        PrivacyPolicySectionItem(
            titleEn = "2. Information Collected, Daily News Cache & Optional Cloud Sync",
            titleEs = "2. Información, Caché de Noticias Diarias y Sincronización Opcional",
            bodyEn = "• Local Data: Your language, theme, accessibility settings, bookmarks, homeschool progress, arcade scores, and personal journal reflections are stored locally on your device.\n• Daily Earth, Science & Multi-Faith News (Local Cache, Saved & History): When you open Daily Faith & Earth News while online, Sacred Light fetches public-access RSS/Atom news feeds directly over HTTPS/TLS with no ad tracking. If 'Auto-download stories to app cache' is enabled, daily summaries are cached locally in app cache so you can read offline; tapping 'Clear Cache' wipes the cache immediately while keeping articles you explicitly Saved to your phone and your local History log so you can revisit or re-download past stories anytime. Exporting an article uses Android's standard Share sheet without broad storage permissions.\n• Optional Google Sign-In & Cloud Sync: You can use Sacred Light without signing in. If you voluntarily sign in with Google to back up your journal and bookmarks across devices, Firebase Authentication and Cloud Firestore store only your basic account identifier (ID, name, email) and your synced notes privately.\n• Optional Online AI Companion: When online, questions sent to the AI companion are encrypted in transit (HTTPS/TLS) and processed via Google Firebase AI Logic (protected by App Check) solely to reply to you. Offline mode answers directly on-device.",
            bodyEs = "• Datos locales: Tu idioma, tema, ajustes de accesibilidad, marcadores, progreso escolar y diario personal se guardan en tu dispositivo.\n• Noticias Diarias de Tierra, Ciencia y Fe (Caché, Guardadas e Historial): Con conexión, la sección de noticias consulta fuentes RSS/Atom públicas y confiables por HTTPS/TLS sin rastreo publicitario. Puedes activar la descarga automática al caché para leer sin internet, guardar artículos favoritos permanentemente en tu teléfono, exportar mediante el menú nativo de compartir y limpiar el caché cuando desees conservando tus guardados y tu historial local.\n• Inicio de sesión opcional con Google: Puedes usar la app sin iniciar sesión. Si eliges sincronizar tu diario y marcadores con Google, Firebase Authentication y Cloud Firestore guardan únicamente tu identificador básico y tus notas de forma privada.\n• Compañero de IA opcional: Con conexión, tus preguntas viajan cifradas (HTTPS/TLS) a Firebase AI Logic solo para responderte; sin conexión, el motor local responde en tu dispositivo."
        ),
        PrivacyPolicySectionItem(
            titleEn = "3. Device Permissions Used",
            titleEs = "3. Permisos del Dispositivo",
            bodyEn = "• Microphone (RECORD_AUDIO): Optional. Used only when you actively tap voice input or hands-free conversation for speech-to-text. Audio is never recorded silently in the background or sold.\n• Approximate Location (ACCESS_COARSE_LOCATION): Optional. Used only when opening Local Churches to help find nearby parishes; never tracked in the background.\n• Notifications (POST_NOTIFICATIONS): Optional. Used only for local daily prayer reminders you enable.\n• Internet (INTERNET): Used only for optional online AI, optional cloud sync, refreshing Daily Faith & Earth News public RSS feeds, or opening external Wikipedia/conservation reference links.\n• No Broad Storage Permissions: Sacred Light never requests broad external storage access; saved news articles and journals stay safely in app-private storage and share via the system Share sheet.",
            bodyEs = "• Micrófono (RECORD_AUDIO): Opcional. Se usa solo cuando activas el dictado por voz o conversación manos libres; nunca graba en segundo plano.\n• Ubicación aproximada (ACCESS_COARSE_LOCATION): Opcional. Se usa únicamente en Iglesias Locales para hallar parroquias cercanas.\n• Notificaciones (POST_NOTIFICATIONS): Opcional, solo para recordatorios locales de oración que tú actives.\n• Internet (INTERNET): Solo para funciones opcionales en línea, actualizar las noticias diarias RSS públicas o abrir enlaces externos como Wikipedia y organizaciones ambientales.\n• Sin permisos amplios de almacenamiento: Los artículos guardados se almacenan de forma segura en el espacio privado de la app."
        ),
        PrivacyPolicySectionItem(
            titleEn = "4. Family & Children's Privacy",
            titleEs = "4. Privacidad Familiar e Infantil",
            bodyEn = "Sacred Light's Kids Garden (stories, Bible games, K–6 homeschool lessons, and classic public-domain faith books) works 100% offline with zero behavioral advertising and no social chat with strangers. Children do not need an account to enjoy all kids content. Parents may email us anytime to review or delete any optional synced account data.",
            bodyEs = "El Jardín Infantil de Sacred Light (historias, juegos, escuela K–6 y libros de fe) funciona 100% sin conexión, sin publicidad conductual y sin chat con desconocidos. Los niños no necesitan cuenta para disfrutar todo el contenido infantil."
        ),
        PrivacyPolicySectionItem(
            titleEn = "5. External Reference & News Links",
            titleEs = "5. Enlaces Externos de Referencia y Noticias",
            bodyEn = "When you tap optional external links (such as Wikipedia saint biographies, environmental & space organizations like NASA/WWF/IUCN, or original news publisher articles), your device's web browser opens those third-party sites under their respective privacy policies.",
            bodyEs = "Al pulsar enlaces externos opcionales (como artículos de Wikipedia, organizaciones ambientales o espaciales como NASA/WWF, o fuentes originales de noticias), tu navegador abre dichos sitios bajo sus propias políticas de privacidad."
        ),
        PrivacyPolicySectionItem(
            titleEn = "6. Data Security & Account Deletion",
            titleEs = "6. Seguridad y Eliminación de Datos",
            bodyEn = "All optional cloud traffic is encrypted in transit via HTTPS/TLS. You can erase all local data at any time by clearing app storage or uninstalling Sacred Light. To permanently delete optional cloud-synced journal/bookmark data and your Firebase account record, email ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} with the subject 'Sacred Light Data Deletion Request'—requests are completed within 30 days.",
            bodyEs = "Toda comunicación opcional en la nube viaja cifrada por HTTPS/TLS. Puedes borrar los datos locales desinstalando la app o borrando su almacenamiento. Para eliminar permanentemente tu cuenta o datos sincronizados en la nube, escribe a ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} con el asunto «Solicitud de Eliminación de Datos Sacred Light»."
        ),
        PrivacyPolicySectionItem(
            titleEn = "7. Contact Developer Support",
            titleEs = "7. Contacto y Soporte",
            bodyEn = "Developer Email: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}\nDeveloper Facebook: ${AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL}\nPackage Name: $PACKAGE_ID\nA standalone web page version (docs/privacy-policy.html) is also included in the app project ready to host on GitHub Pages or Google Sites for your Google Play Console Privacy Policy URL.",
            bodyEs = "Correo del desarrollador: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}\nFacebook del desarrollador: ${AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL}\nPaquete: $PACKAGE_ID\nTambién se incluye una página web lista para publicar (docs/privacy-policy.html) para tu URL de Política de Privacidad en Google Play Console."
        )
    )

    fun plainText(isEs: Boolean): String = buildString {
        appendLine(if (isEs) "SACRED LIGHT — POLÍTICA DE PRIVACIDAD" else "SACRED LIGHT — PRIVACY POLICY")
        appendLine(if (isEs) EFFECTIVE_DATE_ES else EFFECTIVE_DATE_EN)
        appendLine("Package: $PACKAGE_ID")
        appendLine()
        sections.forEach { sec ->
            appendLine(if (isEs) sec.titleEs else sec.titleEn)
            appendLine(if (isEs) sec.bodyEs else sec.bodyEn)
            appendLine()
        }
    }
}

/**
 * Full-screen in-app Privacy Policy page accessible offline from Settings/Studio
 * and the Home footer, with one-tap copy of the policy text and Google Play HTML.
 */
@Composable
fun PrivacyPolicyDialog(
    isEs: Boolean,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .testTag("privacy_policy_dialog")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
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
                            shape = CircleShape,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.PrivacyTip,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = if (isEs) "Política de Privacidad" else "Privacy Policy",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isEs) SacredLightPrivacyPolicyContent.EFFECTIVE_DATE_ES else SacredLightPrivacyPolicyContent.EFFECTIVE_DATE_EN,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("privacy_policy_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Cerrar" else "Close"
                        )
                    }
                }

                HorizontalDivider()

                // Scrollable Policy Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isEs) "Lista para Google Play Console" else "Ready for Google Play Console",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = if (isEs) {
                                    "Esta política también está incluida como página web lista para publicar en docs/privacy-policy.html (GitHub Pages) o puedes copiarla abajo para Google Sites."
                                } else {
                                    "A standalone web page version is bundled at docs/privacy-policy.html (ready for GitHub Pages), or tap below to copy the full policy text for Google Sites or your website."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        cm.setPrimaryClip(
                                            ClipData.newPlainText(
                                                "Sacred Light Privacy Policy",
                                                SacredLightPrivacyPolicyContent.plainText(isEs)
                                            )
                                        )
                                        Toast.makeText(
                                            context,
                                            if (isEs) "Política de privacidad copiada" else "Privacy policy text copied",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("privacy_copy_text_button")
                                ) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Copiar Texto" else "Copy Policy")
                                }
                                OutlinedButton(
                                    onClick = {
                                        AppUpdateAndSupportHelper.emailDeveloperSupport(context, isEs)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("privacy_email_support_button")
                                ) {
                                    Icon(Icons.Rounded.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isEs) "Correo" else "Email")
                                }
                            }
                            OutlinedButton(
                                onClick = {
                                    AppUpdateAndSupportHelper.openDeveloperFacebook(context, isEs)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("privacy_facebook_support_button")
                            ) {
                                Icon(Icons.Rounded.Public, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Facebook del Creador" else "Creator Facebook Profile")
                            }
                        }
                    }

                    SacredLightPrivacyPolicyContent.sections.forEach { sec ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isEs) sec.titleEs else sec.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (isEs) sec.bodyEs else sec.bodyEn,
                                    style = MaterialTheme.typography.bodyMedium,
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
