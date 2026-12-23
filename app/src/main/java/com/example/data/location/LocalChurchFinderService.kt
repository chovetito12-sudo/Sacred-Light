package com.example.data.location

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.core.os.CancellationSignal
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale
import kotlin.coroutines.resume
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

private const val TAG = "LocalChurchFinder"
private const val USER_AGENT = "SacredLightAndroidApp/1.0 (spiritual-companion-church-finder)"

data class LocalChurch(
    val id: String,
    val name: String,
    val denomination: String,
    val isCatholic: Boolean,
    val address: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val latitude: Double,
    val longitude: Double,
    val distanceKm: Double,
    val websiteUrl: String?,
    val phone: String?,
    val serviceTimes: String?
)

data class ChurchSearchResult(
    val locationLabel: String,
    val centerLat: Double,
    val centerLon: Double,
    val churches: List<LocalChurch>
)

object LocalChurchFinderService {

    suspend fun findChurchesNearDevice(context: Context): Result<ChurchSearchResult> =
        withContext(Dispatchers.IO) {
            try {
                val hasCoarse = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
                if (!hasCoarse) {
                    return@withContext Result.failure(
                        SecurityException("Location permission is required to detect your current area.")
                    )
                }

                val loc = getBestLastOrCurrentLocation(context)
                    ?: return@withContext Result.failure(
                        IllegalStateException(
                            "Could not obtain a GPS/network fix on this device. Please type your city or ZIP code above to find churches right away."
                        )
                    )

                val areaLabel = reverseGeocodeLabel(context, loc.latitude, loc.longitude)
                    ?: String.format(Locale.US, "%.3f, %.3f", loc.latitude, loc.longitude)

                val churches = queryOverpassChurches(loc.latitude, loc.longitude)
                Result.success(
                    ChurchSearchResult(
                        locationLabel = areaLabel,
                        centerLat = loc.latitude,
                        centerLon = loc.longitude,
                        churches = churches
                    )
                )
            } catch (e: Exception) {
                Log.w(TAG, "Failed to find churches near device", e)
                Result.failure(e)
            }
        }

    suspend fun findChurchesByAreaQuery(query: String): Result<ChurchSearchResult> =
        withContext(Dispatchers.IO) {
            try {
                val clean = query.trim()
                require(clean.isNotEmpty()) { "Please enter a city, town, or ZIP code." }

                val encoded = URLEncoder.encode(clean, "UTF-8")
                val nominatimUrl =
                    "https://nominatim.openstreetmap.org/search?format=json&limit=1&q=$encoded"
                val geoBody = httpGet(nominatimUrl)
                val arr = JSONArray(geoBody)
                if (arr.length() == 0) {
                    return@withContext Result.failure(
                        IllegalArgumentException("We could not find that city or ZIP code. Try a nearby city name.")
                    )
                }
                val first = arr.getJSONObject(0)
                val lat = first.getString("lat").toDouble()
                val lon = first.getString("lon").toDouble()
                val displayName = first.optString("display_name", clean)
                    .split(",")
                    .take(2)
                    .joinToString(", ")
                    .trim()
                    .ifEmpty { clean }

                val churches = queryOverpassChurches(lat, lon)
                Result.success(
                    ChurchSearchResult(
                        locationLabel = displayName,
                        centerLat = lat,
                        centerLon = lon,
                        churches = churches
                    )
                )
            } catch (e: Exception) {
                Log.w(TAG, "Failed to search churches for query=$query", e)
                Result.failure(e)
            }
        }

    private suspend fun getBestLastOrCurrentLocation(context: Context): Location? {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return null

        val providers = listOf(
            LocationManager.NETWORK_PROVIDER,
            LocationManager.GPS_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        )

        var bestLast: Location? = null
        for (provider in providers) {
            try {
                if (manager.isProviderEnabled(provider)) {
                    @Suppress("MissingPermission")
                    val candidate = manager.getLastKnownLocation(provider)
                    if (candidate != null && (bestLast == null || candidate.time > bestLast.time)) {
                        bestLast = candidate
                    }
                }
            } catch (_: Exception) {
            }
        }
        if (bestLast != null) return bestLast

        val activeProvider = providers.firstOrNull { provider ->
            runCatching { manager.isProviderEnabled(provider) }.getOrDefault(false)
        } ?: return null

        return withTimeoutOrNull(8_000L) {
            suspendCancellableCoroutine { cont ->
                val signal = CancellationSignal()
                cont.invokeOnCancellation { signal.cancel() }
                try {
                    @Suppress("MissingPermission")
                    LocationManagerCompat.getCurrentLocation(
                        manager,
                        activeProvider,
                        signal,
                        ContextCompat.getMainExecutor(context)
                    ) { location ->
                        if (cont.isActive) cont.resume(location)
                    }
                } catch (_: Exception) {
                    if (cont.isActive) cont.resume(null)
                }
            }
        }
    }

