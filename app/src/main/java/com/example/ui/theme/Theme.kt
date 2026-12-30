package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val PcmDarkColorScheme = darkColorScheme(
    primary = PhysicsPrimary,
    onPrimary = Color.White,
    primaryContainer = PhysicsContainerDark,
    onPrimaryContainer = PhysicsGlow,
    secondary = ChemistryPrimary,
    onSecondary = Color.White,
    secondaryContainer = ChemistryContainerDark,
    onSecondaryContainer = ChemistryGlow,
    tertiary = MathsPrimary,
    onTertiary = Color.White,
    tertiaryContainer = MathsContainerDark,
    onTertiaryContainer = MathsGlow,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceVariant,
    surfaceContainerHigh = DarkSurfaceElevated,
    surfaceContainerHighest = Color(0xFF23324F),
    outline = DarkOutline,
    outlineVariant = DarkOutlineSubtle,
    error = AccentRose,
    onError = Color.White,
    errorContainer = AccentRoseDark,
    onErrorContainer = Color(0xFFFFB4C2),
)

private val PcmLightColorScheme = lightColorScheme(
    primary = PhysicsDeep,
    onPrimary = Color.White,
    primaryContainer = PhysicsContainerLight,
    onPrimaryContainer = PhysicsDeep,
    secondary = ChemistryDeep,
    onSecondary = Color.White,
    secondaryContainer = ChemistryContainerLight,
    onSecondaryContainer = ChemistryDeep,
    tertiary = MathsDeep,
    onTertiary = Color.White,
    tertiaryContainer = MathsContainerLight,
    onTertiaryContainer = MathsDeep,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = LightSurface,
    surfaceContainerLow = Color(0xFFF8FAFC),
    surfaceContainer = LightSurfaceVariant,
    surfaceContainerHigh = Color(0xFFE3EAF4),
    surfaceContainerHighest = Color(0xFFD9E2EE),
    outline = LightOutline,
    outlineVariant = LightOutlineSubtle,
    error = Color(0xFFBE123C),
    onError = Color.White,
    errorContainer = AccentRoseLight,
    onErrorContainer = Color(0xFF881337),
)

val PcmShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

enum class ThemeMode { DARK, LIGHT, SYSTEM }

val LocalIsDarkTheme = staticCompositionLocalOf { true }
val LocalAnimationsEnabled = staticCompositionLocalOf { true }

@Composable
fun PcmMasterTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    fontScaleMultiplier: Float = 1.0f,
    animationsEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = if (isDark) PcmDarkColorScheme else PcmLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        androidx.compose.runtime.LaunchedEffect(isDark) {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !isDark
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !isDark
            }
        }
    }

    val currentDensity = LocalDensity.current
    val scaledDensity = Density(
        density = currentDensity.density,
        fontScale = (currentDensity.fontScale * fontScaleMultiplier).coerceIn(0.8f, 1.5f)
    )

    CompositionLocalProvider(
        LocalIsDarkTheme provides isDark,
        LocalAnimationsEnabled provides animationsEnabled,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = PcmTypography,
            shapes = PcmShapes,
            content = content
        )
    }
}
