package com.example.aodes.ui.home.header

import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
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
    private val textView: TextView = view.findViewById(R.id.titleHomeHeader)

    companion object {
        fun from(parent: ViewGroup): HeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_header, parent, false)
            return HeaderVH(view)
        }
    }

    fun bind() {
        val text = ContextCompat.getString(itemView.context, R.string.header_title)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = 11,
                    colorRes = R.color.black
                ),
                DataSpanConfig(
                    start = 12,
                    end = 30,
                    colorRes = R.color.red
                ),
                DataSpanConfig(
                    start = 31,
                    end = text.length,
                    colorRes = R.color.black
                )
            )
        )

        textView.text = spannable
    }
}
