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
    const val EFFECTIVE_DATE_EN = "Effective Date: December 26, 2026"
    const val EFFECTIVE_DATE_ES = "Fecha de vigencia: 26 de diciembre de 2026"
    const val PACKAGE_ID = "com.aistudio.sacredlight.vkpqrm"

    val sections: List<PrivacyPolicySectionItem> = listOf(
        PrivacyPolicySectionItem(
            titleEn = "1. Offline-First & Zero-Ads Commitment",
            titleEs = "1. Compromiso Sin Conexión y Cero Anuncios",
            bodyEn = "Sacred Light ($PACKAGE_ID) is a spiritual, educational, and family companion designed to work offline right from installation. All 120 synced offline Bible editions, the 7-pillar Heart of the Faith guide (including Jesus' Love, Dulia/Hyperdulia, Christian, Catholic & Ecumenism), 4,400+ offline saints, martyrs, blessed & venerables (including modern/contemporary witnesses across Daily Santoral, Compendium & Chronological Timeline), 60+ apparitions and stigmata compendium, complete Novenas (with distinct per-day art), full Rosaries (with distinct per-bead mystery art) & author-matched Prayers, Chaplets & 12 Consecrations with Fullscreen Large-Font Reader (A-/A+), Kids Prayers & 24 full multi-verse Sing-Along Songs with bouncing ball & 9 live playable instruments/tablature, 32+ Spanish hymns, 68+ offline MIDI Sanctuary compositions & 46+ Tablature sheets, 800+ offline Art Museum & Relics works, all 18 complete multi-page manuscripts, Earth/Science/Energy/Wildlife/Space hub, 4 immersive section visual themes (Cathedral-Museum Treasury, Cartoony Kids Garden, Cozy Library Journal & Majestic Creation Earth), glossary, weights & measures, 22 historical maps, and 10 multi-genre offline games are bundled locally on your device. Sacred Light contains NO third-party advertising SDKs and NEVER sells or rents personal data.",
            bodyEs = "Sacred Light ($PACKAGE_ID) es un compañero espiritual y familiar diseñado para funcionar sin conexión desde su instalación. Todas las 120 ediciones bíblicas offline, los 7 pilares del Corazón de la Fe (incluyendo Amor de Jesús, Dulía/Hiperdulía, Cristiano, Católico y Ecumenismo), 4,400+ santos, mártires, beatos y venerables offline (incluyendo testigos contemporáneos en Santoral, Compendio y Cronología), 60+ apariciones y estigmas, Novenas completas (con arte distinto por día), Rosarios (con arte único por cuenta) y Oraciones/Coronillas/12 Consagraciones con arte por autor y Lector Pantalla Completa (A-/A+), Oraciones Infantiles y 24 Cantos completos con 9 instrumentos en vivo, 32+ himnos en Español, 68+ obras MIDI y 46+ tablaturas, 800+ obras de Arte y Reliquias, los 18 manuscritos completos, guía ambiental y espacial, 4 ambientes visuales inmersivos por sección (Catedral-Museo en Tesoro, Caricatura en Jardín Infantil, Biblioteca en Diario y Creación Majestuosa en Tierra), glosario, medidas, 22 mapas y 10 juegos offline funcionan localmente. Sacred Light NO contiene anuncios de terceros y NUNCA vende datos personales."
        ),
        PrivacyPolicySectionItem(
            titleEn = "2. Information Collected, Community Board, Suggestion Polls & Email Alerts, News Cache & Cloud Sync",
            titleEs = "2. Información, Foro Comunitario, Sugerencias con Correo, Noticias y Nube",
            bodyEn = "• Local Data, Update History & Auto-Update Preference: Your language, theme, accessibility settings, voice presets, custom game controls/avatar, custom guitar/piano tabs, bookmarks, homeschool progress, arcade scores, personal journal reflections, last-seen app version code (used locally to automatically show 'What's New' after updates), and Google Play Auto-Update preference are stored locally on your device.\n• Optional Auto-Moderated Faith Community Board, Permanent Suggestions & Polls, Creator Email Alert & In-App Chat: Participating in the Community Bulletin Board, the permanent Feedback & Feature Petition Polls topic, Faith Fellowship Rooms, or 1-on-1 Direct Chat requires signing in with Google (no anonymous posting). Every topic, feature suggestion, reply, and message passes an automated pre-upload safety filter BEFORE upload blocking sexual/explicit content, profanity, harassment, hate speech, personal contact info (PII), external spam links, and off-topic content. When posting a suggestion, you may optionally send a pre-filled notification email via your own email app directly to ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} (no background email is ever sent without your confirmation). Poll votes store only your authenticated UID and selected vote (YES/MAYBE/NO) in Cloud Firestore. 1-on-1 Direct Chats are strictly restricted by Firebase Security Rules to the two participants only. You may delete your own posts, suggestions, or messages anytime.\n• Daily Earth, Science & Multi-Faith News (Real Thumbnails, Local Cache, Saved & History): When online, Sacred Light fetches public-access RSS/Atom feeds and article preview images (OpenGraph/RSS media) over HTTPS/TLS with no ad tracking, and public book cover thumbnails from Gutenberg.org/Archive.org. 'Clear Cache' clears cache while preserving Saved articles and your History log.\n• Optional Google Sign-In, Cloud Sync & Online AI Companion: Google Sign-In is optional. Cloud sync stores only your basic identifier (ID, name, email) and synced notes privately in Cloud Firestore. Online AI queries travel over HTTPS/TLS via Firebase AI Logic (App Check) solely to reply; offline mode runs locally on-device.",
            bodyEs = "• Datos locales, Novedades y Auto-Actualización: Tu idioma, tema, voces, accesibilidad, controles de juegos, tablaturas propias, marcadores, progreso escolar, diario personal, última versión vista y preferencia de Auto-Actualización vía Google Play se guardan localmente.\n• Foro Comunitario, Sugerencias con Encuestas, Aviso por Correo al Creador y Chat (Opcional): Participar requiere iniciar sesión con Google y pasa un filtro automático previo que bloquea contenido sexual, explícito, groserías, acoso, datos personales (PII) y enlaces externos. Al publicar una sugerencia puedes abrir opcionalmente tu app de correo pre-llenada hacia ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} (nunca se envían correos ocultos sin tu confirmación). Cada voto guarda solo tu UID y elección en Firestore, los chats 1 a 1 son privados entre ambos participantes, y puedes eliminar tus publicaciones cuando quieras.\n• Noticias Diarias y Portadas de Libros (Caché, Guardadas e Historial): Con conexión, la app consulta fuentes RSS/Atom públicas, imágenes de vista previa de artículos y portadas de libros en Gutenberg.org/Archive.org por HTTPS/TLS sin rastreo publicitario.\n• Nube y Compañero de IA Opcionales: Google Sign-In y Firebase AI Logic (con App Check) son opcionales; sin internet la app responde localmente."
        ),
        PrivacyPolicySectionItem(
            titleEn = "3. Device Permissions Used & Safe Updates",
            titleEs = "3. Permisos del Dispositivo y Actualizaciones Seguras",
            bodyEn = "• Microphone (RECORD_AUDIO): Optional. Used only when you actively tap voice input or hands-free conversation for speech-to-text. Audio is never recorded silently in the background or sold.\n• Approximate Location (ACCESS_COARSE_LOCATION): Optional. Used only when opening Local Churches to help find nearby parishes; never tracked in the background.\n• Notifications (POST_NOTIFICATIONS): Optional. Used only for local daily prayer reminders you enable.\n• Internet (INTERNET): Used only for optional online AI, optional cloud sync, optional moderated Community Board, Suggestion Polls & Chat, refreshing Daily Faith & Earth News public RSS feeds, loading public Wikimedia/museum art & Gutenberg/Archive covers, or opening external reference links.\n• Safe Google Play Updates Only & No Broad Storage Permissions: Sacred Light NEVER requests broad external storage access or package-install permissions (never sideloads APKs); automatic and manual updates are handled exclusively through the official Google Play Store.",
            bodyEs = "• Micrófono (RECORD_AUDIO): Opcional. Se usa solo cuando activas el dictado por voz o conversación manos libres; nunca graba en segundo plano.\n• Ubicación aproximada (ACCESS_COARSE_LOCATION): Opcional. Se usa únicamente en Iglesias Locales para hallar parroquias cercanas.\n• Notificaciones (POST_NOTIFICATIONS): Opcional, solo para recordatorios locales de oración que tú actives.\n• Internet (INTERNET): Solo para funciones opcionales en línea, el Tablón, Encuestas y Chat moderado, noticias RSS públicas, arte público de museos y portadas de Gutenberg/Archive.org, o enlaces externos.\n• Solo Actualizaciones Oficiales de Google Play y Sin Permisos Amplios de Almacenamiento: Sacred Light NUNCA solicita permisos de instalación externa ni acceso amplio al almacenamiento; las actualizaciones se realizan exclusivamente vía Google Play Store."
        ),
        PrivacyPolicySectionItem(
            titleEn = "4. Family, Children's Privacy & Community Safety",
            titleEs = "4. Privacidad Familiar, Infantil y Seguridad Comunitaria",
            bodyEn = "Sacred Light's cartoony, kid-friendly Kids Garden (stories, kids prayers, 24 full sing-along songs with bouncing ball & 9 live playable instruments/tablature, 10 multi-genre offline games including Cartoony Bible Puzzles & Illustrated Quiz, K–6 homeschool lessons, and classic faith books) works 100% offline with zero behavioral advertising and no unmoderated chat. Children do not need an account to enjoy all kids content. The separate Community Bulletin Board, Feature Petition Polls & Chat (found in Treasury, disabled in Kids-Only Mode) requires Google Sign-In and enforces strict pre-upload automated filtering against explicit, inappropriate, or off-topic content. Parents may email us anytime to review or delete any optional account data.",
            bodyEs = "El Jardín Infantil estilo cuento y caricatura de Sacred Light (historias, oraciones para niños, 24 cantos completos con bolita saltarina y 9 instrumentos en vivo, 10 juegos offline con Rompecabezas y Quiz Bíblico de Caricatura, escuela K–6 y libros de fe) funciona 100% sin conexión, sin publicidad y sin chat abierto. El Tablón Comunitario, Encuestas de Sugerencias y Chat separados requieren Google Sign-In, están ocultos en Modo Solo Niños y aplican auto-moderación estricta previa al envío."
        ),
        PrivacyPolicySectionItem(
            titleEn = "5. External Reference & News Links",
            titleEs = "5. Enlaces Externos de Referencia y Noticias",
            bodyEn = "When you tap optional external links (such as Project Gutenberg at gutenberg.org, Internet Archive at archive.org, Wikipedia saint biographies, environmental & space organizations like NASA/WWF/IUCN, or original news publisher articles), your device's web browser opens those third-party sites under their respective privacy policies.",
            bodyEs = "Al pulsar enlaces externos opcionales (como Project Gutenberg en gutenberg.org, Internet Archive en archive.org, artículos de Wikipedia, organizaciones ambientales o espaciales como NASA/WWF, o fuentes originales de noticias), tu navegador abre dichos sitios bajo sus propias políticas de privacidad."
        ),
        PrivacyPolicySectionItem(
            titleEn = "6. Data Security & Account Deletion",
            titleEs = "6. Seguridad y Eliminación de Datos",
            bodyEn = "All optional cloud traffic is encrypted in transit via HTTPS/TLS. You can erase all local data at any time by clearing app storage or uninstalling Sacred Light, and you can delete your own Community Board posts, suggestions, or chat messages directly inside the app. To permanently delete optional cloud-synced journal/bookmark data, community records, poll votes, and your Firebase account record, email ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} with the subject 'Sacred Light Data Deletion Request'—requests are completed within 30 days.",
            bodyEs = "Toda comunicación opcional en la nube viaja cifrada por HTTPS/TLS. Puedes borrar datos locales desinstalando la app y eliminar tus propias publicaciones, sugerencias o mensajes comunitarios dentro de la app. Para eliminar permanentemente tu cuenta, votos de encuestas o datos sincronizados en la nube, escribe a ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} con el asunto «Solicitud de Eliminación de Datos Sacred Light»."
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
