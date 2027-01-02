package com.example.data.offline

import android.content.Context
import com.example.data.model.CanonizationStatus
import com.example.data.model.CompendiumSaint
import org.json.JSONArray

import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.util.zip.GZIPInputStream

enum class ChronologicalSaintStatus(
    val code: String,
    val labelEn: String,
    val labelEs: String
) {
    ALL("ALL", "All", "Todos"),
    IN_APP("IN_APP", "Featured Stories", "Destacados"),
    SAINT("S", "Saints", "Santos"),
    MARTYR("M", "Martyrs", "Mártires"),
    BLESSED("B", "Blessed", "Beatos"),
    VENERABLE("V", "Venerables", "Venerables")
}

data class ChronologicalSaintRecord(
    val id: String,
    val name: String,
    val nameEs: String? = null,
    val century: Int,
    val deathYearNumeric: Int,
    val birthDisplay: String,
    val deathDisplay: String,
    val feastDay: String,
    val patronageOrRole: String,
    val statusCode: String, // "S", "M", "B", "V"
    val wikipediaSlug: String,
    val inAppSaintId: String? = null,
    val historicalNote: String = ""
) {
    fun displayName(isEs: Boolean): String = if (isEs && !nameEs.isNullOrBlank()) nameEs else name

    fun wikipediaUrl(isEs: Boolean): String {
        return if (wikipediaSlug.isNotBlank()) {
            "https://en.wikipedia.org/wiki/$wikipediaSlug"
        } else {
            val encoded = java.net.URLEncoder.encode("$name saint", "UTF-8")
            if (isEs) "https://es.wikipedia.org/w/index.php?search=$encoded"
            else "https://en.wikipedia.org/w/index.php?search=$encoded"
        }
    }

    fun statusBadge(isEs: Boolean): String = when (statusCode) {
        "M" -> if (isEs) "Mártir" else "Martyr"
        "B" -> if (isEs) "Beato/a" else "Blessed"
        "V" -> if (isEs) "Venerable" else "Venerable"
        else -> if (isEs) "Santo/a" else "Saint"
    }
}

/**
 * Loads the complete 100% offline 34,250+ Universal Register of historical saints, martyrs,
 * blessed, and venerables (1st through 21st centuries) from
 * `assets/offline_data/saints_34k_universal_register.tsv.gz` (falling back gracefully to
 * `chronological_saints_index.json`), cross-linking every handcrafted saint in
 * `OfflineSaintsCompendium` while enabling instant on-demand full bilingual biographies,
 * portraits, and voice narration for all 34,250+ entries!
 */
object OfflineChronologicalSaintsRepository {

    const val UNIVERSAL_REGISTER_ASSET = "offline_data/saints_34k_universal_register.tsv.gz"

    @Volatile
    private var cachedRecords: List<ChronologicalSaintRecord>? = null

    private fun normalizeKey(raw: String): String {
        var s = raw.lowercase()
        s = s.replace(Regex("^(saint|st\\.?|santo|santa|san|blessed|bl\\.?|beato|beata|venerable|ven\\.?|servant of god|siervo de dios|pope|papa)\\s+"), "")
        s = s.replace(Regex("\\([^)]*\\)"), "")
        s = s.replace("á", "a").replace("é", "e").replace("í", "i").replace("ó", "o").replace("ú", "u").replace("ñ", "n")
        return s.replace(Regex("[^a-z0-9]"), "")
    }

    /**
     * Pure-JVM helper to verify & inspect the GZIP universal register stream in unit tests.
     */
    fun inspectUniversalRegisterGzip(inputStream: InputStream): Map<String, Int> {
        var total = 0
        var saints = 0
        var martyrs = 0
        var blessed = 0
        var venerables = 0
        val centuries = HashSet<Int>(24)
        GZIPInputStream(inputStream).bufferedReader(Charsets.UTF_8).use { reader ->
            reader.forEachLine { line ->
                if (line.isBlank()) return@forEachLine
                val parts = line.split('\t')
                if (parts.size < 10) return@forEachLine
                total++
                val c = parts[3].toIntOrNull()
                if (c != null) centuries.add(c)
                when (parts[9]) {
                    "M" -> martyrs++
                    "B" -> blessed++
                    "V" -> venerables++
                    else -> saints++
                }
            }
        }
        return mapOf(
            "total" to total,
            "S" to saints,
            "M" to martyrs,
            "B" to blessed,
            "V" to venerables,
            "centuries" to centuries.size
        )
    }

