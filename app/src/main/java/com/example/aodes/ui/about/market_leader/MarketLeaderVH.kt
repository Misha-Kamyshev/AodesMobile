package com.example.aodes.ui.about.market_leader

import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.view.LayoutInflater
import android.view.Surface
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.VideoView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.google.android.material.button.MaterialButton

class MarketLeaderVH(view: View) : RecyclerView.ViewHolder(view) {
    private val button: MaterialButton = view.findViewById(R.id.catalogButtonAboutMarketLeader)
    private val textureView: TextureView = view.findViewById(R.id.videoAboutMarketLeader)
    private var mediaPlayer: MediaPlayer? = null

    init {
        textureView.surfaceTextureListener = object : TextureView.SurfaceTextureListener {
            override fun onSurfaceTextureAvailable(
                surface: SurfaceTexture,
                width: Int,
                height: Int
            ) {
                if (mediaPlayer != null) return

                mediaPlayer = MediaPlayer().apply {
                    val videoUri =
                        "android.resource://${itemView.context.packageName}/${R.raw.video}".toUri()
                    setDataSource(itemView.context, videoUri)
                    setSurface(Surface(surface))
                    isLooping = true
                    setOnPreparedListener { start() }
                    prepareAsync()
                }
            }

            override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean {
                mediaPlayer?.release()
                mediaPlayer = null
                return true
            }

            override fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) {}
            override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {}
        }
    }

    companion object {
        fun from(parent: ViewGroup): MarketLeaderVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_about_market_leader, parent, false)
            return MarketLeaderVH(view)
        }
    }

    fun bind(onCatalogClick: () -> Unit) {
        button.setOnClickListener { onCatalogClick() }
    }

    fun releasePlayer() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
