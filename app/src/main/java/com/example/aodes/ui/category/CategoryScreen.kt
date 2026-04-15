package com.example.aodes.ui.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.aodes.BuildConfig
import com.example.aodes.R
import com.example.aodes.data.model.catalog.DataCategoryFragment

@Composable
fun CategoryScreen(items: List<DataCategoryFragment>, onClick: (DataCategoryFragment) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        items(items) { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp, 16.dp)
                    .clickable { onClick(item) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = BuildConfig.BASE_URL + item.icon,
                    contentDescription = stringResource(R.string.icon_product),
                    modifier = Modifier.size(30.dp)
                )
                Spacer(Modifier.width(16.dp))
                Text(
                    text = item.name,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(16.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_href),
                    contentDescription = stringResource(R.string.icon_arrow)
                )
            }
        }
    }
}
