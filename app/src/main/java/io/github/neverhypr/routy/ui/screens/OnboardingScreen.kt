package io.github.neverhypr.routy.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.neverhypr.routy.ui.components.InitialSetupScreen
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

@Composable
fun OnboardingScreen(
    viewModel: AppViewModel,
    onComplete: () -> Unit = { viewModel.completeSetup() },
    modifier: Modifier = Modifier
) {
    InitialSetupScreen(
        name = viewModel.name,
        firstName = viewModel.firstName,
        themeMode = viewModel.themeMode,
        alerts = viewModel.alerts,
        onNameChange = { viewModel.name = it },
        onThemeModeChange = { viewModel.themeMode = it },
        onAlertsChange = { viewModel.alerts = it },
        onComplete = onComplete,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    UTComposeTheme {
        OnboardingScreen(viewModel = previewAppViewModel())
    }
}
