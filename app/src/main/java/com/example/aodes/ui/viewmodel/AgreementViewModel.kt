package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.policy.PolicyResponse
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.launch

class AgreementViewModel : ViewModel() {
    private val _uiState = MutableLiveData<UiState<PolicyResponse>>(UiState.Idle)
    val uiState: LiveData<UiState<PolicyResponse>> = _uiState

    fun loadData(force: Boolean = false) {
        if (!force && (_uiState.value is UiState.Success || _uiState.value is UiState.Loading)) {
            return
        }
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val policy = runCatching { ApiClient.apiPolicy.getAgreement() }.getOrNull()
            _uiState.postValue(policy?.let { UiState.Success(it) } ?: UiState.Error)
        }
    }
}
