package com.example.aodes.ui.home.news

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textview.MaterialTextView

class AdapterHomeNews : RecyclerView.Adapter<AdapterHomeNews.ViewHolder>() {
    private val data = mutableListOf<DataNewsRecyclerHome>()
    private var itemWidth = 0

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageHomeNews)
        val title: MaterialTextView = view.findViewById(R.id.titleHomeNews)
        val description: MaterialTextView = view.findViewById(R.id.descriptionHomeNews)
        val item: MaterialCardView = view.findViewById(R.id.itemHomeEvents)
    }

    fun submitList(newData: List<DataNewsRecyclerHome>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_home_news, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.title.text = item.title
        holder.description.text = item.previewText
        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.previewImage)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.image)

        if (itemWidth == 0) {
            val dm = holder.item.context.resources.displayMetrics
            itemWidth = (dm.widthPixels * 0.75f).toInt()
        }
        holder.item.layoutParams.width = itemWidth
    }

    override fun getItemCount(): Int = data.size
}