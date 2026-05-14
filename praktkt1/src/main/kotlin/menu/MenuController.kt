package menu

import repository.TaskRepository
import utils.TaskExporter
import data.Priority
import data.Task

class MenuController(private val repository: TaskRepository) {

    fun showMainMenu() {
        while (true) {
            println("\n" + "=".repeat(50))
            println("TASK MANAGER MENU")
            println("=".repeat(50))
            println("1 — Create Task")
            println("2 — Show All Tasks")
            println("3 — Search Tasks")
            println("4 — Edit Task")
            println("5 — Delete Task")
            println("6 — Sort Tasks")
            println("7 — Save to File")
            println("8 — Load from File")
            println("0 — Exit")
            println("=".repeat(50))
            print("Your choice: ")

            when (readlnOrNull()?.trim()) {
                "1" -> createTask()
                "2" -> showAllTasks()
                "3" -> searchTasks()
                "4" -> editTask()
                "5" -> deleteTask()
                "6" -> sortMenu()
                "7" -> saveToFileMenu()
                "8" -> loadFromFileMenu()
                "0" -> {
                    println("Goodbye!")
                    return
                }
                else -> println("Invalid option. Please try again.")
            }
        }
    }

    private fun createTask() {
        println("\n--- Create New Task ---")

        print("Title: ")
        val title = readlnOrNull()?.trim() ?: ""
        if (title.isEmpty()) {
            println("Title cannot be empty!")
            return
        }

        print("Description: ")
        val description = readlnOrNull()?.trim() ?: ""

        println("Priority options:")
        Priority.entries.forEach { println("  ${it.value} - ${it.name}") }
        print("Priority (1-5): ")
        val priorityValue = readlnOrNull()?.trim()?.toIntOrNull()
        val priority = Priority.fromInt(priorityValue ?: 3) ?: Priority.NORMAL

        val task = repository.addTask(title, description, priority)
        println("Task created successfully with ID: ${task.id}")
    }

    private fun showAllTasks() {
        val tasks = repository.getAllTasks()
        if (tasks.isEmpty()) {
            println("\n📭 No tasks found.")
            return
        }

        println("\n--- All Tasks ---")
        println(Task.getTableHeader())
        tasks.forEach { println(it.toFormattedString()) }
        println("-".repeat(60))
        println("Total: ${tasks.size} task(s)")

        if (tasks.any { !it.isDone }) {
            print("\nMark multiple tasks as done? (y/n): ")
            if (readlnOrNull()?.trim()?.lowercase() == "y") {
                markMultipleTasks()
            }
        }
    }

    private fun markMultipleTasks() {
        println("\nEnter task IDs separated by spaces (e.g., '1 2 3'):")
        print("IDs: ")
        val input = readlnOrNull()?.trim() ?: return
        val ids = input.split(" ").mapNotNull { it.toIntOrNull() }.toIntArray()

        if (ids.isNotEmpty()) {
            val count = repository.markMultipleAsDone(*ids)
            println("Marked $count task(s) as done!")
        } else {
            println("No valid IDs provided.")
        }
    }

    private fun searchTasks() {
        println("\n--- Search Tasks ---")
        println("Leave empty to skip criteria")

        print("Title contains: ")
        val title = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() }

        print("Priority (1-5): ")
        val priority = readlnOrNull()?.trim()?.toIntOrNull()
            ?.let { Priority.fromInt(it) }

        print("Done (yes/no): ")
        val isDone = when (readlnOrNull()?.trim()?.lowercase()) {
            "yes", "y", "true" -> true
            "no", "n", "false" -> false
            else -> null
        }

        val results = repository.searchTasks(title, priority, isDone)

