package com.example.musicapp.ui.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicapp.data.MusicRepository
import com.example.musicapp.data.model.AlbumDetail
import com.example.musicapp.ui.state.UiState
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repo: MusicRepository = MusicRepository()
) : ViewModel() {

    var state by mutableStateOf<UiState<AlbumDetail>>(UiState.Loading)
        private set

    fun load(id: String) {
        state = UiState.Loading
        viewModelScope.launch {
            runCatching { repo.fetchAlbum(id) }
                .onSuccess { detail -> state = UiState.Success(detail) }
                .onFailure { e -> state = UiState.Error(e.message ?: "Error al cargar detalle") }
        }
    }
}
