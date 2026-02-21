package com.example.aodes.ui.common.components.dealers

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
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable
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
        val text = "Более 80 диллерских центров MDV"

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
            spans = listOf(
                DataSpanConfig(
                    start = 0,
                    end = 8,
                    colorRes = R.color.red
                ),
                DataSpanConfig(
                    start = 8,
                    end = text.length,
                    colorRes = R.color.black
                )
            )
        )

        dealersText.text = spannable
    }


    fun changeBackgroundColor(color: Int) {
        layout.setBackgroundColor(color)
    }
}
