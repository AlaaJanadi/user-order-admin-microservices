package com.alaaaljanadi.user_service.controller;

import com.alaaaljanadi.user_service.dto.RegisterRequest;
import com.alaaaljanadi.user_service.dto.UserResponse;
import com.alaaaljanadi.user_service.entity.User;
import com.alaaaljanadi.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest req) {
        return userService.register(req.getEmail(), req.getPassword());
    }

    @GetMapping()
    public List<UserResponse> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}
