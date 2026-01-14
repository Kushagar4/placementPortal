package com.placementPortal.placementPortal.jobanddrivemanagement.dto;

import java.time.LocalDate;

public record JobResponseDto(Long id, String companyName, String jobTitle, String jobDescription, double ctc, double minCgpa, String eligibleBrances,
                             LocalDate applicationDeadLine, String status,LocalDate createdAt  ) {
}
