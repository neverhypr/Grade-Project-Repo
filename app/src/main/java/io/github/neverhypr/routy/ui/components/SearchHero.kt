package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NorthWest
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.Place
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.ui.theme.HeadlineLargeRounded
import io.github.neverhypr.routy.ui.theme.MediumShape
import io.github.neverhypr.routy.ui.theme.SearchHeroShape
import io.github.neverhypr.routy.ui.theme.withRond0

@Composable
fun MoviSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(text = "Busca tu próximo destino") },
        leadingIcon = {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null
            )
        },
        trailingIcon = {
            IconButton(onClick = onSearch) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Buscar ruta"
                )
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(50),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            unfocusedIndicatorColor = MaterialTheme.colorScheme.outlineVariant
        )
    )
}

@Composable
fun SearchSuggestionRow(
    place: Place,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = iconForName(place.icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = place.name,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = place.address,
                style = MaterialTheme.typography.bodySmall.withRond0(),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
        Icon(
            imageVector = Icons.Rounded.NorthWest,
            contentDescription = null
        )
    }
}

@Composable
fun SearchHero(
    query: String,
    onQueryChange: (String) -> Unit,
    suggestions: List<Place>,
    onSearchPlace: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = SearchHeroShape,
        color = scheme.primaryContainer,
        contentColor = scheme.onPrimaryContainer
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "¿A dónde\nvamos hoy?",
                    style = HeadlineLargeRounded.copy(fontWeight = FontWeight.Medium),
                    color = scheme.onPrimaryContainer,
                    modifier = Modifier
                        .background(scheme.surface.copy(alpha = 0.45f), MediumShape)
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                )

                MoviSearchBar(
                    value = query,
                    onValueChange = onQueryChange,
                    onSearch = {
                        onSearchPlace(suggestions.firstOrNull()?.name ?: query)
                    }
                )

                if (query.isNotBlank()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(scheme.surface.copy(alpha = 0.88f), RoundedCornerShape(16.dp))
                            .padding(4.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        if (suggestions.isNotEmpty()) {
                            suggestions.forEach { place ->
                                SearchSuggestionRow(
                                    place = place,
                                    onClick = { onSearchPlace(place.name) }
                                )
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSearchPlace(query) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Buscar «$query»",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "Ver rutas de demostración",
                                        style = MaterialTheme.typography.bodySmall.withRond0(),
                                        color = scheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MyLocation,
                        contentDescription = null,
                        modifier = Modifier.alpha(0.9f)
                    )
                    Text(
                        text = buildAnnotatedString {
                            append("Desde ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                append(appConfig.location.originLabel.lowercase())
                            }
                        },
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            Icon(
                imageVector = Icons.Rounded.LocalFlorist,
                contentDescription = null,
                tint = scheme.primary.copy(alpha = 0.35f),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .rotate(15f)
                    .graphicsLayer { alpha = 0.35f }
                    .padding(top = 8.dp)
            )
        }
    }
}
