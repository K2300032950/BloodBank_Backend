package com.example.demo.controller;

import com.example.demo.model.BloodRequest;
import com.example.demo.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blood-requests")
// Allow React frontend at port 5173 to make requests
@CrossOrigin(origins = "http://localhost:5173")
public class BloodRequestController {

    @Autowired
    private BloodRequestService service;

    // Create a new blood request
    @PostMapping
    public BloodRequest createRequest(@RequestBody BloodRequest request) {
        return service.saveRequest(request);
    }

    // Get all blood requests (optional)
    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return service.getAllRequests();
    }
 // Get all blood requests (for admin dashboard)
    @GetMapping("/admin/all")
    public List<BloodRequest> getAllRequestsForAdmin() {
        return service.getAllRequests();
    }

}
