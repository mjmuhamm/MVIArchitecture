package com.example.mviarchitecture.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mviarchitecture.state.MainIntent
import com.example.mviarchitecture.state.ScreenState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MVIViewModel : ViewModel() {
    var state by mutableStateOf(ScreenState())

    fun processIntent(intent: MainIntent) {
        when (intent) {
            MainIntent.ClearData -> clearData()
            MainIntent.FetchData -> fetchData()
            MainIntent.RefreshData -> refreshData()
        }
    }

    private fun clearData() {
        state = state.copy(
            isLoading = false,
            items = emptyList()
        )
    }

    private fun fetchData() {
        state = state.copy(isLoading = true)

        viewModelScope.launch {
            delay(2000) // simulate network call
            state = state.copy(
                isLoading = false,
                items = listOf("Kotlin", "Is", "Fun")
            )
        }
    }

    private fun refreshData() {
        state = state.copy(isLoading = true)

        viewModelScope.launch {
            delay(2000)
            state = state.copy(
                isLoading = false,
                items = listOf("MVC", "MVP", "MVVM", "MVI").shuffled()
            )
        }
    }
}