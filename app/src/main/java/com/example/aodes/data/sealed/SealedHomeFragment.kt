package com.example.aodes.data.sealed

import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.data.model.catalog.DataCategoryFragment
import com.example.aodes.data.model.home.DataDiscount
import com.example.aodes.data.model.home.DataPopular
import com.example.aodes.data.model.home.DataVideosRecyclerHome
import com.example.aodes.data.model.news.DataNews

sealed class SealedHomeFragment {
    object Header : SealedHomeFragment()
    data class Categories(val items: List<DataCategoryFragment>) : SealedHomeFragment()
    data class Discount(val items: List<DataDiscount>) : SealedHomeFragment()
    data class Popular(val items: List<DataCatalog>) : SealedHomeFragment()
    object Dealers : SealedHomeFragment()
    data class Videos(val items: List<DataVideosRecyclerHome>) : SealedHomeFragment()
    data class News(val items: List<DataNews>) : SealedHomeFragment()
    object Contacts : SealedHomeFragment()
}
