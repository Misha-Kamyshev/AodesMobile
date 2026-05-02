package com.example.aodes.ui.common.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R

@Composable
fun QuotesCard(text: String) {
    Row(
        modifier = Modifier.padding(top = 10.dp),
    ) {
        Image(
            modifier = Modifier
                .size(30.dp)
                .padding(end = 10.dp),
            painter = painterResource(R.drawable.ic_quotes),
            contentDescription = null
        )
        Text(
            modifier = Modifier.weight(1f),
            text = text,
            fontSize = 20.sp,
            lineHeight = 22.sp,
            textAlign = TextAlign.Justify,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
