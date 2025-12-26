package com.alaaaljanadi.user_service.service;

import com.alaaaljanadi.user_service.dto.UserResponse;
import com.alaaaljanadi.user_service.entity.User;
import com.alaaaljanadi.user_service.exception.DuplicateResourceException;
import com.alaaaljanadi.user_service.exception.InvalidRequestException;
import com.alaaaljanadi.user_service.exception.ResourceNotFoundException;
import com.alaaaljanadi.user_service.mapper.UserMapper;
import com.alaaaljanadi.user_service.repo.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public UserResponse register(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidRequestException("Email cannot be empty");
        }
        if (password == null || password.length() < 6) {
            throw new InvalidRequestException("Password must be at least 6 characters long");
        }
        
        userRepository.findByEmail(email)
                .ifPresent(u -> {
                    throw new DuplicateResourceException("User", "email", email);
                });
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        var userSaved = userRepository.save(user);
        return userMapper.toUserResponse(userSaved);
    }

    public UserResponse getUserById(Long id) {
        var user =  userRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("User", "id", id)
                );
        return userMapper.toUserResponse(user);
    }

    public List<UserResponse> getAllUsers() {
        var users = userRepository.findAll();
        return users.stream()
                .map(u -> userMapper.toUserResponse(u))
                .collect(Collectors.toList());
    }
}
