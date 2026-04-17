package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedAboutFragment
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class AboutViewModel : ViewModel() {
    private val _aboutData = MutableLiveData<List<SealedAboutFragment>>()
    val aboutData: LiveData<List<SealedAboutFragment>> = _aboutData

    fun loadData() {
        if (_aboutData.value != null) return

        viewModelScope.launch {
            val videosDeferred =
                async { runCatching { ApiClient.apiService.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiService.getNewsLatest() }.getOrNull() }

            val adapterList = mutableListOf<SealedAboutFragment>()

            videosDeferred.await()?.let { adapterList.add(SealedAboutFragment.Videos(it)) }
            newsDeferred.await()?.let { adapterList.add(SealedAboutFragment.News(it)) }

            _aboutData.postValue(adapterList)
        }
    }
}
