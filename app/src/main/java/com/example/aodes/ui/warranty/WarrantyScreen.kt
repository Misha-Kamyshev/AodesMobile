package com.example.aodes.ui.warranty

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfigCompose
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.QuotesCard
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun WarrantyScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        HeaderWarranty()
        BlockWarranty()
        ContactsSection()
    }
}

@Composable
private fun HeaderWarranty() {
    val fullText = "Сервис и гарантии"
    val coloredText = "Сервис"

    Box(modifier = Modifier.fillMaxWidth()) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = painterResource(R.drawable.bg_banner_about),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
        ) {
            Text(
                text = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfigCompose(
                            start = 0,
                            end = coloredText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 36.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 80.dp, bottom = 10.dp)
            )
            Text(
                text = "Техника AODES производится на современном, высокотехнологичном предприятии, имеющем между\u00ADнародную сертификацию. Достойное качество, широкая дилерская сеть и налаженная схема обеспечения запасными частями позволили, при условии соблюдения вами условий, изложенных в Руководстве пользователя и сервисной книжке, установить на всю продаваемую технику гарантийный срок 2 года или 5000 км пробега, если иное не предусмотрено договором купли-продажи.",
                modifier = Modifier
                    .padding(bottom = 20.dp)
                    .padding(horizontal = 16.dp),
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = Color.White
            )
        }
    }
}

@Composable
private fun BlockWarranty() {
    val listLost = listOf(
        stringResource(R.string.warranty_lost_item_1),
        stringResource(R.string.warranty_lost_item_2),
        stringResource(R.string.warranty_lost_item_3),
        stringResource(R.string.warranty_lost_item_4),
        stringResource(R.string.warranty_lost_item_5),
        stringResource(R.string.warranty_lost_item_6),
        stringResource(R.string.warranty_lost_item_7),
        stringResource(R.string.warranty_lost_item_8),
        stringResource(R.string.warranty_lost_item_9),
        stringResource(R.string.warranty_lost_item_10),
        stringResource(R.string.warranty_lost_item_11),
        stringResource(R.string.warranty_lost_item_12)
    )
    val listExclusions = listOf(
        stringResource(R.string.warranty_exclusions_item_1),
        stringResource(R.string.warranty_exclusions_item_2),
        stringResource(R.string.warranty_exclusions_item_3),
        stringResource(R.string.warranty_exclusions_item_4),
        stringResource(R.string.warranty_exclusions_item_5)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 10.dp, vertical = 40.dp)
    ) {
        Text(
            text = buildAnnotatedString {
                append(stringResource(R.string.warranty_intro_text_start) + " ")
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "DEALERS",
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.primary
                            )
                        ),
                        linkInteractionListener = null
                    )
                ) {
                    append(stringResource(R.string.warranty_intro_text_dealer_link) + " ")
                }
                append(stringResource(R.string.warranty_intro_text_end))
            },
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        QuotesCard(text = stringResource(R.string.warranty_intro_quote))
        Image(
            modifier = Modifier
                .padding(vertical = 20.dp)
                .fillMaxWidth(),
            painter = painterResource(R.drawable.bg_tips_warranty),
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop
        )
        CardPreparationWarranty()
        Text(
            modifier = Modifier.padding(bottom = 15.dp),
            text = stringResource(R.string.warranty_section_title),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            modifier = Modifier.padding(bottom = 10.dp),
            text = stringResource(R.string.warranty_section_description_1),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            modifier = Modifier.padding(bottom = 10.dp),
            text = stringResource(R.string.warranty_section_description_2),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            modifier = Modifier.padding(bottom = 10.dp),
            text = stringResource(R.string.warranty_section_description_3),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            modifier = Modifier.padding(bottom = 10.dp),
            text = stringResource(R.string.warranty_section_description_4),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        CardPartsWarranty()

        ListWarranty(stringResource(R.string.warranty_lost_title), listLost)
        ListWarranty(stringResource(R.string.warranty_exclusions_title), listExclusions)
        ListWarranty(stringResource(R.string.warranty_exclusions_title), listExclusions)
        CardFooter()
    }
} 

@Composable
private fun CardPreparationWarranty() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Text(
            text = stringResource(R.string.warranty_preparation_title),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 27.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Image(
            modifier = Modifier
                .size(50.dp)
                .padding(vertical = 10.dp),
            painter = painterResource(R.drawable.slashs),
            contentDescription = null
        )
        Text(
            modifier = Modifier.padding(bottom = 10.dp),
            text = stringResource(R.string.warranty_preparation_description_1),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            textAlign = TextAlign.Justify,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = stringResource(R.string.warranty_preparation_description_2),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            textAlign = TextAlign.Justify,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun CardPartsWarranty() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Transparent)
            .border(1.dp, MaterialTheme.colorScheme.onBackground, RoundedCornerShape(20.dp))
    ) {
        Image(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(120.dp),
            painter = painterResource(R.drawable.bg_warranty),
            contentDescription = stringResource(R.string.image_background)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 30.dp)
        ) {
            Text(
                modifier = Modifier.padding(bottom = 20.dp),
                text = stringResource(R.string.warranty_parts_title),
                fontSize = 24.sp,
                lineHeight = 27.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.warranty_parts_description),
                fontSize = 16.sp,
                lineHeight = 18.sp,
                textAlign = TextAlign.Justify,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun ListWarranty(title: String, items: List<String>) {
    Text(
        modifier = Modifier.padding(top = 10.dp, bottom = 20.dp),
        text = title,
        fontSize = 24.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
    items.forEach { item ->
        Row(
            Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(20.dp)
                    .background(MaterialTheme.colorScheme.primary)
            )
            Text(
                text = item,
                fontSize = 16.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun CardFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Image(
            modifier = Modifier
                .size(90.dp)
                .padding(bottom = 20.dp),
            painter = painterResource(R.drawable.ic_gear),
            contentDescription = null
        )
        Text(
            text = stringResource(R.string.warranty_footer_text),
            fontSize = 18.sp,
            lineHeight = 21.sp,
            textAlign = TextAlign.Justify,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
