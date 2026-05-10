package com.example.aodes.ui.common.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.theme.LightGrayText
import com.example.aodes.utils.openUri

@Composable
fun ContactsSection(onClickPrivacy: () -> Unit) {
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
            SocialButtonRow()
        }
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.policy),
            style = TextStyle(
                fontSize = 12.sp,
                color = LightGrayText,
                lineHeight = 14.sp
            )
        )
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
                .clickable(onClick = onClickPrivacy),
            textAlign = TextAlign.Center,
            text = stringResource(R.string.policy_link),
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}


@Composable
private fun SocialButtonRow() {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        SocialButton(
            icon = R.drawable.ic_telegram,
            contentDescription = stringResource(R.string.ic_telegram)
        ) { openUri(context, "https://t.me/odesfamily") }
        SocialButton(
            icon = R.drawable.ic_vk,
            contentDescription = stringResource(R.string.ic_vk)
        ) { openUri(context, "https://vk.com/aodes_mdv") }
        SocialButton(
            icon = R.drawable.ic_youtube,
            contentDescription = stringResource(R.string.ic_youtube)
        ) { openUri(context, "https://www.youtube.com/@aodes_mdv") }
    }
}