        if (results.isEmpty()) {
            println("\nNo matching tasks found.")
        } else {
            println("\n--- Search Results (${results.size}) ---")
            println(Task.getTableHeader())
            results.forEach { println(it.toFormattedString()) }
        }
    }

    private fun editTask() {
        showAllTasks()
        print("\nEnter Task ID to edit: ")
        val id = readlnOrNull()?.trim()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val task = repository.getTaskById(id)
        if (task == null) {
            println("Task not found!")
            return
        }

        println("\n--- Editing Task #${task.id} ---")
        println("Current title: ${task.title}")
        print("New title (leave empty to keep): ")
        val newTitle = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() }

        println("Current description: ${task.description}")
        print("New description (leave empty to keep): ")
        val newDescription = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() }

        println("Current priority: ${task.priority.name} (${task.priority.value})")
        print("New priority (1-5, leave empty to keep): ")
        val priorityInput = readlnOrNull()?.trim()
        val newPriority = if (priorityInput.isNullOrEmpty()) null
        else Priority.fromInt(priorityInput.toIntOrNull() ?: -1)

        println("Current status: ${if (task.isDone) "Done" else "Not done"}")
        print("Mark as done? (yes/no/leave empty to keep): ")
        val doneInput = readlnOrNull()?.trim()?.lowercase()
        val newIsDone = when (doneInput) {
            "yes", "y", "true" -> true
            "no", "n", "false" -> false
            else -> null
        }

        if (repository.updateTask(task.id, newTitle, newDescription, newPriority, newIsDone)) {
            println("Task updated successfully!")
        } else {
            println("Update failed!")
        }
    }

    private fun deleteTask() {
        showAllTasks()
        print("\nEnter Task ID to delete: ")
        val id = readlnOrNull()?.trim()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val task = repository.getTaskById(id)
        if (task == null) {
            println("Task not found!")
            return
        }

        println("\nTask to delete: ${task.title}")
        print("Are you sure? (y/n): ")
        if (readlnOrNull()?.trim()?.lowercase() == "y") {
            if (repository.deleteTask(task.id)) {
                println("Task deleted successfully!")
            } else {
                println("Delete failed!")
            }
        } else {
            println("Deletion cancelled.")
        }
    }

    private fun sortMenu() {
        println("\n--- Sort Tasks ---")
        println("1 — By Date (ascending)")
        println("2 — By Date (descending)")
        println("3 — By Priority (ascending)")
        println("4 — By Priority (descending)")
        println("5 — By Title (ascending)")
        println("6 — By Title (descending)")
        print("Choice: ")

        val sorted = when (readlnOrNull()?.trim()) {
            "1" -> repository.sortByCreatedAt(true)
            "2" -> repository.sortByCreatedAt(false)
            "3" -> repository.sortByPriority(true)
            "4" -> repository.sortByPriority(false)
            "5" -> repository.sortByTitle(true)
            "6" -> repository.sortByTitle(false)
            else -> {
                println("Invalid option")
                return
            }
        }

        println("\n--- Sorted Tasks ---")
        println(Task.getTableHeader())
        sorted.forEach { println(it.toFormattedString()) }
    }

    private fun saveToFileMenu() {
        println("\n--- Save Tasks to File ---")
        println("1 — Save as JSON")
        println("2 — Save as CSV")
        print("Choice: ")

        val tasks = repository.getAllTasks()
        if (tasks.isEmpty()) {
            println("No tasks to save!")
            return
        }

        val success = when (readlnOrNull()?.trim()) {
            "1" -> {
                print("Filename (default: tasks.json): ")
                val filename = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() } ?: "tasks.json"
                TaskExporter.saveToJson(tasks, filename)
            }
            "2" -> {
                print("Filename (default: tasks.csv): ")
                val filename = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() } ?: "tasks.csv"
                TaskExporter.saveToCsv(tasks, filename)
            }
            else -> {
                println("Invalid option")
                return
            }
        }

        if (success) println("Tasks saved successfully!")
        else println("Failed to save tasks!")
    }

    private fun loadFromFileMenu() {
        println("\n--- Load Tasks from File ---")
        println("This will replace all current tasks!")
        println("1 — Load from JSON")
        println("2 — Load from CSV")
        print("Choice: ")

        val choice = readlnOrNull()?.trim()

        print("Are you sure? (y/n): ")
        if (readlnOrNull()?.trim()?.lowercase() != "y") {
            println("Loading cancelled.")
            return
        }

        val tasks = when (choice) {
            "1" -> {
                print("Filename (default: tasks.json): ")
                val filename = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() } ?: "tasks.json"
                TaskExporter.loadFromJson(filename)
            }
            "2" -> {
                print("Filename (default: tasks.csv): ")
                val filename = readlnOrNull()?.trim()?.takeIf { it.isNotEmpty() } ?: "tasks.csv"
                TaskExporter.loadFromCsv(filename)
            }
            else -> {
                println("Invalid option")
                return
            }
        }

        if (tasks != null && tasks.isNotEmpty()) {
            repository.loadTasks(tasks)
            println("Loaded ${tasks.size} tasks successfully!")
        } else if (tasks != null && tasks.isEmpty()) {
            println("File is empty, no tasks loaded.")
        } else {
            println("Failed to load tasks!")
        }
    }
}