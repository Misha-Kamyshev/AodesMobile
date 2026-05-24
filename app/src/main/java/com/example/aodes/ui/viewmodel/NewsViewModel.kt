package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    private val _uiState = MutableLiveData<UiState<List<DataNews>>>(UiState.Idle)
    val uiState: LiveData<UiState<List<DataNews>>> = _uiState

    fun loadData(force: Boolean = false) {
        if (!force && (_uiState.value is UiState.Success || _uiState.value is UiState.Loading)) {
            return
        }
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            val newsList = runCatching { ApiClient.apiNews.getNews() }.getOrNull()
            _uiState.postValue(newsList?.let { UiState.Success(it) } ?: UiState.Error)
        }
    }
}
