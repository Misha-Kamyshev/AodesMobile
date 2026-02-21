package com.example.aodes.ui.home

import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.home.DataCatalogRecyclerHome
import com.example.aodes.data.sealed.InterfaceHomeFragment
import com.example.aodes.data.sealed.SealedGeneralViewModel
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.ui.home.categories.CategoriesVH
import com.example.aodes.ui.home.contacts.ContactsVH
import com.example.aodes.ui.common.components.dealers.DealersVH
import com.example.aodes.ui.common.components.news.NewsVH
import com.example.aodes.ui.common.components.videos.VideosVH
import com.example.aodes.ui.home.header.HeaderVH
import com.example.aodes.ui.home.discount.DiscountVH
import com.example.aodes.ui.home.popularModel.PopularModelVH

class AdapterFragmentHome(
    private val blocks: MutableList<InterfaceHomeFragment>,
    private val onCatalogClick: () -> Unit,
    private val onDealerClick: () -> Unit,
    private val onDetailCatalogClick: (DataCatalogRecyclerHome) -> Unit
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // TODO private val recycledViewPool = RecyclerView.RecycledViewPool()
    // Все внутренние RecyclerView используют один пул ViewHolder’ов.
    // TODO Переделать на LiveData

    companion object {
        private const val TYPE_HEADER: Int = 0
        private const val TYPE_CATEGORIES: Int = 1
        private const val TYPE_DISCOUNT: Int = 2
        private const val TYPE_POPULAR: Int = 3
        private const val TYPE_DEALERS: Int = 4
        private const val TYPE_VIDEOS: Int = 5
        private const val TYPE_EVENTS: Int = 6
        private const val TYPE_CONTACTS: Int = 7
    }

    override fun getItemViewType(position: Int): Int = when (blocks[position]) {
        is SealedHomeFragment.Header -> TYPE_HEADER
        is SealedHomeFragment.Categories -> TYPE_CATEGORIES
        is SealedHomeFragment.Discount -> TYPE_DISCOUNT
        is SealedHomeFragment.Popular -> TYPE_POPULAR
        is SealedGeneralViewModel.Dealers -> TYPE_DEALERS
        is SealedGeneralViewModel.Videos -> TYPE_VIDEOS
        is SealedGeneralViewModel.News -> TYPE_EVENTS
        is SealedGeneralViewModel.Contacts -> TYPE_CONTACTS
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder =
        when (viewType) {
            TYPE_HEADER -> HeaderVH.from(parent)
            TYPE_CATEGORIES -> CategoriesVH.from(parent, onDetailCatalogClick)
            TYPE_DISCOUNT -> DiscountVH.from(parent)
            TYPE_POPULAR -> PopularModelVH.from(parent)
            TYPE_DEALERS -> DealersVH.from(parent)
            TYPE_VIDEOS -> VideosVH.from(parent)
            TYPE_EVENTS -> NewsVH.from(parent)
            TYPE_CONTACTS -> ContactsVH.from(parent)
            else -> throw IllegalArgumentException("Unknown viewType $viewType")
        }


    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val backgroundColor =
            ContextCompat.getColor(holder.itemView.context, R.color.background_light_gray)

        when (val block = blocks[position]) {
            is SealedHomeFragment.Header -> (holder as HeaderVH).bind(
                onCatalogClick,
                onDealerClick
            )

            is SealedHomeFragment.Categories -> {
                val view = holder as CategoriesVH
                view.bind(block.items)
                view.changeBackgroundColor(backgroundColor)
            }

            is SealedHomeFragment.Discount -> {
                val view = holder as DiscountVH
                view.bind(block.items)
                view.changeBackgroundColor(backgroundColor)
            }

            is SealedHomeFragment.Popular -> (holder as PopularModelVH).bind(
                block.items,
                onCatalogClick
            )

            is SealedGeneralViewModel.Dealers -> {
                val view = holder as DealersVH
                view.bind()
                view.changeBackgroundColor(backgroundColor)
            }

            is SealedGeneralViewModel.Videos -> (holder as VideosVH).bind(block.items)

            is SealedGeneralViewModel.News -> {
                val view = holder as NewsVH
                view.bind(block.items)
                view.changeBackgroundColor(backgroundColor)
            }

            is SealedGeneralViewModel.Contacts -> Unit
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        if (holder is HeaderVH) {
            holder.releasePlayer()
        }
        if (holder is DiscountVH) {
            holder.stopAutoScroll()
        }
        super.onViewRecycled(holder)
    }

    override fun getItemCount(): Int = blocks.size

    fun submitList(
        items: List<InterfaceHomeFragment>,
    ) {
        blocks.clear()
        blocks.addAll(items)
        notifyDataSetChanged()
    }
}
