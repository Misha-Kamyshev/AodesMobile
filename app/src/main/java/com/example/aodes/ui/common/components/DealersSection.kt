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
import com.example.aodes.data.model.DataSpanConfigCompose
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun DealerSection() {
    Box(modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 50.dp)
        ) {
            Text(
                text = "Дилерская сеть AODES:",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 10.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = buildAnnotatedText(
                    fullText = "Более 80 диллерских центров MDV",
                    spans = listOf(
                        DataSpanConfigCompose(
                            start = 0,
                            end = "Более 80".length,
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
                text = "AODES — 86 дилеров в 52 городах",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 20.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Абакан(1), Архангельск(2), Барнаул(3), Белово(1), Бийск(1), Великий Новгород(1), Владивосток(1), Вологда(3), Екатеринбург(5), Иркутск(2), Калининград(1), Кемерово(2), Комсомольск-на-Амуре(1), Котлас(1), Красное поле(1), Красноярск(3), Магадан(2), Магнитогорск(1), Мурманск(1), Нарьян-Мар(1), Нижневартовск(1), Нижний Тагил(1), Новокузнецк(2), Новосибирск(6), Новый Уренгой(1), Ноябрьск(1), Омск(1), Омский район(1), Онега(1), Петрозаводск(1), Петропавловск-Камчатский(2), Плесецк(1), Псковская область(1), Салехард(1), Санкт-Петербург(4), Северодвинск(3), Сургут(3), Сыктывкар(1), Тихвин(1), Тобольск(1), Томск(1), Тюмень(3), Улан-Удэ(3), Хабаровск(1), Ханты-Мансийск(1), Челябинск(2), Череповец(2), Чита(1), Южно-Сахалинск(1), Якутск(1), г. Горно-Алтайск(1), с. Калинино(1).",
                style = TextStyle(
                    fontSize = 13.sp,
                    lineHeight = 15.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
            Button(
                {},
                modifier = Modifier.padding(top = 15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = "Найти дилера",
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
                        text = "Станьте диллером AODES уже сегодня",
                        modifier = Modifier.padding(horizontal = 25.dp),
                        color = Color.White,
                        fontSize = 24.sp,
                        lineHeight = 27.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Заполните короткую анкету на предоставление дилерства",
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
                        Text(text = "Стать дилером", modifier = Modifier.padding(vertical = 6.dp))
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
