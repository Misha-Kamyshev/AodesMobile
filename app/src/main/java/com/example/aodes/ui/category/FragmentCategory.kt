package com.example.aodes.ui.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.databinding.FragmentCategoryBinding
import com.example.aodes.ui.catalog.FragmentCatalog
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.viewmodel.CategoryViewModel

class FragmentCategory : Fragment() {
    private var _binding: FragmentCategoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentCategory
    private val viewModel: CategoryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        viewModel.loadData()
        viewModel.categoryData.observe(viewLifecycleOwner) { adapterList ->
            adapter.submitList(adapterList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterFragmentCategory { item ->
            (activity as? FragmentNavigator)?.openDetailFragment(
                FragmentCatalog.newInstance(item.id, item.name)
            )
        }

        binding.recyclerViewCatalogMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentCategory.adapter
        }
    }
}
