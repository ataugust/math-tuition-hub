package com.globaltution.math_tution_hub.service;



import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service // Marks this as a Spring service component
@Slf4j   // Enables logging
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        // Business rule: email must be unique
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }
        
        // Hash the password
        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hashedPassword);
        
        userRepository.save(user);
        log.info("New user registered: {}", user.getEmail());
        return user; // In real app, we'd return the user with generated ID
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null || !BCrypt.checkpw(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        log.info("User logged in: {}", email);
        return user;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id);
    }
}