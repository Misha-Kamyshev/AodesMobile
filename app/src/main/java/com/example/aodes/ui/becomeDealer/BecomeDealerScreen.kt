package com.example.aodes.ui.becomeDealer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.HeaderBlock
import com.example.aodes.ui.theme.LightGrayText

@Composable
fun BecomeDealerScreen(onClickPrivacy: () -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeaderBlock(
            title = AnnotatedString(stringResource(R.string.become_dealer_title_header)),
            painter = painterResource(R.drawable.bg_banner_dealers),
            colorText = MaterialTheme.colorScheme.primary
        )
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 10.dp, vertical = 20.dp)
        ) {
            Text(
                text = stringResource(R.string.become_dealer_title),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 15.dp)
            )
            Text(
                text = stringResource(R.string.become_dealer_text_1),
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            Row {
                Image(
                    painter = painterResource(R.drawable.ic_word),
                    contentDescription = stringResource(R.string.ic_word),
                    modifier = Modifier.padding(end = 5.dp)
                )
                Text(
                    text = stringResource(R.string.become_dealer_link),
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.primary,
                    textDecoration = TextDecoration.Underline
                )
                Text(
                    text = stringResource(R.string.become_dealer_size),
                    fontSize = 16.sp,
                    color = LightGrayText
                )
            }
            Text(
                text = stringResource(R.string.become_dealer_text_2),
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 20.dp)
            )
        }
        ContactsSection(
            onClickPrivacy = onClickPrivacy
        )
    }
}