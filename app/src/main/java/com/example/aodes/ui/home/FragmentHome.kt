package com.example.aodes.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.databinding.FragmentHomeBinding
import com.example.aodes.ui.catalog.detail.FragmentDetailCatalog
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.viewmodel.HomeViewModel

class FragmentHome : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentHome
    private val viewModel: HomeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        viewModel.loadData()
        viewModel.homeData.observe(viewLifecycleOwner) { adapterList ->
            adapter.submitList(adapterList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterFragmentHome(
            items = listOf(SealedHomeFragment.Header),
            onCatalogClick = {
                (activity as? FragmentNavigator)?.openCatalog()
            },
            onDealerClick = {},
            onDetailCatalogClick = { item ->
                (activity as? FragmentNavigator)?.openDetailFragment(
                    FragmentDetailCatalog.Companion.newInstance(item.id, item.name)
                )
            }
        )
        binding.recyclerHome.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentHome.adapter
        }
    }
}