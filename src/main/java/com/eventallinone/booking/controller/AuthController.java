package com.eventallinone.booking.controller;

import com.eventallinone.booking.entity.User;
import com.eventallinone.booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            return ResponseEntity
                    .status(400)
                    .body("Email already exists!");
        }

        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User dbUser = userRepository.findByEmail(user.getEmail());

        if (dbUser == null) {
            return ResponseEntity
                    .status(401)
                    .body("User not found!");
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return ResponseEntity
                    .status(401)
                    .body("Incorrect password!");
        }

        return ResponseEntity.ok("Login successful!");
    }
}
