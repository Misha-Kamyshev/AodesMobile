package com.example.aodes.ui.menu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.data.sealed.SealedMenuItem

@Composable
fun MenuScreen(items: List<SealedMenuItem>, onClick: (SealedMenuItem) -> Unit) {
    LazyColumn(Modifier.fillMaxSize()) {
        items(items) { item ->
            Text(
                text = stringResource(item.titleRes()),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(item) }
                    .padding(20.dp, 15.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 15.dp),
                color = MaterialTheme.colorScheme.outline,
                thickness = 1.dp
            )
        }
    }
}
