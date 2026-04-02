package com.example.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }

    // Login - returns JWT token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Optional<User> found = userRepository
            .findByUsername(user.getUsername());

        if (found.isPresent() && found.get()
                .getPassword().equals(user.getPassword())) {

            String token = jwtUtil.generateToken(
                found.get().getUsername(),
                found.get().getRole());

            return ResponseEntity.ok("Token: " + token);
        }
        return ResponseEntity.status(401)
            .body("Invalid credentials!");
    }
}