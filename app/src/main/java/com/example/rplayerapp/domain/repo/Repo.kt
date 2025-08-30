package com.example.rplayerapp.domain.repo

import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.AudioModel
import com.example.rplayerapp.data.models.PhotoModel
import com.example.rplayerapp.data.models.VideoModel
import kotlinx.coroutines.flow.Flow

interface Repo {
    suspend fun getAllVideosList():Flow<AppState<List<VideoModel>>>
    suspend fun getAllAudioList():Flow<AppState<List<AudioModel>>>
    suspend fun getAllPhotoList():Flow<AppState<List<PhotoModel>>>
}