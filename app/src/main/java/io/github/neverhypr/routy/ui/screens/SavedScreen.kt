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
import io.github.neverhypr.routy.ui.components.EmptySavedState
import io.github.neverhypr.routy.ui.components.GreetingHeader
import io.github.neverhypr.routy.ui.components.PlaceCard
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

@Composable
fun SavedScreen(
    viewModel: AppViewModel,
    onGoHome: () -> Unit = {},
    onGoHistory: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val savedPlaces = places.filter { place -> place.id in viewModel.savedPlaceIds }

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
                    title = "Guardados",
                    hasAlerts = viewModel.alerts,
                    onNotificationsClick = { viewModel.openSheet(AppSheet.NOTIFICATIONS) }
                )
            }

            item {
                if (savedPlaces.isEmpty()) {
                    EmptySavedState(onShowHistory = onGoHistory)
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        savedPlaces.forEachIndexed { index, place ->
                            PlaceCard(
                                place = place,
                                isSaved = true,
                                onPress = {
                                    viewModel.choosePlace(place.name)
                                    onGoHome()
                                },
                                onToggleSaved = { viewModel.toggleSaved(place.id) },
                                isFirst = index == 0,
                                isLast = index == savedPlaces.lastIndex
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SavedScreenPreview() {
    UTComposeTheme {
        SavedScreen(viewModel = previewAppViewModel())
    }
}
