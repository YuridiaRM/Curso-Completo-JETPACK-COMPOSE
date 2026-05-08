package com.example.cupcake.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cupcake.data.OrderUiState

@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onSendButtonClicked: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val resources = androidx.compose.ui.platform.LocalContext.current.resources

    // Preparamos el resumen para enviar
    val orderSummary = "Quantity: ${orderUiState.quantity}\n" +
            "Flavor: ${orderUiState.flavor}\n" +
            "Pickup date: ${orderUiState.date}\n" +
            "Total: ${orderUiState.price}"

    val newOrder = "New Cupcake Order"

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "ORDER SUMMARY", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        // Datos del pedido
        Text(text = "QUANTITY: ${orderUiState.quantity}".uppercase(), fontWeight = FontWeight.Bold)
        Text(text = "FLAVOR: ${orderUiState.flavor}".uppercase(), fontWeight = FontWeight.Bold)
        Text(text = "PICKUP DATE: ${orderUiState.date}".uppercase(), fontWeight = FontWeight.Bold)

        Divider(thickness = 1.dp, modifier = Modifier.padding(vertical = 16.dp))

        Text(
            text = "Total: ${orderUiState.price}",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.weight(1f))

        // Botones finales
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { onSendButtonClicked(newOrder, orderSummary) }
        ) {
            Text("Send Order to App")
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onCancelButtonClicked
        ) {
            Text("Cancel")
        }
    }
}