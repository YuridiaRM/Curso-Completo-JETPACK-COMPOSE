package com.example.dessertclicker


import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import com.example.dessertclicker.ui.theme.DessertClickerTheme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate Called")
        setContent {
            DessertClickerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DessertClickerApp(desserts = Datasource.dessertList)
                }
            }
        }
    }

    // Métodos del Ciclo de Vida para monitorear en tu Zenbook
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart Called") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume Called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause Called") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop Called") }
    override fun onRestart() { super.onRestart(); Log.d(TAG, "onRestart Called") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy Called") }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DessertClickerApp(desserts: List<Dessert>) {
    // ESTADO: Aquí está el truco para que no se borre nada al rotar
    var revenue by rememberSaveable { mutableStateOf(0) }
    var dessertsSold by rememberSaveable { mutableStateOf(0) }

    // Determinar qué postre mostrar
    val currentDessertIndex = determineDessertIndex(desserts, dessertsSold)
    val currentDessertPrice = desserts[currentDessertIndex].price
    val currentDessertImageId = desserts[currentDessertIndex].imageId

    Scaffold(
        topBar = {
            val intentContext = LocalContext.current
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = { shareAction(intentContext, dessertsSold, revenue) }) {
                        Icon(Icons.Default.Share, contentDescription = stringResource(R.string.share))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(48.dp))
            // El postre que se puede clickear
            Image(
                painter = painterResource(currentDessertImageId),
                contentDescription = null,
                modifier = Modifier
                    .size(250.dp)
                    .clickable {
                        revenue += currentDessertPrice
                        dessertsSold++
                    },
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(48.dp))
            // Estadísticas
            Text(
                text = "${stringResource(R.string.desserts_sold)}: $dessertsSold",
                style = MaterialTheme.typography.displaySmall
            )
            Text(
                text = "${stringResource(R.string.total_revenue)}: $$revenue",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// Lógica para saber cuándo cambiar al siguiente postre
private fun determineDessertIndex(desserts: List<Dessert>, dessertsSold: Int): Int {
    var index = 0
    for (i in desserts.indices) {
        if (dessertsSold >= desserts[i].startProductionAmount) {
            index = i
        } else {
            break
        }
    }
    return index
}

// Función para compartir tus logros
private fun shareAction(context: Context, dessertsSold: Int, revenue: Int) {
    val sendIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, "He vendido $dessertsSold postres y gané $$revenue en Dessert Clicker!")
        type = "text/plain"
    }
    val shareIntent = Intent.createChooser(sendIntent, null)
    try {
        startActivity(context, shareIntent, null)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "No hay app para compartir", Toast.LENGTH_LONG).show()
    }
}