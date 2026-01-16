package com.example.aplikasiseblak.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.R
import com.example.aplikasiseblak.room.Topping
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.HomeViewModel
import com.example.aplikasiseblak.viewmodel.OrderViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanTopping(
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    viewModelHome: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory), // Ambil data DB
    viewModelOrder: OrderViewModel = viewModel(factory = PenyediaViewModel.Factory) // Simpan pilihan user
) {
    val homeUiState by viewModelHome.homeUiState.collectAsState()
    val orderUiState by viewModelOrder.uiState.collectAsState()

    // Kelompokkan topping berdasarkan kategori
    val groupedToppings = homeUiState.listTopping.groupBy { it.kategori }

    Scaffold(
        topBar = { SeblakAppBar("Pilih Topping Anda!", true, onBackClick) },
        bottomBar = {
            BottomPriceBar(
                total = viewModelOrder.formatRupiah(orderUiState.totalHarga),
                onButtonClick = onNextClick
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp)
        ) {
            // Loop setiap kategori (Kerupuk, Protein, Sayur)
            groupedToppings.forEach { (kategori, listTopping) ->
                item {
                    Text(
                        text = kategori,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(listTopping) { topping ->
                            val isSelected = orderUiState.listTopping.contains(topping)
                            ToppingCard(
                                topping = topping,
                                isSelected = isSelected,
                                onSelect = { viewModelOrder.updateTopping(topping, !isSelected) }
                            )
                        }
                    }
                }
            }
            // Spacer bawah supaya tidak tertutup button
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun ToppingCard(topping: Topping, isSelected: Boolean, onSelect: () -> Unit) {
    Card(
        modifier = Modifier
            .width(120.dp)
            .height(160.dp)
            .padding(4.dp)
            .clickable { onSelect() },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFFFEBEE) else Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
                    .padding(bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                val imageRes = if (topping.foto != 0) topping.foto else R.drawable.bakso

                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = null,
                    modifier = Modifier.size(70.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Nama Menu
                Text(
                    text = topping.nama,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    lineHeight = 16.sp,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            // 2. HARGA
            Text(
                text = "Rp ${topping.harga.toInt()}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = SeblakRed,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 8.dp, bottom = 12.dp)
            )

            // 3. TOMBOL (+)
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) Color.Green else SeblakRed),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isSelected) Icons.Default.Check else Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun BottomPriceBar(total: String, onButtonClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Total Harga", fontSize = 12.sp)
                Text(total, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = SeblakRed)
            }
            Button(
                onClick = onButtonClick,
                colors = ButtonDefaults.buttonColors(containerColor = SeblakRed)
            ) {
                Text("Next")
            }
        }
    }
}