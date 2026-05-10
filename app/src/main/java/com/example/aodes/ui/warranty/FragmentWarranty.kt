package com.example.aodes.ui.warranty

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.theme.AodesTheme

class FragmentWarranty : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                AodesTheme {
                    WarrantyScreen {
                        (activity as FragmentNavigator).openDetailFragment(
                            FragmentPrivacy()
                        )
                    }
                }
            }
        }
    }
}
