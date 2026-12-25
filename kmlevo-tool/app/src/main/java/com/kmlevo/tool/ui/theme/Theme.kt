package com.kmlevo.tool.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = md_theme_Light_primary,
    onPrimary = md_theme_Light_onPrimary,
    primaryContainer = md_theme_Light_primaryContainer,
    onPrimaryContainer = md_theme_Light_onPrimaryContainer,
    secondary = md_theme_Light_secondary,
    onSecondary = md_theme_Light_onSecondary,
    secondaryContainer = md_theme_Light_secondaryContainer,
    onSecondaryContainer = md_theme_Light_onSecondaryContainer,
    tertiary = md_theme_Light_tertiary,
    onTertiary = md_theme_Light_onTertiary,
    tertiaryContainer = md_theme_Light_tertiaryContainer,
    onTertiaryContainer = md_theme_Light_onTertiaryContainer,
    error = md_theme_Light_error,
    errorContainer = md_theme_Light_errorContainer,
    onError = md_theme_Light_onError,
    onErrorContainer = md_theme_Light_onErrorContainer,
    background = md_theme_Light_background,
    onBackground = md_theme_Light_onBackground,
    surface = md_theme_Light_surface,
    onSurface = md_theme_Light_onSurface,
    surfaceVariant = md_theme_Light_surfaceVariant,
    onSurfaceVariant = md_theme_Light_onSurfaceVariant,
    outline = md_theme_Light_outline,
    inverseOnSurface = md_theme_Light_inverseOnSurface,
    inverseSurface = md_theme_Light_inverseSurface,
    inversePrimary = md_theme_Light_inversePrimary,
    surfaceTint = md_theme_Light_surfaceTint,
    outlineVariant = md_theme_Light_outlineVariant,
    scrim = md_theme_Light_scrim
)

private val DarkColors = darkColorScheme(
    primary = md_theme_Dark_primary,
    onPrimary = md_theme_Dark_onPrimary,
    primaryContainer = md_theme_Dark_primaryContainer,
    onPrimaryContainer = md_theme_Dark_onPrimaryContainer,
    secondary = md_theme_Dark_secondary,
    onSecondary = md_theme_Dark_onSecondary,
    secondaryContainer = md_theme_Dark_secondaryContainer,
    onSecondaryContainer = md_theme_Dark_onSecondaryContainer,
    tertiary = md_theme_Dark_tertiary,
    onTertiary = md_theme_Dark_onTertiary,
    tertiaryContainer = md_theme_Dark_tertiaryContainer,
    onTertiaryContainer = md_theme_Dark_onTertiaryContainer,
    error = md_theme_Dark_error,
    errorContainer = md_theme_Dark_errorContainer,
    onError = md_theme_Dark_onError,
    onErrorContainer = md_theme_Dark_onErrorContainer,
    background = md_theme_Dark_background,
    onBackground = md_theme_Dark_onBackground,
    surface = md_theme_Dark_surface,
    onSurface = md_theme_Dark_onSurface,
    surfaceVariant = md_theme_Dark_surfaceVariant,
    onSurfaceVariant = md_theme_Dark_onSurfaceVariant,
    outline = md_theme_Dark_outline,
    inverseOnSurface = md_theme_Dark_inverseOnSurface,
    inverseSurface = md_theme_Dark_inverseSurface,
    inversePrimary = md_theme_Dark_inversePrimary,
    surfaceTint = md_theme_Dark_surfaceTint,
    outlineVariant = md_theme_Dark_outlineVariant,
    scrim = md_theme_Dark_scrim
)

@Composable
fun KMLEVOTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        shapes = Shapes(),
        content = content
    )
}
