package com.example.aplikasiseblak.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.aplikasiseblak.SeblakApplication
import com.example.aplikasiseblak.viewmodel.EditViewModel
import com.example.aplikasiseblak.viewmodel.EntryViewModel
import com.example.aplikasiseblak.viewmodel.HistoryViewModel
import com.example.aplikasiseblak.viewmodel.HomeViewModel
import com.example.aplikasiseblak.viewmodel.OrderViewModel

object PenyediaViewModel {
    val Factory = viewModelFactory {

        // 1. Initializer untuk OrderViewModel (Pelanggan)
        initializer {
            OrderViewModel(aplikasiSeblak().container.repositoriSeblak)
        }

        // 2. Initializer untuk HomeViewModel (Admin)
        initializer {
            HomeViewModel(aplikasiSeblak().container.repositoriSeblak)
        }

        // 3. Initializer untuk EntryViewModel (Admin)
        initializer {
            EntryViewModel(aplikasiSeblak().container.repositoriSeblak)
        }

        // 4. Initializer untuk EditViewModel (Admin)
        initializer {
            EditViewModel(
                createSavedStateHandle(),
                aplikasiSeblak().container.repositoriSeblak
            )
        }

        // 5. Initializer untuk HistoryViewModel (Riwayat Transaksi)
        initializer {
            HistoryViewModel(aplikasiSeblak().container.repositoriSeblak)
        }
    }
}

// Extension function untuk mengambil instance aplikasi
fun CreationExtras.aplikasiSeblak(): SeblakApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SeblakApplication)