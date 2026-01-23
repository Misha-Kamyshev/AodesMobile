package com.example.aodes.ui.home.popularModel

import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.google.android.material.tabs.TabLayout
import com.google.android.material.textview.MaterialTextView


class PopularModelVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomePopularModel()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomePopularModel)
    private val indicator: TabLayout = view.findViewById(R.id.indicatorHomePopular)
    private val snapHelper: PagerSnapHelper = PagerSnapHelper()
    private val textView: MaterialTextView = view.findViewById(R.id.staticTextPopular)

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
        editText()
    }

    fun editText() {
        val redColorInt = ContextCompat.getColor(itemView.context, R.color.red)
        val blackColorInt = ContextCompat.getColor(itemView.context, R.color.black)

        val fullText = ContextCompat.getString(itemView.context, R.string.popular_model)
        val spannable = SpannableString(fullText)
        spannable.setSpan(
            ForegroundColorSpan(redColorInt),
            0,
            10,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(
            ForegroundColorSpan(blackColorInt),
            11,
            fullText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        textView.text = spannable
    }
}
