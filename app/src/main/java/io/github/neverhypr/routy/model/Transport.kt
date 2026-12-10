package io.github.neverhypr.routy.model

data class Transport(
    val id: String,
    val name: String,
    val type: String,
    val icon: String,
    val color: String,
    val label: String,
    val unavailableLabel: String,
    val seatsCaption: String,
    val description: String,
    val destinationId: String,
    val time: String,
    val price: Double,
    val perKmPrice: Double,
    val basePrice: Double,
    val minutesPerKm: Double,
    val frequency: String,
    val duration: String
)

data class EvaluatedTransportRoute(
    val available: Boolean,
    val price: Double?,
    val waitTime: String,
    val duration: String,
    val frequency: String,
    val seatsLabel: String,
    val seatsCaption: String,
    val distanceKm: Double
)

data class BookedRoute(
    val transport: Transport,
    val destination: String,
    val departure: String
)

data class TransportMode(
    val name: String,
    val icon: String
)
