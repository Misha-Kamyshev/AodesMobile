package com.example.aodes.ui.common.components.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.theme.LightGrayText

@Composable
fun ContactsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp, 50.dp)
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.contacts_join),
            color = LightGrayText,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 120.dp),
                horizontalArrangement = Arrangement.Center) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .size(70.dp)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(100)
                        )
                        .background(
                            color = Color.Transparent,
                            shape = RoundedCornerShape(100)
                        )
                        .padding(horizontal = 10.dp)
                ) {
                    Icon(
                        modifier = Modifier
                            .size(30.dp)
                            .align(Alignment.Center),
                        painter = painterResource(R.drawable.ic_telegram),
                        contentDescription = stringResource(R.string.ic_telegram)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .size(70.dp)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(100)
                        )
                        .background(
                            color = Color.Transparent,
                            shape = RoundedCornerShape(100)
                        )
                        .padding(horizontal = 10.dp)
                ) {
                    Icon(
                        modifier = Modifier
                            .size(30.dp)
                            .align(Alignment.Center),
                        painter = painterResource(R.drawable.ic_vk),
                        contentDescription = stringResource(R.string.ic_vk)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .size(70.dp)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onPrimary,
                            shape = RoundedCornerShape(100)
                        )
                        .background(
                            color = Color.Transparent,
                            shape = RoundedCornerShape(100)
                        )
                ) {
                    Icon(
                        modifier = Modifier
                            .size(30.dp)
                            .align(Alignment.Center),
                        painter = painterResource(R.drawable.ic_youtube),
                        contentDescription = stringResource(R.string.ic_youtube)
                    )
                }
            }
        }
        Text(
            modifier = Modifier.fillMaxWidth()
                .padding(top = 20.dp),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.policy),
            style = TextStyle(
                fontSize = 12.sp,
                color = LightGrayText,
                lineHeight = 15.sp
            )
        )
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.policy_link),
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
