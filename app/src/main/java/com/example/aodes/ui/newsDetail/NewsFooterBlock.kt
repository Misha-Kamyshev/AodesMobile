package com.example.aodes.ui.newsDetail

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.components.AgreementCheckbox
import com.example.aodes.ui.common.components.TextInput
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun NewsFooterBlock(publishedAt: String) {
    val titleForm = stringResource(R.string.title_news_footer_form)
    val coloredTitleForm = stringResource(R.string.colored_title_news_footer_form)
    val indexStartColored = titleForm.indexOf(coloredTitleForm)

    val stateEmail = rememberTextFieldState()
    var stateCheckbox by remember { mutableStateOf(false) }
    val textEmail = stateEmail.text.toString()

    var flagEmail by remember { mutableStateOf(false) }
    var flagAgreement by remember { mutableStateOf(false) }
    var flagOk by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .padding(vertical = 20.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 20.dp, horizontal = 25.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Image(
                painter = painterResource(R.drawable.favicon_aodes),
                contentDescription = stringResource(R.string.favicon_aodes),
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 10.dp)
            )
            Text(
                text = stringResource(R.string.aodes),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Text(
            text = publishedAt,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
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

        Column(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .padding(bottom = 15.dp)
        ) {
            if (!flagOk) {
                Text(
                    text = buildAnnotatedText(
                        fullText = titleForm,
                        spans = listOf(
                            DataSpanConfig(
                                start = indexStartColored,
                                end = indexStartColored + coloredTitleForm.length,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                    ),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                Text(
                    text = stringResource(R.string.description_news_footer_form),
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(bottom = 15.dp)
                )
                TextInput(
                    isEmpty = textEmail.isEmpty(),
                    state = stateEmail,
                    placeholder = stringResource(R.string.placeholder_news_footer_form),
                    modifier = Modifier.padding(bottom = 15.dp)
                )
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    onClick = {
                        when (onClickFooterBlock(textEmail, stateCheckbox)) {
                            TypeReturnFooterButton.EMAIL -> flagEmail = true
                            TypeReturnFooterButton.AGREEMENT -> flagAgreement = true
                            TypeReturnFooterButton.OK -> flagOk = true
                        }
                    }
                ) {
                    Text(
                        text = stringResource(R.string.button_news_footer_form),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                AgreementCheckbox(
                    checkedState = stateCheckbox,
                    text = AnnotatedString(stringResource(R.string.checkbox_news_footer_form)),
                    onCheckedChange = { stateCheckbox = it }
                )

                if (flagAgreement)
                    Text(
                        text = stringResource(R.string.error_checkbox_news_footer_form),
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 10.dp)
                    )

                if (flagEmail)
                    Text(
                        text = stringResource(R.string.error_email_news_footer_form),
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 10.dp)
                    )

            } else {
                Text(
                    text = stringResource(R.string.ok_news_footer_form),
                    fontSize = 18.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
                )
            }
        }
    }
}

private fun onClickFooterBlock(textInput: String?, checkedState: Boolean): TypeReturnFooterButton {
    return if (
        textInput.isNullOrEmpty() ||
        !Patterns.EMAIL_ADDRESS.matcher(textInput).matches()
    ) {
        TypeReturnFooterButton.EMAIL
    } else if (!checkedState) {
        TypeReturnFooterButton.AGREEMENT
    } else {
        TypeReturnFooterButton.OK
    }
}

private enum class TypeReturnFooterButton {
    EMAIL,
    AGREEMENT,
    OK
}
