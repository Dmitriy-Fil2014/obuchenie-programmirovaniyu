package ru.obuchenie.programmirovaniyu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class DeepLesson(
    val title: String,
    val goal: String,
    val theory: String,
    val example: String,
    val guided: String,
    val independent: String,
    val pitfalls: String,
    val interview: String,
    val answer: String
)

private val pythonTitles = listOf(
"Как устроен Python и где его применяют", "Установка Python, интерпретатор и IDE", "Запуск скриптов, REPL и структура проекта", "Переменные, ссылки и модель объектов", "Числа, строки и логические значения", "Преобразование типов и ввод данных", "Операторы, приоритет и выражения", "Условия if, elif и логические комбинации", "Циклы for и while", "break, continue и else в циклах",
"Строки: индексы, срезы и неизменяемость", "Методы строк и форматирование", "Списки: создание, изменение и копирование", "Кортежи и распаковка", "Множества и операции над ними", "Словари: ключи, значения и методы", "Вложенные структуры и моделирование данных", "List, dict и set comprehensions", "Итераторы и протокол iterable", "Генераторы и yield",
"Функции: параметры и возвращаемые значения", "Позиционные, именованные и значения по умолчанию", "*args, **kwargs и распаковка", "Области видимости и LEGB", "Замыкания и функции как объекты", "lambda, map, filter и sorted", "Рекурсия и критерий остановки", "Аннотации типов и контракт функции", "Модули, пакеты и импорт", "Создание пакета и виртуальное окружение",
"Обработка исключений try/except/else/finally", "Создание собственных исключений", "Контекстные менеджеры и with", "Работа с файлами и кодировки", "JSON, CSV и сериализация", "Пути, каталоги и pathlib", "Дата, время и часовые пояса", "Регулярные выражения", "Отладчик, breakpoint и логирование", "Конфигурация приложения и переменные окружения",
"ООП: класс, объект и атрибуты", "Инициализация и жизненный цикл объекта", "Инкапсуляция и свойства", "Наследование и композиция", "Полиморфизм и протоколы", "Dataclass, Enum и специальные методы", "Абстрактные классы и интерфейсы", "SOLID и проектирование классов", "Архитектура проекта и разделение слоёв", "Паттерны проектирования на Python",
"Алгоритмическая сложность Big O", "Поиск, сортировка и анализ сложности", "Стек, очередь, deque и heap", "Хеш-таблицы и особенности dict", "Связные списки, деревья и графы", "Решение задач на массивы и строки", "Два указателя, sliding window и prefix sum", "Рекурсивный обход и backtracking", "SQL и реляционная модель данных", "SQLite, транзакции и индексы",
"Подключение PostgreSQL и ORM", "HTTP, DNS и основы клиент-серверной модели", "REST API и проектирование ресурсов", "Создание API на FastAPI", "Валидация, схемы и документация OpenAPI", "Аутентификация, авторизация и безопасность", "Асинхронность asyncio и await", "Параллелизм, потоки и процессы", "Pytest, фикстуры и параметризация", "Mock, интеграционные тесты и покрытие"
)

private val commonTopics = listOf(
"Компьютерная грамотность разработчика", "Как читать документацию и искать ответы", "Терминал, файловая система и процессы", "Git: коммиты, ветки и история", "GitHub: pull request и code review", "Декомпозиция требований и критерии готовности", "Чистый код и понятные имена", "Отладка и системный поиск причины", "Тест-дизайн и граничные случаи", "Основы сетей и HTTP", "Базы данных и целостность данных", "Безопасность и управление секретами", "Архитектура и границы компонентов", "Производительность и профилирование", "Логирование, метрики и мониторинг", "CI/CD и автоматизация проверок", "Docker и воспроизводимое окружение", "Командная работа и техническая коммуникация", "Подготовка портфолио и README", "Техническое собеседование и разбор задач"
)

