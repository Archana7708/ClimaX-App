package com.example.climax.data.repository

import android.util.Log
import com.example.climax.data.model.WeatherResponse
import com.example.climax.data.remote.RetrofitInstance

class WeatherRepository {

    suspend fun getWeather(latitude: Double, longitude: Double): WeatherResponse {

        Log.d("WeatherRepo", "Latitude = $latitude")
        Log.d("WeatherRepo", "Longitude = $longitude")

        return RetrofitInstance.api.getForecast(
            latitude = latitude,
            longitude = longitude
        )
    }
}