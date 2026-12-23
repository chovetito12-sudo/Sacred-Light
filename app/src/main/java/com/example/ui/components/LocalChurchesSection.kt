package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.location.ChurchSearchResult
import com.example.data.location.LocalChurch
import com.example.data.location.LocalChurchFinderService
import kotlinx.coroutines.launch
import java.net.URLEncoder
import java.util.Locale

private data class ChurchDirectoryLink(
    val titleEn: String,
    val titleEs: String,
    val descEn: String,
    val descEs: String,
    val url: String
)

private val parishDirectories = listOf(
    ChurchDirectoryLink(
        titleEn = "MassTimes.org — Catholic Mass & Confession Finder",
        titleEs = "MassTimes.org — Horarios de Misa y Confesión",
        descEn = "Search real-time Catholic parish Mass times, adoration, and confessions by city or ZIP worldwide.",
        descEs = "Busca horarios de misas, adoración y confesiones católicas por ciudad o código postal.",
        url = "https://masstimes.org/"
    ),
    ChurchDirectoryLink(
        titleEn = "DiscoverMass — Parish Bulletins & Schedules",
        titleEs = "DiscoverMass — Boletines y Parroquias Cercanas",
        descEn = "Find nearby Catholic parishes, weekly bulletins, and parish ministries.",
        descEs = "Encuentra parroquias cercanas, boletines semanales y ministerios comunitarios.",
        url = "https://discovermass.com/"
    ),
    ChurchDirectoryLink(
        titleEn = "The Catholic Directory — Worldwide Churches",
        titleEs = "The Catholic Directory — Iglesias en Todo el Mundo",
        descEn = "Explore cathedrals, shrines, and local parishes with directions and contact info.",
        descEs = "Explora catedrales, santuarios y parroquias locales con direcciones y contacto.",
        url = "https://www.thecatholicdirectory.com/"
    )
)

