package ru.obuchenie.programmirovaniyu

import android.os.Bundle
import android.speech.tts.TextToSpeech
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF101116)
private val Panel = Color(0xFF1B1D26)
private val Accent = Color(0xFF9B8CFF)
private val Muted = Color(0xFF9B9EAE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = Bg, surface = Panel)) { LearningApp() } }
    }
}

@Composable
private fun LearningApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("learning_progress", android.content.Context.MODE_PRIVATE) }
    var tab by remember { mutableStateOf("Курсы") }
    var selected by remember { mutableStateOf<Course?>(null) }
    var showProfession by remember { mutableStateOf<Profession?>(null) }
    var coins by remember { mutableIntStateOf(prefs.getInt("coins", 0)) }
    var completed by remember { mutableStateOf(prefs.getStringSet("completed_lessons", emptySet())?.toSet() ?: emptySet()) }
    var expandedHint by remember { mutableStateOf(false) }
    var showShop by remember { mutableStateOf(false) }
    var showAchievements by remember { mutableStateOf(false) }
    var purchased by remember { mutableStateOf(prefs.getStringSet("purchased_themes", emptySet())?.toSet() ?: emptySet()) }
    var selectedTheme by remember { mutableStateOf(prefs.getString("selected_theme", "Фиолетовый") ?: "Фиолетовый") }
    val selectedAccent = when (selectedTheme) { "Изумрудный" -> Color(0xFF55C9A1); "Синий" -> Color(0xFF68A8F5); "Розовый" -> Color(0xFFEA82B4); else -> Accent }

    Surface(Modifier.fillMaxSize(), color = Bg) {
        Column {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xFF9B8CFF), shape = CircleShape, modifier = Modifier.size(44.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("</>", color = Color(0xFF171522), fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                    Spacer(Modifier.width(11.dp))
                    Column { Text("Обучение", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold); Text("программированию", color = Muted, fontSize = 14.sp) }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Column(horizontalAlignment = Alignment.End) { Surface(color = selectedAccent.copy(alpha = 0.18f), shape = RoundedCornerShape(18.dp)) { Text("◆ $coins", Modifier.padding(horizontal = 12.dp, vertical = 7.dp), color = Color(0xFFFFD66B), fontWeight = FontWeight.Bold) }; Text("Уровень: " + when { coins >= 2000 -> "Мастер"; coins >= 1000 -> "Эксперт"; coins >= 500 -> "Разработчик"; coins >= 150 -> "Практик"; else -> "Новичок" }, color = selectedAccent, fontSize = 10.sp) }
                    Text("🏆", modifier = Modifier.clickable { showAchievements = true }, fontSize = 20.sp)
                    Text("🛍", modifier = Modifier.clickable { showShop = true }, fontSize = 20.sp)
                }
            }
            if (showShop) {
                CosmeticShopScreen(coins, purchased, selectedTheme, onBack = { showShop = false }, onBuy = { theme, price ->
                    if (theme !in purchased && coins >= price) {
                        purchased = purchased + theme
                        selectedTheme = theme
                        coins -= price
                        prefs.edit().putStringSet("purchased_themes", purchased).putString("selected_theme", selectedTheme).putInt("coins", coins).apply()
                    }
                }, onSelect = { theme -> selectedTheme = theme; prefs.edit().putString("selected_theme", theme).apply() })
            } else if (showAchievements) {
                AchievementsScreen(completed, coins, onBack = { showAchievements = false })
            } else if (selected != null) {
                CourseDetail(selected!!, completed, onBack = { selected = null }, onHint = { expandedHint = !expandedHint }, hint = expandedHint, onComplete = { id, reward ->
                    if (id !in completed) {
                        completed = completed + id
                        coins += reward
                        prefs.edit().putInt("coins", coins).putStringSet("completed_lessons", completed).apply()
                    }
                })
            } else if (showProfession != null) {
                ProfessionDetail(showProfession!!, onBack = { showProfession = null })
            } else {
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Курсы", "Профессии").forEach { label ->
                        val active = tab == label
                        Surface(color = if (active) selectedAccent else Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.weight(1f).clickable { tab = label }) {
                            Text(label, Modifier.padding(13.dp), color = if (active) Color(0xFF171522) else Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
                if (tab == "Курсы") CourseHome(onSelect = { selected = it })
                else ProfessionHome(onSelect = { showProfession = it })
            }
        }
    }
}

