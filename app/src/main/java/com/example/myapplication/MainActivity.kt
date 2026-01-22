package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CounterRow(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CounterRow(modifier: Modifier = Modifier) {

    var low by remember { mutableStateOf(0) }
    var middle by remember { mutableStateOf(0) }
    var high by remember { mutableStateOf(0) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        CounterItem(
            label = "LOW button",
            count = low,
            onClick = { low++ }
        )

        CounterItem(
            label = "MIDDLE",
            count = middle,
            onClick = { middle++ }
        )

        CounterItem(
            label = "HIGH",
            count = high,
            onClick = { high++ }
        )
    }
}

@Composable
fun CounterItem(
    label: String,
    count: Int,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = count.toString(),
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Button(onClick = onClick) {
            Text(label)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCounters() {
    MyApplicationTheme {
        CounterRow()
    }
}
