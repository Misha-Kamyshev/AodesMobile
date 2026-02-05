package com.example.aodes.data.sealed

import com.example.aodes.data.model.DataCatalogRecyclerHome
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.data.model.DataDiscountRecyclerHome
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.example.aodes.data.model.DataVideosRecyclerHome

sealed class SealedHomeFragment {
    object Header : SealedHomeFragment()
    data class Categories(val items: List<DataCatalogRecyclerHome>) : SealedHomeFragment()
    data class Discount(val items: List<DataDiscountRecyclerHome>) : SealedHomeFragment()
    data class Popular(val items: List<DataPopularRecyclerHome>) : SealedHomeFragment()
    object Dealers : SealedHomeFragment()
    data class Videos(val items: List<DataVideosRecyclerHome>) : SealedHomeFragment()
    data class Events(val items: List<DataEventRecyclerHome>) : SealedHomeFragment()
    object Contacts : SealedHomeFragment()
}