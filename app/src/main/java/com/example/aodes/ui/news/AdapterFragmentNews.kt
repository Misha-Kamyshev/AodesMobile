package com.example.aodes.ui.news

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.news.DataNews

class AdapterFragmentNews : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private val data: MutableList<DataNews> = mutableListOf()

    class HeaderVH(view: View) : RecyclerView.ViewHolder(view)
    class ItemsVH(view: View) : RecyclerView.ViewHolder(view) {
        val recycler: RecyclerView = view.findViewById(R.id.recyclerNewsItem)
        private lateinit var newsAdapter: AdapterNewsItem

        fun bind(items: List<DataNews>) {
            if (!::newsAdapter.isInitialized) {
                newsAdapter = AdapterNewsItem(items)
                recycler.adapter = newsAdapter
                recycler.layoutManager = LinearLayoutManager(
                    itemView.context,
                    LinearLayoutManager.VERTICAL,
                    false
                )
            } else {
                newsAdapter.submitList()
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
            val view = inflater.inflate(R.layout.block_news_header, parent, false)
            HeaderVH(view)
        } else {
            val view = inflater.inflate(R.layout.block_news_items, parent, false)
            ItemsVH(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ItemsVH) {
            holder.bind(data)
        }
    }

    override fun getItemCount(): Int = 2

    fun submitList(newData: List<DataNews>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }
}
