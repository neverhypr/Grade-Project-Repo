package io.github.neverhypr.routy.model

data class RoutePreset(
    val id: String,
    val label: String,
    val origin: String,
    val destination: String,
    val distanceKm: Double,
    val originPoint: MapPoint,
    val destinationPoint: MapPoint,
    val unavailableTransportIds: List<String> = emptyList()
)
