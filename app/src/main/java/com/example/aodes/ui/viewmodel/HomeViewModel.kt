package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.home.DataPopularRecyclerHome
import com.example.aodes.data.sealed.SealedHomeFragment
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import java.time.LocalDate

class HomeViewModel : ViewModel() {
    private val _homeData = MutableLiveData<List<SealedHomeFragment>>()
    val homeData: LiveData<List<SealedHomeFragment>> = _homeData

    fun loadData() {
        if (_homeData.value != null) return

        viewModelScope.launch {
            val catalogDeferred =
                async { runCatching { ApiClient.apiService.getCategories() }.getOrNull() }
            val discountDeferred =
                async { runCatching { ApiClient.apiService.getDiscount() }.getOrNull() }
            val popularDeferred =
                async { runCatching { ApiClient.apiService.getPopular() }.getOrNull() }

            val adapterList = mutableListOf<SealedHomeFragment>()
            catalogDeferred.await()?.let { adapterList.add(SealedHomeFragment.Categories(it)) }
            discountDeferred.await()?.let { adapterList.add(SealedHomeFragment.Discount(it)) }
            popularDeferred.await()?.let { adapterList.add(SealedHomeFragment.Popular(processingDate(it))) }

            _homeData.postValue(adapterList)
        }
    }


    fun processingDate(data: List<DataPopularRecyclerHome>): List<DataPopularRecyclerHome> {
        val newData = mutableListOf<DataPopularRecyclerHome>()
        val today = LocalDate.now()

        for (row in data) {
            val discountDate = row.discountDate?.let { LocalDate.parse(it) }

            if (discountDate == null || discountDate.isBefore(today)) {
                newData.add(
                    row.copy(
                        oldPrice = null,
                        discountDate = null,
                        stock = false,
                        specialPrice = false
                    )
                )
            } else {
                newData.add(row)
            }
        }

        return newData
    }
}
