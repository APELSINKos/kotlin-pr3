package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Content(val todos: List<TodoItem>) : TodoUiState
    data class Error(val message: String) : TodoUiState
}

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val operationMutex = Mutex()
    private val _uiState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    fun loadTodos() {
        viewModelScope.launch {
            operationMutex.withLock {
                try {
                    _uiState.value = TodoUiState.Content(getTodosUseCase())
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    _uiState.value = TodoUiState.Error(e.message ?: "Ошибка загрузки данных")
                }
            }
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            operationMutex.withLock {
                try {
                    toggleTodoUseCase(id)
                    _uiState.value = TodoUiState.Content(getTodosUseCase())
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    _uiState.value = TodoUiState.Error(e.message ?: "Ошибка обновления задачи")
                }
            }
        }
    }
}

class TodoViewModelFactory(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            return TodoViewModel(getTodosUseCase, toggleTodoUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
