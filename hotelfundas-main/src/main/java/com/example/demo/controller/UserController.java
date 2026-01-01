package com.example.demo.controller;

import com.example.demo.entity.common.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    // Create 100 users
    @PostMapping("/create-100")
    public ResponseEntity<String> create100Users() {
        userService.create100Users();
        return ResponseEntity.ok("✅ 100 users created successfully!");
    }

    // Get users by page
    @GetMapping
    public ResponseEntity<Page<User>> getUsers(
            @RequestParam(defaultValue = "1") int page) {
        Page<User> users = userService.getUsers(page);
        return ResponseEntity.ok(users);
    }
}