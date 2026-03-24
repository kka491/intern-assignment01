package ru.kostriukova.model.repository

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import ru.kostriukova.model.domain.TodoItem
import java.io.File

class AndroidTodoStorage(
    private val context: Context
) : TodoStorage {

    private val file = File(context.filesDir, "todos.json")
    private val json = Json {
        prettyPrint = true
        isLenient = true
        ignoreUnknownKeys = true
    }

    override suspend fun loadTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        if (!file.exists()) return@withContext emptyList()
        try {
            val content = file.readText()
            json.decodeFromString<List<TodoItem>>(content)
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun saveTodos(todos: List<TodoItem>) = withContext(Dispatchers.IO) {
        val content = json.encodeToString(todos)
        file.writeText(content)
    }
}