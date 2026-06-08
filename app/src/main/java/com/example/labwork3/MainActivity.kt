package com.example.labwork3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.labwork3.ui.AddTaskScreen
import com.example.labwork3.ui.DetailsTaskScreen
import com.example.labwork3.ui.TasksListScreen
import com.example.labwork3.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val viewModel: TaskViewModel = viewModel()

            NavHost(navController = navController, startDestination = "list") {

                composable("list") {
                    TasksListScreen(
                        viewModel = viewModel,
                        onAddClick = { navController.navigate("add/-1") },
                        onTaskClick = { taskId -> navController.navigate("details/$taskId") }
                    )
                }

                composable(
                    route = "add/{taskId}",
                    arguments = listOf(navArgument("taskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
                    AddTaskScreen(
                        viewModel = viewModel,
                        taskId = taskId,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = "details/{taskId}",
                    arguments = listOf(navArgument("taskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
                    DetailsTaskScreen(
                        viewModel = viewModel,
                        taskId = taskId,
                        onBack = { navController.popBackStack() },
                        onEdit = { navController.navigate("add/$taskId") },
                        onDelete = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}