package com.example.aplikasiseblak.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.room.Transaksi
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.HistoryViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanRiwayat(
    onNavigateUp: () -> Unit,
    viewModel: HistoryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val listTransaksi by viewModel.historyUiState.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { SeblakAppBar("Riwayat Pesanan", true, onNavigateUp) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listTransaksi) { transaksi ->
                TransaksiCard(transaksi)
            }
        }
    }
}

@Composable
fun TransaksiCard(transaksi: Transaksi) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // HEADER: Nama Pelanggan & Tanggal
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tampilkan Nama Pelanggan dengan Font Tebal & Besar
                Text(
                    text = transaksi.namaPelanggan,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Text(transaksi.tanggal, fontSize = 12.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Detail Pesanan
            Text("Pesanan:", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Gray)
            Text(transaksi.detailPesanan, fontSize = 14.sp, lineHeight = 20.sp)

            Spacer(modifier = Modifier.height(8.dp))

            // Total Harga
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Text(
                    text = "Total: Rp ${transaksi.totalHarga.toInt()}",
                    fontWeight = FontWeight.Bold,
                    color = SeblakRed,
                    fontSize = 16.sp
                )
            }
        }
    }
}