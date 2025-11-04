package com.learnhub.Applearnhub.service;

import com.learnhub.Applearnhub.model.User;
import com.learnhub.Applearnhub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            return "Email already registered!";
        }
        userRepository.save(user);
        return "User registered successfully!";
    }

    public Map<String, Object> loginUser(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);
        Map<String, Object> response = new HashMap<>();

        if (user.isPresent() && user.get().getPassword().equals(password)) {
            response.put("status", "success");
            response.put("message", "Login successful!");
            response.put("redirectUrl", "http://localhost:3000/index"); // Redirect URL added
        } else {
            response.put("status", "error");
            response.put("message", "Invalid email or password!");
        }
        return response;
    }
}
