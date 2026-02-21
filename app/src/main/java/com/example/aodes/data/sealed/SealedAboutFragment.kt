package com.example.aodes.data.sealed

sealed class SealedAboutFragment : InterfaceAboutFragment {
    object Header : SealedAboutFragment()
    object BrandHistory : SealedAboutFragment()
    object Production : SealedAboutFragment()
    object AodesRussia : SealedAboutFragment()
    object MarketLeader : SealedAboutFragment()
    object MissionValues : SealedAboutFragment()
    object ProductAdvantages : SealedAboutFragment()
}
