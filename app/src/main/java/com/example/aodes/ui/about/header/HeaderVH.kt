package com.example.aodes.ui.about.header

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable

class HeaderVH(view: View) : RecyclerView.ViewHolder(view) {
    val title: TextView = view.findViewById(R.id.titleAboutHeader)

    companion object {
        fun from(parent: ViewGroup): HeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_header, parent, false)
            return HeaderVH(view)
        }
    }

    fun bind() {
        val text = ContextCompat.getString(itemView.context, R.string.about_title_header)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = 14,
                    colorRes = R.color.all_white
                ),
                DataSpanConfig(
                    start = 15,
                    end = text.length,
                    colorRes = R.color.red
                )
            )
        )
        title.text = spannable
    }
}