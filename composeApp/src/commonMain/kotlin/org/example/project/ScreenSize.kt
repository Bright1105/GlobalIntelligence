package org.example.project



enum class WindowSizeClass {
    Compact,
    Expanded
}


fun calculateWindowSizeClass(width: Float): WindowSizeClass = when {
    width < 600f -> WindowSizeClass.Compact
    else -> WindowSizeClass.Expanded
}


