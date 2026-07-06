package com.example.climax.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.climax.data.model.CurrentWeather
import com.example.climax.utils.WeatherUtils

@Composable
fun WeatherHeroCard(

    current: CurrentWeather

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )

    ) {

        Column(

            modifier = Modifier

                .clip(RoundedCornerShape(28.dp))

                .background(

                    Brush.verticalGradient(

                        listOf(

                            Color(0xFF3B82F6),

                            Color(0xFF1D4ED8)

                        )

                    )

                )

                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(

                text = "Current Weather",

                color = Color.White.copy(.8f)

            )

            Spacer(modifier = Modifier.height(12.dp))

            Icon(

                imageVector = Icons.Default.Cloud,

                contentDescription = null,

                tint = Color.White,

                modifier = Modifier.size(90.dp)

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "${current.temperature_2m.toInt()}°",

                fontSize = 64.sp,

                fontWeight = FontWeight.Bold,

                color = Color.White

            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = WeatherUtils.weatherDescription(
                    current.weather_code
                ),

                color = Color.White,

                fontSize = 22.sp

            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(

                text = "Feels Like ${current.apparent_temperature.toInt()}°",

                color = Color.White.copy(.85f)

            )

        }

    }

}