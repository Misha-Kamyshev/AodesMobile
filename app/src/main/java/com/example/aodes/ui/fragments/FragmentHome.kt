package com.example.aodes.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.data.api.ApiClient
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.databinding.FragmentHomeBinding
import com.example.aodes.ui.home.AdapterRecyclerHome
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class FragmentHome : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AdapterRecyclerHome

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
        setupData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = AdapterRecyclerHome(listOf(SealedHomeFragment.Header))
        binding.recyclerHome.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FragmentHome.adapter
        }
    }

    private fun setupData() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val catalogList = async { ApiClient.apiService.getCategories() }
                val newsList = async { ApiClient.apiService.getNews() }
                val popularList = async { ApiClient.apiService.getPopular() }

                adapter.submitList(
                    listOf(
                        SealedHomeFragment.Header,
                        SealedHomeFragment.Categories(catalogList.await()),
                        SealedHomeFragment.News(newsList.await()),
                        SealedHomeFragment.Popular(popularList.await()),
                        SealedHomeFragment.Dealers
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    requireContext(),
                    "Ошибка загрузки, попробуйте позже",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}