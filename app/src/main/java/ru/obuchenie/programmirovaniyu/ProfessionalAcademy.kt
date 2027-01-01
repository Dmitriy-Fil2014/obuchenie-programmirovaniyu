package ru.obuchenie.programmirovaniyu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class AcademyLesson(val title: String, val explanation: String, val example: String, val practice: String, val question: String, val answer: String)

private val academyLessons = listOf(
 AcademyLesson("Как устроена профессия", "Начни с задачи, которую решает специалист, и результата для пользователя или бизнеса. Инструменты вторичны: сначала выясни входные данные, ограничения, ответственность и критерии качества.", "Проблема → требования → решение → проверка", "Опиши реальную задачу этой роли: кто заказчик, что подаётся на вход и как выглядит успешный результат.", "Чем занимается специалист?", "Он решает задачи продукта в своей зоне ответственности и подтверждает результат измеримыми критериями качества."),
 AcademyLesson("Язык, типы и базовый синтаксис", "Язык задаёт синтаксис и правила выполнения кода. Переменные связывают имена со значениями, типы определяют допустимые операции, условия выбирают ветвь, циклы повторяют действия, функции выделяют логику.", "val price = 120\nval discount = 0.1\nval total = price * (1 - discount)", "Напиши фрагмент, который проверяет входные данные и вычисляет результат. Обработай пустой и неверный ввод.", "Зачем нужны типы данных?", "Тип ограничивает допустимые значения и операции, помогает находить ошибки и делает контракт кода понятнее."),
 AcademyLesson("Функции и декомпозиция", "Функция объединяет операцию под именем, принимает параметры и возвращает результат. Хорошая функция имеет ясную ответственность и предсказуемое поведение. Большую задачу делят на части с проверяемыми результатами.", "fun calculateTotal(items: List<Int>): Int = items.sum()", "Раздели задачу на три функции: проверка входа, вычисление и форматирование результата.", "Что такое чистая функция?", "Функция без наблюдаемых побочных эффектов, которая для одинаковых входов возвращает одинаковый результат."),
 AcademyLesson("Структуры данных и алгоритмы", "Массивы, списки, множества, словари, стеки и очереди решают разные задачи. Выбор структуры влияет на скорость поиска, вставки и удаления. Big O описывает рост затрат при увеличении входа.", "val unique = values.toSet()\nval byId = users.associateBy { it.id }", "Выбери структуру для поиска объекта по ID и объясни сложность операции в среднем случае.", "Что показывает O(n)?", "Время или память растёт линейно с размером входа; при удвоении входа затраты примерно удваиваются."),
 AcademyLesson("Архитектура и границы", "Архитектура распределяет ответственность между компонентами и задаёт направления зависимостей. Разделяй интерфейс, бизнес-правила и инфраструктуру. Низкая связанность позволяет менять одну часть независимо от остальных.", "UI → Application → Domain ← Data", "Нарисуй три слоя небольшого приложения и укажи, кто отвечает за бизнес-правила.", "Что такое разделение ответственности?", "Каждый компонент имеет чёткую роль, а изменения одной ответственности не требуют менять несвязанные части."),
 AcademyLesson("API и взаимодействие систем", "API — договор между компонентами. Контракт описывает адрес, метод, параметры, схему данных, статусы и ошибки. Учитывай таймауты, повторы запросов и несовместимые данные.", "GET /api/items/42\n200 OK\n{ \"id\": 42, \"name\": \"Book\" }", "Опиши контракт запроса: вход, успешный ответ и минимум два варианта ошибки.", "Зачем нужен контракт API?", "Он согласует формат взаимодействия и позволяет командам независимо реализовывать и тестировать части."),
 AcademyLesson("Ошибки и отладка", "Ошибки должны быть обнаружимы, понятны и безопасны. Разделяй ошибки пользователя, сбои инфраструктуры и дефекты программы. Логи содержат контекст операции, но не пароли, токены и лишние персональные данные.", "try { save(item) } catch (error) { logger.error(\"save_failed\", error) }", "Смоделируй сбой внешнего сервиса: что показать пользователю и что записать в лог?", "Что такое stack trace?", "Стек вызовов показывает цепочку функций, приведшую к месту ошибки, и помогает найти источник сбоя."),
 AcademyLesson("Тестирование качества", "Unit-тест проверяет небольшую единицу логики, интеграционный — взаимодействие компонентов, end-to-end — полный сценарий. Хороший тест независим, воспроизводим и проверяет граничные случаи.", "Arrange → Act → Assert", "Напиши сценарии для обычного входа, граничного значения и некорректных данных.", "Почему одного happy path недостаточно?", "Дефекты часто проявляются на границах, при ошибках, пустых данных и нестандартных последовательностях."),
 AcademyLesson("Безопасность и приватность", "Безопасность строится слоями: проверка входа, аутентификация, авторизация, минимальные привилегии, хранение секретов, обновление зависимостей и аудит. Недоверенные данные нужно проверять.", "validate input → authenticate → authorize → audit", "Найди три угрозы в функции загрузки файла и предложи меры защиты.", "Чем аутентификация отличается от авторизации?", "Аутентификация подтверждает личность, авторизация определяет, разрешено ли ей конкретное действие."),
 AcademyLesson("Производительность и надёжность", "Измеряй прежде, чем оптимизировать. Смотри на задержку, пропускную способность, память и частоту ошибок. Надёжная система имеет таймауты, контролируемые повторы, мониторинг и план восстановления.", "latency p95 + error rate + throughput", "Выбери три метрики ключевого сценария продукта и предложи порог тревоги.", "Что такое p95 latency?", "Значение задержки, ниже которого укладываются 95 процентов измеренных запросов."),
 AcademyLesson("Собеседование: как отвечать", "На интервью важно объяснять ход мысли. Уточни требования, назови предположения, предложи решение, сравни альтернативы, обсуди ошибки и тесты. Если не знаешь ответ, обозначь границы знания и путь проверки.", "Контекст → решение → компромисс → проверка", "Расскажи о своём проекте: проблема, решение, причина выбора и проверка результата.", "Как отвечать, если не знаешь точный ответ?", "Честно сказать, что известно, обозначить предположение и предложить способ проверить гипотезу.")
)

