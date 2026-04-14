package com.example.aodes.ui.menu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import com.example.aodes.data.sealed.SealedMenuItem
import com.example.aodes.ui.about.FragmentAbout
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.fragments.FragmentContacts
import com.example.aodes.ui.dealers.FragmentDealers
import com.example.aodes.ui.fragments.FragmentParts
import com.example.aodes.ui.fragments.FragmentPolicy
import com.example.aodes.ui.fragments.FragmentWarranty
import com.example.aodes.ui.fragments.FragmentsMaintenanceTips
import com.example.aodes.ui.news.FragmentNews

class FragmentMenu : Fragment() {
    private val menuItem: List<SealedMenuItem> = listOf(
        SealedMenuItem.AboutCompany,
        SealedMenuItem.News,
        SealedMenuItem.Dealers,
        SealedMenuItem.Parts,
        SealedMenuItem.Contacts,
        SealedMenuItem.MaintenanceTips,
        SealedMenuItem.Warranty,
        SealedMenuItem.Policy
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme {
                    MenuScreen(menuItem, ::openMenuItem)
                }
            }
        }
    }

    private fun openMenuItem(item: SealedMenuItem) {
        when (item) {
            SealedMenuItem.AboutCompany -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentAbout()
            )

            SealedMenuItem.News -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentNews()
            )

            SealedMenuItem.Dealers -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentDealers()
            )

            SealedMenuItem.Parts -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentParts()
            )

            SealedMenuItem.Contacts -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentContacts()
            )

            SealedMenuItem.MaintenanceTips -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentsMaintenanceTips()
            )

            SealedMenuItem.Warranty -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentWarranty()
            )

            SealedMenuItem.Policy -> (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentPolicy()
            )
        }
    }
}
