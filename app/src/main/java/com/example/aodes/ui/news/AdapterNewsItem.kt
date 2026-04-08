package com.example.aodes.ui.news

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
import com.google.android.material.textview.MaterialTextView

class AdapterNewsItem(
    private val data: List<DataNews>
) : RecyclerView.Adapter<AdapterNewsItem.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageNews)
        val titleNews: MaterialTextView = view.findViewById(R.id.titleNews)
        val descriptionNews: MaterialTextView = view.findViewById(R.id.descriptionNews)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_news, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.itemView.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT

        holder.titleNews.text = item.title
        holder.descriptionNews.text = item.previewText

        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.previewImage)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.image)

//        holder.itemView.setOnClickListener {  }
    }

    override fun getItemCount(): Int = data.size

    fun submitList() {
        notifyDataSetChanged()
    }
}
