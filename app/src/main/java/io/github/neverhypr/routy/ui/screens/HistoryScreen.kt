package io.github.neverhypr.routy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import io.github.neverhypr.routy.model.places
import io.github.neverhypr.routy.ui.components.GreetingHeader
import io.github.neverhypr.routy.ui.components.PlaceCard
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

@Composable
fun HistoryScreen(
    viewModel: AppViewModel,
    onGoHome: () -> Unit = {},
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
                    title = "Historial",
                    hasAlerts = viewModel.alerts,
                    onNotificationsClick = { viewModel.openSheet(AppSheet.NOTIFICATIONS) }
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    places.forEachIndexed { index, place ->
                        PlaceCard(
                            place = place,
                            isSaved = place.id in viewModel.savedPlaceIds,
                            onPress = {
                                viewModel.choosePlace(place.name)
                                onGoHome()
                            },
                            onToggleSaved = { viewModel.toggleSaved(place.id) },
                            isFirst = index == 0,
                            isLast = index == places.lastIndex
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HistoryScreenPreview() {
    UTComposeTheme {
        HistoryScreen(viewModel = previewAppViewModel())
    }
}
