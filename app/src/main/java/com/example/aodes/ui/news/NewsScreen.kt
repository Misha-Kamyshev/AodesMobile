package com.example.aodes.ui.news

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import com.example.aodes.ui.common.components.header.HeaderBlock
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.BuildConfig
import com.example.aodes.R
import com.example.aodes.data.model.news.DataNews
import com.example.aodes.ui.theme.BlackLight
import com.example.aodes.ui.theme.DisableIndicatorLight
import com.example.aodes.ui.theme.GrayLight

@Composable
fun NewsScreen(items: List<DataNews>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            HeaderBlock(
                "Новости",
                painterResource(R.drawable.bg_banner_news),
                Modifier.padding(bottom = 15.dp)
            )
        }
        items(items) { item ->
            ItemNews(item)
        }
    }
}

@Composable
fun ItemNews(item: DataNews) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 400.dp)
            .padding(start = 4.dp, end = 4.dp, bottom = 5.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, DisableIndicatorLight),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Column (modifier = Modifier.padding(20.dp)) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(BuildConfig.BASE_URL + item.previewImage)
                    .crossfade(false)
                    .build(),
                contentDescription = stringResource(R.string.image_events),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.5f)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Fit
            )
            Text(
                text = item.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = BlackLight,
                modifier = Modifier.padding(top = 10.dp)
            )
            Text(
                text = item.previewText,
                fontSize = 14.sp,
                color = GrayLight,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
    }
}
