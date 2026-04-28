package com.example.aodes.ui.contacts

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R

@Composable
fun ContactsHeader() {
    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(R.drawable.bg_banner_contacts),
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
        )
        Column(
            modifier = Modifier
                .padding(10.dp)
                .padding(bottom = 100.dp)
                .align(Alignment.BottomStart)
        ) {
            Text(
                modifier = Modifier.padding(bottom = 10.dp),
                text = "Контакты".uppercase(),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
            )
            Text(
                modifier = Modifier.padding(end = 20.dp),
                text = "Компания «МДВ Групп» — официальный Дистрибьютор AODES в Северо-Западном, Уральском, Сибирском и Дальневосточном федеральных округах.",
                color = Color.White,
                fontSize = 14.sp,
                style = TextStyle(lineHeight = 16.sp)
            )
        }
    }
}
