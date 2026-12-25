package com.kmlevo.tool

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val message: String? = null,
        val isDarkTheme: Boolean = true,
        val version: String = "7.0.0"
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    fun initialize() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)
            _uiState.value = UiState(
                isLoading = false,
                message = "KMLEVO Tool v${_uiState.value.version} initialized!"
            )
        }
    }

    fun toggleTheme() {
        _uiState.value = _uiState.value.copy(isDarkTheme = !_uiState.value.isDarkTheme)
    }

    fun dismissMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    fun upgradeToV7() {
        _uiState.value = UiState(
            isLoading = true,
            version = "7.0.0",
            message = "Upgrading to KMLEVO Tool v7.0.0..."
        )
    }
}