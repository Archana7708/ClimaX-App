package com.example.climax.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import com.example.climax.data.model.HourlyWeather
import com.example.climax.utils.WeatherIconMapper
import com.example.climax.utils.WeatherUtils

@Composable
fun HourlyForecast(hourly: HourlyWeather) {

    val startIndex = remember(hourly.time) {
        WeatherUtils.currentHourIndex(hourly.time)
    }

    val endIndex = minOf(startIndex + 24, hourly.time.size)

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(endIndex - startIndex) { offset ->
            val index = startIndex + offset

            HourlyForecastItem(
                time = hourly.time[index],
                temp = hourly.temperature_2m[index],
                code = hourly.weather_code[index],
                isNow = index == startIndex
            )
        }
    }
}

@Composable
private fun HourlyForecastItem(
    time: String,
    temp: Double,
    code: Int,
    isNow: Boolean
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = .08f))
            .padding(vertical = 16.dp, horizontal = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (isNow) "Now" else WeatherUtils.formatHour(time),
            color = Color.White.copy(alpha = .85f),
            fontSize = 13.sp
        )

        Spacer(Modifier.height(10.dp))

        Image(
            painter = painterResource(id = WeatherIconMapper.icon(code)),
            contentDescription = null,
            modifier = Modifier.size(32.dp)
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "${temp.toInt()}°",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )
    }
}