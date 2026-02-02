package com.example.aodes.ui.catalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.DataCatalogFragment

class AdapterFragmentCatalog(
    private val onItemClick: (DataCatalogFragment) -> Unit
) : RecyclerView.Adapter<AdapterFragmentCatalog.ViewHolder>() {
    private val data: MutableList<DataCatalogFragment> = mutableListOf()

    inner class ViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val iconMenu: ImageView = view.findViewById(R.id.iconViewCatalogMenu)
        val textCatalog: TextView = view.findViewById(R.id.textViewCatalogMenu)
        init {
            view.setOnClickListener {
                onItemClick(data[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_catalog_menu, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.textCatalog.text = item.name
        Glide.with(holder.iconMenu.context)
            .load(ApiConstants.BASE_URL + item.icon)
            .into(holder.iconMenu)
    }

    override fun getItemCount(): Int = data.size
    
    fun submitList(items: List<DataCatalogFragment>) {
        data.clear()
        data.addAll(items)
        notifyDataSetChanged()
    }
}