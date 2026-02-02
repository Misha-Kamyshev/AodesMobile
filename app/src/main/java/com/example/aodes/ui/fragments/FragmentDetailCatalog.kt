package com.example.aodes.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.model.DataCatalogSub
import com.example.aodes.databinding.FragmentCatalogSubBinding
import com.example.aodes.ui.catalog.detail.AdapterDetailCatalog

class FragmentDetailCatalog : Fragment() {
    private var _binding: FragmentCatalogSubBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterDetailCatalog

    companion object {
        private const val ARG_ID = "item_id"
        private const val ARG_TITLE = "item_title"
        private const val ARG_PRODUCTS = "item_products"


        fun newInstance(
            id: Int,
            title: String,
            products: List<DataCatalogSub>
        ): FragmentDetailCatalog {
            val fragment = FragmentDetailCatalog()
            val args = Bundle().apply {
                putInt(ARG_ID, id)
                putString(ARG_TITLE, title)
                putSerializable(ARG_PRODUCTS, ArrayList(products))
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogSubBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapter()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupAdapter() {
        adapter =
            AdapterDetailCatalog(arguments?.getString(ARG_TITLE) ?: "Ошибка загрузки", getProducts())

        binding.recyclerCatalogSub.apply {
            adapter = this@FragmentDetailCatalog.adapter
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        }
    }

    @Suppress("DEPRECATION")
    private fun getProducts(): List<DataCatalogSub> {
        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            arguments
                ?.getSerializable(ARG_PRODUCTS, ArrayList::class.java)
                ?.filterIsInstance<DataCatalogSub>()
                ?: arrayListOf()
        } else {
            (arguments
                ?.getSerializable(ARG_PRODUCTS) as? ArrayList<*>)
                ?.filterIsInstance<DataCatalogSub>()
                ?: emptyList()
        }
    }
}