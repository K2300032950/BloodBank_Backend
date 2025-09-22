package com.example.demo.repository;

import com.example.demo.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    Optional<Donor> findByEmail(String email); // for login
}
