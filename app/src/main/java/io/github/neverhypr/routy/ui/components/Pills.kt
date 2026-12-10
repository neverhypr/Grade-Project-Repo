package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.ui.theme.FullShape
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded
import io.github.neverhypr.routy.ui.theme.LabelSmallRounded

enum class PillVariant {
    TONAL,
    ACCENT,
    ERROR,
    SURFACE,
    ORIGIN,
    DEST,
    ZOOM
}

@Composable
fun pillColors(variant: PillVariant): ToneColors {
    val scheme = MaterialTheme.colorScheme
    return when (variant) {
        PillVariant.TONAL -> ToneColors(scheme.surfaceContainerHigh, scheme.onSurface)
        PillVariant.ACCENT -> ToneColors(scheme.primaryContainer, scheme.onPrimaryContainer)
        PillVariant.ERROR -> ToneColors(scheme.errorContainer, scheme.onErrorContainer)
        PillVariant.SURFACE -> ToneColors(scheme.surface.copy(alpha = 0.88f), scheme.onSurface)
        PillVariant.ORIGIN -> ToneColors(scheme.primary, scheme.onPrimary)
        PillVariant.DEST -> ToneColors(scheme.tertiaryContainer, scheme.onTertiaryContainer)
        PillVariant.ZOOM -> ToneColors(scheme.primaryContainer, scheme.onPrimaryContainer)
    }
}

@Composable
fun MoviPill(
    text: String,
    modifier: Modifier = Modifier,
    variant: PillVariant = PillVariant.TONAL,
    icon: ImageVector? = null,
    textStyle: TextStyle = LabelSmallRounded,
    contentPadding: PaddingValues = PaddingValues(horizontal = 11.dp, vertical = 4.dp),
    trailing: (@Composable () -> Unit)? = null
) {
    val colors = pillColors(variant)
    Surface(
        modifier = modifier,
        shape = FullShape,
        color = colors.container,
        contentColor = colors.content
    ) {
        Row(
            modifier = Modifier.padding(contentPadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = text,
                style = textStyle,
                color = colors.content,
                modifier = Modifier.padding(start = if (icon != null) 5.dp else 0.dp)
            )
            if (trailing != null) {
                Box(modifier = Modifier.padding(start = 5.dp)) {
                    trailing()
                }
            }
        }
    }
}

@Composable
fun PillTitle(
    text: String,
    modifier: Modifier = Modifier,
    variant: PillVariant = PillVariant.TONAL,
    icon: ImageVector? = null,
    textStyle: TextStyle = LabelLargeRounded
) {
    MoviPill(
        text = text,
        modifier = modifier,
        variant = variant,
        icon = icon,
        textStyle = textStyle,
        contentPadding = PaddingValues(horizontal = 13.dp, vertical = 4.dp)
    )
}

@Composable
fun MoviBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier,
        shape = FullShape,
        color = scheme.surfaceContainerHigh,
        contentColor = scheme.onSurface
    ) {
        Text(
            text = text,
            style = LabelSmallRounded,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun LiveDot(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.tertiary
) {
    Box(
        modifier = modifier
            .size(6.dp)
            .clip(CircleShape)
            .background(color)
    )
}

@Composable
fun LineLabel(
    text: String,
    tone: String,
    modifier: Modifier = Modifier,
    unavailable: Boolean = false
) {
    val colors = if (unavailable) unavailableToneColors() else toneColors(tone)
    Surface(
        modifier = modifier,
        shape = FullShape,
        color = colors.container,
        contentColor = colors.content
    ) {
        Text(
            text = text,
            style = LabelSmallRounded,
            color = colors.content,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}
