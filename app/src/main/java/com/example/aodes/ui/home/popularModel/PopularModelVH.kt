package com.example.aodes.ui.home.popularModel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataPopularRecyclerHome


class PopularModelVH(view: View) : RecyclerView.ViewHolder(view) {
    val adapter = AdapterHomePopularModel()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomePopularModel)

    init {
        recycler.adapter = adapter
        recycler.layoutManager = LinearLayoutManager(
            recycler.context,
            LinearLayoutManager.HORIZONTAL,
            false
        )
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
    }
}
