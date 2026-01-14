package com.placementPortal.placementPortal.jobanddrivemanagement.dto;

import java.time.LocalDate;

public record JobRequestDto(String companyName, String jobTitle,
                            String jobDescription, double ctc,
                            double minCgpa,
                            int maxBackkogs,
                            String eligibleBrances,
                            LocalDate applicationDeadLine,
                            String status) {
}