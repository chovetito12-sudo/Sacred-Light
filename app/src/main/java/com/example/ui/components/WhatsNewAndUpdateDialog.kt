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
            headlineEn = "4 Immersive Full-Section Visual Atmospheres (Cathedral-Museum Treasury, Cartoony Kids Garden, Cozy Library Journal & Majestic Creation Earth) + Synced Tutorial, Privacy Policy & Cross-Platform Web App Guide!",
            headlineEs = "¡4 Ambientes Visuales por Sección (Tesoro Catedral/Museo, Jardín Infantil de Caricatura, Diario Biblioteca y Tierra Creación Majestuosa) + Tutorial, Privacidad y Guía Web Multiplataforma!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Treasury: Gilded Cathedral, Museum & Illuminated Library Aesthetic",
                    titleEs = "Tesoro: Ambiente de Catedral, Museo y Biblioteca Iluminada",
                    detailEn = "Switching to Treasury transforms the entire section with warm limestone & antique parchment tones, custom Gothic lancet arches & rose-window artwork, serif museum headings, and candlelight dark mode!",
                    detailEs = "Al entrar a Tesoro, toda la sección se viste de piedra catedralicia, pergamino dorado, arcos góticos y rosetón dibujados a mano, tipografía serif de museo y modo nocturno a luz de vela."
                ),
                ReleaseHighlightItem(
                    titleEn = "Kids Garden: Joyful Cartoony Storybook World",
                    titleEs = "Jardín Infantil: Mundo Alegre de Cuento y Caricatura",
                    detailEn = "The entire Kids Garden now bursts with bright sky-blue, sunshine yellow & meadow green colors, chunky storybook corners, and an illustrated smiling sun, pastel rainbow, fluffy clouds & rolling hills backdrop.",
                    detailEs = "Todo el Jardín Infantil cobra vida con cielo azul, sol sonriente, arcoíris pastel, nubes esponjosas, colinas verdes y tarjetas redondeadas estilo cuento ilustrado."
                ),
                ReleaseHighlightItem(
                    titleEn = "Journal: Cozy Wooden Library & Private Scriptorium",
                    titleEs = "Diario: Acogedora Biblioteca de Madera y Scriptorium Privado",
                    detailEn = "Personal reflections & bookmarks now sit inside a quiet mahogany & banker's-lamp green library complete with subtle bookshelves, warm reading-lamp glow, lined vellum paper & a crimson bookmark ribbon.",
                    detailEs = "Tus reflexiones y marcadores viven ahora en una cálida biblioteca de madera con estanterías, luz tenue de lámpara de lectura, papel rayado de pergamino y listón marcador."
                ),
                ReleaseHighlightItem(
                    titleEn = "Earth, Science & Space: God's Majestic Creation + Synced Tutorial & Privacy",
                    titleEs = "Tierra, Ciencia y Espacio: La Majestuosa Creación de Dios + Tutorial y Privacidad",
                    detailEn = "Earth Stewardship & the Earth News desk glow with emerald forest, ocean teal, alpine mountain peaks, dawn skies & twinkling stars (Psalm 19:1 & 104:24). Tutorial & Privacy Policy are fully synced, plus a complete Web App Guide (docs/WEB_APP_CROSS_PLATFORM_GUIDE.md) for Android, iOS, Windows & Linux browsers!",
                    detailEs = "Cuidado de la Tierra y Noticias Ambientales brillan con montañas, aurora, bosques esmeralda, océanos y estrellas (Salmos 19 y 104). Tutorial y Privacidad actualizados al 100%, más la Guía para crear la Web App multiplataforma."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 22,
            versionName = "22.0",
            headlineEn = "Ecumenism Pillar, 9-Instrument Sing-Along & Full Songs, 4,400+ Offline Saints & Santoral, and Per-Bead Rosary / Per-Day Novena Artwork!",
            headlineEs = "¡Ecumenismo, 9 Instrumentos y Canciones Completas, 4,400+ Santos y Santoral Offline, y Arte Único por Cuenta del Rosario y por Día de Novena!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Ecumenism Added to the Heart of the Faith Primer",
                    titleEs = "Ecumenismo Añadido al Corazón de la Fe en Portada",
                    detailEn = "The front-of-app Heart of the Faith guide now includes Ecumenism right after Catholic—explaining Christ's prayer 'that they may all be one' (John 17:21) and respectful Christian unity.",
                    detailEs = "La guía del Corazón de la Fe en portada ahora incluye el Ecumenismo justo después de Católico, explicando la oración de Jesús «que todos sean uno» (Jn 17, 21)."
                ),
                ReleaseHighlightItem(
                    titleEn = "9-Instrument Switcher & Full Multi-Verse Sing-Along Songs",
                    titleEs = "Selector de 9 Instrumentos y Canciones Completas para Cantar",
                    detailEn = "Switch live between Acoustic Guitar, Ukulele, Grand Piano, Pipe Organ, Celestial Harp, Choir Strings, Woodwind Flute, Mandolin/Lute, and Bell Carillon—changing BOTH audio playback and instrument-adapted tablature across all 24 full multi-verse kids sing-along songs and Universal Tablature Studio!",
                    detailEs = "Cambia en vivo entre Guitarra, Ukelele, Piano, Órgano, Arpa, Cuerdas, Flauta, Mandolina y Campanas—actualizando tanto el sonido como la tablatura en las 24 canciones infantiles completas y el Estudio de Tablaturas."
                ),
                ReleaseHighlightItem(
                    titleEn = "4,400+ Offline Saints, Martyrs, Blessed & Venerables (Including Modern Witnesses)",
                    titleEs = "4,400+ Santos, Mártires, Beatos y Venerables Offline (Incluyendo Testigos Modernos)",
                    detailEn = "Expanded the offline Compendium, Daily Santoral & Chronological Timeline with 65+ newly authored 19th–21st-century contemporary saints/blessed/venerables PLUS all 4,000+ historical witnesses—each with full bilingual story, patronage, feast day, voice narration, and bundled artwork.",
                    detailEs = "Expandimos el Compendio, Santoral Diario y Cronología con más de 65 santos, beatos y venerables contemporáneos más los 4,000+ testigos históricos completos offline con historia, patronazgo, audio y retrato."
                ),
                ReleaseHighlightItem(
                    titleEn = "Author-Matched Prayer Art, Per-Bead Rosary Mystery Art & Per-Day Novena Art",
                    titleEs = "Arte por Autor en Oraciones, Imagen Única por Cuenta del Rosario y por Día de Novena",
                    detailEn = "Every Prayer, Consecration, Chaplet & Novena now matches artwork to its original author saint or subject; every individual Rosary bead (12 per decade across all 20 Mysteries) shows a NEW mystery painting + meditation cue; and every Novena displays a distinct artwork for each of Days 1–9!",
                    detailEs = "Cada Oración, Consagración, Coronilla y Novena muestra arte acorde a su santo autor o tema; cada cuenta individual del Rosario cambia a una obra distinta de su Misterio; y cada Novena presenta un arte único para cada Día del 1 al 9."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 21,
            versionName = "21.0",
            headlineEn = "Natural Voices, 120 Synced Offline Bibles, Restored Museum & Relics, Huge Spanish/MIDI Library & Overhauled Multi-Genre Games!",
            headlineEs = "¡Voces Naturales, 120 Biblias Offline, Museo y Reliquias Restaurados, Gran Biblioteca en Español/MIDI y Juegos Renovados!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Strict EN/ES Voices & 8 Warm, Fluid, Soothing Holy Mother Mary Voices",
                    titleEs = "Voces Verificadas (EN/ES) y 8 Voces Cálidas y Fluidas para Madre María",
                    detailEn = "Fixed EN & ES voice gender selection so Jesus & St. Juan Diego always speak in warm masculine voices, while Holy Mother Mary offers 8 fluid, natural, soothing feminine voices (preferring Neural2/WaveNet natural voices with smoother cadence).",
                    detailEs = "Jesús y San Juan Diego hablan siempre con voces masculinas verificadas en Español e Inglés, y Madre María ofrece 8 voces femeninas cálidas, suaves y fluidas sin sonido robótico."
                ),
                ReleaseHighlightItem(
                    titleEn = "120 Synced Offline Bibles & Complete Multi-Page Manuscripts",
                    titleEs = "120 Biblias Sincronizadas Offline y 18 Manuscritos Completos",
                    detailEn = "Every screen (Tutorial, Bibles Tab & Translations Tab) now stays in sync with all 120 offline Bible editions ready right from install—plus all 18 ancient manuscripts & codices with complete multi-page folios offline.",
                    detailEs = "Todas las 120 ediciones bíblicas están sincronizadas y disponibles 100% offline sin descargas, junto con los 18 manuscritos antiguos completos página por página."
                ),
                ReleaseHighlightItem(
                    titleEn = "Restored Grand Art Museum & Relics + Real News & Book Thumbnails + Large-Font Prayer Reader",
                    titleEs = "Museo y Reliquias Restaurados + Fotos Reales en Noticias/Libros + Lector Letra Grande",
                    detailEn = "Restored 800+ offline artworks & live museum pagination across Holy Mother Mary, Jesus, Our Father, Holy Spirit, The Saints, Earth, Relics, Statues, Paintings, Icons & Cathedrals; added real article photos, real Gutenberg/Archive cover thumbnails, unique non-repeating story art, and a Fullscreen Large-Font Prayer/Rosary/Novena Reader (A-/A+).",
                    detailEs = "Restauramos 800+ obras offline y miles en vivo en pestañas dedicadas (María, Jesús, Padre, Espíritu, Santos, Tierra y Reliquias), fotos reales en noticias, portadas de libros, arte único sin repeticiones y Lector de Oraciones en Pantalla Completa con letra grande (A-/A+)."
                ),
                ReleaseHighlightItem(
                    titleEn = "32+ Spanish Hymns, 68+ Offline MIDIs, 46+ Tablatures & Creator Suggestion Email Alerts",
                    titleEs = "32+ Himnos en Español, 68+ MIDIs, 46+ Tablaturas y Aviso de Sugerencias por Correo",
                    detailEn = "Massive offline expansion of beloved Spanish Catholic/Christian hymns, 68+ MIDI compositions & 46+ guitar/piano tabs—plus automatic email alerts to chovetito12@gmail.com when users post suggestions in the Message Board.",
                    detailEs = "Gran expansión offline de himnos en Español, 68+ obras MIDI y 46+ tablaturas, además de notificación por correo a chovetito12@gmail.com cuando alguien publique una sugerencia."
                ),
                ReleaseHighlightItem(
                    titleEn = "Overhauled Fullscreen Multi-Genre Games + Colorful Cartoony Bible Puzzles & Illustrated Quiz",
                    titleEs = "Juegos Pantalla Completa sin Cortes + Rompecabezas y Quiz Bíblico de Caricatura",
                    detailEn = "Fixed landscape top cut-off and next-level stuck directional buttons; replaced portrait backdrops with 5-layer scrolling parallax worlds & living top-down biomes; enlarged story-matched textured heroes; added Metroidvania, Roguelite, Platformer & Strategy mechanics PLUS Cartoony Bible Story Puzzles & 12-story Illustrated Cartoony Quiz!",
                    detailEs = "Corregimos el corte en horizontal y el botón trabado al cambiar de nivel; añadimos paisajes en 5 capas con paralaje, héroes más grandes acordes a cada historia, mecánicas Metroidvania/Roguelite/Estrategia, y los nuevos Rompecabezas y Quiz Bíblico de Caricatura."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 20,
            versionName = "20.0",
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
                    titleEn = "Automatic 'What's New' Update Showcase & Google Play Auto-Update Option",
                    titleEs = "Novedades Automáticas y Actualización Automática vía Google Play",
                    detailEn = "Whenever Sacred Light is updated, you automatically see a clear summary of all new features, plus a safe Google Play Auto-Update option inside Studio Settings.",
                    detailEs = "Cada vez que Luz Sagrada se actualice verás un resumen de novedades y podrás activar la actualización automática segura desde Google Play."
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
