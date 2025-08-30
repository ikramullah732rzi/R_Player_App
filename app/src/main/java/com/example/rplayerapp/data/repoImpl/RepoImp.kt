package com.example.rplayerapp.data.repoImpl

import android.content.ContentResolver
import android.content.ContentUris
import android.provider.MediaStore
import com.example.rplayerapp.data.AppState
import com.example.rplayerapp.data.models.AudioModel
import com.example.rplayerapp.data.models.PhotoModel
import com.example.rplayerapp.data.models.VideoModel
import com.example.rplayerapp.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RepoImp @Inject constructor(private val contentResolver: ContentResolver): Repo {

    override suspend fun getAllVideosList(): Flow<AppState<List<VideoModel>>> {
                val videoList = mutableListOf<VideoModel>()

                val projection = arrayOf(
                    MediaStore.Video.Media._ID,
                    MediaStore.Video.Media.DISPLAY_NAME,
                    MediaStore.Video.Media.DURATION,
                    MediaStore.Video.Media.SIZE
                )

                val sortOrder = "${MediaStore.Video.Media.DATE_ADDED} DESC"

                val query = contentResolver.query(
                    MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                    projection,
                    null, // selection
                    null, // selectionArgs
                    sortOrder
                )

                query?.use { cursor ->
                    val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID)
                    val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME)
                    val durationColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION)
                    val sizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE)

                    while (cursor.moveToNext()) {
                        val id = cursor.getLong(idColumn)
                        val name = cursor.getString(nameColumn)
                        val duration = cursor.getLong(durationColumn)
                        val size = cursor.getLong(sizeColumn)

                        val contentUri = ContentUris.withAppendedId(
                            MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id
                        )

                        videoList.add(
                            VideoModel(
                                id = id,
                                name = name,
                                duration = duration,
                                size = size,
                                uri = contentUri
                            )
                        )
                    }
                }

        return flow {
            emit(AppState.Loading)
            emit(AppState.Success(videoList))
        }
    }

    override suspend fun getAllAudioList(): Flow<AppState<List<AudioModel>>> {
        val audioList = mutableListOf<AudioModel>()

        val projection = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.DISPLAY_NAME,
            MediaStore.Audio.Media.DURATION,
            MediaStore.Audio.Media.DATA,
            MediaStore.Audio.Media.SIZE
        )

        val sortOrder = "${MediaStore.Audio.Media.DATE_ADDED} DESC"

        val query = contentResolver.query(
            MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
            projection,
            null, // selection
            null, // selectionArgs
            sortOrder
        )

        query?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DISPLAY_NAME)
            val durationColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)
            val sizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.SIZE)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val name = cursor.getString(nameColumn)
                val duration = cursor.getLong(durationColumn)
                val size = cursor.getLong(sizeColumn)

                val contentUri = ContentUris.withAppendedId(
                    MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id
                )

                audioList.add(
                    AudioModel(
                        id = id,
                        name = name,
                        duration = duration,
                        size = size,
                        uri = contentUri
                    )
                )
            }
        }

        return flow {
            emit(AppState.Loading)
            emit(AppState.Success(audioList))
        }
    }

    override suspend fun getAllPhotoList(): Flow<AppState<List<PhotoModel>>> {
        val imagesList = mutableListOf<PhotoModel>()

        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DISPLAY_NAME,
            MediaStore.Images.Media.DURATION,
            MediaStore.Images.Media.SIZE
        )

        val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"

        val query = contentResolver.query(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            projection,
            null, // selection
            null, // selectionArgs
            sortOrder
        )

        query?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME)
            val sizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.SIZE)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val name = cursor.getString(nameColumn)
                val size = cursor.getLong(sizeColumn)

                val contentUri = ContentUris.withAppendedId(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id
                )

                imagesList.add(
                    PhotoModel(
                        id = id,
                        name = name,
                        size = size,
                        uri = contentUri
                    )
                )
            }
        }

        return flow {
            emit(AppState.Loading)
            emit(AppState.Success(imagesList))
        }
    }
}