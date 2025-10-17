package com.example.musicapp.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.musicapp.ui.state.UiState

@Composable
fun DetailScreen(
    albumId: String,
    vm: DetailViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onBack: () -> Unit
) {
    LaunchedEffect(albumId) { if (albumId.isNotBlank()) vm.load(albumId) }
    val state = vm.state

    Scaffold(
        containerColor = Color(0xFFF5F1FF),
        topBar = { },

        bottomBar = {
            if (state is UiState.Success) {
                val album = state.data
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .clip(RoundedCornerShape(25.dp))
                        .background(Color(0xFF7D1717))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Imagen mini mini del álbum
                        AsyncImage(
                            model = album.imageUrl,
                            contentDescription = album.title,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        Spacer(Modifier.width(12.dp))

                        // Texto de título y artista
                        Column(Modifier.weight(1f)) {
                            Text(
                                album.title,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                album.artist,
                                color = Color(0xFFD0C3FF),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        // Botón circular de Play
                        FilledIconButton(
                            onClick = { /* play */ },
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color.White,
                                contentColor = Color(0xFF3B177D)
                            )
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = "Play")
                        }
                    }
                }
            }
        }
    ) { padding ->
        when (state) {
            UiState.Loading -> Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            is UiState.Error -> Column(
                Modifier.fillMaxSize().padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Error: ${state.message}")
                Spacer(Modifier.height(8.dp))
                Button(onClick = { vm.load(albumId) }) { Text("Reintentar") }
            }

            is UiState.Success -> DetailContent(Modifier.padding(padding), state, onBack)
        }
    }

}

@Composable
private fun DetailContent(
    modifier: Modifier,
    state: UiState.Success<com.example.musicapp.data.model.AlbumDetail>,
    onBack: () -> Unit
) {
    val album = state.data
    val tracks = album.tracks ?: List(10) { i -> "Track ${i + 1}" }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F1FF)),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        //imagen grande + íconos dentro
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFFF4D4D), Color(0xFFFF8888))
                        )
                    )
            ) {
                AsyncImage(
                    model = album.imageUrl,
                    contentDescription = album.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(22.dp))
                )

                // Degradado oscuro inferior
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xAA000000))
                            )
                        )
                )

                //ÍCONOS arriba de la imagen
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0xFFFF4D4D), CircleShape)
                    ) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    IconButton(
                        onClick = {  },
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0xFFFF4D4D), CircleShape)
                    ) {
                        Icon(
                            Icons.Filled.FavoriteBorder,
                            contentDescription = "Like",
                            tint = Color.White
                        )
                    }
                }

                //Texto y botones dentro
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {
                    Text(
                        album.title,
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                    Text(album.artist, color = Color(0xFFFCEFFF))
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilledIconButton(
                            onClick = { /* shuffle */ },
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color(0xFFFF8888),
                                contentColor = Color.White
                            )
                        ) {
                            Icon(Icons.Filled.Shuffle, contentDescription = "Shuffle")
                        }
                        FilledIconButton(
                            onClick = { /* play */ },
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color(0xFFFF4D4D),
                                contentColor = Color.White
                            )
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = "Play")
                        }
                    }
                }
            }
        }

        //Album
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("About this album", fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(6.dp))
                    Text(album.description ?: "Sin descripción", color = Color(0xFF555555))
                }
            }
        }

        // artista
        item {
            AssistChip(
                onClick = {  },
                label = { Text("Artist: ${album.artist}") }
            )
        }

        if (tracks.isNotEmpty()) {

            // Encabezado de la sección (aparece justo debajo del chip "Artist")
            item {
                Text(
                    text = "Tracks",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = Color(0xFF1F1F1F),
                    modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                )
            }

            // Lista de canciones
            items(tracks, key = { it }) { track ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = album.imageUrl,
                            contentDescription = null,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(track, fontWeight = FontWeight.Medium)
                            Text(
                                album.artist,
                                color = Color(0xFF777777),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        IconButton(onClick = { }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = null)
                        }
                    }
                }
            }
        }


        item { Spacer(Modifier.height(80.dp)) }
    }
}