package com.example.aodes.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.ui.catalog.FragmentCatalog
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.DealerSection
import com.example.aodes.ui.common.components.NewsSection
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.components.VideoSection
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.home.categories.CategoriesSection
import com.example.aodes.ui.home.discount.DiscountSection
import com.example.aodes.ui.home.header.HeaderHomeScreen
import com.example.aodes.ui.home.popularModel.PopularSection
import com.example.aodes.ui.newsDetail.FragmentNewsDetail
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.product.FragmentProduct
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.HomeViewModel

class FragmentHome : Fragment() {
    private val viewModel: HomeViewModel by activityViewModels()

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
                        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                            data.forEach { block ->
                                when (block) {
                                    is SealedHomeFragment.Header -> HeaderHomeScreen(
                                        { (activity as FragmentNavigator).openCatalog() },
                                        { (activity as FragmentNavigator).openDealer() }
                                    )

                                    is SealedHomeFragment.Categories -> CategoriesSection(
                                        block.items
                                    ) { id, name ->
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentCatalog.newInstance(id, name)
                                        )
                                    }

                                    is SealedHomeFragment.Discount -> DiscountSection(block.items) {
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentNewsDetail.newInstance(it)
                                        )
                                    }

                                    is SealedHomeFragment.Popular -> PopularSection(
                                        block.items,
                                        { (activity as FragmentNavigator).openCatalog() },
                                        {
                                            (activity as FragmentNavigator).openDetailFragment(
                                                FragmentProduct.newInstance(it)
                                            )
                                        }
                                    )

                                    is SealedHomeFragment.Dealers -> DealerSection {
                                        (activity as FragmentNavigator).openDealer()
                                    }

                                    is SealedHomeFragment.Videos -> VideoSection(block.items)

                                    is SealedHomeFragment.News -> NewsSection(block.items) {
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentNewsDetail.newInstance(it)
                                        )
                                    }

                                    is SealedHomeFragment.Contacts -> ContactsSection {
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentPrivacy()
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
