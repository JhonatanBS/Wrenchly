package com.example.wrenchly.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    // Primary
    primary = Purple500,
    onPrimary = White,
    primaryContainer = Purple50,
    onPrimaryContainer = Purple900,

    // Secondary
    secondary = Gray500,
    onSecondary = White,

    // Tertiary
    tertiary = Purple300,
    onTertiary = White,

    // Background
    background = Gray50,
    onBackground = Gray900,

    // Surface
    surface = White,
    onSurface = Gray900,

    // Borders and outlines
    outline = Gray200,

    // Error
    error = Alert,
    onError = White
)

@Composable
fun WrenchlyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}