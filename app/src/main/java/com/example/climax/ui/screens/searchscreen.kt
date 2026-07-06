package com.example.climax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.climax.SearchState
import com.example.climax.SearchViewModel
import com.example.climax.WeatherViewModel
import com.example.climax.data.model.FavoriteCity
import com.example.climax.data.model.GeocodingResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    weatherViewModel: WeatherViewModel,
    searchViewModel: SearchViewModel = viewModel()
) {
    var query by remember { mutableStateOf("") }
    val searchState by searchViewModel.searchState.collectAsState()
    val favorites by weatherViewModel.favorites.collectAsState(initial = emptyList())

    val background = Brush.verticalGradient(
        colors = listOf(Color(0xFF1E3A8A), Color(0xFF0F172A), Color(0xFF020617))
    )

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Search City", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(padding)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        searchViewModel.searchCity(it)
                    },
                    label = { Text("Search city") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White.copy(alpha = .5f),
                        cursorColor = Color.White,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = .7f)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                when (val state = searchState) {

                    is SearchState.Idle -> {
                        if (favorites.isNotEmpty()) {
                            Text("Favorites", color = Color.White, style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyColumn {
                                items(favorites) { city ->
                                    FavoriteCityRow(
                                        city = city,
                                        onClick = {
                                            weatherViewModel.fetchWeatherForCity(city.name, city.latitude, city.longitude)
                                            navController.popBackStack()
                                        },
                                        onRemove = { weatherViewModel.removeFavorite(city) }
                                    )
                                }
                            }
                        } else {
                            Text("No favorites yet. Search for a city below.", color = Color.White.copy(alpha = .7f))
                        }
                    }

                    is SearchState.Loading -> {
                        Box(modifier = Modifier.fillMaxWidth().padding(top = 24.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color.White)
                        }
                    }

                    is SearchState.Success -> {
                        LazyColumn {
                            items(state.results) { result ->
                                val isFav = favorites.any {
                                    it.name == result.name && it.latitude == result.latitude && it.longitude == result.longitude
                                }
                                SearchResultRow(
                                    result = result,
                                    isFavorite = isFav,
                                    onClick = {
                                        weatherViewModel.fetchWeatherForCity(result.name, result.latitude, result.longitude)
                                        navController.popBackStack()
                                    },
                                    onToggleFavorite = {
                                        val city = FavoriteCity(result.name, result.latitude, result.longitude, result.country)
                                        if (isFav) weatherViewModel.removeFavorite(city)
                                        else weatherViewModel.addFavorite(city)
                                    }
                                )
                            }
                        }
                    }

                    is SearchState.Error -> {
                        Text(state.message, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResultRow(
    result: GeocodingResult,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f).clickable(onClick = onClick)
        ) {
            Text(result.name, color = Color.White, style = MaterialTheme.typography.bodyLarge)
            Text(
                listOfNotNull(result.admin1, result.country).joinToString(", "),
                color = Color.White.copy(alpha = .6f),
                style = MaterialTheme.typography.bodySmall
            )
        }

        IconButton(onClick = onToggleFavorite) {
            Icon(
                imageVector = if (isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                contentDescription = null,
                tint = Color.Yellow
            )
        }
    }
}

@Composable
private fun FavoriteCityRow(
    city: FavoriteCity,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f).clickable(onClick = onClick)
        ) {
            Text(city.name, color = Color.White, style = MaterialTheme.typography.bodyLarge)
            city.country?.let {
                Text(it, color = Color.White.copy(alpha = .6f), style = MaterialTheme.typography.bodySmall)
            }
        }

        IconButton(onClick = onRemove) {
            Icon(Icons.Default.Star, contentDescription = null, tint = Color.Yellow)
        }
    }
}