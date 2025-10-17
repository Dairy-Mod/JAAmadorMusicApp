package com.example.musicapp.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicapp.data.MusicRepository
import com.example.musicapp.data.model.AlbumSummary
import com.example.musicapp.ui.state.UiState
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repo: MusicRepository = MusicRepository()
) : ViewModel() {


    var state by mutableStateOf<UiState<List<AlbumSummary>>>(UiState.Loading)
        private set

    fun load() {
        state = UiState.Loading
        viewModelScope.launch {
            runCatching { repo.fetchAlbums() }
                .onSuccess { state = UiState.Success(it) }
                .onFailure { state = UiState.Error(it.message ?: "Error al cargar álbumes") }
        }
    }
}
