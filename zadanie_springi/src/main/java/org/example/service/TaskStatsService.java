package org.example.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
@Scope("prototype")
public class TaskStatsService {

    private final String instanceId;

    public TaskStatsService() {
        this.instanceId = UUID.randomUUID().toString();
        System.out.println("  >>> Создан новый TaskStatsService с UUID: " + instanceId);
    }

    public void printStats() {
        System.out.println("  Stats instance ID: " + instanceId);
    }

    public String getInstanceId() {
        return instanceId;
    }
}