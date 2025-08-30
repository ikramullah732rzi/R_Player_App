package com.example.rplayerapp.data

sealed class AppState<out T>(data:T?=null) {
    data object Loading:AppState<Nothing>()
    data class Success<out T>(val dataValues:T):AppState<T>(data =dataValues)
    data class Error<T>(val message :String?=null):AppState<T>()

}