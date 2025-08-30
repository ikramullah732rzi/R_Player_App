package com.example.rplayerapp.data.models

import android.net.Uri

data class VideoModel(
    val id :Long?,
    val duration :Long?,
    val name :String?,
    val uri : Uri?,
    val size :Long?,
)

data class AudioModel(
    val id :Long?,
    val duration :Long?,
    val name :String?,
    val uri : Uri?,
    val size :Long?,
)

data class PhotoModel(
    val id :Long?,
    val name :String?,
    val uri : Uri?,
    val size :Long?,
)