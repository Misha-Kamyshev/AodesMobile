package com.example.aodes.ui.common.state

sealed interface UiState<out T> {
    data object Idle : UiState<Nothing>
    data object Loading : UiState<Nothing>
    data object Error : UiState<Nothing>
    data class Success<out T>(val data: T) : UiState<T>
}