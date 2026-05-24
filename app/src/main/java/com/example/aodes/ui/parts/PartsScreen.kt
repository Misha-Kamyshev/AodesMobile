package com.example.aodes.ui.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.DataSpanConfig
import com.example.aodes.data.model.parts.DataPart
import com.example.aodes.ui.common.components.HeaderBlock
import com.example.aodes.ui.common.components.UiStateScreen
import com.example.aodes.ui.common.state.UiState
import com.example.aodes.ui.viewmodel.PartsViewModel
import com.example.aodes.utils.buildAnnotatedText
import kotlinx.coroutines.launch

@Composable
fun PartsScreen(viewModel: PartsViewModel) {
    val fullText = stringResource(R.string.parts_title_header)
    val coloredText = stringResource(R.string.parts_colored_header)

    val searchState = rememberTextFieldState()
    val query = searchState.text.toString()

    val parts by viewModel.partsData.observeAsState(emptyList())
    val searchParts by viewModel.searchData.observeAsState(emptyList())
    val partsState by viewModel.partsUiState.observeAsState(UiState.Loading)
    val searchUiState by viewModel.searchUiState.observeAsState(UiState.Success(emptyList()))
    val currentSize = if (query.isBlank()) parts.size else searchParts.size

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(query) {
        kotlinx.coroutines.delay(400)
        listState.scrollToItem(0)

        if (query.isBlank()) {
            viewModel.clearSearch()
            viewModel.loadFirstPage()
        } else {
            viewModel.startSearch(query)
        }
    }

    LaunchedEffect(listState, currentSize) {
        snapshotFlow {
            val layoutInfo = listState.layoutInfo
            val totalItemsCount = layoutInfo.totalItemsCount
            val lastVisibleItemIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

            lastVisibleItemIndex >= totalItemsCount - 10
        }.collect { shouldLoadMore ->
            if (shouldLoadMore) {
                if (query.isNotBlank()) {
                    viewModel.loadNextSearchPage()
                } else {
                    viewModel.loadNextPage()
                }
            }
        }
    }

    val currentState = if (query.isBlank()) partsState else searchUiState

    UiStateScreen(
        state = currentState,
        onRetry = {
            if (query.isBlank()) {
                viewModel.loadFirstPage(force = true)
            } else {
                viewModel.startSearch(query, force = true)
            }
        }
    ) { currentList ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                state = listState,
                modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)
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
                        painter = painterResource(R.drawable.bg_banner_parts)
                    )
                }
                item {
                    SearchParts(query, searchState)
                }
                item {
                    HeaderCardParts()
                }

                itemsIndexed(
                    items = currentList,
                    key = { _, item -> item.idPart }
                ) { index, item ->
                    CardParts(
                        item = item,
                        backgroundColor =
                            if (index % 2 == 0) MaterialTheme.colorScheme.surfaceVariant
                            else MaterialTheme.colorScheme.surface,
                        isLast = index == currentList.lastIndex
                    )
                }
            }
            Button(
                onClick = {
                    scope.launch {
                        listState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 30.dp, bottom = 30.dp)
                    .size(50.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                shape = CircleShape
            ) {
                Icon(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(R.drawable.ic_arrow_up),
                    contentDescription = null
                )
            }
        }
    }
}

@Composable
private fun SearchParts(
    query: String,
    searchState: TextFieldState
) {
    BasicTextField(
        state = searchState,
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        lineLimits = TextFieldLineLimits.SingleLine,
        textStyle = TextStyle(
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp
        ),
        decorator = { innerTextField ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_search),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(8.dp))
                Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                    if (query.isEmpty()) {
                        Text(
                            stringResource(R.string.parts_search_placeholder),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 16.sp
                        )
                    }
                    innerTextField()
                }
                if (query.isNotEmpty()) {
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = null,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { searchState.edit { replace(0, length, "") } }
                    )
                }
            }
        }
    )
}

@Composable
private fun HeaderCardParts() {
    Row(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(
            text = stringResource(R.string.parts_header_name),
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = stringResource(R.string.parts_header_article),
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun CardParts(item: DataPart, backgroundColor: Color, isLast: Boolean) {
    Row(
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .fillMaxWidth()
            .clip(
                shape =
                    if (isLast) RoundedCornerShape(bottomStart = 10.dp, bottomEnd = 10.dp)
                    else RoundedCornerShape(0.dp)
            )
            .background(backgroundColor)
            .padding(horizontal = 10.dp, vertical = 5.dp),
    ) {
        Text(
            modifier = Modifier
                .padding(end = 5.dp)
                .weight(2f)
                .align(Alignment.CenterVertically),
            text = item.namePart,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically),
            text = item.articlePart,
            textAlign = TextAlign.End,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
