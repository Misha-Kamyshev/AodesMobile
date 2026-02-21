package com.example.aodes.data.sealed

import com.example.aodes.data.model.home.DataCatalogRecyclerHome
import com.example.aodes.data.model.home.DataDiscountRecyclerHome
import com.example.aodes.data.model.home.DataPopularRecyclerHome

sealed class SealedHomeFragment : InterfaceHomeFragment {
    object Header : SealedHomeFragment()
    data class Categories(val items: List<DataCatalogRecyclerHome>) : SealedHomeFragment()
    data class Discount(val items: List<DataDiscountRecyclerHome>) : SealedHomeFragment()
    data class Popular(val items: List<DataPopularRecyclerHome>) : SealedHomeFragment()
}
