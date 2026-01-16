package com.example.aplikasiseblak.repositori

import com.example.aplikasiseblak.room.Topping
import com.example.aplikasiseblak.room.ToppingDao
import com.example.aplikasiseblak.room.Transaksi
import com.example.aplikasiseblak.room.TransaksiDao
import kotlinx.coroutines.flow.Flow

interface RepositoriSeblak {
    fun getAllTopping(): Flow<List<Topping>>
    fun getToppingStream(id: Int): Flow<Topping?>
    suspend fun insertTopping(topping: Topping)
    suspend fun deleteTopping(topping: Topping)
    suspend fun updateTopping(topping: Topping)

    // Transaksi
    fun getAllTransaksi(): Flow<List<Transaksi>>
    suspend fun insertTransaksi(transaksi: Transaksi)
}

class OfflineRepositoriSeblak(
    private val toppingDao: ToppingDao,
    private val transaksiDao: TransaksiDao
) : RepositoriSeblak {
    override fun getAllTopping(): Flow<List<Topping>> = toppingDao.getAllTopping()
    override fun getToppingStream(id: Int): Flow<Topping?> = toppingDao.getTopping(id)
    override suspend fun insertTopping(topping: Topping) = toppingDao.insert(topping)
    override suspend fun deleteTopping(topping: Topping) = toppingDao.delete(topping)
    override suspend fun updateTopping(topping: Topping) = toppingDao.update(topping)
    //Transaksi
    override fun getAllTransaksi(): Flow<List<Transaksi>> = transaksiDao.getAllTransaksi()
    override suspend fun insertTransaksi(transaksi: Transaksi) = transaksiDao.insertTransaksi(transaksi)
}