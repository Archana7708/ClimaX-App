package com.example.climax.data.model

data class FavoriteCity(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String? = null
)