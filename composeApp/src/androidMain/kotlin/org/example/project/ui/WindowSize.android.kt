package org.example.project.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import org.example.project.WindowSizeClass
import org.example.project.calculateWindowSizeClass

@Composable
actual fun rememberWindowSizeClass(): WindowSizeClass {
    val configuration = LocalConfiguration.current
    val widthDp = configuration.screenWidthDp.dp.value
    return calculateWindowSizeClass(widthDp)
}