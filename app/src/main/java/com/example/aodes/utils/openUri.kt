package com.example.aodes.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri

fun openUri(context: Context, link: String) {
    context.startActivity(
        Intent(
            Intent.ACTION_VIEW,
            convertUri(link)
        )
    )
}

private fun convertUri(link: String): Uri {
    return if (link.startsWith("http://") || link.startsWith("https://")) {
        link.toUri()
    } else {
        "https://$link".toUri()
    }
}
