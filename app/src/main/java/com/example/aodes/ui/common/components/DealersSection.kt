package com.example.aodes.ui.common.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun DealerSection(onClickDealer: () -> Unit) {
//    val titleDealerCard = stringResource(R.string.dealers_section_card_title)
//    val coloredDealerCard = stringResource(R.string.colored_dealers_section_card_title)
//    val startColoredDealerCard = titleDealerCard.indexOf(coloredDealerCard)

    Box(modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 50.dp)
        ) {
            Text(
                text = stringResource(R.string.dealers_section_title_1),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 10.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = buildAnnotatedText(
                    fullText = stringResource(R.string.dealers_section_title_2),
                    spans = listOf(
                        DataSpanConfig(
                            start = 0,
                            end = stringResource(R.string.dealers_section_title_2_colored).length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                modifier = Modifier.padding(bottom = 5.dp),
                style = TextStyle(
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
            Text(
                text = stringResource(R.string.dealers_section_title_3),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 20.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.dealers_section_description),
                style = TextStyle(
                    fontSize = 13.sp,
                    lineHeight = 15.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
            Button(
                onClickDealer,
                modifier = Modifier.padding(top = 15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = stringResource(R.string.dealers_section_button),
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Image(
                painter = painterResource(R.drawable.map),
                contentDescription = stringResource(R.string.image_map),
                contentScale = ContentScale.Fit
            )
//            CardPeaks(
//                title = buildAnnotatedText(
//                    fullText = titleDealerCard,
//                    spans = listOf(
//                        DataSpanConfig(
//                            start = startColoredDealerCard,
//                            end = startColoredDealerCard + coloredDealerCard.length,
//                            color = MaterialTheme.colorScheme.primary
//                        )
//                    )
//                ),
//                description = stringResource(R.string.dealers_section_card_description),
//                buttonText = stringResource(R.string.dealers_section_card_button)
//            )
        }
    }
}
