package com.example.aplikasiseblak.viewmodel

import androidx.lifecycle.ViewModel
import com.example.aplikasiseblak.repositori.RepositoriSeblak

class HistoryViewModel(repositori: RepositoriSeblak) : ViewModel() {
    val historyUiState = repositori.getAllTransaksi()
}