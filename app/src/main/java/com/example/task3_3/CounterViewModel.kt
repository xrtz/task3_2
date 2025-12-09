package com.example.task3_3

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {
    val count: MutableState<Int> = mutableStateOf(0)

    fun increment() {
        count.value = count.value + 1
    }

    fun reset() {
        count.value = 0
    }
}
