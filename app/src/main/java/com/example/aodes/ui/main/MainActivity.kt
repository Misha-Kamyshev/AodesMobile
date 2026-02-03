package com.example.aodes.ui.main

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.aodes.databinding.ActivityMainBinding
import com.example.aodes.ui.fragments.FragmentCart
import com.example.aodes.ui.fragments.FragmentCatalog
import com.example.aodes.ui.fragments.FragmentHome
import com.example.aodes.ui.fragments.FragmentMenu
import com.example.aodes.ui.fragments.FragmentNavigator
import com.example.aodes.ui.fragments.FragmentSearch
import com.example.aodes.ui.main.components.BottomBarView

class MainActivity : AppCompatActivity(), FragmentNavigator {
    private lateinit var binding: ActivityMainBinding
    private val rootFragments = mutableMapOf<String, Fragment>()
    private var activeFragmentTag: String = "HOME"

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

        initBottomBar()
        setupBackHandling()

        if (savedInstanceState == null) {
            initRootFragments()
            binding.bottomBar.select(BottomBarView.Item.HOME)
        } else {
            restoreRootFragments()
            activeFragmentTag = savedInstanceState.getString("ACTIVE_FRAGMENT") ?: "HOME"
        }
    }

    private fun initRootFragments() {
        val fragmentTags = listOf(
            "HOME" to FragmentHome(),
            "SEARCH" to FragmentSearch(),
            "CATALOG" to FragmentCatalog(),
            "CART" to FragmentCart(),
            "MENU" to FragmentMenu()
        )

        fragmentTags.forEach { (tag, fragment) ->
            rootFragments[tag] = fragment
            supportFragmentManager.beginTransaction()
                .add(binding.fragmentContainer.id, fragment, tag)
                .apply { if (tag != "HOME") hide(fragment) }
                .commit()
        }
    }

    private fun restoreRootFragments() {
        listOf("HOME", "SEARCH", "CATALOG", "CART", "MENU").forEach { tag ->
            supportFragmentManager.findFragmentByTag(tag)?.let {
                rootFragments[tag] = it
            }
        }
    }

    private fun initBottomBar() {
        binding.bottomBar.onItemSelected = { item ->
            val tag = item.name
            showRootFragment(tag)
        }
    }

    private fun showRootFragment(tag: String) {
        removeAllDetailFragments()

        val oldFragment = rootFragments[activeFragmentTag] ?: return
        val newFragment = rootFragments[tag] ?: return

        val ft = supportFragmentManager.beginTransaction()

        if (activeFragmentTag != tag) {
            ft.hide(oldFragment)
        }

        ft.show(newFragment)
            .commit()

        activeFragmentTag = tag
    }


    private fun removeAllDetailFragments() {
        val fm = supportFragmentManager
        for (fragment in fm.fragments) {
            if (fragment.tag?.startsWith("DETAIL_") == true) {
                fm.beginTransaction().remove(fragment).commitNow()
            }
        }
    }

    override fun openDetailFragment(fragment: Fragment) {
        val uniqueTag = "DETAIL_${System.currentTimeMillis()}"

        supportFragmentManager.beginTransaction()
            .hide(rootFragments[activeFragmentTag]!!)
            .add(binding.fragmentContainer.id, fragment, uniqueTag)
            .addToBackStack(uniqueTag)
            .commit()

        binding.bottomBar.changeDetailFragment()
    }

    override fun openCatalog() {
        binding.bottomBar.select(BottomBarView.Item.CATALOG)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("ACTIVE_FRAGMENT", activeFragmentTag)
    }

    private fun setupBackHandling() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val fm = supportFragmentManager
                if (fm.backStackEntryCount > 0) {
                    fm.popBackStack()

                    rootFragments[activeFragmentTag]?.let { root ->
                        fm.beginTransaction().show(root).commitNow()
                    }

                    binding.bottomBar.backFromDetail(BottomBarView.Item.valueOf(activeFragmentTag))
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }
}
