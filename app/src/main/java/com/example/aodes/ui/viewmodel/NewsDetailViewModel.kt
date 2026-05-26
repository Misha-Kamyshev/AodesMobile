package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.news.DataDetailNews
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.launch

class NewsDetailViewModel : ViewModel() {
    private var idNews: Int = -1
    private val _uiState = MutableLiveData<UiState<DataDetailNews>>(UiState.Idle)
    val uiState: LiveData<UiState<DataDetailNews>> = _uiState

    fun loadData(id: Int, force: Boolean = false) {
        if (!force && id == idNews && _uiState.value is UiState.Success) return
        if (!force && _uiState.value is UiState.Loading) return
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            val detailNews = runCatching { ApiClient.apiNews.getDetailNews(id) }.getOrNull()

            idNews = id
            _uiState.postValue(
                detailNews?.let {
                    UiState.Success(detailNews)
                } ?: UiState.Error
            )
        }
    }
}
