package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCategoryFragment
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {
    private val _categoryData = MutableLiveData<List<DataCategoryFragment>>()
    val categoryData: LiveData<List<DataCategoryFragment>> = _categoryData

    fun loadData() {
        if (_categoryData.value != null) return
        viewModelScope.launch {
            val categoryList = runCatching { ApiClient.apiCatalog.getCategories() }.getOrNull()

            categoryList?.let { _categoryData.postValue(it) }
        }
    }
}
