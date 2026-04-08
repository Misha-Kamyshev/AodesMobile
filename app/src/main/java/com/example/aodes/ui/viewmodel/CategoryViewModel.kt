package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCategoryFragment
import kotlinx.coroutines.launch
import java.time.LocalDate

class CategoryViewModel : ViewModel() {
    private val _categoryData = MutableLiveData<List<DataCategoryFragment>>()
    val categoryData: LiveData<List<DataCategoryFragment>> = _categoryData

    fun loadData() {
        if (_categoryData.value != null) return
        viewModelScope.launch {
            val categoryList = runCatching { ApiClient.apiService.getCatalog() }.getOrNull()

            categoryList?.let { _categoryData.postValue(processingDate(it)) }
        }
    }

    fun processingDate(data: List<DataCategoryFragment>): List<DataCategoryFragment> {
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
