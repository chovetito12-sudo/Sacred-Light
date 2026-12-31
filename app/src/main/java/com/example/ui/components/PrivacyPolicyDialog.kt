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
    const val EFFECTIVE_DATE_EN = "Effective Date: December 31, 2026"
    const val EFFECTIVE_DATE_ES = "Fecha de vigencia: 31 de diciembre de 2026"
    const val PACKAGE_ID = "com.aistudio.sacredlight.vkpqrm"

    val sections: List<PrivacyPolicySectionItem> = listOf(
        PrivacyPolicySectionItem(
            titleEn = "1. Offline-First, Faith-Inspired Mission & Zero-Ads Commitment",
            titleEs = "1. Compromiso Sin Conexión, Misión Inspirada en la Fe y Cero Anuncios",
            bodyEn = "Sacred Light ($PACKAGE_ID) is a spiritual, educational, and family companion inspired by God, Jesus Christ, and the Holy Spirit. It is designed to enrich your study, prayer, and daily peace—and does NOT substitute your personal communication with your local church or congregation, nor your personal living relationship with God, Jesus, or the Holy Spirit. All ${com.example.data.offline.SacredLightCatalogMetrics.offlineBiblesCount} synced offline World Bible editions (including global languages & natural 'chapter X, verse Y' audio reading), the 4-Tab Deep Scripture Study Suite (all ${com.example.data.offline.SacredLightCatalogMetrics.scriptureBooksStudyCount} Old & New Testament Books Study, Guided 4-Step Lectio Divina, ${com.example.data.offline.SacredLightCatalogMetrics.biblicalLexiconCount} Hebrew & Greek Biblical Lexicon entries & ${com.example.data.offline.SacredLightCatalogMetrics.biblicalCovenantsCount} Biblical Covenants), the ${com.example.data.offline.SacredLightCatalogMetrics.multiFaithTraditionsCount}-Tradition All Faiths & Traditions Hub (Universal Christian, Catholic, Eastern Orthodox, Ethiopian Orthodox, Protestant, Anglican, Baptist/Pentecostal, Lutheran/Methodist, Restoration LDS/JW & Jewish/Interfaith), the 8-pillar Heart of the Faith guide (including Ecumenism & 222 Sacred Names of God starting with El Elyon), Jehovah's Witnesses faith & perspective references, the Front-Page Quick-Launch Sanctuary Hub, Revolving Daily Prayer/Devotional/Reflection AND Daily Gospel Reading & Reflection (${com.example.data.offline.SacredLightCatalogMetrics.dailyGospelReadingsCount} days), the Angels Sanctuary (${com.example.data.offline.SacredLightCatalogMetrics.angelChoirsCount} Choirs, ${com.example.data.offline.SacredLightCatalogMetrics.namedAngelsCount} Named Angels, ${com.example.data.offline.SacredLightCatalogMetrics.unnamedAngelsCount} Unnamed Biblical Angels & ${com.example.data.offline.SacredLightCatalogMetrics.angelArtworksCount} Matched Classical Paintings), ${com.example.data.offline.SacredLightCatalogMetrics.sectionLiaisonsCount} optional removable Section Liaisons, 4 tailored visual atmospheres (Cathedral-Museum Library Treasury, Cartoony Kids Garden, Cozy Library Journal, and Majestic Creation Earth) plus Whole-App Colorful Cartoony Kids Mode, Universal Fullscreen Mode & Landscape Rotation, and 5 optional Web App companion themes, the Complete 4-Part Catholic Catechism (CCC §§ 1–2865 across ${com.example.data.offline.SacredLightCatalogMetrics.fullCatechismSectionsCount} sections) deep-linked to 4 Sacraments Prep, 4,400+ to 4,600+ offline saints, martyrs, blessed & venerables, Sacred Relics & Shrines (${com.example.data.offline.SacredLightCatalogMetrics.relicsAndShrinesCount}), 36 Known & Lesser-Known Sacred Amulets, Medals & Blessed Holy Items, Great Sacred Authors & Translators (${com.example.data.offline.SacredLightCatalogMetrics.greatAuthorsCount}), Bible Translation & Four-Senses Guides (${com.example.data.offline.SacredLightCatalogMetrics.bibleTranslationsGuidesCount}), Intercessors & Patron Saints (${com.example.data.offline.SacredLightCatalogMetrics.intercessorPetitionsCount} petitions), ${com.example.data.offline.SacredLightCatalogMetrics.apparitionsCount} apparitions & ${com.example.data.offline.SacredLightCatalogMetrics.stigmataCount} stigmata, complete Original-Language Prayer Reader (Koine Greek, Aramaic, Biblical Hebrew RTL, Nahuatl, Polish, French, Italian, Castilian, Portuguese, Old Irish & Ecclesiastical Latin) with 6 Solemn Latin Consecrations & Latin Treasury across all Novenas (${com.example.data.offline.SacredLightCatalogMetrics.novenasCount}), Rosaries (${com.example.data.offline.SacredLightCatalogMetrics.additionalRosariesAndChapletsCount}), Prayers (${com.example.data.offline.SacredLightCatalogMetrics.prayersCount}) & Consecrations (${com.example.data.offline.SacredLightCatalogMetrics.consecrationsCount}), Classical & 66 Kids Stories (plus 48 Illustrated Kids Bible Stories & Angels, ${com.example.data.offline.SacredLightCatalogMetrics.kidsAnimatedMoviesCount} Offline Animated Kids Movies, ${com.example.data.offline.SacredLightCatalogMetrics.kidsMiniEbooksCount} Kids Mini-Ebooks, ${com.example.data.offline.SacredLightCatalogMetrics.kidsCraftsCount} Family Crafts, ${com.example.data.offline.SacredLightCatalogMetrics.kidsInteractiveExercisesCount} Kids Quizzes, Fullscreen Offline Kids Art Studio with 50 Sacred Coloring Pages & 14 Art Tools, Interactive Kids Music Studio with 7 Playable Instruments, Singing Character Voices, Live Mic+Instrument Recording, FX Rack, 96 Preset Songs & Kids 64-Step MIDI Sequencer, plus 3 Smooth 2.5D Faith Racing Games & 8 Built-In 60fps Faith Arcade Games = 31 Total Kids Games with Touch/Multi-Gamepad support), 28 Kids Sing-Along Songs, 52 Real Choir & Symphony Orchestra recordings + 9 ad-free 24/7 Live Sacred Radio Stations, 61+ Ad-Free Family Cinema videos, ${com.example.data.offline.SacredLightCatalogMetrics.musicCreatorDossiersCount} Composer Dossiers & ${com.example.data.offline.SacredLightCatalogMetrics.extraInstrumentChordsCount} Ukulele/Mandolin/Piano Chords, 4-Track 18-Instrument MIDI Sequencer, Orchestral Arranger & Music Creator Studio (.MID export), 2,564+ Grand Sacred Art Museum works (including 1,413+ Cleveland Museum of Art CC0 works), ${com.example.data.offline.SacredLightCatalogMetrics.manuscriptsCount} complete manuscripts & codices, ${com.example.data.offline.SacredLightCatalogMetrics.bibleHistoryChaptersCount}-chapter Bible History, Multi-Faith Glossary (${com.example.data.offline.SacredLightCatalogMetrics.glossaryTermsCount} terms), Earth Stewardship, Herbal Medicine & Climate Change (${com.example.data.offline.SacredLightCatalogMetrics.earthStewardshipTopicsCount} topics), Family & Home How-To Workshop (${com.example.data.offline.SacredLightCatalogMetrics.familyHowToGuidesCount} guides + ${com.example.data.offline.SacredLightCatalogMetrics.familyHowToHandbooksCount} handbooks), In-App Ebook Viewer, 42 Articulate Lip-Synced 0.8× ASL/LSM Sign Language Avatars with Distinct Preset Voices, AI One-of-a-Kind Custom Prayer Studio, K–6 Homeschool (7 Grades × 8 Subjects = 224+ Lessons, 8 Visual Diagrams, 36-Week Scope & Offline PDF Export), Selective Offline Sanctuary Downloader (Yes/No per section & EN/ES/Both), and Printable 8.5×11 Bilingual QR Flyer are built offline-first. Sacred Light contains NO third-party advertising SDKs and NEVER sells or rents personal data.",
            bodyEs = "Sacred Light ($PACKAGE_ID) es un compañero espiritual, educativo y familiar inspirado por Dios, Jesucristo y el Espíritu Santo. No sustituye tu comunicación personal con tu iglesia o congregación local ni tu experiencia viva y personal con Dios, Jesús o el Espíritu Santo. Incluye ${com.example.data.offline.SacredLightCatalogMetrics.offlineBiblesCount} Biblias Mundiales offline, Lector en Idioma Original en todas las Oraciones/Rosarios/Novenas/Consagraciones + 6 Consagraciones Solemnes en Latín, 36 Amuletos Sagrados en el Gran Museo (2,564+ obras), Escuela K–6 (8 materias, 224+ lecciones, 8 Diagramas Visuales y exportación PDF offline), Estudio de Arte Infantil (50 páginas y 14 herramientas), Estudio Musical Infantil (7 instrumentos, Voces Cantantes, grabadora Mic+Instrumento, 96 canciones y Secuenciador de 64 pasos), 3 Carreras 2.5D de Fe y 8 Arcade 60fps (31 juegos infantiles), 42 Avatares ASL/LSM con lip-sync y voces únicas, 61+ Videos de Cine Familiar sin anuncios, 52 Coros Reales, Acceso Rápido en Portada, Descargador Selectivo Offline (Sí/No y EN/ES/Ambos) y Folleto Bilingüe Imprimible con QR. Sacred Light NO contiene anuncios de terceros y NUNCA vende datos personales."
        ),
        PrivacyPolicySectionItem(
            titleEn = "2. Information Collected, Kids Art & Music Studios, Offline PDFs, Kindness Community Board & Cloud Sync",
            titleEs = "2. Información, Estudios de Arte y Música Infantil, PDFs Offline, Tablón de Bondad y Nube",
            bodyEn = "• Local Data, Saved AI Chats, Kids Art & Music Studios, Offline Homeschool PDFs, Audio/Ebooks, MIDI Arrangements, Sign Avatar & Liaison Preferences (App-Private Storage Only): Your language, Saved AI Chats & Custom Prayers, Selective Offline Sanctuary choices (Yes/No per section & EN/ES/Both), theme, Section Liaison toggles, chosen Sign Language Avatar & 0.8× sync preference, voice presets, custom game controls & Arcade/Racing high scores, Kids Art Studio paintings & exported PNGs (shared safely via Android FileProvider), offline K–6 Homeschool PDFs (Teacher Guide, Student Workbook & Diagrams Atlas exported strictly via Android FileProvider), Kids Music Studio local voice/instrument takes, original & downloaded songs, 4-track MIDI arrangements & Standard .MID files, public-domain offline MP3/OGG real choir & symphony recordings, weekly auto-generated stories, Gutenberg.org/Archive.org ebooks & Home How-To handbooks, bookmarks, homeschool progress, personal journal reflections, local Printable Bilingual QR Flyer generation (100% offline), last-seen What's New version code, Google Play Auto-Update preference, and reminder schedule are stored exclusively in app-private storage with zero broad storage permissions.\n• Optional Real-Time Auto-Moderated Kindness Community Board, Kids Artwork Gallery, Prayers, Writings & Testimonies (Web + Android), Shared Music, Suggestions, Polls & Chat: Participating requires signing in with Google (no anonymous posting). Public author names automatically strip email addresses so your email is never exposed publicly. Every post, Kids Artwork share, encouragement note, prayer/writing/testimony, shared song, feature suggestion, reply, and chat message passes our offline bilingual Kindness & Anti-Bullying Engine BEFORE upload—blocking insults, teasing, body/art shaming, leetspeak/spaced evasions, ALL-CAPS shouting, sexual/explicit content, profanity, devils/demons/hell/occult themes, harassment, hate speech, personal contact info (PII), and external spam links while gently coaching users with 1 Thessalonians 5:11. Users may also locally Hide posts or submit confidential moderation reports (/communityReports, readable only by moderators). Poll votes and Amen toggles store only your authenticated UID in Cloud Firestore. 1-on-1 Direct Chats are strictly restricted by Firebase Security Rules to the two participants only. You may delete your own posts, encouragements, prayers/writings, shared songs, suggestions, or messages anytime.\n• Daily News, Cleveland Museum CC0 Art, Ad-Free Family Cinema (Internet Archive, Wikimedia & youtube-nocookie.com), Real Sacred MP3/OGG Recordings & Ebooks/Handbooks: When online, Sacred Light fetches public-access RSS/Atom feeds, Cleveland Museum of Art Open Access CC0 art, privacy-enhanced educational video embeds, and public-domain books, handbooks, artwork, and Archive.org/Wikimedia sacred audio over HTTPS/TLS with zero ad tracking.\n• Optional Google Sign-In, Cloud Sync & Online AI Companion / Custom Prayer Studio: Google Sign-In is optional. Cloud sync stores only your basic identifier (ID, name, email) and synced journal/bookmarks privately in Cloud Firestore. Online AI queries travel over HTTPS/TLS via Firebase AI Logic (App Check) solely to generate content; offline mode runs locally on-device.",
            bodyEs = "• Datos Locales, Estudios de Arte y Música Infantil, PDFs Escolares Offline, Audio/Ebooks y Preferencias (Solo Almacenamiento Privado): Tu idioma, selección offline Sí/No por sección, tema, visibilidad de los 9 Guías, Avatar de Lengua de Señas, voces, puntajes Arcade/Carreras, dibujos del Estudio de Arte Infantil (PNG vía Android FileProvider), PDFs escolares K–6 (vía Android FileProvider), grabaciones locales del Estudio Musical Infantil, canciones propias, arreglos MIDI (.MID), grabaciones de 52 coros, ebooks, manuales, marcadores, progreso escolar, diario personal y Folleto QR (100% offline) se guardan únicamente en almacenamiento privado sin permisos amplios.\n• Tablón Comunitario de Bondad en Tiempo Real (Web + Android), Arte Infantil, Oraciones, Música Compartida, Encuestas y Chat (Opcional): Requiere Google Sign-In (sin anonimato). Los nombres públicos omiten automáticamente tu correo electrónico. Cada publicación pasa nuestro Motor Bilingüe de Bondad y Anti-Acoso ANTES de subirse (1 Tesalonicenses 5:11). Puedes ocultar, reportar o borrar tus propias publicaciones en cualquier momento.\n• Noticias, Cleveland CC0, Cine Familiar sin Anuncios, Coros MP3 y Ebooks: Con conexión, la app consulta contenido educativo y de dominio público por HTTPS/TLS sin rastreo publicitario.\n• Nube y Estudio de Oración / Compañero IA Opcionales: Google Sign-In y Firebase AI Logic (App Check) son opcionales; sin internet todo funciona localmente."
        ),
        PrivacyPolicySectionItem(
            titleEn = "3. Device Permissions Used & Safe Updates",
            titleEs = "3. Permisos del Dispositivo y Actualizaciones Seguras",
            bodyEn = "• Microphone (RECORD_AUDIO): Optional and requested at runtime only when you actively tap voice input, hands-free conversation, or the Kids Music Studio live microphone + instrument recorder. Local musical recordings remain exclusively inside app-private storage (never uploaded automatically, never recorded silently in the background, and never sold).\n• Approximate Location (ACCESS_COARSE_LOCATION): Optional. Used only when opening Local Churches to help find nearby parishes; never tracked in the background.\n• Notifications & Reboot Rescheduling (POST_NOTIFICATIONS, RECEIVE_BOOT_COMPLETED): Optional. Used exclusively to deliver the local daily prayer & revolving devotional reminder you enable and to re-schedule your local alarm after a device restart, time-zone change, or app update—never used for background tracking or marketing.\n• Internet (INTERNET): Used only for optional online AI, optional cloud sync, optional moderated Kindness Community Board, refreshing Daily News RSS feeds, Cleveland Museum of Art CC0 live search, streaming/caching 61+ Ad-Free Family Cinema & 52 Real Choir recordings, downloading public-domain Gutenberg.org/Archive.org ebooks & handbooks, or opening strictly moderated external educational links.\n• Safe Google Play Auto-Update Only & No Broad Storage Permissions: Sacred Light NEVER requests broad external storage access, exact-alarm abuse, or package-install permissions (never sideloads APKs); automatic and manual updates are handled exclusively through the official Google Play Store. Saved Kids Art PNGs, K–6 Homeschool PDFs, Kids Music recordings, ebooks, offline MP3s, weekly stories, and user-created songs live strictly inside app-private storage.",
            bodyEs = "• Micrófono (RECORD_AUDIO): Opcional y solicitado en tiempo de ejecución únicamente al activar dictado por voz, conversación manos libres o la grabadora de voz + instrumento del Estudio Musical Infantil. Las tomas musicales permanecen en almacenamiento privado de la app y nunca se graban en segundo plano.\n• Ubicación aproximada (ACCESS_COARSE_LOCATION): Opcional. Se usa únicamente en Iglesias Locales para hallar parroquias cercanas.\n• Notificaciones y Reprogramación tras Reinicio (POST_NOTIFICATIONS, RECEIVE_BOOT_COMPLETED): Opcional, usado exclusivamente para enviar tu recordatorio diario local de oración.\n• Internet (INTERNET): Solo para funciones opcionales en línea, el Tablón de Bondad moderado, noticias RSS públicas, búsqueda Cleveland CC0, 61+ videos familiares sin anuncios, 52 coros reales, ebooks/manuales de dominio público o enlaces educativos moderados.\n• Solo Actualizaciones Oficiales de Google Play y Sin Permisos Amplios de Almacenamiento: Sacred Light NUNCA solicita acceso amplio al almacenamiento ni permisos de instalación externa; todos los PNG, PDFs escolares, tomas de audio y ebooks viven en almacenamiento privado de la app."
        ),
        PrivacyPolicySectionItem(
            titleEn = "4. Family, Children's Privacy, Curated Safe Games Portal, Wellness Disclaimer & Community Safety",
            titleEs = "4. Privacidad Familiar, Infantil, Portal de Juegos Seguro, Aviso Educativo y Seguridad",
            bodyEn = "Sacred Light's Whole-App Colorful Cartoony Kids Mode & Kids Garden (with optional Infant Jesus voice & avatar, 66 Bible & Saint stories with full-story character read-aloud, 12 Offline Animated Kids Movies, 12 Kids Mini-Ebooks, 12 Family Crafts, 16 Interactive Kids Quizzes, Fullscreen Offline Kids Art Studio with 50 Sacred Coloring Pages & 14 Tools, Interactive Kids Music Studio with 7 Playable Instruments, Singing Character Voices, Local Mic Recorder & 96 Preset Songs + Kids 64-Step Sequencer, kids prayers, 28 full sing-along songs with bouncing ball & 9 live playable instruments/tablature, 31 offline kids games including 3 smooth 2.5D Faith Racing games & 8 built-in 60fps Faith Arcade games with Touch & Multi-Gamepad support, 224+ K–6 homeschool lessons across 8 subjects with 8 Visual Diagrams, Offline PDF Export & St. Thérèse Liaison, and classic faith books) works 100% offline with zero behavioral advertising and no unmoderated chat. When Kids Mode is active, adult-oriented tabs and Community Board posting are automatically hidden. Children do not need an account to enjoy all kids content. Our optional Free Family Browser Games portal permanently excludes GameJolt and applies a strict pre-display safety moderator to itch.io family/wholesome/educational/music listings that blocks 18+, sexual/NSFW content, violence, horror, devils, demons, hell, occult themes, and profanity. The Earth Medicine & Wellness articles and Family/Home How-To guides & diagrams are provided strictly for general educational inspiration—always consult licensed professionals and follow proper safety gear & supervision. The separate Kindness Community Board, Kids Artwork Gallery, Shared Music, Feature Petition Polls & Chat requires Google Sign-In, strips email addresses from public display names, and enforces strict pre-upload anti-bullying & safety filtering. Parents may email us anytime to review or delete any optional account data.",
            bodyEs = "El Modo Infantil Caricatura en toda la app y el Jardín Infantil de Sacred Light (con 66 cuentos con lectura completa, 12 Películas Animadas Offline, 12 Mini-Ebooks, 12 Manualidades Familiares, 16 Retos Interactivos, Estudio de Arte Infantil con 50 páginas y 14 herramientas, Estudio Musical Infantil con 7 instrumentos, Voces Cantantes, grabadora local y 96 canciones + Secuenciador 64 pasos, 28 cantos con bolita saltarina y 9 instrumentos, 31 juegos offline incluyendo 3 Carreras 2.5D y 8 Arcade 60fps con soporte Táctil y Multi-Gamepad, 224+ lecciones K–6 en 8 materias con 8 Diagramas Visuales y exportación PDF offline) funciona 100% sin conexión, sin publicidad y sin chat abierto. Nuestro portal opcional de juegos web familiares excluye permanentemente a GameJolt y filtra estrictamente itch.io contra 18+, contenido sexual, violencia, terror, diablos, demonios, infierno, ocultismo y groserías."
        ),
        PrivacyPolicySectionItem(
            titleEn = "5. External Reference, Museum, Cinema & Moderated Game Links",
            titleEs = "5. Enlaces Externos de Referencia, Museo, Cine y Juegos Moderados",
            bodyEn = "When you tap optional external links (such as Project Gutenberg at gutenberg.org, Internet Archive at archive.org, Cleveland Museum of Art Open Access CC0, privacy-enhanced educational youtube-nocookie.com videos, strictly moderated family-safe itch.io pages [GameJolt permanently removed], Wikipedia saint biographies, environmental & space organizations like NASA/WWF/IUCN, or original news publisher articles), your device's web browser opens those third-party sites under their respective privacy policies.",
            bodyEs = "Al pulsar enlaces externos opcionales (como Project Gutenberg en gutenberg.org, Internet Archive en archive.org, Cleveland Museum of Art CC0, videos educativos en youtube-nocookie.com, páginas familiares estrictamente moderadas de itch.io [GameJolt eliminado permanentemente], Wikipedia, NASA/WWF o fuentes de noticias), tu navegador abre dichos sitios bajo sus propias políticas de privacidad."
        ),
        PrivacyPolicySectionItem(
            titleEn = "6. Data Security & Account Deletion",
            titleEs = "6. Seguridad y Eliminación de Datos",
            bodyEn = "All optional cloud traffic is encrypted in transit via HTTPS/TLS. You can erase all local data (including Kids Art Studio paintings, saved ebooks, cached choirs, weekly stories, and created/downloaded songs) at any time by clearing app storage or uninstalling Sacred Light, and you can delete your own Community Board posts, encouragements, shared songs, suggestions, or chat messages directly inside the app. To permanently delete optional cloud-synced journal/bookmark data, community records, shared music posts, poll votes, and your Firebase account record, email ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} with the subject 'Sacred Light Data Deletion Request'—requests are completed within 30 days.",
            bodyEs = "Toda comunicación opcional en la nube viaja cifrada por HTTPS/TLS. Puedes borrar datos locales (incluyendo dibujos del Estudio de Arte Infantil, ebooks, coros en caché, historias semanales y canciones) desinstalando la app y eliminar tus propias publicaciones, ánimos, canciones compartidas, sugerencias o mensajes comunitarios dentro de la app. Para eliminar permanentemente tu cuenta y datos sincronizados en la nube, escribe a ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL} con el asunto «Solicitud de Eliminación de Datos Sacred Light»."
        ),
        PrivacyPolicySectionItem(
            titleEn = "7. Contact Developer Support & Official Web App",
            titleEs = "7. Contacto, Soporte y App Web Oficial",
            bodyEn = "Developer Email: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}\nOfficial Web App: ${AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL}\nDeveloper Facebook: ${AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL}\nOnline Privacy Policy (GitHub Pages): ${AppUpdateAndSupportHelper.OFFICIAL_PRIVACY_POLICY_URL}\nGitHub Repository: ${AppUpdateAndSupportHelper.OFFICIAL_GITHUB_REPO_URL}\nPackage Name: $PACKAGE_ID",
            bodyEs = "Correo del desarrollador: ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}\nApp Web Oficial: ${AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL}\nFacebook del desarrollador: ${AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL}\nPolítica de Privacidad en línea (GitHub Pages): ${AppUpdateAndSupportHelper.OFFICIAL_PRIVACY_POLICY_URL}\nRepositorio GitHub: ${AppUpdateAndSupportHelper.OFFICIAL_GITHUB_REPO_URL}\nPaquete: $PACKAGE_ID"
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
