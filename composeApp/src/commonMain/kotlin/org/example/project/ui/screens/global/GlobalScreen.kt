package org.example.project.ui.screens.global

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.viewModelFactory
import globalintelligence.composeapp.generated.resources.Res
import globalintelligence.composeapp.generated.resources.compose_multiplatform

import org.example.project.GlobalDestination
import org.example.project.Greeting
import org.example.project.WindowSizeClass
import org.example.project.data.models.NewsResponse
import org.example.project.ui.BottomNavigation
import org.example.project.ui.NavigationRailLarge
import org.example.project.ui.rememberWindowSizeClass
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource


@Composable
fun HomeScreen(
    allTabs: List<GlobalDestination>,
    onTabSelected: (GlobalDestination) -> Unit,
    currentTab: GlobalDestination,
    globalViewModel: GlobalViewModel = remember {  GlobalViewModel() }
) {
    val windowSize = rememberWindowSizeClass()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    var showContent by remember { mutableStateOf(false) }

    val uiState = globalViewModel.uiState.collectAsStateWithLifecycle()

    val new = uiState.value.articles

    LaunchedEffect(true) {
        globalViewModel.loadNews()
    }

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
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .safeContentPadding(),
                ) {

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        if (uiState.value.isLoading) {
                            CircularProgressIndicator()
                        } else {
                            if (new != null) {
                                News(new)
                            } else {
                                Text(text = uiState.value.error ?: "")
                            }
                        }
                    }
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
                    if (uiState.value.isLoading) {
                        CircularProgressIndicator()
                    } else {
                        if (new != null) {
                            News(new)
                        } else {
                            Text(text = uiState.value.error ?: "")
                        }
                    }
                }
            }

        }
    }

}

@Composable
private fun News(
    news: NewsResponse
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = news.status
        )
        Text(
            text = news.totalResults.toString()
        )

        LazyColumn {
            items(news.articles ) { article ->
                Text(text = article.title ?: "")
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = article.description ?: ""
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = article.url ?: ""
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = article.urlToImage ?: ""
                )
            }
        }
    }
}
