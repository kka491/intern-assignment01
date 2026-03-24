# Todo List App — Kotlin Multiplatform

## Описание задания

Разработано многоплатформенное приложение Todo List с использованием Kotlin Multiplatform и Compose Multiplatform. Приложение позволяет создавать задачи, отмечать их как выполненные, фильтровать по статусу и просматривать статистику. Данные сохраняются локально и не теряются после перезапуска приложения.

### Функциональные возможности

- Добавление новых задач
- Отметка задач как выполненных/невыполненных
- Удаление задач
- Фильтрация задач (Все / Активные / Выполненные)
- Подсчёт статистики (выполнено / всего)
- Сохранение данных между сессиями

### Технические особенности

- Архитектура: MVVM + Clean Architecture
- Dependency Injection: Koin
- Асинхронность: Kotlin Coroutines + StateFlow
- UI: Jetpack Compose + Compose Multiplatform
- Хранение данных: локальное файловое хранилище с Kotlinx Serialization
- Модульная структура: model, feature, composeApp

## Скриншоты экранов

### Главный экран

![Главный экран](screenshots/main_screen.png)

### Фильтрация задач

![Фильтрация](screenshots/filter_screen.png)

### Выполненные задачи

![Выполненные](screenshots/completed_screen.png)

## Видео-демонстрация

Смотрите видео с демонстрацией работы приложения:

[Смотреть на YouTube](https://youtube.com/shorts/HshjvIXEib0?feature=share)

## Скачать APK

Последняя версия приложения доступна в разделе Releases:

[Скачать APK v1.0.0](https://github.com/kka491/intern-assignment01/releases/download/v1.0.0/composeApp-release-unsigned.apk)

## Инструкция по запуску

### Требования

- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17 или новее
- Android SDK 36
- Эмулятор Android API 26+ или физическое устройство

### Шаги по запуску

1. Клонируйте репозиторий:
   ```bash
   git clone https://github.com/kka491/intern-assignmen01.git
   cd intern-assignmen01
   ```
2. Откройте проект в Android Studio
3. Синхронизируйте Gradle:
   ```text
   File → Sync Project with Gradle Files
   ```
4. Запустите приложение:
   ```text
   Run → Run composeApp
   ```

   или нажмите зелёную кнопку Play в панели инструментов

### Запуск тестов
   Для запуска юнит-тестов выполните:
   ```bash
   ./gradlew :feature:jvmTest
   ```
   Или через Android Studio:
   - Откройте feature/src/commonTest/kotlin/ru/kostriukova/feature/TodoViewModelTest.kt
   - Нажмите зелёную стрелку рядом с названием класса
   - Выберите Run 'TodoViewModelTest'
   
### Сборка APK
   Для сборки релизного APK выполните:
   ```bash
   ./gradlew :composeApp:assembleRelease
   ```
   APK файл будет расположен по пути:
   ```
   composeApp/build/outputs/apk/release/composeApp-release-unsigned.apk
   ```
### Структура проекта
```
intern-assignment01/
├── composeApp/
│   └── src/
│       ├── androidMain/
│       │   ├── kotlin/ru/kostriukova/todo/
│       │   │   ├── MainActivity.kt
│       │   │   └── TodoScreen.kt
│       │   └── res/
│       └── build.gradle.kts
├── feature/
│   └── src/
│       ├── commonMain/
│       │   ├── kotlin/ru/kostriukova/feature/
│       │   │   ├── TodoViewModel.kt
│       │   │   ├── TodoScreenState.kt
│       │   │   └── di/TodoModule.kt
│       └── commonTest/
│           └── kotlin/ru/kostriukova/feature/
│               └── TodoViewModelTest.kt
├── model/
│   └── src/
│       ├── commonMain/
│       │   ├── domain/
│       │   │   ├── TodoItem.kt
│       │   │   └── TodoFilter.kt
│       │   └── repository/
│       │       ├── TodoRepository.kt
│       │       ├── TodoRepositoryImpl.kt
│       │       └── TodoRepositoryMock.kt
│       └── androidMain/
│           └── repository/
│               └── AndroidTodoStorage.kt
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Тестирование

Проект покрыт юнит-тестами. Протестированы следующие сценарии:

| Тест | Описание | Статус |
|------|----------|--------|
| should_add_new_todo_item_to_list | Успешное добавление задачи | Проходит |
| should_toggle_todo_completion_status | Переключение статуса задачи | Проходит |
| should_filter_todos_by_status | Фильтрация задач по статусу | Проходит |
| should_calculate_correct_statistics | Подсчёт статистики | Проходит |

### Использованные ИИ-инструменты
1. ChatGPT
2. Qwen Chat

## Автор

**Кострюкова Кристина**

- GitHub: [@kka491](https://github.com/kka491)