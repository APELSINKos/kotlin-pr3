package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

// Task 8 (1-2): unit tests for GetTodosUseCase and ToggleTodoUseCase
class TodoUseCaseTest {

    private lateinit var fakeRepository: FakeTodoRepository
    private lateinit var getTodosUseCase: GetTodosUseCase
    private lateinit var toggleTodoUseCase: ToggleTodoUseCase

    @Before
    fun setUp() {
        fakeRepository = FakeTodoRepository(
            mutableListOf(
                TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
                TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
                TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
            )
        )
        getTodosUseCase = GetTodosUseCase(fakeRepository)
        toggleTodoUseCase = ToggleTodoUseCase(fakeRepository)
    }

    @Test
    fun getTodosUseCase_returns3Todos() = runTest {
        val todos = getTodosUseCase()

        assertEquals(3, todos.size)
        assertEquals("Купить молоко", todos[0].title)
        assertEquals("Позвонить маме", todos[1].title)
        assertEquals("Сделать ДЗ по Android", todos[2].title)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val before = getTodosUseCase().first { it.id == 1 }
        assertFalse(before.isCompleted)

        toggleTodoUseCase(1)
        val afterFirstToggle = getTodosUseCase().first { it.id == 1 }
        assertTrue(afterFirstToggle.isCompleted)

        toggleTodoUseCase(1)
        val afterSecondToggle = getTodosUseCase().first { it.id == 1 }
        assertFalse(afterSecondToggle.isCompleted)
    }
}

private class FakeTodoRepository(
    private val items: MutableList<TodoItem>
) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            val current = items[index]
            items[index] = current.copy(isCompleted = !current.isCompleted)
        }
    }
}
