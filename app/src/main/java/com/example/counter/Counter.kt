package com.example.counter

import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.counter.ui.theme.CounterTheme

@Composable
fun Counter() {
    println("Counter() called!")  // This prints every recomposition
    val count = rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${count.value}",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 64.sp,
            textAlign = TextAlign.Center
        )
        Row(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { count.value++ }) {
                Text("Increment")
            }
            Spacer(modifier = Modifier.width(20.dp))
            Button(onClick = { if (count.value > 0) count.value-- }) {
                Text("Decrement")
            }
        }
        Button(onClick = { count.value = 0 }) {
            Text("Rest")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CounterTheme {
        Counter()
    }
}