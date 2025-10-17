package com.example.musicapp.data

import com.example.musicapp.data.model.AlbumDetail
import com.example.musicapp.data.model.AlbumSummary
import com.example.musicapp.data.remote.NetworkModule

//Obtiene los datos reales del servidor con retrofit y
// los manda a los códigos con presentación de visuales y eso
class MusicRepository {
    private val api = NetworkModule.api
    suspend fun fetchAlbums(): List<AlbumSummary> = api.getAlbums()
    suspend fun fetchAlbum(id: String): AlbumDetail = api.getAlbum(id)
}