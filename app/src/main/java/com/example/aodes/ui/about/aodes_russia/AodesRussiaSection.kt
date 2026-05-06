package com.example.aodes.ui.about.aodes_russia

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun AodesRussiaSection() {
    val fullText = stringResource(R.string.about_aodes_russia_title)
    val coloredText = stringResource(R.string.about_aodes_russia_title_colored)
    val indexStart = fullText.indexOf(coloredText)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 60.dp, bottom = 30.dp)
        ) {
            Text(
                text = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfig(
                            start = indexStart,
                            end = fullText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp
            )
            Text(
                text = stringResource(R.string.about_aodes_russia_description),
                modifier = Modifier.padding(top = 10.dp),
                fontSize = 20.sp,
                lineHeight = 23.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Image(
                painter = painterResource(R.drawable.about_aodes_russia),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
        }
    }
}
