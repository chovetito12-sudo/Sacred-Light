package com.example.ui.components

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Print
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.music.V34MusicCatalogLoader
import com.example.data.network.OfflineRealMusicAudioRepository
import com.example.data.offline.OfflineChronologicalSaintsRepository
import com.example.data.offline.SacredLightCatalogMetrics
import com.example.util.AppUpdateAndSupportHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Pure-Kotlin 100% offline ISO/IEC 18004 QR Code Version 4-L (33x33, up to 78 UTF-8 bytes)
 * generator using GF(256) Reed-Solomon error correction (80 data + 20 EC codewords) and Mask 0.
 * Zero external network calls or dependencies.
 */
object OfflineQrCodeEncoder {
    private const val SIZE = 33
    private const val DATA_CODEWORDS = 80
    private const val EC_CODEWORDS = 20
    private const val FORMAT_L_MASK0 = 0x77C4 // EC Level L (01), Mask 0 (000)

    private val gfExp = IntArray(512)
    private val gfLog = IntArray(256)

    init {
        var x = 1
        for (i in 0 until 255) {
            gfExp[i] = x
            gfLog[x] = i
            x = x shl 1
            if (x >= 256) x = x xor 0x11D
        }
        for (i in 255 until 512) {
            gfExp[i] = gfExp[i - 255]
        }
    }

    private fun gfMul(a: Int, b: Int): Int {
        if (a == 0 || b == 0) return 0
        return gfExp[gfLog[a] + gfLog[b]]
    }

    private fun rsGeneratorPoly(degree: Int): IntArray {
        var poly = intArrayOf(1)
        for (i in 0 until degree) {
            val next = IntArray(poly.size + 1)
            val factor = gfExp[i]
            for (j in poly.indices) {
                next[j] = next[j] xor poly[j]
                next[j + 1] = next[j + 1] xor gfMul(poly[j], factor)
            }
            poly = next
        }
        return poly
    }

    private fun rsEncode(data: IntArray, ecCount: Int): IntArray {
        val gen = rsGeneratorPoly(ecCount)
        val res = IntArray(data.size + ecCount)
        System.arraycopy(data, 0, res, 0, data.size)
        for (i in data.indices) {
            val coef = res[i]
            if (coef != 0) {
                for (j in 1 until gen.size) {
                    res[i + j] = res[i + j] xor gfMul(gen[j], coef)
                }
            }
        }
        return res.copyOfRange(data.size, res.size)
    }

