package com.example.aplikasiseblak.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplikasiseblak.R
import com.example.seblakkiosk.ui.theme.SeblakDark
import com.example.seblakkiosk.ui.theme.SeblakRed

@Composable
fun HalamanWelcome(
    onNextButtonClicked: () -> Unit,
    onAdminClicked: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SeblakRed)
    ) {
        IconButton(
            onClick = onAdminClicked,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings, // Icon Gear/Gembok
                contentDescription = "Admin",
                tint = Color.White.copy(alpha = 0.5f) // Agak transparan biar ga mencolok
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "EzNyeblak",
                color = Color.White,
                fontSize = 48.sp,
                fontFamily = FontFamily.Cursive,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Order your custom Seblak!",
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(200.dp))

            Button(
                onClick = onNextButtonClicked,
                colors = ButtonDefaults.buttonColors(containerColor = SeblakDark),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Mulai Buat Pesanan", color = Color.White, fontSize = 16.sp)
                    Text(">>", color = SeblakRed, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Image(
            painter = painterResource(id = R.drawable.seblak_medium),
            contentDescription = "Seblak Bowl",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(350.dp),
            contentScale = ContentScale.Crop
        )
    }
}