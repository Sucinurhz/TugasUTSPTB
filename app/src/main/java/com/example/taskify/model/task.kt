package com.example.taskify.model

import androidx.compose.runtime.Immutable
@Immutable
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isDone: Boolean = false
)