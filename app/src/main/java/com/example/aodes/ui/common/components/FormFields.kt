package com.example.aodes.ui.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Dropdown(
    items: List<String>,
    selectedItem: String?,
    placeholder: String,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .height(40.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(Color.White)
                .clickable { expanded = true }
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = selectedItem ?: placeholder,
                color = if (selectedItem == null) Color.Gray else Color.Black,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(end = 28.dp)
            )

            Text(
                text = "▼",
                color = Color.Black,
                fontSize = 13.sp,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun TextInput(
    isEmpty: Boolean,
    state: TextFieldState,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        state = state,
        modifier = modifier
            .height(40.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(Color.White)
            .padding(horizontal = 16.dp),
        lineLimits = TextFieldLineLimits.SingleLine,
        textStyle = TextStyle(
            color = Color.Black,
            fontSize = 12.sp
        ),
        decorator = { innerTextField ->
            Box(contentAlignment = Alignment.CenterStart) {
                if (isEmpty) {
                    Text(
                        placeholder,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
                innerTextField()
            }
        }
    )
}

@Composable
fun AgreementCheckbox(
    modifier: Modifier = Modifier,
    checkedState: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    text: AnnotatedString
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = modifier.clickable {
            onCheckedChange(!checkedState)
        }
    ) {
        Checkbox(
            modifier = Modifier.padding(0.dp),
            checked = checkedState,
            onCheckedChange = onCheckedChange
        )
        Text(
            text = text,
            color = Color.White,
            modifier = Modifier.padding(top = 12.dp),
            fontSize = 16.sp,
            style = TextStyle(lineHeight = 18.sp)
        )
    }
}
