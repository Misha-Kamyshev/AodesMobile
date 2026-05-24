package com.example.aodes.ui.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.activityViewModels
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.policy.FragmentPrivacy
import com.example.aodes.ui.theme.AodesTheme
import com.example.aodes.ui.viewmodel.ProductDetailViewModel
import com.example.aodes.ui.warranty.FragmentWarranty
import kotlin.getValue

class FragmentProduct : Fragment() {
    private val viewModel: ProductDetailViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "item_id"

        fun newInstance(id: Int): FragmentProduct {
            val fragment = FragmentProduct()
            val args = Bundle().apply {
                putInt(ARG_ID, id)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewModel.loadData(arguments?.getInt(ARG_ID)!!)
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val data by viewModel.productData.observeAsState()
                val dataOther by viewModel.otherProductData.observeAsState()
                val isLoading by viewModel.isLoading.observeAsState()

                AodesTheme {
                    if (isLoading == true) {
                        Box(Modifier.fillMaxSize()) {
                            Text(
                                text = "Загрузка...",
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    } else if (isLoading == false && data == null && dataOther.isNullOrEmpty()) {
                        Box(Modifier.fillMaxSize()) {
                            Column(
                                modifier = Modifier.align(Alignment.Center).fillMaxWidth()
                            ) {
                                Text(
                                    text = "Ошибка загрузки",
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Повторить",
                                    fontSize = 20.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    textDecoration = TextDecoration.Underline,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                        viewModel.loadData(arguments?.getInt(ARG_ID)!!)
                                    },
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        ProductScreen(
                            dataProduct = data!!,
                            dataOtherProduct = dataOther!!,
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
                            onClickBecomeDealer = { },
                            onClickProduct = { idProduct ->
                                (activity as FragmentNavigator).openDetailFragment(
                                    newInstance(idProduct)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
