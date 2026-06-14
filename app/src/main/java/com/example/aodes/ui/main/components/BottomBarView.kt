package com.example.aodes.ui.main.components

import com.example.aodes.R
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

//class BottomBarView @JvmOverloads constructor(
//    context: Context,
//    attrs: AttributeSet? = null
//) : LinearLayout(context, attrs) {
//    enum class Item { HOME, NEWS, CATALOG, MENU }
//
//    private lateinit var navHome: ImageView
//    private lateinit var navNews: ImageView
//    private lateinit var navCatalog: ImageView
//    private lateinit var navMenu: ImageView
//    lateinit var onItemSelected: ((Item) -> Unit)
//    private var currentItem: Item? = null
//
//    init {
//        orientation = HORIZONTAL
//        inflate(context, R.layout.view_bottom_bar, this)
//    }
//
//    override fun onFinishInflate() {
//        super.onFinishInflate()
//
//        navHome = findViewById(R.id.nav_home)
//        navNews = findViewById(R.id.nav_news)
//        navCatalog = findViewById(R.id.nav_catalog)
//        navMenu = findViewById(R.id.nav_menu)
//
//        navHome.setOnClickListener { select(Item.HOME) }
//        navNews.setOnClickListener { select(Item.NEWS) }
//        navCatalog.setOnClickListener { select(Item.CATALOG) }
//        navMenu.setOnClickListener { select(Item.MENU) }
//    }
//
//    fun select(item: Item) {
//        onItemSelected.invoke(item)
//        renderSelection(item)
//    }
//}

enum class BottomBarItem { HOME, NEWS, CATEGORY, MENU }

@Composable
fun BottomBar(
    currentItem: BottomBarItem?,
    onItemSelected: (BottomBarItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomBarIcon(
            icon = R.drawable.ic_home,
            contentDescription = stringResource(R.string.menu_home),
            selected = currentItem == BottomBarItem.HOME,
            onClick = { onItemSelected(BottomBarItem.HOME) },
            modifier = Modifier.weight(1f)
        )
        BottomBarIcon(
            icon = R.drawable.ic_news,
            contentDescription = stringResource(R.string.menu_news),
            selected = currentItem == BottomBarItem.NEWS,
            onClick = { onItemSelected(BottomBarItem.NEWS) },
            modifier = Modifier.weight(1f)
        )
        BottomBarIcon(
            icon = R.drawable.ic_catalog,
            contentDescription = stringResource(R.string.menu_catalog),
            selected = currentItem == BottomBarItem.CATEGORY,
            onClick = { onItemSelected(BottomBarItem.CATEGORY) },
            modifier = Modifier.weight(1f)
        )
        BottomBarIcon(
            icon = R.drawable.ic_menu,
            contentDescription = stringResource(R.string.menu_menu),
            selected = currentItem == BottomBarItem.MENU,
            onClick = { onItemSelected(BottomBarItem.MENU) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun BottomBarIcon(
    icon: Int,
    contentDescription: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }

    val scale by animateFloatAsState(
        targetValue = if (selected) 1.3f else 1f,
        animationSpec = tween(
            durationMillis = 180,
            easing = FastOutSlowInEasing
        ),
        label = "bottom_bar_scale"
    )

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            colorFilter = ColorFilter.tint(
                if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
            ),
            modifier = Modifier
                .height(20.dp)
                .scale(scale)
                .clickable(
                    indication = null,
                    interactionSource = interactionSource
                )  { onClick() }
        )
    }
}
