package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceScreen()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceScreen() {
    var currentArtwork by remember { mutableIntStateOf(1) }

    val imageResource = when (currentArtwork) {
        1 -> R.drawable.obra1
        2 -> R.drawable.obra2
        else -> R.drawable.obra3
    }

    val title = when (currentArtwork) {
        1 -> "Atardecer en la Facultad"
        2 -> "Arquitectura Digital"
        else -> "Código y Café"
    }

    val artist = when (currentArtwork) {
        1 -> "Yuridia (2026)"
        2 -> "Estudiante TICs (2025)"
        else -> "Laboratorio de Software (2024)"
    }

    // Usamos BoxWithConstraints para detectar el ancho y decidir el diseño
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val constraints = this // Guardamos el scope explícitamente
        val isWideScreen = constraints.maxWidth > 600.dp

        if (isWideScreen) {
            // DISEÑO HORIZONTAL
            Row(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                ArtFrame(imageResource, title, Modifier.weight(1f))
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ArtDescriptor(title, artist)
                    Spacer(modifier = Modifier.height(32.dp))
                    NavigationButtons(
                        onPrev = { if (currentArtwork > 1) currentArtwork-- else currentArtwork = 3 },
                        onNext = { if (currentArtwork < 3) currentArtwork++ else currentArtwork = 1 }
                    )
                }
            }
        } else {
            // DISEÑO VERTICAL
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ArtFrame(imageResource, title)
                Spacer(modifier = Modifier.height(32.dp))
                ArtDescriptor(title, artist)
                Spacer(modifier = Modifier.height(32.dp))
                NavigationButtons(
                    onPrev = { if (currentArtwork > 1) currentArtwork-- else currentArtwork = 3 },
                    onNext = { if (currentArtwork < 3) currentArtwork++ else currentArtwork = 1 }
                )
            }
        }
    }
}

@Composable
fun ArtFrame(imageRes: Int, title: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.shadow(elevation = 8.dp).padding(16.dp),
        color = Color.White
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier.sizeIn(maxHeight = 450.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun ArtDescriptor(title: String, artist: String) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        color = Color(0xFFECEFF1)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 24.sp, fontWeight = FontWeight.Light, color = Color.DarkGray)
            Text(text = artist, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}

@Composable
fun NavigationButtons(onPrev: () -> Unit, onNext: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(onClick = onPrev, modifier = Modifier.width(130.dp)) {
            Text("Anterior")
        }
        Button(onClick = onNext, modifier = Modifier.width(130.dp)) {
            Text("Siguiente")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceScreen()
    }
}