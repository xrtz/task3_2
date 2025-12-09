package com.example.task3_3


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.task3_3.CounterViewModel

@Composable
fun CounterScreen(counterViewModel: CounterViewModel = viewModel()) {
    val value = counterViewModel.count.value

    Column(
        modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Counter: $value", modifier = androidx.compose.ui.Modifier.padding(bottom = 12.dp))
        Row {
            Button(onClick = { counterViewModel.increment() }) {
                Text("Increment")
            }
            Spacer(modifier = androidx.compose.ui.Modifier.width(8.dp))
            Button(onClick = { counterViewModel.reset() }) {
                Text("Reset")
            }
        }
    }
}
