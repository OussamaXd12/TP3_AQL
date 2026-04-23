package com.example.demo;


import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
public class TaskServiceIntegrationTest {

    // 🔵 تعريف MySQL Container تلقائياً
    @Container
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("testdb")
            .withUsername("root")
            .withPassword("password");

    // 🔵 ربط الـ Container بـ Spring Boot تلقائياً
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysql::getJdbcUrl);
        registry.add("spring.datasource.username", mysql::getUsername);
        registry.add("spring.datasource.password", mysql::getPassword);
    }

    @Autowired
    private TaskService taskService;


    @Test
    public void testCreateTask() {
        Task task = new Task("Tâche 1", "Description 1");
        taskService.saveTask(task);

        Optional<Task> retrieved = taskService.findTaskById(task.getId());
        assertTrue(retrieved.isPresent());
        assertEquals("Tâche 1", retrieved.get().getTitle());
    }


    @Test
    public void testGetTask() {
        Task task = new Task("Tâche 2", "Description 2");
        taskService.saveTask(task);

        Optional<Task> retrieved = taskService.findTaskById(task.getId());
        assertTrue(retrieved.isPresent());
        assertEquals("Tâche 2", retrieved.get().getTitle());
    }


    @Test
    public void testDeleteTask() {
        Task task = new Task("Tâche 3", "Description 3");
        taskService.saveTask(task);

        taskService.deleteTaskById(task.getId());

        Optional<Task> retrieved = taskService.findTaskById(task.getId());
        assertFalse(retrieved.isPresent());
    }


    @Test
    public void testFindAllTasks() {
        taskService.saveTask(new Task("Tâche 4", "Description 4"));
        taskService.saveTask(new Task("Tâche 5", "Description 5"));

        assertFalse(taskService.findAllTasks().isEmpty());
    }
}