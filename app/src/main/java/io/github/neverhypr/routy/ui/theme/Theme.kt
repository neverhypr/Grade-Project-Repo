package io.github.neverhypr.routy.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.ThemeMode

private val RainbowBlueLightColorScheme = lightColorScheme(
    primary = RainbowBlueLightPrimary,
    onPrimary = RainbowBlueLightOnPrimary,
    primaryContainer = RainbowBlueLightPrimaryContainer,
    onPrimaryContainer = RainbowBlueLightOnPrimaryContainer,
    inversePrimary = RainbowBlueLightInversePrimary,
    secondary = RainbowBlueLightSecondary,
    onSecondary = RainbowBlueLightOnSecondary,
    secondaryContainer = RainbowBlueLightSecondaryContainer,
    onSecondaryContainer = RainbowBlueLightOnSecondaryContainer,
    tertiary = RainbowBlueLightTertiary,
    onTertiary = RainbowBlueLightOnTertiary,
    tertiaryContainer = RainbowBlueLightTertiaryContainer,
    onTertiaryContainer = RainbowBlueLightOnTertiaryContainer,
    error = RainbowBlueLightError,
    onError = RainbowBlueLightOnError,
    errorContainer = RainbowBlueLightErrorContainer,
    onErrorContainer = RainbowBlueLightOnErrorContainer,
    background = RainbowBlueLightBackground,
    onBackground = RainbowBlueLightOnBackground,
    surface = RainbowBlueLightSurface,
    onSurface = RainbowBlueLightOnSurface,
    surfaceVariant = RainbowBlueLightSurfaceVariant,
    onSurfaceVariant = RainbowBlueLightOnSurfaceVariant,
    surfaceTint = RainbowBlueLightSurfaceTint,
    inverseSurface = RainbowBlueLightInverseSurface,
    inverseOnSurface = RainbowBlueLightInverseOnSurface,
    outline = RainbowBlueLightOutline,
    outlineVariant = RainbowBlueLightOutlineVariant,
    scrim = RainbowBlueLightScrim,
    surfaceBright = RainbowBlueLightSurfaceBright,
    surfaceDim = RainbowBlueLightSurfaceDim,
    surfaceContainer = RainbowBlueLightSurfaceContainer,
    surfaceContainerHigh = RainbowBlueLightSurfaceContainerHigh,
    surfaceContainerHighest = RainbowBlueLightSurfaceContainerHighest,
    surfaceContainerLow = RainbowBlueLightSurfaceContainerLow,
    surfaceContainerLowest = RainbowBlueLightSurfaceContainerLowest,
    primaryFixed = RainbowBlueLightPrimaryFixed,
    primaryFixedDim = RainbowBlueLightPrimaryFixedDim,
    onPrimaryFixed = RainbowBlueLightOnPrimaryFixed,
    onPrimaryFixedVariant = RainbowBlueLightOnPrimaryFixedVariant,
    secondaryFixed = RainbowBlueLightSecondaryFixed,
    secondaryFixedDim = RainbowBlueLightSecondaryFixedDim,
    onSecondaryFixed = RainbowBlueLightOnSecondaryFixed,
    onSecondaryFixedVariant = RainbowBlueLightOnSecondaryFixedVariant,
    tertiaryFixed = RainbowBlueLightTertiaryFixed,
    tertiaryFixedDim = RainbowBlueLightTertiaryFixedDim,
    onTertiaryFixed = RainbowBlueLightOnTertiaryFixed,
    onTertiaryFixedVariant = RainbowBlueLightOnTertiaryFixedVariant
)

