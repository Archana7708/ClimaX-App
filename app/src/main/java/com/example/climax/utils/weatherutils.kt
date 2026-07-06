package com.example.climax.utils

import java.text.SimpleDateFormat
import java.util.Locale

object WeatherUtils {

    fun weatherDescription(code: Int): String {
        return when(code){
            0 -> "Clear Sky"
            1,2 -> "Partly Cloudy"
            3 -> "Cloudy"
            45,48 -> "Fog"
            51,53,55 -> "Drizzle"
            61,63,65 -> "Rain"
            71,73,75 -> "Snow"
            80,81,82 -> "Rain Showers"
            95 -> "Thunderstorm"
            else -> "Unknown"
        }
    }

    fun formatHour(time: String): String {
        return try {
            val input = SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.getDefault())
            val output = SimpleDateFormat("h a", Locale.getDefault())
            input.parse(time)?.let { output.format(it) } ?: time
        } catch (e: Exception) {
            time
        }
    }

    fun formatDay(date: String): String {
        return try {
            val input = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val output = SimpleDateFormat("EEE", Locale.getDefault())
            input.parse(date)?.let { output.format(it) } ?: date
        } catch (e: Exception) {
            date
        }
    }

    fun currentHourIndex(times: List<String>): Int {
        val now = System.currentTimeMillis()
        val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.getDefault())
        for (i in times.indices) {
            val t = format.parse(times[i])?.time ?: continue
            if (t >= now) return i
        }
        return 0
    }
}