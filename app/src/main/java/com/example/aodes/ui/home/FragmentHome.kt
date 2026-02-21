package com.example.aodes.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.sealed.InterfaceHomeFragment
import com.example.aodes.data.sealed.SealedGeneralViewModel
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.databinding.FragmentHomeBinding
import com.example.aodes.ui.catalog.detail.FragmentDetailCatalog
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.viewmodel.GeneralViewModel
import com.example.aodes.ui.viewmodel.HomeViewModel

class FragmentHome : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentHome
    private val viewModel: HomeViewModel by activityViewModels()
    private val generalViewModel: GeneralViewModel by activityViewModels()
    private var homeItems: List<InterfaceHomeFragment> = emptyList()
    private var generalItems: List<InterfaceHomeFragment> = emptyList()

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
        generalViewModel.loadData()

        viewModel.homeData.observe(viewLifecycleOwner) { list ->
            homeItems = list
            updateList()
        }

        generalViewModel.generalData.observe(viewLifecycleOwner) { list ->
            generalItems = list
            updateList()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterFragmentHome(
            blocks = mutableListOf(
                SealedHomeFragment.Header,
                SealedGeneralViewModel.Dealers,
                SealedGeneralViewModel.Contacts
            ),
            onCatalogClick = {
                (activity as? FragmentNavigator)?.openCatalog()
            },
            onDealerClick = {},
            onDetailCatalogClick = { item ->
                (activity as? FragmentNavigator)?.openDetailFragment(
                    FragmentDetailCatalog.newInstance(item.id, item.name)
                )
            }
        )
        binding.recyclerHome.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentHome.adapter
        }
    }

    private fun updateList() {
        val merged = mutableListOf<InterfaceHomeFragment>()

        merged.add(SealedHomeFragment.Header)
        merged.addAll(homeItems)
        merged.add(SealedGeneralViewModel.Dealers)
        merged.addAll(generalItems)
        merged.add(SealedGeneralViewModel.Contacts)

        adapter.submitList(merged)
    }
}
