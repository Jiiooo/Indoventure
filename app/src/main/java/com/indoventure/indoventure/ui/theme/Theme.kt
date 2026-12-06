package com.indoventure.indoventure.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC2E9F6),
    onPrimaryContainer = Color(0xFF001F29),
    secondary = Navy,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD3E5F5),
    onSecondaryContainer = Color(0xFF0B1D2C),
    background = Color(0xFFF7FAFB),
    onBackground = Color(0xFF171C1E),
    surface = Color(0xFFF7FAFB),
    onSurface = Color(0xFF171C1E),
    surfaceVariant = Color(0xFFDBE4E8),
    onSurfaceVariant = Color(0xFF3F484C),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF1F5F7),
    surfaceContainer = Color(0xFFEBF1F3),
    surfaceContainerHigh = Color(0xFFE5EBEE),
    surfaceContainerHighest = Color(0xFFDFE5E8),
    outline = Color(0xFF6F797D),
    outlineVariant = Color(0xFFBFC8CC),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF7DD2EF),
    onPrimary = Color(0xFF003545),
    primaryContainer = Color(0xFF004D63),
    onPrimaryContainer = Color(0xFFC2E9F6),
    secondary = Color(0xFFA8CBE8),
    onSecondary = Color(0xFF0E344F),
    secondaryContainer = Color(0xFF284B66),
    onSecondaryContainer = Color(0xFFD3E5F5),
    background = Color(0xFF0F1416),
    onBackground = Color(0xFFDEE3E5),
    surface = Color(0xFF0F1416),
    onSurface = Color(0xFFDEE3E5),
    surfaceVariant = Color(0xFF3F484C),
    onSurfaceVariant = Color(0xFFBFC8CC),
    surfaceContainerLowest = Color(0xFF0A0F11),
    surfaceContainerLow = Color(0xFF171C1E),
    surfaceContainer = Color(0xFF1B2022),
    surfaceContainerHigh = Color(0xFF252B2D),
    surfaceContainerHighest = Color(0xFF303638),
    outline = Color(0xFF899296),
    outlineVariant = Color(0xFF3F484C),
)

@Composable
fun IndoventureTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = AppTypography,
        content = content,
    )
}
