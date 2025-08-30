package com.example.rplayerapp.presentation.common

import androidx.compose.foundation.background
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.example.rplayerapp.ui.theme.ColorEnd
import com.example.rplayerapp.ui.theme.ColorStart


fun Modifier.horizontalBackGround():Modifier
{ return this
    .background(brush = Brush.horizontalGradient(
       colors =  listOf(
            ColorStart,
            ColorEnd
        )
    ))
}



