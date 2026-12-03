package com.mate8.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF3F51B5),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDEE1FF),
    onPrimaryContainer = Color(0xFF001159),
    secondary = Color(0xFF00897B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFB2DFDB),
    onSecondaryContainer = Color(0xFF00201B),
    tertiaryContainer = Color(0xFFFFF3E0),
    onTertiaryContainer = Color(0xFF3E2723),
    background = Color(0xFFFDFBFF),
    surface = Color(0xFFFDFBFF)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB9C3FF),
    onPrimary = Color(0xFF00208F),
    primaryContainer = Color(0xFF1F3091),
    onPrimaryContainer = Color(0xFFDEE1FF),
    secondary = Color(0xFF7FDACD),
    onSecondary = Color(0xFF003732),
    secondaryContainer = Color(0xFF005049),
    onSecondaryContainer = Color(0xFFB2DFDB),
    tertiaryContainer = Color(0xFF4A3B2A),
    onTertiaryContainer = Color(0xFFFFF3E0),
    background = Color(0xFF1A1B1F),
    surface = Color(0xFF1A1B1F)
)

@Composable
fun Mate8Theme(content: @Composable () -> Unit) {
    val darkTheme = isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
