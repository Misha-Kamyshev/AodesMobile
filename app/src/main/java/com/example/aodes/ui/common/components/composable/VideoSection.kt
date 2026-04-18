package com.example.aodes.ui.common.components.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.BuildConfig
import com.example.aodes.R
import com.example.aodes.data.model.home.DataVideos

@Composable
fun VideoSection(items: List<DataVideos>) {
    LazyRow {
        items(items) { item ->
            VideoCard(item)
        }
    }
}

@Composable
private fun VideoCard(item: DataVideos) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(BuildConfig.BASE_URL + item.image)
                .crossfade(false)
                .build(),
            contentDescription = stringResource(R.string.preview_video),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f),
            contentScale = ContentScale.Crop
        )
        Image(
            painter = painterResource(R.drawable.ic_play_full),
            modifier = Modifier.size(40.dp),
            alignment = Alignment.Center,
            contentDescription = stringResource(R.string.ic_play)
        )
    }
}
