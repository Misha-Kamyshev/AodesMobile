package com.example.aodes.data.sealed

import com.example.aodes.R

sealed class SealedMenuItem {
    object AboutCompany : SealedMenuItem()      // О компании
    object News : SealedMenuItem()              // Новости
    object Dealers : SealedMenuItem()           // Дилеры
    object Parts : SealedMenuItem()             // Запчасти
    object Contacts : SealedMenuItem()          // Контакты
    object MaintenanceTips : SealedMenuItem()   // Советы по ТО
    object Warranty : SealedMenuItem()          // Гарантии
    object Policy : SealedMenuItem()            // Политика

    fun titleRes(): Int = when (this) {
        AboutCompany -> R.string.menu_about_company
        News -> R.string.menu_news
        Dealers -> R.string.menu_dealers
        Parts -> R.string.menu_parts
        Contacts -> R.string.menu_contacts
        MaintenanceTips -> R.string.menu_maintenance_tips
        Warranty -> R.string.menu_warranty
        Policy -> R.string.menu_policy
    }
}
