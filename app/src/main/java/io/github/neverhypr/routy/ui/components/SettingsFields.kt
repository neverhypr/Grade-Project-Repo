package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DesktopWindows
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.ThemeMode
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.ui.theme.HeadlineSmallRounded
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded
import io.github.neverhypr.routy.ui.theme.LargeShape
import io.github.neverhypr.routy.ui.theme.TitleSmallRounded
import io.github.neverhypr.routy.ui.theme.withRond0

private fun themeModeIcon(mode: ThemeMode): ImageVector = when (mode) {
    ThemeMode.LIGHT -> Icons.Rounded.LightMode
    ThemeMode.DARK -> Icons.Rounded.DarkMode
    ThemeMode.SYSTEM -> Icons.Rounded.DesktopWindows
}

@Composable
fun ProfileHeader(
    name: String,
    firstName: String,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = LargeShape,
        color = scheme.surfaceContainerHigh,
        contentColor = scheme.onSurface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(scheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = firstName.take(1).uppercase().ifEmpty { "?" },
                    style = HeadlineSmallRounded,
                    color = scheme.onPrimaryContainer
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                MoviPill(
                    text = name.ifBlank { appConfig.profile.namePlaceholder },
                    variant = PillVariant.TONAL,
                    textStyle = LabelLargeRounded,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 13.dp,
                        vertical = 4.dp
                    )
                )
                SupportingText(text = "Un placer acompañarte.")
            }
            MoviBadge(text = "DEMO")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsFields(
    name: String,
    firstName: String,
    themeMode: ThemeMode,
    alerts: Boolean,
    onNameChange: (String) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAlertsChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProfileHeader(
            name = name,
            firstName = firstName
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PillTitle(text = "Nombre")
            OutlinedTextField(
                value = name,
                onValueChange = { value -> onNameChange(value.take(35)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = "Nombre para mostrar") },
                placeholder = { Text(text = appConfig.profile.namePlaceholder) },
                supportingText = {
                    Text(text = "${name.length} / 35 Caracteres")
                },
                singleLine = true,
                shape = LargeShape
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PillTitle(text = "Tema")
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.fillMaxWidth()
            ) {
                ThemeMode.entries.forEachIndexed { index, mode ->
                    SegmentedButton(
                        selected = themeMode == mode,
                        onClick = { onThemeModeChange(mode) },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = ThemeMode.entries.size
                        ),
                        icon = {
                            Icon(
                                imageVector = themeModeIcon(mode),
                                contentDescription = null
                            )
                        },
                        label = {
                            Text(
                                text = mode.label,
                                style = LabelLargeRounded
                            )
                        }
                    )
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = LargeShape,
            color = scheme.surfaceContainerLow,
            contentColor = scheme.onSurface
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Avisos de trayecto",
                        style = TitleSmallRounded,
                        color = scheme.onSurface
                    )
                    Text(
                        text = "Indicador de nuevas notificaciones",
                        style = MaterialTheme.typography.bodySmall.withRond0(),
                        color = scheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = alerts,
                    onCheckedChange = onAlertsChange,
                    thumbContent = if (alerts) {
                        {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    } else {
                        null
                    }
                )
            }
        }
    }
}

@Composable
fun KitCredit(
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.AutoAwesome,
            contentDescription = null,
            tint = scheme.primary
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Material 3 Expressive",
                style = MaterialTheme.typography.titleSmall,
                color = scheme.onSurface
            )
            SupportingText(text = "Componentes M3E · Kyra Labs")
        }
        MoviBadge(text = "1.8")
    }
}

@Composable
fun DemoNote(
    text: String,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    val scheme = MaterialTheme.colorScheme
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = if (centered) Alignment.CenterVertically else Alignment.Top,
        horizontalArrangement = if (centered) {
            Arrangement.Center
        } else {
            Arrangement.spacedBy(8.dp)
        }
    ) {
        if (!centered) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = scheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.withRond0(),
            color = scheme.onSurfaceVariant,
            textAlign = if (centered) TextAlign.Center else TextAlign.Start,
            modifier = if (centered) Modifier.weight(1f) else Modifier.weight(1f)
        )
    }
}
