package com.example.aodes.ui.home.dealers

import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.google.android.material.textview.MaterialTextView

class DealersVH(view: View) : RecyclerView.ViewHolder(view) {
    private val layout: LinearLayout = view.findViewById(R.id.layoutBlockHomeDealers)
    private val dealersText: MaterialTextView = view.findViewById(R.id.textDealers)

    companion object {
        fun from(parent: ViewGroup): DealersVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_dealers, parent, false)
            return DealersVH(view)
        }
    }

    fun bind() {
        val redColorInt = ContextCompat.getColor(itemView.context, R.color.red)
        val blackColorInt = ContextCompat.getColor(itemView.context, R.color.black)

        val fullText = "Более 80 диллерских центров MDV"
        val spannable = SpannableString(fullText)

        spannable.setSpan(
            ForegroundColorSpan(redColorInt),
            0,
            8,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(
            ForegroundColorSpan(blackColorInt),
            8,
            fullText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        dealersText.text = spannable
    }


    fun changeBackgroundColor(color: Int) {
        layout.setBackgroundColor(color)
    }
}
