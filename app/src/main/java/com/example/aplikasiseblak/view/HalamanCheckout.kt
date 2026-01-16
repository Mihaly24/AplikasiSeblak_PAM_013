package com.example.aplikasiseblak.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.OrderViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanCheckout(
    onBackClick: () -> Unit,
    onSuccess: () -> Unit, // Kembali ke Home setelah sukses
    viewModel: OrderViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { SeblakAppBar("Detail Pesanan", true, onBackClick) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            // Rincian
            Text("Ringkasan:", fontWeight = FontWeight.Bold)
            RowDetail("Porsi (${uiState.porsiNama})", viewModel.formatRupiah(uiState.porsiHarga))

            uiState.listTopping.forEach { topping ->
                RowDetail("1x ${topping.nama}", viewModel.formatRupiah(topping.harga))
            }

            Divider(modifier = Modifier.padding(vertical = 8.dp))
            RowDetail("Total", viewModel.formatRupiah(uiState.totalHarga), true)

            Spacer(modifier = Modifier.height(16.dp))
            Text("Level: ${uiState.levelPedas}", fontSize = 14.sp)
            Text("Catatan: ${uiState.catatan.ifEmpty { "-" }}", fontSize = 14.sp)

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    // Di sini logika simpan ke Database Transaksi (opsional)
                    viewModel.resetOrder()
                    onSuccess()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SeblakRed)
            ) {
                Text("Konfirmasi Pesanan", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RowDetail(item: String, price: String, isBold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(item, fontWeight = if(isBold) FontWeight.Bold else FontWeight.Normal)
        Text(price, fontWeight = if(isBold) FontWeight.Bold else FontWeight.Normal)
    }
}