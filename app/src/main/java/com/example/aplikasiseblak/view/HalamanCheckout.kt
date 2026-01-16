package com.example.aplikasiseblak.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.R
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.OrderViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanCheckout(
    onBackClick: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: OrderViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedPayment by remember { mutableStateOf("Cash") }
    var showDialog by remember { mutableStateOf(false) }

    // Validasi sederhana: Tombol konfirmasi hanya aktif jika nama sudah diisi
    // (Opsional: Kalau mau wajib isi, uncomment baris di bawah)
    // val isButtonEnabled = uiState.namaPelanggan.isNotBlank()

    Scaffold(
        topBar = { SeblakAppBar("Detail Pesanan", true, onBackClick) }
    ) { innerPadding ->

        if (showDialog) {
            SuccessDialog(onDismiss = {
                viewModel.simpanTransaksi()
                showDialog = false
                viewModel.resetOrder()
                onSuccess()
            })
        }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // --- 1. INPUT NAMA PELANGGAN (BARU) ---
            Text("Data Pemesan", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.namaPelanggan,
                onValueChange = { viewModel.setNamaPelanggan(it) },
                label = { Text("Nama Anda / Nomor Meja") },
                placeholder = { Text("Contoh: Budi - Meja 4") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- 2. RINGKASAN (Sama seperti sebelumnya) ---
            Text("Ringkasan:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                elevation = CardDefaults.cardElevation(0.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    RowDetail("Porsi (${uiState.porsiNama})", viewModel.formatRupiah(uiState.porsiHarga))
                    uiState.listTopping.forEach { topping ->
                        RowDetail("1x ${topping.nama}", viewModel.formatRupiah(topping.harga))
                    }
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    RowDetail("Total", viewModel.formatRupiah(uiState.totalHarga), true)

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Level: ${uiState.levelPedas}", fontSize = 12.sp, color = Color.Gray)
                    Text("Catatan: ${uiState.catatan.ifEmpty { "-" }}", fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 3. METODE PEMBAYARAN (Sama seperti sebelumnya) ---
            Text("Metode Pembayaran", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            // ... (Kode PaymentOptionCard Cash, QRIS, Debit biarkan sama) ...
            Spacer(modifier = Modifier.height(12.dp))
            PaymentOptionCard("Cash", R.drawable.cash, Color(0xFF335140), Color.White, selectedPayment == "Cash") { selectedPayment = "Cash" }
            PaymentOptionCard("QRIS", R.drawable.qris, Color(0xFFF5F5F5), Color.Black, selectedPayment == "QRIS") { selectedPayment = "QRIS" }
            PaymentOptionCard("Debit / Credit Card", R.drawable.debit, Color(0xFF4285F4), Color.White, selectedPayment == "Debit") { selectedPayment = "Debit" }

            Spacer(modifier = Modifier.height(32.dp))

            // --- 4. TOMBOL TOTAL ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Total Harga", fontSize = 14.sp, color = Color.Gray)
                    Text(
                        text = viewModel.formatRupiah(uiState.totalHarga),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = SeblakRed
                    )
                }

                Button(
                    onClick = {
                        // Cek apakah nama kosong? (Opsional, kalau mau maksa isi)
                        if (uiState.namaPelanggan.isBlank()) {
                            // Bisa munculkan Toast atau error, tapi sementara biarkan default "Pelanggan"
                        }
                        showDialog = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E3232)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(50.dp)
                ) {
                    Text("Konfirmasi Pesanan", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun PaymentOptionCard(
    title: String,
    iconRes: Int,
    backgroundColor: Color,
    textColor: Color,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onSelect() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Logo Pembayaran
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(16.dp))
                // Nama Pembayaran
                Text(title, color = textColor, fontWeight = FontWeight.Medium)
            }

            // Radio Button Custom
            RadioButton(
                selected = isSelected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(
                    selectedColor = if (textColor == Color.White) Color.White else SeblakRed,
                    unselectedColor = if (textColor == Color.White) Color.White.copy(alpha = 0.6f) else Color.Gray
                )
            )
        }
    }
}

@Composable
fun SuccessDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = {}) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.padding(16.dp).fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(32.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(SeblakRed, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Success",
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text("Success !", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = SeblakRed)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Pesanan Anda Berhasil Dibuat!\nSilahkan Bayar Menggunakan\nMetode Yang Sudah Dipilih.",
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = SeblakRed),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Text("OK!", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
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
        Text(item, fontWeight = if(isBold) FontWeight.Bold else FontWeight.Normal, fontSize = 14.sp)
        Text(price, fontWeight = if(isBold) FontWeight.Bold else FontWeight.Normal, fontSize = 14.sp)
    }
}