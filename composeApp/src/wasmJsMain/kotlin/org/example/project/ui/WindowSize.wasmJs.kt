package org.example.project.ui

import androidx.compose.runtime.Composable
import kotlinx.browser.window
import org.example.project.WindowSizeClass
import org.example.project.calculateWindowSizeClass

@Composable
actual fun rememberWindowSizeClass(): WindowSizeClass {
    val width = window.innerWidth.toFloat()
    val density = window.devicePixelRatio.toFloat()
    val widthDp = width / density
    return calculateWindowSizeClass(widthDp)
}