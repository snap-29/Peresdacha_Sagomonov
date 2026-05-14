package org.example.runner;

import org.example.model.Task;
import org.example.service.TaskService;
import org.example.config.AppProperties;
import org.example.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
// import org.springframework.stereotype.Component; // Закомментировать

// @Component // Закомментировать эту строку
public class AppRunner implements CommandLineRunner {

    private final TaskService taskService;
    private final AppProperties appProperties;
    private final ApplicationContext applicationContext;

    public AppRunner(TaskService taskService, AppProperties appProperties,
                     ApplicationContext applicationContext) {
        this.taskService = taskService;
        this.appProperties = appProperties;
        this.applicationContext = applicationContext;
    }

    @Override
    public void run(String... args) throws Exception {
        // Весь код остается, но не будет выполняться, так как класс не бин
    }
}