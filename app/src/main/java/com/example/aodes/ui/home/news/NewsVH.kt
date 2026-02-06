package com.example.aodes.ui.home.news

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout

class NewsVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomeNews()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeNews)
    private val layout: LinearLayout = view.findViewById(R.id.layoutBlockHomeNews)
    private val indicator: TabLayout = view.findViewById(R.id.homeNewsIndicator)
    private val snapHelper: PagerSnapHelper = PagerSnapHelper()

    init {
        recycler.adapter = adapter
        recycler.layoutManager = LinearLayoutManager(
            recycler.context,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        snapHelper.attachToRecyclerView(recycler)
    }

    companion object {
        fun from(parent: ViewGroup): NewsVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_news, parent, false)

            return NewsVH(view)
        }
    }

    fun bind(items: List<DataNewsRecyclerHome>) {
        adapter.submitList(items)
        indicator.setupDots(items.size)
        RecyclerIndicatorDelegate.attach(recycler, indicator)
    }

    fun changeBackgroundColor(color: Int) {
        layout.setBackgroundColor(color)
    }
}