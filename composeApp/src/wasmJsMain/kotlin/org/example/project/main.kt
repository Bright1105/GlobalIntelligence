package org.example.project

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import androidx.navigation.ExperimentalBrowserHistoryApi
import androidx.navigation.bindToBrowserNavigation
import kotlinx.browser.document
import org.example.project.firebase.initFirebase


@OptIn(ExperimentalComposeUiApi::class, ExperimentalBrowserHistoryApi::class)
fun main() {
    initFirebase()
    val body = document.body ?: return
    ComposeViewport(body) {
        App(
            onNavHostReady = { it.bindToBrowserNavigation() }
        )
    }
}
