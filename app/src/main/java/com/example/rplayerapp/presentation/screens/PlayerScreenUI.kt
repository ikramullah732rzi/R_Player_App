package com.example.rplayerapp.presentation.screens

import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.common.util.Util
import androidx.media3.datasource.DefaultDataSourceFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.ProgressiveMediaSource
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.rplayerapp.presentation.common.horizontalBackGround
import com.example.rplayerapp.presentation.navigations.DestinationScreen

@OptIn(UnstableApi::class)
@Composable
fun PlayerScreenUI(playerScreen: DestinationScreen.PlayerScreen, navController: NavController) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {

            TopAppBar(
                backgroundColor = Color.Transparent,
                modifier = Modifier.horizontalBackGround(),
                elevation = 0.dp,
                title = {
                    Text(
                        "Detail Screen", color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                },

                navigationIcon = {
                    Icon(Icons.Filled.KeyboardArrowLeft, "Back Icon", tint = Color.White, modifier = Modifier.clickable {
                        navController.navigate(
                            DestinationScreen.PermissionHomeScreen
                        ) {

                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    })
                }
            )
        }
    ) { innerPadding ->
        Column(
            Modifier.fillMaxSize()
                .background(Color.Black),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,

        )
        {

            if (playerScreen.isImage) {
                AsyncImage(model = playerScreen.uri, "")
            } else {
                // Fetching the Local Context
                val mContext = LocalContext.current

                // Declaring a string value
                // that stores raw video url
                val mVideoUrl = playerScreen.uri

                // Declaring ExoPlayer
                val mExoPlayer = remember(mContext) {
                    ExoPlayer.Builder(mContext).build().apply {
                        val dataSourceFactory = DefaultDataSourceFactory(
                            mContext,
                            Util.getUserAgent(mContext, mContext.packageName)
                        )
                        val source = ProgressiveMediaSource.Factory(dataSourceFactory)
                            .createMediaSource(MediaItem.fromUri(mVideoUrl))
                        prepare(source)
                    }
                }

                // Implementing ExoPlayer
                AndroidView(factory = { context ->
                    PlayerView(context).apply {
                        player = mExoPlayer
                    }
                })
                DisposableEffect(Unit) {
                    onDispose {
                        mExoPlayer.pause()
                        mExoPlayer.stop()
                    }
                }
            }
        }
    }
}