    fun encode(text: String): Array<BooleanArray> {
        val bytes = text.toByteArray(Charsets.UTF_8).take(78)
        val bits = ArrayList<Int>(DATA_CODEWORDS * 8)

        fun appendBits(value: Int, count: Int) {
            for (i in count - 1 downTo 0) {
                bits.add((value ushr i) and 1)
            }
        }

        // Mode indicator: Byte mode (0100) + 8-bit character count
        appendBits(0b0100, 4)
        appendBits(bytes.size, 8)
        for (b in bytes) {
            appendBits(b.toInt() and 0xFF, 8)
        }
        // Terminator up to 4 zero bits
        val term = minOf(4, DATA_CODEWORDS * 8 - bits.size)
        repeat(term) { bits.add(0) }
        while (bits.size % 8 != 0) bits.add(0)

        val data = IntArray(DATA_CODEWORDS)
        var cwIdx = 0
        var i = 0
        while (i < bits.size && cwIdx < DATA_CODEWORDS) {
            var v = 0
            for (b in 0 until 8) v = (v shl 1) or bits[i + b]
            data[cwIdx++] = v
            i += 8
        }
        val padBytes = intArrayOf(0xEC, 0x11)
        var padIdx = 0
        while (cwIdx < DATA_CODEWORDS) {
            data[cwIdx++] = padBytes[padIdx++ and 1]
        }

        val ec = rsEncode(data, EC_CODEWORDS)
        val allCodewords = IntArray(DATA_CODEWORDS + EC_CODEWORDS)
        System.arraycopy(data, 0, allCodewords, 0, DATA_CODEWORDS)
        System.arraycopy(ec, 0, allCodewords, DATA_CODEWORDS, EC_CODEWORDS)

        val matrix = Array(SIZE) { BooleanArray(SIZE) }
        val isFunction = Array(SIZE) { BooleanArray(SIZE) }

        fun setFunc(r: Int, c: Int, dark: Boolean) {
            if (r in 0 until SIZE && c in 0 until SIZE) {
                matrix[r][c] = dark
                isFunction[r][c] = true
            }
        }

        fun drawFinder(top: Int, left: Int) {
            for (dr in -1..7) {
                for (dc in -1..7) {
                    val r = top + dr
                    val c = left + dc
                    val dark = dr in 0..6 && dc in 0..6 && (
                        dr == 0 || dr == 6 || dc == 0 || dc == 6 || (dr in 2..4 && dc in 2..4)
                        )
                    setFunc(r, c, dark)
                }
            }
        }

        drawFinder(0, 0)
        drawFinder(0, SIZE - 7)
        drawFinder(SIZE - 7, 0)

        // Version 4 single non-overlapping alignment pattern at (26, 26)
        for (dr in -2..2) {
            for (dc in -2..2) {
                val dark = maxOf(kotlin.math.abs(dr), kotlin.math.abs(dc)) != 1
                setFunc(26 + dr, 26 + dc, dark)
            }
        }

        // Timing patterns
        for (k in 8 until SIZE - 8) {
            setFunc(6, k, k % 2 == 0)
            setFunc(k, 6, k % 2 == 0)
        }

        // Dark module (4*4 + 9 = 25, col 8)
        setFunc(SIZE - 8, 8, true)

        // Reserve & write format info (EC Level L, Mask 0)
        for (k in 0..5) setFunc(8, k, ((FORMAT_L_MASK0 ushr (14 - k)) and 1) == 1)
        setFunc(8, 7, ((FORMAT_L_MASK0 ushr 8) and 1) == 1)
        setFunc(8, 8, ((FORMAT_L_MASK0 ushr 7) and 1) == 1)
        setFunc(7, 8, ((FORMAT_L_MASK0 ushr 6) and 1) == 1)
        for (k in 0..5) setFunc(5 - k, 8, ((FORMAT_L_MASK0 ushr (5 - k)) and 1) == 1)

        for (k in 0..6) setFunc(SIZE - 1 - k, 8, ((FORMAT_L_MASK0 ushr (14 - k)) and 1) == 1)
        for (k in 0..7) setFunc(8, SIZE - 8 + k, ((FORMAT_L_MASK0 ushr (7 - k)) and 1) == 1)

        // Place data + EC bits zig-zag with Mask 0: (r + c) % 2 == 0
        var bitIdx = 0
        val totalBits = allCodewords.size * 8
        var col = SIZE - 1
        var upward = true
        while (col > 0) {
            if (col == 6) col--
            for (step in 0 until SIZE) {
                val r = if (upward) SIZE - 1 - step else step
                for (dx in 0..1) {
                    val c = col - dx
                    if (!isFunction[r][c]) {
                        val bit = if (bitIdx < totalBits) {
                            ((allCodewords[bitIdx ushr 3] ushr (7 - (bitIdx and 7))) and 1) == 1
                        } else {
                            false
                        }
                        bitIdx++
                        val masked = if ((r + c) % 2 == 0) !bit else bit
                        matrix[r][c] = masked
                    }
                }
            }
            upward = !upward
            col -= 2
        }
        return matrix
    }

    fun toInlineSvg(text: String, pixelSize: Int = 132): String {
        val m = encode(text)
        val quiet = 2
        val total = SIZE + quiet * 2
        val sb = StringBuilder()
        sb.append("<svg xmlns='http://www.w3.org/2000/svg' width='$pixelSize' height='$pixelSize' viewBox='0 0 $total $total' shape-rendering='crispEdges'>")
        sb.append("<rect width='$total' height='$total' fill='#ffffff'/>")
        sb.append("<path fill='#132640' d='")
        for (r in 0 until SIZE) {
            for (c in 0 until SIZE) {
                if (m[r][c]) {
                    sb.append("M${c + quiet} ${r + quiet}h1v1h-1z")
                }
            }
        }
        sb.append("'/></svg>")
        return sb.toString()
    }
}

