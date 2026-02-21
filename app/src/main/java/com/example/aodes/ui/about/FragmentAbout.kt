package com.example.aodes.ui.about

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.sealed.InterfaceAboutFragment
import com.example.aodes.data.sealed.SealedAboutFragment
import com.example.aodes.data.sealed.SealedGeneralViewModel
import com.example.aodes.databinding.FragmentAboutBinding
import com.example.aodes.ui.common.navigator.FragmentNavigator
import com.example.aodes.ui.viewmodel.GeneralViewModel

class FragmentAbout : Fragment() {
    private var _binding: FragmentAboutBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentAbout
    private val generalViewModel: GeneralViewModel by activityViewModels()
    private var aboutItems: List<InterfaceAboutFragment> = emptyList()
    private var generalItems: List<InterfaceAboutFragment> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAboutBinding.inflate(inflater, container, false)

        aboutItems = listOf(
            SealedAboutFragment.Header,
            SealedAboutFragment.BrandHistory,
            SealedAboutFragment.Production,
            SealedAboutFragment.AodesRussia,
            SealedAboutFragment.MarketLeader,
            SealedAboutFragment.MissionValues,
            SealedAboutFragment.ProductAdvantages
        )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        generalViewModel.loadData()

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
        adapter = AdapterFragmentAbout(
            blocks = aboutItems.toMutableList(),
            onCatalogClick = { (activity as? FragmentNavigator)?.openCatalog() },
            onBuyClick = { (activity as? FragmentNavigator) },
            onServiceClick = { (activity as? FragmentNavigator) },
            onDealerClick = { (activity as? FragmentNavigator) }
        )

        binding.recyclerAbout.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentAbout.adapter
        }
    }

    private fun updateList() {
        val merged: MutableList<InterfaceAboutFragment> = mutableListOf()

        merged.addAll(aboutItems)
        merged.add(SealedGeneralViewModel.Dealers)
        merged.addAll(generalItems)
        merged.add(SealedGeneralViewModel.Contacts)

        adapter.submitData(merged)
    }
}
