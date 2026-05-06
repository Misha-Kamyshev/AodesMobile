package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.policy.PolicyResponse
import kotlinx.coroutines.launch

class AgreementViewModel : ViewModel() {
    private val _agreementData = MutableLiveData<PolicyResponse>()
    val agreementData: LiveData<PolicyResponse> = _agreementData

    fun loadData() {
        if (_agreementData.value != null) return

        viewModelScope.launch {
            val policyList = runCatching {
                ApiClient.apiPolicy.getAgreement()
            }.getOrNull()

            policyList?.let {
                _agreementData.value = it
            }
        }
    }
}
