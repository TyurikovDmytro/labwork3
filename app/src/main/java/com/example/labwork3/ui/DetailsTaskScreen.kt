package com.example.labwork3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.labwork3.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsTaskScreen(
    viewModel: TaskViewModel,
    taskId: Int,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val tasks by viewModel.tasks.collectAsState()
    val task = tasks.find { it.id == taskId }

    if (task == null) {
        onBack()
        return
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі завдання", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("←", color = Color.White, style = MaterialTheme.typography.headlineSmall)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2196F3))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(task.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    Text(deadline, color = Color.Gray)
                    Spacer(Modifier.height(4.dp))
                    Surface(shape = RoundedCornerShape(6.dp), color = priorityBadgeColor) {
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

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Опис", color = Color.Gray, style = MaterialTheme.typography.labelMedium)
                    Text(task.description, fontWeight = FontWeight.Bold)
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = task.isDone,
                    onCheckedChange = { viewModel.toggleDone(task.id) }
                )
                Text("Позначити як виконане")
            }

            Spacer(Modifier.height(4.dp))

            Button(
                onClick = onEdit,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Text("Редагувати", color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = {
                    viewModel.deleteTask(task.id)
                    onDelete()
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Text("Видалити", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}