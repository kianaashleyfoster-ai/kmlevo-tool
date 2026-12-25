package com.orbital.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val message: String? = null,
        val isDarkTheme: Boolean = true
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)
            // TODO: Add actual data loading logic
            _uiState.value = UiState(isLoading = false, message = "Orbital initialized successfully!")
        }
    }

    fun toggleTheme() {
        _uiState.value = _uiState.value.copy(isDarkTheme = !_uiState.value.isDarkTheme)
    }

    fun dismissMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }
}