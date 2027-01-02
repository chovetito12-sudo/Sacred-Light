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
            headlineEn = "Sacred Light v38.0 Grand Universal Archive & Enchanted Offline Sanctuary: 34,250+ Offline Saints, Blessed, Martyrs & Venerables (Centuries 1st–21st) with Full Bilingual Stories, Biographies, Feast Days, Patronage, Audio Narration & Matched Sacred Portraits; Full History, Authors, Translators & Source Manuscripts for EVERY Bible Translation (all 11 quick translations + all 229 World Bibles) & EVERY Interpretation Perspective (13 scholarly & classical lenses); Redesigned Guardian Angel Sarah (long curly blonde hair & big round gold-rimmed glasses); 60fps Fairy-Dust & Starlight Sparkle Trails floating behind Guardian Angels (Mary/Sarah) & Kids Cherubims (Charlie/Mike); and a 1-Tap 'Download EVERYTHING for 100% Offline Viewing' Master Option!",
            headlineEs = "¡Sacred Light v38.0 Gran Archivo Universal y Santuario Offline Encantado: 34,250+ Santos, Beatos, Mártires y Venerables 100% sin conexión (Siglos I–XXI) con historias bilingües completas, biografías, fiestas, patronazgo, narración de voz y retratos sagrados armonizados; Historia Completa, Autores, Traductores y Manuscritos de CADA Traducción Bíblica (todas las 229 Biblias) y CADA Interpretación (13 escuelas y perspectivas); Ángel Guardián Sarah rediseñada (largo cabello rubio rizado y grandes lentes redondos dorados); Estelas de Polvo de Hadas y Destellos a 60fps detrás de los Ángeles Guardianes y Querubines Flotantes; y la nueva Opción Maestra 'Descargar TODO para Ver Sin Internet' en un toque!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "34,250+ Offline Saints, Blessed, Martyrs & Venerables with Full Stories & Matched Portraits",
                    titleEs = "34,250+ Santos, Beatos, Mártires y Venerables Sin Conexión con Historias y Retratos",
                    detailEn = "Explore 34,250+ historical witnesses across all 21 centuries (13,680+ Saints, 11,589+ Martyrs, 6,310+ Blessed & 2,671+ Venerables) 100% offline! Every single card shows a matched sacred portrait thumbnail and opens a full bilingual biography, life story, patronage, witness quote, read-aloud narration & artwork modal on tap.",
                    detailEs = "Explora 34,250+ testigos históricos a lo largo de los 21 siglos (13,680+ Santos, 11,589+ Mártires, 6,310+ Beatos y 2,671+ Venerables) 100% sin internet. Cada tarjeta muestra su retrato sagrado y abre su biografía completa, historia, patronazgo y narración con un toque."
                ),
                ReleaseHighlightItem(
                    titleEn = "Full History, Authors & Manuscripts for Every Bible Translation & Interpretation",
                    titleEs = "Historia Completa, Autores y Manuscritos de Cada Traducción e Interpretación Bíblica",
                    detailEn = "Discover the translators, original Hebrew/Greek/Aramaic/Latin manuscripts, translation philosophy, and historical legacy behind EVERY quick Bible translation and all 229 World Bibles—plus a dedicated 'Authors & Interpretations' tab detailing the Church Fathers, scholars, and reading methods behind all 9 Interpretation Perspectives and classical schools (Four Senses, Lectio Divina, Jewish PaRDeS & Kids Storybook).",
                    detailEs = "Descubre los traductores, manuscritos originales, filosofía y legado histórico detrás de CADA traducción bíblica y las 229 Biblias Mundiales—además de la nueva pestaña «Autores e Interpretaciones» con los Padres de la Iglesia, eruditos y métodos de cada perspectiva."
                ),
                ReleaseHighlightItem(
                    titleEn = "Guardian Angel Sarah Redesign, Fairy-Dust Sparkle Trails & 1-Tap Download EVERYTHING Offline",
                    titleEs = "Ángel Sarah Rediseñada, Estelas de Polvo de Hadas y Descargar TODO Sin Internet",
                    detailEn = "Guardian Angel Sarah now shines with long curly blonde hair and big round gold-rimmed glasses! Watch Mary, Sarah, Charlie & Mike leave glowing fairy-dust & starlight sparkle trails as they float and glide across every screen. Plus, tap 'Download EVERYTHING for Offline Viewing' in Studio Settings to prepare the entire bilingual sanctuary, 34,250+ saints, 229 Bibles & 52 real choirs for complete airplane-mode peace!",
                    detailEs = "¡El Ángel Guardián Sarah ahora luce un hermoso cabello rubio largo y rizado con grandes lentes redondos dorados! Observa a Mary, Sarah, Charlie y Mike dejar estelas brillantes de polvo de hadas y destellos al flotar por la pantalla. Además, toca «Descargar TODO para Ver Sin Internet» en Ajustes para tener todo el Santuario bilingüe listo en modo avión."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 37,
            versionName = "37.0",
            headlineEn = "Sacred Light v37.0 Complete 1:1 Web Parity & 100% Offline Unification: Active Floating Interactive Tutorial Guides (Mary & Sarah Guardian Angels in Sanctuary; Charlie & Mike Cherubims in Kids Mode), 54+ Age- & Gender-Calibrated Offline AI Companions + 30 Section Liaisons + 9 Kids Garden Friends (incl. Priscilly Lilly, Rosita the Pink Axolotl, Leo & Maya in joyful wheelchairs) with 100% Offline Persona AI Engine, 115+ Faith Video Games Archive with St. Carlo Acutis Liaison (strictly hidden in Kids Mode), Theme Park Roller Coaster (4 Sacred Tracks) & Top-Down Go-Kart Championship (6 Palettes + Leaderboard = 33+ Kids Games), Frame-by-Frame Kids Animation Studio (Onion Skinning + PNG Storyboard Export), and dedicated 6th Settings Tab with 4-Digit Parental PIN, Daily Screen-Time Limits, Bedtime Quiet Hours & Offline Vault Dashboard!",
            headlineEs = "¡Paridad Total 1:1 Web v37.0 y Unificación 100% Offline: Guías Interactivos Flotantes (Ángeles María y Sara en el Santuario; Querubines Charlie y Mike en Modo Infantil), 54+ Compañeros IA Offline con Voces Calibradas por Edad y Género + 30 Guías de Sección + 9 Amigos del Jardín (Priscilly Lilly, Rosita el Ajolote Rosa, Leo y Maya en sillas de ruedas alegres) con Motor IA 100% Offline, Archivo de 115+ Videojuegos de Fe con San Carlo Acutis (oculto en Modo Infantil), Montaña Rusa Sagrada (4 Pistas) y Campeonato de Go-Karts (6 Paletas + Tabla de Récords = 33+ Juegos Infantiles), Estudio de Animación Cuadro por Cuadro (Papel Cebolla + Exportación PNG) y nueva 6ª Pestaña de Ajustes con PIN Parental de 4 Dígitos, Límites Diarios, Horario Nocturno y Bóveda Offline!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Active Floating Tutorial Guides (Mary/Sarah & Charlie/Mike) + 54+ Offline AI Personas & 9 Kids Friends",
                    titleEs = "Guías Flotantes (María/Sara y Charlie/Mike) + 54+ Personas IA Offline y 9 Amigos del Jardín",
                    detailEn = "Meet draggable, pinnable Floating Tutorial Guides—Mary & Sarah (with gold-rimmed glasses) in the Main Sanctuary, and Charlie & Mike Cherubims in Kids Mode—offering spoken bilingual tours of every section! Chat 100% offline with 54+ Saints, Angels, 30 Section Liaisons & all 9 Kids Garden Friends including Priscilly Lilly, Rosita the Pink Axolotl, Leo (starry teal-and-gold wheelchair), and Maya (lavender butterfly wheelchair) with natural age- and gender-matched EN/ES voices!",
                    detailEs = "Conoce a los Guías Flotantes interactivos—María y Sara en el Santuario, y los Querubines Charlie y Mike en Modo Infantil—con recorridos hablados en español e inglés. Conversa 100% sin internet con 54+ Santos, Ángeles, 30 Guías de Sección y los 9 Amigos del Jardín incluyendo a Priscilly Lilly, Rosita el Ajolote Rosa, Leo y Maya en sus sillas de ruedas decoradas."
                ),
                ReleaseHighlightItem(
                    titleEn = "115+ Faith Video Games Archive (St. Carlo Acutis) + Roller Coaster, Go-Kart Racing & Frame Animation Studio",
                    titleEs = "Archivo de 115+ Videojuegos de Fe (San Carlo Acutis) + Montaña Rusa, Go-Karts y Estudio de Animación",
                    detailEn = "Explore 115+ curated faith video games (1982–2026) with St. Carlo Acutis in Treasury Tab 29 (automatically hidden in Kids Mode for family safety). Kids Mode gains a 60fps Theme Park Roller Coaster (4 sacred tracks: Galilee, Noah's Ark, Tepeyac & Lourdes), Top-Down Go-Kart Championship (6 avatar palettes + local leaderboard) for 33+ playable kids games, AND a Frame-by-Frame Kids Animation Studio with multi-frame flipbook timeline, onion skinning, live playback, FPS slider & PNG storyboard export!",
                    detailEs = "Explora 115+ videojuegos de fe (1982–2026) con San Carlo Acutis en la Pestaña 29 del Tesoro (oculto en Modo Infantil). El Modo Infantil suma la Montaña Rusa Sagrada (4 pistas), Campeonato de Go-Karts (6 paletas + récords) para 33+ juegos infantiles, y el Estudio de Animación Cuadro por Cuadro con línea de tiempo, papel cebolla, reproducción en vivo y exportación PNG."
                ),
                ReleaseHighlightItem(
                    titleEn = "6th Main Settings Tab: Parental Controls PIN, Screen-Time Limits, Bedtime Quiet Hours & Offline Vault",
                    titleEs = "6ª Pestaña de Ajustes: PIN Parental, Límite Diario, Horario Nocturno y Bóveda Offline",
                    detailEn = "Access every setting directly from the new 6th Settings tab! Parents can protect controls with a 4-digit PIN, set daily screen-time limits, schedule Bedtime Quiet Hours, toggle Kids-Only Mode, customize all 30 Section Liaisons & Floating Guides, and inspect the 100% Offline Vault Status Dashboard anytime.",
                    detailEs = "Accede a todos los ajustes desde la nueva 6ª pestaña. Los padres pueden configurar PIN de 4 dígitos, límite diario de pantalla, Horario Nocturno, Modo Solo Niños, elegir entre 30 Guías de Sección y ver el estado de la Bóveda 100% Offline."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 36,
            versionName = "36.0",
            headlineEn = "Sacred Light Web v36.0 Additive Parity Upgrade: Original-Language Reader across ALL Prayers/Rosaries/Chaplets/Novenas/Consecrations (Greek, Aramaic, Hebrew RTL, Nahuatl, Polish, French, Italian, Castilian, Portuguese, Old Irish & Latin) + 6 Solemn Latin Consecrations & Latin Treasury, 36 Sacred Amulets & Blessed Holy Items Museum Tab, Complete K–6 Homeschool (8 Subjects / 224+ Lessons / 8 Interactive Visual Diagrams / 36-Week Scope & 1-Tap Offline PDF Export), 50 Coloring Pages & 14 Art Tools, Interactive Kids Music Studio (7 Instruments, Singing Voices, Live Mic+Instrument Recorder, FX Rack, 96 Preset Songs & Kids 64-Step Sequencer), 3 Smooth 2.5D Faith Racing Games (31 Total Kids Games), Front-Page Quick-Launch Hub, 42 Articulate Lip-Synced ASL/LSM Avatars with Distinct Preset Voices, and Selective Offline Sanctuary Downloader!",
            headlineEs = "¡Paridad Aditiva Web v36.0 de Sacred Light: Lector en Idioma Original en TODAS las Oraciones/Rosarios/Coronillas/Novenas/Consagraciones (Griego, Arameo, Hebreo RTL, Náhuatl, Polaco, Francés, Italiano, Castellano, Portugués, Irlandés Antiguo y Latín) + 6 Consagraciones Solemnes en Latín, 36 Amuletos Sagrados en el Gran Museo, Escuela K–6 Completa (8 Materias / 224+ Lecciones / 8 Diagramas Visuales / Guía de 36 Semanas y Exportación PDF Offline), 50 Páginas para Colorear y 14 Herramientas de Arte, Estudio Musical Infantil (7 Instrumentos, Voces Cantantes, Grabadora Mic+Instrumento, Rack FX, 96 Canciones y Secuenciador de 64 Pasos), 3 Juegos de Carreras 2.5D de Fe (31 Juegos Totales), Acceso Rápido en Portada, 42 Avatares ASL/LSM con Lip-Sync y Voces Únicas, y Descargador Selectivo Offline!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Original-Language Prayer Reader, 6 Solemn Latin Consecrations & 36 Sacred Amulets Museum",
                    titleEs = "Lector en Idioma Original, 6 Consagraciones en Latín y 36 Amuletos Sagrados",
                    detailEn = "Toggle Original Language globally or per-card across every Prayer, Rosary/Chaplet bead, Mystery, 9-Day Novena & Consecration with transliteration, pronunciation guide, RTL Hebrew/Syriac support & Listen Original TTS—plus 6 Solemn Latin Consecrations & Latin Treasury, and a new 36 Sacred Amulets, Medals & Blessed Holy Items wing in the Grand Museum (St. Benedict CSPB/VRSNSMV, Miraculous Medal, 5 Scapulars, Byzantine Enkolpion, P.Oxy. 1077, Ethiopian Lalibela Cross & more) with 1×–5× zoom!",
                    detailEs = "Activa el Idioma Original globalmente o por tarjeta en cada Oración, cuenta del Rosario/Coronilla, Misterio, Novena y Consagración con transliteración, pronunciación, soporte RTL Hebreo/Siríaco y audio TTS—además de 6 Consagraciones Solemnes en Latín, Tesoro Latino y la nueva ala de 36 Amuletos y Medallas Sagradas en el Gran Museo con zoom 1×–5×."
                ),
                ReleaseHighlightItem(
                    titleEn = "K–6 Homeschool (8 Subjects, 224+ Lessons, 8 Visual Diagrams & Offline PDFs) + 50 Coloring Pages",
                    titleEs = "Escuela K–6 (8 Materias, 224+ Lecciones, 8 Diagramas y PDFs Offline) + 50 Páginas de Arte",
                    detailEn = "Complete Grades K–6 across all 8 subjects (224+ lessons) with 8 interactive visual diagrams (Fractions Pizza, 10×10 Multiplication Chart, Water Cycle, Plant Cell, Solar System, Story Mountain, Sentence Map & Food Chain), 36-Week Scope & Sequence, Parents Master Guide & 1-tap Offline PDF export (Teacher Guide, Student Workbook & Diagrams Atlas). Kids Art Studio expands to 50 Sacred Coloring Pages across 8 categories & 14 creative art tools!",
                    detailEs = "Grados K–6 completos en 8 materias (224+ lecciones) con 8 diagramas visuales interactivos, Guía Maestra para Padres, Plan de 36 Semanas y exportación PDF offline en 1 toque. El Estudio de Arte Infantil crece a 50 Páginas Sagradas para Colorear en 8 categorías y 14 herramientas creativas."
                ),
                ReleaseHighlightItem(
                    titleEn = "Interactive Kids Music Studio (7 Instruments, Mic Rec, 96 Songs) + 3 Faith Racing Games (31 Total)",
                    titleEs = "Estudio Musical Infantil (7 Instrumentos, Mic, 96 Canciones) + 3 Carreras de Fe (31 Juegos)",
                    detailEn = "Play 7 real-time instruments (Multi-Type Piano, Xylophone, Strum Guitar, Harp, Sliding Trombone, Valve Trumpet & Full Drum Kit), type lyrics for Singing Character Voices, record Mic + Instrument simultaneously, dial in live FX, jam along with all 96 Preset Songs (68 MIDIs + 28 Sing-Alongs) & compose in the Kids 64-Step MIDI Sequencer! Plus 3 smooth 60fps 2.5D Faith Racing Games (Chariot of Light, Bethlehem Star Dash & Noah's Ark River Run) bringing Kids Mode to 31 total games!",
                    detailEs = "Toca 7 instrumentos en tiempo real, escribe letras para Voces Cantantes, graba micrófono + instrumento a la vez, aplica efectos FX en vivo, toca 96 Canciones (68 MIDIs + 28 Cantos) y usa el Secuenciador de 64 Pasos. ¡Y corre en 3 juegos 2.5D de Fe a 60fps para un total de 31 juegos infantiles!"
                ),
                ReleaseHighlightItem(
                    titleEn = "42 Articulate Lip-Synced ASL/LSM Avatars, Front-Page Quick-Launch & Selective Offline Downloader",
                    titleEs = "42 Avatares ASL/LSM con Lip-Sync, Acceso Rápido en Portada y Descargador Selectivo Offline",
                    detailEn = "All 42 ASL/LSM Avatars now feature distinct preset character voices (with Settings overrides), natural upper-body posture, expressive eyebrows, phoneme-driven lip-syncing & 0.8× cadence. Launch any studio in 1 tap from the Front-Page Quick-Launch Hub, read complete Kids Stories aloud with character voices, switch video mirrors right on cinema cards, and pick exact Offline Sanctuary sections (Yes/No) & language (EN/ES/Both)!",
                    detailEs = "Los 42 Avatares ASL/LSM incluyen voces preestablecidas únicas, postura corporal natural, cejas expresivas, sincronización labial por fonemas y ritmo 0.8×. Abre cualquier sección desde el Acceso Rápido en portada, escucha cuentos infantiles completos con voces de personajes y elige exactamente qué secciones descargar offline (Sí/No) y en qué idioma (EN/ES/Ambos)."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 34,
            versionName = "34.0",
            headlineEn = "Web v34.1 Full Feature Parity & Family Safety Upgrade (v34.0): Universal Fullscreen Mode & Portrait/Landscape Rotation across every media player & studio, 2,564+ Grand Sacred Art Archive (1,413+ Cleveland CC0 + Live Search), 61+ Ad-Free Family Cinema Films & Contextual Video Rails, 52 Real Choirs, Fullscreen Kids Art Studio, 8 Built-In 60fps Faith Arcade Games with Multi-Gamepad (1–4 BT/USB) & Strictly Moderated itch.io Portal (18+/violence/sexual/devils/demons/hell/profanity filtered; GameJolt removed), Real-Time Kindness Community Board (1 Thess 5:11), 1-Tap Offline Sanctuary Downloader & Printable 8.5×11 Bilingual QR Flyer!",
            headlineEs = "¡Paridad Completa Web v34.1 y Seguridad Familiar (v34.0): Modo Pantalla Completa Universal y Rotación Vertical/Horizontal en toda la app, Gran Archivo de 2,564+ Obras Sagradas (1,413+ Cleveland CC0 + Buscador en Vivo), 61+ Películas Familiares sin Anuncios, 52 Coros Reales, Estudio de Arte Infantil Pantalla Completa, 8 Juegos Arcade de Fe a 60fps con Multi-Gamepad (1–4 BT/USB) y Portal itch.io Estrictamente Moderado (sin 18+/violencia/sexual/diablos/demonios/infierno/groserías y sin GameJolt), Tablón Comunitario de Bondad en Tiempo Real (1 Tes 5:11), Descargador Offline 1 Toque y Folleto Bilingüe 8.5×11 con QR!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Universal Fullscreen Mode, Landscape Rotation & 2,564+ Grand Sacred Art Museum",
                    titleEs = "Pantalla Completa Universal, Rotación Horizontal y Gran Museo de 2,564+ Obras",
                    detailEn = "Rotate freely between Portrait and Landscape across phones, tablets & foldables with compact landscape bars and Universal Fullscreen toggles on Videos, Choirs, Hymns Lyrics, MIDIs, 6-String Tabs, 4-Track Sequencer, Kids Sing-Alongs, Kids Arcade & Kids Art Studio. Explore 2,564+ public-domain artworks & relics (including 1,413+ Cleveland Museum of Art CC0 works + Live CC0 Search, 1×–5× zoom & auto-revolving story-matched banners).",
                    detailEs = "Rota libremente entre vertical y horizontal con barras compactas y Pantalla Completa Universal en Videos, Coros, Letras de Himnos, MIDIs, Tablaturas de 6 Cuerdas, Secuenciador de 4 Pistas, Cantos, Arcade y Estudio de Arte Infantil. Explora 2,564+ obras y reliquias (incluyendo 1,413+ obras CC0 del Museo de Cleveland + búsqueda en vivo, zoom 1×–5× y banners automáticos)."
                ),
                ReleaseHighlightItem(
                    titleEn = "61+ Ad-Free Family Cinema, 52 Real Choirs & Fullscreen Kids Art Studio",
                    titleEs = "61+ Películas Familiares sin Anuncios, 52 Coros Reales y Estudio de Arte Infantil",
                    detailEn = "Watch 61+ curated ad-free Bible cartoons, saints documentaries, concerts & homestead tutorials with multi-source mirrors (Internet Archive, Wikimedia & youtube-nocookie.com) plus contextual video rails across Stories, Music, Homeschool, Saints, Rosary & Earth. Listen to 52 real choir/symphony recordings with live alternate failover, and paint offline in the Fullscreen Kids Art Studio (6 brushes, 18 colors, 6 faith coloring templates, 16 stickers, Undo/Redo, PNG export & Community share).",
                    detailEs = "Disfruta 61+ películas y caricaturas bíblicas sin anuncios, documentales de santos, conciertos y tutoriales con fuentes alternas y carriles contextuales. Escucha 52 coros y sinfonías reales con respaldo automático y pinta sin internet en el Estudio de Arte Infantil Pantalla Completa (6 pinceles, 18 colores, 6 plantillas, 16 stickers, Deshacer/Rehacer, PNG y compartir)."
                ),
                ReleaseHighlightItem(
                    titleEn = "8 Built-In 60fps Faith Arcade Games, Multi-Gamepad (1–4) & Strictly Moderated itch.io Portal",
                    titleEs = "8 Juegos Arcade de Fe a 60fps, Multi-Gamepad (1–4) y Portal itch.io Moderado",
                    detailEn = "Play 8 brand-new offline 60fps Canvas Faith Arcade Games (Noah's Ark, David & Goliath, Jonah Ocean Swim, Good Shepherd, Star of Bethlehem, Daniel Starlight, Angels' 4-Lane Harp Rhythm Hero & St. Francis Bird Sanctuary) using Touch D-Pad/ABXY or 1–4 Bluetooth/USB Gamepads! Our optional browser games portal permanently removes GameJolt and strictly filters itch.io against 18+, sexual content, violence, horror, devils, demons, hell, occult & profanity.",
                    detailEs = "Juega 8 nuevos Arcade Bíblicos a 60fps 100% sin conexión con cruceta táctil ABXY o 1–4 controles Bluetooth/USB (Xbox/PlayStation/Switch/Backbone). Nuestro portal de juegos web elimina GameJolt de forma permanente y filtra estrictamente itch.io contra contenido 18+, sexual, violencia, terror, diablos, demonios, infierno, ocultismo y lenguaje inapropiado."
                ),
                ReleaseHighlightItem(
                    titleEn = "Real-Time Kindness Community Board, 1-Tap Offline Downloader & Printable 8.5×11 QR Flyer",
                    titleEs = "Tablón de Bondad en Tiempo Real, Descargador Offline y Folleto Bilingüe 8.5×11 con QR",
                    detailEn = "Share Kids Artwork, Prayers, Poems, Testimonies & Photos across Web + Android with our Kindness & Anti-Bullying Engine (10 bilingual cheer stickers, 1 Thess 5:11 coaching, email-free public names, Hide & Flag moderation). Plus 1-tap Offline Sanctuary audio caching and a Printable Bilingual 8.5×11 Promo Flyer with offline-generated QR codes in Studio Settings!",
                    detailEs = "Comparte arte infantil, oraciones, poemas y testimonios entre Web y Android con nuestro Motor de Bondad y Anti-Acoso (10 stickers positivos, guía 1 Tes 5:11, nombres sin correo y reportes). Además, caché offline de coros en 1 toque y Folleto Promocional Bilingüe 8.5×11 imprimible con códigos QR offline en Ajustes de Estudio."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 33,
            versionName = "33.0",
            headlineEn = "Whole-App Colorful Cartoony Kids Mode, Offline Kids Movies/Ebooks/Crafts & Complete Encyclopedia Sync (v33.0): Toggle Kids Mode to transform the ENTIRE app into a bright storybook-cartoon world with 12 Offline Animated Kids Movies, 12 Kids Mini-Ebooks, 12 Family Crafts, 16 Interactive Kids Quizzes, plus +218 more Saints/Martyrs/Blessed/Venerables, 18 Sacred Relics & Shrines, 24 Great Sacred Authors & Translators, 12 Bible Translation/Four-Senses Guides, and 28 Music Composer Dossiers + 72 Ukulele/Mandolin/Piano Chords!",
            headlineEs = "¡Modo Infantil Caricatura en Toda la App, Películas/Ebooks/Manualidades Offline y Enciclopedia Completa (v33.0): Activa el Modo Infantil para transformar TODA la app en un mundo colorido de caricatura con 12 Películas Animadas Offline, 12 Mini-Ebooks, 12 Manualidades Familiares, 16 Retos Interactivos, además de +218 Santos/Mártires/Beatos/Venerables, 18 Reliquias y Santuarios, 24 Grandes Autores y Traductores, 12 Guías de Traducción Bíblica y 28 Dossiers de Compositores + 72 Acordes de Ukelele/Mandolina/Piano!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Whole-App Colorful Cartoony Kids Mode Transformation",
                    titleEs = "Transformación Completa a Estética Caricatura Infantil",
                    detailEn = "Turning on Kids Mode or Kids-Only Mode transforms the ENTIRE app across all 5 screens (Today, Converse, Kids Garden, Treasury & Journal) with sunny polka-dot backgrounds, playful comic borders, bright storybook colors, Today Kindness Star Missions, Kids Chat Adventure Prompts, Sunshine Gratitude Diary starters, and safe kid-friendly Treasury browsing.",
                    detailEs = "Al activar el Modo Infantil o Solo Niños, TODA la app se transforma en las 5 pantallas (Hoy, Conversar, Jardín Infantil, Tesoro y Diario) con fondos alegres, bordes de cuento, Misiones de Bondad con Estrellas, Preguntas de Aventura en Chat, Diario de Gratitud infantil y navegación segura."
                ),
                ReleaseHighlightItem(
                    titleEn = "NEW Offline Kids Cinema (12 Animated Movies), 12 Mini-Ebooks, 12 Crafts & 16 Interactive Quizzes",
                    titleEs = "NUEVO Cine Infantil Offline (12 Películas), 12 Mini-Ebooks, 12 Manualidades y 16 Retos",
                    detailEn = "Watch 12 multi-scene offline animated cartoon Bible & Saint movies with voice narration and live harp/chime music, read 12 multi-chapter Kids Mini-Ebooks, build 12 hands-on Family Crafts & Faith Exercises, and earn stars on 16 interactive Bible & Virtue quizzes—100% offline!",
                    detailEs = "Mira 12 películas animadas de la Biblia y Santos sin conexión con narración de voz y arpa en vivo, lee 12 Mini-Ebooks infantiles por capítulos, haz 12 Manualidades Familiares y gana estrellas en 16 retos interactivos—¡100% sin internet!"
                ),
                ReleaseHighlightItem(
                    titleEn = "NEW Sacred Encyclopedia: 18 Relics & Shrines, 24 Great Authors, 12 Bible Translations & 28 Composer Dossiers",
                    titleEs = "NUEVA Enciclopedia Sagrada: 18 Reliquias, 24 Autores, 12 Traducciones y 28 Compositores",
                    detailEn = "Explore Treasury's new Reference Encyclopedia tab featuring 18 global Sacred Relics & Shrines, 24 Great Christian Authors & Bible Translators, 12 Bible Translation & Four-Senses Interpretation Guides, 28 Music Composer Dossiers, and 72 Ukulele, Mandolin & Piano chord charts—plus +218 additional Saints, Martyrs, Blessed & Venerables (4,600+ offline total)!",
                    detailEs = "Explora la nueva pestaña de Enciclopedia en Tesoro con 18 Reliquias y Santuarios del mundo, 24 Grandes Autores y Traductores, 12 Guías de Traducción Bíblica, 28 Dossiers de Compositores y 72 acordes de Ukelele, Mandolina y Piano—¡además de +218 Santos, Mártires, Beatos y Venerables!"
                )
            )
        ),
        AppReleaseNote(
            versionCode = 32,
            versionName = "32.0",
            headlineEn = "Complete Web App Feature Sync (v32.0): NEW All Faiths & Traditions Hub (10 Global Christian & Interfaith Traditions), 4-Tab Deep Scripture Study Suite (All 73 Books, Guided Lectio Divina, Hebrew & Greek Lexicon, 7 Covenants), plus Massive Expanded Offline Catalogs (249 Intercessors, 91 Earth/Herbal Topics, 30 Home Guides & 92 Handbooks, 312+ Apparitions, 39 Stigmata, 106 Prayers, 75 Novenas, 18 Consecrations, 15 Rosaries, 34 Catechism Sections & 76 Books by Saints)!",
            headlineEs = "¡Sincronización Completa de Funciones Web (v32.0): NUEVO Centro de Todas las Fes y Tradiciones (10 Tradiciones Globales), Suite de Estudio Bíblico Profundo de 4 Pestañas (73 Libros, Lectio Divina Guiada, Léxico Hebreo y Griego, 7 Alianzas) y Catálogos Offline Ampliados (249 Intercesores, 91 Temas de Tierra/Medicina Herbal, 30 Guías y 92 Manuales del Hogar, 312+ Apariciones, 39 Estigmas, 106 Oraciones, 75 Novenas, 18 Consagraciones, 15 Rosarios, 34 Secciones del Catecismo y 76 Libros de Santos)!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "NEW All Faiths & Traditions Hub (10 Global Traditions)",
                    titleEs = "NUEVO Centro de Todas las Fes y Tradiciones (10 Tradiciones)",
                    detailEn = "Explore 10 dedicated faith traditions right inside Treasury: Universal Christian, Roman Catholic, Eastern Orthodox, Ethiopian & Oriental Orthodox, Protestant & Evangelical, Anglican & Episcopal, Baptist & Pentecostal, Lutheran & Methodist, Restoration (LDS & JW), and Jewish & Interfaith—each with Story & History, Liturgical Calendar, Step-by-Step Tutorials, Sacred Art & Media Guides, Primary Ebooks, Voice Audio, and Ask AI Companion.",
                    detailEs = "Explora 10 tradiciones dedicadas dentro de Tesoro: Cristiana Universal, Católica Romana, Ortodoxa Oriental, Etíope y Ortodoxa Oriental, Protestante y Evangélica, Anglicana y Episcopal, Bautista y Pentecostal, Luterana y Metodista, Restauración (SUD y TJ) y Judía e Interreligiosa—cada una con Historia, Calendario Litúrgico, Tutoriales, Arte Sagrado, Ebooks, Audio y Compañero IA."
                ),
                ReleaseHighlightItem(
                    titleEn = "4-Tab Deep Scripture Study Suite (73 Books, Lectio Divina, Lexicon & Covenants)",
                    titleEs = "Suite de Estudio Bíblico Profundo (73 Libros, Lectio Divina, Léxico y Alianzas)",
                    detailEn = "Inside Key Scriptures, study all 73 Old & New Testament Books (with theme, key verse, Christological fulfillment, audio & Save to Journal), practice Guided 4-Step Lectio Divina (Lectio, Meditatio, Oratio, Contemplatio) and save reflections directly to your Journal, learn 12 Hebrew & Greek Biblical Lexicon root words with audio, and trace all 7 Biblical Covenants from Eden to the New Covenant.",
                    detailEs = "En Escrituras Clave, estudia los 73 Libros del Antiguo y Nuevo Testamento (con tema, versículo clave, cumplimiento en Cristo, audio y Diario), practica Lectio Divina guiada en 4 pasos y guárdala en tu Diario, aprende 12 raíces del Léxico Hebreo y Griego con audio y recorre las 7 Alianzas Bíblicas."
                ),
                ReleaseHighlightItem(
                    titleEn = "Massive Expanded Intercessors, Earth/Herbal Medicine & Home Self-Sufficiency",
                    titleEs = "Gran Expansión de Intercesores, Medicina Herbal/Tierra y Autosuficiencia",
                    detailEn = "Expanded Patron Saints & Intercessors (+130 -> 249 life petitions), Earth Stewardship & Herbal/Natural Medicine (+50 -> 91 topics), Family & Home How-To Guides (+12 -> 30 guides), and Self-Sufficiency Handbooks (+50 -> 92 handbooks)—all 100% offline.",
                    detailEs = "Ampliamos Santos Patronos e Intercesores (+130 -> 249 peticiones), Cuidado de la Tierra y Medicina Herbal (+50 -> 91 temas), Guías del Hogar (+12 -> 30 guías) y Manuales de Autosuficiencia (+50 -> 92 manuales)—todo 100% sin conexión."
                ),
                ReleaseHighlightItem(
                    titleEn = "Expanded Devotions, Apparitions, Stigmata, Catechism & Saints Library",
                    titleEs = "Expansión de Devociones, Apariciones, Estigmas, Catecismo y Biblioteca",
                    detailEn = "Synced the latest web app catalogs into Android: 312+ Apparitions, 39 Stigmata Mystics (+20), 106 Prayers, 75 Novenas, 18 Consecrations (+6), 15 Full Rosaries & Chaplets (+7), 34 Full Catechism Sections (+10), 20+ Catechism Quiz questions (+12), and 76+ Classic Books by Saints!",
                    detailEs = "Sincronizamos los catálogos más recientes de la web: 312+ Apariciones, 39 Místicos con Estigmas (+20), 106 Oraciones, 75 Novenas, 18 Consagraciones (+6), 15 Rosarios y Coronillas (+7), 34 Secciones del Catecismo (+10), 20+ preguntas de Quiz (+12) y 76+ Libros Clásicos de Santos."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 31,
            versionName = "31.0",
            headlineEn = "Complete Web App Sync (sacred-light.ai.studio): +804 Saints/Martyrs/Blessed/Venerables, +188 Apparitions, +94 Angels, +10 Codices/Manuscripts, +28 Museum Artworks, +12 Maps, +39 Bibles, 222 Names of God, 224 K–6 Homeschool Lessons, 9 Live 24/7 Sacred Radio Stations, ALL 14 Kids Playable Games + 48 Kids Bible & Angel Stories, Optional Web App Themes & Web App Contact Link!",
            headlineEs = "¡Sincronización Total con la App Web (sacred-light.ai.studio): +804 Santos/Mártires/Beatos/Venerables, +188 Apariciones, +94 Ángeles, +10 Códices y Manuscritos, +28 Obras de Museo, +12 Mapas, +39 Biblias, 222 Nombres de Dios, 224 Lecciones K–6, 9 Estaciones de Radio Sagrada en Vivo 24/7, los 14 Juegos Infantiles + 48 Relatos de Biblia y Ángeles, Temas Opcionales de la App Web y Enlace Web en Contacto!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "24/7 Live Sacred Radio (9 Ad-Free Global Stations)",
                    titleEs = "Radio Sagrada en Vivo 24/7 (9 Estaciones sin Anuncios)",
                    detailEn = "Listen live inside Sacred Music to EWTN English, EWTN Español, Relevant Radio, Ancient Faith Sacred Music & Talk, Vatican Radio, Guadalupe Radio Español, Venice Classic Sacred Orchestra, and Moody Worship—with category filters, volume control, and zero ads.",
                    detailEs = "Escucha en vivo dentro de Música Sagrada a EWTN Inglés, EWTN Español, Relevant Radio, Ancient Faith Música y Charlas, Radio Vaticano, Guadalupe Radio, Venice Classic y Moody Radio—con filtros por categoría y cero anuncios."
                ),
                ReleaseHighlightItem(
                    titleEn = "Massive Compendium Expansion (+1,400 Offline Entries)",
                    titleEs = "Gran Expansión del Compendio (+1,400 Entradas Offline)",
                    detailEn = "Added +804 new Saints, Martyrs, Blessed & Venerables, +188 Apparitions, +94 Angels, +10 Manuscripts & Codices (28 total), +28 Museum Artworks & Relics, +12 Ancient Biblical Maps (34 total), +39 World & Ancient Bibles, +10 Prayers, +7 Novenas, +15 Books by Saints, +15 Classical Stories, +175 K–6 Homeschool Lessons (224 total), and expanded the Sacred Names of God to 222 entries!",
                    detailEs = "Añadimos +804 Santos, Mártires, Beatos y Venerables, +188 Apariciones, +94 Ángeles, +10 Manuscritos y Códices (28 total), +28 Obras y Reliquias, +12 Mapas Bíblicos (34 total), +39 Biblias, +10 Oraciones, +7 Novenas, +15 Libros de Santos, +15 Historias Clásicas, +175 Lecciones K–6 (224 total) y 222 Sagrados Nombres de Dios."
                ),
                ReleaseHighlightItem(
                    titleEn = "Complete Kids Garden Web App Expansion (14 New Playable Games + 48 Stories & Angels)",
                    titleEs = "Expansión Total del Jardín Infantil (14 Juegos Nuevos + 48 Relatos y Ángeles)",
                    detailEn = "Play all 14 Kids Games (70-Q Mega Quiz, 48-Card Memory Match, David's Harp Melody Echo with real harp audio, 7 Days of Creation Builder, 30-Word Scramble, 3×3 Sliding Puzzle, Praise Drawing & Stickers Board, Kindness Star Chart, 6 Word Searches, 30 Riddles, 25 Verse Builders, 10 Story Sequencers, 5 Light Mazes & 24 Symbol Match Cards) plus 24 Kids Illustrated Bible Stories and 24 Kids Angels with voice read-aloud!",
                    detailEs = "Juega los 14 Juegos Infantiles (Mega Quiz de 70 preguntas, Memoria de 48 cartas, Eco del Arpa de David con sonido real, 7 Días de la Creación, Palabras Revueltas, Rompecabezas 3×3, Pizarra de Dibujo y Stickers, Estrellas de Bondad, 6 Sopas de Letras, 30 Adivinanzas, 25 Versículos, 10 Historias para Ordenar, 5 Laberintos y 24 Símbolos) más 24 Historias Bíblicas y 24 Ángeles con lectura en voz alta."
                ),
                ReleaseHighlightItem(
                    titleEn = "Optional Web App Companion Themes & Web App Link in Contacts",
                    titleEs = "Temas Opcionales de la App Web y Enlace Web en Contacto",
                    detailEn = "Try 5 optional Web App themes in Studio Settings (Heavenly Gold, Marian Lapis, Monastic Oak, Olive Garden & Royal Vespers) while keeping our Editorial Sanctuary default intact—and open or copy https://sacred-light.ai.studio/ right from Creator Contact & Feedback.",
                    detailEs = "Prueba 5 temas opcionales de la App Web en Ajustes (Oro Celestial, Lapislázuli Mariano, Roble Monástico, Huerto de Olivos y Vísperas Reales) manteniendo nuestro Santuario Editorial por defecto, y abre o copia https://sacred-light.ai.studio/ desde Contacto del Creador."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 30,
            versionName = "30.0",
            headlineEn = "Editorial Sanctuary Visual Redesign (Warm Ivory, Royal Sapphire & Burnished Gold), Full Multi-Section MIDI & 6-String Tablature Songs Across Every Library, 64-Step 4-Measure Dark Navy MIDI Sequencer Studio, and Foldable Two-Pane Sanctuary Layouts!",
            headlineEs = "¡Rediseño Visual Santuario Editorial (Marfil Cálido, Azul Zafiro y Oro Bruñido), Canciones MIDI y Tablaturas Completas de 6 Cuerdas en Toda la Biblioteca, Estudio MIDI de 64 Pasos (4 Compases) y Vistas Plegables en Dos Paneles!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Editorial Sanctuary Design — Warm Ivory, Royal Sapphire & Burnished Gold",
                    titleEs = "Diseño Santuario Editorial — Marfil Cálido, Azul Zafiro y Oro Bruñido",
                    detailEn = "Refreshed the entire app to match our showcase aesthetic: circular Golden Dove header emblem, alabaster cards with subtle antique gold hairline borders, royal sapphire hero music player with 'OFFLINE READY ✓' badge and circular gold Play button, sunlit Kids Garden storybook card, golden active navigation pills, and a deep royal sapphire foldable/tablet NavigationRail!",
                    detailEs = "Renovamos toda la app con estética editorial de santuario: emblema circular de Paloma Dorada en la cabecera, tarjetas de alabastro con bordes dorados finos, reproductor de música en azul zafiro con botón dorado circular, Jardín Infantil iluminado, pastillas doradas de navegación y riel lateral plegable en azul zafiro."
                ),
                ReleaseHighlightItem(
                    titleEn = "Full & Complete Multi-Section MIDI Songs & 6-String Guitar Tablatures",
                    titleEs = "Canciones MIDI y Tablaturas Completas de 6 Cuerdas (Todas las Secciones)",
                    detailEn = "Every single one of our 68+ Sacred MIDIs, 46+ Standalone Guitar/Piano Tablatures, and Hymn Sheets now plays and displays complete multi-section arrangements ([Intro], [Verse 1], [Chorus / Refrain], [Verse 2], [Finale & Amen]) with 60–112+ playable notes, full 6-string guitar tablature (e B G D A E with bass root notes), full chord progressions, and full piano notation!",
                    detailEs = "Cada uno de nuestros 68+ MIDIs Sagrados, 46+ Tablaturas de Guitarra y Piano e Himnos ahora reproduce y muestra arreglos completos por secciones ([Intro], [Estrofa 1], [Coro], [Estrofa 2], [Final y Amén]) con 60–112+ notas reales, tablatura completa de 6 cuerdas (e B G D A E con bajos), acordes completos y notas de piano."
                ),
                ReleaseHighlightItem(
                    titleEn = "Dark Navy 4-Track 64-Step MIDI Sequencer Studio (4 Full Measures + .MID Export)",
                    titleEs = "Estudio Secuenciador MIDI de 4 Pistas y 64 Pasos (4 Compases + Exportación .MID)",
                    detailEn = "Upgraded the 4-Track Orchestral Sequencer into a sleek Royal Sapphire Navy studio with glowing gold and celestial blue note blocks, a 4-Measure page selector (M1–M4) that auto-follows the live playhead, and full 64-step orchestral presets (Ode to Joy, Ave Maria, Hallelujah Fanfare, Tepeyac Serenade & Amazing Grace) ready to export as complete .MID files!",
                    detailEs = "Actualizamos el Secuenciador Orquestal de 4 pistas a un estudio en Azul Zafiro con bloques luminosos dorados y celestes, selector de 4 compases (M1–M4) que sigue automáticamente el cursor en vivo y 5 obras maestras completas de 64 pasos listas para exportar en formato .MID."
                ),
                ReleaseHighlightItem(
                    titleEn = "Responsive Two-Pane Angels Sanctuary & Release-Ready Bundle Hardening",
                    titleEs = "Santuario de Ángeles en Dos Paneles para Plegables y Optimización de Lanzamiento",
                    detailEn = "Unfolded phones and tablets now enjoy side-by-side artwork and reflection layouts in the Angels Sanctuary, and release App Bundles include automatic R8 deobfuscation mapping and native debug symbols for rock-solid Google Play stability.",
                    detailEs = "Los teléfonos plegables y tabletas ahora muestran pinturas y reflexiones lado a lado en el Santuario de Ángeles, y los App Bundles incluyen mapeo R8 y símbolos nativos de depuración para máxima estabilidad en Google Play."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 28,
            versionName = "28.0",
            headlineEn = "Authentic Little Kids & Infant Jesus Voices (EN & ES), Mexican & American Spanish Accents, Real Choirs & Symphony Orchestras (Stream + Offline Downloads), 4-Track 18-Instrument MIDI Sequencer & Arranger (.MID Export), and Matched Classical Museum Paintings for Every Angel!",
            headlineEs = "¡Voces Infantiles Reales para Niños, Niñas y el Divino Niño Jesús (EN/ES), Acentos Mexicano y Estadounidense en Español, Coros y Orquestas Sinfónicas Reales (En Vivo + Offline), Secuenciador MIDI de 4 Pistas y 18 Instrumentos (.MID), y Pinturas Clásicas Reales para Cada Ángel!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "True Little Kids Voices (Boys, Girls & Infant Jesus — EN & ES) + Mexican & US Spanish Accents",
                    titleEs = "Voces Infantiles Reales (Niños, Niñas y Divino Niño — EN/ES) + Acento Mexicano y de EE.UU.",
                    detailEn = "Maya, Mateo, Amara, story children, and Infant Jesus now speak with genuinely bright, youthful little-kid voices instead of adult voices in both English and Spanish. Spanish voices now default to warm Mexican (es-MX) and American/Latin-American Spanish (es-US), while keeping select European saints in Castilian Spanish!",
                    detailEs = "Maya, Mateo, Amara, los niños de las historias y el Divino Niño Jesús ahora suenan con voces verdaderamente infantiles y alegres en español e inglés. Las voces en español priorizan ahora acento mexicano (es-MX) y latino de EE.UU. (es-US), conservando acento castellano solo en santos europeos selectos."
                ),
                ReleaseHighlightItem(
                    titleEn = "Real Human Choirs & Symphony Orchestras — Live Streaming + Fixed Offline Downloads",
                    titleEs = "Coros Humanos y Orquestas Sinfónicas Reales — Reproducción en Vivo y Descargas Offline Corregidas",
                    detailEn = "Fixed public-domain audio downloads with 24 verified Wikimedia Commons choral, vocal soloist & symphony orchestra recordings (Handel's Hallelujah, Beethoven's Ode to Joy, Ave Maria, Mozart's Ave Verum, Silent Night & more)—stream live immediately OR download the 8-track Choir & Symphony Pack offline in 1 tap!",
                    detailEs = "Corregimos las descargas de audio real con 24 grabaciones verificadas de coros, solistas y orquestas sinfónicas (Aleluya de Händel, Himno a la Alegría, Ave María, Mozart, Noche de Paz y más): escúchalas al instante en vivo o descarga el Paquete de 8 Coros y Sinfonías offline con un toque."
                ),
                ReleaseHighlightItem(
                    titleEn = "4-Track MIDI Sequencer, Orchestral Arranger, 18 Instruments & Standard .MID File Export",
                    titleEs = "Secuenciador MIDI de 4 Pistas, Arreglista Orquestal, 18 Instrumentos y Exportación .MID",
                    detailEn = "Compose full 4-part arrangements (Lead Melody, Choir & Harmony, Cello & Bass, Timpani & Bells) across 18 instruments including Symphony Violin, Warm Cello, Angelic Choir, French Horn, Royal Trumpet, Nylon Guitar, Bass, Celesta & Timpani—with Auto-Orchestrate, 5 orchestral presets, live playhead, offline save, and real .MID export!",
                    detailEs = "Crea arreglos completos de 4 pistas (Melodía, Coro/Armonía, Violonchelo/Bajo y Timbales/Campanas) con 18 instrumentos como Violín Sinfónico, Violonchelo, Coro Angelical, Corno Francés, Trompeta Real, Guitarra de Nylon, Contrabajo, Celesta y Timbales, con Auto-Orquestación y exportación .MID."
                ),
                ReleaseHighlightItem(
                    titleEn = "Angels Sanctuary Upgraded With Matched Real Classical Museum Paintings",
                    titleEs = "Santuario de Ángeles Actualizado con Pinturas Clásicas Reales de Museo",
                    detailEn = "Every Heavenly Choir, Known Named Angel, Unnamed Biblical Angel, and Gallery entry now displays a verified classical museum painting matching its exact story (Fra Angelico, Guido Reni, Murillo, Verrocchio, Botticini, Rembrandt, Raphael, Ribera, Carl Bloch, Bouguereau & Doré) plus bespoke classical oil paintings offline!",
                    detailEs = "Cada Coro Celestial, Ángel con Nombre, Ángel Bíblico Anónimo y obra de la galería muestra ahora una pintura clásica real de museo acorde a su historia exacta (Fra Angélico, Guido Reni, Murillo, Verrocchio, Botticini, Rembrandt, Rafael, Ribera, Carl Bloch, Bouguereau y Doré), más óleos clásicos offline."
                ),
                ReleaseHighlightItem(
                    titleEn = "Front-Page Daily Gospel Reading & Reflection (Matthew, Mark, Luke & John)",
                    titleEs = "Lectura y Reflexión del Evangelio Diario en Portada (Mateo, Marcos, Lucas y Juan)",
                    detailEn = "Every day now opens with a rotating Gospel reading, reflection, practical living step, and short prayer—with Previous/Today/Next browsing, Read Aloud (using proper 'chapter X, verse Y' speech), Save to Journal, and Ask Companion!",
                    detailEs = "Cada día te recibe con una lectura rotativa del Evangelio, reflexión, paso práctico y oración breve, con botones Anterior/Hoy/Siguiente, Escuchar en voz alta («capítulo X, versículo Y»), Guardar en Diario y Conversar."
                ),
                ReleaseHighlightItem(
                    titleEn = "Word-Synced Sign Language Avatar (Gentle 0.8× Pace) + Switch Across All 42 Avatars & Liaisons!",
                    titleEs = "Avatar de Lengua de Señas Sincronizado (0.8× Suave) + Cambia Entre los 42 Avatares y Guías",
                    detailEn = "When Sign Language is ON, speech gently paces at 0.8× so every spoken word and its ASL/LSM hand gesture stay tightly synchronized without racing ahead—and you can switch your signing interpreter to ANY in-app Companion Avatar or Section Liaison directly in the overlay or Studio Settings!",
                    detailEs = "Al activar Lengua de Señas, la voz ajusta su ritmo suavemente (0.8×) para que cada palabra y cada seña LSM/ASL avancen perfectamente sincronizadas, y puedes elegir como intérprete a cualquiera de los 42 Avatares y Guías de la app."
                ),
                ReleaseHighlightItem(
                    titleEn = "Angels Sanctuary (Tab 24) & 9 Optional Section Liaisons (With Voices, Avatars & Themes)",
                    titleEs = "Santuario de Ángeles (Pestaña 24) y 9 Guías Sagrados de Sección (Opcionales en Ajustes)",
                    detailEn = "Explore all 9 Choirs of Angels, 14 Known Named Angels, 12 Unnamed Biblical Angels & 14 Angel Artworks under a Heavenly Theme guided by Archangel Gabriel—plus 8 more Section Liaisons (Our Lady of Guadalupe, St. Thérèse, St. Bridget of Sweden, St. Odilia & St. Clare, St. Benedict Joseph Labre with French accent, St. Mary Magdalene & Infant Jesus boy voice). Toggle or remove any Liaison anytime in Studio Settings!",
                    detailEs = "Explora los 9 Coros Angélicos, 14 Ángeles Conocidos, 12 Ángeles Bíblicos sin Nombre y 14 Obras bajo un tema celestial con el Arcángel Gabriel, más 8 Guías de Sección (Virgen de Guadalupe, Sta. Teresita, Sta. Brígida, Sta. Odilia y Sta. Clara, San Benito José Labre con acento francés, Sta. María Magdalena y el Divino Niño). Actívalos o quítalos en Ajustes."
                ),
                ReleaseHighlightItem(
                    titleEn = "Complete 4-Part Catholic Catechism (CCC §§ 1–2865) & 4 Sacraments Prep (Baptism, Communion, Confirmation & Marriage)",
                    titleEs = "Catecismo Católico Completo en 4 Partes (CIC §§ 1–2865) y Preparación a 4 Sacramentos",
                    detailEn = "Browse every part, section, and chapter of the Catechism of the Catholic Church 100% offline with search & audio, seamlessly deep-linked from Baptism, First Communion, Confirmation, and Marriage preparation—complete with 15 Essential Prayers & quizzes!",
                    detailEs = "Explora cada parte, sección y capítulo del Catecismo de la Iglesia Católica 100% offline con buscador y audio, enlazado directamente con la preparación para Bautismo, Primera Comunión, Confirmación y Matrimonio, 15 Oraciones Esenciales y cuestionarios."
                ),
                ReleaseHighlightItem(
                    titleEn = "Authentic Hymn Melodies + Real Offline MP3/OGG Audio, 42 Home Handbooks + Step Diagrams, 190 Offline Bibles & Fluid AI Voices",
                    titleEs = "Melodías Reales de Himnos + MP3/OGG Offline, 42 Manuales + Diagramas, 190 Biblias y Voces IA Fluidas",
                    detailEn = "Fixed Bible verse reading so 'John 3:16' speaks 'chapter 3, verse 16' (EN) and 'capítulo 3, versículo 16' (ES) instead of clock time; synced on-screen reader captions; matched authentic hymn melodies + real downloadable offline MP3/OGG recordings; expanded Home How-To to 42 Gutenberg/Archive handbooks with bespoke instructional diagrams; expanded World Bibles to 190 offline editions; and upgraded AI Companion personalities for warmer, smoother, more natural dialogue!",
                    detailEs = "Corregimos la lectura de citas bíblicas («capítulo 3, versículo 16»), sincronizamos subtítulos, añadimos melodías reales de himnos y grabaciones MP3/OGG offline, ampliamos el Taller del Hogar a 42 manuales con diagramas paso a paso, llegamos a 190 Biblias mundiales offline y suavizamos las voces y respuestas IA para un diálogo más humano y fluido."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 26,
            versionName = "26.0",
            headlineEn = "Feminine Spanish Holy Mother Mary Voices Fix, Full-View Scriptures Layout, Enriched Home How-To & 22 Downloadable Offline Handbooks, Download/Post Community Prayers & Journal, AI One-of-a-Kind Prayer Studio, Save AI Chats to Journal & Exact Synced Counts App-Wide!",
            headlineEs = "¡Voces Femeninas Reparadas para Madre María en Español, Escrituras Sin Recortes, Taller del Hogar con 22 Manuales Descargables, Descarga/Publicación entre Comunidad y Diario, Estudio de Oración Única con IA, Guardar Chats IA en Diario y Contadores 100% Sincronizados!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Feminine Spanish Voices Fixed for Holy Mother Mary (Guadalupe & Star of the Sea)",
                    titleEs = "Voces Femeninas Reparadas para Madre María (Voz de Guadalupe y Estrella del Mar)",
                    detailEn = "Fixed an Android Spanish TTS voice token mapping where 'es-us-x-esf' resolved to a male voice—Dulce Voz de Guadalupe, Estrella del Mar Armoniosa, and all 8 Mary voice presets now use strictly verified warm, natural, fluid feminine Spanish & English voices!",
                    detailEs = "Corregimos la asignación de voces TTS en español donde 'es-us-x-esf' sonaba masculina: ahora Dulce Voz de Guadalupe, Estrella del Mar Armoniosa y las 8 voces de Madre María usan exclusivamente voces femeninas cálidas, naturales y fluidas."
                ),
                ReleaseHighlightItem(
                    titleEn = "AI One-of-a-Kind Custom Prayer Studio & Save Any AI Chat to Journal",
                    titleEs = "Estudio de Oración Única con IA y Guardar Cualquier Chat IA en el Diario",
                    detailEn = "Tap 'Custom Prayer Studio' in Converse to craft unique prayers tailored to your exact circumstance, situation & specific petition—grounded directly in Scripture, Saints' stories, Names of God (El Elyon) & all known sacred sources (works online & offline!). Plus tap Bookmark on any AI reply—or the top bar icon—to save a single reply or the entire AI conversation straight to your Journal!",
                    detailEs = "Toca «Crear Oración Única» en Conversar para redactar oraciones irrepetibles según tu circunstancia, situación y petición—basadas directamente en la Escritura, historias de Santos, Nombres de Dios y todas las fuentes sagradas (online y offline). Además guarda cualquier respuesta o toda la conversación con IA en tu Diario con 1 toque."
                ),
                ReleaseHighlightItem(
                    titleEn = "Download Community Prayers & Writings to Journal + Post Directly From Journal",
                    titleEs = "Descargar Oraciones de la Comunidad al Diario + Publicar Desde el Diario",
                    detailEn = "Save any believer's prayer, writing, or testimony from Community straight into your Spiritual Journal (with author credit & Scripture ref), AND tap the globe icon on any Journal entry to publish it directly to the auto-moderated Community Prayers & Testimonies board!",
                    detailEs = "Descarga cualquier oración, escrito o testimonio de la Comunidad directamente a tu Diario Espiritual, y toca el ícono de compartir en cualquier nota de tu Diario para publicarla en Oraciones y Testimonios de la Comunidad (con verificación automática)."
                ),
                ReleaseHighlightItem(
                    titleEn = "Enriched Home How-To Workshop + 22 Downloadable Offline Handbooks & Full-View Scriptures",
                    titleEs = "Taller del Hogar Más Detallado + 22 Manuales Descargables y Escrituras Sin Recortes",
                    detailEn = "Every Home How-To guide now includes time estimates, prep checklists, exact measurements & workshop tips, troubleshooting fixes, and 22 free Gutenberg.org/Archive.org handbooks downloadable inside the app for offline reading! Also fixed the Scriptures tab so filters scroll smoothly with generous reading room.",
                    detailEs = "Cada guía del Hogar ahora incluye tiempo estimado, preparación, medidas exactas, soluciones a errores comunes y 22 manuales gratuitos de Gutenberg/Archive.org descargables dentro de la app. También arreglamos la pestaña de Escrituras para dar amplio espacio de lectura."
                ),
                ReleaseHighlightItem(
                    titleEn = "100% Synced Live Feature & Tab Counts Across Today, Treasury, Kids Garden & Tutorial",
                    titleEs = "Contadores Reales 100% Sincronizados en Hoy, Tesoro, Jardín Infantil y Tutorial",
                    detailEn = "Every tab badge, Today dashboard tile, Tutorial tour, and Privacy summary now pulls from one unified live catalog metrics engine so every displayed count matches the exact items inside its section!",
                    detailEs = "Todas las pestañas, tarjetas de inicio, tutorial y política de privacidad ahora se sincronizan con un único motor de conteo real para coincidir exactamente con el contenido de cada sección."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 25,
            versionName = "25.0",
            headlineEn = "Names of God (Starting With El Elyon), Revolving Front-Page Daily Prayer/Devotional/Reflection, Reliable Daily Notifications Fix, Extensive Intercessors & Patron Saints Guide, Jehovah's Witnesses Perspective, Multi-Faith Glossary, 12-Chapter Detailed Bible History & Community Prayers/Writings/Testimonies Board!",
            headlineEs = "¡Nombres de Dios (desde El Elyon), Oración/Devocional/Reflexión Diaria Rotativa, Corrección de Notificaciones Diarias, Guía Completa de Intercesores y Santos Patronos, Perspectiva Testigos de Jehová, Glosario Multife, Historia Bíblica Detallada y Tablón de Oraciones, Escritos y Testimonios!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "Heart of the Faith: Sacred Names of God Starting With EL ELYON",
                    titleEs = "Corazón de la Fe: Nombres Sagrados de Dios Comenzando por EL ELYON",
                    detailEn = "Right after Ecumenism on the front page, explore 15 Sacred Names of God starting with El Elyon (God Most High), YHWH, Elohim, Adonai, El Shaddai, El Roi, Yahweh Jireh, Yahweh Rapha, Yahweh Shalom & Abba/Emmanuel—complete with Hebrew scripts, meanings, Scripture & Read-Aloud!",
                    detailEs = "Justo después de Ecumenismo en la portada, explora 15 Nombres Sagrados de Dios desde El Elyon (Dios Altísimo), YHWH, Elohim, Adonai, El Shaddai, El Roi, Yahveh Jireh, Rafa, Shalom y Abba/Emmanuel con hebreo, citas bíblicas y lectura en voz alta."
                ),
                ReleaseHighlightItem(
                    titleEn = "Revolving Front-Page Daily Prayer, Devotional & Reflection + Fixed Daily Notifications",
                    titleEs = "Oración, Devocional y Reflexión Diaria Rotativa + Notificaciones Diarias Reparadas",
                    detailEn = "Today now greets you with an automatically rotating Daily Prayer, Daily Devotional & Daily Reflection (with Prev/Today/Next day arrows & Listen audio), AND daily notifications now use Doze-safe alarms, automatic reboot/timezone recovery, a high-importance channel, and live OS diagnostics in Studio Settings!",
                    detailEs = "Hoy ahora muestra cada día una nueva Oración, Devocional y Reflexión rotativa con audio, y las notificaciones diarias fueron reparadas con alarmas seguras ante Doze, restauración automática tras reinicio, canal de alta importancia y diagnóstico en Ajustes."
                ),
                ReleaseHighlightItem(
                    titleEn = "Extensive Intercessors & Patron Saints Guide (36 Life Petitions & How-To Steps)",
                    titleEs = "Guía Extensa de Intercesores y Santos Patronos (36 Necesidades y Pasos)",
                    detailEn = "Brand-new Treasury tab with step-by-step instructions on how to be an intercessor (7 steps), how to ask friends & Saints for intercession (6 steps with Latria vs. Dulia clarity), and 36 searchable life petitions linked to Patron Saints with patronage, stories, instructions & complete prayers!",
                    detailEs = "Nueva pestaña en Tesoro con guías paso a paso sobre cómo ser intercesor (7 pasos), cómo pedir intercesión (6 pasos), y 36 necesidades de la vida vinculadas a sus Santos Patronos con historia, instrucciones y oraciones completas."
                ),
                ReleaseHighlightItem(
                    titleEn = "Jehovah's Witnesses Perspective, Expanded Multi-Faith Glossary & 12-Chapter Detailed Bible History",
                    titleEs = "Perspectiva Testigos de Jehová, Glosario Multife Ampliado e Historia Bíblica Detallada",
                    detailEn = "Added Jehovah's Witnesses to Faith Perspectives, World Bibles & Daily News (JW.org RSS), expanded the Glossary with 50+ terms spanning ALL faiths & perspectives in the app, and upgraded Bible History to 12 full detailed chapters with stories, key figures & historical/Scripture references!",
                    detailEs = "Añadimos Testigos de Jehová a Perspectivas, Biblias y Noticias (JW.org), ampliamos el Glosario con 50+ términos de todas las fes y perspectivas de la app, y expandimos la Historia Bíblica a 12 capítulos completos con relatos y referencias históricas."
                ),
                ReleaseHighlightItem(
                    titleEn = "Community Message Board: Share Your Own Prayers, Writings, Testimonies & Faith Experiences",
                    titleEs = "Tablón Comunitario: Publica Tus Propias Oraciones, Escritos, Testimonios y Experiencias",
                    detailEn = "New 'Prayers & Testimonies' tab in the auto-moderated Community Board where believers share personal prayers, miracles/testimonies, poems/spiritual writings, faith experiences & intercession requests—with live 'Amen / Praying With You' support!",
                    detailEs = "Nueva pestaña «Oraciones y Testimonios» en la Comunidad auto-moderada para publicar oraciones personales, milagros, escritos, experiencias de fe y peticiones con botón en vivo «Amén / Orando Contigo»."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 24,
            versionName = "24.0",
            headlineEn = "Create & Share Your Own Music on the Message Board (with Inline Preview & Download), Weekly Auto-Generated Stories, In-App Ebook Viewer, Expanded Earth Climate/Science/Medicine & Family Self-Sufficient How-To Workshop!",
            headlineEs = "¡Crea y Comparte tu Propia Música en el Tablón (con Vista Previa y Descarga), Historias Semanales Auto-Generadas, Visor de Ebooks, Ciencia/Clima/Medicina y Taller Familiar de Autosuficiencia!",
            highlights = listOf(
                ReleaseHighlightItem(
                    titleEn = "User Music Creator Studio & Community Message Board Shared Music",
                    titleEs = "Estudio Creador de Música Propia y Música Compartida en el Tablón",
                    detailEn = "Compose and save songs offline with lyrics, 9 playable instruments + ensemble layers, BPM, key, tap-to-play melody note pad, and auto-generated 6-string guitar tablature! Share straight to the Community Message Board (with pre-upload safety checks) where others preview live audio, switch instruments, view lyrics/tablature right on the post, and tap 'Download to App' for offline playback!",
                    detailEs = "Compón y guarda canciones offline con letra, 9 instrumentos en vivo + acompañamiento, tempo, tono, teclado de notas y tablatura automática de 6 cuerdas. Compártelas en el Tablón Comunitario (con auto-moderación) donde otros escuchan la vista previa en vivo directo en la publicación y tocan «Descargar a la App»."
                ),
                ReleaseHighlightItem(
                    titleEn = "Weekly Auto-Generated Bible & Saint Stories (Classical & Kids)",
                    titleEs = "Nuevas Historias Semanales de Santos y Biblia (Clásicas e Infantiles)",
                    detailEn = "Both Classical Stories and Kids Stories now auto-generate a fresh Saint & Bible story every week with audio narration, in-app matched artwork + weekly public-domain artwork download fallback, keeping all past generated stories permanently in your app list!",
                    detailEs = "Tanto Historias Clásicas como Cuentos Infantiles generan automáticamente un nuevo relato semanal de Santos y de la Biblia con narración por voz y arte de la app o descargado de dominio público, guardando siempre las historias anteriores en tu lista."
                ),
                ReleaseHighlightItem(
                    titleEn = "Gutenberg.org & Archive.org Christian Library + Dedicated In-App Ebook Viewer",
                    titleEs = "Biblioteca Cristiana Gutenberg/Archive.org + Visor de Ebooks Integrado",
                    detailEn = "Discover 30+ curated & continuously expanding Christian/Catholic books with cover thumbnails, open EPUB, TXT, HTML & PDF directly inside Sacred Light's dedicated In-App Ebook Viewer (with chapter navigation, page controls & font sizing), and save books inside the app for offline reading!",
                    detailEs = "Explora más de 30 libros cristianos y católicos en constante crecimiento con portadas, abre EPUB, TXT, HTML y PDF directo en el Visor de Ebooks integrado (con capítulos, páginas y tamaño de letra) y guárdalos dentro de la app sin conexión."
                ),
                ReleaseHighlightItem(
                    titleEn = "Expanded Earth Stewardship (Climate Change, Environmental Science & Medicine)",
                    titleEs = "Tierra Ampliada: Ciencia Ambiental, Cambio Climático y Medicina",
                    detailEn = "Added dedicated Climate Change & Medicine/Healing categories plus expanded Environmental Science deep-dives covering ecosystems, clean grids, soil carbon, biodiversity, holistic health & stewardship of God's creation.",
                    detailEs = "Añadimos categorías dedicadas a Cambio Climático y Medicina/Salud más guías profundas de Ciencia Ambiental sobre ecosistemas, energía limpia, suelos, biodiversidad y cuidado integral de la creación."
                ),
                ReleaseHighlightItem(
                    titleEn = "NEW Family, Home, Morals, Ethics, Self-Help & Self-Sufficient 'How-To' Workshop",
                    titleEs = "NUEVO Taller de Familia, Hogar, Valores, Ética, Autoayuda y Guías «Cómo Hacer»",
                    detailEn = "A brand-new Treasury tab with step-by-step wholesome guides on family morals, ethics & self-help plus hands-on self-sufficiency tutorials: knitting, sewing, breadmaking & cooking, organic gardening, fishing, carpentry, welding fundamentals, family science projects, prospecting, engineering & sustainable architecture!",
                    detailEs = "Nueva pestaña en Tesoro con guías paso a paso de moral, valores, ética familiar y autoayuda, más tutoriales prácticos de autosuficiencia: tejido, costura, cocina y panadería, huerta orgánica, pesca, carpintería, soldadura, proyectos científicos, prospección, ingeniería y arquitectura sostenible."
                )
            )
        ),
        AppReleaseNote(
            versionCode = 23,
            versionName = "23.0",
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
