package ru.kostriukova.model.repository

import kotlinx.coroutines.flow.Flow
import ru.kostriukova.model.domain.TodoItem

interface TodoRepository {

    suspend fun loadInitialTodos()

    fun getTodos(): Flow<List<TodoItem>>

    suspend fun addTodo(title: String)

    suspend fun removeTodo(id: String)

    suspend fun toggleTodo(id: String)
}