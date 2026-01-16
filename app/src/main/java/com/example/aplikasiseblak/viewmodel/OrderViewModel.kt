package com.example.aplikasiseblak.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasiseblak.repositori.RepositoriSeblak
import com.example.aplikasiseblak.room.Topping
import com.example.aplikasiseblak.room.Transaksi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Data class untuk menyimpan state pesanan
data class OrderUiState(
    val porsiHarga: Double = 0.0,
    val porsiNama: String = "",
    val listTopping: List<Topping> = listOf(),
    val levelPedas: Int = 0,
    val catatan: String = "",
    val totalHarga: Double = 0.0,
    val namaPelanggan: String = "" // Field baru untuk Nama
)

class OrderViewModel(private val repositori: RepositoriSeblak) : ViewModel() {

    // StateFlow untuk menyimpan kondisi UI saat ini
    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    // --- FUNGSI-FUNGSI LOGIKA ---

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

    // 2. Tambah/Kurang Topping (Kerupuk, Sosis, dll)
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

    // 3. Atur Level Pedas & Catatan
    fun setLevelDanCatatan(level: Int, catatan: String) {
        _uiState.update { currentState ->
            currentState.copy(levelPedas = level, catatan = catatan)
        }
    }

    // 4. Atur Nama Pelanggan (Input dari Checkout)
    fun setNamaPelanggan(nama: String) {
        _uiState.update { currentState ->
            currentState.copy(namaPelanggan = nama)
        }
    }

    // 5. SIMPAN KE DATABASE (Dipanggil saat Konfirmasi Pesanan)
    fun simpanTransaksi() {
        val currentState = _uiState.value

        // a. Buat String detail pesanan (gabungan porsi & topping)
        // Contoh output: "Medium, Kerupuk Mawar, Sosis, Bakso (Lvl 3)"
        val toppingString = if (currentState.listTopping.isNotEmpty()) {
            ", " + currentState.listTopping.joinToString(", ") { it.nama }
        } else {
            ""
        }

        val detailString = "${currentState.porsiNama}$toppingString (Lvl ${currentState.levelPedas})"

        // b. Ambil Tanggal & Jam Sekarang
        val tanggalSekarang = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())

        // c. Validasi Nama (Jika kosong diisi "Pelanggan")
        val namaFinal = if (currentState.namaPelanggan.isBlank()) "Pelanggan" else currentState.namaPelanggan

        // d. Buat Objek Transaksi
        val transaksiBaru = Transaksi(
            namaPelanggan = namaFinal,
            tanggal = tanggalSekarang,
            totalHarga = currentState.totalHarga,
            detailPesanan = detailString
        )

        // e. Simpan ke Repository (Background Thread)
        viewModelScope.launch {
            repositori.insertTransaksi(transaksiBaru)
        }
    }

    // 6. Reset Data (Setelah pesanan sukses)
    fun resetOrder() {
        _uiState.value = OrderUiState()
    }

    // --- HELPER / FUNGSI BANTUAN ---

    // Hitung total harga topping saja
    private fun hitungTotalTopping(list: List<Topping>): Double {
        return list.sumOf { it.harga }
    }

    // Format angka ke Rupiah (Rp 10.000)
    fun formatRupiah(number: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        return format.format(number).replace("Rp", "Rp ")
    }
}