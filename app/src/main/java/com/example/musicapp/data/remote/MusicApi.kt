package com.example.musicapp.data.remote

import com.example.musicapp.data.model.AlbumDetail
import com.example.musicapp.data.model.AlbumSummary
import retrofit2.http.GET
import retrofit2.http.Path

interface MusicApi {
    @GET("api/albums")
    suspend fun getAlbums(): List<AlbumSummary>

    @GET("api/albums/{id}")
    suspend fun getAlbum(@Path("id") id: String): AlbumDetail
}