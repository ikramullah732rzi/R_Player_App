package com.example.rplayerapp.domain.di

import android.content.ContentResolver
import android.content.Context
import com.example.rplayerapp.data.repoImpl.RepoImp
import com.example.rplayerapp.domain.repo.Repo
import com.example.rplayerapp.domain.userCases.AudioUseCase
import com.example.rplayerapp.domain.userCases.PhotosUseCase
import com.example.rplayerapp.domain.userCases.VideoUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton



@InstallIn(SingletonComponent::class)
@Module
object DomainModule {

    @Singleton
    @Provides
    fun provideRepoImpl(contentResolver: ContentResolver) : Repo {
        return RepoImp(contentResolver)
    }
    @Singleton
    @Provides
    fun provideVideoUseCase(repo: Repo) : VideoUseCase {
        return VideoUseCase(repo)
    }

    @Singleton
    @Provides
    fun providePhotosUseCase(repo: Repo) : PhotosUseCase {
        return PhotosUseCase(repo)
    }

    @Singleton
    @Provides
    fun provideAudioUseCase(repo: Repo) : AudioUseCase {
        return AudioUseCase(repo)
    }

}