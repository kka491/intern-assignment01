package ru.kostriukova.feature

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import ru.kostriukova.model.domain.TodoFilter
import ru.kostriukova.model.repository.TodoRepositoryMock
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class TodoViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun should_add_new_todo_item_to_list() = runTest {
        val repository = TodoRepositoryMock()
        val viewModel = TodoViewModel(repository)

        viewModel.onInputChanged("Test task")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.state.value

        assertEquals(1, state.todos.size)
        assertEquals("Test task", state.todos.first().title)
    }

    @Test
    fun should_toggle_todo_completion_status() = runTest {
        val repository = TodoRepositoryMock()
        val viewModel = TodoViewModel(repository)

        viewModel.onInputChanged("Task")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceUntilIdle()

        val todo = viewModel.state.value.todos.first()

        viewModel.onToggleClicked(todo.id)

        testDispatcher.scheduler.advanceUntilIdle()

        val updated = viewModel.state.value.todos.first()

        assertTrue(updated.isCompleted)
    }

    @Test
    fun should_filter_todos_by_status() = runTest {
        val repository = TodoRepositoryMock()
        val viewModel = TodoViewModel(repository)

        viewModel.onInputChanged("Task 1")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceTimeBy(1)
        testDispatcher.scheduler.runCurrent()

        viewModel.onInputChanged("Task 2")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceUntilIdle()

        val todosBefore = viewModel.state.first().todos
        val first = todosBefore.first()
        viewModel.onToggleClicked(first.id)

        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onFilterChanged(TodoFilter.COMPLETED)

        testDispatcher.scheduler.advanceUntilIdle()

        val filtered = viewModel.state.first().todos

        assertEquals(1, filtered.size)
        assertTrue(filtered.first().isCompleted)
    }

    @Test
    fun should_calculate_correct_statistics() = runTest {
        val repository = TodoRepositoryMock()
        val viewModel = TodoViewModel(repository)

        viewModel.onInputChanged("Task 1")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceTimeBy(1)
        testDispatcher.scheduler.runCurrent()

        viewModel.onInputChanged("Task 2")
        viewModel.onAddClicked()

        testDispatcher.scheduler.advanceUntilIdle()

        val todos = viewModel.state.first().todos
        assertTrue(todos.isNotEmpty(), "Список не должен быть пустым")

        val first = todos.first()
        viewModel.onToggleClicked(first.id)

        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.state.first()

        assertEquals(1, state.completedCount)
        assertEquals(2, state.totalCount)
    }
}