data class Course(val name: String, val category: String, val color: Color, val summary: String, val modules: List<String>, val reward: Int = 15)
private val courses = listOf(
    Course("Python","Язык программирования",Color(0xFFFFD45C),"От первых команд до приложений, автоматизации и AI-проектов.", listOf("Переменные и типы данных","Условия и циклы","Функции и модули","Коллекции и файлы","ООП и исключения","Практический проект")),
    Course("JavaScript","Веб-разработка",Color(0xFFF4D44D),"Интерактивность сайтов и основы современной веб-разработки.", listOf("Синтаксис и переменные","Функции и массивы","DOM и события","Асинхронность","Модули и API — теория","Проект: интерактивная страница")),
    Course("TypeScript","Веб-разработка",Color(0xFF4D9DEB),"Типизация JavaScript и масштабируемый код.", listOf("Типы и аннотации","Объекты и интерфейсы","Generics","Модули","Работа с проектом")),
    Course("Java","Backend / Android",Color(0xFFE98A55),"Объектно-ориентированное программирование и экосистема JVM.", listOf("Синтаксис Java","Классы и объекты","Коллекции","Исключения","Потоки и файлы","Проект")),
    Course("Kotlin","Android",Color(0xFF9B8CFF),"Современный Kotlin и основы Android-разработки.", listOf("Основы Kotlin","Null safety","Функции и классы","Коллекции","Coroutines — основы","Compose и приложение")),
    Course("C#","Desktop / Unity",Color(0xFF9C75D8),"Язык .NET для приложений, сервисов и игр.", listOf("Основы C#","ООП","LINQ","Асинхронность","Проект")),
    Course("C++","Системы / игры",Color(0xFF6D9BD4),"Производительные программы и управление памятью.", listOf("Синтаксис","Указатели и ссылки","Классы","STL","Память и проект")),
    Course("Go","Backend",Color(0xFF6BC9E8),"Сетевые сервисы и конкурентное программирование.", listOf("Основы Go","Структуры и интерфейсы","Goroutines","HTTP-сервисы","Проект")),
    Course("Rust","Системы",Color(0xFFC8794F),"Безопасная работа с памятью и системное программирование.", listOf("Основы Rust","Ownership и borrowing","Struct и enum","Ошибки","Cargo и проект")),
    Course("Swift","iOS / macOS",Color(0xFFEE8A55),"Swift и SwiftUI для приложений Apple.", listOf("Синтаксис Swift","Типы и optionals","Struct и class","SwiftUI","Данные и тесты")),
    Course("PHP","Веб-разработка",Color(0xFF8C9DD5),"Серверная логика веб-сайтов.", listOf("Основы PHP","Формы и запросы","ООП","Базы данных — основы","Проект")),
    Course("HTML","Веб-основа",Color(0xFFE88755),"Семантическая структура веб-страниц.", listOf("Структура документа","Теги и ссылки","Формы","Семантика","Доступность")),
    Course("CSS","Веб-основа",Color(0xFF6C9CEB),"Стили, адаптивная вёрстка и макеты.", listOf("Селекторы","Box model","Flexbox","Grid","Адаптивность")),
    Course("Создание сайта с нуля","Практический курс",Color(0xFF67BFA1),"От идеи и макета до публикации многостраничного сайта.", listOf("План и структура","HTML-разметка","CSS и адаптивность","JavaScript и формы","Навигация и тесты","Публикация через GitHub Pages")),
    Course("Git и GitHub","Инструменты",Color(0xFFE58B61),"История изменений и совместная разработка.", listOf("init, add, commit","Ветки и merge","Remote и push","README и .gitignore","Pull requests и Issues","GitHub Actions")),
    Course("Основы Linux","Системы",Color(0xFFD6B86C),"Терминал, процессы, права и администрирование.", listOf("Файловая система","Команды терминала","Права и пользователи","Процессы и пакеты","Bash и SSH")),
    Course("Разработка собственного ПО","Инженерия",Color(0xFF70B7A7),"Полный цикл создания и сопровождения программного продукта.", listOf("Идея и требования","Архитектура","Разработка","Тестирование","Релиз и поддержка")),
    Course("Разработка приложений для iOS","Мобильная разработка",Color(0xFF6C9DEB),"Путь от Swift до публикации приложения.", listOf("Swift и Xcode","SwiftUI","Навигация и состояние","Хранение данных","Тесты и App Store")),
    Course("Работа с нейросетями и промт-инжиниринг","AI — обучение",Color(0xFFB18BE8),"Понимание LLM и создание качественных запросов.", listOf("Как работают нейросети","Роли, контекст и ограничения","Промты для программирования","Промты для изображений","Оценка ответов","Многошаговые запросы и проект")),
    Course("Создание собственного ИИ-агента","AI — обучение",Color(0xFFB18BE8),"Архитектура агента, память, инструменты и безопасность.", listOf("Python для агента","Архитектура и цикл агента","Модели и подключение — концепции","Память и контекст","Инструменты и function calling","Планирование и ошибки","Безопасность и итоговый проект"))
)

