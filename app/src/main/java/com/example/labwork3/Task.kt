package com.example.labwork3

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: String,
    val isDone: Boolean = false
)