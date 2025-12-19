package org.example.project

import globalintelligence.composeapp.generated.resources.Res
import globalintelligence.composeapp.generated.resources.compose_multiplatform
import globalintelligence.composeapp.generated.resources.global
import globalintelligence.composeapp.generated.resources.post
import globalintelligence.composeapp.generated.resources.saved
import globalintelligence.composeapp.generated.resources.settings
import org.jetbrains.compose.resources.DrawableResource

interface GlobalDestination {
    val route: String
    val icon: DrawableResource
}

data object Global : GlobalDestination {
    override val route: String = "Global"
    override val icon: DrawableResource = Res.drawable.global
}

data object Post : GlobalDestination {
    override val route: String = "Post"
    override val icon: DrawableResource = Res.drawable.post
}

data object Saved : GlobalDestination {
    override val route: String = "Saved"
    override val icon: DrawableResource = Res.drawable.saved
}

data object Settings : GlobalDestination {
    override val route: String = "Settings"
    override val icon: DrawableResource = Res.drawable.settings
}

val tabDestination = listOf(Global, Post, Saved, Settings)