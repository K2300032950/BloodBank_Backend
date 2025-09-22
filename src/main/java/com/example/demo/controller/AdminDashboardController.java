package com.example.demo.controller;

import com.example.demo.service.DonorService;
import com.example.demo.service.BloodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@CrossOrigin(origins = "http://localhost:5173") // Your React app URL
public class AdminDashboardController {

    @Autowired
    private DonorService donorService;

    @Autowired
    private BloodRequestService bloodRequestService;

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalUsers", donorService.getTotalDonors());
        stats.put("bloodUnits", bloodRequestService.getTotalBloodUnits());
        stats.put("monthlyDonations", bloodRequestService.getMonthlyDonations());
        stats.put("pendingRequests", bloodRequestService.getPendingRequestsCount());

        return stats;
    }
}
