package com.vinicius.service;

import com.vinicius.model.Task;
import com.vinicius.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    //Dependency Injection
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //List all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    //Create a new task
    public Task createTask(Task task) {
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    
public Task updateTask(Long id, Task updatedTask) {
    Task task = taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task não encontrada"));

    task.setTitle(updatedTask.getTitle());
    task.setDescription(updatedTask.getDescription());
    task.setStatus(updatedTask.getStatus());
    task.setUpdatedAt(LocalDateTime.now());

    return taskRepository.save(task);
}

    
}