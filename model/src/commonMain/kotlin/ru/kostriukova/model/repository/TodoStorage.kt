package ru.kostriukova.model.repository

import ru.kostriukova.model.domain.TodoItem

interface TodoStorage {
    suspend fun loadTodos(): List<TodoItem>
    suspend fun saveTodos(todos: List<TodoItem>)
}