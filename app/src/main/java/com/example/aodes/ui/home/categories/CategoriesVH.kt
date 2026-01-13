package com.example.aodes.ui.home.categories

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogMenu
import androidx.core.graphics.toColorInt

class CategoriesVH(view: View) : RecyclerView.ViewHolder(view) {
    private val adapter: AdapterHomeCatalogsButton = AdapterHomeCatalogsButton()
    private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeButtonsCatalog)

    init {
        recycler.adapter = adapter
        recycler.layoutManager = LinearLayoutManager(recycler.context)
    }

    fun bind(items: List<DataCatalogMenu>) {
        adapter.submitList(items)
    }

    fun changeBackgroundColor(color: Int) {
        recycler.setBackgroundColor(color)
    }

    companion object {
        fun from(parent: ViewGroup): CategoriesVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_catalogs_button, parent, false)
            return CategoriesVH(view)
        }
    }
}