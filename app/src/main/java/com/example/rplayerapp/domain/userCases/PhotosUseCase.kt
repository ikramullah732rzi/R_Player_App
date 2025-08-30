package com.example.rplayerapp.domain.userCases

import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.PhotoModel
import com.example.rplayerapp.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PhotosUseCase @Inject constructor(private val repo: Repo) {
    suspend fun getAllPhotos() : Flow<AppState<List<PhotoModel>>>{
        return repo.getAllPhotoList()
    }
}