package com.example.aodes.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogSub
import com.example.aodes.databinding.FragmentCatalogSubBinding
import com.example.aodes.ui.adapters.AdapterCatalogSub

class FragmentCatalogSub: Fragment() {
    private var _binding: FragmentCatalogSubBinding? = null
    private val binding get() = _binding!!

    private val testData: ArrayList<DataCatalogSub> = ArrayList()

    companion object {
        private const val ARG_ID = "item_id"
        private const val ARG_TITLE = "item_title"

        fun newInstance(id: Int, title: String): FragmentCatalogSub {
            val fragment = FragmentCatalogSub()
            val args = Bundle().apply {
                putInt(ARG_ID, id)
                putString(ARG_TITLE, title)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCatalogSubBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setData()

        val adapter = AdapterCatalogSub(testData)
        binding.recyclerViewCatalogSub.adapter = adapter
        binding.recyclerViewCatalogSub.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.nameCatalogSub.text = arguments?.getString("item_title")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setData() {
        testData.clear()
        if (arguments?.getString("item_title") == "Квадроциклы")
            testData.add(DataCatalogSub(1, "PATHCROSS 300L 2026", R.drawable.kv_full))
        else if (arguments?.getString("item_title") == "Снегоходы")
            testData.add(DataCatalogSub(1, "Siberiacross 1000 WT", R.drawable.sn_full))
    }
}