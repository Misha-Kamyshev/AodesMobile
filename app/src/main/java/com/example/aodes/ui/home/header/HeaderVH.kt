package com.example.aodes.ui.home.header

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R

class HeaderVH(view: View) : RecyclerView.ViewHolder(view) {
    companion object {
        fun from(parent: ViewGroup): HeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_header, parent, false)
            return HeaderVH(view)
        }
    }
}
