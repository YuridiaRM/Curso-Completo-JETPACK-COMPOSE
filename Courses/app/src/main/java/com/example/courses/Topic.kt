package com.example.courses

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * [Topic] es la clase de datos que representa un tema del curso.
 * Incluye el nombre (texto), la cantidad de cursos y la imagen.
 */
data class Topic(
    @StringRes val name: Int,        // ID del recurso de cadena para el título
    val availableCourses: Int,      // Número de cursos disponibles (un entero)
    @DrawableRes val imageRes: Int  // ID del recurso de imagen (el dibujo)
)