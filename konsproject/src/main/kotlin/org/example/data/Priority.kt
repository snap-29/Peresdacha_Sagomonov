package org.example.data

enum class Priority(val value: Int, val displayName: String) {
    LOW(1, "Низкий"),
    MEDIUM(2, "Средний"),
    HIGH(3, "Высокий"),
    URGENT(4, "Срочный"),
    CRITICAL(5, "Критический");

    companion object {
        fun fromInt(value: Int): Priority? {
            return values().find { it.value == value }
        }

        fun getAllPriorities(): String {
            return values().joinToString(", ") { "${it.value} - ${it.displayName}" }
        }
    }
}