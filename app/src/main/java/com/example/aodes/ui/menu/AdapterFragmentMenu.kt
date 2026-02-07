package com.example.aodes.ui.menu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.sealed.SealedMenuItem
import com.google.android.material.textview.MaterialTextView

class AdapterFragmentMenu(
    private val data: List<SealedMenuItem>,
    private val onClick: (SealedMenuItem) -> Unit
): RecyclerView.Adapter<AdapterFragmentMenu.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: MaterialTextView = view.findViewById(R.id.titleMenu)
        fun bind(item: SealedMenuItem, onClick: (SealedMenuItem) -> Unit) {
            title.setText(item.titleRes())
            itemView.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val view = inflater.inflate(R.layout.item_menu, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(data[position], onClick)
    }

    override fun getItemCount(): Int = data.size
}