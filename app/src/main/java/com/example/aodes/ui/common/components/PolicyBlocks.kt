package com.example.aodes.ui.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OperatorBlock(title: String, text: String) {
    PolicyText(
        text = title,
        fontSize = 20.sp,
        lineHeight = 23.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 10.dp)
    )

    Row(
        modifier = Modifier.height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .width(2.dp)
                .fillMaxHeight()
                .background(Color.Red)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            modifier = Modifier.align(Alignment.CenterVertically),
            text = text,
            fontSize = 14.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun MainTitleBlock(text: String) {
    PolicyText(
        text = text,
        fontSize = 24.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 30.dp, bottom = 14.dp)
    )
}

@Composable
fun TitleBlock(text: String) {
    PolicyText(
        text = text,
        fontSize = 20.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 14.dp, bottom = 10.dp)
    )
}

@Composable
fun SubtitleBlock(text: String) {
    PolicyText(
        text = text,
        fontSize = 16.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 10.dp, bottom = 10.dp)
    )
}

@Composable
fun TextBlock(items: List<String>) {
    items.forEach { text ->
        PolicyText(
            text = text,
            fontSize = 14.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(bottom = 8.dp)
        )
    }
}

@Composable
fun BulletedBlock(items: List<String>) {
    items.forEach { item ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        ) {
            Text(
                text = "—  ",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                modifier = Modifier.padding(top = 3.dp),
                text = item,
                fontSize = 14.sp,
                lineHeight = 16.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun PolicyText(
    text: String,
    fontSize: TextUnit,
    lineHeight: TextUnit,
    fontWeight: FontWeight,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier.fillMaxWidth(),
        text = text,
        fontSize = fontSize,
        lineHeight = lineHeight,
        fontWeight = fontWeight,
        color = MaterialTheme.colorScheme.onBackground
    )
}
