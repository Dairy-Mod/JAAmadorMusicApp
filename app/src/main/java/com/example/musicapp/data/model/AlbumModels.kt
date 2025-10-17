package com.example.musicapp.data.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class AlbumSummary(
    val id: String,
    val title: String,
    val artist: String,
    val description: String? = null,
    @SerializedName("image") val imageUrl: String? = null
) : Serializable

data class AlbumDetail(
    val id: String,
    val title: String,
    val artist: String,
    val description: String? = null,
    @SerializedName("image") val imageUrl: String? = null,
    // Si el endpoint trae tracks, se mapea aquí; si no, queda vacío
    val tracks: List<String>? = null
) : Serializable

//Argumento con serialzable para la navegación
data class AlbumArg(val id: String) : Serializable