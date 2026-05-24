package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.utils.processingDate
import kotlinx.coroutines.launch

class CatalogViewModel : ViewModel() {
    private var categoryId: Int? = null
    private val _uiState = MutableLiveData<UiState<List<DataCatalog>>>(UiState.Idle)
    val uiState: LiveData<UiState<List<DataCatalog>>> = _uiState

    fun loadData(categoryId: Int, force: Boolean = false) {
        if (!force && this.categoryId == categoryId && _uiState.value is UiState.Success) return
        if (!force && _uiState.value is UiState.Loading) return
        this.categoryId = categoryId
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            val categoryList = runCatching { ApiClient.apiCatalog.getCatalog(categoryId) }.getOrNull()
            _uiState.postValue(
                categoryList?.let { UiState.Success(processingDate(it)) } ?: UiState.Error
            )
        }
    }
}
