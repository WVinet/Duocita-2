package com.example.duocita.ui.common

import androidx.compose.ui.graphics.Color

object AppColors {
    val Blue = Color(0xFF27DAF5)
    val Yellow = Color(0xFFFFFD69)
    val Black = Color(0xFF000000)
    val White = Color(0xFFFFFFFF)

    // Variantes útiles
    fun blueDark(pct: Float = 0.25f) = Blue.darken(pct)
    fun yellowDark(pct: Float = 0.25f) = Yellow.darken(pct)
}

// Helper para oscurecer (o aclara con pct negativo)
fun Color.darken(pct: Float = 0.2f): Color = Color(
    red = (red * (1 - pct)).coerceIn(0f, 1f),
    green = (green * (1 - pct)).coerceIn(0f, 1f),
    blue = (blue * (1 - pct)).coerceIn(0f, 1f),
    alpha = alpha
)
