package com.example.musicapp.ui.state

//carga, exito y error
sealed interface UiState<out T> { //out T sirve para que reciba cualquier dato
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}