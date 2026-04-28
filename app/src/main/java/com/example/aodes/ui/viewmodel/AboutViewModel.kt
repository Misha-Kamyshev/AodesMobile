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
                async { runCatching { ApiClient.apiVideo.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiNews.getNewsLatest() }.getOrNull() }

            val adapterList = mutableListOf<SealedAboutFragment>()

            adapterList.add(SealedAboutFragment.Header)
            adapterList.add(SealedAboutFragment.BrandHistory)
            adapterList.add(SealedAboutFragment.Production)
            adapterList.add(SealedAboutFragment.AodesRussia)
            adapterList.add(SealedAboutFragment.MarketLeader)
            adapterList.add(SealedAboutFragment.MissionValues)
            adapterList.add(SealedAboutFragment.ProductAdvantages)
            adapterList.add(SealedAboutFragment.Dealers)
            videosDeferred.await()?.let { adapterList.add(SealedAboutFragment.Videos(it)) }
            newsDeferred.await()?.let { adapterList.add(SealedAboutFragment.News(it)) }
            adapterList.add(SealedAboutFragment.Contacts)

            _aboutData.postValue(adapterList)
        }
    }
}
