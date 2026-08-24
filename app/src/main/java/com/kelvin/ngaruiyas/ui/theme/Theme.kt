package com.kelvin.ngaruiyas.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NgaruiyasLightColors = lightColorScheme(
    primary = NgaruiyasGreen,
    onPrimary = NgaruiyasWhite,

    secondary = NgaruiyasGold,
    onSecondary = NgaruiyasText,

    background = NgaruiyasIvory,
    onBackground = NgaruiyasText,

    surface = NgaruiyasWhite,
    onSurface = NgaruiyasText,

    surfaceVariant = NgaruiyasSurface,
    onSurfaceVariant = NgaruiyasTextSecondary,

    outline = NgaruiyasBorder,

    error = NgaruiyasError,
    onError = NgaruiyasWhite
)

private val NgaruiyasDarkColors = darkColorScheme(
    primary = NgaruiyasGreenLight,
    onPrimary = NgaruiyasWhite,

    secondary = NgaruiyasGoldLight,
    onSecondary = NgaruiyasText,

    background = NgaruiyasGreenDark,
    onBackground = NgaruiyasWhite,

    surface = Color(0xFF16231D),
    onSurface = NgaruiyasWhite,

    surfaceVariant = Color(0xFF24352D),
    onSurfaceVariant = Color(0xFFC5CEC8),

    outline = Color(0xFF43544B),

    error = NgaruiyasError,
    onError = NgaruiyasWhite
)

@Composable
fun NGARUIYASTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        NgaruiyasDarkColors
    } else {
        NgaruiyasLightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}