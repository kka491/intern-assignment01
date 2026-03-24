package ru.kostriukova.model.domain

import kotlinx.serialization.Serializable
import kotlin.time.Clock

@Serializable
data class TodoItem(
    val id: String = Clock.System.now().toEpochMilliseconds().toString(),
    val title: String,
    val isCompleted: Boolean = false,
)