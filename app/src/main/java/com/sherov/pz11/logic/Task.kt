package com.sherov.pz11.logic

/** Задача: номер, название и отметка о выполнении. */
data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

/** Самое длинное название задачи. */
const val MAX_TITLE_LENGTH = 50

/** Проверяет название. Возвращает текст ошибки или null, если задачу можно добавить. */
fun checkTitle(title: String): String? = when {
    title.isBlank() -> "Введите текст задачи"
    title.trim().length > MAX_TITLE_LENGTH -> "Не больше $MAX_TITLE_LENGTH символов"
    else -> null
}
