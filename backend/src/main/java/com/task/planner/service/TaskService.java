package com.task.planner.service;

import com.task.planner.model.Task;
import com.task.planner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task addTask(Task task) {
        return repo.save(task);
    }

    public List<Task> getTodayTasks() {
        return repo.findByDueDate(LocalDate.now());
    }

    public Task markTaskComplete(Long id) {
        Task task = repo.findById(id).orElseThrow();
        task.setCompleted(true);
        return repo.save(task);
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public List<Task> getIncompleteTasks() {
        return repo.findByCompleted(false);
    }

    public List<Task> getCompletedTasks() {
        return repo.findByCompleted(true);
    }

}
