package org.example.project.ui.screens.post

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import globalintelligence.composeapp.generated.resources.Res
import globalintelligence.composeapp.generated.resources.compose_multiplatform
import org.example.project.GlobalDestination
import org.example.project.Greeting
import org.example.project.WindowSizeClass
import org.example.project.ui.BottomNavigation
import org.example.project.ui.NavigationRailLarge
import org.example.project.ui.rememberWindowSizeClass
import org.jetbrains.compose.resources.painterResource


@Composable
fun PostScreen(
    allTabs: List<GlobalDestination>,
    onTabSelected: (GlobalDestination) -> Unit,
    currentTab: GlobalDestination
) {


    val windowSize = rememberWindowSizeClass()
    val drawerState = rememberDrawerState(DrawerValue.Closed)


    when (windowSize) {
        WindowSizeClass.Compact -> {
            Scaffold(
                bottomBar = {
                    BottomNavigation(
                        allTabs = allTabs,
                        onTabSelected = onTabSelected,
                        currentTab = currentTab
                    )
                }
            ) { paddingValues ->
                Column {
                    Text("Hello")
                }
            }
        }
        else -> {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavigationRailLarge(
                    allTabs = allTabs,
                    onTabSelected = onTabSelected,
                    currentTab = currentTab
                )
                Column(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .safeContentPadding()
                        .fillMaxSize(),
                ) {
                     Text(
                         text = "Hello"
                     )
                }
            }
        }
    }
}