package com.example.aplikasiseblak.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "topping")
data class Topping(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val harga: Double,
    val stok: Int,
    val kategori: String, // "Kerupuk", "Protein", "Sayur"
    val foto: Int = 0 // ID Drawable (misal R.drawable.img_kerupuk)
)