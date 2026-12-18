package com.sherov.pz11.logic

data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

const val MAX_TITLE_LENGTH = 50

fun checkTitle(title: String): String? = when {
    title.isBlank() -> "Введите текст задачи"
    title.trim().length > MAX_TITLE_LENGTH -> "Не больше $MAX_TITLE_LENGTH символов"
    else -> null
}
