package com.example.myapplication.news

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true , showBackground = true)
@Composable
fun NewsScreen() {
    val names = listOf("Rahul", "Amit", "John", "x", "a", "s", "k" , "l" ,"d" , "s" , "a" , "B")
    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(34.dp)) {
                Text(
                    "right",
                    fontSize = 33.sp,
                    modifier = Modifier.offset(x = 14.dp, y = 44.dp),
                    fontWeight = FontWeight.Bold
                )
                Box(modifier = Modifier.fillMaxWidth(0.2f).fillMaxHeight(0.2f)) {
                    Text(
                        "one box",
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    "left",
                    fontSize = 33.sp,
                    modifier = Modifier.offset(x = 99.dp, y = 44.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                modifier = Modifier.fillMaxHeight(0.9f).fillMaxWidth(0.5f),
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    "down",
                    modifier = Modifier.offset(y = 10.dp, x = 19.dp), fontSize = 33.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "l down",
                    modifier = Modifier.offset(x = 186.dp, y = 12.dp), fontSize = 33.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        
        Box(
            modifier = Modifier
                .size(50.dp)
                .align(Alignment.Center)
                .background(Color.Blue)
        )

        LazyColumn(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 0.dp)
                .size(102.dp)
        ) {
            items(names) { name ->
                Text(name)
            }
        }
    }
}