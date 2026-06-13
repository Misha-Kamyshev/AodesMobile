package com.example.aodes.ui.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.components.AgreementCheckbox
import com.example.aodes.ui.common.components.Dropdown
import com.example.aodes.ui.common.components.TextInput
import com.example.aodes.ui.theme.DarkBlue
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun ProductOrderForm(nameProduct: String, onClickPrivacy: () -> Unit, onClickAgreement: () -> Unit) {
    val coloredText = stringResource(R.string.colored_full_text_block_order_product)
    val fullText = "$coloredText $nameProduct"
    val startIndex = fullText.indexOf(coloredText)

    val fullTextDescription = stringResource(R.string.description_block_order_product)
    val coloredTextDescription = stringResource(R.string.colored_description_block_order_product)
    val startIndexDescription = fullTextDescription.indexOf(coloredTextDescription)

    var flagOk by remember { mutableStateOf(false) }
    Column(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 30.dp)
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
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfig(
                            start = startIndex,
                            end = startIndex + coloredText.length,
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
                    fullText = fullTextDescription,
                    spans = listOf(
                        DataSpanConfig(
                            start = startIndexDescription,
                            end = startIndexDescription + coloredTextDescription.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onPrimary,
                style = TextStyle(lineHeight = 17.sp)
            )
            ProductForm(onClickPrivacy, onClickAgreement) {
                flagOk = true
            }
        } else {
            Text(
                text = stringResource(R.string.ok_text_block_order_product),
                fontSize = 18.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp)
            )
        }
    }
}


@Composable
private fun ProductForm(
    onClickPrivacy: () -> Unit,
    onClickAgreement: () -> Unit,
    onClickButtonSend: () -> Unit
) {
    val listItemsRegion = stringArrayResource(R.array.form_region_items).toList()
    var selectedRegion by remember { mutableStateOf<String?>(null) }

    val stateCity = rememberTextFieldState()
    val stateFIO = rememberTextFieldState()
    val statePhone = rememberTextFieldState()
    val stateEmail = rememberTextFieldState()

    var stateCheckedOne by remember { mutableStateOf(false) }
    var stateCheckedTwo by remember { mutableStateOf(false) }

    val textCity = stateCity.text.toString()
    val textFIO = stateFIO.text.toString()
    val textPhone = statePhone.text.toString()
    val textEmail = stateEmail.text.toString()

    val textCheckedOne = buildAnnotatedString {
        withLink(
            LinkAnnotation.Clickable(
                tag = "personalPolicy",
                styles = TextLinkStyles(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary
                    )
                ),
                linkInteractionListener = { onClickAgreement() }
            )
        ) {
            append(stringResource(R.string.contacts_form_text_1_link) + " ")
        }
        append(stringResource(R.string.contacts_form_text_1_end))
    }

    val textCheckedTwo = buildAnnotatedString {
        append(stringResource(R.string.contacts_form_text_2_start) + " ")
        withLink(
            LinkAnnotation.Clickable(
                tag = "companyPolicy",
                styles = TextLinkStyles(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary
                    )
                ),
                linkInteractionListener = { onClickPrivacy() }
            )
        ) {
            append(stringResource(R.string.contacts_form_text_2_link))
        }
    }


    Dropdown(
        items = listItemsRegion,
        selectedItem = selectedRegion,
        placeholder = stringResource(R.string.form_placeholder_items_region),
        onItemSelected = { selectedRegion = it },
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textCity.isEmpty(),
        state = stateCity,
        placeholder = stringResource(R.string.form_placeholder_city),
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textFIO.isEmpty(),
        state = stateFIO,
        placeholder = stringResource(R.string.form_placeholder_fio),
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textPhone.isEmpty(),
        state = statePhone,
        placeholder = stringResource(R.string.form_placeholder_phone),
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textEmail.isEmpty(),
        state = stateEmail,
        placeholder = stringResource(R.string.form_placeholder_e_mail),
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    AgreementCheckbox(
        modifier = Modifier.padding(bottom = 10.dp, end = 10.dp),
        checkedState = stateCheckedOne,
        onCheckedChange = { stateCheckedOne = it },
        text = textCheckedOne
    )
    AgreementCheckbox(
        modifier = Modifier.padding(bottom = 30.dp, end = 10.dp),
        checkedState = stateCheckedTwo,
        onCheckedChange = { stateCheckedTwo = it },
        text = textCheckedTwo
    )

    if (stateCheckedOne && stateCheckedTwo &&
        !textCity.isEmpty() && !textFIO.isEmpty() &&
        !textEmail.isEmpty() && !textPhone.isEmpty() &&
        !selectedRegion.isNullOrEmpty()
    ) {
        Button(
            onClick = { onClickButtonSend() },
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
        ) {
            Text(
                text = stringResource(R.string.button_block_order_product),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
