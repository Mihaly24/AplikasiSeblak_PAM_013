package com.example.aplikasiseblak.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TransaksiDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTransaksi(transaksi: Transaksi)

    // Mengambil data urut dari yang terbaru (DESC)
    @Query("SELECT * from transaksi ORDER BY id DESC")
    fun getAllTransaksi(): Flow<List<Transaksi>>
}