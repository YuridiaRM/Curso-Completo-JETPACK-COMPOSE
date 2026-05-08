package com.example.cupcake.logic

import androidx.lifecycle.ViewModel
import com.example.cupcake.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OrderViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setQuantity(numberCupcakes: Int) {
        _uiState.update { it.copy(quantity = numberCupcakes, price = "$${numberCupcakes * 2}.00") }
    }

    fun setFlavor(desiredFlavor: String) {
        _uiState.update { it.copy(flavor = desiredFlavor) }
    }
    fun setDate(pickupDate: String) {
        _uiState.update { it.copy(date = pickupDate) }
    }
    fun resetOrder() {
        _uiState.value = OrderUiState()
    }
}