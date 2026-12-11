# Compose Retrofit Room Sample

Учебное Android-приложение на **Kotlin** и **Jetpack Compose**, демонстрирующее работу с REST API, локальным кэшированием данных в **Room** и внедрением зависимостей через **Dagger Hilt** в рамках архитектуры **MVVM + Repository**.

## Стек технологий

- **Язык:** Kotlin 2.2
- **UI:** Jetpack Compose (Material 3)
- **Архитектура:** MVVM, Repository Pattern (Network + Local data sources), Kotlin Coroutines & Flow
- **Сеть:** Retrofit 2, OkHttp, Gson
- **Локальная БД:** Room + KSP
- **DI:** Dagger Hilt (`hilt-navigation-compose`)

## Как работает загрузка данных

1. `MainViewModel` запрашивает страницу данных (`page`, `limit`) у `RepositoryImpl`.
2. `RepositoryImpl` обращается к `NetworkSource` (эндпоинт `profile`). При успешном ответе данные сохраняются в Room через `LocalSource`.
3. `RepositoryImpl` отдаёт актуальный `Flow<Resource>` из локальной БД в `MainViewModel`, который обновляет `StateFlow<PagingState>` (`INITIALIZATION`, `LOADING`, `SUCCESS`, `END`).

## Требования и запуск

- **Android Studio** (с поддержкой AGP 9.3+ / JDK 11+)
- **minSdk:** 24 | **compileSdk / targetSdk:** 37

```bash
git clone https://github.com/Sh1den/Test_Retrofit.git
```

1. Откройте проект в Android Studio.
2. Дождитесь завершения Gradle Sync.
3. Запустите конфигурацию `app` на эмуляторе или физическом устройстве.
