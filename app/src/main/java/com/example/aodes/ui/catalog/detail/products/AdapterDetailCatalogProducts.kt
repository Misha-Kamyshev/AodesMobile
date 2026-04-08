package com.example.aodes.ui.catalog.detail.products

import android.graphics.Paint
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
import com.example.aodes.data.model.catalog.DataDetailCatalog
import com.google.android.material.textview.MaterialTextView

class AdapterDetailCatalogProducts(
    private val data: List<DataDetailCatalog>
) : RecyclerView.Adapter<AdapterDetailCatalogProducts.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageProduct: ImageView = view.findViewById(R.id.imageProduct)
        val titleProduct: TextView = view.findViewById(R.id.titleProduct)
        val typeProduct: MaterialTextView = view.findViewById(R.id.typeProduct)
        val priceProduct: MaterialTextView = view.findViewById(R.id.priceProduct)
        val oldPriceProduct: MaterialTextView = view.findViewById(R.id.oldPriceProduct)
        val endPromotionProduct: MaterialTextView = view.findViewById(R.id.endPromotionProduct)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_detail_catalog_products, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.priceProduct.visibility =
            if (item.price != null) View.VISIBLE else View.GONE
        holder.oldPriceProduct.visibility =
            if (item.oldPrice != null) View.VISIBLE else View.GONE
        holder.endPromotionProduct.visibility =
            if (item.discountDate != null) View.VISIBLE else View.GONE


        holder.titleProduct.text = item.name

        holder.typeProduct.text =
            if (item.categoryName != "Масла AODES") item.categoryName.dropLast(1)
            else item.categoryName

        holder.priceProduct.text =
            if (item.price != null) holder.priceProduct.context.getString(
                R.string.price,
                item.price
            ) else ""

        holder.oldPriceProduct.text =
            if (item.oldPrice != null) holder.oldPriceProduct.context.getString(
                R.string.price,
                item.price
            ) else ""

        holder.endPromotionProduct.text =
            if (item.discountDate != null) holder.endPromotionProduct.context.getString(
                R.string.discount,
                item.discountDateRu
            ) else ""

        Glide.with(holder.imageProduct.context)
            .load(ApiConstants.BASE_URL + item.image)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .placeholder(R.drawable.bg_product)
            .into(holder.imageProduct)

        holder.oldPriceProduct.paintFlags =
            holder.oldPriceProduct.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
    }

    override fun getItemCount(): Int = data.size

    fun submitList() {
        notifyDataSetChanged()
    }
}