    private fun reverseGeocodeLabel(context: Context, lat: Double, lon: Double): String? {
        return try {
            if (!Geocoder.isPresent()) return null
            val geocoder = Geocoder(context, Locale.getDefault())
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                null // avoid blocking callback complexity; Nominatim or coords fallback is instant
            } else {
                @Suppress("DEPRECATION")
                val list = geocoder.getFromLocation(lat, lon, 1)
                val addr = list?.firstOrNull()
                listOfNotNull(addr?.locality, addr?.adminArea).joinToString(", ").takeIf { it.isNotBlank() }
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun queryOverpassChurches(lat: Double, lon: Double): List<LocalChurch> {
        val overpassQuery = """
            [out:json][timeout:18];
            (
              node["amenity"="place_of_worship"]["religion"="christian"](around:12000,$lat,$lon);
              way["amenity"="place_of_worship"]["religion"="christian"](around:12000,$lat,$lon);
              node["amenity"="place_of_worship"](around:6000,$lat,$lon);
            );
            out center 35;
        """.trimIndent()

        val endpoints = listOf(
            "https://overpass-api.de/api/interpreter",
            "https://overpass.kumi.systems/api/interpreter"
        )

        var jsonBody: String? = null
        var lastError: Exception? = null
        for (endpoint in endpoints) {
            try {
                jsonBody = httpPostForm(endpoint, "data=" + URLEncoder.encode(overpassQuery, "UTF-8"))
                if (!jsonBody.isNullOrBlank()) break
            } catch (e: Exception) {
                lastError = e
                Log.w(TAG, "Overpass endpoint $endpoint failed, trying fallback", e)
            }
        }

        if (jsonBody.isNullOrBlank()) {
            throw lastError ?: IllegalStateException("Church directory service is temporarily busy. Try opening Google Maps below.")
        }

        val root = JSONObject(jsonBody)
        val elements = root.optJSONArray("elements") ?: return emptyList()
        val seenNames = mutableSetOf<String>()
        val results = mutableListOf<LocalChurch>()

        for (i in 0 until elements.length()) {
            val el = elements.getJSONObject(i)
            val tags = el.optJSONObject("tags") ?: continue
            val name = tags.optString("name").trim()
            if (name.isEmpty()) continue
            val normalizedKey = name.lowercase()
            if (!seenNames.add(normalizedKey)) continue

            val center = el.optJSONObject("center")
            val elLat = center?.optDouble("lat") ?: el.optDouble("lat", Double.NaN)
            val elLon = center?.optDouble("lon") ?: el.optDouble("lon", Double.NaN)
            if (elLat.isNaN() || elLon.isNaN()) continue

            val rawDenom = tags.optString("denomination").trim()
            val rawReligion = tags.optString("religion").trim()
            val isCatholic = rawDenom.contains("catholic", ignoreCase = true) ||
                name.contains("catholic", ignoreCase = true) ||
                name.contains("católica", ignoreCase = true) ||
                name.contains("catolica", ignoreCase = true) ||
                name.contains("our lady", ignoreCase = true) ||
                name.contains("nuestra señora", ignoreCase = true) ||
                name.contains("st.", ignoreCase = true) ||
                name.contains("saint ", ignoreCase = true) ||
                name.contains("san ", ignoreCase = true) ||
                name.contains("santa ", ignoreCase = true)

            val prettyDenom = when {
                rawDenom.contains("catholic", ignoreCase = true) -> "Catholic"
                rawDenom.isNotEmpty() -> rawDenom.replace("_", " ")
                    .split(" ")
                    .joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }
                isCatholic -> "Catholic / Christian"
                rawReligion.equals("christian", ignoreCase = true) -> "Christian"
                rawReligion.isNotEmpty() -> rawReligion.replaceFirstChar { it.uppercase() }
                else -> "House of Worship"
            }

            val streetNum = tags.optString("addr:housenumber").trim()
            val street = tags.optString("addr:street").trim()
            val city = tags.optString("addr:city").trim()
            val state = tags.optString("addr:state").trim()
            val postcode = tags.optString("addr:postcode").trim()
            val streetLine = listOf(streetNum, street).filter { it.isNotEmpty() }.joinToString(" ")
            val cityLine = listOf(city, state, postcode).filter { it.isNotEmpty() }.joinToString(", ")
            val address = listOf(streetLine, cityLine).filter { it.isNotEmpty() }.joinToString(", ")

            val website = tags.optString("website").trim()
                .ifEmpty { tags.optString("contact:website").trim() }
                .takeIf { it.isNotEmpty() }
                ?.let { if (it.startsWith("http://") || it.startsWith("https://")) it else "https://$it" }

            val phone = tags.optString("phone").trim()
                .ifEmpty { tags.optString("contact:phone").trim() }
                .takeIf { it.isNotEmpty() }

            val serviceTimes = tags.optString("service_times").trim()
                .ifEmpty { tags.optString("opening_hours").trim() }
                .takeIf { it.isNotEmpty() }

            val wheelchair = tags.optString("wheelchair").trim()
            val customDesc = tags.optString("description").trim()
            val distKm = haversineKm(lat, lon, elLat, elLon)

            val descEn = buildString {
                if (customDesc.isNotEmpty()) {
                    append(customDesc)
                } else {
                    append("Welcoming $prettyDenom community in your area for prayer, worship, and fellowship.")
                }
                if (wheelchair.equals("yes", ignoreCase = true)) {
                    append(" Wheelchair accessible.")
                }
            }
            val descEs = buildString {
                if (customDesc.isNotEmpty()) {
                    append(customDesc)
                } else {
                    append("Comunidad $prettyDenom cercana para oración, adoración y encuentro en familia.")
                }
                if (wheelchair.equals("yes", ignoreCase = true)) {
                    append(" Acceso para silla de ruedas.")
                }
            }

            results.add(
                LocalChurch(
                    id = "osm_${el.optLong("id", i.toLong())}",
                    name = name,
                    denomination = prettyDenom,
                    isCatholic = isCatholic,
                    address = address,
                    descriptionEn = descEn,
                    descriptionEs = descEs,
                    latitude = elLat,
                    longitude = elLon,
                    distanceKm = distKm,
                    websiteUrl = website,
                    phone = phone,
                    serviceTimes = serviceTimes
                )
            )
        }

        return results.sortedBy { it.distanceKm }.take(25)
    }

    private fun httpGet(urlStr: String): String {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10_000
            readTimeout = 12_000
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) error("HTTP $code")
            text
        } finally {
            conn.disconnect()
        }
    }

    private fun httpPostForm(urlStr: String, formBody: String): String {
        val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            doOutput = true
            connectTimeout = 10_000
            readTimeout = 16_000
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8")
            setRequestProperty("Accept", "application/json")
        }
        return try {
            conn.outputStream.use { it.write(formBody.toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) error("HTTP $code")
            text
        } finally {
            conn.disconnect()
        }
    }

    private fun haversineKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLon / 2).pow(2)
        return 2 * r * atan2(sqrt(a), sqrt(1 - a))
    }

    fun openChurchInMaps(context: Context, church: LocalChurch) {
        val label = URLEncoder.encode(church.name, "UTF-8")
        val geoUri = Uri.parse("geo:${church.latitude},${church.longitude}?q=${church.latitude},${church.longitude}($label)")
        val mapIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val launched = runCatching { context.startActivity(mapIntent) }.isSuccess
        if (!launched) {
            val webUrl = "https://www.google.com/maps/search/?api=1&query=${church.latitude},${church.longitude}"
            runCatching {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(webUrl)).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
            }
        }
    }

    fun openNearbyChurchesMap(context: Context, lat: Double?, lon: Double?, areaQuery: String?) {
        val url = when {
            lat != null && lon != null ->
                "https://www.google.com/maps/search/Catholic+and+Christian+churches/@$lat,$lon,13z"
            !areaQuery.isNullOrBlank() ->
                "https://www.google.com/maps/search/" + URLEncoder.encode("Catholic and Christian churches near $areaQuery", "UTF-8")
            else ->
                "https://www.google.com/maps/search/Catholic+and+Christian+churches+near+me"
        }
        runCatching {
            context.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
        }
    }
}
