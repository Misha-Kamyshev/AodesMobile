package com.example.aodes.ui.contacts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun BlockFeedback(onClickPrivacy: () -> Unit, onClickAgreement: () -> Unit) {
    val titleText = stringResource(R.string.contacts_feedback_title)
    val coloredTitle = stringResource(R.string.contacts_feedback_title_colored)

    val descriptionText = stringResource(R.string.contacts_feedback_description)
    val coloredDescription = stringResource(R.string.contacts_feedback_description_colored)
    val startIndex = descriptionText.indexOf(coloredDescription)

    var flagOk by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 30.dp, horizontal = 10.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(DarkBlue)
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp)
                .height(200.dp),
            contentScale = ContentScale.Fit,
            painter = painterResource(R.drawable.bg_contacts),
            contentDescription = stringResource(R.string.image_background)
        )
        if (!flagOk) {
            Text(
                modifier = Modifier
                    .padding(bottom = 15.dp)
                    .padding(horizontal = 10.dp),
                text = buildAnnotatedText(
                    fullText = titleText,
                    spans = listOf(
                        DataSpanConfig(
                            start = titleText.indexOf(coloredTitle),
                            end = titleText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
            )
            Text(
                modifier = Modifier
                    .padding(bottom = 20.dp)
                    .padding(horizontal = 10.dp),
                text = buildAnnotatedText(
                    fullText = descriptionText,
                    spans = listOf(
                        DataSpanConfig(
                            start = startIndex,
                            end = startIndex + coloredDescription.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onPrimary,
                lineHeight = 17.sp
            )
            ContactsForm(onClickPrivacy, onClickAgreement) { flagOk = true }
        } else {
            Text(
                modifier = Modifier
                    .padding(bottom = 15.dp)
                    .padding(horizontal = 10.dp),
                text = stringResource(R.string.contacts_feedback_ok_title),
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
            Text(
                modifier = Modifier
                    .padding(bottom = 20.dp)
                    .padding(horizontal = 10.dp),
                text = stringResource(R.string.contacts_feedback_ok_text),
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onPrimary,
                lineHeight = 17.sp
            )
        }
    }
}
