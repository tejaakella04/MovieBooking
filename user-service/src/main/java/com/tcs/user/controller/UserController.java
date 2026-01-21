package com.tcs.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; // ✅ Better for handling errors
import org.springframework.web.bind.annotation.*;

import com.tcs.user.model.User;
import com.tcs.user.service.UserService;

import java.util.Map; // Import Map

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    // 🔄 FIXED: Changed @RequestParam to @RequestBody
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        
        // Call your service
        String result = userService.login(username, password);
        
        // Check result (Assuming your service returns "Success" or similar)
        if ("Success".equalsIgnoreCase(result) || "Login Successful".equalsIgnoreCase(result)) {
            return ResponseEntity.ok(Map.of("message", "Login Successful", "status", "success"));
        } else {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid Credentials"));
        }
    }
}