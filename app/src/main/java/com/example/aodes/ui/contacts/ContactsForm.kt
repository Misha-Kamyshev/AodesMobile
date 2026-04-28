package com.example.aodes.ui.contacts

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp

@Composable
fun ContactsForm() {
    val listItemsQuestion = listOf(
        "Стать дилером",
        "Обратная связь по работе дилера",
        "Сотрудничество",
        "Купить технику",
        "Другой вопрос"
    )
    val listItemsRegion = listOf(
        "Выберите ваш регион",
        "Республика Алтай",
        "Алтайский край",
        "Амурская область",
        "Архангельская область",
        "Республика Бурятия",
        "Вологодская область",
        "Еврейская автономная область",
        "Забайкальский край",
        "Иркутская область",
        "Калининградская область",
        "Камчатский край",
        "Республика Карелия",
        "Кемеровская область — Кузбасс",
        "Республика Коми",
        "Красноярский край",
        "Курганская область",
        "Ленинградская область",
        "Магаданская область",
        "Мурманская область",
        "Ненецкий автономный округ",
        "Новгородская область",
        "Новосибирская область",
        "Омская область",
        "Приморский край",
        "Псковская область",
        "Санкт-Петербург",
        "Сахалинская область",
        "Свердловская область",
        "Томская область",
        "Республика Тыва",
        "Тюменская область",
        "Хабаровский край",
        "Республика Хакасия",
        "Ханты-Мансийский автономный округ — Югра",
        "Челябинская область",
        "Чукотский автономный округ",
        "Республика Саха (Якутия)",
        "Ямало-Ненецкий автономный округ"
    )

    var selectedQuestion by remember { mutableStateOf<String?>(null) }
    var selectedRegion by remember { mutableStateOf<String?>(null) }

    val stateCity = rememberTextFieldState()
    val stateFIO = rememberTextFieldState()
    val statePhone = rememberTextFieldState()
    val stateEmail = rememberTextFieldState()
    val stateText = rememberTextFieldState()

    var stateCheckedOne by remember { mutableStateOf(false) }
    var stateCheckedTwo by remember { mutableStateOf(false) }

    val textCity = stateCity.text.toString()
    val textFIO = stateFIO.text.toString()
    val textPhone = statePhone.text.toString()
    val textEmail = stateEmail.text.toString()
    val textText = stateText.text.toString()

    val textCheckedOne = buildAnnotatedString {
        withLink(
            LinkAnnotation.Clickable(
                tag = "personalPolicy",
                styles = TextLinkStyles(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary
                    )
                ),
                linkInteractionListener = null
            )
        ) {
            append("Я даю свое согласие на обработку персональных данных ")
        }
        append("в соответствии с политикой в отношении обработки персональных данных*")
    }

    val textCheckedTwo = buildAnnotatedString {
        append("Нажимая кнопку «Отправить», я даю свое согласие на обработку моих персональных данных в соответствии с Федеральным законом от 27.07.2006 года №152-ФЗ «О персональных данных» на условиях и для целей, определенных ")
        withLink(
            LinkAnnotation.Clickable(
                tag = "companyPolicy",
                styles = TextLinkStyles(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary
                    )
                ),
                linkInteractionListener = null
            )
        ) {
            append("в политике компании в отношении обработки персональных данных*")
        }
    }

    Dropdown(
        items = listItemsQuestion,
        selectedItem = selectedQuestion,
        placeholder = "Тип вопроса",
        onItemSelected = { selectedQuestion = it },
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    Dropdown(
        items = listItemsRegion,
        selectedItem = selectedRegion,
        placeholder = "Выберите ваш регион",
        onItemSelected = { selectedRegion = it },
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textCity.isEmpty(),
        state = stateCity,
        placeholder = "Ваш город*",
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textFIO.isEmpty(),
        state = stateFIO,
        placeholder = "Ваше ФИО*",
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textPhone.isEmpty(),
        state = statePhone,
        placeholder = "Ваш телефон*",
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textEmail.isEmpty(),
        state = stateEmail,
        placeholder = "Ваш E-mail*",
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    TextInput(
        isEmpty = textText.isEmpty(),
        state = stateText,
        placeholder = "Текст обращения*",
        modifier = Modifier
            .padding(bottom = 10.dp)
            .padding(horizontal = 10.dp)
    )
    AgreementCheckbox(
        modifier = Modifier.padding(bottom = 10.dp),
        checkedState = stateCheckedOne,
        onCheckedChange = { stateCheckedOne = it },
        text = textCheckedOne
    )
    AgreementCheckbox(
        modifier = Modifier.padding(bottom = 30.dp),
        checkedState = stateCheckedTwo,
        onCheckedChange = { stateCheckedTwo = it },
        text = textCheckedTwo
    )
}
