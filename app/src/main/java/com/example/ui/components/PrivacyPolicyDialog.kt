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
            bodyEn = "Sacred Light ($PACKAGE_ID) is a spiritual, educational, and family companion designed to work offline right from installation. All ${com.example.data.offline.SacredLightCatalogMetrics.offlineBiblesCount} synced offline Bible editions, the 8-pillar Heart of the Faith guide (including Jesus' Love, Dulia/Hyperdulia, Christian, Catholic, Ecumenism & Sacred Names of God starting with El Elyon), Jehovah's Witnesses faith & perspective study references, a revolving daily front-page prayer, devotional & reflection, 4,400+ offline saints, martyrs, blessed & venerables (including modern/contemporary witnesses across Daily Santoral, Compendium & Chronological Timeline), an extensive Intercessors & Patron Saints guide (how to be an intercessor, how to ask for intercession & ${com.example.data.offline.SacredLightCatalogMetrics.intercessorPetitionsCount} life petitions with complete prayers and patron saints), ${com.example.data.offline.SacredLightCatalogMetrics.apparitionsCount} apparitions and ${com.example.data.offline.SacredLightCatalogMetrics.stigmataCount} stigmata compendium, complete Novenas (${com.example.data.offline.SacredLightCatalogMetrics.novenasCount}), full Rosaries & ${com.example.data.offline.SacredLightCatalogMetrics.prayersCount} Prayers, Chaplets & ${com.example.data.offline.SacredLightCatalogMetrics.consecrationsCount} Consecrations with Fullscreen Large-Font Reader (A-/A+), Classical & Kids Stories (with weekly auto-generated Saint & Bible stories archived locally), Kids Prayers & ${com.example.data.offline.SacredLightCatalogMetrics.kidsSingAlongSongsCount} full multi-verse Sing-Along Songs with bouncing ball & ${com.example.data.offline.SacredLightCatalogMetrics.playableInstrumentsCount} live playable instruments/tablature, ${com.example.data.offline.SacredLightCatalogMetrics.hymnsCount} hymns (including Spanish), ${com.example.data.offline.SacredLightCatalogMetrics.midiWorksCount} offline MIDI Sanctuary compositions, ${com.example.data.offline.SacredLightCatalogMetrics.standaloneTablatureCount} Tablature sheets & an offline Music Creator Studio, 800+ offline Art Museum & Relics works, all ${com.example.data.offline.SacredLightCatalogMetrics.manuscriptsCount} complete multi-page manuscripts, an expanded ${com.example.data.offline.SacredLightCatalogMetrics.bibleHistoryChaptersCount}-chapter Bible History archive with full stories & Scripture/historical references, an expanded multi-faith glossary (${com.example.data.offline.SacredLightCatalogMetrics.glossaryTermsCount} terms spanning all perspectives), an expanded Earth Stewardship hub (${com.example.data.offline.SacredLightCatalogMetrics.earthStewardshipTopicsCount} topics including Environmental Science, Climate Change, Medicine & Healing educational overview, Clean Energy, Wildlife & Space), a wholesome Family, Home, Morals, Ethics, Self-Help & Self-Sufficient How-To Workshop (${com.example.data.offline.SacredLightCatalogMetrics.familyHowToGuidesCount} detailed guides with measurements/checklists + ${com.example.data.offline.SacredLightCatalogMetrics.familyHowToHandbooksCount} downloadable public-domain handbooks), an In-App Ebook Viewer for Gutenberg.org & Archive.org public-domain books, an AI One-of-a-Kind Custom Prayer Studio (online & offline), 4 immersive section visual themes (Cathedral-Museum Treasury, Cartoony Kids Garden, Cozy Library Journal & Majestic Creation Earth), weights & measures, ${com.example.data.offline.SacredLightCatalogMetrics.biblicalMapsCount} historical maps, and 10 multi-genre offline games are bundled locally on your device. Sacred Light contains NO third-party advertising SDKs and NEVER sells or rents personal data.",
            bodyEs = "Sacred Light ($PACKAGE_ID) es un compañero espiritual y familiar diseñado para funcionar sin conexión desde su instalación. Todas las ${com.example.data.offline.SacredLightCatalogMetrics.offlineBiblesCount} ediciones bíblicas offline, los 8 pilares del Corazón de la Fe (incluyendo Amor de Jesús, Dulía/Hiperdulía, Cristiano, Católico, Ecumenismo y los Nombres de Dios comenzando por El Elyon), perspectiva de Testigos de Jehová, oración, devocional y reflexión diaria rotativa en portada, 4,400+ santos, mártires, beatos y venerables offline, guía completa de Intercesores y Santos Patronos (${com.example.data.offline.SacredLightCatalogMetrics.intercessorPetitionsCount} peticiones con oraciones completas), ${com.example.data.offline.SacredLightCatalogMetrics.apparitionsCount} apariciones y ${com.example.data.offline.SacredLightCatalogMetrics.stigmataCount} estigmas, ${com.example.data.offline.SacredLightCatalogMetrics.novenasCount} Novenas, Rosarios y ${com.example.data.offline.SacredLightCatalogMetrics.prayersCount} Oraciones con Lector Pantalla Completa (A-/A+), Historias Clásicas e Infantiles (con relatos semanales auto-generados), Oraciones Infantiles y ${com.example.data.offline.SacredLightCatalogMetrics.kidsSingAlongSongsCount} Cantos completos con ${com.example.data.offline.SacredLightCatalogMetrics.playableInstrumentsCount} instrumentos en vivo, ${com.example.data.offline.SacredLightCatalogMetrics.hymnsCount} himnos, ${com.example.data.offline.SacredLightCatalogMetrics.midiWorksCount} obras MIDI, ${com.example.data.offline.SacredLightCatalogMetrics.standaloneTablatureCount} tablaturas y Estudio Creador de Música offline, 800+ obras de Arte y Reliquias, ${com.example.data.offline.SacredLightCatalogMetrics.manuscriptsCount} manuscritos completos, Historia de la Biblia (${com.example.data.offline.SacredLightCatalogMetrics.bibleHistoryChaptersCount} cap.), glosario multife (${com.example.data.offline.SacredLightCatalogMetrics.glossaryTermsCount} términos), guía ambiental (${com.example.data.offline.SacredLightCatalogMetrics.earthStewardshipTopicsCount} temas: Ciencia Ambiental, Cambio Climático, Medicina y Salud educativa, Energía Limpia y Espacio), el Taller Familiar y Guías Prácticas «Cómo Hacer» (${com.example.data.offline.SacredLightCatalogMetrics.familyHowToGuidesCount} guías detalladas + ${com.example.data.offline.SacredLightCatalogMetrics.familyHowToHandbooksCount} manuales descargables), el Visor de Ebooks integrado para Gutenberg.org y Archive.org, el Estudio de Oración Única con IA (online y offline), 4 ambientes visuales inmersivos, medidas, ${com.example.data.offline.SacredLightCatalogMetrics.biblicalMapsCount} mapas y 10 juegos offline funcionan localmente. Sacred Light NO contiene anuncios de terceros y NUNCA vende datos personales."
        ),
        PrivacyPolicySectionItem(
            titleEn = "2. Information Collected, Community Board, Prayers/Testimonies, Journal Sharing, AI Prayer Studio, Shared Music, Saved Ebooks & Cloud Sync",
            titleEs = "2. Información, Comunidad, Oraciones/Testimonios, Diario, Oraciones IA, Música, Ebooks y Nube",
            bodyEn = "• Local Data, User-Created Music, Weekly Stories, Saved AI Chats & Saved Ebooks/Handbooks (App-Private Storage Only): Your language, theme, accessibility settings, voice presets (including verified feminine English & Spanish Holy Mother Mary voices), custom game controls/avatar, custom tabs, original & downloaded songs created in the Music Creator Studio, weekly auto-generated Bible/Saint stories & cached public-domain story artwork, ebooks & self-sufficiency Home How-To handbooks you choose to download inside the app from Gutenberg.org/Archive.org (EPUB/TXT/HTML/PDF), bookmarks, homeschool progress, arcade scores, personal journal reflections (including AI Companion replies, full AI chat transcripts, custom AI prayers, or community prayers/writings you choose to save into your Journal), last-seen app version code (used locally to automatically show 'What's New' after updates), and Google Play Auto-Update preference are stored exclusively in app-private storage on your device with zero broad storage permissions.\n• Optional Auto-Moderated Faith Community Board, Prayers, Writings & Testimonies (Bidirectional With Journal), Shared Music Posts, Permanent Suggestions & Polls, Creator Email Alert & In-App Chat: Participating in the Community Bulletin Board, the Prayers, Writings & Testimonies board (where authenticated users publish original prayers, faith writings, testimonies, intercession requests & spiritual experiences—either composed directly or posted from their own Journal—and where users may download others' shared writings into their personal Journal or tap Amen), Community Shared Music (where users publish original songs with lyrics, instruments & tablature for inline audio preview and 1-tap offline download by other users), the permanent Feedback & Feature Petition Polls topic, Faith Fellowship Rooms, or 1-on-1 Direct Chat requires signing in with Google (no anonymous posting). Every topic, prayer/writing/testimony (including entries shared from Journal), shared song, feature suggestion, reply, and message passes an automated pre-upload safety filter BEFORE upload blocking sexual/explicit content, profanity, harassment, hate speech, personal contact info (PII), external spam links, and off-topic content. When posting a suggestion, you may optionally send a pre-filled notification email via your own email app directly to ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} (no background email is ever sent without your confirmation). Poll votes and Prayer Amen acknowledgments store only your authenticated UID and choice in Cloud Firestore. 1-on-1 Direct Chats are strictly restricted by Firebase Security Rules to the two participants only. You may delete your own posts, prayers/writings, shared songs, suggestions, or messages anytime.\n• Daily Earth, Science & Multi-Faith News, Weekly Public-Domain Art & Ebook/Handbook Fetches: When online, Sacred Light fetches public-access RSS/Atom feeds (including Catholic, Christian, Jewish, Islamic, Eastern, and Jehovah's Witnesses news sources) and article preview images over HTTPS/TLS with no ad tracking, plus public-domain book/handbook EPUB/TXT/HTML/PDF files, cover thumbnails, and Wikimedia/museum artwork from Gutenberg.org, Archive.org, Wikimedia Commons, and public museum APIs. 'Clear Cache' clears news cache while preserving Saved articles and your History log.\n• Optional Google Sign-In, Cloud Sync & Online AI Companion / Custom Prayer Studio: Google Sign-In is optional. Cloud sync stores only your basic identifier (ID, name, email) and synced journal/bookmarks privately in Cloud Firestore. Online AI queries (including Custom Prayer Studio parameters and optional weekly story drafting) travel over HTTPS/TLS via Firebase AI Logic (App Check) solely to generate content; offline mode runs locally on-device.",
            bodyEs = "• Datos locales, Música Propia, Historias Semanales, Chats IA y Ebooks/Manuales Guardados (Solo Almacenamiento Privado de la App): Tu idioma, tema, voces (incluyendo voces femeninas verificadas para Madre María en inglés y español), accesibilidad, canciones del Estudio Creador de Música, historias semanales, ebooks y manuales del Hogar descargados desde Gutenberg.org/Archive.org (EPUB/TXT/HTML/PDF), marcadores, progreso escolar, diario personal (incluyendo respuestas/chats de IA, oraciones personalizadas IA u oraciones de la Comunidad guardadas en tu Diario), última versión vista y preferencia de Auto-Actualización se guardan solo en almacenamiento privado de la app sin pedir permisos amplios.\n• Foro Comunitario, Oraciones, Escritos y Testimonios (Conexión Bidireccional con el Diario), Música Compartida, Sugerencias con Encuestas y Chat (Opcional): Participar en el Tablón, Oraciones, Escritos y Testimonios (donde usuarios autenticados publican oraciones propias, testimonios o entradas enviadas desde su Diario, y pueden descargar escritos de otros miembros a su Diario con 1 toque), Música Compartida, Sugerencias o Chat requiere iniciar sesión con Google y pasa un filtro automático previo que bloquea contenido sexual, explícito, groserías, acoso, datos personales (PII) y enlaces externos. Puedes eliminar tus publicaciones, oraciones o canciones cuando quieras.\n• Noticias Diarias, Arte Público Semanal y Manuales/Ebooks Gutenberg y Archive.org: Con conexión, la app consulta fuentes RSS/Atom públicas, portadas, manuales y libros de dominio público por HTTPS/TLS sin rastreo publicitario.\n• Nube y Estudio de Oración / Compañero IA Opcionales: Google Sign-In y Firebase AI Logic (con App Check) son opcionales; sin internet la app y el Estudio de Oración Única funcionan localmente."
        ),
        PrivacyPolicySectionItem(
            titleEn = "3. Device Permissions Used & Safe Updates",
            titleEs = "3. Permisos del Dispositivo y Actualizaciones Seguras",
            bodyEn = "• Microphone (RECORD_AUDIO): Optional. Used only when you actively tap voice input or hands-free conversation for speech-to-text. Audio is never recorded silently in the background or sold.\n• Approximate Location (ACCESS_COARSE_LOCATION): Optional. Used only when opening Local Churches to help find nearby parishes; never tracked in the background.\n• Notifications & Reboot Rescheduling (POST_NOTIFICATIONS, RECEIVE_BOOT_COMPLETED): Optional. Used exclusively to deliver the local daily prayer & revolving devotional reminder you enable and to re-schedule your local alarm after a device restart, time-zone change, or app update—never used for background tracking or marketing.\n• Internet (INTERNET): Used only for optional online AI (including weekly story generation), optional cloud sync, optional moderated Community Board, Prayers, Writings & Testimonies, Shared Music, Suggestion Polls & Chat, refreshing Daily Faith & Earth News public RSS feeds, downloading public-domain Gutenberg.org/Archive.org ebooks & Wikimedia/museum artwork, or opening external reference links.\n• Safe Google Play Updates Only & No Broad Storage Permissions: Sacred Light NEVER requests broad external storage access, exact-alarm abuse, or package-install permissions (never sideloads APKs); automatic and manual updates are handled exclusively through the official Google Play Store. Saved ebooks, weekly stories, and user-created songs live strictly inside app-private storage.",
            bodyEs = "• Micrófono (RECORD_AUDIO): Opcional. Se usa solo cuando activas el dictado por voz o conversación manos libres; nunca graba en segundo plano.\n• Ubicación aproximada (ACCESS_COARSE_LOCATION): Opcional. Se usa únicamente en Iglesias Locales para hallar parroquias cercanas.\n• Notificaciones y Reprogramación tras Reinicio (POST_NOTIFICATIONS, RECEIVE_BOOT_COMPLETED): Opcional, usado exclusivamente para enviar tu recordatorio diario local de oración/devocional y reprogramarlo tras reiniciar el dispositivo, cambiar zona horaria o actualizar la app.\n• Internet (INTERNET): Solo para funciones opcionales en línea, el Tablón, Oraciones/Testimonios, Música Compartida, Encuestas y Chat moderado, noticias RSS públicas, libros de dominio público de Gutenberg/Archive.org, arte público de museos o enlaces externos.\n• Solo Actualizaciones Oficiales de Google Play y Sin Permisos Amplios de Almacenamiento: Sacred Light NUNCA solicita permisos de instalación externa ni acceso amplio al almacenamiento; los ebooks guardados, historias semanales y canciones propias viven en almacenamiento privado de la app."
        ),
        PrivacyPolicySectionItem(
            titleEn = "4. Family, Children's Privacy, Wellness Disclaimer & Community Safety",
            titleEs = "4. Privacidad Familiar, Infantil, Aviso Educativo y Seguridad Comunitaria",
            bodyEn = "Sacred Light's cartoony, kid-friendly Kids Garden (stories including weekly Bible & Saint stories, kids prayers, 24 full sing-along songs with bouncing ball & 9 live playable instruments/tablature, 10 multi-genre offline games including Cartoony Bible Puzzles & Illustrated Quiz, K–6 homeschool lessons, and classic faith books) works 100% offline with zero behavioral advertising and no unmoderated chat. Children do not need an account to enjoy all kids content. The Earth Medicine & Wellness articles and Family/Home How-To guides (woodworking, welding, cooking, science projects, etc.) are provided strictly for general educational inspiration—always consult licensed professionals and follow proper safety gear & supervision. The separate Community Bulletin Board, Shared Music, Feature Petition Polls & Chat (found in Treasury, disabled in Kids-Only Mode) requires Google Sign-In and enforces strict pre-upload automated filtering against explicit, inappropriate, or off-topic content. Parents may email us anytime to review or delete any optional account data.",
            bodyEs = "El Jardín Infantil estilo cuento y caricatura de Sacred Light (cuentos incluyendo relatos semanales, oraciones para niños, 24 cantos completos con bolita saltarina y 9 instrumentos en vivo, 10 juegos offline, escuela K–6 y libros de fe) funciona 100% sin conexión, sin publicidad y sin chat abierto. Los artículos de Medicina/Salud y las guías prácticas del Hogar (carpintería, soldadura, cocina, experimentos) son estrictamente educativos: consulta siempre a profesionales calificados y usa equipo de seguridad y supervisión adulta. El Tablón Comunitario, Música Compartida, Encuestas y Chat están ocultos en Modo Solo Niños, requieren Google Sign-In y aplican auto-moderación estricta previa al envío."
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
            bodyEn = "All optional cloud traffic is encrypted in transit via HTTPS/TLS. You can erase all local data (including saved ebooks, weekly stories, and created/downloaded songs) at any time by clearing app storage or uninstalling Sacred Light, and you can delete your own Community Board posts, shared songs, suggestions, or chat messages directly inside the app. To permanently delete optional cloud-synced journal/bookmark data, community records, shared music posts, poll votes, and your Firebase account record, email ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} with the subject 'Sacred Light Data Deletion Request'—requests are completed within 30 days.",
            bodyEs = "Toda comunicación opcional en la nube viaja cifrada por HTTPS/TLS. Puedes borrar datos locales (incluyendo ebooks guardados, historias semanales y canciones creadas/descargadas) desinstalando la app y eliminar tus propias publicaciones, canciones compartidas, sugerencias o mensajes comunitarios dentro de la app. Para eliminar permanentemente tu cuenta, canciones compartidas, votos de encuestas o datos sincronizados en la nube, escribe a ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} con el asunto «Solicitud de Eliminación de Datos Sacred Light»."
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
