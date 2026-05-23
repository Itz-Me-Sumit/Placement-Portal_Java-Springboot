package com.example.backend.service;

import com.example.backend.model.*;
import com.example.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobsRepository jobsRepository;

    @Autowired
    private UserRepository userRepository;

    public StudentProfile getProfile(Long userId) {
        return studentProfileRepository.findByUserId(userId).orElse(null);
    }

    public StudentProfile saveProfile(StudentProfile profile) {
        return studentProfileRepository.save(profile);
    }

    public List<Jobs> getAvailableJobs() {
        return jobsRepository.findApprovedActiveJobs();
    }

    public Application applyJob(Long studentId, Long jobId) {
        if (applicationRepository.findByStudentIdAndJobId(studentId, jobId).isPresent()) {
            throw new RuntimeException("Already applied");
        }
        StudentProfile student = studentProfileRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Jobs job = jobsRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Application app = new Application();
        app.setStudent(student);
        app.setJob(job);
        app.setStatus("Applied");
        return applicationRepository.save(app);
    }

    public List<Application> getApplications(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    public void withdrawApplication(Long appId) {
        applicationRepository.deleteById(appId);
    }
}