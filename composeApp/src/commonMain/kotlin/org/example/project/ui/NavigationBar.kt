package org.example.project.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DismissibleDrawerSheet
import androidx.compose.material3.DismissibleNavigationDrawer
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailDefaults
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemColors
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.example.project.GlobalDestination
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource




@Composable
fun NavigationRailLarge(
    allTabs: List<GlobalDestination>,
    onTabSelected: (GlobalDestination) -> Unit,
    currentTab: GlobalDestination
) {
    NavigationRail {
        Column(
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.height(20.dp))
            Text(
                text = currentTab.route,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start=10.dp)
            )
            Spacer(Modifier.height(10.dp))
            allTabs.forEach { tab ->
                NavigationRailItem(
                    selected = currentTab == tab,
                    onClick = { onTabSelected(tab) },
                    modifier = Modifier.verticalScroll(rememberScrollState())
                        .align(Alignment.CenterHorizontally)
                        .padding(10.dp),
                    icon = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(tab.icon),
                                contentDescription = tab.route,
                                modifier = Modifier
                                    .size(30.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = tab.route,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(Modifier.height(20.dp))
                    }

                )
            }
        }
    }
}

@Composable()
fun BottomNavigation(
    allTabs: List<GlobalDestination>,
    onTabSelected: (GlobalDestination) -> Unit,
    currentTab: GlobalDestination
) {
    NavigationBar {
        allTabs.forEach { tab ->
            NavigationBarItem(
                selected = currentTab == tab,
                onClick = { onTabSelected(tab) },
                icon = {
                    Icon (
                        painter = painterResource(tab.icon),
                        contentDescription = tab.route,
                        modifier = Modifier
                            .size(40.dp)
                    )
                },
                label = {
                    if (currentTab == tab) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tab.route,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    }
}


