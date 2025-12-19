package org.example.project

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.example.project.ui.screens.global.HomeScreen
import org.example.project.ui.screens.post.PostScreen
import org.example.project.ui.screens.saved.SavedScreen
import org.example.project.ui.screens.settings.SettingsScreen


@Composable
internal fun GlobalNavigationGraph(
    navController: NavHostController,
    currentRoute: String,
    currentScreen: GlobalDestination,
    onTabSelected: (GlobalDestination) -> Unit,
    allTabScreens: List<GlobalDestination>
) {
    NavHost(
        navController = navController,
        startDestination = Global.route
    ) {
        composable(Global.route) {
            HomeScreen(
                allTabs = allTabScreens,
                onTabSelected = onTabSelected,
                currentTab = currentScreen
            )
        }

        composable(Post.route) {
            PostScreen(
                allTabs = allTabScreens,
                onTabSelected = onTabSelected,
                currentTab = currentScreen
            )
        }

        composable(Saved.route) {
            SavedScreen(
                allTabs = allTabScreens,
                onTabSelected = onTabSelected,
                currentTab = currentScreen
            )
        }

        composable(Settings.route) {
            SettingsScreen(
                allTabs = allTabScreens,
                onTabSelected = onTabSelected,
                currentTab = currentScreen
            )
        }
    }
}