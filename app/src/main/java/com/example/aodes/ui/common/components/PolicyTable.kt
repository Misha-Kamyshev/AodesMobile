package com.example.aodes.ui.common.components

import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.data.model.policy.RowPolicy

@Composable
fun KeyValueTableBlock(rows: List<RowPolicy>) {
    PolicyTable(
        rows = rows.map {
            listOf(
                it.title.orEmpty(),
                it.description.orEmpty()
            )
        },
        weights = listOf(0.9f, 1f),
        columnWidth = null
    )
}

@Composable
fun TableBlock(
    header: List<String>,
    rows: List<RowPolicy>
) {
    PolicyTable(
        header = header,
        rows = rows.map { it.items.orEmpty() },
        weights = listOf(1f, 1f, 1.5f, 1f, 1f),
        columnWidth = 170.dp
    )
}


@Composable
private fun PolicyTable(
    rows: List<List<String>>,
    weights: List<Float>,
    header: List<String>? = null,
    columnWidth: Dp? = null
) {
    val colorOutline = MaterialTheme.colorScheme.outline
    val tableRows = if (header != null) listOf(header) + rows else rows
    val scrollState = rememberScrollState()

    val modifier = if (columnWidth != null) {
        Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
    } else {
        Modifier.fillMaxWidth()
    }

    Box(
        modifier = modifier.border(1.dp, colorOutline)
    ) {
        Column {
            tableRows.forEachIndexed { rowIndex, rowItems ->
                val isHeader = header != null && rowIndex == 0

                Row(
                    modifier = Modifier.height(IntrinsicSize.Min),
                    verticalAlignment = Alignment.Top
                ) {
                    rowItems.forEachIndexed { columnIndex, text ->
                        TableCell(
                            text = text,
                            fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier
                                .then(
                                    if (columnWidth != null) {
                                        Modifier.width(columnWidth)
                                    } else {
                                        Modifier.weight(
                                            weights.getOrElse(columnIndex) { 1f }
                                        )
                                    }
                                )
                                .fillMaxHeight()
                                .tableCellBorder(
                                    drawRight = columnIndex != rowItems.lastIndex,
                                    drawBottom = rowIndex != tableRows.lastIndex,
                                    color = colorOutline
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TableCell(
    text: String,
    fontWeight: FontWeight,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            lineHeight = 15.sp,
            fontWeight = fontWeight,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

private fun Modifier.tableCellBorder(
    drawRight: Boolean,
    drawBottom: Boolean,
    color: Color
): Modifier = drawBehind {
    val stroke = 1.dp.toPx()

    if (drawRight) {
        drawLine(
            color = color,
            start = Offset(size.width, 0f),
            end = Offset(size.width, size.height),
            strokeWidth = stroke
        )
    }

    if (drawBottom) {
        drawLine(
            color = color,
            start = Offset(0f, size.height),
            end = Offset(size.width, size.height),
            strokeWidth = stroke
        )
    }
}
