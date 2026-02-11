package com.example.aodes.ui.home.header

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.VideoView
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildColoredSpannable
import com.google.android.material.button.MaterialButton

class HeaderVH(view: View) : RecyclerView.ViewHolder(view) {
    private val textView: TextView = view.findViewById(R.id.titleHomeHeader)
    private val catalogButton: MaterialButton = view.findViewById(R.id.catalogButton)
    private val dealerButton: MaterialButton = view.findViewById(R.id.dealerButton)
    private val videoView: VideoView = view.findViewById(R.id.videoHomeHeader)

    companion object {
        fun from(parent: ViewGroup): HeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_header, parent, false)
            return HeaderVH(view)
        }
    }

    fun bind(
        onCatalogClick: () -> Unit,
        onDealerClick: () -> Unit
    ) {
        catalogButton.setOnClickListener { onCatalogClick() }
        dealerButton.setOnClickListener { onDealerClick() }

        val videoUri = "android.resource://${itemView.context.packageName}/${R.raw.video}".toUri()
        videoView.setVideoURI(videoUri)

        videoView.setOnPreparedListener { mp ->
            mp.isLooping = true
            videoView.start()
        }

        videoView.start()

        val text = ContextCompat.getString(itemView.context, R.string.header_title)

        val highlightText = "ДИСТРИБЬЮТОР AODES"
        val start = text.indexOf(highlightText)

        val spannable = buildColoredSpannable(
            context = itemView.context,
            fullText = text,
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
