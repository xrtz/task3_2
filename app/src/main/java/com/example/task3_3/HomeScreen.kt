package com.example.task3_3

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigateToDetails: () -> Unit) {
    Column(
        modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Home screen")
        Spacer(modifier = androidx.compose.ui.Modifier.height(12.dp))
        Button(onClick = onNavigateToDetails) {
            Text("Go to Details")
        }
    }
}
