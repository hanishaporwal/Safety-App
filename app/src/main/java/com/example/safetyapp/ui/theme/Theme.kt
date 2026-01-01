package com.example.safetyapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PinkColorSchemeLight = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = White,
    secondary = PinkLight,
    onSecondary = Black,
    background = PinkBackground,      // Pink as background
    onBackground = Black,
    surface = PinkBackground,         // Surface bhi pink (sab jagah ek jaisa look)
    onSurface = Black,
)

private val PinkColorSchemeDark = darkColorScheme(
    primary = PinkPrimary,
    onPrimary = White,
    secondary = PinkDark,
    onSecondary = White,
    background = PinkBackground,      // Pink as background
    onBackground = White,
    surface = PinkBackground,         // Surface bhi pink
    onSurface = White,
)

@Composable
fun SafetyAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PinkColorSchemeLight, // Light/dark dono me same rakhna hai
        typography = Typography,
        content = content
    )
}