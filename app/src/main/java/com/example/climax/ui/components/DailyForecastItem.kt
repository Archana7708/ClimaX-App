package com.example.climax.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.climax.data.model.DailyWeather
import com.example.climax.utils.WeatherIconMapper
import com.example.climax.utils.WeatherUtils

@Composable
fun DailyForecastList(daily: DailyWeather) {
    Column {
        daily.time.forEachIndexed { index, date ->

            DailyForecastItem(
                date = date,
                code = daily.weather_code[index],
                maxTemp = daily.temperature_2m_max[index],
                minTemp = daily.temperature_2m_min[index],
                isToday = index == 0
            )

            if (index != daily.time.lastIndex) {
                Divider(color = Color.White.copy(alpha = .1f))
            }
        }
    }
}

@Composable
private fun DailyForecastItem(
    date: String,
    code: Int,
    maxTemp: Double,
    minTemp: Double,
    isToday: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (isToday) "Today" else WeatherUtils.formatDay(date),
            color = Color.White,
            modifier = Modifier.width(70.dp)
        )

        Image(
            painter = painterResource(id = WeatherIconMapper.icon(code)),
            contentDescription = null,
            modifier = Modifier.size(28.dp)
        )

        Spacer(Modifier.weight(1f))

        Text(
            text = "${minTemp.toInt()}°",
            color = Color.White.copy(alpha = .6f)
        )

        Spacer(Modifier.width(14.dp))

        Text(
            text = "${maxTemp.toInt()}°",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )
    }
}