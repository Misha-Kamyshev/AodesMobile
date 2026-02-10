package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCatalogFragment
import kotlinx.coroutines.launch
import java.time.LocalDate

class CatalogViewModel : ViewModel() {
    private val _catalogData = MutableLiveData<List<DataCatalogFragment>>()
    val catalogData: LiveData<List<DataCatalogFragment>> = _catalogData

    fun loadData() {
        if (_catalogData.value != null) return
        viewModelScope.launch {
            val catalogList = runCatching { ApiClient.apiService.getCatalog() }.getOrNull()

            catalogList?.let { _catalogData.postValue(processingDate(it)) }
        }
    }

    fun processingDate(data: List<DataCatalogFragment>): List<DataCatalogFragment> {
        val today = LocalDate.now()

        return data.map { category ->
            val newProducts = category.products.map { product ->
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

            category.copy(products = newProducts)
        }
    }
}
