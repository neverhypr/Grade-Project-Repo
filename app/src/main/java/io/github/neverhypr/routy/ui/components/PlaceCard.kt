package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.Place
import io.github.neverhypr.routy.ui.theme.LargeIncreasedShape
import io.github.neverhypr.routy.ui.theme.SmallShape
import io.github.neverhypr.routy.ui.theme.TitleMediumRounded
import io.github.neverhypr.routy.ui.theme.withRond0

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceCard(
    place: Place,
    isSaved: Boolean,
    onPress: () -> Unit,
    onToggleSaved: () -> Unit,
    modifier: Modifier = Modifier,
    isFirst: Boolean = false,
    isLast: Boolean = false
) {
    val scheme = MaterialTheme.colorScheme
    val tone = toneColors(place.color)
    val topShape = if (isFirst) 20.dp else 8.dp
    val bottomShape = if (isLast) 20.dp else 8.dp
    val shape = if (isFirst && isLast) {
        LargeIncreasedShape
    } else {
        RoundedCornerShape(
            topStart = topShape,
            topEnd = topShape,
            bottomEnd = bottomShape,
            bottomStart = bottomShape
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = scheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onPress)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(tone.container),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconForName(place.icon),
                        contentDescription = null,
                        tint = tone.content
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MoviPill(
                        text = place.name,
                        variant = PillVariant.TONAL,
                        textStyle = TitleMediumRounded
                    )
                    Text(
                        text = place.address,
                        style = MaterialTheme.typography.bodySmall.withRond0(),
                        color = scheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.History,
                            contentDescription = null,
                            tint = scheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = place.time,
                            style = MaterialTheme.typography.labelSmall.withRond0(),
                            color = scheme.onSurfaceVariant
                        )
                    }
                }
            }

            IconButton(onClick = onToggleSaved) {
                Icon(
                    imageVector = if (isSaved) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    contentDescription = if (isSaved) {
                        "Quitar ${place.name}"
                    } else {
                        "Guardar ${place.name}"
                    },
                    tint = if (isSaved) scheme.primary else scheme.onSurfaceVariant
                )
            }
        }
    }
}
