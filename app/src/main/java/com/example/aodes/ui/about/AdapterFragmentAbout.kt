package com.example.aodes.ui.about

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.data.sealed.SealedAboutFragment
import com.example.aodes.ui.about.aodes_russia.AodesRussiaVH
import com.example.aodes.ui.about.brand_history.BrandHistoryVH
import com.example.aodes.ui.about.header.HeaderVH
import com.example.aodes.ui.about.market_leader.MarketLeaderVH
import com.example.aodes.ui.about.mission_values.MissionValuesVH
import com.example.aodes.ui.about.product_advantages.ProductAdvantagesVH
import com.example.aodes.ui.about.production.ProductionVH

class AdapterFragmentAbout(
    private val blocks: MutableList<SealedAboutFragment>,
    private val onCatalogClick: () -> Unit,
    private val onBuyClick: () -> Unit,
    private val onServiceClick: () -> Unit,
    private val onDealerClick: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    companion object {
        private const val TYPE_HEADER: Int = 0
        private const val TYPE_BRAND_HISTORY: Int = 1
        private const val TYPE_PRODUCTION: Int = 2
        private const val TYPE_AODES_RUSSIA: Int = 3
        private const val TYPE_MARKET_LEADER: Int = 4
        private const val TYPE_MISSION_VALUES: Int = 5
        private const val TYPE_PRODUCT_ADVANTAGES: Int = 6
        private const val TYPE_DEALER_NETWORK: Int = 7
    }

    override fun getItemViewType(position: Int): Int = when (blocks[position]) {
        is SealedAboutFragment.Header -> TYPE_HEADER
        is SealedAboutFragment.BrandHistory -> TYPE_BRAND_HISTORY
        is SealedAboutFragment.Production -> TYPE_PRODUCTION
        is SealedAboutFragment.AodesRussia -> TYPE_AODES_RUSSIA
        is SealedAboutFragment.MarketLeader -> TYPE_MARKET_LEADER
        is SealedAboutFragment.MissionValues -> TYPE_MISSION_VALUES
        is SealedAboutFragment.ProductAdvantages -> TYPE_PRODUCT_ADVANTAGES
        is SealedAboutFragment.DealerNetwork -> TYPE_DEALER_NETWORK
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder =
        when (viewType) {
            TYPE_HEADER -> HeaderVH.from(parent)
            TYPE_BRAND_HISTORY -> BrandHistoryVH.from(parent)
            TYPE_PRODUCTION -> ProductionVH.from(parent)
            TYPE_AODES_RUSSIA -> AodesRussiaVH.from(parent)
            TYPE_MARKET_LEADER -> MarketLeaderVH.from(parent)
            TYPE_MISSION_VALUES -> MissionValuesVH.from(parent)
            TYPE_PRODUCT_ADVANTAGES -> ProductAdvantagesVH.from(parent, onBuyClick, onServiceClick, onDealerClick)

            else -> throw IllegalArgumentException("Unknown viewType $viewType")
        }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (blocks[position]) {
            is SealedAboutFragment.Header -> (holder as HeaderVH).bind()
            is SealedAboutFragment.BrandHistory -> (holder as BrandHistoryVH).bind()
            is SealedAboutFragment.Production -> Unit
            is SealedAboutFragment.AodesRussia -> (holder as AodesRussiaVH).bind()
            is SealedAboutFragment.MarketLeader -> (holder as MarketLeaderVH).bind { onCatalogClick }
            is SealedAboutFragment.MissionValues -> (holder as MissionValuesVH).bind()
            is SealedAboutFragment.ProductAdvantages -> Unit
            is SealedAboutFragment.DealerNetwork -> Unit
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        if (holder is MarketLeaderVH) {
            holder.releasePlayer()
        }
        super.onViewRecycled(holder)
    }

    override fun getItemCount(): Int = blocks.size
}
