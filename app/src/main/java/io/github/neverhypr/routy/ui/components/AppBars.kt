package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.Page
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.ui.theme.LabelMediumRounded
import io.github.neverhypr.routy.ui.theme.TitleLargeRounded

@Composable
fun CityLabel(
    modifier: Modifier = Modifier,
    text: String = appConfig.location.shortLabel
) {
    MoviPill(
        text = text,
        modifier = modifier,
        variant = PillVariant.TONAL,
        icon = Icons.Rounded.LocationOn,
        textStyle = LabelMediumRounded,
        trailing = { LiveDot() }
    )
}

@Composable
fun ProfileInitialButton(
    firstName: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier.size(48.dp)
    ) {
        Text(
            text = firstName.take(1).uppercase().ifEmpty { "?" },
            style = TitleLargeRounded
        )
    }
}

@Composable
fun MobileAppBar(
    firstName: String,
    onBrandClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = onBrandClick) {
            Brand()
        }
        Spacer(modifier = Modifier.weight(1f))
        CityLabel()
        ProfileInitialButton(
            firstName = firstName,
            onClick = onProfileClick
        )
    }
}

@Composable
fun GreetingHeader(
    title: String,
    hasAlerts: Boolean,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        MoviHeading(
            text = title,
            level = 1,
            pill = false,
            modifier = Modifier.weight(1f)
        )
        BadgedBox(
            badge = {
                if (hasAlerts) {
                    Badge {
                        Text(text = "Tienes novedades")
                    }
                }
            }
        ) {
            OutlinedIconButton(onClick = onNotificationsClick) {
                Icon(
                    imageVector = Icons.Rounded.Notifications,
                    contentDescription = "Ver notificaciones"
                )
            }
        }
    }
}

private data class DockItem(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun NavigationDock(
    selectedPage: Page,
    settingsSelected: Boolean,
    onPageSelected: (Page) -> Unit,
    onSettingsSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        DockItem("Inicio", Icons.Rounded.Home, Icons.Outlined.Home) to Page.INICIO,
        DockItem("Explorar", Icons.Rounded.Explore, Icons.Outlined.Explore) to Page.EXPLORAR,
        DockItem("Historial", Icons.Rounded.History, Icons.Outlined.History) to Page.HISTORIAL,
        DockItem("Guardados", Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder) to Page.GUARDADOS
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shadowElevation = 3.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                tonalElevation = 0.dp
            ) {
                items.forEach { (item, page) ->
                    val isSelected = !settingsSelected && selectedPage == page
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { onPageSelected(page) },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                style = LabelMediumRounded
                            )
                        }
                    )
                }
                NavigationBarItem(
                    selected = settingsSelected,
                    onClick = onSettingsSelected,
                    icon = {
                        Icon(
                            imageVector = if (settingsSelected) Icons.Rounded.Settings else Icons.Outlined.Settings,
                            contentDescription = "Ajustes"
                        )
                    },
                    label = {
                        Text(
                            text = "Ajustes",
                            style = LabelMediumRounded
                        )
                    }
                )
            }
        }
    }
}
