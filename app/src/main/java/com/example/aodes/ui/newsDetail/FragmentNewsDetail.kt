package com.example.aodes.ui.newsDetail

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
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.NewsDetailViewModel

class FragmentNewsDetail : Fragment() {
    private val viewModel: NewsDetailViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "news_id"

        fun newInstance(id: Int): FragmentNewsDetail {
            val fragment = FragmentNewsDetail()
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
        val newsId = requireArguments().getInt(ARG_ID)
        viewModel.loadData(newsId)

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val state by viewModel.uiState.observeAsState(UiState.Loading)

                AodesTheme {
                    UiStateScreen(
                        state = state,
                        onRetry = { viewModel.loadData(newsId, force = true) }
                    ) { data ->
                        NewsDetailScreen(data) {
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
