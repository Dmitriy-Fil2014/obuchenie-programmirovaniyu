package ru.obuchenie.programmirovaniyu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class PracticeMaterial(val explanation: String, val code: String, val question: String, val expected: String, val hint: String)

private fun practiceMaterial(course: String, module: String): PracticeMaterial = when {
    course == "Python" && module.startsWith("Переменные") -> PracticeMaterial("Переменная связывает имя со значением. int — целое число, float — дробное, str — строка, bool — логическое значение. Функция type() возвращает тип объекта.", "age = 14\nname = \"Mira\"\nprint(type(age))", "Какой встроенной функцией Python можно вывести тип переменной?", "type", "Посмотри на последнюю строку примера.")
    course == "Python" && module.startsWith("Условия") -> PracticeMaterial("if/elif/else выбирают ветвь. for перебирает последовательность, while повторяется, пока условие истинно. После условия ставится двоеточие, тело выделяется отступом.", "score = 8\nif score >= 5:\n    print(\"Сдано\")", "Какое ключевое слово начинает условную конструкцию?", "if", "Это короткое английское слово в начале примера.")
    course == "Python" && module.startsWith("Функции") -> PracticeMaterial("Функция объявляется через def. Параметры принимают данные, return возвращает результат. Модули позволяют разделять программу на файлы.", "def double(x):\n    return x * 2", "Какое ключевое слово объявляет функцию в Python?", "def", "Посмотри на первую строку примера.")
    course == "Kotlin" && module.startsWith("Основы") -> PracticeMaterial("val создаёт неизменяемую переменную, var — изменяемую. Тип часто выводится автоматически. println выводит значение.", "val name = \"Аня\"\nvar points = 10\nprintln(name)", "Какое ключевое слово используют для неизменяемой переменной?", "val", "В примере оно стоит перед name.")
    course == "Kotlin" && module.startsWith("Null") -> PracticeMaterial("Тип String? допускает null. Оператор ?. безопасно обращается к свойству, ?: задаёт значение по умолчанию. Оператор !! может привести к аварии.", "val name: String? = null\nval size = name?.length ?: 0", "Какой оператор задаёт значение по умолчанию при null?", "?:", "Это два символа: вопросительный знак и двоеточие.")
    course == "JavaScript" -> PracticeMaterial("const объявляет привязку, которую нельзя переназначить, let — изменяемую. Массивы хранят последовательности, объекты — свойства, функции описывают действия.", "const title = \"Привет\";\nconsole.log(title);", "Какое ключевое слово используют для переменной без переназначения?", "const", "В примере это первое слово.")
    course == "TypeScript" -> PracticeMaterial("TypeScript добавляет статическую проверку типов к JavaScript. Аннотация описывает ожидаемый тип, интерфейс — форму объекта, union — несколько допустимых вариантов.", "let userName: string = \"Alex\"\nlet count: number = 3", "Как называется тип текстового значения в TypeScript?", "string", "Он указан после двоеточия у userName.")
    course == "Java" -> PracticeMaterial("Java — статически типизированный объектно-ориентированный язык. Класс описывает состояние и поведение, объект создаётся на основе класса. Метод main является точкой входа обычного приложения.", "class Main {\n  public static void main(String[] args) {\n    System.out.println(\"Hi\");\n  }\n}", "Какое ключевое слово объявляет класс в Java?", "class", "Оно стоит в первой строке примера.")
    course == "C#" -> PracticeMaterial("C# — язык платформы .NET. Классы описывают объекты, интерфейсы задают контракт, async/await помогают писать асинхронный код без блокировки потока.", "public async Task<string> LoadAsync() {\n  return await ReadAsync();\n}", "Какое ключевое слово помечает асинхронный метод C#?", "async", "Посмотри на первое слово объявления метода.")
    course == "C++" -> PracticeMaterial("C++ даёт низкоуровневый контроль и абстракции. std::vector — динамический массив, ссылки дают псевдоним объекту, RAII связывает ресурс со временем жизни объекта.", "#include <vector>\nstd::vector<int> values{1, 2, 3};", "Какой контейнер стандартной библиотеки показан в примере?", "std::vector", "Это имя типа после std::.")
    course == "Go" -> PracticeMaterial("Go использует короткий синтаксис и встроенную конкурентность. Goroutine запускается ключевым словом go, каналы помогают безопасно передавать данные между горутинами.", "go processTask()\nfmt.Println(\"ready\")", "Какое ключевое слово запускает функцию в отдельной goroutine?", "go", "Оно стоит перед вызовом функции.")
    course == "Rust" -> PracticeMaterial("Rust проверяет владение данными во время компиляции. У значения есть владелец, borrowing позволяет временно использовать ссылку, а правила владения помогают предотвращать ошибки памяти.", "let title = String::from(\"Rust\");\nlet view = &title;", "Как называется концепция, определяющая владельца значения и время его жизни?", "ownership", "Английское слово означает владение.")
    course == "Swift" -> PracticeMaterial("Swift поддерживает value types и reference types. struct обычно используют для значений, class — для ссылочных объектов. Optional явно показывает возможность отсутствия значения.", "struct Profile {\n  let name: String\n}", "Какое ключевое слово объявляет структуру в Swift?", "struct", "Оно стоит в начале примера.")
    course == "PHP" -> PracticeMaterial("PHP часто используется на сервере. Переменные начинаются с $, echo выводит данные, а пользовательский ввод нужно проверять и безопасно экранировать.", "<?php\n\$name = \"Mira\";\necho \$name;", "Какое ключевое слово выводит значение в PHP?", "echo", "Оно стоит перед переменной в последней строке.")
    course == "Создание сайта с нуля" -> PracticeMaterial("Практический сайт начинается с карты страниц и сценариев пользователя. Затем создаются семантическая разметка, стили, адаптивное расположение, интерактивные формы и проверка ссылок.", "/* мобильная ширина */\n@media (max-width: 600px) {\n  .menu { display: block; }\n}", "Как называется подход, при котором сайт подстраивается под ширину экрана?", "responsive", "Термин на английском начинается на respons-.")
    course == "Разработка собственного ПО" -> PracticeMaterial("Разработка продукта начинается с проблемы пользователя и требований. Затем фиксируются сценарии, ограничения, архитектура, критерии приёмки, план тестирования и стратегия выпуска.", "Требование: пользователь может сохранить заметку.\nКритерий: заметка доступна после перезапуска.", "Как называется документированное описание того, что должна делать система?", "требование", "Это формулировка ожидаемого поведения системы.")
    course == "Разработка приложений для iOS" -> PracticeMaterial("iOS-приложения часто создают на Swift и SwiftUI. View описывает интерфейс, State хранит локальное состояние, навигация связывает экраны, а тесты проверяют поведение.", "struct HomeView: View {\n  var body: some View {\n    Text(\"Hello\")\n  }\n}", "Как называется декларативный UI-фреймворк Apple, используемый в примере курса?", "swiftui", "Название объединяет Swift и UI.")
    course == "HTML" -> PracticeMaterial("HTML описывает структуру и смысл содержимого. Используй заголовки по порядку, ссылки для переходов, кнопки для действий и label для подписей полей.", "<main>\n  <h1>Моё портфолио</h1>\n  <p>Привет!</p>\n</main>", "Какой тег обозначает основное содержимое страницы?", "main", "Ответ — имя семантического тега без скобок.")
    course == "CSS" -> PracticeMaterial("CSS-правило состоит из селектора и деклараций. Box model включает content, padding, border и margin. Flexbox помогает размещать элементы в одном измерении.", ".card {\n  display: flex;\n  gap: 12px;\n}", "Какое значение display включает Flexbox?", "flex", "Посмотри на значение свойства display.")
    course == "Git и GitHub" && module.startsWith("init") -> PracticeMaterial("git init создаёт репозиторий, git add помещает файлы в staging area, git commit сохраняет подготовленный снимок в историю.", "git init\ngit add .\ngit commit -m \"Первый коммит\"", "Какая команда сохраняет подготовленные изменения в истории?", "git commit", "Это команда из третьей строки.")
    course == "Git и GitHub" && module.startsWith("Ветки") -> PracticeMaterial("Ветка — отдельная линия разработки. Создай её для задачи, сделай коммиты и объедини результат после проверки. Конфликты нужно разрешать вручную.", "git switch -c feature/profile\ngit switch main\ngit merge feature/profile", "Как называется команда объединения ветки?", "git merge", "Посмотри на последнюю команду примера.")
    course == "Основы Linux" -> PracticeMaterial("pwd показывает текущий каталог, ls — содержимое, cd меняет каталог, mkdir создаёт папку. Абсолютный путь начинается с /, домашний каталог обозначается ~.", "pwd\nmkdir practice\ncd practice", "Какой командой создать каталог?", "mkdir", "Вспомни вторую строку примера.")
    course.contains("нейросет") -> PracticeMaterial("Хороший промт задаёт цель, контекст, ограничения, формат и критерии проверки. Языковая модель генерирует текст по контексту, поэтому её ответ нужно проверять.", "Роль: наставник по Python\nЗадача: объяснить циклы\nФормат: 3 пункта и пример\nОграничение: без готового решения", "Как называется часть промта, задающая структуру ответа?", "формат", "Подсказка есть в строке, начинающейся с «Формат».")
    course.contains("ИИ-агента") -> PracticeMaterial("Учебная архитектура агента включает цель, состояние, план, выбор инструмента, наблюдение результата и решение о следующем шаге. Инструменты должны иметь минимальные права.", "Цель → план → инструмент → результат → проверка", "Как называется этап получения результата после вызова инструмента?", "наблюдение", "Это этап после инструмента и перед следующим решением.")
    else -> PracticeMaterial("Изучи назначение темы, основные понятия и ограничения. Начни с минимального примера, проследи входные данные и результат. Затем измени один элемент и проверь поведение.", "// Минимальный учебный пример\n// 1. Подготовь входные данные\n// 2. Выполни действие\n// 3. Проверь результат", "Что следует сделать после изменения примера, чтобы убедиться в корректности?", "проверить", "Подумай о проверке результата после изменения кода.")
}

