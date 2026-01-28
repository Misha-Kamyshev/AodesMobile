package com.example.aodes.ui.home.popularModel

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.aodes.R
import com.example.aodes.data.api.ApiConstants
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.google.android.material.textview.MaterialTextView

class AdapterHomePopularModel : RecyclerView.Adapter<AdapterHomePopularModel.ViewHolder>() {
    private val data = mutableListOf<DataPopularRecyclerHome>()
    private var itemWidth = 0

    class ViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val typeModel: MaterialTextView = view.findViewById(R.id.typeProduct)
        val imagePopularModel: ImageView = view.findViewById(R.id.imagePopularModel)
        val titlePopularModel: MaterialTextView = view.findViewById(R.id.titlePopularModel)
        val oldPrice: MaterialTextView = view.findViewById(R.id.oldPricePopularModel)
        val newPrice: MaterialTextView = view.findViewById(R.id.newPricePopularModel)
        val endPromotion: MaterialTextView = view.findViewById(R.id.endPromotionPopularModel)
        val item: ConstraintLayout = view.findViewById(R.id.itemHomePopularModel)
    }

    fun submitList(newData: List<DataPopularRecyclerHome>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_home_popular_model, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]

        holder.typeModel.text = item.categoryName
        holder.titlePopularModel.text = item.name
        holder.oldPrice.text = item.oldPrice.toString() + " Р"
        holder.newPrice.text = item.price.toString() + " Р"
        holder.endPromotion.text = "АКЦИЯ до " + item.discountDateRu

        Glide.with(holder.imagePopularModel.context)
            .load(ApiConstants.BASE_URL + item.image)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(holder.imagePopularModel)

        holder.oldPrice.paintFlags =
            holder.oldPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

        if (itemWidth == 0) {
            val dm = holder.itemView.context.resources.displayMetrics
            itemWidth = (dm.widthPixels * 0.8f).toInt()
        }

        val params = holder.item.layoutParams
        params.width = itemWidth
        holder.item.layoutParams = params
    }

    override fun getItemCount(): Int = data.size
}