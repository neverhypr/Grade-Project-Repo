package io.github.neverhypr.routy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.AppSheet
import io.github.neverhypr.routy.model.places
import io.github.neverhypr.routy.ui.components.GreetingHeader
import io.github.neverhypr.routy.ui.components.PlaceCard
import io.github.neverhypr.routy.ui.components.SearchHero
import io.github.neverhypr.routy.ui.components.SectionTitle
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

@Composable
fun HomeScreen(
    viewModel: AppViewModel,
    onGoHome: () -> Unit = {},
    onGoHistory: () -> Unit = {},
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
                    title = "Inicio",
                    hasAlerts = viewModel.alerts,
                    onNotificationsClick = { viewModel.openSheet(AppSheet.NOTIFICATIONS) }
                )
            }

            item {
                SearchHero(
                    query = viewModel.query,
                    onQueryChange = { viewModel.query = it },
                    suggestions = viewModel.suggestions,
                    onSearchPlace = { place ->
                        viewModel.choosePlace(place)
                        onGoHome()
                    }
                )
            }

            item {
                TransportsSection(
                    viewModel = viewModel,
                    isExplore = false
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    SectionTitle(
                        title = "Tus lugares de siempre",
                        action = {
                            TextButton(onClick = onGoHistory) {
                                Text(
                                    text = "Historial",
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

                    val favouritePlaces = places.take(3)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        favouritePlaces.forEachIndexed { index, place ->
                            PlaceCard(
                                place = place,
                                isSaved = place.id in viewModel.savedPlaceIds,
                                onPress = {
                                    viewModel.choosePlace(place.name)
                                    onGoHome()
                                },
                                onToggleSaved = { viewModel.toggleSaved(place.id) },
                                isFirst = index == 0,
                                isLast = index == favouritePlaces.lastIndex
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
private fun HomeScreenPreview() {
    UTComposeTheme {
        HomeScreen(viewModel = previewAppViewModel())
    }
}
