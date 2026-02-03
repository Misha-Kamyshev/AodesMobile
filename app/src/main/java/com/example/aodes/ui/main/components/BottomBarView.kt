package com.example.aodes.ui.main.components

import com.example.aodes.R
import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.LinearLayout

class BottomBarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {
    enum class Item { HOME, SEARCH, CATALOG, MENU }

    private lateinit var navHome: ImageView
    private lateinit var navSearch: ImageView
    private lateinit var navCatalog: ImageView
    private lateinit var navMenu: ImageView
    lateinit var onItemSelected: ((Item) -> Unit)
    private var currentItem: Item? = null

    init {
        orientation = HORIZONTAL
        inflate(context, R.layout.view_bottom_bar, this)
    }

    override fun onFinishInflate() {
        super.onFinishInflate()

        navHome = findViewById(R.id.nav_home)
        navSearch = findViewById(R.id.nav_search)
        navCatalog = findViewById(R.id.nav_catalog)
        navMenu = findViewById(R.id.nav_menu)

        navHome.setOnClickListener { select(Item.HOME) }
        navSearch.setOnClickListener { select(Item.SEARCH) }
        navCatalog.setOnClickListener { select(Item.CATALOG) }
        navMenu.setOnClickListener { select(Item.MENU) }
    }

    fun select(item: Item) {
        onItemSelected.invoke(item)

        currentItem = item

        navHome.isSelected = item == Item.HOME
        navSearch.isSelected = item == Item.SEARCH
        navCatalog.isSelected = item == Item.CATALOG
        navMenu.isSelected = item == Item.MENU


        animateItem(navHome, item == Item.HOME)
        animateItem(navSearch, item == Item.SEARCH)
        animateItem(navCatalog, item == Item.CATALOG)
        animateItem(navMenu, item == Item.MENU)
    }

    fun changeDetailFragment() {
        navHome.isSelected = false
        navSearch.isSelected = false
        navCatalog.isSelected = false
        navMenu.isSelected = false

        animateItem(navHome, false)
        animateItem(navSearch, false)
        animateItem(navCatalog, false)
        animateItem(navMenu, false)
    }

    fun backFromDetail(item: Item) {
        when (item) {
            Item.CATALOG -> {
                navCatalog.isSelected = true
                animateItem(navCatalog, true)
            }

            Item.SEARCH -> {
                navSearch.isSelected = true
                animateItem(navSearch, true)
            }

            Item.HOME -> {
                navHome.isSelected = true
                animateItem(navHome, true)
            }

            Item.MENU -> {
                navMenu.isSelected = true
                animateItem(navMenu, true)
            }
        }
    }

    private fun animateItem(view: View, selected: Boolean) {
        view.animate()
            .scaleX(if (selected) 1.3f else 1f)
            .scaleY(if (selected) 1.3f else 1f)
            .setDuration(180)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }
}
