package com.example.aodes.ui.product

import android.annotation.SuppressLint
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.annotation.OptIn
import com.example.aodes.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.utils.openUri

@Composable
fun ShortBlockCharacteristic(painter: Int, title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(top = 10.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Column(
            modifier = Modifier.padding(vertical = 25.dp, horizontal = 15.dp)
        ) {
            Image(
                painter = painterResource(painter),
                contentDescription = stringResource(R.string.ic_blocks),
                modifier = Modifier
                    .size(48.dp)
                    .padding(bottom = 10.dp)
            )
            Text(
                modifier = Modifier.padding(bottom = 5.dp),
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = description,
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
fun BlockDescription(text: Map<String, Any>) {
    val blocks = text["blocks"] as? List<*> ?: return

    for (rawBlock in blocks) {
        val block = rawBlock as? Map<*, *> ?: continue

        when (block["type"] as? String) {
            "title" -> {
                Text(
                    modifier = Modifier.padding(bottom = 10.dp, top = 20.dp),
                    text = block["text"] as? String ?: continue,
                    fontSize = 20.sp,
                    lineHeight = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            "text" -> {
                val itemsText = block["items"] as? List<*> ?: continue

                for (text in itemsText) {
                    Text(
                        modifier = Modifier.padding(bottom = 8.dp),
                        text = text as? String ?: continue,
                        fontSize = 16.sp,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

@Composable
fun VideoPlayerBlock(imagePreview: String, videoLink: String) {
    val context = LocalContext.current

    Box(modifier = Modifier.clickable { openUri(context, videoLink) }) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(imagePreview)
                .crossfade(false)
                .build(),
            contentDescription = stringResource(R.string.image_preview_video),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Fit
        )
        Box(
            modifier = Modifier
                .size(50.dp)
                .background(
                    color = Color.Black.copy(alpha = 0.5f),
                    shape = CircleShape
                )
                .align(Alignment.Center),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_play),
                contentDescription = stringResource(R.string.ic_play),
                tint = Color.Unspecified,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun BlockDownloadDocumentation(documentationList: List<Map<String, Any>>) {
    val context = LocalContext.current

    for (documentation in documentationList) {
        val textDocument = documentation["name"] as? String ?: continue
        val linkDocument = documentation["link"] as? String ?: continue

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
                .clickable { openUri(context, linkDocument) },
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        ) {
            Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                Icon(
                    painter = painterResource(R.drawable.ic_pdf),
                    contentDescription = stringResource(R.string.ic_pdf),
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(20.dp)
                        .align(Alignment.CenterVertically),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .align(Alignment.CenterVertically),
                    text = textDocument,
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    textDecoration = TextDecoration.Underline,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
