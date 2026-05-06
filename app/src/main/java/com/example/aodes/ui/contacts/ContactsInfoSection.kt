package com.example.aodes.ui.contacts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R

@Composable
fun BlockContacts() {
    Text(
        modifier = Modifier.padding(bottom = 8.dp),
        text = stringResource(R.string.contacts_info_legal_address_title),
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Text(
        modifier = Modifier.padding(bottom = 20.dp),
        text = stringResource(R.string.contacts_info_legal_address_value),
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 16.sp,
        style = TextStyle(lineHeight = 18.sp)
    )
    Text(
        modifier = Modifier.padding(bottom = 8.dp),
        text = stringResource(R.string.contacts_info_email_title),
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Text(
        modifier = Modifier.padding(bottom = 20.dp),
        text = stringResource(R.string.contacts_info_email_value),
        color = MaterialTheme.colorScheme.onBackground
    )
    Text(
        modifier = Modifier.padding(bottom = 8.dp),
        text = stringResource(R.string.contacts_info_work_schedule_title),
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Text(
        modifier = Modifier.padding(bottom = 30.dp),
        text = stringResource(R.string.contacts_info_work_schedule_value),
        color = MaterialTheme.colorScheme.onBackground
    )
}


@Composable
fun ButtonsContacts() {
    Text(
        modifier = Modifier.padding(bottom = 4.dp),
        text = stringResource(R.string.contacts_buttons_title),
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
    Text(
        modifier = Modifier.padding(bottom = 4.dp),
        text = stringResource(R.string.contacts_buttons_description),
        fontSize = 15.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        style = TextStyle(lineHeight = 17.sp)
    )
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    ) {
        Row {
            Icon(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(20.dp)
                    .align(Alignment.CenterVertically),
                painter = painterResource(R.drawable.ic_vk),
                contentDescription = stringResource(R.string.ic_vk),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.contacts_buttons_vk)
            )
        }
    }
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    ) {
        Row {
            Icon(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(20.dp)
                    .align(Alignment.CenterVertically),
                painter = painterResource(R.drawable.ic_telegram),
                contentDescription = stringResource(R.string.ic_telegram),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.contacts_buttons_telegram)
            )
        }
    }
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    ) {
        Row {
            Icon(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(20.dp)
                    .align(Alignment.CenterVertically),
                painter = painterResource(R.drawable.ic_youtube),
                contentDescription = stringResource(R.string.ic_youtube),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.contacts_buttons_youtube)
            )
        }
    }
}
