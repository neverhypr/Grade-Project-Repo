package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.EvaluatedTransportRoute
import io.github.neverhypr.routy.model.NotificationItem
import io.github.neverhypr.routy.model.ThemeMode
import io.github.neverhypr.routy.model.Transport
import io.github.neverhypr.routy.ui.theme.FullShape
import io.github.neverhypr.routy.ui.theme.LabelLargeRounded

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoviSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SheetHeader(
    title: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    eyebrow: String? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (eyebrow != null) {
                MoviPill(text = eyebrow, variant = PillVariant.TONAL)
            }
            MoviHeading(text = title, level = 2, pill = false)
        }
        FilledTonalIconButton(onClick = onClose) {
            Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = "Cerrar panel"
            )
        }
    }
}

@Composable
fun PrimaryActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailingIcon: ImageVector? = Icons.AutoMirrored.Rounded.ArrowForward
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth(),
        shape = FullShape
    ) {
        Text(
            text = text,
            style = LabelLargeRounded
        )
        if (trailingIcon != null) {
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
fun RouteSheetContent(
    transport: Transport,
    evaluated: EvaluatedTransportRoute,
    origin: String,
    destination: String,
    departure: String,
    onDepartureSelected: (String) -> Unit,
    onChoose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        RouteHero(
            transport = transport,
            evaluated = evaluated
        )
        RouteStops(
            origin = origin,
            destination = destination.ifBlank { evaluatedDestinationName(transport) },
            available = evaluated.available
        )
        RouteStats(
            transport = transport,
            evaluated = evaluated
        )
        DepartureOptions(
            selected = departure,
            onSelected = onDepartureSelected
        )
        PrimaryActionButton(
            text = if (evaluated.available) "Elegir esta ruta" else "Ruta no disponible",
            onClick = onChoose,
            enabled = evaluated.available,
            trailingIcon = if (evaluated.available) {
                Icons.AutoMirrored.Rounded.ArrowForward
            } else {
                Icons.Rounded.Block
            }
        )
        DemoNote(
            text = "Simulación interactiva. No se realizan reservas ni cobros.",
            centered = true
        )
    }
}

private fun evaluatedDestinationName(transport: Transport): String {
    return io.github.neverhypr.routy.model.RouteEvaluation.getTransportDestination(transport)
}

@Composable
fun SettingsSheetContent(
    name: String,
    firstName: String,
    themeMode: ThemeMode,
    alerts: Boolean,
    onNameChange: (String) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAlertsChange: (Boolean) -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SettingsFields(
            name = name,
            firstName = firstName,
            themeMode = themeMode,
            alerts = alerts,
            onNameChange = onNameChange,
            onThemeModeChange = onThemeModeChange,
            onAlertsChange = onAlertsChange
        )
        KitCredit()
        DemoNote(text = "Los ajustes se guardan en este dispositivo.")
        PrimaryActionButton(
            text = "Hecho",
            onClick = onDone,
            trailingIcon = Icons.Rounded.Check
        )
    }
}

@Composable
fun NotificationsSheetContent(
    notifications: List<NotificationItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        notifications.forEach { notification ->
            NotificationCard(notification = notification)
        }
    }
}
