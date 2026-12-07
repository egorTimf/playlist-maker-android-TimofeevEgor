package ru.egortimf.playlistmaker.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

internal val PlaylistBlue = Color(0xFF3772E7)

private val LightColors = lightColorScheme(
    primary = PlaylistBlue,
    surface = Color.White,
    onSurface = Color(0xFF1A1B22),
    outlineVariant = Color(0xFFE6E8EB)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFAAC7FF),
    surface = Color(0xFF1A1B22),
    onSurface = Color.White,
    outlineVariant = Color(0xFF35363D)
)

@Composable
internal fun PlaylistTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
