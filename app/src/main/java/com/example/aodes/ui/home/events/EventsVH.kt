package com.example.aodes.ui.home.events

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout

class EventsVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomeEvents()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeEvents)
    private val layout: LinearLayout = view.findViewById(R.id.layoutBlockHomeEvents)
    private val indicator: TabLayout = view.findViewById(R.id.homeEventsIndicator)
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
        fun from(parent: ViewGroup): EventsVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_events, parent, false)

            return EventsVH(view)
        }
    }

    fun bind(items: List<DataEventRecyclerHome>) {
        adapter.submitList(items)
        indicator.setupDots(items.size)
        RecyclerIndicatorDelegate.attach(recycler, indicator)
    }

    fun changeBackgroundColor(color: Int) {
        layout.setBackgroundColor(color)
    }
}