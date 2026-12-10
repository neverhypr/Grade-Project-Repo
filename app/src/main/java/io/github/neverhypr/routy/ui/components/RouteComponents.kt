package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.BookedRoute
import io.github.neverhypr.routy.model.EvaluatedTransportRoute
import io.github.neverhypr.routy.model.NotificationItem
import io.github.neverhypr.routy.model.RouteEvaluation
import io.github.neverhypr.routy.model.Transport
import io.github.neverhypr.routy.model.TransportMode
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.model.departureOptions
import io.github.neverhypr.routy.ui.theme.ExtraLargeShape
import io.github.neverhypr.routy.ui.theme.HeadlineMediumRounded
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded
import io.github.neverhypr.routy.ui.theme.LabelSmallRounded
import io.github.neverhypr.routy.ui.theme.LargeShape
import io.github.neverhypr.routy.ui.theme.MediumShape
import io.github.neverhypr.routy.ui.theme.TitleMediumRounded
import io.github.neverhypr.routy.ui.theme.asPriceTextStyle
import io.github.neverhypr.routy.ui.theme.withRond0

@Composable
fun RouteHero(
    transport: Transport,
    evaluated: EvaluatedTransportRoute,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val tone = toneColors(transport.color)
    val contentColor = if (evaluated.available) tone.content else scheme.error

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = ExtraLargeShape,
        color = if (evaluated.available) tone.container else Color.Transparent,
        contentColor = contentColor,
        border = if (evaluated.available) {
            null
        } else {
            BorderStroke(1.5.dp, scheme.error)
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(
                    imageVector = iconForName(transport.icon),
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(36.dp)
                )
                Text(
                    text = transport.name,
                    style = HeadlineMediumRounded,
                    color = contentColor,
                    modifier = if (evaluated.available) {
                        Modifier
                            .background(scheme.surface.copy(alpha = 0.45f), MediumShape)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    } else {
                        Modifier
                    }
                )
                Text(
                    text = if (evaluated.available) {
                        "Un buen plan para llegar a tu destino."
                    } else {
                        "Ruta no disponible para este trayecto."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            LineLabel(
                text = evaluated.seatsLabel,
                tone = transport.color,
                unavailable = !evaluated.available,
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }
    }
}

@Composable
private fun RouteStop(
    icon: ImageVector,
    eyebrow: String,
    title: String,
    supporting: String,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = scheme.primary
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            MoviPill(
                text = eyebrow,
                variant = PillVariant.TONAL,
                textStyle = LabelSmallRounded
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = scheme.onSurface
            )
            Text(
                text = supporting,
                style = MaterialTheme.typography.bodySmall.withRond0(),
                color = scheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun RouteStops(
    origin: String,
    destination: String,
    available: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        RouteStop(
            icon = Icons.Rounded.MyLocation,
            eyebrow = "SALIDA",
            title = origin.ifBlank { appConfig.location.originLabel },
            supporting = "${appConfig.location.fullLabel} · " +
                if (available) "${appConfig.walkingMinutes} min a pie" else "-- min"
        )
        RouteStop(
            icon = Icons.Rounded.LocationOn,
            eyebrow = "DESTINO",
            title = destination,
            supporting = "${appConfig.location.city}, ${appConfig.location.province}, ${appConfig.location.country}"
        )
    }
}

@Composable
private fun RouteStat(
    icon: ImageVector,
    value: String,
    caption: String,
    unavailable: Boolean,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val contentColor = if (unavailable) scheme.error else scheme.onSurface
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (unavailable) scheme.error else scheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = contentColor,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
        Text(
            text = caption,
            style = MaterialTheme.typography.labelSmall,
            color = if (unavailable) scheme.error else scheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun RouteStats(
    transport: Transport,
    evaluated: EvaluatedTransportRoute,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val unavailable = !evaluated.available
    val seatsIcon = when (transport.id) {
        "taxi", "car" -> Icons.Rounded.Group
        "mototaxi" -> Icons.Rounded.Person
        else -> Icons.Rounded.DirectionsBus
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = LargeShape,
        color = if (unavailable) Color.Transparent else scheme.surfaceContainerHigh,
        contentColor = scheme.onSurface,
        border = if (unavailable) BorderStroke(1.5.dp, scheme.error) else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            RouteStat(
                icon = Icons.Rounded.Schedule,
                value = evaluated.duration,
                caption = if (evaluated.available) "de trayecto" else "no disponible",
                unavailable = unavailable,
                modifier = Modifier.weight(1f)
            )

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = if (evaluated.available) Icons.Rounded.Payments else Icons.Rounded.Block,
                    contentDescription = null,
                    tint = if (unavailable) scheme.error else scheme.primary
                )
                if (evaluated.available && evaluated.price != null) {
                    Text(
                        text = RouteEvaluation.formatPrice(evaluated.price),
                        style = MaterialTheme.typography.titleSmall.asPriceTextStyle(),
                        textAlign = TextAlign.Center
                    )
                } else {
                    PriceProhibitedIcon()
                }
                Text(
                    text = if (evaluated.available) "precio estimado" else "no disponible",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (unavailable) scheme.error else scheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            RouteStat(
                icon = seatsIcon,
                value = evaluated.seatsLabel,
                caption = evaluated.seatsCaption,
                unavailable = unavailable,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransportFilterChips(
    modes: List<TransportMode>,
    selected: String,
    onSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(modes, key = { mode -> mode.name }) { mode ->
            FilterChip(
                selected = selected == mode.name,
                onClick = { onSelected(mode.name) },
                label = {
                    Text(
                        text = mode.name,
                        style = LabelLargeRounded
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = iconForName(mode.icon),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepartureOptions(
    selected: String,
    onSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MoviHeading(
            text = "¿Cuándo salimos?",
            level = 3,
            pill = false
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(departureOptions, key = { option -> option }) { option ->
                FilterChip(
                    selected = selected == option,
                    onClick = { onSelected(option) },
                    label = {
                        Text(
                            text = option,
                            style = LabelLargeRounded
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun UpcomingTripCard(
    booked: BookedRoute,
    onPress: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = LargeShape,
        colors = androidx.compose.material3.CardDefaults.outlinedCardColors(
            containerColor = Color.Transparent
        ),
        border = BorderStroke(1.dp, scheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = iconForName(booked.transport.icon),
                contentDescription = null,
                tint = scheme.primary
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                MoviPill(
                    text = "TU PRÓXIMO TRAYECTO",
                    variant = PillVariant.TONAL,
                    textStyle = LabelSmallRounded
                )
                Text(
                    text = booked.destination,
                    style = TitleMediumRounded,
                    color = scheme.onSurface
                )
                SupportingText(
                    text = "${booked.transport.name} · ${booked.departure} · Demo"
                )
            }
            IconButton(onClick = onPress) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Ver próximo trayecto"
                )
            }
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Quitar próximo trayecto"
                )
            }
        }
    }
}

@Composable
fun NotificationCard(
    notification: NotificationItem,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = LargeShape,
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = scheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = iconForName(notification.icon),
                contentDescription = null,
                tint = scheme.primary
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = notification.title,
                    style = TitleMediumRounded,
                    color = scheme.onSurface
                )
                SupportingText(text = notification.text)
                Text(
                    text = notification.time,
                    style = MaterialTheme.typography.labelSmall.withRond0(),
                    color = scheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun EmptySavedState(
    onShowHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = ExtraLargeShape,
        color = scheme.surfaceContainerLow,
        contentColor = scheme.onSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Favorite,
                contentDescription = null,
                tint = scheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = "Aquí caben tus favoritos.",
                style = TitleMediumRounded,
                textAlign = TextAlign.Center
            )
            SupportingText(
                text = "Toca el corazón de un lugar en tu historial para guardarlo aquí.",
                modifier = Modifier.fillMaxWidth()
            )
            FilledTonalButton(onClick = onShowHistory) {
                Text(
                    text = "Ver mi historial",
                    style = LabelLargeRounded
                )
            }
        }
    }
}
