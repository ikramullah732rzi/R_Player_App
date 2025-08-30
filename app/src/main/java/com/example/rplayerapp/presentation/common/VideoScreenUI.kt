package com.example.rplayerapp.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.decode.VideoFrameDecoder
import coil.request.ImageRequest
import coil.request.videoFrameMillis
import com.example.rplayerapp.data.models.VideoModel
import com.example.rplayerapp.presentation.mediaViewModel.MediaViewModel
import com.example.rplayerapp.presentation.navigations.DestinationScreen

@Composable
fun VideoScreenUi(mediaViewModel: MediaViewModel,navController: NavController) {
    LaunchedEffect(Unit) {
        mediaViewModel.getAllVideoList()
    }
    val state = mediaViewModel.videoScreenState.collectAsStateWithLifecycle().value
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            LazyVerticalGrid(GridCells.Fixed(4), verticalArrangement = Arrangement.Top, modifier = Modifier.fillMaxSize()) {
                items(state.success) {
                    SampleVideo(it,navController)
                }
            }
        }
    }
}

@Composable
fun SampleVideo(videoModel: VideoModel,navController: NavController) {
    val context = LocalContext.current
    val model = ImageRequest.Builder(context)
        .data(videoModel.uri)
        .videoFrameMillis(10000)
        .decoderFactory { result, options, _ ->
            VideoFrameDecoder(
                result.source,
                options
            )
        }
        .build()
    Card(
        contentColor = Color.Green, modifier = Modifier
            .size(100.dp)
            .padding(10.dp)
            .clip(
                RoundedCornerShape(12.dp)
            ).clickable {
                navController.navigate(DestinationScreen.PlayerScreen(
                    uri = videoModel.uri.toString()
                ))
            }
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AsyncImage(
                modifier = Modifier.fillMaxSize(),
                model = model,
                contentDescription = "video thumbnail",
                contentScale = ContentScale.Crop
            )

            Card(backgroundColor = Color.White,modifier = Modifier.size(30.dp).clip(RoundedCornerShape(50.dp))) {
                Icon(Icons.Filled.PlayArrow, "")
            }
        }

    }
}