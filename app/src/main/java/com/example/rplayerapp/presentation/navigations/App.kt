package com.example.rplayerapp.presentation.navigations

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.rplayerapp.presentation.screens.PermissionHomeScreen
import com.example.rplayerapp.presentation.screens.PlayerScreenUI
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun App() {
        val navController = rememberNavController()
    NavHost(navController, startDestination = DestinationScreen.PermissionHomeScreen) {
        composable<DestinationScreen.PermissionHomeScreen> {
            PermissionHomeScreen(navController)
        }
        composable<DestinationScreen.PlayerScreen> { it: NavBackStackEntry ->
            val playerScreen = it.toRoute<DestinationScreen.PlayerScreen>()
            PlayerScreenUI(playerScreen,navController)
        }
    }
}

@Serializable
sealed class DestinationScreen {
    @Serializable
    data object PermissionHomeScreen : DestinationScreen()
    @Serializable
    data class PlayerScreen(val uri: String,val isImage : Boolean=false) : DestinationScreen()
}