package com.example.aplikasiseblak.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasiseblak.repositori.RepositoriSeblak
import com.example.aplikasiseblak.room.Topping
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriSeblak: RepositoriSeblak
) : ViewModel() {

    var toppingUiState by mutableStateOf(UiStateTopping())
        private set

    private val toppingId: Int = checkNotNull(savedStateHandle["itemId"])

    init {
        viewModelScope.launch {
            toppingUiState = repositoriSeblak.getToppingStream(toppingId)
                .filterNotNull()
                .first()
                .toUiStateTopping()
        }
    }

    fun updateUiState(detailTopping: DetailTopping) {
        toppingUiState = UiStateTopping(detailTopping = detailTopping, isEntryValid = true)
    }

    suspend fun updateTopping() {
        repositoriSeblak.updateTopping(toppingUiState.detailTopping.toTopping())
    }
}

// Extension function
fun Topping.toUiStateTopping(isEntryValid: Boolean = false): UiStateTopping = UiStateTopping(
    detailTopping = this.toDetailTopping(),
    isEntryValid = isEntryValid
)