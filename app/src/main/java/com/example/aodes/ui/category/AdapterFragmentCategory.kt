package com.example.aodes.ui.category

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.catalog.DataCategoryFragment

class AdapterFragmentCategory(
    private val onItemClick: (DataCategoryFragment) -> Unit
) : RecyclerView.Adapter<AdapterFragmentCategory.ViewHolder>() {
    private val data: MutableList<DataCategoryFragment> = mutableListOf()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iconMenu: ImageView = view.findViewById(R.id.iconViewCatalogMenu)
        val textCatalog: TextView = view.findViewById(R.id.textViewCatalogMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_category_menu, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.itemView.setOnClickListener { onItemClick(item) }

        holder.textCatalog.text = item.name
        Glide.with(holder.iconMenu.context)
            .load(ApiConstants.BASE_URL + item.icon)
            .into(holder.iconMenu)
    }

    override fun getItemCount(): Int = data.size

    fun submitList(items: List<DataCategoryFragment>) {
        data.clear()
        data.addAll(items)
        notifyDataSetChanged()
    }
}
