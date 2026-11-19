package com.tecsup.lab14.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.glance.material3.ColorProviders

// Mismos colores de GoWayki, con version clara y oscura para el widget
val GoWaykiColores = ColorProviders(
    light = lightColorScheme(
        primary = Color(0xFF7B4FB5),
        onPrimary = Color.White,
        secondary = Color(0xFFFF8F3C),
        background = Color(0xFFFBF7FF),
        onBackground = Color(0xFF1D1B20),
        surface = Color(0xFFFBF7FF),
        onSurface = Color(0xFF1D1B20),
        primaryContainer = Color(0xFFEBDDFF),
        onPrimaryContainer = Color(0xFF2C0A57)
    ),
    dark = darkColorScheme(
        primary = Color(0xFFD3BBFF),
        onPrimary = Color(0xFF3F1D75),
        secondary = Color(0xFFFFB784),
        background = Color(0xFF1D1B20),
        onBackground = Color(0xFFE6E0E9),
        surface = Color(0xFF1D1B20),
        onSurface = Color(0xFFE6E0E9),
        primaryContainer = Color(0xFF4F3187),
        onPrimaryContainer = Color(0xFFEBDDFF)
    )
)
