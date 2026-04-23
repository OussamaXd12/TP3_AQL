package pl.rengreen.taskmanager.service;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import pl.rengreen.taskmanager.model.Task;
import pl.rengreen.taskmanager.model.User;
import pl.rengreen.taskmanager.repository.TaskRepository;
import pl.rengreen.taskmanager.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TaskServiceIntegrationTest {


    @Container
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("taskmanager")
            .withUsername("root")
            .withPassword("password");


    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysql::getJdbcUrl);
        registry.add("spring.datasource.username", mysql::getUsername);
        registry.add("spring.datasource.password", mysql::getPassword);
    }

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    private static User testUser;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();
        if (userRepository.findByEmail("test@test.com") == null) {
            testUser = new User();
            testUser.setName("Test User");
            testUser.setEmail("test@test.com");
            testUser.setPassword("password");
            userRepository.save(testUser);
        } else {
            testUser = userRepository.findByEmail("test@test.com");
        }
    }


    @Test
    @Order(1)
    void testCreateTask() {
        Task task = new Task();
        task.setName("Task 1");
        task.setDescription("Description 1");
        task.setDeadline(LocalDate.now().plusDays(7));
        task.setOwner(testUser);

        taskService.createTask(task);

        List<Task> tasks = taskRepository.findAll();
        assertFalse(tasks.isEmpty());
        assertEquals("Task 1", tasks.get(0).getName());
    }


    @Test
    @Order(2)
    void testGetTasksByOwner() {
        Task task = new Task();
        task.setName("Task 2");
        task.setDescription("Description 2");
        task.setDeadline(LocalDate.now().plusDays(5));
        task.setOwner(testUser);
        taskService.createTask(task);

        List<Task> tasks = taskService.getTasksOfOwner(testUser.getEmail());
        assertFalse(tasks.isEmpty());
    }


    @Test
    @Order(3)
    void testDeleteTask() {
        Task task = new Task();
        task.setName("Task 3");
        task.setDescription("Description 3");
        task.setDeadline(LocalDate.now().plusDays(3));
        task.setOwner(testUser);
        taskService.createTask(task);

        Long taskId = taskRepository.findAll().get(0).getId();
        taskService.deleteTask(taskId);

        assertTrue(taskRepository.findAll().isEmpty());
    }


    @Test
    @Order(4)
    void testUpdateTask() {
        Task task = new Task();
        task.setName("Task 4");
        task.setDescription("Old Description");
        task.setDeadline(LocalDate.now().plusDays(2));
        task.setOwner(testUser);
        taskService.createTask(task);

        Long taskId = taskRepository.findAll().get(0).getId();
        Task updatedTask = new Task();
        updatedTask.setName("Task 4 Updated");
        updatedTask.setDescription("New Description");
        updatedTask.setDeadline(LocalDate.now().plusDays(10));

        taskService.updateTask(taskId, updatedTask);

        Task result = taskRepository.findById(taskId).orElse(null);
        assertNotNull(result);
        assertEquals("Task 4 Updated", result.getName());
    }
}