package com.dosismed.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Teal = Color(0xFF00897B)
private val TealDark = Color(0xFF005B4F)
private val TealLight = Color(0xFF4EBAAA)
private val Coral = Color(0xFFFF6F61)

private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = TealLight,
    onPrimaryContainer = Color(0xFF002019),
    secondary = Color(0xFF00695C),
    tertiary = Coral,
    background = Color(0xFFF4F7F6),
    surface = Color.White,
    error = Color(0xFFB3261E),
)

private val DarkColors = darkColorScheme(
    primary = TealLight,
    onPrimary = Color(0xFF00251F),
    primaryContainer = TealDark,
    onPrimaryContainer = Color(0xFFB2DFDB),
    secondary = Color(0xFF4DB6AC),
    tertiary = Coral,
    background = Color(0xFF101413),
    surface = Color(0xFF1A201F),
)

@Composable
fun DosisMedTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
