package com.example.aodes.ui.about.product_advantages

import com.example.aodes.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class ProductAdvantagesVH(
    view: View,
    onBuyClick: () -> Unit,
    onServiceClick: () -> Unit,
    onDealerClick: () -> Unit
) : RecyclerView.ViewHolder(view) {
    private val cardBuy: MaterialCardView =
        view.findViewById(R.id.cardAboutProductAdvantagesBuy)
    private val cardService: MaterialCardView =
        view.findViewById(R.id.cardAboutProductAdvantagesService)
    private val cardDealer: MaterialCardView =
        view.findViewById(R.id.cardAboutProductAdvantagesDealer)

    companion object {
        fun from(
            parent: ViewGroup,
            onBuyClick: () -> Unit,
            onServiceClick: () -> Unit,
            onDealerClick: () -> Unit
        ): ProductAdvantagesVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_product_advantages, parent, false)
            return ProductAdvantagesVH(view, onBuyClick, onServiceClick, onDealerClick)
        }
    }

    init {
        cardBuy.setOnClickListener { onBuyClick() }
        cardService.setOnClickListener { onServiceClick() }
        cardDealer.setOnClickListener { onDealerClick() }
    }
}
