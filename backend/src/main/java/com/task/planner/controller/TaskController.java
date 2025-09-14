package com.task.planner.controller;

import com.task.planner.model.Task;
import com.task.planner.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return service.addTask(task);
    }

    @GetMapping("/today")
    public List<Task> getTodayTasks() {
        return service.getTodayTasks();
    }

    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id) {
        return service.markTaskComplete(id);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return service.getAllTasks();
    }

    @GetMapping("/incomplete")
    public List<Task> getIncompleteTasks() {
        return service.getIncompleteTasks();
    }

    @GetMapping("/completed")
    public List<Task> getCompletedTasks() {
        return service.getCompletedTasks();
    }

}
