package com.example.racetracker

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope

@Composable
fun RaceTrackerApp() {

    val player1 = remember { RaceParticipant(name = "Jugador 1", progressDelayMillis = 50L) }
    val player2 = remember { RaceParticipant(name = "Jugador 2", progressDelayMillis = 70L) }


    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Carrera de Corrutinas", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(20.dp))


        StatusIndicator(participant = player1)

        Spacer(modifier = Modifier.height(20.dp))


        StatusIndicator(participant = player2)

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {

                coroutineScope.launch {

                    coroutineScope {
                        launch { player1.run() }
                        launch { player2.run() }
                    }
                }
            }
        ) {
            Text("¡INICIAR CARRERA!")
        }

        Button(onClick = {
            player1.reset()
            player2.reset()
        }) {
            Text("Reiniciar")
        }
    }
}

@Composable
fun StatusIndicator(participant: RaceParticipant) {
    Column {
        Text(participant.name)
        LinearProgressIndicator(
            progress = { participant.currentProgress / 100f },
            modifier = Modifier.fillMaxWidth().height(15.dp)
        )
    }
}