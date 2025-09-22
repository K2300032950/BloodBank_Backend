package com.example.demo.controller;

import com.example.demo.model.Staff;
import com.example.demo.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class StaffController {

    @Autowired
    private StaffRepository staffRepository;

    @PostMapping("/add-staff")
  
    public ResponseEntity<Staff> addStaff(@RequestBody Staff staff) {
        try {
            // Set default role
            staff.setRole("STAFF");

            // Check if email already exists
            if (staffRepository.findByEmail(staff.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().build(); // or return error message
            }

            // Save to DB
            Staff savedStaff = staffRepository.save(staff); // <-- important

            // Return saved staff
            return ResponseEntity.ok(savedStaff);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }


    // Staff login endpoint
    @PostMapping("/staff-login")
    public ResponseEntity<?> staffLogin(@RequestBody Staff loginRequest) {
        return staffRepository.findByEmail(loginRequest.getEmail())
                .map(staff -> {
                    if (staff.getPassword().equals(loginRequest.getPassword())) {
                        return ResponseEntity.ok("Login successful");
                    } else {
                        return ResponseEntity.status(401).body("Invalid password");
                    }
                })
                .orElse(ResponseEntity.status(404).body("Staff not found"));
    }
}
