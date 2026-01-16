package com.example.aplikasiseblak.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.seblakkiosk.ui.theme.BackgroundCream
import com.example.seblakkiosk.ui.theme.CardWhite
import com.example.seblakkiosk.ui.theme.Pink40
import com.example.seblakkiosk.ui.theme.Pink80
import com.example.seblakkiosk.ui.theme.SeblakDark
import com.example.seblakkiosk.ui.theme.SeblakRed
import com.example.seblakkiosk.ui.theme.TextPrimary

// 1. Definisikan Skema Warna Gelap (Opsional, pakai SeblakRed juga biar konsisten)
private val DarkColorScheme = darkColorScheme(
    primary = SeblakRed,
    secondary = SeblakDark,
    tertiary = Pink80,
    background = SeblakDark,
    surface = Color(0xFF1E1E1E)
)

// 2. Definisikan Skema Warna Terang (Ini yang Utama dipakai Kiosk)
private val LightColorScheme = lightColorScheme(
    primary = SeblakRed,        // Warna Tombol & Header
    secondary = SeblakDark,     // Warna Aksen Gelap
    tertiary = Pink40,
    background = BackgroundCream, // Warna Latar Belakang Aplikasi
    surface = CardWhite,          // Warna Kartu/Card
    onPrimary = Color.White,      // Warna Teks di atas tombol Merah
    onSecondary = Color.White,
    onBackground = TextPrimary,   // Warna Teks Hitam
    onSurface = TextPrimary
)

@Composable
fun AplikasiSeblakTheme( // <-- Pastikan nama fungsi ini SAMA dengan di MainActivity
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Saya set FALSE agar warna Seblak kita tidak ditimpa warna HP user
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Ubah warna Status Bar (batere/sinyal) jadi Merah Seblak
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false // false = ikon putih
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Pastikan file Type.kt ada (bawaan template)
        content = content
    )
}