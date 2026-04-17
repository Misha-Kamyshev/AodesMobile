package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.utils.processingDate
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val _homeData = MutableLiveData<List<SealedHomeFragment>>()
    val homeData: LiveData<List<SealedHomeFragment>> = _homeData

    fun loadData() {
        if (_homeData.value != null) return

        viewModelScope.launch {
            val categoryDeferred =
                async { runCatching { ApiClient.apiService.getCategories() }.getOrNull() }
            val discountDeferred =
                async { runCatching { ApiClient.apiService.getDiscount() }.getOrNull() }
            val popularDeferred =
                async { runCatching { ApiClient.apiService.getPopular() }.getOrNull() }
            val videosDeferred =
                async { runCatching { ApiClient.apiService.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiService.getNewsLatest() }.getOrNull() }

            val adapterList = mutableListOf<SealedHomeFragment>()
            adapterList.add(SealedHomeFragment.Header)
            categoryDeferred.await()?.let { adapterList.add(SealedHomeFragment.Categories(it)) }
            discountDeferred.await()?.let { adapterList.add(SealedHomeFragment.Discount(it)) }
            popularDeferred.await()?.let { adapterList.add(SealedHomeFragment.Popular(processingDate(it))) }
            adapterList.add(SealedHomeFragment.Dealers)
            videosDeferred.await()?.let { adapterList.add(SealedHomeFragment.Videos(it)) }
            newsDeferred.await()?.let { adapterList.add(SealedHomeFragment.News(it)) }
            adapterList.add(SealedHomeFragment.Contacts)

            _homeData.postValue(adapterList)
        }
    }
}
