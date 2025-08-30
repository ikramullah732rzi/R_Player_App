package com.example.rplayerapp.presentation.common

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.BottomAppBar
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Scaffold
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.rplayerapp.R
import com.example.rplayerapp.presentation.mediaViewModel.MediaViewModel
import com.example.rplayerapp.ui.theme.ColorBackGround
import com.example.rplayerapp.ui.theme.ColorCard
import com.example.rplayerapp.ui.theme.ColorStart

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun HomeScreenUI(mediaViewModel: MediaViewModel, navController: NavController) {
    val bottomNavigationItemsList = listOf(
        BottomNavigationItems(
            title = "Videos",
            selectedIcon = R.drawable.filled_video,
            unselectedIcon = R.drawable.outline_video
        ),

        BottomNavigationItems(
            title = "Photos",
            selectedIcon = R.drawable.filled_image,
            unselectedIcon = R.drawable.outline_image
        ),
        BottomNavigationItems(
            title = "Audios",
            selectedIcon = R.drawable.filled_audio,
            unselectedIcon = R.drawable.outline_audio
        )

    )
    val selectedIndex = remember {
        mutableIntStateOf(0)
    }
    Scaffold(
        backgroundColor = ColorBackGround,
        topBar = {
            TopAppBar(
                title = {
                    Text("Mix Player App", color = Color.White, fontWeight = FontWeight.Bold)
                },
                backgroundColor = Color.Transparent,
                modifier = Modifier.horizontalBackGround(),
                elevation = 0.dp
            )
        },
        bottomBar = {
            BottomAppBar(
                backgroundColor = Color.Transparent,
                modifier = Modifier.horizontalBackGround(),
                elevation = 0.dp
            ) {
                bottomNavigationItemsList.forEachIndexed { index, bottomNavigationItems ->
                    BottomNavigationItem(
                        selected = selectedIndex.intValue == index,
                        onClick = {
                            selectedIndex.intValue = index
                        },
                        icon = {
                            if (selectedIndex.intValue == index) {
                                // ✅ Selected
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(ColorCard) // your gradient or solid color
                                        .padding(6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(bottomNavigationItems.selectedIcon),
                                        contentDescription = bottomNavigationItems.title,
                                        colorFilter = ColorFilter.tint(Color.White),
                                        modifier = Modifier.size(32.dp),
                                    )
                                }
                            } else {
                                // ❌ Unselected (just plain icon)
                                Image(
                                    painter = painterResource(bottomNavigationItems.unselectedIcon),
                                    contentDescription = bottomNavigationItems.title,
                                   colorFilter = ColorFilter.tint(Color.White),
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                        }
                    )
                }
            }
        }

    ) {


        when (selectedIndex.intValue) {
            0 -> {
                VideoScreenUi(mediaViewModel, navController = navController)
            }

            1 -> {
                PhotosScreenUi(mediaViewModel, navController = navController)
            }

            2 -> {
                AudiosScreenUi(mediaViewModel, navController = navController)
            }
        }


    }
}


data class BottomNavigationItems(
    val title: String,
    val selectedIcon: Int,
    val unselectedIcon: Int,
)