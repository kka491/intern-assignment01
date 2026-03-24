package ru.kostriukova.feature

import ru.kostriukova.model.domain.TodoFilter
import ru.kostriukova.model.domain.TodoItem

data class TodoScreenState(
    val todos: List<TodoItem> = emptyList(),
    val filter: TodoFilter = TodoFilter.ALL,
    val completedCount: Int = 0,
    val totalCount: Int = 0,
    val inputText: String = "",
)