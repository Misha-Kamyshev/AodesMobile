package com.example.aodes.ui.common.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R

@Composable
fun HeaderBlock(
    title: AnnotatedString,
    painter: Painter,
    modifier: Modifier = Modifier,
    colorText: Color = Color.White
) {
    Box(modifier = modifier) {
        Image(
            painter = painter,
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )
        Text(
            modifier = Modifier
                .padding(10.dp, 50.dp)
                .align(Alignment.BottomStart),
            text = title.toUpperCase(),
            color = colorText,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            lineHeight = 36.sp
        )
    }
}

@Composable
fun HeaderBlock(
    title: AnnotatedString,
    description: String,
    painter: Painter,
    modifier: Modifier = Modifier,
    modifierTitle: Modifier,
    modifierDescription: Modifier,
    paddingBottom: Dp = 100.dp,
    colorText: Color = Color.White
) {
    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        Image(
            painter = painter,
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
        )
        Column(
            modifier = Modifier
                .padding(10.dp)
                .padding(bottom = paddingBottom)
                .align(Alignment.BottomStart)
        ) {
            Text(
                modifier = modifierTitle,
                text = title.toUpperCase(),
                color = colorText,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                lineHeight = 36.sp
            )
            Text(
                modifier = modifierDescription.padding(end = 20.dp),
                text = description,
                color = Color.White,
                fontSize = 16.sp,
                lineHeight = 18.sp,
                style = TextStyle(lineHeight = 16.sp)
            )
        }
    }
}