    fun loadAll(context: Context): List<ChronologicalSaintRecord> {
        cachedRecords?.let { return it }
        synchronized(this) {
            cachedRecords?.let { return it }
            val inAppList = OfflineSaintsCompendium.allSaints
            val inAppByKey = HashMap<String, CompendiumSaint>(inAppList.size * 2)
            inAppList.forEach { saint ->
                val kEn = normalizeKey(saint.nameEn)
                if (kEn.length >= 3) inAppByKey[kEn] = saint
                val kEs = normalizeKey(saint.nameEs)
                if (kEs.length >= 3) inAppByKey.putIfAbsent(kEs, saint)
                val shortEn = saint.nameEn.substringBefore(",").substringBefore("(").trim()
                val ks = normalizeKey(shortEn)
                if (ks.length >= 5) inAppByKey.putIfAbsent(ks, saint)
            }

            val matchedInAppIds = HashSet<String>()
            val merged = ArrayList<ChronologicalSaintRecord>(35000)

            var loadedFromGzip = false
            try {
                context.assets.open(UNIVERSAL_REGISTER_ASSET).use { raw ->
                    BufferedReader(InputStreamReader(GZIPInputStream(raw), Charsets.UTF_8), 65536).use { reader ->
                        var idx = 0
                        while (true) {
                            val line = reader.readLine() ?: break
                            if (line.isBlank()) continue
                            val parts = line.split('\t')
                            if (parts.size < 10) continue
                            val idRaw = parts[0].ifBlank { "univ_$idx" }
                            val name = parts[1].trim()
                            if (name.isEmpty()) continue
                            val nameEs = parts[2].trim().ifBlank { null }
                            val century = (parts[3].toIntOrNull() ?: 1).coerceIn(1, 21)
                            val dy = parts[4].toIntOrNull() ?: ((century - 1) * 100 + 50)
                            val birth = parts[5].trim()
                            val death = parts[6].trim()
                            val feast = parts[7].trim()
                            val patron = parts[8].trim()
                            val st = parts[9].trim().ifBlank { "S" }
                            val slug = if (parts.size > 10) parts[10].trim() else ""
                            val note = if (parts.size > 11) parts[11].trim() else ""

                            val matched = if (idRaw.startsWith("cur_")) {
                                inAppByKey[normalizeKey(name)]
                                    ?: if (slug.isNotBlank()) inAppByKey[normalizeKey(slug.replace('_', ' '))] else null
                            } else {
                                null
                            }

                            if (matched != null) {
                                matchedInAppIds.add(matched.id)
                                val richFeast = OfflineSaintsCompendium.formatFeastDate(matched.month, matched.day, false)
                                val resolvedSt = when {
                                    matched.isMartyr -> "M"
                                    matched.canonizationStatus == CanonizationStatus.BEATIFIED -> "B"
                                    matched.canonizationStatus == CanonizationStatus.NON_CANONIZED -> "V"
                                    else -> st
                                }
                                merged.add(
                                    ChronologicalSaintRecord(
                                        id = "chrono_${idx}_${matched.id}",
                                        name = matched.nameEn,
                                        nameEs = matched.nameEs,
                                        century = if (matched.yearDied in 1..2100) ((matched.yearDied - 1) / 100 + 1).coerceIn(1, 21) else century,
                                        deathYearNumeric = if (matched.yearDied != 0) matched.yearDied else dy,
                                        birthDisplay = birth.ifBlank { matched.eraPlaceEn.substringBefore("•").trim() },
                                        deathDisplay = if (matched.yearDied > 0) "${matched.yearDied}" else death.ifBlank { "${century}th c." },
                                        feastDay = richFeast.ifBlank { feast },
                                        patronageOrRole = matched.patronageEn.ifBlank { patron },
                                        statusCode = resolvedSt,
                                        wikipediaSlug = slug,
                                        inAppSaintId = matched.id,
                                        historicalNote = note
                                    )
                                )
                            } else {
                                merged.add(
                                    ChronologicalSaintRecord(
                                        id = idRaw,
                                        name = name,
                                        nameEs = nameEs,
                                        century = century,
                                        deathYearNumeric = dy,
                                        birthDisplay = birth,
                                        deathDisplay = death.ifBlank { centuryOrdinal(century, false) },
                                        feastDay = feast,
                                        patronageOrRole = patron,
                                        statusCode = st,
                                        wikipediaSlug = slug,
                                        inAppSaintId = null,
                                        historicalNote = note
                                    )
                                )
                            }
                            idx++
                        }
                    }
                }
                loadedFromGzip = merged.size > 1000
            } catch (_: Exception) {
                loadedFromGzip = false
            }

            if (!loadedFromGzip) {
                try {
                    val jsonText = context.assets
                        .open("offline_data/chronological_saints_index.json")
                        .bufferedReader(Charsets.UTF_8)
                        .use { it.readText() }
                    val arr = JSONArray(jsonText)
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        val name = o.optString("n").trim()
                        if (name.isEmpty()) continue
                        val century = o.optInt("c", 1).coerceIn(1, 21)
                        val dy = o.optInt("dy", (century - 1) * 100 + 50)
                        val st = o.optString("st", "S")
                        val slug = o.optString("w", "")
                        val birth = o.optString("b", "")
                        val death = o.optString("d", "")
                        val feast = o.optString("f", "")
                        val patron = o.optString("p", "")

                        val matched = inAppByKey[normalizeKey(name)]
                            ?: if (slug.isNotBlank()) inAppByKey[normalizeKey(slug.replace('_', ' '))] else null

                        if (matched != null) {
                            matchedInAppIds.add(matched.id)
                            val richFeast = OfflineSaintsCompendium.formatFeastDate(matched.month, matched.day, false)
                            val resolvedSt = when {
                                matched.isMartyr -> "M"
                                matched.canonizationStatus == CanonizationStatus.BEATIFIED -> "B"
                                matched.canonizationStatus == CanonizationStatus.NON_CANONIZED -> "V"
                                else -> st
                            }
                            merged.add(
                                ChronologicalSaintRecord(
                                    id = "chrono_${i}_${matched.id}",
                                    name = matched.nameEn,
                                    nameEs = matched.nameEs,
                                    century = if (matched.yearDied in 1..2100) ((matched.yearDied - 1) / 100 + 1).coerceIn(1, 21) else century,
                                    deathYearNumeric = if (matched.yearDied != 0) matched.yearDied else dy,
                                    birthDisplay = birth.ifBlank { matched.eraPlaceEn.substringBefore("•").trim() },
                                    deathDisplay = if (matched.yearDied > 0) "${matched.yearDied}" else death.ifBlank { "${century}th c." },
                                    feastDay = richFeast.ifBlank { feast },
                                    patronageOrRole = matched.patronageEn.ifBlank { patron },
                                    statusCode = resolvedSt,
                                    wikipediaSlug = slug,
                                    inAppSaintId = matched.id
                                )
                            )
                        } else {
                            merged.add(
                                ChronologicalSaintRecord(
                                    id = "chrono_$i",
                                    name = name,
                                    nameEs = null,
                                    century = century,
                                    deathYearNumeric = dy,
                                    birthDisplay = birth,
                                    deathDisplay = death.ifBlank { centuryOrdinal(century, false) },
                                    feastDay = feast,
                                    patronageOrRole = patron,
                                    statusCode = st,
                                    wikipediaSlug = slug,
                                    inAppSaintId = null
                                )
                            )
                        }
                    }
                } catch (_: Exception) {
                    // Graceful fallback to in-app saints if asset cannot be read
                }
            }

            // Ensure 100% of handcrafted in-app saints/martyrs/blesseds/venerables appear in the timeline
            inAppList.forEach { saint ->
                if (saint.id !in matchedInAppIds) {
                    val yr = saint.yearDied
                    val c = when {
                        yr <= 0 -> 1
                        yr <= 2100 -> ((yr - 1) / 100 + 1).coerceIn(1, 21)
                        else -> 20
                    }
                    val st = when {
                        saint.isMartyr -> "M"
                        saint.canonizationStatus == CanonizationStatus.BEATIFIED -> "B"
                        saint.canonizationStatus == CanonizationStatus.NON_CANONIZED -> "V"
                        else -> "S"
                    }
                    merged.add(
                        ChronologicalSaintRecord(
                            id = "chrono_inapp_${saint.id}",
                            name = saint.nameEn,
                            nameEs = saint.nameEs,
                            century = c,
                            deathYearNumeric = yr,
                            birthDisplay = saint.eraPlaceEn.substringBefore("•").trim(),
                            deathDisplay = if (yr > 0) "$yr" else centuryOrdinal(c, false),
                            feastDay = OfflineSaintsCompendium.formatFeastDate(saint.month, saint.day, false),
                            patronageOrRole = saint.patronageEn.ifBlank { saint.titleEn },
                            statusCode = st,
                            wikipediaSlug = "",
                            inAppSaintId = saint.id
                        )
                    )
                }
            }

            val sorted = merged.sortedWith(
                compareBy<ChronologicalSaintRecord> { it.century }
                    .thenBy { it.deathYearNumeric }
                    .thenBy { it.name.lowercase() }
            )
            cachedRecords = sorted
            return sorted
        }
    }

    fun centuryOrdinal(century: Int, isEs: Boolean): String {
        if (isEs) return "Siglo $century"
        val suffix = when {
            century in 11..13 -> "th"
            century % 10 == 1 -> "st"
            century % 10 == 2 -> "nd"
            century % 10 == 3 -> "rd"
            else -> "th"
        }
        return "$century$suffix Century"
    }

    fun centuryShortLabel(century: Int, isEs: Boolean): String {
        if (isEs) return "S. $century"
        val suffix = when {
            century in 11..13 -> "th"
            century % 10 == 1 -> "st"
            century % 10 == 2 -> "nd"
            century % 10 == 3 -> "rd"
            else -> "th"
        }
        return "$century$suffix c."
    }
}
