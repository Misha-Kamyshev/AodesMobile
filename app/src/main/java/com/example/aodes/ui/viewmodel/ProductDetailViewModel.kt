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
//    private var clickReboot: Boolean = false
    private var idProduct: Int = -1
    private var _isLoading = MutableLiveData(false)
    private val _productData = MutableLiveData<DataProductDetail?>()
    private val _otherProductData = MutableLiveData<List<DataCatalog>>()
    val productData: LiveData<DataProductDetail?> = _productData
    val otherProductData: LiveData<List<DataCatalog>> = _otherProductData
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadData(id: Int) {
        if (_isLoading.value == true) return
        if (id == idProduct && _productData.value != null) return
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val detailProduct =
                    runCatching { ApiClient.apiProduct.getDetailProduct(id) }.getOrNull()
                val otherProduct =
                    runCatching { ApiClient.apiProduct.getOtherProduct(id) }.getOrNull()

                _productData.postValue(detailProduct)

                if (!otherProduct.isNullOrEmpty())
                    _otherProductData.postValue(processingDate(otherProduct))
                else
                    _otherProductData.postValue(emptyList())
                            } finally {
                idProduct = id
                _isLoading.value = false
            }
        }
    }
}
