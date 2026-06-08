package com.vinicius.controller;

import com.vinicius.model.Task;
import com.vinicius.service.TaskService;
import com.vinicius.dto.TaskRequestDTO;
import com.vinicius.dto.TaskResponseDTO;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    // Dependency Injection
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ✅ GET ALL
    @GetMapping
    public List<TaskResponseDTO> getAllTasks() {
        return taskService.getAllTasks()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // ✅ POST (CREATE)
    @PostMapping
    public TaskResponseDTO createTask(@RequestBody @Valid TaskRequestDTO dto) {

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());

        Task saved = taskService.createTask(task);

        return convertToResponse(saved);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return convertToResponse(task);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    // ✅ PUT (UPDATE)
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,
                                      @RequestBody @Valid TaskRequestDTO dto) {

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());

        Task updated = taskService.updateTask(id, task);

        return convertToResponse(updated);
    }

    // ✅ MÉTODO CONVERSOR (Entity -> DTO)
    private TaskResponseDTO convertToResponse(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());

        return dto;
    }
}
