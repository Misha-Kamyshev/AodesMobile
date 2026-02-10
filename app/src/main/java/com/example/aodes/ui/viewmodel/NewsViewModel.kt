package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.news.DataNews
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val _newsData = MutableLiveData<List<DataNews>>()
    val newsData: LiveData<List<DataNews>> = _newsData

    fun loadData() {
        if (_newsData.value != null) return

        viewModelScope.launch {
             val newsList = runCatching { ApiClient.apiService.getNews() }.getOrNull()

            newsList?.let { _newsData.postValue(it) }
        }
    }
}