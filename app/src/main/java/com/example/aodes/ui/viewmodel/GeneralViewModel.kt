package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedGeneralViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class GeneralViewModel : ViewModel() {
    private val _generalData = MutableLiveData<List<SealedGeneralViewModel>>()
    val generalData: LiveData<List<SealedGeneralViewModel>> = _generalData

    fun loadData() {
        if (_generalData.value != null) return

        viewModelScope.launch {
            val videosDeferred =
                async { runCatching { ApiClient.apiService.getVideos() }.getOrNull() }
            val newsDeferred =
                async { runCatching { ApiClient.apiService.getNewsLatest() }.getOrNull() }

            val adapterList = mutableListOf<SealedGeneralViewModel>()

            videosDeferred.await()?.let { adapterList.add(SealedGeneralViewModel.Videos(it)) }
            newsDeferred.await()?.let { adapterList.add(SealedGeneralViewModel.News(it)) }

            _generalData.postValue(adapterList)
        }
    }
}
