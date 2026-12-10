package io.github.neverhypr.routy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.model.transportModes
import io.github.neverhypr.routy.ui.components.SectionTitle
import io.github.neverhypr.routy.ui.components.TransportCard
import io.github.neverhypr.routy.ui.components.TransportFilterChips
import io.github.neverhypr.routy.ui.components.UpcomingTripCard
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded

internal fun previewAppViewModel(): AppViewModel = AppViewModel().apply {
    name = "Demo"
    destination = "Centro"
    showAllTransports = true
}

@Composable
internal fun TransportsSection(
    viewModel: AppViewModel,
    isExplore: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        val booked = viewModel.bookedRoute
        if (booked != null) {
            UpcomingTripCard(
                booked = booked,
                onPress = { viewModel.openRoute(booked.transport) },
                onDismiss = { viewModel.clearBookedRoute() }
            )
        }

        val title = when {
            viewModel.destination.isNotBlank() -> "Hacia ${viewModel.destination}"
            isExplore -> "Tarifas según tu ruta"
            else -> "Transportes"
        }
        val description = when {
            viewModel.routeGloballyUnavailable ->
                "Ruta sin cobertura disponible en este momento."
            isExplore && viewModel.destination.isNotBlank() ->
                "Precios estimados desde ${viewModel.origin.ifBlank { appConfig.location.originLabel }}."
            else -> null
        }

        SectionTitle(
            title = title,
            description = description,
            action = {
                TextButton(onClick = { viewModel.toggleShowAllTransports() }) {
                    Text(
                        text = if (viewModel.showAllTransports) "Ver menos" else "Ver todos",
                        style = LabelLargeRounded
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .size(16.dp)
                    )
                }
            }
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            TransportFilterChips(
                modes = transportModes,
                selected = viewModel.filter,
                onSelected = { viewModel.filter = it }
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                viewModel.availableTransports.forEach { transport ->
                    val evaluated = viewModel.evaluatedByTransportId[transport.id]
                        ?: return@forEach
                    TransportCard(
                        transport = transport,
                        evaluated = evaluated,
                        origin = viewModel.origin,
                        destination = viewModel.destination,
                        onPress = { viewModel.openRoute(transport) }
                    )
                }
            }
        }
    }
}
