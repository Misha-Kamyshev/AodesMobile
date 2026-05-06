package com.example.aodes.data.model.policy

data class PolicyResponse(
    val blocks: List<BlockPolicy>,
    val redaction: String
)

data class BlockPolicy(
    val type: String,
    val title: String?,
    val items: List<String>?,
    val text: String?,
    val rows: List<RowPolicy>?,
    val header: List<String>?

)

data class RowPolicy(
    val title: String?,
    val description: String?,
    val items: List<String>?
)
