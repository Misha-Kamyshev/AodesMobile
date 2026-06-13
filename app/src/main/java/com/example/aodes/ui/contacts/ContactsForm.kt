package com.example.aodes.ui.contacts

import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.common.components.AgreementCheckbox
import com.example.aodes.ui.common.components.Dropdown
import com.example.aodes.ui.common.components.TextInput

@Composable
fun ContactsForm(
    onClickPrivacy: () -> Unit,
    onClickAgreement: () -> Unit,
    onClickButtonSend: () -> Unit
) {
    val listItemsQuestion = stringArrayResource(R.array.contacts_form_question_items).toList()
    val listItemsRegion = stringArrayResource(R.array.form_region_items).toList()

    var selectedQuestion by remember { mutableStateOf<String?>(null) }
    var selectedRegion by remember { mutableStateOf<String?>(null) }

    val stateCity = rememberTextFieldState()
    val stateFIO = rememberTextFieldState()
    val statePhone = rememberTextFieldState()
    val stateEmail = rememberTextFieldState()
    val stateAppeal = rememberTextFieldState()

    var stateCheckedOne by remember { mutableStateOf(false) }
    var stateCheckedTwo by remember { mutableStateOf(false) }

    val textCity = stateCity.text.toString()
    val textFIO = stateFIO.text.toString()
    val textPhone = statePhone.text.toString()
    val textEmail = stateEmail.text.toString()
    val textAppeal = stateAppeal.text.toString()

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
        items = listItemsQuestion,
        selectedItem = selectedQuestion,
        placeholder = stringResource(R.string.contacts_form_placeholder_items_question),
        onItemSelected = { selectedQuestion = it },
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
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
    TextInput(
        isEmpty = textAppeal.isEmpty(),
        state = stateAppeal,
        placeholder = stringResource(R.string.contacts_form_placeholder_appeal),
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
        !selectedRegion.isNullOrEmpty() && !selectedQuestion.isNullOrEmpty()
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
            )
        ) {
            Text(
                text = stringResource(R.string.contacts_form_text_button),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
