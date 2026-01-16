package com.example.aplikasiseblak.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplikasiseblak.view.uicontroller.SeblakAppBar
import com.example.aplikasiseblak.viewmodel.OrderViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanLevel(
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: OrderViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var localLevel by remember { mutableStateOf(uiState.levelPedas) }
    var localCatatan by remember { mutableStateOf(uiState.catatan) }

    Scaffold(
        topBar = { SeblakAppBar("Atur Level Pedas!", true, onBackClick) },
        bottomBar = {
            BottomPriceBar(
                total = viewModel.formatRupiah(uiState.totalHarga),
                onButtonClick = {
                    viewModel.setLevelDanCatatan(localLevel, localCatatan)
                    onNextClick()
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Level Pedas (0-5)", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { if (localLevel > 0) localLevel-- },
                    colors = ButtonDefaults.buttonColors(containerColor = SeblakRed)
                ) { Text("-", fontSize = 24.sp) }

                Text(
                    text = "$localLevel",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )

                Button(
                    onClick = { if (localLevel < 5) localLevel++ },
                    colors = ButtonDefaults.buttonColors(containerColor = SeblakRed)
                ) { Text("+", fontSize = 24.sp) }
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = localCatatan,
                onValueChange = { localCatatan = it },
                label = { Text("Catatan Tambahan") },
                placeholder = { Text("Contoh: Kuah banjir ya kak...") },
                modifier = Modifier.fillMaxWidth().height(150.dp),
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}