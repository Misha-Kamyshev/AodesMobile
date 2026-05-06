package com.example.aodes.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.policy.PolicyResponse
import kotlinx.coroutines.launch

class PolicyViewModel : ViewModel() {
    private val _policyData = MutableLiveData<PolicyResponse>()
    val policyData: LiveData<PolicyResponse> = _policyData

    fun loadData() {
        if (_policyData.value != null) return

        viewModelScope.launch {
            val policyList = runCatching {
                ApiClient.apiPolicy.getPolicy()
            }.getOrNull()

            policyList?.let {
                _policyData.value = it
            }
        }
    }
}