private val roleTopics = mapOf(
"Frontend-разработчик" to listOf("HTML: семантика документа","CSS: каскад и специфичность","Box model и потоки документа","Flexbox и Grid","Адаптивность и media queries","Доступность и клавиатурная навигация","JavaScript: типы и преобразования","DOM и события","Асинхронный JavaScript и Promise","TypeScript: типы и narrowing","React: компоненты и JSX","Props, state и жизненный цикл","Hooks и управление эффектами","Формы и валидация","Маршрутизация SPA","Состояние приложения","Работа с REST API","Кэширование и оптимистичный UI","Vitest и тестирование компонентов","Playwright и e2e","Производительность браузера","Безопасность XSS и CSRF","Сборка Vite и окружения","SSR и основы Next.js","Дизайн-система и переиспользование","Сложные таблицы и фильтры","Загрузка файлов и медиа","Локализация интерфейса","Web accessibility audit","Публикация и мониторинг фронтенда"),
"Backend-разработчик" to listOf("Python для серверной разработки","Проектирование REST API","FastAPI и dependency injection","Django и жизненный цикл запроса","Модели данных и ORM","PostgreSQL: схемы и ограничения","SQL joins и агрегаты","Индексы и план выполнения","Транзакции и уровни изоляции","Миграции базы данных","Аутентификация JWT и sessions","Ролевая модель доступа","Валидация и обработка ошибок API","Фоновые задачи и очереди","Redis и кэширование","Rate limiting и throttling","Идемпотентность запросов","WebSocket и real-time","Файловое хранилище","Интеграция внешних API","Архитектура монолита","Модульный монолит и микросервисы","Событийное взаимодействие","Наблюдаемость backend","Безопасность SQL injection","Тестирование API","Контейнеризация сервиса","Масштабирование и балансировка","Версионирование API","Релиз и обратная совместимость"),
"Full-stack-разработчик" to listOf("HTML и семантическая разметка","CSS layout и адаптивность","JavaScript и TypeScript","React и компонентная модель","Формы и клиентская валидация","Маршрутизация приложения","REST API и HTTP","Python backend","FastAPI и схемы","PostgreSQL и SQL","ORM и миграции","Сессии и JWT","Роли и права доступа","Загрузка изображений","Кэширование","Обработка ошибок на двух сторонах","Состояние интерфейса","Тестирование frontend","Тестирование backend","E2E тестирование","Безопасность браузера","CORS и CSRF","Docker Compose","CI/CD pipeline","Деплой приложения","Логи и мониторинг","Оптимизация запросов","Оптимизация frontend","WebSocket","Проектирование полного продукта"),
"Android-разработчик" to listOf("Kotlin: типы и null safety","Функции и коллекции Kotlin","ООП и data class","Coroutines и Flow","Android lifecycle","Activity и Compose","Composable и recomposition","State и hoisting","Навигация Compose","Material 3 и дизайн","Архитектура MVVM","Repository pattern","Room database","DataStore","Retrofit и HTTP","Сериализация JSON","Обработка сетевых ошибок","Hilt и dependency injection","WorkManager","Уведомления","Разрешения и privacy","Камера и файлы","Адаптивные интерфейсы","Доступность Android","Unit tests","Compose UI tests","MockWebServer","Производительность и профилирование","Подпись и release build","Публикация и Play Console"),
"iOS-разработчик" to listOf("Swift: типы и выражения","Optionals и безопасное извлечение","Struct, class и enum","Protocols и extensions","Generics и коллекции","Concurrency async/await","SwiftUI и View","State, Binding и Observation","Навигация SwiftUI","Жизненный цикл приложения","Архитектура MVVM","URLSession и networking","Codable и JSON","Хранение данных","Core Data и SwiftData","Keychain и секреты","Работа с изображениями","Уведомления","Фоновые задачи","Доступность VoiceOver","Unit tests XCTest","UI tests","Dependency injection","Обработка ошибок","Производительность","Memory management","Подготовка App Store","Подпись приложения","Crash reports","Портфолио iOS"),
"QA Engineer" to listOf("Роль QA в жизненном цикле продукта","SDLC и STLC","Виды и уровни тестирования","Тестовая стратегия","Тест-план и тест-кейсы","Чек-листы и исследовательское тестирование","Эквивалентное разбиение","Анализ граничных значений","Pairwise и decision table","State transition testing","Severity и priority","Качественный баг-репорт","Тестирование UI","Тестирование API","HTTP методы и статусы","Postman и коллекции","JSON и проверка схем","SQL для тестировщика","Тестирование базы данных","Проверка авторизации","Тестирование безопасности основы","Кроссбраузерность","Мобильное тестирование","Логи и диагностика","Регресс и smoke","Риск-ориентированное тестирование","Agile и работа с задачами","Тестовая документация","Метрики качества","Техническое интервью QA"),
"QA Automation Engineer" to listOf("Основы языка для автотестов","Пирамида автоматизации","Архитектура тестового фреймворка","Селекторы и устойчивые локаторы","Page Object и Screenplay","Ожидания и синхронизация","Selenium WebDriver","Playwright","API automation","Pytest и fixtures","Параметризация тестов","Mock и test doubles","Тестовые данные и фабрики","SQL в автотестах","Контейнеры для тестов","Параллельный запуск","Отчёты и Allure","Скриншоты и trace","Тестирование мобильных приложений","Appium","Контрактное тестирование","Нагрузочное тестирование основы","CI pipeline для тестов","Стабильность и flaky tests","Тестовая среда","Секреты и конфигурация","Покрытие и ценность тестов","Code review тестов","Поддержка автотестов","Портфолио QA Automation"),
"Data Scientist" to listOf("Python для анализа данных","NumPy массивы","Pandas Series и DataFrame","Очистка пропусков и выбросов","Исследовательский анализ EDA","Визуализация данных","Вероятность и распределения","Описательная статистика","Доверительные интервалы","Проверка гипотез","Корреляция и причинность","Линейная регрессия","Логистическая регрессия","Деревья решений","Random Forest","Gradient Boosting","Кластеризация","PCA и снижение размерности","Feature engineering","Разделение train и test","Cross-validation","Метрики классификации","Метрики регрессии","Дисбаланс классов","Утечка данных","Подбор гиперпараметров","Интерпретация моделей","Временные ряды","Эксперименты A/B","Оформление исследования"),
"Data Engineer" to listOf("Python для data engineering","SQL основы и joins","Оконные функции SQL","Моделирование данных","Нормализация и денормализация","PostgreSQL administration basics","Пакетная обработка данных","ETL и ELT","Качество и контракты данных","Форматы CSV JSON Parquet","Обработка больших файлов","Apache Spark основы","DataFrame и Spark SQL","Партиционирование","Оркестрация workflow","Airflow DAG","Повторный запуск и идемпотентность","Очереди и streaming","Kafka основы","CDC и change data capture","Data lake и warehouse","Звезда и snowflake schema","dbt модели","Тесты данных","Каталог и lineage","Безопасность данных","Мониторинг pipeline","Оптимизация запросов","Облачные хранилища","Надёжный data pipeline"),
"AI / ML Engineer" to listOf("Python и научный стек","Линейная алгебра для ML","Вероятность и статистика","NumPy и векторизация","Pandas подготовка датасета","Визуализация признаков","Scikit-learn pipeline","Линейные модели","Деревья и ансамбли","Градиентный бустинг","Нейронные сети основы","Backpropagation","PyTorch tensors","Training loop","Регуляризация и dropout","Оптимизаторы","CNN и изображения","RNN и последовательности","Transformer architecture","Embeddings","Transfer learning","Подготовка данных","Метрики и baseline","Cross validation","Hyperparameter tuning","Explainable AI","Model serving","Batch и online inference","Drift и мониторинг","Воспроизводимость экспериментов"),
"Generative AI Engineer" to listOf("Как устроены LLM","Токенизация и контекстное окно","Embeddings и векторное пространство","Prompt design и системные инструкции","Few-shot и примеры","Structured output и JSON schema","Вызов моделей через API","Streaming ответы","Tool calling","RAG архитектура","Chunking документов","Векторные базы","Hybrid search и reranking","Оценка retrieval","Оценка качества ответов","Hallucination и grounding","Guardrails и безопасность","Prompt injection","Защита персональных данных","Fine-tuning концепции","LoRA и адаптеры","Multimodal модели","Работа с изображениями","Агентные workflow","Память и контекст","Кэширование LLM","Latency и стоимость","Observability LLM","Тестирование AI функций","Запуск GenAI продукта"),
"DevOps / Cloud Engineer" to listOf("Linux filesystem и shell","Пользователи и права","Процессы и systemd","Bash scripting","Сети TCP/IP","DNS и TLS","SSH и ключи","HTTP reverse proxy","Nginx","Docker images и layers","Docker Compose","Volumes и networks","Kubernetes architecture","Pods и deployments","Services и ingress","ConfigMap и Secrets","Helm charts","CI pipeline","CD и стратегии релиза","GitHub Actions","Infrastructure as Code","Terraform state","Облачные сети","IAM и least privilege","Хранилища и backup","Мониторинг Prometheus","Grafana dashboards","Логирование и tracing","Incident response","SLO и надёжность"),
"Системный аналитик" to listOf("Выявление заинтересованных сторон","Интервью и elicitation","Функциональные требования","Нефункциональные требования","User story и use case","Acceptance criteria","Приоритизация MoSCoW","BPMN основы","UML use case","Sequence diagram","Activity diagram","Модель данных ERD","Нормализация данных","SQL для аналитика","REST API контракт","OpenAPI спецификация","JSON schema","Интеграционные сценарии","Ошибки и статусы API","Событийная модель","Очереди и асинхронность","Архитектурный контекст","Прототипирование","Трассируемость требований","Управление изменениями","Согласование требований","Приёмочное тестирование","Документирование решений","Работа с конфликтами","Собеседование аналитика"),
"Кибербезопасность / Pentester" to listOf("Этика и правовые границы тестирования","Модель угроз","Основы Linux security","Сети и протоколы","DNS и TLS","HTTP security headers","Аутентификация и сессии","Контроль доступа","OWASP Top 10 обзор","Инъекции и безопасная проверка","XSS и контекст вывода","CSRF и защита","SSRF концепции и защита","Загрузка файлов и риски","Криптография основы","Хеширование паролей","Управление секретами","Безопасность API","Threat modeling","SAST и DAST","Dependency scanning","Логи и аудит","Hardening Linux","Контейнерная безопасность","Облачная безопасность","Реагирование на инциденты","Отчёт об уязвимости","CVSS и оценка риска","Безопасная разработка","Практика в изолированной лаборатории"),
"IT Project Manager" to listOf("Роль PM и ответственность","Жизненный цикл проекта","Сбор ожиданий заказчика","Scope и границы проекта","WBS и декомпозиция","Оценка сроков","Оценка ресурсов","Бюджет и стоимость","Управление рисками","План коммуникаций","Stakeholder management","Agile и Scrum","Kanban и flow","Backlog refinement","Планирование спринта","Daily и review","Retrospective","Метрики delivery","Управление изменениями","Качество и Definition of Done","Зависимости команд","Конфликты и переговоры","Работа с подрядчиками","Статус-отчёт","Управление ожиданиями","Инциденты и эскалации","План релиза","Документирование решений","Постмортем","Собеседование PM")
)

