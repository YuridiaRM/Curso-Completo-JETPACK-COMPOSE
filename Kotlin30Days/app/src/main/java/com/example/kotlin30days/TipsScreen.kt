package com.example.kotlin30days

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.kotlin30days.data.TipsRepository
import com.example.kotlin30days.model.DayTip

@Composable
fun TipsList(modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues(0.dp)) {
    LazyColumn(
        contentPadding = contentPadding,
        modifier = modifier.fillMaxSize()
    ) {
        items(TipsRepository.tips) { tip ->
            TipItem(
                tip = tip,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun TipItem(tip: DayTip, modifier: Modifier = Modifier) {
    // Estado para saber si esta tarjeta específica está abierta
    var expanded by remember { mutableStateOf(false) }

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded } // Al tocarla, cambia el estado
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .animateContentSize( // Aquí ocurre la magia del rebote
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
        ) {
            // Título del Día
            Text(
                text = "${stringResource(R.string.day)} ${tip.dayNumber}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            // Nombre del Concepto
            Text(
                text = stringResource(tip.titleRes),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            // Imagen del Tip
            Image(
                painter = painterResource(tip.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            // Si está expandido, muestra la explicación
            if (expanded) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(tip.tipRes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}