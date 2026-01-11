package com.example.aodes.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogMenu
import com.example.aodes.databinding.FragmentCatalogBinding
import com.example.aodes.ui.adapters.AdapterCatalogMenu

class FragmentCatalog : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private val testData: ArrayList<DataCatalogMenu> = ArrayList()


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

        val navigator = activity as? FragmentNavigator

        setTestData()

        val adapter = AdapterCatalogMenu(testData) { item ->
            navigator?.navigateToCatalogItem(item.id, item.name)
        }
        binding.recyclerViewCatalogMenu.adapter = adapter
        binding.recyclerViewCatalogMenu.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setTestData() {
        testData.add(DataCatalogMenu(1, "Квадроциклы", null, R.drawable.kv_1))
        testData.add(DataCatalogMenu(2, "Снегоходы", null, R.drawable.sn_1))
    }

}