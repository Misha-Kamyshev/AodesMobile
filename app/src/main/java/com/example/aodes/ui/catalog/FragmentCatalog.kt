package com.example.aodes.ui.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.databinding.FragmentCatalogBinding
import com.example.aodes.ui.viewmodel.CategoryViewModel

class FragmentCatalog : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterCatalog
    private val viewModel: CategoryViewModel by activityViewModels()

    companion object {
        private const val ARG_ID = "item_id"
        private const val ARG_TITLE = "item_title"

        fun newInstance(
            id: Int,
            title: String
        ): FragmentCatalog {
            val fragment = FragmentCatalog()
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
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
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
        val catalog = viewModel.categoryData.value
            ?.firstOrNull { it.id == arguments?.getInt(ARG_ID) }

        adapter =
            AdapterCatalog(
                arguments?.getString(ARG_TITLE) ?: "Ошибка загрузки",
                catalog?.products ?: emptyList()
            )

        binding.recyclerCatalogSub.apply {
            adapter = this@FragmentCatalog.adapter
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        }
    }
}
