package com.example.aodes.ui.category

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
import com.example.aodes.data.model.catalog.DataCategoryFragment
import com.example.aodes.ui.catalog.FragmentCatalog
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.CategoryViewModel

class FragmentCategory : Fragment() {
    private val viewModel: CategoryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewModel.loadData()

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val state by viewModel.uiState.observeAsState(UiState.Loading)

                AodesTheme {
                    UiStateScreen(
                        state = state,
                        onRetry = { viewModel.loadData(force = true) }
                    ) { data ->
                        CategoryScreen(data, ::openCatalog)
                    }
                }
            }
        }
    }

    private fun openCatalog(item: DataCategoryFragment) {
        (activity as? FragmentNavigator)?.openDetailFragment(
            FragmentCatalog.newInstance(item.id, item.name)
        )
    }
}
