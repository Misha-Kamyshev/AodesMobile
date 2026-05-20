package com.example.aodes.ui.product

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aodes.ui.theme.LightGrayText
import com.example.aodes.ui.theme.SecondText

@Composable
fun CharacteristicsBlock(characteristicsList: List<*>) {
    Text(
        modifier = Modifier.padding(top = 20.dp, bottom = 20.dp),
        text = "Характеристики",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
    CharacteristicsField(characteristicsList)
}

@Composable
private fun CharacteristicsField(characteristicsList: List<*>) {
    for (rawCharacteristics in characteristicsList) {
        val characteristics = rawCharacteristics as? Map<*, *> ?: continue
        val title = characteristics["title"] as? String ?: continue
        val items = characteristics["items"] as? List<*> ?: continue

        ExpandableInfoBlock(title, items)
    }
}

@Composable
fun ExpandableInfoBlock(title: String, items: List<*>) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

//                Icon(
//                    imageVector = if (expanded) {
//                        Icons.Default.KeyboardArrowUp
//                    } else {
//                        Icons.Default.KeyboardArrowDown
//                    },
//                    contentDescription = null
//                )
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    for (rawItem in items) {
                        val item = rawItem as? Map<*, *> ?: continue
                        val title = item["title"] as? String ?: continue
                        val text = item["text"] as? String ?: continue
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                        ) {
                            Text(
                                text = title,
                                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                                color = LightGrayText
                            )
                            Text(
                                text = text
                            )
                        }
                    }
                }
            }
        }
    }
}