data class Profession(val name: String, val path: String, val project: String)
private val professions = listOf(
    Profession("Frontend-разработчик","HTML, CSS, JavaScript, TypeScript, React, Git, тестирование","Адаптивный многостраничный веб-сервис"),
    Profession("Backend-разработчик","Python или Java или Go, API, базы данных, Linux, тесты","Сервис с авторизацией и API"),
    Profession("Full-stack-разработчик","Frontend, Backend, SQL, Git, деплой","Полноценное веб-приложение"),
    Profession("Android-разработчик","Kotlin, Jetpack Compose, архитектура, Room, тесты","Android-приложение с локальными данными"),
    Profession("iOS-разработчик","Swift, SwiftUI, Xcode, хранение данных, тесты","Приложение для iPhone"),
    Profession("Desktop-разработчик","C#/.NET или Kotlin/Java, UI, файлы, тесты","Настольное приложение"),
    Profession("Game Developer","C# и Unity или C++, математика, физика, Git","Игровой прототип"),
    Profession("AI / ML Engineer","Python, математика, ML, оценка моделей","ML-модель с воспроизводимым экспериментом"),
    Profession("Generative AI Engineer","Python, LLM, промт-инжиниринг, RAG, оценка","Прототип приложения на базе LLM"),
    Profession("AI Agent Developer","Python, агентные циклы, инструменты, память, безопасность","Агент с ограниченным набором инструментов"),
    Profession("Data Scientist","Python, SQL, статистика, ML, визуализация","Исследование датасета и модель"),
    Profession("Data Engineer","SQL, Python, ETL, хранилища, оркестрация","Пайплайн обработки данных"),
    Profession("Computer Vision Engineer","Python, OpenCV, нейросети, метрики","Классификатор изображений"),
    Profession("MLOps Engineer","Linux, Docker, CI/CD, мониторинг моделей","Пайплайн обучения и развёртывания"),
    Profession("DevOps / Cloud Engineer","Linux, сети, Docker, CI/CD, облака, IaC","Автоматизированный деплой сервиса"),
    Profession("Кибербезопасность / Pentester","Linux, сети, веб-безопасность, этика, отчёты","Учебный аудит лабораторного стенда"),
    Profession("QA Engineer","Тест-дизайн, баг-репорты, API, SQL","План тестирования и отчёт о дефектах"),
    Profession("QA Automation Engineer","Язык программирования, UI/API тесты, CI","Автотесты для учебного приложения"),
    Profession("Системный аналитик","Требования, UML, API, SQL, документация","Спецификация и диаграммы системы"),
    Profession("Бизнес-аналитик","Процессы, требования, BPMN, коммуникация","Модель процесса и требования"),
    Profession("Software Architect","Архитектурные стили, интеграции, качество","Архитектурное решение с ADR"),
    Profession("Tech Lead","Проектирование, code review, mentoring, delivery","План технического развития проекта"),
    Profession("IT Project Manager","Планирование, риски, Agile, коммуникация","План проекта и управление изменениями"),
    Profession("Linux / системный администратор","Linux, сети, Bash, SSH, мониторинг","Настройка и документирование сервера"),
    Profession("Network Engineer","TCP/IP, маршрутизация, DNS, безопасность","Схема и конфигурация учебной сети"),
    Profession("SRE","Linux, observability, SLO, автоматизация, инциденты","Сервис с мониторингом и SLO"),
    Profession("Python-разработчик","Python, алгоритмы, ООП, FastAPI, SQL, тестирование, Docker","Production API с авторизацией, очередями и мониторингом"),
    Profession("Java-разработчик","Java, JVM, Spring Boot, SQL, concurrency, тесты","Сервис интернет-магазина на Spring Boot"),
    Profession("Go-разработчик","Go, goroutines, channels, HTTP, PostgreSQL, observability","Высоконагруженный HTTP-сервис"),
    Profession("C++ / системный разработчик","C++, память, STL, многопоточность, CMake, профилирование","Системная утилита с тестами и измерением производительности"),
    Profession("Embedded-разработчик","C/C++, микроконтроллеры, RTOS, UART, SPI, I2C","Прошивка устройства с обработкой датчиков"),
    Profession("Ruby on Rails разработчик","Ruby, Rails, MVC, ActiveRecord, PostgreSQL, RSpec","Веб-приложение с REST API"),
    Profession("Unity-разработчик","C#, Unity, физика, анимация, UI, оптимизация","Игровой уровень с сохранением прогресса"),
    Profession("UX/UI-дизайнер","Исследования, Figma, прототипы, дизайн-системы, доступность","Интерактивный прототип цифрового продукта"),
    Profession("Product Manager","Исследования рынка, discovery, метрики, roadmap, эксперименты","Product strategy и план развития продукта"),
    Profession("Blockchain-разработчик","Solidity, EVM, смарт-контракты, тестирование, безопасность","Учебный смарт-контракт с тестами и аудитом")
)

