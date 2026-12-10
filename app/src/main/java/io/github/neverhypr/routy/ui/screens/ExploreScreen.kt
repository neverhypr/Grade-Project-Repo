package io.github.neverhypr.routy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.AppSheet
import io.github.neverhypr.routy.ui.components.ExploreMapPanel
import io.github.neverhypr.routy.ui.components.GreetingHeader
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

@Composable
fun ExploreScreen(
    viewModel: AppViewModel,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            item {
                GreetingHeader(
                    title = "Explorar",
                    hasAlerts = viewModel.alerts,
                    onNotificationsClick = { viewModel.openSheet(AppSheet.NOTIFICATIONS) }
                )
            }

            item {
                ExploreMapPanel(
                    origin = viewModel.origin,
                    destination = viewModel.destination,
                    zoom = viewModel.mapZoom,
                    isRouteUnavailable = viewModel.routeGloballyUnavailable,
                    distanceKm = viewModel.sampleDistanceKm,
                    onOriginChange = { viewModel.origin = it },
                    onDestinationChange = { viewModel.destination = it },
                    onZoomChange = { viewModel.mapZoom = it },
                    onSwapRoute = { viewModel.swapRoute() }
                )
            }

            item {
                TransportsSection(
                    viewModel = viewModel,
                    isExplore = true
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ExploreScreenPreview() {
    UTComposeTheme {
        ExploreScreen(viewModel = previewAppViewModel())
    }
}
