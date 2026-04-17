package com.example.aodes.data.sealed

import com.example.aodes.data.model.home.DataVideosRecyclerHome
import com.example.aodes.data.model.news.DataNews

sealed class SealedAboutFragment {
    object Header : SealedAboutFragment()
    object BrandHistory : SealedAboutFragment()
    object Production : SealedAboutFragment()
    object AodesRussia : SealedAboutFragment()
    object MarketLeader : SealedAboutFragment()
    object MissionValues : SealedAboutFragment()
    object ProductAdvantages : SealedAboutFragment()
    object Dealers : SealedAboutFragment()
    data class Videos(val items: List<DataVideosRecyclerHome>) : SealedAboutFragment()
    data class News(val items: List<DataNews>) : SealedAboutFragment()
    object Contacts : SealedAboutFragment()
}