@Composable
private fun CourseHome(onSelect: (Course) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text("Выбери направление и двигайся по шагам", color = Muted, fontSize = 14.sp); Spacer(Modifier.height(6.dp)) }
        items(courses) { course ->
            Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { onSelect(course) }) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).background(course.color.copy(alpha = .16f), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text(course.name.take(1), color = course.color, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
                    Spacer(Modifier.width(13.dp))
                    Column(Modifier.weight(1f)) { Text(course.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp); Text(course.category, color = Muted, fontSize = 12.sp) }
                    Icon(Icons.Default.ChevronRight, null, tint = Muted)
                }
            }
        }
    }
}

@Composable
private fun CourseDetail(course: Course, completed: Set<String>, onBack: () -> Unit, onHint: () -> Unit, hint: Boolean, onComplete: (String, Int) -> Unit) {
    val lessonTitles = remember(course.name) { academyLessonTitles(course.name).ifEmpty { course.modules } }
    var selectedIndex by remember(course.name) { mutableIntStateOf(0) }
    val safeIndex = selectedIndex.coerceIn(0, lessonTitles.lastIndex)
    val module = lessonTitles[safeIndex]
    val lesson = academyLesson(course.name, safeIndex)
    val id = course.name + ":" + module
    val done = id in completed
    val completedCount = lessonTitles.count { course.name + ":" + it in completed }
    val allLessonsDone = completedCount == lessonTitles.size
    val sectionNames = listOf("Знакомство с компьютером", "Файлы и инструменты", "Основы языка", "Типы данных и управление потоком", "Коллекции и функции", "ООП и организация кода", "Алгоритмы и тестирование", "Данные и сети", "Асинхронность и архитектура", "Продвинутые инструменты", "Проектирование приложений", "Итоговые проекты")
    val sectionNumber = if (safeIndex < 20) safeIndex / 10 + 1 else ((safeIndex - 20) / 10 + 3).coerceAtMost(12)
    val practiceUnlocked = completedCount >= 10 && safeIndex >= 10
    val quiz = academyQuiz(course.name, safeIndex)
    val speechText = listOf("Урок: $module", "Цель: ${lesson.goal}", "Объяснение: ${lesson.explanation}", "Пример: ${lesson.example}", "Типичные ошибки: ${lesson.commonMistakes}", "Итог: ${lesson.knowledgeCheck}").joinToString(". ")
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("‹ Назад к курсам", color = Accent, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.height(10.dp))
            Text(course.name, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text(course.summary, color = Muted)
            Spacer(Modifier.height(6.dp))
            Text("Полная академическая программа", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("${lessonTitles.size} последовательных уроков • около 20 минут каждый", color = Muted, fontSize = 12.sp)
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                lessonTitles.forEachIndexed { index, title ->
                    val completedNode = course.name + ":" + title in completed
                    val activeNode = selectedIndex == index
                    Surface(color = if (activeNode) Accent else Panel, shape = RoundedCornerShape(12.dp), modifier = Modifier.clickable { selectedIndex = index }) {
                        Row(Modifier.padding(horizontal = 11.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(if (completedNode) "✓ " else (index + 1).toString() + " ", color = if (activeNode) Bg else if (completedNode) Color(0xFF76D6A5) else Muted, fontSize = 12.sp)
                            Text(title, color = if (activeNode) Bg else Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
            LinearProgressIndicator(progress = { completedCount.toFloat() / lessonTitles.size }, modifier = Modifier.fillMaxWidth(), color = Accent, trackColor = Panel)
            Text("Пройдено: " + completedCount + " из " + lessonTitles.size + " уроков", color = Muted, fontSize = 12.sp)
        }
        item {
            Surface(color = Panel, shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(if (done) "✓" else "○", color = if (done) Color(0xFF76D6A5) else Accent)
                        Spacer(Modifier.width(10.dp))
                        Text(module, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                    }
                    Text("Урок ${safeIndex + 1} из ${lessonTitles.size} • ${lesson.durationMinutes} минут", color = Muted, fontSize = 12.sp)
                    Text("РАЗДЕЛ $sectionNumber ИЗ 12 • ${sectionNames[sectionNumber - 1]}", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Text("Часть 1. Зачем нужна эта тема", color = Accent, fontWeight = FontWeight.Bold)
                    Text("Цель урока", color = Accent, fontWeight = FontWeight.Bold)
                    Text(lesson.goal, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    Text("Часть 2. Разбираемся шаг за шагом", color = Accent, fontWeight = FontWeight.Bold)
                    Text(lesson.explanation, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    Text("Часть 3. Смотрим пример", color = Accent, fontWeight = FontWeight.Bold)
                    Surface(color = Bg, shape = RoundedCornerShape(10.dp)) { Text(lesson.example, Modifier.fillMaxWidth().padding(12.dp), color = Color(0xFFB8D7FF), fontFamily = FontFamily.Monospace, fontSize = 12.sp) }
                    Text("Часть 4. На что обратить внимание", color = Accent, fontWeight = FontWeight.Bold)
                    Text(lesson.commonMistakes, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    if (practiceUnlocked) {
                        Text("Часть 5. Практика", color = Accent, fontWeight = FontWeight.Bold)
                        Text(lesson.guidedPractice, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                        Text("Самостоятельное задание", color = Accent, fontWeight = FontWeight.Bold)
                        Text(lesson.independentPractice, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    } else {
                        Text("Практические задания откроются после прохождения первых 10 уроков.", color = Muted, fontSize = 13.sp)
                    }
                    Text("Типичные ошибки", color = Accent, fontWeight = FontWeight.Bold)
                    Text(lesson.commonMistakes, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    Text("Проверь себя", color = Accent, fontWeight = FontWeight.Bold)
                    Text(lesson.knowledgeCheck, color = Color(0xFFE1E0E8), fontSize = 14.sp)
                    OutlinedButton(onClick = onHint) { Text(if (hint) "Скрыть методику повторения" else "Как закрепить материал") }
                    if (hint) Text("1. Перескажи объяснение без подсказки. 2. Напиши пример самостоятельно. 3. Измени входные данные. 4. Найди граничный случай. 5. На следующий день повтори тему и объясни её другому человеку.", color = Color(0xFFD2D0E0), fontSize = 13.sp)
                    Text("Финальная проверка: выбери правильный ответ или ответы", color = Accent, fontWeight = FontWeight.Bold)
                    LessonSpeechButton(speechText)
                    LessonQuizCard(quiz, done) { onComplete(id, 15) }
                }
            }
        }
        item {
            if (allLessonsDone) {
                val projectId = "project:" + course.name
                val courseId = "course:" + course.name
                Surface(color = Panel, shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Итоговый мини-проект", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("Собери самостоятельный проект по темам курса. Добавь README с целью, инструкцией запуска и примерами использования. Проверь основные сценарии перед отметкой о завершении.", color = Color(0xFFE1E0E8), fontSize = 13.sp)
                        Button(onClick = { onComplete(projectId, 100) }, enabled = projectId !in completed, modifier = Modifier.fillMaxWidth()) { Text(if (projectId in completed) "Проект отмечен" else "Завершить мини-проект • +100") }
                        Button(onClick = { onComplete(courseId, 500) }, enabled = courseId !in completed, modifier = Modifier.fillMaxWidth()) { Text(if (courseId in completed) "Курс завершён • награда получена" else "Завершить курс • +500") }
                    }
                }
            }
            Text("Награды выдаются один раз. Прогресс и баланс Кодкоинов сохраняются локально на устройстве.", color = Muted, fontSize = 12.sp)
        }
    }
}


@Composable
private fun LessonQuizCard(quiz: AcademyQuiz, completed: Boolean, onCorrect: () -> Unit) {
    var selected by remember(quiz.question) { mutableStateOf(setOf<Int>()) }
    var feedback by remember(quiz.question) { mutableStateOf<String?>(null) }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(quiz.question, color = Color.White, fontWeight = FontWeight.SemiBold)
        quiz.options.forEachIndexed { index, option ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable {
                if (!completed && feedback == null) selected = if (index in selected) selected - index else selected + index
            }) {
                Checkbox(checked = index in selected, enabled = !completed && feedback == null, onCheckedChange = { checked ->
                    selected = if (checked) selected + index else selected - index
                })
                Text(option, color = Color(0xFFE1E0E8), fontSize = 13.sp)
            }
        }
        Button(onClick = {
            if (selected == quiz.correctIndexes) {
                feedback = "Верно! Урок пройден."
                onCorrect()
            } else {
                feedback = "Не совсем. Попробуй ещё раз."
                selected = emptySet()
            }
        }, enabled = selected.isNotEmpty() && !completed && feedback == null, modifier = Modifier.fillMaxWidth()) { Text(if (completed) "Ответ принят" else "Проверить ответ") }
        if (completed) Text("✓ Правильный ответ засчитан", color = Color(0xFF76D6A5))
        else if (feedback != null) {
            Text(feedback!!, color = if (feedback!!.startsWith("Верно")) Color(0xFF76D6A5) else Color(0xFFFFC078))
            if (!feedback!!.startsWith("Верно")) TextButton(onClick = { feedback = null }) { Text("Попробовать ещё раз") }
        }
    }
}

@Composable
private fun LessonSpeechButton(text: String) {
    val context = LocalContext.current
    var ready by remember { mutableStateOf(false) }
    var speaking by remember { mutableStateOf(false) }
    val engine = remember(context) { TextToSpeech(context) { status -> ready = status == TextToSpeech.SUCCESS } }
    DisposableEffect(engine) { onDispose { engine.stop(); engine.shutdown() } }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        Button(onClick = {
            engine.language = Locale("ru")
            text.chunked(3000).forEachIndexed { index, chunk ->
                engine.speak(chunk, if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD, null, "lesson_audio_$index")
            }
            speaking = true
        }, enabled = ready) { Text("🔊 Озвучить весь урок") }
        OutlinedButton(onClick = { engine.stop(); speaking = false }, enabled = ready && speaking) { Text("Стоп") }
    }
    Text("Системная озвучка Android (Google Speech Services, если установлены).", color = Muted, fontSize = 11.sp)
}

@Composable
private fun ProfessionHome(onSelect: (Profession) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text("Профессиональные маршруты", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold); Text("Навыки, проекты и подготовка к собеседованию", color = Muted) }
        items(professions) { p ->
            Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().clickable { onSelect(p) }) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text(p.name, color = Color.White, fontWeight = FontWeight.SemiBold); Text(p.path, color = Muted, fontSize = 12.sp, maxLines = 2) }; Icon(Icons.Default.ChevronRight, null, tint = Muted) }
            }
        }
    }
}

@Composable
private fun ProfessionDetail(p: Profession, onBack: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("‹ Назад", color = Accent, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.height(12.dp)); Text(p.name, color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Section("Технологии и навыки", academyProfessionTracks.firstOrNull { it.first == p.name }?.second ?: p.path)
            Section("Пошаговая траектория", professionRoadmap(p.name))
            Section("Проект в портфолио", p.project)
            Section("Вопросы для собеседования", professionInterview(p.name))
            Section("Подготовка к трудоустройству", "Вопросы для технического интервью • алгоритмы по уровню роли • разбор тестовых заданий • резюме и GitHub-портфолио • English for IT • code review и pull requests • командная работа и поиск вакансий")
            ProfessionalAcademy(p.name)
            Text("Маршрут можно проходить поэтапно. Он не гарантирует трудоустройство: требования зависят от компании и рынка.", color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun Section(title: String, body: String) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text(title, color = Accent, fontWeight = FontWeight.Bold); Spacer(Modifier.height(6.dp)); Text(body, color = Color(0xFFE1E0E8), fontSize = 14.sp) } }
}
