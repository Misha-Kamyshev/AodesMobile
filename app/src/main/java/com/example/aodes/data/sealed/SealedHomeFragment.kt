package com.example.aodes.data.sealed

import com.example.aodes.data.model.home.DataCatalogRecyclerHome
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.data.model.home.DataDiscountRecyclerHome
import com.example.aodes.data.model.home.DataPopularRecyclerHome
import com.example.aodes.data.model.home.DataVideosRecyclerHome

sealed class SealedHomeFragment {
    object Header : SealedHomeFragment()
    data class Categories(val items: List<DataCatalogRecyclerHome>) : SealedHomeFragment()
    data class Discount(val items: List<DataDiscountRecyclerHome>) : SealedHomeFragment()
    data class Popular(val items: List<DataPopularRecyclerHome>) : SealedHomeFragment()
    object Dealers : SealedHomeFragment()
    data class Videos(val items: List<DataVideosRecyclerHome>) : SealedHomeFragment()
    data class News(val items: List<DataNews>) : SealedHomeFragment()
    object Contacts : SealedHomeFragment()
}