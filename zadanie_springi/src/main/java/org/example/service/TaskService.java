package org.example.service;

import org.example.model.Task;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TaskService {
    // Основные методы для REST API
    Task createTask(String title, String description, Task.Priority priority);
    List<Task> getAllTasks(String status, String priority);
    Optional<Task> findById(Long id);
    Optional<Task> updateTask(Long id, Task task);
    Optional<Task> updateTaskStatusById(Long id, Task.Status status); // Переименовано
    boolean deleteTask(Long id);
    Map<String, Long> getTasksStats();

    // Методы для обратной совместимости (если нужны)
    List<Task> getAllTasks();
    List<Task> getTasksByStatus(Task.Status status);
    List<Task> getTasksByPriority(Task.Priority priority);
    boolean updateTaskStatus(Long id, Task.Status status);
    void getStats();
}