package ru.kostriukova.feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import ru.kostriukova.model.domain.TodoFilter
import ru.kostriukova.model.domain.TodoItem
import ru.kostriukova.model.repository.TodoRepository

class TodoViewModel(
    private val repository: TodoRepository,
) : ViewModel() {

    private val filter = MutableStateFlow(TodoFilter.ALL)
    private val inputText = MutableStateFlow("")

    private val todos = repository.getTodos()
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            emptyList(),
        )

    init {
        viewModelScope.launch {
            repository.loadInitialTodos()
        }
    }

    val state: StateFlow<TodoScreenState> = combine(
        todos,
        filter,
        inputText,
    ) { todos, filter, input ->

        val filteredTodos = applyFilter(todos, filter)

        TodoScreenState(
            todos = filteredTodos,
            filter = filter,
            completedCount = todos.count { it.isCompleted },
            totalCount = todos.size,
            inputText = input,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        TodoScreenState(),
    )

    fun onInputChanged(text: String) {
        inputText.value = text
    }

    fun onAddClicked() {
        val text = inputText.value.trim()
        if (text.isEmpty()) return

        viewModelScope.launch {
            repository.addTodo(text)
        }

        inputText.value = ""
    }

    fun onDeleteClicked(id: String) {
        viewModelScope.launch {
            repository.removeTodo(id)
        }
    }

    fun onToggleClicked(id: String) {
        viewModelScope.launch {
            repository.toggleTodo(id)
        }
    }

    fun onFilterChanged(newFilter: TodoFilter) {
        filter.value = newFilter
    }

    private fun applyFilter(
        todos: List<TodoItem>,
        filter: TodoFilter,
    ): List<TodoItem> {
        return when (filter) {
            TodoFilter.ALL -> todos
            TodoFilter.ACTIVE -> todos.filter { !it.isCompleted }
            TodoFilter.COMPLETED -> todos.filter { it.isCompleted }
        }
    }
}