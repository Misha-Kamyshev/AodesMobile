package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedAboutFragment
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class AboutViewModel : ViewModel() {
    private val _uiState =
        MutableLiveData<UiState<List<SealedAboutFragment>>>(UiState.Idle)
    val uiState: LiveData<UiState<List<SealedAboutFragment>>> = _uiState

    fun loadData(force: Boolean = false) {
        if (!force && (_uiState.value is UiState.Success || _uiState.value is UiState.Loading)) {
            return
        }
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val videosDeferred =
                async { runCatching { ApiClient.apiVideo.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiNews.getNewsLatest() }.getOrNull() }

            val videos = videosDeferred.await()
            val news = newsDeferred.await()

            if (videos == null && news == null) {
                _uiState.postValue(UiState.Error)
                return@launch
            }

            val adapterList = mutableListOf<SealedAboutFragment>()
            adapterList.add(SealedAboutFragment.Header)
            adapterList.add(SealedAboutFragment.BrandHistory)
            adapterList.add(SealedAboutFragment.Production)
            adapterList.add(SealedAboutFragment.AodesRussia)
            adapterList.add(SealedAboutFragment.MarketLeader)
            adapterList.add(SealedAboutFragment.MissionValues)
            adapterList.add(SealedAboutFragment.ProductAdvantages)
            adapterList.add(SealedAboutFragment.Dealers)
            videos?.takeIf { it.isNotEmpty() }?.let { adapterList.add(SealedAboutFragment.Videos(it)) }
            news?.takeIf { it.isNotEmpty() }?.let { adapterList.add(SealedAboutFragment.News(it)) }
            adapterList.add(SealedAboutFragment.Contacts)

            _uiState.postValue(UiState.Success(adapterList))
        }
    }
}
