package io.github.neverhypr.routy.model

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale
import kotlin.math.roundToInt

object RouteEvaluation {

    fun formatPrice(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag(appConfig.locale))
        format.currency = Currency.getInstance(appConfig.currency)
        return format.format(amount)
    }

    fun formatNumber(amount: Double): String {
        return NumberFormat.getNumberInstance(Locale.forLanguageTag(appConfig.locale)).format(amount)
    }

    fun isRouteUnavailableGlobally(origin: String, destination: String): Boolean {
        val cleanOrigin = origin.trim().lowercase()
        val cleanDest = destination.trim().lowercase()
        if (cleanDest.isEmpty()) return false
        if (cleanOrigin.isNotEmpty() && cleanOrigin == cleanDest) return true

        val keywords = listOf("restringida", "sin cobertura", "cerrada", "no disponible", "bloqueada")
        return keywords.any { keyword -> cleanDest.contains(keyword) || cleanOrigin.contains(keyword) }
    }

    fun evaluateTransportRoute(
        transport: Transport,
        origin: String,
        destination: String
    ): EvaluatedTransportRoute {
        val cleanOrigin = origin.trim().ifEmpty { appConfig.location.originLabel }
        val cleanDest = destination.trim()

        if (cleanDest.isEmpty()) {
            return EvaluatedTransportRoute(
                available = true,
                price = transport.price,
                waitTime = transport.time,
                duration = transport.duration,
                frequency = transport.frequency,
                seatsLabel = transport.label,
                seatsCaption = transport.seatsCaption,
                distanceKm = 4.5
            )
        }

        val matchedPreset = routePresets.firstOrNull { preset ->
            preset.origin.equals(cleanOrigin, ignoreCase = true) &&
                preset.destination.equals(cleanDest, ignoreCase = true)
        }

        val globallyUnavailable = isRouteUnavailableGlobally(cleanOrigin, cleanDest)
        val modeUnavailable =
            matchedPreset?.unavailableTransportIds?.contains(transport.id) == true ||
                (transport.id == "mototaxi" &&
                    listOf("terminal", "aeropuerto", "vía a la costa", "via a la costa").any { zone ->
                        cleanDest.lowercase().contains(zone)
                    })

        if (globallyUnavailable || modeUnavailable) {
            return EvaluatedTransportRoute(
                available = false,
                price = null,
                waitTime = "-- min",
                duration = "-- min",
                frequency = "No disponible",
                seatsLabel = transport.unavailableLabel,
                seatsCaption = "ruta no disponible",
                distanceKm = 0.0
            )
        }

        val distanceKm = hashRouteDistance(cleanOrigin, cleanDest)
        val calculatedPrice = if (transport.id == "bus") {
            val busPrice = maxOf(
                0.35,
                ((transport.basePrice + distanceKm * 0.02) * 20.0).roundToInt() / 20.0
            )
            (busPrice * 100.0).roundToInt() / 100.0
        } else {
            ((transport.basePrice + distanceKm * transport.perKmPrice) * 100.0).roundToInt() / 100.0
        }
        val calculatedMinutes = maxOf(6, (4.0 + distanceKm * transport.minutesPerKm).roundToInt())

        return EvaluatedTransportRoute(
            available = true,
            price = calculatedPrice,
            waitTime = transport.time,
            duration = "$calculatedMinutes min",
            frequency = transport.frequency,
            seatsLabel = transport.label,
            seatsCaption = transport.seatsCaption,
            distanceKm = distanceKm
        )
    }

    fun getTransportDestination(transport: Transport): String {
        return places.firstOrNull { place -> place.id == transport.destinationId }?.name
            ?: appConfig.location.shortLabel
    }

    private fun hashRouteDistance(origin: String, destination: String): Double {
        val matchedPreset = routePresets.firstOrNull { preset ->
            preset.origin.equals(origin, ignoreCase = true) &&
                preset.destination.equals(destination, ignoreCase = true)
        }
        if (matchedPreset != null) return matchedPreset.distanceKm

        val matchedPlace = places.firstOrNull { place ->
            place.name.equals(destination, ignoreCase = true)
        }
        if (matchedPlace != null) return matchedPlace.distanceKm

        val combined = "$origin|$destination"
        var sum = 0
        for (char in combined) {
            sum = (sum * 31 + char.code) % 97
        }
        return ((2.4 + (sum % 12) * 0.85) * 10.0).roundToInt() / 10.0
    }
}
