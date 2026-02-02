package com.example.aodes.ui.common.ext

import android.content.Context
import android.content.res.Resources

val Int.dp: Int
    get() = (this * Resources.getSystem().displayMetrics.density).toInt()

fun Int.dpToPx(context: Context): Int =
    (this * context.resources.displayMetrics.density).toInt()
