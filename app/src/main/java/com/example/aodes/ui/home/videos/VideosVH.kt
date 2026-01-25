package com.example.aodes.ui.home.videos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.DataVideosRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.example.aodes.utils.buildColoredSpannable
import com.google.android.material.tabs.TabLayout
import com.google.android.material.textview.MaterialTextView

class VideosVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomeVideos()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeVideos)
    private val indicator: TabLayout = view.findViewById(R.id.indicatorHomeVideos)
    private val snapHelper: PagerSnapHelper = PagerSnapHelper()
    private val textView: MaterialTextView = view.findViewById(R.id.staticTextVideos)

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
        editText()
    }

    private fun editText() {
        val text = ContextCompat.getString(itemView.context, R.string.static_text_videos)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = 13,
                    colorRes = R.color.black
                ),
                DataSpanConfig(
                    start = 14,
                    end = text.length,
                    colorRes = R.color.red,
                )
            )
        )

        textView.text = spannable
    }
}
