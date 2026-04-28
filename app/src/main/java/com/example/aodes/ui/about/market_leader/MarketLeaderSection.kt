package com.example.aodes.ui.about.market_leader

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.ui.common.components.VideoPlayerView

@Composable
fun MarketLeaderSection(onClickCatalog: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth()) {
        VideoPlayerView(
            Modifier
                .height(700.dp)
        )
        MarketLeaderBoxText(
            modifier = Modifier.align(Alignment.BottomCenter),
            onClickCatalog = onClickCatalog
        )
    }
}

@Composable
private fun MarketLeaderBoxText(modifier: Modifier = Modifier, onClickCatalog: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = stringResource(R.string.about_market_leader_text_1),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(bottom = 20.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text = stringResource(R.string.about_market_leader_text_2),
            fontSize = 16.sp,
            lineHeight = 18.sp,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(bottom = 20.dp),
            textAlign = TextAlign.Justify
        )
        Button(
            onClick = onClickCatalog,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 70.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = stringResource(R.string.about_market_leader_button),
                modifier = Modifier.padding(vertical = 6.dp),
                fontSize = 14.sp
            )
        }
    }
}
