package com.example.aodes.ui.dealers

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.dealers.DataDealers
import com.example.aodes.data.model.dealers.DataDealersRegion
import com.example.aodes.ui.theme.BlackLight
import com.example.aodes.ui.theme.GrayLight
import com.example.aodes.ui.theme.LightGray
import com.example.aodes.ui.theme.Red
import com.example.aodes.ui.theme.WhiteLight
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun DealersScreen(data: List<DataDealersRegion>) {
    val searchState = rememberTextFieldState()
    val query = searchState.text.toString()
    val filteredData = data.filterByQuery(query)

    val listState = rememberLazyListState()
    val focusManager = LocalFocusManager.current

    LaunchedEffect(listState) {
        snapshotFlow { listState.isScrollInProgress }
            .distinctUntilChanged()
            .collect { isScrolling ->
                if (isScrolling) {
                    focusManager.clearFocus()
                }
            }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray)
            .imePadding()
    ) {
        item(key = "header") {
            Box {
                Image(
                    painter = painterResource(R.drawable.bg_banner_dealers),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                )

                Text(
                    modifier = Modifier
                        .padding(start = 10.dp, bottom = 50.dp)
                        .align(Alignment.BottomStart),
                    text = "Список дилеров".uppercase(),
                    color = Red,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp
                )
            }
            BasicTextField(
                state = searchState,
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BlackLight, RoundedCornerShape(16.dp))
                    .background(WhiteLight)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                lineLimits = TextFieldLineLimits.SingleLine,
                textStyle = TextStyle(
                    color = BlackLight,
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
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                            if (query.isEmpty()) {
                                Text("Поиск", color = GrayLight, fontSize = 16.sp)
                            }
                            innerTextField()
                        }
                        if (!query.isEmpty()) {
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
        filteredData.forEach { region ->
            item(key = "region_${region.regionId}") {
                Text(
                    modifier = Modifier.padding(start = 10.dp, top = 20.dp, end = 10.dp),
                    text = region.regionName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 23.sp
                )
            }
            items(
                items = region.dealers,
                key = { dealer -> dealer.dealerId }
            ) { dealer ->
                DealerCard(dealer)
            }
        }
    }
}

@Composable
private fun DealerCard(dealer: DataDealers) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp, top = 20.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = WhiteLight,
            contentColor = BlackLight
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = dealer.dealerName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Image(
                    painter = painterResource(R.drawable.favicon_aodes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .size(25.dp)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(top = 5.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_phone),
                    contentDescription = null,
                    modifier = Modifier
                        .height(20.dp)
                        .padding(end = 10.dp)
                )
                Text(text = dealer.dealerPhone, fontSize = 15.sp)
            }
            if (dealer.dealerEmail != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_mail),
                        contentDescription = null,
                        modifier = Modifier
                            .height(20.dp)
                            .padding(end = 10.dp)
                    )
                    Text(text = dealer.dealerEmail, fontSize = 15.sp)
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_location),
                    contentDescription = null,
                    modifier = Modifier
                        .height(20.dp)
                        .padding(end = 10.dp)
                )
                Text(text = dealer.dealerAddress, fontSize = 15.sp)
            }
            if (dealer.dealerLink != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_internet),
                        contentDescription = null,
                        modifier = Modifier
                            .height(20.dp)
                            .padding(end = 10.dp)
                    )
                    Text(
                        text = dealer.dealerLink,
                        color = Red,
                        fontSize = 15.sp,
                        modifier = Modifier.clickable {
                            context.startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("http://${dealer.dealerLink}")
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}


private fun List<DataDealersRegion>.filterByQuery(query: String): List<DataDealersRegion> {
    if (query.isBlank()) return this

    val normalizedQuery = query.trim().lowercase()

    return mapNotNull { region ->
        val regionMatches = region.regionName.lowercase().contains(normalizedQuery)

        if (regionMatches) {
            region
        } else {
            val filteredDealers = region.dealers.filter { dealer ->
                dealer.dealerName.lowercase().contains(normalizedQuery) ||
                        dealer.dealerAddress.lowercase().contains(normalizedQuery) ||
                        dealer.dealerPhone.lowercase().contains(normalizedQuery)
            }

            if (filteredDealers.isEmpty()) null else region.copy(dealers = filteredDealers)
        }
    }
}
