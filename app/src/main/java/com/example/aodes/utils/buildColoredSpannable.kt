package com.example.aodes.utils

import android.content.Context
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.core.content.ContextCompat
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.DataSpanConfigCompose

fun buildColoredSpannable(
    context: Context,
    fullText: String,
    spans: List<DataSpanConfig>
): SpannableString {
    val spannable = SpannableString(fullText)

    spans.forEach { config ->
        val color = ContextCompat.getColor(context, config.colorRes)
        spannable.setSpan(
            ForegroundColorSpan(color),
            config.start,
            config.end,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
    }

    return spannable
}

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
