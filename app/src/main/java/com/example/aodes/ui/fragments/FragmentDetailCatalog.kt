package com.example.aodes.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.model.DataDetailCatalog
import com.example.aodes.databinding.FragmentDetailCatalogBinding
import com.example.aodes.ui.catalog.detail.AdapterDetailCatalog
import com.example.aodes.ui.viewmodel.CatalogViewModel

class FragmentDetailCatalog : Fragment() {
    private var _binding: FragmentDetailCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterDetailCatalog
    private val viewModel: CatalogViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "item_id"
        private const val ARG_TITLE = "item_title"

        fun newInstance(
            id: Int,
            title: String
        ): FragmentDetailCatalog {
            val fragment = FragmentDetailCatalog()
            val args = Bundle().apply {
                putInt(ARG_ID, id)
                putString(ARG_TITLE, title)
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
        _binding = FragmentDetailCatalogBinding.inflate(inflater, container, false)

        viewModel.loadData()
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
        val catalog =  viewModel.catalogData.value
            ?.firstOrNull { it.id == arguments?.getInt(ARG_ID) }

        adapter =
            AdapterDetailCatalog(arguments?.getString(ARG_TITLE) ?: "Ошибка загрузки", catalog?.products ?: emptyList())

        binding.recyclerCatalogSub.apply {
            adapter = this@FragmentDetailCatalog.adapter
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        }
    }
}