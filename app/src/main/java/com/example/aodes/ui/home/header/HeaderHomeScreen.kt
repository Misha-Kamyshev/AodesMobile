package com.example.aodes.ui.home.header

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfigCompose
import com.example.aodes.ui.common.components.composable.VideoPlayerView
import com.example.aodes.utils.buildAnnotatedString

@Composable
fun HeaderHomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        VideoPlayerView(
            Modifier
                .fillMaxWidth()
                .height(700.dp)
        )
        BoxTextView()
    }
}

@Preview(showBackground = true)
@Composable
private fun BoxTextView() {
    val text = stringResource(R.string.header_title)
    val highlightText = "ДИСТРИБЬЮТОР AODES"
    val start = text.indexOf(highlightText)
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString(
                text,
                listOf(
                    DataSpanConfigCompose(
                        start,
                        start + highlightText.length,
                        MaterialTheme.colorScheme.primary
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
            text = stringResource(R.string.text_home_header),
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
            {},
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
            {},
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
