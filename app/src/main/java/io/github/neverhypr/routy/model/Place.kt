package io.github.neverhypr.routy.model

data class MapPoint(
    val x: Double,
    val y: Double
)

data class Place(
    val id: String,
    val name: String,
    val block: String,
    val icon: String,
    val color: String,
    val time: String,
    val mapPoint: MapPoint,
    val distanceKm: Double,
    val address: String
)
