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
            val catalogDeferred = async {
                runCatching { ApiClient.apiService.getCategories() }
                    .onFailure { showToast() }
                    .getOrNull()
            }

            val newsDeferred = async {
                runCatching { ApiClient.apiService.getNews() }
                    .onFailure { showToast() }
                    .getOrNull()
            }

            val popularDeferred = async {
                runCatching { ApiClient.apiService.getPopular() }
                    .onFailure { showToast() }
                    .getOrNull()
            }

            val videosDeferred = async {
                runCatching { ApiClient.apiService.getVideos() }
                    .onFailure { showToast() }
                    .getOrNull()
            }

            val eventsDeferred = async {
                runCatching { ApiClient.apiService.getEvents() }
                    .onFailure { showToast() }
                    .getOrNull()
            }

            val catalogList = catalogDeferred.await()
            val newsList = newsDeferred.await()
            val popularList = popularDeferred.await()
            val videosList = videosDeferred.await()
            val eventsList = eventsDeferred.await()

            val adapterList = mutableListOf<SealedHomeFragment>()
            adapterList.add(SealedHomeFragment.Header)
            catalogList?.let { adapterList.add(SealedHomeFragment.Categories(it)) }
            newsList?.let { adapterList.add(SealedHomeFragment.News(it)) }
            popularList?.let { adapterList.add(SealedHomeFragment.Popular(it)) }
            adapterList.add(SealedHomeFragment.Dealers)
            videosList?.let { adapterList.add(SealedHomeFragment.Videos(it)) }
            eventsList?.let { adapterList.add(SealedHomeFragment.Events(it)) }
            adapterList.add(SealedHomeFragment.Contacts)

            adapter.submitList(adapterList)
        }
    }

    private fun showToast() {
        Toast.makeText(
            requireContext(),
            "Не удалось загрузить блок. Попробуйте позже",
            Toast.LENGTH_LONG
        )
            .show()
    }
}