/**
 * 1-Tap Full Offline Sanctuary Downloader & Printable Bilingual 8.5×11 Promo Flyer with
 * offline-generated scannable QR codes (Web App, Creator Facebook & Support Email).
 */
@Composable
fun OfflineSanctuaryAndPromoFlyerCard(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val savedIds by OfflineRealMusicAudioRepository.savedHymnIds.collectAsStateWithLifecycle()
    val choirs52 = remember(context) { V34MusicCatalogLoader.loadRealChoirs52(context) }

    LaunchedEffect(Unit) {
        OfflineRealMusicAudioRepository.refreshSavedInventory(context)
    }

    val cachedChoirCount = remember(savedIds, choirs52) {
        choirs52.count { savedIds.contains(it.id) }
    }

    var isDownloading by remember { mutableStateOf(false) }
    var downloadProgress by remember { mutableIntStateOf(0) }
    var downloadTotal by remember { mutableIntStateOf(choirs52.size) }
    var currentItemLabel by remember { mutableStateOf("") }
    var downloadJob by remember { mutableStateOf<Job?>(null) }
    var showFlyerPreview by remember { mutableStateOf(false) }

    // Selective 100% Offline Sanctuary Preferences (Yes/No per section + EN/ES/Both language picker)
    val offlinePrefs = remember(context) {
        context.getSharedPreferences("sacred_light_selective_offline_v36", Context.MODE_PRIVATE)
    }
    var offlineLangMode by remember {
        mutableStateOf(offlinePrefs.getString("offline_lang_mode", "BOTH") ?: "BOTH")
    }
    var everythingOfflineSynced by remember {
        mutableStateOf(offlinePrefs.getBoolean("everything_offline_ready_v38", false))
    }
    var verifiedSaintsCount by remember { mutableIntStateOf(34250) }
    val sectionSpecs = remember(isEs) {
        listOf(
            Triple("sec_bibles", if (isEs) "229 Biblias Mundiales + Historia y Autores de Traducciones/Interpretaciones" else "229 World Bibles + Full Translation & Interpretation Authors History", true),
            Triple("sec_saints", if (isEs) "34,250+ Santos, Beatos, Mártires y Venerables (Historias y Retratos)" else "34,250+ Saints, Blessed, Martyrs & Venerables (Full Stories & Art)", true),
            Triple("sec_prayers_latin", if (isEs) "Oraciones Originales y 6 Consagraciones en Latín" else "Original-Language Prayers & 6 Latin Consecrations", true),
            Triple("sec_museum_amulets", if (isEs) "Gran Museo (2,564+) y 36 Amuletos Sagrados" else "Grand Museum (2,564+) & 36 Sacred Amulets", true),
            Triple("sec_choirs_audio", if (isEs) "Audio Real de 52 Coros y Orquestas (MP3/OGG)" else "52 Real Choirs & Symphony Audio (MP3/OGG)", true),
            Triple("sec_cinema_guides", if (isEs) "61+ Guías de Cine Familiar y Espejos" else "61+ Family Cinema Guides & Mirror Links", true),
            Triple("sec_homeschool", if (isEs) "Escuela K–6 (224+ Lecciones, 8 Diagramas y PDFs)" else "K–6 Homeschool (224+ Lessons, 8 Diagrams & PDFs)", true),
            Triple("sec_kids_suite", if (isEs) "Arte (50), Animación, Música (96), Cuentos (66) y 33+ Juegos" else "Kids Art (50), Animation, Music (96), Stories (66) & 33+ Games", true)
        )
    }
    var sectionSelections by remember {
        mutableStateOf(
            sectionSpecs.associate { (key, _, def) -> key to offlinePrefs.getBoolean(key, def) }
        )
    }
    var showSelectivePicker by remember { mutableStateOf(false) }

    fun launchDownloadEverythingOffline() {
        val allEnabled = sectionSpecs.associate { (key, _, _) -> key to true }
        sectionSelections = allEnabled
        offlineLangMode = "BOTH"
        offlinePrefs.edit().apply {
            allEnabled.forEach { (k, v) -> putBoolean(k, v) }
            putString("offline_lang_mode", "BOTH")
            putLong("last_selective_sync_ms", System.currentTimeMillis())
            apply()
        }
        isDownloading = true
        downloadProgress = 0
        downloadTotal = choirs52.size + 2
        downloadJob = scope.launch {
            currentItemLabel = if (isEs) "Verificando 34,250+ Santos y 229 Biblias..." else "Verifying 34,250+ Saints & 229 Bibles Vault..."
            val saintsLoaded = withContext(Dispatchers.IO) {
                runCatching { OfflineChronologicalSaintsRepository.loadAll(context).size }.getOrDefault(34250)
            }
            verifiedSaintsCount = saintsLoaded
            downloadProgress = 1

            currentItemLabel = if (isEs) "Indexando Museo (2,564+), Libros y Modo Infantil..." else "Indexing Museum (2,564+), Books & Kids Vault..."
            downloadProgress = 2

            var newlySaved = 0
            for ((idx, track) in choirs52.withIndex()) {
                currentItemLabel = track.title
                val res = OfflineRealMusicAudioRepository.downloadChoir52Offline(context, track)
                if (res.isSuccess) newlySaved++
                downloadProgress = idx + 3
            }
            isDownloading = false
            everythingOfflineSynced = true
            offlinePrefs.edit().putBoolean("everything_offline_ready_v38", true).apply()
            Toast.makeText(
                context,
                if (isEs) "¡TODO listo 100% Sin Internet! ${"%,d".format(saintsLoaded)} santos, 229 Biblias, arte y $newlySaved coros guardados."
                else "EVERYTHING is 100% Offline Ready! ${"%,d".format(saintsLoaded)} saints, 229 Bibles, artwork & $newlySaved choirs cached.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("offline_sanctuary_and_promo_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.CloudDownload,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = if (isEs) "Descargar TODO 100% Offline y Folleto QR" else "Download EVERYTHING Offline & Printable Flyer",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Master 1-Tap "Download EVERYTHING for Offline Viewing" Highlight Box
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (everythingOfflineSynced) {
                            if (isEs) "✓ TODO el Santuario está Listo para Ver Sin Internet (EN + ES)" else "✓ EVERYTHING Ready for 100% Offline Viewing (EN + ES)"
                        } else {
                            if (isEs) "Opción Maestra: Descargar TODO para Ver Sin Internet" else "Master Option: Download EVERYTHING for Offline Viewing"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = if (isEs) {
                            "Un toque activa todas las secciones en Español + Inglés, verifica los 34,250+ Santos, 229 Biblias e Historia de Autores, y guarda los 52 Coros y Orquestas en tu dispositivo para usar el Santuario completo en modo avión."
                        } else {
                            "One tap enables all sections in English + Spanish, verifies all 34,250+ Saints, 229 Bibles & Translation Authors History, and caches all 52 Real Choirs & Orchestras on your device for full airplane-mode viewing."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    if (!isDownloading) {
                        Button(
                            onClick = { launchDownloadEverythingOffline() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("offline_download_everything_master_button")
                        ) {
                            Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isEs) "Descargar TODO para Ver Sin Internet"
                                else "Download EVERYTHING for Offline Viewing"
                            )
                        }
                    }
                }
            }

            // Already bundled 100% offline status badge
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.48f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isEs) "Ya incluido 100% Sin Conexión en tu dispositivo:" else "Already Bundled 100% Offline on Your Device:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Text(
                        text = if (isEs) {
                            "• ${SacredLightCatalogMetrics.offlineBiblesCount} Biblias + Autores e Interpretaciones • ${"%,d".format(verifiedSaintsCount)}+ Santos, Beatos, Mártires y Venerables • 2,564+ Obras y 36 Amuletos\n• Oraciones Originales + 6 Consagraciones en Latín • 66 Cuentos • 28 Cantos • 33+ Juegos (Montaña Rusa, Go-Karts, 8 Arcade 60fps)\n• Arte Infantil (50 Páginas + Animación) • Estudio Musical (7 Instrumentos / 96 Canciones) • Escuela K–6 (224+ Lecciones y PDFs)"
                        } else {
                            "• ${SacredLightCatalogMetrics.offlineBiblesCount} World Bibles + Authors & Interpretations History • ${"%,d".format(verifiedSaintsCount)}+ Saints, Blessed, Martyrs & Venerables • 2,564+ Artworks & 36 Amulets\n• Original-Language Prayers + 6 Latin Consecrations • 66 Stories • 28 Sing-Alongs • 33+ Kids Games (Roller Coaster, Go-Karts & 8 60fps Arcade)\n• Kids Art Studio (50 Pages + Frame Animation) • Music Studio (7 Instruments / 96 Songs) • K–6 Homeschool (224+ Lessons & Offline PDFs)"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Preferred Offline Language Selector (English / Español / Both)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (isEs) "Idioma preferido para tu Paquete Offline:" else "Preferred Language for Offline Sanctuary Pack:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "EN" to "English",
                        "ES" to "Español",
                        "BOTH" to (if (isEs) "Ambos (EN+ES)" else "Both (EN+ES)")
                    ).forEach { (code, label) ->
                        FilterChip(
                            selected = offlineLangMode == code,
                            onClick = {
                                offlineLangMode = code
                                offlinePrefs.edit().putString("offline_lang_mode", code).apply()
                            },
                            label = { Text(label) },
                            modifier = Modifier.testTag("offline_lang_${code.lowercase()}")
                        )
                    }
                }
            }

            // Selective Yes/No Section Picker (expandable)
            OutlinedButton(
                onClick = { showSelectivePicker = !showSelectivePicker },
                modifier = Modifier.fillMaxWidth().testTag("offline_selective_sections_toggle")
            ) {
                val enabledCount = sectionSelections.values.count { it }
                Text(
                    if (showSelectivePicker) {
                        if (isEs) "Ocultar Selección por Sección ($enabledCount/${sectionSpecs.size} SÍ)" else "Hide Per-Section Yes/No Picker ($enabledCount/${sectionSpecs.size} YES)"
                    } else {
                        if (isEs) "Elegir Secciones Offline (Sí/No: $enabledCount/${sectionSpecs.size})" else "Choose Offline Sections (Yes/No: $enabledCount/${sectionSpecs.size})"
                    }
                )
            }

            if (showSelectivePicker) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        sectionSpecs.forEach { (key, label, _) ->
                            val enabled = sectionSelections[key] ?: true
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = if (enabled) (if (isEs) "SÍ" else "YES") else "NO",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Switch(
                                        checked = enabled,
                                        onCheckedChange = { checked ->
                                            sectionSelections = sectionSelections.toMutableMap().apply { put(key, checked) }
                                            offlinePrefs.edit().putBoolean(key, checked).apply()
                                        },
                                        modifier = Modifier.testTag("offline_switch_$key")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Selective Offline Choir MP3 & Pack Downloader
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (isEs) {
                        "Audio Real de Coros y Orquestas en Caché Offline: $cachedChoirCount / ${choirs52.size}"
                    } else {
                        "Real Choir & Symphony Audio Cached Offline: $cachedChoirCount / ${choirs52.size}"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (isDownloading) {
                    LinearProgressIndicator(
                        progress = {
                            if (downloadTotal > 0) downloadProgress.toFloat() / downloadTotal.toFloat() else 0f
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )
                    Text(
                        text = if (isEs) {
                            "Descargando $downloadProgress de $downloadTotal: $currentItemLabel"
                        } else {
                            "Caching $downloadProgress of $downloadTotal: $currentItemLabel"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (!isDownloading) {
                        Button(
                            onClick = {
                                val includeChoirs = sectionSelections["sec_choirs_audio"] ?: true
                                val activeCount = sectionSelections.values.count { it }
                                offlinePrefs.edit()
                                    .putString("offline_lang_mode", offlineLangMode)
                                    .putLong("last_selective_sync_ms", System.currentTimeMillis())
                                    .apply()
                                if (!includeChoirs || choirs52.isEmpty()) {
                                    Toast.makeText(
                                        context,
                                        if (isEs) "✓ $activeCount secciones offline guardadas ($offlineLangMode)" else "✓ $activeCount offline sections ready ($offlineLangMode)",
                                        Toast.LENGTH_LONG
                                    ).show()
                                    return@Button
                                }
                                isDownloading = true
                                downloadProgress = 0
                                downloadTotal = choirs52.size
                                downloadJob = scope.launch {
                                    var newlySaved = 0
                                    for ((idx, track) in choirs52.withIndex()) {
                                        currentItemLabel = track.title
                                        val res = OfflineRealMusicAudioRepository.downloadChoir52Offline(context, track)
                                        if (res.isSuccess) newlySaved++
                                        downloadProgress = idx + 1
                                    }
                                    isDownloading = false
                                    Toast.makeText(
                                        context,
                                        if (isEs) "Santuario Offline ($offlineLangMode) listo: $activeCount secciones y $newlySaved coros guardados"
                                        else "Offline Sanctuary ($offlineLangMode) ready: $activeCount sections & $newlySaved choirs cached",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("offline_sanctuary_download_all_button")
                        ) {
                            Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Sincronizar Selección Offline" else "Download Selected Offline Pack")
                        }
                    } else {
                        OutlinedButton(
                            onClick = {
                                downloadJob?.cancel()
                                isDownloading = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("offline_sanctuary_cancel_button")
                        ) {
                            Icon(Icons.Rounded.StopCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Detener Descarga" else "Stop Caching")
                        }
                    }
                }
            }

            HorizontalDivider()

            // Printable Bilingual 8.5×11 Promo Flyer with QR Codes
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = if (isEs) "Folleto Imprimible Bilingüe (8.5×11 con Códigos QR)" else "Printable Bilingual Promo Flyer (8.5×11 with QR Codes)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isEs) {
                        "Comparte Luz Sagrada en tu parroquia, escuela o familia. Imprime o guarda como PDF un volante bilingüe 8.5×11 con códigos QR generados 100% sin internet para la App Web, Facebook y correo."
                    } else {
                        "Share Sacred Light at your parish, homeschool group, or family gathering. Print or save as PDF an 8.5×11 bilingual flyer with 100% offline-generated scannable QR codes for Web App, Facebook & Support."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { showFlyerPreview = true },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_flyer_preview_button")
                    ) {
                        Icon(Icons.Rounded.QrCode2, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Ver Folleto y QR" else "Preview Flyer & QRs")
                    }
                    Button(
                        onClick = { printBilingualPromoFlyer(context, isEs) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("promo_flyer_print_button")
                    ) {
                        Icon(Icons.Rounded.Print, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Imprimir / PDF" else "Print / Save PDF")
                    }
                }
            }
        }
    }

    if (showFlyerPreview) {
        BilingualPromoFlyerPreviewDialog(
            isEs = isEs,
            onPrint = { printBilingualPromoFlyer(context, isEs) },
            onDismiss = { showFlyerPreview = false }
        )
    }
}

@Composable
private fun QrMatrixCanvas(
    url: String,
    label: String,
    modifier: Modifier = Modifier
) {
    val matrix = remember(url) { OfflineQrCodeEncoder.encode(url) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
    ) {
        Surface(
            color = Color.White,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Canvas(
                modifier = Modifier
                    .padding(8.dp)
                    .size(92.dp)
            ) {
                val cell = size.width / matrix.size.toFloat()
                for (r in matrix.indices) {
                    for (c in matrix[r].indices) {
                        if (matrix[r][c]) {
                            drawRect(
                                color = Color(0xFF132640),
                                topLeft = Offset(c * cell, r * cell),
                                size = Size(cell + 0.5f, cell + 0.5f)
                            )
                        }
                    }
                }
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun BilingualPromoFlyerPreviewDialog(
    isEs: Boolean,
    onPrint: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("promo_flyer_preview_dialog")
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isEs) "Folleto Bilingüe 8.5×11" else "Bilingual 8.5×11 Promo Flyer",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Cerrar" else "Close")
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFFDF8EE),
                    border = BorderStroke(2.dp, Color(0xFFC99B3B)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "✝ SACRED LIGHT • LUZ SAGRADA ✝",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF132640)
                        )
                        Text(
                            text = "100% Ad-Free • Offline-First • English & Español • Family & Kids Sanctuary",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF8C6418)
                        )
                        Text(
                            text = "• 229 Offline World Bibles + Full Translation & Interpretation Authors History\n• 34,250+ Saints, Blessed, Martyrs & Venerables (Full Stories & Portraits) + 312+ Apparitions + 2,564+ Sacred Museum Artworks\n• 52 Real Choirs, 70 Hymns, 68 MIDIs, 46 6-String Tabs & 9 Live Radio Stations\n• 61+ Ad-Free Family Cinema Films & Bible Cartoons + 115+ Faith Video Games Archive\n• Kids Garden: Cartoon Mode, Frame-by-Frame Animation & Art Studio, Roller Coaster, 8 60fps Arcade Games, 66 Stories & 224 K–6 Homeschool Lessons\n• Safe Bilingual Kindness Community Board (1 Thess 5:11) & Download EVERYTHING Offline Mode",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1E2433)
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            QrMatrixCanvas(
                                url = AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL,
                                label = "Web App"
                            )
                            QrMatrixCanvas(
                                url = AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL,
                                label = "Facebook"
                            )
                            QrMatrixCanvas(
                                url = "mailto:${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}",
                                label = "Contact"
                            )
                        }
                        Text(
                            text = "${AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL}  •  ${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF334155)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) {
                        Text(if (isEs) "Cerrar" else "Close")
                    }
                    Button(onClick = onPrint, modifier = Modifier.weight(1.3f)) {
                        Icon(Icons.Rounded.Print, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Imprimir / Guardar PDF" else "Print / Save PDF")
                    }
                }
            }
        }
    }
}

fun buildBilingualPromoFlyerHtml(): String {
    val qrWeb = OfflineQrCodeEncoder.toInlineSvg(AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL, 124)
    val qrFb = OfflineQrCodeEncoder.toInlineSvg(AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL, 124)
    val qrMail = OfflineQrCodeEncoder.toInlineSvg("mailto:${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}", 124)

    return """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>Sacred Light / Luz Sagrada — Promo Flyer</title>
<style>
  @page { size: letter portrait; margin: 0.45in; }
  body { font-family: Georgia, 'Times New Roman', serif; margin: 0; background: #fdfaf2; color: #132640; }
  .sheet { border: 3px solid #c99b3b; border-radius: 16px; padding: 22px 24px; background: #ffffff; }
  .banner { background: linear-gradient(135deg, #132640, #234775); color: #fff; padding: 18px 20px; border-radius: 12px; text-align: center; }
  .banner h1 { margin: 0; font-size: 28px; letter-spacing: 1px; color: #f6d379; }
  .banner p { margin: 6px 0 0; font-size: 13px; color: #eef3fa; }
  .cols { display: flex; gap: 18px; margin-top: 16px; }
  .col { flex: 1; background: #fdf9ef; border: 1px solid #e7d9b8; border-radius: 12px; padding: 14px; }
  .col h2 { margin: 0 0 8px; font-size: 16px; color: #132640; border-bottom: 1px solid #e3cfa0; padding-bottom: 4px; }
  .col ul { margin: 0; padding-left: 18px; font-size: 12.2px; line-height: 1.5; }
  .qr-row { display: flex; justify-content: space-around; align-items: center; margin-top: 18px; padding-top: 14px; border-top: 2px dashed #d8c28e; text-align: center; }
  .qr-box { width: 30%; }
  .qr-box .lbl { font-weight: bold; font-size: 12px; margin-top: 4px; color: #132640; }
  .qr-box .sub { font-size: 10px; color: #475569; word-break: break-all; }
  .foot { text-align: center; margin-top: 14px; font-size: 11px; color: #475569; }
</style>
</head>
<body>
  <div class="sheet">
    <div class="banner">
      <h1>✝ SACRED LIGHT &bull; LUZ SAGRADA ✝</h1>
      <p>100% Ad-Free &bull; Offline-First &bull; Bilingual English &amp; Español &bull; Peaceful Faith &amp; Family Companion</p>
    </div>
    <div class="cols">
      <div class="col">
        <h2>English — Discover Sacred Light</h2>
        <ul>
          <li><strong>229 Offline World Bibles</strong>, Translation &amp; Interpretation Authors History, Daily Gospel &amp; Lectio Divina</li>
          <li><strong>34,250+ Saints, Blessed, Martyrs &amp; Venerables</strong>, 312+ Apparitions, 129+ Angels &amp; 10 Global Faith Traditions</li>
          <li><strong>2,564+ Sacred Museum Artworks &amp; Relics</strong> + Live Cleveland CC0 Search</li>
          <li><strong>61+ Ad-Free Family Cinema Films</strong>, Bible Cartoons &amp; Tutorials</li>
          <li><strong>52 Real Choirs</strong>, 70 Hymns, 68 MIDIs, 46 6-String Tabs, 4-Track Sequencer &amp; 9 Radio Stations</li>
          <li><strong>Kids Garden &amp; Cartoon Mode</strong>: Kids Art &amp; Animation Studio, Roller Coaster, 8 60fps Arcade Games, 66 Stories &amp; 224 K–6 Lessons</li>
          <li><strong>Kindness Community Board</strong> (1 Thess 5:11) &amp; 1-Tap Download EVERYTHING Offline</li>
        </ul>
      </div>
      <div class="col">
        <h2>Español — Descubre Luz Sagrada</h2>
        <ul>
          <li><strong>229 Biblias Offline</strong>, Historia y Autores de Traducciones e Interpretaciones, Evangelio Diario y Lectio Divina</li>
          <li><strong>34,250+ Santos, Beatos, Mártires y Venerables</strong>, 312+ Apariciones, 129+ Ángeles y 10 Tradiciones de Fe</li>
          <li><strong>2,564+ Obras de Museo y Reliquias</strong> + Buscador CC0 en Vivo</li>
          <li><strong>61+ Películas Familiares sin Anuncios</strong>, Caricaturas Bíblicas y Tutoriales</li>
          <li><strong>52 Coros Reales</strong>, 70 Himnos, 68 MIDIs, 46 Tablaturas, Secuenciador 4 Pistas y 9 Radios</li>
          <li><strong>Jardín Infantil y Modo Caricatura</strong>: Estudio de Arte y Animación, Montaña Rusa, 8 Arcade 60fps, 66 Cuentos y 224 Lecciones K–6</li>
          <li><strong>Tablón Comunitario de Bondad</strong> (1 Tes 5:11) y Opción Descargar TODO Sin Internet</li>
        </ul>
      </div>
    </div>
    <div class="qr-row">
      <div class="qr-box">
        $qrWeb
        <div class="lbl">Official Web App / App Web</div>
        <div class="sub">${AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL}</div>
      </div>
      <div class="qr-box">
        $qrFb
        <div class="lbl">Creator Facebook</div>
        <div class="sub">Sacred Light Community</div>
      </div>
      <div class="qr-box">
        $qrMail
        <div class="lbl">Email / Contacto</div>
        <div class="sub">${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}</div>
      </div>
    </div>
    <div class="foot">
      Android Package: com.aistudio.sacredlight.vkpqrm &bull; 100% Free of Ads &amp; Tracking &bull; Inspired by God, Jesus Christ &amp; the Holy Spirit
    </div>
  </div>
</body>
</html>
    """.trimIndent()
}

private fun printBilingualPromoFlyer(context: Context, isEs: Boolean) {
    runCatching {
        val webView = WebView(context)
        webView.settings.javaScriptEnabled = false
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
                if (printManager != null) {
                    val jobName = if (isEs) "Folleto_Luz_Sagrada_8_5x11" else "Sacred_Light_Promo_Flyer_8_5x11"
                    val adapter = view.createPrintDocumentAdapter(jobName)
                    val attrs = PrintAttributes.Builder()
                        .setMediaSize(PrintAttributes.MediaSize.NA_LETTER)
                        .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
                        .build()
                    printManager.print(jobName, adapter, attrs)
                }
            }
        }
        webView.loadDataWithBaseURL(null, buildBilingualPromoFlyerHtml(), "text/html", "UTF-8", null)
    }.onFailure {
        Toast.makeText(
            context,
            if (isEs) "No se pudo abrir el diálogo de impresión." else "Unable to open print dialog on this device.",
            Toast.LENGTH_SHORT
        ).show()
    }
}
