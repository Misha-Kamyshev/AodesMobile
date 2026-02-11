package com.example.aodes.ui.about.brand_history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable

class BrandHistoryVH(view: View) : RecyclerView.ViewHolder(view) {
    val textView: TextView = view.findViewById(R.id.aboutBrandDescription)

    companion object {
        fun from(parent: ViewGroup): BrandHistoryVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_brand_history, parent, false)
            return BrandHistoryVH(view)
        }
    }

    fun bind() {
        val fullText = ContextCompat.getString(itemView.context, R.string.about_brand_description)

        val highlightText =
            "Бренд сочетает в себе многолетний опыт разработок с современными технологиями и безупречным качеством"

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