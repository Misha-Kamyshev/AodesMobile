package com.example.aodes.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aodes.R
import com.example.aodes.data.model.DataCatalogMenu
import com.example.aodes.data.model.DataEventRecyclerHome
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.data.model.DataPopularRecyclerHome
import com.example.aodes.data.model.DataVideosRecyclerHome
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.databinding.FragmentHomeBinding
import com.example.aodes.ui.home.AdapterRecyclerHome

class FragmentHome : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = AdapterRecyclerHome(
            listOf(
                SealedHomeFragment.Header,
                SealedHomeFragment.Categories(
                    listOf(
                        DataCatalogMenu(
                            1,
                            "Квадроциклы",
                            "Квадроциклы AODES с двигателями 650 см³, 800 см³ и 1000 см³ на короткой (одноместной) и длинной (двухместной) базе",
                            R.drawable.kv_1
                        ),
                        DataCatalogMenu(
                            2,
                            "Снегоходы",
                            "Утилитарные снегоходы AODES SnowCross и SiberiaCross с двумя вариантами гусениц: 508 мм и 600 мм, с двумя вариантами подвесок: рычажной и телескопической, с объемом двигателя 1000 см.",
                            R.drawable.sn_1
                        ),
                        DataCatalogMenu(
                            3,
                            "Квадроциклы",
                            "Квадроциклы AODES с двигателями 650 см³, 800 см³ и 1000 см³ на короткой (одноместной) и длинной (двухместной) базе",
                            R.drawable.kv_1
                        ),
                        DataCatalogMenu(
                            4,
                            "Снегоходы",
                            "Утилитарные снегоходы AODES SnowCross и SiberiaCross с двумя вариантами гусениц: 508 мм и 600 мм, с двумя вариантами подвесок: рычажной и телескопической, с объемом двигателя 1000 см.",
                            R.drawable.sn_1
                        )
                    )
                ),
                SealedHomeFragment.News(
                    listOf(
                        DataNewsRecyclerHome(
                            1,
                            "«Цена, которая греет» — снегоход AODES от 1 200 000 ₽",
                            "Только до 31 января 2026 года, при покупке снегохода AODES Snowcross 1000 SWT действует специальная цена на данную модель.",
                            R.drawable.news_test,
                            "Условия акции  >"
                        ),
                        DataNewsRecyclerHome(
                            1,
                            "Выгода до 300 000 ₽ на технику AODES",
                            "Только до 31 января 2026 года специальные предложения на модельный ряд AODES с выгодой до 300 000 рублей!",
                            R.drawable.news_test,
                            "Подробные условия  >")
                    )
                ),
                SealedHomeFragment.Popular(
                    listOf(
                        DataPopularRecyclerHome(
                            1,
                            R.drawable.test_popular,
                            "Снегоход",
                            "Snowcross 1000 WT",
                            1690000,
                            1520000,
                            "31.01.2026"
                        ),
                        DataPopularRecyclerHome(
                            1,
                            R.drawable.test_popular,
                            "Мотовездеход",
                            "DESERTCROSS 1000CC-3 2025",
                            2495000,
                            2245000,
                            "31.01.2026"
                        )
                    )
                ),
                SealedHomeFragment.Dealers,
                SealedHomeFragment.Videos(
                    listOf(
                        DataVideosRecyclerHome(
                            "",
                            R.drawable.news_test
                        ),
                        DataVideosRecyclerHome(
                            "",
                            R.drawable.news_test
                        ),
                        DataVideosRecyclerHome(
                            "",
                            R.drawable.news_test
                        ),
                        DataVideosRecyclerHome(
                            "",
                            R.drawable.news_test
                        )
                    )
                ),
                SealedHomeFragment.Events(
                    listOf(
                        DataEventRecyclerHome(
                            1,
                            "Большая экспедиция «Весь Урал — на снегоходах»",
                            "Медиапроект-экспедиция через весь Урал на снегоходах AODES, при поддержке официального дистрибьютора техники AODES в России, компании МДВ Групп.",
                            R.drawable.news_test
                        ),
                        DataEventRecyclerHome(
                            2,
                            "Программа рассрочки на технику AODES",
                            "Простой и удобный способ стать собственником AODES уже сейчас!",
                            R.drawable.news_test
                        )
                    )
                ),
                SealedHomeFragment.Contacts
            )
        )

        binding.recyclerHome.adapter = adapter
        binding.recyclerHome.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}