@Composable
fun LocalChurchesSection(
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var areaInput by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    var searchResult by remember { mutableStateOf<ChurchSearchResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var filterMode by remember { mutableIntStateOf(0) } // 0 = All, 1 = Catholic, 2 = All Christian

    fun runDeviceLocationSearch() {
        scope.launch {
            isSearching = true
            errorMessage = null
            val res = LocalChurchFinderService.findChurchesNearDevice(context)
            res.onSuccess {
                searchResult = it
            }.onFailure { err ->
                errorMessage = err.localizedMessage ?: if (isEs) {
                    "No pudimos detectar tu ubicación. Escribe tu ciudad o código postal arriba."
                } else {
                    "Could not detect your location. Enter your city or ZIP code above to search."
                }
            }
            isSearching = false
        }
    }

    fun runCitySearch() {
        val q = areaInput.trim()
        if (q.isEmpty()) return
        scope.launch {
            isSearching = true
            errorMessage = null
            val res = LocalChurchFinderService.findChurchesByAreaQuery(q)
            res.onSuccess {
                searchResult = it
            }.onFailure { err ->
                errorMessage = err.localizedMessage ?: if (isEs) {
                    "No se pudieron cargar las iglesias de esa zona. Intenta otro nombre de ciudad."
                } else {
                    "Could not load churches for that area. Please try another city name."
                }
            }
            isSearching = false
        }
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            runDeviceLocationSearch()
        } else {
            errorMessage = if (isEs) {
                "Permiso de ubicación no otorgado. ¡Puedes escribir tu ciudad o código postal arriba en cualquier momento!"
            } else {
                "Location permission wasn't granted. You can still type your city or ZIP code above anytime!"
            }
        }
    }

    val filteredChurches = remember(searchResult, filterMode) {
        val all = searchResult?.churches.orEmpty()
        when (filterMode) {
            1 -> all.filter { it.isCatholic }
            2 -> all.filter { !it.isCatholic }
            else -> all
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Church,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp)
                    )
                    Column {
                        Text(
                            text = if (isEs) "Iglesias y Parroquias Locales" else "Local Churches & Parishes",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEs) {
                                "Encuentra parroquias católicas e iglesias cristianas cerca de ti con mapas y enlaces"
                            } else {
                                "Discover nearby Catholic parishes & Christian churches with maps, details & links"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                OutlinedTextField(
                    value = areaInput,
                    onValueChange = { areaInput = it },
                    placeholder = {
                        Text(
                            if (isEs) "Ciudad, estado o código postal (ej. Guadalajara, 90012)"
                            else "City, town, or ZIP code (e.g., Austin TX, 10022)"
                        )
                    },
                    leadingIcon = { Icon(Icons.Rounded.LocationOn, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("local_churches_city_input")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            val hasLoc = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasLoc) {
                                runDeviceLocationSearch()
                            } else {
                                locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                            }
                        },
                        enabled = !isSearching,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("local_churches_use_gps_button")
                    ) {
                        Icon(Icons.Rounded.MyLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Cerca de Mí" else "Near Me")
                    }

                    FilledTonalButton(
                        onClick = { runCitySearch() },
                        enabled = !isSearching && areaInput.isNotBlank(),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("local_churches_search_city_button")
                    ) {
                        Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Buscar Zona" else "Search Area")
                    }
                }

                OutlinedButton(
                    onClick = {
                        LocalChurchFinderService.openNearbyChurchesMap(
                            context = context,
                            lat = searchResult?.centerLat,
                            lon = searchResult?.centerLon,
                            areaQuery = areaInput.takeIf { it.isNotBlank() } ?: searchResult?.locationLabel
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("local_churches_open_google_maps_button")
                ) {
                    Icon(Icons.Rounded.Map, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (isEs) "Abrir Mapa Interactivo de Iglesias Cercanas"
                        else "Open Interactive Map of Nearby Churches"
                    )
                }

                if (isSearching) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(
                            text = if (isEs) "Buscando parroquias e iglesias locales…" else "Finding local churches & parishes…",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (errorMessage != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = errorMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        val currentResult = searchResult
        if (currentResult != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isEs) {
                        "Resultados en ${currentResult.locationLabel} (${filteredChurches.size})"
                    } else {
                        "Churches near ${currentResult.locationLabel} (${filteredChurches.size})"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = filterMode == 0,
                        onClick = { filterMode = 0 },
                        label = { Text(if (isEs) "Todas (${currentResult.churches.size})" else "All (${currentResult.churches.size})") }
                    )
                }
                item {
                    FilterChip(
                        selected = filterMode == 1,
                        onClick = { filterMode = 1 },
                        label = { Text(if (isEs) "Católicas" else "Catholic") }
                    )
                }
                item {
                    FilterChip(
                        selected = filterMode == 2,
                        onClick = { filterMode = 2 },
                        label = { Text(if (isEs) "Otras Cristianas" else "Other Christian") }
                    )
                }
            }

            if (filteredChurches.isEmpty()) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isEs) {
                            "No aparecieron iglesias con ese filtro en el mapa abierto. Prueba 'Todas' o abre el Mapa Interactivo arriba."
                        } else {
                            "No churches matched that filter in OpenStreetMap for this radius. Try 'All' or open the Interactive Map above."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                filteredChurches.forEach { church ->
                    LocalChurchCard(
                        church = church,
                        isEs = isEs,
                        onOpenMap = { LocalChurchFinderService.openChurchInMaps(context, church) },
                        onOpenLink = { url -> openSafeExternalUrl(context, url) }
                    )
                }
            }
        }

        // Helpful Parish & Mass Times External Directories
        Text(
            text = if (isEs) "Directorios de Misas y Parroquias" else "Mass Times & Church Directories",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        parishDirectories.forEach { dir ->
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = if (isEs) dir.titleEs else dir.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEs) dir.descEs else dir.descEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledTonalButton(
                        onClick = { openSafeExternalUrl(context, dir.url) }
                    ) {
                        Text(if (isEs) "Abrir" else "Visit")
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun LocalChurchCard(
    church: LocalChurch,
    isEs: Boolean,
    onOpenMap: () -> Unit,
    onOpenLink: (String) -> Unit
) {
    val distanceLabel = if (isEs) {
        String.format(Locale.getDefault(), "%.1f km", church.distanceKm)
    } else {
        val miles = church.distanceKm * 0.621371
        String.format(Locale.US, "%.1f mi (%.1f km)", miles, church.distanceKm)
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    color = if (church.isCatholic) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                    },
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = church.denomination,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = distanceLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = church.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (church.address.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = church.address,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = if (isEs) church.descriptionEs else church.descriptionEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (!church.serviceTimes.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(15.dp))
                    Text(
                        text = church.serviceTimes,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            if (!church.phone.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Rounded.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(15.dp))
                    Text(
                        text = church.phone,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onOpenMap,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.Directions, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Mapa" else "Map")
                }

                val targetUrl = church.websiteUrl
                    ?: ("https://www.google.com/search?q=" + URLEncoder.encode("${church.name} ${church.address} mass schedule", "UTF-8"))
                OutlinedButton(
                    onClick = { onOpenLink(targetUrl) },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.Language, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (church.websiteUrl != null) {
                            if (isEs) "Sitio Web" else "Website"
                        } else {
                            if (isEs) "Horarios" else "More Info"
                        }
                    )
                }
            }
        }
    }
}
