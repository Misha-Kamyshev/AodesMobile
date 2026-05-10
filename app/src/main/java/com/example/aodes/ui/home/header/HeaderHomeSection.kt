package com.example.aodes.ui.home.header

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.components.VideoPlayerView
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun HeaderHomeScreen(onClickCatalog: () -> Unit, onClickDealer: () -> Unit) {
    Box(modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        VideoPlayerView(
            Modifier
                .height(700.dp)
        )
        BoxTextView(onClickCatalog, onClickDealer)
    }
}

@Composable
private fun BoxTextView(onClickCatalog: () -> Unit, onClickDealer: () -> Unit) {
    val fullText = stringResource(R.string.home_title_header)
    val coloredText = stringResource(R.string.home_colored_header)
    val start = fullText.indexOf(coloredText)

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedText(
                fullText = fullText,
                spans = listOf(
                    DataSpanConfig(
                        start = start,
                        end = start + coloredText.length,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 300.dp, end = 64.dp),
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            style = TextStyle(
                lineHeight = 36.sp
            )
        )
        Text(
            text = stringResource(R.string.home_description_header),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 16.dp, end = 16.dp),
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            style = TextStyle(
                lineHeight = 18.sp
            )
        )
        Button(
            onClick = onClickCatalog,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 24.dp, end = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.button_catalog),
                modifier = Modifier.padding(vertical = 6.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
            )
        }
        Button(
            onClick = onClickDealer,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 40.dp)
        ) {
            Text(
                text = stringResource(R.string.button_search_dealer),
                modifier = Modifier.padding(vertical = 6.dp),
                fontSize = 14.sp,
            )
        }
    }
}
