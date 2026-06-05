package com.example.usermanagement.controller;

import com.example.usermanagement.entity.*;
import com.example.usermanagement.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
public class ManagerController {

    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public ManagerController(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/assign-task/{userId}")
    public Task assignTask(@PathVariable Long userId, @RequestBody Task task) {
        User user = userRepo.findById(userId).orElseThrow();
        task.setAssignedTo(user);
        return taskRepo.save(task);
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return taskRepo.findAll();
    }
}