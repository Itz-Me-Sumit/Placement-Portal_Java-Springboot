package com.example.backend.repository;

import com.example.backend.model.Jobs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface JobsRepository extends JpaRepository<Jobs, Long> {
    List<Jobs> findByCompanyId(Long companyId);
    long countByIsApprove(Boolean isApprove);

    @Query("SELECT j FROM Jobs j JOIN j.company c WHERE " +
           "j.isApprove = true AND j.isActive = true AND c.approvalStatus = 'approved'")
    List<Jobs> findApprovedActiveJobs();
}