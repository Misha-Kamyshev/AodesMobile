package com.example.aodes.ui.main

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.aodes.databinding.ActivityMainBinding
import com.example.aodes.ui.category.FragmentCategory
import com.example.aodes.ui.home.FragmentHome
import com.example.aodes.ui.menu.FragmentMenu
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.dealers.FragmentDealers
import com.example.aodes.ui.news.FragmentNews
import com.example.aodes.ui.main.components.BottomBarView
import com.example.aodes.ui.viewmodel.NavigationViewModel

class MainActivity : AppCompatActivity(), FragmentNavigator {
    private lateinit var binding: ActivityMainBinding
    private val navigationViewModel: NavigationViewModel by viewModels()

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

        if (savedInstanceState == null) {
            openMainFragment("HOME", FragmentHome())
        } else {
            restoreStacks()
        }

        setupBackHandling()
    }

    private fun restoreStacks() {
        val fragments = supportFragmentManager.fragments

        navigationViewModel.mainStack.clear()
        navigationViewModel.detailStack.clear()

        fragments.forEach { fragment ->
            val tag = fragment.tag ?: return@forEach
            when {
                tag.startsWith("DETAIL_") -> navigationViewModel.detailStack.add(fragment)
                tag in ROOT_TAGS -> navigationViewModel.mainStack.add(tag)
            }
        }

        val transaction = supportFragmentManager.beginTransaction()
        fragments.forEach { fragment ->
            if (!fragment.isHidden) {
                transaction.hide(fragment)
            }
        }

        val topFragment = navigationViewModel.detailStack.lastOrNull()
            ?: navigationViewModel.mainStack.lastOrNull()?.let(supportFragmentManager::findFragmentByTag)

        topFragment?.let(transaction::show)
        transaction.commitNow()

        if (navigationViewModel.detailStack.isEmpty()) {
            syncBottomBarSelection()
        } else {
            binding.bottomBar.changeDetailFragment()
        }
    }

    private fun initBottomBar() {
        binding.bottomBar.onItemSelected = { item ->
            when (item) {
                BottomBarView.Item.HOME -> openMainFragment("HOME", FragmentHome())
                BottomBarView.Item.NEWS -> openMainFragment("NEWS", FragmentNews())
                BottomBarView.Item.CATALOG -> openMainFragment("CATEGORY", FragmentCategory())
                BottomBarView.Item.MENU -> openMainFragment("MENU", FragmentMenu())
            }
        }
    }

    private fun syncBottomBarSelection(tag: String? = navigationViewModel.mainStack.lastOrNull()) {
        when (tag) {
            "HOME" -> binding.bottomBar.setSelectedItem(BottomBarView.Item.HOME)
            "NEWS" -> binding.bottomBar.setSelectedItem(BottomBarView.Item.NEWS)
            "CATEGORY" -> binding.bottomBar.setSelectedItem(BottomBarView.Item.CATALOG)
            "MENU" -> binding.bottomBar.setSelectedItem(BottomBarView.Item.MENU)
        }
    }

    private fun handleBack(): Boolean {
        if (navigationViewModel.detailStack.isNotEmpty()) {
            val fragment =
                navigationViewModel.detailStack.removeAt(navigationViewModel.detailStack.lastIndex)
            supportFragmentManager.beginTransaction()
                .remove(fragment)
                .commitNow()

            val previousFragment = navigationViewModel.detailStack.lastOrNull()
                ?: navigationViewModel.mainStack.lastOrNull()?.let(supportFragmentManager::findFragmentByTag)

            previousFragment?.let {
                supportFragmentManager.beginTransaction()
                    .show(it)
                    .commitNow()
            }

            if (navigationViewModel.detailStack.isEmpty()) {
                syncBottomBarSelection()
            } else {
                binding.bottomBar.changeDetailFragment()
            }
            return true
        }

        if (navigationViewModel.mainStack.size > 1) {
            val currentTag =
                navigationViewModel.mainStack.removeAt(navigationViewModel.mainStack.lastIndex)
            val previousTag = navigationViewModel.mainStack.last()

            val transaction = supportFragmentManager.beginTransaction()
            supportFragmentManager.findFragmentByTag(currentTag)?.let(transaction::hide)
            supportFragmentManager.findFragmentByTag(previousTag)?.let(transaction::show)
            transaction.commitNow()

            syncBottomBarSelection(previousTag)
            return true
        }

        return false
    }

    private fun clearDetailStack() {
        if (navigationViewModel.detailStack.isEmpty()) return

        val transaction = supportFragmentManager.beginTransaction()
        navigationViewModel.detailStack.forEach(transaction::remove)
        transaction.commitNow()

        navigationViewModel.detailStack.clear()
    }

    private fun openMainFragment(tag: String, fragment: Fragment) {
        clearDetailStack()

        val transaction = supportFragmentManager.beginTransaction()

        navigationViewModel.mainStack.lastOrNull()?.let { currentTag ->
            supportFragmentManager.findFragmentByTag(currentTag)?.let(transaction::hide)
        }

        val existing = supportFragmentManager.findFragmentByTag(tag)
        if (existing != null) {
            transaction.show(existing)
        } else {
            transaction.add(binding.fragmentContainer.id, fragment, tag)
        }

        transaction.commitNow()

        navigationViewModel.mainStack.remove(tag)
        navigationViewModel.mainStack.add(tag)

        syncBottomBarSelection(tag)
    }

    override fun openDetailFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()

        supportFragmentManager.fragments
            .firstOrNull { it.isVisible }
            ?.let(transaction::hide)

        transaction.add(
            binding.fragmentContainer.id,
            fragment,
            "DETAIL_${navigationViewModel.detailStack.size}"
        ).commitNow()

        navigationViewModel.detailStack.add(fragment)
        binding.bottomBar.changeDetailFragment()
    }

    override fun openCatalog() {
        openMainFragment("CATEGORY", FragmentCategory())
    }

    override fun openDealer() {
        openDetailFragment(FragmentDealers())
    }

    private fun setupBackHandling() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (!handleBack()) {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    companion object {
        private val ROOT_TAGS = setOf("HOME", "NEWS", "CATEGORY", "MENU")
    }
}
