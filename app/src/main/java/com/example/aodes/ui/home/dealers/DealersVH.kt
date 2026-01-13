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
import com.example.aodes.ui.home.header.HeaderVH
import com.google.android.material.textview.MaterialTextView

class DealersVH(view: View) : RecyclerView.ViewHolder(view) {
    private val layout: LinearLayout = view.findViewById(R.id.layoutBlockHomeDealers)
    private val dealersText: MaterialTextView = view.findViewById(R.id.textDealers) // твой TextView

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

        // Красим первые 7 символов ("Более 80")
        spannable.setSpan(
            ForegroundColorSpan(redColorInt), // цвет
            0, // start
            8, // end
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        // остальное остаётся черным, если нужно явно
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
