package com.example.task3_3

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

@Composable
fun AdaptiveApp(windowWidthSizeClass: WindowWidthSizeClass) {
    when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            Log.i("123", WindowWidthSizeClass.Compact.toString())
            Column(modifier = androidx.compose.ui.Modifier.fillMaxSize().padding(16.dp)) {
                Text("Compact layout")
                Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
                HomeScreen(onNavigateToDetails = { /*…*/ })
            }
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(modifier = androidx.compose.ui.Modifier.fillMaxSize().padding(16.dp)) {
                Column(modifier = androidx.compose.ui.Modifier.weight(1f).padding(end = 8.dp)) {
                    Text("Список (левая колонка)")
                }
                Column(modifier = androidx.compose.ui.Modifier.weight(1f).padding(start = 8.dp)) {
                    Text("Детали (правая колонка)")
                }
            }
        }
        else -> {
            Column { Text("Default layout") }
        }
    }
}
