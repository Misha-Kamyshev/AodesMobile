package com.example.aodes.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.DealerSection
import com.example.aodes.ui.common.components.NewsSection
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.components.VideoSection
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.home.categories.CategoriesSection
import com.example.aodes.ui.home.discount.DiscountSection
import com.example.aodes.ui.home.header.HeaderHomeScreen
import com.example.aodes.ui.home.popularModel.PopularSection
import com.example.aodes.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onOpenCategory: () -> Unit,
    onOpenDealer: () -> Unit,
    onOpenCatalog: (Int, String) -> Unit,
    onOpenDetailNews: (Int) -> Unit,
    onOpenProduct: (Int) -> Unit,
    onOpenPrivacy: () -> Unit
) {
    val state by viewModel.uiState.observeAsState(UiState.Loading)

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    UiStateScreen(
        state = state,
        onRetry = { viewModel.loadData(force = true) }
    ) { data ->
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            data.forEach { block ->
                when (block) {
                    is SealedHomeFragment.Header ->
                        HeaderHomeScreen(
                            onOpenCategory,
                            onOpenDealer
                        )
                    is SealedHomeFragment.Categories ->
                        CategoriesSection(block.items) { id, name ->
                            onOpenCatalog(id, name)
                        }
                    is SealedHomeFragment.Discount ->
                        DiscountSection(block.items) {
                            onOpenDetailNews(it)
                        }
                    is SealedHomeFragment.Popular ->
                        PopularSection(
                            block.items,
                            onOpenCategory
                        ) {
                            onOpenProduct(it)
                        }
                    is SealedHomeFragment.Dealers ->
                        DealerSection(onOpenDealer)
                    is SealedHomeFragment.Videos ->
                        VideoSection(block.items)
                    is SealedHomeFragment.News ->
                        NewsSection(block.items) {
                            onOpenDetailNews(it)
                        }
                    is SealedHomeFragment.Contacts ->
                        ContactsSection(onOpenPrivacy)
                }
            }
        }
    }
}
