package com.example.aodes.ui.adapters

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.aodes.R
import com.example.aodes.data.model.DataNewsRecyclerHome
import com.example.aodes.data.sealed.SealedHomeFragment
import com.example.aodes.ui.adapters.home.AdapterHomeCatalogsButton
import com.example.aodes.ui.adapters.home.AdapterHomeNews
import com.example.aodes.ui.adapters.home.AdapterHomePopularModel
import com.google.android.material.tabs.TabLayout

class AdapterRecyclerHome(
    private val blocks: List<SealedHomeFragment>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_CATEGORIES = 1
        private const val TYPE_NEWS = 2
        private const val TYPE_POPULAR = 3
//        private const val TYPE_DEALERS = 4
//        private const val TYPE_EVENTS = 5
    }

    override fun getItemViewType(position: Int): Int = when (blocks[position]) {
        is SealedHomeFragment.Header -> TYPE_HEADER
        is SealedHomeFragment.Categories -> TYPE_CATEGORIES
        is SealedHomeFragment.News -> TYPE_NEWS
        is SealedHomeFragment.Popular -> TYPE_POPULAR
//        is SealedHomeFragment.Dealers -> TYPE_DEALERS
//        is SealedHomeFragment.Events -> TYPE_EVENTS
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder =
        when (viewType) {
            TYPE_HEADER -> HeaderVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.block_home_header, parent, false)
            )

            TYPE_CATEGORIES -> CategoriesVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.block_home_catalogs_button, parent, false)
            )

            TYPE_NEWS -> NewsVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.block_home_news, parent, false)
            )

            TYPE_POPULAR -> PopularModelVH(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.block_home_popular_model, parent, false)
            )

            else -> throw IllegalArgumentException("Unknown viewType $viewType")
        }


    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val block = blocks[position]) {
            is SealedHomeFragment.Header -> {}
            is SealedHomeFragment.Categories -> {
                val view = holder as CategoriesVH
                view.adapter.submitList(block.items)
            }

            is SealedHomeFragment.News -> {
                val view = holder as NewsVH
                view.bind(block.items)
            }
            is SealedHomeFragment.Popular -> {
                val view = holder as PopularModelVH
                view.adapter.submitList(block.items)
            }
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        if (holder is NewsVH) {
            holder.stopAutoScroll()
        }
        super.onViewRecycled(holder)
    }

    override fun getItemCount(): Int = blocks.size


    class HeaderVH(view: View) : RecyclerView.ViewHolder(view)
    class CategoriesVH(view: View) : RecyclerView.ViewHolder(view) {
        val adapter = AdapterHomeCatalogsButton()
        private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeButtonsCatalog)

        init {
            recycler.adapter = adapter
            recycler.layoutManager = LinearLayoutManager(recycler.context)
        }
    }

    class NewsVH(view: View) : RecyclerView.ViewHolder(view) {
        private val adapter = AdapterHomeNews()
        private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomeNews)
        private val indicator: TabLayout = view.findViewById(R.id.homeNewsIndicator)
        private val snapHelper = PagerSnapHelper()
        private val autoScrollDelay = 5_000L
        private val handler = android.os.Handler(android.os.Looper.getMainLooper())
        private var autoScrollRunnable: Runnable? = null


        init {
            recycler.layoutManager = LinearLayoutManager(
                recycler.context,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            recycler.adapter = adapter
            snapHelper.attachToRecyclerView(recycler)

            recycler.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                    val layoutManager = rv.layoutManager as LinearLayoutManager
                    val first = layoutManager.findFirstVisibleItemPosition()
                    val last = layoutManager.findLastVisibleItemPosition()

                    var activePosition = first

                    for (i in first..last) {
                        val view = layoutManager.findViewByPosition(i) ?: continue

                        val visibleWidth =
                            (view.right.coerceAtMost(rv.width) - view.left.coerceAtLeast(0)).toFloat()
                        val visiblePercent = visibleWidth / view.width.toFloat()

                        if (visiblePercent >= 0.5f) {
                            activePosition = i
                            break
                        }
                    }

                    for (j in 0 until indicator.tabCount) {
                        indicator.getTabAt(j)?.customView?.isSelected = j == activePosition
                    }
                }
            })
        }

        fun bind(items: List<DataNewsRecyclerHome>) {
            adapter.submitList(items)
            setupIndicator(items.size)
            startAutoScroll()
        }

        private fun setupIndicator(count: Int) {
            indicator.removeAllTabs()
            repeat(count) {
                val tab = indicator.newTab()

                val tabView = View(indicator.context).apply {
                    layoutParams = LinearLayout.LayoutParams(15.dp, 15.dp).apply {
                        marginStart = 1.dp
                        marginEnd = 1.dp
                    }
                    background = ContextCompat.getDrawable(context, R.drawable.news_dot_selector)
                }

                tab.customView = tabView
                indicator.addTab(tab)
            }
            indicator.getTabAt(0)?.select()
        }

        private fun startAutoScroll() {
            stopAutoScroll()

            autoScrollRunnable = object : Runnable {
                override fun run() {
                    val layoutManager = recycler.layoutManager as LinearLayoutManager
                    val itemCount = adapter.itemCount
                    if (itemCount == 0) return

                    val currentPosition = layoutManager.findFirstVisibleItemPosition()
                    val nextPosition =
                        if (currentPosition == itemCount - 1) 0 else currentPosition + 1

                    recycler.smoothScrollToPosition(nextPosition)

                    handler.postDelayed(this, autoScrollDelay)
                }
            }

            handler.postDelayed(autoScrollRunnable!!, autoScrollDelay)
        }

        fun stopAutoScroll() {
            autoScrollRunnable?.let { handler.removeCallbacks(it) }
            autoScrollRunnable = null
        }


        val Int.dp get() = (this * Resources.getSystem().displayMetrics.density).toInt()
    }

    class PopularModelVH(view: View) : RecyclerView.ViewHolder(view) {
        val adapter = AdapterHomePopularModel()
        private val recycler: RecyclerView = view.findViewById(R.id.recyclerHomePopularModel)

        init {
            recycler.adapter = adapter
            recycler.layoutManager = LinearLayoutManager(
                recycler.context,
                LinearLayoutManager.HORIZONTAL,
                false)
        }
    }
}
