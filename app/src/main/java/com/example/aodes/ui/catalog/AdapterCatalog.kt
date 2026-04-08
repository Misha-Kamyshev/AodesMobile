package com.example.aodes.ui.catalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.catalog.DataCatalog
import com.example.aodes.ui.catalog.products.AdapterCatalogProducts
import com.example.aodes.ui.common.delegate.GridSpacingItemDecoration
import com.example.aodes.ui.common.ext.dpToPx
import com.example.aodes.utils.buildColoredSpannable

class AdapterCatalog(
    private val headerTitle: String,
    private val data: List<DataCatalog>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.nameCatalogSub)
    }

    class ItemsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val recycler: RecyclerView = view.findViewById(R.id.recyclerDetailCatalogProduct)
        private lateinit var productsAdapter: AdapterCatalogProducts

        fun bind(items: List<DataCatalog>) {
            if (!::productsAdapter.isInitialized) {
                productsAdapter = AdapterCatalogProducts(items)
                recycler.adapter = productsAdapter
                recycler.layoutManager = GridLayoutManager(itemView.context, 2)
                recycler.addItemDecoration(
                    GridSpacingItemDecoration(2, 4.dpToPx(itemView.context), false)
                )
            } else {
                productsAdapter.submitList()
            }
        }
    }

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ITEMS = 1
    }

    override fun getItemViewType(position: Int): Int =
        if (position == 0) TYPE_HEADER else TYPE_ITEMS

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return if (viewType == TYPE_HEADER) {
            val view = inflater.inflate(R.layout.block_catalog_header, parent, false)
            HeaderViewHolder(view)
        } else {
            val view = inflater.inflate(R.layout.block_catalog_product, parent, false)
            ItemsViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is HeaderViewHolder -> {
                editText(holder)
            }

            is ItemsViewHolder -> {
                holder.bind(data)
            }
        }
    }

    override fun getItemCount(): Int = 2

    fun editText(holder: RecyclerView.ViewHolder) {
        if (holder is HeaderViewHolder) {
            val text = holder.title.context.getString(
                R.string.header_title_catalog,
                headerTitle
            )

            val spannable = buildColoredSpannable(
                context = holder.title.context,
                fullText = text,
                spans = listOf(
                    DataSpanConfig(
                        start = 0,
                        end = text.length - 6,
                        colorRes = R.color.red
                    ),
                    DataSpanConfig(
                        start = text.length - 5,
                        end = text.length,
                        colorRes = R.color.all_white
                    )
                )
            )

            holder.title.text = spannable
        }
    }
}
