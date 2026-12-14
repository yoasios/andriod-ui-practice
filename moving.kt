package com.example.myapplication.news

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds


@Preview(showSystemUi = true)
@Composable
fun Moving() {
    var p by remember { mutableStateOf("") }
    val offsetX = p.toFloatOrNull()?.dp ?: 0.dp
    var m by remember { mutableStateOf("") }
    val offsety = m.toFloatOrNull()?.dp ?: 0.dp

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        TextField(
            value = p,
            onValueChange = { p = it },
            label = {
                Text(
                    text = "Enter offset for X (in dp)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.DarkGray
                )
            },
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = m,
            onValueChange = { m = it },
            label = {
                Text(
                    text = "Enter offset for Y (in dp)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.DarkGray
                )
            },
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .offset(x = offsetX , y = offsety)
                .size(100.dp)
                .background(Color.Red)
        )

    }
}


@Composable
fun Nosd() {
    var p by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        TextField(
            value = p,
            onValueChange = { p = it },
            label = { Text("Enter offset for X (in dp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Box {
            Text(
                text = "hello",
                modifier = Modifier.offset(y = if (p == "down") 150.dp  else 20.dp)
            )
        }

    }
}


