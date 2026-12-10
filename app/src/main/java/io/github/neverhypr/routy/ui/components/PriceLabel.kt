package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.RouteEvaluation
import io.github.neverhypr.routy.ui.theme.PriceTextStyle

@Composable
fun PriceProhibitedIcon(
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(scheme.errorContainer),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.Block,
            contentDescription = "Precio no disponible",
            tint = scheme.onErrorContainer,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
fun PriceLabel(
    price: Double?,
    caption: String,
    modifier: Modifier = Modifier,
    unavailable: Boolean = false,
    textStyle: TextStyle = PriceTextStyle
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End
    ) {
        if (!unavailable && price != null) {
            Text(
                text = RouteEvaluation.formatPrice(price),
                style = textStyle
            )
            Text(
                text = caption,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            PriceProhibitedIcon()
            Text(
                text = "No disp.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
