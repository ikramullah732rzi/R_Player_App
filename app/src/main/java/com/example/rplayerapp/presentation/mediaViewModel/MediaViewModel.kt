package com.example.rplayerapp.presentation.mediaViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.AudioModel
import com.example.rplayerapp.data.models.PhotoModel
import com.example.rplayerapp.data.models.VideoModel
import com.example.rplayerapp.domain.userCases.AudioUseCase
import com.example.rplayerapp.domain.userCases.PhotosUseCase
import com.example.rplayerapp.domain.userCases.VideoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MediaViewModel @Inject constructor(
    private val videoUseCase: VideoUseCase,
    private val audioUseCase: AudioUseCase,
    private val photosUseCase: PhotosUseCase
) : ViewModel() {
    val showUI = MutableStateFlow(false)
    private val _videoScreenState = MutableStateFlow(VideoScreenState())
    val videoScreenState = _videoScreenState.asStateFlow()

    private val _photoScreenState = MutableStateFlow(PhotoScreenState())
    val photoScreenState = _photoScreenState.asStateFlow()

    private val _audioScreenState = MutableStateFlow(AudioScreenState())
    val audioScreenState = _audioScreenState.asStateFlow()


    fun getAllVideoList() {
        viewModelScope.launch {
            videoUseCase.getAllVideosList().collectLatest {
                when (it) {
                    is AppState.Error -> {
                        _videoScreenState.value = _videoScreenState.value.copy(error = it.message)
                    }
                    AppState.Loading -> {
                        _videoScreenState.value = _videoScreenState.value.copy(isLoading = true)
                    }
                    is AppState.Success-> {
                        _videoScreenState.value = _videoScreenState.value.copy(isLoading = false, success =it.dataValues)
                    }
                }
            }
        }
    }
    fun getAllPhotosList() {
        viewModelScope.launch {
            photosUseCase.getAllPhotos().collectLatest {
                when (it) {
                    is AppState.Error -> {
                        _photoScreenState.value = _photoScreenState.value.copy(error = it.message)
                    }
                    AppState.Loading -> {
                        _photoScreenState.value = _photoScreenState.value.copy(isLoading = true)
                    }
                    is AppState.Success-> {
                        _photoScreenState.value = _photoScreenState.value.copy(isLoading = false, success =it.dataValues)
                    }
                }
            }
        }
    }
    fun getAllAudioList() {
        viewModelScope.launch {
            audioUseCase.getAllAudios().collectLatest {
                when (it) {
                    is AppState.Error -> {
                        _audioScreenState.value = _audioScreenState.value.copy(error = it.message)
                    }
                    AppState.Loading -> {
                        _audioScreenState.value = _audioScreenState.value.copy(isLoading = true)
                    }
                    is AppState.Success-> {
                        _audioScreenState.value = _audioScreenState.value.copy(isLoading = false, success =it.dataValues)
                    }
                }
            }
        }
    }

}


data class VideoScreenState(
    val isLoading: Boolean = false,
    val success: List<VideoModel> = emptyList(),
    val error: String? = null
)

data class AudioScreenState(
    val isLoading: Boolean = false,
    val success: List<AudioModel> = emptyList(),
    val error: String? = null
)

data class PhotoScreenState(
    val isLoading: Boolean = false,
    val success: List<PhotoModel> = emptyList(),
    val error: String? = null
)