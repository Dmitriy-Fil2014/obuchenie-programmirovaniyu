package ru.obuchenie.programmirovaniyu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val GamePanel = Color(0xFF1B1D26)
private val GameMuted = Color(0xFF9B9EAE)

@Composable
internal fun AchievementsScreen(completed: Set<String>, coins: Int, onBack: () -> Unit) {
    val lessons = completed.count { it.contains(":") && !it.startsWith("answer:") && !it.startsWith("project:") && !it.startsWith("course:") }
    val projects = completed.count { it.startsWith("project:") }
    val coursesDone = completed.count { it.startsWith("course:") }
    val items = listOf(
        Triple("Первый шаг", "Заверши первый урок", lessons >= 1),
        Triple("Практик", "Заверши пять уроков", lessons >= 5),
        Triple("Настойчивость", "Заверши двадцать уроков", lessons >= 20),
        Triple("Создатель", "Отметь первый мини-проект", projects >= 1),
        Triple("Выпускник", "Заверши первый курс", coursesDone >= 1),
        Triple("Коллекционер", "Накопи 500 Кодкоинов", coins >= 500)
    )
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("‹ Назад", color = Color(0xFF9B8CFF), modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.height(8.dp))
            Text("Достижения", color = Color.White, fontSize = 25.sp)
            Text("Уроки: $lessons • проекты: $projects • курсы: $coursesDone", color = GameMuted, fontSize = 13.sp)
        }
        items(items) { item ->
            Surface(color = GamePanel, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (item.third) "🏆" else "◇", color = if (item.third) Color(0xFFFFD66B) else GameMuted, fontSize = 22.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) { Text(item.first, color = Color.White); Text(item.second, color = GameMuted, fontSize = 12.sp) }
                    Text(if (item.third) "Получено" else "В процессе", color = if (item.third) Color(0xFF76D6A5) else GameMuted, fontSize = 11.sp)
                }
            }
        }
        item { Text("Достижения открываются за обучение и проекты. Повторные прохождения не увеличивают счётчик наград.", color = GameMuted, fontSize = 12.sp) }
    }
}

@Composable
internal fun CosmeticShopScreen(coins: Int, purchased: Set<String>, selected: String, onBack: () -> Unit, onBuy: (String, Int) -> Unit, onSelect: (String) -> Unit) {
    val themes = listOf("Фиолетовый" to 0, "Изумрудный" to 100, "Синий" to 100, "Розовый" to 150)
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("‹ Назад", color = Color(0xFF9B8CFF), modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.height(8.dp))
            Text("Магазин оформления", color = Color.White, fontSize = 24.sp)
            Text("Косметические темы меняют только оформление и не дают игровых преимуществ.", color = GameMuted, fontSize = 13.sp)
            Text("Баланс: ◆ $coins", color = Color(0xFFFFD66B))
        }
        items(themes) { theme ->
            val owned = theme.second == 0 || theme.first in purchased
            Surface(color = GamePanel, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { Text(theme.first, color = Color.White); Text(if (theme.first == selected) "Выбрано" else if (owned) "Куплено" else "Тема оформления", color = GameMuted, fontSize = 12.sp) }
                    if (theme.first == selected) Text("Активна", color = Color(0xFF76D6A5))
                    else if (owned) OutlinedButton(onClick = { onSelect(theme.first) }) { Text("Выбрать") }
                    else Button(onClick = { onBuy(theme.first, theme.second) }, enabled = coins >= theme.second) { Text("◆ ${theme.second}") }
                }
            }
        }
        item { Text("Баланс можно пополнять только обучением: заданиями, проектами и завершением курсов. Платных преимуществ нет.", color = GameMuted, fontSize = 12.sp) }
    }
}