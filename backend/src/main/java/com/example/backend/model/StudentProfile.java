package com.example.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "student_profile")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private String branch;
    private Double cgpa;
    private String contact;
    private String college;
    private String skills;
    private Integer yearsExperience;
    private String resume;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Application> applications;
}