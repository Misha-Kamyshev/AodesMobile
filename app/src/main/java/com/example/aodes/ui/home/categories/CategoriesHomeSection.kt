package com.example.aodes.ui.home.categories

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.BuildConfig
import com.example.aodes.R
import com.example.aodes.data.model.catalog.DataCategoryFragment
import com.example.aodes.ui.theme.AllWhite
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.ui.theme.SecondText


@Composable
fun CategoriesSection(
    items: List<DataCategoryFragment>,
    onClickCategory: (id: Int, name: String) -> Unit
) {
    Box(modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Column(
            modifier = Modifier
                .padding(vertical = 30.dp)
        ) {
            items.forEach { item ->
                CardCategories(item, onClickCategory)
            }
        }
    }
}

@Composable
private fun CardCategories(
    item: DataCategoryFragment,
    onClickCategory: (id: Int, name: String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp, start = 16.dp, end = 16.dp)
            .clickable(onClick = { onClickCategory(item.id, item.name) }),
        colors = CardDefaults.cardColors(
            containerColor = DarkBlue,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 32.dp, vertical = 30.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(15.dp))
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(BuildConfig.BASE_URL + item.icon)
                        .crossfade(false)
                        .build(),
                    contentDescription = stringResource(R.string.ic_search),
                    modifier = Modifier.size(50.dp),
                    colorFilter = ColorFilter.tint(AllWhite, BlendMode.SrcIn)
                )
            }
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(top = 18.dp),
                text = item.description,
                fontSize = 18.sp,
                color = SecondText
            )
        }
    }
}
