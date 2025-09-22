package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Authenticate admin. Returns true if valid, false otherwise.
     */
    public boolean authenticate(LoginRequest request) {
        // Find admin by email
        Admin admin = adminRepository.findByEmail(request.getEmail()).orElse(null);

        // Check password
        if (admin != null && passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            return true; // ✅ no token needed
        }
        return false;
    }
}
