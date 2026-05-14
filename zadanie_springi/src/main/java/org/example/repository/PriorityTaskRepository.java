package org.example.repository;

import org.example.model.Task;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@Profile("prod")
public class PriorityTaskRepository extends InMemoryTaskRepository {

    @Override
    public List<Task> findAll() {
        return super.findAll().stream()
                .sorted(Comparator.comparing((Task task) -> {
                    switch (task.getPriority()) {
                        case HIGH: return 0;
                        case MEDIUM: return 1;
                        case LOW: return 2;
                        default: return 3;
                    }
                }))
                .collect(Collectors.toList());
    }
}