package com.ai.interview.simulator.interview_backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ai.interview.simulator.interview_backend.model.User;
import com.ai.interview.simulator.interview_backend.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Register a new user
    public User register(User user) {
        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        // Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set default profile image if not provided
        if (user.getProfileImage() == null || user.getProfileImage().isEmpty()) {
            user.setProfileImage("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        }

        return userRepository.save(user);
    }

    // ✅ Login validation
    public boolean login(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);
        return user.isPresent() && passwordEncoder.matches(password, user.get().getPassword());
    }

    // ✅ Fetch user details by email (used in AuthController)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
}
