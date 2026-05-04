# Скриншоты в 17-18.docx
# Лабораторная работа 17
## Был внедрён Hilt для dependency injection, в результате чего:
- Подключён Hilt в проект (добавлен плагин hilt-android-gradle-plugin, зависимости hilt-android, hilt-compiler через kapt).
- Создан класс NotesApp с аннотацией @HiltAndroidApp, зарегистрированный в AndroidManifest.xml.
- Создан DatabaseModule (@Module, @InstallIn(SingletonComponent::class)) с @Provides для AppDatabase, NoteDao, NotesRepository (с областью @Singleton).
- Добавлены модули для UseCase (без области, так как не хранят состояние) и для Retrofit/API (при необходимости).
- Activity/Compose-экран помечен @AndroidEntryPoint, ViewModel — @HiltViewModel, зависимости (репозиторий, UseCase) получены через конструктор (@Inject).
- Удалён ручной код создания зависимостей (например, прямое создание репозитория во ViewModel или Activity). Приложение собирается и работает без ошибок DI.

# Лабораторная работа 18
##  Была расширена настройка Hilt (области видимости, квалификаторы, тестируемость), в результате чего:
- Добавлены области видимости: @Singleton для репозиториев и API-клиентов, @ActivityRetainedScoped для UseCase (по желанию), оставшиеся без области создаются каждый раз.
- Созданы два квалификатора (@LocalDataSource и @RemoteDataSource) для разных реализаций одного интерфейса NotesDataSource (локальная — Room, удалённая — Retrofit).
- В DI-модуле определены @Provides с квалификаторами, репозиторий получает обе реализации через конструктор (например, для стратегии «сначала локально, потом сеть»).
- Внедрены базовые конфигурации: CoroutineDispatcher (@Named("io"), @Named("default")) и baseUrl через @Named, использованы в репозитории и ViewModel.
- ViewModel дополнена зависимостями: репозиторий, диспетчер, возможно, другие сервисы; создание ViewModel остаётся через @HiltViewModel.
- Подготовлена основа для тестирования: зависимости инъецируются через интерфейсы, в тестах можно подменить модуль (например, с помощью @TestInstallIn или ручным созданием моков). Написаны простые юнит-тесты для ViewModel с моками UseCase.
