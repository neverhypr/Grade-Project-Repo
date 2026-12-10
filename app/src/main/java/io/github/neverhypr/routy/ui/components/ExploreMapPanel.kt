package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.MapPoint
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.model.routePresets
import io.github.neverhypr.routy.ui.theme.ExtraLargeShape
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded
import io.github.neverhypr.routy.ui.theme.LargeIncreasedShape
import io.github.neverhypr.routy.ui.theme.LargeShape
import io.github.neverhypr.routy.ui.theme.MediumShape
import java.util.Locale

private const val MIN_ZOOM = 11
private const val MAX_ZOOM = 18

private fun Modifier.mapPin(
    point: MapPoint,
    containerWidth: Dp,
    containerHeight: Dp
): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val x = (containerWidth.toPx() * (point.x / 100.0).toFloat() - placeable.width / 2f)
        .toInt()
        .coerceAtLeast(0)
    val y = (containerHeight.toPx() * (point.y / 100.0).toFloat() - placeable.height / 2f)
        .toInt()
        .coerceAtLeast(0)
    layout(placeable.width, placeable.height) {
        placeable.placeRelative(x, y)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreMapPanel(
    origin: String,
    destination: String,
    zoom: Int,
    isRouteUnavailable: Boolean,
    distanceKm: Double,
    onOriginChange: (String) -> Unit,
    onDestinationChange: (String) -> Unit,
    onZoomChange: (Int) -> Unit,
    onSwapRoute: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val cleanOriginForPreset = origin.trim().ifBlank { appConfig.location.originLabel }
    val activePreset = routePresets.firstOrNull { preset ->
        preset.origin.equals(cleanOriginForPreset, ignoreCase = true) &&
            preset.destination.equals(destination.trim(), ignoreCase = true)
    }
    val originPoint = activePreset?.originPoint ?: MapPoint(x = 22.0, y = 68.0)
    val destinationPoint = activePreset?.destinationPoint ?: MapPoint(x = 76.0, y = 30.0)
    val zoomScale = 1f + (zoom - 14) * 0.14f

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = ExtraLargeShape,
        color = if (isRouteUnavailable) scheme.surface.copy(alpha = 0.88f) else scheme.surfaceContainerLow,
        contentColor = scheme.onSurface,
        border = if (isRouteUnavailable) {
            BorderStroke(1.5.dp, scheme.error.copy(alpha = 0.65f))
        } else {
            BorderStroke(1.dp, scheme.outlineVariant.copy(alpha = 0.5f))
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MoviPill(
                    text = "Mapa OpenStreetMap",
                    variant = PillVariant.TONAL,
                    icon = Icons.Rounded.Map,
                    textStyle = LabelLargeRounded,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 13.dp,
                        vertical = 4.dp
                    )
                )
                MoviPill(
                    text = when {
                        isRouteUnavailable -> "Ruta no disponible"
                        destination.isNotBlank() -> String.format(Locale.US, "%.1f km", distanceKm)
                        else -> "Listo para ruta"
                    },
                    variant = if (isRouteUnavailable) PillVariant.ERROR else PillVariant.ACCENT,
                    icon = if (isRouteUnavailable) Icons.Rounded.Block else Icons.Rounded.Route,
                    textStyle = LabelLargeRounded
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(LargeIncreasedShape)
                    .background(if (isRouteUnavailable) scheme.surface else scheme.surfaceBright)
                    .border(
                        width = if (isRouteUnavailable) 1.5.dp else 1.dp,
                        color = if (isRouteUnavailable) {
                            scheme.error.copy(alpha = 0.65f)
                        } else {
                            scheme.outlineVariant
                        },
                        shape = LargeIncreasedShape
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = zoomScale
                            scaleY = zoomScale
                        }
                ) {
                    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val streetColor = scheme.outlineVariant.copy(alpha = 0.45f)
                            for (index in 1..4) {
                                val x = size.width * index / 5f
                                drawLine(
                                    color = streetColor,
                                    start = Offset(x, 0f),
                                    end = Offset(x, size.height),
                                    strokeWidth = 1.dp.toPx()
                                )
                                val y = size.height * index / 5f
                                drawLine(
                                    color = streetColor,
                                    start = Offset(0f, y),
                                    end = Offset(size.width, y),
                                    strokeWidth = 1.dp.toPx()
                                )
                            }

                            val startX = size.width * (originPoint.x / 100.0).toFloat()
                            val startY = size.height * (originPoint.y / 100.0).toFloat()
                            val endX = size.width * (destinationPoint.x / 100.0).toFloat()
                            val endY = size.height * (destinationPoint.y / 100.0).toFloat()
                            val controlX = size.width * (((originPoint.x + destinationPoint.x) / 2.0) / 100.0).toFloat()
                            val controlY = size.height *
                                (((minOf(originPoint.y, destinationPoint.y) - 12.0).coerceAtLeast(0.0)) / 100.0).toFloat()

                            val routePath = Path().apply {
                                moveTo(startX, startY)
                                quadraticTo(controlX, controlY, endX, endY)
                            }
                            drawPath(
                                path = routePath,
                                color = if (isRouteUnavailable) scheme.error else scheme.primary,
                                style = Stroke(
                                    width = 1.8.dp.toPx(),
                                    cap = StrokeCap.Round,
                                    pathEffect = PathEffect.dashPathEffect(
                                        intervals = floatArrayOf(12f, 9f),
                                        phase = 0f
                                    )
                                )
                            )
                        }

                        MoviPill(
                            text = "A · ${origin.trim().ifEmpty { "Origen" }}",
                            variant = PillVariant.ORIGIN,
                            modifier = Modifier.mapPin(originPoint, maxWidth, maxHeight)
                        )

                        if (destination.isNotBlank()) {
                            MoviPill(
                                text = "${if (isRouteUnavailable) "✕" else "B"} · ${destination.trim()}",
                                variant = if (isRouteUnavailable) PillVariant.ERROR else PillVariant.DEST,
                                modifier = Modifier.mapPin(destinationPoint, maxWidth, maxHeight)
                            )
                        }
                    }
                }

                MoviPill(
                    text = "Datos de OpenStreetMap",
                    variant = PillVariant.SURFACE,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                )

                Surface(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(8.dp),
                    shape = LargeShape,
                    color = scheme.surfaceContainerHigh,
                    contentColor = scheme.onSurface,
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier.padding(4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        IconButton(
                            onClick = { onZoomChange((zoom + 1).coerceAtMost(MAX_ZOOM)) },
                            enabled = zoom < MAX_ZOOM
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = "Acercar mapa"
                            )
                        }
                        MoviPill(
                            text = "Z$zoom",
                            variant = PillVariant.ZOOM
                        )
                        IconButton(
                            onClick = { onZoomChange((zoom - 1).coerceAtLeast(MIN_ZOOM)) },
                            enabled = zoom > MIN_ZOOM
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Remove,
                                contentDescription = "Alejar mapa"
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.width(28.dp),
                            color = scheme.outlineVariant
                        )
                        IconButton(onClick = { onZoomChange(14) }) {
                            Icon(
                                imageVector = Icons.Rounded.MyLocation,
                                contentDescription = "Restablecer zoom"
                            )
                        }
                    }
                }

                MoviPill(
                    text = "© OpenStreetMap · " +
                        "${String.format(Locale.US, "%.3f", appConfig.location.coords.lat)}, " +
                        String.format(Locale.US, "%.3f", appConfig.location.coords.lng),
                    variant = PillVariant.SURFACE,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = origin,
                            onValueChange = onOriginChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text(text = "Origen") },
                            placeholder = { Text(text = appConfig.location.originLabel) },
                            singleLine = true,
                            shape = MediumShape
                        )
                        OutlinedTextField(
                            value = destination,
                            onValueChange = onDestinationChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text(text = "Destino de la ruta") },
                            placeholder = { Text(text = "Ej. Centro, Terminal Terrestre...") },
                            singleLine = true,
                            shape = MediumShape
                        )
                    }
                    FilledTonalIconButton(
                        onClick = onSwapRoute,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SwapVert,
                            contentDescription = "Invertir origen y destino"
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(routePresets, key = { preset -> preset.id }) { preset ->
                        val selected = destination.trim().equals(preset.destination, ignoreCase = true)
                        FilterChip(
                            selected = selected,
                            onClick = {
                                onOriginChange(preset.origin)
                                onDestinationChange(preset.destination)
                            },
                            label = {
                                Text(
                                    text = preset.label,
                                    style = LabelLargeRounded
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Directions,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
