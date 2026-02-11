package com.example.aodes.ui.about.aodes_russia

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable

class AodesRussiaVH(view: View) : RecyclerView.ViewHolder(view) {
    private val textView: TextView = view.findViewById(R.id.titleAboutAodesRussia)

    companion object {
        fun from(parent: ViewGroup): AodesRussiaVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_aodes_russia, parent, false)
            return AodesRussiaVH(view)
        }
    }

    fun bind() {
        val fullText = ContextCompat.getString(itemView.context, R.string.about_aodes_russia_title)
        val highlightText = "В РОССИИ"

        val start = fullText.indexOf(highlightText)
        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = fullText,
            spans = listOf(
                DataSpanConfig(
                    start = start,
                    end = start + highlightText.length,
                    colorRes = R.color.red
                )
            )
        )
        textView.text = spannable
    }
}
