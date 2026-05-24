package com.example.aodes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.parts.DataLastPart
import com.example.aodes.data.model.parts.DataPart
import com.example.aodes.ui.common.state.UiState
import kotlinx.coroutines.launch

class PartsViewModel : ViewModel() {
    private val _partsData = MutableLiveData<List<DataPart>>(emptyList())
    val partsData: LiveData<List<DataPart>> = _partsData

    private val _searchData = MutableLiveData<List<DataPart>>(emptyList())
    val searchData: LiveData<List<DataPart>> = _searchData

    private val _partsUiState = MutableLiveData<UiState<List<DataPart>>>(UiState.Idle)
    val partsUiState: LiveData<UiState<List<DataPart>>> = _partsUiState

    private val _searchUiState =
        MutableLiveData<UiState<List<DataPart>>>(UiState.Success(emptyList()))
    val searchUiState: LiveData<UiState<List<DataPart>>> = _searchUiState

    private var isLoading = false
    private var isNextData = true
    private var nextCursor: DataLastPart? = null

    private var searchIsLoading = false
    private var searchIsNextData = true
    private var searchNextCursor: DataLastPart? = null
    private var currentSearchQuery: String? = null

    fun loadFirstPage(force: Boolean = false) {
        if (force) {
            nextCursor = null
            isNextData = true
            _partsData.value = emptyList()
            _partsUiState.value = UiState.Loading
        } else if (_partsData.value?.isNotEmpty() == true) {
            return
        }

        loadNextPage()
    }

    fun loadNextPage() {
        if (isLoading || !isNextData) return

        viewModelScope.launch {
            isLoading = true

            val currentItems = _partsData.value.orEmpty()
            if (currentItems.isEmpty()) {
                _partsUiState.postValue(UiState.Loading)
            }

            val partsList = runCatching {
                ApiClient.apiParts.getParts(
                    limit = 50,
                    lastId = nextCursor?.idPart,
                    lastName = nextCursor?.namePart
                )
            }.getOrNull()

            if (partsList != null) {
                val updatedItems = currentItems + partsList.items
                _partsData.value = updatedItems
                _partsUiState.value = UiState.Success(updatedItems)
                nextCursor = partsList.lastPart
                isNextData = partsList.isNextData
            } else if (currentItems.isEmpty()) {
                _partsUiState.value = UiState.Error
            }

            isLoading = false
        }
    }

    fun startSearch(query: String, force: Boolean = false) {
        if (!force && currentSearchQuery == query && _searchData.value?.isNotEmpty() == true) return

        currentSearchQuery = query
        searchNextCursor = null
        searchIsNextData = true
        _searchData.value = emptyList()
        _searchUiState.value = UiState.Loading

        loadNextSearchPage()
    }

    fun loadNextSearchPage() {
        if (currentSearchQuery.isNullOrEmpty()) return
        if (searchIsLoading || !searchIsNextData) return

        viewModelScope.launch {
            searchIsLoading = true

            val currentItems = _searchData.value.orEmpty()
            if (currentItems.isEmpty()) {
                _searchUiState.postValue(UiState.Loading)
            }

            val partsList = runCatching {
                ApiClient.apiParts.getPartsSearch(
                    limit = 100,
                    lastId = searchNextCursor?.idPart,
                    lastName = searchNextCursor?.namePart,
                    query = currentSearchQuery!!
                )
            }.getOrNull()

            if (partsList != null) {
                val updatedItems = currentItems + partsList.items
                _searchData.value = updatedItems
                _searchUiState.value = UiState.Success(updatedItems)
                searchNextCursor = partsList.lastPart
                searchIsNextData = partsList.isNextData
            } else if (currentItems.isEmpty()) {
                _searchUiState.value = UiState.Error
            }

            searchIsLoading = false
        }
    }

    fun clearSearch() {
        currentSearchQuery = ""
        _searchData.value = emptyList()
        searchNextCursor = null
        searchIsNextData = true
        _searchUiState.value = UiState.Success(emptyList())
    }
}
