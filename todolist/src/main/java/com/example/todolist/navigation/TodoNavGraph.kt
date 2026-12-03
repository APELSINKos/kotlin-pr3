package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

object TodoRoutes {
    const val LIST = "todo_list"
    const val DETAIL = "todo_detail/{todoId}"
    fun detail(todoId: Int) = "todo_detail/$todoId"
}

@Composable
fun TodoNavGraph(
    viewModel: TodoViewModel,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = TodoRoutes.LIST,
        modifier = modifier
    ) {
        composable(TodoRoutes.LIST) {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            TodoListScreen(
                uiState = uiState,
                onTodoClick = { todoId ->
                    navController.navigate(TodoRoutes.detail(todoId)) {
                        launchSingleTop = true
                    }
                },
                onToggleTodo = { todoId ->
                    viewModel.toggleTodo(todoId)
                }
            )
        }
        composable(
            route = TodoRoutes.DETAIL,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: -1
            TodoDetailScreen(
                todoId = todoId,
                uiState = uiState,
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}
