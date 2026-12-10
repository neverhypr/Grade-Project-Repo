package io.github.neverhypr.routy.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

data class ToneColors(
    val container: Color,
    val content: Color
)

@Composable
fun toneColors(colorName: String): ToneColors {
    val scheme = MaterialTheme.colorScheme
    return when (colorName) {
        "peach" -> ToneColors(scheme.tertiaryContainer, scheme.onTertiaryContainer)
        "mint" -> ToneColors(scheme.secondaryContainer, scheme.onSecondaryContainer)
        "blue" -> ToneColors(scheme.primaryFixed, scheme.onPrimaryFixed)
        else -> ToneColors(scheme.primaryContainer, scheme.onPrimaryContainer)
    }
}

@Composable
fun unavailableToneColors(): ToneColors {
    val scheme = MaterialTheme.colorScheme
    return ToneColors(scheme.errorContainer, scheme.onErrorContainer)
}
