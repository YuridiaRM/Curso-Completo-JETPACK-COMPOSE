package com.example.sports.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sports.model.Sport

// 1. La tarjeta individual
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportListItem(
    sport: Sport,
    onCardClick: (Sport) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onCardClick(sport) },
        modifier = modifier.padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
            Text(text = sport.title, style = MaterialTheme.typography.headlineSmall)
            Text(text = sport.subTitle, style = MaterialTheme.typography.labelMedium)
        }
    }
}

// 2. La lista completa
@Composable
fun SportsList(
    sports: List<Sport>,
    onCardClick: (Sport) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(sports) { sport ->
            SportListItem(sport = sport, onCardClick = onCardClick)
        }
    }
}

// 3. El detalle (lo que se ve a la derecha en la Zenbook)
@Composable
fun SportsDetail(
    selectedSport: Sport,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    isFullScreen: Boolean = true
) {
    Column(modifier = modifier.padding(16.dp)) {
        if (isFullScreen) {
            IconButton(onClick = onBackPressed) {
                Text("< Atrás")
            }
        }
        Text(text = selectedSport.title, style = MaterialTheme.typography.displayMedium)
        Text(text = selectedSport.description, style = MaterialTheme.typography.bodyLarge)
    }
}}