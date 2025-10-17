package com.example.musicapp.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.musicapp.data.model.AlbumSummary
import com.example.musicapp.ui.state.UiState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material.icons.filled.PlayArrow
import coil3.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import coil3.request.crossfade

@Composable
fun HomeScreen(
    vm: HomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onAlbumClick: (String) -> Unit
) {
    LaunchedEffect(Unit) { vm.load() }
    val state = vm.state

    Scaffold(
        containerColor = Color(0xFFF5F1FF),


        bottomBar = {
            // Lo mostramos solo si hay datos cargados
            if (state is UiState.Success && state.data.isNotEmpty()) {
                val album = state.data.first()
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

                        // Texto: título + artista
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

                        // Botón circular de play
                        FilledIconButton(
                            onClick = {  },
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


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F1FF))
                .padding(padding)
                .statusBarsPadding()
        ) {
            HeaderHome()

            when (state) {
                UiState.Loading -> Loader()
                is UiState.Error -> ErrorBox(state.message) { vm.load() }
                is UiState.Success -> HomeContent(state.data, onAlbumClick)
            }
        }
    }
}

@Composable
private fun HeaderHome() {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp)
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFF4D4D), Color(0xFFFF8888))
                )
            )
            .padding(20.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = Color.White
                )
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar",
                    tint = Color.White
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "¡Buen Día!",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Alberto Amador",
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold)
            )
        }
    }
}


@Composable
private fun HomeContent(
    albums: List<AlbumSummary>,
    onAlbumClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 96.dp)
    ) {
        // ---- Sección: Albums (título + "See more") ----
        item {
            SectionHeader(
                title = "Albums",
                onSeeMore = { /* TODO: navegar a lista completa */ }
            )
        }
        // ---- Carrusel horizontal ----
        item {
            AlbumsCarousel(albums = albums, onAlbumClick = onAlbumClick)
        }

        // ---- Sección: Recently Played ----
        item {
            SectionHeader(
                title = "Recently Played",
                onSeeMore = { /* TODO */ }
            )
        }
        // ---- Lista vertical (cards blancas) ----
        items(
            items = albums,
            key = { it.id }
        ) { album ->
            AlbumRowCard(album) { onAlbumClick(album.id) }
        }
    }
}

@Composable
private fun SectionHeader(title: String, onSeeMore: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        TextButton(onClick = onSeeMore) { Text("See more") }
    }
}

@Composable
private fun AlbumsCarousel(
    albums: List<AlbumSummary>,
    onAlbumClick: (String) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        items(albums, key = { it.id }) { album ->
            AlbumCardLarge(album) { onAlbumClick(album.id) }
        }
    }
}

@Composable
private fun AlbumCardLarge(
    album: AlbumSummary,
    onClick: () -> Unit
) {
    val ctx = LocalContext.current
    Box(
        modifier = Modifier
            .width(220.dp)
            .height(150.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() }
    ) {
        // Imagen
        AsyncImage(
            model = ImageRequest.Builder(ctx)
                .data(album.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = album.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Scrim inferior (degradado oscuro)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .height(64.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0x66000000), Color(0xCC000000))
                    )
                )
                .clip(
                    RoundedCornerShape(
                        bottomStart = 20.dp,
                        bottomEnd = 20.dp
                    )
                )
                .padding(12.dp)
        ) {
            Column(Modifier.align(Alignment.CenterStart)) {
                Text(
                    text = album.title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1
                )
                Text(
                    text = album.artist,
                    color = Color(0xFFE0E0E0),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1
                )
            }

            // Botón play circular
            FilledIconButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.CenterEnd),
                shape = RoundedCornerShape(50)
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
private fun AlbumRowCard(album: AlbumSummary, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(16.dp), clip = false)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = album.imageUrl,
            contentDescription = album.title,
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(10.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(album.title, fontWeight = FontWeight.SemiBold)
            Text(album.artist, color = Color(0xFF666666), style = MaterialTheme.typography.bodySmall)
        }
        IconButton(onClick = { /* menu */ }) {
            Icon(Icons.Filled.MoreVert, contentDescription = null)
        }
    }
}

@Composable private fun Loader() = Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    CircularProgressIndicator()
}

@Composable private fun ErrorBox(msg: String, onRetry: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ups… $msg")
        Spacer(Modifier.height(8.dp))
        Button(onClick = onRetry) { Text("Reintentar") }
    }
}