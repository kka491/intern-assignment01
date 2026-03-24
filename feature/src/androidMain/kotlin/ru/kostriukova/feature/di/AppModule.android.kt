package ru.kostriukova.feature.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.kostriukova.model.repository.AndroidTodoStorage
import ru.kostriukova.model.repository.TodoStorage

val androidStorageModule = module {
    single<TodoStorage> { AndroidTodoStorage(context = androidContext()) }
}