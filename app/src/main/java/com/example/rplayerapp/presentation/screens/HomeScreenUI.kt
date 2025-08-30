package com.example.rplayerapp.presentation.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.rplayerapp.presentation.common.HomeScreenUI
import com.example.rplayerapp.presentation.mediaViewModel.MediaViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PermissionHomeScreen(
    navController: NavController,
    mediaViewModel: MediaViewModel = hiltViewModel()
) {
    val permissionList = arrayOf(
        Manifest.permission.READ_MEDIA_VIDEO,
        Manifest.permission.READ_MEDIA_AUDIO,
        Manifest.permission.READ_MEDIA_IMAGES,
    )
    val permissionState = rememberMultiplePermissionsState(permissions = permissionList.toList())

    val permissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permission ->
            val value = permission.values.all { it }
            if (value) {
                mediaViewModel.showUI.value = true
            } else {
                mediaViewModel.showUI.value = false
            }
        }
    val uiState = mediaViewModel.showUI.collectAsState()
    LaunchedEffect(Unit) {
        mediaViewModel.showUI.value = permissionState.allPermissionsGranted
        if (permissionState.allPermissionsGranted) {
            mediaViewModel.showUI.value = true
        } else {
            permissionLauncher.launch(permissionList)
        }
    }

    if (uiState.value) {
        HomeScreenUI(mediaViewModel, navController = navController)
    } else {
        if (permissionState.revokedPermissions.isNotEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    "Permission Required , Go to Setting Enabled Permissions",
                    textAlign = TextAlign.Center
                )
            }
        }
    }


}