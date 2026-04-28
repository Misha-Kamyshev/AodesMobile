package com.example.aodes.ui.about.header

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfigCompose
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun HeaderAboutSection() {
    val fullText = stringResource(R.string.about_title_header).uppercase()
    val coloredText = "AODES"

    Box(modifier = Modifier.fillMaxWidth()) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = painterResource(R.drawable.bg_banner_about),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
        ) {
            Text(
                text = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfigCompose(
                            start = fullText.length - coloredText.length,
                            end = fullText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 36.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 80.dp, bottom = 10.dp)
            )
            Text(
                text = stringResource(R.string.about_description_header),
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .padding(horizontal = 16.dp),
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = Color.White
            )
        }
    }
}
