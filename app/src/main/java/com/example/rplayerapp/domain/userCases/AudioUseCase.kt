package com.example.rplayerapp.domain.userCases

import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.AudioModel
import com.example.rplayerapp.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AudioUseCase @Inject constructor(private val repo: Repo){
    suspend fun getAllAudios():Flow<AppState<List<AudioModel>>>{
        return repo.getAllAudioList()
    }
}