package com.example.aodes.ui.common.delegate

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout

object RecyclerIndicatorDelegate {

    fun attach(
        recycler: RecyclerView,
        indicator: TabLayout
    ) {
        recycler.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                update(rv, indicator)
            }
        })

        indicator.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                val position = tab.position
                recycler.smoothScrollToPosition(position)
            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {}
            override fun onTabReselected(p0: TabLayout.Tab?) {}
        })
    }

    private fun update(
        rv: RecyclerView,
        indicator: TabLayout
    ) {
        val lm = rv.layoutManager as LinearLayoutManager
        val first = lm.findFirstVisibleItemPosition()
        val last = lm.findLastVisibleItemPosition()

        var active = first

        for (i in first..last) {
            val view = lm.findViewByPosition(i) ?: continue
            val visible =
                (view.right.coerceAtMost(rv.width) - view.left.coerceAtLeast(0)).toFloat()
            if (visible / view.width >= 0.5f) {
                active = i
                break
            }
        }

        for (j in 0 until indicator.tabCount) {
            indicator.getTabAt(j)?.customView?.isSelected = j == active
        }
    }
}
