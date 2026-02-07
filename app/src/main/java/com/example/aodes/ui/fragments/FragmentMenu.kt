package com.example.aodes.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.sealed.SealedMenuItem
import com.example.aodes.databinding.FragmentMenuBinding
import com.example.aodes.ui.menu.AdapterFragmentMenu

class FragmentMenu : Fragment() {
    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterFragmentMenu
    private val menuItem: List<SealedMenuItem> = listOf(
        SealedMenuItem.AboutCompany,
        SealedMenuItem.News,
        SealedMenuItem.Dealers,
        SealedMenuItem.Parts,
        SealedMenuItem.Contacts,
        SealedMenuItem.MaintenanceTips,
        SealedMenuItem.Warranty,
        SealedMenuItem.Policy
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
    }

    private fun setupRecycler() {
        adapter = AdapterFragmentMenu(menuItem) { item -> {}}

        binding.recyclerMenu.apply {
            adapter = this@FragmentMenu.adapter
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.VERTICAL,
                false
            )
        }
    }
}