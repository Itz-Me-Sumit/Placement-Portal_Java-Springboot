package com.example.backend.service;

import com.example.backend.model.*;
import com.example.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class CompanyService {

    @Autowired
    private CompanyProfileRepository companyProfileRepository;

    @Autowired
    private JobsRepository jobsRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public CompanyProfile getProfile(Long userId) {
        return companyProfileRepository.findByUserId(userId).orElse(null);
    }

    public CompanyProfile saveProfile(CompanyProfile profile) {
        return companyProfileRepository.save(profile);
    }

    public Jobs postJob(Jobs job) {
        return jobsRepository.save(job);
    }

    public List<Jobs> getPostedJobs(Long companyId) {
        return jobsRepository.findByCompanyId(companyId);
    }

    public Jobs toggleJobStatus(Long jobId) {
        Jobs job = jobsRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        job.setIsActive(!job.getIsActive());
        return jobsRepository.save(job);
    }

    public List<Application> getApplications(Long userId) {
        CompanyProfile company = companyProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        List<Application> all = new ArrayList<>();
        for (Jobs job : company.getJobs()) {
            all.addAll(applicationRepository.findByStudentId(job.getId()));
        }
        return all;
    }

    public Application updateApplicationStatus(Long appId, String status) {
        Application app = applicationRepository.findById(appId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(status);
        return applicationRepository.save(app);
    }
}