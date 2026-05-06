package com.example.aodes.ui.about.header

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.ui.common.components.HeaderBlock
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun HeaderAboutSection() {
    val fullText = stringResource(R.string.about_title_header)
    val coloredText = stringResource(R.string.about_colored_header)

    HeaderBlock(
        title = buildAnnotatedText(
            fullText = fullText,
            spans = listOf(
                DataSpanConfig(
                    start = fullText.length - coloredText.length,
                    end = fullText.length,
                    color = MaterialTheme.colorScheme.primary
                )
            )
        ),
        description = stringResource(R.string.about_description_header),
        painter = painterResource(R.drawable.bg_banner_about),
        modifierTitle = Modifier
            .fillMaxWidth()
            .padding(end = 80.dp, bottom = 10.dp),
        modifierDescription = Modifier.padding(end = 20.dp),
        paddingBottom = 50.dp,
    )
}
