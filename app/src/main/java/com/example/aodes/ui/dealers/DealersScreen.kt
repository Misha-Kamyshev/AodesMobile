package com.example.aodes.ui.dealers

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.R
import com.example.aodes.data.model.dealers.DataDealers
import com.example.aodes.data.model.dealers.DataDealersRegion
import com.example.aodes.ui.theme.BlackLight
import com.example.aodes.ui.theme.LightGray
import com.example.aodes.ui.theme.Red
import com.example.aodes.ui.theme.WhiteLight

@Composable
fun DealersScreen(data: List<DataDealersRegion>) {
    LazyColumn(
        Modifier
            .fillMaxSize()
            .background(LightGray)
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
        }
        data.forEach { region ->
            item(key = "region_${region.regionId}") {
                Text(
                    modifier = Modifier.padding(start = 10.dp, top = 20.dp),
                    text = region.regionName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp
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
                Text(text = dealer.dealerName, fontWeight = FontWeight.Bold, fontSize = 20.sp)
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
                    Text(text = dealer.dealerLink, color = Red, fontSize = 15.sp)
                }
            }
        }
    }
}
