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
        val redColorInt = ContextCompat.getColor(itemView.context, R.color.red)
        val blackColorInt = ContextCompat.getColor(itemView.context, R.color.black)

        val fullText = ContextCompat.getString(itemView.context, R.string.header_title)

        val spannable = SpannableString(fullText)
        spannable.setSpan(
            ForegroundColorSpan(blackColorInt),
            0,
            11,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(
            ForegroundColorSpan(redColorInt),
            12,
            30,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(
            ForegroundColorSpan(blackColorInt),
            31,
            fullText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        textView.text = spannable
    }
}
