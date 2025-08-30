package com.example.rplayerapp.data.di

import android.content.ContentResolver
import android.content.Context
import android.media.MediaRecorder.VideoSource
import android.provider.MediaStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
object DataModule {
    @Singleton
    @Provides
    fun provideContext(@ApplicationContext context: Context) : Context{
        return context
    }

    @Singleton
    @Provides
    fun provideContentResolver(@ApplicationContext context: Context) : ContentResolver{
        return context.contentResolver
    }
}