package com.example.aodes.ui.about

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.aodes.data.sealed.SealedAboutFragment
import com.example.aodes.ui.about.aodes_russia.AodesRussiaSection
import com.example.aodes.ui.about.brand_history.BrandHistorySection
import com.example.aodes.ui.about.header.HeaderAboutSection
import com.example.aodes.ui.about.market_leader.MarketLeaderSection
import com.example.aodes.ui.about.mission_values.MissionValuesSection
import com.example.aodes.ui.about.product_advantages.ProductAdvantagesSection
import com.example.aodes.ui.about.production.ProductionSection
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.DealerSection
import com.example.aodes.ui.common.components.NewsSection
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.components.VideoSection
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.dealers.FragmentDealers
import com.example.aodes.ui.newsDetail.FragmentNewsDetail
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.AboutViewModel
import com.example.aodes.ui.warranty.FragmentWarranty

class FragmentAbout : Fragment() {
    private val viewModel: AboutViewModel by activityViewModels()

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
                                    is SealedAboutFragment.Header -> HeaderAboutSection()
                                    is SealedAboutFragment.BrandHistory -> BrandHistorySection()
                                    is SealedAboutFragment.Production -> ProductionSection()
                                    is SealedAboutFragment.AodesRussia -> AodesRussiaSection()
                                    is SealedAboutFragment.MarketLeader -> MarketLeaderSection {
                                        (activity as? FragmentNavigator)?.openCatalog()
                                    }

                                    is SealedAboutFragment.MissionValues -> MissionValuesSection()
                                    is SealedAboutFragment.ProductAdvantages -> ProductAdvantagesSection(
                                        onClickDealer = {
                                            (activity as FragmentNavigator).openDealer()
                                        },
                                        onClickWarranty = {
                                            (activity as FragmentNavigator).openDetailFragment(
                                                FragmentWarranty()
                                            )
                                        },
                                        onClickBecomeDealer = {}
                                    )

                                    is SealedAboutFragment.Dealers -> DealerSection {
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentDealers()
                                        )
                                    }

                                    is SealedAboutFragment.Videos -> VideoSection(block.items)

                                    is SealedAboutFragment.News -> NewsSection(block.items) { idNews ->
                                        (activity as FragmentNavigator).openDetailFragment(
                                            FragmentNewsDetail.newInstance(idNews)
                                        )
                                    }

                                    is SealedAboutFragment.Contacts -> ContactsSection {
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
