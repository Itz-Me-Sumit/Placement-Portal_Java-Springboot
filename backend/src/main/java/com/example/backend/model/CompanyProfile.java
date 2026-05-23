package com.example.backend.model;


import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "company_profile")
public class CompanyProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private String companyName;
    private String hrContact;
    private String website;
    private String industry;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String location;

    @Column(name = "approval_status")
    private String approvalStatus = "pending";

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Jobs> jobs;
}