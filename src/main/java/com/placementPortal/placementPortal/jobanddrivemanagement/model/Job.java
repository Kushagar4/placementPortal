package com.placementPortal.placementPortal.jobanddrivemanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String companyName;
    private String jobTitle;
    private String jobDescription;
    private double ctc;
    private double minCgpa;
    private int maxBackkogs;
    private String eligibleBrances;
    private LocalDate applicationDeadLine;
    private String status;
    private LocalDate createdAt;
    private String imageName;
    private String imageType;
    private byte[] imageData;

}
