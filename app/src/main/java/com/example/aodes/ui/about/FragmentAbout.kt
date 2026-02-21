package com.example.aodes.ui.about

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.sealed.SealedAboutFragment
import com.example.aodes.databinding.FragmentAboutBinding
import com.example.aodes.ui.common.navigator.FragmentNavigator

class FragmentAbout : Fragment() {
    private var _binding: FragmentAboutBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentAbout

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAboutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterFragmentAbout(
            mutableListOf(
                SealedAboutFragment.Header,
                SealedAboutFragment.BrandHistory,
                SealedAboutFragment.Production,
                SealedAboutFragment.AodesRussia,
                SealedAboutFragment.MarketLeader,
                SealedAboutFragment.MissionValues,
                SealedAboutFragment.ProductAdvantages
            ),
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
}
