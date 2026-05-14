package org.example.repository

import org.example.data.Priority
import org.example.data.Task
import org.example.utils.Logger
import java.time.LocalDateTime

class TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(title: String, description: String, priority: Priority): Task {
        val task = Task(
            id = nextId,
            title = title,
            description = description,
            priority = priority,
            isDone = false,
            createdAt = LocalDateTime.now()
        )
        tasks.add(task)
        nextId++
        return task
    }

    fun getAllTasks(): List<Task> = tasks.toList()

    fun findTaskById(id: Int): Task? = tasks.find { it.id == id }

    fun searchTasks(title: String?, priority: Priority?, isDone: Boolean?): List<Task> {
        return tasks.filter { task ->
            (title == null || task.title.contains(title, ignoreCase = true)) &&
                    (priority == null || task.priority == priority) &&
                    (isDone == null || task.isDone == isDone)
        }
    }

    fun updateTask(
        id: Int,
        newTitle: String?,
        newDescription: String?,
        newPriority: Priority?,
        newIsDone: Boolean?
    ): Boolean {
        val task = findTaskById(id) ?: return false

        val updatedTask = task.copy(
            title = newTitle ?: task.title,
            description = newDescription ?: task.description,
            priority = newPriority ?: task.priority,
            isDone = newIsDone ?: task.isDone
        )

        val index = tasks.indexOf(task)
        tasks[index] = updatedTask
        return true
    }

    fun deleteTask(id: Int): Boolean {
        val task = findTaskById(id) ?: return false
        return tasks.remove(task)
    }

    fun getTasksCount(): Int = tasks.size
}