private fun topicsFor(profession: String): List<String> {
    if (profession.contains("Python", true)) return pythonTitles
    val key = when {
            profession.contains("QA Automation", true) -> "QA Automation Engineer"
            profession.contains("Data Engineer", true) -> "Data Engineer"
            profession.contains("Data Scientist", true) -> "Data Scientist"
            profession.contains("Generative", true) -> "Generative AI Engineer"
            profession.contains("Computer Vision", true) -> "AI / ML Engineer"
            profession.contains("MLOps", true) -> "DevOps / Cloud Engineer"
            profession.contains("SRE", true) -> "DevOps / Cloud Engineer"
            profession.contains("Software Architect", true) || profession.contains("Tech Lead", true) -> "Backend-разработчик"
            profession.contains("Business", true) || profession.contains("Бизнес", true) -> "Системный аналитик"
            profession.contains("Network", true) || profession.contains("Linux", true) -> "DevOps / Cloud Engineer"
            profession.contains("Pentester", true) || profession.contains("безопас", true) -> "Кибербезопасность / Pentester"
            profession.contains("Project Manager", true) -> "IT Project Manager"
            profession.contains("Frontend", true) -> "Frontend-разработчик"
            profession.contains("Backend", true) -> "Backend-разработчик"
            profession.contains("Full-stack", true) -> "Full-stack-разработчик"
            profession.contains("Android", true) -> "Android-разработчик"
            profession.contains("iOS", true) -> "iOS-разработчик"
            profession.contains("QA", true) -> "QA Engineer"
            profession.contains("Data", true) -> "Data Scientist"
            profession.contains("AI", true) -> "AI / ML Engineer"
            else -> "Backend-разработчик"
        }
    /* explicit role mapping above keeps similar role names on their own syllabus */
    val ignoredLegacyMapping = when {
            profession.contains("Frontend", true) -> "Frontend-разработчик"
            profession.contains("Backend", true) -> "Backend-разработчик"
            profession.contains("Full-stack", true) -> "Full-stack-разработчик"
            profession.contains("Android", true) -> "Android-разработчик"
            profession.contains("iOS", true) -> "iOS-разработчик"
            profession.contains("QA Automation", true) -> "QA Automation Engineer"
            profession.contains("QA", true) -> "QA Engineer"
            profession.contains("Data Scientist", true) -> "Data Scientist"
            profession.contains("Data Engineer", true) -> "Data Engineer"
            profession.contains("AI", true) || profession.contains("ML", true) -> "AI / ML Engineer"
            profession.contains("Generative", true) -> "Generative AI Engineer"
            profession.contains("DevOps", true) || profession.contains("SRE", true) || profession.contains("Linux", true) || profession.contains("Network", true) -> "DevOps / Cloud Engineer"
            profession.contains("аналитик", true) -> "Системный аналитик"
            profession.contains("Pentester", true) || profession.contains("безопас", true) -> "Кибербезопасность / Pentester"
            profession.contains("Manager", true) -> "IT Project Manager"
            else -> "Backend-разработчик"
        }
    val specific = roleTopics[key] ?: roleTopics["Backend-разработчик"]!!
    val filler = listOf("Разбор реального кейса", "Проектирование решения", "Практика чтения чужого кода", "Рефакторинг учебного решения", "Диагностика типовой ошибки", "Сравнение альтернатив", "Проверка граничных случаев", "Мини-проект модуля", "Code review решения", "Разбор вопроса интервью", "Разбор архитектурного компромисса", "Работа с техническим долгом", "Планирование итерации", "Проверка отказоустойчивости", "Профилирование и поиск узкого места", "Документирование интерфейса модуля", "Командная задача и интеграция", "Подготовка релизного чек-листа", "Разбор инцидента и postmortem", "Итоговая практическая работа")
    return (commonTopics + specific + filler).take(70)
}

