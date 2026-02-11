package com.example.aodes.ui.about.production

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R

class ProductionVH(view: View) : RecyclerView.ViewHolder(view) {
    companion object {
        fun from(parent: ViewGroup): ProductionVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_production, parent, false)
            return ProductionVH(view)
        }
    }
}
