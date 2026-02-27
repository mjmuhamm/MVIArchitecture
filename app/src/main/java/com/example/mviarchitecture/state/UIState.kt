package com.example.mviarchitecture.state

data class ScreenState(
    val isLoading: Boolean = false,
    val items: List<String> = emptyList(),
    val error: String? = ""
)

sealed class MainIntent {
    object FetchData: MainIntent()
    object ClearData: MainIntent()
    object RefreshData: MainIntent()
    object SimulateError: MainIntent()
}
