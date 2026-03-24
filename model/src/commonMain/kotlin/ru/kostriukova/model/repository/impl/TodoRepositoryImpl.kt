package ru.kostriukova.model.repository.impl

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import ru.kostriukova.model.domain.TodoItem
import ru.kostriukova.model.repository.TodoRepository
import ru.kostriukova.model.repository.TodoStorage

class TodoRepositoryImpl(
    private val storage: TodoStorage
) : TodoRepository {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())

    override suspend fun loadInitialTodos() {
        _todos.value = storage.loadTodos()
    }

    override fun getTodos(): Flow<List<TodoItem>> = _todos.asStateFlow()

    override suspend fun addTodo(title: String) {
        _todos.update { list ->
            val newList = list + TodoItem(title = title)
            storage.saveTodos(newList)
            newList
        }
    }

    override suspend fun removeTodo(id: String) {
        _todos.update { list ->
            val newList = list.filter { it.id != id }
            storage.saveTodos(newList)
            newList
        }
    }

    override suspend fun toggleTodo(id: String) {
        _todos.update { list ->
            val newList = list.map {
                if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
            }
            storage.saveTodos(newList)
            newList
        }
    }
}