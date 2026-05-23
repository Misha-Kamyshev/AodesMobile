package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.product.DataProductDetail
import com.example.aodes.utils.processingDate
import kotlinx.coroutines.launch

class ProductDetailViewModel: ViewModel() {
    private var idProduct: Int = -1
    private var isLoading: Boolean = false
    private val _productData = MutableLiveData<DataProductDetail>()
    private val _otherProductData = MutableLiveData<List<DataCatalog>>()
    val productData: LiveData<DataProductDetail> = _productData
    val otherProductData: LiveData<List<DataCatalog>> = _otherProductData

    fun loadData(id: Int) {
        if (isLoading) return
        if (id == idProduct && _productData.value != null) return
        isLoading = true

        viewModelScope.launch {
            try {
                val detailProduct =
                    runCatching { ApiClient.apiProduct.getDetailProduct(id) }.getOrNull()
                val otherProduct =
                    runCatching { ApiClient.apiProduct.getOtherProduct(id) }.getOrNull()

                detailProduct?.let { _productData.postValue(it) }
                otherProduct?.let { _otherProductData.postValue(processingDate(it)) }
            } finally {
                idProduct = id
                isLoading = false
            }
        }
    }
}
