package com.example.demo.repository;

import com.example.demo.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {
    int countByStatus(String status); // Used for pending requests
}
