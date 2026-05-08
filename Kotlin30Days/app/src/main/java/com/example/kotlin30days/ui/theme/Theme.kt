package com.example.kotlin30days.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = KotlinBlue,
    secondary = KotlinOrange,
    tertiary = KotlinPurple
)

private val LightColorScheme = lightColorScheme(
    primary = KotlinPurple,
    secondary = KotlinBlue,
    tertiary = KotlinOrange,
    background = LightBackground,
    surface = LightSurface
)

@Composable
fun Kotlin30DaysTheme(
    darkTheme: Boolean = false, // Puedes usar isSystemInDarkTheme() después
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Asegúrate que Typography esté definido en Type.kt
        content = content
    )
}