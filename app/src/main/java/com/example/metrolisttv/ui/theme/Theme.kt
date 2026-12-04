package com.example.metrolisttv.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF3D8BFF),
    background = Color(0xFF0E1013),
    surface = Color(0xFF171A1F),
    onBackground = Color(0xFFF2F4F7),
    onSurface = Color(0xFFF2F4F7)
)

@Composable
fun MetrolistTVTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}
