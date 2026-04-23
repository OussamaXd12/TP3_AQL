package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // حفظ task جديد
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // البحث عن task بالـ ID
    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // جلب كل الـ tasks
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    // حذف task بالـ ID
    public void deleteTaskById(Long id) {
        taskRepository.deleteById(id);
    }
}