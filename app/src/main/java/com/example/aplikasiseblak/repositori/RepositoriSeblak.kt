package com.example.aplikasiseblak.repositori

import com.example.aplikasiseblak.room.Topping
import com.example.aplikasiseblak.room.ToppingDao
import kotlinx.coroutines.flow.Flow

interface RepositoriSeblak {
    fun getAllTopping(): Flow<List<Topping>>
    fun getToppingStream(id: Int): Flow<Topping?>
    suspend fun insertTopping(topping: Topping)
    suspend fun deleteTopping(topping: Topping)
    suspend fun updateTopping(topping: Topping)
}

class OfflineRepositoriSeblak(private val toppingDao: ToppingDao) : RepositoriSeblak {
    override fun getAllTopping(): Flow<List<Topping>> = toppingDao.getAllTopping()
    override fun getToppingStream(id: Int): Flow<Topping?> = toppingDao.getTopping(id)
    override suspend fun insertTopping(topping: Topping) = toppingDao.insert(topping)
    override suspend fun deleteTopping(topping: Topping) = toppingDao.delete(topping)
    override suspend fun updateTopping(topping: Topping) = toppingDao.update(topping)
}