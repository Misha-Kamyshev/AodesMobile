package com.example.aodes.ui.home.discount

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.home.DataDiscountRecyclerHome
import com.google.android.material.button.MaterialButton

class AdapterHomeDiscount : RecyclerView.Adapter<AdapterHomeDiscount.ViewHolder>() {
    private val data = mutableListOf<DataDiscountRecyclerHome>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageHomeDiscount)
        val title: TextView = view.findViewById(R.id.titleHomeDiscount)
        val description: TextView = view.findViewById(R.id.descriptionHomeDiscount)
        val button: MaterialButton = view.findViewById(R.id.buttonHomeDiscount)
    }

    fun submitList(newData: List<DataDiscountRecyclerHome>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_home_discount, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.title.text = item.title
        holder.description.text = item.previewText
        holder.button.text = item.safeButtonText

        Glide.with(holder.image.context)
            .load(ApiConstants.BASE_URL + item.previewImage)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.image)
    }

    override fun getItemCount(): Int = data.size
}