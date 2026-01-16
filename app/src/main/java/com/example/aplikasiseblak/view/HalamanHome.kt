package com.example.aplikasiseblak.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.room.Topping
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.HomeViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanAdminHome(
    onNavigateUp: () -> Unit,
    onAddEntry: () -> Unit,
    onEditClick: (Int) -> Unit,
    onHistoryClick: () -> Unit, // Callback ini sekarang dipakai
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val homeUiState by viewModel.homeUiState.collectAsState()

    Scaffold(
        topBar = { SeblakAppBar("Dashboard Admin", true, onNavigateUp) },
        floatingActionButton = {
            // Menggunakan Column untuk menumpuk tombol
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Tombol Riwayat
                SmallFloatingActionButton(
                    onClick = onHistoryClick,
                    containerColor = Color.White,
                    contentColor = SeblakRed
                ) {
                    Icon(Icons.Default.DateRange, contentDescription = "Riwayat Pesanan")
                }

                // 2. Tombol Tambah Menu (Besar, Merah)
                FloatingActionButton(
                    onClick = onAddEntry,
                    containerColor = SeblakRed,
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Menu")
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(homeUiState.listTopping) { topping ->
                AdminItemCard(topping, onEditClick)
            }
        }
    }
}

@Composable
fun AdminItemCard(topping: Topping, onEditClick: (Int) -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth().clickable { onEditClick(topping.id) }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tampilkan Gambar (Jika ada, jika 0 pakai default)
            Image(
                painter = painterResource(if (topping.foto != 0) topping.foto else com.example.aplikasiseblak.R.drawable.seblak_small),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(topping.nama, fontWeight = FontWeight.Bold)
                Text("Stok: ${topping.stok} | Rp ${topping.harga.toInt()}", fontSize = 12.sp)
                Text(topping.kategori, fontSize = 10.sp, color = Color.Gray)
            }
        }
    }
}