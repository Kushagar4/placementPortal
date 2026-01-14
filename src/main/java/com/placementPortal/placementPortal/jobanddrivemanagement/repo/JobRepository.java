package com.placementPortal.placementPortal.jobanddrivemanagement.repo;

import com.placementPortal.placementPortal.jobanddrivemanagement.dto.JobResponseDto;
import com.placementPortal.placementPortal.jobanddrivemanagement.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface JobRepository extends JpaRepository<Job,Long> {
    List<JobResponseDto>findBycompanyNameContainingOrjobTitleContaining(String companyName, String jobTitle);
}
