package com.example.aodes.ui.about.market_leader

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.VideoView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.google.android.material.button.MaterialButton

class MarketLeaderVH(view: View) : RecyclerView.ViewHolder(view) {
    val button: MaterialButton = view.findViewById(R.id.catalogButtonAboutMarketLeader)
    val videoView: VideoView = view.findViewById(R.id.videoAboutMarketLeader)

    companion object {
        fun from(parent: ViewGroup): MarketLeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_market_leader, parent, false)
            return MarketLeaderVH(view)
        }
    }

    fun bind(onCatalogClick: () -> Unit) {
        button.setOnClickListener { onCatalogClick() }

        val videoUri = "android.resource://${itemView.context.packageName}/${R.raw.video}".toUri()
        videoView.setVideoURI(videoUri)

        videoView.setOnPreparedListener { mp ->
            mp.isLooping = true
            videoView.start()
        }

        videoView.start()
    }
}