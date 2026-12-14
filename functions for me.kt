package com.example.myapplication.news

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
fun Asdw() {
    var q by remember { mutableStateOf("") }
    var w by remember { mutableStateOf("") }
    var m by remember { mutableStateOf("-") }

    val num1 = q.toIntOrNull() ?: 0
    val num2 = w.toIntOrNull() ?: 0
    val result = adam(num1, num2)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = q,
            onValueChange = { q = it },
            label = { Text("Enter first number") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = w,
            onValueChange = { w = it },
            label = { Text("Enter second number") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Sum: $result",
            fontSize = 20.sp
        )
    }
}

fun adam(num: Int, num2: Int): Int {
    val x = num
    val y = num2
    val z = x + y
    return z
}
