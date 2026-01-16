package com.example.aplikasiseblak

import android.app.Application
import com.example.aplikasiseblak.repositori.AppContainer
import com.example.aplikasiseblak.repositori.ContainerApp

class SeblakApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp(this)
    }
}