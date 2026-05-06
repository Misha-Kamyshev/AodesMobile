package com.example.aodes.ui.maintenanceTips

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.components.ContactsSection
import com.example.aodes.ui.common.components.HeaderBlock
import com.example.aodes.ui.common.components.QuotesCard
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun MaintenanceTipsScreen() {
    val fullText = stringResource(R.string.maintenance_tips_title_header)
    val coloredText = stringResource(R.string.maintenance_tips_colored_header)

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
        HeaderBlock(
            buildAnnotatedText(
                fullText = fullText,
                spans = listOf(
                    DataSpanConfig(
                        start = 0,
                        end = coloredText.length,
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            ),
            painter = painterResource(R.drawable.bg_banner_tips_warranty),
        )
        BlockMaintenanceTips()
        ContactsSection()
    }
}


@Composable
private fun BlockMaintenanceTips() {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 10.dp, vertical = 30.dp)
    ) {
        Text(
            text = "Для обеспечения наилучшей производительности вашей техники необходимо регулярное техническое обслуживание. Последующее техническое обслуживание рассчитывается в км и часах.",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            lineHeight = 18.sp
        )
        QuotesCard(
            text = "Однако имейте в виду, что если транспортное средство не используется в течение длительного периода времени, необходимо соблюдать месячные интервалы технического обслуживания."
        )
        Image(
            modifier = Modifier
                .padding(vertical = 20.dp)
                .fillMaxWidth(),
            painter = painterResource(R.drawable.bg_tips_warranty),
            contentDescription = stringResource(R.string.image_background),
            contentScale = ContentScale.Crop
        )
        Text(
            text = buildAnnotatedString {
                append("Пункты и сервисные интервалы указаны в вашей сервисной книжке, которую вам выдаст дилер ")

                withLink(
                    LinkAnnotation.Clickable(
                        tag = "CATALOG",
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                color = MaterialTheme.colorScheme.primary
                            )
                        ),
                        linkInteractionListener = null
                    )
                ) {
                    append("при продаже снегоболотохода.")
                }
            },
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            lineHeight = 18.sp
        )
        Text(
            modifier = Modifier.padding(top = 20.dp),
            text = buildAnnotatedString {
                append("Техническое обслуживание очень важно, если вы не знакомы с безопасными методами обслуживания и процедурами регулировки, ")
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
                    append("обратитесь к авторизованному дилеру.")
                }
            },
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            lineHeight = 18.sp
        )
    }
}
