package com.example.aodes.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.model.DataCatalogFragment
import com.example.aodes.databinding.FragmentCatalogBinding
import com.example.aodes.ui.catalog.AdapterCatalogMenu
import com.example.aodes.ui.viewmodel.CatalogViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class FragmentCatalog : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterCatalogMenu
    private val viewModel: CatalogViewModel by activityViewModels()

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

        setupRecycler()
        viewModel.loadData()
        viewModel.catalogData.observe(viewLifecycleOwner) { adapterList ->
            adapter.submitList(adapterList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterCatalogMenu { item ->
            (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentCatalogSub.newInstance(item.id, item.name, item.products)
            )
        }

        binding.recyclerViewCatalogMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentCatalog.adapter
        }
    }
}