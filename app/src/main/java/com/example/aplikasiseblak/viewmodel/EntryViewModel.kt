package com.example.aplikasiseblak.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.aplikasiseblak.R
import com.example.aplikasiseblak.repositori.RepositoriSeblak
import com.example.aplikasiseblak.room.Topping

class EntryViewModel(private val repositoriSeblak: RepositoriSeblak) : ViewModel() {

    var uiStateTopping by mutableStateOf(UiStateTopping())
        private set

    fun updateUiState(detailTopping: DetailTopping) {
        uiStateTopping = UiStateTopping(detailTopping = detailTopping, isEntryValid = validasiInput(detailTopping))
    }

    private fun validasiInput(uiState: DetailTopping = uiStateTopping.detailTopping): Boolean {
        return with(uiState) {
            nama.isNotBlank() && harga.isNotBlank() && kategori.isNotBlank()
        }
    }

    suspend fun saveTopping() {
        if (validasiInput()) {
            repositoriSeblak.insertTopping(uiStateTopping.detailTopping.toTopping())
        }
    }
}

// Data class pembantu untuk form input
data class UiStateTopping(
    val detailTopping: DetailTopping = DetailTopping(),
    val isEntryValid: Boolean = false
)

data class DetailTopping(
    val id: Int = 0,
    val nama: String = "",
    val harga: String = "",
    val stok: String = "",
    val kategori: String = "",
    val foto: Int = 0
)

// Fungsi konversi dari UI ke Database
fun DetailTopping.toTopping(): Topping = Topping(
    id = id,
    nama = nama,
    harga = harga.toDoubleOrNull() ?: 0.0,
    stok = stok.toIntOrNull() ?: 0,
    kategori = kategori,
    foto = foto
)

// Fungsi konversi dari Database ke UI (untuk Edit nanti)
fun Topping.toDetailTopping(): DetailTopping = DetailTopping(
    id = id,
    nama = nama,
    harga = harga.toString(),
    stok = stok.toString(),
    kategori = kategori,
    foto = foto
)