package com.example.climax

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.climax.ui.screens.SearchScreen
import com.example.climax.ui.screens.WeatherHomeScreen
import com.example.climax.ui.theme.Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val weatherViewModel: WeatherViewModel = viewModel()

                    NavHost(navController = navController, startDestination = "home") {

                        composable("home") {
                            WeatherHomeScreen(
                                navController = navController,
                                viewModel = weatherViewModel
                            )
                        }

                        composable("search") {
                            SearchScreen(
                                navController = navController,
                                weatherViewModel = weatherViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}