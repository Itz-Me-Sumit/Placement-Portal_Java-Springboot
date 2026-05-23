package com.example.backend.repository;

import com.example.backend.model.CompanyProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface CompanyProfileRepository extends JpaRepository<CompanyProfile, Long> {
    Optional<CompanyProfile> findByUserId(Long userId);
    List<CompanyProfile> findByApprovalStatus(String approvalStatus);
    long countByApprovalStatus(String approvalStatus);
}