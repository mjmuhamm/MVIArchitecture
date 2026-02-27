package com.example.mviarchitecture.state

data class ScreenState(
    val isLoading: Boolean = false,
    val items: List<String> = emptyList()
)

sealed class MainIntent {
    object FetchData: MainIntent()
    object ClearData: MainIntent()
    object RefreshData: MainIntent()
}
