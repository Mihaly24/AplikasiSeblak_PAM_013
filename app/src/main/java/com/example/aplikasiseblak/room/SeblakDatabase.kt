package com.example.aplikasiseblak.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Topping::class, Transaksi::class], version = 2, exportSchema = false)
abstract class SeblakDatabase : RoomDatabase() {
    abstract fun toppingDao(): ToppingDao
    abstract fun transaksiDao(): TransaksiDao

    companion object {
        @Volatile
        private var Instance: SeblakDatabase? = null

        fun getDatabase(context: Context): SeblakDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, SeblakDatabase::class.java, "seblak_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}