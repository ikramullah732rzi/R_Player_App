package com.example.rplayerapp.presentation.common

import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.rplayerapp.data.models.PhotoModel
import com.example.rplayerapp.presentation.mediaViewModel.MediaViewModel
import com.example.rplayerapp.presentation.navigations.DestinationScreen


@Composable
fun PhotosScreenUi(mediaViewModel: MediaViewModel, navController: NavController) {
    LaunchedEffect(Unit) {
        mediaViewModel.getAllPhotosList()
    }
    val state = mediaViewModel.photoScreenState.collectAsStateWithLifecycle().value
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            LazyVerticalGrid(GridCells.Fixed(4)) {
                items(state.success) {
                    SamplePhoto(it, navController)
                }
            }
        }
    }
}

@Composable
fun SamplePhoto(photoModel: PhotoModel, navController: NavController) {
    Card(
        contentColor = Color.Green, modifier = Modifier
            .size(100.dp)
            .padding(5.dp)
            .clip(
                RoundedCornerShape(12.dp)

            ).clickable {
                navController.navigate(
                    DestinationScreen.PlayerScreen(
                    uri = photoModel.uri.toString(),
                        isImage = true
                ))
            }
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AsyncImage(
                modifier = Modifier.fillMaxSize(),
                model = photoModel.uri,
                contentDescription = "video thumbnail",
                contentScale = ContentScale.Crop
            )
        }
    }
}