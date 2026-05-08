package com.example.woof.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

// Definimos los colores aquí mismo o asegúrate de que estén en Color.kt
private val LightColors = lightColorScheme(
    primary = Grey900,
    secondary = Grey700,
    surface = Grey50,
    background = Green100
)

private val DarkColors = darkColorScheme(
    primary = White,
    secondary = Grey50,
    surface = Grey900,
    background = Black
)

@Composable
fun WoofTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = Shapes,       // <--- AGREGA ESTO
        typography = Typography, // <--- AGREGA ESTO
        content = content
    )
}