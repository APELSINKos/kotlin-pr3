package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : TodoRepository {

    private val mutex = Mutex()
    private var cachedTodos: MutableList<TodoItem>? = null

    private suspend fun ensureLoaded(): MutableList<TodoItem> {
        val existing = cachedTodos
        if (existing != null) return existing
        val loaded = withContext(ioDispatcher) {
            dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }
        cachedTodos = loaded
        return loaded
    }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        ensureLoaded().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            val todos = ensureLoaded()
            val index = todos.indexOfFirst { it.id == id }
            if (index != -1) {
                val item = todos[index]
                todos[index] = item.copy(isCompleted = !item.isCompleted)
            }
        }
    }
}
