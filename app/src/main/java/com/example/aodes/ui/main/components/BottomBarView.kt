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
    enum class Item { HOME, NEWS, CATALOG, MENU }

    private lateinit var navHome: ImageView
    private lateinit var navNews: ImageView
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
        navNews = findViewById(R.id.nav_news)
        navCatalog = findViewById(R.id.nav_catalog)
        navMenu = findViewById(R.id.nav_menu)

        navHome.setOnClickListener { select(Item.HOME) }
        navNews.setOnClickListener { select(Item.NEWS) }
        navCatalog.setOnClickListener { select(Item.CATALOG) }
        navMenu.setOnClickListener { select(Item.MENU) }
    }

    fun select(item: Item) {
        onItemSelected.invoke(item)

        currentItem = item

        navHome.isSelected = item == Item.HOME
        navNews.isSelected = item == Item.NEWS
        navCatalog.isSelected = item == Item.CATALOG
        navMenu.isSelected = item == Item.MENU


        animateItem(navHome, item == Item.HOME)
        animateItem(navNews, item == Item.NEWS)
        animateItem(navCatalog, item == Item.CATALOG)
        animateItem(navMenu, item == Item.MENU)
    }

    fun changeDetailFragment() {
        navHome.isSelected = false
        navNews.isSelected = false
        navCatalog.isSelected = false
        navMenu.isSelected = false

        animateItem(navHome, false)
        animateItem(navNews, false)
        animateItem(navCatalog, false)
        animateItem(navMenu, false)
    }

    fun backFromDetail(item: Item) {
        when (item) {
            Item.CATALOG -> {
                navCatalog.isSelected = true
                animateItem(navCatalog, true)
            }

            Item.NEWS -> {
                navNews.isSelected = true
                animateItem(navNews, true)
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
