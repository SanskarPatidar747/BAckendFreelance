package com.notesapp.service;

import com.notesapp.dto.AuthRequest;
import com.notesapp.dto.AuthResponse;
import com.notesapp.entity.User;
import com.notesapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;

    public AuthResponse signup(AuthRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse(null, null, null, "Email already exists", false);
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFullName(request.getFullName());

        User savedUser = userRepository.save(user);
        return new AuthResponse(savedUser.getId(), savedUser.getEmail(), savedUser.getFullName(), "Signup successful", true);
    }

    public AuthResponse login(AuthRequest request) {
        Optional<User> user = userRepository.findByEmail(request.getEmail());

        if (user.isEmpty()) {
            return new AuthResponse(null, null, null, "User not found", false);
        }

        User foundUser = user.get();
        if (!foundUser.getPassword().equals(request.getPassword())) {
            return new AuthResponse(null, null, null, "Invalid password", false);
        }

        return new AuthResponse(foundUser.getId(), foundUser.getEmail(), foundUser.getFullName(), "Login successful", true);
    }

    public AuthResponse logout() {
        return new AuthResponse(null, null, null, "Logout successful", true);
    }
}
