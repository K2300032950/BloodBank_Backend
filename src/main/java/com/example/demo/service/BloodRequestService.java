package com.example.demo.service;

import com.example.demo.model.BloodRequest;
import com.example.demo.repository.BloodRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;

@Service
public class BloodRequestService {

    @Autowired
    private BloodRequestRepository repository;

    public BloodRequest saveRequest(BloodRequest request) {
        return repository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return repository.findAll();
    }

    // Total blood units (sum of units field)
    public int getTotalBloodUnits() {
        return repository.findAll().stream().mapToInt(BloodRequest::getUnits).sum();
    }

    // Donations in the current month (count requests in current month)
    public int getMonthlyDonations() {
        YearMonth currentMonth = YearMonth.now();
        return (int) repository.findAll().stream()
                .filter(r -> r.getDate() != null &&
                        r.getDate().getMonthValue() == currentMonth.getMonthValue() &&
                        r.getDate().getYear() == currentMonth.getYear())
                .count();
    }

    // Pending requests count → only works if you add a "status" column
    public int getPendingRequestsCount() {
        // if no status column, return all requests as pending
        return repository.findAll().size();
    }
}
