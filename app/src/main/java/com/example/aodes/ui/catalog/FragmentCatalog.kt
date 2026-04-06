package com.example.aodes.ui.catalog

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.databinding.FragmentCatalogBinding
import com.example.aodes.ui.catalog.detail.FragmentDetailCatalog
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.viewmodel.CatalogViewModel

class FragmentCatalog : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentCatalog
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
        adapter = AdapterFragmentCatalog { item ->
            (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentDetailCatalog.newInstance(item.id, item.name)
            )
        }

        binding.recyclerViewCatalogMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentCatalog.adapter
        }
    }
}
