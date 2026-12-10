package io.github.neverhypr.routy.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import io.github.neverhypr.routy.data.SettingsRepository
import io.github.neverhypr.routy.model.AppSheet
import io.github.neverhypr.routy.model.BookedRoute
import io.github.neverhypr.routy.model.EvaluatedTransportRoute
import io.github.neverhypr.routy.model.RouteEvaluation
import io.github.neverhypr.routy.model.ThemeMode
import io.github.neverhypr.routy.model.Transport
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.model.places
import io.github.neverhypr.routy.model.transports

class AppViewModel(
    private val settingsRepository: SettingsRepository? = null
) : ViewModel() {

    private val initialSettings = settingsRepository?.load()

    var isConfigured by mutableStateOf(initialSettings?.isConfigured ?: false)
        private set

    private var storedName by mutableStateOf(
        initialSettings?.name ?: appConfig.profile.defaultName
    )

    var name: String
        get() = storedName
        set(value) {
            storedName = value
            persistSettings()
        }

    private var storedThemeMode by mutableStateOf(
        initialSettings?.themeMode ?: ThemeMode.SYSTEM
    )

    var themeMode: ThemeMode
        get() = storedThemeMode
        set(value) {
            storedThemeMode = value
            persistSettings()
        }

    private var storedAlerts by mutableStateOf(initialSettings?.alerts ?: true)

    var alerts: Boolean
        get() = storedAlerts
        set(value) {
            storedAlerts = value
            persistSettings()
        }

    var query by mutableStateOf("")

    var origin by mutableStateOf(appConfig.location.shortLabel)

    var destination by mutableStateOf("")

    var mapZoom by mutableStateOf(14)

    var filter by mutableStateOf("Todos")

    var showAllTransports by mutableStateOf(false)

    var sheet by mutableStateOf<AppSheet?>(null)

    var selectedTransport by mutableStateOf<Transport?>(null)
        private set

    var departure by mutableStateOf("Ahora")

    var savedPlaceIds by mutableStateOf(appConfig.initialSavedPlaceIds)

    var bookedRoute by mutableStateOf<BookedRoute?>(null)
        private set

    var snackbarMessage by mutableStateOf<String?>(null)

    val firstName: String
        get() = name.trim().substringBefore(" ").ifBlank { appConfig.profile.namePlaceholder }

    val suggestions
        get() = places.filter { place ->
            "${place.name} ${place.address}".contains(query, ignoreCase = true)
        }

    val evaluatedByTransportId: Map<String, EvaluatedTransportRoute>
        get() = transports.associate { transport ->
            transport.id to RouteEvaluation.evaluateTransportRoute(transport, origin, destination)
        }

    val routeGloballyUnavailable: Boolean
        get() = RouteEvaluation.isRouteUnavailableGlobally(origin, destination)

    val sampleDistanceKm: Double
        get() = evaluatedByTransportId["bus"]?.distanceKm
            ?: evaluatedByTransportId["taxi"]?.distanceKm
            ?: 0.0

    val availableTransports: List<Transport>
        get() {
            val filtered = transports.filter { transport ->
                filter == "Todos" || transport.type == filter
            }
            return if (filter == "Todos" && !showAllTransports) {
                filtered.take(3)
            } else {
                filtered
            }
        }

    fun notify(message: String) {
        snackbarMessage = message
    }

    fun clearSnackbarMessage() {
        snackbarMessage = null
    }

    fun saveSettings() {
        persistSettings()
    }

    fun completeSetup() {
        isConfigured = true
        persistSettings()
        notify("¡Bienvenido, $firstName! Configuración guardada.")
    }

    private fun persistSettings() {
        settingsRepository?.save(
            name = storedName,
            themeMode = storedThemeMode,
            alerts = storedAlerts,
            isConfigured = isConfigured
        )
    }

    fun choosePlace(place: String) {
        val cleanPlace = place.trim()
        if (cleanPlace.isEmpty()) return
        destination = cleanPlace
        query = cleanPlace
        filter = "Todos"
        notify("Rutas de demostración hacia $cleanPlace")
    }

    fun openRoute(transport: Transport) {
        selectedTransport = transport
        departure = "Ahora"
        sheet = AppSheet.ROUTE
    }

    fun openSheet(value: AppSheet) {
        sheet = value
    }

    fun dismissSheet() {
        sheet = null
    }

    fun toggleSaved(placeId: String) {
        savedPlaceIds = if (placeId in savedPlaceIds) {
            savedPlaceIds.filter { it != placeId }
        } else {
            savedPlaceIds + placeId
        }
    }

    fun swapRoute() {
        val previousOrigin = origin
        origin = destination.ifBlank { appConfig.location.originLabel }
        destination = previousOrigin
    }

    fun toggleShowAllTransports() {
        filter = "Todos"
        showAllTransports = !showAllTransports
    }

    fun clearBookedRoute() {
        bookedRoute = null
    }

    fun chooseSelectedRoute() {
        val transport = selectedTransport ?: return
        val evaluated = evaluatedByTransportId[transport.id] ?: return
        if (!evaluated.available) return
        bookedRoute = BookedRoute(
            transport = transport,
            destination = destination.ifBlank {
                RouteEvaluation.getTransportDestination(transport)
            },
            departure = departure
        )
        sheet = null
        notify("¡Todo listo! Ruta añadida a tu próximo trayecto (demo).")
    }

    companion object {
        fun factory(settingsRepository: SettingsRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    require(modelClass.isAssignableFrom(AppViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return AppViewModel(settingsRepository) as T
                }
            }
    }
}
