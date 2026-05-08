package com.example.cupcake.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cupcake.R // Asegúrate de que el import apunte a tu R

@Composable
fun StartOrderScreen(
    onNextButtonClicked: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. Imagen del Cupcake
        Image(
            painter = painterResource(id = R.drawable.cupcake_icon), // Busca tu imagen aquí
            contentDescription = null, // No es necesario para accesibilidad si es decorativa
            modifier = Modifier
                .size(300.dp) // Imagen grande
                .padding(bottom = 32.dp),
            contentScale = ContentScale.Fit // Ajusta la imagen sin recortarla
        )

        // 2. Título "Order Cupcakes" (Agrandado)
        Text(
            text = "Order Cupcakes",
            style = MaterialTheme.typography.headlineLarge, // Texto grande y elegante
            color = MaterialTheme.colorScheme.onBackground, // Color de texto base del tema
            modifier = Modifier.padding(bottom = 48.dp)
        )

        // 3. Botones (Más anchos, con padding y color rosa del tema)
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp), // Separación entre botones
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp) // Padding lateral para que no toquen el borde
        ) {
            Button(
                onClick = { onNextButtonClicked(1) },
                modifier = Modifier.fillMaxWidth() // Ancho completo
            ) {
                Text(text = "1 Cupcake")
            }

            Button(
                onClick = { onNextButtonClicked(6) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "6 Cupcakes")
            }

            Button(
                onClick = { onNextButtonClicked(12) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "12 Cupcakes")
            }
        }
    }
}