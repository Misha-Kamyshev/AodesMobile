package com.example.aodes.ui.common.components.videos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.home.DataVideosRecyclerHome

class AdapterHomeVideos : RecyclerView.Adapter<AdapterHomeVideos.ViewHolder>() {
    private val data = mutableListOf<DataVideosRecyclerHome>()

    private var itemWidth = 0

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageVideoHome)
        val item: ConstraintLayout = view.findViewById(R.id.itemHomeVideos)
    }

    fun submitList(newData: List<DataVideosRecyclerHome>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_home_videos, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.image)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.image)

        if (itemWidth == 0) {
            val dm = holder.itemView.context.resources.displayMetrics
            itemWidth = (dm.widthPixels * 0.8f).toInt()
        }

        holder.item.layoutParams.width = itemWidth
    }

    override fun getItemCount(): Int = data.size
}