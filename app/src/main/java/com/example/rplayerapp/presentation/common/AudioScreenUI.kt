package com.example.rplayerapp.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.rplayerapp.R
import com.example.rplayerapp.data.models.AudioModel
import com.example.rplayerapp.presentation.mediaViewModel.MediaViewModel
import com.example.rplayerapp.presentation.navigations.DestinationScreen
import com.example.rplayerapp.ui.theme.ColorCard
import com.example.rplayerapp.ui.theme.ColorStart

@Composable
fun AudiosScreenUi(mediaViewModel: MediaViewModel, navController: NavController) {
    LaunchedEffect(Unit) {
        mediaViewModel.getAllAudioList()
    }
    val state = mediaViewModel.audioScreenState.collectAsStateWithLifecycle().value
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            LazyColumn {
                items(state.success) {
                    SampleAudio(it, navController)
                }
            }
        }
    }
}

@Composable
fun SampleAudio(audioModel: AudioModel, navController: NavController) {

    val duration = formatDuration(audioModel.duration!!)
    val size = formatSize(audioModel.size!!)
    Card(
        backgroundColor = ColorCard,
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clip(
                RoundedCornerShape(12.dp)
            )
            .clickable {
                navController.navigate(
                    DestinationScreen.PlayerScreen(
                        uri = audioModel.uri.toString()
                    )
                )
            }
    ) {
        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.ic_audio), "", colorFilter = ColorFilter.tint(
                    ColorStart
                ), modifier = Modifier
                    .size(56.dp)
                    .padding(top = 5.dp, bottom = 5.dp, start = 5.dp)
            )
            Column(modifier = Modifier.padding(start = 25.dp)) {
                Text(text = audioModel.name.toString(), fontWeight = FontWeight.Bold, color = Color.White)
                Row {
                    Text(text = "$duration - ",color = Color.White)
                    Text(text = size,fontWeight = FontWeight.Bold,color = Color.White)
                }
            }

        }

    }
}

fun formatDuration(durationMs: Long): String {
    val totalSeconds = durationMs / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format("%02d:%02d", minutes, seconds)
}

fun formatSize(sizeBytes: Long): String {
    val kb = sizeBytes / 1024.0
    val mb = kb / 1024.0
    return when {
        mb >= 1 -> String.format("%.2f MB", mb)
        kb >= 1 -> String.format("%.2f KB", kb)
        else -> "$sizeBytes B"
    }
}
