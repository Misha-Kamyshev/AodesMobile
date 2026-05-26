package com.example.aodes.utils

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

fun openUri(context: Context, link: String) {
    val uri = when {
        link.contains("@") -> {
            "mailto:$link".toUri()
        }
        link.startsWith("http://") ||
                link.startsWith("https://") -> {
            link.toUri()
        }
        else -> {
            "https://$link".toUri()
        }
    }

    context.startActivity(
        Intent(Intent.ACTION_VIEW, uri)
    )
}