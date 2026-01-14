package com.placementPortal.placementPortal.jobanddrivemanagement.service;

import com.placementPortal.placementPortal.jobanddrivemanagement.dto.JobRequestDto;
import com.placementPortal.placementPortal.jobanddrivemanagement.dto.JobResponseDto;
import com.placementPortal.placementPortal.jobanddrivemanagement.model.Job;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface JobService {
    public JobResponseDto createNewJob(JobRequestDto jobRequestDto)throws Exception;


    public List<JobResponseDto> getAllJob();

    public JobResponseDto getById(Long id);

    public JobResponseDto updateJob(Long id)throws Exception;

    public List<JobResponseDto> search(String keyword);

    public void delete();
}
