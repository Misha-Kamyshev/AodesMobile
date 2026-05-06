package com.example.aodes.ui.policy

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.PolicyViewModel

class FragmentPolicy : Fragment() {
    private val viewModel: PolicyViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewModel.loadData()
        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val data by viewModel.policyData.observeAsState(null)
                AodesTheme {
                    data?.let { PolicyScreen(it.blocks, "редакция от 10.03.2026") }
                }
            }
        }
    }
}
