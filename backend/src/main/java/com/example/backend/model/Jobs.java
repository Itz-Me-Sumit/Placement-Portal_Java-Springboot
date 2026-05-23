package com.example.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "jobs")
public class Jobs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private CompanyProfile company;

    private String jobTitle;
    private String jobField;
    private String skills;
    private String jobType;
    private String jobMode;
    private String description;
    private Integer vacancies;
    private String lastDate;
    private Double minExperience;
    private Double maxExperience;
    private Double salaryMin;
    private Double salaryMax;

    @Column(name = "is_approve")
    private Boolean isApprove = false;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<Application> applications;
}