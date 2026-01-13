package com.example.musicsaavn.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.musicsaavn.ui.screens.ArtistScreen
import com.example.musicsaavn.ui.screens.HomeScreen

@Composable
fun MusicAppNavGraph() {
    val navController = rememberNavController()

    Box{
        NavHost (navController, startDestination = "home") {
            composable("home") {
                HomeScreen(navController)
            }
            composable("artist") {
                ArtistScreen(navController)
            }
        }
    }
}
