package com.example.aplikasiseblak.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ToppingDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(topping: Topping)

    @Update
    suspend fun update(topping: Topping)

    @Delete
    suspend fun delete(topping: Topping)

    @Query("SELECT * from topping ORDER BY nama ASC")
    fun getAllTopping(): Flow<List<Topping>>

    @Query("SELECT * from topping WHERE id = :id")
    fun getTopping(id: Int): Flow<Topping>
}