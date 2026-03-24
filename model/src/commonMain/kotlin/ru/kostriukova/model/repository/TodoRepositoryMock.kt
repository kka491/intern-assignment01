package ru.kostriukova.model.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.kostriukova.model.domain.TodoItem

/**
 * Mock implementation for testing purposes only.
 * Not intended for production use.
 */
class TodoRepositoryMock : TodoRepository {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())

    override fun getTodos(): Flow<List<TodoItem>> = _todos.asStateFlow()

    override suspend fun loadInitialTodos() {
        // ничего не делаем
    }

    override suspend fun addTodo(title: String) {
        _todos.update { it + TodoItem(title = title) }
    }

    override suspend fun removeTodo(id: String) {
        _todos.update { list -> list.filter { it.id != id } }
    }

    override suspend fun toggleTodo(id: String) {
        _todos.update { list ->
            list.map {
                if (it.id == id) it.copy(isCompleted = !it.isCompleted)
                else it
            }
        }
    }
}