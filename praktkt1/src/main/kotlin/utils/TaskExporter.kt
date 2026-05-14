package utils

import data.Task
import data.Priority
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object TaskExporter {
    private val jsonFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

    fun saveToJson(tasks: List<Task>, filename: String = "tasks.json"): Boolean {
        return try {
            val jsonArray = tasks.joinToString(",\n") { task ->
                """
                {
                    "id": ${task.id},
                    "title": "${escapeJson(task.title)}",
                    "description": "${escapeJson(task.description)}",
                    "priority": ${task.priority.value},
                    "isDone": ${task.isDone},
                    "createdAt": "${task.createdAt.format(jsonFormatter)}"
                }
                """.trimIndent()
            }

            val jsonContent = "[\n$jsonArray\n]"
            File(filename).writeText(jsonContent)
            true
        } catch (e: Exception) {
            logError("Error saving to JSON: ${e.message}")
            false
        }
    }

    fun loadFromJson(filename: String = "tasks.json"): List<Task>? {
        return try {
            val file = File(filename)
            if (!file.exists()) return null

            val content = file.readText()
            // Простой парсинг JSON для демонстрации
            val tasks = mutableListOf<Task>()
            val taskBlocks = content.split("\\{[^}]+\\}".toRegex()).drop(1)

            val lines = content.lines()
            var currentTask = mutableMapOf<String, String>()

            for (line in lines) {
                when {
                    line.contains("\"id\"") -> {
                        if (currentTask.isNotEmpty()) {
                            parseAndAddTask(currentTask, tasks)
                            currentTask = mutableMapOf()
                        }
                        val id = extractValue(line, "id")
                        currentTask["id"] = id
                    }
                    line.contains("\"title\"") -> {
                        currentTask["title"] = extractValue(line, "title")
                    }
                    line.contains("\"description\"") -> {
                        currentTask["description"] = extractValue(line, "description")
                    }
                    line.contains("\"priority\"") -> {
                        currentTask["priority"] = extractValue(line, "priority")
                    }
                    line.contains("\"isDone\"") -> {
                        currentTask["isDone"] = extractValue(line, "isDone")
                    }
                    line.contains("\"createdAt\"") -> {
                        currentTask["createdAt"] = extractValue(line, "createdAt")
                    }
                }
            }
            if (currentTask.isNotEmpty()) {
                parseAndAddTask(currentTask, tasks)
            }

            tasks.ifEmpty { null }
        } catch (e: Exception) {
            logError("Error loading from JSON: ${e.message}")
            null
        }
    }

    private fun parseAndAddTask(taskMap: MutableMap<String, String>, tasks: MutableList<Task>) {
        try {
            val id = taskMap["id"]?.toIntOrNull() ?: return
            val title = taskMap["title"] ?: ""
            val description = taskMap["description"] ?: ""
            val priority = Priority.fromInt(taskMap["priority"]?.toIntOrNull() ?: 3) ?: Priority.NORMAL
            val isDone = taskMap["isDone"]?.toBooleanStrictOrNull() ?: false
            val createdAt = taskMap["createdAt"]?.let {
                try {
                    LocalDateTime.parse(it, jsonFormatter)
                } catch (e: Exception) {
                    LocalDateTime.now()
                }
            } ?: LocalDateTime.now()

            tasks.add(Task(id, title, description, priority, isDone, createdAt))
        } catch (e: Exception) {
            logError("Error parsing task: ${e.message}")
        }
    }

    fun saveToCsv(tasks: List<Task>, filename: String = "tasks.csv"): Boolean {
        return try {
            val content = buildString {
                appendLine("ID,Title,Description,Priority,IsDone,CreatedAt")
                tasks.forEach { task ->
                    appendLine("${task.id},\"${task.title}\",\"${task.description}\",${task.priority.value},${task.isDone},${task.createdAt}")
                }
            }
            File(filename).writeText(content)
            true
        } catch (e: Exception) {
            logError("Error saving to CSV: ${e.message}")
            false
        }
    }

    fun loadFromCsv(filename: String = "tasks.csv"): List<Task>? {
        return try {
            val file = File(filename)
            if (!file.exists()) return null

            file.readLines().drop(1).mapNotNull { line ->
                val parts = parseCsvLine(line)
                if (parts.size >= 6) {
                    try {
                        Task(
                            id = parts[0].toInt(),
                            title = parts[1].removeSurrounding("\""),
                            description = parts[2].removeSurrounding("\""),
                            priority = Priority.fromInt(parts[3].toInt()) ?: Priority.NORMAL,
                            isDone = parts[4].toBoolean(),
                            createdAt = LocalDateTime.parse(parts[5])
                        )
                    } catch (e: Exception) {
                        logError("Error parsing CSV line: ${e.message}")
                        null
                    }
                } else null
            }
        } catch (e: Exception) {
            logError("Error loading from CSV: ${e.message}")
            null
        }
    }

    private fun escapeJson(str: String): String {
        return str.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
    }

    private fun extractValue(line: String, key: String): String {
        val pattern = "\"$key\"\\s*:\\s*\"?([^\",\\n}]+)\"?"
        val regex = Regex(pattern)
        return regex.find(line)?.groupValues?.get(1)?.trim()?.removeSurrounding("\"") ?: ""
    }

    private fun parseCsvLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val regex = Regex("\"([^\"]*)\"|([^,]+)")
        regex.findAll(line).forEach { match ->
            val value = match.groupValues[1].ifEmpty { match.groupValues[2] }
            result.add(value.trim())
        }
        return result
    }

    private fun logError(message: String) {
        try {
            File("error.log").appendText("${LocalDateTime.now()} - $message\n")
        } catch (e: Exception) {
            println("Failed to write to error log: ${e.message}")
        }
    }
}