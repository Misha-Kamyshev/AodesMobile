package com.example.aodes.ui.catalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogSub

class AdapterCatalogSub(
    private val data: List<DataCatalogSub>
) : RecyclerView.Adapter<AdapterCatalogSub.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageItem: ImageView = view.findViewById(R.id.imageCatalogItem)
        val textItem: TextView = view.findViewById(R.id.textCatalogItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_catalog_sub, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.imageItem.setImageResource(item.imageRes)
        holder.textItem.text = item.name
        Glide.with(holder.imageItem.context)
            .load(ApiConstants.BASE_URL + item.image)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.imageItem)
    }

    override fun getItemCount(): Int = data.size
}
