package org.example.data

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: Priority,
    var isDone: Boolean,
    val createdAt: LocalDateTime
) {
    fun getFormattedDate(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        return createdAt.format(formatter)
    }

    fun getStatusIcon(): String = if (isDone) "✓" else "✗"
    fun getStatusText(): String = if (isDone) "Выполнено" else "Не выполнено"
}