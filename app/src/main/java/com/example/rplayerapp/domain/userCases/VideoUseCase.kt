package com.example.rplayerapp.domain.userCases

import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.VideoModel
import com.example.rplayerapp.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class VideoUseCase @Inject constructor(private val repo: Repo){
    suspend fun getAllVideosList():Flow<AppState<List<VideoModel>>>{
        return repo.getAllVideosList()
    }
}