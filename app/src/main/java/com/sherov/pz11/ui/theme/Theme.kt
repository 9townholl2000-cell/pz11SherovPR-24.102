package com.sherov.pz11.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = IndigoLight,
    secondary = TealLight,
    tertiary = CoralLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    surfaceVariant = CardLight
)

private val DarkColors = darkColorScheme(
    primary = IndigoDark,
    secondary = TealDark,
    tertiary = CoralDark,
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = CardDark
)

/** Тема приложения: светлая или тёмная по настройке телефона. Динамические цвета не используются. */
@Composable
fun Pz11Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
