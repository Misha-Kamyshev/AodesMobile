package com.example.aodes.ui.product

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
import com.example.aodes.ui.policy.FragmentAgreement
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.ProductDetailViewModel
import com.example.aodes.ui.warranty.FragmentWarranty

class FragmentProduct : Fragment() {
    private val viewModel: ProductDetailViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "item_id"

        fun newInstance(id: Int): FragmentProduct {
            val fragment = FragmentProduct()
            fragment.arguments = Bundle().apply {
                putInt(ARG_ID, id)
            }
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val productId = requireArguments().getInt(ARG_ID)
        viewModel.loadData(productId)

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val state by viewModel.uiState.observeAsState(UiState.Loading)

                AodesTheme {
                    UiStateScreen(
                        state = state,
                        onRetry = { viewModel.loadData(productId, force = true) }
                    ) { data ->
                        ProductScreen(
                            dataProduct = data.product,
                            dataOtherProduct = data.otherProducts,
                            onClickDealer = { (activity as FragmentNavigator).openDealer() },
                            onClickPrivacy = {
                                (activity as FragmentNavigator).openDetailFragment(
                                    FragmentPrivacy()
                                )
                            },
                            onClickWarranty = {
                                (activity as FragmentNavigator).openDetailFragment(
                                    FragmentWarranty()
                                )
                            },
                            onClickBecomeDealer = {},
                            onClickProduct = { idProduct ->
                                (activity as FragmentNavigator).openDetailFragment(
                                    newInstance(idProduct)
                                )
                            },
                            onClickAgreement = {
                                (activity as FragmentNavigator).openDetailFragment(
                                    FragmentAgreement()
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
