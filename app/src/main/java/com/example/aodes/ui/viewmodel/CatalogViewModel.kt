package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.catalog.DataCategoryFragment
import kotlinx.coroutines.launch
import java.time.LocalDate

class CatalogViewModel : ViewModel() {
    private val _catalogData = MutableLiveData<List<DataCatalog>>()
    val catalogData: LiveData<List<DataCatalog>> = _catalogData
    private var categoryId: Int? = null

    fun loadData(categoryId: Int) {
        if (_catalogData.value != null && this.categoryId == categoryId) return
        this.categoryId = categoryId

        viewModelScope.launch {
            val categoryList = runCatching { ApiClient.apiService.getCatalog(categoryId) }.getOrNull()

            categoryList?.let { _catalogData.postValue(processingDate(it)) }
        }
    }

    fun processingDate(data: List<DataCatalog>): List<DataCatalog> {
        val today = LocalDate.now()

        return data.map { product ->
            val expired = product.discountDate
                ?.let { LocalDate.parse(it).isBefore(today) }
                ?: true

            if (expired) {
                product.copy(
                    oldPrice = null,
                    discountDate = null,
                    stock = false,
                    specialPrice = false
                )
            } else {
                product
            }
        }
    }
}
