package com.example.aodes.utils

import java.text.SimpleDateFormat
import java.util.Locale

object DateUtils {
    private val inputFormat =
        SimpleDateFormat("yyyy-MM-dd", Locale.US)

    private val outputFormat =
        SimpleDateFormat("dd.MM.yyyy", Locale("ru"))

    fun format(date: String): String {
        return try {
            val parsed = inputFormat.parse(date)
            outputFormat.format(parsed!!)
        } catch (e: Exception) {
            date
        }
    }
}