package com.example.aplikasiseblak.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasiseblak.repositori.RepositoriSeblak
import com.example.aplikasiseblak.room.Topping
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(val listTopping: List<Topping> = listOf())

class HomeViewModel(private val repositoriSeblak: RepositoriSeblak) : ViewModel() {

    val homeUiState: StateFlow<HomeUiState> = repositoriSeblak.getAllTopping()
        .map { HomeUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeUiState()
        )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}