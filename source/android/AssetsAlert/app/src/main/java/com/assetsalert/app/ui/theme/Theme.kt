package com.assetsalert.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Updated 2026-12-14 (Blind Art standard): black background, white text, gray buttons.
val ButtonGray = Color(0xFF5A5A5A)
val AccentGreen = Color(0xFF00E28A)
val AccentRed = Color(0xFFFF5C5C)
val DarkBg = Color(0xFF000000)
val DarkSurface = Color(0xFF1E1E1E)
val GrayText = Color(0xFFB0B0B0)

private val AssetsAlertDarkScheme = darkColorScheme(
    primary = ButtonGray,
    onPrimary = Color.White,
    primaryContainer = ButtonGray,
    onPrimaryContainer = Color.White,
    secondaryContainer = Color(0xFF3A3A3A),
    onSecondaryContainer = Color.White,
    tertiary = GrayText,
    secondary = GrayText,
    background = DarkBg,
    surface = DarkSurface,
    onBackground = Color.White,
    onSurface = Color.White,
    error = AccentRed
)

private val AssetsAlertLightScheme = lightColorScheme(
    primary = Color(0xFF00A868),
    secondary = Color(0xFF6B6B6B),
    error = Color(0xFFB3261E)
)

/**
 * Always dark (Blind Art standard): bright white screens can't be used, so the
 * old light scheme is never applied, whatever the darkTheme value says.
 */
@Composable
fun AssetsAlertTheme(darkTheme: Boolean = true, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AssetsAlertDarkScheme, content = content)
}
