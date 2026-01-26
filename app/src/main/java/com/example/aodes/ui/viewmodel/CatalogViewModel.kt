package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.DataCatalogFragment
import kotlinx.coroutines.launch

class CatalogViewModel : ViewModel() {
    private val _catalogData = MutableLiveData<List<DataCatalogFragment>>()
    val catalogData: LiveData<List<DataCatalogFragment>> = _catalogData

    fun loadData() {
        if (_catalogData.value != null) return
        viewModelScope.launch {
            val catalogList = runCatching { ApiClient.apiService.getCatalog() }.getOrNull()

            catalogList?.let { _catalogData.postValue(it) }
        }
    }
}
