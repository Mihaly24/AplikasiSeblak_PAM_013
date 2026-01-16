package com.example.aplikasiseblak.repositori

import android.content.Context
import com.example.aplikasiseblak.room.SeblakDatabase

interface AppContainer {
    val repositoriSeblak: RepositoriSeblak
}

class ContainerApp(private val context: Context) : AppContainer {
    override val repositoriSeblak: RepositoriSeblak by lazy {
        OfflineRepositoriSeblak(SeblakDatabase.getDatabase(context).toppingDao())
    }
}