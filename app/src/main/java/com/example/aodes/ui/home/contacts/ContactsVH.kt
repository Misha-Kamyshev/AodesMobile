package com.example.aodes.ui.home.contacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R

class ContactsVH(view: View) : RecyclerView.ViewHolder(view) {
    companion object {
        fun from(parent: ViewGroup): ContactsVH {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.block_home_contacts, parent, false)
            return ContactsVH(view)
        }
    }
}