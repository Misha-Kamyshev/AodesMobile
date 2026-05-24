package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.product.ProductDetailContent
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.utils.processingDate
import kotlinx.coroutines.launch

class ProductDetailViewModel : ViewModel() {
    private var idProduct: Int = -1
    private val _uiState = MutableLiveData<UiState<ProductDetailContent>>(UiState.Idle)
    val uiState: LiveData<UiState<ProductDetailContent>> = _uiState

    fun loadData(id: Int, force: Boolean = false) {
        if (!force && id == idProduct && _uiState.value is UiState.Success) return
        if (!force && _uiState.value is UiState.Loading) return
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            val detailProduct = runCatching { ApiClient.apiProduct.getDetailProduct(id) }.getOrNull()
            val otherProduct = runCatching { ApiClient.apiProduct.getOtherProduct(id) }.getOrNull()

            idProduct = id
            _uiState.postValue(
                detailProduct?.let {
                    UiState.Success(
                        ProductDetailContent(
                            product = it,
                            otherProducts = otherProduct?.let(::processingDate).orEmpty()
                        )
                    )
                } ?: UiState.Error
            )
        }
    }
}
