package com.example.aodes.ui.fragments

import androidx.fragment.app.Fragment

interface FragmentNavigator {
    fun openDetailFragment(fragment: Fragment)
    fun openCatalog()
//    fun openDealer()
}