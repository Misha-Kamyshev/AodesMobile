package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.utils.processingDate
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val _uiState = MutableLiveData<UiState<List<SealedHomeFragment>>>(UiState.Idle)
    val uiState: LiveData<UiState<List<SealedHomeFragment>>> = _uiState

    fun loadData(force: Boolean = false) {
        if (!force && (_uiState.value is UiState.Success || _uiState.value is UiState.Loading)) {
            return
        }
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val categoryDeferred =
                async { runCatching { ApiClient.apiCatalog.getCategories() }.getOrNull() }
            val discountDeferred =
                async { runCatching { ApiClient.apiNews.getDiscount() }.getOrNull() }
            val popularDeferred =
                async { runCatching { ApiClient.apiCatalog.getPopular() }.getOrNull() }
            val videosDeferred =
                async { runCatching { ApiClient.apiVideo.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiNews.getNewsLatest() }.getOrNull() }

            val categories = categoryDeferred.await()
            val discount = discountDeferred.await()
            val popular = popularDeferred.await()
            val videos = videosDeferred.await()
            val news = newsDeferred.await()

            if (
                categories == null &&
                discount == null &&
                popular == null &&
                videos == null &&
                news == null
            ) {
                _uiState.postValue(UiState.Error)
                return@launch
            }

            val adapterList = mutableListOf<SealedHomeFragment>()
            adapterList.add(SealedHomeFragment.Header)
            categories?.takeIf { it.isNotEmpty() }?.let {
                adapterList.add(SealedHomeFragment.Categories(it))
            }
            discount?.takeIf { it.isNotEmpty() }?.let {
                adapterList.add(SealedHomeFragment.Discount(it))
            }
            popular?.takeIf { it.isNotEmpty() }?.let {
                adapterList.add(SealedHomeFragment.Popular(processingDate(it)))
            }
            adapterList.add(SealedHomeFragment.Dealers)
            videos?.takeIf { it.isNotEmpty() }?.let { adapterList.add(SealedHomeFragment.Videos(it)) }
            news?.takeIf { it.isNotEmpty() }?.let { adapterList.add(SealedHomeFragment.News(it)) }
            adapterList.add(SealedHomeFragment.Contacts)

            _uiState.postValue(UiState.Success(adapterList))
        }
    }
}
