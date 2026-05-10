package com.example.aodes.ui.common.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun DealerSection(onClickDealer: () -> Unit) {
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
            DealerCard { }
        }
    }
}

@Composable
private fun DealerCard(
    onBecomeDealerClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 37.dp),
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(
                containerColor = DarkBlue
            )
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(R.drawable.peaks),
                    contentDescription = stringResource(R.string.image_background),
                    modifier = Modifier.matchParentSize()
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 70.dp,
                            bottom = 40.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.dealers_section_card_title),
                        modifier = Modifier.padding(horizontal = 25.dp),
                        color = Color.White,
                        fontSize = 24.sp,
                        lineHeight = 27.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = stringResource(R.string.dealers_section_card_description),
                        modifier = Modifier.padding(horizontal = 14.dp),
                        color = Color.White,
                        fontSize = 16.sp,
                        lineHeight = 18.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onBecomeDealerClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(100.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dealers_section_card_button),
                            modifier = Modifier.padding(vertical = 6.dp)
                        )
                    }
                }
            }
        }

        Card(
            modifier = Modifier
                .size(75.dp),
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_avatar),
                    contentDescription = stringResource(R.string.ic_avatar),
                    modifier = Modifier.size(40.dp),
                    tint = Color.White
                )
            }
        }
    }
}
