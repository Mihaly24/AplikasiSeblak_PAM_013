package com.example.aplikasiseblak.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.R
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.DetailTopping
import com.example.aplikasiseblak.viewmodel.EntryViewModel
import com.example.aplikasiseblak.viewmodel.UiStateTopping
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed
import kotlinx.coroutines.launch

@Composable
fun HalamanEntry(
    onNavigateUp: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = { SeblakAppBar("Tambah Menu Baru", true, onNavigateUp) }
    ) { innerPadding ->
        EntryBody(
            uiStateTopping = viewModel.uiStateTopping,
            onToppingValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.saveTopping()
                    onNavigateUp()
                }
            },
            modifier = Modifier.padding(innerPadding).verticalScroll(rememberScrollState())
        )
    }
}

@Composable
fun EntryBody(
    uiStateTopping: UiStateTopping,
    onToppingValueChange: (DetailTopping) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topping = uiStateTopping.detailTopping

    // Daftar Gambar Topping (Sesuai aset kamu)
    val availableIcons = listOf(
        R.drawable.telor,
        R.drawable.bakso,
        R.drawable.bok_choy,
        R.drawable.caisim,
        R.drawable.ceker,
        R.drawable.cikuwa,
        R.drawable.dumpling,
        R.drawable.jamur,
        R.drawable.kerupuk,
        R.drawable.kikil,
        R.drawable.oren,
        R.drawable.puyuh,
        R.drawable.sosis,
        R.drawable.warnani
    )

    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

        // 1. INPUT TEXT STANDARD
        OutlinedTextField(
            value = topping.nama,
            onValueChange = { onToppingValueChange(topping.copy(nama = it)) },
            label = { Text("Nama Menu") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(
                value = topping.harga,
                onValueChange = { onToppingValueChange(topping.copy(harga = it)) },
                label = { Text("Harga") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = topping.stok,
                onValueChange = { onToppingValueChange(topping.copy(stok = it)) },
                label = { Text("Stok") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        // 2. DROPDOWN / PILIHAN KATEGORI
        Text("Kategori:", fontWeight = FontWeight.Bold)
        Row {
            listOf("Kerupuk", "Protein", "Sayur").forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = topping.kategori == item,
                        onClick = { onToppingValueChange(topping.copy(kategori = item)) }
                    )
                    Text(item)
                }
            }
        }

        Divider()

        // 3. PILIHAN GAMBAR (Icon Selection) - SUDAH DIPERBAIKI
        Text("Pilih Gambar Icon:", fontWeight = FontWeight.Bold)

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(availableIcons) { iconRes ->

                // Logika:
                // 1. Jika topping.foto sama dengan icon ini, maka SELECT.
                // 2. ATAU, jika topping.foto masih 0 (data baru) DAN ini icon pertama, maka SELECT default.
                val isSelected = (topping.foto == iconRes) || (topping.foto == 0 && iconRes == availableIcons[0])

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .border(
                            width = if (isSelected) 3.dp else 1.dp, // Border tebal jika dipilih
                            color = if (isSelected) SeblakRed else Color.Gray, // Warna Merah jika dipilih
                            shape = CircleShape
                        )
                        .background(if (isSelected) Color(0xFFFFEBEE) else Color.Transparent) // Background merah muda
                        .clickable {
                            // UPDATE DATA SAAT DIKLIK
                            onToppingValueChange(topping.copy(foto = iconRes))
                        }
                        .padding(12.dp)
                ) {
                    Image(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        Button(
            onClick = onSaveClick,
            enabled = uiStateTopping.isEntryValid,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = SeblakRed)
        ) {
            Text("Simpan Menu")
        }
    }
}