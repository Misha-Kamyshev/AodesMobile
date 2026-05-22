package com.example.aodes.ui.product

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.aodes.R
import com.example.aodes.ui.theme.LightGrayText

@Composable
fun CharacteristicsBlock(characteristicsList: List<*>) {
    Text(
        modifier = Modifier.padding(top = 20.dp, bottom = 20.dp),
        text = stringResource(R.string.title_characteristics),
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
    CharacteristicsField(characteristicsList)
}

@Composable
private fun CharacteristicsField(characteristicsList: List<*>) {
    for (rawCharacteristics in characteristicsList) {
        val characteristics = rawCharacteristics as? Map<*, *> ?: continue
        val title = characteristics["title"] as? String ?: continue
        val items = characteristics["items"] as? List<*> ?: continue

        ExpandableInfoBlock(title, items)
    }
}

@Composable
fun ExpandableInfoBlock(title: String, items: List<*>) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Icon(
                    modifier = Modifier
                        .size(20.dp)
                        .align(Alignment.CenterVertically),
                    painter = if (expanded) {
                        painterResource(R.drawable.ic_close)
                    } else {
                        painterResource(R.drawable.ic_href)
                    },
                    contentDescription = stringResource(R.string.ic_open_close),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    for (rawItem in items) {
                        val item = rawItem as? Map<*, *> ?: continue
                        val title = item["title"] as? String ?: continue
                        val text = item["text"] as? String ?: continue
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                        ) {
                            Text(
                                text = title,
                                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                                color = LightGrayText
                            )
                            Text(
                                text = text
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BlockDimensions(
    dimensionsPhoto: String,
    length: String,
    height: String,
    clearance: String,
    wheelBase: String,
    width: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(bottom = 30.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(dimensionsPhoto)
                .crossfade(false)
                .build(),
            contentDescription = stringResource(R.string.image_dimensions),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
        )
        Image(
            painter = painterResource(R.drawable.dimensions),
            contentDescription = stringResource(R.string.image_dimensions),
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            text = length,
            modifier = Modifier.align(Alignment.TopCenter),
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = height,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .rotate(-90f)
                .offset(y = (-40).dp),
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = clearance,
            modifier = Modifier
                .padding(bottom = 45.dp, end = 40.dp)
                .align(Alignment.BottomCenter)
                .width(60.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = wheelBase,
            modifier = Modifier.align(Alignment.BottomCenter),
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = width,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .width(50.dp)
                .padding(bottom = 40.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
