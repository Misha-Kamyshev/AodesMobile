package com.example.aodes.ui.fragments

import androidx.fragment.app.Fragment
import com.example.aodes.data.model.DataCatalogSub

interface FragmentNavigator {
    fun openDetailFragment(fragment: Fragment)
}