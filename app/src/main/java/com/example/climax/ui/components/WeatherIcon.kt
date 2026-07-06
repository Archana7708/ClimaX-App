package com.example.climax.ui.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size

@Composable
fun WeatherIcon(code: Int, size: Dp = 80.dp) {
    val iconUrl = when (code) {

        in 0..1 ->
            "https://cdn-icons-png.flaticon.com/512/869/869636.png"

        in 2..3 ->
            "https://cdn-icons-png.flaticon.com/512/1163/1163661.png"

        in 45..48 ->
            "https://cdn-icons-png.flaticon.com/512/1163/1163659.png"

        in 51..67 ->
            "https://cdn-icons-png.flaticon.com/512/1163/1163662.png"

        in 80..86 ->
            "https://cdn-icons-png.flaticon.com/512/1163/1163662.png"

        in 71..77 ->
            "https://cdn-icons-png.flaticon.com/512/642/642102.png"

        else ->
            "https://cdn-icons-png.flaticon.com/512/869/869636.png"
    }

    Image(
        painter = rememberAsyncImagePainter(iconUrl),
        contentDescription = "Weather Icon",
        modifier = Modifier.size(size)
    )
}