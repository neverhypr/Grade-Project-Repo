package io.github.neverhypr.routy.model

data class Coordinates(
    val lat: Double,
    val lng: Double
)

data class ProfileConfig(
    val defaultName: String,
    val namePlaceholder: String
)

data class LocationConfig(
    val neighborhood: String,
    val city: String,
    val province: String,
    val country: String,
    val shortLabel: String,
    val fullLabel: String,
    val originLabel: String,
    val coords: Coordinates
)

data class AppConfig(
    val appName: String,
    val profile: ProfileConfig,
    val location: LocationConfig,
    val locale: String,
    val currency: String,
    val walkingMinutes: Int,
    val initialSavedPlaceIds: List<String>
)
