package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.product.DataProductDetail
import kotlinx.coroutines.launch

class ProductDetailViewModel: ViewModel() {
    private var idProduct: Int = -1
    private var isLoading: Boolean = false
    private val _productData = MutableLiveData<DataProductDetail>()
    val productData: LiveData<DataProductDetail> = _productData

    fun loadData(id: Int) {
        if ((id == idProduct && _productData.value != null) || isLoading) return
        idProduct = id
        isLoading = true

        viewModelScope.launch {
            val detailProduct = runCatching { ApiClient.apiProduct.getDetailProduct(id) }.getOrNull()

            detailProduct?.let { _productData.postValue(it) }
        }
    }
}
