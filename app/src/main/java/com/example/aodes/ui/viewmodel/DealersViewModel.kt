package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.dealers.DataDealersRegion
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.launch

class DealersViewModel : ViewModel() {
    private val _uiState = MutableLiveData<UiState<List<DataDealersRegion>>>(UiState.Idle)
    val uiState: LiveData<UiState<List<DataDealersRegion>>> = _uiState

    fun loadData(force: Boolean = false) {
        if (!force && (_uiState.value is UiState.Success || _uiState.value is UiState.Loading)) {
            return
        }
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val dealersList = runCatching { ApiClient.apiDealer.getDealers() }.getOrNull()
            _uiState.postValue(dealersList?.let { UiState.Success(it) } ?: UiState.Error)
        }
    }
}
