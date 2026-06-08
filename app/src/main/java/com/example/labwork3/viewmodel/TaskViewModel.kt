package com.example.labwork3.viewmodel

import androidx.lifecycle.ViewModel
import com.example.labwork3.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow(
        listOf(
            Task(1, "Підготовка презентації", "Підготувати слайди та матеріали", "Високий"),
            Task(2, "Написати звіт", "Скласти звіт за тиждень", "Середній"),
            Task(3, "Оновити контакти", "Переглянути список контактів", "Низький")
        )
    )
    val tasks: StateFlow<List<Task>> = _tasks

    private var nextId = 4

    fun addTask(title: String, description: String, priority: String) {
        _tasks.value = _tasks.value + Task(nextId++, title, description, priority)
    }

    fun deleteTask(id: Int) {
        _tasks.value = _tasks.value.filter { it.id != id }
    }

    fun toggleDone(id: Int) {
        _tasks.value = _tasks.value.map {
            if (it.id == id) it.copy(isDone = !it.isDone) else it
        }
    }

    fun updateTask(id: Int, title: String, description: String, priority: String) {
        _tasks.value = _tasks.value.map {
            if (it.id == id) it.copy(title = title, description = description, priority = priority) else it
        }
    }

    fun getTask(id: Int): Task? = _tasks.value.find { it.id == id }
}