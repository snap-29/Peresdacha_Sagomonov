package org.example.repository;

import org.example.model.Task;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
@Primary
@Profile("dev")
public class InMemoryTaskRepository implements TaskRepository {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    @Override
    public Task save(Task task) {
        tasks.add(task);
        return task;
    }

    @Override
    public boolean delete(Long id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }

    @Override
    public boolean updateStatus(Long id, Task.Status status) {
        Optional<Task> taskOpt = findById(id);
        if (taskOpt.isPresent()) {
            taskOpt.get().setStatus(status);
            return true;
        }
        return false;
    }

    @Override
    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }
}