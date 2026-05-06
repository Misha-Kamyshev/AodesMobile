package com.example.aodes.ui.contacts

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.ui.common.components.HeaderBlock

@Composable
fun ContactsHeader() {
    HeaderBlock(
        title = AnnotatedString(stringResource(R.string.contacts_title_header)),
        description = stringResource(R.string.contacts_description_header),
        painter = painterResource(R.drawable.bg_banner_contacts),
        colorText = MaterialTheme.colorScheme.primary,
        modifierTitle = Modifier.padding(bottom = 10.dp),
        modifierDescription = Modifier.padding(end = 20.dp)
    )
}