private fun buildLesson(index: Int, title: String, profession: String): DeepLesson {
    val code = when {
        title.contains("Python", true) || profession.contains("Python", true) ->
            "def calculate_total(prices: list[float], discount: float = 0.0) -> float:\n    if not 0 <= discount <= 1:\n        raise ValueError(\"discount must be between 0 and 1\")\n    return sum(prices) * (1 - discount)\n\nprint(calculate_total([10, 20, 30], 0.1))"
        title.contains("SQL", true) || title.contains("данных", true) ->
            "SELECT category, COUNT(*) AS items\nFROM products\nWHERE active = TRUE\nGROUP BY category\nORDER BY items DESC;"
        title.contains("API", true) || title.contains("HTTP", true) ->
            "GET /api/v1/items/42\nAccept: application/json\n\n200 OK\n{ \"id\": 42, \"status\": \"active\" }"
        else -> "Входные данные → проверка контракта → основная логика\n→ обработка ошибок → проверка результата"
    }
    val stage = when (index) { in 0..9 -> "Фундамент"; in 10..19 -> "Основные инструменты"; in 20..29 -> "Уверенное владение"; in 30..39 -> "Профессиональные практики"; in 40..49 -> "Проектирование"; in 50..59 -> "Сложные задачи"; else -> "Работа в команде и production" }
    return DeepLesson(
        title,
        "После урока ты должен не просто узнать термин «$title», а уметь объяснить его своими словами, определить, когда он нужен, применить в небольшом фрагменте продукта и проверить результат. Уровень блока: $stage. План занятия — около 20 минут: 3 минуты на постановку задачи, 7 минут на теорию, 4 минуты на разбор примера, 5 минут на самостоятельную практику и 1 минута на итог.",
        "Начинай с проблемы, а не с заучивания определения. Определи контекст применения темы «$title»: какие данные поступают, кто использует результат, какие ограничения важны и что может пойти не так. Затем сформулируй контракт решения: вход, выход, допустимые состояния и ошибки. Разделяй понятия, которые часто путают, и проверяй каждое утверждение небольшим экспериментом.\n\nВ профессиональной работе важны не только синтаксис и happy path. Обязательно подумай о пустых значениях, неверном формате, больших объёмах, повторном вызове, отказе зависимости и безопасности. Сравни минимум два способа решения и объясни компромисс: простота, скорость, память, поддерживаемость или надёжность.\n\nСвяжи тему с предыдущими знаниями: где она находится в архитектуре, кто отвечает за её вызов и как другие части системы узнают об ошибке. Запиши краткое правило выбора: когда применять подход, когда он избыточен и какие признаки подскажут, что пора выбрать другой инструмент.",
        code,
        "1) Прочитай пример и подпиши назначение каждой строки. 2) Назови входы, выходы и возможные ошибки. 3) Измени один параметр и предскажи результат до запуска. 4) Запусти пример и сравни ожидание с фактом. 5) Добавь проверку на граничный случай. 6) Объясни решение вслух так, будто проводишь code review.",
        "Создай отдельный небольшой модуль по теме «$title» для приложения: опиши задачу в README, реализуй минимальный рабочий вариант, добавь обработку некорректного ввода, минимум три тестовых сценария и понятные сообщения об ошибках. Затем улучши решение: убери дублирование, дай сущностям ясные имена и объясни, почему выбранная структура подходит. Сохрани изменения отдельным Git-коммитом.",
        "Типичные ошибки: копировать пример без понимания контракта; смешивать проверку данных и бизнес-логику; не тестировать границы; скрывать исключения пустым catch; преждевременно усложнять архитектуру; оптимизировать без измерений; хранить секреты в исходниках. На ревью будь готов показать не только удачный сценарий, но и то, как решение ведёт себя при сбое.",
        "Что такое «$title» и как ты применял бы это в рабочем проекте?",
        "Сначала дай короткое определение, затем назови конкретную задачу, где подход полезен. Объясни принцип работы на небольшом примере, укажи альтернативу и компромисс. Заверши тем, как проверишь корректность: тестами, метриками, логами или экспериментом. Не выдумывай опыт: если практики ещё не было, честно разбери учебный пример."
    )
}

