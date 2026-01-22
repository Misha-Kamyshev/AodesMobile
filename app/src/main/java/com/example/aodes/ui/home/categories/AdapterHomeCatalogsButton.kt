package com.example.aodes.ui.home.categories

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.DataCatalogMenu

class AdapterHomeCatalogsButton : RecyclerView.Adapter<AdapterHomeCatalogsButton.ViewHolder>() {
    private val data = mutableListOf<DataCatalogMenu>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageCatalogsButtonHome)
        val title: TextView = view.findViewById(R.id.titleCatalogsButtonHome)
        val description: TextView = view.findViewById(R.id.descriptionCatalogsButtonHome)
    }

    fun submitList(newData: List<DataCatalogMenu>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_home_catalogs_button, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.title.text = item.name
        holder.description.text = item.description

        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.iconUrl)
            .into(holder.image)

        Log.w("LINK", "http://192.168.100.10:8000/${item.iconUrl}")
    }

    override fun getItemCount(): Int = data.size
}