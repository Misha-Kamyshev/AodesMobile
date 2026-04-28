package com.example.aodes.ui.about.mission_values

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
fun MissionValuesSection() {
    val fullText = stringResource(R.string.about_mission_values_text_1)
    val coloredText = "создавать и совершенствовать товары для активного отдыха"
    val indexStart = fullText.indexOf(coloredText)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(vertical = 40.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfigCompose(
                            start = indexStart,
                            end = indexStart + coloredText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                lineHeight = 23.sp,
                textAlign = TextAlign.Justify
            )
            Text(
                text = stringResource(R.string.about_mission_values_text_2),
                modifier = Modifier.padding(top = 15.dp),
                fontSize = 14.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Justify
            )
            CardMissionValues()
        }
    }
}

@Composable
private fun CardMissionValues() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 30.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(R.drawable.about_mission_values),
            contentDescription = null,
            modifier = Modifier.height(350.dp),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.primary)
                .align(Alignment.BottomCenter)
                .height(80.dp)
        ) {
            Text(
                text = stringResource(R.string.about_mission_values_image_description),
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 30.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 16.sp,
                lineHeight = 18.sp
            )
        }
    }
}
