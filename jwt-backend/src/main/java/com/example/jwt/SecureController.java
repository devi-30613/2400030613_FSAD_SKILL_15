package com.example.jwt;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class SecureController {

    // ADMIN only
    @GetMapping("/admin/add")
    public ResponseEntity<?> adminAdd() {
        return ResponseEntity.ok("Admin Add - Access Granted!");
    }

    @GetMapping("/admin/delete")
    public ResponseEntity<?> adminDelete() {
        return ResponseEntity.ok("Admin Delete - Access Granted!");
    }

    // EMPLOYEE only
    @GetMapping("/employee/profile")
    public ResponseEntity<?> employeeProfile() {
        return ResponseEntity.ok(
            "Employee Profile - Access Granted!");
    }
}
