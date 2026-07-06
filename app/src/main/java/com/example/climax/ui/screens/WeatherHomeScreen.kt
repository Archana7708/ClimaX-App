package com.example.climax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.climax.WeatherViewModel
import com.example.climax.data.model.WeatherState
import com.example.climax.ui.components.DailyForecastList
import com.example.climax.ui.components.HourlyForecast
import com.example.climax.ui.components.WeatherHeroCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherHomeScreen(
    navController: NavController,
    viewModel: WeatherViewModel
) {

    val state by viewModel.weatherState.collectAsState()
    val cityName by viewModel.cityName.collectAsState()

    val background = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1E3A8A),
            Color(0xFF0F172A),
            Color(0xFF020617)
        )
    )

    Scaffold(

        containerColor = Color.Transparent,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "ClimaX",
                        color = Color.White
                    )
                },

                actions = {

                    IconButton(
                        onClick = { navController.navigate("search") }
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }

                    IconButton(
                        onClick = {
                            viewModel.refresh()
                        }
                    ) {

                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }

    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
        ) {

            when (state) {

                is WeatherState.Loading -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = Color.White
                        )

                    }

                }

                is WeatherState.Success -> {

                    val weather =
                        (state as WeatherState.Success).data

                    LazyColumn(

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),

                        contentPadding = PaddingValues(20.dp),

                        verticalArrangement = Arrangement.spacedBy(20.dp)

                    ) {

                        item {
                            Text(
                                text = cityName,
                                color = Color.White,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        item {

                            WeatherHeroCard(weather.current)

                        }

                        item {

                            Text(
                                text = "Today's Forecast",
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge
                            )

                        }

                        item {
                            HourlyForecast(weather.hourly)
                        }

                        item {

                            Text(
                                text = "7 Day Forecast",
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge
                            )

                        }

                        item {

                            Card(

                                modifier = Modifier.fillMaxWidth(),

                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White.copy(alpha = .08f)
                                )

                            ) {

                                Box(modifier = Modifier.padding(20.dp)) {
                                    DailyForecastList(weather.daily)
                                }

                            }

                        }

                        item {

                            Text(
                                text = "Weather Details",
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge
                            )

                        }

                        item {

                            Card(

                                modifier = Modifier.fillMaxWidth(),

                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White.copy(alpha = .08f)
                                )

                            ) {

                                Column(
                                    modifier = Modifier.padding(20.dp)
                                ) {

                                    Text(
                                        "Humidity : ${weather.current.relative_humidity_2m}%",
                                        color = Color.White
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        "Wind : ${weather.current.wind_speed_10m} km/h",
                                        color = Color.White
                                    )

                                }

                            }

                        }

                    }

                }

                is WeatherState.Error -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = (state as WeatherState.Error).message,
                            color = Color.White
                        )

                    }

                }

            }

        }

    }

}