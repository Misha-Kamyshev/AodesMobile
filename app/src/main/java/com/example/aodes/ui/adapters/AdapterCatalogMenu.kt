package com.example.aodes.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogMenu

class AdapterCatalogMenu(
    private val data: List<DataCatalogMenu>,
    private val onItemClick: (DataCatalogMenu) -> Unit
) : RecyclerView.Adapter<AdapterCatalogMenu.ViewHolder>() {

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
        holder.iconMenu.setImageResource(item.imageRes)

    }

    override fun getItemCount(): Int = data.size
}