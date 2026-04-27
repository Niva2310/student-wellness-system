package com.student.wellness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.student.wellness.model.User;
import com.student.wellness.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // ✅ Add User (Signup)
    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return repo.save(user);
    }

    // ✅ Get All Users
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ✅ LOGIN API (NEW 🔥)
    @PostMapping("/login")
    public String login(@RequestBody User loginUser) {

        // 🔍 Find user by email
        User user = repo.findByEmail(loginUser.getEmail());

        // ✅ Check credentials
        if (user != null && user.getPassword().equals(loginUser.getPassword())) {
            return "Login Successful";
        } else {
            return "Invalid Credentials";
        }
    }
}