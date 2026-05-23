package com.example.backend.service;

import com.example.backend.model.*;
import com.example.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CompanyProfileRepository companyProfileRepository;

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    @Autowired
    private JobsRepository jobsRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public Map<String, Long> getDashboardStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalStudents",    userRepository.countByRole("student"));
        stats.put("totalCompanies",   userRepository.countByRole("company"));
        stats.put("totalJobs",        jobsRepository.count());
        stats.put("totalApplications",applicationRepository.count());
        stats.put("pendingCompanies", companyProfileRepository.countByApprovalStatus("pending"));
        stats.put("pendingJobs",      jobsRepository.countByIsApprove(false));
        return stats;
    }

    public List<CompanyProfile> getAllCompanies() {
        return companyProfileRepository.findAll();
    }

    public CompanyProfile approveCompany(Long companyId) {
        CompanyProfile company = companyProfileRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        company.setApprovalStatus("approved");
        return companyProfileRepository.save(company);
    }

    public CompanyProfile rejectCompany(Long companyId) {
        CompanyProfile company = companyProfileRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        company.setApprovalStatus("rejected");
        return companyProfileRepository.save(company);
    }

    public User toggleCompanyActive(Long companyId) {
        CompanyProfile company = companyProfileRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        User user = company.getUser();
        user.setIsActive(!user.getIsActive());
        return userRepository.save(user);
    }

    public List<StudentProfile> getAllStudents() {
        return studentProfileRepository.findAll();
    }

    public User toggleStudentActive(Long studentId) {
        StudentProfile student = studentProfileRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        User user = student.getUser();
        user.setIsActive(!user.getIsActive());
        return userRepository.save(user);
    }

    public List<Jobs> getAllJobs() {
        return jobsRepository.findAll();
    }

    public Jobs approveJob(Long jobId) {
        Jobs job = jobsRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        job.setIsApprove(true);
        return jobsRepository.save(job);
    }

    public Jobs rejectJob(Long jobId) {
        Jobs job = jobsRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        job.setIsApprove(false);
        return jobsRepository.save(job);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }
}