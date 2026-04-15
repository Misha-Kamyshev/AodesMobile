package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCatalog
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
            val expired = product.productDiscountDate
                ?.let { LocalDate.parse(it).isBefore(today) }
                ?: true

            if (expired) {
                product.copy(
                    oldProductPrice = null,
                    productDiscountDate = null,
                    productStock = false,
                    productSpecialPrice = false
                )
            } else {
                product
            }
        }
    }
}
