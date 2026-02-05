package com.example.aodes.ui.home.categories

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.DataCatalogRecyclerHome

class AdapterHomeCatalogsButton(
    private val onDetailCatalogClick: (DataCatalogRecyclerHome) -> Unit
) : RecyclerView.Adapter<AdapterHomeCatalogsButton.ViewHolder>() {
    private val data = mutableListOf<DataCatalogRecyclerHome>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageCatalogsButtonHome)
        val title: TextView = view.findViewById(R.id.titleCatalogsButtonHome)
        val description: TextView = view.findViewById(R.id.descriptionCatalogsButtonHome)
        val layout: ConstraintLayout = view.findViewById(R.id.layoutCatalogButton)
    }

    fun submitList(newData: List<DataCatalogRecyclerHome>) {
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
        holder.layout.setOnClickListener { onDetailCatalogClick(item) }

        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.icon)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.image)
    }

    override fun getItemCount(): Int = data.size
}