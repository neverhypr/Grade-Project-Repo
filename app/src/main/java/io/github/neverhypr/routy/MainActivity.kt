package io.github.neverhypr.routy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.github.neverhypr.routy.data.SettingsRepository
import io.github.neverhypr.routy.model.AppSheet
import io.github.neverhypr.routy.model.Page
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.model.notifications
import io.github.neverhypr.routy.ui.components.MobileAppBar
import io.github.neverhypr.routy.ui.components.MoviSheet
import io.github.neverhypr.routy.ui.components.NavigationDock
import io.github.neverhypr.routy.ui.components.NotificationsSheetContent
import io.github.neverhypr.routy.ui.components.RouteSheetContent
import io.github.neverhypr.routy.ui.components.SettingsSheetContent
import io.github.neverhypr.routy.ui.components.SheetHeader
import io.github.neverhypr.routy.ui.screens.AppViewModel
import io.github.neverhypr.routy.ui.screens.ExploreScreen
import io.github.neverhypr.routy.ui.screens.HistoryScreen
import io.github.neverhypr.routy.ui.screens.HomeScreen
import io.github.neverhypr.routy.ui.screens.OnboardingScreen
import io.github.neverhypr.routy.ui.screens.SavedScreen
import io.github.neverhypr.routy.ui.theme.UTComposeTheme

private const val ROUTE_ONBOARDING = "onboarding"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settingsRepository = SettingsRepository(applicationContext)
        setContent {
            val appViewModel: AppViewModel = viewModel(
                factory = AppViewModel.factory(settingsRepository)
            )
            UTComposeTheme(themeMode = appViewModel.themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    UtComposeApp(viewModel = appViewModel)
                }
            }
        }
    }
}

@Composable
fun UtComposeApp(
    viewModel: AppViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route
    val isMainRoute = currentRoute != ROUTE_ONBOARDING

    fun navigateTo(page: Page) {
        navController.navigate(page.route) {
            popUpTo(Page.INICIO.route) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    LaunchedEffect(viewModel.snackbarMessage) {
        val message = viewModel.snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message = message, withDismissAction = true)
        viewModel.clearSnackbarMessage()
    }

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                if (isMainRoute) {
                    MobileAppBar(
                        firstName = viewModel.firstName,
                        onBrandClick = { navigateTo(Page.INICIO) },
                        onProfileClick = { viewModel.openSheet(AppSheet.SETTINGS) }
                    )
                }
            },
            bottomBar = {
                if (isMainRoute) {
                    NavigationDock(
                        selectedPage = pageForRoute(currentRoute),
                        settingsSelected = viewModel.sheet == AppSheet.SETTINGS,
                        onPageSelected = { page -> navigateTo(page) },
                        onSettingsSelected = { viewModel.openSheet(AppSheet.SETTINGS) }
                    )
                }
            },
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = if (viewModel.isConfigured) {
                    Page.INICIO.route
                } else {
                    ROUTE_ONBOARDING
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                composable(ROUTE_ONBOARDING) {
                    OnboardingScreen(
                        viewModel = viewModel,
                        onComplete = {
                            viewModel.completeSetup()
                            navController.navigate(Page.INICIO.route) {
                                popUpTo(ROUTE_ONBOARDING) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    )
                }

                composable(Page.INICIO.route) {
                    HomeScreen(
                        viewModel = viewModel,
                        onGoHome = { navigateTo(Page.INICIO) },
                        onGoHistory = { navigateTo(Page.HISTORIAL) }
                    )
                }

                composable(Page.EXPLORAR.route) {
                    ExploreScreen(viewModel = viewModel)
                }

                composable(Page.HISTORIAL.route) {
                    HistoryScreen(
                        viewModel = viewModel,
                        onGoHome = { navigateTo(Page.INICIO) }
                    )
                }

                composable(Page.GUARDADOS.route) {
                    SavedScreen(
                        viewModel = viewModel,
                        onGoHome = { navigateTo(Page.INICIO) },
                        onGoHistory = { navigateTo(Page.HISTORIAL) }
                    )
                }
            }
        }

        AppSheets(
            viewModel = viewModel,
            onRouteChosen = { navigateTo(Page.INICIO) }
        )
    }
}

private fun pageForRoute(route: String?): Page {
    return Page.entries.firstOrNull { page -> page.route == route } ?: Page.INICIO
}

@Composable
private fun AppSheets(
    viewModel: AppViewModel,
    onRouteChosen: () -> Unit
) {
    when (viewModel.sheet) {
        AppSheet.SETTINGS -> {
            MoviSheet(onDismissRequest = { viewModel.dismissSheet() }) {
                SheetHeader(
                    title = AppSheet.SETTINGS.title,
                    onClose = { viewModel.dismissSheet() }
                )
                SettingsSheetContent(
                    name = viewModel.name,
                    firstName = viewModel.firstName,
                    themeMode = viewModel.themeMode,
                    alerts = viewModel.alerts,
                    onNameChange = { viewModel.name = it },
                    onThemeModeChange = { viewModel.themeMode = it },
                    onAlertsChange = { viewModel.alerts = it },
                    onDone = {
                        viewModel.saveSettings()
                        viewModel.dismissSheet()
                        viewModel.notify("Configuración cambiada")
                    }
                )
            }
        }

        AppSheet.ROUTE -> {
            val transport = viewModel.selectedTransport
            val evaluated = transport?.let { viewModel.evaluatedByTransportId[it.id] }
            if (transport != null && evaluated != null) {
                MoviSheet(onDismissRequest = { viewModel.dismissSheet() }) {
                    SheetHeader(
                        title = AppSheet.ROUTE.title,
                        eyebrow = "ELIGE CÓMO LLEGAR",
                        onClose = { viewModel.dismissSheet() }
                    )
                    RouteSheetContent(
                        transport = transport,
                        evaluated = evaluated,
                        origin = viewModel.origin,
                        destination = viewModel.destination,
                        departure = viewModel.departure,
                        onDepartureSelected = { viewModel.departure = it },
                        onChoose = {
                            viewModel.chooseSelectedRoute()
                            onRouteChosen()
                        }
                    )
                }
            }
        }

        AppSheet.NOTIFICATIONS -> {
            MoviSheet(onDismissRequest = { viewModel.dismissSheet() }) {
                SheetHeader(
                    title = AppSheet.NOTIFICATIONS.title,
                    eyebrow = "A TU RITMO",
                    onClose = { viewModel.dismissSheet() }
                )
                NotificationsSheetContent(notifications = notifications)
            }
        }

        null -> Unit
    }
}
