package com.example.aodes.ui.home.popularModel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout


class PopularModelVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomePopularModel()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomePopularModel)
    private val indicator: TabLayout = view.findViewById(R.id.homePopularIndicator)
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
        fun from(parent: ViewGroup): PopularModelVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_popular_model, parent, false)
            return PopularModelVH(view)
        }
    }

    fun bind(items: List<DataPopularRecyclerHome>) {
        adapter.submitList(items)
        indicator.setupDots(items.size)
        RecyclerIndicatorDelegate.attach(recycler, indicator)
    }
}
