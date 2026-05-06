package com.example.aodes.ui.policy

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.policy.BlockPolicy
import com.example.aodes.ui.common.components.HeaderBlock
import com.example.aodes.ui.common.components.PolicyBlock
import com.example.aodes.utils.buildAnnotatedText

@Composable
fun PolicyScreen(data: List<BlockPolicy>, datePolicy: String) {
    val fullText = stringResource(R.string.privacy_title_header)
    val coloredText = stringResource(R.string.privacy_colored_header)

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            HeaderBlock(
                title = buildAnnotatedText(
                    fullText = fullText,
                    spans = listOf(
                        DataSpanConfig(
                            start = fullText.indexOf(coloredText),
                            end = fullText.length,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                ),
                description = datePolicy,
                painter = painterResource(R.drawable.bg_banner_contacts),
                modifier = Modifier.padding(bottom = 30.dp),
                modifierTitle = Modifier.padding(bottom = 10.dp),
                modifierDescription = Modifier.padding(end = 20.dp)
            )
        }
        items(data) { block ->
            Column(
                modifier = Modifier.padding(horizontal = 10.dp)
            ) {
                PolicyBlock(block)
            }
        }
    }
}
