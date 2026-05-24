package com.example.aodes.ui.catalog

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
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.product.FragmentProduct
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.CatalogViewModel

class FragmentCatalog : Fragment() {
    private val viewModel: CatalogViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "category_id"
        private const val ARG_TITLE = "item_title"

        fun newInstance(id: Int, title: String): FragmentCatalog {
            val fragment = FragmentCatalog()
            fragment.arguments = Bundle().apply {
                putInt(ARG_ID, id)
                putString(ARG_TITLE, title)
            }
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val categoryId = requireArguments().getInt(ARG_ID)
        val title = requireArguments().getString(ARG_TITLE).orEmpty()
        viewModel.loadData(categoryId)

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val state by viewModel.uiState.observeAsState(UiState.Loading)

                AodesTheme {
                    UiStateScreen(
                        state = state,
                        onRetry = { viewModel.loadData(categoryId, force = true) }
                    ) { data ->
                        CatalogScreen(title, data) { idProduct ->
                            (activity as FragmentNavigator).openDetailFragment(
                                FragmentProduct.newInstance(idProduct)
                            )
                        }
                    }
                }
            }
        }
    }
}
