package com.example.demo.service;

import com.example.demo.model.Donor;
import com.example.demo.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // -------------------- AUTH + CRUD --------------------

    // Save donor (Signup) with password hashing
    public Donor saveDonor(Donor donor) {
        donor.setPassword(passwordEncoder.encode(donor.getPassword()));  // Hash password
        return donorRepository.save(donor);
    }

    // Get all donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }
    
    // Get donor by ID
    public Optional<Donor> getDonorById(Long id) {
        return donorRepository.findById(id);
    }

    // Update donor - hash password if changed
    public Donor updateDonor(Long id, Donor donorDetails) {
        Donor donor = donorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor not found with id: " + id));

        donor.setFullName(donorDetails.getFullName());
        donor.setAge(donorDetails.getAge());
        donor.setGender(donorDetails.getGender());
        donor.setBloodGroup(donorDetails.getBloodGroup());
        donor.setEmail(donorDetails.getEmail());
        donor.setPhone(donorDetails.getPhone());
        donor.setLocation(donorDetails.getLocation());

        // Only encode password if it's provided
        if (donorDetails.getPassword() != null && !donorDetails.getPassword().isEmpty()) {
            donor.setPassword(passwordEncoder.encode(donorDetails.getPassword()));
        }

        return donorRepository.save(donor);
    }

    // Delete donor
    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    // Login method with password verification
    public Donor login(String email, String rawPassword) {
        Donor donor = donorRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));

        if (!passwordEncoder.matches(rawPassword, donor.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return donor;
    }

    // -------------------- ADMIN DASHBOARD HELPERS --------------------

    // Get total number of donors
    public long getTotalDonors() {
        return donorRepository.count();
    }

    // Count donors by blood group
    public Map<String, Long> getDonorCountByBloodGroup() {
        return donorRepository.findAll().stream()
                .collect(Collectors.groupingBy(Donor::getBloodGroup, Collectors.counting()));
    }

    // Count donors by gender
    public Map<String, Long> getDonorCountByGender() {
        return donorRepository.findAll().stream()
                .collect(Collectors.groupingBy(Donor::getGender, Collectors.counting()));
    }

    // Count donors by location (optional, for dashboard maps/charts)
    public Map<String, Long> getDonorCountByLocation() {
        return donorRepository.findAll().stream()
                .filter(d -> d.getLocation() != null && !d.getLocation().isEmpty())
                .collect(Collectors.groupingBy(Donor::getLocation, Collectors.counting()));
    }
}