private val RainbowBlueDarkColorScheme = darkColorScheme(
    primary = RainbowBlueDarkPrimary,
    onPrimary = RainbowBlueDarkOnPrimary,
    primaryContainer = RainbowBlueDarkPrimaryContainer,
    onPrimaryContainer = RainbowBlueDarkOnPrimaryContainer,
    inversePrimary = RainbowBlueDarkInversePrimary,
    secondary = RainbowBlueDarkSecondary,
    onSecondary = RainbowBlueDarkOnSecondary,
    secondaryContainer = RainbowBlueDarkSecondaryContainer,
    onSecondaryContainer = RainbowBlueDarkOnSecondaryContainer,
    tertiary = RainbowBlueDarkTertiary,
    onTertiary = RainbowBlueDarkOnTertiary,
    tertiaryContainer = RainbowBlueDarkTertiaryContainer,
    onTertiaryContainer = RainbowBlueDarkOnTertiaryContainer,
    error = RainbowBlueDarkError,
    onError = RainbowBlueDarkOnError,
    errorContainer = RainbowBlueDarkErrorContainer,
    onErrorContainer = RainbowBlueDarkOnErrorContainer,
    background = RainbowBlueDarkBackground,
    onBackground = RainbowBlueDarkOnBackground,
    surface = RainbowBlueDarkSurface,
    onSurface = RainbowBlueDarkOnSurface,
    surfaceVariant = RainbowBlueDarkSurfaceVariant,
    onSurfaceVariant = RainbowBlueDarkOnSurfaceVariant,
    surfaceTint = RainbowBlueDarkSurfaceTint,
    inverseSurface = RainbowBlueDarkInverseSurface,
    inverseOnSurface = RainbowBlueDarkInverseOnSurface,
    outline = RainbowBlueDarkOutline,
    outlineVariant = RainbowBlueDarkOutlineVariant,
    scrim = RainbowBlueDarkScrim,
    surfaceBright = RainbowBlueDarkSurfaceBright,
    surfaceDim = RainbowBlueDarkSurfaceDim,
    surfaceContainer = RainbowBlueDarkSurfaceContainer,
    surfaceContainerHigh = RainbowBlueDarkSurfaceContainerHigh,
    surfaceContainerHighest = RainbowBlueDarkSurfaceContainerHighest,
    surfaceContainerLow = RainbowBlueDarkSurfaceContainerLow,
    surfaceContainerLowest = RainbowBlueDarkSurfaceContainerLowest,
    primaryFixed = RainbowBlueDarkPrimaryFixed,
    primaryFixedDim = RainbowBlueDarkPrimaryFixedDim,
    onPrimaryFixed = RainbowBlueDarkOnPrimaryFixed,
    onPrimaryFixedVariant = RainbowBlueDarkOnPrimaryFixedVariant,
    secondaryFixed = RainbowBlueDarkSecondaryFixed,
    secondaryFixedDim = RainbowBlueDarkSecondaryFixedDim,
    onSecondaryFixed = RainbowBlueDarkOnSecondaryFixed,
    onSecondaryFixedVariant = RainbowBlueDarkOnSecondaryFixedVariant,
    tertiaryFixed = RainbowBlueDarkTertiaryFixed,
    tertiaryFixedDim = RainbowBlueDarkTertiaryFixedDim,
    onTertiaryFixed = RainbowBlueDarkOnTertiaryFixed,
    onTertiaryFixedVariant = RainbowBlueDarkOnTertiaryFixedVariant
)

val ExtraSmallShape = RoundedCornerShape(4.dp)
val SmallShape = RoundedCornerShape(8.dp)
val MediumShape = RoundedCornerShape(12.dp)
val LargeShape = RoundedCornerShape(16.dp)
val LargeIncreasedShape = RoundedCornerShape(20.dp)
val ExtraLargeShape = RoundedCornerShape(28.dp)
val ExtraLargeIncreasedShape = RoundedCornerShape(32.dp)
val ExtraExtraLargeShape = RoundedCornerShape(48.dp)
val FullShape = RoundedCornerShape(50)
val SearchHeroShape = RoundedCornerShape(
    topStart = 32.dp,
    topEnd = 32.dp,
    bottomEnd = 32.dp,
    bottomStart = 8.dp
)

val Shapes = Shapes(
    extraSmall = ExtraSmallShape,
    small = SmallShape,
    medium = MediumShape,
    large = LargeShape,
    extraLarge = ExtraLargeShape
)

@Composable
fun UTComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        darkTheme -> RainbowBlueDarkColorScheme
        else -> RainbowBlueLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}

@Composable
fun UTComposeTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    UTComposeTheme(
        darkTheme = darkTheme,
        content = content
    )
}
