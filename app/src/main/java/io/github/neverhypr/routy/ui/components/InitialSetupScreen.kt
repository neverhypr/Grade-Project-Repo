package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import io.github.neverhypr.routy.model.ThemeMode
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.ui.theme.DisplaySmallRounded

@Composable
fun InitialSetupScreen(
    name: String,
    firstName: String,
    themeMode: ThemeMode,
    alerts: Boolean,
    onNameChange: (String) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAlertsChange: (Boolean) -> Unit,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme

    Surface(
        modifier = modifier.fillMaxSize(),
        color = scheme.surface,
        contentColor = scheme.onSurface
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Brand()
                CityLabel()
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    MoviPill(
                        text = "CONFIGURACIÓN INICIAL",
                        variant = PillVariant.ACCENT
                    )
                    Text(
                        text = buildAnnotatedString {
                            append("Prepara tu espacio")
                            withStyle(SpanStyle(color = scheme.primary)) {
                                append(".")
                            }
                        },
                        style = DisplaySmallRounded
                    )
                    SupportingText(
                        text = "Ajusta tu nombre, apariencia y notificaciones antes de empezar."
                    )
                }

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

                PrimaryActionButton(
                    text = "Guardar y comenzar",
                    onClick = onComplete
                )

                Text(
                    text = appConfig.appName,
                    style = MaterialTheme.typography.labelSmall,
                    color = scheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
