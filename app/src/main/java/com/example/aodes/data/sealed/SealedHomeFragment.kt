package com.example.aodes.data.sealed

import com.example.aodes.data.model.DataCatalogMenu
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.data.model.DataPopularRecyclerHome

sealed class SealedHomeFragment {
    object Header : SealedHomeFragment()
    data class Categories(val items: List<DataCatalogMenu>) : SealedHomeFragment()
    data class News(val items: List<DataNewsRecyclerHome>) : SealedHomeFragment()
//    data class Popular(val items: List<DataPopularRecyclerHome>) : SealedHomeFragment()
//    object Dealers : SealedHomeFragment()
//    data class Events(val items: List<DataEventRecyclerHome>) : SealedHomeFragment()
}