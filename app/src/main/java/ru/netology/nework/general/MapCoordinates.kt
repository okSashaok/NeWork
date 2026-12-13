package ru.netology.nework.general

import java.io.Serializable

data class MapCoordinates(
    val latitude: Double,
    val longitude: Double
) : Serializable {
    companion object {
        const val MAP_COORDINATES = "map_coordinates"
    }
}