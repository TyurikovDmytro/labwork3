package com.example.labwork3.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.labwork3.Task
import com.example.labwork3.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksListScreen(
    viewModel: TaskViewModel,
    onAddClick: () -> Unit,
    onTaskClick: (Int) -> Unit
) {
    val tasks by viewModel.tasks.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Мої завдання", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2196F3))
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick, containerColor = Color(0xFF2196F3)) {
                Text("+", color = Color.White, style = MaterialTheme.typography.headlineSmall)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks) { task ->
                TaskCard(task = task, onClick = { onTaskClick(task.id) })
            }
        }
    }
}

@Composable
fun TaskCard(task: Task, onClick: () -> Unit) {
    val borderColor = when (task.priority) {
        "Високий" -> Color(0xFFE53935)
        "Середній" -> Color(0xFFFFA726)
        else -> Color(0xFF66BB6A)
    }

    val priorityBadgeColor = when (task.priority) {
        "Високий" -> Color(0xFFFFCDD2)
        "Середній" -> Color(0xFFFFE0B2)
        else -> Color(0xFFC8E6C9)
    }

    val priorityTextColor = when (task.priority) {
        "Високий" -> Color(0xFFE53935)
        "Середній" -> Color(0xFFFFA726)
        else -> Color(0xFF66BB6A)
    }

    val deadline = when (task.priority) {
        "Високий" -> "До завтра"
        "Середній" -> "На цей тиждень"
        else -> "При можливості"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(90.dp)
            ) {
                Divider(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(4.dp),
                    color = borderColor,
                    thickness = 4.dp
                )
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(task.title, fontWeight = FontWeight.Bold)
                Text(deadline, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = priorityBadgeColor
                ) {
                    Text(
                        task.priority.uppercase(),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        color = priorityTextColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}