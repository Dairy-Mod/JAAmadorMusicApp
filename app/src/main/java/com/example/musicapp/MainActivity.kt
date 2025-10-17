package com.example.musicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicapp.ui.navigation.AppNav

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MusicAppTheme { AppNav() } }
    }
}

@Composable
fun MusicAppTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = androidx.compose.ui.graphics.Color(0xFFFF4D4D),
        secondary = androidx.compose.ui.graphics.Color(0xFFFF8888)
    )
    MaterialTheme(colorScheme = colors, content = content)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MusicAppTheme {

    }
}