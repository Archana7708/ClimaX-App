package com.example.climax

import android.app.Application
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.example.climax.data.model.FavoriteCity
import com.example.climax.data.model.WeatherState
import com.example.climax.data.repository.FavoritesRepository
import com.example.climax.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WeatherRepository()
    private val favoritesRepository = FavoritesRepository(application)

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(application)

    private val _weatherState = MutableStateFlow<WeatherState>(WeatherState.Loading)
    val weatherState = _weatherState.asStateFlow()

    private val _cityName = MutableStateFlow("Current Location")
    val cityName = _cityName.asStateFlow()

    val favorites = favoritesRepository.favorites

    init {
        getCurrentLocation()
    }

    private fun getCurrentLocation() {
        if (ContextCompat.checkSelfPermission(
                getApplication(),
                android.Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    _cityName.value = "Current Location"
                    fetchWeather(location.latitude, location.longitude)
                } else {
                    // Default location (Chennai)
                    _cityName.value = "Chennai"
                    fetchWeather(13.0827, 80.2707)
                }
            }
        } else {
            // Default to Chennai if permission not granted
            _cityName.value = "Chennai"
            fetchWeather(13.0827, 80.2707)
        }
    }

    private fun fetchWeather(lat: Double, lon: Double) {
        viewModelScope.launch {
            _weatherState.value = WeatherState.Loading
            try {
                val response = repository.getWeather(lat, lon)
                _weatherState.value = WeatherState.Success(response)
            } catch (e: Exception) {
                e.printStackTrace()
                _weatherState.value = WeatherState.Error(
                    e.localizedMessage ?: "Unknown error"
                )
            }
        }
    }

    fun fetchWeatherForCity(name: String, latitude: Double, longitude: Double) {
        _cityName.value = name
        fetchWeather(latitude, longitude)
    }

    fun addFavorite(city: FavoriteCity) {
        viewModelScope.launch {
            favoritesRepository.addFavorite(city)
        }
    }

    fun removeFavorite(city: FavoriteCity) {
        viewModelScope.launch {
            favoritesRepository.removeFavorite(city)
        }
    }

    fun refresh() {
        getCurrentLocation()
    }
}