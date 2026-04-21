package com.example.aodes.utils

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import com.example.aodes.data.model.DataSpanConfigCompose

fun buildAnnotatedString(
    fullText: String,
    spans: List<DataSpanConfigCompose>
): AnnotatedString {
    return buildAnnotatedString {
        append(fullText)

        spans.forEach { config ->
            addStyle(
                style = SpanStyle(color = config.color),
                start = config.start,
                end = config.end
            )
        }
    }
}
