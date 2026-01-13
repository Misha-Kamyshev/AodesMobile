package com.example.aodes.ui.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.aodes.databinding.ActivityMainBinding
import com.example.aodes.ui.fragments.FragmentCart
import com.example.aodes.ui.fragments.FragmentCatalog
import com.example.aodes.ui.fragments.FragmentCatalogSub
import com.example.aodes.ui.fragments.FragmentHome
import com.example.aodes.ui.fragments.FragmentMenu
import com.example.aodes.ui.fragments.FragmentNavigator
import com.example.aodes.ui.fragments.FragmentSearch
import com.example.aodes.ui.main.components.BottomBarView

class MainActivity : AppCompatActivity(), FragmentNavigator {
    private lateinit var binding: ActivityMainBinding

    private lateinit var homeFragment: FragmentHome
    private lateinit var searchFragment: FragmentSearch
    private lateinit var catalogFragment: FragmentCatalog
    private lateinit var cartFragment: FragmentCart
    private lateinit var menuFragment: FragmentMenu

    private var activeFragment: Fragment? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initFragments()
        initBottomBar()

        if (savedInstanceState != null) {
            val activeTag = savedInstanceState.getString("ACTIVE_FRAGMENT")
            activeFragment = homeFragment

            when (activeTag) {
                "SEARCH" -> {
                    binding.bottomBar.select(BottomBarView.Item.SEARCH)
                }

                "CATALOG" -> {
                    binding.bottomBar.select(BottomBarView.Item.CATALOG)
                }

                "CART" -> {
                    binding.bottomBar.select(BottomBarView.Item.CART)
                }

                "MENU" -> {
                    binding.bottomBar.select(BottomBarView.Item.MENU)
                }

                else -> {
                    binding.bottomBar.select(BottomBarView.Item.HOME)
                }
            }
        } else {
            activeFragment = homeFragment
            binding.bottomBar.select(BottomBarView.Item.HOME)
        }
    }

    private fun initFragments() {
        supportFragmentManager.fragments.forEach { fragment ->
            supportFragmentManager.beginTransaction().remove(fragment).commitNow()
        }

        homeFragment = FragmentHome()
        searchFragment = FragmentSearch()
        catalogFragment = FragmentCatalog()
        cartFragment = FragmentCart()
        menuFragment = FragmentMenu()

        supportFragmentManager.beginTransaction()
            .add(binding.fragmentContainer.id, homeFragment, "HOME")
            .add(binding.fragmentContainer.id, searchFragment, "SEARCH").hide(searchFragment)
            .add(binding.fragmentContainer.id, catalogFragment, "CATALOG").hide(catalogFragment)
            .add(binding.fragmentContainer.id, cartFragment, "CART").hide(cartFragment)
            .add(binding.fragmentContainer.id, menuFragment, "MENU").hide(menuFragment)
            .commit()

        activeFragment = homeFragment
    }

    private fun initBottomBar() {
        binding.bottomBar.onItemSelected = { item ->
            when (item) {
                BottomBarView.Item.HOME -> show(homeFragment)
                BottomBarView.Item.SEARCH -> show(searchFragment)
                BottomBarView.Item.CATALOG -> show(catalogFragment)
                BottomBarView.Item.CART -> show(cartFragment)
                BottomBarView.Item.MENU -> show(menuFragment)
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(
            "ACTIVE_FRAGMENT", when (activeFragment) {
                homeFragment -> "HOME"
                searchFragment -> "SEARCH"
                catalogFragment -> "CATALOG"
                cartFragment -> "CART"
                menuFragment -> "MENU"
                else -> "HOME"
            }
        )
    }

    private fun show(fragment: Fragment) {
        if (activeFragment == fragment) return

        supportFragmentManager.beginTransaction()
            .hide(activeFragment!!)
            .show(fragment)
            .commit()

        activeFragment = fragment
    }

    override fun navigateToCatalogItem(id: Int, title: String) {
        val detailFragment = FragmentCatalogSub.newInstance(id, title)
        supportFragmentManager.beginTransaction()
            .hide(activeFragment!!)
            .add(binding.fragmentContainer.id, detailFragment, "CATALOG_SUB")
            .addToBackStack("catalog_detail")
            .commit()
    }
}
