package data

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

enum class Priority(val value: Int) {
    LOW(1),
    MEDIUM(2),
    NORMAL(3),
    HIGH(4),
    CRITICAL(5);

    companion object {
        fun fromInt(value: Int): Priority? {
            return entries.find { it.value == value }
        }
    }
}

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: Priority,
    var isDone: Boolean,
    val createdAt: LocalDateTime = LocalDateTime.now()
) {
    fun toFormattedString(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        return buildString {
            append(id.toString().padEnd(4))
            append(" | ")
            append(title.take(20).padEnd(20))
            append(" | ")
            append(priority.name.padEnd(9))
            append(" | ")
            append(if (isDone) "Yes  " else "No   ")
            append(" | ")
            append(createdAt.format(formatter))
        }
    }

    companion object {
        fun getTableHeader(): String {
            return buildString {
                append("ID  ".padEnd(4))
                append(" | ")
                append("Title".padEnd(20))
                append(" | ")
                append("Priority".padEnd(9))
                append(" | ")
                append("Done".padEnd(5))
                append(" | ")
                append("CreatedAt")
                append("\n")
                append("-".repeat(60))
            }
        }
    }
}