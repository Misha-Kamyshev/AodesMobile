package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.policy.PolicyResponse
import kotlinx.coroutines.launch

class PrivacyViewModel : ViewModel() {
    private val _privacyData = MutableLiveData<PolicyResponse>()
    val privacyData: LiveData<PolicyResponse> = _privacyData

    fun loadData() {
        if (_privacyData.value != null) return

        viewModelScope.launch {
            val policyList = runCatching {
                ApiClient.apiPolicy.getPrivacy()
            }.getOrNull()

            policyList?.let {
                _privacyData.value = it
            }
        }
    }
}
