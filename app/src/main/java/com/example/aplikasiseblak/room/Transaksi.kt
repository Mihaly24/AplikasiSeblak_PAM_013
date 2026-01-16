package com.example.aplikasiseblak.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transaksi")
data class Transaksi(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaPelanggan: String = "Pelanggan",
    val tanggal: String,
    val totalHarga: Double,
    val detailPesanan: String
)