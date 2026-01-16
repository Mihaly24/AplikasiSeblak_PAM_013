package com.example.aplikasiseblak.viewmodel

import androidx.lifecycle.ViewModel
import com.example.aplikasiseblak.room.Topping
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.util.Locale

// Data class untuk menyimpan state pesanan
data class OrderUiState(
    val porsiHarga: Double = 0.0,
    val porsiNama: String = "",
    val listTopping: List<Topping> = listOf(),
    val levelPedas: Int = 0,
    val catatan: String = "",
    val totalHarga: Double = 0.0
)

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    // 1. Set Porsi (Small/Medium/Large)
    fun setPorsi(nama: String, harga: Double) {
        _uiState.update { currentState ->
            currentState.copy(
                porsiNama = nama,
                porsiHarga = harga,
                totalHarga = harga + hitungTotalTopping(currentState.listTopping)
            )
        }
    }

    // 2. Tambah/Kurang Topping
    fun updateTopping(topping: Topping, isAdded: Boolean) {
        _uiState.update { currentState ->
            val updatedList = if (isAdded) {
                currentState.listTopping + topping
            } else {
                currentState.listTopping - topping
            }
            currentState.copy(
                listTopping = updatedList,
                totalHarga = currentState.porsiHarga + hitungTotalTopping(updatedList)
            )
        }
    }

    // 3. Set Level & Catatan
    fun setLevelDanCatatan(level: Int, catatan: String) {
        _uiState.update { currentState ->
            currentState.copy(levelPedas = level, catatan = catatan)
        }
    }

    // 4. Reset Pesanan (Setelah bayar sukses)
    fun resetOrder() {
        _uiState.value = OrderUiState()
    }

    private fun hitungTotalTopping(list: List<Topping>): Double {
        return list.sumOf { it.harga }
    }

    // Helper: Format Rupiah
    fun formatRupiah(number: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        return format.format(number).replace("Rp", "Rp ")
    }
}