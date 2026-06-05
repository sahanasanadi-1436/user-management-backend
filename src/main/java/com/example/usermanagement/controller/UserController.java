package com.example.usermanagement.controller;

import com.example.usermanagement.entity.*;
import com.example.usermanagement.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final TaskRepository repo;

    public UserController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/tasks/{id}")
    public List<Task> myTasks(@PathVariable Long id) {
        return repo.findByAssignedToId(id);
    }
}