package com.example.aodes.ui.common.components.news

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.news.DataNews
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textview.MaterialTextView

class AdapterHomeNews : RecyclerView.Adapter<AdapterHomeNews.ViewHolder>() {
    private val data = mutableListOf<DataNews>()
    private var itemWidth = 0

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageNews)
        val title: MaterialTextView = view.findViewById(R.id.titleNews)
        val description: MaterialTextView = view.findViewById(R.id.descriptionNews)
        val item: MaterialCardView = view.findViewById(R.id.itemNews)
    }

    fun submitList(newData: List<DataNews>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_news, parent, false)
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