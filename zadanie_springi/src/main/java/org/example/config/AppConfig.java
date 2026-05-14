package org.example.config;

import org.example.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String repositoryLogger(TaskRepository repository) {
        String message = "\n=== Получен бин репозитория: " + repository.getClass().getSimpleName() + " ===";
        System.out.println(message);
        return message;
    }

}