private val academyTracks = listOf("Frontend-разработка", "Backend-разработка", "Android-разработка", "iOS-разработка", "Тестирование и QA", "Данные и машинное обучение", "AI и нейросети", "DevOps и инфраструктура", "Аналитика и управление требованиями", "Инженерная база")

private fun academyTrack(name: String): String = when {
 name.contains("Frontend") -> academyTracks[0]
 name.contains("Backend") -> academyTracks[1]
 name.contains("Android") -> academyTracks[2]
 name.contains("iOS") -> academyTracks[3]
 name.contains("QA") -> academyTracks[4]
 name.contains("Data") || name.contains("Computer Vision") -> academyTracks[5]
 name.contains("AI") || name.contains("Generative") -> academyTracks[6]
 name.contains("DevOps") || name.contains("SRE") || name.contains("Linux") || name.contains("Network") || name.contains("MLOps") -> academyTracks[7]
 name.contains("аналитик") || name.contains("Project Manager") -> academyTracks[8]
 else -> academyTracks[9]
}

@Composable
internal fun ProfessionalAcademy(profession: String) {
 val track = remember(profession) { academyTrack(profession) }
 var expanded by remember(profession) { mutableIntStateOf(0) }
 Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
  Text("Полная программа: 100 подробных уроков", color = Color.White, fontSize = 18.sp)
  Text("Маршрут «" + track + "»: 10 уроков. В библиотеке 10 профессиональных направлений — всего 100 занятий. Каждый урок содержит объяснение, пример, практику и вопрос собеседования с образцом ответа.", color = Color(0xFFB8B9C8), fontSize = 13.sp)
  academyLessons.forEachIndexed { index, item ->
   Surface(color = Color(0xFF20222D), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
    Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
     Row(Modifier.fillMaxWidth().clickable { expanded = if (expanded == index) -1 else index }, horizontalArrangement = Arrangement.SpaceBetween) {
      Column(Modifier.weight(1f)) {
       Text("Урок " + (index + 1) + " из 10", color = Color(0xFF9B8CFF), fontSize = 11.sp)
       Text(item.title, color = Color.White, fontSize = 15.sp)
      }
      Text(if (expanded == index) "−" else "+", color = Color(0xFF9B8CFF), fontSize = 22.sp)
     }
     if (expanded == index) {
      Text("ОБЪЯСНЕНИЕ", color = Color(0xFF9B8CFF), fontSize = 11.sp)
      Text(item.explanation, color = Color(0xFFE1E0E8), fontSize = 13.sp)
      Text("ПРИМЕР", color = Color(0xFF9B8CFF), fontSize = 11.sp)
      Surface(color = Color(0xFF11141B), shape = RoundedCornerShape(9.dp)) {
       Text(item.example, Modifier.fillMaxWidth().padding(10.dp), color = Color(0xFFB9DDB8), fontFamily = FontFamily.Monospace, fontSize = 12.sp)
      }
      Text("ПРАКТИКА", color = Color(0xFF9B8CFF), fontSize = 11.sp)
      Text(item.practice, color = Color(0xFFE1E0E8), fontSize = 13.sp)
      Text("ВОПРОС НА СОБЕСЕДОВАНИИ", color = Color(0xFF9B8CFF), fontSize = 11.sp)
      Text(item.question, color = Color.White, fontSize = 13.sp)
      Text("Как отвечать", color = Color(0xFF76D6A5), fontSize = 12.sp)
      Text(item.answer, color = Color(0xFFE1E0E8), fontSize = 13.sp)
     }
    }
   }
  }
 }
}
