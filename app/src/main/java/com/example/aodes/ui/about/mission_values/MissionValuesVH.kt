package com.example.aodes.ui.about.mission_values

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable

class MissionValuesVH(view: View) : RecyclerView.ViewHolder(view) {
    val textView: TextView = view.findViewById(R.id.textAboutMissionValues)

    companion object {
        fun from(parent: ViewGroup): MissionValuesVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_mission_values, parent, false)
            return MissionValuesVH(view)
        }
    }

    fun bind() {
        val fullText =
            ContextCompat.getString(itemView.context, R.string.about_mission_values_text_1)

        val highlightText = "создавать и совершенствовать товары для активного отдыха"
        val start = fullText.indexOf(highlightText)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = fullText,
            listOf(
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
