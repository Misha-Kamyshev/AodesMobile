package com.example.aodes.data.sealed

import com.example.aodes.data.model.home.DataVideosRecyclerHome
import com.example.aodes.data.model.news.DataNews

sealed class SealedGeneralViewModel : InterfaceHomeFragment, InterfaceAboutFragment {
    object Dealers : SealedGeneralViewModel()
    data class Videos(val items: List<DataVideosRecyclerHome>) : SealedGeneralViewModel()
    data class News(val items: List<DataNews>) : SealedGeneralViewModel()
    object Contacts : SealedGeneralViewModel()
}