internal fun isAnswerCorrect(input: String, expected: String): Boolean = input.trim().equals(expected, ignoreCase = true)

internal fun lessonReward(course: String): Int = if (course == "Rust" || course == "C++") 30 else 15

@Composable
internal fun PracticeCard(course: String, module: String, id: String, done: Boolean, answerRewardDone: Boolean, onComplete: (String, Int) -> Unit) {
    val material = remember(course, module) { practiceMaterial(course, module) }
    var answer by remember(course, module) { mutableStateOf("") }
    var answeredCorrectly by remember(course, module, answerRewardDone) { mutableStateOf(answerRewardDone) }
    var feedback by remember(course, module) { mutableStateOf<String?>(null) }
    val taskReward = lessonReward(course)
    Surface(color = Color(0xFF252633), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Практическое задание", color = Color.White, fontSize = 18.sp)
            Text(material.explanation, color = Color(0xFFE1E0E8), fontSize = 13.sp)
            Surface(color = Color(0xFF11141B), shape = RoundedCornerShape(10.dp)) {
                Text(material.code, Modifier.fillMaxWidth().padding(11.dp), color = Color(0xFFB9DDB8), fontFamily = FontFamily.Monospace, fontSize = 12.sp)
            }
            Text(material.question, color = Color.White)
            OutlinedTextField(value = answer, onValueChange = { answer = it; answeredCorrectly = false; feedback = null }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text("Твой ответ") }, keyboardOptions = KeyboardOptions.Default)
            OutlinedButton(onClick = { feedback = material.hint }, modifier = Modifier.fillMaxWidth()) { Text("Подсказка") }
            Button(onClick = {
                if (isAnswerCorrect(answer, material.expected)) {
                    answeredCorrectly = true
                    if (!answerRewardDone) {
                        onComplete("answer:" + id, 5)
                        feedback = "Ответ верный! +5 Кодкоинов. Теперь заверши задание."
                    } else feedback = "Ответ верный. Бонус за правильный ответ уже получен."
                } else {
                    answeredCorrectly = false
                    feedback = "Пока неверно. Перечитай материал и попробуй ещё раз."
                }
            }, modifier = Modifier.fillMaxWidth()) { Text("Проверить ответ • +5") }
            Button(onClick = {
                if (answeredCorrectly && !done) {
                    onComplete(id, taskReward)
                    feedback = "Задание выполнено! +" + taskReward + " Кодкоинов."
                }
            }, enabled = answeredCorrectly && !done, modifier = Modifier.fillMaxWidth()) {
                Text(if (done) "Задание выполнено" else "Завершить задание • +" + taskReward)
            }
            feedback?.let { Text(it, color = if (it.startsWith("Ответ верный") || it.startsWith("Задание выполнено")) Color(0xFF76D6A5) else Color(0xFFFFD66B), fontSize = 13.sp) }
            if (done) Text("Награда за задание уже получена и не начисляется повторно.", color = Color(0xFF76D6A5), fontSize = 12.sp)
        }
    }
}
