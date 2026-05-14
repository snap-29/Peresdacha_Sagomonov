package org.example.service;

import org.example.model.Task;
import org.example.repository.TaskRepository;
import org.example.config.AppProperties;
import org.example.service.exception.TaskNotFoundException;
import org.example.service.exception.TaskValidationException;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final AppProperties appProperties;
    private final ObjectProvider<TaskStatsService> statsServiceProvider;

    public TaskServiceImpl(TaskRepository taskRepository,
                           AppProperties appProperties,
                           ObjectProvider<TaskStatsService> statsServiceProvider) {
        this.taskRepository = taskRepository;
        this.appProperties = appProperties;
        this.statsServiceProvider = statsServiceProvider;
    }

    @PostConstruct
    public void init() {
        System.out.println("\n=== TaskService инициализирован ===");
    }

    @PreDestroy
    public void destroy() {
        long taskCount = taskRepository.findAll().size();
        System.out.println("\n=== Завершение работы. Задач в хранилище: " + taskCount + " ===");
    }

    @Override
    public Task createTask(String title, String description, Task.Priority priority) {
        if (title == null || title.trim().isEmpty()) {
            throw new TaskValidationException("Название задачи не может быть пустым!");
        }

        if (taskRepository.findAll().size() >= appProperties.getMaxTasks()) {
            throw new TaskValidationException("Достигнут лимит задач: " + appProperties.getMaxTasks());
        }

        if (priority == null) {
            priority = appProperties.getDefaultPriority();
            System.out.println("  Использован приоритет по умолчанию: " + priority);
        }

        Task task = new Task(title, description, priority);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public List<Task> getAllTasks(String status, String priority) {
        return taskRepository.findAll().stream()
                .filter(task -> {
                    if (status != null && !status.isEmpty()) {
                        try {
                            Task.Status statusEnum = Task.Status.valueOf(status.toUpperCase());
                            return task.getStatus() == statusEnum;
                        } catch (IllegalArgumentException e) {
                            throw new TaskValidationException("Неверный статус: " + status);
                        }
                    }
                    return true;
                })
                .filter(task -> {
                    if (priority != null && !priority.isEmpty()) {
                        try {
                            Task.Priority priorityEnum = Task.Priority.valueOf(priority.toUpperCase());
                            return task.getPriority() == priorityEnum;
                        } catch (IllegalArgumentException e) {
                            throw new TaskValidationException("Неверный приоритет: " + priority);
                        }
                    }
                    return true;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    @Override
    public Optional<Task> updateTask(Long id, Task updatedTask) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    if (updatedTask.getTitle() != null && !updatedTask.getTitle().trim().isEmpty()) {
                        existingTask.setTitle(updatedTask.getTitle());
                    }
                    if (updatedTask.getDescription() != null) {
                        existingTask.setDescription(updatedTask.getDescription());
                    }
                    if (updatedTask.getPriority() != null) {
                        existingTask.setPriority(updatedTask.getPriority());
                    }
                    return existingTask;
                });
    }

    @Override
    public Optional<Task> updateTaskStatusById(Long id, Task.Status status) {
        boolean updated = taskRepository.updateStatus(id, status);
        if (updated) {
            return taskRepository.findById(id);
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteTask(Long id) {
        return taskRepository.delete(id);
    }

    @Override
    public Map<String, Long> getTasksStats() {
        return taskRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        task -> task.getStatus().name(),
                        Collectors.counting()
                ));
    }

    @Override
    public List<Task> getTasksByStatus(Task.Status status) {
        return getAllTasks(status.name(), null);
    }

    @Override
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return getAllTasks(null, priority.name());
    }

    @Override
    public boolean updateTaskStatus(Long id, Task.Status status) {
        return updateTaskStatusById(id, status).isPresent();
    }

    @Override
    public void getStats() {
        TaskStatsService statsService = statsServiceProvider.getObject();
        statsService.printStats();
    }
}