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

    private var isLoading = false
    private var isNextData = true
    private var nextCursor: DataLastPart? = null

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
}
