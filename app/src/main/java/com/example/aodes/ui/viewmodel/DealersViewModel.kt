package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.dealers.DataDealersRegion
import kotlinx.coroutines.launch

class DealersViewModel : ViewModel() {
    private val _dealersData = MutableLiveData<List<DataDealersRegion>>()
    val dealersData: LiveData<List<DataDealersRegion>> = _dealersData

    fun loadData() {
        if (_dealersData.value != null) return

        viewModelScope.launch {
            val dealersList = runCatching { ApiClient.apiService.getDealers() }.getOrNull()

            dealersList?.let { _dealersData.postValue(it) }
        }
    }
}
