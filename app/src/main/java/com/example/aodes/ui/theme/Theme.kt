package com.example.aodes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Red,
    onPrimary = AllWhite,
    background = AllWhite,
    onBackground = AllBlack,
    surface = WhiteLight,
    onSurface = BlackLight,
    surfaceVariant = LightGray,
    onSurfaceVariant = GrayLight,
    outline = DisableIndicatorLight
)

private val DarkColorScheme = darkColorScheme(
    primary = Red,
    onPrimary = AllWhite,
    background = AllBlack,
    onBackground = AllWhite,
    surface = BackgroundToolbarsDark,
    onSurface = BlackDark,
    surfaceVariant = BackgroundLightGrayDark,
    onSurfaceVariant = GrayDark,
    outline = DisableIndicatorDark
)

@Immutable
data class AodesExtraColors(
    val searchFieldBackground: Color,
    val heroBackground: Color
)

private val LightExtraColors = AodesExtraColors(
    searchFieldBackground = BackgroundSearchEditLight,
    heroBackground = DarkBlue
)

private val DarkExtraColors = AodesExtraColors(
    searchFieldBackground = BackgroundSearchEditDark,
    heroBackground = BackgroundToolbarsDark
)

private val LocalExtraColors = staticCompositionLocalOf { LightExtraColors }

object AodesThemeExtras {
    val extraColors: AodesExtraColors
        @Composable
        @ReadOnlyComposable
        get() = LocalExtraColors.current
}

@Composable
fun AodesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = MaterialTheme.typography
    ) {
        CompositionLocalProvider(
            LocalExtraColors provides if (darkTheme) DarkExtraColors else LightExtraColors,
            content = content
        )
    }
}
