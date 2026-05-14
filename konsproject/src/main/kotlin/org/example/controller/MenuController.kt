package org.example.controller

import org.example.data.Priority
import org.example.repository.TaskRepository
import org.example.utils.Logger

class MenuController {
    private val repository = TaskRepository()

    fun start() {
        Logger.log("Добро пожаловать в Task Manager!")

        while (true) {
            showMenu()
            when (readLine()?.trim()) {
                "1" -> createTask()
                "2" -> showAllTasks()
                "0" -> {
                    Logger.log("До свидания!")
                    return
                }
                else -> println("Неверный выбор. Попробуйте снова.")
            }
        }
    }

    private fun showMenu() {
        println("\n" + "=".repeat(50))
        println("МЕНЮ УПРАВЛЕНИЯ ЗАДАЧАМИ")
        println("=".repeat(50))
        println("1 - Создать задачу")
        println("2 - Показать все задачи")
        println("0 - Выход")
        println("-".repeat(50))
        print("Ваш выбор: ")
    }

    private fun createTask() {
        println("\n--- СОЗДАНИЕ НОВОЙ ЗАДАЧИ ---")

        print("Название: ")
        val title = readLine()?.trim()
        if (title.isNullOrEmpty()) {
            println("Ошибка: Название не может быть пустым!")
            return
        }

        print("Описание: ")
        val description = readLine()?.trim() ?: ""

        println("Приоритет (${Priority.getAllPriorities()}): ")
        val priority = readPriority()
        if (priority == null) return

        val task = repository.addTask(title, description, priority)
        println("✓ Задача успешно создана с ID: ${task.id}")
    }

    private fun showAllTasks() {
        val tasks = repository.getAllTasks()
        if (tasks.isEmpty()) {
            println("\n--- Задач пока нет ---")
            return
        }

        println("\n" + "=".repeat(80))
        println(String.format("%-5s %-30s %-12s %-8s %-20s",
            "ID", "Название", "Приоритет", "Статус", "Дата создания"))
        println("-".repeat(80))

        tasks.forEach { task ->
            val status = if (task.isDone) "✓ Вып" else "✗ Нет"
            println(String.format("%-5d %-30s %-12s %-8s %-20s",
                task.id,
                task.title.take(30),
                task.priority.displayName,
                status,
                task.getFormattedDate()
            ))
        }
        println("=".repeat(80))
    }

    private fun readPriority(): Priority? {
        while (true) {
            val input = readLine()?.trim()
            val priorityValue = input?.toIntOrNull()
            val priority = priorityValue?.let { Priority.fromInt(it) }

            if (priority != null) {
                return priority
            }

            println("Ошибка: Введите число от 1 до 5 (${Priority.getAllPriorities()})")
            print("Приоритет: ")
        }
    }
}