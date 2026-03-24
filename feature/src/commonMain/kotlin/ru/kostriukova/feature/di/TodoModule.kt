package ru.kostriukova.feature.di

import org.koin.dsl.module
import ru.kostriukova.feature.TodoViewModel
import ru.kostriukova.model.repository.TodoRepository
import ru.kostriukova.model.repository.impl.TodoRepositoryImpl

val todoModule = module {
    single<TodoRepository> {
        TodoRepositoryImpl(get())
    }

    factory {
        TodoViewModel(get())
    }
}