package com.example.aodes.ui.home.popularModel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.home.DataPopularRecyclerHome
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.delegate.RecyclerIndicatorDelegate
import com.example.aodes.ui.common.ext.setupDots
import com.example.aodes.utils.buildColoredSpannable
import com.google.android.material.button.MaterialButton
import com.google.android.material.tabs.TabLayout
import com.google.android.material.textview.MaterialTextView


class PopularModelVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter = AdapterHomePopularModel()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomePopularModel)
    private val indicator: TabLayout = view.findViewById(R.id.indicatorHomePopular)
    private val snapHelper: PagerSnapHelper = PagerSnapHelper()
    private val textView: MaterialTextView = view.findViewById(R.id.staticTextPopular)
    private val catalogButton: MaterialButton = view.findViewById(R.id.catalogButton)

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

    fun bind(
        items: List<DataPopularRecyclerHome>,
        onCatalogClick: () -> Unit
    ) {
        catalogButton.setOnClickListener { onCatalogClick() }
        adapter.submitList(items)
        indicator.setupDots(items.size)
        RecyclerIndicatorDelegate.attach(recycler, indicator)
        editText()
    }

    fun editText() {
        val text = ContextCompat.getString(itemView.context, R.string.popular_model)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = 10,
                    colorRes = R.color.red
                ),
                DataSpanConfig(
                    start = 11,
                    end = text.length,
                    colorRes = R.color.black
                )
            )
        )

        textView.text = spannable
    }
}
