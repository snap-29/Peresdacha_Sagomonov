package repository

import data.Priority
import data.Task
import java.time.LocalDateTime

class TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(title: String, description: String, priority: Priority): Task {
        val task = Task(nextId, title, description, priority, false)
        tasks.add(task)
        nextId++
        return task
    }

    fun getAllTasks(): List<Task> = tasks.toList()

    fun getTaskById(id: Int): Task? = tasks.find { it.id == id }

    fun updateTask(
        id: Int,
        newTitle: String?,
        newDescription: String?,
        newPriority: Priority?,
        newIsDone: Boolean?
    ): Boolean {
        val task = tasks.find { it.id == id } ?: return false

        val updatedTask = task.copy(
            title = newTitle ?: task.title,
            description = newDescription ?: task.description,
            priority = newPriority ?: task.priority,
            isDone = newIsDone ?: task.isDone
        )

        tasks[tasks.indexOf(task)] = updatedTask
        return true
    }

    fun deleteTask(id: Int): Boolean {
        val task = tasks.find { it.id == id } ?: return false
        return tasks.remove(task)
    }

    fun searchTasks(
        title: String? = null,
        priority: Priority? = null,
        isDone: Boolean? = null
    ): List<Task> {
        return tasks.filter { task ->
            (title == null || task.title.contains(title, ignoreCase = true)) &&
                    (priority == null || task.priority == priority) &&
                    (isDone == null || task.isDone == isDone)
        }
    }

    fun markMultipleAsDone(vararg ids: Int): Int {
        var count = 0
        ids.forEach { id ->
            val task = tasks.find { it.id == id }
            if (task != null && !task.isDone) {
                updateTask(id, null, null, null, true)
                count++
            }
        }
        return count
    }

    fun sortByCreatedAt(ascending: Boolean = true): List<Task> {
        return if (ascending) tasks.sortedBy { it.createdAt }
        else tasks.sortedByDescending { it.createdAt }
    }

    fun sortByPriority(ascending: Boolean = true): List<Task> {
        return if (ascending) tasks.sortedBy { it.priority.value }
        else tasks.sortedByDescending { it.priority.value }
    }

    fun sortByTitle(ascending: Boolean = true): List<Task> {
        return if (ascending) tasks.sortedBy { it.title.lowercase() }
        else tasks.sortedByDescending { it.title.lowercase() }
    }

    fun getNextId(): Int = nextId

    fun setNextId(id: Int) {
        nextId = id
    }

    fun clearAll() {
        tasks.clear()
        nextId = 1
    }

    fun loadTasks(taskList: List<Task>) {
        tasks.clear()
        tasks.addAll(taskList)
        nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
    }
}