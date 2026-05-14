package org.example.repository;

import org.example.model.Task;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    List<Task> findAll();
    Task save(Task task);
    boolean delete(Long id);
    boolean updateStatus(Long id, Task.Status status);
    Optional<Task> findById(Long id);
}