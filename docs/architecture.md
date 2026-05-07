# Архитектура

## Общий подход

Проект построен как модульное Android-приложение на Kotlin. Основной архитектурный паттерн - `MVVM`, где `ViewModel` управляет состоянием экранов через `StateFlow`, а UI полностью реализован на Jetpack Compose.

## Технологический стек

- Kotlin
- Jetpack Compose
- Kotlin Coroutines
- Dagger Hilt
- Retrofit
- OkHttp
- StateFlow

## Структура проекта

### `app`

Точка входа в приложение:

- `MainActivity`
- инициализация темы
- подключение навигации
- Android Manifest и конфигурация сборки

### `sources/core`

Переиспользуемая инфраструктура:

- `core:uikit` - общие Compose-компоненты и layout-решения
- `core:network` - настройка Retrofit, OkHttp и сетевых interceptor-ов
- `core:preferences` - локальное хранение настроек и auth-данных
- `core:vibration` - работа с вибрацией
- `core:utils` - служебные утилиты

### `sources/common`

Общие бизнес-домены, которые переиспользуются между фичами:

- `common:auth`
- `common:user`
- `common:feed`
- `common:gamification`

Внутри доменных модулей логика разделена по слоям:

- `data` - DTO, API, repository implementation, mapper-ы
- `domain` - интерфейсы репозиториев и бизнес-контракты
- `utils` или `presentation` - модели и UI-компоненты, если модуль их предоставляет

### `sources/feature`

Фичевые модули приложения:

- `feature:auth`
- `feature:home`
- `feature:profile`
- `feature:author_details`
- `feature:navigation`
- `feature:debug_menu`

Каждая фича инкапсулирует свой экран, `ViewModel`, экранные состояния и взаимодействие с `common`-модулями.

## Управление состоянием

Для экранов используется однонаправленный поток данных:

1. UI отправляет действие во `ViewModel`
2. `ViewModel` вызывает репозиторий
3. Репозиторий получает данные из сети или локального хранилища
4. `ViewModel` обновляет `StateFlow`
5. Compose-представление перерисовывается по новому состоянию

Это используется в `Home`, `Profile`, `AuthorDetails`, `XP` и `Login`.

## Навигация

Навигация централизована в `feature:navigation` через `RootNavHost`.

Основные пользовательские маршруты:

- `Login`
- `Home`
- `Profile`
- `AuthorDetails`
- `XpGame`

Стартовый экран определяется по наличию токена авторизации.

## Почему такая структура удобна

- легче переиспользовать доменные модули между фичами
- проще локализовать изменения внутри конкретной фичи
- UI отделен от сетевой и бизнес-логики
- Hilt упрощает внедрение зависимостей между модулями
- Compose позволяет держать экранные состояния декларативными и компактными
