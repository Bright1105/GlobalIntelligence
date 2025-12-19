package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import globalintelligence.composeapp.generated.resources.Res
import globalintelligence.composeapp.generated.resources.compose_multiplatform
import org.example.project.ui.theme.GlobalIntelligenceTheme


@Composable
@Preview
fun App(
    onNavHostReady: suspend  (NavController) -> Unit = {}
) {
    val navHostController = rememberNavController()
    val currentBackStack by navHostController.currentBackStackEntryFlow.collectAsStateWithLifecycle(initialValue = null)
    val currentDestination = currentBackStack?.destination
    val currentScreen = tabDestination.find { it.route == currentDestination?.route } ?: Global

    LaunchedEffect(navHostController) {
        onNavHostReady(navHostController)
    }

    GlobalIntelligenceTheme {
        GlobalNavigationGraph(
            navController = navHostController,
            currentRoute = currentScreen.route,
            currentScreen = currentScreen,
            onTabSelected = { newTab ->
                navHostController.navigate(newTab.route)
            },
            allTabScreens = tabDestination
        )
    }
}