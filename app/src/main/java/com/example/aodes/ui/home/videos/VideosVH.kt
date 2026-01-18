package com.example.aodes.ui.home.videos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataVideosRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout

class VideosVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomeVideos()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeVideos)
    private val indicator: TabLayout = view.findViewById(R.id.indicatorHomeVideos)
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
        fun from(parent: ViewGroup): VideosVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_videos, parent, false)

            return VideosVH(view)
        }
    }

    fun bind(items: List<DataVideosRecyclerHome>) {
        adapter.submitList(items)
        indicator.setupDots(items.size)
        RecyclerIndicatorDelegate.attach(recycler, indicator)
    }
}
