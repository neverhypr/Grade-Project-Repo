package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.NearMe
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.EvaluatedTransportRoute
import io.github.neverhypr.routy.model.Transport
import io.github.neverhypr.routy.ui.theme.LargeIncreasedShape
import io.github.neverhypr.routy.ui.theme.LargeShape
import io.github.neverhypr.routy.ui.theme.TitleMediumRounded
import io.github.neverhypr.routy.ui.theme.withRond0

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TransportCard(
    transport: Transport,
    evaluated: EvaluatedTransportRoute,
    origin: String,
    destination: String,
    onPress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val unavailable = !evaluated.available
    val scheme = MaterialTheme.colorScheme
    val tone = toneColors(transport.color)
    val symbolColors = if (unavailable) unavailableToneColors() else tone

    Card(
        onClick = onPress,
        modifier = modifier.fillMaxWidth(),
        shape = LargeIncreasedShape,
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (unavailable) scheme.surface else scheme.surfaceContainerLow
        ),
        border = if (unavailable) {
            BorderStroke(1.5.dp, scheme.error.copy(alpha = 0.7f))
        } else {
            null
        }
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, top = 16.dp, end = 12.dp, bottom = 36.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 48.dp, height = 56.dp)
                        .clip(LargeShape)
                        .background(symbolColors.container),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconForName(transport.icon),
                        contentDescription = null,
                        tint = symbolColors.content,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    MoviPill(
                        text = transport.name,
                        variant = PillVariant.TONAL,
                        textStyle = TitleMediumRounded
                    )
                    Text(
                        text = if (destination.isNotBlank()) {
                            "${origin.ifBlank { "Tu ubicación" }} → $destination"
                        } else {
                            transport.description
                        },
                        style = MaterialTheme.typography.bodySmall.withRond0(),
                        color = scheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (transport.id == "car") Icons.Rounded.NearMe else Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = if (unavailable) scheme.error else scheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = evaluated.waitTime,
                            style = MaterialTheme.typography.labelSmall.withRond0(),
                            color = if (unavailable) scheme.error else scheme.onSurfaceVariant
                        )
                        Text(
                            text = "·",
                            style = MaterialTheme.typography.labelSmall.withRond0(),
                            color = if (unavailable) scheme.error else scheme.onSurfaceVariant
                        )
                        Text(
                            text = evaluated.frequency,
                            style = MaterialTheme.typography.labelSmall.withRond0(),
                            color = if (unavailable) scheme.error else scheme.onSurfaceVariant
                        )
                    }
                }

                PriceLabel(
                    price = evaluated.price,
                    caption = if (transport.id == "car") "desde" else "/ viaje",
                    unavailable = unavailable
                )
            }

            LineLabel(
                text = evaluated.seatsLabel,
                tone = transport.color,
                unavailable = unavailable,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 72.dp, bottom = 8.dp)
            )
        }
    }
}
