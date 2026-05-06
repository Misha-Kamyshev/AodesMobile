package com.example.aodes.ui.common.components

import androidx.compose.runtime.Composable
import com.example.aodes.data.model.policy.BlockPolicy
import com.example.aodes.data.model.policy.BlockTypes

@Composable
fun PolicyBlock(block: BlockPolicy) {
    when (block.type) {
        BlockTypes.OPERATOR ->
            OperatorBlock(
                block.title.orEmpty(),
                block.text.orEmpty()
            )

        BlockTypes.MAIN_TITLE ->
            MainTitleBlock(block.text.orEmpty())

        BlockTypes.TITLE ->
            TitleBlock(block.text.orEmpty())

        BlockTypes.SUBTITLE ->
            SubtitleBlock(block.text.orEmpty())

        BlockTypes.TEXT ->
            TextBlock(block.items.orEmpty())

        BlockTypes.BULLETS ->
            BulletedBlock(block.items.orEmpty())

        BlockTypes.KEY_VALUE ->
            KeyValueTableBlock(block.rows.orEmpty())

        BlockTypes.TABLE ->
            TableBlock(
                header = block.header.orEmpty(),
                rows = block.rows.orEmpty()
            )
    }
}
