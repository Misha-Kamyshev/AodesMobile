package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.parts.DataLastPart
import com.example.aodes.data.model.parts.DataPart
import kotlinx.coroutines.launch

class PartsViewModel : ViewModel() {
    private val _partsData = MutableLiveData<List<DataPart>>(emptyList())
    val partsData: LiveData<List<DataPart>> = _partsData

    private val _searchData = MutableLiveData<List<DataPart>>(emptyList())
    val searchData: LiveData<List<DataPart>> = _searchData

    private var isLoading = false
    private var isNextData = true
    private var nextCursor: DataLastPart? = null

    private var searchIsLoading = false
    private var searchIsNextData = true
    private var searchNextCursor: DataLastPart? = null
    private var currentSearchQuery: String? = null

    fun loadFirstPage() {
        if (_partsData.value?.isNotEmpty() == true) return
        loadNextPage()
    }

    fun loadNextPage() {
        if (isLoading || !isNextData) return

        viewModelScope.launch {
            isLoading = true

            val partsList = runCatching {
                ApiClient.apiParts.getParts(
                    limit = 50,
                    lastId = nextCursor?.idPart,
                    lastName = nextCursor?.namePart
                )
            }.getOrNull()

            partsList?.let {
                val currentItems = _partsData.value.orEmpty()
                _partsData.value = currentItems + it.items

                nextCursor = it.lastPart
                isNextData = it.isNextData
            }

            isLoading = false
        }
    }

    fun startSearch(query: String) {
        if (currentSearchQuery == query && _searchData.value?.isNotEmpty() == true) return

        currentSearchQuery = query
        searchNextCursor = null
        searchIsNextData = true
        _searchData.value = emptyList()

        loadNextSearchPage()
    }

    fun loadNextSearchPage() {
        if (currentSearchQuery.isNullOrEmpty()) return
        if (searchIsLoading || !searchIsNextData) return

        viewModelScope.launch {
            searchIsLoading = true

            val partsList = runCatching {
                ApiClient.apiParts.getPartsSearch(
                    limit = 100,
                    lastId = searchNextCursor?.idPart,
                    lastName = searchNextCursor?.namePart,
                    query = currentSearchQuery!!
                )
            }.getOrNull()

            partsList?.let {
                val currentItems = _searchData.value.orEmpty()
                _searchData.value = currentItems + it.items

                searchNextCursor = it.lastPart
                searchIsNextData = it.isNextData
            }

            searchIsLoading = false
        }
    }

    fun clearSearch() {
        currentSearchQuery = ""
        _searchData.value = emptyList()
        searchNextCursor = null
        searchIsNextData = true
    }
}
