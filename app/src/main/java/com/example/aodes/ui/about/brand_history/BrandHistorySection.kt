package com.example.aodes.ui.about.brand_history

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfigCompose
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun BrandHistorySection() {
    val fullText = stringResource(R.string.about_brand_description)
    val coloredText =
        "Бренд сочетает в себе многолетний опыт разработок с современными технологиями и безупречным качеством"
    val startIndex = fullText.indexOf(coloredText)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp, bottom = 30.dp)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfigCompose(
                            start = startIndex,
                            end = startIndex + coloredText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 22.sp,
                lineHeight = 25.sp,
                modifier = Modifier.padding(bottom = 20.dp),
                textAlign = TextAlign.Justify
            )
            CardBrandHistory()
            Text(
                text = stringResource(R.string.about_brand_image_description),
                modifier = Modifier.padding(top = 20.dp),
                fontSize = 15.sp,
                lineHeight = 17.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.about_brand_image_description_2),
                modifier = Modifier.padding(top = 10.dp),
                fontSize = 15.sp,
                lineHeight = 17.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun CardBrandHistory() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Transparent)
    ) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = painterResource(R.drawable.about_brand_history),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.primary),
        ) {
            Text(
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .align(Alignment.Center),
                text = stringResource(R.string.about_brand_image_text),
                fontSize = 17.sp,
                lineHeight = 19.sp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
