package com.example.aodes.ui.home.news

import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout


class NewsVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter: AdapterHomeNews = AdapterHomeNews()
    private val layout: LinearLayout = view.findViewById(R.id.layoutBlockHomeNews)
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeNews)
    private val indicator: TabLayout = view.findViewById(R.id.homeNewsIndicator)
    private val snapHelper: PagerSnapHelper = PagerSnapHelper()
    private val autoScrollDelay: Long = 5_000L
    private val handler: Handler = Handler(Looper.getMainLooper())
    private var autoScrollRunnable: Runnable? = null


    init {
        recycler.layoutManager = LinearLayoutManager(
            recycler.context,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        recycler.adapter = adapter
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
        startAutoScroll()
    }

    fun changeBackgroundColor(color: Int) {
        layout.setBackgroundColor(color)
    }

    private fun startAutoScroll() {
        stopAutoScroll()

        autoScrollRunnable = object : Runnable {
            override fun run() {
                val layoutManager = recycler.layoutManager as LinearLayoutManager
                val itemCount = adapter.itemCount
                if (itemCount == 0) return

                val currentPosition = layoutManager.findFirstVisibleItemPosition()
                val nextPosition =
                    if (currentPosition == itemCount - 1) 0 else currentPosition + 1

                smoothScrollToPositionWithSpeed(recycler, nextPosition)

                handler.postDelayed(this, autoScrollDelay)
            }
        }

        handler.postDelayed(autoScrollRunnable!!, autoScrollDelay)
    }

    private fun smoothScrollToPositionWithSpeed(recyclerView: RecyclerView, position: Int) {
        val smoothScroller = object : LinearSmoothScroller(recyclerView.context) {
            override fun calculateTimeForScrolling(dx: Int): Int {
                return super.calculateTimeForScrolling(dx) * 2f.toInt()
            }
        }
        smoothScroller.targetPosition = position
        recyclerView.layoutManager?.startSmoothScroll(smoothScroller)
    }


    fun stopAutoScroll() {
        autoScrollRunnable?.let { handler.removeCallbacks(it) }
        autoScrollRunnable = null
    }
}
