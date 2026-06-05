package com.example.usermanagement.controller;

import com.example.usermanagement.entity.*;
import com.example.usermanagement.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;

    public AdminController(UserRepository userRepo, RoleRepository roleRepo) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
    }

    @GetMapping("/users")
    public List<User> allUsers() {
        return userRepo.findAll();
    }

    @PostMapping("/assign-role/{id}")
    public User assignRole(@PathVariable Long id, @RequestParam String role) {
        User user = userRepo.findById(id).orElseThrow();
        Role r = roleRepo.findByName(role).orElseThrow();
        user.setRoles(Set.of(r));
        return userRepo.save(user);
    }
}