private val capstoneProjects = listOf(
"Консольный менеджер задач: CRUD, поиск, фильтры, JSON-хранение, тесты и README.",
"REST API каталога: регистрация, роли, PostgreSQL, миграции, валидация и документация.",
"Сервис бронирования: транзакции, конкурентные запросы, защита от двойного бронирования.",
"Сборщик данных: HTTP-клиент, расписание, очистка, база данных, повторы и отчёты.",
"Аналитическая система: импорт датасета, EDA, метрики, визуализация и воспроизводимый отчёт.",
"Приложение с авторизацией: безопасное хранение секретов, аудит действий и интеграционные тесты.",
"Фоновая обработка: очередь задач, retry с backoff, dead-letter сценарий и мониторинг.",
"Финальный production-проект: архитектура, CI, Docker, тесты, логирование, деплой и портфолио."
)

@Composable
internal fun ProfessionalAcademy(profession: String) {
    val lessons = remember(profession) { topicsFor(profession).mapIndexed { i, t -> buildLesson(i, t, profession) } }
    var expanded by remember(profession) { mutableIntStateOf(0) }
    var completed by remember(profession) { mutableStateOf(setOf<Int>()) }
    var showProjects by remember(profession) { mutableStateOf(false) }
    val progress = completed.size.toFloat() / lessons.size
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(color = Color(0xFF29213D), shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("ПРОФЕССИОНАЛЬНАЯ АКАДЕМИЯ", color = Color(0xFFC6B8FF), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(profession, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold)
                Text("Полная учебная траектория • 70 больших уроков • около 23 часов теории и практики", color = Color(0xFFE0D9F5), fontSize = 13.sp)
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth(), color = Color(0xFFB69CFF), trackColor = Color(0xFF443858))
                Text("Пройдено: ${completed.size} из 70", color = Color.White, fontSize = 12.sp)
            }
        }
        Text("Каждый урок рассчитан примерно на 20 минут и включает цель, подробное объяснение, пример, разбор, самостоятельную задачу, типичные ошибки и вопрос с образцом ответа для интервью. Проходи темы по порядку и обязательно пиши код.", color = Color(0xFFB8B9C8), fontSize = 13.sp)
        lessons.forEachIndexed { index, lesson ->
            Surface(color = Color(0xFF20222D), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(Modifier.fillMaxWidth().clickable { expanded = if (expanded == index) -1 else index }, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text("УРОК ${index + 1} / 70 • 20 МИН", color = Color(0xFF9B8CFF), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text(lesson.title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Text(if (index in completed) "✓" else if (expanded == index) "−" else "+", color = if (index in completed) Color(0xFF76D6A5) else Color(0xFF9B8CFF), fontSize = 22.sp)
                    }
                    if (expanded == index) {
                        academySection("ЦЕЛЬ УРОКА", lesson.goal)
                        academySection("ПОДРОБНОЕ ОБЪЯСНЕНИЕ", lesson.theory)
                        academySection("РАЗОБРАННЫЙ ПРИМЕР", lesson.example, true)
                        academySection("ПРАКТИКА С ПОДСКАЗКОЙ", lesson.guided)
                        academySection("САМОСТОЯТЕЛЬНОЕ ЗАДАНИЕ", lesson.independent)
                        academySection("ТИПИЧНЫЕ ОШИБКИ", lesson.pitfalls)
                        academySection("ВОПРОС НА СОБЕСЕДОВАНИИ", lesson.interview)
                        academySection("СИЛЬНЫЙ ВАРИАНТ ОТВЕТА", lesson.answer)
                        Button(onClick = { completed = if (index in completed) completed - index else completed + index }, modifier = Modifier.fillMaxWidth()) {
                            Text(if (index in completed) "Снять отметку о прохождении" else "Отметить урок пройденным")
                        }
                    }
                }
            }
        }
        Surface(color = Color(0xFF252A32), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("ФИНАЛЬНЫЕ ПРОЕКТЫ И ПОРТФОЛИО", color = Color(0xFF8FE0B3), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text("После основной программы собери несколько самостоятельных работ. Для каждого проекта нужны README, инструкция запуска, схема архитектуры, тесты, скриншоты или примеры API и список известных ограничений.", color = Color(0xFFE1E0E8), fontSize = 13.sp)
                Text(if (showProjects) "Скрыть проекты" else "Показать 8 больших проектов", color = Color(0xFFB69CFF), modifier = Modifier.clickable { showProjects = !showProjects })
                if (showProjects) capstoneProjects.forEachIndexed { i, project -> Text("${i + 1}. $project", color = Color.White, fontSize = 13.sp) }
            }
        }
        Text("Подготовка к найму: повтори определения и компромиссы, реши задачи без подсказок, потренируй рассказ о проектах по схеме «задача → решение → альтернативы → тесты → результат». Учебный маршрут помогает подготовиться, но не гарантирует трудоустройство.", color = Color(0xFFB8B9C8), fontSize = 12.sp)
    }
}

@Composable
private fun academySection(label: String, body: String, code: Boolean = false) {
    Text(label, color = Color(0xFF9B8CFF), fontSize = 11.sp, fontWeight = FontWeight.Bold)
    Surface(color = if (code) Color(0xFF11141B) else Color.Transparent, shape = RoundedCornerShape(8.dp)) {
        Text(body, Modifier.fillMaxWidth().padding(if (code) 10.dp else 0.dp), color = if (code) Color(0xFFB9DDB8) else Color(0xFFE1E0E8), fontFamily = if (code) FontFamily.Monospace else FontFamily.Default, fontSize = 13.sp)
    }
}
